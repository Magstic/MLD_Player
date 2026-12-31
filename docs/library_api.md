# mld-player Conversion API

To convert an MLD file in Java, add `mld-player.jar` to your classpath. The stable API is in `mld.api`.

## Types

- `MldConverter` reads an MLD file from a byte array.
- `MldConversion` tells you whether the track contains a melody, playable samples, or both. Use it to create a MIDI sequence or render PCM audio.
- `MldPcm16` stores interleaved, signed 16-bit samples. `copyInterleavedSamples()` returns a copy you can edit without changing the original audio.

## Usage

```java
import javax.sound.midi.Sequence;
import mld.api.MldConversion;
import mld.api.MldConverter;
import mld.api.MldPcm16;

MldConversion conversion = MldConverter.convert(mldBytes);

if (conversion.hasMidi()) {
    Sequence sequence = conversion.createMidiSequence();
}

if (conversion.hasRenderableSampledAudio()) {
    MldPcm16 pcm = conversion.renderSampledPcm16();
    int sampleRate = pcm.getSampleRate();
    int channels = pcm.getChannels();
    short[] samples = pcm.copyInterleavedSamples();
}
```

To choose the output sample rate, call `renderSampledPcm16(int targetRate)`.
If the track loops forever, the PCM output includes the intro and one complete loop. Any samples still playing at the loop boundary are allowed to finish.

## API boundary

When using the library, import the conversion classes from `mld.api`.

`mld.compile`, `mld.format`, `mld.decode`, `mld.semantic`, `midi`, and `audio` are implementation packages.

`PublicApiAudit` checks public signatures during `ant jar`.
