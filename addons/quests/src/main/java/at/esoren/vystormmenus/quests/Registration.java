package at.esoren.vystormmenus.quests;

import Vystorm.vystorm_core.CoreApi;
import Vystorm.vystorm_core.screen.menus.ChestAdapter;
import org.bukkit.plugin.java.JavaPlugin;

/** Registers Quests's chest menus with Vystorm Core. */
final class Registration {
    private Registration() {}

    /** Quests's menus: it has no holder class of its own, so every container menu it opens counts. */
    static final ChestAdapter ADAPTER = ChestAdapter.of("Quests");

    static void register(JavaPlugin plugin) {
        CoreApi.api().orElseThrow().gui().screens().chestAdapter(plugin, ADAPTER);
    }
}
