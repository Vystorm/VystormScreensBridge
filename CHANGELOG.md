# Changelog

## Add-ons 1.1.0 - 2026-12-27 (need Vystorm Core 0.90.0)

- New languages in all 21 add-ons: Dutch, Polish, Indonesian, Japanese, Korean, Turkish, Vietnamese and Greek, 16 languages in total. Players get the language of their Minecraft client automatically or pick one with `/language`.

## Add-ons 1.0.1 - 2026-12-26 (need Vystorm Core 0.90.0)

- All 21 add-ons now load on Folia (`folia-supported: true`), like Vystorm Core itself. They only register their menus
  with Core and read lists from their target plugin when a menu opens, so nothing else changes.
- LuckPerms menu: the buttons that set a permission now say "Set player permission" and "Set group permission"
  (German: "Spielerrecht setzen", "Gruppenrecht setzen") instead of "Player right" and "Group right".

## Add-ons 1.0.0 - 2026-12-24 (need Vystorm Core 0.90.0)

- More buttons in every command menu: about 80 documented everyday and admin commands that were missing (WorldEdit
  shapes and brushes, Multiverse import, clone and remove, Chunky patterns and world border, GriefPrevention drops and
  pets, mcMMO party and purge, PlotSquared alias, like and buy, Citizens NPC settings, CMI pay, kick, mute and ban,
  Towny spawn, home block, plot types, friends and allies, and more). Dangerous ones ask first.
- New menus in four chest add-ons: `/dmmenu` (open any DeluxeMenus menu for yourself or a player, the list comes from
  DeluxeMenus' own config), `/auctionmenu` (CrazyAuctions: market, sell or bid the item in hand, expired and listed items),
  `/islandmenu` (BentoBox with BSkyBlock: island, home, team, visitors, bans; admin info, teleport, delete) and
  `/cratesmenu` (CrazyCrates: crates and keys; admin give keys with a crate list, open, place, reload). The add-on's
  `enabled` switch covers both parts.
- Chest menus: the CrazyCrates "Menu" button is shown as Back.
- Checked against the official sources of the current releases: CrazyCrates 5.2 "My keys" sends `/keys`, "Open a crate"
  asks for the key type (required since 5.x), "Give keys" also shows for `crazycrates.givekey` and the crate window needs
  `crazycrates.gui`; CrazyAuctions 1.7.0 windows have no holder class, so all of its windows are taken; BentoBox admin
  info uses `bskyblock.mod.info`; Multiverse sends `/mv coordinates` (the short form is a legacy alias that can be off);
  GriefPrevention "Delete all admin claims" shows only with `griefprevention.adminclaims`.
- The main code is part of Vystorm Core 0.90.0. Core can show the chest menus of plugins without an add-on, off for
  every plugin until an admin switches it on per plugin (`/vadmin menubridge` in game: one switch per installed plugin;
  `menu-bridge.plugins` in Core's config.yml). Plugins with an add-on always use the add-on. The VystormScreensBridge plugin is no longer needed;
  Core takes over its settings and learned menus once. The add-ons are small jars that depend only on Vystorm Core.
- One plugin per job: the menus for
  DeluxeMenus, Quests, CrazyAuctions, BentoBox and CrazyCrates and the command menus for EssentialsX, WorldGuard,
  WorldEdit, CoreProtect, Multiverse, LuckPerms, Chunky, GriefPrevention, mcMMO, Lib's Disguises, PlotSquared,
  Citizens, Heroes, CMI, Iris and Towny are now separate jars (VystormMenus-<Plugin>). Install only the ones you use;
  each works with Vystorm Core alone and switches itself off with one console line when its plugin is missing.
- While an add-on is installed, Core's own menu bridge leaves that plugin's menus to it.
- Updating from 1.0.0: each add-on copies its settings (and learned storage menus) from VystormScreensBridge's
  config.yml on its first start.
- Admin commands: `/vadmin menubridge status|reload|forget` (Core), `/<plugin>screens status|reload|forget` for the chest
  add-ons, `/<menu> reload` for the menus.

- Colour codes that another plugin left unparsed in a menu title or item text (`&c`, `&#ff8800`, `{#ff8800}`,
  `<gradient:...>`) show as colours on the screen. Only colours and text styles are read, never clicks or links.
  Switch: `format-text`.
- Tiles show the enchantments, stored book enchantments and potion effects that the chest tooltip shows (auction and
  shop menus), unless the item hides them with its own flags. Switch: `tooltip-details`.
- Spigot servers: screen titles show the menu's real title with its colours instead of "Chest".
- The bridge is taken out of Vystorm Core when the plugin is disabled or reloaded.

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
