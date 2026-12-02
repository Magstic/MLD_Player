package audio;

/** Predictor arithmetic common to the MFiAudio four-bit ADPCM decoders. */
final class MfiAdpcmState {
    private static final int[] STEP_FACTOR = {230, 230, 230, 230, 307, 409, 512, 614};

    private int predictor;
    private int step = 127;

    short decode(int code) {
        predictor = updatePredictor(predictor, step, code);
        step = Math.max(127, Math.min(24576, (step * STEP_FACTOR[code & 7]) >> 8));
        return (short)predictor;
    }

    int encode(short sample) {
        int code = nearestCode(sample, predictor, step);
        decode(code);
        return code;
    }

    static int nearestCode(short sample, int predictor, int step) {
        int best = 0;
        int bestError = Integer.MAX_VALUE;
        for (int code = 0; code < 16; code++) {
            int error = Math.abs(sample - updatePredictor(predictor, step, code));
            if (error < bestError) {
                bestError = error;
                best = code;
            }
        }
        return best;
    }

    static int updatePredictor(int predictor, int step, int code) {
        int delta = step >> 3;
        if ((code & 4) != 0) delta += step;
        if ((code & 2) != 0) delta += step >> 1;
        if ((code & 1) != 0) delta += step >> 2;
        int next = predictor + ((code & 8) == 0 ? delta : -delta);
        return Math.max(-32768, Math.min(32767, next));
    }
}
