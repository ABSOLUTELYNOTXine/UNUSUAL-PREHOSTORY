from __future__ import annotations

import sys
import tempfile
import unittest
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parents[1]))
import restore_mollusk_assets


class RestoreMolluskAssetsTests(unittest.TestCase):
    def test_pinned_asset_locks_are_valid_and_exclude_plushie(self):
        self.assertEqual(len(restore_mollusk_assets.ASSETS), 40)
        for path, lock in restore_mollusk_assets.ASSETS.items():
            with self.subTest(path=path):
                self.assertEqual(len(lock), 2)
                self.assertRegex(lock[0], r"^[0-9a-f]{40}$")
                self.assertGreater(lock[1], 0)
        self.assertFalse(any("plushie" in path.lower() for path in restore_mollusk_assets.ASSETS))
        self.assertEqual(
            restore_mollusk_assets.ASSETS["textures/entity/mob/ammonite/hoplites.png"],
            ["297fe1a4ecc802e157f2f0d875931c1221d7f23d", 3253],
        )

    def test_restores_locked_bytes_idempotently(self):
        with tempfile.TemporaryDirectory() as temporary:
            root = Path(temporary)
            donor = root / "donor"
            project = root / "project"
            relative = "textures/entity/mob/ammonite/hoplites.png"
            content = b"pinned-ammonite-atlas-test"
            source = donor / "src/main/resources/assets/unusual_prehistory" / relative
            source.parent.mkdir(parents=True)
            source.write_bytes(content)
            original = restore_mollusk_assets.ASSETS
            restore_mollusk_assets.ASSETS = {relative: [restore_mollusk_assets.git_blob_sha(content), len(content)]}
            try:
                first = restore_mollusk_assets.restore_assets(donor, project)
                second = restore_mollusk_assets.restore_assets(donor, project)
                target = project / "src/main/resources/assets/unusual_prehistory" / relative
                self.assertEqual(target.read_bytes(), content)
                self.assertEqual(first, second)
            finally:
                restore_mollusk_assets.ASSETS = original

    def test_normalizes_windows_crlf_for_locked_json_assets(self):
        with tempfile.TemporaryDirectory() as temporary:
            root = Path(temporary)
            donor = root / "donor"
            project = root / "project"
            relative = "patchouli_books/paleopedia/en_us/entries/mobs/ammonite.json"
            canonical = b'{\n  "name": "Ammonite"\n}\n'
            windows_checkout = canonical.replace(b"\n", b"\r\n")
            source = donor / "src/main/resources/assets/unusual_prehistory" / relative
            source.parent.mkdir(parents=True)
            source.write_bytes(windows_checkout)
            original = restore_mollusk_assets.ASSETS
            restore_mollusk_assets.ASSETS = {
                relative: [restore_mollusk_assets.git_blob_sha(canonical), len(canonical)]
            }
            try:
                result = restore_mollusk_assets.restore_assets(donor, project)
                target = project / "src/main/resources/assets/unusual_prehistory" / relative
                self.assertEqual(target.read_bytes(), canonical)
                self.assertEqual(result[0]["git_blob_sha"], restore_mollusk_assets.git_blob_sha(canonical))
            finally:
                restore_mollusk_assets.ASSETS = original

    def test_rejects_changed_donor_bytes(self):
        with tempfile.TemporaryDirectory() as temporary:
            root = Path(temporary)
            donor = root / "donor"
            project = root / "project"
            relative = "sounds/entity/mob/ammonite/idle1.ogg"
            source = donor / "src/main/resources/assets/unusual_prehistory" / relative
            source.parent.mkdir(parents=True)
            source.write_bytes(b"not-the-pinned-donor")
            original = restore_mollusk_assets.ASSETS
            restore_mollusk_assets.ASSETS = {relative: ["0" * 40, 20]}
            try:
                with self.assertRaises(ValueError):
                    restore_mollusk_assets.restore_assets(donor, project)
                self.assertFalse((project / "src/main/resources/assets/unusual_prehistory" / relative).exists())
            finally:
                restore_mollusk_assets.ASSETS = original

    def test_rejects_missing_donor_file(self):
        with tempfile.TemporaryDirectory() as temporary:
            root = Path(temporary)
            relative = "textures/item/spiral_fossil.png"
            original = restore_mollusk_assets.ASSETS
            restore_mollusk_assets.ASSETS = {relative: ["0" * 40, 1]}
            try:
                with self.assertRaises(FileNotFoundError):
                    restore_mollusk_assets.restore_assets(root / "donor", root / "project")
            finally:
                restore_mollusk_assets.ASSETS = original


if __name__ == "__main__":
    unittest.main()
