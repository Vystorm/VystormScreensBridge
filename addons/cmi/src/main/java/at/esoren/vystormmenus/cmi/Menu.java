package at.esoren.vystormmenus.cmi;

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
 * The CMI menu (facts in COMMANDS-RESEARCH.md). Every button sends CMI's own command as the player; the
 * permission nodes only decide what is shown, CMI itself still checks every command.
 */
@SuppressWarnings("unused")
public final class Menu {
    private Menu() {}

    /**
     * CMI: homes, warps and kits have CMI's own windows (through the chest bridge); this menu has the rest, all under
     * its one command {@code /cmi <sub>} with the nodes {@code cmi.command.<sub>}.
     */
    public static final CommandMenu CMI = new CommandMenu("CMI", "cmi", "cmi", "cmimenu", Material.COMMAND_BLOCK, "CHARACTER", List.of(
            // its own windows (each opens a CMI chest, checked on CMI 9.8.12.2)
            window("kits", Material.CHEST_MINECART, false, List.of("cmi.command.kit"), "cmi kit"),
            window("warps", Material.ENDER_PEARL, false, List.of("cmi.command.warp"), "cmi warp"),
            window("homes", Material.RED_BED, false, List.of("cmi.command.homes"), "cmi homes"),
            window("options", Material.COMPARATOR, false, List.of("cmi.command.options"), "cmi options"),
            use("sethome", Material.WHITE_BED, "cmi.command.sethome", "cmi sethome {name}", name("name")),
            confirmed(use("removehome", Material.BARRIER, "cmi.command.removehome", "cmi removehome {name}", name("name"))),
            use("spawn", Material.COMPASS, "cmi.command.spawn", "cmi spawn"),
            use("back", Material.RECOVERY_COMPASS, "cmi.command.back", "cmi back"),
            use("rt", Material.CHORUS_FRUIT, "cmi.command.rt", "cmi rt"),
            use("tpa", Material.ENDER_EYE, "cmi.command.tpa", "cmi tpa {player}", player("player")),
            use("tpahere", Material.LEAD, "cmi.command.tpahere", "cmi tpahere {player}", player("player")),
            use("tpaccept", Material.LIME_DYE, "cmi.command.tpaccept", "cmi tpaccept"),
            use("tpdeny", Material.RED_DYE, "cmi.command.tpdeny", "cmi tpdeny"),
            use("afk", Material.CLOCK, "cmi.command.afk", "cmi afk"),
            use("balance", Material.GOLD_INGOT, "cmi.command.balance", "cmi balance"),
            use("pay", Material.GOLD_NUGGET, "cmi.command.pay", "cmi pay {player} {amount}", player("player"), choice("amount", "10", "100", "1000")),
            use("seen", Material.SPYGLASS, "cmi.command.seen", "cmi seen {name}", name("name")),
            use("ignore", Material.GRAY_DYE, "cmi.command.ignore", "cmi ignore {player}", player("player")),
            use("nick", Material.NAME_TAG, "cmi.command.nick", "cmi nick {name}", name("name")),
            admin("gamemode", Material.GRASS_BLOCK, List.of("cmi.command.gm"), "cmi gm {mode}", choice("mode", "survival", "creative", "adventure", "spectator")),
            admin("time", Material.SUNFLOWER, List.of("cmi.command.time"), "cmi time {time}", choice("time", "day", "night")),
            admin("weather", Material.WATER_BUCKET, List.of("cmi.command.weather"), "cmi weather {weather}", choice("weather", "sun", "rain")),
            admin("fly", Material.FEATHER, List.of("cmi.command.fly"), "cmi fly"),
            admin("god", Material.TOTEM_OF_UNDYING, List.of("cmi.command.god"), "cmi god"),
            admin("heal", Material.GOLDEN_APPLE, List.of("cmi.command.heal"), "cmi heal"),
            admin("feed", Material.COOKED_BEEF, List.of("cmi.command.feed"), "cmi feed"),
            admin("vanish", Material.GLASS, List.of("cmi.command.vanish"), "cmi vanish"),
            admin("repair", Material.ANVIL, List.of("cmi.command.repair"), "cmi repair"),
            admin("tp", Material.ENDER_PEARL, List.of("cmi.command.tp"), "cmi tp {player}", player("player")),
            admin("tphere", Material.LEAD, List.of("cmi.command.tphere"), "cmi tphere {player}", player("player")),
            admin("kick", Material.IRON_DOOR, List.of("cmi.command.kick"), "cmi kick {player}", player("player")),
            admin("mute", Material.WHITE_WOOL, List.of("cmi.command.mute"), "cmi mute {player}", player("player")),
            confirmed(admin("ban", Material.IRON_BARS, List.of("cmi.command.ban"), "cmi ban {player}", player("player"))),
            admin("unban", Material.OAK_DOOR, List.of("cmi.command.unban"), "cmi unban {name}", name("name")),
            admin("setwarp", Material.LODESTONE, List.of("cmi.command.setwarp"), "cmi setwarp {name}", name("name")),
            confirmed(admin("removewarp", Material.BARRIER, List.of("cmi.command.removewarp"), "cmi removewarp {name}", name("name"))),
            admin("setspawn", Material.RED_BED, List.of("cmi.command.setspawn"), "cmi setspawn"),
            admin("reload", Material.REPEATER, List.of("cmi.command.reload"), "cmi reload")));
}
