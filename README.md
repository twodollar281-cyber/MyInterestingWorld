# My Interesting World

A fantasy expansion mod for **Minecraft Java Edition 1.20.1**, built for **Minecraft Forge 47.2.0** and **Java 17**.

## Gameplay systems
- Five elemental spell focuses: Ember, Frost, Storm, Verdant and Umbral.
- Server-side mana pool (100 maximum), passive regeneration and per-focus cooldowns.
- Three custom biome definitions: Enchanted Grove, Crystal Highlands and Shadowed Marsh.
- Glowing Crystal Ore and Arcane Crystal Block, with crystal ore world-generation data for Crystal Highlands.

## Build
Use Java 17 and Gradle 8.8:
```bash
gradle --no-daemon build
```
The mod JAR is generated in `build/libs/`.

GitHub Actions builds the project on pushes, pull requests and manual workflow dispatches. Download the JAR from the workflow run's Artifacts section.

## Compatibility
Minecraft Java 1.20.1 + Forge 47.2.x. This is not a Fabric mod.
