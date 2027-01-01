# Masa-PlacementFix

## What it does

When Tweakeroo's flexible placement moves a block's target using adjacent or offset mode, this mod moves the click position by the same amount. This brings the placement behavior in line with newer Tweakeroo versions and corrects the reported placement issue around liquids.

The fix has been confirmed in game with the versions listed below. It applies automatically and requires no configuration. Its scope is limited to Tweakeroo placement.

## Requirements

- Minecraft **1.12.2** with [Ornithe](https://ornithemc.net/) (Fabric Loader)
- [Ornithe Standard Libraries](https://modrinth.com/mod/osl)
- Tweakeroo **0.40.1** for Ornithe
- MaLiLib **0.60.2** for Ornithe

The LiteLoader version is on the [`liteloader`](../../tree/liteloader) branch and is no longer developed.

## Installation

1. Install Ornithe, Ornithe Standard Libraries, Tweakeroo, and MaLiLib for the versions above.
2. Place `masaplacement-ornithe-1.12.2-<version>.jar` in your Minecraft instance's `mods/` folder.
3. Start Minecraft and use Tweakeroo placement as usual.

## Building

Use JDK 25:

```bash
./gradlew build
```

The mod is written to `build/libs/masaplacement-ornithe-1.12.2-<version>.jar`.
