package at.esoren.vystormmenus.worldguard;

import com.sk89q.worldedit.bukkit.BukkitAdapter;
import com.sk89q.worldguard.WorldGuard;
import com.sk89q.worldguard.protection.managers.RegionManager;
import com.sk89q.worldguard.protection.regions.ProtectedRegion;
import java.util.ArrayList;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Optional;
import java.util.Set;
import java.util.UUID;
import org.bukkit.Location;
import org.bukkit.entity.Player;

/**
 * WorldGuard 7 public API (com.sk89q.worldguard:worldguard-core/-bukkit, compile time only). Loaded only when WorldGuard
 * is enabled. The regions of the player's world: the ones at the player's position first, then (sorted) all regions
 * for players with {@code worldguard.region.list}, else only the regions they own or are a member of.
 */
final class WorldGuardLink {
    private WorldGuardLink() {}

    static Optional<List<String>> regions(Player player) {
        RegionManager manager = WorldGuard.getInstance().getPlatform().getRegionContainer().get(BukkitAdapter.adapt(player.getWorld()));
        if (manager == null) return Optional.empty();
        Set<String> result = new LinkedHashSet<>();
        Location at = player.getLocation();
        List<String> here = new ArrayList<>();
        for (ProtectedRegion region : manager.getApplicableRegions(BukkitAdapter.asBlockVector(at)).getRegions()) here.add(region.getId());
        here.sort(String.CASE_INSENSITIVE_ORDER);
        result.addAll(here);
        boolean all = player.hasPermission("worldguard.region.list");
        UUID id = player.getUniqueId();
        List<String> rest = new ArrayList<>();
        for (ProtectedRegion region : manager.getRegions().values()) {
            if (ProtectedRegion.GLOBAL_REGION.equals(region.getId())) continue;
            if (all || region.getOwners().contains(id) || region.getMembers().contains(id)) rest.add(region.getId());
        }
        rest.sort(String.CASE_INSENSITIVE_ORDER);
        result.addAll(rest);
        return Optional.of(List.copyOf(result));
    }
}
