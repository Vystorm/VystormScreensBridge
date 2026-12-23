package at.esoren.vystormmenus.crazyauctions;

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
 * The CrazyAuctions menu (round 8): its own windows (market, expired and listed items) and selling or bidding the item
 * in hand at a chosen price. The windows then show as shader menus through this add-on's chest part.
 */
@SuppressWarnings("unused")
public final class Menu {
    private Menu() {}

    private static final String[] PRICES = { "10", "50", "100", "500", "1000", "5000" };

    public static final CommandMenu CRAZYAUCTIONS = new CommandMenu("CrazyAuctions", "crazyauctions", "crazyauctions", "auctionmenu", Material.GOLD_INGOT, "CHARACTER", List.of(
            window("market", Material.CHEST, false, List.of("crazyauctions.access"), "crazyauctions"),
            use("sell", Material.EMERALD, "crazyauctions.sell", "crazyauctions sell {price}", choice("price", PRICES)),
            use("bid", Material.GOLD_NUGGET, "crazyauctions.bid", "crazyauctions bid {price}", choice("price", PRICES)),
            window("expired", Material.CLOCK, false, List.of("crazyauctions.access"), "crazyauctions expired"),
            window("listed", Material.BOOK, false, List.of("crazyauctions.access"), "crazyauctions listed"),
            use("view", Material.SPYGLASS, "crazyauctions.view", "crazyauctions view {player}", player("player")),
            admin("reload", Material.REPEATER, List.of("crazyauctions.reload"), "crazyauctions reload")));
}
