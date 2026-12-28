# Thaumaturge Tech Compats
[![](https://jitpack.io/v/NadienDevMC/Thaumaturge-Tech-Compats.svg)](https://jitpack.io/#NadienDevMC/Thaumaturge-Tech-Compats)
[![Botania Revived](http://cf.way2muchnoise.eu/full_1801758.svg)](https://www.curseforge.com/minecraft/mc-mods/thaumaturge-tech-compats)
[![](http://cf.way2muchnoise.eu/versions/1801758.svg)](https://www.curseforge.com/minecraft/mc-mods/bthaumaturge-tech-compats)

**Thaumaturge** is the magic. Everything else is the machine. This mod ties them together: it brings Avaritia progression into the Thaumonomicon, powers the machines of other mods with nodes, jars and flux rifts, and adds three metal tiers that every compat follows:

**Thaumium  <  Alchemical Brass  <  Void Metal**

Every tier needs the one before it. Everything is configurable, every feature has its own toggle, and every compat is optional: install only the mods you like.

### Avaritia, inside Thaumaturge
* **Terminus**, **Sol**, **Nuclear** and **Cosmic**, four new aspects that items inherit through their recipes.
* **Akashic Records**, **Extremely Primordial Pearl**, the **Infinity wand rod** and the **Crystal Matrix wand cap**.
* **Runic Matrices** of Crystal Matrix, Neutronium and Infinity, with their stones and altar pillars. Each one has its own instability: solar, nuclear or cosmic.
* **Salis Mundus variants** made of Blaze Cube, Crystal Matrix, Neutronium and Infinity.
* **Neutron Collectors and Compressors** in three higher tiers.
* Matrix flux jars, node stabilizers, transducers, alchemical furnaces, brain chargers, golems, wand tiers, foci and scribing tools.

### Dimensional Flux network
A power network of its own, fed by flux rifts and moved by linked beams.
* **Rift Extractor**, **Transmission Links**, **Storage Core** (a multiblock) with **Capacity Cells**, **Environmental Charger**.
* **Portable Void Siphon**, **Discharge Cannon**, **Shield Generator**, **Arcane Terraformer** and **Flight Thruster**.

### Planetary Endest Pearl and Star Crucifix
* **Planetary Endest Pearl:** a thrown pearl that summons planets that orbit and hurt whatever it hits. 13 tiers, from Copper to Infinity, plus a Creative tier.
* **Star Crucifix:** binds a creature with chains, lifts it and sinks it into the ground. Same tiers. Netherite, Void Metal, Infinity and Creative do not break and can take down bosses.

### Compatibility (all optional)
* **Create:** the Thaummotor and Thaumaturge casings.
* **Mekanism:** clusters and powered tools.
* **Oritech:** resource nodes, addons and the Unholy Intelligence.
* **Industrial Foregoing:** magical laser drill and bases with a purple GUI, the infinity drill and addons.
* **FTB Unearthed:** brushes and a magical Unearther.
* **Botania:** spreaders and wand parts.
* **Void Miners:** magical miners in three tiers, with upgrades and frames.
* **Solar Flux:** alchemical solar panels.
* **Farmers Delight:** tainted food and knives.
* **EnderIO:** grinding balls, conduits, capacitors, capacitor banks and wand parts.
* **Sophisticated Backpacks and Storage:** stack upgrades, an Arcane Workbench upgrade, new backpack and storage tiers and a wide inventory screen.
* **ProjectE:** EMC for Thaumaturge recipes.
* **JEI and Jade:** catalysts, information pages and block information.
* **AppleSkin (optional):** edible items show their drumsticks and saturation as icons; without it, as text.

### Requirements
* NeoForge for Minecraft 1.21.1
* Thaumaturge

Re:Avaritia is optional: without it, its tiers and content are hidden.


### For developers
Other mods can depend on this one through [JitPack](https://jitpack.io/#NadienDevMC/Thaumaturge-Tech-Compats). In your `build.gradle`:

```groovy
repositories {
    maven { url 'https://jitpack.io' }
}

dependencies {
    // Use a release tag, or a commit hash from the JitPack page
    implementation 'com.github.NadienDevMC:Thaumaturge-Tech-Compats:<tag-or-commit>'
}
```

The versions available, and the build log of each one, are listed on the JitPack page. This applies to the NeoForge 1.21.1 branch.

Releases are also published to [Maven Central](https://central.sonatype.com/search?q=thaumaturgetechcompats):

```groovy
repositories {
    mavenCentral()
}

dependencies {
    // <minecraft version>-<mod version>-NeoForge, for example 1.21.1-1.0.4-NeoForge
    implementation 'fun.nadiendev:thaumaturgetechcompats:<version>'
}
```

### Credits
Thanks to [**Spiteful_Fox**](https://www.curseforge.com/members/spiteful_fox/projects) for [Avaritia](https://www.curseforge.com/minecraft/mc-mods/avaritia) and its Thaumcraft integration, the starting point of this mod.

Thanks to [**Project8gbDeRam**](https://www.curseforge.com/members/project8gbderam/projects) for [Thaumaturge](https://www.curseforge.com/minecraft/mc-mods/thaumaturge), the mod this one is built on.

And thanks to the authors of every mod this one is compatible with:
* [**DaFuqs**](https://github.com/DaFuqs) for [Fractal](https://github.com/DaFuqs/Fractal).
* [**cnlimiter**](https://www.curseforge.com/members/cnlimiter/projects) for [Re:Avaritia](https://www.curseforge.com/minecraft/mc-mods/re-avaritia).
* [**simibubi**](https://www.curseforge.com/members/simibubi/projects) for [Create](https://www.curseforge.com/minecraft/mc-mods/create).
* [**bradyaidanc**](https://www.curseforge.com/members/bradyaidanc/projects) for [Mekanism](https://www.curseforge.com/minecraft/mc-mods/mekanism).
* [**Buuz135**](https://www.curseforge.com/members/buuz135/projects) for [Industrial Foregoing](https://www.curseforge.com/minecraft/mc-mods/industrial-foregoing).
* [**vectorwing**](https://www.curseforge.com/members/vectorwing/projects) for [Farmer's Delight](https://www.curseforge.com/minecraft/mc-mods/farmers-delight).
* [**crazypants_mc_the_second**](https://www.curseforge.com/members/crazypants_mc_the_second/projects) and the Ender IO team for [Ender IO](https://www.curseforge.com/minecraft/mc-mods/ender-io).
* [**P3pp3rF1y**](https://www.curseforge.com/members/p3pp3rf1y/projects) for [Sophisticated Backpacks](https://www.curseforge.com/minecraft/mc-mods/sophisticated-backpacks) and [Sophisticated Storage](https://www.curseforge.com/minecraft/mc-mods/sophisticated-storage).
* [**SinKillerJ**](https://www.curseforge.com/members/sinkillerj/projects) for [ProjectE](https://www.curseforge.com/minecraft/mc-mods/projecte).
* [**Snownee**](https://www.curseforge.com/members/snownee/projects) for [Jade](https://www.curseforge.com/minecraft/mc-mods/jade).
* [**mezz**](https://www.curseforge.com/members/mezz/projects) for [JEI](https://www.curseforge.com/minecraft/mc-mods/jei).
* [**rearth**](https://www.curseforge.com/members/rearth/projects) for [Oritech](https://www.curseforge.com/minecraft/mc-mods/oritech).
* [**FTBTeam**](https://www.curseforge.com/members/ftbteam/projects) for [FTB Unearthed](https://www.curseforge.com/minecraft/mc-mods/ftb-unearthed).
* [**Zeith**](https://www.curseforge.com/members/zeith/projects) for [Solar Flux Reborn](https://www.curseforge.com/minecraft/mc-mods/solar-flux-reborn).
