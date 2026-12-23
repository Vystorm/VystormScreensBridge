package at.esoren.vystormmenus.citizens;

import Vystorm.vystorm_core.CoreApi;
import Vystorm.vystorm_core.screen.menus.MenuSource;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import org.bukkit.entity.Player;
import org.bukkit.plugin.java.JavaPlugin;

/** Registers the Citizens menu with Vystorm Core, with its live lists. */
final class Registration {
    private Registration() {}

    static void register(JavaPlugin plugin) {
        CoreApi.api().orElseThrow().gui().screens().commandMenu(plugin, Menu.CITIZENS, sources());
    }

    /** Live options of the menu's lists (Core has worlds and mobs itself). */
    static Map<String, MenuSource> sources() {
        return Map.of("npcs", new MenuSource() {
            @Override public Optional<List<String>> values(Player player) { return CitizensLink.ids().map(Registration::numeric); }
            @Override public String label(String value) { return CitizensLink.label(value); }
        });
    }

    /** NPC ids in numeric order. */
    static List<String> numeric(List<String> values) {
        List<String> list = new java.util.ArrayList<>(values);
        list.sort(java.util.Comparator.comparingLong(v -> { try { return Long.parseLong(v); } catch (NumberFormatException e) { return Long.MAX_VALUE; } }));
        return List.copyOf(list);
    }
}
