from __future__ import annotations

import unittest
from pathlib import Path


class EggHatchSpawnLifecycleTests(unittest.TestCase):
    def test_finalize_spawn_precedes_world_insertion_and_advancement(self):
        root = Path(__file__).resolve().parents[2]
        source = (root / "src/main/java/com/barlinc/unusual_prehistory/blocks/egg/EggBlock.java").read_text(encoding="utf-8")
        start = source.index("public void spawnEntity(")
        end = source.index("protected int getMobsBornFrom(", start)
        method = source[start:end]

        finalize = method.index("ForgeEventFactory.onFinalizeSpawn(")
        insertion = method.index("level.addFreshEntity(entity)")
        advancement = method.index("CriteriaTriggers.SUMMONED_ENTITY.trigger(")

        self.assertLess(finalize, insertion)
        self.assertLess(insertion, advancement)
        fallback = method.index("eggHatchable.ensureEggHatchInitialization()")
        self.assertLess(finalize, fallback)
        self.assertLess(fallback, insertion)
        self.assertIn("MobSpawnType.NATURAL", method)
        self.assertIn("if (level.addFreshEntity(entity) && placer != null)", method)


if __name__ == "__main__":
    unittest.main()
