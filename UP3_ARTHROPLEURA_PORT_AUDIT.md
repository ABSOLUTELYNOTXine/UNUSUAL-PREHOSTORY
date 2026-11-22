# Arthropleura Forge 1.20.1 port audit

Last reconciled: 2026-11-23  
Repository: `ABSOLUTELYNOTXine/UNUSUAL-PREHOSTORY`  
Branch: `main`  
Target: Minecraft 1.20.1 / Forge 47.x / Java 17  
Behavior donor: pinned UP2 2.0.0 source subtree SHA `534107f09cf3b3ade3b0a29057ef3a5b63389e69` (read-only)

## Current state

The full Arthropleura source/content integration is present in the Forge target. The latest source parity check manually normalized only documented target-API and base-class compatibility hooks, then matched all ten donor source files listed below byte-for-byte after normalization.

**Not yet accepted:** the exact current HEAD has not yet passed the Windows-hosted strict CI/build/package workflow. Dedicated-server startup, client model-layer bake, rendering and in-world behavior remain separate pending acceptance gates. The latest successful downloadable project build remains Austroraptor Build #41 and does not contain this port.

## Donor identity and feature structure

Arthropleura is a root mob with a chain of separate `ArthropleuraPart` entities. The parts are not a standalone species and cannot be replaced by decorative model bones. The chain stores and synchronizes head/front/back UUIDs and runtime entity IDs, index, and links. The final segment uses the tail model; intermediate segments use the body model. The head uses its own model and renderer.

Donor characteristics preserved:
- Root size 1.5 x 0.75, eye height 0.375; health 10, movement speed 0.225, armor 12, step height 1.15.
- 3–7 body segments at spawn.
- Five variants: Royal, Crimson, Golden, Scarab and Trilobite.
- Segment health and root dimensions are refreshed from segment count.
- Segment damage is forwarded to the head/root; self-collision is excluded; fall and in-wall damage are ignored.
- Donor movement, custom wandering/panic/temptation goals, rider control, passenger handling, boost math and segment follow behavior retained.
- The rider-control item is Brown Mushroom on a Stick, durability 100 and consume damage 1; boost use breaks it into a Fishing Rod.
- Root and segments select the same one of five variant textures.

## Source files and manual parity

The following files were compared against the pinned donor. Target-specific namespace, Forge distmarker, 1.20.1 API and inherited-base adapters were normalized before exact content comparison:

1. `entity/mob/paleozoic/Arthropleura.java`
2. `entity/mob/paleozoic/ArthropleuraPart.java`
3. `client/models/entity/mob/paleozoic/ArthropleuraHeadModel.java`
4. `client/models/entity/mob/paleozoic/ArthropleuraBodyModel.java`
5. `client/models/entity/mob/paleozoic/ArthropleuraTailModel.java`
6. `client/animations/entity/mob/paleozoic/ArthropleuraAnimations.java`
7. `client/renderer/entity/mob/paleozoic/ArthropleuraRenderer.java`
8. `client/renderer/entity/mob/paleozoic/ArthropleuraPartRenderer.java`
9. `client/renderer/entity/mob/paleozoic/layers/ArthropleuraRiderLayer.java`
10. `entity/utils/SaddlelessItemBasedSteering.java`

The target steering helper was missing the donor's `getBoostProgress()` accessor used by Arthropleura's boost-turn easing. That read-only accessor was restored with the exact donor formula; existing boost duration, state synchronization, sine curve and boost factor were left unchanged.

### Required target compatibility adaptations

The target's `PrehistoricMob` base is not identical to the UP2 2.0.0 donor base. These differences are compensated only in Arthropleura; shared controllers/base classes were not changed.

- Forge 1.20.1 uses `ForgeMod.STEP_HEIGHT_ADDITION` with +0.55 to reach the donor's total step height 1.15. The target entity type builder does not provide the newer `eyeHeight()` method, so the entity returns 0.375F from `getEyeHeight(Pose, EntityDimensions)`.
- The target uses the no-argument synced-data declaration API; donor uses `SynchedEntityData.Builder`. Root and part synced data are mapped to the target 1.20.1 lifecycle.
- Target `PrehistoricMob` defaults to its newer food interaction path. Arthropleura explicitly selects donor food rules because its Dirt/Mushroom diet items do not have FoodProperties; the donor heal fallback is 10% of max health.
- Target base damage handling resets the wrong cooldown when an Eepy mob is hit. Arthropleura selects donor sitting/sleep damage rules so Eepy state clears and Eepy cooldown resets.
- Target base automatically eats food from main hand during ticks; donor's equivalent auto-eating block is disabled/commented out. Arthropleura disables the target-only behavior.
- Target baby walk-animation speed is 3.0F; donor uses 5.0F. Arthropleura restores 5.0F for babies and 10.0F for adults, which also feeds the segment animation parameters.
- Target Eepy particle position is calculated from head yaw and a negative body-width offset; donor uses the body-yaw vector `(0.0, 0.25, bbWidth)`. Arthropleura restores that donor vector.
- Target base rider positioning clamps passenger yaw. Donor positioning does not clamp the player's head/body look. Arthropleura suppresses this extra clamp while keeping the rider's body yaw aligned to the mob.
- Target base uses `SmoothBodyRotationControl`; donor uses vanilla `BodyRotationControl`. Arthropleura has a species-local vanilla body controller with the donor's `refuseToLook()` guard.
- Arthropleura's own donor `isPushable() == false` override was preserved; no conflicting compatibility override remains.

The target source parity normalizer checks the exact expected compatibility methods and removes them only for the donor comparison. All remaining Arthropleura implementation code must match the pinned donor.

## Registrations and content closure

The Forge target has registrations/data for:
- Root `arthropleura` creature entity and `arthropleura_part` helper entity.
- Root attributes, three exact donor model-layer IDs (`arthropleura_head`, `arthropleura_body`, `arthropleura_tail`), root/part renderers, rider layer and five variant textures.
- `arthropleura_spawn_egg` with donor colors `0x854885` and `0xf8dc3d`.
- `forcipule_fossil`, included in Paleozoic Fossils and Arthropleura Paleopedia recipe-mapping tags.
- `brown_mushroom_on_a_stick`, donor durability 100 and no-lang registration.
- `DIET_DETRITIVORE` = `ItemTags.DIRT` + `Tags.Items.MUSHROOMS`; `TEMPTS_ARTHROPLEURA` includes that diet plus Brown Mushroom on a Stick.
- `ARTHROPLEURA_CANT_CARRY` / `ARTHROPLEURA_CAN_CARRY` tags and Paleozoic entity tag membership.
- Hurt, death, idle and step sound events; 8 actual donor OGG files (death1, hurt1–3, idle1–4). Step sounds reuse vanilla spider steps with donor pitch/volume.
- Creative-tab entries, item models, Paleopedia icon/render resources and a non-revivable Paleopedia entry with fossil/rider-control callouts.

A Windows CI asset-restoration helper locks 17 donor resources by Git blob SHA-1 and byte size, including all five 128x128 variant PNGs, Paleopedia art, fossil/control item icons and the 8 OGGs. The Paleopedia render is copied from donor `textures/gui/paleopedia/images/mob_renders/arthropleura.png` to the target template's referenced `textures/gui/paleopedia/images/arthropleura.png` path, preserving the exact image bytes.

## Explicit donor absences: eggs and acquisition

The donor registers one **Arthropleura Spawn Egg** and one **Forcipule Fossil**. It does **not** register a laid-egg item, egg block, throwable egg entity, embryo/revival item, egg-laying/incubation lifecycle, Transmogrifier recipe, revival advancement or natural-spawn rule.

The donor has two unconnected art files, `textures/block/arthropleura_eggs.png` and `textures/item/arthropleura_eggs.png`. They are not connected to item/block registrations or egg behavior. They are intentionally not converted into mechanics or included in the restore list.

The `recipe_mappings/arthropleura` tag contains the Spawn Egg and Forcipule Fossil for Paleopedia unlock mapping only. It is not a Transmogrifier recipe. No recipe, advancement or fossil archaeology drop weight was invented.

## Remaining acceptance gates

- Exact-HEAD Windows-hosted `windows-2022` Python/unit-test, DataGen/resource, Forge compile, JAR inspection and checksum workflow.
- Dedicated-server startup/common Mixin smoke.
- Client startup, all three model-layer bakes, multipart renderer initialization, no missing texture/model/registry errors.
- Spawn Egg root creation, 3–7 segments, UUID/entity-ID links, five variants and correct model selection/texture on all segments.
- World save/load, chunk unload/reload and entity cleanup without orphaned parts; segment count, health and root dimensions remain coherent.
- All AI, rider steering/boost/break conversion, damage forwarding, collisions, water movement, Eepy/sitting, sounds, variants, Paleopedia/fossil and creative-tab behavior in-world.

Passing source parity or CI does not complete client/server/runtime acceptance. Keep every gate separate in `UP3_RUNTIME_AUDIT_TASKS.md`.
