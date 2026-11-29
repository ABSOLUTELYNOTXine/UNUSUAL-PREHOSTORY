from __future__ import annotations

import sys
import unittest
from pathlib import Path

ROOT = Path(__file__).resolve().parents[2]
sys.path.insert(0, str(ROOT / "tools"))

from verify_model_texture_pairs import create_body_layer


TARGET_ASSET = ROOT / "src/main/resources/assets/unusual_prehistory/textures/entity/mob/ichthyosaurus.png"
HISTORICAL_ROOT = ROOT / "up3-historical-future-donor/Unusual-Prehistory-2-old-future-stuff"
HISTORICAL_ASSET = HISTORICAL_ROOT / "src/main/resources/assets/unusual_prehistory/textures/entity/mob/ichthyosaurus.png"
TARGET_MODEL = ROOT / "src/main/java/com/barlinc/unusual_prehistory/client/models/entity/mob/mesozoic/IchthyosaurusModel.java"
HISTORICAL_MODEL = HISTORICAL_ROOT / "src/main/java/com/barlinc/unusual_prehistory/client/models/entity/mob/mesozoic/IchthyosaurusModel.java"
TARGET_RENDERER = ROOT / "src/main/java/com/barlinc/unusual_prehistory/client/renderer/entity/mob/mesozoic/IchthyosaurusRenderer.java"
RIDER_LAYER = ROOT / "src/main/java/com/barlinc/unusual_prehistory/client/renderer/entity/mob/mesozoic/layers/IchthyosaurusRiderLayer.java"
ENTITY = ROOT / "src/main/java/com/barlinc/unusual_prehistory/entity/mob/mesozoic/Ichthyosaurus.java"


class IchthyosaurusRegressionsTest(unittest.TestCase):
    def test_body_atlas_is_the_pinned_old_future_stuff_texture(self) -> None:
        self.assertTrue(HISTORICAL_ASSET.is_file(), f"Historical atlas missing: {HISTORICAL_ASSET}")
        self.assertEqual(TARGET_ASSET.read_bytes(), HISTORICAL_ASSET.read_bytes())

    def test_uv_geometry_matches_the_historical_model(self) -> None:
        target_source = TARGET_MODEL.read_text(encoding="utf-8")
        historical_source = HISTORICAL_MODEL.read_text(encoding="utf-8")
        self.assertEqual(create_body_layer(target_source), create_body_layer(historical_source))

    def test_renderer_uses_the_flat_historical_atlas_path(self) -> None:
        renderer = TARGET_RENDERER.read_text(encoding="utf-8")
        self.assertIn('textures/entity/mob/ichthyosaurus.png', renderer)
        self.assertNotIn('textures/entity/mob/ichthyosaurus/ichthyosaurus.png', renderer)

    def test_rider_visual_offset_is_lowered_without_touching_entity_position(self) -> None:
        rider_layer = RIDER_LAYER.read_text(encoding="utf-8")
        self.assertIn('new Vec3(0, -0.65F, 1.4F)', rider_layer)
        self.assertNotIn('setPos(', rider_layer)
        self.assertNotIn('getRiderOffset(', rider_layer)

    def test_wild_ichthyosaurus_uses_vanilla_bone_taming_feedback(self) -> None:
        source = ENTITY.read_text(encoding="utf-8")
        self.assertIn('if (!this.isTame() && itemStack.is(Items.BONE))', source)
        self.assertIn('if (!player.getAbilities().instabuild) {\n                    itemStack.shrink(1);\n                }', source)
        self.assertIn('this.getRandom().nextInt(3) == 0', source)
        self.assertIn('this.level().broadcastEntityEvent(this, (byte) 7);', source)
        self.assertIn('this.level().broadcastEntityEvent(this, (byte) 6);', source)
        self.assertIn('this.tame(player);', source)
        self.assertIn('return stack.is(UP2ItemTags.DIET_PISCIVORE);', source)
        self.assertIn('public boolean canOwnerMount(Player player)', source)
        self.assertIn('return !this.isBaby();', source)
        self.assertNotIn('TAME_ATTEMPTS', source)
        self.assertNotIn('getEatCooldown()', source)
        self.assertNotIn('setEatCooldown(', source)
        self.assertNotIn('feedItemToMob', source)
        self.assertNotIn('isTamingBucket', source)
        self.assertNotIn('Items.COD_BUCKET', source)
        self.assertNotIn('Items.TROPICAL_FISH_BUCKET', source)
        self.assertNotIn('Items.BUCKET', source)
        self.assertNotIn('player.startRiding(this)', source)

    def test_wolf_taming_particles_reach_ichthyosaurus_through_vanilla_base(self) -> None:
        base_source = (ROOT / "src/main/java/com/barlinc/unusual_prehistory/entity/mob/base/PrehistoricMob.java").read_text(encoding="utf-8")
        self.assertIn('extends TamableAnimal', base_source)
        self.assertIn('default -> super.handleEntityEvent(id);', base_source)


if __name__ == "__main__":
    unittest.main()
