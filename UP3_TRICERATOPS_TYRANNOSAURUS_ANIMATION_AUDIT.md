# AP animation pre-audit: Triceratops and Tyrannosaurus

Date: 2026-12-03  
Repository: `ABSOLUTELYNOTXine/UNUSUAL-PREHOSTORY`  
Read-only donor: `original-mods/Average-Prehistory-main` at AP commit `34c67daacb9e93ccbd1aaceec12a53b13e608fda`  
Status: source inspection only; neither species has been ported by this audit.

## Summary

| Species | Animation definitions | Referenced by active model | Defined but unused by model |
|---|---:|---:|---:|
| Triceratops | 16 | 4 | 12 |
| Tyrannosaurus | 24 | 20 | 4 |

An unused definition is not, by itself, evidence of intended gameplay. Do not delete it and do not invent a state merely from its constant name. Inspect the keyframes, entity poses, goal/tick transitions and any related renderer layers before deciding whether to connect it.

## Triceratops

Animation sources:
- `client/animations/triceratops/TriceratopsAnimations.java` — 11 definitions.
- `client/animations/triceratops/TriceratopsAttackAnimations.java` — 5 definitions.

The active `TriceratopsModel.setupAnim` references four definitions:
- `BABY_TRANSFORM` — static transform via `applyStatic`.
- `IDLE` — idle state.
- `WALK` — land movement.
- `SWIM` — swimming movement.

The 12 definitions not referenced by the active model are:
- `SHAKE_BLEND`
- `GRAZE_BLEND`
- `CHATTER_BLEND`
- `SIT_START`
- `SIT`
- `SIT_END`
- `RUN`
- `ATTACK_STOMP`
- `WARN_BLEND`
- `CHARGE`
- `SWIPE_LEFT_BLEND`
- `SWIPE_RIGHT_BLEND`

The pinned donor's `Triceratops.registerGoals()` registers Float, FollowParent, WaterAvoidingRandomStroll, LookAtPlayer, RandomLookAround and HurtByTarget. It does not register a melee/attack goal. The entity has an idle animation state; the current model only consumes the four definitions listed above. Therefore, the dormant attack-named definitions must not be wired into a fabricated attack sequence without first establishing the intended behavior from the donor's actual code and keyframes.

## Tyrannosaurus

Animation sources:
- `client/animations/tyrannosaurus/TyrannosaurusAnimations.java` — 7 definitions.
- `client/animations/tyrannosaurus/TyrannosaurusAttackAnimations.java` — 12 definitions.
- `client/animations/tyrannosaurus/TyrannosaurusIdleAnimations.java` — 5 definitions.

The active `TyrannosaurusModel.setupAnim` references 20 of the 24 definitions. The four definitions not referenced by the model are:
- `SHAKE_BLEND`
- `HOLD_START_BLEND`
- `HOLD_BLEND`
- `HOLD_END_BLEND`

Unlike Triceratops, the Tyrannosaurus donor has active combat state machines and goals: `TyrannosaurusAttackGoal` and `TyrannosaurusMaulGoal`. Its entity tracks a held-mob ID and has mauling/held-target behavior; the renderer also has a held-mob layer. This makes the three dormant `HOLD_*` definitions worth investigating against the maul/held-target lifecycle, but the correct trigger, pose and transitions still need proof before wiring them. `SHAKE_BLEND` must be audited separately.

## Required audit before either port

1. Read every keyframe and bone track in all animation definitions, not just the names.
2. Trace each intended animation through the model call, entity animation state, pose/attack state, AI goal and tick timer.
3. For Triceratops, determine whether dormant clips correspond to behavior actually present in the donor or are abandoned animation assets. Do not add combat behavior unless the source or developer's explicit design authorizes it.
4. For Tyrannosaurus, trace all bite, stomp, tackle, roar, knockout, maul, held-target and rider paths. Specifically examine the three `HOLD_*` clips against the held-mob lifecycle.
5. Preserve all donor definitions and assets. Do not delete dormant clips simply to make the call count look complete.
6. Keep source parity, Forge 1.20.1 adaptation, CI, client model bake and in-world acceptance as separate gates.

## Authorized order

After Cotylorhynchus and Henodus are complete, the developer has explicitly authorized this scoped AP sequence:
1. Triceratops
2. Tyrannosaurus

Use only the pinned AP commit above for these two named ports. This is a narrow exception, not permission to source other future species or systems from AP.
