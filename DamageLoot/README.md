# DamageLoot

Forge mod for Minecraft 1.20.1. Taking damage can trigger a random loot drop, including custom OP gear and a chance to roll an item registered by Vic's Point Blank.

## Build
Requires Java 17. Run `gradle build` (or use the GitHub Actions workflow after pushing this project). The jar is in `build/libs/`.

## Install
Install Minecraft Forge 1.20.1 (47.4.x). Put `DamageLoot-1.0.0.jar` in `mods/`.
For Point Blank gun drops, install Vic's Point Blank and its required GeckoLib dependency on both client and server.

## Behaviour
- Loot triggers on actual player damage, with a per-player cooldown and configurable chance.
- Random loot includes custom swords, armour, utility items, Eyes of Ender and End Portal Frames.
- If Point Blank is installed, the mod may choose a random registered item from its `pointblank` namespace. This is a soft integration: DamageLoot still loads without Point Blank.
- Portal frames and Eyes are separate random drops; collect enough frames to build a portal and fill it with Eyes.

## Configuration
Forge server config: `config/damageloot-common.toml`. Adjust chance, cooldown and Point Blank drop chance.

## Note on Point Blank
Point Blank's weapon registry can change between releases and content packs. DamageLoot discovers registered items under the `pointblank` namespace at runtime rather than hardcoding weapon IDs. The gun drop is therefore an optional bonus and only works when the installed Point Blank build exposes its weapons as registered items in that namespace.
