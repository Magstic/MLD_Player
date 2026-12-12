package audio;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

import mld.semantic.AudioProgram;
import mld.semantic.NativeProgram;

/** Prepares sampled and synthesized voices for the native PCM mixer. */
public final class AudioRenderer {
    private enum SynthBackend { NONE, FT, NORMAL }

    public boolean hasRenderableAudio(NativeProgram program) {
        return program != null && SampledVoiceScheduler.supports(program.audio)
                && (program.audio.hasSampleStarts() || offlineSynthBackend(program) != SynthBackend.NONE);
    }

    /** Live playback keeps the MIDI projection for normal-synth replacement notes. */
    public boolean hasPlayableAudio(NativeProgram program) {
        return program != null && SampledVoiceScheduler.supports(program.audio)
                && (program.audio.hasSampleStarts() || FtSynthRenderer.hasFtSound(program));
    }

    public boolean hasRenderableSampledAudio(NativeProgram program) {
        return program != null && SampledVoiceScheduler.supports(program.audio) && program.audio.hasSampleStarts();
    }

    public StereoPcm render(NativeProgram program) {
        requireVerifiedProgram(program);
        return prepareNativePlayback(program, offlineSynthBackend(program), false).renderLinear();
    }

    /** Renders sampled resources at the requested host output rate. */
    public StereoPcm renderSampled(NativeProgram program, int targetRate) {
        if (targetRate <= 0) throw new IllegalArgumentException("targetRate <= 0");
        requireVerifiedProgram(program);
        StereoPcm nativePcm = prepareNativePlayback(program, SynthBackend.NONE, false).renderLinear();
        return PcmResampler.resampleStereo(nativePcm, targetRate);
    }

    public AudioPlaybackSource preparePlayback(NativeProgram program) {
        requireVerifiedProgram(program);
        SynthBackend synth = FtSynthRenderer.hasFtSound(program) ? SynthBackend.FT : SynthBackend.NONE;
        return prepareNativePlayback(program, synth, true);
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


    private AudioPlaybackSource prepareNativePlayback(
            NativeProgram program, SynthBackend synth, boolean playback) {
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
        Set<Integer> replacedNoteOrders = new HashSet<Integer>();
        FtSynthRenderer.Plan ftPlan = null;
        if (synth == SynthBackend.FT) {
            if (continuePcm) {
                FtSynthRenderer probe = FtSynthRenderer.probe();
                probe.addEvents(program, 0, program.nativeLoop.initialEndRawTick());
                probe.collectNoteOrders(Long.MAX_VALUE, replacedNoteOrders);
            } else if (playback) {
                ftPlan = new FtSynthRenderer.Plan(program, replacedNoteOrders);
            } else {
                FtSynthRenderer.render(program, voices, replacedNoteOrders);
            }
        } else if (synth == SynthBackend.NORMAL) {
            NormalSynthRenderer.render(program, voices);
        }

        long semanticEndMicros = AudioPlaybackSource.playbackMicrosAt(program, program.semanticEndRawTick);
        return new AudioPlaybackSource(
                semanticEndMicros,
                voices,
                replacedNoteOrders,
                spatial.isEmpty() ? null : spatial,
                continuePcm ? program : null,
                synth == SynthBackend.FT,
                ftPlan,
                melody);
    }

    private static void requireVerifiedProgram(NativeProgram program) {
        if (program == null) throw new IllegalArgumentException("program == null");
        SampledVoiceScheduler.requireSupported(program.audio);
    }

    private static SynthBackend offlineSynthBackend(NativeProgram program) {
        if (FtSynthRenderer.hasFtSound(program)) return SynthBackend.FT;
        return NormalSynthRenderer.hasReplacement(program) ? SynthBackend.NORMAL : SynthBackend.NONE;
    }

}
