# Hesperornis acquisition content audit

Date: 2026-11-28  
Repository: `ABSOLUTELYNOTXine/UNUSUAL-PREHOSTORY`  
Target: Minecraft 1.20.1 / Forge 47.x / Java 17

## Historical source boundary

Hesperornis' primary entity/model/renderer/animation bundle and body assets were integrated earlier from the historical `old-future-stuff` archive. The archive commit is `dee4e3a02a5ef460f213090be8ae4e10f58b3f1e`.

The archive contains `textures/item/hesperornis_egg.png` (360 bytes), but no matching UP2 item, projectile registration, placeable egg block or incubation lifecycle. UP3 now adds a deliberate target-side projectile extension matching the working Talpanas pattern: the existing `hesperornis_egg` item creates a `ThrowableEgg`, is rendered with `ThrownItemRenderer`, and spawns a baby Hesperornis on impact. It remains non-placeable; no incubation block is invented.

The Hesperornis target override of readAdditionalSaveData omitted the shared parent reader; this was restored in commit 629ce78. Its legacy finalizeSpawn also selected a variant a second time after the shared PrehistoricMob method had already selected one and processed explicit tags; that redundant override was removed in commit 76a6e92. Exact-HEAD Build #224 passed current source/resource/packaging gates; save/reload/spawn verification remains pending. These fixes do not provide the missing original red/orange `mob_variant` data from the unavailable working 1.20.1 JAR, so exact legacy distribution parity remains unverified.

The archive also contains the generic `Fossilized Footprint` relic and original 461-byte texture (blob `0da8384f5b67c5db5beeb35f9cc7b1549241588d`). Its original age range is 66–237 MYA. UP3 restores it as a relic item using the Forge 1.20.1 item/NBT API; the display name is now "Footprint Fossil" and common rarity removes the blue name formatting.

## Ground-wander turning correction — 2026-11-28

The land wander goal itself does not directly rotate the head. `AmphibiousWanderGoal` delegates to `PrehistoricWanderGoal` / vanilla `RandomStrollGoal`, which chooses a land destination through `LandRandomPos`. The abrupt turn originates in the land movement controller: `PrehistoricMoveControl(PrehistoricMob)` defaults to a maximum body-yaw change of 90 degrees per tick, and `rotateBody()` applies that limit while following each `MOVE_TO` destination. Because the model expresses head yaw relative to body yaw, a one-tick body snap can look like the head jerking sideways.

The earlier UP3 experiment set Hesperornis' land `PrehistoricMoveControl` turn limit to 10 degrees per tick. The user then reported that birds began walking in circles. The cap was removed: `switchNavigator(true)` again constructs the standard `new PrehistoricMoveControl(this)`, whose default 90-degree turn step lets the controller follow the current land path waypoint. The land wander goal, destination search radius/height/interval, look control, amphibious navigation and swimming controllers remain unchanged. The 10-degree experiment is rejected, not retained as current behavior. The standard-controller reversion passed the exact-HEAD Build #231 regression and Forge build; actual in-world pathing still needs user verification.

## UP3 acquisition chain

- `unusual_prehistory:fossilized_footprint` is registered as a common-rarity `RelicItem`, displayed as "Footprint Fossil", with stack size 64, per-stack age stored in NBT, and a gray age tooltip in MYA.
- The footprint is included in the Mesozoic fossil item tag and Mesozoic rare archaeology loot pool.
- The Transmogrifier converts one Fossilized Footprint into one `hesperornis_egg`, using 1 XP and 1,200 processing ticks.
- `unusual_prehistory:hesperornis_egg` keeps the original item ID, Transmogrifier recipe and archived PNG, but now uses the Talpanas throwable-egg item/projectile/rendering chain and spawns a baby Hesperornis on impact.
- Both items have generated item models and English localization, are exposed in the Creative Tab, and appear in the relevant Mesozoic fossil/egg and Hesperornis recipe-mapping tags.
- A Transmogrifier recipe-unlock advancement is generated for the footprint-to-egg recipe.

This is an explicit UP3 acquisition-content extension based on historical art/item data, not donor parity for egg lifecycle behavior.

## Build #231 verification — 2026-11-28

Exact-HEAD Build #231 (run `46140324323`, source commit `55cc44f823cb3d2fbdc45770181ef778810cfc47`) passed on GitHub-hosted `windows-2022` / Java 17. The user-reported regression suite passed 5/5, including a test asserting Hesperornis uses its standard land movement controller and unchanged swimming controller. DataGen, strict resource/JSON validation, UV audit, Forge compilation, packaged-texture checks, distributable JAR checksums, Actions artifact upload and private Release publication also passed.

This verifies the standard controller is wired and compiles; the actual circle-walking regression still needs in-world verification. Swimming, variant persistence and egg projectile/impact behavior also remain separate client/server checks.

- Private test Release: https://github.com/ABSOLUTELYNOTXine/UNUSUAL-PREHOSTORY/releases/tag/up3-test-46140324323-attempt-1
- Main JAR: https://github.com/ABSOLUTELYNOTXine/UNUSUAL-PREHOSTORY/releases/download/up3-test-46140324323-attempt-1/Unusual-Prehistory-2-1.20.1-1.4.3.jar
- All-in-one JAR: https://github.com/ABSOLUTELYNOTXine/UNUSUAL-PREHOSTORY/releases/download/up3-test-46140324323-attempt-1/Unusual-Prehistory-2-1.20.1-1.4.3-all.jar

## Verification boundary and current user report
## Verification boundary and current user report

Build #191 and #192 passed source/build gates for the plain-item acquisition extension. Build #194 later passed the full pipeline for Coelophysis, but it does not validate the current branch HEAD.

The Hesperornis egg throw path and red/orange variant records have now been added in UP3. The egg is intentionally throwable, not placeable. Variant selection is driven by the existing shared Forge `PrehistoricMob.finalizeSpawn` and dynamic `mob_variant/hesperornis` registry. Since the user's latest working 1.20.1 JAR is not available in the current conversation/Library, the added orange-default and red entries use equal codec-default weights and no extra spawn conditions; exact legacy distribution parity remains unverified.

The age tooltip remains a plain gray MYA line. "Footprint Fossil" is the updated display name and common rarity removes the blue title formatting.
