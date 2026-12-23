package at.esoren.vystormmenus.worldguard;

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
 * The WorldGuard menu (facts in COMMANDS-RESEARCH.md). Every button sends WorldGuard's own command as the player; the
 * permission nodes only decide what is shown, WorldGuard itself still checks every command.
 */
@SuppressWarnings("unused")
public final class Menu {
    private Menu() {}

    /** WorldGuard checks most region commands per region (own/member/any); the menu shows a button when any applies. */
    private static List<String> region(String sub) {
        return List.of("worldguard.region." + sub, "worldguard.region." + sub + ".*", "worldguard.region." + sub + ".own.*",
                "worldguard.region." + sub + ".member.*");
    }

    public static final List<String> FLAGS = List.of("pvp", "build", "block-break", "block-place", "use", "interact", "chest-access",
            "mob-spawning", "creeper-explosion", "tnt", "fire-spread", "entry", "exit", "item-drop", "fall-damage");

    public static final CommandMenu WORLDGUARD = new CommandMenu("WorldGuard", "worldguard", "worldguard", "wgmenu", Material.SHIELD, "BUILDING", List.of(
            new CommandAction("here", Material.MAP, false, region("info"), List.of("rg info"), List.of(), false),
            new CommandAction("info", Material.BOOK, false, region("info"), List.of("rg info {region}"), List.of(list("region", "regions")), false),
            new CommandAction("list", Material.PAPER, false, List.of("worldguard.region.list", "worldguard.region.list.own"), List.of("rg list"), List.of(), false),
            use("claim", Material.OAK_FENCE, "worldguard.region.claim", "rg claim {name}", name("name")),
            new CommandAction("addmember", Material.PLAYER_HEAD, false, region("addmember"), List.of("rg addmember {region} {player}"),
                    List.of(list("region", "regions"), player("player")), false),
            new CommandAction("removemember", Material.SKELETON_SKULL, false, region("removemember"), List.of("rg removemember {region} {player}"),
                    List.of(list("region", "regions"), player("player")), false),
            admin("define", Material.GOLDEN_AXE, List.of("worldguard.region.define"), "rg define {name}", name("name")),
            admin("redefine", Material.WOODEN_AXE, region("redefine"), "rg redefine {region}", list("region", "regions")),
            admin("flag", Material.WHITE_BANNER, region("flag.regions"), "rg flag {region} {flag} {value}",
                    list("region", "regions"), choice("flag", FLAGS.toArray(String[]::new)), choice("value", "allow", "deny")),
            admin("unflag", Material.GRAY_BANNER, region("flag.regions"), "rg flag {region} {flag}",
                    list("region", "regions"), choice("flag", FLAGS.toArray(String[]::new))),
            admin("addowner", Material.GOLDEN_HELMET, region("addowner"), "rg addowner {region} {player}", list("region", "regions"), player("player")),
            admin("removeowner", Material.CHAINMAIL_HELMET, region("removeowner"), "rg removeowner {region} {player}", list("region", "regions"), player("player")),
            admin("select", Material.STICK, region("select"), "rg select {region}", list("region", "regions")),
            admin("teleport", Material.ENDER_PEARL, region("teleport"), "rg teleport {region}", list("region", "regions")),
            confirmed(admin("remove", Material.BARRIER, region("remove"), "rg remove {region}", list("region", "regions"))),
            admin("reload", Material.REPEATER, List.of("worldguard.reload"), "wg reload")));
}
