# UP3 Developer Handbook

Last reconciled: 2026-12-03  
Repository: ABSOLUTELYNOTXine/UNUSUAL-PREHOSTORY  
Branch: main  
Target: Minecraft 1.20.1 / Forge 47.x / Java 17

This is the durable engineering guide for future contributors and AI sessions. AI_START_HERE.md remains the live status authority.

## 1. Read order

1. AI_START_HERE.md — current project state, source rules, priorities and latest build.
2. This handbook — stable knowledge and development basics.
3. UP3_NEXT_PRIORITY.md — approved work order.
4. UP3_PORT_STATUS.md and UP3_PROJECT_PROGRESS.md — roster and integration evidence.
5. UP3_RUNTIME_AUDIT_TASKS.md — open client/server/in-world checks.
6. The relevant species audit, then exact pinned source files.

Old migration journals and dated handoffs are historical records. If they contradict AI_START_HERE.md or the live source, do not follow them as current instructions.

## 2. Project contract

- Minecraft 1.20.1 / Forge 47.x / Java 17.
- Work only in this repository on main.
- GitHub Actions must use GitHub-hosted windows-2022 runners only. No Ubuntu/Linux, WSL, self-hosted runners or local runner infrastructure.
- Keep original-mods and all pinned source archives read-only.
- Preserve registry IDs, save compatibility, existing behavior and accepted content.
- No plushies anywhere in UP3: no plushie items, blocks, kits, hooks, interfaces, renderers, recipes, registrations, tags, models or textures.
- No unrelated refactors, silent feature drops or invented content.
- Internal names are navigation hints, not proof. A class named AttackGoal does not prove an attack occurs. Trace actual calls, state transitions and conditions.

## 3. Pinned source boundaries

**Forge target/template:** UP2 1.4.3 Forge 1.20.1, upstream commit 650280961b9d1c294bb5a2c1d210d977e0be5d09. It supplies the target platform, lifecycle, mappings and compatibility structure.

**Normal source for new UP2 creature ports:** read-only original-mods/Unusual-Prehistory-2-old-future-stuff/ pinned at dee4e3a02a5ef460f213090be8ae4e10f58b3f1e. Do not source missing pieces from old-main, another branch, a fork or an unpinned checkout.

**Historical old-main:** pinned subtree 534107f09cf3b3ade3b0a29057ef3a5b63389e69. This explains provenance for creatures already integrated from it. It is not a donor for new species.

**Scoped AP exception:** Average Prehistory in original-mods, pinned at 34c67daacb9e93ccbd1aaceec12a53b13e608fda. The only newly authorized species from this source are Triceratops, then Tyrannosaurus. This is not permission to merge AP wholesale or import other AP species, systems or effects.

## 4. Repository map

- src/main/java/.../registry — DeferredRegister collections, entity/item/block/sound/model-layer registration.
- src/main/java/.../entity — common entity behavior, attributes, synced data, AI goals and movement.
- src/main/java/.../entity/ai — reusable goals, navigation, look/move controls and species-specific controllers.
- src/main/java/.../client/models — baked model geometry and setupAnim animation routing.
- src/main/java/.../client/animations — animation definitions and keyframes.
- src/main/java/.../client/renderer — entity rendering, texture selection and special layers.
- src/main/java/.../events — common and client registration events.
- src/main/resources/assets — textures, sounds, language, models, blockstates and client resources.
- src/main/resources/data — recipes, loot, tags, advancements and datapack data.
- src/generated/resources — DataGen output. Fix the provider or registration when output is wrong; do not hand-edit generated output as a substitute.
- original-mods — read-only source archives.
- tools — source-parity, resource, model/texture, UV and packaged-JAR validators.
- .github/workflows — CI pipelines.

## 5. Forge and Minecraft basics

### Registration

Forge commonly uses DeferredRegister collections attached to the mod event bus. A class existing in src/main/java does not mean Minecraft knows about it. Follow the registry supplier and event-bus hookup. Entity types, attributes, items, blocks, sounds and model layers use different registries/events.

Do not casually rename registry identifiers. Registry IDs are saved into worlds, stacks, recipes and datapacks.

### Entity attributes and AI

Attributes such as max health, movement speed, attack damage, follow range and knockback resistance are values. They do not create behavior by themselves.

AI goals are scheduled through goalSelector and targetSelector. For every goal inspect priority/conflicts, canUse/canContinueToUse, start/tick/stop, target filters, line of sight, reach, navigation requests, path refresh timing, cooldowns, timers, synced state and cleanup.

HurtByTargetGoal normally selects an attacker. It does not automatically make an entity pursue or attack. Attack damage without an active goal or explicit call path may never be used autonomously. Trace inherited base classes as carefully as the species class.

Navigation creates/updates a path; a movement controller turns that path into movement. Bad pursuit may come from repeated path creation, turn limits, body rotation or switching between land and water controllers even when target selection is correct.

### Logical server, client and synced state

Gameplay decisions should normally run on the logical server. Model rendering, animation presentation and visual effects are client-side. If the client needs a server-owned state, inspect the entity's synced data or packet/state mechanism.

A Java field is not automatically synchronized. Keep client renderer/model imports out of common entity code. A successful compile does not prove dedicated-server startup or client model-layer bake.

### Models and animations

A Java model's createBodyLayer defines hierarchy, cuboids, UV offsets, mirror flags and atlas dimensions. The renderer selects the texture and bakes a registered ModelLayerLocation. The model's setupAnim decides which definitions receive animation states.

An AnimationDefinition may exist without being called by the active model. A model call may also do nothing if its AnimationState is never started. A complete audit follows: definition/keyframes; model call (animate, animateWalk, animateIdle, applyStatic, etc.); entity/goal/tick code that starts, stops or updates that state.

**Triceratops and Tyrannosaurus:** keep all 40 authored definitions. "Not currently referenced by the active model" describes wiring only. It does not mean dead, unwanted or safe to delete. The separate Animation Lab will preview all clips so the developer can decide each intended use.

### Resources and DataGen

Use the renderer's literal ResourceLocation to identify the texture path. Do not guess from a model or folder name. Language, recipes, tags, advancements, loot and generated model/blockstate JSON may come from DataGen providers. Fix the provider or registration when generated output is wrong.

A PNG existing in the repository does not prove Minecraft loads it. A recipe file does not prove its ingredients/output are registered. Trace the full connection.

## 6. Standard creature-port procedure

1. Confirm explicit authorization and exact pinned donor revision.
2. Inventory the complete donor package: entity, inherited bases, AI goals, controllers/navigation, model, renderer/layers, animation classes, textures, sounds, registrations, tags, recipes, fossils/eggs/embryos, loot, advancements and Paleopedia.
3. Trace inherited behavior. Compare effective values and branches, not just method signatures.
4. Compare model hierarchy, every cuboid/UV/mirror flag, atlas dimensions, renderer path and actual PNG bytes.
5. Map every animation definition to model calls and state triggers. Preserve all definitions, including clips not yet wired.
6. Port only the authorized species and necessary dependencies. Keep compatibility changes local unless shared changes are audited against every dependent species.
7. Record donor absences explicitly. Never fabricate fossils, eggs, egg blocks, projectiles, sounds, loot, recipes, spawn rules or mechanics.
8. Run focused source/resource validators and the normal CI build.
9. Inspect the packaged JAR, not just the source tree.
10. Keep dedicated-server startup, client startup/model bake and in-world acceptance separate.
11. Update authoritative docs in the same focused change. Do not append contradictory "latest" sections to stale files.

## 7. Model, texture and UV rules

UP3_UV_MAPPING_RULES.md is the detailed formula reference:
- Start from the renderer's literal texture ResourceLocation.
- Compare the full createBodyLayer method with the pinned donor after documented API/package normalization.
- Preserve hierarchy, texOffs, addBox, mirror and LayerDefinition atlas dimensions.
- Check every non-degenerate face rectangle against the paired atlas.
- Compare target PNG byte-for-byte with its pinned source unless an explicit manifest exception exists.
- Alpha coverage is diagnostic only; it does not prove a face samples the intended painted region.
- Never repaint/remap an atlas to hide a renderer-path or wrong-file problem.
- A passing static UV/resource gate does not prove a model looks correct in Minecraft.

## 8. Build and verification workflow

The normal workflow is .github/workflows/up3-test-build.yml. It runs on GitHub-hosted windows-2022 with Java 17. It performs pinned-source checkout, source/model/atlas verification, DataGen, strict JSON/resource checks, UV checks, Forge compilation, distributable JAR/checksum verification and Release/artifact publication.

A green build proves only the steps that ran. It does not prove dedicated-server launch, client startup/model-layer bake, visible animation/texture correctness, AI, pathfinding, combat, breeding, persistence or multiplayer sync.

When a build succeeds, verify the exact run, tested source commit and Release assets. Provide the direct main JAR link, not just an Actions link. Never invent an asset URL.

Do not modify UP3_TEST_BUILD.flag or workflow triggers unless needed. A push to watched files on main can trigger CI; check current runs and concurrency before pushing.

## 9. Current verified checkpoint

Build #383 passed on windows-2022 / Java 17 at source commit 22dbd3b8c2eb289fdf6d8b0ef4abc11446e5b3b8. It is the first successful full build after plushie removal. DataGen, strict JSON/model/sound references, UV checks, Forge compilation, JAR/checksum checks, artifact upload and private Release publication passed.

- Actions: https://github.com/ABSOLUTELYNOTXine/UNUSUAL-PREHOSTORY/actions/runs/47112902690
- Release: https://github.com/ABSOLUTELYNOTXine/UNUSUAL-PREHOSTORY/releases/tag/up3-test-47112902690-attempt-1
- Main JAR: https://github.com/ABSOLUTELYNOTXine/UNUSUAL-PREHOSTORY/releases/download/up3-test-47112902690-attempt-1/Unusual-Prehistory-2-1.20.1-1.4.3.jar
- All-in-one JAR: https://github.com/ABSOLUTELYNOTXine/UNUSUAL-PREHOSTORY/releases/download/up3-test-47112902690-attempt-1/Unusual-Prehistory-2-1.20.1-1.4.3-all.jar

This validates source/resources/package only. Cotylorhynchus and Henodus still need runtime acceptance. Lorrainosaurus is already integrated; its land-pursuit changes are present, and original-atlas parity passed on the same tested HEAD in run 47112902525. This is not an in-world pursuit test.

## 10. Documentation rules

- AI_START_HERE.md is the live source of truth.
- UP3_NEXT_PRIORITY.md is the live work order, not a wish-list.
- UP3_PORT_STATUS.md and UP3_PROJECT_PROGRESS.md describe integration/build evidence.
- UP3_RUNTIME_AUDIT_TASKS.md contains only open acceptance work.
- Per-species audit documents contain donor/source details.
- UP3_MIGRATION_LOG.md, UP3_MIGRATION_AUDIT.md and dated handoffs are historical unless AI_START_HERE.md explicitly promotes a fact.
- Update dates and tested SHAs when status changes. Do not leave newer docs claiming an older build is still latest.

## 11. Next steps

1. Prepare a standalone Animation Lab using the exact AP commit pinned above. Requirements: docs/UP3_ANIMATION_LAB_SPEC.md.
2. Preview all 40 clips and record the developer's decisions.
3. Port Triceratops first, then Tyrannosaurus, preserving all definitions.
4. Run exact-HEAD UP3 CI and keep client/server/in-world acceptance separate.
