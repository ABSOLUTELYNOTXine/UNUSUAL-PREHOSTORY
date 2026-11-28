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
- Damage is applied once, server-side, on attack tick 3 of the locked 17-tick tail-whip clip. There is no pending five-tick preparation state: when the target enters tail reach, the goal stops navigation and horizontal motion first, then sets the selected attack state in that same tick. The original two clips retain their keyframes.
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

## Attack-pose layering correction — 2026-11-28

The goal stops navigation during the strike, so the movement animation normally receives no useful limb-swing input. The renderer therefore reset the model to its default pose, exposing the model's horizontal arm pivots as a T-pose while the tail alone kept animating. The model now drives the existing RUN animation from `ageInTicks` with a full base factor while `getAttackState() != 0`, then applies the existing tail-only animation on top. Outside a strike, the original entity-driven walk/run animation path is unchanged. The two historical tail clips themselves are not modified.

The strict historical model adapter removes only this exact attack-state RUN base branch and the two approved tail-whip calls before comparing the remaining model. The regression test fails closed if the new branch or either clip hook drifts.

## Stop-and-tail-whip state machine — 2026-11-28

The old pending five-tick pause was removed. When the target enters tail reach, `beginTailWhip` chooses one of the two mirrored clips, locks its state and target, stops navigation, clears horizontal velocity and holds the move-control destination at the current position. Only after the stop is applied does it set the synchronized attack state, in the same goal tick. The goal then remains in that attack state for the full 17 ticks; a target switch or temporary range loss does not abort the clip or trigger a new selection. The stored target receives one server-side hit on attack tick 3 only if it is still alive and within reach/line of sight; otherwise the swing completes and can miss. After the clip, the existing attack-specific recovery is used.

During the swing, the entity keeps its existing `IDLE` animation state active and the model plays `IDLE` as the stationary body/limb base, then applies the original tail-only `TAIL_WHIP_BLEND1/2` overlay. The forced RUN base pose from the prior iteration is removed. Neither original tail-whip keyframe definition was changed.


## Historical parity gate

The historical-source verifier remains strict. Its Coelophysis entity adapter removes only the exact UP3 goal registration, player-retaliation predicate, attack-state setup and their added imports before comparing with the pinned historical entity. Its model adapter removes only the two approved tail-whip animation calls before comparing the remaining model source. Each adapter fails closed if an expected fragment is absent, duplicated or changed; geometry, UVs, textures, renderer code and all unrelated source remain compared normally.

## Scope boundaries

No shared entity tags, shared `AttackGoal`, other species, spawn rules, sounds, items, eggs, fossils or Paleopedia content were changed. This combat extension is target-side behavior for the historical Coelophysis source, not historical-donor parity.

## Verification status

- Initial combat wiring and its five original regression tests passed in Build #209. The later five-tick pending pause was superseded after the user's in-game report. The current single-clip stop-and-whip state machine and IDLE-base layering passed 7/7 focused combat tests in exact-HEAD Build #231.
- Previous baseline Build #209 (run `46081186883`, commit `6ff381b971e6fc010b9fd1dbcd0d7cef1ddf64e5`) passed on GitHub-hosted Windows 2022 / Java 17, including DataGen, strict source-pair validation, JSON/resource validation, UV audit, Gradle build, distributable JAR checksums, Actions artifact and private Release.
- Exact-HEAD Build #231 (run `46140324323`, source commit `55cc44f823cb3d2fbdc45770181ef778810cfc47`) passed on GitHub-hosted `windows-2022` / Java 17. The Coelophysis suite passed 7/7; strict source-pair, resource, DataGen, JSON, UV, Forge build, packaged-texture, JAR integrity/checksum, artifact upload and private Release gates all passed.
- In-world AI, actual stop/animation timing, tail hit-area feel, client animation playback and dedicated-server behavior remain untested and must not be inferred from CI. Build #231 verifies source and packaging, not actual gameplay.
- Static Coelophysis combat regression tests are executed by the strict source-pair CI gate.
- Dedicated-server startup, Forge client model bake, client animation playback and actual in-world AI/damage behavior remain separate runtime checks; not inferred from source or CI alone.
- Build #231 private Release: https://github.com/ABSOLUTELYNOTXine/UNUSUAL-PREHOSTORY/releases/tag/up3-test-46140324323-attempt-1
- Main JAR: https://github.com/ABSOLUTELYNOTXine/UNUSUAL-PREHOSTORY/releases/download/up3-test-46140324323-attempt-1/Unusual-Prehistory-2-1.20.1-1.4.3.jar
- All-in-one JAR: https://github.com/ABSOLUTELYNOTXine/UNUSUAL-PREHOSTORY/releases/download/up3-test-46140324323-attempt-1/Unusual-Prehistory-2-1.20.1-1.4.3-all.jar
