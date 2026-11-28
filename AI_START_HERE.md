**LATEST SOURCE UPDATE — 2026-11-28:** The user's in-game test of Build #248 identified two regressions. Current source restores the original Hesperornis land pair `PrehistoricMoveControl` / `PrehistoricLookControl`, removes both species-local land controllers and the yaw-lock controller, and inherits the normal `PrehistoricBodyRotationControl`. The water-specific MoveControl/LookControl remain unchanged. Coelophysis now layers full-body IDLE under attack RUN/WALK with an explicit complementary weight: the locomotion weight matches `animateWalk()` (`clamp(limbSwingAmount * 2.5, 0, 1)`) and is forced to zero when `limbSwing` is zero; IDLE receives `1 - locomotionWeight`. This bypasses the smoothed IDLE factor ramp during attacks, so the base pose is complete on the first attack frame, during deceleration and at a full stop. The original tail-only clips remain last and their keyframes are unchanged. The original tail-only clips remain the final overlay and their keyframes are unchanged. These corrections are in source commit `24e28c988faec6a6c99469fa70de9202d5e19044`. Build #252 is the exact-HEAD Windows 2022 / Java 17 validation run and is still in progress; in-world acceptance remains pending.

**LAST SUCCESSFUL BUILD — 2026-11-28:** Build #248 (run `46150796107`, exact source commit `0cd6c4826e3e5888ca0a5bad1913c1d6732fce02`) passed the full GitHub-hosted `windows-2022` / Java 17 pipeline and published test artifacts.

- Private test Release: https://github.com/ABSOLUTELYNOTXine/UNUSUAL-PREHOSTORY/releases/tag/up3-test-46150796107-attempt-1
- Main JAR: https://github.com/ABSOLUTELYNOTXine/UNUSUAL-PREHOSTORY/releases/download/up3-test-46150796107-attempt-1/Unusual-Prehistory-2-1.20.1-1.4.3.jar
- All-in-one JAR: https://github.com/ABSOLUTELYNOTXine/UNUSUAL-PREHOSTORY/releases/download/up3-test-46150796107-attempt-1/Unusual-Prehistory-2-1.20.1-1.4.3-all.jar
- Main JAR SHA-256: `38e522e7d88cb9d1c48f4c03278ac6feb66a06b36857d5293fb2d804b67a8185`
- All-in-one JAR SHA-256: `aee9a14880c8b1c25c7932647a141fae84b917468c80bdc1ea508f230460892f`

Build #248 passed strict model/renderer/atlas source-pair validation, DataGen, strict resource/JSON validation, UV audit, Java 17 Forge compilation, distributable JAR integrity/checksums, artifact upload and private Release publication. Its in-game Hesperornis yaw lock and Coelophysis stop-transition animation were rejected by the user's subsequent test; Build #248 must not be described as containing the current corrections.

Last reconciled: 2026-11-28  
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

**Never edit original-mods.** By default, take donor behavior and source from the pinned `old-main` snapshot, then adapt it to Forge 1.20.1. Do not copy NeoForge APIs or build configuration directly. The official 1.20.1 upstream branch is not the donor for new UP2 2.0.0 species. A historical `old-future-stuff` source may be used only when the developer explicitly directs it and a complete source bundle is present; document its separate commit and never call it pinned `old-main` parity.

AP source is also read-only in original-mods/Average-Prehistory-main/. AP integration is deferred until UP2 2.0.0 parity and stability are complete and the developer explicitly starts AP work.

## 3. Current work order

1. Current Coelophysis attack state machine: restore Build #236 chase-during-strike behavior. While the stored target remains valid, keep RUNNING and update the chase path during the locked 17-tick tail-whip; if the target becomes invalid, `holdPosition()` clears RUNNING. During an active attack the model selects RUN while RUNNING or WALK otherwise, always blends full-body IDLE underneath at complementary weight, and applies the original tail-only clip last. Outside attacks, original RUN/WALK/IDLE behavior is unchanged. Apply one tick-3 hit; do not cancel/reselect the clip mid-swing; then use the original recovery. Original tail keyframes are untouched. Hesperornis uses the original `new PrehistoricMoveControl(this)` / `new PrehistoricLookControl(this)` pair on land, with no species-local land movement or look controller, and inherits `PrehistoricBodyRotationControl`; water controls remain unchanged. The current Hesperornis original-land-controller restoration and Coelophysis deterministic attack IDLE complement are in source commit `24e28c988faec6a6c99469fa70de9202d5e19044`; Build #252 exact-HEAD validation is in progress and in-world movement/animation acceptance is pending. Hesperornis Egg now uses the same ThrowableEggItem, projectile entity and ThrownItemRenderer chain as Talpanas. Fossilized Footprint now uses common rarity and displays as "Footprint Fossil" while retaining its registry ID. Ammonite has five data-driven variant records (Hoplites, Crioceratites, Nostoceras, Pinacoceras and Tropites); Hesperornis has orange-default and red records. The variant records use the codec's equal default weight and unrestricted time/weather/biome behavior because the user's latest working 1.20.1 JAR is not available in the current conversation or Library; this is a functional baseline, not a claim of exact legacy distribution parity. Tranquility's post-chain JSON matches the pinned donor and ClientProxy manually registers the ClientForgeEvents instance, but its reported no-shader behavior still needs runtime diagnosis.
2. Keep source changes, exact-HEAD CI, client rendering and in-world acceptance as separate evidence states.
3. Dimorphodon is deferred. The user reports an existing working Minecraft 1.20.1 implementation; when resumed, transfer from that concrete source rather than activating the current incomplete WIP.
4. **Coelophysis is active.** Historical source and all seven original animation definitions are preserved. Build #236 verified the chase-during-strike goal behavior. The attack RUN/WALK + complementary full-body IDLE layering correction is pending exact-HEAD CI; the clip remains locked for 17 ticks and hits once on tick 3. Dedicated-server startup, launched-client animation playback and in-world combat remain separate acceptance gates.
5. Bananogmius is excluded from the active project scope. The user has clarified that there is no usable complete code/animation/behavior implementation available to port. Partial residual files in the archive/current target are not an approved or complete port; do not schedule or extend them. The only change allowed while those files remain is the narrow BlockPathTypes API correction needed for the existing project to compile.
6. Eryon remains retired and dormant.

## 4. Current implementation and verification state

Eleven of the 34 pinned UP2 2.0.0 donor species remain in the previously integrated baseline after Antarctopelta was retired. Ammonite, Cameroceras and Giant Campanile are three additional pinned-donor source integrations; their focused source corrections passed Build #190. Anurognathus remains a separate historical old-future archive port:

- Ampyx
- Aquilolamna
- Cryptoclidus
- Hesperornis
- Hynerpeton
- Lorrainosaurus
- Nihohae
- Saltopus
- Coelophysis (historical old-future source port; active; all seven original animation definitions and body/sleep atlases are wired; rabbit prey/player retaliation and Build #236 chase-during-strike behavior are present; latest two-state RUN/IDLE attack-base split awaits exact-HEAD CI and in-world acceptance)
- Setapedites
- Ammonite (entity/model/animation/renderer, schooling and bucket-owner corrections integrated; Build #190 passed source/build gates; runtime school and bucket round-trip checks remain)
- Cameroceras (entity/model/animation/renderer and donor startup cooldown corrections integrated; Build #190 passed source/build gates; movement/rocket runtime checks remain)
- Giant Campanile (multipart entity/model/animation/renderer, registrations, packet and donor interaction/helper corrections integrated; Build #190 passed source/build gates; in-world multipart checks remain)
- Anurognathus (historical old-future source integrated; Build #145 passed on `f6df2be` including retaliation dive/flee and nighttime-only YAWN; the user confirmed its in-world behavior works correctly on 2026-11-24)
- Arthropleura (source-integrated; exact-HEAD Build #158 passed with the egg-hatch correction; dedicated-server, client and in-world multipart/hatching/riding checks remain open)
- Pachyrhinosaurus (mob source integrated from pinned old-main; the UP3-only Nose Bump Fossil → placed egg extension and three developer-supplied hatch textures passed exact-HEAD Build #164; in-game acceptance remains open)

**Source-integrated does not mean runtime-accepted.** Build #236 (run `46143565672`, exact source `819eeadf75f5871946e5676e67d9d7b6b4be50fc`) passed the complete Windows 2022 / Java 17 pipeline. The Coelophysis suite passed 7/7; user-reported regression tests passed 5/5; strict model/renderer/atlas validation passed 27/27; packaged-texture and UV regression tests passed 5/5 each. Build #248 was the latest successful build, but the user's in-game test exposed the attack stop-transition T-pose; the current layered-IDLE correction is pending exact-HEAD CI. DataGen, resource validation, Forge build, JAR integrity, checksum, artifact upload and private Release gates succeeded. Client launch/model bake, dedicated-server startup and actual in-world Coelophysis/Hesperornis behavior remain pending.

Arthropleura's egg extension now has an exact-HEAD build and regression coverage, but dedicated-server startup, client model bake/rendering and in-world multipart, five-variant hatching, AI and riding behavior remain open. See `UP3_ARTHROPLEURA_PORT_AUDIT.md`.

Pachyrhinosaurus is source-integrated from the pinned `old-main` donor and passed the source/resource/package gates in Build #158. On 2026-11-25 UP3 added a separate revival-acquisition extension: donor Nose Bump Fossil and egg icons, a Transmogrifier recipe, and a placed EggBlock with the shared incubation lifecycle. The donor itself does not contain that registration/recipe/block logic; this is documented as UP3-only. The new extension has not yet passed a build or in-game acceptance. Spawn Egg insertion, atlas rendering, egg rendering/hatching, Transmogrifier interaction, headbutt behavior, herd/baby AI, swimming, breeding and sound playback still require in-game acceptance. See `UP3_PACHYRHINOSAURUS_PORT_AUDIT.md`.

Antarctopelta was retired from the active target and its remaining source/resource paths were deleted in commit `4daab1584408918a3d08c54813b216da8a9809e0`. Keep its audit documents as historical records; do not restore the mob or revival extension unless explicitly requested.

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

Full downloadable build #19, run `45030104648`, completed successfully on exact source commit `7496723cba28ee2d437b7bf59e49e0ac5be26518`, using GitHub-hosted `windows-2022`. It passed the strict source-pair gate, generated-resource verification, strict JSON/resource validation, broad UV audit, Java 17 Forge build, AP compatibility compile, JAR inspection, checksums and private Release publication. The `runData` Gradle daemon exited after all providers and HashCache completed; the workflow verified generated outputs on disk and continued. The Cryptoclidus body and glow assets were then confirmed byte-for-byte inside the JAR. Source commit `6827c16822962bce65088b3d61bd817dc87d39ba` adds mandatory renderer-layer wiring tests and a post-package check for every manifest PNG in each distributable JAR. Build #21 (run `45033353207`) completed successfully on GitHub-hosted `windows-2022`; the strict renderer-layer wiring and post-package texture-byte checks passed. Its tested source commit was `6827c16822962bce65088b3d61bd817dc87d39ba`. Cryptoclidus client rendering and dedicated-server runtime acceptance remain open.

Content clarification: the donor has a spawn egg, `cryptic_fossil` and `cryptoclidus_embryo`. The embryo is the revival item classified as an egg; there is no Cryptoclidus placed egg block or throwable egg entity. The four donor Mesozoic fossil archaeology rarity tables do not list `cryptic_fossil`; do not invent a drop weight. Archaeology loot-table work remains deferred to the final archaeology stage.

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

## Hesperornis acquisition extension — source added, build pending

Historical `old-future-stuff` contains the Hesperornis egg PNG only as orphan art; no egg entity/block or hatch lifecycle is available. UP3 registers it as a plain item and restores the historical Fossilized Footprint relic (66–237 MYA), adds the footprint to Mesozoic archaeology, and connects Footprint → Hesperornis Egg through the Transmogrifier (1 XP / 1,200 ticks). Item models, localization, tags, recipe mapping and Creative Tab entries are included. Do not claim the egg can be placed, thrown or hatched.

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
4. UP3_MOB_CONTENT_AUDIT.md — full 49-mob source, model/renderer/animation, texture, sound, clutch/fossil, recipe/tag, Creative Tab and Paleopedia audit.
5. UP3_RUNTIME_AUDIT_TASKS.md — current outstanding QA gates.
5. UP3_ANUROGNATHUS_PORT_AUDIT.md — historical donor source, UP3 implementation and explicit behavior boundary.
6. UP3_CRYPTOCLIDUS_PORT_AUDIT.md — current Cryptoclidus implementation and donor comparison.
7. UP3_ARTHROPLEURA_PORT_AUDIT.md — Arthropleura donor comparison, content boundary and open acceptance gates.
8. UP3_KIMMERIDGE_PORT_AUDIT.md — current target versus pinned UP2 2.0.0 wall-attachment and life-cycle behavior.
9. UP3_REFERENCE_LOCK.json
10. UP3_UV_MAPPING_RULES.md

UP3_HANDOFF.md is only a pointer to this file. UP3_MIGRATION_LOG.md, UP3_MIGRATION_AUDIT.md, UP3_RESOURCE_AUDIT.md and UP3_RUNTIME_TEST_FINDINGS.md are historical technical records; their old branch names, counts, priority orders, runner notes and pending/successful build statements are not current status unless independently confirmed against live main and Actions.

Historical AP preparation documents are reference-only. Do not start AP integration.

## 8. Documentation maintenance

After a source, build or runtime milestone, update the appropriate current status document in the same focused commit. Put historical detail in the migration/resource journal, but keep the current status and next action only in the authoritative documents above. Do not append a new contradictory "current state" section to the bottom of an already stale file.

Antarctopelta is removed from the active UP3 target. The former mob and UP3-only revival experiment are historical and must not be restored implicitly. See the historical audit documents only when investigating the deletion.


## Coelophysis combat implementation

See `UP3_COELOPHYSIS_COMBAT_AUDIT.md` for the species-local target rules, randomized tail-whip implementation, damage/cooldowns, animation wiring and remaining verification gates.
