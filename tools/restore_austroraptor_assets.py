#!/usr/bin/env python3
"""Restore byte-identical Austroraptor assets from the pinned UP2 2.0.0 donor checkout."""

from __future__ import annotations

import argparse
import hashlib
import json
import shutil
from pathlib import Path

ASSETS = {
    "textures/entity/mob/austroraptor/austroraptor.png": [
        "2d26f3eca9ea1cc556eeff840dd0ba71132dddab",
        6235
    ],
    "textures/gui/paleopedia/icons/austroraptor.png": [
        "11fe7504ae1eb79952c257ddd9d33a2fe1a0209d",
        260
    ],
    "textures/item/austroraptor_egg.png": [
        "93517e8ca1bdf41752d15a8d4fc0c5cd7846fe1e",
        515
    ],
    "textures/item/gracile_fossil.png": [
        "d9aa61deddb57bd0423c26a72d862a0de4567bd5",
        528
    ],
    "sounds/entity/mob/austroraptor/attack1.ogg": [
        "246f66aa146d04b709fc84e6dc1dbe2d1f6e99e2",
        11015
    ],
    "sounds/entity/mob/austroraptor/attack2.ogg": [
        "3e8fcc6394d02c7a1bb7ed121f9906eb3877aac6",
        10106
    ],
    "sounds/entity/mob/austroraptor/death1.ogg": [
        "4418189df8fffa3d9f386f2d72ed7b6947eb4444",
        14165
    ],
    "sounds/entity/mob/austroraptor/hiss1.ogg": [
        "9161a250da5e42c153bc575544702630a300e8e5",
        26406
    ],
    "sounds/entity/mob/austroraptor/hiss2.ogg": [
        "77cfa73e0ee623491e3925c3033a3fcc43f2af79",
        26561
    ],
    "sounds/entity/mob/austroraptor/hiss3.ogg": [
        "0da5fdddcadf0fb5912fe6933e56dfe28988b81a",
        27813
    ],
    "sounds/entity/mob/austroraptor/hurt1.ogg": [
        "32bfe7174be4ad99503deefe9f3af92f2175e8be",
        9904
    ],
    "sounds/entity/mob/austroraptor/hurt2.ogg": [
        "ff088afacece784c8a8bda7fbe8818c91edcf26b",
        9278
    ],
    "sounds/entity/mob/austroraptor/idle1.ogg": [
        "13240c518d70370e9336080a484779987b1ed265",
        8901
    ],
    "sounds/entity/mob/austroraptor/idle2.ogg": [
        "002347dcc2389126ac1d3df238395f820c93254e",
        7917
    ],
    "sounds/entity/mob/austroraptor/idle3.ogg": [
        "429eb271a26e43e01bc9be845fde44202fea20b9",
        9836
    ],
    "sounds/entity/mob/austroraptor/idle4.ogg": [
        "5ad22aac89d40375e5130590ce291d0ecca07486",
        10535
    ],
    "sounds/entity/mob/austroraptor/scream1.ogg": [
        "eaabd121e6ecc3ef3eb113b281cc967700ebd5ff",
        16304
    ]
}

def git_blob_sha(data: bytes) -> str:
    header = f"blob {len(data)}\0".encode("ascii")
    return hashlib.sha1(header + data).hexdigest()


def sha256(data: bytes) -> str:
    return hashlib.sha256(data).hexdigest()


def restore_assets(donor_root: Path, project_root: Path) -> list[dict]:
    donor_assets = donor_root / "src/main/resources/assets/unusual_prehistory"
    target_assets = project_root / "src/main/resources/assets/unusual_prehistory"
    results = []

    for relative_path, (expected_blob_sha, expected_size) in sorted(ASSETS.items()):
        if len(expected_blob_sha) != 40 or any(character not in "0123456789abcdef" for character in expected_blob_sha):
            raise ValueError(
                f"Invalid pinned Git blob SHA-1 in asset lock: {relative_path} "
                f"({expected_blob_sha!r})"
            )

        source = donor_assets / relative_path
        target = target_assets / relative_path
        if not source.is_file():
            raise FileNotFoundError(f"Pinned donor asset is missing: {source}")

        source_bytes = source.read_bytes()
        source_blob_sha = git_blob_sha(source_bytes)
        if len(source_bytes) != expected_size or source_blob_sha != expected_blob_sha:
            raise ValueError(
                f"Donor asset does not match the pinned lock: {relative_path} "
                f"(size={len(source_bytes)}, git_blob_sha={source_blob_sha})"
            )

        target.parent.mkdir(parents=True, exist_ok=True)
        if not target.is_file() or target.read_bytes() != source_bytes:
            shutil.copyfile(source, target)

        target_bytes = target.read_bytes()
        target_blob_sha = git_blob_sha(target_bytes)
        if target_blob_sha != expected_blob_sha or len(target_bytes) != expected_size:
            raise ValueError(f"Restored target asset failed verification: {target}")

        results.append({
            "path": relative_path,
            "size": expected_size,
            "git_blob_sha": expected_blob_sha,
            "sha256": sha256(target_bytes),
        })

    return results


def main() -> int:
    parser = argparse.ArgumentParser()
    parser.add_argument("--donor-root", type=Path, required=True)
    parser.add_argument("--project-root", type=Path, default=Path("."))
    args = parser.parse_args()

    results = restore_assets(args.donor_root.resolve(), args.project_root.resolve())
    print(json.dumps({
        "acceptance": "PASS",
        "restored_asset_count": len(results),
        "assets": results,
    }, indent=2))
    return 0


if __name__ == "__main__":
    raise SystemExit(main())
