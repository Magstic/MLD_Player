package audio;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;
import java.util.function.IntToLongFunction;

import mld.semantic.MelodyProgram;

/** Smooth sample attenuation keyed by the score's melody note gates. */
final class MelodyActivity {
    private static final long ATTACK_MICROS = 8000;
    private static final long RELEASE_MICROS = 100000;
    private static final int MINIMUM_PERCUSSION_VELOCITY = 2;

    private final List<Transition> transitions = new ArrayList<Transition>();
    private int activeNotes;

    void append(List<MelodyProgram.NoteAction> notes, int endTick, IntToLongFunction microsAtTick) {
        Map<Long, Integer> changes = new TreeMap<Long, Integer>();
        for (MelodyProgram.NoteAction note : notes) {
            if (note.rawTick > endTick) continue;
            // Some sampled tracks carry near-silent drum hits for timing.
            if (note.channel.percussion && note.velocity <= MINIMUM_PERCUSSION_VELOCITY) continue;
            changes.merge(microsAtTick.applyAsLong(note.rawTick), note.noteOn ? 1 : -1, Integer::sum);
        }
        for (Map.Entry<Long, Integer> change : changes.entrySet()) {
            boolean wasActive = activeNotes > 0;
            activeNotes = Math.max(0, activeNotes + change.getValue());
            boolean active = activeNotes > 0;
            if (active == wasActive) continue;
            long micros = change.getKey();
            double amount = transitions.isEmpty() ? 0.0
                    : transitions.get(transitions.size() - 1).amountAt(micros);
            transitions.add(new Transition(micros, amount, active));
        }
    }

    boolean isEmpty() {
        return transitions.isEmpty();
    }

    void discardBefore(long micros) {
        int keep = transitionAt(micros);
        if (keep > 0) transitions.subList(0, keep).clear();
    }

    float[] forFrames(long startFrame, int frames, long passMicros, int passes) {
        if (isEmpty()) return null;
        float[] amounts = new float[frames];
        double endingAmount = passes == 1 ? 0.0 : amountAt(passMicros);
        for (int i = 0; i < frames; i++) {
            long micros = AudioPlaybackSource.frameToMicrosCeil(startFrame + i, AudioPlaybackSource.NATIVE_SAMPLE_RATE);
            long pass = passes == 1 ? 0L : micros / passMicros;
            if (passes > 0) pass = Math.min(pass, passes - 1L);
            long localMicros = micros - pass * passMicros;
            double amount = amountAt(localMicros);
            if (pass > 0) {
                amount = Math.max(amount, endingAmount - (double)localMicros / RELEASE_MICROS);
            }
            amounts[i] = (float)amount;
        }
        return amounts;
    }

    private double amountAt(long micros) {
        int index = transitionAt(micros);
        return index < 0 ? 0.0 : transitions.get(index).amountAt(micros);
    }

    private int transitionAt(long micros) {
        int low = 0;
        int high = transitions.size();
        while (low < high) {
            int middle = (low + high) >>> 1;
            if (transitions.get(middle).micros <= micros) low = middle + 1;
            else high = middle;
        }
        return low - 1;
    }

    private static final class Transition {
        final long micros;
        final double amount;
        final boolean active;

        Transition(long micros, double amount, boolean active) {
            this.micros = micros;
            this.amount = amount;
            this.active = active;
        }

        double amountAt(long time) {
            long elapsed = time - micros;
            return active ? Math.min(1.0, amount + (double)elapsed / ATTACK_MICROS)
                    : Math.max(0.0, amount - (double)elapsed / RELEASE_MICROS);
        }
    }
}
