package at.esoren.vystormbridge;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import org.bukkit.configuration.ConfigurationSection;

/** config.yml as values. Pure: read once per load or reload. */
record Settings(Map<String, Boolean> plugins, Map<String, List<String>> excludeTitles, boolean otherPlugins,
                List<String> otherExcludeTitles, List<String> alwaysChest, boolean learnStorage, boolean logDecisions,
                boolean chestForInputWindows, List<String> inputWindowTitles) {

    static final List<String> DEFAULT_ALWAYS_CHEST = List.of("PlayerVaults", "PlayerVaultsX", "Shopkeepers", "AxVaults",
            "Backpacks", "MinePacks", "InvSeePlusPlus", "OpenInv");

    /**
     * Title parts of windows where players put items in from their own inventory (EssentialsX /disposal, CMI dispose,
     * ender chest and invsee windows, kit editors, backpacks, "sell item" windows). Matched in every plugin.
     */
    static final List<String> DEFAULT_INPUT_TITLES = List.of("disposal", "dispose", "trash", "garbage", "ender chest",
            "enderchest", "invsee", "kit editor", "kiteditor", "edit kit", "kit edit", "create kit", "backpack", "sell item");

    static Settings read(ConfigurationSection config) {
        Map<String, Boolean> plugins = new LinkedHashMap<>();
        Map<String, List<String>> titles = new LinkedHashMap<>();
        for (Adapter adapter : Adapter.BUILT_IN) {
            plugins.put(adapter.plugin(), config.getBoolean(adapter.configPath() + ".enabled", true));
            titles.put(adapter.plugin(), lower(config.getStringList(adapter.configPath() + ".exclude-titles")));
        }
        List<String> always = config.isList("always-chest") ? config.getStringList("always-chest") : DEFAULT_ALWAYS_CHEST;
        return new Settings(plugins, titles, config.getBoolean("other-plugins.enabled", true),
                lower(config.getStringList("other-plugins.exclude-titles")), List.copyOf(always),
                config.getBoolean("learn-storage-menus", true), config.getBoolean("log-decisions", false),
                config.getBoolean("chest-for-input-windows", true),
                lower(config.isList("input-window-titles") ? config.getStringList("input-window-titles") : DEFAULT_INPUT_TITLES));
    }

    private static List<String> lower(List<String> values) {
        List<String> result = new ArrayList<>();
        for (String value : values) if (value != null && !value.isBlank()) result.add(value.toLowerCase(Locale.ROOT).trim());
        return List.copyOf(result);
    }

    boolean enabled(Adapter adapter) { return plugins.getOrDefault(adapter.plugin(), true); }

    boolean alwaysChest(String owner) {
        for (String name : alwaysChest) if (name.equalsIgnoreCase(owner)) return true;
        return false;
    }

    /** A title part from the list counts when the plain title contains it (case ignored). */
    static boolean titleListed(List<String> parts, String plainTitle) {
        String title = plainTitle == null ? "" : plainTitle.toLowerCase(Locale.ROOT);
        for (String part : parts) if (title.contains(part)) return true;
        return false;
    }
}
