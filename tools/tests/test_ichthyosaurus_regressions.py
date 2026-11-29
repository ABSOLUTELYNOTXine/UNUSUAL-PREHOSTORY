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

    def test_wild_ichthyosaurus_requires_feeding_to_tame_before_owner_mount(self) -> None:
        source = ENTITY.read_text(encoding="utf-8")
        self.assertIn('!this.isTame() && this.getEatCooldown() <= 0 && this.isTamingBucket(itemStack)', source)
        self.assertIn('itemStack.is(Items.COD_BUCKET) || itemStack.is(Items.TROPICAL_FISH_BUCKET)', source)
        self.assertIn('player.setItemInHand(hand, new ItemStack(Items.BUCKET));', source)
        self.assertIn('if (!this.isTame() && this.getEatCooldown() > 0 && this.isTamingBucket(itemStack))', source)
        self.assertNotIn('this.getEatCooldown() > 0 && this.isFood(itemStack)', source)
        self.assertIn('new ItemStack(itemStack.is(Items.COD_BUCKET) ? Items.COD : Items.TROPICAL_FISH)', source)
        self.assertIn('return stack.is(UP2ItemTags.DIET_PISCIVORE);', source)
        self.assertIn('this.getTameAttempts() > 3 && this.getRandom().nextBoolean()', source)
        self.assertNotIn('!this.isTame() && this.getEatCooldown() <= 0 && this.isFood(itemStack)', source)
        self.assertIn('this.tame(player);', source)
        self.assertIn('public boolean canOwnerMount(Player player)', source)
        self.assertIn('return !this.isBaby();', source)
        self.assertNotIn('player.startRiding(this)', source)


if __name__ == "__main__":
    unittest.main()
