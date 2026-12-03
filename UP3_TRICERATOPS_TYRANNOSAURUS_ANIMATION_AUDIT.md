# AP animation inventory: Triceratops and Tyrannosaurus

Date: 2026-12-03  
Read-only donor: original-mods/Average-Prehistory-main  
Pinned source commit: 34c67daacb9e93ccbd1aaceec12a53b13e608fda  
Status: static source inventory only; neither species is ported by this audit.

## Correct interpretation

All authored animation definitions are retained for future use and inspection. A clip not referenced by the active model is **not** dead, unwanted or safe to delete. The counts describe current model wiring only. The developer intends to inspect every clip in a separate Animation Lab and decide its eventual purpose.

| Species | Definitions in donor source | Referenced by active model | Not yet referenced by active model |
|---|---:|---:|---:|
| Triceratops | 16 | 4 | 12 |
| Tyrannosaurus | 24 | 20 | 4 |
| **Total** | **40** | **24** | **16** |

## Triceratops

Source classes:
- TriceratopsAnimations.java — 11 definitions.
- TriceratopsAttackAnimations.java — 5 definitions.

### Currently referenced by TriceratopsModel.setupAnim

- BABY_TRANSFORM — static baby transform.
- IDLE — model idle state.
- WALK — land walk path.
- SWIM — swimming movement path.

### Retained definitions not currently referenced by the active model

- SHAKE_BLEND
- GRAZE_BLEND
- CHATTER_BLEND
- SIT_START
- SIT
- SIT_END
- RUN
- ATTACK_STOMP
- WARN_BLEND
- CHARGE
- SWIPE_LEFT_BLEND
- SWIPE_RIGHT_BLEND

The AP Triceratops entity registers Float, FollowParent, WaterAvoidingRandomStroll, LookAtPlayer, RandomLookAround and HurtByTarget goals. It does not register a melee/attack goal. That is a fact about the donor's current AI, not a reason to discard authored animation clips. Preview them and decide their eventual states before wiring gameplay.

## Tyrannosaurus

Source classes:
- TyrannosaurusAnimations.java — 7 definitions.
- TyrannosaurusAttackAnimations.java — 12 definitions.
- TyrannosaurusIdleAnimations.java — 5 definitions.

### Currently referenced by TyrannosaurusModel.setupAnim

- BABY_TRANSFORM
- IDLE
- WALK
- SWIM
- KNOCKOUT_START
- KNOCKOUT
- KNOCKOUT_END
- BITE_BLEND1
- BITE_BLEND2
- MAUL_START
- STOMP_RIGHT
- STOMP_LEFT
- CHARGE_MAUL
- MAUL_END
- TACKLE_STANDALONE
- MAUL_FAIL
- SIT_START
- SIT
- SIT_END
- ROAR_BLEND

### Retained definitions not currently referenced by the active model

- HOLD_START_BLEND
- HOLD_BLEND
- HOLD_END_BLEND
- SHAKE_BLEND

The Tyrannosaurus donor has active attack/maul goals, synchronized animation/state fields, held-target data and a held-mob renderer layer. The three HOLD definitions are important candidates for preview against the held-target lifecycle. Do not guess their trigger timing from names alone. SHAKE_BLEND is retained for direct preview.

## Required procedure before wiring

1. Preview each definition directly in the Animation Lab, including clips not called by the active model.
2. Record visible pose, duration, bone tracks and whether the clip loops, blends or plays once.
3. Let the developer decide its intended role and trigger.
4. Connect selected clips to the appropriate model call and explicit entity/AI/state trigger.
5. Test transitions with locomotion, combat, riding, knockout and held-target behavior.
6. Keep every original definition unless the developer explicitly asks to remove one.

Full preview requirements: docs/UP3_ANIMATION_LAB_SPEC.md.
