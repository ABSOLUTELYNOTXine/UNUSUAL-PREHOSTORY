# UP3 project progress

Last reconciled: 2026-11-29  
Repository: `ABSOLUTELYNOTXine/UNUSUAL-PREHOSTORY`  
Branch: `main`  
Target: Minecraft 1.20.1 / Forge 47.x / Java 17

> **Ichthyosaurus taming correction (2026-11-29):** the body atlas uses the requested historical old-future-stuff source and the visible rider offset is lowered without changing the passenger hitbox. Bone taming now follows the basic vanilla wolf pattern: each survival attempt directly shrinks one bone, rolls a 1-in-3 chance, and uses inherited TamableAnimal event `6` for failure smoke or `7` for success hearts. The 25-tick no-op cooldown and custom persisted attempt counter are removed. Fish buckets remain excluded; the piscivore tag remains for ordinary feeding; adult owner-only mounting is unchanged. Exact-HEAD CI and in-game checks remain required.
>
> **Mosasaurus full water-movement correction (2026-11-29):** the uploaded UP2 1.4.3 JAR now governs both aquatic AI and swim presentation. Movement speed, baby panic, leap, BreathAirGoal, food attraction and free-swim range/interval are restored to donor parameters. The model now matches the donor's water/bubble animation gate, swim/fast-swim speeds and amplitudes, smooth idle animation, body pitch divisor and lack of manual head rotation; tail yaw was already matching. AP bite/grab, target selection and attack behavior remain unchanged. Exact-HEAD CI and in-game swimming/corner/surface checks remain pending.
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
20. Mosasaurus (scoped AP exception; current source port; CI/runtime verification pending)
21. Woolly Mammoth (pinned UP2 old-main source integration; CI/runtime verification pending)
22. Ichthyosaurus (pinned UP2 old-main source integration; CI/runtime verification pending)

**Latest exact-HEAD validation:** Build #284 (run `46257189455`, tested source `050b4eed72093a9176924bf288c7c66abfeda2ae`) passed the full GitHub-hosted `windows-2022` / Java 17 pipeline. This includes the corrected Brontoscorpio/Rhizodus/Thylacine texture provenance and animation playback calls. The user subsequently confirmed all three work in-game; they are runtime-accepted based on the user's report. Release: https://github.com/ABSOLUTELYNOTXine/UNUSUAL-PREHOSTORY/releases/tag/up3-test-46257189455-attempt-1.

**Mosasaurus has now been source-integrated from pinned AP commit 34c67daacb9e93ccbd1aaceec12a53b13e608fda.** Its Forge 1.20.1 entity, AI, model, animations, renderer, AP-namespaced spawn egg/embryo/Surge Fossil and Transmogrifier recipe are connected, but this new source has not yet passed CI or in-world testing. See UP3_MOSASAURUS_PORT_AUDIT.md.

**New 2026-11-29 source ports:** Mosasaurus (scoped AP exception), Woolly Mammoth and Ichthyosaurus are included in the current combined UP3 source update. Build #286 on the Mosasaurus-only commit failed during compilation because `UP3Poses.GRAB_END.get()` was unavailable; the new Pose adapter and the two UP2 donor species are included in the current combined source update. This combined update has not yet passed CI and is not runtime-accepted. See `UP3_MOSASAURUS_PORT_AUDIT.md`, `UP3_WOOLLY_MAMMOTH_PORT_AUDIT.md` and `UP3_ICHTHYOSAURUS_PORT_AUDIT.md`.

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
