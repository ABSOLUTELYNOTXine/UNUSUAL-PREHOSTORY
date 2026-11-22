# AI START HERE — UP3 current source of truth

Last reconciled: 2026-11-22  
Repository: https://github.com/ABSOLUTELYNOTXine/UNUSUAL-PREHOSTORY  
Working branch: main

**Read this file first on every new AI session. It overrides contradictory status, priority, branch, runner and progress statements in older documents.** The detailed migration/resource/runtime journals are historical evidence, not live project instructions.

## 1. Current project

UP3 is the single-mod Forge 1.20.1 implementation based on UP2 1.4.3, with the gameplay/content of UP2 2.0.0 being ported back from NeoForge 1.21.1.

- Minecraft 1.20.1
- Forge 47.2.x (project baseline 47.2.0)
- Java 17
- Mod ID: unusual_prehistory
- Active branch: main
- Repository is private.

Do not work on an old branch name such as up3/forge-1.20.1. Do not use the former Xinees/up2-recap location as the active repository.

## 2. Source-of-truth boundaries

There are two different sources with different jobs.

**Forge target/template:** the official UP2 1.4.3 Forge 1.20.1 source, upstream branch 1.20.1, commit 650280961b9d1c294bb5a2c1d210d977e0be5d09. It supplies the target platform, Forge lifecycle, mappings and legacy compatibility structure.

**UP2 2.0.0 behavior/content donor:** read-only snapshot at original-mods/Unusual-Prehistory-2-old-main/. It is UP2 2.0.0, Minecraft 1.21.1, NeoForge 21.1.235, Java 21. The pinned source subtree SHA is 534107f09cf3b3ade3b0a29057ef3a5b63389e69.

The original-mods branch has advanced since the lock was first written. Its current branch head was checked as aaa81c13796a0754745de3c67489fac787cb0e47; the UP2 donor subtree still has the exact pinned SHA above. UP3_REFERENCE_LOCK.json records the historical mirror commit and source-tree lock. Use the source-tree SHA to confirm the donor directory has not changed.

**Never edit original-mods.** Take donor behavior and source from that snapshot, then adapt it to Forge 1.20.1. Do not copy NeoForge APIs or build configuration directly. The official 1.20.1 upstream branch is not the donor for new UP2 2.0.0 species.

AP source is also read-only in original-mods/Average-Prehistory-main/. AP integration is deferred until UP2 2.0.0 parity and stability are complete and the developer explicitly starts AP work.

## 3. Current work order — do not reorder

1. Keep Cryptoclidus client/server runtime acceptance open; its required source/build/resource gates have passed.
2. Complete Austroraptor client/server runtime acceptance; build #37 passed, but its first yaw mitigation failed the user's runtime test. The replacement path look-ahead steering is pending exact-HEAD build and runtime validation.
3. Port the remaining 22 UP2 2.0.0 species listed in UP3_NEXT_PRIORITY.md.
4. Only after all remaining mobs are ported and checked, add archaeology loot-table entries only.
5. AP integration is later and requires an explicit start decision.

Cryptoclidus has already been source-integrated and its current source/resource/build gates pass. Do not restart its port from zero; its remaining work is runtime acceptance.

Archaeology scope is deliberately restricted to loot tables for existing archaeology content: eligible new fossil items and donor-backed rarity/weighting. Do not port archaeology structures, brushable blocks, reveal-stage blocks or brush interaction. Do not invent items or weights.

## 4. Current implementation and verification state

Eleven of the 34 new UP2 2.0.0 donor species are source-integrated in the Forge target:

- Ampyx
- Antarctopelta
- Aquilolamna
- Cryptoclidus
- Hesperornis
- Hynerpeton
- Lorrainosaurus
- Nihohae
- Saltopus
- Setapedites
- Austroraptor (source integration and exact-HEAD build verified; runtime acceptance open)

**Source-integrated does not mean runtime-accepted.** Cryptoclidus body/glow atlas correction and strict glow-layer/package checks passed in builds #19, #21 and #27. Austroraptor also passed the exact-HEAD build #27 gates. Client rendering, dedicated-server startup and in-world behavior acceptance remain open for both species.

Latest successful downloadable build is #37 (run `45056554389`) on source HEAD `8e27df50e06c598cfd2b7afda679e81fbf05cb06`, published as `up3-test-45056554389-attempt-1`. It includes the former Austroraptor heading-reversal filter. The user tested that JAR and confirmed the yaw jitter remained. The newer look-ahead source commit `61a6fe1abd45b5467081d78a70a4c5d1cb311971` and its follow-up documentation are not included in #37 and need a new exact-HEAD build.

### Current Cryptoclidus build state

The previous downloadable build, run 45015849915, tested pre-fix source HEAD a67862b95a836c582b90e527d05491e246b7eaff and failed at compileJava. Its five unresolved-symbol diagnostics came from three causes, all now corrected:

1. `Cryptoclidus.java` imports `SmoothAnimationState` from the actual target package `com.barlinc.unusual_prehistory.utils`.
2. `Cryptoclidus.java` uses Forge 1.20.1 `BlockPathTypes.WATER` instead of donor-side `PathType.WATER`.
3. `CryptoclidusGlowLayer.java` now uses the target model RGBA render overload and no longer imports absent `UP2ColorUtils`.

The species was also compared against the pinned donor across AI/targets, controls/navigation, inherited amphibious behavior, model/UV, animations, renderer, sounds, entity/items/attributes, item tags, recipe, advancements and Paleopedia. Detailed results and donor absences are in `UP3_CRYPTOCLIDUS_PORT_AUDIT.md`.

Full downloadable build #19, run `45030104648`, completed successfully on exact source commit `7496723cba28ee2d437b7bf59e49e0ac5be26518`, using GitHub-hosted `windows-2022`. It passed the strict source-pair gate, generated-resource verification, strict JSON/resource validation, broad UV audit, Java 17 Forge build, AP compatibility compile, JAR inspection, checksums and private Release publication. The `runData` Gradle daemon exited after all providers and HashCache completed; the workflow verified generated outputs on disk and continued. The Cryptoclidus body and glow assets were then confirmed byte-for-byte inside the JAR. Source commit `6827c16822962bce65088b3d61bd817dc87d39ba` adds mandatory renderer-layer wiring tests and a post-package check for every manifest PNG in each distributable JAR. Build #21 (run `45033353207`) completed successfully on GitHub-hosted `windows-2022`; the strict renderer-layer wiring and post-package texture-byte checks passed. Its tested source commit was `6827c16822962bce65088b3d61bd817dc87d39ba`. The Austroraptor changes are newer and still require an exact-HEAD build. Client rendering and dedicated-server runtime acceptance remain open.

Content clarification: the donor has a spawn egg, `cryptic_fossil` and `cryptoclidus_embryo`. The embryo is the revival item classified as an egg; there is no Cryptoclidus placed egg block or throwable egg entity. The four donor Mesozoic fossil archaeology rarity tables do not list `cryptic_fossil`; do not invent a drop weight. Archaeology loot-table work remains deferred to the final archaeology stage.

### Lorrainosaurus state

Lorrainosaurus source integration and the latest land-pursuit source changes are present. The exact Lorrainosaurus test build run 45013454622 succeeded on earlier commit 43efb0cb23d8504f489c7aa33ac4861e366e082d, before the Cryptoclidus commits. It does not verify the current branch HEAD.

The user confirmed the corrected Lorrainosaurus texture renders correctly in the Forge client. Preserve its current renderer path, canonical atlas and model UV layout. Land-pursuit, swimming, attack/grab and other behavior checks remain separate runtime tasks.

### Current Austroraptor build state

Exact-HEAD build #27 (run `45043892836`) passed on GitHub-hosted `windows-2022`, Java 17, source HEAD `49e81dd6e6d6b9e048552cb2638e8b9f46f323fe`. All 27 workflow steps succeeded. Donor subtree identity, all 17 binary donor assets, model/renderer/atlas pairing, DataGen, generated-resource verification, strict JSON/model/sound checks, exact ModelPart UV rectangles, Forge compilation, AP compatibility compilation, distributable JAR inspection and SHA-256 checksums all passed.

Private test Release: [UP3 Forge 1.20.1 test build #27](https://github.com/ABSOLUTELYNOTXine/UNUSUAL-PREHOSTORY/releases/tag/up3-test-45043892836-attempt-1). Main JAR: [Unusual-Prehistory-2-1.20.1-1.4.3.jar](https://github.com/ABSOLUTELYNOTXine/UNUSUAL-PREHOSTORY/releases/download/up3-test-45043892836-attempt-1/Unusual-Prehistory-2-1.20.1-1.4.3.jar). The main JAR SHA-256 is `1c8f7c39571aaf5e99b03bf199a6258da8941dba774842551b1930b1ed1e2091`; the Release also includes the `-all.jar`, checksum file, model/texture audit and UV reports.

Austroraptor's dedicated-server startup, client model bake/visual inspection and in-world behavior remain untested. Build success is not runtime acceptance.

The user confirmed that build #37's three-tick reversal filter did not remove the abrupt full-turn swings and side-to-side jitter during either ordinary walking or player pursuit. Source comparison found no Austroraptor-specific random yaw path on land: `PrehistoricAmphibiousMob.shouldFlop()` is false, its vanilla `BodyRotationControl` matches the donor, and the body/head model animations do not rotate the whole entity. The leading source hypothesis is discontinuous steering toward individual navigation waypoints. Commit `61a6fe1abd45b5467081d78a70a4c5d1cb311971` replaces the failed filter with species-local look-ahead steering: it targets a point 1.25 blocks ahead along the current path and applies shortest-angle yaw correction capped at 30 degrees per movement tick. Shared move control, navigation, chase timing, attack behavior and other species remain unchanged. This replacement is newer than build #37 and still requires exact-HEAD build plus user-side in-world validation.

## 5. CI and runner policy — mandatory

All GitHub Actions workflows use GitHub-hosted windows-2022 runners only.

- Bash steps use shell: bash (Git for Windows).
- PowerShell is allowed only for Windows-specific process handling.
- Never use Ubuntu, Linux, WSL2, self-hosted runners or local runner infrastructure.
- Do not reconfigure workflows or runners unless explicitly requested.
- Do not touch UP3_TEST_BUILD.flag unless a build is deliberately requested.
- The normal downloadable test build is .github/workflows/up3-test-build.yml, triggered by its flag or manual dispatch.
- A successful build proves compilation/packaging only, not correct client rendering or gameplay.

When a fresh build succeeds, give the user the direct downloadable JAR asset link, not only the Actions run page. Never claim that a new artifact exists unless the exact Release asset has been verified.

## 6. Rules for every port and audit

- Read the complete donor species implementation and all dependencies before changing code.
- Audit its AI goals, target filters, attack transitions, movement/navigation, state synchronization, attributes, dimensions, breeding/variants, sounds, model/animations and all acquisition/content links.
- Treat registrations, class names, method names and resource filenames as navigation aids, not proof of behavior.
- Compare inherited base behavior, not only the species subclass.
- Preserve donor behavior and constants except for necessary Forge 1.20.1 API adaptation or a confirmed/documented donor defect.
- Keep compatibility changes species-local unless a shared change has been audited against every dependent species.
- Do not fabricate fossils, eggs, placed-egg systems, loot, drops, recipes, spawn rules, sounds or mechanics. Record donor absence explicitly.
- Keep source parity, compile/resource validation, dedicated-server startup, client model bake/rendering and actual in-world behavior as separate evidence states.
- Never call a mob runtime-verified merely because its class, registration, model, resource JSON or JAR entry exists.
- Keep commits small and focused. Do not modify code during a documentation-only task.

For model/texture work, UP3_UV_MAPPING_RULES.md is the current formula reference. The original renderer ResourceLocation is the source of truth for the atlas path; do not redraw or remap donor models by eye.

## 7. Current documentation map

Read in this order:

1. AI_START_HERE.md — authoritative current state and policies (this file).
2. UP3_NEXT_PRIORITY.md — exact current species/system order.
3. UP3_PORT_STATUS.md — source-integration and build status.
4. UP3_RUNTIME_AUDIT_TASKS.md — current outstanding QA gates.
5. UP3_CRYPTOCLIDUS_PORT_AUDIT.md — current Cryptoclidus implementation and build blocker.
6. UP3_REFERENCE_LOCK.json — pinned source identities.
7. UP3_UV_MAPPING_RULES.md — current model/texture UV rules.

UP3_HANDOFF.md is only a pointer to this file. UP3_MIGRATION_LOG.md, UP3_MIGRATION_AUDIT.md, UP3_RESOURCE_AUDIT.md and UP3_RUNTIME_TEST_FINDINGS.md are historical technical records; their old branch names, counts, priority orders, runner notes and pending/successful build statements are not current status unless independently confirmed against live main and Actions.

Historical AP preparation documents are reference-only. Do not start AP integration.

## 8. Documentation maintenance

After a source, build or runtime milestone, update the appropriate current status document in the same focused commit. Put historical detail in the migration/resource journal, but keep the current status and next action only in the authoritative documents above. Do not append a new contradictory "current state" section to the bottom of an already stale file.