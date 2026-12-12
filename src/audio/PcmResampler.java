package audio;

import java.util.Arrays;

/** Windowed-sinc conversion for explicit host output rates, independent of the native mixer. */
public final class PcmResampler {
    private static final int RADIUS = 16;
    private static final int TAPS = 2 * RADIUS;
    private static final int MAX_PHASES = 1024;
    private static final double NYQUIST_GUARD = 0.94;

    private PcmResampler() {}

    public static StereoPcm resampleStereo(StereoPcm input, int outputRate) {
        if (outputRate <= 0) throw new IllegalArgumentException("outputRate <= 0");
        int inputRate = input.getSampleRate();
        if (outputRate == inputRate) return input;

        int frames = input.getFrameCount();
        long length = ((long) frames * outputRate + inputRate - 1L) / inputRate;
        if (length > Integer.MAX_VALUE / 2) throw new IllegalArgumentException("resampled PCM is too large");
        short[] output = new short[(int) length * 2];
        double cutoff = 0.5 * Math.min(1.0, (double) outputRate / inputRate) * NYQUIST_GUARD;

        // The offset within a source frame repeats periodically. Reuse weights only
        // for an exact match, so floating-point roundoff never changes a sample.
        int period = outputRate / gcd(inputRate, outputRate);
        int slots = period <= MAX_PHASES ? Math.min(period, (int) length) : 1;
        double[] offsets = new double[slots];
        Arrays.fill(offsets, -1.0);
        double[][] weights = new double[slots][TAPS];
        for (int out = 0; out < length; out++) {
            double position = (out + 0.5) * inputRate / outputRate - 0.5;
            int center = (int) Math.floor(position);
            int first = center - RADIUS + 1;
            int slot = out % slots;
            double[] taps = weights[slot];
            if (offsets[slot] != position - center) {
                offsets[slot] = position - center;
                for (int i = 0; i < TAPS; i++) taps[i] = kernel(position - (first + i), cutoff);
            }

            // Both channels use the same source window, including at truncated edges.
            double left = 0.0;
            double right = 0.0;
            double sum = 0.0;
            int end = Math.min(TAPS, frames - first);
            for (int i = Math.max(0, -first); i < end; i++) {
                int sample = (first + i) * 2;
                left += input.sampleAt(sample) * taps[i];
                right += input.sampleAt(sample + 1) * taps[i];
                sum += taps[i];
            }
            if (Math.abs(sum) < 1.0e-12) {
                int nearest = clamp((int) Math.floor(position + 0.5), 0, frames - 1);
                output[2 * out] = input.sampleAt(2 * nearest);
                output[2 * out + 1] = input.sampleAt(2 * nearest + 1);
            } else {
                output[2 * out] = (short) clamp((int) Math.round(left / sum), -32768, 32767);
                output[2 * out + 1] = (short) clamp((int) Math.round(right / sum), -32768, 32767);
            }
        }
        return StereoPcm.takeOwnership(outputRate, output);
    }

    private static int gcd(int a, int b) {
        while (b != 0) {
            int rest = a % b;
            a = b;
            b = rest;
        }
        return a;
    }

    private static double kernel(double distance, double cutoff) {
        double absolute = Math.abs(distance);
        if (absolute >= RADIUS) return 0.0;

        double ideal;
        if (absolute < 1.0e-12) ideal = 2.0 * cutoff;
        else ideal = Math.sin(2.0 * Math.PI * cutoff * distance) / (Math.PI * distance);

        double phase = Math.PI * distance / RADIUS;
        double window = 0.42 + 0.5 * Math.cos(phase) + 0.08 * Math.cos(2.0 * phase);
        return ideal * window;
    }

    private static int clamp(int value, int min, int max) {
        return value < min ? min : (value > max ? max : value);
    }
}
