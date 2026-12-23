package at.esoren.vystormmenus.towny;

import Vystorm.vystorm_core.CoreApi;
import Vystorm.vystorm_core.screen.menus.MenuSource;
import java.util.List;
import java.util.Map;
import org.bukkit.plugin.java.JavaPlugin;

/** Registers the Towny menu with Vystorm Core, with its live lists. */
final class Registration {
    private Registration() {}

    static void register(JavaPlugin plugin) {
        CoreApi.api().orElseThrow().gui().screens().commandMenu(plugin, Menu.TOWNY, sources());
    }

    /** Live options of the menu's lists (Core has worlds and mobs itself). */
    static Map<String, MenuSource> sources() {
        return Map.of("towny-town-toggles", MenuSource.of(Menu.TOWNY_TOWN_TOGGLES), "towny-resident-toggles", MenuSource.of(Menu.TOWNY_RESIDENT_TOGGLES));
    }
}
