package at.esoren.vystormmenus.towny;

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
 * The Towny menu (facts in COMMANDS-RESEARCH.md). Every button sends Towny's own command as the player; the
 * permission nodes only decide what is shown, Towny itself still checks every command.
 */
@SuppressWarnings("unused")
public final class Menu {
    private Menu() {}

    /** Towny's toggles of a town ({@code /town toggle <x>}), each with the node {@code towny.command.town.toggle.<x>}. */
    public static final List<String> TOWNY_TOWN_TOGGLES = List.of("pvp", "public", "open", "explosion", "fire", "mobs");

    /** Towny's toggles of a resident ({@code /resident toggle <x>}), each with {@code towny.command.resident.toggle.<x>}. */
    public static final List<String> TOWNY_RESIDENT_TOGGLES = List.of("map", "plotborder", "constantplotborder", "bordertitles", "townclaim",
            "pvp", "fire", "explosion", "mobs");

    public static final String TOWNY_AMOUNTS = "10,100,1000,10000";

    /**
     * Towny 0.103 (free, commands only: its API is published under a no-derivatives licence, so the bridge does not
     * compile against it; town and nation names are typed). Towny gives its nodes itself by rank (townyperms.yml: nomad,
     * resident, mayor, king), so a nomad sees only what a nomad may do and a new mayor gets the town buttons. Its own
     * windows (plot permissions, switch and item-use lists) go through the chest bridge. Deleting a town or nation answers
     * Towny's own question ({@code /towny:confirm}) after our confirmation. Leaving does not: for a king, Towny's question
     * says that leaving disbands the nation (seen on Towny 0.103.3.0), so the player reads and answers it. Price questions
     * (new town, new nation) are the player's too: they name the cost.
     */
    public static final CommandMenu TOWNY = new CommandMenu("Towny", "towny", "towny", "townymenu", Material.BELL, "BUILDING", List.of(
            // its own windows: the plot permission editor (for the plot the player stands in) and the world's lists
            window("permgui", Material.WRITABLE_BOOK, false, List.of("towny.command.plot.perm.gui"), "plot perm gui"),
            window("switches", Material.LEVER, false, List.of(), "towny switches"),
            window("itemuse", Material.FLINT_AND_STEEL, false, List.of(), "towny itemuse"),
            free("status", Material.PLAYER_HEAD, "resident"),
            free("town", Material.BELL, "town"),
            use("here", Material.MAP, "towny.command.town.here", "town here"),
            use("map", Material.FILLED_MAP, "towny.command.towny.map", "towny map"),
            new CommandAction("list", Material.BOOK, false, List.of("towny.command.town.list.*", "towny.command.town.list" + CommandAction.ANY_BELOW),
                    List.of("town list"), List.of(), false),
            use("online", Material.CLOCK, "towny.command.town.online", "town online"),
            use("spawn", Material.RED_BED, "towny.town.spawn.town", "town spawn"),
            use("visit", Material.ENDER_PEARL, "towny.town.spawn.public", "town spawn {town}", name("town")),
            use("new", Material.OAK_SIGN, "towny.command.town.new", "town new {name}", name("name")),
            use("join", Material.OAK_DOOR, "towny.command.town.join", "town join {town}", name("town")),
            // an invitation from a mayor (/invite has no permission check in Towny 0.103)
            free("inviteaccept", Material.LIME_DYE, "invite accept {town}", name("town")),
            free("invitedeny", Material.RED_DYE, "invite deny {town}", name("town")),
            confirmed(use("leave", Material.RED_DYE, "towny.command.town.leave", "town leave")),
            new CommandAction("claim", Material.OAK_FENCE, false, List.of("towny.command.town.claim.town", "towny.command.town.claim.*"),
                    List.of("town claim"), List.of(), true),
            confirmed(use("unclaim", Material.BARRIER, "towny.command.town.unclaim", "town unclaim")),
            use("deposit", Material.GOLD_INGOT, "towny.command.town.deposit", "town deposit {amount}", choice("amount", TOWNY_AMOUNTS.split(","))),
            use("withdraw", Material.GOLD_NUGGET, "towny.command.town.withdraw", "town withdraw {amount}", choice("amount", TOWNY_AMOUNTS.split(","))),
            use("setspawn", Material.RED_BED, "towny.command.town.set.spawn", "town set spawn"),
            use("sethomeblock", Material.LODESTONE, "towny.command.town.set.homeblock", "town set homeblock"),
            confirmed(use("rename", Material.NAME_TAG, "towny.command.town.set.name", "town set name {name}", name("name"))),
            use("buybonus", Material.EMERALD_BLOCK, "towny.command.town.buy", "town buy bonus {amount}", choice("amount", "1", "5", "10")),
            use("invite", Material.PAPER, "towny.command.town.invite.add", "town add {player}", player("player")),
            confirmed(use("kick", Material.LEATHER_BOOTS, "towny.command.town.kick", "town kick {player}", player("player"))),
            use("outlaw", Material.SKELETON_SKULL, "towny.command.town.outlaw", "town outlaw add {player}", player("player")),
            new CommandAction("towntoggle", Material.LEVER, false, List.of("towny.command.town.toggle.*", "towny.command.town.toggle" + CommandAction.ANY_BELOW),
                    List.of("town toggle {toggle}"), List.of(list("toggle", "towny-town-toggles", "towny.command.town.toggle.{value}|towny.command.town.toggle.*")), false),
            use("forsale", Material.EMERALD, "towny.command.plot.forsale", "plot forsale {price}", choice("price", TOWNY_AMOUNTS.split(","))),
            use("notforsale", Material.REDSTONE, "towny.command.plot.notforsale", "plot notforsale"),
            use("plotclaim", Material.GRASS_BLOCK, "towny.command.plot.claim", "plot claim"),
            confirmed(use("plotunclaim", Material.DEAD_BUSH, "towny.command.plot.unclaim", "plot unclaim")),
            new CommandAction("plotset", Material.OAK_SIGN, false, List.of("towny.command.plot.set.*", "towny.command.plot.set" + CommandAction.ANY_BELOW), List.of("plot set {plottype}"), List.of(choice("plottype", "shop", "arena", "embassy", "wilds", "inn", "jail", "farm", "bank", "reset")), false),
            new CommandAction("restoggle", Material.COMPARATOR, false, List.of("towny.command.resident.toggle.*", "towny.command.resident.toggle" + CommandAction.ANY_BELOW),
                    List.of("resident toggle {toggle}"),
                    List.of(list("toggle", "towny-resident-toggles", "towny.command.resident.toggle.{value}|towny.command.resident.toggle.*")), false),
            use("friend", Material.POPPY, "towny.command.resident.friend", "resident friend add {player}", player("player")),
            free("nation", Material.WHITE_BANNER, "nation"),
            new CommandAction("nationlist", Material.BOOK, false, List.of("towny.command.nation.list.*", "towny.command.nation.list" + CommandAction.ANY_BELOW),
                    List.of("nation list"), List.of(), false),
            use("nationnew", Material.BLUE_BANNER, "towny.command.nation.new", "nation new {name}", name("name")),
            use("nationjoin", Material.CYAN_BANNER, "towny.command.nation.join", "nation join {nation}", name("nation")),
            use("ally", Material.BLUE_BANNER, "towny.command.nation.ally.add", "nation ally add {nation}", name("nation")),
            confirmed(use("nationleave", Material.GRAY_BANNER, "towny.command.nation.leave", "nation leave")),
            use("nationspawn", Material.COMPASS, "towny.nation.spawn.nation", "nation spawn"),
            use("nationonline", Material.CLOCK, "towny.command.nation.online", "nation online"),
            use("nationdeposit", Material.GOLD_BLOCK, "towny.command.nation.deposit", "nation deposit {amount}", choice("amount", TOWNY_AMOUNTS.split(","))),
            new CommandAction("nationdelete", Material.BLACK_BANNER, false, List.of("towny.command.nation.delete"),
                    List.of("nation delete", "wait 10", "towny:confirm"), List.of(), true),
            new CommandAction("delete", Material.LAVA_BUCKET, false, List.of("towny.command.town.delete"),
                    List.of("town delete", "wait 10", "towny:confirm"), List.of(), true),
            admin("reload", Material.REPEATER, List.of("towny.command.townyadmin.reload"), "townyadmin reload all"),
            confirmed(admin("setmayor", Material.GOLDEN_HELMET, List.of("towny.command.townyadmin.set.mayor"), "townyadmin set mayor {town} {player}",
                    name("town"), player("player"))),
            admin("townspawn", Material.ENDER_EYE, List.of("towny.command.townyadmin.town.spawn"), "townyadmin town {town} spawn", name("town")),
            admin("townadd", Material.PLAYER_HEAD, List.of("towny.command.townyadmin.town.add"), "townyadmin town {town} add {player}",
                    name("town"), player("player")),
            admin("givebonus", Material.EMERALD, List.of("towny.command.townyadmin.givebonus"), "townyadmin givebonus {player} {amount}",
                    player("player"), choice("amount", "1", "5", "10", "50")),
            confirmed(admin("adminunclaim", Material.BARRIER, List.of("towny.command.townyadmin.unclaim"), "townyadmin unclaim")),
            admin("checkperm", Material.TRIPWIRE_HOOK, List.of("towny.command.townyadmin.checkperm"), "townyadmin checkperm {player} {node}",
                    player("player"), node("node")),
            admin("backup", Material.CHEST, List.of("towny.command.townyadmin.backup"), "townyadmin backup"),
            confirmed(admin("newday", Material.SUNFLOWER, List.of("towny.command.townyadmin.newday"), "townyadmin newday")),
            new CommandAction("towndelete", Material.TNT, true, List.of("towny.command.townyadmin.town.delete"),
                    List.of("townyadmin town {town} delete", "wait 10", "towny:confirm"), List.of(name("town")), true)));
}
