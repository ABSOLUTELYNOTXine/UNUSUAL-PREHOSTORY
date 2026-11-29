# UP3 project progress

Last reconciled: 2026-11-29  
Repository: `ABSOLUTELYNOTXine/UNUSUAL-PREHOSTORY`  
Branch: `main`  
Target: Minecraft 1.20.1 / Forge 47.x / Java 17

> **FIXED STARTING BASELINE — BUILD #311 (2026-11-29):** Set this build as the starting point for all subsequent UP3 work. GitHub Actions run `46297298975` completed successfully on hosted `windows-2022` / Java 17 from tested HEAD `9f04b294532c0dac0cfa188c2eea5c565f48ea6a`. It includes Ichthyosaurus taming source commit `d88bcfbd4dfe2299489f4a46c669eb50c50d15f6`. The full CI pipeline passed source/donor checks, model/renderer/atlas/UV checks, DataGen, generated resources, strict JSON/resource validation, UV audit, Forge compilation, JAR/checksum checks, artifact upload and test Release publication. CI/build acceptance is confirmed; runtime acceptance is recorded separately in the developer-confirmed update below.
> - Actions run: https://github.com/ABSOLUTELYNOTXine/UNUSUAL-PREHOSTORY/actions/runs/46297298975
> - Test Release: https://github.com/ABSOLUTELYNOTXine/UNUSUAL-PREHOSTORY/releases/tag/up3-test-46297298975-attempt-1
> - Recommended all-in-one JAR: https://github.com/ABSOLUTELYNOTXine/UNUSUAL-PREHOSTORY/releases/download/up3-test-46297298975-attempt-1/Unusual-Prehistory-2-1.20.1-1.4.3-all.jar
> - Standard JAR: https://github.com/ABSOLUTELYNOTXine/UNUSUAL-PREHOSTORY/releases/download/up3-test-46297298975-attempt-1/Unusual-Prehistory-2-1.20.1-1.4.3.jar
> - SHA-256 manifest: https://github.com/ABSOLUTELYNOTXine/UNUSUAL-PREHOSTORY/releases/download/up3-test-46297298975-attempt-1/DISTRIBUTABLE_SHA256SUMS.txt
> - Actions artifact: https://github.com/ABSOLUTELYNOTXine/UNUSUAL-PREHOSTORY/actions/runs/46297298975/artifacts/15324578645
>
> **Runtime acceptance update — 2026-11-29:** the developer confirmed in-game that Ichthyosaurus, Mosasaurus and Woolly Mammoth all work correctly. The developer also confirms the rest of the existing UP3 content works; the only acknowledged exception is Hesperornis's brief whole-body snap during sideways walking. Do not reopen that issue unless explicitly requested.

> **Future port source policy (2026-11-29):** all new creature ports must use only the pinned, read-only `original-mods/Unusual-Prehistory-2-old-future-stuff/` archive at commit `dee4e3a02a5ef460f213090be8ae4e10f58b3f1e`. `old-main` remains historical provenance/comparison material for creatures already integrated from it, not a source for new ports. AP Mosasaurus remains a closed existing exception; no new AP ports are authorized. Explicit exclusions and pauses remain in force.
>
> **Ichthyosaurus taming correction (2026-11-29):** the body atlas uses the requested historical old-future-stuff source and the visible rider offset is lowered without changing the passenger hitbox. Bone taming follows the basic vanilla wolf pattern: each survival attempt directly consumes one bone, rolls a 1-in-3 chance, and uses inherited TamableAnimal event `6` for failure smoke or `7` for success hearts. The 25-tick no-op cooldown and custom persisted attempt counter are removed. Fish buckets remain excluded; the piscivore tag remains for ordinary feeding; adult owner-only mounting is unchanged. The source fix passed Build #311 CI; bone consumption, particles, client startup and seat behavior still require in-game confirmation.
>
> **Mosasaurus full water-movement correction (2026-11-29):** the uploaded UP2 1.4.3 JAR governs aquatic AI and swim presentation. Movement speed, baby panic, leap, BreathAirGoal, food attraction and free-swim range/interval match donor parameters. The model matches the donor's water/bubble animation gate, swim/fast-swim speeds and amplitudes, smooth idle animation, body pitch divisor and lack of manual head rotation; tail yaw was already matching. AP bite/grab, target selection and attack behavior remain unchanged. This correction passed Build #311 CI; in-game swimming, cornering and surface behavior remain unverified.
>
## Current count

- **22 species source-integrated** into the UP3 work. This counts species with their mob/entity implementation connected to the project, not every pre-existing registration in the base mod.
- **2 species temporarily paused:** Coelophysis and Austroraptor.
- **3 other species are not active for separate reasons:** Bananogmius is excluded because no usable complete implementation is available; Eryon was retired by the developer; Dimorphodon is deferred until the developer's existing working Minecraft 1.20.1 implementation is supplied.

Coelophysis is source-integrated but paused because its recent development work became disproportionately complex. Austroraptor was removed from the active integration queue because of persistent 360-degree wandering/turning behavior; it remains paused, not an approved active port. Neither pause should be confused with Bananogmius' lack of a complete donor implementation, Eryon's retirement or Dimorphodon's later source-transfer plan.

## Integrated roster (22)

1. Ampyx
2. Aquilolamna
3. Cryptoclidus
4. Hesperornis
5. Hynerpeton
6. Lorrainosaurus
7. Nihohae
8. Saltopus
9. Coelophysis
10. Setapedites
11. Ammonite
12. Cameroceras
13. Giant Campanile
14. Anurognathus
15. Arthropleura
16. Pachyrhinosaurus
17. Brontoscorpio
18. Rhizodus
19. Thylacine
20. Mosasaurus (scoped AP exception; Build #311 CI passed; developer-confirmed in-game acceptance)
21. Woolly Mammoth (pinned UP2 old-main historical source integration; Build #311 CI passed; developer-confirmed in-game acceptance)
22. Ichthyosaurus (pinned UP2 old-main historical source integration; Build #311 CI passed; developer-confirmed in-game acceptance)

**Latest exact-HEAD validation:** Build #311 (run `46297298975`, tested source HEAD `9f04b294532c0dac0cfa188c2eea5c565f48ea6a`) passed the full GitHub-hosted `windows-2022` / Java 17 pipeline, including DataGen, strict resource/model/atlas/UV checks, Forge build, JAR/checksum verification, artifact upload and test Release publication. This is the current source/build baseline. The developer subsequently confirmed in-world acceptance of Mosasaurus, Woolly Mammoth and Ichthyosaurus. Release: https://github.com/ABSOLUTELYNOTXine/UNUSUAL-PREHOSTORY/releases/tag/up3-test-46297298975-attempt-1. Build #284 remains the earlier runtime-accepted baseline for Brontoscorpio, Rhizodus and Thylacine.

**Mosasaurus has now been source-integrated from pinned AP commit 34c67daacb9e93ccbd1aaceec12a53b13e608fda.** Its Forge 1.20.1 entity, AI, model, animations, renderer, Spawn Egg, embryo, Surge Fossil and Transmogrifier recipe are connected. The combined source state passed Build #311 CI and was subsequently accepted in-game by the developer. See `UP3_MOSASAURUS_PORT_AUDIT.md`.

**New 2026-11-29 source ports:** Mosasaurus (scoped AP exception), Woolly Mammoth and Ichthyosaurus are included in the combined UP3 source update. Build #286's earlier compile failure on the Mosasaurus-only commit (`UP3Poses.GRAB_END.get()` adapter) was corrected. The combined source state passed exact-HEAD CI in Build #311. The developer subsequently confirmed all three mobs work in-game. See `UP3_MOSASAURUS_PORT_AUDIT.md`, `UP3_WOOLLY_MAMMOTH_PORT_AUDIT.md` and `UP3_ICHTHYOSAURUS_PORT_AUDIT.md`.

**Source-integrated does not mean runtime-accepted.** Each species still has its own client rendering, dedicated-server and in-world acceptance gates; see `UP3_PORT_STATUS.md` and `UP3_RUNTIME_AUDIT_TASKS.md`.

## Paused / deferred / excluded

| Species | State | Reason / boundary |
|---|---|---|
| Coelophysis | Temporarily paused; remains integrated | The user accepted its chase → stop → tail-whip sequence in Build #253, but further work has consumed disproportionate development effort. Leave the mob, model, renderer, animations, behavior and Spawn Egg intact. Do not continue work until explicitly resumed. Its rejected Long Fossil and ordinary throwable egg acquisition chain has been removed. |
| Austroraptor | Temporarily paused; not part of the current 19-species integration count | Removed from the active integration queue because of persistent 360-degree wandering/turning behavior. Keep it on hold; do not reactivate or treat it as integrated until explicitly requested and its behavior can be addressed. Anurognathus was selected as the replacement port at that time. |
| Bananogmius | Excluded | No usable complete code, animation and behavior implementation is available to port. Partial residual files do not count as an integrated species. |
| Eryon | Retired | Explicit developer decision on 2026-11-26. Keep the unfinished WIP dormant. |
| Dimorphodon | Deferred | The developer reports an existing working Minecraft 1.20.1 implementation; resume only by transferring that concrete source. |

## Counting rules

- Count one species once when its entity/mob implementation is source-integrated, even if it has multiple variants, models or helper entities.
- Do not count Spawn Eggs, multipart helpers, projectile entities, fossils or egg items as species.
- Do not count a successful compile or a registry entry as runtime acceptance.
- Keep the 22 integrated species separate from the base mod's overall active entity-registration total.
- Reconcile this document whenever a species is integrated, paused, resumed, excluded, retired or deferred. Update `AI_START_HERE.md` when the authoritative project state changes.
