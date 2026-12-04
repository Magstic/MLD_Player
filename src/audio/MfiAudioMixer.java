package audio;

/**
 * Integer gain and pan stage reconstructed from the official DoJa SDK
 * MFiAudio.dll.
 *
 * The lookup tables below are ported verbatim from the verified MldEngine copy
 * reconstructed from the SDK DLL. Volume controls are not linear: each 0..127 value is mapped through the official
 * squared gain table, then the four stages are multiplied with a >>16 after
 * every stage. Pan uses the DLL's 128-entry equal-power table.
 */
public final class MfiAudioMixer {
    private static final int[] GAIN = {
        0, 4, 16, 36, 65, 101, 146, 199,
        260, 329, 406, 491, 585, 686, 796, 914,
        1040, 1174, 1316, 1466, 1625, 1791, 1966, 2149,
        2340, 2539, 2746, 2962, 3185, 3417, 3656, 3904,
        4160, 4424, 4697, 4977, 5265, 5562, 5867, 6180,
        6501, 6830, 7167, 7512, 7866, 8227, 8597, 8975,
        9361, 9755, 10157, 10568, 10986, 11413, 11848, 12291,
        12742, 13201, 13668, 14143, 14627, 15119, 15618, 16126,
        16642, 17166, 17699, 18239, 18788, 19344, 19909, 20482,
        21063, 21652, 22249, 22855, 23468, 24090, 24720, 25358,
        26004, 26658, 27320, 27991, 28669, 29356, 30051, 30754,
        31465, 32184, 32911, 33647, 34390, 35142, 35902, 36670,
        37446, 38230, 39022, 39823, 40631, 41448, 42273, 43106,
        43947, 44796, 45653, 46519, 47392, 48274, 49164, 50062,
        50968, 51882, 52805, 53735, 54674, 55620, 56575, 57538,
        58509, 59488, 60476, 61471, 62475, 63487, 64507, 65535
    };

    private static final int[] RIGHT_PAN = {
        65535, 65529, 65514, 65489, 65454, 65409, 65354, 65289,
        65214, 65129, 65034, 64929, 64814, 64689, 64554, 64410,
        64255, 64091, 63917, 63733, 63540, 63336, 63123, 62901,
        62668, 62426, 62175, 61914, 61644, 61364, 61075, 60776,
        60468, 60151, 59825, 59489, 59145, 58791, 58428, 58057,
        57676, 57287, 56889, 56482, 56067, 55643, 55211, 54770,
        54320, 53863, 53397, 52923, 52441, 51951, 51453, 50947,
        50433, 49912, 49383, 48846, 48302, 47750, 47191, 46625,
        46052, 45472, 44885, 44291, 43690, 43083, 42469, 41848,
        41221, 40588, 39948, 39303, 38651, 37994, 37330, 36661,
        35986, 35306, 34621, 33930, 33234, 32533, 31827, 31116,
        30400, 29680, 28955, 28225, 27492, 26754, 26012, 25266,
        24516, 23762, 23005, 22244, 21480, 20713, 19942, 19169,
        18392, 17613, 16831, 16046, 15259, 14469, 13678, 12884,
        12088, 11291, 10492, 9691, 8888, 8085, 7280, 6473,
        5666, 4858, 4050, 3240, 2431, 1620, 810, 0
    };

    private MfiAudioMixer() {}

    public static int combinedGain(
            int resourceLevel, int startLevel, int logicalChannelLevel, int globalSampledLevel) {
        int gain = GAIN[clamp7(resourceLevel)];
        gain = multiplyQ16(gain, GAIN[clamp7(startLevel)]);
        gain = multiplyQ16(gain, GAIN[clamp7(logicalChannelLevel)]);
        gain = multiplyQ16(gain, GAIN[clamp7(globalSampledLevel)]);
        return gain;
    }

    /** Active sampled pan is resource-wide pan + logical-channel pan - 64. */
    public static int combinedPan(int resourcePan, int logicalChannelPan) {
        return clamp(clamp7(resourcePan) + clamp7(logicalChannelPan) - 64, 0, 127);
    }

    public static int rightPanCoefficient(int pan) {
        return RIGHT_PAN[clamp7(pan)];
    }

    public static int leftPanCoefficient(int pan) {
        pan = clamp7(pan);
        if (pan == 0) return 0;
        return RIGHT_PAN[128 - pan];
    }

    public static int leftVoiceGain(
            int resourceLevel, int startLevel, int logicalChannelLevel, int globalSampledLevel,
            int resourcePan, int logicalChannelPan) {
        int total = combinedGain(resourceLevel, startLevel, logicalChannelLevel, globalSampledLevel);
        return multiplyQ16(total, leftPanCoefficient(combinedPan(resourcePan, logicalChannelPan)));
    }

    public static int rightVoiceGain(
            int resourceLevel, int startLevel, int logicalChannelLevel, int globalSampledLevel,
            int resourcePan, int logicalChannelPan) {
        int total = combinedGain(resourceLevel, startLevel, logicalChannelLevel, globalSampledLevel);
        return multiplyQ16(total, rightPanCoefficient(combinedPan(resourcePan, logicalChannelPan)));
    }

    /** Applies the final sampled-voice channel gain using legacy signed-int64 >> 15 arithmetic. */
    public static int applyVoiceGain(int sample, int gain) {
        return (int)(((long)sample * (long)gain) >> 15);
    }

    private static final float AUX_GAIN = 0x1.6a09e6p-1f;
    private static final int FULL_SCALE_BUS = 32768 << 6;
    private static final int MIXED_SAMPLE_PEAK_THRESHOLD = FULL_SCALE_BUS / 16;

    /**
     * Playback headroom for a sample sharing the mix with melody. Above the peak
     * threshold, halve the excess in dB when the melody envelope is fully active.
     */
    static double mixedSampleGain(DecodedSampledResource resource, int frames,
            int leftGain, int rightGain, int route) {
        long peak = 0;
        for (int frame = 0; frame < frames; frame++) {
            long left = applyVoiceGain(resource.leftAt(frame), leftGain);
            long right = applyVoiceGain(resource.rightAt(frame), rightGain);
            long magnitude = route == 0 ? Math.max(Math.abs(left), Math.abs(right)) : Math.abs(left + right);
            peak = Math.max(peak, magnitude);
        }
        double outputPeak = route == 0 ? peak : peak * (double)AUX_GAIN;
        return outputPeak <= MIXED_SAMPLE_PEAK_THRESHOLD ? 1.0 : Math.sqrt(MIXED_SAMPLE_PEAK_THRESHOLD / outputPeak);
    }

    /** Per-route accumulators for one render window and the ordinary SoundLib output. */
    static final class Buses {
        private final int[] left;
        private final int[] right;
        private final int[][] auxiliary = new int[Auxiliary3dTimeline.SOURCE_COUNT][];
        private boolean hasAuxiliary;
        private Auxiliary3dTimeline.Gains[][] spatial;
        private int spatialFrameOffset;
        private float[] sampleActivity;

        Buses(int frames) {
            left = new int[frames];
            right = new int[frames];
        }

        void balanceSamples(MelodyActivity melody, long startFrame, long passMicros, int passes) {
            if (melody != null) sampleActivity = melody.forFrames(startFrame, left.length, passMicros, passes);
        }

        void addSampled(int frame, int route, int mixedLeft, int mixedRight, double playbackGain) {
            if (sampleActivity != null && playbackGain < 1.0) {
                double gain = 1.0 - sampleActivity[frame] * (1.0 - playbackGain);
                mixedLeft = (int)Math.round(mixedLeft * gain);
                mixedRight = (int)Math.round(mixedRight * gain);
            }
            add(frame, route, mixedLeft, mixedRight);
        }

        void positionAuxiliary(Auxiliary3dTimeline timeline, long firstFrame, long seekMicros) {
            if (!hasAuxiliary) return;
            int blockSize = Auxiliary3dTimeline.BLOCK_FRAMES;
            spatialFrameOffset = (int)(firstFrame % blockSize);
            int blocks = (int)((spatialFrameOffset + (long)left.length - 1L) / blockSize) + 1;
            spatial = new Auxiliary3dTimeline.Gains[blocks][auxiliary.length];
            long firstBlock = firstFrame / blockSize;
            for (int i = 0; i < blocks; i++) {
                timeline.gainsAt(firstBlock + i, seekMicros, spatial[i]);
            }
        }

        void add(int frame, int route, int mixedLeft, int mixedRight) {
            if (route == 0) {
                left[frame] += mixedLeft;
                right[frame] += mixedRight;
                return;
            }
            int index = route - 2;
            if (auxiliary[index] == null) {
                auxiliary[index] = new int[left.length];
                hasAuxiliary = true;
            }
            // Addition wraps before the route is exported, so L+R can share one accumulator.
            auxiliary[index][frame] += mixedLeft + mixedRight;
        }

        strictfp int pcmFrame(int frame) {
            int leftBus = left[frame] << 2;
            int rightBus = right[frame] << 2;
            if (!hasAuxiliary) return pack(leftBus, rightBus);

            Auxiliary3dTimeline.Gains[] positions = spatial == null ? null
                    : spatial[(spatialFrameOffset + frame) / Auxiliary3dTimeline.BLOCK_FRAMES];
            double l = leftBus;
            float r = rightBus;
            // The native loop is unrolled by four buses. Match its binary32 spills.
            for (int bus = 0; bus < auxiliary.length; bus += 4) {
                double a = contribution(bus, frame, positions);
                double b = contribution(bus + 1, frame, positions);
                double c = contribution(bus + 2, frame, positions);
                double d = contribution(bus + 3, frame, positions);
                float leftAfterB = (float)((l + a) + b);
                double rightAfterB = ((double)r + (float)a) + b;
                l = (double)(float)(leftAfterB + c) + d;
                r = (float)((double)(float)(rightAfterB + c) + (float)d);
            }
            int mixed = pack((int)(long)l, (int)(long)r);
            if (positions == null) return mixed;
            double mixedLeft = (short)mixed;
            double mixedRight = (short)(mixed >>> 16);
            for (int bus = 0; bus < positions.length; bus++) {
                Auxiliary3dTimeline.Gains position = positions[bus];
                if (position == null || auxiliary[bus] == null) continue;
                int mono = clamp((auxiliary[bus][frame] << 2) >> 8, -32767, 32767);
                mixedLeft += mono * position.left;
                mixedRight += mono * position.right;
            }
            return packSamples((int)mixedLeft, (int)mixedRight);
        }

        private strictfp double contribution(int bus, int frame, Auxiliary3dTimeline.Gains[] positions) {
            return auxiliary[bus] == null || (positions != null && positions[bus] != null)
                    ? 0.0 : (auxiliary[bus][frame] << 2) * (double)AUX_GAIN;
        }

        private static int pack(int leftBus, int rightBus) {
            return packSamples(leftBus >> 8, rightBus >> 8);
        }

        private static int packSamples(int left, int right) {
            int l = clamp(left, -32767, 32767);
            int r = clamp(right, -32767, 32767);
            return (l & 0xFFFF) | (r << 16);
        }
    }

    private static int multiplyQ16(int left, int right) {
        return (int)(((long)left * (long)right) >> 16);
    }

    private static int clamp7(int value) {
        return clamp(value, 0, 127);
    }

    private static int clamp(int value, int min, int max) {
        return value < min ? min : (value > max ? max : value);
    }
}
