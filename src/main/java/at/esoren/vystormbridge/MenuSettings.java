package at.esoren.vystormbridge;

import java.util.LinkedHashMap;
import java.util.Map;
import org.bukkit.configuration.ConfigurationSection;

/**
 * The command-menus part of config.yml. Pure: read once per load or reload. Every menu is on by default, and so are
 * the buttons that open a plugin's own window ({@code command-menus.own-windows}).
 */
record MenuSettings(Map<String, Boolean> menus, boolean namespaced, boolean logCommands, boolean ownWindows) {
    static final String OWN_WINDOWS = "command-menus.own-windows";

    static MenuSettings read(ConfigurationSection config) {
        Map<String, Boolean> menus = new LinkedHashMap<>();
        for (CommandMenu menu : CommandMenus.BUILT_IN) menus.put(menu.plugin(), config.getBoolean(menu.configPath() + ".enabled", true));
        return new MenuSettings(Map.copyOf(menus), config.getBoolean("command-menus.namespaced-commands", true),
                config.getBoolean("command-menus.log-commands", false), config.getBoolean(OWN_WINDOWS, true));
    }

    boolean enabled(CommandMenu menu) { return menus.getOrDefault(menu.plugin(), true); }

    /** The action is shown under these settings: own-window buttons only while {@code own-windows} is on. */
    boolean shows(CommandAction action) { return ownWindows || !action.window(); }
}
