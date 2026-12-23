package at.esoren.vystormmenus.deluxemenus;

import Vystorm.vystorm_core.CoreApi;
import Vystorm.vystorm_core.screen.menus.ChestAdapter;
import Vystorm.vystorm_core.screen.menus.MenuSource;
import java.io.File;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.TreeSet;
import org.bukkit.Bukkit;
import org.bukkit.configuration.ConfigurationSection;
import org.bukkit.configuration.file.YamlConfiguration;
import org.bukkit.plugin.Plugin;
import org.bukkit.plugin.java.JavaPlugin;

/** Registers DeluxeMenus's chest menus and the DeluxeMenus command menu with Vystorm Core. */
final class Registration {
    private Registration() {}

    /** DeluxeMenus's menus: the holder class of its menus (and its own navigation names, if any). */
    static final ChestAdapter ADAPTER = ChestAdapter.of("DeluxeMenus", "com.extendedclip.deluxemenus.menu.MenuHolder");

    static void register(JavaPlugin plugin) {
        var screens = CoreApi.api().orElseThrow().gui().screens();
        // chest part first: it owns the add-on's config.yml switch; the command menu then keeps its own command
        screens.chestAdapter(plugin, ADAPTER);
        screens.commandMenu(plugin, Menu.DELUXEMENUS, sources());
    }

    /** The server's DeluxeMenus menus: the keys of gui_menus in its own config.yml (read as a file, no API). */
    static Map<String, MenuSource> sources() {
        return Map.of("deluxemenus-menus", player -> menus());
    }

    static Optional<List<String>> menus() {
        Plugin plugin = Bukkit.getPluginManager().getPlugin("DeluxeMenus");
        if (plugin == null) return Optional.empty();
        File file = new File(plugin.getDataFolder(), "config.yml");
        if (!file.isFile()) return Optional.empty();
        ConfigurationSection section = YamlConfiguration.loadConfiguration(file).getConfigurationSection("gui_menus");
        return section == null ? Optional.empty() : Optional.of(List.copyOf(new TreeSet<>(section.getKeys(false))));
    }
}
