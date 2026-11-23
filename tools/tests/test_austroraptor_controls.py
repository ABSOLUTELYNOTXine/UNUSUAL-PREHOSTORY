import unittest
from pathlib import Path


ROOT = Path(__file__).resolve().parents[2]
AUSTRORAPTOR = ROOT / "src/main/java/com/barlinc/unusual_prehistory/entity/mob/mesozoic/Austroraptor.java"


class AustroraptorControlsTest(unittest.TestCase):
    def test_wander_uses_donor_search_range_and_follows_navigation_turns(self):
        source = AUSTRORAPTOR.read_text(encoding="utf-8")
        goals = source.split("protected void registerGoals()", 1)[1].split(
            "public static AttributeSupplier.Builder createAttributes()", 1
        )[0]
        move_control = source.split("private static class AustroraptorMoveControl", 1)[1].split(
            "private static class AustroraptorIdleAnimationGoal", 1
        )[0]

        self.assertIn("new PrehistoricWanderGoal(this, 1.0D, 18, 7, 120, false)", goals)
        self.assertIn("super.rotateBody();", move_control)
        self.assertNotIn("WANDER_DIRECTION_LOCKED", source)
        self.assertNotIn("AustroraptorWanderGoal", source)
        self.assertNotIn("isWanderingDirectionLocked", source)

    def test_chase_keeps_direct_target_facing_and_donor_attack_path_cadence(self):
        source = AUSTRORAPTOR.read_text(encoding="utf-8")
        move_control = source.split("private static class AustroraptorMoveControl", 1)[1].split(
            "private static class AustroraptorIdleAnimationGoal", 1
        )[0]
        attack_goal = source.split("private static class AustroraptorAttackGoal", 1)[1]

        self.assertIn("LivingEntity target = this.austroraptor.getTarget();", move_control)
        self.assertIn("Mth.atan2(z, x)", move_control)
        self.assertIn("this.austroraptor.getNavigation().moveTo(target, 1.8D);", attack_goal)
        self.assertIn("this.austroraptor.getLookControl().setLookAt(target, 30.0F, 30.0F);", attack_goal)


if __name__ == "__main__":
    unittest.main()
