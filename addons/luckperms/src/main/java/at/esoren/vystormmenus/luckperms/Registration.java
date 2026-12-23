package at.esoren.vystormmenus.luckperms;

import Vystorm.vystorm_core.CoreApi;
import Vystorm.vystorm_core.screen.menus.MenuSource;
import java.util.List;
import java.util.Map;
import org.bukkit.plugin.java.JavaPlugin;

/** Registers the LuckPerms menu with Vystorm Core, with its live lists. */
final class Registration {
    private Registration() {}

    static void register(JavaPlugin plugin) {
        CoreApi.api().orElseThrow().gui().screens().commandMenu(plugin, Menu.LUCKPERMS, sources());
    }

    /** Live options of the menu's lists (Core has worlds and mobs itself). */
    static Map<String, MenuSource> sources() {
        return Map.of("groups", player -> LuckPermsLink.groups().map(Registration::sorted));
    }

    static List<String> sorted(List<String> values) {
        java.util.TreeSet<String> set = new java.util.TreeSet<>(String.CASE_INSENSITIVE_ORDER);
        for (String value : values) if (value != null && !value.isBlank()) set.add(value);
        return List.copyOf(set);
    }
}
