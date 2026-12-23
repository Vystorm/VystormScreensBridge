package at.esoren.vystormmenus.essentials;

import Vystorm.vystorm_core.CoreApi;
import Vystorm.vystorm_core.screen.menus.MenuSource;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import org.bukkit.Bukkit;
import org.bukkit.plugin.Plugin;
import org.bukkit.plugin.java.JavaPlugin;

/** Registers the Essentials menu with Vystorm Core, with its live lists. */
final class Registration {
    private Registration() {}

    static void register(JavaPlugin plugin) {
        CoreApi.api().orElseThrow().gui().screens().commandMenu(plugin, Menu.ESSENTIALS, sources());
    }

    /** Live options of the menu's lists (Core has worlds and mobs itself). */
    static Map<String, MenuSource> sources() {
        return Map.of(
                "homes", player -> essentials().flatMap(p -> EssentialsLink.homes(p, player)).map(Registration::sorted),
                "warps", player -> essentials().flatMap(p -> EssentialsLink.warps(p)).map(Registration::sorted),
                "kits", player -> essentials().flatMap(p -> EssentialsLink.kits(p)).map(Registration::sorted));
    }

    private static Optional<Plugin> essentials() {
        Plugin plugin = Bukkit.getPluginManager().getPlugin("Essentials");
        return plugin != null && plugin.isEnabled() ? Optional.of(plugin) : Optional.empty();
    }

    static List<String> sorted(List<String> values) {
        java.util.TreeSet<String> set = new java.util.TreeSet<>(String.CASE_INSENSITIVE_ORDER);
        for (String value : values) if (value != null && !value.isBlank()) set.add(value);
        return List.copyOf(set);
    }
}
