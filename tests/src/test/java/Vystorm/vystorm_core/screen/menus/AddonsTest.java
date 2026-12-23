package Vystorm.vystorm_core.screen.menus;

import static org.junit.jupiter.api.Assertions.*;

import java.io.File;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.TreeSet;
import java.util.stream.Collectors;
import java.util.stream.Stream;
import org.bukkit.configuration.file.YamlConfiguration;
import org.junit.jupiter.api.Test;

/**
 * One small plugin per target: every module's plugin.yml, config.yml and registration match its target, and the
 * lists its menu asks for are registered.
 */
class AddonsTest {
    static final String MARKER = "vystorm-menus-addon.yml";
    static final Map<String, String> CHEST_TARGETS = Map.of("deluxemenus", "DeluxeMenus", "quests", "Quests",
            "crazyauctions", "CrazyAuctions", "bentobox", "BentoBox", "crazycrates", "CrazyCrates");

    static Path root() { return Path.of(System.getProperty("repo.root", "..")); }

    static YamlConfiguration resource(String key, String file) {
        File f = root().resolve("addons/" + key + "/src/main/resources/" + file).toFile();
        assertTrue(f.isFile(), f.toString());
        return YamlConfiguration.loadConfiguration(f);
    }

    static Object registration(String key, String member) throws Exception {
        Class<?> type = Class.forName("at.esoren.vystormmenus." + key + ".Registration");
        if (member.endsWith("()")) {
            Method method = type.getDeclaredMethod(member.substring(0, member.length() - 2));
            method.setAccessible(true);
            return method.invoke(null);
        }
        Field field = type.getDeclaredField(member);
        field.setAccessible(true);
        return field.get(null);
    }

    @Test void givenTheModules_whenListed_thenOnePerChestTargetAndCommandMenu() throws Exception {
        Set<String> modules;
        try (Stream<Path> dirs = Files.list(root().resolve("addons"))) {
            modules = dirs.filter(p -> Files.isRegularFile(p.resolve("src/main/resources/" + MARKER))).map(p -> p.getFileName().toString())
                    .collect(Collectors.toCollection(TreeSet::new));
        }
        Set<String> expected = new TreeSet<>(CHEST_TARGETS.keySet());
        for (CommandMenu menu : CommandMenus.BUILT_IN) expected.add(menu.key());
        assertEquals(expected, modules);
        assertEquals(Set.of("deluxemenus", "crazyauctions", "bentobox", "crazycrates"),
                CommandMenus.BUILT_IN.stream().map(CommandMenu::key).filter(CHEST_TARGETS::containsKey).collect(Collectors.toSet()),
                "chest add-ons that also have a command menu (round 8)");
        assertFalse(Files.exists(root().resolve("base")) || Files.exists(root().resolve("common")), "no base plugin, no shared jar code");
    }

    @Test void givenEveryModule_whenItsFilesRead_thenPluginYmlConfigAndRegistrationMatchItsTarget() throws Exception {
        Set<String> names = new TreeSet<>();
        for (String key : CHEST_TARGETS.keySet()) {
            YamlConfiguration marker = resource(key, MARKER);
            assertEquals("chest", marker.getString("kind"), key);
            String target = CHEST_TARGETS.get(key);
            assertEquals(target, marker.getString("target"));
            YamlConfiguration plugin = common(key, target, names);
            assertTrue(plugin.isConfigurationSection("commands." + key + "screens"), key);
            ChestAdapter adapter = (ChestAdapter) registration(key, "ADAPTER");
            assertEquals(target, adapter.plugin());
            Settings settings = Settings.addon(resource(key, "config.yml"), adapter);
            assertTrue(settings.enabled(adapter));
            assertEquals(Settings.DEFAULT_INPUT_TITLES, settings.inputWindowTitles(), key);
            assertTrue(settings.formatText() && settings.tooltipDetails() && settings.learnStorage() && settings.chestForInputWindows());
            assertFalse(settings.logDecisions());
        }
        for (CommandMenu menu : CommandMenus.BUILT_IN) {
            String key = menu.key();
            boolean alsoChest = CHEST_TARGETS.containsKey(key);
            YamlConfiguration marker = resource(key, MARKER);
            assertEquals(alsoChest ? "chest" : "command", marker.getString("kind"), key);
            assertEquals(menu.plugin(), marker.getString("target"));
            YamlConfiguration plugin = alsoChest ? resource(key, "plugin.yml") : common(key, menu.plugin(), names);
            assertEquals(alsoChest ? Set.of(key + "screens", menu.command()) : Set.of(menu.command()), plugin.getConfigurationSection("commands").getKeys(false), key);
            boolean admin = menu.actions().stream().anyMatch(CommandAction::admin) && menu.actions().stream().anyMatch(a -> !a.admin());
            assertEquals(admin, plugin.getString("commands." + menu.command() + ".usage").contains("[admin]"), key);
            YamlConfiguration config = resource(key, "config.yml");
            boolean windows = menu.actions().stream().anyMatch(CommandAction::window);
            assertEquals(windows, config.isSet("own-windows"), "own-windows only where the plugin has own windows: " + key);
            MenuSettings settings = MenuSettings.addon(config, menu);
            assertTrue(settings.enabled(menu) && settings.namespaced() && settings.ownWindows());
            assertFalse(settings.logCommands());
            // every list the menu asks for is Core's (worlds, mobs) or registered by the add-on
            @SuppressWarnings("unchecked") Map<String, MenuSource> sources = (Map<String, MenuSource>) registration(key, "sources()");
            for (CommandAction action : menu.actions()) for (CommandAction.Param param : action.params())
                if (param.kind() == CommandAction.Param.Kind.LIST && !Set.of("worlds", "mobs").contains(param.source()))
                    assertTrue(sources.containsKey(param.source()), key + " source " + param.source());
        }
        assertEquals(CHEST_TARGETS.size() + CommandMenus.BUILT_IN.size() - 4, names.size(), "unique plugin names (four chest add-ons also have a menu)");
    }

    private static YamlConfiguration common(String key, String target, Set<String> names) {
        YamlConfiguration plugin = resource(key, "plugin.yml");
        String name = plugin.getString("name");
        assertTrue(name.matches("VystormMenus-[A-Za-z]+"), name);
        names.add(name);
        assertEquals("at.esoren.vystormmenus." + key + ".AddonPlugin", plugin.getString("main"), key);
        try { assertTrue(org.bukkit.plugin.java.JavaPlugin.class.isAssignableFrom(Class.forName(plugin.getString("main"), false, AddonsTest.class.getClassLoader())), key); }
        catch (ClassNotFoundException missing) { fail("main class missing: " + key); }
        assertEquals(List.of("vystorm_core"), plugin.getStringList("depend"), "the target is no hard depend, so a missing one gives one clear line: " + key);
        assertTrue(plugin.getStringList("softdepend").contains(target), key);
        assertTrue(plugin.getString("description").contains("Vystorm Core 0.90.0"), key);
        assertTrue(resource(key, "config.yml").getBoolean("enabled", false), key);
        return plugin;
    }
}
