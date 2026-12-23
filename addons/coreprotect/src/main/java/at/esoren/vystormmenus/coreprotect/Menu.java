package at.esoren.vystormmenus.coreprotect;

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
 * The CoreProtect menu (facts in COMMANDS-RESEARCH.md). Every button sends CoreProtect's own command as the player; the
 * permission nodes only decide what is shown, CoreProtect itself still checks every command.
 */
@SuppressWarnings("unused")
public final class Menu {
    private Menu() {}

    public static final String TIME_CHOICES = "1h,6h,1d,3d,7d,30d";
    public static final String RADIUS_CHOICES = "5,10,20,50,100,#global";
    /** CoreProtect only purges data older than 30 days when the command comes from a player. */
    public static final String PURGE_CHOICES = "30d,60d,90d,180d,365d";

    public static final CommandMenu COREPROTECT = new CommandMenu("CoreProtect", "coreprotect", "coreprotect", "comenu", Material.SPYGLASS, "ADMIN", List.of(
            admin("inspect", Material.SPYGLASS, List.of("coreprotect.inspect"), "co inspect"),
            admin("near", Material.COMPASS, List.of("coreprotect.lookup.near", "coreprotect.lookup"), "co near"),
            admin("lookup", Material.BOOK, List.of("coreprotect.lookup"), "co lookup [u:{user}] t:{time} r:{radius}",
                    optionalPlayer("user"), choice("time", TIME_CHOICES.split(",")), choice("radius", RADIUS_CHOICES.split(","))),
            confirmed(admin("rollback", Material.CLOCK, List.of("coreprotect.rollback"), "co rollback [u:{user}] t:{time} r:{radius}",
                    optionalPlayer("user"), choice("time", TIME_CHOICES.split(",")), choice("radius", RADIUS_CHOICES.split(",")))),
            confirmed(admin("restore", Material.EXPERIENCE_BOTTLE, List.of("coreprotect.restore"), "co restore [u:{user}] t:{time} r:{radius}",
                    optionalPlayer("user"), choice("time", TIME_CHOICES.split(",")), choice("radius", RADIUS_CHOICES.split(",")))),
            confirmed(admin("undo", Material.ARROW, List.of("coreprotect.rollback", "coreprotect.restore"), "co undo")),
            admin("status", Material.PAPER, List.of("coreprotect.status"), "co status"),
            confirmed(admin("purge", Material.LAVA_BUCKET, List.of("coreprotect.purge"), "co purge t:{time}", choice("time", PURGE_CHOICES.split(",")))),
            admin("reload", Material.REPEATER, List.of("coreprotect.reload"), "co reload")));
}
