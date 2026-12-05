# UP3 Triceratops (Trike) — Alpha AI Port Plan

Date: 2026-12-05
Status: implementation in progress; this document remains the fidelity plan and does not itself implement code. Triceratops source is now present on the shared `port/tyrannosaurus-ap` branch, but full Alpha parity is not yet accepted.

## Goal

Port the Triceratops ("Trike") into UP3 for Forge 1.20.1 with its gameplay AI taken in full from the Alpha implementation in the user's designated `UP-old` source. Bring across that same Alpha version's sound assets and sound-event behavior. Keep the current/new Trike model, rig, textures and animation work as the visual target unless the developer explicitly changes that requirement.

This is a fidelity port, not a redesign. The result must behave like the chosen Alpha donor while using UP3's registries, networking, entity base classes and resource layout. No bonus mechanics, speculative AI, placeholder assets, or unrelated refactors.

## Source of truth and donor boundaries

### AI and sounds

- User-designated donor repository: [ABSOLUTELYNOTXine/UP-old](https://github.com/ABSOLUTELYNOTXine/UP-old).
- The repository's default `main` branch currently contains `Unusual-Prehistory-main-final.zip` (blob SHA `4dddf59c7fc47e0984907959db62ac294f884e0b`). Branch `build/up-old-test` points at the same archive.
- The required donor is the **Alpha Triceratops implementation inside the supplied UP-old source**, as specifically requested by the developer. At implementation start, inspect the archive and record the exact internal folder, class paths and snapshot/version that contain Alpha. Do not silently substitute the current AP Triceratops, the Tyrannosaurus AI, or an arbitrary later Triceratops implementation if the Alpha source is present.
- Before editing UP3, build a donor inventory: main entity class; every goal and target-goal class; any custom navigation/control/path logic; helper classes; state fields and synced data; NBT fields; damage/attack logic; tame/owner/command behavior; and every referenced sound event/file. Follow imports and method calls until the complete dependency set is known.
- Copy behavior as a complete connected system. Do not copy only `registerGoals()` while leaving its custom goals, target logic, controls, navigation or tick/state transitions behind.
- Adapt only what Forge 1.20.1 / UP3 requires: package names, registry references, event-bus registration, networking entry points, shared base-class APIs, pose/state enums and resource identifiers. Record each adaptation and keep its runtime behavior equivalent to Alpha. Do not rewrite the AI to resemble another UP3 animal.

### Important separate AP animation audit

The existing `UP3_TRICERATOPS_TYRANNOSAURUS_ANIMATION_AUDIT.md` is a read-only inventory of the pinned AP donor at commit `34c67daacb9e93ccbd1aaceec12a53b13e608fda`. It is **not** the Alpha AI source and must not be mistaken for it.

That audit records 16 AP Triceratops animation definitions:
- `TriceratopsAnimations.java`: 11 definitions.
- `TriceratopsAttackAnimations.java`: 5 definitions.
- The audited AP entity registers Float, FollowParent, WaterAvoidingRandomStroll, LookAtPlayer, RandomLookAround and HurtByTarget. It does not register a melee/attack goal.
- The current UP3 `TriceratopsModel.setupAnim` wires 15 of the 16 retained definitions: `BABY_TRANSFORM`, `IDLE`, `WALK`, `SWIM`, `SHAKE_BLEND`, `GRAZE_BLEND`, `CHATTER_BLEND`, `SIT_START`, `SIT`, `SIT_END`, `RUN`, `WARN_BLEND`, `CHARGE`, `SWIPE_LEFT_BLEND` and `SWIPE_RIGHT_BLEND`. `ATTACK_STOMP` is the one authored definition not wired to a model state or attack-goal trigger; leave it preserved and untriggered until its intended gameplay use is specified.

Keep this inventory as a useful visual/reference audit only. It does not override the instruction to take the gameplay AI from Alpha. Preserve authored animation definitions; do not delete clips because they are not currently called. Before wiring unused clips, preview them in the Animation Lab and have the developer choose their purpose and trigger. Do not invent an attack merely because an animation name looks like an attack.

## Detailed implementation order

### 1. Freeze and inventory the donor

1. Open the UP-old archive and locate the exact Alpha Triceratops source; record its internal path and version.
2. Locate all Triceratops-related Java, assets, sounds, model/animation files, data files and registrations.
3. Trace all custom dependencies recursively. For each donor class, note whether it can be copied unchanged or needs a narrow UP3 API adapter.
4. Record donor behavior in a checklist before coding: goal priority/order, target selection, target exclusions, movement speed, follow ranges, attack timing/range/damage (if present), cooldowns, owner reactions, taming/commands, sit/ride/breed behavior, baby behavior and persistence. Only list features actually present in Alpha.
5. Record every original sound event, OGG path, volume/pitch/weight and the exact action/state that triggers it.

**Gate:** no gameplay code is ported until the Alpha implementation and its complete dependency set are identified. No guessing based on the AP animation audit.

### 2. Establish the UP3 target without disturbing existing assets

1. Use the UP3 namespace and the registered entity ID `unusual_prehistory:triceratops` for the new UP3 creature, after confirming the intended registry ID against the active branch.
2. Keep the existing `assets/unusual_prehistory/textures/item/triceratops_egg.png`; inspect it and its actual consumers before changing anything. Do not overwrite it with an invented or donor-incompatible image.
3. Inspect the current/new Trike model, rig, renderer and animation files. Keep them as the visual target; do not replace them with the Alpha model merely because Alpha is the AI donor.
4. Add only the registry and resource entries required for the Trike: entity type, attributes, client renderer/model-layer registration, spawn egg and any specifically required fossil/egg content.
5. Keep the implementation scoped to Triceratops. Do not refactor shared UP3 entity systems or modify unrelated species.

### 3. Port the complete Alpha AI

1. Port the Alpha entity's AI-related state fields and synchronized data first, including any cooldowns, attack flags, owner/command state and animation state actually used by the donor.
2. Port the goal selector in the same priorities and order as Alpha.
3. Port the target selector and every custom target goal; preserve the donor's owner-defense/owner-attack logic if present.
4. Port referenced custom goals, navigation, movement controls, body/look controls and helper classes. Preserve their logic rather than replacing them with vanilla approximations.
5. Port all donor methods that support those systems: tick/AI step, travel, movement restrictions, target filtering, damage and attack execution, state transitions, interaction hooks, save/load and any custom synched-data handling.
6. Check every hard-coded type/tag/item reference from Alpha. Map it to an existing UP3 equivalent only when the meaning is the same. If no equivalent exists, document the dependency and stop rather than creating an unrelated substitute.
7. Preserve Alpha goal timing, distances, cooldowns, attack hit windows, speed values, target conditions and priority order. Changes should be limited to APIs that differ between the two codebases.
8. Compare the ported source against Alpha after package/import/registry normalization. Produce a short parity report listing every nontrivial difference and why it is required.

**Do not assume Triceratops needs a melee goal.** The AP donor audit says the AP version has no melee/attack goal, while the requested gameplay source is Alpha. The Alpha source decides whether an attack goal exists and how it works.

### 4. Port Alpha sounds exactly

1. Copy the exact OGG files used by Alpha. Preserve file contents and filenames; do not re-encode, replace or synthesize sounds.
2. Recreate only the corresponding sound-event definitions in the UP3 namespace, following UP3's existing sound registry convention. Do not bulk-copy a donor `sounds.json` if it would overwrite or duplicate UP3 events.
3. Port the sound registration and connect each event to the same trigger that Alpha uses.
4. Preserve donor volume, pitch, randomization/weight and timing values.
5. Verify ambient, hurt, death, step and any vocalization/attack/movement events only where the Alpha source actually defines them.
6. Check that each Java sound reference has a registered event and each event resolves to a real OGG file. Avoid duplicate playback from both client and server paths.

### 5. Join AI states to the current Trike animations

1. Keep all existing authored animation definitions unless the developer explicitly requests deletion.
2. Confirm the current model's animation calls and the Alpha entity's state lifecycle before wiring triggers.
3. Map each real Alpha state to the matching animation only after previewing the clip. Do not infer timing or looping from the clip name.
4. Preserve the intended idle/walk/swim/baby behavior. The current UP3 model now wires run, warning, graze, chatter, sit, charge and both swipe clips to their existing states. `ATTACK_STOMP` remains intentionally untriggered because no corresponding approved AI state is defined.
5. Test state entry and exit, blends, interruption, locomotion transitions and client synchronization. An animation must stop when its gameplay state ends; no stale animation flags.

### 6. Items, fossil/egg and creative inventory

1. Keep the Trike content consistent with existing UP3 fossil/egg conventions.
2. Where the Trike requires a fossil lifecycle, use the UP3 item-to-transformer-to-egg flow; do not revive the old block-skull fossil system.
3. Egg behavior must follow the specified Trike design and the donor/UP3 conventions. Do not add bottles, drinks, incubation gadgets or any other invented mechanic.
4. Register spawn egg/fossil/egg items and their model, texture, loot/recipe/advancement data only when those items are part of the agreed Trike port.
5. Place each item in the correct existing creative tab/category. Add both `en_us` and `ru_ru` names for every new item, block, entity and effect.
6. Verify every model JSON texture reference against an existing PNG. No blank placeholder models or guessed filenames.

### 7. Build and resource verification

1. Use GitHub Actions on the GitHub-hosted `windows-2022` runner with Java 17 and Forge 1.20.1. Do not use local/WSL, self-hosted, Ubuntu or Linux runners.
2. Run the actual Forge data-generation task before packaging so checked-in generated resources cannot remain stale.
3. Run strict JSON/model/texture/sound reference validation.
4. Build the mod and inspect the distributable JAR, not just Gradle's compile result.
5. Verify the JAR contains the Triceratops entity resources, models, referenced textures, all copied OGG files, sound definitions, item models and both language files.
6. Verify that every registered Trike sound event resolves to a real file and every referenced model texture exists.
7. Upload only the distributable runtime JAR as the build artifact. Do not label an untested compile-only archive as a verified build.

### 8. In-game test checklist

- [ ] Client starts and loads the mod without registry, renderer, model-layer, texture or sound errors.
- [ ] Triceratops spawn egg creates the correct entity; adult and baby dimensions/attributes match the donor design.
- [ ] Idle, walking, turning, pathfinding around obstacles and any donor-specific movement modes behave correctly.
- [ ] Every Alpha goal activates under the same conditions and in the same priority order.
- [ ] Target acquisition, retaliation, target exclusions, ally/team handling and target loss/reacquisition match Alpha.
- [ ] If Alpha has attacks: verify attack range, damage, hit window, cooldown, knockback and interruption against multiple target types.
- [ ] If Alpha has owner/tame/command/sit/ride/breed behavior: test each behavior exactly as implemented in the donor; do not add absent features.
- [ ] All sounds play at the correct time and do not double-play or remain silent.
- [ ] Animation state transitions match the actual gameplay state; multiplayer clients receive the same state changes.
- [ ] Save, quit and reload preserve all donor-defined persistent state.
- [ ] No repeated expensive entity scans or per-tick allocations have been introduced beyond the donor implementation.

## Definition of done

The port is ready to hand over only when:

- The AI has been copied from the exact Alpha Triceratops source with all required dependencies, and differences are documented.
- The Alpha sound files and event behavior are present and verified.
- The current Trike model/rig/visual assets have not been replaced accidentally.
- No unrequested gameplay mechanics or unrelated refactors were added.
- Strict resource validation and the distributable-JAR checks pass on `windows-2022`.
- The in-game checklist has been run, with any remaining unverified behavior clearly listed.

## Current implementation note — 2026-12-05

The Triceratops entity, model, renderer and combat adaptation remain on the same `port/tyrannosaurus-ap` branch as Tyrannosaurus. Do not create a separate Triceratops branch.

The latest source correction addresses the observed timing/facing failures and restores the donor running-speed switch:

- Both AP swipe clips are 1.0 second long. The developer selected animation time `0.55` seconds as the impact point for both left and right swipes. UP3 now uses a shared playback speed of `1.8333333x`; six game ticks advance the client animation to 550 ms, and the server applies direct damage plus `PACHYRHINOSAURUS_ATTACK` on that same tick 6. The clip reaches its end at approximately 10.91 game ticks, and the attack state clears on tick 11. The sound uses the Pachyrhinosaurus `attack1`/`attack2` variants.
- The 4.0-second `WARN_BLEND` is played at 1.75x and takes approximately 45.7 game ticks. A synchronized `CHARGE_WINDUP` flag keeps this clip active through the warning phase, then switches to the looping `CHARGE` clip at tick 46.
- The horizontal ram vector and yaw are sampled once at tick 46. The 16-tick ram movement/hitbox window is ticks 46–61 and ends at tick 62. The 46-tick `WARN_BLEND` phase is stationary: navigation and horizontal movement are stopped immediately when the charge begins and remain stopped through tick 45. The Triceratops keeps turning toward the target during this time, matching the intended standing wind-up. On tick 46 it locks the current target direction and begins the ram. After the vector is locked, the goal no longer faces the target; it reapplies the stored yaw and uses the stored vector for movement and the forward hitbox.
- Locomotion layering applies only to the ordinary swipe states (21/22): WALK/RUN remains underneath the swipe clip so the Triceratops can keep walking or running through a normal strike. Charge state 23 is excluded from that overlay. During `WARN_BLEND` the animal stands still and pivots toward the target; once the direction locks at tick 46, the `CHARGE` clip controls the running gait by itself. The `CHARGE` clip is 0.5 seconds and the physical ram lasts 16 ticks; it plays at 1.25x, making each animation cycle 8 ticks and producing exactly two cycles per ram.
- The Triceratops swipe hitbox expands by an additional 0.5 block on each AABB axis. Its damage amount and hitbox dimensions are unchanged; the impact is now explicitly aligned to clip time 0.55 seconds / server tick 6.
- A Triceratops-specific `TriceratopsMoveControl` suppresses navigation-driven body yaw changes for attack states 21–23. This prevents the common `PrehistoricMoveControl` from turning the animal toward a pathfinding waypoint during a swipe or ram while retaining normal movement/jump handling. During the locked ram phase the goal also replaces stale wanted movement coordinates with the current position.
- `TriceratopsBodyRotationControl` aligns the client body/head yaw to the synced entity yaw during combat states.
- Alpha's running-speed behavior is restored: the base movement speed is 0.34 while `isRunning()` is true and 0.15 otherwise.
- Alpha's warning sound timeline cues at 0.25, 0.875, 2.25 and 2.875 seconds are mapped through the AP warning playback multiplier at ticks 3, 10, 26 and 33. The stomp cue currently uses the existing UP3 Majungasaurus-step sound event because the Alpha animation references `triceratops_warn_stomp`, but the donor `sounds.json` does not define that sound event or a matching OGG.

The AP timing conversion is specific to the current visual clips and playback multipliers. Timing audit: the 4.0-second `WARN_BLEND` at 1.75x spans approximately 45.71 ticks, matching the 46-tick wind-up; the authored warning/step cues map to ticks 3, 10, 26 and 33. The 0.5-second looping `CHARGE` at 1.25x takes 8 ticks per cycle, matching two loops over the 16-tick ram window. The swipe impact is 550 ms at tick 6 with the new 1.8333333x speed. One behavior remains to verify against the Alpha donor: the ram hitbox is invoked every tick from 46 through 61 and has no per-target cooldown, so a target remaining inside the hitbox may receive repeated hits. `ATTACK_STOMP` is also still an authored but unwired clip; no AI trigger has been added. The no-rotation-after-lock behavior is an explicit developer-requested rule for the active ram phase.

This does not mean full Alpha parity is complete. Goal/target-goal priorities, target filtering, helper dependencies, unused stomp sound reference, synchronized animation start and the live-world attack sequence still require verification. The latest `latest(4).log` and `debug(2).log` contain no Triceratops attack-state or animation-tick instrumentation: they confirm that the player was slain by Triceratops, but they cannot independently measure the reported pause. The developer clarified the intended distinction after the prior build: the charge warning must be stationary while the Triceratops turns to track the target; locomotion overlay is wanted only for the ordinary swipe. The current source stops navigation and horizontal movement throughout the 46-tick warning while turning toward the target, and limits WALK/RUN layering to swipe states 21/22. The `CHARGE` animation alone drives the ram gait after direction lock. This source correction still needs in-game acceptance. The logs also show a separate Paleopedia error in the Leedsichthys entry (`Malformed item ID`) and numerous unknown recipe-category warnings; these are unrelated to Triceratops combat timing. CI can check code/resource integrity and compilation; it cannot confirm the mob's in-game appearance or combat behavior.

## Known source-state note

As of this plan's creation, the UP3 `main` branch contains the existing Triceratops/Tyrannosaurus animation-audit document and `assets/unusual_prehistory/textures/item/triceratops_egg.png`; the Tyrannosaurus AP working branch has no Triceratops entity source files. Treat the item PNG as an existing asset to preserve, not evidence that the Trike is already implemented.
