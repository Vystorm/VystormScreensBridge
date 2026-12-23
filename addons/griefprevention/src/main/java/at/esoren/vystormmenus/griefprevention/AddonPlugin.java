package at.esoren.vystormmenus.griefprevention;

import org.bukkit.Bukkit;
import org.bukkit.plugin.java.JavaPlugin;

/**
 * Vystorm Menus for GriefPrevention. Vystorm Core 0.90.0 or newer does all the work (menu bridge, config, migration, admin
 * command); this plugin only tells Core what it knows about GriefPrevention ({@link Registration}). Without GriefPrevention Core
 * switches it off with one console line.
 */
public final class AddonPlugin extends JavaPlugin {
    /** The first Core with the menu add-on API (capability {@code menu-addons}). */
    static final String CORE = "0.90.0";

    @Override
    public void onEnable() {
        if (!coreReady()) {
            getLogger().warning(getName() + " needs Vystorm Core " + CORE + " or newer. It stays off until Vystorm Core is updated.");
            Bukkit.getPluginManager().disablePlugin(this);
            return;
        }
        // its own class: it names Core 0.90.0 types, which an older Core does not have
        Registration.register(this);
    }

    private static boolean coreReady() {
        try { return Vystorm.vystorm_core.CoreApi.atLeast(CORE) && Vystorm.vystorm_core.CoreApi.has("menu-addons"); }
        catch (LinkageError olderCore) { return false; }
    }
}
