# Vystorm Menus

Free add-ons for Vystorm Core: one small jar per supported plugin. Chest-menu add-ons show that plugin's chest menus
as Vystorm screen menus with their own switches; command add-ons give a plugin that only has commands a menu of its
own. A server installs only the ones it uses.

The general menu bridge is part of Vystorm Core since 0.90.0 (section `menu-bridge`, `/vadmin menubridge`). It is
off for every plugin until an admin switches it on per plugin: `/vadmin menubridge` in game lists the installed plugins
with one switch each. The former base plugin VystormScreensBridge is no longer needed;
remove its jar after updating Core (Core takes over its settings once).

Requirements for every jar:

- Servers: Paper, Purpur and Spigot 1.20.6 to 26.4, Java 21 or newer.
- [Vystorm Core](https://github.com/Vystorm/VystormCore) 0.90.0 or newer. With an older Core an add-on stays off and says so in one console line.
- Players see screen menus with Vystorm Core's resource pack (Minecraft 26.2 or newer). Everyone else keeps the
  normal chest menus. The command menus work for everyone: without the pack they open as chests.
- Website and wiki: https://vystorm.net · Help: https://discord.gg/U9DK6Huv7z

## Install

1. Put Vystorm Core 0.90.0 (or newer) into `plugins/`. Other plugins' chest menus stay chests until you switch a plugin
   on with `/vadmin menubridge`.
2. Add one `VystormMenus-<Plugin>` jar per plugin you run (table below).
3. Restart the server.

Every add-on is on by default. An add-on whose plugin is not installed switches itself off with one console line.
To change something, use `/vadmin config <plugin name>` or the plugin's `config.yml`.

## Add-ons

### Chest menus as screens

| Jar | Plugin | What becomes a screen | Admin command |
| --- | --- | --- | --- |
| VystormMenus-DeluxeMenus | DeluxeMenus | every menu made with DeluxeMenus; menu `/dmmenu` | `/deluxemenusscreens` |
| VystormMenus-Quests | Quests | the quest menus | `/questsscreens` |
| VystormMenus-CrazyAuctions | CrazyAuctions | the auction house menus; menu `/auctionmenu` | `/crazyauctionsscreens` |
| VystormMenus-BentoBox | BentoBox | the island menus; menu `/islandmenu` | `/bentoboxscreens` |
| VystormMenus-CrazyCrates | CrazyCrates | the crate menus; menu `/cratesmenu` | `/crazycratesscreens` |

Without its add-on, a plugin's menus can still be shown by Core's general bridge when you switch that plugin on in
`/vadmin menubridge`. The add-on knows the plugin's menu classes and has its own switch and title list. While an
add-on is installed, Core leaves that plugin's menus to it whatever Core's list says, so a menu is never judged twice.

Four of them also bring a menu of their own, built like the command menus below: `/dmmenu` opens any DeluxeMenus
menu for yourself or a player, `/auctionmenu` sells or bids the item in hand, `/islandmenu` covers the BentoBox island
(BSkyBlock) with team, visitors and an admin page, and `/cratesmenu` gives CrazyCrates keys from a crate list.

### Menus for command plugins

Each menu is in the main menu (`/vmenu`) and has its own command. Add `admin` to open the admin page, for example
`/essmenu admin`. Admins reload an add-on with `/<command> reload`.

| Jar | Plugin | Command | What the menu has |
| --- | --- | --- | --- |
| VystormMenus-EssentialsX | EssentialsX | `/essmenu` | homes, warps, kits, teleport requests; admin tools |
| VystormMenus-WorldGuard | WorldGuard | `/wgmenu` | regions, members, flags |
| VystormMenus-WorldEdit | WorldEdit | `/wemenu` | selection, clipboard, block edits |
| VystormMenus-CoreProtect | CoreProtect | `/comenu` | inspector, lookup, rollback |
| VystormMenus-Multiverse | Multiverse-Core | `/mvmenu` | worlds: visit, create, delete, regenerate |
| VystormMenus-LuckPerms | LuckPerms | `/lpmenu` | groups and permissions |
| VystormMenus-Chunky | Chunky | `/chunkymenu` | world pre-generation |
| VystormMenus-GriefPrevention | GriefPrevention | `/gpmenu` | claims and trust; admin claims |
| VystormMenus-mcMMO | mcMMO | `/mcmmomenu` | stats, skills, top list, party; admin levels and XP events |
| VystormMenus-LibsDisguises | Lib's Disguises | `/disguisemenu` | disguise as a mob or player, undisguise; admin page |
| VystormMenus-PlotSquared | PlotSquared | `/plotmenu` | get, claim and visit plots, members, flags, jukebox |
| VystormMenus-Citizens | Citizens | `/npcmenu` | create, select and edit NPCs, NPC settings window |
| VystormMenus-Heroes | Heroes | `/heroesmenu` | character, attributes, skills, party; admin page |
| VystormMenus-CMI | CMI | `/cmimenu` | kits, warps, homes, teleports; admin tools |
| VystormMenus-Iris | Iris | `/irismenu` | create worlds, pre-generate, studio (admins) |
| VystormMenus-Towny | Towny | `/townymenu` | town, plots, bank, invites, nation; admin page |

How the buttons work:

- Every button sends that plugin's own command as the player. The plugin's own permissions apply, and buttons a player
  may not use are not shown.
- Commands are sent with the plugin's prefix (`essentials:home`), so another plugin with the same command name cannot
  catch them. Switch: `namespaced-commands`.
- Dangerous buttons (delete, roll back, regenerate, unclaim, abandon) ask first.
- Where a plugin already has its own window (CMI kits, warps and homes, the PlotSquared jukebox, the Citizens NPC
  window, the Heroes windows, Towny's plot permissions), the menu has a button "Open <plugin>'s own window". When that
  plugin is switched on in `/vadmin menubridge`, the window shows as a screen menu too.

## Safety (all chest-menu jars)

- The other plugin keeps its real chest open on the server and gets every click as before.
- The screen menu never moves items. When a menu lets players put items in or take them out (a vault, a backpack),
  the first such click opens the normal chest instead, and that menu stays a chest from then on (kept in
  `plugins/vystorm_core/menu-bridge/learned.yml`, reset with `/vadmin menubridge forget` or the add-on's `forget` command).
- Vaults, backpacks and trading editors (PlayerVaults, Shopkeepers and others) are on Core's `menu-bridge.always-chest` list.
- Windows where players put in items from their own inventory open as the normal chest with the inventory: trash
  bins, kit editors, inventory editors, backpacks, "sell item" windows (`input-window-titles`, and windows with plain
  items and free slots in the middle). Ender chests and `/invsee` are never screens.
- Shift-click: sneak while you click. Screen menus have no dragging, number keys or double clicks.
- Colours, hex colours, gradients and raw codes (`&c`, `&#ff8800`) show on the screen; tiles show enchantments and
  potion effects like the chest tooltip. Switches: `format-text`, `tooltip-details`.

## Commands and permissions

| Command | Permission | What it does |
| --- | --- | --- |
| `/vadmin menubridge` | `vystorm_core.admin` | Core: in game a list of plugins with one switch each (console: status) |
| `/vadmin menubridge on\|off <plugin>` | `vystorm_core.admin` | Core: switch one plugin's chest menus to shader menus or back |
| `/vadmin menubridge status\|reload\|forget` | `vystorm_core.admin` | Core: other plugins, installed add-ons, storage menus |
| `/<plugin>screens status\|reload\|forget` | `vystormbridge.admin` | the same for one chest add-on |
| `/essmenu`, `/wgmenu`, ... | none of their own | the buttons use the other plugin's permissions |
| `/essmenu reload`, ... | `vystormbridge.admin` | the command add-on reads its `config.yml` again |

## Settings

Other plugins (Vystorm Core's `config.yml`, section `menu-bridge`): `plugins.<Plugin>: true` (off unless listed),
`exclude-titles`, `always-chest`,
`chest-for-input-windows`, `input-window-titles`, `format-text`, `tooltip-details`, `learn-storage-menus`,
`log-decisions`.

Chest add-on (`plugins/VystormMenus-<Plugin>/config.yml`): `enabled`, `exclude-titles`, `chest-for-input-windows`,
`input-window-titles`, `format-text`, `tooltip-details`, `learn-storage-menus`, `log-decisions`.

Command add-on: `enabled`, `own-windows` (only plugins with own windows), `namespaced-commands`, `log-commands`.

Vystorm Core's `screens.inventories-exclude` and `screens.off` also apply.

### Coming from 1.0.0

VystormScreensBridge 1.0.0 had everything in one jar and one `config.yml`. Vystorm Core 0.90.0 copies the general part
once (`other-plugins.exclude-titles`, `always-chest`, the shared keys and `learned.yml`) into its `menu-bridge`
section. 1.0.0's "other plugins on" is not taken over: no plugin is switched on, and the console says how to do it. Once,
on its first start, each add-on copies its own part: `plugins.<Plugin>.enabled` and `exclude-titles` (chest add-ons, together with
`chest-for-input-windows`, `input-window-titles`, `format-text`, `tooltip-details`, `learn-storage-menus`,
`log-decisions` and the plugin's entries in `learned.yml`), or `command-menus.<Plugin>.enabled`, `own-windows`,
`namespaced-commands` and `log-commands` (command add-ons). The old files are only read; remove the VystormScreensBridge
jar afterwards (Core warns while it is still installed).

## Languages

English, German, Spanish, French, Italian, Brazilian Portuguese, Russian, Simplified Chinese, Dutch, Polish, Indonesian, Japanese, Korean, Turkish, Vietnamese and Greek.

## Build

`./gradlew build -PvystormCoreJar=<Vystorm Core 0.90.0 jar>` (Java 25 toolchain, Java 21 bytecode). Modules:
`addons/<key>` (a main class, its registration and menu definition, config.yml, plugin.yml and for command menus the
menu texts) and `tests` (the menu definitions and texts against Core's menu classes). No shared code is shaded:
the framework is in Vystorm Core. The plugin APIs (EssentialsX, WorldGuard, WorldEdit, LuckPerms, Citizens) are
compile-time only; nothing of them is shipped.

## Licence

GPL-3.0, see `LICENSE`.
