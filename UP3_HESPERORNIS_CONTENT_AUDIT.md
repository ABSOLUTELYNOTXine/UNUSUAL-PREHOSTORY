# Hesperornis acquisition content audit

Date: 2026-11-28  
Repository: `ABSOLUTELYNOTXine/UNUSUAL-PREHOSTORY`  
Target: Minecraft 1.20.1 / Forge 47.x / Java 17

## Historical source boundary

Hesperornis' primary entity/model/renderer/animation bundle and body assets were integrated earlier from the historical `old-future-stuff` archive. The archive commit is `dee4e3a02a5ef460f213090be8ae4e10f58b3f1e`.

The archive contains `textures/item/hesperornis_egg.png` (360 bytes), but no matching UP2 item, projectile registration, placeable egg block or incubation lifecycle. UP3 now adds a deliberate target-side projectile extension matching the working Talpanas pattern: the existing `hesperornis_egg` item creates a `ThrowableEgg`, is rendered with `ThrownItemRenderer`, and spawns a baby Hesperornis on impact. It remains non-placeable; no incubation block is invented.

The Hesperornis target override of readAdditionalSaveData omitted the shared parent reader; this was restored in commit 629ce78. Its legacy finalizeSpawn also selected a variant a second time after the shared PrehistoricMob method had already selected one and processed explicit tags; that redundant override was removed in commit 76a6e92. Exact-HEAD Build #224 passed current source/resource/packaging gates; save/reload/spawn verification remains pending. These fixes do not provide the missing original red/orange `mob_variant` data from the unavailable working 1.20.1 JAR, so exact legacy distribution parity remains unverified.

The archive also contains the generic `Fossilized Footprint` relic and original 461-byte texture (blob `0da8384f5b67c5db5beeb35f9cc7b1549241588d`). Its original age range is 66–237 MYA. UP3 restores it as a relic item using the Forge 1.20.1 item/NBT API; the display name is now "Footprint Fossil" and common rarity removes the blue name formatting.

## Ground-wander turning diagnosis and local correction — 2026-11-28

The land wander chain was traced end-to-end: `AmphibiousWanderGoal` delegates to `PrehistoricWanderGoal` / vanilla `RandomStrollGoal`, which selects a destination through `LandRandomPos`; `SmoothAmphibiousNavigation` follows the path; `PrehistoricMoveControl` turns the mob toward its current waypoint. The two wander goals are identical to the historical `old-future-stuff` donor. The land MoveControl algorithm is also donor-equivalent: its 90-degree maximum rotation step is not a UP3-only change. Reducing that step to 10 degrees was previously tried and rejected because it made Hesperornis walk in circles.

The more important UP3 difference was the shared body controller. In the donor, `PrehistoricBodyRotationControl` extends vanilla `BodyRotationControl`; in UP3 it extends `SmoothBodyRotationControl`. The latter recomputes `yBodyRot` and `yHeadRot` from the entity's raw per-tick displacement vector on every client tick. Small changes in actual movement direction can therefore be amplified into visible whole-body yaw corrections even while the path destination remains unchanged. The controller's default moving-body step is 15 degrees per tick.

The source correction is now species-local: Hesperornis overrides `createBodyControl()` to use the new `HesperornisBodyRotationControl`, which extends vanilla `BodyRotationControl` and preserves the donor's `refuseToLook()` guard. The shared `PrehistoricBodyRotationControl`, other species, `PrehistoricMoveControl`, both wander goals, amphibious navigation, swimming controls, and original WALK animation are unchanged. This is a source-level fix hypothesis supported by the donor comparison; exact-HEAD CI and in-world verification are still pending.

## UP3 acquisition chain

- `unusual_prehistory:fossilized_footprint` is registered as a common-rarity `RelicItem`, displayed as "Footprint Fossil", with stack size 64, per-stack age stored in NBT, and a gray age tooltip in MYA.
- The footprint is included in the Mesozoic fossil item tag and Mesozoic rare archaeology loot pool.
- The Transmogrifier converts one Fossilized Footprint into one `hesperornis_egg`, using 1 XP and 1,200 processing ticks.
- `unusual_prehistory:hesperornis_egg` keeps the original item ID, Transmogrifier recipe and archived PNG, but now uses the Talpanas throwable-egg item/projectile/rendering chain and spawns a baby Hesperornis on impact.
- Both items have generated item models and English localization, are exposed in the Creative Tab, and appear in the relevant Mesozoic fossil/egg and Hesperornis recipe-mapping tags.
- A Transmogrifier recipe-unlock advancement is generated for the footprint-to-egg recipe.

This is an explicit UP3 acquisition-content extension based on historical art/item data, not donor parity for egg lifecycle behavior.

## Build #231 verification — 2026-11-28

Exact-HEAD Build #231 (run `46140324323`, source commit `55cc44f823cb3d2fbdc45770181ef778810cfc47`) passed on GitHub-hosted `windows-2022` / Java 17. At that time the regression suite asserted the then-current inherited body-controller wiring; Build #231 predates the local vanilla-controller correction described above and does not verify it. DataGen, strict resource/JSON validation, UV audit, Forge compilation, packaged-texture checks, distributable JAR checksums, Actions artifact upload and private Release publication passed for that earlier source.

The local controller correction needs a fresh exact-HEAD build and in-world verification of Hesperornis wandering. Swimming, variant persistence and egg projectile/impact behavior also remain separate client/server checks.

- Private test Release: https://github.com/ABSOLUTELYNOTXine/UNUSUAL-PREHOSTORY/releases/tag/up3-test-46140324323-attempt-1
- Main JAR: https://github.com/ABSOLUTELYNOTXine/UNUSUAL-PREHOSTORY/releases/download/up3-test-46140324323-attempt-1/Unusual-Prehistory-2-1.20.1-1.4.3.jar
- All-in-one JAR: https://github.com/ABSOLUTELYNOTXine/UNUSUAL-PREHOSTORY/releases/download/up3-test-46140324323-attempt-1/Unusual-Prehistory-2-1.20.1-1.4.3-all.jar

## Verification boundary and current user report
## Verification boundary and current user report

Build #191 and #192 passed source/build gates for the plain-item acquisition extension. Build #194 later passed the full pipeline for Coelophysis, but it does not validate the current branch HEAD.

The Hesperornis egg throw path and red/orange variant records have now been added in UP3. The egg is intentionally throwable, not placeable. Variant selection is driven by the existing shared Forge `PrehistoricMob.finalizeSpawn` and dynamic `mob_variant/hesperornis` registry. Since the user's latest working 1.20.1 JAR is not available in the current conversation/Library, the added orange-default and red entries use equal codec-default weights and no extra spawn conditions; exact legacy distribution parity remains unverified.

The age tooltip remains a plain gray MYA line. "Footprint Fossil" is the updated display name and common rarity removes the blue title formatting.
