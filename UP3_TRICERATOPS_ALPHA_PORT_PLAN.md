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

The Triceratops entity, model, renderer and combat adaptation remain on the shared `port/tyrannosaurus-ap` branch with Tyrannosaurus. Current combat/control behavior after the latest corrections:

- **Tame commands:** use the shared base cycle `0 → 1 → 2 → 0`. Command 0 is Wandering, command 1 is Staying/Sitting, command 2 is Following. The old Triceratops-specific `interactTameCommands` override was removed because it inverted the base command semantics. `isFollowingOwner()` and `TriceratopsFollowOwnerGoal` both use command 2. The shared base command implementation sets `orderedToSit` only for command 1, activating `SitWhenOrderedToGoal`. The custom `TriceratopsWanderGoal` is available for untamed mobs and tamed command 0 only, preventing random stroll from taking the movement slot while the owner has selected Staying or Following. The follow goal is registered at priority 3 and wander at priority 4. This fix is currently Triceratops-only; mirror the same verified semantics to Tyrannosaurus during the later shared-control work.
- **Left/right swipes:** both AP clips are 1.0 second long and play at `1.6x` (the previous `1.8x` speed reduced by `0.2x`). The `0.45`-second animation-time impact point resolves at server tick 6; the swipe state clears after 13 ticks. At attack start the Triceratops calls the same `PACHYRHINOSAURUS_ATTACK` event as Pachyrhinosaurus; after a successful hit it calls `PACHYRHINOSAURUS_HEADBUTT`, matching the donor's hitbox sound condition.
- **Ram warning:** entering attack state 23 sets `CHARGE_WINDUP=true` and stops navigation/horizontal motion. `TriceratopsAttackGoal.requiresUpdateEveryTick()` makes its warning timer advance once per actual server tick, so `WARN_BLEND` plays at `1.0x` for exactly 80 game ticks (4.0 seconds), not 80 goal-selector updates across 8 seconds. The original living target is retained through the warning even if the target selector temporarily clears the entity's current target. At warning tick 80, the goal compares the target's distance with the existing `FOLLOW_RANGE` attribute (32 blocks). If the target is farther away, it clears the target and attack state, cancels the ram and returns to wandering. If the target remains within range, it restores that target, locks the charge direction and starts `CHARGE`. The model's synced attack animation state is active for the entire warning.
- **Ram start and movement:** on tick 80 the goal clears the warning flag, sets running, faces and locks the current target direction, and begins `CHARGE`, movement and the first ram hitbox check in that same goal update. The charge now commands MoveControl toward a point ahead at a nonzero speed and sets forward movement input; it no longer sends a zero-speed movement target at the Triceratops's current position. The active ram window is ticks 80 through 95 and ends on tick 96. Its 0.5-second looping `CHARGE` clip at `1.25x` completes two cycles across the 16-tick ram. Warning vocal cues remain at ticks 3 and 26; the stomp/step cues remain at ticks 10 and 33.
- The Triceratops swipe hitbox remains expanded by an additional 0.5 block on each AABB axis. Ram movement now uses a forward MoveControl target at 2.6x the running movement attribute and maintains forward input through the 16-tick ram. It no longer sets a zero-speed target at the entity's current position. Its hitbox is checked every active ram tick. There is no per-target cooldown, so a target inside the ram hitbox can still be damaged repeatedly; compare that behavior with the exact Alpha donor before changing it. The Pachyrhinosaurus headbutt impact sound plays on the first successful ram hit in each charge, avoiding sound spam from repeated contact ticks.
- The Triceratops ambient sound `TRICERATOPS_IDLE` randomly selects among `triceratops_idle_0`, `triceratops_idle_1` and `triceratops_idle_2`. The separate `TRICERATOPS_CHATTER` event also has three random variants and is triggered by the roaming idle-state goal. Hurt and death events each have two variants; the warning event has three.
- `ATTACK_STOMP` remains an authored but unwired clip. Do not add a gameplay trigger without the developer specifying its intended use.
- The Triceratops-specific move control still suppresses path-driven body yaw changes during attack states 21–23. The body rotation control aligns client body/head yaw with the synced entity yaw in combat. The base running-speed behavior remains 0.34 while `isRunning()` and 0.15 otherwise.
- This does not establish complete Alpha parity. Goal/target-goal priorities, target filtering, helper dependencies, complete sound behavior, animation start synchronization, repeated ram hits and the live-world sequence still require verification. CI validates compilation and resource integrity, not in-game behavior.

## Known source-state note

As of this plan's creation, the UP3 `main` branch contains the existing Triceratops/Tyrannosaurus animation-audit document and `assets/unusual_prehistory/textures/item/triceratops_egg.png`; the Tyrannosaurus AP working branch has no Triceratops entity source files. Treat the item PNG as an existing asset to preserve, not evidence that the Trike is already implemented.
