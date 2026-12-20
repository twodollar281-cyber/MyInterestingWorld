# My Interesting World

A fantasy expansion for Minecraft Java Edition 1.20.1 using Minecraft Forge 47.2.0.

## Current features
- Three custom Overworld biomes: Enchanted Grove, Crystal Highlands and Shadowed Marsh.
- Five elemental spell focuses with mana costs, cooldowns, effects and particles.
- Glowing Crystal Ore and Arcane Crystal Blocks.
- New crafting materials: Moon Blossom, Shadow Moss and Crystal Shard.
- Complete four-piece Arcane armor set, repairable with Amethyst Shards.
- Arcane Wisp hostile creature with its own model, texture, spawn egg and natural spawning in all three custom biomes.
- Custom pixel-art item, block, biome foliage, armor and creature textures.

## Requirements
- Minecraft Java Edition 1.20.1
- Minecraft Forge 1.20.1 (47.2.0)
- TerraBlender Forge 1.20.1 (3.0.1.11)

Install the mod JAR and TerraBlender JAR in the launcher's `mods` folder. This project builds a Java mod JAR, not an APK.

## Build
The GitHub Actions workflow builds the mod with Java 17 and Gradle. Download the JAR from a successful Actions run's artifact section.

## Notes
The biome tree-generation definitions currently use vanilla log and leaf blocks; custom biome foliage textures are included as art assets but are not yet wired into those tree features.
