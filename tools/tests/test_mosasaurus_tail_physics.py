from __future__ import annotations

import unittest
from pathlib import Path

ROOT = Path(__file__).resolve().parents[2]
ENTITY = ROOT / "src/main/java/com/barlinc/unusual_prehistory/entity/mob/average_prehistory/Mosasaurus.java"
MODEL = ROOT / "src/main/java/com/barlinc/unusual_prehistory/client/models/entity/mob/average_prehistory/MosasaurusModel.java"
MOVE_CONTROL = ROOT / "src/main/java/com/barlinc/unusual_prehistory/entity/ai/control/average_prehistory/MosasaurusMoveControl.java"
BASE_MOB = ROOT / "src/main/java/com/barlinc/unusual_prehistory/entity/mob/base/PrehistoricMob.java"
ITEM_TAGS = ROOT / "src/main/java/com/barlinc/unusual_prehistory/registry/tags/UP2ItemTags.java"
ITEM_TAG_PROVIDER = ROOT / "src/main/java/com/barlinc/unusual_prehistory/datagen/UP2ItemTagProvider.java"
MOSASAURUS_FOOD_JSON = ROOT / "src/generated/resources/data/unusual_prehistory/tags/items/mosasaurus_food.json"


class MosasaurusTailPhysicsTests(unittest.TestCase):
    def test_visible_tail_segments_consume_the_physical_tail_yaw(self) -> None:
        model = MODEL.read_text(encoding="utf-8")
        self.assertIn("float tailYaw = entity.getTailYaw(partialTicks);", model)
        self.assertIn("Mth.lerp(0.2F, this.tail1.yRot, tailYaw * 0.35F)", model)
        self.assertIn("Mth.lerp(0.2F, this.tail2.yRot, tailYaw * 0.30F)", model)
        self.assertIn("Mth.lerp(0.2F, this.tail3.yRot, tailYaw * 0.25F)", model)

    def test_base_mob_updates_the_tail_yaw_every_tick(self) -> None:
        source = BASE_MOB.read_text(encoding="utf-8")
        self.assertIn("if (this.shouldTickTailYaw()) {", source)
        self.assertIn("this.tickTailYaw();", source)
        self.assertIn("protected boolean shouldTickTailYaw() {\n        return true;", source)
        self.assertIn("public float getTailYaw(float partialTick)", source)

    def test_mosasaurus_uses_the_1_4_3_water_turning_controls(self) -> None:
        source = ENTITY.read_text(encoding="utf-8")
        model = MODEL.read_text(encoding="utf-8")
        self.assertIn("new MosasaurusMoveControl(this, 1000, 5, 0.02F)", source)
        self.assertIn("new PrehistoricSwimmingLookControl(this, 4)", source)
        self.assertIn("protected BodyRotationControl createBodyControl()", source)
        self.assertIn("new PrehistoricBodyRotationControl(", source)
        self.assertIn("0.4F,", source)
        self.assertIn("25.0F,", source)
        self.assertIn("0.2F,", source)
        self.assertIn("20.0F,", source)
        self.assertIn("0.8F,", source)
        self.assertIn("this.getMaxHeadYRot()", source)
        self.assertNotIn("this.head.xRot +=", model)
        self.assertNotIn("this.head.yRot +=", model)
        self.assertIn("this.swim_control.xRot = headPitch * deg / 3;", model)

    def test_mosasaurus_swim_animation_matches_the_1_4_3_model_behavior(self) -> None:
        model = MODEL.read_text(encoding="utf-8")
        self.assertIn("entity.isInWaterOrBubble() || entity.isLeaping()", model)
        self.assertIn("if (entity.isRunning()) this.animateWalk(MosasaurusAnimations.SWIMFAST, limbSwing, limbSwingAmount, 0.8F, 1.0F);", model)
        self.assertIn("this.animateWalk(MosasaurusAnimations.SWIM, limbSwing, limbSwingAmount, 1.5F, 2.0F);", model)
        self.assertIn("this.animateIdleSmooth(entity.swimIdleAnimationState, MosasaurusAnimations.SWIM_IDLE, ageInTicks, limbSwingAmount);", model)
        self.assertIn("this.swim_control.xRot = headPitch * deg / 3;", model)
        self.assertNotIn("entity.getHeldMobId() != -1 && entity.isRunning()", model)
        self.assertNotIn("this.head.xRot +=", model)
        self.assertNotIn("this.head.yRot +=", model)

    def test_mosasaurus_uses_the_1_4_3_vanilla_water_navigation(self) -> None:
        source = ENTITY.read_text(encoding="utf-8")
        self.assertIn("protected @NotNull PathNavigation createNavigation(@NotNull Level level)", source)
        self.assertIn("return new WaterBoundPathNavigation(this, level);", source)
        self.assertNotIn("new SmoothWaterNavigation(this, level)", source)

    def test_mosasaurus_keeps_the_1_4_3_water_travel_physics(self) -> None:
        source = ENTITY.read_text(encoding="utf-8")
        self.assertIn("this.setDeltaMovement(this.getDeltaMovement().scale(0.9D));", source)
        self.assertIn("this.horizontalCollision && this.isEyeInFluid(FluidTags.WATER) && this.isPathFinding()", source)
        self.assertIn("this.getDeltaMovement().add(0.0, 0.005, 0.0)", source)
        self.assertIn("if (!this.isEyeInFluid(FluidTags.WATER))", source)
        self.assertIn("this.getDeltaMovement().add(0.0, -0.005, 0.0)", source)

    def test_mosasaurus_attack_goals_are_not_replaced_by_the_water_port(self) -> None:
        source = ENTITY.read_text(encoding="utf-8")
        self.assertIn(".add(Attributes.MOVEMENT_SPEED, 0.95F)", source)
        self.assertIn("new LargeBabyPanicGoal(this, 2.7D, 16, 8)", source)
        self.assertIn("new AquaticLeapGoal(this, 10, 1.0D, 1.25D)", source)
        self.assertIn("this.goalSelector.addGoal(3, new BreathAirGoal(this));", source)
        self.assertIn("this.goalSelector.addGoal(4, new TemptGoal(this, 1.2D, Ingredient.of(UP2ItemTags.MOSASAURUS_FOOD), false));", source)
        self.assertIn("new CustomizableRandomSwimGoal(this, 1.0D, 20, 30, 15, 3, true)", source)
        self.assertIn("this.goalSelector.addGoal(6, new MosasaurusYawnGoal(this));", source)
        self.assertIn("this.goalSelector.addGoal(6, new MosasaurusTongueGoal(this));", source)
        self.assertIn("this.goalSelector.addGoal(6, new MosasaurusNipGoal(this));", source)
        self.assertIn("new MosasaurusAttackGoal(this)", source)
        self.assertIn("this.targetSelector.addGoal(0, new HurtByTargetGoal(this));", source)

    def test_mosasaurus_temptation_uses_the_exact_1_4_3_food_tag(self) -> None:
        tags = ITEM_TAGS.read_text(encoding="utf-8")
        provider = ITEM_TAG_PROVIDER.read_text(encoding="utf-8")
        generated = MOSASAURUS_FOOD_JSON.read_text(encoding="utf-8")
        self.assertIn('MOSASAURUS_FOOD = modItemTag("mosasaurus_food")', tags)
        self.assertIn("this.tag(UP2ItemTags.MOSASAURUS_FOOD).add(", provider)
        for item in ("Items.COD", "Items.COOKED_COD", "Items.SALMON", "Items.COOKED_SALMON", "Items.TROPICAL_FISH", "Items.PUFFERFISH"):
            self.assertIn(item, provider)
        for item in ("minecraft:cod", "minecraft:cooked_cod", "minecraft:salmon", "minecraft:cooked_salmon", "minecraft:tropical_fish", "minecraft:pufferfish"):
            self.assertIn(item, generated)

    def test_move_control_uses_the_original_smooth_swimming_navigation(self) -> None:
        source = MOVE_CONTROL.read_text(encoding="utf-8")
        self.assertIn("extends SmoothSwimmingMoveControl", source)
        self.assertIn("super(mosasaurus, maxTurnX, maxTurnY, inWaterSpeedModifier, 1.0F, false);", source)
        self.assertIn("if (!this.mosasaurus.refuseToMove())", source)
        self.assertNotIn("ClipContext", source)
        self.assertNotIn("targetPos = Vec3.ZERO", source)
        self.assertNotIn("generateNewTarget", source)


if __name__ == "__main__":
    unittest.main()
