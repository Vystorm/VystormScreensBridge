package at.esoren.vystormbridge;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.TreeSet;
import java.util.function.Function;
import java.util.logging.Level;
import java.util.logging.Logger;
import org.bukkit.Bukkit;
import org.bukkit.World;
import org.bukkit.entity.EntityType;
import org.bukkit.entity.Player;
import org.bukkit.plugin.Plugin;

/**
 * Live options for LIST params (homes, warps, kits, regions, groups, worlds, NPCs, mobs, mcMMO skills, Towny toggles). Empty means "not available here" (the
 * plugin is missing, its API changed, or it failed): the menu then lets the player type the name instead.
 *
 * <p>Classes that name a plugin's API types ({@link EssentialsLink}, {@link WorldGuardLink}, {@link LuckPermsLink}) are
 * only touched after that plugin is found enabled, so a server without it never loads them.
 */
interface Sources {
    int MAX = 200;

    Optional<List<String>> values(String source, Player player);

    /** How a value of {@code source} is shown (an NPC id as "#12 Bob"); the value itself by default. */
    default String label(String source, String value) { return value; }

    /** The real sources of a running server. */
    static Sources live(Logger log) {
        return new Sources() {
            @Override public Optional<List<String>> values(String source, Player player) {
                try {
                    return switch (source) {
                        case "worlds" -> Optional.of(sorted(Bukkit.getWorlds().stream().map(World::getName).toList()));
                        case "homes" -> enabled("Essentials").flatMap(p -> EssentialsLink.homes(p, player)).map(Sources::sorted);
                        case "warps" -> enabled("Essentials").flatMap(EssentialsLink::warps).map(Sources::sorted);
                        case "kits" -> enabled("Essentials").flatMap(EssentialsLink::kits).map(Sources::sorted);
                        case "regions" -> enabled("WorldGuard").flatMap(p -> WorldGuardLink.regions(player)).map(Sources::capped);
                        case "groups" -> enabled("LuckPerms").flatMap(p -> LuckPermsLink.groups()).map(Sources::sorted);
                        case "npcs" -> enabled("Citizens").flatMap(p -> CitizensLink.ids()).map(Sources::numeric);
                        case "mobs" -> Optional.of(mobs());
                        case "mcmmo-skills" -> Optional.of(CommandMenus.MCMMO_SKILLS);
                        case "towny-town-toggles" -> Optional.of(CommandMenus.TOWNY_TOWN_TOGGLES);
                        case "towny-resident-toggles" -> Optional.of(CommandMenus.TOWNY_RESIDENT_TOGGLES);
                        default -> Optional.empty();
                    };
                } catch (RuntimeException | LinkageError failure) {
                    log.log(Level.FINE, "Source " + source + " not available", failure);
                    return Optional.empty();
                }
            }

            @Override public String label(String source, String value) {
                if (!source.equals("npcs") || enabled("Citizens").isEmpty()) return value;
                try { return CitizensLink.label(value); }
                catch (RuntimeException | LinkageError failure) { return value; }
            }
        };
    }

    /** Living, spawnable entity types except the player, as their lower-case names (disguises, NPC types). */
    static List<String> mobs() {
        List<String> names = new ArrayList<>();
        for (EntityType type : EntityType.values()) {
            if (type == EntityType.PLAYER || type == EntityType.UNKNOWN || !type.isAlive() || !type.isSpawnable()) continue;
            names.add(type.name().toLowerCase(java.util.Locale.ROOT));
        }
        return sorted(names);
    }

    /** Numbers in numeric order (NPC ids), capped. */
    static List<String> numeric(java.util.Collection<String> values) {
        List<String> list = new ArrayList<>(values);
        list.sort(java.util.Comparator.comparingLong(v -> { try { return Long.parseLong(v); } catch (NumberFormatException e) { return Long.MAX_VALUE; } }));
        return capped(list);
    }

    private static Optional<Plugin> enabled(String name) {
        Plugin plugin = Bukkit.getPluginManager().getPlugin(name);
        return plugin != null && plugin.isEnabled() ? Optional.of(plugin) : Optional.empty();
    }

    static List<String> sorted(java.util.Collection<String> values) {
        TreeSet<String> set = new TreeSet<>(String.CASE_INSENSITIVE_ORDER);
        for (String value : values) if (value != null && !value.isBlank()) set.add(value);
        return capped(new ArrayList<>(set));
    }

    static List<String> capped(List<String> values) {
        return List.copyOf(values.size() > MAX ? values.subList(0, MAX) : values);
    }

    /** Static options for tests. */
    static Sources of(Function<String, List<String>> values) {
        return (source, player) -> Optional.ofNullable(values.apply(source));
    }
}
