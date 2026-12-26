# Invariable Paintings (+ Collector's Stockbook) — Minecraft 26.3

A port of **Invariable Paintings 4.0.4** and its addon
**Collector's Stockbook 1.1.7**, both by **Estecka**, from Fabric
Minecraft 26.1.2 to **Minecraft 26.3**, for **Fabric and NeoForge**,
merged into a single mod.

Thank you Estecka for these mods. This branch is a proposal: the goal
is to keep the mod exactly as you developed it, with only the fixes
required by Minecraft 26.3 and the added NeoForge version, so it can
be reviewed, approved and published through your official pages
(Modrinth / CurseForge) if you wish. No gameplay changes were made.

## What the mod does

- Turns each painting variant into its own item: breaking a painting
  drops the variant-locked item instead of the blank one. Empty
  paintings cannot be placed in survival; filled ones are obtained
  through villager trades (master shepherd, wandering trader) and,
  with the optional Patched dependency, loot tables.
- Includes the Collector's Stockbook: a portable container holding up
  to one stack of every painting variant, sorted by variant id, with
  hover preview, search by title/size/id/author, and placeholders for
  discovered variants. It also fits in a chiseled bookshelf.
- Core features are server-side; the client side adds painting
  tooltips, CIT item models and Ctrl-pick of a hung painting's variant
  in creative mode.

## What was done in this port (2026-12-26)

- Invariable Paintings and Collector's Stockbook merged into one mod
  (Stockbook was previously a separate addon). Same mod id
  (`invarpaint`), same item id (`invarpaint:stockbook`), same
  packages, resources and EUPL-1.2 licence, for world/item
  compatibility.
- Ported from Fabric Minecraft 26.1.2 to Minecraft 26.3.
- Added a NeoForge 26.3 version, which did not exist before. Shared
  code lives in `common/` with no loader imports; `fabric/` and
  `neoforge/` contain only the loader glue. No Architectury or other
  extra runtime dependency for players (Fabric API on Fabric, as
  before; Patched remains optional for loot tables).
- Vanilla paintings checked: Minecraft 26.3 has the same 51 painting
  variants as 26.1, so no new paintings had to be added.
- Only the technical adaptations forced by 26.3 / NeoForge, e.g. the
  loot/trade data format change (`modifier`/`type` instead of
  `functions`/`function`, which otherwise silently made villagers
  sell blank paintings), changed method signatures, SDL key codes
  instead of GLFW, and NeoForge registration/event equivalents for
  commands, creative tab, built-in packs and Ctrl-pick.

## Versions

Minecraft 26.3, Java 25, Fabric Loader 0.20.1,
Fabric API 0.170.0+26.3, Loom 1.20-SNAPSHOT,
NeoForge 26.3.0.119, ModDevGradle 2.0.151.

## Project layout

- `common/` — shared code and resources of both mods, no loader imports
- `fabric/` — Fabric entrypoints, access widener, `fabric.mod.json`
  (also declares `provides: invarpaint-stockbook`)
- `neoforge/` — NeoForge entrypoint, access transformer,
  `neoforge.mods.toml`, Ctrl-pick mixin

## Status

Both loaders compile cleanly; dedicated Fabric and NeoForge servers
load the mod, enable the loot datapack automatically, generate a new
world and stop cleanly. Client testing is in progress.

## Credits and licence

**Estecka** is the sole creator of these mods (contributor: Andrew
Grant), licence **EUPL-1.2** (see `LICENSE`). This branch only ports
them to Minecraft 26.3 and merges them into one mod; port and merge
by Gamma5oo and Frizz AI, 2026-12-26, based on Invariable Paintings
commit `eaa26cc` and Collector's Stockbook commit `07db56b`.
