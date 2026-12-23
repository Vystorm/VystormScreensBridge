package Vystorm.vystorm_core.screen.menus;

import static org.junit.jupiter.api.Assertions.*;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.Set;
import java.util.function.Predicate;
import org.bukkit.configuration.file.YamlConfiguration;
import org.junit.jupiter.api.Test;

/** What every button of the command menus sends, value checks and which buttons a player sees. */
class CommandMenusTest {
    /** menu key / action id -> values ("k=v,k=v") and the exact lines it must send (namespaced). */
    static final Map<String, String[]> EXPECTED = new LinkedHashMap<>();
    static {
        // EssentialsX
        e("essentials/home", "home=base", "essentials:home base");
        e("essentials/sethome", "name=mine_2", "essentials:sethome mine_2");
        e("essentials/delhome", "home=old", "essentials:delhome old");
        e("essentials/warp", "warp=shop", "essentials:warp shop");
        e("essentials/spawn", "", "essentialsspawn:spawn");
        e("essentials/back", "", "essentials:back");
        e("essentials/tpa", "player=Alex", "essentials:tpa Alex");
        e("essentials/tpahere", "player=Alex", "essentials:tpahere Alex");
        e("essentials/tpaccept", "", "essentials:tpaccept");
        e("essentials/tpdeny", "", "essentials:tpdeny");
        e("essentials/kit", "kit=tools", "essentials:kit tools");
        e("essentials/nick", "name=Steve_2", "essentials:nick Steve_2");
        e("essentials/afk", "", "essentials:afk");
        e("essentials/balance", "", "essentials:balance");
        e("essentials/gamemode", "mode=creative", "essentials:gamemode creative");
        e("essentials/time", "time=night", "essentials:time night");
        e("essentials/weather", "weather=storm", "essentials:weather storm");
        e("essentials/fly", "", "essentials:fly");
        e("essentials/god", "", "essentials:god");
        e("essentials/heal", "", "essentials:heal");
        e("essentials/feed", "", "essentials:feed");
        e("essentials/tp", "player=Alex", "essentials:tp Alex");
        e("essentials/setwarp", "name=market", "essentials:setwarp market");
        e("essentials/delwarp", "warp=market", "essentials:delwarp market");
        e("essentials/vanish", "", "essentials:vanish");
        e("essentials/repair", "", "essentials:repair");
        e("essentials/kick", "player=Alex", "essentials:kick Alex");
        e("essentials/mute", "player=Alex", "essentials:mute Alex");
        e("essentials/ban", "player=Alex", "essentials:ban Alex");
        e("essentials/unban", "name=Alex", "essentials:unban Alex");
        // WorldGuard
        e("worldguard/here", "", "worldguard:rg info");
        e("worldguard/info", "region=spawn", "worldguard:rg info spawn");
        e("worldguard/claim", "name=myfarm", "worldguard:rg claim myfarm");
        e("worldguard/addmember", "region=farm,player=Alex", "worldguard:rg addmember farm Alex");
        e("worldguard/removemember", "region=farm,player=Alex", "worldguard:rg removemember farm Alex");
        e("worldguard/define", "name=arena", "worldguard:rg define arena");
        e("worldguard/redefine", "region=arena", "worldguard:rg redefine arena");
        e("worldguard/flag", "region=spawn,flag=pvp,value=deny", "worldguard:rg flag spawn pvp deny");
        e("worldguard/unflag", "region=spawn,flag=pvp", "worldguard:rg flag spawn pvp");
        e("worldguard/addowner", "region=farm,player=Alex", "worldguard:rg addowner farm Alex");
        e("worldguard/select", "region=farm", "worldguard:rg select farm");
        e("worldguard/teleport", "region=farm", "worldguard:rg teleport farm");
        e("worldguard/remove", "region=farm", "worldguard:rg remove farm");
        e("worldguard/reload", "", "worldguard:wg reload");
        e("worldguard/list", "", "worldguard:rg list");
        e("worldguard/removeowner", "region=farm,player=Alex", "worldguard:rg removeowner farm Alex");
        // CoreProtect
        e("coreprotect/inspect", "", "coreprotect:co inspect");
        e("coreprotect/near", "", "coreprotect:co near");
        e("coreprotect/lookup", "user=Griefer,time=1d,radius=20", "coreprotect:co lookup u:Griefer t:1d r:20");
        e("coreprotect/rollback", "user=Griefer,time=3d,radius=#global", "coreprotect:co rollback u:Griefer t:3d r:#global");
        e("coreprotect/restore", "time=1h,radius=10", "coreprotect:co restore t:1h r:10");
        e("coreprotect/undo", "", "coreprotect:co undo");
        e("coreprotect/status", "", "coreprotect:co status");
        e("coreprotect/purge", "time=90d", "coreprotect:co purge t:90d");
        e("coreprotect/reload", "", "coreprotect:co reload");
        // Multiverse-Core
        e("multiverse/tp", "world=world_nether", "multiverse-core:mv tp world_nether");
        e("multiverse/spawn", "", "multiverse-core:mv spawn");
        e("multiverse/list", "", "multiverse-core:mv list");
        e("multiverse/info", "world=world", "multiverse-core:mv info world");
        e("multiverse/setspawn", "", "multiverse-core:mv setspawn");
        e("multiverse/create", "name=mining,environment=nether", "multiverse-core:mv create mining nether");
        e("multiverse/load", "name=old_map", "multiverse-core:mv load old_map");
        e("multiverse/unload", "world=old_map", "multiverse-core:mv unload old_map");
        e("multiverse/delete", "world=old_map", "multiverse-core:mv delete old_map");
        e("multiverse/regen", "world=mining", "multiverse-core:mv regen mining");
        e("multiverse/reload", "", "multiverse-core:mv reload");
        // LuckPerms
        e("luckperms/userinfo", "player=Alex", "luckperms:lp user Alex info");
        e("luckperms/parentset", "player=Alex,group=vip", "luckperms:lp user Alex parent set vip");
        e("luckperms/parentadd", "player=Alex,group=vip", "luckperms:lp user Alex parent add vip");
        e("luckperms/parentremove", "player=Alex,group=vip", "luckperms:lp user Alex parent remove vip");
        e("luckperms/userperm", "player=Alex,node=essentials.fly,value=true", "luckperms:lp user Alex permission set essentials.fly true");
        e("luckperms/groupinfo", "group=default", "luckperms:lp group default info");
        e("luckperms/groupperm", "group=vip,node=essentials.kits.*,value=false", "luckperms:lp group vip permission set essentials.kits.* false");
        e("luckperms/creategroup", "name=builder", "luckperms:lp creategroup builder");
        e("luckperms/deletegroup", "group=builder", "luckperms:lp deletegroup builder");
        e("luckperms/listgroups", "", "luckperms:lp listgroups");
        e("luckperms/editor", "", "luckperms:lp editor");
        e("luckperms/sync", "", "luckperms:lp sync");
        e("luckperms/usercheck", "player=Alex,node=essentials.fly", "luckperms:lp user Alex permission check essentials.fly");
        e("luckperms/userunset", "player=Alex,node=essentials.fly", "luckperms:lp user Alex permission unset essentials.fly");
        e("luckperms/groupunset", "group=vip,node=essentials.fly", "luckperms:lp group vip permission unset essentials.fly");
        // WorldEdit: its commands carry their own slash, the namespace goes in front of it
        e("worldedit/wand", "", "worldedit:/wand");
        e("worldedit/pos1", "", "worldedit:/pos1");
        e("worldedit/pos2", "", "worldedit:/pos2");
        e("worldedit/hpos1", "", "worldedit:/hpos1");
        e("worldedit/hpos2", "", "worldedit:/hpos2");
        e("worldedit/size", "", "worldedit:/size");
        e("worldedit/expand", "", "worldedit:/expand vert");
        e("worldedit/desel", "", "worldedit:/desel");
        e("worldedit/copy", "", "worldedit:/copy");
        e("worldedit/cut", "", "worldedit:/cut");
        e("worldedit/paste", "", "worldedit:/paste");
        e("worldedit/rotate", "degrees=90", "worldedit:/rotate 90");
        e("worldedit/flip", "", "worldedit:/flip");
        e("worldedit/undo", "", "worldedit:/undo");
        e("worldedit/redo", "", "worldedit:/redo");
        e("worldedit/set", "block=stone", "worldedit:/set stone");
        e("worldedit/replace", "from=dirt,to=grass_block", "worldedit:/replace dirt grass_block");
        e("worldedit/walls", "block=bricks", "worldedit:/walls bricks");
        e("worldedit/faces", "block=glass", "worldedit:/faces glass");
        e("worldedit/sphere", "block=stone,radius=5", "worldedit:/sphere stone 5");
        e("worldedit/cyl", "block=oak_planks,radius=3", "worldedit:/cyl oak_planks 3");
        e("worldedit/regen", "", "worldedit:/regen");
        e("worldedit/reload", "", "worldedit:worldedit reload");
        // Chunky: start sets the selection line by line
        e("chunky/start", "world=world,shape=circle,radius=2500,centre=spawn",
                "chunky:chunky world world", "chunky:chunky shape circle", "chunky:chunky radius 2500", "chunky:chunky spawn", "chunky:chunky start");
        e("chunky/pause", "", "chunky:chunky pause");
        e("chunky/continue", "", "chunky:chunky continue");
        e("chunky/progress", "", "chunky:chunky progress");
        e("chunky/cancel", "", "chunky:chunky cancel", "chunky:chunky confirm");
        e("chunky/silent", "", "chunky:chunky silent");
        e("chunky/reload", "", "chunky:chunky reload");
        // GriefPrevention
        e("griefprevention/claim", "radius=5", "griefprevention:claim 5");
        e("griefprevention/claimslist", "", "griefprevention:claimslist");
        e("griefprevention/trustlist", "", "griefprevention:trustlist");
        e("griefprevention/trust", "player=Alex", "griefprevention:trust Alex");
        e("griefprevention/containertrust", "player=Alex", "griefprevention:containertrust Alex");
        e("griefprevention/accesstrust", "player=Alex", "griefprevention:accesstrust Alex");
        e("griefprevention/managetrust", "player=Alex", "griefprevention:permissiontrust Alex");
        e("griefprevention/untrust", "player=Alex", "griefprevention:untrust Alex");
        e("griefprevention/extendclaim", "amount=10", "griefprevention:extendclaim 10");
        e("griefprevention/subdivideclaims", "", "griefprevention:subdivideclaims");
        e("griefprevention/basicclaims", "", "griefprevention:basicclaims");
        e("griefprevention/abandonclaim", "", "griefprevention:abandonclaim");
        e("griefprevention/abandonall", "", "griefprevention:abandonallclaims confirm");
        e("griefprevention/trapped", "", "griefprevention:trapped");
        e("griefprevention/adminclaims", "", "griefprevention:adminclaims");
        e("griefprevention/ignoreclaims", "", "griefprevention:ignoreclaims");
        e("griefprevention/listother", "player=Alex", "griefprevention:claimslist Alex");
        e("griefprevention/bonus", "player=Alex,amount=-500", "griefprevention:adjustbonusclaimblocks Alex -500");
        e("griefprevention/transfer", "player=Alex", "griefprevention:transferclaim Alex");
        e("griefprevention/deleteclaim", "", "griefprevention:deleteclaim");
        e("griefprevention/deleteall", "player=Alex", "griefprevention:deleteallclaims Alex");
        e("griefprevention/reload", "", "griefprevention:gpreload");
        // mcMMO: a skill page is the skill's own command
        e("mcmmo/stats", "", "mcmmo:mcstats");
        e("mcmmo/skill", "skill=mining", "mcmmo:mining");
        e("mcmmo/top", "", "mcmmo:mctop");
        e("mcmmo/rank", "", "mcmmo:mcrank");
        e("mcmmo/ability", "", "mcmmo:mcability");
        e("mcmmo/cooldowns", "", "mcmmo:mccooldown");
        e("mcmmo/notify", "", "mcmmo:mcnotify");
        e("mcmmo/partycreate", "name=miners", "mcmmo:party create miners");
        e("mcmmo/partyjoin", "player=Alex", "mcmmo:party join Alex");
        e("mcmmo/partyinvite", "player=Alex", "mcmmo:party invite Alex");
        e("mcmmo/partyaccept", "", "mcmmo:party accept");
        e("mcmmo/partyinfo", "", "mcmmo:party info");
        e("mcmmo/partyquit", "", "mcmmo:party quit");
        e("mcmmo/ptp", "player=Alex", "mcmmo:ptp Alex");
        e("mcmmo/ptpaccept", "", "mcmmo:ptp accept");
        e("mcmmo/inspect", "player=Alex", "mcmmo:inspect Alex");
        e("mcmmo/addlevels", "player=Alex,skill=fishing,amount=10", "mcmmo:addlevels Alex fishing 10");
        e("mcmmo/addxp", "player=Alex,skill=taming,amount=1000", "mcmmo:addxp Alex taming 1000");
        e("mcmmo/mmoedit", "player=Alex,skill=swords,level=50", "mcmmo:mmoedit Alex swords 50");
        e("mcmmo/skillreset", "player=Alex,skill=axes", "mcmmo:skillreset Alex axes");
        e("mcmmo/mcgod", "", "mcmmo:mcgod");
        e("mcmmo/mcrefresh", "", "mcmmo:mcrefresh");
        e("mcmmo/xprate", "rate=2", "mcmmo:xprate 2 true");
        e("mcmmo/xpratereset", "", "mcmmo:xprate reset");
        e("mcmmo/mcremove", "player=Alex", "mcmmo:mcremove Alex");
        // Lib's Disguises
        e("disguises/disguise", "mob=zombie", "libsdisguises:disguise zombie");
        e("disguises/asplayer", "player=Alex", "libsdisguises:disguise player Alex");
        e("disguises/undisguise", "", "libsdisguises:undisguise");
        e("disguises/viewself", "", "libsdisguises:disguiseviewself");
        e("disguises/viewbar", "", "libsdisguises:disguiseviewbar");
        e("disguises/other", "player=Alex,mob=cow", "libsdisguises:disguiseplayer Alex cow");
        e("disguises/undisguiseother", "player=Alex", "libsdisguises:undisguiseplayer Alex");
        e("disguises/radius", "radius=10,mob=creeper", "libsdisguises:disguiseradius 10 creeper");
        e("disguises/undisguiseradius", "radius=20", "libsdisguises:undisguiseradius 20");
        e("disguises/reload", "", "libsdisguises:libsdisguises reload");
        // PlotSquared: clear and delete answer PlotSquared's own /plot confirm
        e("plots/music", "", "plotsquared:plots music");
        e("plots/auto", "", "plotsquared:plots auto");
        e("plots/claim", "", "plotsquared:plots claim");
        e("plots/home", "", "plotsquared:plots home");
        e("plots/visit", "player=Alex", "plotsquared:plots visit Alex");
        e("plots/info", "", "plotsquared:plots info");
        e("plots/list", "", "plotsquared:plots list mine");
        e("plots/trust", "player=Alex", "plotsquared:plots trust Alex");
        e("plots/add", "player=Alex", "plotsquared:plots add Alex");
        e("plots/remove", "player=Alex", "plotsquared:plots remove Alex");
        e("plots/deny", "player=Alex", "plotsquared:plots deny Alex");
        e("plots/kick", "player=Alex", "plotsquared:plots kick Alex");
        e("plots/sethome", "", "plotsquared:plots sethome");
        e("plots/middle", "", "plotsquared:plots middle");
        e("plots/flag", "flag=pvp,value=deny", "plotsquared:plots flag set pvp deny");
        e("plots/unflag", "flag=item-drop", "plotsquared:plots flag remove item-drop");
        e("plots/clear", "", "plotsquared:plots clear", "wait 10", "plotsquared:plots confirm");
        e("plots/delete", "", "plotsquared:plots delete", "wait 10", "plotsquared:plots confirm");
        e("plots/setowner", "player=Alex", "plotsquared:plots setowner Alex");
        e("plots/reload", "", "plotsquared:plots reload");
        // Citizens
        e("citizens/configgui", "", "citizens:npc configgui");
        e("citizens/create", "name=Guard", "citizens:npc create Guard");
        e("citizens/select", "npc=12", "citizens:npc select 12");
        e("citizens/list", "", "citizens:npc list");
        e("citizens/tphere", "", "citizens:npc tphere");
        e("citizens/tp", "", "citizens:npc tp");
        e("citizens/rename", "name=Bob", "citizens:npc rename Bob");
        e("citizens/skin", "skin=Notch", "citizens:npc skin Notch");
        e("citizens/type", "mob=villager", "citizens:npc type villager");
        e("citizens/lookclose", "", "citizens:npc lookclose");
        e("citizens/copy", "", "citizens:npc copy");
        e("citizens/spawn", "npc=3", "citizens:npc spawn 3");
        e("citizens/despawn", "", "citizens:npc despawn");
        e("citizens/remove", "", "citizens:npc remove");
        e("citizens/save", "", "citizens:citizens save");
        e("citizens/reload", "", "citizens:citizens reload", "citizens:citizens reload");
        // Heroes
        e("heroes/menu", "", "heroes:hero menu");
        e("heroes/attributes", "", "heroes:attributes");
        e("heroes/skills", "", "heroes:skills");
        e("heroes/cooldowns", "", "heroes:cd");
        e("heroes/stats", "", "heroes:stats");
        e("heroes/level", "", "heroes:hero level");
        e("heroes/exp", "", "heroes:exp");
        e("heroes/mana", "", "heroes:mana");
        e("heroes/paths", "", "heroes:hero paths");
        e("heroes/progress", "", "heroes:hero progress");
        e("heroes/leaderboard", "", "heroes:hero leaderboard");
        e("heroes/bind", "skill=Fireball", "heroes:bind Fireball");
        e("heroes/infobar", "", "heroes:hero infobar");
        e("heroes/partyinvite", "player=Alex", "heroes:party invite Alex");
        e("heroes/partyaccept", "player=Alex", "heroes:party accept Alex");
        e("heroes/partywho", "", "heroes:party who");
        e("heroes/partyleave", "", "heroes:party leave");
        e("heroes/partykick", "player=Alex", "heroes:party kick Alex");
        e("heroes/partylead", "player=Alex", "heroes:party lead Alex");
        e("heroes/partypvp", "", "heroes:party pvp");
        e("heroes/reset", "", "heroes:hero reset", "wait 10", "heroes:hero confirm");
        e("heroes/setclass", "player=Alex,heroclass=Mage", "heroes:hero admin class Alex Mage");
        e("heroes/setlevel", "player=Alex,heroclass=Mage,level=25", "heroes:hero admin level Alex Mage 25");
        e("heroes/adminstats", "player=Alex", "heroes:hero admin stats Alex");
        e("heroes/admincooldown", "player=Alex", "heroes:hero admin cooldown Alex");
        e("heroes/resetrace", "player=Alex", "heroes:hero admin resetrace Alex");
        // CMI: everything under its one command
        e("cmi/kits", "", "cmi:cmi kit");
        e("cmi/warps", "", "cmi:cmi warp");
        e("cmi/homes", "", "cmi:cmi homes");
        e("cmi/options", "", "cmi:cmi options");
        e("cmi/sethome", "name=base", "cmi:cmi sethome base");
        e("cmi/removehome", "name=base", "cmi:cmi removehome base");
        e("cmi/spawn", "", "cmi:cmi spawn");
        e("cmi/back", "", "cmi:cmi back");
        e("cmi/rt", "", "cmi:cmi rt");
        e("cmi/tpa", "player=Alex", "cmi:cmi tpa Alex");
        e("cmi/tpahere", "player=Alex", "cmi:cmi tpahere Alex");
        e("cmi/tpaccept", "", "cmi:cmi tpaccept");
        e("cmi/tpdeny", "", "cmi:cmi tpdeny");
        e("cmi/afk", "", "cmi:cmi afk");
        e("cmi/balance", "", "cmi:cmi balance");
        e("cmi/nick", "name=Steve_2", "cmi:cmi nick Steve_2");
        e("cmi/gamemode", "mode=creative", "cmi:cmi gm creative");
        e("cmi/time", "time=night", "cmi:cmi time night");
        e("cmi/weather", "weather=rain", "cmi:cmi weather rain");
        e("cmi/fly", "", "cmi:cmi fly");
        e("cmi/god", "", "cmi:cmi god");
        e("cmi/heal", "", "cmi:cmi heal");
        e("cmi/feed", "", "cmi:cmi feed");
        e("cmi/vanish", "", "cmi:cmi vanish");
        e("cmi/tp", "player=Alex", "cmi:cmi tp Alex");
        e("cmi/tphere", "player=Alex", "cmi:cmi tphere Alex");
        e("cmi/setwarp", "name=market", "cmi:cmi setwarp market");
        e("cmi/removewarp", "name=market", "cmi:cmi removewarp market");
        e("cmi/setspawn", "", "cmi:cmi setspawn");
        e("cmi/reload", "", "cmi:cmi reload");
        // Iris: named values
        e("iris/create", "name=atlas", "iris:iris create name=atlas");
        e("iris/download", "name=overworld", "iris:iris download pack=overworld");
        e("iris/pregen", "radius=1000,world=world", "iris:iris pregen start radius=1000 world=world gui=false");
        e("iris/pregenpause", "", "iris:iris pregen pause");
        e("iris/pregenstatus", "", "iris:iris pregen status");
        e("iris/pregenstop", "", "iris:iris pregen stop");
        e("iris/studioopen", "name=overworld", "iris:iris studio open dimension=overworld");
        e("iris/studioclose", "", "iris:iris studio close");
        e("iris/evacuate", "world=atlas", "iris:iris evacuate world=atlas");
        e("iris/remove", "world=atlas", "iris:iris remove world=atlas");
        e("iris/height", "", "iris:iris height");
        e("iris/reload", "", "iris:iris reload");
        // Towny: its own /confirm answered after ours
        e("towny/permgui", "", "towny:plot perm gui");
        e("towny/switches", "", "towny:towny switches");
        e("towny/itemuse", "", "towny:towny itemuse");
        e("towny/status", "", "towny:resident");
        e("towny/town", "", "towny:town");
        e("towny/here", "", "towny:town here");
        e("towny/map", "", "towny:towny map");
        e("towny/list", "", "towny:town list");
        e("towny/online", "", "towny:town online");
        e("towny/spawn", "", "towny:town spawn");
        e("towny/visit", "town=Oakvale", "towny:town spawn Oakvale");
        e("towny/new", "name=Oakvale", "towny:town new Oakvale");
        e("towny/join", "town=Oakvale", "towny:town join Oakvale");
        e("towny/inviteaccept", "town=Oakvale", "towny:invite accept Oakvale");
        e("towny/invitedeny", "town=Oakvale", "towny:invite deny Oakvale");
        e("towny/leave", "", "towny:town leave");
        e("towny/claim", "", "towny:town claim");
        e("towny/unclaim", "", "towny:town unclaim");
        e("towny/deposit", "amount=100", "towny:town deposit 100");
        e("towny/withdraw", "amount=10", "towny:town withdraw 10");
        e("towny/invite", "player=Alex", "towny:town add Alex");
        e("towny/kick", "player=Alex", "towny:town kick Alex");
        e("towny/towntoggle", "toggle=pvp", "towny:town toggle pvp");
        e("towny/forsale", "price=1000", "towny:plot forsale 1000");
        e("towny/notforsale", "", "towny:plot notforsale");
        e("towny/plotclaim", "", "towny:plot claim");
        e("towny/plotunclaim", "", "towny:plot unclaim");
        e("towny/restoggle", "toggle=map", "towny:resident toggle map");
        e("towny/nation", "", "towny:nation");
        e("towny/nationlist", "", "towny:nation list");
        e("towny/nationnew", "name=Northmark", "towny:nation new Northmark");
        e("towny/nationjoin", "nation=Northmark", "towny:nation join Northmark");
        e("towny/nationleave", "", "towny:nation leave");
        e("towny/nationdelete", "", "towny:nation delete", "wait 10", "towny:confirm");
        e("towny/nationspawn", "", "towny:nation spawn");
        e("towny/nationonline", "", "towny:nation online");
        e("towny/nationdeposit", "amount=1000", "towny:nation deposit 1000");
        e("towny/delete", "", "towny:town delete", "wait 10", "towny:confirm");
        e("towny/reload", "", "towny:townyadmin reload all");
        e("towny/setmayor", "town=Oakvale,player=Alex", "towny:townyadmin set mayor Oakvale Alex");
        e("towny/townspawn", "town=Oakvale", "towny:townyadmin town Oakvale spawn");
        e("towny/townadd", "town=Oakvale,player=Alex", "towny:townyadmin town Oakvale add Alex");
        e("towny/givebonus", "player=Alex,amount=10", "towny:townyadmin givebonus Alex 10");
        e("towny/adminunclaim", "", "towny:townyadmin unclaim");
        e("towny/checkperm", "player=Alex,node=towny.command.town.new", "towny:townyadmin checkperm Alex towny.command.town.new");
        e("towny/backup", "", "towny:townyadmin backup");
        e("towny/newday", "", "towny:townyadmin newday");
        e("towny/towndelete", "town=Oakvale", "towny:townyadmin town Oakvale delete", "wait 10", "towny:confirm");
        e("worldedit/overlay", "block=grass_block", "worldedit:/overlay grass_block");
        e("worldedit/naturalize", "", "worldedit:/naturalize");
        e("worldedit/smooth", "amount=3", "worldedit:/smooth 3");
        e("worldedit/stack", "amount=2", "worldedit:/stack 2");
        e("worldedit/move", "amount=5", "worldedit:/move 5");
        e("worldedit/clearclipboard", "", "worldedit:clearclipboard");
        e("worldedit/hsphere", "block=glass,radius=10", "worldedit:/hsphere glass 10");
        e("worldedit/hcyl", "block=stone,radius=5", "worldedit:/hcyl stone 5");
        e("worldedit/pyramid", "block=sandstone,radius=10", "worldedit:/pyramid sandstone 10");
        e("worldedit/drain", "radius=10", "worldedit:/drain 10");
        e("worldedit/fixwater", "radius=5", "worldedit:fixwater 5");
        e("worldedit/butcher", "radius=20", "worldedit:butcher 20");
        e("multiverse/who", "", "multiverse-core:mv who");
        e("multiverse/coords", "", "multiverse-core:mv coordinates");
        e("multiverse/tpother", "player=Alex,world=world_nether", "multiverse-core:mv tp Alex world_nether");
        e("multiverse/import", "name=old_world,environment=normal", "multiverse-core:mv import old_world normal");
        e("multiverse/clone", "world=world,name=world_copy", "multiverse-core:mv clone world world_copy");
        e("multiverse/remove", "world=old", "multiverse-core:mv remove old");
        e("chunky/startborder", "world=world", "chunky:chunky world world", "chunky:chunky worldborder", "chunky:chunky start");
        e("chunky/selection", "", "chunky:chunky selection");
        e("chunky/pattern", "pattern=spiral", "chunky:chunky pattern spiral");
        e("chunky/quiet", "amount=60", "chunky:chunky quiet 60");
        e("griefprevention/unlockdrops", "", "griefprevention:unlockdrops");
        e("griefprevention/claimexplosions", "", "griefprevention:claimexplosions");
        e("griefprevention/restrictsubclaim", "", "griefprevention:restrictsubclaim");
        e("griefprevention/givepet", "player=Alex", "griefprevention:givepet Alex");
        e("griefprevention/ignore", "player=Alex", "griefprevention:ignoreplayer Alex");
        e("griefprevention/unignore", "player=Alex", "griefprevention:unignoreplayer Alex");
        e("griefprevention/bonusall", "amount=500", "griefprevention:adjustbonusclaimblocksall 500");
        e("griefprevention/softmute", "player=Alex", "griefprevention:softmute Alex");
        e("griefprevention/deleteadminclaims", "", "griefprevention:deletealladminclaims");
        e("mcmmo/scoreboardkeep", "", "mcmmo:mcscoreboard keep");
        e("mcmmo/scoreboardclear", "", "mcmmo:mcscoreboard clear");
        e("mcmmo/partychat", "", "mcmmo:partychat");
        e("mcmmo/partykick", "player=Alex", "mcmmo:party kick Alex");
        e("mcmmo/partydisband", "", "mcmmo:party disband");
        e("mcmmo/chatspy", "", "mcmmo:mcchatspy");
        e("mcmmo/mcpurge", "", "mcmmo:mcpurge");
        e("disguises/entity", "mob=cow", "libsdisguises:disguiseentity cow");
        e("disguises/clone", "", "libsdisguises:disguiseclone");
        e("disguises/copy", "", "libsdisguises:copydisguise");
        e("disguises/undisguiseentity", "", "libsdisguises:undisguiseentity");
        e("plots/listshared", "", "plotsquared:plots list shared");
        e("plots/near", "", "plotsquared:plots near");
        e("plots/undeny", "player=Alex", "plotsquared:plots undeny Alex");
        e("plots/alias", "name=garden", "plotsquared:plots alias set garden");
        e("plots/like", "", "plotsquared:plots like");
        e("plots/done", "", "plotsquared:plots done");
        e("plots/buy", "", "plotsquared:plots buy");
        e("plots/listall", "", "plotsquared:plots list all");
        e("citizens/equip", "", "citizens:npc equip");
        e("citizens/text", "", "citizens:npc text");
        e("citizens/path", "", "citizens:npc path");
        e("citizens/glowing", "", "citizens:npc glowing");
        e("citizens/nameplate", "", "citizens:npc nameplate");
        e("citizens/vulnerable", "", "citizens:npc vulnerable");
        e("citizens/gravity", "", "citizens:npc gravity");
        e("citizens/sitting", "", "citizens:npc sitting");
        e("heroes/choose", "heroclass=Warrior", "heroes:hero choose Warrior");
        e("heroes/prof", "heroclass=Miner", "heroes:hero prof Miner");
        e("heroes/who", "player=Alex", "heroes:hero who Alex");
        e("cmi/pay", "player=Alex,amount=100", "cmi:cmi pay Alex 100");
        e("cmi/seen", "name=Alex", "cmi:cmi seen Alex");
        e("cmi/ignore", "player=Alex", "cmi:cmi ignore Alex");
        e("cmi/repair", "", "cmi:cmi repair");
        e("cmi/kick", "player=Alex", "cmi:cmi kick Alex");
        e("cmi/mute", "player=Alex", "cmi:cmi mute Alex");
        e("cmi/ban", "player=Alex", "cmi:cmi ban Alex");
        e("cmi/unban", "name=Alex", "cmi:cmi unban Alex");
        e("iris/whatbiome", "", "iris:iris what biome");
        e("iris/version", "", "iris:iris version");
        e("towny/setspawn", "", "towny:town set spawn");
        e("towny/sethomeblock", "", "towny:town set homeblock");
        e("towny/rename", "name=Oakvale", "towny:town set name Oakvale");
        e("towny/buybonus", "amount=5", "towny:town buy bonus 5");
        e("towny/outlaw", "player=Alex", "towny:town outlaw add Alex");
        e("towny/plotset", "plottype=shop", "towny:plot set shop");
        e("towny/friend", "player=Alex", "towny:resident friend add Alex");
        e("towny/ally", "nation=Northmark", "towny:nation ally add Northmark");
        e("deluxemenus/open", "menu=shop", "deluxemenus:deluxemenus open shop");
        e("deluxemenus/openfor", "menu=shop,player=Alex", "deluxemenus:deluxemenus open shop Alex");
        e("deluxemenus/list", "", "deluxemenus:deluxemenus list");
        e("deluxemenus/reload", "", "deluxemenus:deluxemenus reload");
        e("crazyauctions/market", "", "crazyauctions:crazyauctions");
        e("crazyauctions/sell", "price=100", "crazyauctions:crazyauctions sell 100");
        e("crazyauctions/bid", "price=500", "crazyauctions:crazyauctions bid 500");
        e("crazyauctions/expired", "", "crazyauctions:crazyauctions expired");
        e("crazyauctions/listed", "", "crazyauctions:crazyauctions listed");
        e("crazyauctions/view", "player=Alex", "crazyauctions:crazyauctions view Alex");
        e("crazyauctions/reload", "", "crazyauctions:crazyauctions reload");
        e("bentobox/island", "", "island");
        e("bentobox/go", "", "island go");
        e("bentobox/spawn", "", "island spawn");
        e("bentobox/sethome", "", "island sethome");
        e("bentobox/settings", "", "island settings");
        e("bentobox/team", "", "island team");
        e("bentobox/invite", "player=Alex", "island team invite Alex");
        e("bentobox/accept", "", "island team accept");
        e("bentobox/leave", "", "island team leave", "wait 10", "island team leave");
        e("bentobox/expel", "player=Alex", "island expel Alex");
        e("bentobox/ban", "player=Alex", "island ban Alex");
        e("bentobox/unban", "player=Alex", "island unban Alex");
        e("bentobox/reset", "", "island reset", "wait 10", "island reset");
        e("bentobox/info", "player=Alex", "bsbadmin info Alex");
        e("bentobox/tp", "player=Alex", "bsbadmin tp Alex");
        e("bentobox/delete", "player=Alex", "bsbadmin delete Alex", "wait 10", "bsbadmin delete Alex");
        e("bentobox/manage", "", "bentobox manage");
        e("bentobox/version", "", "bentobox version");
        e("bentobox/reload", "", "bentobox reload");
        e("crazycrates/crates", "", "crazycrates");
        e("crazycrates/keys", "", "keys");
        e("crazycrates/give", "keytype=virtual,crate=Basic,amount=5,player=Alex", "crazycrates give virtual Basic 5 Alex");
        e("crazycrates/open", "crate=Basic,keytype=virtual", "crazycrates open Basic virtual");
        e("crazycrates/set", "crate=Basic", "crazycrates set Basic");
        e("crazycrates/list", "", "crazycrates list");
        e("crazycrates/reload", "", "crazycrates reload");
    }

    private static void e(String key, String values, String... lines) {
        String[] row = new String[lines.length + 1];
        row[0] = values;
        System.arraycopy(lines, 0, row, 1, lines.length);
        EXPECTED.put(key, row);
    }

    static Map<String, String> values(String spec) {
        Map<String, String> map = new HashMap<>();
        if (spec.isEmpty()) return map;
        for (String pair : spec.split(",")) { String[] kv = pair.split("=", 2); map.put(kv[0], kv[1]); }
        return map;
    }

    @Test void givenEveryButtonOfEveryMenu_whenSentWithValidValues_thenThePluginsOwnCommandIsSent() {
        int buttons = 0;
        for (CommandMenu menu : CommandMenus.BUILT_IN) for (CommandAction action : menu.actions()) {
            String key = menu.key() + "/" + action.id();
            String[] row = EXPECTED.get(key);
            assertNotNull(row, "no expectation for " + key);
            Optional<List<String>> lines = menu.lines(action, values(row[0]), true);
            assertEquals(Optional.of(List.of(row).subList(1, row.length)), lines, key);
            buttons++;
        }
        assertEquals(EXPECTED.size(), buttons, "every expectation belongs to a button");
    }

    @Test void givenNamespacedOff_whenSent_thenPlainCommand() {
        CommandMenu menu = CommandMenus.ESSENTIALS;
        assertEquals(Optional.of(List.of("home base")), menu.lines(menu.action("home"), values("home=base"), false));
        assertEquals(Optional.of(List.of("spawn")), menu.lines(menu.action("spawn"), values(""), false), "own namespace dropped too");
        assertEquals(Optional.of(List.of("chunky cancel", "chunky confirm")),
                CommandMenus.CHUNKY.lines(CommandMenus.CHUNKY.action("cancel"), values(""), false), "several lines, all plain");
    }

    @Test void givenOptionalPlayerEmpty_whenLookupSent_thenTheUserPartIsLeftOut() {
        CommandMenu co = CommandMenus.COREPROTECT;
        assertEquals(Optional.of(List.of("coreprotect:co lookup t:7d r:5")), co.lines(co.action("lookup"), values("time=7d,radius=5"), true));
        assertEquals(Optional.of(List.of("coreprotect:co lookup t:7d r:5")), co.lines(co.action("lookup"), values("user=,time=7d,radius=5"), true));
    }

    @Test void givenHostileOrMissingValues_whenSent_thenNothingIsSent() {
        CommandMenu ess = CommandMenus.ESSENTIALS;
        assertTrue(ess.lines(ess.action("home"), values(""), true).isEmpty(), "required value missing");
        assertTrue(ess.lines(ess.action("home"), Map.of("home", "base op Steve"), true).isEmpty(), "spaces would add arguments");
        assertTrue(ess.lines(ess.action("sethome"), Map.of("name", "a;b"), true).isEmpty());
        assertTrue(ess.lines(ess.action("sethome"), Map.of("name", "x".repeat(49)), true).isEmpty(), "too long");
        assertTrue(ess.lines(ess.action("tpa"), Map.of("player", "Alex/../op"), true).isEmpty());
        assertTrue(ess.lines(ess.action("gamemode"), Map.of("mode", "op"), true).isEmpty(), "not one of the choices");
        CommandMenu co = CommandMenus.COREPROTECT;
        assertTrue(co.lines(co.action("rollback"), values("time=999d,radius=5"), true).isEmpty(), "times are choices only");
        CommandMenu lp = CommandMenus.LUCKPERMS;
        assertTrue(lp.lines(lp.action("userperm"), Map.of("player", "Alex", "node", "a b", "value", "true"), true).isEmpty());
    }

    @Test void givenDangerousButtons_whenDefined_thenTheyAskFirst() {
        Set<String> confirmed = Set.of("essentials/delhome", "essentials/delwarp", "essentials/ban", "coreprotect/purge", "worldguard/remove", "coreprotect/rollback",
                "coreprotect/restore", "coreprotect/undo", "multiverse/unload", "multiverse/delete", "multiverse/regen", "luckperms/deletegroup",
                "worldedit/cut", "worldedit/regen", "chunky/cancel", "griefprevention/abandonclaim", "griefprevention/abandonall",
                "griefprevention/transfer", "griefprevention/deleteclaim", "griefprevention/deleteall",
                "mcmmo/skillreset", "mcmmo/mcremove", "disguises/undisguiseradius", "plots/clear", "plots/delete", "plots/setowner",
                "citizens/remove", "citizens/reload", "heroes/reset", "heroes/resetrace", "cmi/removehome", "cmi/removewarp", "iris/remove",
                "towny/leave", "towny/claim", "towny/unclaim", "towny/kick", "towny/plotunclaim", "towny/nationleave", "towny/nationdelete", "towny/delete",
                "towny/setmayor", "towny/adminunclaim", "towny/newday", "towny/towndelete",
                "worldedit/butcher", "multiverse/remove", "griefprevention/deleteadminclaims", "mcmmo/partydisband", "mcmmo/mcpurge", "cmi/ban", "towny/rename",
                "bentobox/leave", "bentobox/reset", "bentobox/delete");
        for (CommandMenu menu : CommandMenus.BUILT_IN) for (CommandAction action : menu.actions())
            assertEquals(confirmed.contains(menu.key() + "/" + action.id()), action.confirm(), menu.key() + "/" + action.id());
    }

    static Predicate<String> perms(String... nodes) { return Set.of(nodes)::contains; }

    @Test void givenAPlayerWithFewPermissions_whenMenuBuilt_thenOnlyTheirButtonsAreShown() {
        CommandMenu ess = CommandMenus.ESSENTIALS;
        Predicate<String> has = perms("essentials.home", "essentials.spawn", "essentials.tpa");
        assertEquals(List.of("home", "spawn", "tpa"), ess.visible(has, false).stream().map(CommandAction::id).toList());
        assertTrue(ess.visible(has, true).isEmpty(), "no admin buttons");
        assertTrue(ess.anyVisible(has));
        assertFalse(CommandMenus.LUCKPERMS.anyVisible(has), "LuckPerms menu stays closed");
        assertFalse(CommandMenus.COREPROTECT.anyVisible(perms()), "nobody without permissions");
    }

    @Test void givenAnOperator_whenMenuBuilt_thenEveryButtonIsShown() {
        for (CommandMenu menu : CommandMenus.BUILT_IN)
            assertEquals(menu.actions().size(), menu.visible(n -> true, false).size() + menu.visible(n -> true, true).size(), menu.key());
    }

    @Test void givenWorldGuardWildcardNodes_whenMenuBuilt_thenRegionButtonsFollowAnyOfThem() {
        CommandMenu wg = CommandMenus.WORLDGUARD;
        assertEquals(List.of("here", "info"), wg.visible(perms("worldguard.region.info.own.*"), false).stream().map(CommandAction::id).toList());
        assertEquals(List.of("flag", "unflag"), wg.visible(perms("worldguard.region.flag.regions.*"), true).stream().map(CommandAction::id).toList());
    }

    @Test void givenMultiverseAndLuckPermsNodes_whenMenuBuilt_thenTheirOwnNodesDecide() {
        assertEquals(List.of("tp"), CommandMenus.MULTIVERSE.visible(perms("multiverse.teleport.self.w"), false).stream().map(CommandAction::id).toList());
        assertEquals(List.of("listgroups", "editor"), CommandMenus.LUCKPERMS.visible(perms("luckperms.listgroups", "luckperms.editor"), true)
                .stream().map(CommandAction::id).toList());
        assertEquals(List.of("inspect", "near"), CommandMenus.COREPROTECT.visible(perms("coreprotect.inspect", "coreprotect.lookup.near"), true)
                .stream().map(CommandAction::id).toList());
    }

    @Test void givenLiveOptions_whenPageBuilt_thenListsBecomeButtonsAndTheRestFormsOrQuickButtons() {
        Sources sources = Sources.of(source -> switch (source) {
            case "homes" -> List.of("base", "farm");
            case "kits" -> List.of("tools", "vip", "bad name");
            case "warps" -> new ArrayList<>(java.util.stream.IntStream.range(0, 30).mapToObj(i -> "w" + i).toList());
            default -> null;
        });
        Predicate<String> has = perms("essentials.home", "essentials.kit", "essentials.kits.tools", "essentials.warp", "essentials.tpa",
                "essentials.sethome", "essentials.spawn");
        MenuPage page = MenuPage.of(CommandMenus.ESSENTIALS, false, has, sources, null);
        Map<String, MenuPage.Block> blocks = new LinkedHashMap<>();
        for (MenuPage.Block block : page.blocks()) blocks.put(block.action().id(), block);
        assertEquals(List.of("home", "sethome", "warp", "spawn", "tpa", "kit"), List.copyOf(blocks.keySet()));
        assertEquals(List.of("base", "farm"), ((MenuPage.Entries) blocks.get("home")).values());
        assertEquals(List.of("tools"), ((MenuPage.Entries) blocks.get("kit")).values(), "kits need essentials.kits.<name>; bad names never show");
        MenuPage.Form warp = (MenuPage.Form) blocks.get("warp");
        assertEquals(30, warp.options().get("warp").orElseThrow().size(), "more than " + MenuPage.MAX_BUTTONS + " options: one choice");
        assertTrue(((MenuPage.Form) blocks.get("sethome")).options().get("name").isEmpty(), "typed");
        assertFalse(((MenuPage.Quick) blocks.get("spawn")).pickPlayer());
        assertTrue(((MenuPage.Quick) blocks.get("tpa")).pickPlayer(), "one player: Core's player picker");
    }

    @Test void givenWorldEditChunkyAndGriefPreventionNodes_whenMenuBuilt_thenOnlyTheirButtonsAreShown() {
        assertEquals(List.of("wand", "pos1", "pos2", "desel"), CommandMenus.WORLDEDIT.visible(perms("worldedit.wand", "worldedit.selection.pos"), false)
                .stream().map(CommandAction::id).toList());
        assertTrue(CommandMenus.WORLDEDIT.visible(perms("worldedit.wand", "worldedit.selection.pos"), true).isEmpty());
        assertFalse(CommandMenus.CHUNKY.anyVisible(perms("griefprevention.claims")), "Chunky is for admins only");
        assertEquals(List.of("pause", "progress"), CommandMenus.CHUNKY.visible(perms("chunky.command.pause", "chunky.command.progress"), true)
                .stream().map(CommandAction::id).toList());
        // GriefPrevention's defaults: claims, abandonallclaims and trapped are true for everyone
        Predicate<String> member = perms("griefprevention.claims", "griefprevention.abandonallclaims", "griefprevention.trapped");
        assertEquals(16, CommandMenus.GRIEFPREVENTION.visible(member, false).size());
        assertTrue(CommandMenus.GRIEFPREVENTION.visible(member, true).isEmpty(), "admin page needs the op nodes");
    }

    @Test void givenPaidPluginNodes_whenMenuBuilt_thenOnlyTheirButtonsAreShown() {
        // mcMMO defaults: a member has the skill and party nodes, not the admin ones
        Predicate<String> member = perms("mcmmo.commands.mcstats", "mcmmo.commands.mining", "mcmmo.commands.party.create", "mcmmo.commands.ptp");
        assertEquals(List.of("stats", "skill", "partycreate", "ptp"), CommandMenus.MCMMO.visible(member, false).stream().map(CommandAction::id).toList());
        assertTrue(CommandMenus.MCMMO.visible(member, true).isEmpty());
        // Heroes gives its info and party commands to everyone; reset and binds need their nodes
        List<String> heroes = CommandMenus.HEROES.visible(perms(), false).stream().map(CommandAction::id).toList();
        assertTrue(heroes.containsAll(List.of("skills", "stats", "partyinvite", "partypvp")));
        assertFalse(heroes.contains("reset"));
        assertFalse(heroes.contains("bind"));
        assertTrue(CommandMenus.HEROES.visible(perms(), true).isEmpty());
        // CMI, PlotSquared, Lib's Disguises: one node per button
        assertEquals(List.of("sethome", "tpa"), CommandMenus.CMI.visible(perms("cmi.command.sethome", "cmi.command.tpa"), false)
                .stream().map(CommandAction::id).toList());
        assertEquals(List.of("auto", "home", "visit"), CommandMenus.PLOTSQUARED.visible(perms("plots.auto", "plots.home", "plots.visit.owned"), false)
                .stream().map(CommandAction::id).toList());
        // Lib's Disguises gives every seecmd node to everyone: they decide nothing; its own per-type nodes do
        assertEquals(List.of("viewself", "viewbar"), CommandMenus.DISGUISES.visible(
                perms("libsdisguises.seecmd.disguise", "libsdisguises.seecmd.undisguise", "libsdisguises.seecmd.disguiseplayer"), false)
                .stream().map(CommandAction::id).toList());
        assertTrue(CommandMenus.DISGUISES.visible(perms("libsdisguises.seecmd.disguiseplayer", "libsdisguises.seecmd.disguiseradius"), true).isEmpty(),
                "no admin page from the seecmd nodes");
        assertEquals(List.of("disguise", "undisguise", "viewself", "viewbar"), CommandMenus.DISGUISES.visible(
                Permissions.of(perms("libsdisguises.undisguise"), () -> List.of("libsdisguises.disguise.cow")), false).stream().map(CommandAction::id).toList(),
                "one granted type is enough for the disguise button");
        // Citizens and Iris are admin tools only
        assertFalse(CommandMenus.CITIZENS.anyVisible(perms("mcmmo.commands.mcstats")));
        assertTrue(CommandMenus.CITIZENS.visible(n -> true, false).isEmpty());
        assertFalse(CommandMenus.IRIS.anyVisible(perms("citizens.npc.create")));
        assertEquals(14, CommandMenus.IRIS.visible(perms("iris.all"), true).size());
    }

    /** Towny's default ranks (townyperms.yml of Towny 0.103.3.0). */
    static final String[] TOWNY_NOMAD = { "towny.command.towny.map", "towny.command.town.online", "towny.command.town.here", "towny.command.town.new",
            "towny.command.town.join", "towny.command.town.list.*", "towny.command.plot.perm", "towny.command.nation.list.*", "towny.town.spawn.public" };

    @Test void givenTownyRanks_whenMenuBuilt_thenNomadMayorAndAdminSeeTheirButtons() {
        List<String> nomad = CommandMenus.TOWNY.visible(perms(TOWNY_NOMAD), false).stream().map(CommandAction::id).toList();
        assertEquals(List.of("switches", "itemuse", "status", "town", "here", "map", "list", "online", "visit", "new", "join", "inviteaccept", "invitedeny", "nation", "nationlist"), nomad);
        assertTrue(CommandMenus.TOWNY.visible(perms(TOWNY_NOMAD), true).isEmpty(), "no admin page for a nomad");
        // a mayor gets towny.command.town.* and towny.command.plot.* from Towny: wildcard nodes count, and so does any node below
        Predicate<String> mayor = Permissions.of(perms("towny.command.town.*", "towny.command.plot.*", "towny.command.town.claim.*",
                "towny.command.town.toggle.*", "towny.command.town.leave", "towny.command.town.deposit", "towny.command.plot.forsale",
                "towny.command.plot.perm.gui", "towny.town.spawn.town"), () -> List.of("towny.command.town.toggle.pvp", "towny.command.town.toggle.public"));
        List<String> mayorIds = CommandMenus.TOWNY.visible(mayor, false).stream().map(CommandAction::id).toList();
        assertTrue(mayorIds.containsAll(List.of("permgui", "claim", "towntoggle", "forsale", "spawn", "leave", "deposit")), mayorIds.toString());
        Sources toggles = Sources.of(src -> src.equals("towny-town-toggles") ? CommandMenus.TOWNY_TOWN_TOGGLES : null);
        MenuPage page = MenuPage.of(CommandMenus.TOWNY, false, Permissions.of(perms("towny.command.town.toggle.pvp"), () -> List.of("towny.command.town.toggle.pvp")), toggles, null);
        assertEquals(List.of("pvp"), page.blocks().stream().filter(b -> b.action().id().equals("towntoggle")).map(b -> ((MenuPage.Entries) b).values())
                .findFirst().orElseThrow(), "only the toggles Towny gives the player");
        assertEquals(10, CommandMenus.TOWNY.visible(n -> true, true).size(), "admin page");
        assertTrue(CommandMenus.TOWNY.visible(perms("towny.command.townyadmin.reload"), true).stream().map(CommandAction::id).toList().equals(List.of("reload")));
    }

    @Test void givenMcmmoSkillsMobsAndNpcs_whenPageBuilt_thenListsFollowNodesAndShowLabels() {
        Sources sources = new Sources() {
            @Override public Optional<List<String>> values(String source, org.bukkit.entity.Player player) {
                return switch (source) {
                    case "mcmmo-skills" -> Optional.of(CommandMenus.MCMMO_SKILLS);
                    case "npcs" -> Optional.of(List.of("1", "2"));
                    default -> Optional.empty();
                };
            }
            @Override public String label(String source, String value) { return source.equals("npcs") ? "#" + value + " Guard" : value; }
        };
        MenuPage page = MenuPage.of(CommandMenus.MCMMO, false, perms("mcmmo.commands.mining", "mcmmo.commands.fishing"), sources, null);
        MenuPage.Entries skills = (MenuPage.Entries) page.blocks().get(0);
        assertEquals(List.of("fishing", "mining"), skills.values(), "only the skills the player may open");
        MenuPage citizens = MenuPage.of(CommandMenus.CITIZENS, true, perms("citizens.npc.select"), sources, null);
        assertEquals(List.of("1", "2"), ((MenuPage.Entries) citizens.blocks().get(0)).values());
        assertEquals("#2 Guard", sources.label("npcs", "2"));
        // without a mob source (no server), the disguise is typed
        MenuPage disguise = MenuPage.of(CommandMenus.DISGUISES, false, perms("libsdisguises.disguise.*"), sources, null);
        assertTrue(((MenuPage.Form) disguise.blocks().get(0)).options().get("mob").isEmpty());
        assertEquals(List.of("1", "2", "10"), Sources.numeric(List.of("10", "2", "1")));
    }

    @Test void givenTheDangerousPaidButtons_whenSent_thenPlotSquaredConfirmFollowsOnlyAfterOurs() {
        CommandMenu plots = CommandMenus.PLOTSQUARED;
        assertTrue(plots.action("clear").confirm());
        assertEquals(List.of("plotsquared:plots clear", "wait 10", "plotsquared:plots confirm"), plots.lines(plots.action("clear"), Map.of(), true).orElseThrow());
        assertEquals(List.of("plots clear", "wait 10", "plots confirm"), plots.lines(plots.action("clear"), Map.of(), false).orElseThrow());
        assertTrue(CommandMenus.IRIS.lines(CommandMenus.IRIS.action("create"), Map.of("name", "a b"), true).isEmpty(), "no spaces in Iris values");
        assertTrue(CommandMenus.MCMMO.lines(CommandMenus.MCMMO.action("addlevels"), values("player=Alex,skill=mining,amount=9999"), true).isEmpty(),
                "amounts are choices only");
    }

    @Test void givenDangerousActionWithOnePlayer_whenPageBuilt_thenItIsAFormThatAsksNotThePicker() {
        MenuPage page = MenuPage.of(CommandMenus.GRIEFPREVENTION, true, perms("griefprevention.deleteclaims"), Sources.of(s -> null), null);
        Map<String, MenuPage.Block> blocks = new LinkedHashMap<>();
        for (MenuPage.Block block : page.blocks()) blocks.put(block.action().id(), block);
        assertInstanceOf(MenuPage.Form.class, blocks.get("deleteall"), "the picker would send at once");
        assertInstanceOf(MenuPage.Quick.class, blocks.get("deleteclaim"));
        MenuPage trust = MenuPage.of(CommandMenus.GRIEFPREVENTION, false, perms("griefprevention.claims"), Sources.of(s -> null), null);
        assertTrue(trust.blocks().stream().filter(b -> b.action().id().equals("trust")).map(b -> ((MenuPage.Quick) b).pickPlayer()).findFirst().orElseThrow());
    }

    @Test void givenFieldLabelEqualToItsSection_whenCompared_thenOnlyOneIsShown() {
        assertTrue(MenuPage.repeats("Home", "Home"));
        assertTrue(MenuPage.repeats("Game mode", "game-mode"));
        assertFalse(MenuPage.repeats("Set home", "Name"));
        assertFalse(MenuPage.repeats("", ""));
        // every repeated pair in the shipped English labels is one the screen and chest drop (EssentialsX Home, Warp, Kit ...)
        YamlConfiguration en = LangTest.load("en");
        List<String> repeated = new ArrayList<>();
        for (CommandMenu menu : CommandMenus.BUILT_IN) for (CommandAction action : menu.actions()) for (CommandAction.Param param : action.params())
            if (MenuPage.repeats(en.getString("cmd." + menu.key() + "." + action.id()), en.getString("cmd.param." + param.id()))) repeated.add(menu.key() + "/" + action.id());
        assertEquals(List.of("essentials/home", "essentials/warp", "essentials/kit", "essentials/gamemode", "essentials/time", "essentials/weather",
                "cmi/gamemode", "cmi/time", "cmi/weather"), repeated);
    }

    @Test void givenTheSourceIsMissing_whenPageBuilt_thenTheValueIsTyped() {
        MenuPage page = MenuPage.of(CommandMenus.ESSENTIALS, false, perms("essentials.home"), Sources.of(s -> null), null);
        MenuPage.Form home = (MenuPage.Form) page.blocks().get(0);
        assertTrue(home.options().get("home").isEmpty());
    }

    @Test void givenConfig_whenRead_thenMenusOnByDefaultAndSwitchable() throws Exception {
        MenuSettings defaults = MenuSettings.read(new YamlConfiguration(), CommandMenus.BUILT_IN);
        for (CommandMenu menu : CommandMenus.BUILT_IN) assertTrue(defaults.enabled(menu), menu.plugin());
        assertTrue(defaults.namespaced());
        assertFalse(defaults.logCommands());
        YamlConfiguration yaml = new YamlConfiguration();
        yaml.loadFromString("command-menus:\n  LuckPerms:\n    enabled: false\n  namespaced-commands: false\n");
        MenuSettings off = MenuSettings.read(yaml, CommandMenus.BUILT_IN);
        assertFalse(off.enabled(CommandMenus.LUCKPERMS));
        assertTrue(off.enabled(CommandMenus.ESSENTIALS));
        assertFalse(off.namespaced());
    }

    @Test void givenTheShippedConfigs_whenRead_thenEveryMenuHasItsAddonWithCommandAndSwitch() {
        for (CommandMenu menu : CommandMenus.BUILT_IN) {
            YamlConfiguration shipped = AddonsTest.resource(menu.key(), "config.yml");
            assertTrue(shipped.getBoolean("enabled", false), menu.plugin());
            YamlConfiguration pluginYml = AddonsTest.resource(menu.key(), "plugin.yml");
            assertTrue(pluginYml.isConfigurationSection("commands." + menu.command()), menu.command());
            assertTrue(pluginYml.getStringList("softdepend").contains(menu.plugin()), menu.plugin());
        }
    }

    /** The buttons that open a plugin's own window (D-294 point 3), and the plugins that have one. */
    static final Map<String, List<String>> WINDOWS = Map.of(
            "plots", List.of("music"), "citizens", List.of("configgui"), "heroes", List.of("menu", "attributes"),
            "cmi", List.of("kits", "warps", "homes", "options"), "towny", List.of("permgui", "switches", "itemuse"),
            "crazyauctions", List.of("market", "expired", "listed"), "bentobox", List.of("settings", "team", "manage"), "crazycrates", List.of("crates"));

    @Test void givenPluginsWithOwnWindows_whenMenusBuilt_thenEachHasItsOpenWindowButtonsAndNoOtherMenuHasAny() {
        for (CommandMenu menu : CommandMenus.BUILT_IN) {
            List<String> windows = menu.actions().stream().filter(CommandAction::window).map(CommandAction::id).toList();
            assertEquals(WINDOWS.getOrDefault(menu.key(), List.of()), windows, menu.key());
            for (CommandAction action : menu.actions()) if (action.window()) {
                assertTrue(action.params().isEmpty(), "one click: " + menu.key() + "/" + action.id());
                assertFalse(action.confirm(), "opening a window needs no confirmation");
                assertEquals(1, action.lines().size());
            }
            assertTrue(menu.withoutWindows().actions().stream().noneMatch(CommandAction::window));
            assertEquals(menu.actions().size() - windows.size(), menu.withoutWindows().actions().size());
        }
        // shown only with the command's own permission; Heroes' attribute window is free in Heroes
        assertEquals(List.of("kits", "homes"), CommandMenus.CMI.visible(perms("cmi.command.kit", "cmi.command.homes"), false).stream()
                .map(CommandAction::id).toList());
        assertEquals(List.of("attributes"), CommandMenus.HEROES.visible(perms(), false).stream().filter(CommandAction::window).map(CommandAction::id).toList());
        assertTrue(CommandMenus.CITIZENS.action("configgui").admin(), "the NPC window is an admin tool like the rest of Citizens");
    }

    @Test void givenOwnWindowsSwitch_whenRead_thenOnByDefaultAndItHidesOnlyThoseButtons() throws Exception {
        assertTrue(MenuSettings.read(new YamlConfiguration(), CommandMenus.BUILT_IN).ownWindows());
        YamlConfiguration shipped = AddonsTest.resource("cmi", "config.yml");
        assertTrue(shipped.getBoolean("own-windows", false), "shipped config has the switch, on");
        YamlConfiguration yaml = new YamlConfiguration();
        yaml.loadFromString("command-menus:\n  own-windows: false\n");
        MenuSettings off = MenuSettings.read(yaml, CommandMenus.BUILT_IN);
        assertFalse(off.ownWindows());
        assertFalse(off.shows(CommandMenus.CMI.action("kits")));
        assertTrue(off.shows(CommandMenus.CMI.action("sethome")));
    }

    @Test void givenAnyBelowNode_whenChecked_thenAnyGrantedNodeUnderThePrefixCounts() {
        var has = Permissions.of(perms("plain.node"), () -> List.of("libsdisguises.disguise.zombie", "other.node"));
        assertTrue(has.test("plain.node"));
        assertTrue(has.test("libsdisguises.disguise.**"));
        assertFalse(has.test("libsdisguises.disguiseplayer.**"), "a different command is not below the prefix");
        assertFalse(has.test("libsdisguises.**".replace("libsdisguises", "nothing")));
        assertFalse(Permissions.of(perms(), () -> List.of("libsdisguises.disguiseviewself")).test("libsdisguises.disguise.**"),
                "a longer word with the same start is not below the prefix");
    }

    @Test void givenDisguiseNodes_whenMobListBuilt_thenOnlyTheGrantedTypesOrAllWithWildcardOrCategory() {
        Sources mobs = Sources.of(s -> s.equals("mobs") ? List.of("cow", "creeper", "zombie") : null);
        java.util.function.Function<Predicate<String>, List<String>> entries = has -> {
            MenuPage page = MenuPage.of(CommandMenus.DISGUISES, false, has, mobs, null);
            return page.blocks().stream().filter(b -> b.action().id().equals("disguise")).map(b -> ((MenuPage.Entries) b).values()).findFirst().orElseThrow();
        };
        assertEquals(List.of("zombie"), entries.apply(Permissions.of(perms("libsdisguises.disguise.zombie"), () -> List.of("libsdisguises.disguise.zombie"))));
        assertEquals(List.of("cow", "creeper", "zombie"), entries.apply(perms("libsdisguises.disguise.*")));
        assertEquals(List.of("cow", "creeper", "zombie"), entries.apply(perms("libsdisguises.disguise.mob")));
    }

    @Test void givenEveryButton_whenTranslated_thenAllSevenLanguagesHaveItsLabelAndParams() {
        for (String code : LangTest.LANGUAGES) {
            YamlConfiguration lang = LangTest.load(code);
            for (String key : List.of("cmd.windows", "cmd.windows-switch", "cmd.windows-switch-description", "cmd.chest.window"))
                assertTrue(lang.contains(key), code + " " + key);
            assertTrue(lang.getString("cmd.windows").contains("{plugin}"), code);
        }
        for (String code : LangTest.LANGUAGES) {
            YamlConfiguration lang = LangTest.load(code);
            for (CommandMenu menu : CommandMenus.BUILT_IN) {
                for (String part : List.of("title", "desc", "switch")) assertTrue(lang.contains("cmd." + menu.key() + "." + part), code + " " + menu.key() + "." + part);
                for (CommandAction action : menu.actions()) {
                    assertTrue(lang.contains("cmd." + menu.key() + "." + action.id()), code + " " + menu.key() + "." + action.id());
                    for (CommandAction.Param param : action.params()) assertTrue(lang.contains("cmd.param." + param.id()), code + " param " + param.id());
                }
            }
        }
    }
}
