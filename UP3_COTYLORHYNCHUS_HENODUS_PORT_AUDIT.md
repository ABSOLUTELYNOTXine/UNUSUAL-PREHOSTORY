# Cotylorhynchus and Henodus port audit

Last updated: 2026-12-06  
Repository: `ABSOLUTELYNOTXine/UNUSUAL-PREHOSTORY`  
Source integration: `main`; acceptance recorded on `port/tyrannosaurus-ap`  
Target: Minecraft 1.20.1 / Forge 47.x / Java 17  
Donor: read-only `original-mods/Unusual-Prehistory-2-old-future-stuff` at `dee4e3a02a5ef460f213090be8ae4e10f58b3f1e`

## Status and validation boundary

Both species now have source-level entity, model, animation, renderer, registration, attributes, required data tags, Spawn Egg and donor-backed assets connected in UP3. Cotylorhynchus additionally has its Rotund Fossil and Sweet/Foul Grog items, sounds, and particle resources.

Core Cotylorhynchus and Henodus integration passed Build #377. Build #383 passed after the rejected Plushie/Kit experiment was removed. The donor-alignment correction exposed six stale Henodus item/block references; Build #384 failed at `compileJava`, and commit `feddaafe3403f49c70841e8a5adc15108723164c` removed those references. Build #393 (run `47146488386`) validated that source. Build #395 (run `47155512593`, source `78c6aec6f48afdaa5ba6b60bf43a26317a9281a4`) passed the placeable Cotylorhynchus egg placement correction. The new follow-up connects that block to the existing UP3 `EggBlock` lifecycle, adds repeat scheduling for both crack stages and hatch, and maps the donor normal/cracked/very-cracked textures to `HATCH` states. This is an UP3 integration of the donor's shared egg system: the pinned donor has the resources and generic egg implementation, but no Cotylorhynchus-specific egg registration or hatch hookup. Exact-HEAD CI is pending. Dedicated-server startup, client model bake and in-world acceptance remain separate gates.

## Developer-confirmed in-game acceptance — 2026-12-06

The developer has confirmed that both Cotylorhynchus and Henodus are ready and working in-game. This supersedes all earlier statements in this audit describing their in-game/runtime acceptance as pending. Keep the source/content boundaries below unchanged. In particular, Henodus still has only its donor-backed Spawn Egg; no custom Henodus Fossil, Henodus Eggs, archaeology drop, Transmogrifier mapping or bucket feature is to be added. The Cotylorhynchus Plushie/Kit experiment remains permanently excluded.

The current feature-branch Build #166 passed Windows 2022 / Java 17 DataGen, strict resource validation, Forge compilation, packaged-resource checks and artifact upload. Dedicated-server-only smoke is a separate gate and is not claimed by this in-game acceptance note.

## Cotylorhynchus

The pinned donor defines 10 animation clips: `BABY_TRANSFORM`, `IDLE`, `SIT`, `SLEEP`, `WALK`, `RUN`, `SWIM`, `EAT_BLEND`, `GROG_BREW_BLEND` and `GROG_BURP_BLEND`. The donor model and animation class are transferred; the Forge 1.20 model uses UP3's partial-tick smooth-animation helper for the smooth states.

The donor and target both leave `SIT` defined but unused by the model; this is an existing dormant donor clip, not a missing ported state.

Behavior carried into the target:
- Frugivore temptation and feeding via the existing UP3 diet tag.
- Grazing when standing over donor-listed food blocks.
- Donor Sweet/Foul food tags, four-feed gluttony threshold, burp state and brew timer.
- Persistent/synchronized Grog type, Grog timer and gluttony count.
- Glass Bottle collection into Sweet Grog Bottle or Foul Grog Bottle, with donor particles and Cotylorhynchus sound set.
- Parent following, panic, sleep and idle goals, breeding, and donor movement/pose restrictions.

Donor-backed acquisition content: Cotylorhynchus Spawn Egg, Rotund Fossil, Sweet Grog Bottle and Foul Grog Bottle. The pinned donor contains the Cotylorhynchus egg's 2D item icon, 3D block model, normal/cracked/very-cracked/particle block textures, and a shared generic `EggBlock`/`EggBlockEntity` incubation implementation. It does not register a Cotylorhynchus egg or connect that species to the hatch lifecycle. UP3 registers the egg as a full hatchable `CotylorhynchusEggBlock`, joins the shared egg BlockEntity registration list, and maps HATCH stages 0/1/2 to the donor normal/cracked/very-cracked textures. The egg uses approximately 24,000 ticks of normal incubation (three 8,000-tick stages), or approximately 12,000 ticks on an accelerated hatch block; hatching pauses while the block below prevents it. Completion spawns one baby Cotylorhynchus and records it as egg-born. The UP3 subclass reschedules the next stage explicitly, matching the working repeat-tick pattern used by the existing Arthropleura egg. The selection/collision shape matches the donor model bounds.

**Explicit content exclusion:** The Cotylorhynchus Plushie/Kit experiment was withdrawn on the developer's request and removed completely from active UP3 source/resources. No plushie blocks, kits, hooks, renderers, registrations, generated content or assets are permitted anywhere in the mod. Do not restore the experiment from prior commits or donor material. This exclusion does not affect Cotylorhynchus itself, its normal model/animations, sounds, Grog content or Rotund Fossil.

## Henodus

The pinned donor defines eight animation clips: `SWIM_IDLE`, `SWIM`, `IDLE`, `WALK`, `SIFTING`, `HIDE`, `KOOPA` and `KOOPA_SPIN_BLEND`. The donor model, animation class and renderer are transferred. The donor and target model both call only `SWIM_IDLE`, `SWIM`, `IDLE` and `WALK`; `SIFTING`, `HIDE`, `KOOPA` and `KOOPA_SPIN_BLEND` are defined but already unused in the pinned donor.

Behavior carried into the target:
- Amphibious panic, herbivore temptation, leave-water and enter-water goals.
- Prehistoric swimming and amphibious wandering.
- Land/water navigation and move/look control switching.
- Donor attributes, collision behavior, breeding and animation-state selection.

Donor-backed acquisition content is the Henodus Spawn Egg only. The pinned donor has no Henodus-specific fossil or egg registration or artwork. The former UP3-only Henodus Fossil and Henodus Eggs extension has been removed: no custom item/block registration, texture, archaeology drop, recipe-mapping entry or Creative Tab entry remains. The informational Paleopedia page now uses barrier placeholders for unavailable fossil/egg slots and maps only the donor Spawn Egg.

The donor class implements `Bucketable`, but its `getBucketItemStack()` returns `HYNERPETON_BUCKET`; the donor does not register a Henodus bucket. This broken cross-species conversion is deliberately not carried over as working Henodus bucket functionality. Henodus continues to use the donor's shared Hynerpeton sound events.

## Forge 1.20.1 adaptations

- Cotylorhynchus uses Forge 1.20.1's `defineSynchedData()` / `entityData.define(...)` form instead of the donor's newer builder signature.
- Cotylorhynchus uses Forge 1.20.1's `getDimensions(Pose)` override instead of the donor's newer `getDefaultDimensions(Pose)` API; the Eepy dimensions and baby scale are unchanged.
- Cotylorhynchus and Henodus preserve the donor's fixed `eyeHeight` values (`1.6F` and `0.2F`) through `getStandingEyeHeight(Pose, EntityDimensions)` overrides because the Forge 1.20.1 `EntityType.Builder` has no `eyeHeight(...)` method.
- STEP_HEIGHT is represented with `ForgeMod.STEP_HEIGHT_ADDITION` using the donor-equivalent additional height.
- Henodus uses UP3's `BlockPathTypes.WATER` and existing amphibious navigation/goals.
- Henodus `IDLE` and `SWIM_IDLE` blending use the explicit partial-tick helper scale `1.5F`, matching the adapter already used by Lorrainosaurus. This corrects the overload selected by Forge 1.20.1 without changing donor `WALK` or `SWIM` keyframes.
- Grog particles use the donor's `SpellParticle.Provider` registrations and donor particle JSON/frame textures.
- No donor natural-spawn rule was found/added. No extra eggs, fossils, sounds, loot or spawn rules were invented.

## Source integration checklist

- [x] Entity classes and registrations
- [x] Attributes
- [x] Entity dimensions and donor eye-height values
- [x] Models and model layers
- [x] Animation definitions
- [x] Renderers
- [x] Spawn Eggs and creative tab entries
- [x] Henodus acquisition constrained to the donor: Spawn Egg only; local Fossil/Egg extension removed
- [x] Cotylorhynchus Rotund Fossil, donor-art hatchable Egg block item (normal/cracked/very-cracked stages), and Grog items
- [x] Cotylorhynchus food/block tags and recipe-mapping tags
- [x] Donor body textures, Cotylorhynchus sounds, Grog particle definitions/textures and item models
- [x] Exact-HEAD JAR/resource verification for Henodus donor alignment and Cotylorhynchus placement (Build #393 and #395)
- [x] Developer-confirmed in-game/runtime acceptance for both species (2026-12-06)
- [x] Current feature-branch CI/build checkpoint (Build #166; Windows 2022 / Java 17)
- [x] Client rendering and in-world behavior accepted by the developer
- [x] Cotylorhynchus hatch/acquisition behavior and Henodus donor-limited content accepted by the developer
- [ ] Dedicated-server-only startup smoke (not included in the current user confirmation)
