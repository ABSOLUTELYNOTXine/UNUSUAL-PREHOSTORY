# Hesperornis acquisition content audit

Date: 2026-11-26  
Repository: `ABSOLUTELYNOTXine/UNUSUAL-PREHOSTORY`  
Target: Minecraft 1.20.1 / Forge 47.x / Java 17

## Historical source boundary

Hesperornis' primary entity/model/renderer/animation bundle and body assets were integrated earlier from the historical `old-future-stuff` archive. The archive commit is `dee4e3a02a5ef460f213090be8ae4e10f58b3f1e`.

The archive contains `textures/item/hesperornis_egg.png` (360 bytes), but no matching item registration, egg entity, placeable egg block, item model, recipe or hatch lifecycle. UP3 therefore exposes the existing art as a plain item and does not invent a throwable or incubating egg mechanic.

The Hesperornis target override of `readAdditionalSaveData` was found to omit `super.readAdditionalSaveData(compoundTag)`. The shared `PrehistoricMob` reader is responsible for restoring its variant ID and other inherited state, so skipping it could lose the selected variant across a save/reload. The parent call has been restored; exact-HEAD build and save/reload verification remain pending. This does not supply the missing Hesperornis variant JSON, so the user's working 1.20.1 JAR is still required to reproduce the intended red/orange spawn selection.

The archive also contains the generic `Fossilized Footprint` relic and original 461-byte texture (blob `0da8384f5b67c5db5beeb35f9cc7b1549241588d`). Its original age range is 66–237 MYA. UP3 restores it as a relic item using the Forge 1.20.1 item/NBT API.

## UP3 acquisition chain

- `unusual_prehistory:fossilized_footprint` is registered as a `RelicItem`, with rare rarity, stack size 64, per-stack age stored in NBT, and an age tooltip in MYA.
- The footprint is included in the Mesozoic fossil item tag and Mesozoic rare archaeology loot pool.
- The Transmogrifier converts one Fossilized Footprint into one `hesperornis_egg`, using 1 XP and 1,200 processing ticks.
- `unusual_prehistory:hesperornis_egg` is registered as a plain stackable item using the archived egg PNG.
- Both items have generated item models and English localization, are exposed in the Creative Tab, and appear in the relevant Mesozoic fossil/egg and Hesperornis recipe-mapping tags.
- A Transmogrifier recipe-unlock advancement is generated for the footprint-to-egg recipe.

This is an explicit UP3 acquisition-content extension based on historical art/item data, not donor parity for egg lifecycle behavior.

## Verification boundary and current user report

Build #191 and #192 passed source/build gates for the plain-item acquisition extension. Build #194 later passed the full pipeline for Coelophysis, but it does not validate the current branch HEAD.

The user now reports that the Hesperornis Egg cannot be placed and that Hesperornis red/orange variants appear not to work in-game. These are open issues, not accepted behavior. The pinned `old-main` source and historical `old-future-stuff` archive contain the Hesperornis Egg PNG but no Hesperornis egg registration, block, entity or hatch lifecycle; neither contains Hesperornis mob-variant JSON. Do not invent placement or variant selection rules from incomplete assets. Compare the user's latest working Minecraft 1.20.1 mod JAR before changing these systems.

The descriptive Fossilized Footprint tooltip sentence has now been removed in source; verify the age line is displayed as plain non-italic text after the next exact-HEAD build.
