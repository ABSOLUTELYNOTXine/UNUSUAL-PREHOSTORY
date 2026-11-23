import unittest
from pathlib import Path


ROOT = Path(__file__).resolve().parents[2]
AUSTRORAPTOR = ROOT / "src/main/java/com/barlinc/unusual_prehistory/entity/mob/mesozoic/Austroraptor.java"
MOVE_CONTROL = ROOT / "src/main/java/com/barlinc/unusual_prehistory/entity/ai/control/PrehistoricMoveControl.java"


class AustroraptorControlsTest(unittest.TestCase):
    def test_wander_uses_donor_goal_and_inherited_path_waypoint_steering(self):
        source = AUSTRORAPTOR.read_text(encoding="utf-8")
        constructor = source.split("public Austroraptor(", 1)[1].split("protected @NotNull BodyRotationControl", 1)[0]
        goals = source.split("protected void registerGoals()", 1)[1].split(
            "public static AttributeSupplier.Builder createAttributes()", 1
        )[0]
        movement = MOVE_CONTROL.read_text(encoding="utf-8")
        move_to = movement.split("public void doMoveTo()", 1)[1].split("public void rotateBody()", 1)[0]
        rotate_body = movement.split("public void rotateBody()", 1)[1].split("public void tryJump(", 1)[0]

        self.assertNotIn("this.moveControl =", constructor)
        self.assertNotIn("AustroraptorMoveControl", source)
        self.assertIn("new PrehistoricWanderGoal(this, 1.0D, false)", goals)
        self.assertIn("this.rotateBody();", move_to)
        self.assertIn("wantedX - mob.getX()", rotate_body)
        self.assertIn("wantedZ - mob.getZ()", rotate_body)
        self.assertIn("Mth.atan2(zDiff, xDiff)", rotate_body)

    def test_chase_keeps_donor_path_requests_without_target_yaw_override(self):
        source = AUSTRORAPTOR.read_text(encoding="utf-8")
        attack_goal = source.split("private static class AustroraptorAttackGoal", 1)[1].split(
            "private static class AustroraptorFishGoal", 1
        )[0]

        self.assertIn("this.austroraptor.getNavigation().moveTo(target, 1.8D);", attack_goal)
        self.assertIn("this.austroraptor.getLookControl().setLookAt(target, 30.0F, 30.0F);", attack_goal)
        self.assertNotIn("AustroraptorMoveControl", source)
        self.assertNotIn("WANDER_DIRECTION_LOCKED", source)

    def test_body_rotation_adapter_matches_donor_vanilla_control(self):
        source = AUSTRORAPTOR.read_text(encoding="utf-8")
        body_control = source.split("protected @NotNull BodyRotationControl createBodyControl()", 1)[1].split(
            "protected void registerGoals()", 1
        )[0]

        self.assertIn("return new BodyRotationControl(this)", body_control)
        self.assertIn("if (!Austroraptor.this.refuseToLook())", body_control)
        self.assertIn("super.clientTick();", body_control)


if __name__ == "__main__":
    unittest.main()
