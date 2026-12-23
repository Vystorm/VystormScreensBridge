package at.esoren.vystormmenus.iris;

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
 * The Iris menu (facts in COMMANDS-RESEARCH.md). Every button sends Iris's own command as the player; the
 * permission nodes only decide what is shown, Iris itself still checks every command.
 */
@SuppressWarnings("unused")
public final class Menu {
    private Menu() {}

    private static final List<String> IRIS_ALL = List.of("iris.all");

    /**
     * Iris (admin only, node {@code iris.all}): its commands take named values ({@code radius=1000}). Pregen runs
     * without Iris' desktop window ({@code gui=false}); remove asks first. Download installs a dimension pack (Iris needs
     * a server restart after it before create or studio can use the pack).
     */
    public static final CommandMenu IRIS = new CommandMenu("Iris", "iris", "iris", "irismenu", Material.END_PORTAL_FRAME, "ADMIN", List.of(
            admin("create", Material.GRASS_BLOCK, IRIS_ALL, "iris create name={name}", name("name")),
            // Iris 4.3.8 creates nothing until its dimension pack is installed ("pack 'overworld' is not installed. Install it
            // with /iris download pack=overworld and restart the server"; seen on the real plugin, round 5)
            admin("download", Material.HOPPER, IRIS_ALL, "iris download pack={name}", name("name")),
            admin("pregen", Material.LIME_CONCRETE, IRIS_ALL, "iris pregen start radius={radius} world={world} gui=false",
                    choice("radius", "500", "1000", "2500", "5000"), list("world", "worlds")),
            admin("pregenpause", Material.YELLOW_CONCRETE, IRIS_ALL, "iris pregen pause"),
            admin("pregenstatus", Material.CLOCK, IRIS_ALL, "iris pregen status"),
            admin("pregenstop", Material.RED_CONCRETE, IRIS_ALL, "iris pregen stop"),
            admin("studioopen", Material.ENDER_EYE, IRIS_ALL, "iris studio open dimension={name}", name("name")),
            admin("studioclose", Material.ENDER_PEARL, IRIS_ALL, "iris studio close"),
            admin("evacuate", Material.MINECART, IRIS_ALL, "iris evacuate world={world}", list("world", "worlds")),
            confirmed(admin("remove", Material.LAVA_BUCKET, IRIS_ALL, "iris remove world={world}", list("world", "worlds"))),
            admin("height", Material.LADDER, IRIS_ALL, "iris height"),
            admin("whatbiome", Material.OAK_SAPLING, IRIS_ALL, "iris what biome"),
            admin("version", Material.PAPER, IRIS_ALL, "iris version"),
            admin("reload", Material.REPEATER, IRIS_ALL, "iris reload")));
}
