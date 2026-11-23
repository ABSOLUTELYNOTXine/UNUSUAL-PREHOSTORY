import unittest
from pathlib import Path


ROOT = Path(__file__).resolve().parents[2]
AUSTRORAPTOR = ROOT / "src/main/java/com/barlinc/unusual_prehistory/entity/mob/mesozoic/Austroraptor.java"
BASE_MOB = ROOT / "src/main/java/com/barlinc/unusual_prehistory/entity/mob/base/PrehistoricMob.java"


class AustroraptorControlsTest(unittest.TestCase):
    def test_direction_lock_is_owned_only_by_the_wander_goal(self):
        source = AUSTRORAPTOR.read_text(encoding="utf-8")
        base = BASE_MOB.read_text(encoding="utf-8")

        self.assertIn("this.moveControl = new AustroraptorMoveControl(this);", source)
        self.assertIn("private static class AustroraptorMoveControl extends PrehistoricMoveControl", source)
        self.assertIn("private static class AustroraptorWanderGoal extends PrehistoricWanderGoal", source)
        self.assertIn("new AustroraptorWanderGoal(this, 1.0D, false)", source)
        self.assertIn("this.austroraptor.setWanderingDirectionLocked(true);", source)
        self.assertIn("this.austroraptor.setWanderingDirectionLocked(false);", source)
        self.assertIn("this.austroraptor.setYHeadRot(yaw);", source)
        self.assertIn("this.austroraptor.setYBodyRot(yaw);", source)
        self.assertIn("if (!this.austroraptor.isWanderingDirectionLocked())", source)
        self.assertIn("this.getTarget() == null", source)
        self.assertIn("this.lookControl = new PrehistoricLookControl(this);", base)
        self.assertNotIn("this.lookControl =", source)

    def test_chase_faces_the_target_without_using_the_wander_lock(self):
        source = AUSTRORAPTOR.read_text(encoding="utf-8")
        move_control = source.split("private static class AustroraptorMoveControl", 1)[1].split(
            "private static class AustroraptorWanderGoal", 1
        )[0]
        attack_goal = source.split("private static class AustroraptorAttackGoal", 1)[1]

        self.assertIn("LivingEntity target = this.austroraptor.getTarget();", move_control)
        self.assertIn("Mth.atan2(z, x)", move_control)
        self.assertIn("return;", move_control)
        self.assertIn("this.austroraptor.getNavigation().moveTo(target, 1.8D);", attack_goal)
        self.assertIn("this.austroraptor.getLookControl().setLookAt(target, 30.0F, 30.0F);", attack_goal)


if __name__ == "__main__":
    unittest.main()
