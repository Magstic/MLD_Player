## Tree

```text
src/
  mld/
    format/     MldReader reads the melo container. MldDocument retains the chunks.
                MldWriter serializes headers, resources, and encoded track payloads.
    decode/     TrackDecoder frames and decodes events. MachineDescriptorMatcher matches
                machine-dependent payloads.
    semantic/   NativeEventScheduler orders events and resolves DD rewinds.
                NativeCompiler applies events to timing, melody, and audio state.
                NativeLoopPlan describes the repeating events. NativeLoopRuntime
                executes them and carries state across infinite cycles.
    compile/    MldCompiler coordinates reading, decoding, native compilation, and MIDI
                projection. MldCompilation carries the results.
    api/        MldConverter and MldConversion expose the Java conversion API.
                MldMidiPlayback provides MIDI segments. MldPcm16 holds sampled PCM.
  midi/         MidiProjector maps native melody and controls to MidiPlan, which
                provides duration and loop bounds.
                MidiLiveProjector projects continuing loop cycles for playback.
                MidiPlanSegmenter slices export segments. MidiSequenceEncoder
                serializes plans into Java Sound sequences.
  audio/        SampledVoiceScheduler manages sampled slots and voices. The NEC decoder
                and the 0x8000–0x8003 decoders feed the PCM cache and mixer.
                FtSynthRenderer and NormalSynthRenderer render supported native tones.
                Auxiliary3dTimeline tracks spatial automation. AudioRenderer prepares
                offline PCM and AudioPlaybackSource. AudioPcmTimeline renders transport
                windows. NativePcmLoop carries sampled and synth state across cycles.
  normalize/    MdNormalizer describes machine-dependent events for inspection.
  playback/     PlaybackSession coordinates MIDI and PCM. TransportTimeline maps
                transport time, loop positions, and seek targets.
                MidiPlaybackParticipant and PcmPlaybackParticipant drive output.
                MidiOutputCatalog discovers MIDI devices. MidiOutputConnection,
                FluidSynthBackend, and PcmOutputConnection manage output lifecycles.
  export/       ExportService manages output paths and writes MIDI, WAV, and MLD files.
                MidiMelodyEncoder and SampledMldEncoder produce MLD for their targets.
                WavDecoder reads PCM from WAVE. WavEncoder writes PCM16 to a stream.
  main/         PlayerLauncher selects the CLI or Swing. MldApplicationWorkflow
                loads tracks and prepares playback. EmbeddedMldScanner stages tracks
                found in outer containers. SwingPlayerController and
                SwingPlayerView manage the player, playlist, and progress bar.
src_test/       Format, playback, conversion, and architecture tests and fixtures.
build/          Generated class files and test output.
dist/           Generated mld-player.jar.
docs/           Format, audio, and MIDI mapping specifications and the Java API guide.
tools/          Container inspection, native probing, and assembly inspection scripts.
```
