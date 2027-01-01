package audio;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

import mld.semantic.AudioProgram;
import mld.semantic.NativeProgram;

/** Prepares sampled and synthesized voices for the native PCM mixer. */
public final class AudioRenderer {
    private enum Output { PLAYBACK, EXPORT, SAMPLES_ONLY }

    private final RohmPresetBank rohm;
    private final boolean fullFt;

    public AudioRenderer() {
        this(null, false);
    }

    private AudioRenderer(RohmPresetBank rohm, boolean fullFt) {
        this.rohm = rohm;
        this.fullFt = fullFt;
    }

    public static AudioRenderer fuetrek() {
        return new AudioRenderer(null, true);
    }

    /** Select the built-in instruments once. Each playback pass has its own custom tones. */
    public static AudioRenderer rohm(int set) {
        return new AudioRenderer(RohmPresetBank.bundled(set), false);
    }

    public boolean synthesizesMelody() {
        return rohm != null || fullFt;
    }

    public boolean hasRenderableAudio(NativeProgram program) {
        return hasAudio(program, Output.EXPORT);
    }

    public boolean hasPlayableAudio(NativeProgram program) {
        return hasAudio(program, Output.PLAYBACK);
    }

    public boolean hasRenderableSampledAudio(NativeProgram program) {
        return hasAudio(program, Output.SAMPLES_ONLY);
    }

    private boolean hasAudio(NativeProgram program, Output output) {
        if (program == null || !SampledVoiceScheduler.supports(program.audio)) return false;
        if (program.audio.hasSampleStarts()) return true;
        if (output == Output.SAMPLES_ONLY) return false;
        if (synthesizesMelody()) return !program.melody.noteActions.isEmpty();
        return FtSynthRenderer.hasFtSound(program)
                || (output == Output.EXPORT && NormalSynthRenderer.hasReplacement(program));
    }

    public StereoPcm render(NativeProgram program) {
        return prepare(program, Output.EXPORT).renderLinear();
    }

    public StereoPcm renderSampled(NativeProgram program, int targetRate) {
        if (targetRate <= 0) throw new IllegalArgumentException("targetRate <= 0");
        StereoPcm nativePcm = prepare(program, Output.SAMPLES_ONLY).renderLinear();
        return PcmResampler.resampleStereo(nativePcm, targetRate);
    }

    public AudioPlaybackSource preparePlayback(NativeProgram program) {
        return prepare(program, Output.PLAYBACK);
    }

    /** Estimates linear duration from semantic start/stop actions without decoding sample payloads. */
    public long estimateLinearDurationMillis(NativeProgram program) {
        requireVerifiedProgram(program);
        long frames = estimateLinearFrameCount(program);
        long micros = AudioPlaybackSource.frameToMicrosCeil(
                frames, AudioPlaybackSource.NATIVE_SAMPLE_RATE);
        return micros / 1000L + (micros % 1000L == 0L ? 0L : 1L);
    }

    private static long estimateLinearFrameCount(NativeProgram program) {
        List<SampledVoiceScheduler.VoiceLifetime> voices = new ArrayList<SampledVoiceScheduler.VoiceLifetime>();
        for (AudioProgram.AudioAction action : program.audio.executionActions) {
            long actionFrame = AudioPlaybackSource.microsToFrameFloor(
                    AudioPlaybackSource.playbackMicrosAt(program, action.rawTick),
                    AudioPlaybackSource.NATIVE_SAMPLE_RATE);
            if (SampledVoiceScheduler.stopVoicesForAction(voices, action, actionFrame)) continue;
            if (action.kind != AudioProgram.ActionKind.RESOURCE_START
                    && action.kind != AudioProgram.ActionKind.SLOT_START) {
                continue;
            }

            long frameCount = resolvedFrameCount(action);
            frameCount = SampledVoiceScheduler.durationLimitedFrameCount(frameCount, action.durationMs);
            SampledVoiceScheduler.VoiceLifetime started = new SampledVoiceScheduler.VoiceLifetime(
                    actionFrame,
                    frameCount,
                    action.logicalChannel,
                    action.slot,
                    action.audioType);
            SampledVoiceScheduler.allocate(voices, started);
        }

        long semanticEndMicros = AudioPlaybackSource.playbackMicrosAt(program, program.semanticEndRawTick);
        long end = Math.max(1L, AudioPlaybackSource.microsToFrameCeil(
                semanticEndMicros, AudioPlaybackSource.NATIVE_SAMPLE_RATE));
        for (SampledVoiceScheduler.VoiceLifetime voice : voices) {
            end = Math.max(end, AudioPlaybackSource.safeAdd(voice.startFrame, voice.frameCount));
        }
        return end;
    }

    private static long resolvedFrameCount(AudioProgram.AudioAction action) {
        int bytes = action.encodedPayloadLength();
        switch (action.audioType) {
            case NEC_LEGACY_ADPCM:
                return LegacyNecAdpcmDecoder.decodedFrameCount(bytes, action.sampleRate);
            case MFI_8000:
                return Mfi8000Decoder.decodedFrameCount(bytes, action.sampleRate, action.channelCount);
            case MFI_8001:
                return Mfi8001Decoder.decodedFrameCount(
                        bytes, action.sampleRate, action.codedBits, action.channelCount);
            case MFI_8002:
                return Mfi8002Decoder.decodedFrameCount(
                        bytes, action.sampleRate, action.codedBits, action.channelCount);
            case MFI_8003:
                return (long)bytes * 2L * (AudioPlaybackSource.NATIVE_SAMPLE_RATE / action.sampleRate);
            default:
                throw new IllegalArgumentException("resolved sampled voice has unsupported audio type");
        }
    }

    private AudioPlaybackSource prepare(NativeProgram program, Output output) {
        requireVerifiedProgram(program);
        boolean playback = output == Output.PLAYBACK;
        boolean continuePcm = playback && program.nativeLoop != null;
        MelodyActivity melody = null;
        if (playback && !continuePcm && program.audio.hasSampleStarts() && !program.melody.noteActions.isEmpty()) {
            melody = new MelodyActivity();
            melody.append(program.melody.noteActions, Integer.MAX_VALUE,
                    tick -> AudioPlaybackSource.playbackMicrosAt(program, tick));
            if (melody.isEmpty()) melody = null;
        }
        SampledVoiceScheduler sampled = new SampledVoiceScheduler(program.audio.globalSampledLevel, melody != null);
        for (AudioProgram.AudioAction action : program.audio.executionActions) {
            sampled.apply(action, AudioPlaybackSource.playbackMicrosAt(program, action.rawTick));
        }
        Auxiliary3dTimeline spatial = new Auxiliary3dTimeline();
        for (AudioProgram.ResourceEventState event : program.audio.resourceEvents) {
            if (event.auxiliary3dDispatchCandidate) {
                spatial.add(event, AudioPlaybackSource.playbackMicrosAt(program, event.rawTick));
            }
        }
        List<AudioPlaybackSource.Voice> voices = sampled.freeze();
        Set<Integer> renderedNotes = new HashSet<Integer>();
        SynthPass.Loop loop = continuePcm ? prepareLoop(program, renderedNotes) : null;
        SynthPass.Plan plan = continuePcm ? null : prepareLinear(program, output, voices, renderedNotes);
        long endMicros = AudioPlaybackSource.playbackMicrosAt(program, program.semanticEndRawTick);
        return new AudioPlaybackSource(endMicros, voices, renderedNotes, spatial.isEmpty() ? null : spatial,
                continuePcm ? program : null, loop, plan, melody);
    }

    private SynthPass.Plan prepareLinear(NativeProgram program, Output output,
            List<AudioPlaybackSource.Voice> voices, Set<Integer> renderedNotes) {
        if (output == Output.SAMPLES_ONLY) return null;
        if (rohm != null) return new NormalSynthRenderer.Plan(program, rohm, false, renderedNotes);
        if (fullFt || FtSynthRenderer.hasFtSound(program)) {
            if (fullFt || output == Output.PLAYBACK) return new FtSynthRenderer.Plan(program, fullFt, renderedNotes);
            FtSynthRenderer.render(program, voices, renderedNotes);
        } else if (output == Output.EXPORT && NormalSynthRenderer.hasReplacement(program)) {
            return new NormalSynthRenderer.Plan(program, RohmPresetBank.bundled(0), true, renderedNotes);
        }
        return null;
    }

    private SynthPass.Loop prepareLoop(NativeProgram program, Set<Integer> renderedNotes) {
        SynthPass.Loop loop;
        if (rohm != null) {
            loop = notesOnly -> NormalSynthRenderer.continuing(rohm);
        } else if (fullFt || FtSynthRenderer.hasFtSound(program)) {
            loop = notesOnly -> FtSynthRenderer.continuing(fullFt, notesOnly);
        } else {
            return null;
        }
        SynthPass probe = loop.start(true);
        probe.addEvents(program, 0L, program.nativeLoop.initialEndRawTick());
        probe.collectNoteOrders(Long.MAX_VALUE, renderedNotes);
        return loop;
    }

    private static void requireVerifiedProgram(NativeProgram program) {
        if (program == null) throw new IllegalArgumentException("program == null");
        SampledVoiceScheduler.requireSupported(program.audio);
    }
}
