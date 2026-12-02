# MLD Audio and Effects Spec

>The MLD (MFi) specification was obtained through static reverse engineering of the DoJa Soundlib(MFi Player) and completed by GPT 5.6 Sol & 6 Astra & 6.2 Sol.

>**NOTE: AI-generated content may contain inaccuracies. I will make every effort to carry out repeated verifications, in order to minimize the likelihood of such errors.**

## Scope

This document defines sampled-audio codecs, sampled-slot state, mixer controls, routes, and 3D auxiliary events.

MLD grammar and event ordering are defined in `mld_canonical_spec.md`. MIDI projection is defined in `mld_mapping_spec.md`.

## Active Sampled Resources

Top-level `ainf` selects the active contiguous `adat` resource set.

Selectors `0x80` through `0x83` select MFiAudio types `0x8000` through `0x8003`, respectively.

Accepted `0x8001` source profiles:

| coded bits | sample rate | channels |
|---:|---:|---:|
| `2` | `8000`, `16000`, `32000` Hz | `1`, `2` |
| `4` | `8000`, `16000`, `32000` Hz | `1`, `2` |

Selector-local `adpm` fields:

- byte `0`: source rate in kHz
- byte `1`: coded bit depth
- byte `2` low3: channel count
- byte `2` bit3: codec format flag

The coded payload follows the selector section.

Subchunks in the selector section use a four-byte ID, BE16 payload length, and payload. The first `adpm` supplies the format. A first `adpm` shorter than three bytes leaves the format unavailable. Other subchunks are skipped after their bounds are checked, including those following `adpm`.

Types `0x8000`, `0x8002`, and `0x8003` require four coded bits and flag `0` for mono or `1` for stereo. Type `0x8001` ignores the codec format flag. Selector flag `0x04` fixes a resource to route `0` in ordinary playback. Resources with the flag clear follow the live logical-channel route.

The `0x8000` and `0x8002` format setters preserve the supplied rate in Hz. The cache converter takes a positive rate without a discrete rate list. An `adat` rate is an unsigned byte in kHz. The compact `0x8002` rate is an unsigned BE16 value in Hz.

Live resource controls:

- `0x7F 00`: start
- `0x7F 01`: stop matching logical-channel/resource voices
- `0x7F 80`: sampled logical-channel level
- `0x7F 81`: sampled logical-channel pan
- `0x7F 90`: sampled route/config selection

The first eligible start loads the resource into the backend slot with the same index. A resource start plays the complete decoded cache. Repeated starts allocate independent voices and reuse the slot's decoded cache. Stopping a voice or reaching its end leaves the cache allocated.

The `adat` resource index and machine-dependent slot number address the same backend slots. A load without release appends bytes to an occupied slot of the same codec type and retains its decoded cache. A type mismatch leaves the slot unchanged. A release stops all voices on the slot and clears the coded and decoded buffers. The resource registration remains in effect after release. A later resource start uses the slot's current contents or produces no voice if the slot is empty.

A live stop matches the backend slot and logical channel. Appending data updates the slot's route setting for all voices that use the slot.

A successful load or append selects the active decoder for all slots. The first start of a slot requires the active decoder type to match the slot type. A mismatch leaves the slot undecoded and starts no voice. A slot with a decoded cache can start after another codec is selected. Rejected loads and slot release leave the active decoder selection in place.

## MFi 4 Direct `adat` Playback

With `vers` `04xx`, `ainf` bit `0x40` set and a nonzero low-6 declaration start the first `adat` in the resource stage. Direct playback uses selectors `0x80`, `0x81`, and `0x82`. The voice starts at tick `0` on slot `0` and logical channel `0` with start level `127`, and plays the complete decoded resource. Track events are inactive in this mode.

## Sampled Conversion

Sampled export renders the sampled playback timeline as PCM. It excludes melody synthesis. PCM-to-MLD conversion writes the rendered stream as one sample.

The `0200` targets use NEC or Fujitsu load and gate commands, inline `0x8000` ADPCM, or inline G.726. The `0300` targets use cached `0x8000` ADPCM, inline or counted G.726, or compact AWC2. The `0301` targets use cached `0x8000` ADPCM or counted G.726. Machine-command framing limits the byte count of one load.

Stereo machine targets encode two independent mono streams and use separate slots and channel pan values. The supported G.726 and AWC2 stereo machine profiles use 8 or 16 kHz. WAV conversion writes the input file stem as the MLD title.

The `0400` and `0500` targets use an `adat` resource and track start/stop events. The stop event bounds padding from compressed block framing.

## MFiAudio `0x8000`

Each channel starts with predictor `0` and step `127`. The decoder processes the high nibble before the low nibble in mono. Stereo uses the high nibble for channel 0 and the low nibble for channel 1, with separate state per channel. Every coded byte contributes one stereo frame, including the last byte of an odd-length payload.

Each code adds or subtracts `(step >> 3)` plus the selected terms `step`, `step >> 1`, and `step >> 2`. The predictor is clamped to signed PCM16. The next step is `(step * factor) >> 8`, clamped to `[127, 24576]`. The factors are `{230,230,230,230,307,409,512,614}`, indexed by the low three code bits.

Mono yields two source frames per byte. Stereo yields one source frame per byte. Both feed the common MFiAudio PCM16 cache converter.

## MFiAudio `0x8001` G.726

### Packing

4-bit codes are stored low nibble first:

```text
code0 = byte & 0x0F
code1 = (byte >> 4) & 0x0F
```

2-bit codes are stored low bits first:

```text
code0 = byte & 0x03
code1 = (byte >> 2) & 0x03
code2 = (byte >> 4) & 0x03
code3 = (byte >> 6) & 0x03
```

2-bit codec tables:

```text
inverse quantizer = [116, 365, 365, 116]
scale adaptation  = [-22, 439, 439, -22]
speed control     = [0, 7, 7, 0]
sign bit          = bit 1
```

The predictor/adaptation state machine is shared with the 4-bit family.

The quantizer scale mixes the fast scale `yu` with the integer part of the slow scale `yl`. The adaptation weight `al` is `min(ap >> 2, 64)`.

```text
slow = yl >> 6
y    = slow + truncTowardZero((yu - slow) * al / 64)
```

Linear PCM export uses:

```text
predictor state    = reconstructed
linear output      = clamp(reconstructed, -8192, 8191)
PCM16-domain value = linear output << 2
```

### Mono and Stereo

Mono contains one compressed stream.

Stereo contains two contiguous compressed half-streams:

```text
half  = compressedLength >> 1
left  = payload[0 .. half)
right = payload[half .. half + half)
```

Each channel starts with independent predictor state. An odd final compressed byte is outside both halves. The output frame count uses the complete payload length before the split.

### Source-Rate Conversion

The sampled working domain is `32000 Hz`, stereo.

- `8000 Hz` inserts three zeros after each reconstructed source sample and runs three cascaded IIR sections.
- `16000 Hz` inserts one zero after each reconstructed source sample and runs three cascaded IIR sections.
- `32000 Hz` bypasses the IIR and uses the reconstructed samples directly as input state.

Each channel starts with zero filter history and zero input state. Each output phase emits the current state before that phase inserts a reconstructed sample or zero and advances the filter. The first output frame is zero at all three rates.

```text
factor        = 32000 / sourceRate
outputFrames  = floor(8 * compressedLength / (codedBits * channels)) * factor
writtenFrames = min(outputFrames, reconstructedSamplesPerChannel * factor + 1)
```

The current phase is emitted before the decoder detects that it has reached the end of the codewords. Any unwritten frames remain zero at the codec output.

Each IIR section uses `y[n] = c0*x[n] + c1*x[n-1] + c2*x[n-2] + c3*y[n-1] + c4*y[n-2]`. Each section feeds the next section in the listed order. The coefficients are IEEE 754 binary64 bit patterns.

| rate | section | `c0` | `c1` | `c2` | `c3` | `c4` |
|---:|---:|---|---|---|---|---|
| 8000 | 1 | `0x3fd8000000000000` | `0xbf70000000000000` | `0x3fd8000000000000` | `0x3ff6a40000000000` | `0xbfe6000000000000` |
| 8000 | 2 | `0x3fa6000000000000` | `0x3fb0c00000000000` | `0x3fa6000000000000` | `0x3ff7080000000000` | `0xbfe1600000000000` |
| 8000 | 3 | `0x3fd3a00000000000` | `0xbfc6000000000000` | `0x3fd3a00000000000` | `0x3ff7240000000000` | `0xbfec780000000000` |
| 16000 | 1 | `0x3fca95a6c5d206c8` | `0x3fd760956c0d6f54` | `0x3fca95a6c5d206c8` | `0x3fec8b912dba4d6e` | `0xbfd21240746455eb` |
| 16000 | 2 | `0x3fd6bd9018e75793` | `0x3fd284db9c7368ad` | `0x3fd6bd9018e75793` | `0x3fe2d65a14488c61` | `0xbfe2d65a14488c61` |
| 16000 | 3 | `0x3fe437c5692b3cc5` | `0x3fcd09aed56b0100` | `0x3fe437c5692b3cc5` | `0x3fd8ab14ec204f2b` | `0xbfec0780fdc1615f` |

### Codec Output and Cache

The emitted value is truncated toward zero and clamped to signed PCM16. The fixed codec level and primary pan each apply a Q12 coefficient of `4095` with separate truncation toward zero. The secondary component has coefficient zero.

```text
q12(p)    = (p + (p < 0 ? 4095 : 0)) >> 12
primary24 = q12(q12(pcm16 * 4095) * 4095) << 8
```

The wrapper duplicates the mono primary component or interleaves the two stereo primary components. It then sends the 32-kHz stereo output through phase 0 of the common cache FIR. That phase uses tap `3` with coefficient `8192`, contributes four frames of delay, and preserves the frame count.

## Machine-Dependent `0x8001`

Handlers `0x109` and `0x106` address one of 64 sampled slots.

Common control header:

- byte `0`: logical channel high2, slot low6
- byte `1`: operation high2, format low6
- byte `2`: control bit0

Format table:

| format | sample rate | coded bits | channels |
|---:|---:|---:|---:|
| `4` | `8000` | `2` | `1` |
| `5` | `8000` | `4` | `1` |
| `12` | `16000` | `2` | `1` |
| `13` | `16000` | `4` | `1` |
| `20` | `32000` | `2` | `1` |
| `21` | `32000` | `4` | `1` |

Operations:

- `0`: load/refresh
- `1`: load/refresh, then start
- `2`: start existing slot
- `3`: no action

Handler `0x109`:

```text
control[3]
coded payload
```

`durationByteCount` equals coded-payload length.

An ordinary operation `2` starts the decoded cache without a duration limit.

Handler `0x106`:

```text
control[3]
durationByteCount_be32
coded payload
```

The BE32 count controls duration. The complete body remainder after the count is loaded as coded payload.

Duration calculation:

```text
samplesPerByte = 8 / codedBits
sampleCount    = (durationByteCount * samplesPerByte) mod 2^32
durationMs     = floor(sampleCount * 1000 / sampleRate + 0.5)
```

Start level is `127`. The duration applies to the started voice. The decoded slot cache remains complete.

### Shared Pending State

Cached `0x8000`, `0x109`, `0x106`, and compact `0x400` share per-slot pending state.

State fields include:

- pending flag
- cached operation
- cached logical channel
- cached duration

For `0x109/0x106`:

- pending + control `0`: restore cached operation/channel/duration and clear pending
- pending + control `1`: force operation `0`, restore cached channel/duration, retain pending
- no pending + control `1` + incoming operation other than `2`: cache operation/channel/duration, set pending, release the old slot, execute operation `0`
- ordinary operation `0/1`: release the old slot before load
- pending operation `0/1`: load without release

Load without release appends coded bytes when the current slot type is `0x8001`. A different current type returns a type-mismatch result without slot mutation.

An append updates the encoded bytes and current format fields. An already-created decoded cache remains allocated.

## MFiAudio `0x8002` AWC2

For a payload of `N` bytes, the minimum is `81` bytes for mono and `162` bytes for stereo. The preflight requires `10 * ceil(channelBytes / 40) > 20`, with `channelBytes = N` for mono or `floor(N / 2)` for stereo.

Mono reads the low nibble before the high nibble. Stereo reads the low nibble into channel 0 and the high nibble into channel 1. Both use the predictor and step update defined for `0x8000`, with independent state per channel.

The codec supplies `2 * N` source frames to the cache converter. All mono frames contain decoded samples. Stereo emits `N` decoded frames, including one from an odd final byte, followed by `N` zero frames.

### Compact `0x8002`

Handler `0x400` body:

- byte `0`: slot
- byte `1` low2: compact state field
- byte `1` bit7: channel count (`0` mono, `1` stereo)
- bytes `2..3`: BE16 source sample rate
- remaining bytes: 4-bit AWC2 payload

Native duration:

```text
durationMs = round((2 * codedPayloadLength) * 1000 / sampleRate)
```

Handler `0x400` sets shared pending state, logical channel `0`, and cached duration. It preserves the cached operation.

Handler `0x401` compact controls:

- `3/4`: start cached slot with low7 level
- `5`: stop matching logical-channel/slot voice
- `6`: pan control
- `7`: backend control

Handler `0x402` delegates code `7` to `0x400`, code `9/15` to start, code `10` to stop, code `11` to pan, and code `8` to route-state handler `0x407`.

## Common 32-kHz Cache Converter

`0x8000`, `0x8002`, and `0x8003` promote PCM16 by shifting left 8 bits and use the shared 32-kHz FIR. The FIR uses eight samples per channel, 512 phases, and zero-initialized history. Each filter input is the promoted sample shifted right 6 bits. The coefficient products accumulate in signed 32-bit arithmetic and the result is shifted right 8 bits.

The phase accumulator starts at `1`. Each input frame shifts history toward index `0`, stores the newest sample at index `7`, then subtracts `1` from phase. While phase is below `1`, the converter emits using phase index `trunc(phase * 512)`, then adds the double-precision ratio `sourceRate / 32000`. The converter stops after consuming the source and emitting its pending phases.

The coefficients below are ordered from oldest to newest history sample.

| phase index | eight coefficients |
|---:|---|
| 0 | `0, 0, 0, 8192, 0, 0, 0, 0` |
| 64 | `-17, 139, -642, 7952, 939, -210, 32, -1` |
| 128 | `-22, 207, -987, 7260, 2132, -471, 78, -4` |
| 192 | `-20, 216, -1075, 6201, 3492, -744, 132, -8` |
| 256 | `-14, 184, -969, 4897, 4897, -969, 184, -14` |
| 320 | `-8, 132, -744, 3492, 6201, -1075, 216, -20` |
| 384 | `-4, 78, -471, 2132, 7260, -987, 207, -22` |
| 448 | `-1, 32, -210, 939, 7952, -642, 139, -17` |

`4000 Hz` uses all eight rows, `8000 Hz` uses every second row starting at phase 0, `16000 Hz` uses phases 0 and 256, and `32000 Hz` uses phase 0. For phase index `p`, table row `t` supplies history tap `3 - t` at index `p` and tap `4 + t` at index `512 - p`. [Full coefficient table](../src/audio/MfiPcmCache.java#L7)

The playback cache is sized from the number of frames emitted by the phase accumulator. The legacy allocation `sourceFrames * floor(32000 / sourceRate)` can be smaller than that count.

## MFiAudio `0x8003`

The codec accepts `8000`, `11025`, `16000`, `22050`, `32000`, and `44100` Hz. Active `adat` encodes an integer rate in kHz. Its supported cache rates are `8000`, `16000`, and `32000` Hz.

The payload uses blocked IMA ADPCM. A full block occupies `256` bytes per channel at `8000/11025/16000` Hz, `512` at `22050/32000` Hz, and `1024` at `44100` Hz. Each channel header has a signed LE16 predictor, an index in `0..88`, and one unused byte. The starting predictor is emitted as the first frame. Codes are low nibble first. Stereo stores four code bytes for channel 0 followed by four for channel 1 in each group.

After reading all channel headers, the decoder uses a full block when the remaining byte count exceeds `2 * (blockBytesPerChannel - 4)`. Otherwise it decodes the remainder as the last block. Stereo remainders require complete eight-byte code groups. The output buffer has two source frames per input byte, with PCM zero after the decoded prefix.

## Sampled Voice Pool

The layered MFiAudio backend maintains 16 active sampled voices.

A start uses the first inactive voice entry. A full pool reuses the active entry with the oldest start serial.

Repeated starts of the same channel/slot remain independent voices until stop, release, completion, or pool reuse.

A negative start duration plays the entire decoded cache. A nonnegative duration limits the voice to `min(decodedFrames, max(1, durationMs * 32))` frames. At `0 ms`, a nonempty cache contributes its first frame because the mixer checks the end position after mixing that frame.

## Playback Positioning

Positioning resets the event cursor and replays events strictly before the target. State updates and sample loads can run during replay. Melodic note-on, note-off, and sampled voice starts are suppressed during replay. Events at the target are processed during normal playback.

## Sampled Level and Pan

Global sampled controls:

- `B0`: sampled resource level
- `BD`: relative update of the cached `B0` value
- `B1`: sampled resource pan

Machine-dependent sampled logical-channel controls update active sampled voices through the same mixer state.

Sampled gain and pan coefficients are unsigned 16-bit values. Each right shift is applied before the next multiplication. [Coefficient tables](../src/audio/MfiAudioMixer.java#L13)

```text
gain = (level[resourceLevel] * level[startLevel]) >> 16
gain = (gain * level[channelLevel]) >> 16
gain = (gain * level[globalSampledLevel]) >> 16
pan  = clamp(resourcePan + channelPan - 64, 0, 127)

rightCoefficient = panTable[pan]
leftCoefficient  = pan == 0 ? 0 : panTable[128 - pan]
channelGain      = (gain * channelCoefficient) >> 16
channelOutput    = (signed64(cachedSample) * channelGain) >> 15
```

Voice contributions accumulate into the selected stereo route with signed 32-bit wrap.

## Routes

The standard backend has eight auxiliary route entries. For both synth and audio, `thrd` applies selectors `0..7` at startup. They select routes `2..9`. Live `0x7F 90` selectors `8..30` leave the route unchanged. Live selector `31` restores route `0`.

A synthesizer voice captures its route at note-on. FT auxiliary voices use route `0`. A track-zero `0xBF` stops the active sampled voices and restores the default channel routes.

Handler `0x407` consumes 16 route bytes. For each lane:

```text
classA = (byte >> 4) & 3
classB = (byte >> 2) & 3
```

- classA `1`: route flag `0`
- classA `3`: route flag `1`
- classA `0/2`: retain route flag
- classB: stored route class

Ordinary sampled slots and resources read the logical-channel route during mixing. A route change applies to voices already playing on that channel. Route `0` retains stereo. Routes `2..9` each have a separate stereo accumulator. Route `1` has no ordinary exported bus.

Route `0` exports left and right buses shifted left 2 bits. Each route `2..9` exports a mono bus by adding its stereo channels and shifting left 2 bits, with signed 32-bit wrap. The stereo downmix adds buses `2..9` in order to both main channels using the binary32 coefficient `0x3F3504F3`. Intermediate results round to binary32. Each final result is truncated toward zero, shifted right 8 bits, and clamped to `[-32767, 32767]`.

## 3D Auxiliary Events

`0x7F F0` uses track `0` and a body of at least six bytes.

First six body bytes:

- byte `0` low5: zero-based 3D source index
- byte `1`: raw distance
- byte `2`: angle-A input
- byte `3`: angle-B input
- bytes `4..5`: BE16 raw duration

Angles:

```text
angleA0 = clamp(3 * byte2 - 384, -180, 180)
angleA  = angleA0 < 0 ? angleA0 + 360 : angleA0
angleB  = clamp(3 * byte3 - 384, -90, 90)
```

Distance scaling:

```text
scaledDistance = min(255, truncTowardZero(distanceScale * byte1 / 128))
```

The standard layered `3DDISTANCE` default is `128`.

Duration uses the active event-order tempo/timebase state.

The 3D callback dispatches when the source index is below the configured source count. Its route is `sourceIndex + 2`.

The positional output maps radius `scaledDistance * 0.05` and the two angles to Cartesian coordinates. The target is `r × (sin(A) cos(B), sin(B), cos(A) cos(B))`.

The output updates positions every 4096 frames. The move advances on the block after dispatch and uses `truncTowardZero((durationMs * sampleRate) / 4096000) + 1` steps with a signed 32-bit product. A replacement move starts at the prior target. The final step sets the target exactly and clears velocity.

The PCM renderer uses eight mono auxiliary buses, the default distance scale, and stereo position and distance gains. It clamps attenuation distance to `[0.6, 12.75]`. Other buses use the ordinary downmix. Position moves with a nonpositive step count after integer wrap are omitted. Device Doppler and speaker virtualization are outside the PCM projection.

`0x7F F1..FF` consume their BE16-length bodies and perform no runtime action in the five examined families.
