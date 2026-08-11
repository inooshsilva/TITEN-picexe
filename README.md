# Titan Pickaxe — Minecraft 1.20.1 Forge

A Forge 1.20.1 mod that adds a Titan Pickaxe.

## Feature
When the Titan Pickaxe breaks a block, it also breaks a **10x10 horizontal square**
centered on the mined block.

The square is 10 blocks wide by 10 blocks long (100 blocks total, including the
original block). The code skips air/unbreakable blocks and checks normal harvest
compatibility.

## Build
1. Install Java 17.
2. Open this project in IntelliJ IDEA, Eclipse, or VS Code with Java support.
3. Run the Gradle `build` task.
4. The finished JAR will be in `build/libs/`.

## Give yourself the Titan Pickaxe
After the mod is installed in Minecraft:
`/give @p titanpickaxe:titan_pickaxe`

## Minecraft version
- Minecraft Java Edition 1.20.1
- Forge 47.2.0
