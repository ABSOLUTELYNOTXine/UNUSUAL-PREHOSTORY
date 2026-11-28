# UP3 current work order

Last reconciled: 2026-11-28  
Repository: `ABSOLUTELYNOTXine/UNUSUAL-PREHOSTORY`  
Branch: `main`  
Target: Minecraft 1.20.1 / Forge 47.x / Java 17

## P0 — current user-reported fixes

1. **Fossilized Footprint tooltip.** The explanatory sentence is removed; the age line remains plain, non-italic gray text. Source change is committed; exact-HEAD CI and in-game verification are pending.
2. **Tranquility shader.** The post-chain JSON matches the pinned original. `ClientProxy.clientInit()` manually registers a `ClientForgeEvents` instance, so its instance `postRenderStage` handler is registered; the earlier suspicion that it was never registered was incorrect. The reported no-shader behavior is still open and needs comparison with the user's working 1.20.1 JAR plus in-game verification. Do not change the already-matching JSON without new evidence.
3. **Ammonite variants.** User reports they still do not work. The five model classes and variant-aware renderer exist, but there are no Ammonite entries under the target `mob_variant` data registry, and the pinned donor also lacks them. Without registry entries, `getVariantModelKey()` has no variant record and the renderer falls back to `hoplites`. Extract the actual variant records and selection behavior from the user's latest working Minecraft 1.20.1 JAR; do not invent names, weights or conditions.
4. **Hesperornis variants.** The two atlases exist but there are no Hesperornis mob_variant JSON records, so the renderer falls back to orange. Two code bugs are fixed: readAdditionalSaveData now calls the shared parent reader (commit 629ce78), and the redundant subclass finalizeSpawn variant selection was removed in commit 76a6e92. The actual red/orange variant entries and spawn conditions still require the user's working 1.20.1 JAR.
5. **Hesperornis Egg placement.** Current UP3 registers the egg as a plain item, and the original archives only prove the egg PNG exists. It cannot be placed in this implementation. Inspect the intended 1.20.1 behavior in the user's working JAR before implementing the correct block/item behavior. Do not substitute an invented hatch lifecycle.

6. **Exact-HEAD CI.** Build #209 (run `46081186883`, source `6ff381b971e6fc010b9fd1dbcd0d7cef1ddf64e5`) passed the complete GitHub-hosted `windows-2022` / Java 17 pipeline, including all five Coelophysis combat regression tests, strict historical visual/source comparison, DataGen/resource checks, UV audit, Forge build and JAR verification/publication.

## Explicit species decisions

- **Coelophysis — active; source and package build-verified.** It hunts rabbits, retaliates only against an eligible player attacker, and randomly selects either existing mirrored tail-whip animation. Both attack states are connected to the entity and model; damage, hit timing, recovery, pathing and chase limits are documented in `UP3_COELOPHYSIS_COMBAT_AUDIT.md`. Build #209 and all five focused combat tests passed; only client/server runtime acceptance remains.
- **Bananogmius — excluded from the active project scope.** The user states there is no usable complete implementation with the required code, animations and behavior to port. Residual partial files in the archive/current target do not make it an approved port; do not schedule or extend it. Only keep the minimal compile API correction while those WIP files remain.
- **Dimorphodon — deferred.** The user states a working Minecraft 1.20.1 implementation already exists and that the later task should transfer those existing files. Do not activate the current incomplete UP3 WIP now. When resumed, use the actual supplied 1.20.1 source as the basis.
- **Eryon — retired by the user on 2026-11-26.** Keep the unfinished WIP dormant.

Dimorphodon remains deferred for a later transfer from the user's existing working 1.20.1 implementation. Eryon remains retired. Do not build a speculative future-mob backlog.

## Build/source reference

Build #209 (run `46081186883`, source commit `6ff381b971e6fc010b9fd1dbcd0d7cef1ddf64e5`) passed the complete GitHub-hosted `windows-2022` / Java 17 pipeline. The Coelophysis combat regression suite passed 5/5 tests; Forge DataGen, strict resource/model/sound validation, ModelPart UV audit, Gradle build, distributable JAR integrity/checksum validation, Actions artifact upload and private test Release publication all succeeded. In-world client/server AI and animation acceptance remain separate.

Actions: https://github.com/ABSOLUTELYNOTXine/UNUSUAL-PREHOSTORY/actions/runs/46081186883
Private Release: https://github.com/ABSOLUTELYNOTXine/UNUSUAL-PREHOSTORY/releases/tag/up3-test-46081186883-attempt-1

Actions: https://github.com/ABSOLUTELYNOTXine/UNUSUAL-PREHOSTORY/actions/runs/45879235036  
Private Release: https://github.com/ABSOLUTELYNOTXine/UNUSUAL-PREHOSTORY/releases/tag/up3-test-45879235036-attempt-1

## General port gate

Do not add a species because a name, registration or Spawn Egg exists. Verify entity behavior, inherited dependencies, model, renderer, animation, required texture/audio, registrations, tags, recipes and source licensing from a pinned source. A successful compile is not in-world acceptance.

Keep `original-mods` read-only. GitHub Actions must use GitHub-hosted `windows-2022` runners and Java 17 only. Do not use Linux, WSL or self-hosted runners.
