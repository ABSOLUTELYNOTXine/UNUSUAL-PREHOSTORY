**DROMAEOSAURUS COLOR VARIANTS RESTORED — 2026-12-06:** The complete 64x64 model and yellow texture remain from the approved `old-future-stuff` donor. That donor contains no red or green maps, so red and green atlases were derived from its exact yellow UV map by hue-shifting the yellow/gold body pixels while preserving alpha, pixel layout and shading. The variant registry now has yellow/default, red and green entries at equal weight; the renderer uses `entity.getVariantTexture()` and offspring inherit a parent's variant. No model UVs, animations, AI or sounds were changed.

**TYRANNOSAURUS SHAKE-OFF REVISION — 2026-12-06:** The ambient shake no longer reuses the generic `IDLE_STATE`; it has its own synchronized `SHAKING_OFF` flag. The goal claims MOVE and LOOK, starts only while standing and stationary, and does not re-check navigation/running state during the clip. It allows 105 ticks for the 4.5-second client animation plus a synchronization margin; only a real interruption such as combat, knockout, sitting, water or mounting can stop it early. The existing authored `SHAKE_BLEND` timeline and CATMULLROM interpolation are retained, while the overly large jaw/neck/head/body/dewlap movement is reduced to make the shake less exaggerated and less crooked.

# UP3 Tyrannosaurus AP Port

Status: integrated on a dedicated branch; Windows Forge build verified. In-game behavior still needs a client test.

## Source and scope

- Target: Forge 1.20.1, Java 17.
- Donor snapshot: `ABSOLUTELYNOTXine/UNUSUAL-PREHOSTORY`, branch `original-mods`, commit `34c67daacb9e93ccbd1aaceec12a53b13e608fda`, path `Average-Prehistory-main/`.
- Scope: Tyrannosaurus and only the Rex-specific gameplay/assets needed by it. No AP entry point, separate AP runtime dependency, or unrelated AP species/systems are imported.
- Resource and registry namespace remains `average_prehistory` for this AP content.

## Integrated code

- Original Tyrannosaurus entity, attack goal, maul goal, model, renderer and all three render layers.
- All 24 AP animation definitions retained across the original animation classes.
- AP states mapped to the central UP3 `UP3Poses` registry; no AP PoseMixin copied.
- Existing UP3 riding/network/screen-shake APIs reused.
- AP2 DeferredRegisters for entity, block, item, effect, sound, model layer and entity tags. Each registry is attached once to the existing UP3 mod bus.
- Attribute setup and client renderer/model-layer registration are wired through existing UP3 event classes.
- AP Forge event behavior carried into UP3: Tyrant Blade's 25% double-damage/bite sound effect and 200-tick Tyrant Rampage on a kill.
- AP rider camera offset retained at `3.5F`.
- Held-mob and rider render-block restoration is protected with `finally` blocks.

## Rex content

- Entity dimensions: `3.1 × 4.5`.
- Spawn egg, Tyrant Fossil, Tyrant Blade and Tyrant Crown.
- Placeable Tyrannosaurus egg block and item, using the UP3 `EggBlock` implementation with the AP incubation dimensions.
- AP Tyrant Rampage effect.
- All 9 OGG sound files and 5 AP sound event definitions.
- 5 entity textures, 4 egg-block textures, Tyrant item/effect textures and original AP item/block model JSON.
- Tyrant Blade crafting recipe and advancement, entity pickup tags, Rex knockout loot table and the UP3 transmogrification recipe for the egg.
- Creative placement: spawn egg with creature spawn eggs; Tyrant Fossil with fossils; placeable egg with egg blocks; Tyrant Blade and Tyrant Crown immediately after `DIRT_ON_A_STICK`.

AP generated JSON was moved into `src/main/resources` so the UP3 data-generation task does not delete checked-in AP data for which no AP datagen providers are registered.

## API adaptations

- `APEntities` → `AP2Entities`; APMobEffects/APSoundEvents/APEntityTags/APModelLayers → their AP2 scoped registries.
- `APPoses` → shared `UP3Poses`; AP unique states are already in UP3's central pose extension.
- `APMath` → existing `UP2Math`.
- `AveragePrehistory.modPrefix` → `AP2Resources.modPrefix`, preserving the `average_prehistory` namespace.
- Renderer registration, Forge event handling and client camera behavior are integrated into the existing UP3 subscriber classes.
- AP Tyrant blade tier uses the original AP item-tier implementation and values.

## Verification still required

1. Compile/build on the required GitHub-hosted `windows-2022` runner.
2. Confirm Forge registry bootstrap and dedicated-server startup.
3. Confirm spawn egg, egg block incubation/hatching, fossil/recipe, and item models.
4. Client smoke test: model-layer baking, all textures, animation state transitions, bite/maul/tackle/stomp, knockout/revive, held target, rider controls/camera and render-block cleanup.
5. Verify the Tyrant Blade hit/death effects and sound event playback.

The local build attempt could not run because this environment could not resolve `github.com`. No successful build is claimed.


## Follow-up audit and fixes

- Same-species combat: Tyrannosaurus instances no longer inherit the same-owner tame-alliance exclusion against each other. Explicit shared scoreboard teams remain allied; all other alliance behavior is unchanged.
- Localization: added `ru_ru.json` entries for the Tyrannosaurus, its spawn egg, fossil, blade, crown, placeable egg, effect and sound subtitles.
- Animation parity audit: all 24 animation definitions across the three AP animation classes match the pinned donor after package/import normalization. Attack and maul goal logic also matches the donor; the model's only pose reference adaptation is APPoses to UP3Poses.
- Asset audit: every Tyrannosaurus item has its item model and translation key, and all textures referenced by the Tyrannosaurus item models are present in the built JAR. No missing Tyrannosaurus texture reference was found in the archive.
- Runtime verification still required: confirm two wild/tamed Rexes can damage one another in-game, and visually inspect item rendering, model layers and every animation transition. The CI compile gate cannot replace this client test.
- Renderer resource audit: corrected the validator to resolve `modPrefix()` through its imported resource helper and the helper's `MOD_ID`. `AP2Resources` resolves to `average_prehistory`, so the existing three Rex body textures are checked under their actual namespace instead of being falsely reported under `unusual_prehistory`.


## UP2 test-log findings (5 Dec 2026)

- The supplied UP2 log has no Tyrannosaurus crash or missing Rex texture/model report. The repeated "First entity set..." chat messages are from the external target-test helper; the log itself does not record a Rex-vs-Rex damage exchange.
- It does report an invalid `average_prehistory:triceratops` reference in `tyrannosaurus_cant_pick_up`. Removed that obsolete species reference; kept the existing Tyrannosaurus self-exclusion and optional external targets.
- It reports 41 absent `unusual_prehistory` item model JSONs plus stale `tar` and `cotylorhynchus_egg` blockstate variants. Those item models are already declared by the UP3 data providers, but the Rex PR compile workflow only ran `build`, so it packaged the stale committed `src/generated/resources` snapshot. The Rex CI now runs `runData` before packaging and verifies the affected model IDs and their English translation keys in the distributable JAR.
- The log's unrelated missing references/recipe/advancement errors (for example other species tags and old transmogrification recipes) are recorded separately from the Rex changes and have not been silently rewritten as part of this port.

## Current verification boundary

The three AP animation definition classes (24 definitions total), Tyrannosaurus attack goal, maul goal and entity logic were compared with the pinned AP donor. Animation definitions and both goal classes are byte-for-byte identical after package/import normalization; the model differs only by mapping the donor pose enum to UP3's pose enum. Runtime visual parity and Rex-vs-Rex combat still require an in-game check.


## UP3 combat and Triceratops egg fixes (6 Dec 2026)

- Tyrannosaurus knockout: `AttackGoal.stop()` preserves the `KNOCKOUT`/`REVIVE` pose and no longer forces `STANDING` while the Rex is knocked out. This lets the full fall animation play before the persistent knocked-out state takes over.
- Triceratops swipe timing: animation playback is now `1.0x` instead of `1.6x`; the swipe spans 20 entity ticks and has a 12-tick recovery before another swipe can start. The hit remains aligned to the original 0.45-second animation point.
- Triceratops egg: the throwable egg entity/item has been replaced by the AP-style placeable `average_prehistory:triceratops_egg` incubation block, targeting the UP3 Triceratops entity. Both AP egg blocks are included in `EXTRA_DATA_BLOCK_ENTITY` valid blocks.
- Triceratops fossil: added `average_prehistory:tri_horned_fossil`, its AP item model/texture and creative-tab entry. The Transmogrifier recipe converts it into the placeable egg in 2400 ticks.
- Egg blockstate, normal/cracked/very-cracked models, block/item textures and `en_us`/`ru_ru` translations are under `assets/average_prehistory`. The old Triceratops egg/fossil textures under `unusual_prehistory` were removed.
- The old `unusual_prehistory:triceratops_egg` throwable item and projectile entity registrations were removed; creative inventory now exposes the placeable AP block.

## Feeding particles and Dromaeosaurus atlas correction (6 Dec 2026)

- Tyrannosaurus knockout taming with an Enchanted Golden Apple now broadcasts entity event 10. The inherited PrehistoricMob event handler maps event 10 to UP2Particles.GOLDEN_HEART; event 9 was producing ordinary red hearts.
- Dromaeosaurus's model layer uses a 128×128 texture atlas, but the red, green and yellow variant PNGs were 64×64. The three variant PNGs were padded to 128×128 without resampling their original pixels, preserving the UV coordinate system used by the model.
- Dromaeosaurus keeps its dedicated sleeping atlas for the default/yellow appearance. Red and green variant entities retain their selected variant atlas while sleeping, avoiding the red/green-to-yellow switch. Runtime rendering still requires the developer's in-game confirmation.


## Player-controlled Rex, Triceratops riding removal and Dromaeosaurus UV (6 Dec 2026)

- Tyrannosaurus retains its existing player mount and attack animation/hit timing. Its body rotation control now uses the Triceratops movement-history smoothing constants and approach algorithm (10 position samples, 0.3 moving-body lag, 0.2 head lag, 0.05 still-body lag, 45/22.5-degree limits); knocked-out Rex still skips body rotation updates.
- Mounted bite key requests are no longer gated by the client-local `biteCooldown`. That field is assigned on both sides at attack completion but decremented only on the server, which permanently left the client-side copy nonzero after the first bite. The client may send key requests while the attack key is held; the server checks the existing 12/16-tick cooldown before accepting a new bite. Damage window and attack animation timing are unchanged.
- Triceratops' own saddle/riding implementation is removed, not blocked: the `SADDLED` synced-data field, accessors, saddle/shears interaction branches, mounting branch, saddle NBT read/write and saddle drop override are deleted. Its normal tame interaction, AI, animation, charge and combat code remain. The generic PrehistoricMob riding methods are shared by other creatures and were not changed.
- Dromaeosaurus red/green/yellow variant atlases are repacked at pixel level from the existing 64x64 UV layout to the current model's 128x128 face rectangles. All 27 current cuboids were compared against the old-future donor geometry; their exact dimensions and corresponding source/target face rectangles match, including the corrected right-arm forearm depth. No resampling, repainting, model UV changes, or changes to the 128x128 default/sleep atlas are made. Client appearance still needs the developer's in-game verification.

## Tyrannosaurus segmented tail physics (6 Dec 2026)

- Tyrannosaurus inherits the shared UP2 `PrehistoricMob` tail-yaw simulation. Its entity already updates the previous/current tail yaw each tick and exposes interpolated `getTailYaw(partialTicks)`; it did not need a new entity-side field or tick override.
- The Rex model now applies the existing three-segment UP2 model pattern used by Megalania and Mosasaurus. It blends each segment toward the interpolated tail yaw with `0.2F` smoothing and decreasing influence from base to tip: `0.35F`, `0.30F`, `0.25F`.
- The physics is applied after the existing animation poses, preserving the attack and idle animation definitions. Passenger behavior follows the shared base method, which returns zero tail yaw while mounted.
- Windows CI and in-game rendering/turning verification remain separate; the build does not prove the visual result in-game.

## Dromaeosaurus source reset (6 Dec 2026)

- Restored the full model from `original-mods` branch, `Unusual-Prehistory-2-old-future-stuff`, donor snapshot `0ab62883e51efbc4ed2438dbae7b395903bb338e`. Its original 64x64 UV layout and left/right eye parts are kept intact.
- Restored the matching donor animation definitions so the model's eye bones and all named body parts have their matching animation tracks. Only package paths, Forge distmarker imports and UP3 smooth-animation helper names are adapted.
- The renderer uses the donor's single `textures/entity/mob/dromaeosaurus/yellow.png` atlas. The previous `dromaeosaurus.png`, `dromaeosaurus_eepy.png`, red/green/yellow 128x128 atlases and red/green/yellow variant entries are removed. A single default variant maps to the original donor texture. The sleep pose closes the eye parts through the paired donor animation rather than swapping to a second recolored atlas.
- Dromaeosaurus entity AI, attributes, sounds, registration, spawn conditions and interaction logic remain the active UP3 implementation. Saved entities carrying legacy variant identifiers use the yellow donor atlas as the fallback.
- In-game checks remain required for standing, walking, running, sleeping and adult/baby model rendering.

## Triceratops sitting animation crossfade (6 Dec 2026)

- The three sitting states now use `SmoothAnimationState` with partial-tick blending. The sit loop fades out as sit-end fades in; the sit-start and sit loop crossfade as the 20-tick transition completes.
- The inherited idle state now uses `animateWhen` and the model's `animateIdleSmooth` method, allowing it to fade in/out instead of starting/stopping instantly.
- Sit animation definitions, 20-tick transition window, attack/charge AnimationState timing, combat logic and sound cues are unchanged. Attack and charge states were intentionally left on their original timing path so the swipe impact frame and charge window are not retimed.
- Confirm visually in-game: sit to idle, sit to walk/run, sit to attack, and return to sit.


## Tyrannosaurus ambient shake wiring (6 Dec 2026)

- `SHAKE_BLEND` is an ambient shake-off animation, not part of prey handling or the HOLD lifecycle.
- UP3 now selects it through a separate rare idle goal following the structure of Triceratops' `IdleStateGoal`; no Triceratops animation definitions or timing are reused.
- The 4.5-second clip runs for 90 ticks, only for an adult, stationary Rex in its standing state with no target/attack, riding, sitting, sleep, water or knockout state.
- The normal IDLE loop and look offsets are suppressed during the shake. The three `HOLD_*` definitions remain disconnected for later inspection against the held-mob lifecycle.
