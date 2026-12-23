package at.esoren.vystormmenus.essentials;

import com.earth2me.essentials.IEssentials;
import java.util.List;
import java.util.Optional;
import org.bukkit.entity.Player;
import org.bukkit.plugin.Plugin;

/** EssentialsX public API (net.essentialsx:EssentialsX, compile time only). Loaded only when Essentials is enabled. */
final class EssentialsLink {
    private EssentialsLink() {}

    private static Optional<IEssentials> api(Plugin plugin) {
        return plugin instanceof IEssentials essentials ? Optional.of(essentials) : Optional.empty();
    }

    static Optional<List<String>> homes(Plugin plugin, Player player) {
        return api(plugin).map(ess -> ess.getUser(player)).map(user -> List.copyOf(user.getHomes()));
    }

    static Optional<List<String>> warps(Plugin plugin) {
        return api(plugin).map(ess -> List.copyOf(ess.getWarps().getList()));
    }

    static Optional<List<String>> kits(Plugin plugin) {
        return api(plugin).map(ess -> List.copyOf(ess.getKits().getKitKeys()));
    }
}
