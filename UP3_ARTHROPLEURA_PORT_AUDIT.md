# Arthropleura — UP3 port audit

Target: Minecraft 1.20.1 / Forge 47.x / Java 17  
Behavior donor: pinned UP2 2.0.0 subtree `534107f09cf3b3ade3b0a29057ef3a5b63389e69`  
Target branch: `main`  
Last successful pre-extension build: Build #85, run `45179100900`, exact source HEAD `d0e6da1ec469b405c2d5672a369afb1d12d99e82`  
Runtime acceptance: pending

## Source-of-truth and port scope

The UP2 2.0.0 donor is read-only. The port was compared directly against its pinned source, not inferred from names or older documentation. The species consists of the root `Arthropleura` and the multipart helper entity `ArthropleuraPart` (`arthropleura_part`). The helper is essential to the articulated body and is not an additional species.

The target integrates the root and multipart entity, the head/body/tail models, the full animation file, root and segment renderers, rider layer and `SaddlelessItemBasedSteering`.

The source review uses ten donor files as the UP2 2.0.0 baseline after required Forge 1.20.1/base-class compatibility mapping. The target retains the donor's multipart spacing and interpolation formulas. One Forge lifecycle adaptation defers segment creation requested during `finalizeSpawn` until `onAddedToWorld`, after the root has entered the world's ticking list. This prevents linked parts from being registered ahead of their head during 1.20.1 entity insertion. `getAgeScale()` maps to target `getScale()`.
- `Arthropleura.java`
- `ArthropleuraPart.java`
- `ArthropleuraHeadModel.java`
- `ArthropleuraBodyModel.java`
- `ArthropleuraTailModel.java`
- `ArthropleuraAnimations.java`
- `ArthropleuraRenderer.java`
- `ArthropleuraPartRenderer.java`
- `ArthropleuraRiderLayer.java`
- `SaddlelessItemBasedSteering.java`

Build #79's automated report marks all ten sources as matching the pinned donor after the explicit 1.20.1 normalization. No shared `PrehistoricMob`, `UP2Model`, navigation or movement-controller class was modified for this species.

## Multipart model and lifecycle

- The root uses a dedicated head model/layer and root renderer.
- Body and tail segments use their own model layers and a shared part renderer that selects body vs tail based on the donor's link state.
- Model layer IDs are kept distinct: `arthropleura_head`, `arthropleura_body`, `arthropleura_tail`.
- Five donor variants are applied consistently to the root and segment textures: royal, crimson, golden, scarab and trilobite.
- The part entity retains donor head/front/back UUID and entity-ID references plus its segment index, including the target 1.20.1 data-sync/interpolation adaptations.
- The rider layer is attached to the root renderer. Segment models receive the donor body rotation through species-local setters because the target's shared `UP2Model` does not expose the donor helper fields/methods.
- The source retains donor AI, collision dimensions, non-pushable behavior, smooth segment rotation, donor dynamic multipart following, forwarded damage and riding.

## Forge 1.20.1 compatibility adaptations

The source parity normalizer records the following API/base differences; the target code remains local to Arthropleura:

- The base target `PrehistoricMob` already uses integer variant accessors, so the species uses `getArthropleuraVariant()` / `setArthropleuraVariant(...)` for the donor enum variant rather than overriding the target's integer `getVariant()` API.
- Donor `getEyeHeight` is adapted to target `getStandingEyeHeight`, preserving the donor's `0.375F` value.
- Target `finalizeSpawn` takes a `CompoundTag` argument and passes it to the target superclass call.
- Synched entity data uses the target 1.20.1 no-argument `defineSynchedData()` lifecycle.
- The multipart part uses target `LivingEntity#getScale()` in place of donor `getAgeScale()`.
- Multipart interpolation uses the target's `lerpTo(..., boolean teleport)` signature.
- The rider/body helper is adapted to the target `floatWhileRidden` API and target world random access.
- Donor step-height addition is represented with Forge's step-height attribute.
- The root keeps species-local compatibility hooks for donor food interaction, Eepy/sitting damage behavior, disabled target-only main-hand auto-eating, baby walk animation speed, Eepy particle placement, rider yaw clamp and body rotation control.
- Body/tail model rotation and the Forge 1.20.1 render overload are handled locally in the two models and part renderer.

## NBT save/load boundary

The source-parity check intentionally retains the donor root entity's `addAdditionalSaveData` and `readAdditionalSaveData` behavior. It stores the Arthropleura enum as an integer under `Variant` and the multipart count under `Segments`, without calling the parent save/load methods. The pinned UP2 2.0.0 donor does exactly the same; this is not a Forge-port discrepancy.

This omission matters in the target because `PrehistoricMob`'s `UP2VariantMob` path uses the same `Variant` key for a string registry ID. Adding `super` to the root methods without a deliberate migration would introduce a type/key collision and diverge from the donor. Keep the current methods unchanged for source parity. If runtime testing demonstrates an unacceptable persistence defect, track it as an explicit donor-behavior exception before changing the serialization format.

## Build #79 runtime baseline: dimensions, movement and collision

Build #79 remains the reference collision/dimensions/segment-rotation baseline. The current source also restores the pinned donor's original multipart spawn and movement-spacing algorithm; root collision, per-part dimensions, non-pushable behavior, passenger offsets and smooth segment rotation remain on that baseline:

- The root keeps the donor's original 1.5 x 0.75 entity dimensions; there is no target-only vertical scaling override.
- Every segment keeps the donor's own dimensions calculation, including only its normal living-scale factor. The extra 2/3 vertical scaling has been removed from every part, not just the head.
- Root and parts retain donor `isPushable() == false`. No half-slab collision participation is added.
- Every body segment keeps the donor's smooth `tickPartRotation` following; there is no special first-segment pitch/yaw copy or turn lock. Segment creation starts each link at `0.9 × living scale`. The server keeps the donor's `1.35 × scale` base offset, `0.19 × scale` rear-link shortening, smoothed root horizontal speed, `1 + index × 0.08` multiplier and unnormalized lateral wiggle. The one spacing correction is that `speedDelta × 6` is clamped to `[0, 1]`, not `[-1, 1]`: acceleration can compress a link as before, but deceleration can no longer stretch it beyond the `1.35 × scale` base interval and expose a gap.
- On the client, after normal entity interpolation, each segment is re-anchored to its current interpolated front entity using the same follower-position routine. Client-side block movement is skipped for this re-anchoring step; collision movement remains server-authoritative. This prevents independent three-tick network interpolation from letting one body link visually fall behind another.
- Passenger offsets and dismount placement are restored to the Build #79 values; no 1.5x passenger-height multiplier or extra dismount-height compensation remains.

The pinned donor comparison and Build #79 collision baseline are both enforced by CI. Do not add fixed-spacing substitutions, forced first-segment rotation, altered rider-height adapters or other species-specific corrections without a demonstrated Forge API incompatibility.

## Content and registration closure

The target registers:
- Root entity `arthropleura` and multipart helper `arthropleura_part`.
- Root attributes and all three model layers/renderers.
- Arthropleura Spawn Egg.
- Forcipule Fossil.
- Brown Mushroom on a Stick, which is the donor's custom rider steering/boost item.
- Detritivore, temptation, carry-exclusion and Paleozoic mob tags.
- Hurt, death, idle and step sound events and their generated definitions.
- Creative-tab entries and the Paleopedia entry.

The detritivore food tag retains the donor Dirt and Mushroom item-tag sources. The custom control item is included in the Arthropleura temptation tag as in the donor. The Fossil and Spawn Egg appear in the Arthropleura recipe-mapping tag used to unlock the Paleopedia entry; this tag is not a Transmogrifier recipe.

## Exact donor resources

A restoration script locks all 17 donor resource files by Git blob SHA-1 and byte size, verifies their hashes and restores their original bytes on the Windows CI runner:
- Five 128x128 variant texture atlases.
- Paleopedia icon and render image.
- Forcipule Fossil and Brown Mushroom on a Stick item textures.
- Eight OGGs: death1, hurt1–3 and idle1–4.

The step sound event uses vanilla spider step sounds, matching the donor; the eight custom OGGs cover the donor's death, hurt and idle variations.

## Eggs, fossil and explicit donor absences

The pinned donor registers **Arthropleura Spawn Egg** and **Forcipule Fossil**. It does **not** register:
- A laid-egg item or block.
- A throwable egg entity.
- An embryo or revival item.
- A Transmogrifier/revival recipe.
- A dedicated Arthropleura revival advancement.
- A natural-spawn placement/biome registration.

The donor contains `arthropleura_eggs.png` as orphaned item/block artwork. It is not backed by an item/block registration or an egg lifecycle. This donor absence remains factual and is not represented as donor parity.

**Explicit UP3 gameplay extension requested by the user:** the target now registers `arthropleura_eggs` as a ground clutch and uses the existing `forcipule_fossil` to produce it in the Transmogrifier. This is a deliberate UP3-only mechanic, not a recovered donor recipe. The egg uses the donor's exact orphaned item/block PNGs, the shared EggBlock hatch/ownership logic with target-local scheduling of all three phases (24,000 ticks normally; 12,000 ticks on the mod's existing egg-accelerating surfaces), and a support whitelist based on the Dirt tag plus grass, moss, mud and the mod's Mossy Dirt. Stone is excluded. Its registration remains the ordinary ground `registerEggBlock` path, not the water-only placement item, but it uses the same `WATER_EGG` block properties as Diplocaulus: instant break, no collision and `SoundType.FROGSPAWN` for matching placement/break sounds. The new clutch is part of the Paleozoic egg tag, revival advancement and revivable Paleopedia entry. No new Fossil ID is introduced, and no natural-spawn rule is added.

## Original donor multipart movement and hitbox behavior

The previous UP3-only fixed-spacing implementation has been removed. The part entity now follows the pinned UP2 2.0.0 source algorithm, with only the Minecraft 1.20.1 API mapping from `getAgeScale()` to `getScale()`:

- Segment creation initializes each link at `0.9 × scale` from its front entity, exactly as the donor does.
- During server ticks, the offset starts at `1.35 × scale`. The final link is shortened by `0.19 × scale` when `getBackEntity() == null`.
- Every segment stores `prevHeadSpeed`. Root horizontal velocity is smoothed with `Mth.lerp(0.5D, prevHeadSpeed, headSpeed)`; the velocity delta adjusts spacing with `1.0F + (index * 0.08F)`. The donor speed correction uses `Mth.clamp(speedDelta * 6.0D, -1.0D, 1.0D)`, preserving the original response during both acceleration and deceleration.
- The donor's lateral `0.07 * sin(...)` wiggle is unchanged and is not normalized.
- Smooth segment pitch/yaw following, 1.5 × 0.75 base dimensions, per-part living-scale dimensions and `isPushable() == false` remain on the donor baseline.
- The client retains the donor's per-entity interpolation. Root-before-parts insertion order ensures that the head is registered before its linked segments begin ticking; no client-side position re-anchoring is added.

Regression tests cover the donor `[-1, 1]` speed-delta clamp, normal per-entity client interpolation and Forge's root-before-parts addition order. Runtime acceptance must still compare newly spawned links, acceleration/deceleration, constant speed, stopping, sharp turns and adult/baby behavior in Minecraft; the donor itself does not promise a constant centre interval.

## Build and package verification

**Build #85 CI: passed before this egg extension.**

Build #85 (run `45179100900`) completed successfully on GitHub-hosted `windows-2022`, Java 17, exact source HEAD `d0e6da1ec469b405c2d5672a369afb1d12d99e82`. The egg extension is a later target change and needs its own exact-HEAD build.

Passed gates:
- Pinned donor subtree identity and 19 exact resource restores/unit tests.
- Strict model/renderer/atlas/UV and multipart source-parity gate.
- Forge DataGen and generated-resource verification.
- Strict JSON/model/sound-reference validation.
- Exact ModelPart UV rectangle and atlas-reference audit.
- Forge build/compilation.
- Distributable JAR inspection and SHA-256 generation.
- Actions artifact upload and private Release publication.

Private Release: [UP3 Forge 1.20.1 test build #79](https://github.com/ABSOLUTELYNOTXine/UNUSUAL-PREHOSTORY/releases/tag/up3-test-45079994139-attempt-1)  
Main JAR: [Unusual-Prehistory-2-1.20.1-1.4.3.jar](https://github.com/ABSOLUTELYNOTXine/UNUSUAL-PREHOSTORY/releases/download/up3-test-45079994139-attempt-1/Unusual-Prehistory-2-1.20.1-1.4.3.jar)  
Main JAR SHA-256: `74a6a4313183b9c43099a89ff3c9be1511efd6a38076c396aa9434c98756f49c`  
All-in-one JAR SHA-256: `b1afe0c88481a0e264361e7067efd72af768c3d6f2dce9eec88a7e4957e3e2b1`  
Audit asset: [MODEL_TEXTURE_PAIR_AUDIT.json](https://github.com/ABSOLUTELYNOTXine/UNUSUAL-PREHOSTORY/releases/download/up3-test-45079994139-attempt-1/MODEL_TEXTURE_PAIR_AUDIT.json)  
Distribution checksums: [DISTRIBUTABLE_SHA256SUMS.txt](https://github.com/ABSOLUTELYNOTXine/UNUSUAL-PREHOSTORY/releases/download/up3-test-45079994139-attempt-1/DISTRIBUTABLE_SHA256SUMS.txt)

**Build/package acceptance is complete. Runtime acceptance is not.**

## Runtime acceptance still required

- Dedicated-server startup and common Mixin smoke; spawn the root entity and inspect errors.
- Forge client startup and model-layer bake for head/body/tail; inspect missing textures, layers and registry errors.
- Spawn the entity with its Spawn Egg. Verify adult/baby dimensions, health, hitbox and eye height.
- Verify the 3–7 multipart chain, segment order, head/front/back references, sync, frustum visibility and no duplicate/orphan parts.
- Save/reload entities and worlds; test chunk unload/reload, removal/death and entity cleanup.
- Inspect all five variants across root and every segment, atlas alignment, UV, idle/walk/Eepy/sit animations and all sound variations.
- Test donor AI: wandering, panic, Dirt/Mushroom temptation, feeding/healing, baby growth and Eepy/sitting transitions.
- Test mounting with Brown Mushroom on a Stick in main/offhand, steering, boost timing/cooldown, speed/turn easing, durability and Fishing Rod conversion on break, dismount/remount and passenger positioning.
- Verify collision rules, segment damage forwarding, no self-collision, carried-entity exclusions, water floating and step/jump behavior.
- Verify Forcipule Fossil/Spawn Egg/Brown Mushroom on a Stick models, creative tab and Paleopedia unlock/page in game.
- Confirm Arthropleura eggs break instantly and use the same Frogspawn placement/break sounds as `diplocaulus_eggs`, while still placing only on the ground whitelist.

Do not mark any runtime item complete until it is verified in the game on the exact Build #158 JAR.

## Egg-hatching lifecycle correction — 2026-11-25

The shared `EggBlock.spawnEntity` path now calls Forge's `onFinalizeSpawn` hook before world insertion and awards the summoned-entity advancement only after insertion succeeds. Arthropleura creates its segment chain from `onAddedToWorld`, so the segment count and variant must be ready before the root is inserted.

The remaining head-only hatch gap is covered by a species-local `EggHatchable` contract. After the Forge finalization hook, the generic egg path invokes `ensureEggHatchInitialization()` for an implementing mob before `addFreshEntity`. Arthropleura's regular `finalizeSpawn` retains its donor-equivalent 3–7 segment and five-variant selection. The fallback only initializes when both the pending segment count and current segment count are empty; it does not reroll an already-initialized spawn. The root's `onAddedToWorld` then creates the multipart chain after root insertion.

Regression tests cover the Forge-hook/fallback/insertion order, fallback guard and value ranges, original donor `finalizeSpawn` logic, and deferred multipart creation. Exact-HEAD Build #158 passed the source-parity, resource, UV, DataGen, Forge compile and JAR gates. In-game hatching across all five variants remains a separate runtime acceptance item.

