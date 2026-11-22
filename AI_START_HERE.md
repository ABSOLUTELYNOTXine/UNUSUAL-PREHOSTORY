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

1. Finish the Cryptoclidus Forge 1.20.1 compile/resource/build gates.
2. Port Austroraptor as a complete donor-backed species.
3. Port the remaining 22 still-unported UP2 2.0.0 species listed in UP3_NEXT_PRIORITY.md.
4. Only after all remaining mobs are ported and checked, add archaeology loot-table entries only.
5. AP integration is later and requires an explicit start decision.

Cryptoclidus has already been source-integrated. Do not restart its port from zero. Fix its current compile failures first.

Archaeology scope is deliberately restricted to loot tables for existing archaeology content: eligible new fossil items and donor-backed rarity/weighting. Do not port archaeology structures, brushable blocks, reveal-stage blocks or brush interaction. Do not invent items or weights.

## 4. Current implementation and verification state

Ten of the 34 new UP2 2.0.0 donor species are source-integrated in the Forge target:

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

**Source-integrated does not mean verified or runtime-accepted.** The exact current branch HEAD has no successful downloadable Forge build.

The source baseline reviewed before this documentation cleanup was commit a67862b95a836c582b90e527d05491e246b7eaff (Cryptic Fossil sprite follow-up). The following documentation commits do not change Java code, assets, resources, build scripts or workflows. Always resolve the live main HEAD before starting further work.

### Current Cryptoclidus blocker

The latest downloadable build, run 45015849915, tested exact source HEAD a67862b95a836c582b90e527d05491e246b7eaff and failed at compileJava. No fresh JAR was published.

The compiler reported five unresolved-symbol errors from three causes:

1. Cryptoclidus.java imports SmoothAnimationState from entity.utils. The existing target class is in com.barlinc.unusual_prehistory.utils.
2. Cryptoclidus.java imports PathType. The Forge 1.20.1 target uses BlockPathTypes.
3. CryptoclidusGlowLayer.java imports UP2ColorUtils, which does not exist in the target project. Inspect existing target color/render APIs and use a correct target-side implementation; do not create a speculative shared utility just to preserve the donor import.

The log is in GitHub Actions run 45015849915. Fix the exact compiler diagnostics, then inspect the remaining Cryptoclidus source for other 1.21.1-only API assumptions before requesting another build. The runData task also stopped because its task graph reached compileJava; this is not a separate DataGen-data error.

### Lorrainosaurus state

Lorrainosaurus source integration and the latest land-pursuit source changes are present. The exact Lorrainosaurus test build run 45013454622 succeeded on earlier commit 43efb0cb23d8504f489c7aa33ac4861e366e082d, before the Cryptoclidus commits. It does not verify the current branch HEAD.

The user confirmed the corrected Lorrainosaurus texture renders correctly in the Forge client. Preserve its current renderer path, canonical atlas and model UV layout. Land-pursuit, swimming, attack/grab and other behavior checks remain separate runtime tasks.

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