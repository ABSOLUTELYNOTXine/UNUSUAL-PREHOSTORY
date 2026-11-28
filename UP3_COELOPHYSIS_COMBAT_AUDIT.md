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

## Attack locomotion / idle layering — 2026-11-28

During an active tail-whip, the model preserves ordinary locomotion selection and the original complementary idle blend:

- RUN is selected while the entity's RUNNING flag is true; WALK is selected otherwise. The chosen movement clip is applied through the existing `animateWalk` path, which ignores a zero `limbSwing` or zero `limbSwingAmount`.
- The full-body IDLE animation is always applied after that locomotion attempt and before the tail-whip clip. Its weight is complementary to the locomotion amount, matching the ordinary non-attack model branch.
- When the walk-animation phase input is exactly zero, the idle blend receives zero locomotion amount for that frame. This prevents `animateWalk`'s zero-phase guard from leaving the reset pose visible.
- During deceleration, the RUN/WALK blend decreases with `limbSwingAmount` while IDLE fills the remaining weight. When movement reaches zero, IDLE is the complete base pose.
- `setupAnimationStates()` keeps IDLE active for the duration of an attack even while the AI RUNNING flag remains true, so the base animation is available while chasing, braking or holding position.
- The tail-whip clips are layered after both base animations. Their historical keyframes remain unchanged and their channels remain restricted to `tail1`, `tail2` and `tail3`.

The Build #236 chase-during-strike behavior remains unchanged: a valid stored target keeps navigation active during the locked clip; an invalid target enters `holdPosition()`. The attack does not restart or select a different tail clip during the swing.

## Historical parity gate

The historical-source verifier remains strict. Its Coelophysis entity adapter removes only the exact UP3 goal registration, player-retaliation predicate, attack-state setup and their added imports before comparing with the pinned historical entity. Its model adapter removes only the two approved tail-whip animation calls before comparing the remaining model source. Each adapter fails closed if an expected fragment is absent, duplicated or changed; geometry, UVs, textures, renderer code and all unrelated source remain compared normally.

## Scope boundaries

No shared entity tags, shared `AttackGoal`, other species, spawn rules, sounds, items, eggs, fossils or Paleopedia content were changed. This combat extension is target-side behavior for the historical Coelophysis source, not historical-donor parity.

## Verification status

- Build #248 (run `46150796107`, exact source `0cd6c4826e3e5888ca0a5bad1913c1d6732fce02`) passed the GitHub-hosted `windows-2022` / Java 17 source, DataGen, resource, UV, Forge build, JAR integrity, checksum and Release gates.
- The user's in-game test of Build #248 exposed a T-pose during the attack stop transition. The current source patch restores the complementary full-body IDLE layer under RUN/WALK and keeps the tail clips last; exact-HEAD CI is pending.
- The same in-game test rejected the newly added Hesperornis body-yaw lock. The current source restores `PrehistoricMoveControl` / `PrehistoricLookControl` on land, removes the species-local land controllers, and inherits the default `PrehistoricBodyRotationControl`; water controls are unchanged. Exact-HEAD CI is pending.
- Static Coelophysis combat and user-reported regression tests are executed by the strict source-pair CI gate.
- The source/build pipeline does not prove launched-client animation playback, turn response, dedicated-server behavior or in-world combat. Re-test Hesperornis land movement and Coelophysis tail-whip movement/stop transitions in the Forge client after the new build.
- Historical Build #245 (run `46148199673`, source `c33003919a2aaf4714c60c71591dc822ad711d07`) and Build #236 (run `46143565672`, source `819eeadf75f5871946e5676e67d9d7b6b4be50fc`) remain earlier successful baselines only; neither contains the latest corrections.
