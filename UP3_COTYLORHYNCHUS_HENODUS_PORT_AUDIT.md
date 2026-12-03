# Cotylorhynchus and Henodus port audit

Date: 2026-12-03  
Repository: `ABSOLUTELYNOTXine/UNUSUAL-PREHOSTORY`  
Branch: `main`  
Target: Minecraft 1.20.1 / Forge 47.x / Java 17  
Donor: read-only `original-mods/Unusual-Prehistory-2-old-future-stuff` at `dee4e3a02a5ef460f213090be8ae4e10f58b3f1e`

## Status and validation boundary

Both species now have source-level entity, model, animation, renderer, registration, attributes, required data tags, Spawn Egg and donor-backed assets connected in UP3. Cotylorhynchus additionally has its Rotund Fossil and Sweet/Foul Grog items, sounds, and particle resources.

Core Cotylorhynchus and Henodus integration passed the full GitHub Actions pipeline in Build #377 (run `47103181979`, tested source `7f094ede852bfdd101a17589ab2aa4f31d894aa7`), including DataGen, strict resources, UV checks, Forge compilation, distributable JAR validation, artifact upload and private test Release. The Cotylorhynchus Plushie/Kit subsystem was integrated after that build. Build #380 (run `47107372732`, source `51763889af4090e3d6b93c7abb180e6c7a7c89b3`) reached `compileJava` and failed on one Forge 1.20.1 API mismatch: `Entity#getRandom()` does not exist on the base `Entity`. This was corrected in commit `e9dedb9bbfecdfd33b5fab79f6606f26cedd57f8` by using `entity.level().getRandom()`. Exact-HEAD CI for the corrected Plushie/Kit implementation is pending. Dedicated-server startup, client model bake and in-world tests remain separate gates.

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

The Cotylorhynchus Plushie and donor `PlushableMob` hook are now integrated in UP3. The port includes the 14×8 block shape, 16-step rotation, waterlogging, neighbor-power interaction, bounce behavior, heart/squish interaction, client Block Entity renderer, and the donor's plushie block model/texture. `PlushieKitItem` has 16 durability uses and creates the plushie item from Cotylorhynchus; the item texture, translation, creative-tab entry, tags and block loot are connected. The donor does not provide a Kit recipe, so none was invented. These additions are source-integrated but still need exact-HEAD CI and in-game verification.

## Henodus

The pinned donor defines eight animation clips: `SWIM_IDLE`, `SWIM`, `IDLE`, `WALK`, `SIFTING`, `HIDE`, `KOOPA` and `KOOPA_SPIN_BLEND`. The donor model, animation class and renderer are transferred. The donor and target model both call only `SWIM_IDLE`, `SWIM`, `IDLE` and `WALK`; `SIFTING`, `HIDE`, `KOOPA` and `KOOPA_SPIN_BLEND` are defined but already unused in the pinned donor.

Behavior carried into the target:
- Amphibious panic, herbivore temptation, leave-water and enter-water goals.
- Prehistoric swimming and amphibious wandering.
- Land/water navigation and move/look control switching.
- Donor attributes, collision behavior, breeding and animation-state selection.

Donor-backed acquisition content is the Henodus Spawn Egg only. The pinned donor has no Henodus-specific fossil or egg registration.

The donor class implements `Bucketable`, but its `getBucketItemStack()` returns `HYNERPETON_BUCKET`; the donor does not register a Henodus bucket. This broken cross-species conversion is deliberately not carried over as working Henodus bucket functionality. Henodus continues to use the donor's shared Hynerpeton sound events.

## Forge 1.20.1 adaptations

- Cotylorhynchus uses Forge 1.20.1's `defineSynchedData()` / `entityData.define(...)` form instead of the donor's newer builder signature.
- Cotylorhynchus uses Forge 1.20.1's `getDimensions(Pose)` override instead of the donor's newer `getDefaultDimensions(Pose)` API; the Eepy dimensions and baby scale are unchanged.
- Cotylorhynchus and Henodus preserve the donor's fixed `eyeHeight` values (`1.6F` and `0.2F`) through `getStandingEyeHeight(Pose, EntityDimensions)` overrides because the Forge 1.20.1 `EntityType.Builder` has no `eyeHeight(...)` method.
- STEP_HEIGHT is represented with `ForgeMod.STEP_HEIGHT_ADDITION` using the donor-equivalent additional height.
- Henodus uses UP3's `BlockPathTypes.WATER` and existing amphibious navigation/goals.
- Grog particles use the donor's `SpellParticle.Provider` registrations and donor particle JSON/frame textures.
- The Plushie hook uses `entity.level().getRandom()` because Forge 1.20.1's base `Entity` does not expose the newer `Entity#getRandom()` API; the mismatch caught by Build #380 is fixed in commit `e9dedb9bbfecdfd33b5fab79f6606f26cedd57f8`.
- No donor natural-spawn rule was found/added. No extra eggs, fossils, sounds, loot or spawn rules were invented.

## Source integration checklist

- [x] Entity classes and registrations
- [x] Attributes
- [x] Entity dimensions and donor eye-height values
- [x] Models and model layers
- [x] Animation definitions
- [x] Renderers
- [x] Spawn Eggs and creative tab entries
- [x] Cotylorhynchus Rotund Fossil and Grog items
- [x] Cotylorhynchus food/block tags and recipe-mapping tags
- [x] Donor body textures, Cotylorhynchus sounds, Grog particle definitions/textures and item models
- [x] Cotylorhynchus Plushie block, Block Entity, renderer, Kit, donor model/texture and entity hook source integration
- [ ] Exact-HEAD GitHub Actions validation of Plushie/Kit follow-up
- [ ] JAR/resource verification
- [ ] Dedicated-server startup
- [ ] Client model bake/rendering
- [ ] In-world AI, interaction, breeding and visual acceptance
