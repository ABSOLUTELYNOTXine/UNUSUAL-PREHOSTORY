# UP3 Antarctopelta port audit

Audit date: 2026-11-25
Target: Minecraft 1.20.1 / Forge / Java 17
Authoritative behavior donor: pinned UP2 2.0.0 old-main source subtree
Historical cross-check: old-future-stuff source tree

This audit compares the species class, inherited base behavior relevant to this species, model, animation definitions, renderer, sound events/assets and the UP3-only egg extension. Donor trees remain read-only.

## Result

The species-specific AI, movement conditions, model geometry, animation definitions, renderer and all four sound-event mappings are present in UP3. No missing sound assets or sound-event mappings were found.

## Species AI and behavior

- Goals: FloatGoal; PrehistoricBabyPanicGoal (speed 1.5, radius 10, height 4); herbivore TemptGoal (speed 1.2, does not consume held item); PrehistoricWanderGoal (speed 1); vanilla FollowParentGoal (speed 1); LookAtPlayerGoal (8); RandomLookAroundGoal; and HurtByTargetGoal.
- No MeleeAttackGoal exists in either donor or UP3. HurtByTargetGoal can select the attacker as a target, but it is not a melee attack controller.
- Baby panic activates on hurt, freezing or fire, and only for babies. The goal source matches both donor snapshots and UP3.
- Wander uses the shared prehistoric wander implementation; follow-parent uses the vanilla FollowParentGoal, as in the pinned donor.
- Attributes: 18 health, 9 attack damage, 0.5 knockback resistance, 0.2 movement speed, 1.1 effective step height and 16 armor. Forge maps donor step-height 1.1 to vanilla 0.6 plus Forge additive 0.5.
- Grounded movement is stopped when refuseToMove() is true. Diet is herbivore-tag based; projectile damage is ignored.
- Adult/baby walk animation speed overrides are 10/6. Idle animation activation and breeding are present.
- UP3 follows pinned old-main's later variant-inheritance and finalize-spawn behavior. These are absent from the older old-future-stuff class, so the target does not regress to that older behavior.
- No dedicated melee retaliation behavior is missing: the target selector only acquires the attacker through HurtByTargetGoal, with no melee attack goal.

## Historical old-future-only code

The older old-future-stuff species class overrides getAmbientSoundInterval() to 200 ticks. That override is absent from the later pinned old-main class and from UP3. This old-future-only code difference is reported but not imported; the pinned old-main snapshot remains the authoritative UP3 behavior baseline.

UP3 also has a getStandingEyeHeight() override returning 1.1 that is absent from both donor species classes. It is a target-only eye-position difference, not a missing donor feature; it remains unchanged pending in-world look/eye alignment review.

## Model and animations

- The model's hierarchy, cuboids, texture offsets, mirror flags and 128x128 atlas match pinned old-main after package/loader normalization.
- The renderer and model-layer registration are present. The target intentionally resolves the nested atlas path where the donor renderer references a flat path that does not exist in the donor tree.
- All 13 AnimationDefinition constants match both donor animation files after Forge/package normalization.
- The model setup invokes WALK, IDLE and BABY_TRANSFORM, as in the donor. Other animation definitions exist in the shared animation source but are not directly selected by the donor model; no missing model-side selector/controller was found.
- UP3's shared PrehistoricMob base ticks tail yaw automatically. The pinned donor base exposes a tail-yaw helper but does not call it from its tick method. This is a target shared-base behavior difference, not a missing Antarctopelta subclass method; changing the shared base would affect other species.

## Sounds

Both old-main and old-future-stuff donor sound maps contain the same four Antarctopelta events, and UP3's corresponding entries match:
- death -> death1.ogg
- hurt -> hurt1.ogg
- idle -> idle1.ogg, idle2.ogg, idle3.ogg
- step -> vanilla pig step1..step5 at pitch 0.86

All five custom OGG files in UP3 match the donor Git blob IDs. Sound event registrations, entity overrides and English subtitle translations are present. No sound was missing, so no duplicate audio was added. A custom step OGG is not part of the donor mapping.

## Egg block dimensions

The egg block collision/selection footprint and all three stage models are 8x14. The three model cuboids end at Y=14 and their four side UV rectangles end at V=11.0. The top/bottom UV islands and all five donor PNGs are unchanged. Regression tests cover the footprint, model height, side-face UV height and sound mapping/assets.

## Runtime acceptance still open

Source/build gates do not prove in-world behavior. Verify client model bake and each egg stage visually, block selection/collision alignment, placement, hatch timing and accelerated substrate, owner data persistence, save/reload, baby spawn and the mob's hit response/sounds in-game.
