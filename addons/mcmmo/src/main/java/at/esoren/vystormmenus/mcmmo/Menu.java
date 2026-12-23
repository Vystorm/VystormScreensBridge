package at.esoren.vystormmenus.mcmmo;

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
 * The mcMMO menu (facts in COMMANDS-RESEARCH.md). Every button sends mcMMO's own command as the player; the
 * permission nodes only decide what is shown, mcMMO itself still checks every command.
 */
@SuppressWarnings("unused")
public final class Menu {
    private Menu() {}

    /** mcMMO 2.3 skills; each is also a command ({@code /mining}) with the node {@code mcmmo.commands.<skill>}. */
    public static final List<String> MCMMO_SKILLS = List.of("acrobatics", "alchemy", "archery", "axes", "crossbows", "excavation", "fishing",
            "herbalism", "maces", "mining", "repair", "salvage", "smelting", "spears", "swords", "taming", "tridents", "unarmed", "woodcutting");

    private static CommandAction.Param skill() { return choice("skill", MCMMO_SKILLS.toArray(String[]::new)); }

    /** mcMMO (no menus of its own): stats, skill pages, party and party teleport; admin tools for levels and XP rate. */
    public static final CommandMenu MCMMO = new CommandMenu("mcMMO", "mcmmo", "mcmmo", "mcmmomenu", Material.DIAMOND_PICKAXE, "CHARACTER", List.of(
            use("stats", Material.EXPERIENCE_BOTTLE, "mcmmo.commands.mcstats", "mcstats"),
            new CommandAction("skill", Material.ENCHANTED_BOOK, false, MCMMO_SKILLS.stream().map(s -> "mcmmo.commands." + s).toList(),
                    List.of("{skill}"), List.of(list("skill", "mcmmo-skills", "mcmmo.commands.{value}")), false),
            use("top", Material.GOLD_BLOCK, "mcmmo.commands.mctop", "mctop"),
            use("rank", Material.GOLD_NUGGET, "mcmmo.commands.mcrank", "mcrank"),
            use("ability", Material.BLAZE_POWDER, "mcmmo.commands.mcability", "mcability"),
            use("cooldowns", Material.CLOCK, "mcmmo.commands.mccooldown", "mccooldown"),
            use("notify", Material.BELL, "mcmmo.commands.mcnotify", "mcnotify"),
            use("scoreboardkeep", Material.OAK_SIGN, "mcmmo.commands.mcscoreboard", "mcscoreboard keep"),
            use("scoreboardclear", Material.BIRCH_SIGN, "mcmmo.commands.mcscoreboard", "mcscoreboard clear"),
            use("partycreate", Material.WHITE_BANNER, "mcmmo.commands.party.create", "party create {name}", name("name")),
            use("partyjoin", Material.OAK_DOOR, "mcmmo.commands.party.join", "party join {player}", player("player")),
            use("partyinvite", Material.PAPER, "mcmmo.commands.party.invite", "party invite {player}", player("player")),
            use("partyaccept", Material.LIME_DYE, "mcmmo.commands.party.accept", "party accept"),
            use("partyinfo", Material.BOOK, "mcmmo.commands.party.info", "party info"),
            use("partyquit", Material.RED_DYE, "mcmmo.commands.party.quit", "party quit"),
            use("partychat", Material.WRITABLE_BOOK, "mcmmo.chat.partychat", "partychat"),
            use("partykick", Material.LEATHER_BOOTS, "mcmmo.commands.party.kick", "party kick {player}", player("player")),
            confirmed(use("partydisband", Material.TNT, "mcmmo.commands.party.disband", "party disband")),
            use("ptp", Material.ENDER_PEARL, "mcmmo.commands.ptp", "ptp {player}", player("player")),
            use("ptpaccept", Material.ENDER_EYE, "mcmmo.commands.ptp.accept", "ptp accept"),
            admin("inspect", Material.SPYGLASS, List.of("mcmmo.commands.inspect"), "inspect {player}", player("player")),
            admin("chatspy", Material.ENDER_EYE, List.of("mcmmo.commands.mcchatspy"), "mcchatspy"),
            admin("addlevels", Material.EXPERIENCE_BOTTLE, List.of("mcmmo.commands.addlevels.others"), "addlevels {player} {skill} {amount}",
                    player("player"), skill(), choice("amount", "1", "5", "10", "50", "100")),
            admin("addxp", Material.GLOWSTONE_DUST, List.of("mcmmo.commands.addxp.others"), "addxp {player} {skill} {amount}",
                    player("player"), skill(), choice("amount", "100", "1000", "10000")),
            admin("mmoedit", Material.ANVIL, List.of("mcmmo.commands.mmoedit.others"), "mmoedit {player} {skill} {level}",
                    player("player"), skill(), choice("level", "0", "10", "50", "100", "500", "1000")),
            confirmed(admin("skillreset", Material.TNT, List.of("mcmmo.commands.skillreset.others"), "skillreset {player} {skill}", player("player"), skill())),
            admin("mcgod", Material.TOTEM_OF_UNDYING, List.of("mcmmo.commands.mcgod"), "mcgod"),
            admin("mcrefresh", Material.SUGAR, List.of("mcmmo.commands.mcrefresh"), "mcrefresh"),
            admin("xprate", Material.EMERALD, List.of("mcmmo.commands.xprate.set"), "xprate {rate} true", choice("rate", "2", "3", "5")),
            admin("xpratereset", Material.REDSTONE, List.of("mcmmo.commands.xprate.reset"), "xprate reset"),
            confirmed(admin("mcremove", Material.LAVA_BUCKET, List.of("mcmmo.commands.mcremove"), "mcremove {player}", player("player"))),
            confirmed(admin("mcpurge", Material.CAULDRON, List.of("mcmmo.commands.mcpurge"), "mcpurge"))));
}
