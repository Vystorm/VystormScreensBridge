package at.esoren.vystormmenus.coreprotect;

import Vystorm.vystorm_core.CoreApi;
import Vystorm.vystorm_core.screen.menus.MenuSource;
import java.util.List;
import java.util.Map;
import org.bukkit.plugin.java.JavaPlugin;

/** Registers the CoreProtect menu with Vystorm Core. */
final class Registration {
    private Registration() {}

    static void register(JavaPlugin plugin) {
        CoreApi.api().orElseThrow().gui().screens().commandMenu(plugin, Menu.COREPROTECT, sources());
    }

    /** Live options of the menu's lists (Core has worlds and mobs itself). */
    static Map<String, MenuSource> sources() {
        return Map.of();
    }
}
