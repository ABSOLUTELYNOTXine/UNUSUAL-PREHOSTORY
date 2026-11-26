# UP3 current work order

Last reconciled: 2026-11-26  
Repository: `ABSOLUTELYNOTXine/UNUSUAL-PREHOSTORY`  
Branch: `main`  
Target: Minecraft 1.20.1 / Forge 47.x / Java 17

## P0 — current user-reported fixes

1. **Fossilized Footprint tooltip.** The explanatory sentence is removed; the age line remains plain, non-italic gray text. Source change is committed; exact-HEAD CI and in-game verification are pending.
2. **Tranquility shader.** The post-chain JSON matches the pinned original. `ClientProxy.clientInit()` manually registers a `ClientForgeEvents` instance, so its instance `postRenderStage` handler is registered; the earlier suspicion that it was never registered was incorrect. The reported no-shader behavior is still open and needs comparison with the user's working 1.20.1 JAR plus in-game verification. Do not change the already-matching JSON without new evidence.
3. **Ammonite variants.** User reports they still do not work. The five model classes and variant-aware renderer exist, but there are no Ammonite entries under the target `mob_variant` data registry, and the pinned donor also lacks them. Without registry entries, `getVariantModelKey()` has no variant record and the renderer falls back to `hoplites`. Extract the actual variant records and selection behavior from the user's latest working Minecraft 1.20.1 JAR; do not invent names, weights or conditions.
4. **Hesperornis variants.** User reports red/orange variants do not work. The two atlases exist but there are no Hesperornis variant registry JSON records in pinned old-main or historical old-future source, so the renderer falls back to orange. A separate NBT bug was found: `Hesperornis.readAdditionalSaveData` omitted `super.readAdditionalSaveData`, bypassing the shared `PrehistoricMob` variant-ID restoration; the parent call is being restored. The actual variant entries and spawn conditions still require the user's working 1.20.1 JAR.
5. **Hesperornis Egg placement.** Current UP3 registers the egg as a plain item, and the original archives only prove the egg PNG exists. It cannot be placed in this implementation. Inspect the intended 1.20.1 behavior in the user's working JAR before implementing the correct block/item behavior. Do not substitute an invented hatch lifecycle.

6. **Unblock exact-HEAD CI.** The latest run `45885716392` failed at `Bananogmius.java:34` because the already-present historical source uses the removed `PathType` class name. Only the compile compatibility change to Forge 1.20.1 `BlockPathTypes` is allowed; this is not a return to Bananogmius feature work.

## Explicit species decisions

- **Coelophysis — active again by explicit user reversal on 2026-11-26.** Preserve its source/registrations. Once the P0 fixes are finished, perform a full source, AI, behavior, model, animation, texture, audio and runtime audit. No closed-eyes texture/overlay exists; user may supply it later.
- **Bananogmius — excluded from further content work.** Do not expand or schedule the species; only the narrow compile fix above is in scope because its existing class currently blocks the full project build.
- **Dimorphodon — deferred.** The user states a working Minecraft 1.20.1 implementation already exists and that the later task should transfer those existing files. Do not activate the current incomplete UP3 WIP now. When resumed, use the actual supplied 1.20.1 source as the basis.
- **Eryon — retired by the user on 2026-11-26.** Keep the unfinished WIP dormant.

Dimorphodon remains deferred for a later transfer from the user's existing working 1.20.1 implementation. Eryon remains retired. Do not build a speculative future-mob backlog.

## Build/source reference

Build #194 (run `45879235036`) passed the complete Windows 2022 / Java 17 Forge build pipeline for source commit `dece819bfe9ea628586cfae643bd4787ae6f3735`. Subsequent changes on `main` are not covered by that build. The current branch must receive a new exact-HEAD build before claiming current compile/package validation.

Actions: https://github.com/ABSOLUTELYNOTXine/UNUSUAL-PREHOSTORY/actions/runs/45879235036  
Private Release: https://github.com/ABSOLUTELYNOTXine/UNUSUAL-PREHOSTORY/releases/tag/up3-test-45879235036-attempt-1

## General port gate

Do not add a species because a name, registration or Spawn Egg exists. Verify entity behavior, inherited dependencies, model, renderer, animation, required texture/audio, registrations, tags, recipes and source licensing from a pinned source. A successful compile is not in-world acceptance.

Keep `original-mods` read-only. GitHub Actions must use GitHub-hosted `windows-2022` runners and Java 17 only. Do not use Linux, WSL or self-hosted runners.
