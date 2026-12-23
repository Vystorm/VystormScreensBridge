package at.esoren.vystormmenus.bentobox;

import static Vystorm.vystorm_core.screen.menus.CommandAction.Param.choice;
import static Vystorm.vystorm_core.screen.menus.CommandAction.Param.list;
import static Vystorm.vystorm_core.screen.menus.CommandAction.Param.player;
import static Vystorm.vystorm_core.screen.menus.CommandAction.admin;
import static Vystorm.vystorm_core.screen.menus.CommandAction.free;
import static Vystorm.vystorm_core.screen.menus.CommandAction.use;
import static Vystorm.vystorm_core.screen.menus.CommandAction.window;

import Vystorm.vystorm_core.screen.menus.CommandAction;
import Vystorm.vystorm_core.screen.menus.CommandMenu;
import java.util.List;
import org.bukkit.Material;

/**
 * The island menu for BentoBox with its BSkyBlock game mode (round 8): {@code /island} and {@code /bsbadmin} with the
 * {@code bskyblock.} permission prefix, plus BentoBox' own admin commands. BentoBox registers the game mode commands
 * itself, so they are sent without a prefix (empty namespace). Reset, leaving the team and deleting an island ask
 * BentoBox' own "type it again" question: the button sends the command a second time half a second after our
 * confirmation. Other game modes (AcidIsland, CaveBlock ...) use other command names and are not covered.
 */
@SuppressWarnings("unused")
public final class Menu {
    private Menu() {}

    public static final CommandMenu BENTOBOX = new CommandMenu("BentoBox", "bentobox", "", "islandmenu", Material.GRASS_BLOCK, "CHARACTER", List.of(
            use("island", Material.GRASS_BLOCK, "bskyblock.island", "island"),
            use("go", Material.RED_BED, "bskyblock.island.home", "island go"),
            use("spawn", Material.COMPASS, "bskyblock.island.spawn", "island spawn"),
            use("sethome", Material.WHITE_BED, "bskyblock.island.sethome", "island sethome"),
            window("settings", Material.COMPARATOR, false, List.of("bskyblock.island.settings"), "island settings"),
            window("team", Material.PLAYER_HEAD, false, List.of("bskyblock.island.team"), "island team"),
            use("invite", Material.PAPER, "bskyblock.island.team.invite", "island team invite {player}", player("player")),
            use("accept", Material.LIME_DYE, "bskyblock.island.team.accept", "island team accept"),
            new CommandAction("leave", Material.RED_DYE, false, List.of("bskyblock.island.team.leave"),
                    List.of("island team leave", "wait 10", "island team leave"), List.of(), true),
            use("expel", Material.LEATHER_BOOTS, "bskyblock.island.expel", "island expel {player}", player("player")),
            use("ban", Material.IRON_BARS, "bskyblock.island.ban", "island ban {player}", player("player")),
            use("unban", Material.OAK_DOOR, "bskyblock.island.ban", "island unban {player}", player("player")),
            new CommandAction("reset", Material.TNT, false, List.of("bskyblock.island.reset"), List.of("island reset", "wait 10", "island reset"), List.of(), true),
            admin("info", Material.BOOK, List.of("bskyblock.mod.info"), "bsbadmin info {player}", player("player")),
            admin("tp", Material.ENDER_PEARL, List.of("bskyblock.admin.tp"), "bsbadmin tp {player}", player("player")),
            new CommandAction("delete", Material.LAVA_BUCKET, true, List.of("bskyblock.admin.delete"),
                    List.of("bsbadmin delete {player}", "wait 10", "bsbadmin delete {player}"), List.of(player("player")), true),
            window("manage", Material.COMMAND_BLOCK, true, List.of("bentobox.admin.manage"), "bentobox manage"),
            admin("version", Material.PAPER, List.of("bentobox.version"), "bentobox version"),
            admin("reload", Material.REPEATER, List.of("bentobox.admin.reload"), "bentobox reload")));
}
