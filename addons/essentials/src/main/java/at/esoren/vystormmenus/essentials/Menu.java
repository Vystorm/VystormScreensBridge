package at.esoren.vystormmenus.essentials;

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
 * The Essentials menu (facts in COMMANDS-RESEARCH.md). Every button sends Essentials's own command as the player; the
 * permission nodes only decide what is shown, Essentials itself still checks every command.
 */
@SuppressWarnings("unused")
public final class Menu {
    private Menu() {}

    public static final CommandMenu ESSENTIALS = new CommandMenu("Essentials", "essentials", "essentials", "essmenu", Material.NETHER_STAR, "CHARACTER", List.of(
            use("home", Material.RED_BED, "essentials.home", "home {home}", list("home", "homes")),
            use("sethome", Material.WHITE_BED, "essentials.sethome", "sethome {name}", name("name")),
            confirmed(use("delhome", Material.BARRIER, "essentials.delhome", "delhome {home}", list("home", "homes"))),
            use("warp", Material.ENDER_PEARL, "essentials.warp", "warp {warp}", list("warp", "warps")),
            // /spawn belongs to EssentialsSpawn, the EssentialsX add-on: own namespace, shown only while it is installed
            new CommandAction("spawn", Material.COMPASS, false, List.of("essentials.spawn"), List.of("essentialsspawn:spawn"), List.of(), false, "EssentialsSpawn"),
            use("back", Material.RECOVERY_COMPASS, "essentials.back", "back"),
            use("tpa", Material.ENDER_EYE, "essentials.tpa", "tpa {player}", player("player")),
            use("tpahere", Material.LEAD, "essentials.tpahere", "tpahere {player}", player("player")),
            use("tpaccept", Material.LIME_DYE, "essentials.tpaccept", "tpaccept"),
            use("tpdeny", Material.RED_DYE, "essentials.tpdeny", "tpdeny"),
            use("kit", Material.CHEST_MINECART, "essentials.kit", "kit {kit}", list("kit", "kits", "essentials.kits.{value}")),
            use("nick", Material.NAME_TAG, "essentials.nick", "nick {name}", name("name")),
            use("afk", Material.CLOCK, "essentials.afk", "afk"),
            use("balance", Material.GOLD_INGOT, "essentials.balance", "balance"),
            admin("gamemode", Material.GRASS_BLOCK, List.of("essentials.gamemode"), "gamemode {mode}",
                    choice("mode", "survival", "creative", "adventure", "spectator")),
            admin("time", Material.SUNFLOWER, List.of("essentials.time.set"), "time {time}", choice("time", "day", "noon", "night", "midnight")),
            admin("weather", Material.WATER_BUCKET, List.of("essentials.weather"), "weather {weather}", choice("weather", "sun", "storm", "thunder")),
            admin("fly", Material.FEATHER, List.of("essentials.fly"), "fly"),
            admin("god", Material.TOTEM_OF_UNDYING, List.of("essentials.god"), "god"),
            admin("heal", Material.GOLDEN_APPLE, List.of("essentials.heal"), "heal"),
            admin("feed", Material.COOKED_BEEF, List.of("essentials.feed"), "feed"),
            admin("vanish", Material.GLASS, List.of("essentials.vanish"), "vanish"),
            admin("repair", Material.ANVIL, List.of("essentials.repair"), "repair"),
            admin("tp", Material.ENDER_PEARL, List.of("essentials.tp"), "tp {player}", player("player")),
            admin("kick", Material.IRON_DOOR, List.of("essentials.kick"), "kick {player}", player("player")),
            admin("mute", Material.WHITE_WOOL, List.of("essentials.mute"), "mute {player}", player("player")),
            confirmed(admin("ban", Material.IRON_BARS, List.of("essentials.ban"), "ban {player}", player("player"))),
            admin("unban", Material.OAK_DOOR, List.of("essentials.unban"), "unban {name}", name("name")),
            admin("setwarp", Material.LODESTONE, List.of("essentials.setwarp"), "setwarp {name}", name("name")),
            confirmed(admin("delwarp", Material.BARRIER, List.of("essentials.delwarp"), "delwarp {warp}", list("warp", "warps")))));
}
