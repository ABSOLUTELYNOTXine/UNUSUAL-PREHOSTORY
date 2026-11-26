# Hesperornis acquisition content audit

Date: 2026-11-26  
Repository: `ABSOLUTELYNOTXine/UNUSUAL-PREHOSTORY`  
Target: Minecraft 1.20.1 / Forge 47.x / Java 17

## Historical source boundary

Hesperornis' primary entity/model/renderer/animation bundle and body assets were integrated earlier from the historical `old-future-stuff` archive. The archive commit is `dee4e3a02a5ef460f213090be8ae4e10f58b3f1e`.

The archive contains `textures/item/hesperornis_egg.png` (360 bytes), but no matching item registration, egg entity, placeable egg block, item model, recipe or hatch lifecycle. UP3 therefore exposes the existing art as a plain item and does not invent a throwable or incubating egg mechanic.

The archive also contains the generic `Fossilized Footprint` relic and original 461-byte texture (blob `0da8384f5b67c5db5beeb35f9cc7b1549241588d`). Its original age range is 66–237 MYA. UP3 restores it as a relic item using the Forge 1.20.1 item/NBT API.

## UP3 acquisition chain

- `unusual_prehistory:fossilized_footprint` is registered as a `RelicItem`, with rare rarity, stack size 64, per-stack age stored in NBT, and an age tooltip in MYA.
- The footprint is included in the Mesozoic fossil item tag and Mesozoic rare archaeology loot pool.
- The Transmogrifier converts one Fossilized Footprint into one `hesperornis_egg`, using 1 XP and 1,200 processing ticks.
- `unusual_prehistory:hesperornis_egg` is registered as a plain stackable item using the archived egg PNG.
- Both items have generated item models and English localization, are exposed in the Creative Tab, and appear in the relevant Mesozoic fossil/egg and Hesperornis recipe-mapping tags.
- A Transmogrifier recipe-unlock advancement is generated for the footprint-to-egg recipe.

This is an explicit UP3 acquisition-content extension based on historical art/item data, not donor parity for egg lifecycle behavior.

## Verification boundary

Build #190 (run `45866956045`, source HEAD `fb9cb77e1e6aae25622721ba4b04c637d8741b26`) passed before this extension. This audit describes source changes that require a new exact-HEAD Windows/Java 17 build. After build acceptance, verify relic tooltip/archaeology drop, Transmogrifier conversion, egg item rendering, item tags and Creative Tab in game.

Do not claim the egg can be placed, thrown, hatch or produce a Hesperornis. The identified historical source provides no such behavior.
