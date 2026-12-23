package at.esoren.vystormmenus.chunky;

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
 * The Chunky menu (facts in COMMANDS-RESEARCH.md). Every button sends Chunky's own command as the player; the
 * permission nodes only decide what is shown, Chunky itself still checks every command.
 */
@SuppressWarnings("unused")
public final class Menu {
    private Menu() {}

    /**
     * Chunky (plugin.yml of Chunky 1.4): an admin tool. Start sets world, shape, radius and centre one line at a time,
     * then starts; cancel asks Chunky's own confirmation, which the button answers after the player confirmed with us.
     */
    public static final CommandMenu CHUNKY = new CommandMenu("Chunky", "chunky", "chunky", "chunkymenu", Material.GRASS_BLOCK, "ADMIN", List.of(
            new CommandAction("start", Material.LIME_CONCRETE, true, List.of("chunky.command.start"),
                    List.of("chunky world {world}", "chunky shape {shape}", "chunky radius {radius}", "chunky {centre}", "chunky start"),
                    List.of(list("world", "worlds"), choice("shape", "square", "circle"), choice("radius", "500", "1000", "2500", "5000", "10000"),
                            choice("centre", "spawn", "center")), false),
            new CommandAction("startborder", Material.STRUCTURE_VOID, true, List.of("chunky.command.start"), List.of("chunky world {world}", "chunky worldborder", "chunky start"), List.of(list("world", "worlds")), false),
            admin("pause", Material.YELLOW_CONCRETE, List.of("chunky.command.pause"), "chunky pause"),
            admin("continue", Material.LIME_DYE, List.of("chunky.command.continue"), "chunky continue"),
            admin("progress", Material.CLOCK, List.of("chunky.command.progress"), "chunky progress"),
            admin("selection", Material.MAP, List.of("chunky.command.selection"), "chunky selection"),
            admin("pattern", Material.FILLED_MAP, List.of("chunky.command.pattern"), "chunky pattern {pattern}", choice("pattern", "concentric", "loop", "spiral")),
            new CommandAction("cancel", Material.BARRIER, true, List.of("chunky.command.cancel"), List.of("chunky cancel", "chunky confirm"), List.of(), true),
            admin("silent", Material.BELL, List.of("chunky.command.silent"), "chunky silent"),
            admin("quiet", Material.NOTE_BLOCK, List.of("chunky.command.quiet"), "chunky quiet {amount}", choice("amount", "1", "10", "60", "300")),
            admin("reload", Material.REPEATER, List.of("chunky.command.reload"), "chunky reload")));
}
