#!/usr/bin/env python3
"""Verify every manifest texture is present byte-for-byte in each distributable JAR."""

from __future__ import annotations

import argparse
import hashlib
import json
import sys
import zipfile
from pathlib import Path, PurePosixPath


REQUIRED_PACKAGED_MODELS = (
    "assets/unusual_prehistory/models/item/concave_fossil.json",
    "assets/unusual_prehistory/models/item/gargantuan_fossil.json",
    "assets/unusual_prehistory/models/item/scythe_fossil.json",
    "assets/unusual_prehistory/models/item/concavenator_egg.json",
    "assets/unusual_prehistory/models/item/concavenator_spawn_egg.json",
    "assets/unusual_prehistory/models/item/leedsichthys_roe.json",
    "assets/unusual_prehistory/models/item/leedsichthys_spawn_egg.json",
    "assets/unusual_prehistory/models/item/leedsichthys_slice.json",
    "assets/unusual_prehistory/models/item/leedsichthys_slice_block.json",
    "assets/unusual_prehistory/models/item/leedsichthys_slice_slab.json",
    "assets/unusual_prehistory/models/item/leedsichthys_slice_stairs.json",
    "assets/unusual_prehistory/models/item/therizinosaurus_egg.json",
    "assets/unusual_prehistory/models/item/therizinosaurus_spawn_egg.json",
    "assets/unusual_prehistory/blockstates/leedsichthys_slice_block.json",
    "assets/unusual_prehistory/blockstates/leedsichthys_slice_slab.json",
    "assets/unusual_prehistory/blockstates/leedsichthys_slice_stairs.json",
    "assets/unusual_prehistory/models/block/leedsichthys_slice_block.json",
    "assets/unusual_prehistory/models/block/leedsichthys_slice_slab.json",
    "assets/unusual_prehistory/models/block/leedsichthys_slice_slab_top.json",
    "assets/unusual_prehistory/models/block/leedsichthys_slice_stairs.json",
    "assets/unusual_prehistory/models/block/leedsichthys_slice_stairs_inner.json",
    "assets/unusual_prehistory/models/block/leedsichthys_slice_stairs_outer.json",
)


def normalized_texture_path(value: str) -> str:
    if not isinstance(value, str) or not value:
        raise AssertionError(f"Invalid manifest texture path: {value!r}")
    path = PurePosixPath(value)
    if path.is_absolute() or ".." in path.parts or not path.parts or path.parts[0] != "textures":
        raise AssertionError(f"Unsafe manifest texture path: {value!r}")
    return path.as_posix()


def expected_assets(project_root: Path, manifest_path: Path) -> dict[str, bytes]:
    try:
        manifest = json.loads(manifest_path.read_text(encoding="utf-8"))
    except Exception as exc:
        raise AssertionError(f"Cannot read texture manifest {manifest_path}: {exc}") from exc
    if manifest.get("schema") != 1:
        raise AssertionError("Unsupported model texture manifest schema.")

    expected: dict[str, bytes] = {}
    texture_entries = list(manifest.get("species", []))
    texture_entries.extend(
        entry for entry in manifest.get("historical_models", [])
        if entry.get("assets")
    )
    for species in texture_entries:
        species_id = species.get("id", "<unknown>")
        assets = species.get("assets", [])
        if not assets:
            raise AssertionError(f"{species_id}: no texture assets in manifest.")
        for asset in assets:
            rel = normalized_texture_path(asset.get("target_path"))
            source = project_root / "src/main/resources/assets/unusual_prehistory" / Path(*PurePosixPath(rel).parts)
            if not source.is_file():
                raise AssertionError(f"{species_id}: source texture is missing: {source}")
            data = source.read_bytes()
            previous = expected.get(rel)
            if previous is not None and previous != data:
                raise AssertionError(f"{species_id}: conflicting source bytes registered for {rel}.")
            expected[rel] = data
    if not expected:
        raise AssertionError("The texture manifest contains no packaged assets.")
    return expected


def verify_jar(jar_path: Path, expected: dict[str, bytes]) -> dict:
    if not jar_path.is_file():
        raise AssertionError(f"Distributable JAR does not exist: {jar_path}")
    try:
        with zipfile.ZipFile(jar_path) as archive:
            damaged = archive.testzip()
            if damaged:
                raise AssertionError(f"{jar_path}: corrupt ZIP entry {damaged}.")
            names = set(archive.namelist())
            missing_models = [entry for entry in REQUIRED_PACKAGED_MODELS if entry not in names]
            if missing_models:
                raise AssertionError(
                    f"{jar_path}: required new-port model resources are missing: "
                    + ", ".join(missing_models)
                )
            checked = 0
            for texture_path, source_bytes in sorted(expected.items()):
                jar_entry = f"assets/unusual_prehistory/{texture_path}"
                if jar_entry not in names:
                    raise AssertionError(f"{jar_path}: packaged texture is missing: {jar_entry}")
                packaged_bytes = archive.read(jar_entry)
                if packaged_bytes != source_bytes:
                    source_sha = hashlib.sha256(source_bytes).hexdigest()
                    packaged_sha = hashlib.sha256(packaged_bytes).hexdigest()
                    raise AssertionError(
                        f"{jar_path}: packaged texture differs from source: {jar_entry} "
                        f"(source={source_sha}, packaged={packaged_sha})."
                    )
                checked += 1
    except zipfile.BadZipFile as exc:
        raise AssertionError(f"Invalid distributable JAR {jar_path}: {exc}") from exc

    return {
        "jar": str(jar_path),
        "checked_texture_count": checked,
        "checked_texture_paths": sorted(expected),
    }


def verify(project_root: Path, manifest_path: Path, jar_paths: list[Path]) -> dict:
    root = project_root.resolve()
    manifest = manifest_path if manifest_path.is_absolute() else root / manifest_path
    expected = expected_assets(root, manifest.resolve())
    reports = []
    for supplied_path in jar_paths:
        jar = supplied_path if supplied_path.is_absolute() else root / supplied_path
        reports.append(verify_jar(jar.resolve(), expected))
    return {
        "acceptance": "PASS",
        "manifest_texture_count": len(expected),
        "jars": reports,
    }


def main() -> int:
    parser = argparse.ArgumentParser()
    parser.add_argument("--project-root", type=Path, default=Path("."))
    parser.add_argument("--manifest", type=Path, default=Path("tools/model_texture_pair_manifest.json"))
    parser.add_argument("--jar", type=Path, action="append", required=True)
    args = parser.parse_args()

    try:
        report = verify(args.project_root, args.manifest, args.jar)
    except (AssertionError, OSError, ValueError) as exc:
        print(f"ERROR: {exc}", file=sys.stderr)
        return 1
    print(json.dumps(report, indent=2))
    return 0


if __name__ == "__main__":
    raise SystemExit(main())
