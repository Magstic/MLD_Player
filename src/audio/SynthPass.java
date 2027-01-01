package audio;

import java.util.Set;

import mld.semantic.NativeProgram;

/** One independent pass of a block-based synthesizer on the PCM timeline. */
interface SynthPass {
    interface Plan {
        long endFrameAt(long shiftMicros);
        SynthPass startPass(long shiftMicros);
    }

    interface Loop {
        SynthPass start(boolean notesOnly);
    }

    void addEvents(NativeProgram program, long startMicros, int lastRawTick);
    void collectNoteOrders(long endFrame, Set<Integer> orders);
    boolean canContinue(long start, long firstVoiceMicros);
    void mix(MfiAudioMixer.Buses buses, long start, long end, long firstVoiceMicros);
}
