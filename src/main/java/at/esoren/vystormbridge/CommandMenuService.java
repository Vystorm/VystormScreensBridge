package at.esoren.vystormbridge;

import Vystorm.vystorm_core.API;
import Vystorm.vystorm_core._uiMethods.menu.MenuCategory;
import Vystorm.vystorm_core.lang.Lang;
import Vystorm.vystorm_core.panel.PanelOpenResult;
import Vystorm.vystorm_core.panel.PanelSpec;
import Vystorm.vystorm_core.panel.Panels;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.function.Predicate;
import java.util.logging.Level;
import org.bukkit.command.Command;
import org.bukkit.command.CommandSender;
import org.bukkit.command.TabExecutor;
import org.bukkit.entity.Player;

/**
 * Vystorm menus for plugins that only have commands (Essentials, WorldGuard, CoreProtect, Multiverse, LuckPerms).
 * Each menu is a Core panel (a Vystorm screen, or this plugin's chest where no screen can open), listed in Core's main
 * menu and opened by its own command. Every button sends the plugin's own command AS THE PLAYER; this class never
 * runs anything as the console and never grants a permission.
 */
final class CommandMenuService implements TabExecutor {
    /** Sends one command line as the player. */
    interface Runner { boolean run(Player player, String line); }

    /** Runs a task after some ticks (the server scheduler; tests run it at once). */
    interface Later { void run(long ticks, Runnable task); }

    private final BridgePlugin plugin;
    private final API core;
    private final Lang lang;
    private final Sources sources;
    private final Runner runner;
    private final Predicate<String> pluginEnabled;
    private final Later later;
    private final Panels panels;
    private final MenuScreens screens;
    private final MenuChests chests;

    /** {@code pluginEnabled}: whether the plugin with that plugin.yml name is installed and enabled. */
    CommandMenuService(BridgePlugin plugin, API core, Lang lang, Sources sources, Runner runner, Predicate<String> pluginEnabled) {
        this(plugin, core, lang, sources, runner, pluginEnabled, (ticks, task) -> org.bukkit.Bukkit.getScheduler().runTaskLater(plugin, task, ticks));
    }

    CommandMenuService(BridgePlugin plugin, API core, Lang lang, Sources sources, Runner runner, Predicate<String> pluginEnabled, Later later) {
        this.later = later;
        this.pluginEnabled = pluginEnabled;
        this.plugin = plugin;
        this.core = core;
        this.lang = lang;
        this.sources = sources;
        this.runner = runner;
        this.panels = core.gui().panels().of(plugin);
        this.screens = new MenuScreens(this);
        this.chests = new MenuChests(this);
    }

    BridgePlugin plugin() { return plugin; }
    API core() { return core; }
    Lang lang() { return lang; }
    Sources sources() { return sources; }

    static boolean installed(String name) {
        org.bukkit.plugin.Plugin target = org.bukkit.Bukkit.getPluginManager().getPlugin(name);
        return target != null && target.isEnabled();
    }

    void register() {
        for (CommandMenu menu : CommandMenus.BUILT_IN) {
            try {
                panels.register(menu.panel(), PanelSpec.builder(lang.ref("cmd." + menu.key() + ".title"))
                        .access(player -> canOpen(player, menu))
                        .render(ctx -> screens.render(ctx, menu))
                        .menu(MenuCategory.valueOf(menu.category()), menu.icon(), lang.ref("cmd." + menu.key() + ".desc"))
                        .contextFallback((player, ctx) -> chests.open(player, menu, "admin".equals(ctx.arg()) ? Boolean.TRUE : null))
                        .build());
            } catch (RuntimeException | LinkageError failure) {
                plugin.getLogger().log(Level.WARNING, "Menu for " + menu.plugin() + " not registered: " + failure, failure);
            }
            var command = plugin.getCommand(menu.command());
            if (command != null) { command.setExecutor(this); command.setTabCompleter(this); }
        }
    }

    /** The plugin is installed and enabled, and its menu is switched on. */
    boolean available(CommandMenu menu) {
        return plugin.isEnabled() && plugin.menuSettings().enabled(menu) && pluginEnabled.test(menu.plugin());
    }

    /** The menu as the settings show it: without the own-window buttons while {@code command-menus.own-windows} is off. */
    CommandMenu view(CommandMenu menu) { return plugin.menuSettings().ownWindows() ? menu : menu.withoutWindows(); }

    /** The player's permission check, with {@code .**} nodes ("any node below") resolved. */
    static java.util.function.Predicate<String> has(Player player) { return Permissions.of(player); }

    boolean canOpen(Player player, CommandMenu menu) {
        return player.isOnline() && available(menu) && view(menu).anyVisible(has(player), pluginEnabled);
    }

    MenuPage page(Player player, CommandMenu menu, boolean admin) {
        return MenuPage.of(view(menu), admin, has(player), pluginEnabled, sources, player);
    }

    /** The player has at least one button on the player page ({@code admin} false) or the admin page. */
    boolean hasPage(Player player, CommandMenu menu, boolean admin) {
        return !view(menu).visible(has(player), admin, pluginEnabled).isEmpty();
    }

    boolean visible(Player player, CommandAction action) {
        return plugin.menuSettings().shows(action) && action.visible(has(player), pluginEnabled);
    }

    /** Opens the menu (screen, else chest); {@code admin}: open on the admin page. */
    boolean open(Player player, CommandMenu menu, boolean admin) {
        try { return panels.open(player, menu.panel(), admin ? "admin" : "") != PanelOpenResult.NONE; }
        catch (RuntimeException failure) {
            plugin.getLogger().log(Level.FINE, "Menu panel not opened: " + menu.panel(), failure);
            chests.open(player, menu, admin ? Boolean.TRUE : null);
            return true;
        }
    }

    /**
     * Sends the action's command lines as the player, after checking again that the menu is available and the player
     * may see the action. Returns the error lang key, or empty when the lines were sent.
     */
    Optional<String> send(Player player, CommandMenu menu, CommandAction action, Map<String, String> values) {
        if (!available(menu)) return Optional.of("cmd.unavailable");
        if (!visible(player, action)) return Optional.of("no-permission");
        Optional<List<String>> lines = menu.lines(action, values, plugin.menuSettings().namespaced());
        if (lines.isEmpty()) return Optional.of("cmd.invalid");
        runLines(player, menu, action, lines.get(), 0);
        return Optional.empty();
    }

    /**
     * Runs the lines from {@code index} on. A {@code wait <ticks>} line pauses (PlotSquared registers its own
     * confirmation a moment after the command, so an answer in the same tick finds nothing to confirm); after a pause
     * the player must still be online and still see the button.
     */
    private void runLines(Player player, CommandMenu menu, CommandAction action, List<String> lines, int index) {
        for (int i = index; i < lines.size(); i++) {
            String line = lines.get(i);
            if (line.startsWith(CommandMenu.WAIT)) {
                int next = i + 1;
                later.run(Long.parseLong(line.substring(CommandMenu.WAIT.length()).trim()), () -> {
                    if (player.isOnline() && available(menu) && visible(player, action)) runLines(player, menu, action, lines, next);
                });
                return;
            }
            if (plugin.menuSettings().logCommands()) plugin.getLogger().info(player.getName() + " ran /" + line + " from the " + menu.plugin() + " menu");
            // false: the server found no such command or the plugin refused it (usage): tell the admin in the console, so a
            // renamed command of a newer plugin version shows up instead of a button that silently does nothing
            boolean accepted;
            try { accepted = runner.run(player, line); }
            catch (RuntimeException failure) {
                // the plugin itself threw (CMI /back into an unloaded world, Heroes' menu on an unsupported server): one
                // console line, and the following lines (a confirmation) are not sent
                Throwable cause = failure.getCause() != null ? failure.getCause() : failure;
                plugin.getLogger().warning("/" + line + " from the " + menu.plugin() + " menu failed inside " + menu.plugin() + ": " + cause);
                return;
            }
            if (!accepted) plugin.getLogger().warning("/" + line + " from the " + menu.plugin() + " menu was not accepted by the server");
        }
    }

    /** {@link #send} for click handlers: an error is shown in chat. */
    void sendOrTell(Player player, CommandMenu menu, CommandAction action, Map<String, String> values) {
        send(player, menu, action, values).ifPresent(key -> lang.send(player, key, "plugin", menu.plugin()));
    }

    /**
     * The label of an option in the player's language: a LIST value as its source shows it (an NPC id as "#12 Bob"),
     * otherwise its translation; options without one (flag names, numbers) as they are.
     */
    String option(CommandSender viewer, CommandAction.Param param, String option) {
        if (param.kind() == CommandAction.Param.Kind.LIST) {
            String label = sources.label(param.source(), option);
            if (!label.equals(option)) return label;
        }
        String key = param.optionKey(option);
        return lang.has(key) ? lang.plain(viewer, key) : option;
    }

    @Override
    public boolean onCommand(CommandSender sender, Command command, String label, String[] args) {
        CommandMenu menu = CommandMenus.byCommand(command.getName());
        if (menu == null) return false;
        if (!(sender instanceof Player player)) { lang.send(sender, "cmd.players-only"); return true; }
        if (!available(menu)) { lang.send(sender, "cmd.unavailable", "plugin", menu.plugin()); return true; }
        if (!view(menu).anyVisible(has(player), pluginEnabled)) { lang.send(sender, "no-permission"); return true; }
        boolean admin = args.length > 0 && args[0].equalsIgnoreCase("admin") && hasPage(player, menu, true);
        open(player, menu, admin);
        return true;
    }

    @Override
    public List<String> onTabComplete(CommandSender sender, Command command, String label, String[] args) {
        CommandMenu menu = CommandMenus.byCommand(command.getName());
        if (menu == null || args.length != 1 || !(sender instanceof Player player)) return List.of();
        return hasPage(player, menu, true) && "admin".startsWith(args[0].toLowerCase(java.util.Locale.ROOT)) ? List.of("admin") : List.of();
    }
}
