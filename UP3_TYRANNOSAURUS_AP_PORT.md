# UP3 Tyrannosaurus AP Port

Status: source integration assembled on a dedicated branch; **not yet build- or runtime-verified**.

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
