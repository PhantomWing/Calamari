@~/Documents/Projects/Minecraft/MinecraftDeveloperPortal/.claude/profiles/architectury.md

# Calamari - `version/26.4`

**This file describes the `version/26.4` line**: Minecraft 26.4, Fabric and NeoForge.
Built with Architectury Loom without remapping (`loom-no-remap`): Minecraft 26.x ships unobfuscated, so there are no mappings and `shadowJar` is the shipped jar.

It belongs to whichever folder has this branch checked out - the main `Calamari` folder or a worktree
under `Calamari/.worktrees/`. A session started in a worktree also loads the main folder's CLAUDE.md,
which describes another line; for this folder, this file is the one that applies. Confirm with
`git branch --show-current`. `MinecraftDeveloperPortal/data/mods.json` lists every line of the mod.

Squids and glow squids drop calamari, a vanilla-friendly seafood you can cook, trade and eat.
Mod ID `calamari`.

A uniform `mod_version` across the lines is not content parity: a fix released as the same patch
number reached some lines and not others. Check `/mc-parity` before assuming a fix is everywhere.

Publishing is configured per loader, in each loader's `build.gradle`, and this repo is the reference
implementation for the `publishMods` setup.

## This line

- NeoForge's manifest takes its NeoForge, Minecraft and Architectury ranges from `gradle.properties`, as `fabric.mod.json` does, so a version bump reaches both.
- Datagen does not exit when it finishes; the portal ends it itself once its output is written (`architectury.md`).
- The JUnit `test` task finds no tests in the NeoForge `test` source set and is told not to fail on that.
- Java 25, no mappings and no Parchment (Mojang names are the runtime names). `org.gradle.java.home` is pinned in `gradle.properties` to a JDK on this machine; if the daemon fails to start, check that path first.
- NeoForge 26.4.0.0-beta with Architectury API 23.0.1, which move as a pair (`neo_version_range` from 26.4.0.0-beta: a range from `26.4` leaves the beta out). Fabric API 0.169.2+26.4, Fabric Loader 0.20.1, Cloth Config 26.4.162. The dev runs pass Mojang's JVM arguments (`-XX:StackShadowPages=32`), which 26.4's manifest still has, from `build.gradle`.
- 26.4 changed nothing in Calamari but Fabric's resource condition, whose `test` takes a `HolderGetter.Provider` (`ConfigBooleanResourceCondition`). `LootTableMixin`'s target, `LootTable.getRandomItems(LootContext)`, is still there; it is `defaultRequire = 1`, so a rename stops the game rather than dropping the loot quietly.
- Datagen: `:neoforge:runData`. Output: `common/src/generated/resources`, never hand-edited.
- Game tests in `neoforge/src/test`, run with `:neoforge:runGameTest`.
- Published with `publishMods` from `fabric/build.gradle` and `neoforge/build.gradle`, with the `-PpublishDryRun` flag. Uploads are tagged with `minecraft_version` alone, which is the whole rung here.
- GitHub Actions: `release.yml`.
