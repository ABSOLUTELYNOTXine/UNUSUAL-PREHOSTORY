from __future__ import annotations

import argparse
import hashlib
import json
from pathlib import Path

ASSETS = {
    "sounds/entity/mob/ammonite/block1.ogg": ["ca2ef6e497f39493934e64b751f8806e8ab4eac1", 4760],
    "sounds/entity/mob/ammonite/block2.ogg": ["db575ab8039d5cd33d42548bd7f891f8346cd0a2", 4602],
    "sounds/entity/mob/ammonite/idle1.ogg": ["883735c7a43658c3d37cc09e91e98060f048b13e", 35396],
    "sounds/entity/mob/ammonite/idle2.ogg": ["8230d3d3759e8ab49eb2b0440cbcb706048e766d", 28966],
    "sounds/entity/mob/ammonite/idle3.ogg": ["355ad7000df9146a3c523dfb8cf56ec17a5aee4d", 42085],
    "sounds/entity/mob/ammonite/idle4.ogg": ["9816f899fda8c627669282ce2bdf5ca4a7c793e2", 35027],
    "sounds/entity/mob/ammonite/idle5.ogg": ["38d3741da7578c312afe0f32a5300dc180846b5e", 22718],
    "sounds/entity/mob/ammonite/swim1.ogg": ["3c486732f4740c7d6c75228c3f6872517fea4239", 25609],
    "sounds/entity/mob/ammonite/swim2.ogg": ["18312997af5ce11da4d8a7ecee38d99560a23aea", 22291],
    "sounds/entity/mob/ammonite/swim3.ogg": ["66c4ae66c515fca6c32e808c3bd1b00d21cfc665", 23642],
    "sounds/entity/mob/ammonite/swim4.ogg": ["21445cc8835951b0fb04081dcb2718fd354ebe74", 21315],
    "sounds/entity/mob/ammonite/swim5.ogg": ["f356594d34c89d9fb5a7356fa192e1d3837988a9", 19913],
    "sounds/entity/mob/giant_campanile/step1.ogg": ["a406c725ec4de95506d0f6965a2578beba490c65", 8091],
    "sounds/entity/mob/giant_campanile/step2.ogg": ["009421f9abe859578828c642782def61e1053f76", 9881],
    "sounds/entity/mob/giant_campanile/step3.ogg": ["103c75bf3172e56a7210796b83d79aefd17de843", 9558],
    "textures/block/ammonite_eggs.png": ["f9ae86ae723ec8c438137acd94001e6a57f91877", 506],
    "textures/block/cameroceras_eggs.png": ["98900c8f52d582b768dd5488f6636437c963f8b4", 376],
    "textures/block/giant_campanile_eggs.png": ["84a4841470f7baca143e8dab50c770854828a26f", 400],
    "textures/entity/mob/ammonite/crioceratites.png": ["86cdc1286758820b52a4a8499772bc69010fad2b", 1985],
    "textures/entity/mob/ammonite/hoplites.png": ["297fe1a4ecc802e157f2f0d875931c1221d7f23d", 3253],
    "textures/entity/mob/ammonite/nostoceras.png": ["11df2232c18ca36e11d86998a513ac2c08fa3276", 2040],
    "textures/entity/mob/ammonite/pinacoceras.png": ["f7ca3889739e8d440175c0502b8cb9f470928318", 1852],
    "textures/entity/mob/ammonite/tropites.png": ["e8f515513a72b24ce24b1ca169ef6e8b3eb7c394", 2115],
    "textures/entity/mob/cameroceras/cameroceras.png": ["35933213478c975c280e99a7ba757913c71407d4", 13974],
    "textures/entity/mob/giant_campanile/giant_campanile.png": ["fd713449a73b0306a3a413a0c710a61df8f9182b", 7650],
    "textures/gui/paleopedia/icons/ammonite.png": ["7611e3727636beb2ead80ec666b216208be58481", 217],
    "textures/gui/paleopedia/icons/cameroceras.png": ["51e53fc7660437fad0d0ee6ee2a9b93797688ebf", 267],
    "textures/gui/paleopedia/icons/giant_campanile.png": ["0b3acc45e8d3eceb1bc2774f9fc2db05b5b89d25", 225],
    "textures/gui/paleopedia/images/mob_renders/ammonite.png": ["f954a32b4d2903caddde8303bca7c43cca667e12", 26204],
    "textures/gui/paleopedia/images/mob_renders/ammonite_unknown.png": ["246b0dac9b6bcf624735ecec99c7ad6cf56e673a", 3219],
    "textures/item/ammonite_bucket_hoplites.png": ["9e5f0334dd1dd3d53ab01ea027edcde8be252b50", 557],
    "textures/item/ammonite_eggs.png": ["9948d77d5eabb594cbba7cda36e0ab1fe045c93a", 714],
    "textures/item/ammonite_hoplites_bucket.png": ["9e5f0334dd1dd3d53ab01ea027edcde8be252b50", 557],
    "textures/item/cameroceras_eggs.png": ["5fd43fbf597152d43affdb1321855a85c21cd025", 511],
    "textures/item/giant_campanile_eggs.png": ["68ed65e6979ee80daad59110b9d820e598dccc1e", 610],
    "textures/item/pillar_fossil.png": ["3e7d4969c6efc4a6df1a13caf1509bc181a90223", 481],
    "textures/item/rocket_fossil.png": ["96794c2eeaf5e5311281e47e974a90eb9b41101e", 430],
    "textures/item/spiral_fossil.png": ["15c558f4055bafcd2fc45b30e19bb4e281221a6e", 445],
    "patchouli_books/paleopedia/en_us/entries/mobs/ammonite.json": ["e5c2fbfae018aead76b98ff3c030e80249292b0d", 1778],
    "patchouli_books/paleopedia/en_us/entries/mobs/giant_campanile.json": ["32d81fc35d1ad080cc57071f418caa12b93cd2a0", 1273],
}


def git_blob_sha(data: bytes) -> str:
    header = f"blob {len(data)}".encode("ascii") + bytes((0,))
    return hashlib.sha1(header + data).hexdigest()


def restore_assets(donor_root: Path, project_root: Path) -> list[dict]:
    donor_assets = donor_root / "src/main/resources/assets/unusual_prehistory"
    target_assets = project_root / "src/main/resources/assets/unusual_prehistory"
    results = []
    for relative_path, lock in sorted(ASSETS.items()):
        if not isinstance(lock, list) or len(lock) != 2:
            raise ValueError(f"Invalid asset lock entry: {relative_path}")
        expected_sha, expected_size = lock
        relative = Path(relative_path)
        if relative.is_absolute() or ".." in relative.parts or not relative.parts:
            raise ValueError(f"Unsafe asset path: {relative_path}")
        source = donor_assets / relative
        target = target_assets / relative
        if not source.is_file():
            raise FileNotFoundError(f"Pinned donor asset is missing: {source}")
        content = source.read_bytes()
        if relative.suffix.lower() in {".json", ".mcmeta"}:
            content = content.replace(b"\r\n", b"\n").replace(b"\r", b"\n")
        actual_sha = git_blob_sha(content)
        if len(content) != expected_size or actual_sha != expected_sha:
            raise ValueError(f"Donor asset differs from pinned lock: {relative_path} (size={len(content)}, blob={actual_sha})")
        target.parent.mkdir(parents=True, exist_ok=True)
        if not target.is_file() or target.read_bytes() != content:
            target.write_bytes(content)
        restored = target.read_bytes()
        if len(restored) != expected_size or git_blob_sha(restored) != expected_sha:
            raise ValueError(f"Restored asset failed verification: {target}")
        results.append({
            "path": relative_path,
            "bytes": expected_size,
            "git_blob_sha": expected_sha,
            "sha256": hashlib.sha256(restored).hexdigest(),
        })
    return results


def main() -> int:
    parser = argparse.ArgumentParser()
    parser.add_argument("--donor-root", type=Path, required=True)
    parser.add_argument("--project-root", type=Path, default=Path("."))
    args = parser.parse_args()
    restored = restore_assets(args.donor_root.resolve(), args.project_root.resolve())
    print(json.dumps({"acceptance": "PASS", "restored_asset_count": len(restored), "assets": restored}, indent=2))
    return 0


if __name__ == "__main__":
    raise SystemExit(main())
