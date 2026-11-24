from __future__ import annotations

import sys
import tempfile
import unittest
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parents[1]))
import restore_pachyrhinosaurus_assets


class RestorePachyrhinosaurusAssetsTests(unittest.TestCase):
    def test_all_pinned_assets_have_sha_and_size_locks(self):
        self.assertEqual(len(restore_pachyrhinosaurus_assets.ASSETS), 12)
        for path, lock in restore_pachyrhinosaurus_assets.ASSETS.items():
            with self.subTest(path=path):
                self.assertEqual(len(lock), 2)
                self.assertRegex(lock[0], r"^[0-9a-f]{40}$")
                self.assertGreater(lock[1], 0)

    def test_restore_is_idempotent(self):
        with tempfile.TemporaryDirectory() as temporary:
            root = Path(temporary)
            donor = root / "donor"
            project = root / "project"
            relative = "textures/entity/mob/pachyrhinosaurus/pachyrhinosaurus.png"
            content = b"pinned-pachyrhinosaurus-test-atlas"
            source = donor / "src/main/resources/assets/unusual_prehistory" / relative
            source.parent.mkdir(parents=True)
            source.write_bytes(content)
            original = restore_pachyrhinosaurus_assets.ASSETS
            restore_pachyrhinosaurus_assets.ASSETS = {
                relative: [restore_pachyrhinosaurus_assets.git_blob_sha(content), len(content)]
            }
            try:
                first = restore_pachyrhinosaurus_assets.restore_assets(donor, project)
                second = restore_pachyrhinosaurus_assets.restore_assets(donor, project)
                target = project / "src/main/resources/assets/unusual_prehistory" / relative
                self.assertEqual(target.read_bytes(), content)
                self.assertEqual(first, second)
            finally:
                restore_pachyrhinosaurus_assets.ASSETS = original

    def test_changed_donor_asset_is_rejected(self):
        with tempfile.TemporaryDirectory() as temporary:
            root = Path(temporary)
            donor = root / "donor"
            project = root / "project"
            relative = "sounds/entity/mob/pachyrhinosaurus/idle1.ogg"
            source = donor / "src/main/resources/assets/unusual_prehistory" / relative
            source.parent.mkdir(parents=True)
            source.write_bytes(b"changed")
            original = restore_pachyrhinosaurus_assets.ASSETS
            restore_pachyrhinosaurus_assets.ASSETS = {relative: ["0" * 40, 7]}
            try:
                with self.assertRaises(ValueError):
                    restore_pachyrhinosaurus_assets.restore_assets(donor, project)
            finally:
                restore_pachyrhinosaurus_assets.ASSETS = original


if __name__ == "__main__":
    unittest.main()
