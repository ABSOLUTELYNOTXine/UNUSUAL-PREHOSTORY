from __future__ import annotations

import argparse
import hashlib
import json
import shutil
from pathlib import Path

ASSETS = {
  "textures/entity/mob/pachyrhinosaurus/pachyrhinosaurus.png": [
    "b6273078fb4f6dd20376df1290044625c139b38a",
    26405
  ],
  "textures/item/nose_bump_fossil.png": [
    "63843ee00f222992d581245e687b70aaeb766334",
    469
  ],
  "textures/item/pachyrhinosaurus_egg.png": [
    "7925fea70502a33195d7fb6d516bb76e0646c6f3",
    444
  ],
  "sounds/entity/mob/pachyrhinosaurus/attack1.ogg": [
    "d6500dae85e36f0720863e2b67d27a519360105a",
    10301
  ],
  "sounds/entity/mob/pachyrhinosaurus/attack2.ogg": [
    "d559951eb9099398a92a1b560978151982d7dde1",
    9417
  ],
  "sounds/entity/mob/pachyrhinosaurus/death1.ogg": [
    "a218d47acf1e22ab955586c63bb8869bc53845cb",
    15377
  ],
  "sounds/entity/mob/pachyrhinosaurus/hurt1.ogg": [
    "1cceed20ce256f8c915c1fad4da687aeafbc6d57",
    9107
  ],
  "sounds/entity/mob/pachyrhinosaurus/hurt2.ogg": [
    "f2f53eca297bdce2fbf1db74f93cf4dfe159e1fc",
    9219
  ],
  "sounds/entity/mob/pachyrhinosaurus/idle1.ogg": [
    "dae77e67b71280a8205ec2d2b9adf6a3626a4044",
    18266
  ],
  "sounds/entity/mob/pachyrhinosaurus/idle2.ogg": [
    "8dbdb7d5cd81da854be43f884de65e0472a1da2f",
    19357
  ],
  "sounds/entity/mob/pachyrhinosaurus/idle3.ogg": [
    "9ec97e1f916919ff6aa0b72985f12b55ed5b8af2",
    13767
  ],
  "sounds/entity/mob/pachyrhinosaurus/idle4.ogg": [
    "a00f2ddd57f8be5a8d560fbcdb3a82845a647495",
    12839
  ],
  "sounds/entity/mob/woolly_mammoth/step1.ogg": [
    "7c3b724d981cbff03f176117cbed9161db609127",
    6746
  ],
  "sounds/entity/mob/woolly_mammoth/step2.ogg": [
    "960d2af7cf775fae99c217798cec0a19d473bfff",
    6411
  ]
}


def git_blob_sha(data: bytes) -> str:
    header = f"blob {len(data)}".encode("ascii") + bytes((0,))
    return hashlib.sha1(header + data).hexdigest()


def restore_assets(donor_root: Path, project_root: Path) -> list[dict]:
    donor_assets = donor_root / "src/main/resources/assets/unusual_prehistory"
    target_assets = project_root / "src/main/resources/assets/unusual_prehistory"
    results = []
    for relative_path, lock in sorted(ASSETS.items()):
        if len(lock) != 2:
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
        actual_sha = git_blob_sha(content)
        if len(content) != expected_size or actual_sha != expected_sha:
            raise ValueError(f"Donor asset differs from pinned lock: {relative_path} (size={len(content)}, blob={actual_sha})")
        target.parent.mkdir(parents=True, exist_ok=True)
        if not target.is_file() or target.read_bytes() != content:
            shutil.copyfile(source, target)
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
