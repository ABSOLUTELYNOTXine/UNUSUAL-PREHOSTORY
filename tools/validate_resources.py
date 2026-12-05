#!/usr/bin/env python3
"""Audit Minecraft resource JSON and common model/sound references.

Usage:
  python tools/validate_resources.py <resource-root> [<resource-root> ...]
  python tools/validate_resources.py --strict <resource-root> [...]

The checker is deliberately conservative: unresolved texture/model/sound references
are reported, not treated as fatal unless --strict is supplied. Some mods use
runtime-generated resources, optional variants, or third-party texture namespaces.
"""

from __future__ import annotations

import argparse
import json
import re
import sys
from collections import Counter
from pathlib import Path
from typing import Any


def parse_json(path: Path) -> tuple[Any | None, str | None]:
    try:
        with path.open("r", encoding="utf-8-sig") as stream:
            return json.load(stream), None
    except Exception as exc:  # JSONDecodeError, UnicodeDecodeError, OSError
        return None, f"{type(exc).__name__}: {exc}"


def split_resource(value: str, default_namespace: str) -> tuple[str, str]:
    if ":" in value:
        namespace, path = value.split(":", 1)
    else:
        namespace, path = default_namespace, value
    return namespace, path


def find_asset(root: Path, namespace: str, folder: str, path: str, suffix: str) -> Path | None:
    candidate = root / "assets" / namespace / folder / f"{path}{suffix}"
    return candidate if candidate.is_file() else None


def audit_root(root: Path, strict: bool) -> tuple[list[str], Counter[str]]:
    findings: list[str] = []
    counts: Counter[str] = Counter()
    if not root.exists():
        return [f"ERROR resource root does not exist: {root}"], counts

    json_files = sorted(root.rglob("*.json"))
    counts["json_files"] = len(json_files)
    parsed: dict[Path, Any] = {}

    for path in json_files:
        data, error = parse_json(path)
        if error:
            counts["invalid_json"] += 1
            findings.append(f"INVALID JSON: {path}: {error}")
        else:
            parsed[path] = data

    for path, data in parsed.items():
        relative = path.relative_to(root)
        parts = relative.parts
        if len(parts) < 4 or parts[0] != "assets":
            continue
        namespace = parts[1]

        if len(parts) >= 4 and parts[2] == "models" and isinstance(data, dict):
            textures = data.get("textures")
            if isinstance(textures, dict):
                for key, value in textures.items():
                    if not isinstance(value, str) or not value or value.startswith("#"):
                        continue
                    tex_ns, tex_path = split_resource(value, namespace)
                    if tex_ns == "minecraft":
                        continue
                    if find_asset(root, tex_ns, "textures", tex_path, ".png") is None:
                        counts["missing_textures"] += 1
                        findings.append(
                            f"MISSING TEXTURE: {relative} textures.{key} -> "
                            f"assets/{tex_ns}/textures/{tex_path}.png"
                        )

        if parts[0] == "data" and "mob_variant" in parts and isinstance(data, dict):
            texture_fields = ("texture", "baby_texture")
            if not isinstance(data.get("texture"), str):
                counts["invalid_variant_data"] += 1
                findings.append(f"INVALID VARIANT DATA: {relative} has no string texture field")
            for field in texture_fields:
                value = data.get(field)
                if not isinstance(value, str):
                    continue
                texture_namespace, texture_path = split_resource(value, namespace)
                if texture_namespace == "minecraft":
                    continue
                if find_asset(root, texture_namespace, "textures", texture_path, ".png") is None:
                    counts["missing_variant_textures"] += 1
                    findings.append(
                        f"MISSING VARIANT TEXTURE: {relative} {field} -> "
                        f"assets/{texture_namespace}/textures/{texture_path}.png"
                    )

        if len(parts) == 4 and parts[2] == "blockstates" and isinstance(data, dict):
            model_refs: set[str] = set()

            def visit(value: Any) -> None:
                if isinstance(value, dict):
                    model = value.get("model")
                    if isinstance(model, str):
                        model_refs.add(model)
                    for child in value.values():
                        visit(child)
                elif isinstance(value, list):
                    for child in value:
                        visit(child)

            visit(data)
            for reference in sorted(model_refs):
                model_ns, model_path = split_resource(reference, namespace)
                if model_ns == "minecraft":
                    continue
                if find_asset(root, model_ns, "models", model_path, ".json") is None:
                    counts["missing_models"] += 1
                    findings.append(
                        f"MISSING MODEL: {relative} -> "
                        f"assets/{model_ns}/models/{model_path}.json"
                    )

        if len(parts) == 3 and parts[2] == "sounds.json" and isinstance(data, dict):
            def check_sound_entries(sound_data: Any, event_name: str) -> None:
                entries = sound_data if isinstance(sound_data, list) else [sound_data]
                for entry in entries:
                    if isinstance(entry, str):
                        name, kind = entry, "file"
                    elif isinstance(entry, dict):
                        name = entry.get("name")
                        kind = entry.get("type", "file")
                    else:
                        continue
                    if not isinstance(name, str) or kind == "event":
                        continue
                    sound_ns, sound_path = split_resource(name, namespace)
                    if sound_ns == "minecraft":
                        continue
                    candidates = [
                        find_asset(root, sound_ns, "sounds", sound_path, ext)
                        for ext in (".ogg", ".wav", ".flac")
                    ]
                    if not any(candidates):
                        counts["missing_sounds"] += 1
                        findings.append(
                            f"MISSING SOUND: {relative} event={event_name} -> "
                            f"assets/{sound_ns}/sounds/{sound_path}.[ogg|wav|flac]"
                        )

            for event_name, event_data in data.items():
                if isinstance(event_data, dict):
                    check_sound_entries(event_data.get("sounds", []), event_name)
                else:
                    check_sound_entries(event_data, event_name)

    renderer_findings, renderer_counts = audit_java_renderer_textures(root)
    findings.extend(renderer_findings)
    counts.update(renderer_counts)

    counts["findings"] = len(findings)
    if strict and findings:
        counts["strict_failure"] = 1
    return findings, counts



def audit_java_renderer_textures(root: Path) -> tuple[list[str], Counter[str]]:
    findings: list[str] = []
    counts: Counter[str] = Counter()
    java_root = root.parent / "java"
    renderer_files = [
        path for path in java_root.rglob("*Renderer.java")
        if "/client/renderer/entity/mob/" in path.as_posix()
    ] if java_root.is_dir() else []
    counts["renderer_files"] = len(renderer_files)

    for source in renderer_files:
        try:
            source_text = source.read_text(encoding="utf-8")
        except OSError as exc:
            findings.append(f"RENDERER READ ERROR: {source}: {exc}")
            counts["renderer_read_errors"] += 1
            continue

        # Resolve modPrefix() through the imported *Resources helper instead of
        # assuming every renderer belongs to unusual_prehistory. AP renderers use
        # AP2Resources, whose namespace comes from AP2Entities.MOD_ID.
        namespace = "unusual_prehistory"
        helper_import = re.search(
            r"^\\s*import\\s+([\\w.]+Resources)\\s*;",
            source_text,
            re.MULTILINE,
        )
        if helper_import:
            helper_path = java_root / (helper_import.group(1).replace(".", "/") + ".java")
            if helper_path.is_file():
                try:
                    helper_text = helper_path.read_text(encoding="utf-8")
                except OSError:
                    helper_text = ""
                namespace_owner = re.search(
                    r"new\\s+ResourceLocation\\s*\\(\\s*(\\w+)\\.MOD_ID\\b",
                    helper_text,
                )
                if namespace_owner:
                    owner_name = namespace_owner.group(1)
                    for owner_path in java_root.rglob(f"{owner_name}.java"):
                        try:
                            owner_text = owner_path.read_text(encoding="utf-8")
                        except OSError:
                            continue
                        namespace_match = re.search(
                            r'\\bMOD_ID\\s*=\\s*"([^"]+)"',
                            owner_text,
                        )
                        if namespace_match:
                            namespace = namespace_match.group(1)
                            break

        asset_root = root / "assets" / namespace
        for match in re.finditer(r'\bmodPrefix\s*\(\s*"([^"]+)"', source_text):
            resource = match.group(1).replace(chr(92), "/")
            if not resource.startswith("textures/"):
                continue

            candidate = asset_root / resource
            exists = False
            if resource.lower().endswith(".png"):
                exists = candidate.is_file()
            elif resource.endswith("/"):
                exists = candidate.is_dir() and any(candidate.rglob("*.png"))
            else:
                parent = candidate.parent
                prefix = candidate.name
                exists = parent.is_dir() and any(
                    item.is_file()
                    and item.suffix.lower() == ".png"
                    and item.name.startswith(prefix)
                    for item in parent.iterdir()
                )

            if not exists:
                counts["missing_renderer_textures"] += 1
                findings.append(
                    f'MISSING RENDERER TEXTURE: {source.relative_to(java_root)} '
                    f'modPrefix("{resource}") -> {candidate.relative_to(root)}'
                )

    counts["renderer_texture_findings"] = len(findings)
    return findings, counts

def main() -> int:
    parser = argparse.ArgumentParser()
    parser.add_argument("--strict", action="store_true")
    parser.add_argument("roots", nargs="+", type=Path)
    args = parser.parse_args()

    total: Counter[str] = Counter()
    all_findings: list[str] = []
    for root in args.roots:
        findings, counts = audit_root(root, args.strict)
        total.update(counts)
        all_findings.extend(f"[{root}] {line}" for line in findings)
        print(f"RESOURCE AUDIT: {root}")
        for key in ("json_files", "invalid_json", "invalid_variant_data", "missing_textures", "missing_models", "missing_sounds", "missing_variant_textures", "renderer_files", "missing_renderer_textures", "findings"):
            print(f"  {key}: {counts.get(key, 0)}")

    print("\nDETAILED FINDINGS")
    if all_findings:
        for finding in all_findings:
            print(finding)
    else:
        print("No JSON/reference findings.")

    return 1 if args.strict and total.get("strict_failure", 0) else 0


if __name__ == "__main__":
    raise SystemExit(main())
