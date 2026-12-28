# ⚡ Thaumaturge Tech Compats — Changelog

## 🚀 [1.0.13-26.1.2] 28/12/2026 01:53

### Additions
- Lost and Found Snack and Lost and Found Meal have their own textures.
- New optional built-in resource pack **Thaumaturge Tech Compats 16x textures** with the 16x version of those textures. Turn it on in the resource packs screen.

## 🚀 [1.0.12-26.1.2] 27/12/2026 23:24

### Additions
- New recipe **Lost and Found**: three edible items and an edible chest make a Lost and Found Snack, like suspicious stew but made of lost-and-found items. Adding a bowl makes a Lost and Found Meal, a proper meal with more food and longer effects that gives the bowl back.
- New edible chest (chest + sugar), the container of the recipe. Both recipes follow the `edible_items` toggle.

### Fixes
- Fixed a `ClassCastException` when joining a world with Gadomancy Awakened: its disguise recipe uses the `thaumaturge:infusion` recipe type without being an infusion recipe, and the infusion tooltips and the JEI infusion pages cast every recipe of that type. Recipes that are not infusion recipes are now skipped, which also stops JEI from freezing when the first inventory is opened.

### Changes
- The Thaumonomicon now follows the original order Brass → Thaumium → Void Metal in the pages of the Aura Converter, Mekanism tools, FTB Unearthed magical unearthers, Void Miners, Flux Network and Flux Gear, and the Farmer's Delight knives. Brass is researched first, then Thaumium, then Void Metal, and each tier hangs from the previous one.

## 🚀 [1.0.11-26.1.2] 15/12/2026 12:00

### Changes
- Edible copies of every item of Minecraft and of the compatible mods are now optional and off by default (`edible_everything` in `config/ThaumaturgeTechCompats/thaumaturgetechcompats-compats.toml`). This cuts the loading time and the creative tab pages in JEI and EMI. Anyone who had the copies of "everything" loses them when updating; turn `edible_everything` on and restart to get them back.
- The Edible Items catalog (tools, weapons, ingots, gems, doors and goggles) is not affected.

### Additions
- New config `config/ThaumaturgeTechCompats/thaumaturgetechcompats-edible.toml` with the `extra_items` list (ids like `minecraft:stick`): those items get an edible copy even with `edible_everything` off. Unknown ids, air and items that already have an edible version are ignored with a warning in the log.
- The log now says how many edible copies were registered and how long it took.
- All the configs now live in `config/ThaumaturgeTechCompats/` instead of loose in `config/`. The old `thaumaturgetechcompats-*.toml` files are moved there automatically the first time the game starts (a file that already exists in the new folder is never overwritten).

### Fixes
- Faster names and tooltips of edible items: the original item is no longer rebuilt on every name lookup.

## 🚀 [1.0.10-26.1.2] 13/12/2026 19:18

### Additions
- Edible copies now give drumsticks, saturation and effects according to their material. The tooltip shows each effect and its seconds.
- Optional AppleSkin support: drumsticks and saturation are shown as icons. Without it, they are shown as text.

### Fixes
- The Avaritia and Pearls & Crucifix tabs no longer appear in the Thaumonomicon when Re:Avaritia is not installed.

### Changes
- Edible tools, weapons, ingots, gems, doors and goggles also get the food values and effects of their material, on top of the effect of their class.

### Lineas de codigo cambiadas
+274 −14

## 🚀 [1.0.9-26.1.2] 04/12/2026 18:18

### Additions
- Edible Items now covers every item and block of Minecraft and of the compatible mods: craft the item with sugar.
- Own halo effect for the Akashic Record, the Extremely Primordial Pearl and the non-Re:Avaritia planetary pearls.

### Fixes
- Fixed worlds failing to load when Void Miners Remastered is not installed.

### Changes
- Re:Avaritia is now optional: only Thaumaturge is required. Without it, its tiers and content are hidden and cannot be crafted or researched.
- The creative tab icon is now the Rifting Ingot.
- The Mekanism compat now targets Modern Mekanism.

### Lineas de codigo cambiadas
+1888 −272

## 🚀 [1.0.8-26.1.2] 02/12/2026 21:54

### Additions
- The magical Void Miners tiers (thaumium, alchemical brass, void metal) now have on/off switches in `voidminers-features.json5` (`void_miner.<tier>` and `solar_panel.<tier>`). A disabled tier is hidden from the creative tab and stops working.

### Fixes
-

### Changes
- Adapted the Void Miners compat to Void Miners 4.0.0, which is now required.

### Lineas de codigo cambiadas
+204 −15

## 🚀 [1.0.7-26.1.2] 27/11/2026 22:46

### Additions
-

### Fixes
- Fixed a startup crash ("Block id not set") with Create: Adapted installed: the Thaumium, Alchemical Brass and Void Metal variants of the Create machines now register correctly. On dedicated servers this crash also broke the loading of many other mods.

### Changes
-

### Lineas de codigo cambiadas
+6 −7

## 🚀 [1.0.6-26.1.2] 27/11/2026 17:32

### Additions
- Support for the Farmer's Delight Neoforged port (jexxme), next to the Farmer's Delight 26 Neo.ver port.

### Fixes
- Fixed a startup crash with Farmer's Delight Neoforged 1.3.4 while registering the Thaumium, Alchemical Brass, Void Metal and Flux knives.

### Changes
- The config options tainted_knives, tainted_flux_knife and tainted_food_farmersdelight now explain what each one turns off. Setting tainted_knives or tainted_flux_knife to false removes those knives completely.

### Lineas de codigo cambiadas
+155 −12

## 🚀 [1.0.5-26.1.2] 26/11/2026 23:41

### Additions
- New metals: Salis, Fibric, Crimson and Rifting, each with ingot, nugget, block and native cluster. Rifting ingots are made by dropping a Void Metal ingot in a crucible next to a jar with a captured rift.
- Wand caps and rods (normal and inert) for the four new metals.
- Hephaestus Tools support: tool parts and molten fluids for the new metals and for Thaumium, Brass and Void Metal, each part shows its material, with new modifiers (repair, vision, teleport up to level 12, unbreakable and more).
- In-game guide with Oracle Index: a chapter for every block, machine and item of the mod, with their recipes, plus a chapter about Thaumaturge itself.
- The Thaumonomicon now splits the research into the same categories as the creative tabs, with tabs in the left column showing the real items.
- The crucible holds 1024 essentia per aspect by default, configurable up to 62500.
- A Flux Jar next to a crucible catches the flux it releases; with no jar around, the flux vanishes and gives nearby players 4 seconds of temporary warp. Flux can be taken out of the Flux Jar with a bucket and put back in.
- New configs, on by default: rifts don't break blocks when they appear, and don't break blocks when they die from the Causality Collapser.
- Mekanism support through Mekanism Version Locked.
- Ender IO support: conduits and capacitor banks, like in 1.21.1.
- Jade support.

### Fixes
-

### Changes
- Everything from Avaritia is now in a single creative tab and Thaumonomicon category.

### Lineas de codigo cambiadas
+398313 −1964

## 🚀 [1.0.4-26.1.2] 26/11/2026 23:41

### Additions
-

### Fixes
- The Essentia Smelter can now dissolve modded items with very high aspect values (this mod, Avaritia, Void Miners and other compat mods).
- Essentia tubes connect to the jars of this mod, and the jars no longer crash the game.
- Fixed missing translations that showed raw keys.
- The capacitor banks show their textures again instead of the magenta and black placeholder.
- The Thaummotor shows its rotation speed (RPM) again.
- Void Uranium irradiates whoever carries it, unless they wear a hazmat suit.

### Changes
-

### Lineas de codigo cambiadas
-

## 🚀 [1.0.3-26.1.2] 24/11/2026 21:10

### Additions
- Hephaestus Forge smeltery support: Crystal Matrix, Neutronium and Infinity can be melted and cast (ingots, nuggets, plates and blocks), with their own molten fluids and buckets. A new research entry explains it.
- Edible Goggles of Revealing: a version of the Goggles of Revealing you can eat, made with sugar.
- Tooltip with an enlarged picture of the item on every item, vanilla and modded. It can be turned off or resized in the client config.
- A Flux Jar next to a crucible now absorbs the flux the crucible leaks or overflows, instead of polluting the aura.

### Fixes
- Fixed the data pack loading error when creating or opening a world without Void Miners (or other optional compat mods). The pickaxe mining tag no longer breaks, which also fixes the Aether II pickaxe reinforcements crash.
- Fixed the Oritech resource node world generation failing to load (amber, cinnabar and quartz nodes).
- Fixed the missing Sol aspect that broke the Essences research entry.
- Fixed a startup crash ("Block id not set") when Re-Avaritia is installed. The Neutron Collectors and Compressors of higher tiers no longer break the registry.

### Changes
- The Star Crucifix can now bind any creature, not only hostile ones.

### Lineas de codigo cambiadas
+5379 −190

## 🚀 [1.0.2-26.1.2] 22/11/2026 16:50

### Additions
- Create integration is back, now through Create: Adapted. The original Create 1.21.1 jar is still needed as its asset source (see the Create: Adapted page).

### Fixes
- Fixed the "requires Ponder" error when Ponder is not installed.

### Changes
- Ponder is now optional. Create: Adapted already includes it, so it no longer has to be installed separately.
- The Ponder scenes only load when both Create and Ponder are installed.
- The creative tab icon is now the Creative Planetary Endest Pearl.

### Lineas de codigo cambiadas
+248 −103

## 🚀 [1.0.1-26.1.2] 15/11/2026 14:46

### Additions
-

### Fixes
-

### Changes
- Fractal is now bundled inside the mod, so it no longer has to be installed separately.
- Requires Oritech 2.0.0-exp12 or newer and ForceCraft 7.0.6 or newer.

### Lineas de codigo cambiadas
-

## 🚀 [1.0.0-26.1.2] 13/11/2026 14:44

### Additions
- Initial release.

### Fixes
-

### Changes
-

### Lineas de codigo cambiadas
-
