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

6. **Exact-HEAD CI.** The obsolete Bananogmius PathType import was changed to BlockPathTypes in 629ce78. The source-comparison adapter was corrected in 76a6e92, and its regression tests were fixed in 94d917c. The strict source-pair gate and standalone UV audit now pass on 94d917c; Forge DataGen is still running in Actions run 45888348179.

## Explicit species decisions

- **Coelophysis — active again by explicit user reversal on 2026-11-26.** Preserve its source/registrations. Once the P0 fixes are finished, perform a full source, AI, behavior, model, animation, audio and runtime audit. The user supplied body and closed-eyes atlases; renderer sleep switching is wired, pending exact-HEAD build and in-game verification.
- **Bananogmius — excluded from the active project scope.** The user states there is no usable complete implementation with the required code, animations and behavior to port. Residual partial files in the archive/current target do not make it an approved port; do not schedule or extend it. Only keep the minimal compile API correction while those WIP files remain.
- **Dimorphodon — deferred.** The user states a working Minecraft 1.20.1 implementation already exists and that the later task should transfer those existing files. Do not activate the current incomplete UP3 WIP now. When resumed, use the actual supplied 1.20.1 source as the basis.
- **Eryon — retired by the user on 2026-11-26.** Keep the unfinished WIP dormant.

Dimorphodon remains deferred for a later transfer from the user's existing working 1.20.1 implementation. Eryon remains retired. Do not build a speculative future-mob backlog.

## Build/source reference

Build #202 (run `45888348179`) passed the complete Windows 2022 / Java 17 Forge build pipeline for source commit `94d917c4ee511b715dafbaff6c9b57cad10dc2e0`. Current HEAD `3bf021cc89a57b33068f0bc660373117a3d6ea94` is being checked by exact-HEAD Build #204 (run `46075576431`); the strict source-pair gate has passed and Forge DataGen is in progress. Do not claim a current distributable until Build #204 completes.

Actions: https://github.com/ABSOLUTELYNOTXine/UNUSUAL-PREHOSTORY/actions/runs/45879235036  
Private Release: https://github.com/ABSOLUTELYNOTXine/UNUSUAL-PREHOSTORY/releases/tag/up3-test-45879235036-attempt-1

## General port gate

Do not add a species because a name, registration or Spawn Egg exists. Verify entity behavior, inherited dependencies, model, renderer, animation, required texture/audio, registrations, tags, recipes and source licensing from a pinned source. A successful compile is not in-world acceptance.

Keep `original-mods` read-only. GitHub Actions must use GitHub-hosted `windows-2022` runners and Java 17 only. Do not use Linux, WSL or self-hosted runners.
