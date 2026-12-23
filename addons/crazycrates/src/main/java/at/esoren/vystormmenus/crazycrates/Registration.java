package at.esoren.vystormmenus.crazycrates;

import Vystorm.vystorm_core.CoreApi;
import Vystorm.vystorm_core.screen.menus.ChestAdapter;
import Vystorm.vystorm_core.screen.menus.MenuSource;
import java.io.File;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.TreeSet;
import org.bukkit.Bukkit;
import org.bukkit.plugin.Plugin;
import org.bukkit.plugin.java.JavaPlugin;

/** Registers CrazyCrates's chest menus and the CrazyCrates command menu with Vystorm Core. */
final class Registration {
    private Registration() {}

    /** CrazyCrates's menus: the holder class of its menus (and its own navigation names, if any). */
    static final ChestAdapter ADAPTER = ChestAdapter.of("CrazyCrates", "com.badbones69.crazycrates.paper.api.builders.InventoryBuilder")
            .navigation("back", "menu", "crate menu", "back to menu");

    static void register(JavaPlugin plugin) {
        var screens = CoreApi.api().orElseThrow().gui().screens();
        // chest part first: it owns the add-on's config.yml switch; the command menu then keeps its own command
        screens.chestAdapter(plugin, ADAPTER);
        screens.commandMenu(plugin, Menu.CRAZYCRATES, sources());
    }

    /** The crate names: the .yml files in CrazyCrates' crates folder. */
    static Map<String, MenuSource> sources() {
        return Map.of("crazycrates-crates", player -> crates());
    }

    static Optional<List<String>> crates() {
        Plugin plugin = Bukkit.getPluginManager().getPlugin("CrazyCrates");
        if (plugin == null) return Optional.empty();
        File[] files = new File(plugin.getDataFolder(), "crates").listFiles((dir, name) -> name.endsWith(".yml"));
        if (files == null) return Optional.empty();
        TreeSet<String> names = new TreeSet<>(String.CASE_INSENSITIVE_ORDER);
        for (File file : files) names.add(file.getName().substring(0, file.getName().length() - 4));
        return Optional.of(List.copyOf(names));
    }
}
