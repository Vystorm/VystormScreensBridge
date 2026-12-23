package at.esoren.vystormmenus.disguises;

import static Vystorm.vystorm_core.screen.menus.CommandAction.Param.choice;
import static Vystorm.vystorm_core.screen.menus.CommandAction.Param.list;
import static Vystorm.vystorm_core.screen.menus.CommandAction.Param.name;
import static Vystorm.vystorm_core.screen.menus.CommandAction.Param.node;
import static Vystorm.vystorm_core.screen.menus.CommandAction.Param.optionalPlayer;
import static Vystorm.vystorm_core.screen.menus.CommandAction.Param.player;
import static Vystorm.vystorm_core.screen.menus.CommandAction.admin;
import static Vystorm.vystorm_core.screen.menus.CommandAction.confirmed;
import static Vystorm.vystorm_core.screen.menus.CommandAction.free;
import static Vystorm.vystorm_core.screen.menus.CommandAction.use;
import static Vystorm.vystorm_core.screen.menus.CommandAction.window;

import Vystorm.vystorm_core.screen.menus.CommandAction;
import Vystorm.vystorm_core.screen.menus.CommandMenu;
import java.util.List;
import org.bukkit.Material;

/**
 * The LibsDisguises menu (facts in COMMANDS-RESEARCH.md). Every button sends LibsDisguises's own command as the player; the
 * permission nodes only decide what is shown, LibsDisguises itself still checks every command.
 */
@SuppressWarnings("unused")
public final class Menu {
    private Menu() {}

    /**
     * Lib's Disguises' own permissions for one disguise command: {@code libsdisguises.<command>.<type>} per type, the
     * wildcard, the categories {@code mob} and {@code vanilla}, or any node below (a server that grants only
     * {@code libsdisguises.disguise.cow}). Its {@code libsdisguises.seecmd.*} nodes are true for everyone (they only show
     * the command in tab completion), so they cannot decide what a player sees.
     */
    private static List<String> disguiseNodes(String command) {
        String base = "libsdisguises." + command;
        return List.of(base + ".*", base + ".mob", base + ".vanilla", base + CommandAction.ANY_BELOW);
    }

    /** A mob entry shows when the player may use that type: its own node, the wildcard, or the mob/vanilla category. */
    private static CommandAction.Param mob(String command) {
        String base = "libsdisguises." + command;
        return list("mob", "mobs", base + ".{value}|" + base + ".*|" + base + ".mob|" + base + ".vanilla");
    }

    /**
     * Lib's Disguises 26.11 (no disguise picker of its own; checked on the real plugin with PacketEvents 2.15.1, Paper
     * 26.3; it refuses 26.4): the mob list comes from Bukkit's living entity types, each entry shown only with Lib's
     * Disguises' node for that type. Viewing the own disguise and the notify bar are free in Lib's Disguises.
     */
    public static final CommandMenu DISGUISES = new CommandMenu("LibsDisguises", "disguises", "libsdisguises", "disguisemenu", Material.CARVED_PUMPKIN, "CHARACTER", List.of(
            new CommandAction("disguise", Material.ZOMBIE_HEAD, false, disguiseNodes("disguise"), List.of("disguise {mob}"), List.of(mob("disguise")), false),
            new CommandAction("asplayer", Material.PLAYER_HEAD, false,
                    List.of("libsdisguises.disguise.player", "libsdisguises.disguise.*", "libsdisguises.disguise.vanilla"),
                    List.of("disguise player {player}"), List.of(player("player")), false),
            use("undisguise", Material.MILK_BUCKET, "libsdisguises.undisguise", "undisguise"),
            new CommandAction("entity", Material.LEAD, false, disguiseNodes("disguiseentity"), List.of("disguiseentity {mob}"), List.of(mob("disguiseentity")), false),
            use("clone", Material.PAINTING, "libsdisguises.disguiseclone", "disguiseclone"),
            use("copy", Material.PAPER, "libsdisguises.copydisguise", "copydisguise"),
            free("viewself", Material.ENDER_EYE, "disguiseviewself"),
            free("viewbar", Material.NAME_TAG, "disguiseviewbar"),
            admin("other", Material.ARMOR_STAND, disguiseNodes("disguiseplayer"), "disguiseplayer {player} {mob}", player("player"), mob("disguiseplayer")),
            admin("undisguiseother", Material.SKELETON_SKULL, List.of("libsdisguises.undisguiseplayer"), "undisguiseplayer {player}", player("player")),
            admin("undisguiseentity", Material.BUCKET, List.of("libsdisguises.undisguiseentity"), "undisguiseentity"),
            admin("radius", Material.CREEPER_HEAD, disguiseNodes("disguiseradius"), "disguiseradius {radius} {mob}",
                    choice("radius", "5", "10", "20"), mob("disguiseradius")),
            confirmed(admin("undisguiseradius", Material.WITHER_SKELETON_SKULL, List.of("libsdisguises.undisguiseradius"), "undisguiseradius {radius}",
                    choice("radius", "5", "10", "20"))),
            admin("reload", Material.REPEATER, List.of("libsdisguises.reload"), "libsdisguises reload")));
}
