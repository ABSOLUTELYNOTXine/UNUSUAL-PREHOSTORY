import unittest
from pathlib import Path


ROOT = Path(__file__).resolve().parents[2]
ARTHROPLEURA_PART = ROOT / "src/main/java/com/barlinc/unusual_prehistory/entity/mob/paleozoic/ArthropleuraPart.java"


class ArthropleuraFollowingTest(unittest.TestCase):
    def test_donor_speed_delta_controls_acceleration_and_deceleration_spacing(self):
        source = ARTHROPLEURA_PART.read_text(encoding="utf-8")
        position_logic = source.split("private void tickPartPosition", 1)[1].split(
            "private void tickPartRotation", 1
        )[0]

        self.assertIn("Mth.clamp(speedDelta * 6.0D, -1.0D, 1.0D)", position_logic)
        self.assertNotIn("Mth.clamp(speedDelta * 6.0D, 0.0D, 1.0D)", position_logic)

    def test_client_uses_server_segment_interpolation_without_local_reanchoring(self):
        source = ARTHROPLEURA_PART.read_text(encoding="utf-8")
        tick = source.split("public void tick()", 1)[1].split(
            "public void setupAnimationStates()", 1
        )[0]
        client_tick = tick.split("if (this.level().isClientSide) {", 1)[1].split(
            "\n        }\n        else", 1
        )[0]
        position_logic = source.split("private void tickPartPosition", 1)[1].split(
            "private void tickPartRotation", 1
        )[0]

        self.assertIn("this.reapplyPosition();", client_tick)
        self.assertNotIn("tickPartPosition", client_tick)
        self.assertIn("this.tickPartPosition(head, front, back);", tick)
        self.assertIn("this.move(MoverType.SELF, this.getDeltaMovement());", position_logic)
        self.assertNotIn("if (!this.level().isClientSide)", position_logic)


if __name__ == "__main__":
    unittest.main()
