package audio;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

import mld.semantic.AudioProgram;
import mld.semantic.LoopModel;
import mld.semantic.NativeProgram;

/** Prepares sampled and synthesized voices for the native PCM mixer. */
public final class AudioRenderer {
    private enum SynthBackend { NONE, FT, NORMAL }

    public boolean hasRenderableAudio(NativeProgram program) {
        return program != null && SampledVoiceScheduler.supports(program.audio)
                && (hasResolvedStart(program)
                        || usesNormalSynth(program)
                        || (FtSynthRenderer.hasFtSound(program) && hasPeriodicNativePcmTemplate(program)));
    }

    public boolean hasRenderableSampledAudio(NativeProgram program) {
        return program != null && SampledVoiceScheduler.supports(program.audio) && hasResolvedStart(program);
    }

    public StereoPcm render(NativeProgram program) {
        requireVerifiedProgram(program);
        SynthBackend synth = usesNormalSynth(program) ? SynthBackend.NORMAL : SynthBackend.FT;
        return prepareNativePlayback(program, synth, false).renderLinear();
    }

    /** Renders sampled resources at the requested host output rate. */
    public StereoPcm renderSampled(NativeProgram program, int targetRate) {
        if (targetRate <= 0) throw new IllegalArgumentException("targetRate <= 0");
        requireVerifiedProgram(program);
        StereoPcm nativePcm = prepareNativePlayback(program, SynthBackend.NONE, false).renderLinear();
        if (targetRate == nativePcm.getSampleRate()) return nativePcm;
        return resampleFinalPcm(nativePcm, targetRate);
    }

    public AudioPlaybackSource preparePlayback(NativeProgram program) {
        requireVerifiedProgram(program);
        if (usesNormalSynth(program)) {
            return prepareNativePlayback(program, SynthBackend.NORMAL, program.nativeLoop != null);
        }
        boolean periodic = hasPeriodicNativePcmTemplate(program);
        if (!periodic && !hasResolvedStart(program)) {
            throw new IllegalArgumentException("Native infinite loop has no resolved sampled audio to continue");
        }
        return prepareNativePlayback(program, periodic ? SynthBackend.FT : SynthBackend.NONE, !periodic);
    }

    /** Estimates linear duration from semantic start/stop actions without decoding sample payloads. */
    public long estimateLinearDurationMillis(NativeProgram program) {
        requireVerifiedProgram(program);
        long frames = estimateLinearFrameCount(program);
        long micros = AudioPlaybackSource.frameToMicrosCeil(
                frames, AudioPlaybackSource.NATIVE_SAMPLE_RATE);
        return micros / 1000L + (micros % 1000L == 0L ? 0L : 1L);
    }

    private static boolean hasResolvedStart(NativeProgram program) {
        for (AudioProgram.AudioAction action : program.audio.executionActions) {
            if (action.kind == AudioProgram.ActionKind.RESOURCE_START
                    || action.kind == AudioProgram.ActionKind.SLOT_START) {
                return true;
            }
        }
        return false;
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
            SampledVoiceScheduler.stopOldestIfNativePoolFull(voices, started);
            voices.add(started);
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
            NativeProgram program, SynthBackend synth, boolean continuePcm) {
        SampledVoiceScheduler sampled = new SampledVoiceScheduler(program.audio.globalSampledLevel);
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
        if (synth == SynthBackend.FT) {
            FtSynthRenderer.render(program, voices, replacedNoteOrders);
        } else if (synth == SynthBackend.NORMAL) {
            NormalSynthRenderer.collectReplacedOrders(program, replacedNoteOrders);
            if (!continuePcm) {
                NormalSynthRenderer normal = new NormalSynthRenderer(voices);
                normal.enqueue(program, 0L, Integer.MAX_VALUE);
                normal.renderUntil(Long.MAX_VALUE);
            }
        }

        long semanticEndMicros = AudioPlaybackSource.playbackMicrosAt(program, program.semanticEndRawTick);
        LoopModel.InfiniteRegion infiniteLoop = program.loop.infiniteRegion;
        long loopStartMicros = infiniteLoop == null
                ? 0L : AudioPlaybackSource.playbackMicrosAt(program, infiniteLoop.parserCycleStartRawTick);
        long loopEndMicros = infiniteLoop == null
                ? semanticEndMicros : AudioPlaybackSource.playbackMicrosAt(program, infiniteLoop.parserCycleEndRawTick);
        return new AudioPlaybackSource(
                semanticEndMicros,
                program.loop,
                loopStartMicros,
                loopEndMicros,
                voices,
                replacedNoteOrders,
                spatial.isEmpty() ? null : spatial,
                continuePcm ? program : null,
                continuePcm && synth == SynthBackend.NORMAL);
    }

    private static StereoPcm resampleFinalPcm(StereoPcm input, int targetRate) {
        short[] interleaved = input.copyInterleavedPcm16();
        int frames = interleaved.length / 2;
        short[] left = new short[frames];
        short[] right = new short[frames];
        for (int i = 0; i < frames; i++) {
            left[i] = interleaved[i * 2];
            right[i] = interleaved[i * 2 + 1];
        }
        short[] outLeft = PcmResampler.resampleMono(left, input.getSampleRate(), targetRate);
        short[] outRight = PcmResampler.resampleMono(right, input.getSampleRate(), targetRate);
        int outFrames = Math.min(outLeft.length, outRight.length);
        short[] output = new short[outFrames * 2];
        for (int i = 0; i < outFrames; i++) {
            output[i * 2] = outLeft[i];
            output[i * 2 + 1] = outRight[i];
        }
        return new StereoPcm(targetRate, output);
    }

    private static void requireVerifiedProgram(NativeProgram program) {
        if (program == null) throw new IllegalArgumentException("program == null");
        SampledVoiceScheduler.requireSupported(program.audio);
    }

    private static boolean hasPeriodicNativePcmTemplate(NativeProgram program) {
        return program == null || program.nativeLoop == null
                || program.nativeLoop.isPcmTemplatePeriodic(program);
    }

    private static boolean usesNormalSynth(NativeProgram program) {
        return NormalSynthRenderer.hasReplacement(program) && !FtSynthRenderer.hasFtSound(program);
    }

}
