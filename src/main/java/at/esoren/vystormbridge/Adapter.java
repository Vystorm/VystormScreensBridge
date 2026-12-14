package at.esoren.vystormbridge;

import java.util.List;
import java.util.Locale;

/**
 * A supported plugin: its name as in its plugin.yml and the holder classes of its menus (taken from its source; see
 * RESEARCH.md). An empty holder list means the plugin's menus have no holder of their own (it tracks open menus per
 * player), so every container menu it opens counts.
 */
record Adapter(String plugin, String key, List<String> holders) {
    Adapter {
        holders = List.copyOf(holders);
    }

    /** The built-in adapters, in the order they are shown. */
    static final List<Adapter> BUILT_IN = List.of(
            new Adapter("DeluxeMenus", "deluxemenus", List.of("com.extendedclip.deluxemenus.menu.MenuHolder")),
            new Adapter("Quests", "quests", List.of()),
            new Adapter("CrazyAuctions", "crazyauctions", List.of("com.badbones69.crazyauctions.controllers.AuctionMenu")),
            new Adapter("BentoBox", "bentobox", List.of()),
            new Adapter("CrazyCrates", "crazycrates", List.of("com.badbones69.crazycrates.paper.api.builders.InventoryBuilder")));

    boolean owns(String owner) { return plugin.equalsIgnoreCase(owner); }

    /** True when a menu of {@code owner} whose holder type chain is {@code chain} is one of this plugin's menus. */
    boolean matches(String owner, List<String> chain) {
        if (!owns(owner)) return false;
        if (holders.isEmpty()) return true;
        for (String type : chain) if (holders.contains(type)) return true;
        return false;
    }

    static Adapter of(String owner) {
        for (Adapter adapter : BUILT_IN) if (adapter.owns(owner)) return adapter;
        return null;
    }

    String configPath() { return "plugins." + plugin; }

    String langKey() { return key.toLowerCase(Locale.ROOT); }
}
