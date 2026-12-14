# Vystorm Screens Bridge

Free plugin that shows the chest menus of other plugins as Vystorm screen menus, and gives plugins that only have
commands a menu of their own.

- Servers: Paper, Purpur and Spigot 1.20.6 to 26.4, Java 21 or newer.
- Needs [Vystorm Core](https://github.com/Vystorm/VystormCore) 0.87.0 or newer.
- Players see screen menus with Vystorm Core's resource pack (Minecraft 26.2 or newer). Everyone else keeps the
  normal chest menus. The command menus work for everyone: without the pack they open as chests.
- Website and wiki: https://vystorm.net · Help: https://discord.gg/U9DK6Huv7z

## Install

1. Put Vystorm Core 0.87.0 (or newer) and `VystormScreensBridge-1.0.0.jar` into `plugins/`.
2. Restart the server.

That is all. Everything is on by default. To switch something off, use `/vadmin features VystormScreensBridge`, the
config editor `/vadmin config VystormScreensBridge`, or `plugins/VystormScreensBridge/config.yml`.

## Chest menus as screens

These plugins' chest menus become screen menus:

| Plugin | What becomes a screen |
| --- | --- |
| DeluxeMenus | every menu made with DeluxeMenus |
| Quests | the quest menus |
| CrazyAuctions | the auction house menus |
| BentoBox | the island menus |
| CrazyCrates | the crate menus |
| all other plugins | their chest menus (switch `other-plugins.enabled`) |

The other plugin keeps its real chest open on the server and gets every click as before, so its menus work as they did
without this plugin.

Safety:

- The screen menu never moves items. When a menu lets players put items in or take them out (a vault, a backpack),
  the first such click opens the normal chest instead, and that menu stays a chest from then on (kept in
  `learned.yml`, reset with `/screensbridge forget`).
- Vaults, backpacks and trading editors (PlayerVaults, Shopkeepers and others) are on the `always-chest` list.
- Windows where players put in items from their own inventory open as the normal chest with the inventory, because a
  screen has none: trash bins (EssentialsX `/disposal`, CMI `/cmi dispose`), kit editors (`/cmi kiteditor`),
  inventory editors (`/cmi inv`), backpacks, "sell item" windows. The bridge knows them by title
  (`input-window-titles`) and by what they hold: an empty window or one with plain items (no name, no lore) and free
  slots in the middle. A menu of buttons stays a screen. Ender chests and `/invsee` are never screens.
- Shift-click: sneak while you click. Screen menus have no dragging, number keys or double clicks.

## Menus for command plugins

Each menu is in the main menu (`/vmenu`) and has its own command. Add `admin` to open the admin page, for example
`/essmenu admin`. A menu only shows while its plugin is installed.

| Plugin | Command | What the menu has |
| --- | --- | --- |
| EssentialsX | `/essmenu` | homes, warps, kits, teleport requests; admin tools |
| WorldGuard | `/wgmenu` | regions, members, flags |
| WorldEdit | `/wemenu` | selection, clipboard, block edits |
| CoreProtect | `/comenu` | inspector, lookup, rollback |
| Multiverse-Core | `/mvmenu` | worlds: visit, create, delete, regenerate |
| LuckPerms | `/lpmenu` | groups and permissions |
| Chunky | `/chunkymenu` | world pre-generation |
| GriefPrevention | `/gpmenu` | claims and trust; admin claims |
| mcMMO | `/mcmmomenu` | stats, skills, top list, party; admin levels and XP events |
| Lib's Disguises | `/disguisemenu` | disguise as a mob or player, undisguise; admin page |
| PlotSquared | `/plotmenu` | get, claim and visit plots, members, flags, jukebox |
| Citizens | `/npcmenu` | create, select and edit NPCs, NPC settings window |
| Heroes | `/heroesmenu` | character, attributes, skills, party; admin page |
| CMI | `/cmimenu` | kits, warps, homes, teleports; admin tools |
| Iris | `/irismenu` | create worlds, pre-generate, studio (admins) |
| Towny | `/townymenu` | town, plots, bank, invites, nation; admin page |

How the buttons work:

- Every button sends that plugin's own command as the player. The plugin's own permissions apply, and buttons a player
  may not use are not shown.
- Commands are sent with the plugin's prefix (`essentials:home`), so another plugin with the same command name cannot
  catch them. Switch: `command-menus.namespaced-commands`.
- Dangerous buttons (delete, roll back, regenerate, unclaim, abandon) ask first.
- Where a plugin already has its own window (CMI kits, warps and homes, the PlotSquared jukebox, the Citizens NPC
  window, the Heroes windows, Towny's plot permissions), the menu has a button "Open <plugin>'s own window". That
  window then shows as a screen menu too.

## Commands and permissions

| Command | Permission | What it does |
| --- | --- | --- |
| `/screensbridge status` (alias `/vbridge`) | `vystormbridge.admin` (op) | which plugins are bridged, counts, command menus |
| `/screensbridge reload` | `vystormbridge.admin` | reads `config.yml` again |
| `/screensbridge forget` | `vystormbridge.admin` | storage menus kept as chests become screens again |
| `/essmenu`, `/wgmenu`, ... (table above) | none of their own | the buttons use the other plugin's permissions |

## Settings (config.yml)

| Key | Default | Meaning |
| --- | --- | --- |
| `plugins.<Plugin>.enabled` | `true` | chest menus of DeluxeMenus, Quests, CrazyAuctions, BentoBox, CrazyCrates as screens |
| `plugins.<Plugin>.exclude-titles` | `[]` | menus whose title contains one of these words stay chests |
| `other-plugins.enabled` | `true` | chest menus of all other plugins as screens |
| `other-plugins.exclude-titles` | `[]` | as above, for the other plugins |
| `always-chest` | vault and backpack plugins | plugins whose menus always stay chests |
| `chest-for-input-windows` | `true` | windows where players put in items open as the normal chest (see Safety) |
| `input-window-titles` | disposal, trash, ender chest, kit editor, ... | title parts of such windows, in every plugin |
| `learn-storage-menus` | `true` | remember menus that let items through and keep them as chests |
| `log-decisions` | `false` | one console line per opened menu (screen or chest, and why) |
| `command-menus.<Plugin>.enabled` | `true` | one switch per command menu |
| `command-menus.own-windows` | `true` | buttons that open a plugin's own window |
| `command-menus.namespaced-commands` | `true` | send `plugin:command` instead of `command` |
| `command-menus.log-commands` | `false` | one console line per command a menu sends |

Vystorm Core's `screens.inventories-exclude` and `screens.off` also apply.

## Languages

English, German, French, Italian, Brazilian Portuguese, Russian and Simplified Chinese (`lang/`).

## Screenshots

Coming on the Spigot page and on vystorm.net.

## Build

`./gradlew build -PvystormCoreJar=<Vystorm Core 0.87.0 jar>` (Java 25 toolchain, Java 21 bytecode). The plugin APIs
(EssentialsX, WorldGuard, WorldEdit, LuckPerms, Citizens) are compile-time only and come from their official Maven
repositories; nothing of them is shipped in the jar.

## Licence

GPL-3.0, see `LICENSE`.
