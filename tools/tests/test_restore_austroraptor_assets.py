from __future__ import annotations

import sys
import tempfile
import unittest
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parents[1]))
import restore_austroraptor_assets


class RestoreAustroraptorAssetsTests(unittest.TestCase):
    def test_all_locked_git_blob_ids_are_full_sha1_values(self):
        for relative_path, (blob_sha, size) in restore_austroraptor_assets.ASSETS.items():
            with self.subTest(relative_path=relative_path):
                self.assertRegex(blob_sha, r"^[0-9a-f]{40}$")
                self.assertGreater(size, 0)

    def test_restores_only_locked_bytes_and_is_repeatable(self):
        with tempfile.TemporaryDirectory() as temp:
            root = Path(temp)
            donor = root / "donor"
            project = root / "project"
            source_root = donor / "src/main/resources/assets/unusual_prehistory"
            target_root = project / "src/main/resources/assets/unusual_prehistory"
            relative = "textures/entity/mob/austroraptor/austroraptor.png"
            payload = b"pinned-test-png-bytes"
            source = source_root / relative
            source.parent.mkdir(parents=True)
            source.write_bytes(payload)

            original = restore_austroraptor_assets.ASSETS
            restore_austroraptor_assets.ASSETS = {
                relative: [restore_austroraptor_assets.git_blob_sha(payload), len(payload)]
            }
            try:
                first = restore_austroraptor_assets.restore_assets(donor, project)
                self.assertEqual(target_root.joinpath(relative).read_bytes(), payload)
                second = restore_austroraptor_assets.restore_assets(donor, project)
                self.assertEqual(first, second)
                self.assertEqual(first[0]["sha256"], restore_austroraptor_assets.sha256(payload))
            finally:
                restore_austroraptor_assets.ASSETS = original

    def test_rejects_donor_git_blob_mismatch(self):
        with tempfile.TemporaryDirectory() as temp:
            root = Path(temp)
            donor = root / "donor"
            project = root / "project"
            relative = "textures/entity/mob/austroraptor/austroraptor.png"
            source = donor / "src/main/resources/assets/unusual_prehistory" / relative
            source.parent.mkdir(parents=True)
            source.write_bytes(b"not-the-locked-bytes")

            original = restore_austroraptor_assets.ASSETS
            restore_austroraptor_assets.ASSETS = {relative: ["0" * 40, 10]}
            try:
                with self.assertRaises(ValueError):
                    restore_austroraptor_assets.restore_assets(donor, project)
            finally:
                restore_austroraptor_assets.ASSETS = original


if __name__ == "__main__":
    unittest.main()
