package at.esoren.vystormmenus.deluxemenus;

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
 * The DeluxeMenus menu (round 8, facts in COMMANDS-RESEARCH.md): open one of the server's menus for yourself or for a
 * player, list them, reload. The menu names come from DeluxeMenus' own config.yml ({@code gui_menus}), read as a file.
 */
@SuppressWarnings("unused")
public final class Menu {
    private Menu() {}

    public static final CommandMenu DELUXEMENUS = new CommandMenu("DeluxeMenus", "deluxemenus", "deluxemenus", "dmmenu", Material.CHEST, "ADMIN", List.of(
            new CommandAction("open", Material.CHEST, false, List.of("deluxemenus.open", "deluxemenus.admin"), List.of("deluxemenus open {menu}"),
                    List.of(list("menu", "deluxemenus-menus")), false),
            new CommandAction("openfor", Material.ENDER_CHEST, true, List.of("deluxemenus.open.others", "deluxemenus.admin"),
                    List.of("deluxemenus open {menu} {player}"), List.of(list("menu", "deluxemenus-menus"), player("player")), false),
            new CommandAction("list", Material.BOOK, true, List.of("deluxemenus.list", "deluxemenus.admin"), List.of("deluxemenus list"), List.of(), false),
            new CommandAction("reload", Material.REPEATER, true, List.of("deluxemenus.reload", "deluxemenus.admin"), List.of("deluxemenus reload"), List.of(), false)));
}
