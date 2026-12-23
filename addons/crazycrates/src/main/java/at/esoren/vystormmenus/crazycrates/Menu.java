package at.esoren.vystormmenus.crazycrates;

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
 * The CrazyCrates menu (round 8): its own crate window, the player's keys, and the admin commands to give keys, open a
 * crate, place a crate at the looked-at block, list and reload. Crate names come from CrazyCrates' crates folder (one
 * file per crate, read as file names). Sent without a prefix: CrazyCrates registers its commands through Paper's
 * command API, not plugin.yml.
 */
@SuppressWarnings("unused")
public final class Menu {
    private Menu() {}

    /** Its admin nodes changed names between versions: any of the old, the new and the catch-all node shows the button. */
    private static List<String> nodes(String command) {
        return List.of("crazycrates.admin", "crazycrates." + command, "crazycrates.command.admin." + command);
    }

    public static final CommandMenu CRAZYCRATES = new CommandMenu("CrazyCrates", "crazycrates", "", "cratesmenu", Material.TRIPWIRE_HOOK, "CHARACTER", List.of(
            window("crates", Material.ENDER_CHEST, false, List.of("crazycrates.gui"), "crazycrates"),
            free("keys", Material.TRIPWIRE_HOOK, "keys"),
            new CommandAction("give", Material.TRIPWIRE_HOOK, true, List.of("crazycrates.admin", "crazycrates.givekey", "crazycrates.give", "crazycrates.command.admin.givekey"), List.of("crazycrates give {keytype} {crate} {amount} {player}"),
                    List.of(choice("keytype", "virtual", "physical"), list("crate", "crazycrates-crates"), choice("amount", "1", "5", "10", "64"), player("player")), false),
            new CommandAction("open", Material.CHEST, true, nodes("open"), List.of("crazycrates open {crate} {keytype}"),
                    List.of(list("crate", "crazycrates-crates"), choice("keytype", "virtual", "physical")), false),
            new CommandAction("set", Material.ENDER_CHEST, true, nodes("set"), List.of("crazycrates set {crate}"), List.of(list("crate", "crazycrates-crates")), false),
            new CommandAction("list", Material.BOOK, true, nodes("list"), List.of("crazycrates list"), List.of(), false),
            new CommandAction("reload", Material.REPEATER, true, nodes("reload"), List.of("crazycrates reload"), List.of(), false)));
}
