# Changelog

## 1.0.0 - 2026-12-14

First release. Needs Vystorm Core 0.87.0 or newer.

- Chest menus of other plugins become Vystorm screen menus: DeluxeMenus (so every menu made with it), Quests,
  CrazyAuctions, BentoBox and CrazyCrates, and the chest menus of all other plugins. The other plugin keeps its real
  chest open on the server and gets every click as before, so its menus work as they did without this plugin.
- Players need Vystorm Core's resource pack (Minecraft 26.2 or newer). Everyone else keeps the normal chest.
- The screen menu never moves items. When a menu lets players put items in or take them out (a vault, a backpack), the
  first such click opens the normal chest, and that menu stays a chest from then on.
- Windows where players put in items from their own inventory always open as the normal chest with the inventory,
  because a screen has none: trash bins (EssentialsX `/disposal`, CMI `/cmi dispose`), kit editors
  (`/cmi kiteditor`), inventory editors (`/cmi inv`), backpacks and "sell item" windows. The bridge knows them by
  title (`input-window-titles`) and by what they hold: a window that is empty or holds plain items, with free slots
  in the middle, stays a chest. Menus made of buttons stay screens. Ender chests and `/invsee` were never screens.
  Switch: `chest-for-input-windows` (on).
- Menus for plugins that only have commands: EssentialsX (`/essmenu`), WorldGuard (`/wgmenu`), WorldEdit (`/wemenu`),
  CoreProtect (`/comenu`), Multiverse-Core (`/mvmenu`), LuckPerms (`/lpmenu`), Chunky (`/chunkymenu`),
  GriefPrevention (`/gpmenu`), mcMMO (`/mcmmomenu`), Lib's Disguises (`/disguisemenu`), PlotSquared (`/plotmenu`),
  Citizens (`/npcmenu`), Heroes (`/heroesmenu`), CMI (`/cmimenu`), Iris (`/irismenu`) and Towny (`/townymenu`). They
  are also in the main menu (`/vmenu`). A menu only shows while its plugin is installed.
- Every button sends that plugin's own command as the player, so the plugin's own permissions apply. Buttons a player
  may not use are not shown. Admin pages open with `admin` after the menu command, for example `/essmenu admin`.
- Dangerous buttons (delete, roll back, regenerate, unclaim, abandon) ask first.
- Where a plugin has its own window for the job (CMI kits, warps and homes, the PlotSquared jukebox, the Citizens NPC
  window, the Heroes windows, Towny's plot permissions), the menu has a button that opens it. That window then shows
  as a screen menu too.
- Switches in `config.yml`, all on: one per chest-menu plugin, one for all other plugins, one per command menu,
  `chest-for-input-windows` and `command-menus.own-windows`. Words in `exclude-titles` keep matching menus as chests.
- `/screensbridge status | reload | forget` (alias `/vbridge`, permission `vystormbridge.admin`).
- Languages: English, German, French, Italian, Brazilian Portuguese, Russian and Simplified Chinese.
