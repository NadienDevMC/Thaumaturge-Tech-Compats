# Thaumaturge Tech Compats
[![](https://jitpack.io/v/NadienDevMC/Thaumaturge-Tech-Compats.svg)](https://jitpack.io/#NadienDevMC/Thaumaturge-Tech-Compats)
[![Botania Revived](http://cf.way2muchnoise.eu/full_1801758.svg)](https://www.curseforge.com/minecraft/mc-mods/thaumaturge-tech-compats)
[![](http://cf.way2muchnoise.eu/versions/1801758.svg)](https://www.curseforge.com/minecraft/mc-mods/bthaumaturge-tech-compats)

Avaritia content for **Thaumaturge**, ported from the Thaumcraft compat of the original Avaritia, with optional **Re:Avaritia** integration.

## Features

* **Terminus**, a new aspect (Desiderium + Alienis).
* **Akashic Records**, an item that adds 999 points of every aspect to your aspect pool.
* **Extremely Primordial Pearl**, infused from Primordial Pearls; it is not consumed when crafting.
* **Infinity wand rod** and **Crystal Matrix wand cap**: the rod refills every primal aspect, the cap makes casting free. The wand is crafted in the Extreme Crafting Table.
* Thaumonomicon pages for all of them, in the Eldritch category.
* Terminus and other aspects for the Avaritia items.

## Requirements

* NeoForge for Minecraft 26.1.2
* Thaumaturge

Re:Avaritia is optional: without it, its tiers and content are hidden.

AppleSkin is optional: edible items show their drumsticks and saturation as icons; without it, as text.

## Branches

* `Neo/1.21.1` — Minecraft 1.21.1

## For developers

Releases are published to [Maven Central](https://central.sonatype.com/search?q=thaumaturgetechcompats). In your `build.gradle`:

```groovy
repositories {
    mavenCentral()
}

dependencies {
    // <minecraft version>-<mod version>-NeoForge, for example 26.1.2-1.0.3-NeoForge
    implementation 'fun.nadiendev:thaumaturgetechcompats:<version>'
}
```

The version is the Minecraft version, the mod version and the loader joined by dashes, the same as the name of the jar on CurseForge. Search for `thaumaturgetechcompats` on Maven Central to see every version that is published. This applies to the NeoForge 26.1.2 branch.

## Credits

Thank you to **Spiteful_Fox** for creating Avaritia and its Thaumcraft integration, the starting point of this mod. See [CREDITS.md](CREDITS.md).

## License

The code is MIT. The textures taken from Avaritia are MIT too, and the recolored Thaumaturge textures remain under their authors' rights. See [CREDITS.md](CREDITS.md).
