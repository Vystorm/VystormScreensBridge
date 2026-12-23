package at.esoren.vystormmenus.heroes;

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
 * The Heroes menu (facts in COMMANDS-RESEARCH.md). Every button sends Heroes's own command as the player; the
 * permission nodes only decide what is shown, Heroes itself still checks every command.
 */
@SuppressWarnings("unused")
public final class Menu {
    private Menu() {}

    /**
     * Heroes: class, race and profession choice have Heroes' own menu ({@code /hero menu}, through the chest bridge);
     * this menu has what only exists as commands: skills, stats, binds, the party, and admin tools.
     */
    public static final CommandMenu HEROES = new CommandMenu("Heroes", "heroes", "heroes", "heroesmenu", Material.IRON_SWORD, "CHARACTER", List.of(
            // its own windows: the character menu (classes, races, professions) and the attribute window
            window("menu", Material.DIAMOND_SWORD, false, List.of("heroes.menu"), "hero menu"),
            window("attributes", Material.ANVIL, false, List.of(), "attributes"),
            free("skills", Material.ENCHANTED_BOOK, "skills"),
            free("choose", Material.IRON_HELMET, "hero choose {heroclass}", name("heroclass")),
            free("prof", Material.IRON_PICKAXE, "hero prof {heroclass}", name("heroclass")),
            free("who", Material.SPYGLASS, "hero who {player}", player("player")),
            free("cooldowns", Material.CLOCK, "cd"),
            free("stats", Material.BOOK, "stats"),
            free("level", Material.EXPERIENCE_BOTTLE, "hero level"),
            use("exp", Material.GLOWSTONE_DUST, "heroes.player.exp", "exp"),
            free("mana", Material.LAPIS_LAZULI, "mana"),
            free("paths", Material.MAP, "hero paths"),
            free("progress", Material.WRITABLE_BOOK, "hero progress"),
            use("leaderboard", Material.GOLD_BLOCK, "heroes.leaderboard", "hero leaderboard"),
            use("bind", Material.BLAZE_ROD, "heroes.bind", "bind {skill}", name("skill")),
            free("infobar", Material.NAME_TAG, "hero infobar"),
            free("partyinvite", Material.PAPER, "party invite {player}", player("player")),
            free("partyaccept", Material.LIME_DYE, "party accept {player}", player("player")),
            free("partywho", Material.BOOK, "party who"),
            free("partyleave", Material.RED_DYE, "party leave"),
            free("partykick", Material.LEATHER_BOOTS, "party kick {player}", player("player")),
            free("partylead", Material.GOLDEN_HELMET, "party lead {player}", player("player")),
            free("partypvp", Material.IRON_SWORD, "party pvp"),
            // Heroes asks its own /hero confirm; the button answers it after our confirmation (checked on Heroes 1.11.6, 26.3)
            new CommandAction("reset", Material.TNT, false, List.of("heroes.reset"), List.of("hero reset", "wait 10", "hero confirm"), List.of(), true),
            admin("setclass", Material.DIAMOND_SWORD, List.of("heroes.admin.class"), "hero admin class {player} {heroclass}", player("player"), name("heroclass")),
            admin("setlevel", Material.EXPERIENCE_BOTTLE, List.of("heroes.admin.level"), "hero admin level {player} {heroclass} {level}",
                    player("player"), name("heroclass"), choice("level", "1", "10", "25", "50")),
            admin("adminstats", Material.BOOK, List.of("heroes.admin.stats"), "hero admin stats {player}", player("player")),
            admin("admincooldown", Material.CLOCK, List.of("heroes.admin.cooldown"), "hero admin cooldown {player}", player("player")),
            // no "save all": /hero admin saveall only prints the help page in Heroes 1.11.6, also typed by hand
            confirmed(admin("resetrace", Material.TNT, List.of("heroes.admin.resetrace"), "hero admin resetrace {player}", player("player")))));
}
