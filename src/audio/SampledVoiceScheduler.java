package audio;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.WeakHashMap;

import mld.semantic.AudioProgram;

/** Applies sampled-audio actions on the absolute PCM clock. */
final class SampledVoiceScheduler {
    private static final int NATIVE_VOICE_COUNT = 16;
    private static final int DEFAULT_RESOURCE_LEVEL = 127;
    private static final int DEFAULT_START_LEVEL = 127;
    private static final int DEFAULT_CHANNEL_LEVEL = 127;
    private static final int DEFAULT_RESOURCE_PAN = 64;
    private static final int DEFAULT_CHANNEL_PAN = 64;
    private static final int DEFAULT_ROUTE = 0;

    private final Map<Integer, Integer> channelLevels = new HashMap<Integer, Integer>();
    private final Map<Integer, Integer> channelPans = new HashMap<Integer, Integer>();
    private final Map<Integer, Integer> channelRoutes = new HashMap<Integer, Integer>();
    private final Map<AudioProgram.SampledResource, DecodedSampledResource> decodedSlots =
            new WeakHashMap<AudioProgram.SampledResource, DecodedSampledResource>();
    // Controls affect only the native voice pool. Keep earlier voices separately
    // until their samples have been mixed or frozen for random access.
    private final List<MutableVoice> active = new ArrayList<MutableVoice>(NATIVE_VOICE_COUNT);
    private final List<MutableVoice> voiceBuilders = new ArrayList<MutableVoice>();
    private final int globalSampledLevel;
    private final boolean balanceSamples;
    private int resourceLevel = DEFAULT_RESOURCE_LEVEL;
    private int resourcePan = DEFAULT_RESOURCE_PAN;

    SampledVoiceScheduler(int globalSampledLevel, boolean balanceSamples) {
        this.globalSampledLevel = globalSampledLevel;
        this.balanceSamples = balanceSamples;
    }

    static boolean supports(AudioProgram audio) {
        for (AudioProgram.AudioAction action : audio.executionActions) {
            if (action.kind == AudioProgram.ActionKind.RESOURCE_START && action.cachedSample == null) return false;
        }
        for (AudioProgram.AudioAction action : audio.actions) {
            if (action.sourceKind == AudioProgram.SourceKind.MACHINE_DEPENDENT
                    && action.rendererSupport == AudioProgram.RendererSupport.RECOGNIZED_UNSUPPORTED
                    && action.layeredEffect != AudioProgram.BranchEffect.NO_ACTION) {
                return false;
            }
        }
        return true;
    }

    static void requireSupported(AudioProgram audio) {
        if (!supports(audio)) {
            throw new IllegalArgumentException(
                    "Native program contains sampled-audio execution outside the supported profiles");
        }
    }

    void apply(AudioProgram.AudioAction action, long micros) {
        long frame = AudioPlaybackSource.microsToFrameFloor(micros, AudioPlaybackSource.NATIVE_SAMPLE_RATE);
        if (action.kind == AudioProgram.ActionKind.CHANNEL_ROUTE_RESET) {
            channelRoutes.clear();
        }
        if (action.kind == AudioProgram.ActionKind.RESOURCE_LEVEL && action.value >= 0) {
            resourceLevel = action.value;
            updateLiveVoices(frame, -1);
            return;
        }
        if (action.kind == AudioProgram.ActionKind.RESOURCE_PAN && action.value >= 0) {
            resourcePan = action.value;
            updateLiveVoices(frame, -1);
            return;
        }
        if (action.kind == AudioProgram.ActionKind.CHANNEL_LEVEL
                || action.kind == AudioProgram.ActionKind.CHANNEL_PAN) {
            Map<Integer, Integer> controls = action.kind == AudioProgram.ActionKind.CHANNEL_LEVEL
                    ? channelLevels : channelPans;
            controls.put(Integer.valueOf(action.logicalChannel), Integer.valueOf(action.value));
            updateLiveVoices(frame, action.logicalChannel);
            return;
        }
        if (action.kind == AudioProgram.ActionKind.CHANNEL_ROUTE) {
            channelRoutes.put(
                    Integer.valueOf(action.logicalChannel), Integer.valueOf(action.value));
            for (MutableVoice voice : active) {
                long sourceFrame = frame - voice.startFrame;
                if (voice.followsChannelRoute && voice.logicalChannel == action.logicalChannel
                        && sourceFrame >= 0L && sourceFrame < voice.frameCount) {
                    voice.setRoute((int)sourceFrame, action.value);
                }
            }
            return;
        }
        if (action.kind == AudioProgram.ActionKind.SLOT_ROUTE) {
            for (MutableVoice voice : active) {
                long sourceFrame = frame - voice.startFrame;
                if (!voice.isLegacyNec() && voice.slot == action.slot
                        && sourceFrame >= 0L && sourceFrame < voice.frameCount) {
                    voice.followsChannelRoute = action.followsChannelRoute;
                    voice.setRoute((int)sourceFrame, voice.followsChannelRoute
                            ? valueOrDefault(channelRoutes, voice.logicalChannel, DEFAULT_ROUTE) : DEFAULT_ROUTE);
                }
            }
            return;
        }
        if (stopVoicesForAction(active, action, frame)) return;

        boolean resourceStart = action.kind == AudioProgram.ActionKind.RESOURCE_START;
        boolean slotStart = action.kind == AudioProgram.ActionKind.SLOT_START;
        if (!resourceStart && !slotStart) return;

        DecodedSampledResource decoded = decodedSlots.get(action.cachedSample);
        if (decoded == null) {
            decoded = decodeSampled(action, action.copyEncodedPayload());
            if (action.cachedSample != null) decodedSlots.put(action.cachedSample, decoded);
        }
        int startLevel = action.value >= 0 ? action.value : resourceStart ? 126 : DEFAULT_START_LEVEL;
        int voiceFrameCount = durationLimitedFrameCount(decoded, action.durationMs);
        int startLogicalChannel = action.logicalChannel;
        boolean followsChannelRoute = action.followsChannelRoute;

        int channelLevel = valueOrDefault(
                channelLevels, startLogicalChannel, DEFAULT_CHANNEL_LEVEL);
        int channelPan = valueOrDefault(
                channelPans, startLogicalChannel, DEFAULT_CHANNEL_PAN);
        int route = followsChannelRoute
                ? valueOrDefault(channelRoutes, startLogicalChannel, DEFAULT_ROUTE)
                : DEFAULT_ROUTE;

        int leftGain = MfiAudioMixer.leftVoiceGain(
                resourceLevel, startLevel, channelLevel, globalSampledLevel,
                resourcePan, channelPan);
        int rightGain = MfiAudioMixer.rightVoiceGain(
                resourceLevel, startLevel, channelLevel, globalSampledLevel,
                resourcePan, channelPan);
        double playbackGain = balanceSamples
                ? MfiAudioMixer.mixedSampleGain(decoded, voiceFrameCount, leftGain, rightGain, route)
                : 1.0;
        MutableVoice started = new MutableVoice(
                micros,
                frame,
                decoded,
                voiceFrameCount,
                startLogicalChannel,
                action.slot,
                action.audioType,
                startLevel,
                leftGain,
                rightGain,
                route,
                followsChannelRoute,
                playbackGain);
        allocate(active, started);
        voiceBuilders.add(started);
    }

    List<AudioPlaybackSource.Voice> freeze() {
        List<AudioPlaybackSource.Voice> voices = new ArrayList<AudioPlaybackSource.Voice>(voiceBuilders.size());
        for (MutableVoice voice : voiceBuilders) voices.add(voice.freeze());
        return voices;
    }

    void discardBefore(long frame) {
        voiceBuilders.removeIf(voice -> voice.startFrame < frame && voice.frameCount <= frame - voice.startFrame);
    }

    void mix(MfiAudioMixer.Buses buses, long start, long end, long firstVoiceMicros) {
        for (MutableVoice voice : voiceBuilders) {
            if (voice.startMicros < firstVoiceMicros) continue;
            long overlapStart = Math.max(start, voice.startFrame);
            long overlapEnd = Math.min(end, AudioPlaybackSource.safeAdd(voice.startFrame, voice.frameCount));
            if (overlapStart >= overlapEnd) continue;
            AudioPlaybackSource.mixSampled(buses, voice.resource, voice.gainSegments, voice.playbackGain,
                    (int)(overlapStart - voice.startFrame), (int)(overlapStart - start),
                    (int)(overlapEnd - overlapStart));
        }
    }

    private static DecodedSampledResource decodeSampled(
            AudioProgram.AudioAction action, byte[] encoded) {
        int rate = action.sampleRate;
        int bits = action.codedBits;
        int channels = action.channelCount;
        switch (action.audioType) {
            case NEC_LEGACY_ADPCM: return LegacyNecAdpcmDecoder.decode(encoded, rate);
            case MFI_8000: return Mfi8000Decoder.decode(encoded, rate, bits, channels);
            case MFI_8001: return Mfi8001Decoder.decode(encoded, rate, bits, channels);
            case MFI_8002: return Mfi8002Decoder.decode(encoded, rate, bits, channels);
            case MFI_8003: return Mfi8003Decoder.decode(encoded, rate, bits, channels);
            default: throw new IllegalArgumentException("resolved sampled voice has unsupported audio type");
        }
    }

    private void updateLiveVoices(long controlFrame, int logicalChannel) {
        for (MutableVoice voice : active) {
            if (logicalChannel >= 0 && voice.logicalChannel != logicalChannel) continue;
            long sourceFrame = controlFrame - voice.startFrame;
            if (sourceFrame < 0L || sourceFrame >= voice.frameCount) continue;
            int channelLevel = valueOrDefault(
                    channelLevels, voice.logicalChannel, DEFAULT_CHANNEL_LEVEL);
            int channelPan = valueOrDefault(
                    channelPans, voice.logicalChannel, DEFAULT_CHANNEL_PAN);
            int leftGain = MfiAudioMixer.leftVoiceGain(
                    resourceLevel, voice.startLevel, channelLevel, globalSampledLevel,
                    resourcePan, channelPan);
            int rightGain = MfiAudioMixer.rightVoiceGain(
                    resourceLevel, voice.startLevel, channelLevel, globalSampledLevel,
                    resourcePan, channelPan);
            voice.addGainSegment((int)sourceFrame, leftGain, rightGain);
        }
    }

    static boolean stopVoicesForAction(
            List<? extends VoiceLifetime> voices,
            AudioProgram.AudioAction action,
            long stopFrame) {
        boolean resourceStop = action.kind == AudioProgram.ActionKind.RESOURCE_STOP;
        boolean slotRelease = action.kind == AudioProgram.ActionKind.SLOT_RELEASE;
        boolean slotStop = action.kind == AudioProgram.ActionKind.SLOT_STOP;
        boolean reset = action.kind == AudioProgram.ActionKind.CHANNEL_ROUTE_RESET;
        if (!resourceStop && !slotRelease && !slotStop && !reset) return false;

        boolean legacyStop = action.audioType == AudioProgram.AudioType.NEC_LEGACY_ADPCM;
        for (VoiceLifetime voice : voices) {
            if (reset || (slotRelease && !voice.isLegacyNec() && voice.slot == action.slot)) {
                voice.stopAt(stopFrame);
            } else if ((slotStop || resourceStop)
                    && voice.isLegacyNec() == legacyStop
                    && voice.slot == action.slot
                    && voice.logicalChannel == action.logicalChannel) {
                voice.stopAt(stopFrame);
            }
        }
        return true;
    }

    static <V extends VoiceLifetime> void allocate(List<V> active, V started) {
        // Starts arrive in time order. Retired voices end no later than this start,
        // so they cannot extend the duration estimated from the remaining pool.
        active.removeIf(voice -> !voice.isAllocatedAt(started.startFrame));
        if (active.size() == NATIVE_VOICE_COUNT) active.remove(0).stopAt(started.startFrame);
        active.add(started);
    }

    private static int durationLimitedFrameCount(DecodedSampledResource decoded, long durationMs) {
        return (int)durationLimitedFrameCount((long)decoded.getFrameCount(), durationMs);
    }

    static long durationLimitedFrameCount(long decodedFrames, long durationMs) {
        if (durationMs < 0L) return decodedFrames;
        long durationFrames = AudioPlaybackSource.safeMultiply(
                durationMs, AudioPlaybackSource.NATIVE_SAMPLE_RATE / 1000L);
        // The native mixer emits the first frame before checking the voice end.
        return Math.min(decodedFrames, Math.max(1L, durationFrames));
    }

    static class VoiceLifetime {
        final long startFrame;
        long frameCount;
        final int logicalChannel;
        final int slot;
        final AudioProgram.AudioType audioType;
        boolean explicitlyStopped;

        VoiceLifetime(
                long startFrame,
                long frameCount,
                int logicalChannel,
                int slot,
                AudioProgram.AudioType audioType) {
            this.startFrame = startFrame;
            this.frameCount = frameCount;
            this.logicalChannel = logicalChannel;
            this.slot = slot;
            this.audioType = audioType;
        }

        boolean isLegacyNec() {
            return audioType == AudioProgram.AudioType.NEC_LEGACY_ADPCM;
        }

        void stopAt(long stopFrame) {
            explicitlyStopped = true;
            long sourceFrame = stopFrame - startFrame;
            if (sourceFrame >= 0L && sourceFrame < frameCount) frameCount = sourceFrame;
        }

        boolean isAllocatedAt(long frame) {
            if (explicitlyStopped || frame < startFrame) return false;
            if (frame == startFrame) return true;
            return frame - startFrame < frameCount;
        }
    }

    private static final class MutableVoice extends VoiceLifetime {
        final long startMicros;
        final DecodedSampledResource resource;
        final int startLevel;
        final double playbackGain;
        boolean followsChannelRoute;
        int route;
        final List<AudioPlaybackSource.GainSegment> gainSegments =
                new ArrayList<AudioPlaybackSource.GainSegment>();

        MutableVoice(
                long startMicros,
                long startFrame,
                DecodedSampledResource resource,
                int frameCount,
                int logicalChannel,
                int slot,
                AudioProgram.AudioType audioType,
                int startLevel,
                int leftGain,
                int rightGain,
                int route,
                boolean followsChannelRoute,
                double playbackGain) {
            super(startFrame, frameCount, logicalChannel, slot, audioType);
            this.startMicros = startMicros;
            this.resource = resource;
            this.startLevel = startLevel;
            this.route = route;
            this.followsChannelRoute = followsChannelRoute;
            this.playbackGain = playbackGain;
            addGainSegment(0, leftGain, rightGain);
        }

        void addGainSegment(int sourceFrame, int leftGain, int rightGain) {
            int last = gainSegments.size() - 1;
            if (last >= 0 && gainSegments.get(last).sourceFrame == sourceFrame) {
                gainSegments.set(last, new AudioPlaybackSource.GainSegment(
                        sourceFrame, leftGain, rightGain, route));
            } else {
                gainSegments.add(new AudioPlaybackSource.GainSegment(
                        sourceFrame, leftGain, rightGain, route));
            }
        }

        void setRoute(int sourceFrame, int route) {
            AudioPlaybackSource.GainSegment current = gainSegments.get(gainSegments.size() - 1);
            if (current.route == route) return;
            this.route = route;
            addGainSegment(sourceFrame, current.leftGain, current.rightGain);
        }

        AudioPlaybackSource.Voice freeze() {
            return new AudioPlaybackSource.SampledVoice(
                    startMicros, startFrame, resource, (int)frameCount, gainSegments, playbackGain);
        }
    }

    private static int valueOrDefault(Map<Integer, Integer> values, int key, int defaultValue) {
        Integer value = values.get(Integer.valueOf(key));
        return value == null ? defaultValue : value.intValue();
    }
}
