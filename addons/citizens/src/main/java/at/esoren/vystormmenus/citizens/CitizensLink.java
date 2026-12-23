package at.esoren.vystormmenus.citizens;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import net.citizensnpcs.api.CitizensAPI;
import net.citizensnpcs.api.npc.NPC;
import org.bukkit.ChatColor;

/** Citizens public API (net.citizensnpcs:citizensapi, compile time only). Loaded only when Citizens is enabled. */
final class CitizensLink {
    private CitizensLink() {}

    /** The ids of the NPCs in Citizens' main registry ({@code /npc select <id>}). */
    static Optional<List<String>> ids() {
        List<String> ids = new ArrayList<>();
        for (NPC npc : CitizensAPI.getNPCRegistry()) ids.add(Integer.toString(npc.getId()));
        return Optional.of(ids);
    }

    /** "#12 Bob" for an NPC id; the id alone when it is gone. */
    static String label(String id) {
        try {
            NPC npc = CitizensAPI.getNPCRegistry().getById(Integer.parseInt(id));
            if (npc == null) return "#" + id;
            String name = ChatColor.stripColor(npc.getName());
            return "#" + id + (name == null || name.isBlank() ? "" : " " + name);
        } catch (NumberFormatException failure) {
            return id;
        }
    }
}
