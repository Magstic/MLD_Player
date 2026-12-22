## Tree

```text
src/
  mld/
    format/     MldReader reads the melo container. MldDocument retains the chunks.
                MldWriter serializes headers, resources, and encoded track payloads.
    decode/     TrackDecoder reads events from the track bytes. MachineDescriptorMatcher
                identifies device-specific commands by their prefixes.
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
                MidiLiveProjector generates events for each pass through a live loop.
                MidiPlanSegmenter slices export segments. MidiSequenceEncoder
                serializes plans into Java Sound sequences.
  audio/        SampledVoiceScheduler manages sampled slots and voices. The NEC decoder
                and the 0x8000–0x8003 decoders feed the PCM cache and mixer.
                FtSynthRenderer and NormalSynthRenderer render supported native tones.
                Auxiliary3dTimeline tracks moving sound sources. AudioRenderer renders
                offline PCM or prepares an AudioPlaybackSource. AudioPcmTimeline renders
                the requested frames. NativePcmLoop keeps voice state across loops.
  normalize/    MdNormalizer describes machine-dependent events for inspection.
  playback/     PlaybackSession keeps MIDI and PCM in sync. TransportTimeline maps
                elapsed time to positions in the track and handles seeks and loops.
                MidiPlaybackParticipant and PcmPlaybackParticipant drive output.
                MidiOutputCatalog discovers MIDI devices. MidiOutputConnection,
                FluidSynthBackend, and PcmOutputConnection open and close outputs.
  export/       ExportService manages output paths and writes MIDI, WAV, and MLD files.
                MidiMelodyEncoder and SampledMldEncoder produce MLD for their targets.
                WavDecoder reads PCM from WAVE. WavEncoder writes PCM16 to a stream.
  main/         PlayerLauncher selects the CLI or Swing. TrackWorkflow
                loads tracks and prepares playback. EmbeddedTrackScanner stages tracks
                found in outer containers. SwingPlayerController and
                SwingPlayerView manage the player, playlist, and progress bar.
src_test/       Format, playback, conversion, and architecture tests and fixtures.
build/          Generated class files and test output.
dist/           Generated mld-player.jar.
docs/           Format, audio, and MIDI mapping specifications and the Java API guide.
tools/          Container inspection, native probing, and assembly inspection scripts.
```
