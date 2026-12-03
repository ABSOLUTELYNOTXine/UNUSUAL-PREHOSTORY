# Cotylorhynchus and Henodus port audit

Date: 2026-12-03  
Repository: `ABSOLUTELYNOTXine/UNUSUAL-PREHOSTORY`  
Branch: `main`  
Target: Minecraft 1.20.1 / Forge 47.x / Java 17  
Donor: read-only `original-mods/Unusual-Prehistory-2-old-future-stuff` at `dee4e3a02a5ef460f213090be8ae4e10f58b3f1e`

## Status and validation boundary

Both species now have source-level entity, model, animation, renderer, registration, attributes, required data tags, Spawn Egg and donor-backed assets connected in UP3. Cotylorhynchus additionally has its Rotund Fossil and Sweet/Foul Grog items, sounds, and particle resources.

Core Cotylorhynchus and Henodus integration passed the full GitHub Actions pipeline in Build #377 (run `47103181979`, tested source `7f094ede852bfdd101a17589ab2aa4f31d894aa7`), including DataGen, strict resources, UV checks, Forge compilation, distributable JAR validation, artifact upload and private test Release. A later Cotylorhynchus Plushie/Kit experiment was explicitly rejected by the developer and fully removed. Build #380 (run `47107372732`) failed at compileJava on the optional `PlushableMob` Forge API mismatch; Build #381 (run `47108746024`) was cancelled during DataGen; Build #382 (run `47109571013`) failed strict resource validation due to a missing particle texture referenced by the now-deleted plushie model. None of those runs produced a usable JAR or Release. Build #377 remains the latest successful core validation. Post-removal CI, dedicated-server startup, client model bake and in-world tests remain separate gates.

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

Donor-backed acquisition content: Cotylorhynchus Spawn Egg, Rotund Fossil, Sweet Grog Bottle and Foul Grog Bottle. The donor does **not** register an active Cotylorhynchus egg item or egg block; the orphan egg artwork is not turned into game content here.

**Explicit content exclusion:** The Cotylorhynchus Plushie/Kit experiment was withdrawn on the developer's request and removed completely from active UP3 source/resources. No plushie blocks, kits, hooks, renderers, registrations, generated content or assets are permitted anywhere in the mod. Do not restore the experiment from prior commits or donor material. This exclusion does not affect Cotylorhynchus itself, its normal model/animations, sounds, Grog content or Rotund Fossil.

## Henodus

The pinned donor defines eight animation clips: `SWIM_IDLE`, `SWIM`, `IDLE`, `WALK`, `SIFTING`, `HIDE`, `KOOPA` and `KOOPA_SPIN_BLEND`. The donor model, animation class and renderer are transferred. The donor and target model both call only `SWIM_IDLE`, `SWIM`, `IDLE` and `WALK`; `SIFTING`, `HIDE`, `KOOPA` and `KOOPA_SPIN_BLEND` are defined but already unused in the pinned donor.

Behavior carried into the target:
- Amphibious panic, herbivore temptation, leave-water and enter-water goals.
- Prehistoric swimming and amphibious wandering.
- Land/water navigation and move/look control switching.
- Donor attributes, collision behavior, breeding and animation-state selection.

Donor-backed acquisition content is the Henodus Spawn Egg only. The pinned donor has no Henodus-specific fossil or egg registration. UP3 adds an explicit acquisition extension: the Henodus Fossil is included in rare Mesozoic archaeology loot, and the Transmogrifier converts it into a placeable Henodus Eggs block. The block uses the existing underwater egg lifecycle and hatches one baby Henodus. The fossil, egg block, archaeology entry, Transmogrifier recipe, tags, Creative Tab entries, recipe mapping and Paleopedia entry are target-only additions, not claims about donor parity.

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
- [x] Henodus Fossil and Henodus Eggs extension: archaeology loot, Transmogrifier recipe, underwater hatch block, Mesozoic tags, recipe mapping and Paleopedia
- [x] Cotylorhynchus Rotund Fossil and Grog items
- [x] Cotylorhynchus food/block tags and recipe-mapping tags
- [x] Donor body textures, Cotylorhynchus sounds, Grog particle definitions/textures and item models
- [ ] Exact-HEAD JAR/resource verification for Henodus acquisition and partial-tick parity adapter
- [ ] Dedicated-server startup
- [ ] Client model bake/rendering
- [ ] In-world AI, interaction, breeding and visual acceptance
