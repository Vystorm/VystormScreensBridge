package Vystorm.vystorm_core.screen.menus;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

import Vystorm.vystorm_core.API;
import Vystorm.vystorm_core.lang.Lang;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.Set;
import java.util.logging.Logger;
import org.bukkit.configuration.file.YamlConfiguration;
import org.bukkit.entity.Player;
import org.junit.jupiter.api.Test;

/** Sending: only as the player, only with the plugin present and switched on, only buttons the player may see. */
class CommandMenuServiceTest {
    final List<String> sent = new ArrayList<>();
    final org.bukkit.plugin.java.JavaPlugin plugin = mock(org.bukkit.plugin.java.JavaPlugin.class);
    MenuSettings settings = MenuSettings.read(new YamlConfiguration(), CommandMenus.BUILT_IN);
    final Player player = mock(Player.class);

    /** Texts that answer with their key (as the panel test context does), so labels can be compared. */
    static MenuTexts texts() {
        Lang lang = mock(Lang.class, invocation -> {
            if (invocation.getMethod().getName().equals("plain") && invocation.getArguments().length > 1 && invocation.getArgument(1) instanceof String key)
                return key.startsWith(MenuTexts.PREFIX) ? key.substring(MenuTexts.PREFIX.length()) : key;
            return org.mockito.Answers.RETURNS_DEFAULTS.answer(invocation);
        });
        return new MenuTexts(null, lang);
    }

    CommandMenuService service(Set<String> installed, String config) throws Exception {
        YamlConfiguration yaml = new YamlConfiguration();
        yaml.loadFromString(config);
        when(plugin.isEnabled()).thenReturn(true);
        settings = MenuSettings.read(yaml, CommandMenus.BUILT_IN);
        when(plugin.getLogger()).thenReturn(Logger.getLogger("test"));
        API core = mock(API.class, RETURNS_DEEP_STUBS);
        when(player.getName()).thenReturn("Alex");
        when(player.isOnline()).thenReturn(true);
        return new CommandMenuService(plugin, () -> settings, CommandMenus.BUILT_IN, core, texts(), Sources.of(s -> null),
                (p, line) -> { assertSame(player, p, "always as the clicking player"); sent.add(line); return true; }, installed::contains);
    }

    @Test void givenPluginInstalledAndPermission_whenButtonSent_thenItsLinesRunAsThePlayerInOrder() throws Exception {
        CommandMenuService service = service(Set.of("Chunky"), "");
        when(player.hasPermission("chunky.command.cancel")).thenReturn(true);
        CommandMenu chunky = CommandMenus.CHUNKY;
        assertEquals(Optional.empty(), service.send(player, chunky, chunky.action("cancel"), Map.of()));
        assertEquals(List.of("chunky:chunky cancel", "chunky:chunky confirm"), sent);
    }

    @Test void givenTheServerRefusesALine_whenButtonSent_thenTheConsoleSaysSo() throws Exception {
        service(Set.of(), "");   // sets up the mocks
        List<String> warnings = new ArrayList<>();
        Logger log = Logger.getLogger("test-refused");
        log.setUseParentHandlers(false);
        log.addHandler(new java.util.logging.Handler() {
            @Override public void publish(java.util.logging.LogRecord record) { warnings.add(record.getMessage()); }
            @Override public void flush() {}
            @Override public void close() {}
        });
        when(plugin.getLogger()).thenReturn(log);
        CommandMenuService service = new CommandMenuService(plugin, () -> settings, CommandMenus.BUILT_IN, mock(API.class, RETURNS_DEEP_STUBS), texts(), Sources.of(s -> null),
                (p, line) -> false, Set.of("GriefPrevention")::contains);
        when(player.hasPermission("griefprevention.claims")).thenReturn(true);
        CommandMenu gp = CommandMenus.GRIEFPREVENTION;
        assertEquals(Optional.empty(), service.send(player, gp, gp.action("managetrust"), Map.of("player", "Bob")));
        assertEquals(List.of("/griefprevention:permissiontrust Bob from the GriefPrevention menu was not accepted by the server"), warnings);
    }

    @Test void givenThePluginThrows_whenButtonSent_thenOneConsoleLineAndTheFollowingLinesAreNotSent() throws Exception {
        service(Set.of(), "");   // sets up the mocks
        List<String> warnings = new ArrayList<>();
        Logger log = Logger.getLogger("test-throws");
        log.setUseParentHandlers(false);
        log.addHandler(new java.util.logging.Handler() {
            @Override public void publish(java.util.logging.LogRecord record) { warnings.add(record.getMessage()); }
            @Override public void flush() {}
            @Override public void close() {}
        });
        when(plugin.getLogger()).thenReturn(log);
        CommandMenuService service = new CommandMenuService(plugin, () -> settings, CommandMenus.BUILT_IN, mock(API.class, RETURNS_DEEP_STUBS), texts(), Sources.of(s -> null),
                (p, line) -> { sent.add(line); throw new org.bukkit.command.CommandException("boom", new IllegalArgumentException("World unloaded")); },
                Set.of("Chunky")::contains);
        when(player.hasPermission("chunky.command.cancel")).thenReturn(true);
        CommandMenu chunky = CommandMenus.CHUNKY;
        assertEquals(Optional.empty(), assertDoesNotThrow(() -> service.send(player, chunky, chunky.action("cancel"), Map.of())));
        assertEquals(List.of("chunky:chunky cancel"), sent, "no confirmation after a failed line");
        assertEquals(List.of("/chunky:chunky cancel from the Chunky menu failed inside Chunky: java.lang.IllegalArgumentException: World unloaded"), warnings);
    }

    @Test void givenAWaitLine_whenSent_thenTheRestRunsLaterAndOnlyIfThePlayerStillMay() throws Exception {
        service(Set.of(), "");   // sets up the mocks
        List<Runnable> pending = new ArrayList<>();
        List<Long> delays = new ArrayList<>();
        CommandMenuService service = new CommandMenuService(plugin, () -> settings, CommandMenus.BUILT_IN, mock(API.class, RETURNS_DEEP_STUBS), texts(), Sources.of(s -> null),
                (p, line) -> { sent.add(line); return true; }, Set.of("PlotSquared")::contains, (ticks, task) -> { delays.add(ticks); pending.add(task); });
        when(player.hasPermission("plots.clear")).thenReturn(true);
        CommandMenu plots = CommandMenus.PLOTSQUARED;
        service.send(player, plots, plots.action("clear"), Map.of());
        assertEquals(List.of("plotsquared:plots clear"), sent, "the confirmation waits");
        assertEquals(List.of(10L), delays);
        pending.get(0).run();
        assertEquals(List.of("plotsquared:plots clear", "plotsquared:plots confirm"), sent);
        // the permission is gone before the wait is over: no confirmation
        sent.clear(); pending.clear();
        service.send(player, plots, plots.action("delete"), Map.of());
        assertTrue(sent.isEmpty(), "no plots.delete: nothing at all");
        when(player.hasPermission("plots.delete")).thenReturn(true);
        service.send(player, plots, plots.action("delete"), Map.of());
        when(player.hasPermission("plots.delete")).thenReturn(false);
        pending.get(0).run();
        assertEquals(List.of("plotsquared:plots delete"), sent);
    }

    @Test void givenPluginMissing_whenButtonSentOrMenuChecked_thenNothingRunsAndTheMenuIsHidden() throws Exception {
        CommandMenuService service = service(Set.of(), "");
        when(player.hasPermission(anyString())).thenReturn(true);
        CommandMenu ess = CommandMenus.ESSENTIALS;
        assertFalse(service.available(ess));
        assertFalse(service.canOpen(player, ess), "no main-menu entry, command answers 'not installed'");
        assertEquals(Optional.of("cmd.unavailable"), service.send(player, ess, ess.action("spawn"), Map.of()));
        assertTrue(sent.isEmpty());
    }

    @Test void givenMenuSwitchedOff_whenButtonSent_thenNothingRuns() throws Exception {
        CommandMenuService service = service(Set.of("Essentials"), "command-menus:\n  Essentials:\n    enabled: false\n");
        when(player.hasPermission(anyString())).thenReturn(true);
        CommandMenu ess = CommandMenus.ESSENTIALS;
        assertFalse(service.canOpen(player, ess));
        assertEquals(Optional.of("cmd.unavailable"), service.send(player, ess, ess.action("spawn"), Map.of()));
        assertTrue(sent.isEmpty());
    }

    @Test void givenNoPermission_whenAHiddenButtonIsSentAnyway_thenNothingRuns() throws Exception {
        CommandMenuService service = service(Set.of("Essentials", "EssentialsSpawn"), "");
        when(player.hasPermission("essentials.spawn")).thenReturn(true);
        CommandMenu ess = CommandMenus.ESSENTIALS;
        assertTrue(service.canOpen(player, ess));
        assertEquals(Optional.of("no-permission"), service.send(player, ess, ess.action("gamemode"), Map.of("mode", "creative")));
        assertEquals(Optional.empty(), service.send(player, ess, ess.action("spawn"), Map.of()));
        assertEquals(List.of("essentialsspawn:spawn"), sent, "/spawn belongs to EssentialsSpawn");
    }

    @Test void givenEssentialsWithoutItsSpawnAddOn_whenMenuBuilt_thenTheSpawnButtonIsHiddenAndRefused() throws Exception {
        CommandMenuService service = service(Set.of("Essentials"), "");
        when(player.hasPermission(anyString())).thenReturn(true);
        CommandMenu ess = CommandMenus.ESSENTIALS;
        assertTrue(service.canOpen(player, ess));
        assertFalse(service.page(player, ess, false).blocks().stream().anyMatch(b -> b.action().id().equals("spawn")));
        assertEquals(Optional.of("no-permission"), service.send(player, ess, ess.action("spawn"), Map.of()));
        assertTrue(sent.isEmpty());
    }

    @Test void givenABadValue_whenSent_thenNothingRuns() throws Exception {
        CommandMenuService service = service(Set.of("LuckPerms"), "");
        when(player.hasPermission(anyString())).thenReturn(true);
        CommandMenu lp = CommandMenus.LUCKPERMS;
        assertEquals(Optional.of("cmd.invalid"), service.send(player, lp, lp.action("userinfo"), Map.of("player", "x y")));
        assertTrue(sent.isEmpty());
    }

    @Test void givenAPlayerWithSomePermissions_whenTheScreenIsRendered_thenOnlyTheirButtonsAreOnIt() throws Exception {
        CommandMenuService service = service(Set.of("Essentials", "EssentialsSpawn"), "");
        Set<String> nodes = Set.of("essentials.home", "essentials.spawn", "essentials.gamemode");
        when(player.hasPermission(anyString())).thenAnswer(i -> nodes.contains(i.<String>getArgument(0)));
        MenuScreens screens = new MenuScreens(service);
        var spec = Vystorm.vystorm_core.panel.PanelSpec.builder("t").render(ctx -> screens.render(ctx, CommandMenus.ESSENTIALS)).build();
        List<String> ids = Vystorm.vystorm_core.panel.PanelTesting.ids(Vystorm.vystorm_core.panel.PanelTesting.render(spec, player, ""));
        assertTrue(ids.contains("a.spawn"), ids.toString());
        assertTrue(ids.contains("f.home.home"), "no live homes here: typed " + ids);
        assertTrue(ids.contains("page"), "player and admin page: tabs " + ids);
        assertFalse(ids.contains("a.back"), "no permission: not on the screen");
        assertFalse(ids.contains("f.gamemode.mode"), "admin page is not open");
        List<String> admin = Vystorm.vystorm_core.panel.PanelTesting.ids(Vystorm.vystorm_core.panel.PanelTesting.render(spec, player, "admin"));
        assertTrue(admin.contains("f.gamemode.mode"), admin.toString());
        assertFalse(admin.contains("a.fly"), admin.toString());
    }

    @Test void givenAnOperatorAndTrickyLiveValues_whenEveryMenuIsRendered_thenCoresPanelSchemaAcceptsIt() throws Exception {
        YamlConfiguration yaml = new YamlConfiguration();
        when(plugin.isEnabled()).thenReturn(true);
        settings = MenuSettings.read(yaml, CommandMenus.BUILT_IN);
        when(player.isOnline()).thenReturn(true);
        when(player.hasPermission(anyString())).thenReturn(true);
        Sources tricky = Sources.of(source -> switch (source) {
            case "homes" -> List.of("Base", "base", "farm-2", "x.y");
            case "worlds" -> List.of("world", "World_Nether", "a".repeat(48));
            case "groups" -> List.of("default", "VIP");
            case "npcs" -> List.of("1", "2", "10");
            case "mcmmo-skills" -> CommandMenus.MCMMO_SKILLS;
            case "mobs" -> java.util.stream.IntStream.range(0, 30).mapToObj(i -> "mob_" + i).toList();
            default -> null;
        });
        CommandMenuService service = new CommandMenuService(plugin, () -> settings, CommandMenus.BUILT_IN, mock(API.class, RETURNS_DEEP_STUBS), texts(), tricky,
                (p, line) -> true, name -> true);
        MenuScreens screens = new MenuScreens(service);
        int rendered = 0;
        for (CommandMenu menu : CommandMenus.BUILT_IN) for (String arg : List.of("", "admin")) {
            var spec = Vystorm.vystorm_core.panel.PanelSpec.builder("t").render(ctx -> screens.render(ctx, menu)).build();
            var json = Vystorm.vystorm_core.panel.PanelTesting.render(spec, player, arg);
            assertDoesNotThrow(() -> Vystorm.vystorm_core.web.internal.clientproto.panel.PanelSchema.document(json,
                    Vystorm.vystorm_core.web.internal.clientproto.panel.Deadline.NONE), menu.key() + " " + arg);
            List<String> ids = Vystorm.vystorm_core.panel.PanelTesting.ids(json);
            assertEquals(ids.size(), Set.copyOf(ids).size(), "unique ids " + menu.key());
            rendered++;
        }
        assertEquals(2 * CommandMenus.BUILT_IN.size(), rendered);
    }

    @Test void givenChoiceOptions_whenTurnedIntoOptionIds_thenValidAndTheyMapBack() {
        java.util.regex.Pattern rowKey = java.util.regex.Pattern.compile("[A-Za-z0-9_.:-]{1,64}");
        for (CommandMenu menu : CommandMenus.BUILT_IN) for (CommandAction action : menu.actions()) for (CommandAction.Param param : action.params()) {
            for (String option : param.options()) {
                String id = MenuScreens.optionId(option);
                assertTrue(rowKey.matcher(id).matches(), option);
                assertEquals(option, MenuScreens.option(param.options(), id), option);
            }
        }
        assertEquals("_global", MenuScreens.optionId("#global"));
    }

    @Test void givenOwnWindowButtons_whenOnOrSwitchedOff_thenTheyOpenThePluginsWindowOrAreGone() throws Exception {
        CommandMenu cmi = CommandMenus.CMI;
        Set<String> nodes = Set.of("cmi.command.kit", "cmi.command.sethome");
        CommandMenuService on = service(Set.of("CMI"), "");
        when(player.hasPermission(anyString())).thenAnswer(i -> nodes.contains(i.<String>getArgument(0)));
        MenuScreens screens = new MenuScreens(on);
        var spec = Vystorm.vystorm_core.panel.PanelSpec.builder("t").render(ctx -> screens.render(ctx, cmi)).build();
        List<String> ids = Vystorm.vystorm_core.panel.PanelTesting.ids(Vystorm.vystorm_core.panel.PanelTesting.render(spec, player, ""));
        assertTrue(ids.contains("a.kits"), ids.toString());
        assertFalse(ids.contains("a.warps"), "no cmi.command.warp: " + ids);
        assertEquals(Optional.empty(), on.send(player, cmi, cmi.action("kits"), Map.of()));
        assertEquals(List.of("cmi:cmi kit"), sent, "the plugin's own GUI command, as the player");

        sent.clear();
        CommandMenuService off = service(Set.of("CMI"), "command-menus:\n  own-windows: false\n");
        assertFalse(off.page(player, cmi, false).blocks().stream().anyMatch(b -> b.action().window()));
        assertEquals(Optional.of("no-permission"), off.send(player, cmi, cmi.action("kits"), Map.of()));
        assertTrue(sent.isEmpty());
        assertTrue(off.canOpen(player, cmi), "the rest of the menu stays");
    }

    @Test void givenNamespacedOff_whenSent_thenThePlainCommandRuns() throws Exception {
        CommandMenuService service = service(Set.of("CoreProtect"), "command-menus:\n  namespaced-commands: false\n");
        when(player.hasPermission("coreprotect.inspect")).thenReturn(true);
        CommandMenu co = CommandMenus.COREPROTECT;
        service.send(player, co, co.action("inspect"), Map.of());
        assertEquals(List.of("co inspect"), sent);
    }
}
