package at.esoren.vystormmenus.crazyauctions;

import Vystorm.vystorm_core.CoreApi;
import Vystorm.vystorm_core.screen.menus.ChestAdapter;
import Vystorm.vystorm_core.screen.menus.MenuSource;
import java.util.Map;
import org.bukkit.plugin.java.JavaPlugin;

/** Registers CrazyAuctions's chest menus and the CrazyAuctions command menu with Vystorm Core. */
final class Registration {
    private Registration() {}

    /**
     * CrazyAuctions's menus. Release 1.7.0 opens every window with a null holder (createInventory(null, ...)), so no
     * holder class is named: every container window CrazyAuctions opens counts (newer builds with an AuctionMenu holder too).
     */
    static final ChestAdapter ADAPTER = ChestAdapter.of("CrazyAuctions");

    static void register(JavaPlugin plugin) {
        var screens = CoreApi.api().orElseThrow().gui().screens();
        // chest part first: it owns the add-on's config.yml switch; the command menu then keeps its own command
        screens.chestAdapter(plugin, ADAPTER);
        screens.commandMenu(plugin, Menu.CRAZYAUCTIONS, sources());
    }

    static Map<String, MenuSource> sources() { return Map.of(); }
}
