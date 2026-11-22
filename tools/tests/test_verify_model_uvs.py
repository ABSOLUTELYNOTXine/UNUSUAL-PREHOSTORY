from __future__ import annotations

import sys
import unittest
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parents[1]))
import verify_model_uvs


class ModelPartCubeUvTests(unittest.TestCase):
    def test_exact_minecraft_1201_body_cube_face_layout(self):
        cube = {"u": 0, "v": 0, "w": 27, "h": 34, "d": 38}
        actual = {
            face: rect[:4]
            for face, rect in verify_model_uvs.face_uv_rectangles(cube).items()
        }
        self.assertEqual(actual, {
            "DOWN": (38, 0, 27, 38),
            "UP": (65, 0, 27, 38),
            "NORTH": (38, 38, 27, 34),
            "SOUTH": (103, 38, 27, 34),
            "WEST": (0, 38, 38, 34),
            "EAST": (65, 38, 38, 34),
        })

    def test_up_and_down_use_distinct_ordered_uv_rectangles(self):
        cube = {"u": 10, "v": 20, "w": 7, "h": 5, "d": 3}
        faces = verify_model_uvs.face_uv_rectangles(cube)
        self.assertEqual(faces["DOWN"][:4], (13, 20, 7, 3))
        self.assertEqual(faces["UP"][:4], (20, 20, 7, 3))

    def test_zero_height_cube_has_only_up_and_down_faces(self):
        cube = {"u": -4, "v": 14, "w": 1, "h": 0, "d": 11}
        faces = verify_model_uvs.face_uv_rectangles(cube)
        visible = {name for name, rect in faces.items() if rect[4] > 0}
        self.assertEqual(visible, {"DOWN", "UP"})

    def test_mirror_changes_winding_not_uv_rectangle_origins(self):
        cube = {"u": 72, "v": 150, "w": 21, "h": 2, "d": 12}
        self.assertEqual(
            verify_model_uvs.face_uv_rectangles(cube),
            verify_model_uvs.face_uv_rectangles({**cube, "mirror": True}),
        )

    def test_parser_tracks_mirror_toggle_and_reset(self):
        source = '''
        public static LayerDefinition createBodyLayer() {
            MeshDefinition meshdefinition = new MeshDefinition();
            PartDefinition root = meshdefinition.getRoot();
            PartDefinition part = root.addOrReplaceChild("part",
                CubeListBuilder.create()
                    .texOffs(0, 0).mirror()
                    .addBox(0, 0, 0, 2, 3, 4, new CubeDeformation(0))
                    .mirror(false)
                    .addBox(0, 0, 0, 1, 1, 1, new CubeDeformation(0)),
                PartPose.ZERO);
            return LayerDefinition.create(meshdefinition, 16, 16);
        }
        '''
        boxes = verify_model_uvs.extract_boxes(source)
        self.assertEqual(len(boxes), 2)
        self.assertTrue(boxes[0]["mirror"])
        self.assertFalse(boxes[1]["mirror"])
        self.assertEqual((boxes[1]["u"], boxes[1]["v"]), (0, 0))


if __name__ == "__main__":
    unittest.main()
