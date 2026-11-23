# AI START HERE — UP3 current source of truth

**CURRENT CORRECTION — 2026-11-24:** Austroraptor is **not fixed**. The user tested Build #133 and reports ordinary wandering remains faulty. Build #133 only proves source/resource gates, Forge compilation and JAR packaging. Historical source at `c643f39` shows the old local MoveControl already called `super.rotateBody()` when there was no target; therefore deleting it was not a proven fix for ordinary un-targeted wandering. Root cause remains unresolved; do not repeat the previous claim as fact. Also, the Anurognathus check below applies only to the published pinned UP2 2.0.0 donor. The user has a separate unpublished older file that has not yet been attached or inspected. Do not infer its contents from the donor snapshot.


Last reconciled: 2026-11-23  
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

## 3. Current work order

1. Austroraptor's 2026-11-24 line-by-line audit found and removed a leftover species-local `AustroraptorMoveControl` that directly faced the current target instead of following the active navigation waypoint. It now inherits `PrehistoricMoveControl` exactly as the donor does; the donor-equivalent vanilla body-rotation adapter remains as the target-side equivalent of the donor base controller. The donor wander overload is restored. Exact-HEAD Build #133 passed the GitHub-hosted `windows-2022` source/resource gates, Forge compilation, JAR inspection and private Release publication. In-game movement verification is still pending.
2. Arthropleura is source-integrated. Its multipart spacing retains the donor formula; a Forge 1.20.1 lifecycle correction now defers initial segment creation to `onAddedToWorld`, after the root enters the world's ticking list, to avoid parts being registered ahead of the head. Exact-HEAD Windows build and in-world verification of this correction are pending. Dedicated-server startup, Forge client/model-layer bake and multipart/riding/AI/render acceptance remain open; do not count it as runtime-accepted.
3. After Arthropleura's runtime acceptance, follow the user's preferred new port order: Pachyrhinosaurus, then Woolly Mammoth, then Ammonite. Use the pinned UP2 2.0.0 donor and the intake findings in UP3_LEGACY_ASSET_INTAKE.md. Anurognathus stays an asset-only investigation until an older archive with entity/model source is available. Do not invent or replace donor mechanics.
4. Keep Cryptoclidus client/server runtime acceptance open as a separate existing QA item. Its source/build/resource gates have passed; do not restart its port, and do not let this separate checklist silently disappear.
5. Only after all remaining mobs are ported and checked, add archaeology loot-table entries only. AP integration remains deferred until explicitly started.

## 4. Current implementation and verification state

Twelve of the 34 new UP2 2.0.0 donor species are source-integrated in the Forge target:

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
- Austroraptor (source integrated; leftover direct-target `MoveControl` removed; inherited donor waypoint movement restored; exact-HEAD Build #133 passed; in-game movement verification pending)
- Arthropleura (source-integrated; latest exact-HEAD Build #133 passed CI/JAR gates; dedicated-server, client and in-world runtime checks remain open)

**Source-integrated does not mean runtime-accepted.** Cryptoclidus body/glow atlas correction and strict glow-layer/package checks passed in builds #19 and #21; its client/server runtime checklist remains open. Build #41 confirmed only an earlier Austroraptor custom-control revision. The corrected inherited-control source passed exact-HEAD Build #133; straight-wander, pursuit and target-transition checks in game remain open. Dedicated-server startup, client model/render/animation checks and the rest of its behavior matrix remain open.

Latest successful downloadable test build is #133 (run `45281824479`) on exact source HEAD `fd22b720189b0dd22d19f1458f96136379aaa4f3`, published as `up3-test-45281824479-attempt-1`. It passed the GitHub-hosted `windows-2022`, Java 17 workflow: pinned donor identity, Austroraptor donor-asset restore, strict model/renderer/atlas/UV source-pair gate, Forge DataGen/generated resources, strict JSON/model/sound validation, exact ModelPart UV audit, Forge compilation, distributable JAR inspection/checksums, Actions artifact upload and private Release publication. Main JAR: [Unusual-Prehistory-2-1.20.1-1.4.3.jar](https://github.com/ABSOLUTELYNOTXine/UNUSUAL-PREHOSTORY/releases/download/up3-test-45281824479-attempt-1/Unusual-Prehistory-2-1.20.1-1.4.3.jar). All-in-one JAR: [Unusual-Prehistory-2-1.20.1-1.4.3-all.jar](https://github.com/ABSOLUTELYNOTXine/UNUSUAL-PREHOSTORY/releases/download/up3-test-45281824479-attempt-1/Unusual-Prehistory-2-1.20.1-1.4.3-all.jar). Build acceptance does not replace in-game runtime acceptance for Austroraptor or Arthropleura.

Arthropleura passed exact-HEAD Build #79; the newer complete repository build #133 also passed the Forge source/resource/package gates. Ten key source files were manually compared against the pinned donor after explicit Forge 1.20.1/base-class compatibility normalization. Full acceptance remains open until the user verifies dedicated-server startup, client model bake/rendering and in-world multipart/AI/riding behavior. See `UP3_ARTHROPLEURA_PORT_AUDIT.md`.

### Current Arthropleura build state

Exact-HEAD Build #79 (run `45079994139`) passed on GitHub-hosted `windows-2022`, Java 17, source HEAD `d543e1868092f81f7fac3d47840a8a0d431b3add`.

- Private test Release: [UP3 Forge 1.20.1 test build #79](https://github.com/ABSOLUTELYNOTXine/UNUSUAL-PREHOSTORY/releases/tag/up3-test-45079994139-attempt-1).
- Main JAR: [Unusual-Prehistory-2-1.20.1-1.4.3.jar](https://github.com/ABSOLUTELYNOTXine/UNUSUAL-PREHOSTORY/releases/download/up3-test-45079994139-attempt-1/Unusual-Prehistory-2-1.20.1-1.4.3.jar).
- Main JAR SHA-256: `74a6a4313183b9c43099a89ff3c9be1511efd6a38076c396aa9434c98756f49c`.
- All-in-one JAR SHA-256: `b1afe0c88481a0e264361e7067efd72af768c3d6f2dce9eec88a7e4957e3e2b1`.
- Supporting audit: [MODEL_TEXTURE_PAIR_AUDIT.json](https://github.com/ABSOLUTELYNOTXine/UNUSUAL-PREHOSTORY/releases/download/up3-test-45079994139-attempt-1/MODEL_TEXTURE_PAIR_AUDIT.json) and [DISTRIBUTABLE_SHA256SUMS.txt](https://github.com/ABSOLUTELYNOTXine/UNUSUAL-PREHOSTORY/releases/download/up3-test-45079994139-attempt-1/DISTRIBUTABLE_SHA256SUMS.txt).

The CI gate verified 12 model/renderer pairs (14 tracked models, including the Arthropleura multipart head/body/tail set), 10 source files against the pinned donor after documented Forge 1.20.1 normalization, five 128x128 variant atlases, all 17 locked Arthropleura resources, DataGen, strict resources, UV bounds, Forge compilation and packaged JARs. This verifies source/build/resource/package acceptance only.

Still pending: dedicated-server startup and multipart entity lifecycle/synchronization; Forge client launch and all three model-layer bakes; five-variant segment rendering, frustum behavior, animations and audio; AI, feeding, mounting/boost, collision/damage forwarding and save/reload behavior. No in-world acceptance has yet been recorded.

### Current Cryptoclidus build state

The previous downloadable build, run 45015849915, tested pre-fix source HEAD a67862b95a836c582b90e527d05491e246b7eaff and failed at compileJava. Its five unresolved-symbol diagnostics came from three causes, all now corrected:

1. `Cryptoclidus.java` imports `SmoothAnimationState` from the actual target package `com.barlinc.unusual_prehistory.utils`.
2. `Cryptoclidus.java` uses Forge 1.20.1 `BlockPathTypes.WATER` instead of donor-side `PathType.WATER`.
3. `CryptoclidusGlowLayer.java` now uses the target model RGBA render overload and no longer imports absent `UP2ColorUtils`.

The species was also compared against the pinned donor across AI/targets, controls/navigation, inherited amphibious behavior, model/UV, animations, renderer, sounds, entity/items/attributes, item tags, recipe, advancements and Paleopedia. Detailed results and donor absences are in `UP3_CRYPTOCLIDUS_PORT_AUDIT.md`.

Full downloadable build #19, run `45030104648`, completed successfully on exact source commit `7496723cba28ee2d437b7bf59e49e0ac5be26518`, using GitHub-hosted `windows-2022`. It passed the strict source-pair gate, generated-resource verification, strict JSON/resource validation, broad UV audit, Java 17 Forge build, AP compatibility compile, JAR inspection, checksums and private Release publication. The `runData` Gradle daemon exited after all providers and HashCache completed; the workflow verified generated outputs on disk and continued. The Cryptoclidus body and glow assets were then confirmed byte-for-byte inside the JAR. Source commit `6827c16822962bce65088b3d61bd817dc87d39ba` adds mandatory renderer-layer wiring tests and a post-package check for every manifest PNG in each distributable JAR. Build #21 (run `45033353207`) completed successfully on GitHub-hosted `windows-2022`; the strict renderer-layer wiring and post-package texture-byte checks passed. Its tested source commit was `6827c16822962bce65088b3d61bd817dc87d39ba`. An earlier Austroraptor movement revision passed exact-HEAD Build #41 and user-side in-game confirmation; that result does not validate the current restored inherited-control revision. Cryptoclidus client rendering and dedicated-server runtime acceptance remain open.

Content clarification: the donor has a spawn egg, `cryptic_fossil` and `cryptoclidus_embryo`. The embryo is the revival item classified as an egg; there is no Cryptoclidus placed egg block or throwable egg entity. The four donor Mesozoic fossil archaeology rarity tables do not list `cryptic_fossil`; do not invent a drop weight. Archaeology loot-table work remains deferred to the final archaeology stage.

### Lorrainosaurus state

Lorrainosaurus source integration and the latest land-pursuit source changes are present. The exact Lorrainosaurus test build run 45013454622 succeeded on earlier commit 43efb0cb23d8504f489c7aa33ac4861e366e082d, before the Cryptoclidus commits. It does not verify the current branch HEAD.

The user confirmed the corrected Lorrainosaurus texture renders correctly in the Forge client. Preserve its current renderer path, canonical atlas and model UV layout. Land-pursuit, swimming, attack/grab and other behavior checks remain separate runtime tasks.

### Current Austroraptor build state

Exact-HEAD Build #133 (run `45281824479`) passed on GitHub-hosted `windows-2022`, Java 17, source HEAD `fd22b720189b0dd22d19f1458f96136379aaa4f3`.

- Private test Release: [UP3 Forge 1.20.1 test build #133](https://github.com/ABSOLUTELYNOTXine/UNUSUAL-PREHOSTORY/releases/tag/up3-test-45281824479-attempt-1).
- Main JAR: [Unusual-Prehistory-2-1.20.1-1.4.3.jar](https://github.com/ABSOLUTELYNOTXine/UNUSUAL-PREHOSTORY/releases/download/up3-test-45281824479-attempt-1/Unusual-Prehistory-2-1.20.1-1.4.3.jar).
- All-in-one JAR: [Unusual-Prehistory-2-1.20.1-1.4.3-all.jar](https://github.com/ABSOLUTELYNOTXine/UNUSUAL-PREHOSTORY/releases/download/up3-test-45281824479-attempt-1/Unusual-Prehistory-2-1.20.1-1.4.3-all.jar).
- The exact-HEAD workflow passed donor identity, asset restore, source-pair parity, DataGen/resource validation, Forge compilation, JAR inspection/checksums and private Release publication.

The 2026-11-24 line-by-line audit removed the leftover species-local `AustroraptorMoveControl`, which directly faced a living target instead of following the active navigation waypoint. Austroraptor now inherits `PrehistoricMoveControl` from its base just like the donor. Its vanilla `BodyRotationControl` adapter remains to reproduce donor behavior over the target's smooth shared base control.

**Build-verified on current source:** exact-HEAD Build #133. **Pending in game:** straight-line wandering, path corners, stop/start, pursuit, target acquisition/loss and the requested wander/look sequence. Build #41 runtime confirmation applies only to an earlier custom-control revision. Dedicated-server startup, Forge client startup/model-layer bake, atlas/render/animation checks and the rest of the Austroraptor interaction matrix remain open.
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
- Treat user observations and diagnoses as investigation leads, not as proven root causes or acceptance evidence. Do not automatically agree with, dismiss or repeat a user's conclusion. Independently inspect the exact live source, compare it with the pinned donor, trace inherited behavior and distinguish confirmed code differences from hypotheses and runtime-confirmed results.
- Do not claim source parity from method-name or API-name normalization alone. Check the effective values, call paths, control flow and which conditions actually execute each branch.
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
5. UP3_CRYPTOCLIDUS_PORT_AUDIT.md — current Cryptoclidus implementation and donor comparison.
6. UP3_ARTHROPLEURA_PORT_AUDIT.md — Arthropleura donor comparison, content boundary and open acceptance gates.
7. UP3_REFERENCE_LOCK.json — pinned source identities.
8. UP3_UV_MAPPING_RULES.md — current model/texture UV rules.

UP3_HANDOFF.md is only a pointer to this file. UP3_MIGRATION_LOG.md, UP3_MIGRATION_AUDIT.md, UP3_RESOURCE_AUDIT.md and UP3_RUNTIME_TEST_FINDINGS.md are historical technical records; their old branch names, counts, priority orders, runner notes and pending/successful build statements are not current status unless independently confirmed against live main and Actions.

Historical AP preparation documents are reference-only. Do not start AP integration.

## 8. Documentation maintenance

After a source, build or runtime milestone, update the appropriate current status document in the same focused commit. Put historical detail in the migration/resource journal, but keep the current status and next action only in the authoritative documents above. Do not append a new contradictory "current state" section to the bottom of an already stale file.