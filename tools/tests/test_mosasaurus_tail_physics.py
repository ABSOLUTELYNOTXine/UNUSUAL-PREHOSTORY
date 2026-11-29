from __future__ import annotations

import unittest
from pathlib import Path

ROOT = Path(__file__).resolve().parents[2]
ENTITY = ROOT / "src/main/java/com/barlinc/unusual_prehistory/entity/mob/average_prehistory/Mosasaurus.java"
MODEL = ROOT / "src/main/java/com/barlinc/unusual_prehistory/client/models/entity/mob/average_prehistory/MosasaurusModel.java"
MOVE_CONTROL = ROOT / "src/main/java/com/barlinc/unusual_prehistory/entity/ai/control/average_prehistory/MosasaurusMoveControl.java"
BASE_MOB = ROOT / "src/main/java/com/barlinc/unusual_prehistory/entity/mob/base/PrehistoricMob.java"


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

    def test_mosasaurus_uses_the_original_swimming_look_and_shared_body_rotation(self) -> None:
        source = ENTITY.read_text(encoding="utf-8")
        base = BASE_MOB.read_text(encoding="utf-8")
        model = MODEL.read_text(encoding="utf-8")
        self.assertIn("new MosasaurusMoveControl(this, 1000, 5, 0.02F)", source)
        self.assertIn("new PrehistoricSwimmingLookControl(this, 10)", source)
        self.assertNotIn("createBodyControl()", source)
        self.assertNotIn("PrehistoricBodyRotationControl", source)
        self.assertIn("return new PrehistoricBodyRotationControl(this);", base)
        self.assertIn("this.head.xRot += headPitch * deg / 4;", model)
        self.assertIn("this.head.yRot += netHeadYaw * deg - netHeadYaw * deg / 2;", model)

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
