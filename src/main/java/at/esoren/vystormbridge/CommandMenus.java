package at.esoren.vystormbridge;

import static at.esoren.vystormbridge.CommandAction.Param.choice;
import static at.esoren.vystormbridge.CommandAction.Param.list;
import static at.esoren.vystormbridge.CommandAction.Param.name;
import static at.esoren.vystormbridge.CommandAction.Param.node;
import static at.esoren.vystormbridge.CommandAction.Param.optionalPlayer;
import static at.esoren.vystormbridge.CommandAction.Param.player;

import java.util.List;
import org.bukkit.Material;

/**
 * The built-in command menus (facts in COMMANDS-RESEARCH.md). Every button sends the plugin's own command as the
 * player; the permission nodes only decide what is shown, the plugin itself still checks every command.
 */
final class CommandMenus {
    private CommandMenus() {}

    private static CommandAction use(String id, Material icon, String permission, String line, CommandAction.Param... params) {
        return new CommandAction(id, icon, false, List.of(permission), List.of(line), List.of(params), false);
    }

    private static CommandAction admin(String id, Material icon, List<String> permissions, String line, CommandAction.Param... params) {
        return new CommandAction(id, icon, true, permissions, List.of(line), List.of(params), false);
    }

    /** A player command the plugin gives everyone (no permission node of its own). */
    private static CommandAction free(String id, Material icon, String line, CommandAction.Param... params) {
        return new CommandAction(id, icon, false, List.of(), List.of(line), List.of(params), false);
    }

    private static CommandAction confirmed(CommandAction action) {
        return new CommandAction(action.id(), action.icon(), action.admin(), action.permissions(), action.lines(), action.params(), true, action.plugin(), action.window());
    }

    /**
     * A button that opens the plugin's OWN window (decision D-294 point 3): it runs the plugin's GUI command as the
     * player, shown only with that command's permission (none listed = the plugin gives it to everyone). The window then
     * goes through the chest bridge like any menu of that plugin.
     */
    private static CommandAction window(String id, Material icon, boolean admin, List<String> permissions, String line) {
        return new CommandAction(id, icon, admin, permissions, List.of(line), List.of(), false, "", true);
    }

    static final String TIME_CHOICES = "1h,6h,1d,3d,7d,30d";
    static final String RADIUS_CHOICES = "5,10,20,50,100,#global";

    static final CommandMenu ESSENTIALS = new CommandMenu("Essentials", "essentials", "essentials", "essmenu", Material.NETHER_STAR, "CHARACTER", List.of(
            use("home", Material.RED_BED, "essentials.home", "home {home}", list("home", "homes")),
            use("sethome", Material.WHITE_BED, "essentials.sethome", "sethome {name}", name("name")),
            confirmed(use("delhome", Material.BARRIER, "essentials.delhome", "delhome {home}", list("home", "homes"))),
            use("warp", Material.ENDER_PEARL, "essentials.warp", "warp {warp}", list("warp", "warps")),
            // /spawn belongs to EssentialsSpawn, the EssentialsX add-on: own namespace, shown only while it is installed
            new CommandAction("spawn", Material.COMPASS, false, List.of("essentials.spawn"), List.of("essentialsspawn:spawn"), List.of(), false, "EssentialsSpawn"),
            use("back", Material.RECOVERY_COMPASS, "essentials.back", "back"),
            use("tpa", Material.ENDER_EYE, "essentials.tpa", "tpa {player}", player("player")),
            use("tpahere", Material.LEAD, "essentials.tpahere", "tpahere {player}", player("player")),
            use("tpaccept", Material.LIME_DYE, "essentials.tpaccept", "tpaccept"),
            use("tpdeny", Material.RED_DYE, "essentials.tpdeny", "tpdeny"),
            use("kit", Material.CHEST_MINECART, "essentials.kit", "kit {kit}", list("kit", "kits", "essentials.kits.{value}")),
            use("nick", Material.NAME_TAG, "essentials.nick", "nick {name}", name("name")),
            use("afk", Material.CLOCK, "essentials.afk", "afk"),
            use("balance", Material.GOLD_INGOT, "essentials.balance", "balance"),
            admin("gamemode", Material.GRASS_BLOCK, List.of("essentials.gamemode"), "gamemode {mode}",
                    choice("mode", "survival", "creative", "adventure", "spectator")),
            admin("time", Material.SUNFLOWER, List.of("essentials.time.set"), "time {time}", choice("time", "day", "noon", "night", "midnight")),
            admin("weather", Material.WATER_BUCKET, List.of("essentials.weather"), "weather {weather}", choice("weather", "sun", "storm", "thunder")),
            admin("fly", Material.FEATHER, List.of("essentials.fly"), "fly"),
            admin("god", Material.TOTEM_OF_UNDYING, List.of("essentials.god"), "god"),
            admin("heal", Material.GOLDEN_APPLE, List.of("essentials.heal"), "heal"),
            admin("feed", Material.COOKED_BEEF, List.of("essentials.feed"), "feed"),
            admin("tp", Material.ENDER_PEARL, List.of("essentials.tp"), "tp {player}", player("player")),
            admin("setwarp", Material.LODESTONE, List.of("essentials.setwarp"), "setwarp {name}", name("name")),
            confirmed(admin("delwarp", Material.BARRIER, List.of("essentials.delwarp"), "delwarp {warp}", list("warp", "warps")))));

    /** WorldGuard checks most region commands per region (own/member/any); the menu shows a button when any applies. */
    private static List<String> region(String sub) {
        return List.of("worldguard.region." + sub, "worldguard.region." + sub + ".*", "worldguard.region." + sub + ".own.*",
                "worldguard.region." + sub + ".member.*");
    }

    static final List<String> FLAGS = List.of("pvp", "build", "block-break", "block-place", "use", "interact", "chest-access",
            "mob-spawning", "creeper-explosion", "tnt", "fire-spread", "entry", "exit", "item-drop", "fall-damage");

    static final CommandMenu WORLDGUARD = new CommandMenu("WorldGuard", "worldguard", "worldguard", "wgmenu", Material.SHIELD, "BUILDING", List.of(
            new CommandAction("here", Material.MAP, false, region("info"), List.of("rg info"), List.of(), false),
            new CommandAction("info", Material.BOOK, false, region("info"), List.of("rg info {region}"), List.of(list("region", "regions")), false),
            use("claim", Material.OAK_FENCE, "worldguard.region.claim", "rg claim {name}", name("name")),
            new CommandAction("addmember", Material.PLAYER_HEAD, false, region("addmember"), List.of("rg addmember {region} {player}"),
                    List.of(list("region", "regions"), player("player")), false),
            new CommandAction("removemember", Material.SKELETON_SKULL, false, region("removemember"), List.of("rg removemember {region} {player}"),
                    List.of(list("region", "regions"), player("player")), false),
            admin("define", Material.GOLDEN_AXE, List.of("worldguard.region.define"), "rg define {name}", name("name")),
            admin("redefine", Material.WOODEN_AXE, region("redefine"), "rg redefine {region}", list("region", "regions")),
            admin("flag", Material.WHITE_BANNER, region("flag.regions"), "rg flag {region} {flag} {value}",
                    list("region", "regions"), choice("flag", FLAGS.toArray(String[]::new)), choice("value", "allow", "deny")),
            admin("unflag", Material.GRAY_BANNER, region("flag.regions"), "rg flag {region} {flag}",
                    list("region", "regions"), choice("flag", FLAGS.toArray(String[]::new))),
            admin("addowner", Material.GOLDEN_HELMET, region("addowner"), "rg addowner {region} {player}", list("region", "regions"), player("player")),
            admin("select", Material.STICK, region("select"), "rg select {region}", list("region", "regions")),
            admin("teleport", Material.ENDER_PEARL, region("teleport"), "rg teleport {region}", list("region", "regions")),
            confirmed(admin("remove", Material.BARRIER, region("remove"), "rg remove {region}", list("region", "regions"))),
            admin("reload", Material.REPEATER, List.of("worldguard.reload"), "wg reload")));

    static final CommandMenu COREPROTECT = new CommandMenu("CoreProtect", "coreprotect", "coreprotect", "comenu", Material.SPYGLASS, "ADMIN", List.of(
            admin("inspect", Material.SPYGLASS, List.of("coreprotect.inspect"), "co inspect"),
            admin("near", Material.COMPASS, List.of("coreprotect.lookup.near", "coreprotect.lookup"), "co near"),
            admin("lookup", Material.BOOK, List.of("coreprotect.lookup"), "co lookup [u:{user}] t:{time} r:{radius}",
                    optionalPlayer("user"), choice("time", TIME_CHOICES.split(",")), choice("radius", RADIUS_CHOICES.split(","))),
            confirmed(admin("rollback", Material.CLOCK, List.of("coreprotect.rollback"), "co rollback [u:{user}] t:{time} r:{radius}",
                    optionalPlayer("user"), choice("time", TIME_CHOICES.split(",")), choice("radius", RADIUS_CHOICES.split(",")))),
            confirmed(admin("restore", Material.EXPERIENCE_BOTTLE, List.of("coreprotect.restore"), "co restore [u:{user}] t:{time} r:{radius}",
                    optionalPlayer("user"), choice("time", TIME_CHOICES.split(",")), choice("radius", RADIUS_CHOICES.split(",")))),
            confirmed(admin("undo", Material.ARROW, List.of("coreprotect.rollback", "coreprotect.restore"), "co undo")),
            admin("status", Material.PAPER, List.of("coreprotect.status"), "co status")));

    static final CommandMenu MULTIVERSE = new CommandMenu("Multiverse-Core", "multiverse", "multiverse-core", "mvmenu", Material.FILLED_MAP, "WORLD", List.of(
            use("tp", Material.ENDER_PEARL, "multiverse.teleport.self.w", "mv tp {world}", list("world", "worlds")),
            new CommandAction("spawn", Material.COMPASS, false, List.of("multiverse.core.spawn.self", "multiverse.core.spawn"), List.of("mv spawn"), List.of(), false),
            use("list", Material.BOOK, "multiverse.core.list.worlds", "mv list"),
            admin("info", Material.PAPER, List.of("multiverse.core.info"), "mv info {world}", list("world", "worlds")),
            admin("setspawn", Material.RED_BED, List.of("multiverse.core.spawn.set"), "mv setspawn"),
            admin("create", Material.GRASS_BLOCK, List.of("multiverse.core.create"), "mv create {name} {environment}",
                    name("name"), choice("environment", "normal", "nether", "the_end")),
            admin("load", Material.LIME_DYE, List.of("multiverse.core.load"), "mv load {name}", name("name")),
            confirmed(admin("unload", Material.GRAY_DYE, List.of("multiverse.core.unload"), "mv unload {world}", list("world", "worlds"))),
            // Multiverse 5 asks its own "/mv confirm <number>" (use-confirm-otp, on by default) with a random number, so
            // the button cannot answer it: after our confirmation the player answers Multiverse's prompt in chat
            confirmed(admin("delete", Material.LAVA_BUCKET, List.of("multiverse.core.delete"), "mv delete {world}", list("world", "worlds"))),
            confirmed(admin("regen", Material.TNT, List.of("multiverse.core.regen"), "mv regen {world}", list("world", "worlds"))),
            admin("reload", Material.REPEATER, List.of("multiverse.core.reload"), "mv reload")));

    static final CommandMenu LUCKPERMS = new CommandMenu("LuckPerms", "luckperms", "luckperms", "lpmenu", Material.WRITABLE_BOOK, "ADMIN", List.of(
            admin("userinfo", Material.PLAYER_HEAD, List.of("luckperms.user.info"), "lp user {player} info", player("player")),
            admin("parentset", Material.GOLDEN_HELMET, List.of("luckperms.user.parent.set"), "lp user {player} parent set {group}",
                    player("player"), list("group", "groups")),
            admin("parentadd", Material.IRON_HELMET, List.of("luckperms.user.parent.add"), "lp user {player} parent add {group}",
                    player("player"), list("group", "groups")),
            admin("parentremove", Material.LEATHER_HELMET, List.of("luckperms.user.parent.remove"), "lp user {player} parent remove {group}",
                    player("player"), list("group", "groups")),
            admin("userperm", Material.TRIPWIRE_HOOK, List.of("luckperms.user.permission.set"), "lp user {player} permission set {node} {value}",
                    player("player"), node("node"), choice("value", "true", "false")),
            admin("groupinfo", Material.BOOK, List.of("luckperms.group.info"), "lp group {group} info", list("group", "groups")),
            admin("groupperm", Material.TRIPWIRE_HOOK, List.of("luckperms.group.permission.set"), "lp group {group} permission set {node} {value}",
                    list("group", "groups"), node("node"), choice("value", "true", "false")),
            admin("creategroup", Material.EMERALD, List.of("luckperms.creategroup"), "lp creategroup {name}", name("name")),
            confirmed(admin("deletegroup", Material.BARRIER, List.of("luckperms.deletegroup"), "lp deletegroup {group}", list("group", "groups"))),
            admin("listgroups", Material.PAPER, List.of("luckperms.listgroups"), "lp listgroups"),
            admin("editor", Material.WRITABLE_BOOK, List.of("luckperms.editor"), "lp editor"),
            admin("sync", Material.REPEATER, List.of("luckperms.sync"), "lp sync")));

    /**
     * WorldEdit 7: its commands start with a slash of their own ({@code //wand}), so the lines name {@code /wand} and
     * the menu sends {@code worldedit:/wand}. Permissions from the {@code @CommandPermissions} of WorldEdit 7.4.7.
     * {@code //desel} has no permission of its own; the menu shows it to players who may set positions.
     */
    static final String BLOCK_RADIUS = "3,5,10,20";

    static final CommandMenu WORLDEDIT = new CommandMenu("WorldEdit", "worldedit", "worldedit", "wemenu", Material.WOODEN_AXE, "BUILDING", List.of(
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
            use("undo", Material.ARROW, "worldedit.history.undo", "/undo"),
            use("redo", Material.SPECTRAL_ARROW, "worldedit.history.redo", "/redo"),
            use("set", Material.STONE, "worldedit.region.set", "/set {block}", name("block")),
            use("replace", Material.COBBLESTONE, "worldedit.region.replace", "/replace {from} {to}", name("from"), name("to")),
            use("walls", Material.BRICKS, "worldedit.region.walls", "/walls {block}", name("block")),
            use("faces", Material.GLASS, "worldedit.region.faces", "/faces {block}", name("block")),
            use("sphere", Material.SNOWBALL, "worldedit.generation.sphere", "/sphere {block} {radius}", name("block"), choice("radius", BLOCK_RADIUS.split(","))),
            use("cyl", Material.BARREL, "worldedit.generation.cylinder", "/cyl {block} {radius}", name("block"), choice("radius", BLOCK_RADIUS.split(","))),
            confirmed(admin("regen", Material.TNT, List.of("worldedit.regen"), "/regen")),
            admin("reload", Material.REPEATER, List.of("worldedit.reload"), "worldedit reload")));

    /**
     * Chunky (plugin.yml of Chunky 1.4): an admin tool. Start sets world, shape, radius and centre one line at a time,
     * then starts; cancel asks Chunky's own confirmation, which the button answers after the player confirmed with us.
     */
    static final CommandMenu CHUNKY = new CommandMenu("Chunky", "chunky", "chunky", "chunkymenu", Material.GRASS_BLOCK, "ADMIN", List.of(
            new CommandAction("start", Material.LIME_CONCRETE, true, List.of("chunky.command.start"),
                    List.of("chunky world {world}", "chunky shape {shape}", "chunky radius {radius}", "chunky {centre}", "chunky start"),
                    List.of(list("world", "worlds"), choice("shape", "square", "circle"), choice("radius", "500", "1000", "2500", "5000", "10000"),
                            choice("centre", "spawn", "center")), false),
            admin("pause", Material.YELLOW_CONCRETE, List.of("chunky.command.pause"), "chunky pause"),
            admin("continue", Material.LIME_DYE, List.of("chunky.command.continue"), "chunky continue"),
            admin("progress", Material.CLOCK, List.of("chunky.command.progress"), "chunky progress"),
            new CommandAction("cancel", Material.BARRIER, true, List.of("chunky.command.cancel"), List.of("chunky cancel", "chunky confirm"), List.of(), true),
            admin("silent", Material.BELL, List.of("chunky.command.silent"), "chunky silent"),
            admin("reload", Material.REPEATER, List.of("chunky.command.reload"), "chunky reload")));

    /**
     * GriefPrevention 16 (plugin.yml): every player command needs {@code griefprevention.claims} (default true). The
     * trust commands work on the claim the player stands in (or all their claims outside one).
     */
    static final CommandMenu GRIEFPREVENTION = new CommandMenu("GriefPrevention", "griefprevention", "griefprevention", "gpmenu", Material.GOLDEN_SHOVEL, "BUILDING", List.of(
            // /claim needs a radius in 16.18 (usage "/claim <radius>", minimum 5; checked on the real plugin)
            use("claim", Material.GOLDEN_SHOVEL, "griefprevention.claims", "claim {radius}", choice("radius", "5", "10", "15", "25")),
            use("claimslist", Material.BOOK, "griefprevention.claims", "claimslist"),
            use("trustlist", Material.PAPER, "griefprevention.claims", "trustlist"),
            use("trust", Material.PLAYER_HEAD, "griefprevention.claims", "trust {player}", player("player")),
            use("containertrust", Material.CHEST, "griefprevention.claims", "containertrust {player}", player("player")),
            use("accesstrust", Material.OAK_DOOR, "griefprevention.claims", "accesstrust {player}", player("player")),
            // the command is /permissiontrust (there is no /managetrust in 16.18; found on the real plugin)
            use("managetrust", Material.WRITABLE_BOOK, "griefprevention.claims", "permissiontrust {player}", player("player")),
            use("untrust", Material.SKELETON_SKULL, "griefprevention.claims", "untrust {player}", player("player")),
            use("extendclaim", Material.LADDER, "griefprevention.claims", "extendclaim {amount}", choice("amount", "1", "5", "10", "25")),
            use("subdivideclaims", Material.IRON_SHOVEL, "griefprevention.claims", "subdivideclaims"),
            use("basicclaims", Material.WOODEN_SHOVEL, "griefprevention.claims", "basicclaims"),
            confirmed(use("abandonclaim", Material.BARRIER, "griefprevention.claims", "abandonclaim")),
            new CommandAction("abandonall", Material.LAVA_BUCKET, false, List.of("griefprevention.abandonallclaims"),
                    List.of("abandonallclaims confirm"), List.of(), true),
            use("trapped", Material.ENDER_PEARL, "griefprevention.trapped", "trapped"),
            admin("adminclaims", Material.DIAMOND_SHOVEL, List.of("griefprevention.adminclaims"), "adminclaims"),
            admin("ignoreclaims", Material.SPYGLASS, List.of("griefprevention.ignoreclaims"), "ignoreclaims"),
            admin("listother", Material.BOOK, List.of("griefprevention.claimslistother"), "claimslist {player}", player("player")),
            admin("bonus", Material.EMERALD, List.of("griefprevention.adjustclaimblocks"), "adjustbonusclaimblocks {player} {amount}",
                    player("player"), choice("amount", "100", "500", "1000", "-100", "-500")),
            confirmed(admin("transfer", Material.NAME_TAG, List.of("griefprevention.transferclaim"), "transferclaim {player}", player("player"))),
            confirmed(admin("deleteclaim", Material.TNT, List.of("griefprevention.deleteclaims"), "deleteclaim")),
            confirmed(admin("deleteall", Material.LAVA_BUCKET, List.of("griefprevention.deleteclaims"), "deleteallclaims {player}", player("player"))),
            admin("reload", Material.REPEATER, List.of("griefprevention.reload"), "gpreload")));

    // ---- Plugins the owner bought (round 4, decisions in COMMANDS-RESEARCH.md). Commands and Bukkit only, except the
    // Citizens API for the NPC list. Their own chest windows (CMI homes/warps/kits, Heroes class/race/profession menus,
    // the Citizens NPC configurator, the PlotSquared jukebox) are not rebuilt here: a window(...) button opens the
    // plugin's own window, and that goes through the chest bridge.

    /** mcMMO 2.3 skills; each is also a command ({@code /mining}) with the node {@code mcmmo.commands.<skill>}. */
    static final List<String> MCMMO_SKILLS = List.of("acrobatics", "alchemy", "archery", "axes", "crossbows", "excavation", "fishing",
            "herbalism", "maces", "mining", "repair", "salvage", "smelting", "spears", "swords", "taming", "tridents", "unarmed", "woodcutting");

    private static CommandAction.Param skill() { return choice("skill", MCMMO_SKILLS.toArray(String[]::new)); }

    /** mcMMO (no menus of its own): stats, skill pages, party and party teleport; admin tools for levels and XP rate. */
    static final CommandMenu MCMMO = new CommandMenu("mcMMO", "mcmmo", "mcmmo", "mcmmomenu", Material.DIAMOND_PICKAXE, "CHARACTER", List.of(
            use("stats", Material.EXPERIENCE_BOTTLE, "mcmmo.commands.mcstats", "mcstats"),
            new CommandAction("skill", Material.ENCHANTED_BOOK, false, MCMMO_SKILLS.stream().map(s -> "mcmmo.commands." + s).toList(),
                    List.of("{skill}"), List.of(list("skill", "mcmmo-skills", "mcmmo.commands.{value}")), false),
            use("top", Material.GOLD_BLOCK, "mcmmo.commands.mctop", "mctop"),
            use("rank", Material.GOLD_NUGGET, "mcmmo.commands.mcrank", "mcrank"),
            use("ability", Material.BLAZE_POWDER, "mcmmo.commands.mcability", "mcability"),
            use("cooldowns", Material.CLOCK, "mcmmo.commands.mccooldown", "mccooldown"),
            use("notify", Material.BELL, "mcmmo.commands.mcnotify", "mcnotify"),
            use("partycreate", Material.WHITE_BANNER, "mcmmo.commands.party.create", "party create {name}", name("name")),
            use("partyjoin", Material.OAK_DOOR, "mcmmo.commands.party.join", "party join {player}", player("player")),
            use("partyinvite", Material.PAPER, "mcmmo.commands.party.invite", "party invite {player}", player("player")),
            use("partyaccept", Material.LIME_DYE, "mcmmo.commands.party.accept", "party accept"),
            use("partyinfo", Material.BOOK, "mcmmo.commands.party.info", "party info"),
            use("partyquit", Material.RED_DYE, "mcmmo.commands.party.quit", "party quit"),
            use("ptp", Material.ENDER_PEARL, "mcmmo.commands.ptp", "ptp {player}", player("player")),
            use("ptpaccept", Material.ENDER_EYE, "mcmmo.commands.ptp.accept", "ptp accept"),
            admin("inspect", Material.SPYGLASS, List.of("mcmmo.commands.inspect"), "inspect {player}", player("player")),
            admin("addlevels", Material.EXPERIENCE_BOTTLE, List.of("mcmmo.commands.addlevels.others"), "addlevels {player} {skill} {amount}",
                    player("player"), skill(), choice("amount", "1", "5", "10", "50", "100")),
            admin("addxp", Material.GLOWSTONE_DUST, List.of("mcmmo.commands.addxp.others"), "addxp {player} {skill} {amount}",
                    player("player"), skill(), choice("amount", "100", "1000", "10000")),
            admin("mmoedit", Material.ANVIL, List.of("mcmmo.commands.mmoedit.others"), "mmoedit {player} {skill} {level}",
                    player("player"), skill(), choice("level", "0", "10", "50", "100", "500", "1000")),
            confirmed(admin("skillreset", Material.TNT, List.of("mcmmo.commands.skillreset.others"), "skillreset {player} {skill}", player("player"), skill())),
            admin("mcgod", Material.TOTEM_OF_UNDYING, List.of("mcmmo.commands.mcgod"), "mcgod"),
            admin("mcrefresh", Material.SUGAR, List.of("mcmmo.commands.mcrefresh"), "mcrefresh"),
            admin("xprate", Material.EMERALD, List.of("mcmmo.commands.xprate.set"), "xprate {rate} true", choice("rate", "2", "3", "5")),
            admin("xpratereset", Material.REDSTONE, List.of("mcmmo.commands.xprate.reset"), "xprate reset"),
            confirmed(admin("mcremove", Material.LAVA_BUCKET, List.of("mcmmo.commands.mcremove"), "mcremove {player}", player("player")))));

    /**
     * Lib's Disguises' own permissions for one disguise command: {@code libsdisguises.<command>.<type>} per type, the
     * wildcard, the categories {@code mob} and {@code vanilla}, or any node below (a server that grants only
     * {@code libsdisguises.disguise.cow}). Its {@code libsdisguises.seecmd.*} nodes are true for everyone (they only show
     * the command in tab completion), so they cannot decide what a player sees.
     */
    private static List<String> disguiseNodes(String command) {
        String base = "libsdisguises." + command;
        return List.of(base + ".*", base + ".mob", base + ".vanilla", base + CommandAction.ANY_BELOW);
    }

    /** A mob entry shows when the player may use that type: its own node, the wildcard, or the mob/vanilla category. */
    private static CommandAction.Param mob(String command) {
        String base = "libsdisguises." + command;
        return list("mob", "mobs", base + ".{value}|" + base + ".*|" + base + ".mob|" + base + ".vanilla");
    }

    /**
     * Lib's Disguises 26.11 (no disguise picker of its own; checked on the real plugin with PacketEvents 2.15.1, Paper
     * 26.3; it refuses 26.4): the mob list comes from Bukkit's living entity types, each entry shown only with Lib's
     * Disguises' node for that type. Viewing the own disguise and the notify bar are free in Lib's Disguises.
     */
    static final CommandMenu DISGUISES = new CommandMenu("LibsDisguises", "disguises", "libsdisguises", "disguisemenu", Material.CARVED_PUMPKIN, "CHARACTER", List.of(
            new CommandAction("disguise", Material.ZOMBIE_HEAD, false, disguiseNodes("disguise"), List.of("disguise {mob}"), List.of(mob("disguise")), false),
            new CommandAction("asplayer", Material.PLAYER_HEAD, false,
                    List.of("libsdisguises.disguise.player", "libsdisguises.disguise.*", "libsdisguises.disguise.vanilla"),
                    List.of("disguise player {player}"), List.of(player("player")), false),
            use("undisguise", Material.MILK_BUCKET, "libsdisguises.undisguise", "undisguise"),
            free("viewself", Material.ENDER_EYE, "disguiseviewself"),
            free("viewbar", Material.NAME_TAG, "disguiseviewbar"),
            admin("other", Material.ARMOR_STAND, disguiseNodes("disguiseplayer"), "disguiseplayer {player} {mob}", player("player"), mob("disguiseplayer")),
            admin("undisguiseother", Material.SKELETON_SKULL, List.of("libsdisguises.undisguiseplayer"), "undisguiseplayer {player}", player("player")),
            admin("radius", Material.CREEPER_HEAD, disguiseNodes("disguiseradius"), "disguiseradius {radius} {mob}",
                    choice("radius", "5", "10", "20"), mob("disguiseradius")),
            confirmed(admin("undisguiseradius", Material.WITHER_SKELETON_SKULL, List.of("libsdisguises.undisguiseradius"), "undisguiseradius {radius}",
                    choice("radius", "5", "10", "20"))),
            admin("reload", Material.REPEATER, List.of("libsdisguises.reload"), "libsdisguises reload")));

    /** PlotSquared 7 boolean flags (they take allow/deny as well as true/false). */
    static final List<String> PLOT_FLAGS = List.of("pvp", "pve", "explosion", "item-drop", "hostile-interact", "animal-interact",
            "vehicle-use", "misc-interact", "mob-place", "snow-melt");

    /**
     * PlotSquared 7 (one command {@code /plots}, permissions from its {@code @CommandDeclaration}s). Clear and delete ask
     * PlotSquared's own {@code /plot confirm} (no random part), which the button answers after our confirmation, half a
     * second later: in the same tick PlotSquared has not registered the question yet (seen on the real plugin).
     */
    static final CommandMenu PLOTSQUARED = new CommandMenu("PlotSquared", "plots", "plotsquared", "plotmenu", Material.OAK_SIGN, "BUILDING", List.of(
            // its own window: the plot jukebox
            window("music", Material.JUKEBOX, false, List.of("plots.music"), "plots music"),
            use("auto", Material.GRASS_BLOCK, "plots.auto", "plots auto"),
            use("claim", Material.OAK_FENCE, "plots.claim", "plots claim"),
            use("home", Material.RED_BED, "plots.home", "plots home"),
            new CommandAction("visit", Material.ENDER_PEARL, false, List.of("plots.visit.other", "plots.visit.owned", "plots.visit.shared"),
                    List.of("plots visit {player}"), List.of(player("player")), false),
            use("info", Material.BOOK, "plots.info", "plots info"),
            use("list", Material.PAPER, "plots.list.mine", "plots list mine"),
            use("trust", Material.PLAYER_HEAD, "plots.trust", "plots trust {player}", player("player")),
            use("add", Material.OAK_DOOR, "plots.add", "plots add {player}", player("player")),
            use("remove", Material.SKELETON_SKULL, "plots.remove", "plots remove {player}", player("player")),
            use("deny", Material.IRON_BARS, "plots.deny", "plots deny {player}", player("player")),
            use("kick", Material.LEATHER_BOOTS, "plots.kick", "plots kick {player}", player("player")),
            use("sethome", Material.WHITE_BED, "plots.set.home", "plots sethome"),
            use("middle", Material.COMPASS, "plots.middle", "plots middle"),
            use("flag", Material.WHITE_BANNER, "plots.set.flag", "plots flag set {flag} {value}",
                    choice("flag", PLOT_FLAGS.toArray(String[]::new)), choice("value", "allow", "deny")),
            use("unflag", Material.GRAY_BANNER, "plots.flag.remove", "plots flag remove {flag}", choice("flag", PLOT_FLAGS.toArray(String[]::new))),
            new CommandAction("clear", Material.TNT, false, List.of("plots.clear"), List.of("plots clear", "wait 10", "plots confirm"), List.of(), true),
            new CommandAction("delete", Material.LAVA_BUCKET, false, List.of("plots.delete"), List.of("plots delete", "wait 10", "plots confirm"), List.of(), true),
            confirmed(admin("setowner", Material.NAME_TAG, List.of("plots.admin.command.setowner"), "plots setowner {player}", player("player"))),
            admin("reload", Material.REPEATER, List.of("plots.admin.command.reload"), "plots reload")));

    /**
     * Citizens (NPC editing is for admins): the NPC list comes from the Citizens API. Its own NPC configurator window
     * ({@code /npc configgui}) goes through the chest bridge and is not repeated here.
     */
    static final CommandMenu CITIZENS = new CommandMenu("Citizens", "citizens", "citizens", "npcmenu", Material.VILLAGER_SPAWN_EGG, "ADMIN", List.of(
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
            admin("lookclose", Material.SPYGLASS, List.of("citizens.npc.lookclose"), "npc lookclose"),
            admin("copy", Material.PAPER, List.of("citizens.npc.copy"), "npc copy"),
            admin("spawn", Material.LIME_DYE, List.of("citizens.npc.spawn"), "npc spawn {npc}", list("npc", "npcs")),
            admin("despawn", Material.GRAY_DYE, List.of("citizens.npc.despawn"), "npc despawn"),
            confirmed(admin("remove", Material.BARRIER, List.of("citizens.npc.remove"), "npc remove")),
            admin("save", Material.WRITABLE_BOOK, List.of("citizens.admin"), "citizens save"),
            // Citizens asks to type /citizens reload a second time (it loads from disk without saving): our confirmation first
            new CommandAction("reload", Material.REPEATER, true, List.of("citizens.admin"), List.of("citizens reload", "citizens reload"), List.of(), true)));

    /**
     * Heroes: class, race and profession choice have Heroes' own menu ({@code /hero menu}, through the chest bridge);
     * this menu has what only exists as commands: skills, stats, binds, the party, and admin tools.
     */
    static final CommandMenu HEROES = new CommandMenu("Heroes", "heroes", "heroes", "heroesmenu", Material.IRON_SWORD, "CHARACTER", List.of(
            // its own windows: the character menu (classes, races, professions) and the attribute window
            window("menu", Material.DIAMOND_SWORD, false, List.of("heroes.menu"), "hero menu"),
            window("attributes", Material.ANVIL, false, List.of(), "attributes"),
            free("skills", Material.ENCHANTED_BOOK, "skills"),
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

    /**
     * CMI: homes, warps and kits have CMI's own windows (through the chest bridge); this menu has the rest, all under
     * its one command {@code /cmi <sub>} with the nodes {@code cmi.command.<sub>}.
     */
    static final CommandMenu CMI = new CommandMenu("CMI", "cmi", "cmi", "cmimenu", Material.COMMAND_BLOCK, "CHARACTER", List.of(
            // its own windows (each opens a CMI chest, checked on CMI 9.8.12.2)
            window("kits", Material.CHEST_MINECART, false, List.of("cmi.command.kit"), "cmi kit"),
            window("warps", Material.ENDER_PEARL, false, List.of("cmi.command.warp"), "cmi warp"),
            window("homes", Material.RED_BED, false, List.of("cmi.command.homes"), "cmi homes"),
            window("options", Material.COMPARATOR, false, List.of("cmi.command.options"), "cmi options"),
            use("sethome", Material.WHITE_BED, "cmi.command.sethome", "cmi sethome {name}", name("name")),
            confirmed(use("removehome", Material.BARRIER, "cmi.command.removehome", "cmi removehome {name}", name("name"))),
            use("spawn", Material.COMPASS, "cmi.command.spawn", "cmi spawn"),
            use("back", Material.RECOVERY_COMPASS, "cmi.command.back", "cmi back"),
            use("rt", Material.CHORUS_FRUIT, "cmi.command.rt", "cmi rt"),
            use("tpa", Material.ENDER_EYE, "cmi.command.tpa", "cmi tpa {player}", player("player")),
            use("tpahere", Material.LEAD, "cmi.command.tpahere", "cmi tpahere {player}", player("player")),
            use("tpaccept", Material.LIME_DYE, "cmi.command.tpaccept", "cmi tpaccept"),
            use("tpdeny", Material.RED_DYE, "cmi.command.tpdeny", "cmi tpdeny"),
            use("afk", Material.CLOCK, "cmi.command.afk", "cmi afk"),
            use("balance", Material.GOLD_INGOT, "cmi.command.balance", "cmi balance"),
            use("nick", Material.NAME_TAG, "cmi.command.nick", "cmi nick {name}", name("name")),
            admin("gamemode", Material.GRASS_BLOCK, List.of("cmi.command.gm"), "cmi gm {mode}", choice("mode", "survival", "creative", "adventure", "spectator")),
            admin("time", Material.SUNFLOWER, List.of("cmi.command.time"), "cmi time {time}", choice("time", "day", "night")),
            admin("weather", Material.WATER_BUCKET, List.of("cmi.command.weather"), "cmi weather {weather}", choice("weather", "sun", "rain")),
            admin("fly", Material.FEATHER, List.of("cmi.command.fly"), "cmi fly"),
            admin("god", Material.TOTEM_OF_UNDYING, List.of("cmi.command.god"), "cmi god"),
            admin("heal", Material.GOLDEN_APPLE, List.of("cmi.command.heal"), "cmi heal"),
            admin("feed", Material.COOKED_BEEF, List.of("cmi.command.feed"), "cmi feed"),
            admin("vanish", Material.GLASS, List.of("cmi.command.vanish"), "cmi vanish"),
            admin("tp", Material.ENDER_PEARL, List.of("cmi.command.tp"), "cmi tp {player}", player("player")),
            admin("tphere", Material.LEAD, List.of("cmi.command.tphere"), "cmi tphere {player}", player("player")),
            admin("setwarp", Material.LODESTONE, List.of("cmi.command.setwarp"), "cmi setwarp {name}", name("name")),
            confirmed(admin("removewarp", Material.BARRIER, List.of("cmi.command.removewarp"), "cmi removewarp {name}", name("name"))),
            admin("setspawn", Material.RED_BED, List.of("cmi.command.setspawn"), "cmi setspawn"),
            admin("reload", Material.REPEATER, List.of("cmi.command.reload"), "cmi reload")));

    private static final List<String> IRIS_ALL = List.of("iris.all");

    /**
     * Iris (admin only, node {@code iris.all}): its commands take named values ({@code radius=1000}). Pregen runs
     * without Iris' desktop window ({@code gui=false}); remove asks first. Download installs a dimension pack (Iris needs
     * a server restart after it before create or studio can use the pack).
     */
    static final CommandMenu IRIS = new CommandMenu("Iris", "iris", "iris", "irismenu", Material.END_PORTAL_FRAME, "ADMIN", List.of(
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
            admin("reload", Material.REPEATER, IRIS_ALL, "iris reload")));

    /** Towny's toggles of a town ({@code /town toggle <x>}), each with the node {@code towny.command.town.toggle.<x>}. */
    static final List<String> TOWNY_TOWN_TOGGLES = List.of("pvp", "public", "open", "explosion", "fire", "mobs");

    /** Towny's toggles of a resident ({@code /resident toggle <x>}), each with {@code towny.command.resident.toggle.<x>}. */
    static final List<String> TOWNY_RESIDENT_TOGGLES = List.of("map", "plotborder", "constantplotborder", "bordertitles", "townclaim",
            "pvp", "fire", "explosion", "mobs");

    static final String TOWNY_AMOUNTS = "10,100,1000,10000";

    /**
     * Towny 0.103 (free, commands only: its API is published under a no-derivatives licence, so the bridge does not
     * compile against it; town and nation names are typed). Towny gives its nodes itself by rank (townyperms.yml: nomad,
     * resident, mayor, king), so a nomad sees only what a nomad may do and a new mayor gets the town buttons. Its own
     * windows (plot permissions, switch and item-use lists) go through the chest bridge. Deleting a town or nation answers
     * Towny's own question ({@code /towny:confirm}) after our confirmation. Leaving does not: for a king, Towny's question
     * says that leaving disbands the nation (seen on Towny 0.103.3.0), so the player reads and answers it. Price questions
     * (new town, new nation) are the player's too: they name the cost.
     */
    static final CommandMenu TOWNY = new CommandMenu("Towny", "towny", "towny", "townymenu", Material.BELL, "BUILDING", List.of(
            // its own windows: the plot permission editor (for the plot the player stands in) and the world's lists
            window("permgui", Material.WRITABLE_BOOK, false, List.of("towny.command.plot.perm.gui"), "plot perm gui"),
            window("switches", Material.LEVER, false, List.of(), "towny switches"),
            window("itemuse", Material.FLINT_AND_STEEL, false, List.of(), "towny itemuse"),
            free("status", Material.PLAYER_HEAD, "resident"),
            free("town", Material.BELL, "town"),
            use("here", Material.MAP, "towny.command.town.here", "town here"),
            use("map", Material.FILLED_MAP, "towny.command.towny.map", "towny map"),
            new CommandAction("list", Material.BOOK, false, List.of("towny.command.town.list.*", "towny.command.town.list" + CommandAction.ANY_BELOW),
                    List.of("town list"), List.of(), false),
            use("online", Material.CLOCK, "towny.command.town.online", "town online"),
            use("spawn", Material.RED_BED, "towny.town.spawn.town", "town spawn"),
            use("visit", Material.ENDER_PEARL, "towny.town.spawn.public", "town spawn {town}", name("town")),
            use("new", Material.OAK_SIGN, "towny.command.town.new", "town new {name}", name("name")),
            use("join", Material.OAK_DOOR, "towny.command.town.join", "town join {town}", name("town")),
            // an invitation from a mayor (/invite has no permission check in Towny 0.103)
            free("inviteaccept", Material.LIME_DYE, "invite accept {town}", name("town")),
            free("invitedeny", Material.RED_DYE, "invite deny {town}", name("town")),
            confirmed(use("leave", Material.RED_DYE, "towny.command.town.leave", "town leave")),
            new CommandAction("claim", Material.OAK_FENCE, false, List.of("towny.command.town.claim.town", "towny.command.town.claim.*"),
                    List.of("town claim"), List.of(), true),
            confirmed(use("unclaim", Material.BARRIER, "towny.command.town.unclaim", "town unclaim")),
            use("deposit", Material.GOLD_INGOT, "towny.command.town.deposit", "town deposit {amount}", choice("amount", TOWNY_AMOUNTS.split(","))),
            use("withdraw", Material.GOLD_NUGGET, "towny.command.town.withdraw", "town withdraw {amount}", choice("amount", TOWNY_AMOUNTS.split(","))),
            use("invite", Material.PAPER, "towny.command.town.invite.add", "town add {player}", player("player")),
            confirmed(use("kick", Material.LEATHER_BOOTS, "towny.command.town.kick", "town kick {player}", player("player"))),
            new CommandAction("towntoggle", Material.LEVER, false, List.of("towny.command.town.toggle.*", "towny.command.town.toggle" + CommandAction.ANY_BELOW),
                    List.of("town toggle {toggle}"), List.of(list("toggle", "towny-town-toggles", "towny.command.town.toggle.{value}|towny.command.town.toggle.*")), false),
            use("forsale", Material.EMERALD, "towny.command.plot.forsale", "plot forsale {price}", choice("price", TOWNY_AMOUNTS.split(","))),
            use("notforsale", Material.REDSTONE, "towny.command.plot.notforsale", "plot notforsale"),
            use("plotclaim", Material.GRASS_BLOCK, "towny.command.plot.claim", "plot claim"),
            confirmed(use("plotunclaim", Material.DEAD_BUSH, "towny.command.plot.unclaim", "plot unclaim")),
            new CommandAction("restoggle", Material.COMPARATOR, false, List.of("towny.command.resident.toggle.*", "towny.command.resident.toggle" + CommandAction.ANY_BELOW),
                    List.of("resident toggle {toggle}"),
                    List.of(list("toggle", "towny-resident-toggles", "towny.command.resident.toggle.{value}|towny.command.resident.toggle.*")), false),
            free("nation", Material.WHITE_BANNER, "nation"),
            new CommandAction("nationlist", Material.BOOK, false, List.of("towny.command.nation.list.*", "towny.command.nation.list" + CommandAction.ANY_BELOW),
                    List.of("nation list"), List.of(), false),
            use("nationnew", Material.BLUE_BANNER, "towny.command.nation.new", "nation new {name}", name("name")),
            use("nationjoin", Material.CYAN_BANNER, "towny.command.nation.join", "nation join {nation}", name("nation")),
            confirmed(use("nationleave", Material.GRAY_BANNER, "towny.command.nation.leave", "nation leave")),
            use("nationspawn", Material.COMPASS, "towny.nation.spawn.nation", "nation spawn"),
            use("nationonline", Material.CLOCK, "towny.command.nation.online", "nation online"),
            use("nationdeposit", Material.GOLD_BLOCK, "towny.command.nation.deposit", "nation deposit {amount}", choice("amount", TOWNY_AMOUNTS.split(","))),
            new CommandAction("nationdelete", Material.BLACK_BANNER, false, List.of("towny.command.nation.delete"),
                    List.of("nation delete", "wait 10", "towny:confirm"), List.of(), true),
            new CommandAction("delete", Material.LAVA_BUCKET, false, List.of("towny.command.town.delete"),
                    List.of("town delete", "wait 10", "towny:confirm"), List.of(), true),
            admin("reload", Material.REPEATER, List.of("towny.command.townyadmin.reload"), "townyadmin reload all"),
            confirmed(admin("setmayor", Material.GOLDEN_HELMET, List.of("towny.command.townyadmin.set.mayor"), "townyadmin set mayor {town} {player}",
                    name("town"), player("player"))),
            admin("townspawn", Material.ENDER_EYE, List.of("towny.command.townyadmin.town.spawn"), "townyadmin town {town} spawn", name("town")),
            admin("townadd", Material.PLAYER_HEAD, List.of("towny.command.townyadmin.town.add"), "townyadmin town {town} add {player}",
                    name("town"), player("player")),
            admin("givebonus", Material.EMERALD, List.of("towny.command.townyadmin.givebonus"), "townyadmin givebonus {player} {amount}",
                    player("player"), choice("amount", "1", "5", "10", "50")),
            confirmed(admin("adminunclaim", Material.BARRIER, List.of("towny.command.townyadmin.unclaim"), "townyadmin unclaim")),
            admin("checkperm", Material.TRIPWIRE_HOOK, List.of("towny.command.townyadmin.checkperm"), "townyadmin checkperm {player} {node}",
                    player("player"), node("node")),
            admin("backup", Material.CHEST, List.of("towny.command.townyadmin.backup"), "townyadmin backup"),
            confirmed(admin("newday", Material.SUNFLOWER, List.of("towny.command.townyadmin.newday"), "townyadmin newday")),
            new CommandAction("towndelete", Material.TNT, true, List.of("towny.command.townyadmin.town.delete"),
                    List.of("townyadmin town {town} delete", "wait 10", "towny:confirm"), List.of(name("town")), true)));

    /** In the order the menus are listed. */
    static final List<CommandMenu> BUILT_IN = List.of(ESSENTIALS, WORLDGUARD, WORLDEDIT, COREPROTECT, MULTIVERSE, LUCKPERMS, CHUNKY, GRIEFPREVENTION,
            MCMMO, DISGUISES, PLOTSQUARED, CITIZENS, HEROES, CMI, IRIS, TOWNY);

    static CommandMenu byKey(String key) {
        for (CommandMenu menu : BUILT_IN) if (menu.key().equals(key)) return menu;
        return null;
    }

    static CommandMenu byCommand(String command) {
        for (CommandMenu menu : BUILT_IN) if (menu.command().equalsIgnoreCase(command)) return menu;
        return null;
    }
}
