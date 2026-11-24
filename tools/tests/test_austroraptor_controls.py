import unittest
from pathlib import Path


ROOT = Path(__file__).resolve().parents[2]
AUSTRORAPTOR = ROOT / "src/main/java/com/barlinc/unusual_prehistory/entity/mob/mesozoic/Austroraptor.java"


class AustroraptorControlsTest(unittest.TestCase):
    def test_wander_scans_before_picking_one_straight_destination(self):
        source = AUSTRORAPTOR.read_text(encoding="utf-8")
        goals = source.split("protected void registerGoals()")[1].split(
            "public static AttributeSupplier.Builder createAttributes()", 1
        )[0]
        wander_goal = source.split("private static class AustroraptorWanderGoal")[1].split(
            "private static class AustroraptorIdleAnimationGoal", 1
        )[0]
        move_control = source.split("private static class AustroraptorMoveControl")[1].split(
            "private static class AustroraptorWanderGoal", 1
        )[0]

        self.assertIn("new AustroraptorWanderGoal(this, 1.0D)", goals)
        self.assertNotIn("new PrehistoricWanderGoal", goals)
        self.assertIn("State.LOOKING", wander_goal)
        self.assertIn("lookTime = 40 +", wander_goal)
        self.assertIn("getLookControl().setLookAt", wander_goal)
        self.assertIn("DefaultRandomPos.getPos(this.mob, 18, 7)", wander_goal)
        self.assertIn("this.isStraightPath(path, start, distance, dx, dz)", wander_goal)
        self.assertIn("this.mob.getNavigation().moveTo(path, this.speed)", wander_goal)
        self.assertIn("State.WALKING", wander_goal)
        self.assertIn("this.mob.getIdleState() != 0", wander_goal)
        self.assertIn("distance < 1.0D || distance > 18.0D", wander_goal)
        self.assertIn("if (this.wanderHeadingLocked)", move_control)
        self.assertIn("this.austroraptor.setYRot(this.wanderYaw)", move_control)
        self.assertIn("WANDER_HEADING_LOCKED", source)

    def test_chase_keeps_original_attack_goal_and_timing(self):
        source = AUSTRORAPTOR.read_text(encoding="utf-8")
        attack_goal = source.split("private static class AustroraptorAttackGoal")[1].split(
            "private static class AustroraptorFishGoal", 1
        )[0]

        self.assertIn("this.austroraptor.getNavigation().moveTo(target, 1.8D);", attack_goal)
        self.assertIn("this.austroraptor.getLookControl().setLookAt(target, 30.0F, 30.0F);", attack_goal)
        self.assertIn("if (timer == 6)", attack_goal)
        self.assertIn("this.austroraptor.attackCooldown = 6;", attack_goal)

    def test_body_rotation_is_suppressed_only_while_wander_heading_is_locked(self):
        source = AUSTRORAPTOR.read_text(encoding="utf-8")
        body_control = source.split("protected @NotNull BodyRotationControl createBodyControl()")[1].split(
            "protected void registerGoals()", 1
        )[0]

        self.assertIn("return new BodyRotationControl(this)", body_control)
        self.assertIn("!Austroraptor.this.refuseToLook()", body_control)
        self.assertIn("!Austroraptor.this.isWanderHeadingLocked()", body_control)
        self.assertIn("super.clientTick();", body_control)


if __name__ == "__main__":
    unittest.main()
