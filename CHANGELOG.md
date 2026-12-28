# ⚡ Thaumaturge Tech Compats — Changelog

## 🚀 [1.0.13-1.21.1] 28/12/2026 01:53

### Additions
- Lost and Found Snack and Lost and Found Meal have their own textures.
- New optional built-in resource pack **Thaumaturge Tech Compats 16x textures** with the 16x version of those textures. Turn it on in the resource packs screen.

## 🚀 [1.0.12-1.21.1] 27/12/2026 23:24

### Additions
- New recipe **Lost and Found**: three edible items and an edible chest make a Lost and Found Snack, like suspicious stew but made of lost-and-found items. Adding a bowl makes a Lost and Found Meal, a proper meal with more food and longer effects that gives the bowl back.
- New edible chest (chest + sugar), the container of the recipe. Both recipes follow the `edible_items` toggle.

### Fixes
- Fixed a `ClassCastException` when joining a world with Gadomancy Awakened: its disguise recipe uses the `thaumaturge:infusion` recipe type without being an infusion recipe, and the infusion tooltips and the JEI infusion pages cast every recipe of that type. Recipes that are not infusion recipes are now skipped, which also stops JEI from freezing when the first inventory is opened.

### Changes
- The Thaumonomicon now follows the original order Brass → Thaumium → Void Metal in the pages of the Aura Converter, Mekanism tools, FTB Unearthed magical unearthers, Void Miners, Flux Network and Flux Gear, and the Farmer's Delight knives. Brass is researched first, then Thaumium, then Void Metal, and each tier hangs from the previous one.

## 🚀 [1.0.11-1.21.1] 15/12/2026 17:24

### Additions
- New option `edible_everything` in `thaumaturgetechcompats-compats.toml`. Edible copies of every item of Minecraft and of the compatible mods are now off by default.
- New config `thaumaturgetechcompats-edible.toml` with the `extra_items` list: with `edible_everything` off, only the items of that list (for example `minecraft:stick`) get an edible copy, crafted with sugar. Ids that do not exist, that are already edible or that are air are skipped with a warning in the log.

### Changes
- The loading is faster and the recipe viewers (JEI, EMI) no longer get thousands of extra items and pages: without `edible_everything`, no copy of every item is registered.
- The name and the tooltip of the edible copies are cheaper: the name is built once per item and the number format is no longer created on every tooltip.
- The log shows how many edible copies were registered and how long it took.

### Warning
- Whoever had the edible copies of every item (the old default) loses them when updating, and the copies already in worlds disappear. Turn `edible_everything` on and restart the game to get them back, or list only the ones you want in `extra_items`. The edible tools, weapons, ingots, gems, doors and goggles are not affected.

### Lineas de codigo cambiadas
+126 −18

## 🚀 [1.0.10-1.21.1] 13/12/2026 19:18

### Additions
- Edible copies now give drumsticks, saturation and effects according to their material. The tooltip shows each effect and its seconds.
- Optional AppleSkin support: drumsticks and saturation are shown as icons. Without it, they are shown as text.

### Fixes
- The Avaritia and Pearls & Crucifix tabs no longer appear in the Thaumonomicon when Re:Avaritia is not installed.

### Changes
- Edible tools, weapons, ingots, gems, doors and goggles also get the food values and effects of their material, on top of the effect of their class.

### Lineas de codigo cambiadas
+246 −32

## 🚀 [1.0.9-1.21.1] 04/12/2026 18:18

### Additions
- Edible Items now covers every item and block of Minecraft and of the compatible mods: craft the item with sugar.
- Own halo effect for the Akashic Record, the Extremely Primordial Pearl and the non-Re:Avaritia planetary pearls.

### Fixes
- Fixed worlds failing to load when Void Miners Remastered is not installed.

### Changes
- Re:Avaritia is now optional: only Thaumaturge is required. Without it, its tiers and content are hidden and cannot be crafted or researched.
- The creative tab icon is now the Rifting Ingot.

### Lineas de codigo cambiadas
+1715 −182

## 🚀 [1.0.8-1.21.1] 02/12/2026 16:13

### Additions
- The magical Void Miners tiers (thaumium, alchemical brass, void metal) now have on/off switches in `voidminers-features.json5` (`void_miner.<tier>` and `solar_panel.<tier>`). A disabled tier is hidden from the creative tab and stops working.

### Fixes
-

### Changes
- Adapted the Void Miners compat to Void Miners 4.0.0, which is now required.

### Lineas de codigo cambiadas
+204 −16


## 🚀 [1.0.7-1.21.1] 27/11/2026 22:46

### Additions
-

### Fixes
-

### Changes
- Version aligned with 26.1.2, no gameplay changes.

### Lineas de codigo cambiadas
+1 −1

## 🚀 [1.0.6-1.21.1] 27/11/2026 17:32

### Additions
-

### Fixes
-

### Changes
- The config options tainted_knives, tainted_flux_knife and tainted_food_farmersdelight now explain what each one turns off. Setting tainted_knives or tainted_flux_knife to false removes those knives completely.

### Lineas de codigo cambiadas
+5 −5

## 🚀 [1.0.5-1.21.1] 26/11/2026 23:40

### Additions
- New metals: Salis, Fibric, Crimson and Rifting, each with ingot, nugget, block and native cluster. Rifting ingots are made by dropping a Void Metal ingot in a crucible next to a jar with a captured rift.
- Wand caps and rods (normal and inert) for the four new metals.
- Hephaestus Tools support: tool parts and molten fluids for the new metals and for Thaumium, Brass and Void Metal, each part shows its material, with new modifiers (repair, vision, teleport up to level 12, unbreakable and more).
- In-game guide with Oracle Index: a chapter for every block, machine and item of the mod, with their recipes, plus a chapter about Thaumaturge itself.
- The Thaumonomicon now splits the research into the same categories as the creative tabs, with tabs in the left column showing the real items.
- The crucible holds 1024 essentia per aspect by default, configurable up to 62500.
- A Flux Jar next to a crucible catches the flux it releases; with no jar around, the flux vanishes and gives nearby players 4 seconds of temporary warp. Flux can be taken out of the Flux Jar with a bucket and put back in.
- New configs, on by default: rifts don't break blocks when they appear, and don't break blocks when they die from the Causality Collapser.

### Fixes
- The Essentia Smelter can now dissolve modded items with very high aspect values (this mod, Avaritia, Void Miners and other compat mods).
- Essentia tubes connect to the jars of this mod, and the jars no longer crash the game.
- Fixed missing translations that showed raw keys.
- Fixed broken « » characters in some texts.

### Changes
- Thaumaturge updated to 1.1.1.
- Everything from Avaritia is now in a single creative tab and Thaumonomicon category.

### Lineas de codigo cambiadas
+239599 −768

## 🚀 [1.0.4-1.21.1] 25/11/2026 14:50

### Additions
- The mod can now be used as a dependency by other mods through JitPack.

### Fixes
-

### Changes
- The README has a new section for developers that explains how to depend on the mod.

### Lineas de codigo cambiadas
+1 −1

## 🚀 [1.0.3-1.21.1] 24/11/2026 20:15

### Additions
- Hephaestus Forge smeltery support: Crystal Matrix, Neutronium and Infinity can be melted and cast (ingots, nuggets, plates and blocks), with their own molten fluids and buckets.
- Edible Goggles of Revealing: a version of the Goggles of Revealing you can eat, made with sugar.
- Tooltip with an enlarged picture of the item on every item, vanilla and modded. It can be turned off or resized in the client config.
- New Solar Flux Reborn panels: Alchemical Cobalt (needs Hephaestus Forge), Brass Andesite (needs Create), Thaumium Zinc (needs Create or AllTheOres) and Void Uranium (needs AllTheOres or Mekanism, and irradiates whoever carries it when Mekanism is installed).
- A Flux Jar next to a crucible now absorbs the flux the crucible leaks or overflows, instead of polluting the aura.

### Fixes
-

### Changes
- The Alchemical, Thaumium and Void Metal solar panels have new stats. If you already played with the mod, delete their entries in config/solarflux/panels.cfg to get the new values.
- The Alchemical Brass Solar Panel is now the Brass Solar Panel; panels already in a world are converted automatically.
- The Star Crucifix can now bind any creature, not only hostile ones.

### Lineas de codigo cambiadas
+5239 −58

## 🚀 [1.0.2-1.21.1] 22/11/2026 16:50

### Additions
-

### Fixes
- The game no longer crashes on startup when Create is not installed.
- Fixed the "requires Ponder" error when Ponder is not installed.
- Fixed the "requires Fractal 1.8.2" error when another mod (for example Botania Revived) already ships Fractal 1.7.0.

### Changes
- Ponder is now optional: the Ponder scenes only load when Ponder is installed.
- The Fractal requirement is lowered to 1.7.0 or newer.
- The creative tab icon is now the Creative Planetary Endest Pearl.

### Lineas de codigo cambiadas
+47 −34

## 🚀 [1.0.1-1.21.1] 15/11/2026 14:47

### Additions
-

### Fixes
-

### Changes
- Fractal is now bundled inside the mod, so it no longer has to be installed separately.

### Lineas de codigo cambiadas
-

## 🚀 [1.0.0-1.21.1] 13/11/2026 00:36

### Additions
- Initial release.

### Fixes
-

### Changes
-

### Lineas de codigo cambiadas
-
