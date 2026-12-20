# My Interesting World

A fantasy expansion mod for **Minecraft Java Edition 1.20.1**, built for **Minecraft Forge 47.2.x** and **Java 17**.

## Required mods
- Minecraft Forge 1.20.1 (47.2.x)
- TerraBlender for Forge 1.20.1 (required for adding the custom biomes to Overworld generation)

## Gameplay
- Five elemental spell focuses: Ember, Frost, Storm, Verdant and Umbral.
- Server-authoritative mana pool (100 maximum), passive regeneration and per-focus cooldowns.
- Three Overworld biomes: Enchanted Grove, Crystal Highlands and Shadowed Marsh, injected through TerraBlender.
- Dedicated tree generation for each custom biome.
- Glowing Crystal Ore, Arcane Crystal Block, ore drops and crafting recipes.
- Elemental spell particle effects and gameplay effects.

## Build
Use Java 17 and Gradle 8.8:
```bash
gradle --no-daemon build
```
The mod JAR is generated in `build/libs/`.

GitHub Actions builds the project on pushes, pull requests and manual workflow dispatches. Download the JAR from the workflow run's Artifacts section.

## Install
Place the mod JAR and the required TerraBlender Forge JAR in the Minecraft `mods` folder. Launch Minecraft Java 1.20.1 with Forge.
