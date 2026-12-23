package at.esoren.vystormmenus.griefprevention;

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
 * The GriefPrevention menu (facts in COMMANDS-RESEARCH.md). Every button sends GriefPrevention's own command as the player; the
 * permission nodes only decide what is shown, GriefPrevention itself still checks every command.
 */
@SuppressWarnings("unused")
public final class Menu {
    private Menu() {}

    /**
     * GriefPrevention 16 (plugin.yml): every player command needs {@code griefprevention.claims} (default true). The
     * trust commands work on the claim the player stands in (or all their claims outside one).
     */
    public static final CommandMenu GRIEFPREVENTION = new CommandMenu("GriefPrevention", "griefprevention", "griefprevention", "gpmenu", Material.GOLDEN_SHOVEL, "BUILDING", List.of(
            // /claim needs a radius in 16.18 (usage "/claim <radius>", minimum 5; checked on the real plugin)
            use("claim", Material.GOLDEN_SHOVEL, "griefprevention.claims", "claim {radius}", choice("radius", "5", "10", "15", "25")),
            use("claimslist", Material.BOOK, "griefprevention.claims", "claimslist"),
            use("trustlist", Material.PAPER, "griefprevention.claims", "trustlist"),
            use("trust", Material.PLAYER_HEAD, "griefprevention.claims", "trust {player}", player("player")),
            use("containertrust", Material.CHEST, "griefprevention.claims", "containertrust {player}", player("player")),
            use("accesstrust", Material.OAK_DOOR, "griefprevention.claims", "accesstrust {player}", player("player")),
            // the command is /permissiontrust (there is no /managetrust in 16.18; found on the real plugin)
            use("managetrust", Material.WRITABLE_BOOK, "griefprevention.claims", "permissiontrust {player}", player("player")),
            use("untrust", Material.SKELETON_SKULL, "griefprevention.claims", "untrust {player}", player("player")),
            use("extendclaim", Material.LADDER, "griefprevention.claims", "extendclaim {amount}", choice("amount", "1", "5", "10", "25")),
            use("subdivideclaims", Material.IRON_SHOVEL, "griefprevention.claims", "subdivideclaims"),
            use("basicclaims", Material.WOODEN_SHOVEL, "griefprevention.claims", "basicclaims"),
            confirmed(use("abandonclaim", Material.BARRIER, "griefprevention.claims", "abandonclaim")),
            new CommandAction("abandonall", Material.LAVA_BUCKET, false, List.of("griefprevention.abandonallclaims"),
                    List.of("abandonallclaims confirm"), List.of(), true),
            use("trapped", Material.ENDER_PEARL, "griefprevention.trapped", "trapped"),
            use("unlockdrops", Material.HOPPER, "griefprevention.unlockdrops", "unlockdrops"),
            use("claimexplosions", Material.TNT_MINECART, "griefprevention.claims", "claimexplosions"),
            use("restrictsubclaim", Material.IRON_DOOR, "griefprevention.claims", "restrictsubclaim"),
            use("givepet", Material.BONE, "griefprevention.givepet", "givepet {player}", player("player")),
            use("ignore", Material.GRAY_DYE, "griefprevention.ignore", "ignoreplayer {player}", player("player")),
            use("unignore", Material.LIGHT_GRAY_DYE, "griefprevention.ignore", "unignoreplayer {player}", player("player")),
            admin("adminclaims", Material.DIAMOND_SHOVEL, List.of("griefprevention.adminclaims"), "adminclaims"),
            admin("ignoreclaims", Material.SPYGLASS, List.of("griefprevention.ignoreclaims"), "ignoreclaims"),
            admin("listother", Material.BOOK, List.of("griefprevention.claimslistother"), "claimslist {player}", player("player")),
            admin("bonus", Material.EMERALD, List.of("griefprevention.adjustclaimblocks"), "adjustbonusclaimblocks {player} {amount}",
                    player("player"), choice("amount", "100", "500", "1000", "-100", "-500")),
            admin("bonusall", Material.EMERALD_BLOCK, List.of("griefprevention.adjustclaimblocks"), "adjustbonusclaimblocksall {amount}", choice("amount", "100", "500", "1000")),
            admin("softmute", Material.WHITE_WOOL, List.of("griefprevention.softmute"), "softmute {player}", player("player")),
            confirmed(admin("transfer", Material.NAME_TAG, List.of("griefprevention.transferclaim"), "transferclaim {player}", player("player"))),
            confirmed(admin("deleteclaim", Material.TNT, List.of("griefprevention.deleteclaims"), "deleteclaim")),
            confirmed(admin("deleteall", Material.LAVA_BUCKET, List.of("griefprevention.deleteclaims"), "deleteallclaims {player}", player("player"))),
            confirmed(admin("deleteadminclaims", Material.MAGMA_BLOCK, List.of("griefprevention.adminclaims"), "deletealladminclaims")),
            admin("reload", Material.REPEATER, List.of("griefprevention.reload"), "gpreload")));

    // ---- Plugins the owner bought (round 4, decisions in COMMANDS-RESEARCH.md). Commands and Bukkit only, except the
    // Citizens API for the NPC list. Their own chest windows (CMI homes/warps/kits, Heroes class/race/profession menus,
    // the Citizens NPC configurator, the PlotSquared jukebox) are not rebuilt here: a window(...) button opens the
    // plugin's own window, and that goes through the chest bridge.
}
