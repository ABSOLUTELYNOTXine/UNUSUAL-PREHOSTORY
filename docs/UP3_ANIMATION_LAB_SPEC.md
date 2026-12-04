# Model Animation Lab — standalone viewer specification

Status: requirements updated; standalone Forge project not yet provisioned.
Target: Minecraft 1.20.1 / Forge 47.x / Java 17.
Purpose: a reusable in-game laboratory for importing, spawning and previewing models, textures and animations without writing a dedicated Java entity for every asset set.

## Project boundary

- The viewer is a separate Forge mod and a separate project/repository.
- Do not add viewer entities, debug commands, keybinds, renderers or experimental UI code to UNUSUAL-PREHOSTORY main.
- The viewer can be installed alongside UP3 and other Forge 1.20.1 mods.
- Imported files remain external to the JAR so they can be replaced without rebuilding the viewer.
- The viewer is an inspection tool. Imported preview entities have no gameplay AI, combat, health logic or natural spawning.

## User-facing import folder

The mod creates this directory automatically on first launch:

```text
.minecraft/
└── config/
    └── ModelAnimationLab/
        └── packs/
            ├── Velociraptor/
            │   ├── model/
            │   │   └── velociraptor.geo.json
            │   ├── texture/
            │   │   ├── normal.png
            │   │   └── spotted.png
            │   └── animations/
            │       └── velociraptor.animation.json
            └── Triceratops/
                ├── model/
                ├── texture/
                └── animations/
```

Each immediate child directory under `packs/` is one import pack. The user only needs to create the three subfolders and copy the source files into them.

### Automatic discovery and combination

- `model/`: discover model geometry JSON files.
- `texture/`: discover PNG textures and expose them as selectable skins/atlases.
- `animations/`: read every supported animation JSON file and merge its named clips into one animation list.
- The pack directory name becomes the pack name shown in the UI.
- The loader links animations to the selected model by bone names. Texture dimensions and UV data come from the model file.
- Files do not need identical filenames. The pack folder is the grouping boundary.
- Duplicate animation identifiers, missing textures, malformed JSON and references to unknown bones must be reported in the UI rather than silently ignored.
- A Reload button rescans the folder and replaces the selected pack data without restarting Minecraft. The first implementation may reload on demand; automatic filesystem watching is optional.

## Initial supported format

MVP input:
- Blockbench Bedrock geometry JSON (`*.geo.json`, Bedrock `minecraft:geometry` structure).
- Blockbench Bedrock animation JSON (`*.animation.json`, Bedrock `animations` structure).
- PNG textures.

The first implementation must parse geometry, bones, pivots, cube dimensions, UVs, animation channels, keyframes, animation length and loop settings. The parser must preserve authored data and must not invent missing animations.

GeckoLib-specific JSON variants, Java model classes and other formats are separate format adapters, not assumed to work automatically. In particular, arbitrary `.java` source cannot be dynamically loaded and executed as a model. AP Triceratops/Tyrannosaurus Java model and animation classes therefore need a dedicated adapter or an explicit conversion path.

## Main interface

The main screen contains:
- imported pack selector;
- model selector when a pack contains multiple geometry files;
- texture/skin selector;
- animation selector populated from every discovered animation file;
- preview viewport;
- Play, Pause, Stop and Reset;
- Loop / Once mode;
- playback speed;
- timeline scrubber and small time-step controls;
- Reload Files;
- Spawn Preview and Remove Preview;
- camera orbit, zoom and reset;
- optional bone hierarchy and pivot display.

The UI should show which model, texture and animation file supplied the currently selected content. Parse errors should identify the pack and filename.

## Preview behavior

- A selected pack can be previewed in the lab screen and spawned as a local test entity in the world.
- Preview entities are client-side inspection objects; they do not have AI, health, combat, drops, breeding, persistence or natural spawn rules.
- Selecting a new pack or animation resets the previous pose cleanly.
- One animation must not leave bone transforms behind when the next animation starts.
- Multiple animation clips may be layered only when the user explicitly enables that behavior; default playback is one selected clip at a time.
- Camera controls must allow orbiting and zooming around the whole model.

## Animation Lab content validation

The AP Triceratops/Tyrannosaurus inspection remains a required use case, but not a reason to hard-code those two species into the generic importer.

Retain all 40 authored AP definitions from pinned commit `34c67daacb9e93ccbd1aaceec12a53b13e608fda`: 16 Triceratops and 24 Tyrannosaurus. No animation may be deleted because it is not currently wired by the donor model. Since these assets are Java-defined, they must be supplied through a dedicated Java adapter or a verified conversion; Bedrock JSON support alone does not satisfy this AP-specific acceptance case.

### Triceratops — 16 definitions

Currently referenced by the active model:
- `BABY_TRANSFORM`
- `IDLE`
- `WALK`
- `SWIM`

Present in source but not currently referenced by `TriceratopsModel.setupAnim`:
- `SHAKE_BLEND`
- `GRAZE_BLEND`
- `CHATTER_BLEND`
- `SIT_START`
- `SIT`
- `SIT_END`
- `RUN`
- `ATTACK_STOMP`
- `WARN_BLEND`
- `CHARGE`
- `SWIPE_LEFT_BLEND`
- `SWIPE_RIGHT_BLEND`

### Tyrannosaurus — 24 definitions

Currently referenced by the active model:
- `BABY_TRANSFORM`
- `IDLE`
- `WALK`
- `SWIM`
- `KNOCKOUT_START`
- `KNOCKOUT`
- `KNOCKOUT_END`
- `BITE_BLEND1`
- `BITE_BLEND2`
- `MAUL_START`
- `STOMP_RIGHT`
- `STOMP_LEFT`
- `CHARGE_MAUL`
- `MAUL_END`
- `TACKLE_STANDALONE`
- `MAUL_FAIL`
- `SIT_START`
- `SIT`
- `SIT_END`
- `ROAR_BLEND`

Present in source but not currently referenced by `TyrannosaurusModel.setupAnim`:
- `HOLD_START_BLEND`
- `HOLD_BLEND`
- `HOLD_END_BLEND`
- `SHAKE_BLEND`

The viewer must not assign gameplay triggers to clips based only on their names. The developer decides their intended use after visual inspection.

## Development order

1. Create the standalone Forge 1.20.1 / Java 17 project and its config/packs directory.
2. Implement folder scanning, pack grouping and detailed validation.
3. Implement Bedrock geometry + PNG loading and a static 3D preview.
4. Implement Bedrock animation parsing and accurate playback controls.
5. Add local world preview spawn/remove.
6. Add bone hierarchy, pivot/keyframe inspection and live reload improvements.
7. Add format adapters as needed, including the AP Java animation adapter.

## Acceptance criteria

1. A user can create a pack by making `model/`, `texture/` and `animations/` folders and copying files into them.
2. The pack appears in the UI without manual registration or editing a Java class.
3. All compatible texture and animation files are discovered automatically.
4. The selected model renders with correct geometry, bone hierarchy and UV mapping.
5. Every supported animation can be played, paused, reset, looped, speed-adjusted and scrubbed.
6. A test entity can be spawned locally and removed without gameplay side effects.
7. Reloading changed files does not require restarting Minecraft.
8. Invalid files produce actionable errors and do not crash the game.
9. All 40 AP clips remain preserved and can be reviewed once the Java adapter/conversion path is implemented.
10. CI compiles the exact source commit on a GitHub-hosted Windows runner with Java 17.

## Provisioning limitation

The available connected GitHub actions can read and write to existing repositories but do not expose repository creation. The project must remain separate from UP3 main; do not substitute a folder in the UP3 runtime source tree for the standalone mod.
