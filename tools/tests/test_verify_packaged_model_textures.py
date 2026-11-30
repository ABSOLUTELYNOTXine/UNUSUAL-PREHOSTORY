from __future__ import annotations

import json
import sys
import tempfile
import unittest
import zipfile
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parents[1]))
import verify_packaged_model_textures as packaged


class PackagedModelTextureTests(unittest.TestCase):
    def create_fixture(self, root: Path, packaged_bytes: bytes | None = None):
        texture = b"example-png-bytes"
        texture_path = "textures/entity/mob/example.png"
        source = root / "src/main/resources/assets/unusual_prehistory" / texture_path
        source.parent.mkdir(parents=True)
        source.write_bytes(texture)

        manifest = root / "manifest.json"
        manifest.write_text(json.dumps({
            "schema": 1,
            "species": [{
                "id": "example",
                "assets": [{"target_path": texture_path}]
            }]
        }), encoding="utf-8")

        jar = root / "example.jar"
        with zipfile.ZipFile(jar, "w") as archive:
            archive.writestr("assets/unusual_prehistory/" + texture_path,
                             texture if packaged_bytes is None else packaged_bytes)
            for model_path in packaged.REQUIRED_PACKAGED_MODELS:
                archive.writestr(model_path, "{}")
        return manifest, jar, texture_path, texture

    def test_exact_source_texture_is_present_in_jar(self):
        with tempfile.TemporaryDirectory() as temp:
            root = Path(temp)
            manifest, jar, _, _ = self.create_fixture(root)
            report = packaged.verify(root, manifest, [jar])
            self.assertEqual(report["acceptance"], "PASS")
            self.assertEqual(report["manifest_texture_count"], 1)
            self.assertEqual(report["jars"][0]["checked_texture_count"], 1)

    def test_missing_packaged_texture_fails(self):
        with tempfile.TemporaryDirectory() as temp:
            root = Path(temp)
            manifest, jar, _, texture = self.create_fixture(root)
            with zipfile.ZipFile(jar, "w") as archive:
                archive.writestr("some/other/path.png", texture)
                for model_path in packaged.REQUIRED_PACKAGED_MODELS:
                    archive.writestr(model_path, "{}")
            with self.assertRaises(AssertionError):
                packaged.verify(root, manifest, [jar])

    def test_missing_required_new_port_model_fails(self):
        with tempfile.TemporaryDirectory() as temp:
            root = Path(temp)
            manifest, jar, _, texture = self.create_fixture(root)
            with zipfile.ZipFile(jar, "w") as archive:
                archive.writestr("assets/unusual_prehistory/textures/entity/mob/example.png", texture)
                for model_path in packaged.REQUIRED_PACKAGED_MODELS[1:]:
                    archive.writestr(model_path, "{}")
            with self.assertRaisesRegex(AssertionError, "required new-port model resources are missing"):
                packaged.verify(root, manifest, [jar])

    def test_changed_packaged_texture_fails(self):
        with tempfile.TemporaryDirectory() as temp:
            root = Path(temp)
            manifest, jar, _, _ = self.create_fixture(root, b"wrong-png-bytes")
            with self.assertRaises(AssertionError):
                packaged.verify(root, manifest, [jar])

    def test_historical_model_textures_are_verified_in_jars(self):
        with tempfile.TemporaryDirectory() as temp:
            root = Path(temp)
            texture = b"historical-eepy-png-bytes"
            texture_path = "textures/entity/mob/coelophysis/coelophysis_eepy.png"
            source = root / "src/main/resources/assets/unusual_prehistory" / texture_path
            source.parent.mkdir(parents=True)
            source.write_bytes(texture)

            manifest = root / "manifest.json"
            manifest.write_text(json.dumps({
                "schema": 1,
                "species": [],
                "historical_models": [{
                    "id": "coelophysis",
                    "assets": [{"target_path": texture_path}]
                }]
            }), encoding="utf-8")

            jar = root / "historical.jar"
            with zipfile.ZipFile(jar, "w") as archive:
                archive.writestr("assets/unusual_prehistory/" + texture_path, texture)
                for model_path in packaged.REQUIRED_PACKAGED_MODELS:
                    archive.writestr(model_path, "{}")

            report = packaged.verify(root, manifest, [jar])
            self.assertEqual(report["acceptance"], "PASS")
            self.assertEqual(report["manifest_texture_count"], 1)
            self.assertEqual(report["jars"][0]["checked_texture_count"], 1)

    def test_parent_traversal_texture_path_fails(self):
        with self.assertRaises(AssertionError):
            packaged.normalized_texture_path("textures/../outside.png")


if __name__ == "__main__":
    unittest.main()
