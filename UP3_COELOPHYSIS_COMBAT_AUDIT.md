# Coelophysis combat implementation audit

Last updated: 2026-11-28  
Target: Minecraft 1.20.1 / Forge 47.x / Java 17  
Working branch: main

## Implemented behavior

- Adult Coelophysis naturally acquires rabbits as prey through the existing `PrehistoricNearestAttackableTargetGoal`.
- It does not passively acquire players or other creature types.
- It can retaliate against the most recent player attacker through `HurtByTargetGoal`. Creative and spectator players are excluded. Tamed, pacified and baby Coelophysis do not initiate retaliation.
- When the current target is the recent eligible player attacker, the species-local panic override lets retaliation run instead of immediately fleeing. Stale previous attackers do not suppress panic, and environmental panic from fire/freezing remains enabled; non-player damage retains the existing panic response.
- Combat reuses the shared `AttackGoal` base. The species-specific goal handles rabbit pursuit, player retaliation pursuit, path recalculation, attack timing and damage; no shared goal implementation or shared Dromaeosaurus target tag was modified.
- Player pursuit is limited to 32 blocks from Coelophysis. Attacks require line of sight and a target within the 3.5-block tail reach (plus half the target width).
- The two tail-whip clips are independently and uniformly selected at each attack. Consecutive repeats are allowed; there is no forced alternating sequence.
- Damage is applied once, server-side, on attack tick 3 of the locked 17-tick tail-whip clip. There is no pending five-tick preparation state: when the target enters tail reach, the goal selects and starts one original mirrored clip in that same goal tick while preserving the chase. During the clip a valid stored target keeps Coelophysis running and pathing; only an invalid stored target enters the `holdPosition()` fallback. The original two clips retain their keyframes.
- Tail-whip 1 uses 50% of the 8-point attack attribute (4 damage), 0.35 knockback and a random 9–13 tick recovery.
- Tail-whip 2 uses 62.5% of the attack attribute (5 damage), 0.45 knockback and a random 14–20 tick recovery.
- Existing synchronized `ATTACK_STATE` drives client animation selection. Both already-declared `SmoothAnimationState` fields are now updated by the entity and both animation definitions are invoked by the model.
- Existing Dromaeosaurus-derived ambient, hurt and death sounds are unchanged. No Coelophysis attack sound/resource exists, so this change does not register or play an unrelated species sound.

## Historical animation inventory

The complete animation-definition list was checked against the read-only `old-future-stuff` archive at commit `dee4e3a02a5ef460f213090be8ae4e10f58b3f1e`. All seven original definitions remain present in UP3 without renaming or keyframe edits:

| Animation | Duration |
|---|---:|
| `BABY_TRANSFORM` | Static pose |
| `IDLE` | 4.0 s |
| `WALK` | 1.0 s |
| `RUN` | 0.5 s |
| `SLEEP` | 1.0 s |
| `TAIL_WHIP_BLEND1` | 0.8333 s |
| `TAIL_WHIP_BLEND2` | 0.8333 s |

The two tail-whip definitions are mirrored alternatives and retain their original tail-only channels.

## Existing animation evidence

`TAIL_WHIP_BLEND1` and `TAIL_WHIP_BLEND2` are both 0.8333-second definitions. Their keyframe timings match; their tail rotations are mirrored. They are implemented as left/right alternatives of one tail-whip attack type, not invented as a bite plus tail attack. Both definitions contain only `tail1`, `tail2` and `tail3` channels; neither contains an arm/body attack pose.

## Aggro chase / attack locomotion and IDLE coverage — 2026-11-28

The user reproduced a T-pose not only during the tail-whip, but while Coelophysis approaches a target and immediately before/after the strike. The cause is in the client animation-state lifecycle:

- `setupAnimationStates()` previously disabled IDLE whenever `isRunning()` was true, except during an active tail-whip. The attack-only exception meant IDLE was unavailable through most of the aggressive chase and recovery.
- The shared `UP2Model.animateWalk()` applies RUN/WALK only when both `limbSwing` and `limbSwingAmount` are nonzero. During acceleration, braking or a temporary zero-stride frame, it applies no locomotion pose.
- Since the model resets every ModelPart at the start of `setupAnim()`, a zero-stride frame with RUNNING true and IDLE disabled has no base pose and exposes the reset/T-pose.

The correction covers the whole aggressive movement lifecycle:

- Coelophysis now keeps `idleAnimationState` active on every non-sleeping client tick, including target pursuit, attack and recovery. This also lets the IDLE animation clock continue to advance while RUNNING.
- Whenever `isRunning()` is true **or** an attack state is active, the model applies RUN while RUNNING or WALK otherwise, followed by IDLE at the complementary weight `1 - locomotionWeight`.
- `locomotionWeight` uses the same `limbSwingAmount * 2.5` clamp as `animateWalk()` and is forced to zero when `limbSwing` is zero. Thus the IDLE layer becomes 100% on a zero-stride frame, including while the chase flag is still active.
- When neither RUNNING nor attacking, the original calm RUN/WALK/IDLE branch remains unchanged.
- The two original tail-whip clips remain applied after the base pose. Their keyframes and tail-only channels (`tail1`, `tail2`, `tail3`) are unchanged.

This fixes the code path that can produce the reported pre-strike and post-strike T-pose; it still requires the user's in-game acceptance on a new build.

## Historical parity gate

The historical-source verifier remains strict. Its Coelophysis entity adapter removes only the exact UP3 goal registration, player-retaliation predicate, attack-state setup and their added imports before comparing with the pinned historical entity. Its model adapter removes only the two approved tail-whip animation calls before comparing the remaining model source. Each adapter fails closed if an expected fragment is absent, duplicated or changed; geometry, UVs, textures, renderer code and all unrelated source remain compared normally.

## Scope boundaries

No shared entity tags, shared `AttackGoal`, other species, spawn rules, sounds, items, eggs, fossils or Paleopedia content were changed. This combat extension is target-side behavior for the historical Coelophysis source, not historical-donor parity.

## Verification status

- Build #253 (run `46163153606`, tested source `4d3c69eff103e655edcea7f9194ecbd7d412a152`) passed the complete GitHub-hosted `windows-2022` / Java 17 pipeline, including source/model/renderer/atlas/UV gates, DataGen, resource validation, Forge build, JAR integrity/checksums and private Release publication. The user confirmed in-game that the Coelophysis chase → stop → tail-whip sequence now works correctly.
- The user's in-game test of Build #252 showed that the attack-only IDLE complement was insufficient: T-pose could still appear during aggressive approach and around attack recovery. The current source correction keeps IDLE active throughout non-sleeping ticks and applies the complementary locomotion/IDLE base whenever RUNNING or attacking. This correction is committed as `6e0c0fbb30cfadf2a38c6f09bc1749d86b0c3830` and still needs exact-HEAD CI plus in-game acceptance.
- Hesperornis land behavior remains restored to `PrehistoricMoveControl` / `PrehistoricLookControl` and inherited `PrehistoricBodyRotationControl`; water controls are unchanged. The newly reported wandering jerk is not modified in this Coelophysis-only pass.
- Static Coelophysis combat and user-reported regression tests are executed by the strict source-pair CI gate.
- The source/build pipeline does not prove launched-client animation playback, dedicated-server behavior or in-world combat. Re-test the full Coelophysis chase → stop → tail-whip → recovery sequence in the Forge client after a build of the new source.
- Build #248 and earlier remain historical baselines; Build #252 is the last successful package before this latest source correction.


## Post-fix runtime acceptance — 2026-11-28

The user tested Build #253 and confirmed the aggressive approach, stop, tail-whip and recovery presentation is now correct. This is in-game acceptance of the Coelophysis pose fix, not evidence for any later revival-content changes. Fossil/egg acquisition is documented separately in `UP3_COELOPHYSIS_REVIVAL_AUDIT.md`.
