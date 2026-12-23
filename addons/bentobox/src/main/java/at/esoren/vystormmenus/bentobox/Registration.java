package at.esoren.vystormmenus.bentobox;

import Vystorm.vystorm_core.CoreApi;
import Vystorm.vystorm_core.screen.menus.ChestAdapter;
import Vystorm.vystorm_core.screen.menus.MenuSource;
import java.util.Map;
import org.bukkit.plugin.java.JavaPlugin;

/** Registers BentoBox's chest menus and the BentoBox command menu with Vystorm Core. */
final class Registration {
    private Registration() {}

    /** BentoBox's menus: the holder class of its menus (and its own navigation names, if any). */
    static final ChestAdapter ADAPTER = ChestAdapter.of("BentoBox");

    static void register(JavaPlugin plugin) {
        var screens = CoreApi.api().orElseThrow().gui().screens();
        // chest part first: it owns the add-on's config.yml switch; the command menu then keeps its own command
        screens.chestAdapter(plugin, ADAPTER);
        screens.commandMenu(plugin, Menu.BENTOBOX, sources());
    }

    static Map<String, MenuSource> sources() { return Map.of(); }
}
