#!/usr/bin/env python3
"""Audit vanilla ModelPart.Cube UV rectangles and their referenced PNG atlases."""

from __future__ import annotations

import argparse
import csv
import json
import re
from collections import Counter
from pathlib import Path

from PIL import Image


MODEL_RENDERER_OVERRIDES = {
    "paleozoic/ArthropleuraHeadModel.java": "paleozoic/ArthropleuraRenderer.java",
    "paleozoic/ArthropleuraBodyModel.java": "paleozoic/ArthropleuraPartRenderer.java",
    "paleozoic/ArthropleuraTailModel.java": "paleozoic/ArthropleuraPartRenderer.java",
}


def matching_paren(text: str, opening: int) -> int:
    depth = 0
    quoted = False
    escaped = False
    for index in range(opening, len(text)):
        char = text[index]
        if quoted:
            if escaped:
                escaped = False
            elif char == "\\":
                escaped = True
            elif char == '"':
                quoted = False
            continue
        if char == '"':
            quoted = True
        elif char == "(":
            depth += 1
        elif char == ")":
            depth -= 1
            if depth == 0:
                return index
    return -1


def split_args(source: str) -> list[str]:
    result: list[str] = []
    start = 0
    depth = 0
    quoted = False
    escaped = False
    for index, char in enumerate(source):
        if quoted:
            if escaped:
                escaped = False
            elif char == "\\":
                escaped = True
            elif char == '"':
                quoted = False
            continue
        if char == '"':
            quoted = True
        elif char in "([{":
            depth += 1
        elif char in ")]}":
            depth -= 1
        elif char == "," and depth == 0:
            result.append(source[start:index].strip())
            start = index + 1
    result.append(source[start:].strip())
    return result


def parse_number(value: str) -> float | None:
    value = value.strip().replace("_", "")
    value = re.sub(r"[fFdDlL]$", "", value)
    try:
        return float(value)
    except ValueError:
        return None


def texture_size(source: str) -> tuple[int, int] | None:
    for match in reversed(list(re.finditer(r"\bLayerDefinition\s*\.\s*create\s*\(", source))):
        opening = source.find("(", match.start())
        closing = matching_paren(source, opening)
        if closing < 0:
            continue
        args = split_args(source[opening + 1:closing])
        if len(args) < 3:
            continue
        width = parse_number(args[-2])
        height = parse_number(args[-1])
        if width and height:
            return int(width), int(height)
    return None


def extract_boxes(source: str) -> list[dict]:
    layer = re.search(
        r"public\s+static\s+LayerDefinition\s+createBodyLayer\s*\(\s*\)",
        source,
    )
    if not layer:
        return []
    stop = source.find("@Override", layer.end())
    body = source[layer.start():stop if stop >= 0 else len(source)]
    tokens = re.compile(
        r"\.texOffs\s*\(\s*(-?\d+)\s*,\s*(-?\d+)\s*\)"
        r"|\.mirror\s*(?:\(\s*(true|false)?\s*\))?"
        r"|\.addBox\s*\("
    )

    u: int | None = None
    v: int | None = None
    mirror = False
    boxes: list[dict] = []

    for match in tokens.finditer(body):
        token = match.group(0)
        if token.startswith(".texOffs"):
            u, v = int(match.group(1)), int(match.group(2))
        elif token.startswith(".mirror"):
            value = match.group(3)
            mirror = True if value is None else value == "true"
        elif token.startswith(".addBox"):
            if u is None or v is None:
                continue
            opening = body.find("(", match.start())
            closing = matching_paren(body, opening)
            if closing < 0:
                continue
            args = split_args(body[opening + 1:closing])
            values = [parse_number(arg) for arg in args[:6]]
            if len(values) != 6 or any(value is None for value in values):
                continue
            x, y, z, width, height, depth = values
            boxes.append({
                "u": u, "v": v,
                "x": x, "y": y, "z": z,
                "w": width, "h": height, "d": depth,
                "mirror": mirror,
            })
    return boxes


def face_uv_rectangles(box: dict) -> dict[str, tuple[float, float, float, float, float]]:
    """Return (u, v, width, height, geometry area) for each Direction.

    These formulas match the 1.20.1 ModelPart.Cube constructor:
    DOWN=u+d; UP=u+d+w; NORTH=u+d; SOUTH=u+2d+w;
    WEST=u; EAST=u+d+w.
    """
    u, v = box["u"], box["v"]
    w, h, d = box["w"], box["h"], box["d"]
    return {
        "DOWN": (u + d, v, w, d, abs(w * d)),
        "UP": (u + d + w, v, w, d, abs(w * d)),
        "NORTH": (u + d, v + d, w, h, abs(w * h)),
        "SOUTH": (u + 2 * d + w, v + d, w, h, abs(w * h)),
        "WEST": (u, v + d, d, h, abs(d * h)),
        "EAST": (u + d + w, v + d, d, h, abs(d * h)),
    }


def renderer_texture_refs(renderer: Path) -> list[str]:
    if not renderer.is_file():
        return []
    source = renderer.read_text(encoding="utf-8", errors="replace")
    references = re.findall(r'\bmodPrefix\s*\(\s*"([^"]+)"', source)
    references += re.findall(
        r'new\s+ResourceLocation\s*\(\s*"unusual_prehistory"\s*,\s*"([^"]+)"',
        source,
    )
    return list(dict.fromkeys(value for value in references if value.startswith("textures/")))


def resolve_textures(asset_root: Path, reference: str) -> list[Path]:
    normalized = reference.replace("\\", "/")
    if normalized.lower().endswith(".png"):
        candidate = asset_root / normalized
        return [candidate] if candidate.is_file() else []
    base = normalized.rstrip("/")
    if normalized.endswith("/"):
        directory = asset_root / base
        return sorted(directory.rglob("*.png")) if directory.is_dir() else []
    parent = (asset_root / base).parent
    prefix = (asset_root / base).name
    return sorted(
        item for item in parent.glob(prefix + "*.png")
        if item.is_file()
    ) if parent.is_dir() else []


def audit(models_root: Path, renderers_root: Path, assets_root: Path):
    rows: list[dict] = []
    findings: list[str] = []
    counts: Counter = Counter()
    models = sorted(models_root.rglob("*Model.java"))
    counts["models"] = len(models)

    for model in models:
        source = model.read_text(encoding="utf-8", errors="replace")
        layer = texture_size(source)
        boxes = extract_boxes(source)
        if layer is None or not boxes:
            counts["unparsed_models"] += 1
            findings.append(f"UNPARSED MODEL: {model.relative_to(models_root)}")
            continue
        counts["parsed_models"] += 1

        relative = model.relative_to(models_root)
        renderer_relative = MODEL_RENDERER_OVERRIDES.get(relative.as_posix())
        if renderer_relative is None:
            renderer_relative = (relative.parent / (model.stem.removesuffix("Model") + "Renderer.java")).as_posix()
        renderer = renderers_root / renderer_relative
        references = renderer_texture_refs(renderer)
        if not references:
            counts["unresolved_renderers"] += 1
            continue

        mapped_textures: list[tuple[str, Path]] = []
        for reference in references:
            textures = resolve_textures(assets_root, reference)
            if not textures:
                counts["missing_texture_refs"] += 1
                findings.append(f"MISSING TEXTURE: {model.name} -> {reference}")
            mapped_textures.extend((reference, texture) for texture in textures)

        for reference, texture in mapped_textures:
            try:
                image = Image.open(texture).convert("RGBA")
            except Exception as exc:
                counts["unreadable_textures"] += 1
                findings.append(f"UNREADABLE TEXTURE: {texture}: {exc}")
                continue

            if image.size != layer:
                counts["size_mismatches"] += 1
                findings.append(
                    f"TEXTURE SIZE MISMATCH: {model.name}: "
                    f"layer={layer}, PNG={image.size}, file={texture}"
                )
            alpha = image.getchannel("A")

            for box_index, box in enumerate(boxes, 1):
                for face, (x, y, width, height, area) in face_uv_rectangles(box).items():
                    if area <= 1e-8 or width <= 0 or height <= 0:
                        counts["degenerate_faces"] += 1
                        continue
                    counts["visible_faces"] += 1
                    oob = (
                        x < 0 or y < 0
                        or x + width > image.width
                        or y + height > image.height
                    )
                    coverage: float | None = None
                    if oob:
                        counts["out_of_bounds_faces"] += 1
                        findings.append(
                            f"UV OUT OF BOUNDS: {relative} box={box_index} "
                            f"face={face} rect=({x},{y},{width},{height}) "
                            f"atlas={image.width}x{image.height}"
                        )
                    else:
                        crop = alpha.crop((
                            int(x), int(y), int(x + width), int(y + height)
                        ))
                        pixels = list(crop.getdata())
                        coverage = sum(value > 0 for value in pixels) / len(pixels)
                        if coverage == 0:
                            counts["fully_transparent_faces"] += 1
                        elif coverage < 1:
                            counts["partially_transparent_faces"] += 1
                    rows.append({
                        "model": relative.as_posix(),
                        "renderer": renderer.relative_to(renderers_root).as_posix(),
                        "texture_ref": reference,
                        "texture": texture.relative_to(assets_root).as_posix(),
                        "atlas_size": f"{image.width}x{image.height}",
                        "layer_size": f"{layer[0]}x{layer[1]}",
                        "box": box_index,
                        "mirror": box["mirror"],
                        "face": face,
                        "tex_u": box["u"], "tex_v": box["v"],
                        "size_x": box["w"], "size_y": box["h"], "size_z": box["d"],
                        "uv_x": x, "uv_y": y,
                        "uv_width": width, "uv_height": height,
                        "geometry_area": area,
                        "out_of_bounds": oob,
                        "alpha_coverage": coverage,
                    })
    return rows, findings, counts


def main() -> int:
    parser = argparse.ArgumentParser()
    parser.add_argument("--models", type=Path, required=True)
    parser.add_argument("--renderers", type=Path, required=True)
    parser.add_argument("--assets", type=Path, required=True)
    parser.add_argument("--csv", type=Path, required=True)
    parser.add_argument("--json", type=Path)
    parser.add_argument("--strict", action="store_true")
    args = parser.parse_args()

    rows, findings, counts = audit(args.models, args.renderers, args.assets)
    args.csv.parent.mkdir(parents=True, exist_ok=True)
    with args.csv.open("w", newline="", encoding="utf-8") as stream:
        columns = list(rows[0]) if rows else ["model"]
        writer = csv.DictWriter(stream, fieldnames=columns)
        writer.writeheader()
        writer.writerows(rows)

    report = {
        "formula": {
            "DOWN": "(u+d, v, w, d)",
            "UP": "(u+d+w, v, w, d)",
            "NORTH": "(u+d, v+d, w, h)",
            "SOUTH": "(u+2*d+w, v+d, w, h)",
            "WEST": "(u, v+d, d, h)",
            "EAST": "(u+d+w, v+d, d, h)",
        },
        "counts": dict(counts),
        "findings": findings,
        "rows": rows,
    }
    if args.json:
        args.json.parent.mkdir(parents=True, exist_ok=True)
        args.json.write_text(json.dumps(report, indent=2), encoding="utf-8")

    print("UV MAPPING AUDIT")
    for key in sorted(counts):
        print(f"  {key}: {counts[key]}")
    for finding in findings:
        print(f"  {finding}")
    print(f"CSV: {args.csv}")
    if args.json:
        print(f"JSON: {args.json}")

    fatal = (
        counts["out_of_bounds_faces"]
        or counts["missing_texture_refs"]
        or counts["size_mismatches"]
    )
    return 1 if args.strict and fatal else 0


if __name__ == "__main__":
    raise SystemExit(main())
