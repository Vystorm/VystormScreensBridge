package at.esoren.vystormmenus.worldedit;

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
 * The WorldEdit menu (facts in COMMANDS-RESEARCH.md). Every button sends WorldEdit's own command as the player; the
 * permission nodes only decide what is shown, WorldEdit itself still checks every command.
 */
@SuppressWarnings("unused")
public final class Menu {
    private Menu() {}

    /**
     * WorldEdit 7: its commands start with a slash of their own ({@code //wand}), so the lines name {@code /wand} and
     * the menu sends {@code worldedit:/wand}. Permissions from the {@code @CommandPermissions} of WorldEdit 7.4.7.
     * {@code //desel} has no permission of its own; the menu shows it to players who may set positions.
     */
    public static final String BLOCK_RADIUS = "3,5,10,20";

    public static final CommandMenu WORLDEDIT = new CommandMenu("WorldEdit", "worldedit", "worldedit", "wemenu", Material.WOODEN_AXE, "BUILDING", List.of(
            use("wand", Material.WOODEN_AXE, "worldedit.wand", "/wand"),
            use("pos1", Material.LIME_BANNER, "worldedit.selection.pos", "/pos1"),
            use("pos2", Material.RED_BANNER, "worldedit.selection.pos", "/pos2"),
            use("hpos1", Material.LIME_DYE, "worldedit.selection.hpos", "/hpos1"),
            use("hpos2", Material.RED_DYE, "worldedit.selection.hpos", "/hpos2"),
            use("size", Material.PAPER, "worldedit.selection.size", "/size"),
            use("expand", Material.LADDER, "worldedit.selection.expand", "/expand vert"),
            use("desel", Material.STRUCTURE_VOID, "worldedit.selection.pos", "/desel"),
            use("copy", Material.PAPER, "worldedit.clipboard.copy", "/copy"),
            confirmed(use("cut", Material.SHEARS, "worldedit.clipboard.cut", "/cut")),
            use("paste", Material.SLIME_BALL, "worldedit.clipboard.paste", "/paste"),
            use("rotate", Material.COMPASS, "worldedit.clipboard.rotate", "/rotate {degrees}", choice("degrees", "90", "180", "270")),
            use("flip", Material.ITEM_FRAME, "worldedit.clipboard.flip", "/flip"),
            use("clearclipboard", Material.BUCKET, "worldedit.clipboard.clear", "clearclipboard"),
            use("undo", Material.ARROW, "worldedit.history.undo", "/undo"),
            use("redo", Material.SPECTRAL_ARROW, "worldedit.history.redo", "/redo"),
            use("set", Material.STONE, "worldedit.region.set", "/set {block}", name("block")),
            use("replace", Material.COBBLESTONE, "worldedit.region.replace", "/replace {from} {to}", name("from"), name("to")),
            use("walls", Material.BRICKS, "worldedit.region.walls", "/walls {block}", name("block")),
            use("faces", Material.GLASS, "worldedit.region.faces", "/faces {block}", name("block")),
            use("overlay", Material.MOSS_CARPET, "worldedit.region.overlay", "/overlay {block}", name("block")),
            use("naturalize", Material.GRASS_BLOCK, "worldedit.region.naturalize", "/naturalize"),
            use("smooth", Material.SAND, "worldedit.region.smooth", "/smooth {amount}", choice("amount", "1", "3", "5")),
            use("stack", Material.OAK_PLANKS, "worldedit.region.stack", "/stack {amount}", choice("amount", "1", "2", "3", "5", "10")),
            use("move", Material.PISTON, "worldedit.region.move", "/move {amount}", choice("amount", "1", "5", "10")),
            use("sphere", Material.SNOWBALL, "worldedit.generation.sphere", "/sphere {block} {radius}", name("block"), choice("radius", BLOCK_RADIUS.split(","))),
            use("cyl", Material.BARREL, "worldedit.generation.cylinder", "/cyl {block} {radius}", name("block"), choice("radius", BLOCK_RADIUS.split(","))),
            use("hsphere", Material.GLASS, "worldedit.generation.sphere", "/hsphere {block} {radius}", name("block"), choice("radius", BLOCK_RADIUS.split(","))),
            use("hcyl", Material.CAULDRON, "worldedit.generation.cylinder", "/hcyl {block} {radius}", name("block"), choice("radius", BLOCK_RADIUS.split(","))),
            use("pyramid", Material.SANDSTONE, "worldedit.generation.pyramid", "/pyramid {block} {radius}", name("block"), choice("radius", BLOCK_RADIUS.split(","))),
            use("drain", Material.SPONGE, "worldedit.drain", "/drain {radius}", choice("radius", BLOCK_RADIUS.split(","))),
            use("fixwater", Material.WATER_BUCKET, "worldedit.fixwater", "fixwater {radius}", choice("radius", BLOCK_RADIUS.split(","))),
            confirmed(use("butcher", Material.IRON_SWORD, "worldedit.butcher", "butcher {radius}", choice("radius", BLOCK_RADIUS.split(",")))),
            confirmed(admin("regen", Material.TNT, List.of("worldedit.regen"), "/regen")),
            admin("reload", Material.REPEATER, List.of("worldedit.reload"), "worldedit reload")));
}
