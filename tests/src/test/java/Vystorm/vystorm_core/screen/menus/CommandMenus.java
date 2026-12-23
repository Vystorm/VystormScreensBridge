package Vystorm.vystorm_core.screen.menus;

import java.util.List;

/** The menus of all command add-ons in one place (the tests' view of VystormScreensBridge 1.0.0's built-in list). */
final class CommandMenus {
    private CommandMenus() {}

    static final CommandMenu ESSENTIALS = at.esoren.vystormmenus.essentials.Menu.ESSENTIALS;
    static final CommandMenu WORLDGUARD = at.esoren.vystormmenus.worldguard.Menu.WORLDGUARD;
    static final CommandMenu WORLDEDIT = at.esoren.vystormmenus.worldedit.Menu.WORLDEDIT;
    static final CommandMenu COREPROTECT = at.esoren.vystormmenus.coreprotect.Menu.COREPROTECT;
    static final CommandMenu MULTIVERSE = at.esoren.vystormmenus.multiverse.Menu.MULTIVERSE;
    static final CommandMenu LUCKPERMS = at.esoren.vystormmenus.luckperms.Menu.LUCKPERMS;
    static final CommandMenu CHUNKY = at.esoren.vystormmenus.chunky.Menu.CHUNKY;
    static final CommandMenu GRIEFPREVENTION = at.esoren.vystormmenus.griefprevention.Menu.GRIEFPREVENTION;
    static final CommandMenu MCMMO = at.esoren.vystormmenus.mcmmo.Menu.MCMMO;
    static final CommandMenu DISGUISES = at.esoren.vystormmenus.disguises.Menu.DISGUISES;
    static final CommandMenu PLOTSQUARED = at.esoren.vystormmenus.plots.Menu.PLOTSQUARED;
    static final CommandMenu CITIZENS = at.esoren.vystormmenus.citizens.Menu.CITIZENS;
    static final CommandMenu HEROES = at.esoren.vystormmenus.heroes.Menu.HEROES;
    static final CommandMenu CMI = at.esoren.vystormmenus.cmi.Menu.CMI;
    static final CommandMenu IRIS = at.esoren.vystormmenus.iris.Menu.IRIS;
    static final CommandMenu TOWNY = at.esoren.vystormmenus.towny.Menu.TOWNY;
    // chest add-ons with a command menu of their own (round 8)
    static final CommandMenu DELUXEMENUS = at.esoren.vystormmenus.deluxemenus.Menu.DELUXEMENUS;
    static final CommandMenu CRAZYAUCTIONS = at.esoren.vystormmenus.crazyauctions.Menu.CRAZYAUCTIONS;
    static final CommandMenu BENTOBOX = at.esoren.vystormmenus.bentobox.Menu.BENTOBOX;
    static final CommandMenu CRAZYCRATES = at.esoren.vystormmenus.crazycrates.Menu.CRAZYCRATES;

    static final List<String> MCMMO_SKILLS = at.esoren.vystormmenus.mcmmo.Menu.MCMMO_SKILLS;
    static final List<String> TOWNY_TOWN_TOGGLES = at.esoren.vystormmenus.towny.Menu.TOWNY_TOWN_TOGGLES;
    static final List<String> TOWNY_RESIDENT_TOGGLES = at.esoren.vystormmenus.towny.Menu.TOWNY_RESIDENT_TOGGLES;

    static final List<CommandMenu> BUILT_IN = List.of(ESSENTIALS, WORLDGUARD, WORLDEDIT, COREPROTECT, MULTIVERSE, LUCKPERMS, CHUNKY, GRIEFPREVENTION,
            MCMMO, DISGUISES, PLOTSQUARED, CITIZENS, HEROES, CMI, IRIS, TOWNY, DELUXEMENUS, CRAZYAUCTIONS, BENTOBOX, CRAZYCRATES);

    static CommandMenu byKey(String key) {
        for (CommandMenu menu : BUILT_IN) if (menu.key().equals(key)) return menu;
        return null;
    }
}
