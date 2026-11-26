from __future__ import annotations

import unittest
from pathlib import Path


ROOT = Path(__file__).resolve().parents[2]
ARTHROPLEURA = ROOT / "src/main/java/com/barlinc/unusual_prehistory/entity/mob/paleozoic/Arthropleura.java"
EGG_BLOCK = ROOT / "src/main/java/com/barlinc/unusual_prehistory/blocks/egg/EggBlock.java"


class ArthropleuraEggHatchInitializationTests(unittest.TestCase):
    @classmethod
    def setUpClass(cls):
        cls.arthro = ARTHROPLEURA.read_text(encoding="utf-8")
        cls.egg_block = EGG_BLOCK.read_text(encoding="utf-8")

    def test_arthropleura_implements_egg_hatch_fallback(self):
        self.assertIn("implements ItemSteerable, EggHatchable", self.arthro)
        start = self.arthro.index("public void ensureEggHatchInitialization()")
        end = self.arthro.index("@Override", start)
        fallback = self.arthro[start:end]
        self.assertIn("this.pendingSegmentAmount <= 0 && this.getSegments() <= 0", fallback)
        self.assertIn("3 + this.getRandom().nextInt(5)", fallback)
        self.assertIn("this.pendingSegmentAmount = segmentAmount;", fallback)

    def test_fallback_retains_donor_segment_and_variant_ranges(self):
        start = self.arthro.index("public void ensureEggHatchInitialization()")
        end = self.arthro.index("@Override", start)
        fallback = self.arthro[start:end]
        self.assertIn("3 + this.getRandom().nextInt(5)", fallback)
        self.assertIn("this.getRandom().nextInt(ArthropleuraVariant.values().length)", fallback)
        self.assertIn("this.pendingSegmentAmount = segmentAmount;", fallback)

    def test_normal_finalize_spawn_keeps_original_donor_initialization(self):
        start = self.arthro.index("public SpawnGroupData finalizeSpawn(")
        end = self.arthro.index("// Goals", start)
        finalize = self.arthro[start:end]
        self.assertIn("3 + level.getRandom().nextInt(5)", finalize)
        self.assertIn("level.getRandom().nextInt(ArthropleuraVariant.values().length)", finalize)
        self.assertIn("this.pendingSegmentAmount = segmentAmount;", finalize)
        self.assertIn("return super.finalizeSpawn(", finalize)

    def test_segments_are_created_only_after_root_is_added_to_server_world(self):
        start = self.arthro.index("public void onAddedToWorld()")
        end = self.arthro.index("@Override", start)
        added = self.arthro[start:end]
        self.assertIn("super.onAddedToWorld();", added)
        self.assertIn("!this.level().isClientSide", added)
        self.assertIn("this.pendingSegmentAmount > 0", added)
        self.assertIn("ArthropleuraPart.createArthropleuraSegments(this, segmentAmount)", added)

    def test_generic_egg_block_invokes_fallback_after_forge_finalize_hook(self):
        start = self.egg_block.index("public void spawnEntity(")
        end = self.egg_block.index("protected int getMobsBornFrom(", start)
        method = self.egg_block[start:end]
        finalize = method.index("ForgeEventFactory.onFinalizeSpawn(")
        fallback = method.index("eggHatchable.ensureEggHatchInitialization()")
        insertion = method.index("level.addFreshEntity(entity)")
        self.assertLess(finalize, fallback)
        self.assertLess(fallback, insertion)


if __name__ == "__main__":
    unittest.main()
