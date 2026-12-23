package at.esoren.vystormmenus.plots;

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
 * The PlotSquared menu (facts in COMMANDS-RESEARCH.md). Every button sends PlotSquared's own command as the player; the
 * permission nodes only decide what is shown, PlotSquared itself still checks every command.
 */
@SuppressWarnings("unused")
public final class Menu {
    private Menu() {}

    /** PlotSquared 7 boolean flags (they take allow/deny as well as true/false). */
    public static final List<String> PLOT_FLAGS = List.of("pvp", "pve", "explosion", "item-drop", "hostile-interact", "animal-interact",
            "vehicle-use", "misc-interact", "mob-place", "snow-melt");

    /**
     * PlotSquared 7 (one command {@code /plots}, permissions from its {@code @CommandDeclaration}s). Clear and delete ask
     * PlotSquared's own {@code /plot confirm} (no random part), which the button answers after our confirmation, half a
     * second later: in the same tick PlotSquared has not registered the question yet (seen on the real plugin).
     */
    public static final CommandMenu PLOTSQUARED = new CommandMenu("PlotSquared", "plots", "plotsquared", "plotmenu", Material.OAK_SIGN, "BUILDING", List.of(
            // its own window: the plot jukebox
            window("music", Material.JUKEBOX, false, List.of("plots.music"), "plots music"),
            use("auto", Material.GRASS_BLOCK, "plots.auto", "plots auto"),
            use("claim", Material.OAK_FENCE, "plots.claim", "plots claim"),
            use("home", Material.RED_BED, "plots.home", "plots home"),
            new CommandAction("visit", Material.ENDER_PEARL, false, List.of("plots.visit.other", "plots.visit.owned", "plots.visit.shared"),
                    List.of("plots visit {player}"), List.of(player("player")), false),
            use("info", Material.BOOK, "plots.info", "plots info"),
            use("list", Material.PAPER, "plots.list.mine", "plots list mine"),
            use("listshared", Material.MAP, "plots.list.shared", "plots list shared"),
            use("near", Material.SPYGLASS, "plots.near", "plots near"),
            use("trust", Material.PLAYER_HEAD, "plots.trust", "plots trust {player}", player("player")),
            use("add", Material.OAK_DOOR, "plots.add", "plots add {player}", player("player")),
            use("remove", Material.SKELETON_SKULL, "plots.remove", "plots remove {player}", player("player")),
            use("deny", Material.IRON_BARS, "plots.deny", "plots deny {player}", player("player")),
            use("undeny", Material.OAK_FENCE_GATE, "plots.undeny", "plots undeny {player}", player("player")),
            use("kick", Material.LEATHER_BOOTS, "plots.kick", "plots kick {player}", player("player")),
            use("sethome", Material.WHITE_BED, "plots.set.home", "plots sethome"),
            use("middle", Material.COMPASS, "plots.middle", "plots middle"),
            use("alias", Material.NAME_TAG, "plots.alias.set", "plots alias set {name}", name("name")),
            use("like", Material.POPPY, "plots.like", "plots like"),
            use("done", Material.LIME_BANNER, "plots.done", "plots done"),
            use("buy", Material.EMERALD, "plots.buy", "plots buy"),
            use("flag", Material.WHITE_BANNER, "plots.set.flag", "plots flag set {flag} {value}",
                    choice("flag", PLOT_FLAGS.toArray(String[]::new)), choice("value", "allow", "deny")),
            use("unflag", Material.GRAY_BANNER, "plots.flag.remove", "plots flag remove {flag}", choice("flag", PLOT_FLAGS.toArray(String[]::new))),
            new CommandAction("clear", Material.TNT, false, List.of("plots.clear"), List.of("plots clear", "wait 10", "plots confirm"), List.of(), true),
            new CommandAction("delete", Material.LAVA_BUCKET, false, List.of("plots.delete"), List.of("plots delete", "wait 10", "plots confirm"), List.of(), true),
            confirmed(admin("setowner", Material.NAME_TAG, List.of("plots.admin.command.setowner"), "plots setowner {player}", player("player"))),
            admin("listall", Material.BOOK, List.of("plots.list.all"), "plots list all"),
            admin("reload", Material.REPEATER, List.of("plots.admin.command.reload"), "plots reload")));
}
