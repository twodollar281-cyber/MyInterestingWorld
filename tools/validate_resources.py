#!/usr/bin/env python3
"""Validate My Interesting World resource JSON, worldgen schemas and sound references."""
import json
import pathlib
import struct
import zlib
import sys
import re

ROOT = pathlib.Path("src/main/resources")
errors = []

def fail(message):
    errors.append(message)

json_files = sorted(ROOT.rglob("*.json"))
for path in json_files:
    try:
        json.loads(path.read_text(encoding="utf-8"))
    except Exception as exc:
        fail(f"Invalid JSON: {path}: {exc}")

# In 1.20.1, UniformHeight uses VerticalAnchor objects, e.g. {"absolute": -32}.
placed_root = ROOT / "data/myinterestingworld/worldgen/placed_feature"
for path in sorted(placed_root.glob("*.json")):
    try:
        data = json.loads(path.read_text(encoding="utf-8"))
    except Exception:
        continue
    feature = data.get("feature")
    if not isinstance(feature, str) or ":" not in feature:
        fail(f"{path}: missing or invalid configured-feature reference")
    for i, entry in enumerate(data.get("placement", [])):
        if not isinstance(entry, dict):
            fail(f"{path}: placement[{i}] must be an object")
            continue
        if entry.get("type") != "minecraft:height_range":
            continue
        height = entry.get("height")
        if not isinstance(height, dict) or height.get("type") not in {
            "minecraft:uniform", "minecraft:trapezoid", "minecraft:biased_to_bottom",
            "minecraft:very_biased_to_bottom"
        }:
            fail(f"{path}: placement[{i}] has an invalid height provider")
            continue
        for bound in ("min_inclusive", "max_inclusive"):
            anchor = height.get(bound)
            if not isinstance(anchor, dict) or len(anchor) != 1:
                fail(f"{path}: placement[{i}].height.{bound} must be a VerticalAnchor object")
                continue
            anchor_type, value = next(iter(anchor.items()))
            if anchor_type not in {"absolute", "above_bottom", "below_top"} or not isinstance(value, int):
                fail(f"{path}: placement[{i}].height.{bound} has an invalid VerticalAnchor")

required_dimension_keys = {
    "ultrawarm", "natural", "coordinate_scale", "piglin_safe",
    "bed_works", "respawn_anchor_works", "has_skylight", "has_ceiling",
    "has_raids", "ambient_light", "logical_height", "min_y", "height",
    "infiniburn", "effects", "monster_spawn_light_level",
    "monster_spawn_block_light_limit",
}
for name in ("astral_sanctum", "umbral_realm"):
    path = ROOT / "data/myinterestingworld/dimension_type" / f"{name}.json"
    if path.exists():
        data = json.loads(path.read_text(encoding="utf-8"))
        missing = sorted(required_dimension_keys - data.keys())
        if missing:
            fail(f"{path}: missing required dimension keys: {', '.join(missing)}")
        if data.get("height", 0) <= 0 or data.get("height", 0) % 16:
            fail(f"{path}: height must be a positive multiple of 16")
        if data.get("min_y", 0) % 16:
            fail(f"{path}: min_y must be a multiple of 16")

sounds_path = ROOT / "assets/myinterestingworld/sounds.json"
if sounds_path.exists():
    sounds = json.loads(sounds_path.read_text(encoding="utf-8"))
    for event, definition in sounds.items():
        for sound in definition.get("sounds", []):
            if isinstance(sound, str):
                name, is_event = sound, False
            else:
                name = sound.get("name", "")
                is_event = sound.get("type") == "event"
            if not name:
                fail(f"{sounds_path}: empty sound entry in {event}")
            elif not is_event:
                file_path = ROOT / "assets/myinterestingworld/sounds" / (name.removeprefix("myinterestingworld:") + ".ogg")
                if not file_path.is_file():
                    fail(f"{sounds_path}: {event} references missing audio file {file_path}")

    # Every sound event registered in Java must have a matching sounds.json entry.
    registry_source = pathlib.Path("src/main/java/com/myinterestingworld/registry/ModSounds.java")
    if registry_source.is_file():
        source = registry_source.read_text(encoding="utf-8")
        registered = set(re.findall(r'register\("([^"]+)"\)', source))
        missing_events = sorted(registered - sounds.keys())
        for event in missing_events:
            fail(f"{registry_source}: registered sound event '{event}' is missing from {sounds_path}")

png = ROOT / "assets/myinterestingworld/textures/item/shadow_moss.png"
if png.exists():
    raw = png.read_bytes()
    if not raw.startswith(b"\x89PNG\r\n\x1a\n"):
        fail(f"{png}: invalid PNG signature")
    else:
        offset = 8
        seen_iend = False
        while offset + 12 <= len(raw):
            length = struct.unpack(">I", raw[offset:offset+4])[0]
            kind = raw[offset+4:offset+8]
            end = offset + 12 + length
            if end > len(raw):
                fail(f"{png}: truncated PNG chunk")
                break
            payload = raw[offset+8:offset+8+length]
            expected = struct.unpack(">I", raw[offset+8+length:end])[0]
            actual = zlib.crc32(kind + payload) & 0xffffffff
            if actual != expected:
                fail(f"{png}: CRC mismatch in {kind.decode('ascii', 'replace')} chunk")
                break
            if kind == b"IEND":
                seen_iend = True
                if end != len(raw):
                    fail(f"{png}: unexpected data after IEND")
                break
            offset = end
        if not seen_iend:
            fail(f"{png}: missing IEND chunk")

if errors:
    print("\n".join("ERROR: " + e for e in errors))
    sys.exit(1)
print("Resource validation passed.")
