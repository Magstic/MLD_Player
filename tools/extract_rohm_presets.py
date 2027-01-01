#!/usr/bin/env python3
"""Generate the five ROHM preset banks and 32 kHz coefficient tables from a local sound module."""

from argparse import ArgumentParser
from pathlib import Path
from struct import Struct, pack, unpack_from
from zlib import compress

ROOT = Path(__file__).resolve().parents[1]
OUTPUT = ROOT / "resources/audio"

# In the supported module, .text and .rdata file offsets equal their RVAs.
BASE = 0x10000000
WAVE = Struct("<HHHHI")
TONE = Struct("<BBHH")
REGION_SIZE = 32


def addresses(data, selector):
    branch = unpack_from("<I", data, 0x5424 + 4 * selector)[0] - BASE
    block = data[branch:branch + 34]
    if (block[:6] != bytes.fromhex("8b442404 c700") or
            block[10:13] != b"\xc7\x40\x04" or block[17:20] != b"\xc7\x40\x08" or
            block[24:27] != b"\xc7\x40\x0c" or block[31:] != b"\x33\xc0\xc3"):
        raise ValueError("Unexpected preset selector layout")
    waves, regions, tones, pcm = (unpack_from("<I", block, i)[0] - BASE for i in (6, 13, 20, 27))
    if not (0 < pcm < waves and regions == waves + 256 * WAVE.size
            and tones == regions + 640 * REGION_SIZE and tones + 256 * TONE.size <= len(data)):
        raise ValueError("Invalid factory table boundaries")
    return waves, regions, tones, pcm


def extract(data, selector):
    waves, regions, tones, pcm = addresses(data, selector)
    info = []
    for offset, start, end, reserved, rate in WAVE.iter_unpack(data[waves:regions]):
        if (offset, start, end, reserved, rate) == (0, 0, 0, 0, 0):
            break
        # Wave offsets count 4-byte words. Interpolation reads index + 1.
        pos = pcm + 4 * offset
        if reserved or not rate or not (start < end and pos + end < waves):
            raise ValueError(f"Invalid wave {selector}/{len(info)}")
        wave = data[pos:pos + end + 1]
        # A short, silent loop is shortened at voice startup.
        length = end - start
        effective = start + 1 if length <= 1 or (length <= 6 and not any(wave[start:end])) else end
        info.append((wave, start, effective, rate))
    if any(data[waves + len(info) * WAVE.size:regions]):
        raise ValueError("Unexpected gap in wave table")

    rows = [data[i:i + REGION_SIZE] for i in range(regions, tones, REGION_SIZE)]
    programs = list(TONE.iter_unpack(data[tones:tones + 256 * TONE.size]))
    # The low 12 bits select the first region in each layer. Preserve
    # empty rows at their original indices, including 576..583 in set 0.
    for _, _, first, second in programs:
        for index in (first, second):
            index &= 0xfff
            if index == 0xfff:
                break
            if index >= len(rows):
                raise ValueError("Invalid layer index")
            if not any(rows[index]):
                continue
            for row in rows[index:]:
                if not any(row) or row[1] >= len(info):
                    raise ValueError("Invalid region or wave reference")
                if row[0] & 0x80:
                    break
            else:
                raise ValueError("Unterminated region list")
    print(f"Set {selector}: {len(info)} waves, {sum(map(any, rows))} nonempty regions")
    layers = [(low, first & 0xfff, second & 0xfff) for low, _, first, second in programs]
    return info, rows, layers


def write_coefficients(data):
    # High notes and bends can index past the first 1536 pitch coefficients.
    # Keep all 8192 addressable words in a single table.
    tables = [
        ("GAIN", 0x14fb8, 128), ("PAN", 0x150b8, 129), ("PITCH", 0xf538, 8192),
        ("MODULATION_DEPTH", 0x10438, 128), ("DELAY", 0x10138, 128),
        ("RATE", 0x10238, 128), ("ENVELOPE", 0x151c0, 256),
        ("LFO_STEP", 0x10838, 128), ("LFO_POSITIVE", 0x10638, 128),
        ("LFO_NEGATIVE", 0x10738, 128), ("CUTOFF", 0x10a38, 16 * 97),
        ("DAMPING", 0x11658, 16 * 97),
        ("DRUM_PAN", 0xf0f8, 47), ("DRUM_CUT", 0xf128, 256), ("DRUM_RETRIGGER", 0xf228, 128),
    ]
    payload = bytearray(b"RHT2")
    for name, address, length in tables:
        fmt = "b" if name.startswith("DRUM_") else "I" if name == "LFO_STEP" else "H"
        values = unpack_from(f"<{length}{fmt}", data, address)
        payload.extend(pack(f">{length}{fmt}", *values))
    (OUTPUT / "rohm-tables.bin").write_bytes(compress(payload, 9))


def mean_square(wave):
    return sum(min(v, 256 - v) ** 2 for v in wave) / len(wave)


def write_presets(sets):
    # Group PCM8 waves of similar amplitude to improve compression.
    samples = dict.fromkeys(wave for info, _, _ in sets for wave, *_ in info)
    waves = sorted(samples, key=mean_square)
    wave_ids = {wave: i for i, wave in enumerate(waves)}
    payload = bytearray(b"RHP2")
    payload.extend(pack(">H", len(waves)))
    for wave in waves:
        payload.extend(pack(">H", len(wave)))
        payload.extend(wave)

    descriptors = {}
    regions = {}
    tone_tables = {}
    banks = bytearray()
    for info, rows, layers in sets:
        local = []
        for wave, start, end, rate in info:
            descriptor = (wave_ids[wave], start, end, rate)
            local.append(descriptors.setdefault(descriptor, len(descriptors)))
        banks.extend(pack(f">H{len(local)}H", len(local), *local))
        for row in rows:
            # Replace the set-specific wave number with the shared descriptor.
            # Region zero denotes an empty row and has no record in the file.
            region = 0
            if row[0]:
                key = pack(">H", local[row[1]]) + row[:1] + row[2:]
                region = regions.setdefault(key, len(regions) + 1)
            banks.extend(pack(">H", region))
        table = b"".join(pack(">BHH", *layer) for layer in layers)
        banks.append(tone_tables.setdefault(table, len(tone_tables)))

    payload.extend(pack(">H", len(descriptors)))
    for descriptor in descriptors:
        payload.extend(pack(">HHHI", *descriptor))
    payload.extend(pack(">H", len(regions)))
    payload.extend(b"".join(regions))
    payload.append(len(tone_tables))
    payload.extend(b"".join(tone_tables))
    payload.extend(banks)
    (OUTPUT / "rohm.bin").write_bytes(compress(payload, 9))
    print(f"{len(waves)} waves, {len(regions)} distinct regions, {len(tone_tables)} tone tables")


def main():
    parser = ArgumentParser(description=__doc__)
    parser.add_argument("module", type=Path, help="sound module containing five preset banks")
    data = parser.parse_args().module.read_bytes()
    sets = [extract(data, i) for i in range(5)]
    OUTPUT.mkdir(parents=True, exist_ok=True)
    write_coefficients(data)
    write_presets(sets)


if __name__ == "__main__":
    main()
