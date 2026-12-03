# UP3 Animation Lab — standalone debug project specification

Status: specification ready; separate GitHub repository not yet provisioned.  
Target: Minecraft 1.20.1 / Forge 47.x / Java 17  
Read-only source: Average Prehistory commit 34c67daacb9e93ccbd1aaceec12a53b13e608fda  
Species: Triceratops first, Tyrannosaurus second

## Purpose

Create a separate development-only Forge project where the developer can manually preview every authored Triceratops and Tyrannosaurus animation without adding experimental behavior to UP3. It is an inspection tool, not a gameplay port. It makes every clip visible and controllable so the developer can decide its intended use.

## Hard boundaries

- The lab must live in its own GitHub repository, separate from UNUSUAL-PREHOSTORY.
- Do not put temporary viewer code, debug commands, keybinds or debug entities into UP3 main.
- Use only the pinned AP source commit above for models, animation definitions and texture assets.
- Preserve all 40 definitions and every keyframe. No pruning based on current model-call counts.
- No survival spawning, natural spawn rules, items, recipes, fossils, eggs or gameplay AI are needed.
- Do not edit original-mods. The donor is read-only.
- Keep the project on Minecraft 1.20.1 / Forge 47.x / Java 17.

## Viewer requirements

### Models and camera

- Switch between Triceratops and Tyrannosaurus.
- Render original donor model geometry and matching body atlas.
- For Tyrannosaurus, support source renderer body/enraged texture variants and eye layer where applicable.
- Neutral background, floor/grid and useful lighting.
- Camera orbit, zoom and reset.
- Optional bone/part labels and hierarchy inspector so animation tracks can be mapped to model parts.

### Animation controls

- List every definition, grouped by source animation class.
- Show exact constant name, source class and authored duration.
- Play, pause, stop and reset to time zero.
- Adjust playback speed and loop mode.
- Scrub a timeline and step through time in small increments.
- Replay without restarting Minecraft.
- Mark static transforms such as BABY_TRANSFORM separately from timed clips.
- Show target model parts/bones from animation channels where practical.
- Preview clips directly even if the donor entity/model never invokes them.

### Decision notes

For every clip, maintain a decision record:
- intended role/state (developer decides);
- candidate trigger/context;
- conflicts or overlap with other clips;
- whether it layers with locomotion or plays exclusively;
- visual issues or odd bone movement;
- final decision: use, combine, reserve or reject with an explicit reason.

Do not convert a hypothesis into AI/gameplay code until the developer approves the meaning and trigger.

## Complete preview inventory

There are 40 authored definitions: 16 Triceratops and 24 Tyrannosaurus. "Model-connected" means the active model's setupAnim references a definition. "Not model-connected yet" is only a wiring fact, not a judgement about usefulness.

### Triceratops — 16 definitions

Source classes:
- TriceratopsAnimations.java — 11 definitions.
- TriceratopsAttackAnimations.java — 5 definitions.

Currently referenced by the active model:
- BABY_TRANSFORM
- IDLE
- WALK
- SWIM

Present in source but not currently referenced by TriceratopsModel.setupAnim:
- SHAKE_BLEND
- GRAZE_BLEND
- CHATTER_BLEND
- SIT_START
- SIT
- SIT_END
- RUN
- ATTACK_STOMP
- WARN_BLEND
- CHARGE
- SWIPE_LEFT_BLEND
- SWIPE_RIGHT_BLEND

Triceratops.registerGoals does not register a melee/attack goal. Do not infer that attack-named clips already have a matching combat state machine. The lab exists so the developer can inspect the poses and decide their application.

### Tyrannosaurus — 24 definitions

Source classes:
- TyrannosaurusAnimations.java — 7 definitions.
- TyrannosaurusAttackAnimations.java — 12 definitions.
- TyrannosaurusIdleAnimations.java — 5 definitions.

Currently referenced by the active model:
- BABY_TRANSFORM
- IDLE
- WALK
- SWIM
- KNOCKOUT_START
- KNOCKOUT
- KNOCKOUT_END
- BITE_BLEND1
- BITE_BLEND2
- MAUL_START
- STOMP_RIGHT
- STOMP_LEFT
- CHARGE_MAUL
- MAUL_END
- TACKLE_STANDALONE
- MAUL_FAIL
- SIT_START
- SIT
- SIT_END
- ROAR_BLEND

Present in source but not currently referenced by TyrannosaurusModel.setupAnim:
- HOLD_START_BLEND
- HOLD_BLEND
- HOLD_END_BLEND
- SHAKE_BLEND

Tyrannosaurus has active attack/maul goals and a held-target lifecycle. The HOLD definitions are important candidates for preview against that lifecycle, but exact playback timing/transitions still need proof. SHAKE_BLEND is retained for independent inspection.

## Source files to inspect/copy

- client/animations/triceratops/TriceratopsAnimations.java
- client/animations/triceratops/TriceratopsAttackAnimations.java
- client/models/entity/TriceratopsModel.java
- client/renderer/TriceratopsRenderer.java
- client/animations/tyrannosaurus/TyrannosaurusAnimations.java
- client/animations/tyrannosaurus/TyrannosaurusAttackAnimations.java
- client/animations/tyrannosaurus/TyrannosaurusIdleAnimations.java
- client/models/entity/TyrannosaurusModel.java
- client/renderer/TyrannosaurusRenderer.java
- client/renderer/layer/TyrannosaurusEyesLayer.java
- client/renderer/layer/TyrannosaurusHeldMobLayer.java
- client/renderer/layer/TyrannosaurusRiderLayer.java

Copy only exact source assets and minimal model/renderer dependencies. Track copied files in a source-lock manifest.

## Suggested controls

A compact in-game screen is preferred over many hardcoded keybinds:
- creature selector;
- animation selector;
- play/pause/stop/reset;
- loop toggle and speed selector;
- timeline scrubber and time-step controls;
- camera orbit/zoom/reset;
- bone hierarchy toggle;
- body/eye/emissive layer toggles where applicable.

Optional export: screenshot sequence or short preview clip with animation name and playback speed.

## Acceptance criteria

1. All 40 definitions appear in the selector.
2. Every clip can be played directly without normal AI.
3. Both models and exact atlases render correctly.
4. Speed, pause, reset, timeline and camera controls work.
5. One clip does not permanently alter the next clip's starting pose.
6. Switching model/clip resets the relevant state cleanly.
7. Source lock identifies exact AP commit and asset hashes.

## Repository provisioning note

The connected GitHub toolset in this session can inspect repositories and write files/commits to existing repositories, but it does not expose a create-repository operation. No authenticated GitHub CLI is available locally. Therefore this specification is committed to UP3 documentation, but the separate remote repository itself has not been created or populated. Do not pretend otherwise and do not place the lab inside UP3 as a substitute. Once an empty repository exists, populate it from this specification and the pinned AP source.
