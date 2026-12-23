package at.esoren.vystormmenus.multiverse;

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
 * The Multiverse-Core menu (facts in COMMANDS-RESEARCH.md). Every button sends Multiverse-Core's own command as the player; the
 * permission nodes only decide what is shown, Multiverse-Core itself still checks every command.
 */
@SuppressWarnings("unused")
public final class Menu {
    private Menu() {}

    public static final CommandMenu MULTIVERSE = new CommandMenu("Multiverse-Core", "multiverse", "multiverse-core", "mvmenu", Material.FILLED_MAP, "WORLD", List.of(
            use("tp", Material.ENDER_PEARL, "multiverse.teleport.self.w", "mv tp {world}", list("world", "worlds")),
            new CommandAction("spawn", Material.COMPASS, false, List.of("multiverse.core.spawn.self", "multiverse.core.spawn"), List.of("mv spawn"), List.of(), false),
            use("list", Material.BOOK, "multiverse.core.list.worlds", "mv list"),
            use("who", Material.PLAYER_HEAD, "multiverse.core.list.who", "mv who"),
            use("coords", Material.COMPASS, "multiverse.core.coord", "mv coordinates"),
            admin("info", Material.PAPER, List.of("multiverse.core.info"), "mv info {world}", list("world", "worlds")),
            admin("tpother", Material.ENDER_EYE, List.of("multiverse.teleport.other.w"), "mv tp {player} {world}", player("player"), list("world", "worlds")),
            admin("setspawn", Material.RED_BED, List.of("multiverse.core.spawn.set"), "mv setspawn"),
            admin("create", Material.GRASS_BLOCK, List.of("multiverse.core.create"), "mv create {name} {environment}",
                    name("name"), choice("environment", "normal", "nether", "the_end")),
            admin("load", Material.LIME_DYE, List.of("multiverse.core.load"), "mv load {name}", name("name")),
            admin("import", Material.CHEST, List.of("multiverse.core.import"), "mv import {name} {environment}", name("name"), choice("environment", "normal", "nether", "the_end")),
            admin("clone", Material.MAP, List.of("multiverse.core.clone"), "mv clone {world} {name}", list("world", "worlds"), name("name")),
            confirmed(admin("unload", Material.GRAY_DYE, List.of("multiverse.core.unload"), "mv unload {world}", list("world", "worlds"))),
            confirmed(admin("remove", Material.BARRIER, List.of("multiverse.core.remove"), "mv remove {world}", list("world", "worlds"))),
            // Multiverse 5 asks its own "/mv confirm <number>" (use-confirm-otp, on by default) with a random number, so
            // the button cannot answer it: after our confirmation the player answers Multiverse's prompt in chat
            confirmed(admin("delete", Material.LAVA_BUCKET, List.of("multiverse.core.delete"), "mv delete {world}", list("world", "worlds"))),
            confirmed(admin("regen", Material.TNT, List.of("multiverse.core.regen"), "mv regen {world}", list("world", "worlds"))),
            admin("reload", Material.REPEATER, List.of("multiverse.core.reload"), "mv reload")));
}
