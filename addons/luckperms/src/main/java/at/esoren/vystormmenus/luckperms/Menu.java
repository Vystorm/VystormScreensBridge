package at.esoren.vystormmenus.luckperms;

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
 * The LuckPerms menu (facts in COMMANDS-RESEARCH.md). Every button sends LuckPerms's own command as the player; the
 * permission nodes only decide what is shown, LuckPerms itself still checks every command.
 */
@SuppressWarnings("unused")
public final class Menu {
    private Menu() {}

    public static final CommandMenu LUCKPERMS = new CommandMenu("LuckPerms", "luckperms", "luckperms", "lpmenu", Material.WRITABLE_BOOK, "ADMIN", List.of(
            admin("userinfo", Material.PLAYER_HEAD, List.of("luckperms.user.info"), "lp user {player} info", player("player")),
            admin("parentset", Material.GOLDEN_HELMET, List.of("luckperms.user.parent.set"), "lp user {player} parent set {group}",
                    player("player"), list("group", "groups")),
            admin("parentadd", Material.IRON_HELMET, List.of("luckperms.user.parent.add"), "lp user {player} parent add {group}",
                    player("player"), list("group", "groups")),
            admin("parentremove", Material.LEATHER_HELMET, List.of("luckperms.user.parent.remove"), "lp user {player} parent remove {group}",
                    player("player"), list("group", "groups")),
            admin("userperm", Material.TRIPWIRE_HOOK, List.of("luckperms.user.permission.set"), "lp user {player} permission set {node} {value}",
                    player("player"), node("node"), choice("value", "true", "false")),
            admin("usercheck", Material.SPYGLASS, List.of("luckperms.user.permission.check"), "lp user {player} permission check {node}",
                    player("player"), node("node")),
            admin("userunset", Material.SHEARS, List.of("luckperms.user.permission.unset"), "lp user {player} permission unset {node}",
                    player("player"), node("node")),
            admin("groupinfo", Material.BOOK, List.of("luckperms.group.info"), "lp group {group} info", list("group", "groups")),
            admin("groupperm", Material.TRIPWIRE_HOOK, List.of("luckperms.group.permission.set"), "lp group {group} permission set {node} {value}",
                    list("group", "groups"), node("node"), choice("value", "true", "false")),
            admin("groupunset", Material.SHEARS, List.of("luckperms.group.permission.unset"), "lp group {group} permission unset {node}",
                    list("group", "groups"), node("node")),
            admin("creategroup", Material.EMERALD, List.of("luckperms.creategroup"), "lp creategroup {name}", name("name")),
            confirmed(admin("deletegroup", Material.BARRIER, List.of("luckperms.deletegroup"), "lp deletegroup {group}", list("group", "groups"))),
            admin("listgroups", Material.PAPER, List.of("luckperms.listgroups"), "lp listgroups"),
            admin("editor", Material.WRITABLE_BOOK, List.of("luckperms.editor"), "lp editor"),
            admin("sync", Material.REPEATER, List.of("luckperms.sync"), "lp sync")));
}
