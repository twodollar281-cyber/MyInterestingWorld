#!/usr/bin/env python3
"""Validate My Interesting World resource JSON, dimension schemas and sound references."""
import json
import pathlib
import struct
import zlib
import sys

ROOT = pathlib.Path("src/main/resources")
errors = []

def fail(message):
    errors.append(message)

for path in ROOT.rglob("*.json"):
    try:
        json.loads(path.read_text(encoding="utf-8"))
    except Exception as exc:
        fail(f"Invalid JSON: {path}: {exc}")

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

placed = ROOT / "data/myinterestingworld/worldgen/placed_feature/astral_crystal_ore.json"
if placed.exists():
    data = json.loads(placed.read_text(encoding="utf-8"))
    for i, entry in enumerate(data.get("placement", [])):
        if entry.get("type") == "minecraft:height_range":
            height = entry.get("height", {})
            if height.get("type") != "minecraft:uniform":
                fail(f"{placed}: placement[{i}] must use a uniform height range")
            if not isinstance(height.get("min_inclusive"), int) or not isinstance(height.get("max_inclusive"), int):
                fail(f"{placed}: height bounds must be integer values")
            elif height["min_inclusive"] > height["max_inclusive"]:
                fail(f"{placed}: minimum height exceeds maximum height")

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
