from __future__ import annotations

import sys
import tempfile
import unittest
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parents[1]))
import restore_arthropleura_assets


class RestoreArthropleuraAssetsTests(unittest.TestCase):
    def test_all_locked_git_blob_ids_and_sizes_are_valid(self):
        self.assertEqual(len(restore_arthropleura_assets.ASSETS), 19)
        for target_path, value in restore_arthropleura_assets.ASSETS.items():
            with self.subTest(target_path=target_path):
                blob_sha, source_path, size = restore_arthropleura_assets.lock_entry(target_path, value)
                self.assertRegex(blob_sha, r"^[0-9a-f]{40}$")
                self.assertGreater(size, 0)
                self.assertTrue(source_path.startswith("textures/") or source_path.startswith("sounds/"))
        self.assertEqual(restore_arthropleura_assets.ASSETS["textures/block/arthropleura_eggs.png"], ["a4b885ecba7e29941c03c2f4699e914aad645079", 525])
        self.assertEqual(restore_arthropleura_assets.ASSETS["textures/item/arthropleura_eggs.png"], ["a32abececca9ad3f2c80397105989c6dd9f9b462", 716])

    def test_restores_locked_bytes_and_relocates_paleopedia_render(self):
        with tempfile.TemporaryDirectory() as temp:
            root = Path(temp)
            donor = root / "donor"
            project = root / "project"
            donor_assets = donor / "src/main/resources/assets/unusual_prehistory"
            target_assets = project / "src/main/resources/assets/unusual_prehistory"
            donor_relative = "textures/gui/paleopedia/images/mob_renders/arthropleura.png"
            target_relative = "textures/gui/paleopedia/images/arthropleura.png"
            payload = b"pinned-paleopedia-render-png"
            source = donor_assets / donor_relative
            source.parent.mkdir(parents=True)
            source.write_bytes(payload)

            original = restore_arthropleura_assets.ASSETS
            restore_arthropleura_assets.ASSETS = {
                target_relative: [
                    restore_arthropleura_assets.git_blob_sha(payload),
                    len(payload),
                    donor_relative,
                ]
            }
            try:
                first = restore_arthropleura_assets.restore_assets(donor, project)
                target = target_assets / target_relative
                self.assertEqual(target.read_bytes(), payload)
                second = restore_arthropleura_assets.restore_assets(donor, project)
                self.assertEqual(first, second)
                self.assertEqual(first[0]["source_path"], donor_relative)
            finally:
                restore_arthropleura_assets.ASSETS = original

    def test_rejects_a_donor_blob_mismatch(self):
        with tempfile.TemporaryDirectory() as temp:
            root = Path(temp)
            donor = root / "donor"
            project = root / "project"
            relative = "textures/entity/mob/arthropleura/royal.png"
            source = donor / "src/main/resources/assets/unusual_prehistory" / relative
            source.parent.mkdir(parents=True)
            source.write_bytes(b"incorrect")

            original = restore_arthropleura_assets.ASSETS
            restore_arthropleura_assets.ASSETS = {relative: ["0" * 40, 12]}
            try:
                with self.assertRaises(ValueError):
                    restore_arthropleura_assets.restore_assets(donor, project)
                self.assertFalse((project / "src/main/resources/assets/unusual_prehistory" / relative).exists())
            finally:
                restore_arthropleura_assets.ASSETS = original

    def test_rejects_unsafe_paths_and_malformed_locks(self):
        with self.assertRaises(ValueError):
            restore_arthropleura_assets.lock_entry("../escape.png", ["0" * 40, 1])
        with self.assertRaises(ValueError):
            restore_arthropleura_assets.lock_entry("textures/x.png", ["0" * 40, 1, "../escape.png"])
        with self.assertRaises(ValueError):
            restore_arthropleura_assets.lock_entry("textures/x.png", ["bad", 1])


if __name__ == "__main__":
    unittest.main()
