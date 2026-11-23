#!/usr/bin/env python3
"""Restore byte-identical Arthropleura assets from the pinned UP2 2.0.0 donor checkout."""

from __future__ import annotations

import argparse
import hashlib
import json
import shutil
from pathlib import Path

# Each lock is [git_blob_sha1, byte_size]. A third value may specify a different
# donor-relative path when the target's renderer/template uses a different layout.
ASSETS = {
    "textures/entity/mob/arthropleura/royal.png": ["d3212773441c927879fc2bdafc5d1a25d7a6d043", 4626],
    "textures/entity/mob/arthropleura/crimson.png": ["2c5f71c091c07d76b823ba1839d61e1dd34597cd", 4631],
    "textures/entity/mob/arthropleura/golden.png": ["2728db99f500270b972b91c1293625e0bdf78331", 4557],
    "textures/entity/mob/arthropleura/scarab.png": ["116bd9e6911fd4c4eef38bfa6cb884266b2d1292", 5305],
    "textures/entity/mob/arthropleura/trilobite.png": ["0dc6a2b67b2fc2b294bdf672dd5b57902db3f3f1", 5332],
    "textures/gui/paleopedia/icons/arthropleura.png": ["1aca9a170e36e1db3d78bbe0dabb5151b92d7e94", 259],
    "textures/gui/paleopedia/images/arthropleura.png": [
        "b69f0610334e89af5a6237cc9ebf52f5a3041207",
        15038,
        "textures/gui/paleopedia/images/mob_renders/arthropleura.png",
    ],
    "textures/item/forcipule_fossil.png": ["fc6393717219fd4a043ec26232c152e911b8cbb0", 511],
    "textures/item/brown_mushroom_on_a_stick.png": ["0c3693af20c3fe46d8d08f0bfbcefb061417e891", 359],
    "textures/block/arthropleura_eggs.png": ["a4b885ecba7e29941c03c2f4699e914aad645079", 525],
    "textures/item/arthropleura_eggs.png": ["a32abececca9ad3f2c80397105989c6dd9f9b462", 716],
    "sounds/entity/mob/arthropleura/death1.ogg": ["bf78db875f2b91982f317dd07e8df880a729e6eb", 22601],
    "sounds/entity/mob/arthropleura/hurt1.ogg": ["db5880d74f497884f1dfef8969f7854a0d41e339", 13439],
    "sounds/entity/mob/arthropleura/hurt2.ogg": ["1e87f6dc8ab9786eb7d9cbd5533c9a11080d0596", 11617],
    "sounds/entity/mob/arthropleura/hurt3.ogg": ["ad2e011aab018934ae14a7c2055832d47a54729d", 13996],
    "sounds/entity/mob/arthropleura/idle1.ogg": ["b850615143e619deea8ea7601c6616c580b7d03e", 18491],
    "sounds/entity/mob/arthropleura/idle2.ogg": ["5e967caacd80bf4adc12b1f64b720263901341c4", 20751],
    "sounds/entity/mob/arthropleura/idle3.ogg": ["2bd982b57358ff3f6cdc4c86b9ce0120b111b283", 20669],
    "sounds/entity/mob/arthropleura/idle4.ogg": ["9dedcc3569c953c63655ca9f212f05f36ba8d5a4", 17967],
}


def git_blob_sha(data: bytes) -> str:
    header = f"blob {len(data)}".encode("ascii") + bytes((0,))
    return hashlib.sha1(header + data).hexdigest()


def sha256(data: bytes) -> str:
    return hashlib.sha256(data).hexdigest()


def lock_entry(target_relative: str, value: list) -> tuple[str, str, int]:
    if len(value) == 2:
        expected_sha, expected_size = value
        source_relative = target_relative
    elif len(value) == 3:
        expected_sha, expected_size, source_relative = value
    else:
        raise ValueError(f"Invalid asset lock entry for {target_relative}: {value!r}")

    if not isinstance(expected_sha, str) or len(expected_sha) != 40 or any(
        character not in "0123456789abcdef" for character in expected_sha
    ):
        raise ValueError(f"Invalid pinned Git blob SHA-1 in asset lock: {target_relative}")
    if not isinstance(expected_size, int) or expected_size <= 0:
        raise ValueError(f"Invalid pinned byte size in asset lock: {target_relative}")
    if not isinstance(source_relative, str):
        raise ValueError(f"Invalid donor source path in asset lock: {target_relative}")

    for path in (target_relative, source_relative):
        relative = Path(path)
        if relative.is_absolute() or ".." in relative.parts or not relative.parts:
            raise ValueError(f"Unsafe asset path in lock: {path!r}")

    return expected_sha, source_relative, expected_size


def restore_assets(donor_root: Path, project_root: Path) -> list[dict]:
    donor_assets = donor_root / "src/main/resources/assets/unusual_prehistory"
    target_assets = project_root / "src/main/resources/assets/unusual_prehistory"
    results = []

    for target_relative, value in sorted(ASSETS.items()):
        expected_blob_sha, source_relative, expected_size = lock_entry(target_relative, value)
        source = donor_assets / source_relative
        target = target_assets / target_relative
        if not source.is_file():
            raise FileNotFoundError(f"Pinned donor asset is missing: {source}")

        source_bytes = source.read_bytes()
        source_blob_sha = git_blob_sha(source_bytes)
        if len(source_bytes) != expected_size or source_blob_sha != expected_blob_sha:
            raise ValueError(
                f"Donor asset does not match the pinned lock: {source_relative} "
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
            "target_path": target_relative,
            "source_path": source_relative,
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
