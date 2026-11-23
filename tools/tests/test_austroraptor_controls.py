import unittest
from pathlib import Path


ROOT = Path(__file__).resolve().parents[2]
AUSTRORAPTOR = ROOT / "src/main/java/com/barlinc/unusual_prehistory/entity/mob/mesozoic/Austroraptor.java"
BASE_MOB = ROOT / "src/main/java/com/barlinc/unusual_prehistory/entity/mob/base/PrehistoricMob.java"
CUSTOM_MOVE_CONTROL = ROOT / "src/main/java/com/barlinc/unusual_prehistory/entity/mob/mesozoic/AustroraptorMoveControl.java"


class AustroraptorControlsTest(unittest.TestCase):
    def test_austroraptor_inherits_the_base_movement_and_look_controls(self):
        source = AUSTRORAPTOR.read_text(encoding="utf-8")
        base = BASE_MOB.read_text(encoding="utf-8")

        self.assertNotIn("AustroraptorMoveControl", source)
        self.assertNotIn("this.moveControl =", source)
        self.assertNotIn("this.lookControl =", source)
        self.assertFalse(CUSTOM_MOVE_CONTROL.exists())

        self.assertIn("this.moveControl = new PrehistoricMoveControl(this);", base)
        self.assertIn("this.lookControl = new PrehistoricLookControl(this);", base)

    def test_species_body_control_remains_donor_equivalent(self):
        source = AUSTRORAPTOR.read_text(encoding="utf-8")

        self.assertIn("return new BodyRotationControl(this)", source)
        self.assertIn("if (!Austroraptor.this.refuseToLook())", source)


if __name__ == "__main__":
    unittest.main()
