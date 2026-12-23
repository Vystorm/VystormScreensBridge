package at.esoren.vystormmenus.citizens;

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
 * The Citizens menu (facts in COMMANDS-RESEARCH.md). Every button sends Citizens's own command as the player; the
 * permission nodes only decide what is shown, Citizens itself still checks every command.
 */
@SuppressWarnings("unused")
public final class Menu {
    private Menu() {}

    /**
     * Citizens (NPC editing is for admins): the NPC list comes from the Citizens API. Its own NPC configurator window
     * ({@code /npc configgui}) goes through the chest bridge and is not repeated here.
     */
    public static final CommandMenu CITIZENS = new CommandMenu("Citizens", "citizens", "citizens", "npcmenu", Material.VILLAGER_SPAWN_EGG, "ADMIN", List.of(
            // its own window for the selected NPC (Citizens answers "an NPC must be selected" otherwise)
            window("configgui", Material.WRITABLE_BOOK, true, List.of("citizens.npc.configgui"), "npc configgui"),
            admin("create", Material.VILLAGER_SPAWN_EGG, List.of("citizens.npc.create"), "npc create {name}", name("name")),
            admin("select", Material.LEAD, List.of("citizens.npc.select"), "npc select {npc}", list("npc", "npcs")),
            admin("list", Material.BOOK, List.of("citizens.npc.list"), "npc list"),
            admin("tphere", Material.ENDER_EYE, List.of("citizens.npc.tphere"), "npc tphere"),
            admin("tp", Material.ENDER_PEARL, List.of("citizens.npc.tp"), "npc tp"),
            admin("rename", Material.NAME_TAG, List.of("citizens.npc.rename"), "npc rename {name}", name("name")),
            admin("skin", Material.PLAYER_HEAD, List.of("citizens.npc.skin"), "npc skin {skin}", name("skin")),
            admin("type", Material.ZOMBIE_SPAWN_EGG, List.of("citizens.npc.type"), "npc type {mob}", list("mob", "mobs")),
            admin("equip", Material.IRON_CHESTPLATE, List.of("citizens.npc.equip"), "npc equip"),
            admin("text", Material.OAK_SIGN, List.of("citizens.npc.text"), "npc text"),
            admin("path", Material.RAIL, List.of("citizens.npc.path"), "npc path"),
            admin("lookclose", Material.SPYGLASS, List.of("citizens.npc.lookclose"), "npc lookclose"),
            admin("glowing", Material.GLOWSTONE_DUST, List.of("citizens.npc.glowing"), "npc glowing"),
            admin("nameplate", Material.BIRCH_SIGN, List.of("citizens.npc.nameplate"), "npc nameplate"),
            admin("vulnerable", Material.SHIELD, List.of("citizens.npc.vulnerable"), "npc vulnerable"),
            admin("gravity", Material.FEATHER, List.of("citizens.npc.gravity"), "npc gravity"),
            admin("sitting", Material.OAK_STAIRS, List.of("citizens.npc.sitting"), "npc sitting"),
            admin("copy", Material.PAPER, List.of("citizens.npc.copy"), "npc copy"),
            admin("spawn", Material.LIME_DYE, List.of("citizens.npc.spawn"), "npc spawn {npc}", list("npc", "npcs")),
            admin("despawn", Material.GRAY_DYE, List.of("citizens.npc.despawn"), "npc despawn"),
            confirmed(admin("remove", Material.BARRIER, List.of("citizens.npc.remove"), "npc remove")),
            admin("save", Material.WRITABLE_BOOK, List.of("citizens.admin"), "citizens save"),
            // Citizens asks to type /citizens reload a second time (it loads from disk without saving): our confirmation first
            new CommandAction("reload", Material.REPEATER, true, List.of("citizens.admin"), List.of("citizens reload", "citizens reload"), List.of(), true)));
}
