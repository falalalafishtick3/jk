# Jenny-style Companion Mod — Minecraft-style (B) starter

Forge 1.12.2 single-player companion mod starter. This B version keeps Minecraft-style proportions and a vanilla-compatible humanoid model, with room for custom blocky textures, outfits, and animations.

## Requirements
- Minecraft Forge MDK 1.12.2 / Forge `14.23.5.2860`
- Java JDK 8
- Gradle 4.10.3 and ForgeGradle 3.0.197 (configured in this project)

## Open and build
1. Extract the ZIP and open the folder as a Gradle project in IntelliJ IDEA or Eclipse.
2. Set the project SDK and Gradle JVM to JDK 8.
3. Use Gradle 4.10.3 with JDK 8. ForgeGradle 3 downloads and configures the Forge userdev3 package automatically; do not run the old `setupDecompWorkspace` task.
4. Generate IDE files with `gradle idea` or `gradle eclipse`.
5. Launch `runClient` to test.
6. Run `gradle build` to create the mod JAR in `build/libs/`.

The project uses MCP `stable_39` mappings, where item naming uses `setTranslationKey()` (not the older `setUnlocalizedName()` name).

This is a source starter, not a precompiled or tested JAR. Forge 1.12.2 is legacy. This project uses ForgeGradle 3 because Forge 14.23.5.2860 publishes `userdev3`, not the older `userdev` package expected by ForgeGradle 2.3.

## Spawn and use the companion in Minecraft
1. Install Minecraft Forge 1.12.2 (14.23.5.2860) in your Minecraft launcher.
2. Build the project and copy `build/libs/JennyCompanion-1.0.0.jar` into your Minecraft `mods` folder.
3. Launch the Forge 1.12.2 profile and enter a world with cheats enabled (or with operator permissions).
4. Run this command in chat:
```mcfunction
/summon jennycompanion:companion ~ ~ ~
```
5. To get roses for gifting, run:
```mcfunction
/give @p jennycompanion:rose 5
```
6. Right-click the companion to greet her. Right-click while holding a rose to give it to her and increase affection.

If `/summon` says the entity is unknown, check that the JAR is in the `mods` folder and that the game is running Forge 1.12.2, not vanilla Minecraft or another version.

## Included in this starter
- Companion entity registration
- Basic wandering, swimming, and player-looking AI
- Affection saved in entity NBT
- Rose gift item
- Random greeting and gift dialogue
- Basic Minecraft humanoid renderer
- Resource placeholders and GitHub `.gitignore`

## Planned follow-up work
Additional bespoke animation states (sitting, sleeping and custom affection gestures), multiple outfit variants, multiple named companions, a dialogue GUI, and expanded relationship/gift mechanics are not fully implemented yet. The included custom model is a first visual pass and may need in-game UV/shape tuning.

## Content boundary
The project can support adult-themed aesthetics, affectionate dialogue, and non-explicit romance between adult fictional characters. It does not include explicit sexual acts or genital content.

## Push to GitHub
Create an empty repository on GitHub, then run:
```bash
git init
git add .
git commit -m "Initial Forge 1.12.2 companion mod"
git branch -M main
git remote add origin https://github.com/YOUR-USERNAME/YOUR-REPOSITORY.git
git push -u origin main
```
