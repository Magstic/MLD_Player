package midi;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

/** Immutable host MIDI projection of a native MLD program. */
public final class MidiPlan {
    public static final int MIDI_PPQ = 1920;

    public final List<TempoPoint> tempoPoints;
    public final LoopInfo loopInfo;
    public final List<CompiledNote> notes;
    public final List<MappedControlEvent> mappedControls;
    public final long totalMidiTicks;
    public final List<String> warnings;
    private final int[] outputChannels;

    public MidiPlan(
            List<TempoPoint> tempoPoints,
            LoopInfo loopInfo,
            int[] outputChannels,
            List<CompiledNote> notes,
            List<MappedControlEvent> mappedControls,
            long totalMidiTicks,
            List<String> warnings) {
        this.tempoPoints = immutableCopy(tempoPoints);
        this.loopInfo = loopInfo;
        this.outputChannels = Arrays.copyOf(outputChannels, outputChannels.length);
        this.notes = immutableCopy(notes);
        this.mappedControls = immutableCopy(mappedControls);
        this.totalMidiTicks = Math.max(0L, totalMidiTicks);
        this.warnings = immutableCopy(warnings);
    }

    public boolean hasLoopRange() {
        return loopInfo != null
                && loopInfo.hasLoop
                && loopInfo.loopStartMidiTick >= 0L
                && loopInfo.loopEndMidiTick > loopInfo.loopStartMidiTick;
    }

    /** Duration through the first playback pass, including the intro of a loop. */
    public long durationMicros() {
        if (tempoPoints.isEmpty()) return 0L;
        long endTick = Math.max(1L, hasLoopRange() ? loopInfo.loopEndMidiTick : totalMidiTicks);
        long previousTick = 0L;
        long micros = 0L;
        long remainder = 0L;
        int mpqn = tempoPoints.get(0).mpqn;
        try {
            for (int index = 0; previousTick < endTick; index++) {
                TempoPoint next = index < tempoPoints.size() ? tempoPoints.get(index) : null;
                long nextTick = next == null ? endTick : Math.min(endTick, Math.max(previousTick, next.midiTick));
                long ticks = nextTick - previousTick;
                // Carry fractional microseconds across tempo changes.
                long scaledRemainder = (ticks % MIDI_PPQ) * mpqn + remainder;
                long wholeMicros = Math.multiplyExact(ticks / MIDI_PPQ, (long) mpqn);
                micros = Math.addExact(Math.addExact(micros, wholeMicros), scaledRemainder / MIDI_PPQ);
                remainder = scaledRemainder % MIDI_PPQ;
                previousTick = nextTick;
                if (next != null) mpqn = next.mpqn;
            }
            return micros;
        } catch (ArithmeticException overflow) {
            return Long.MAX_VALUE;
        }
    }

    private static <T> List<T> immutableCopy(List<T> source) {
        return Collections.unmodifiableList(new ArrayList<T>(source));
    }

    int[] copyOutputChannels() {
        return Arrays.copyOf(outputChannels, outputChannels.length);
    }

    public static final class TempoPoint {
        public final int rawTick;
        public final long midiTick;
        public final int timebase;
        public final int tempo;
        public final int mpqn;
        public final boolean synthetic;

        public TempoPoint(int rawTick, long midiTick, int timebase, int tempo, int mpqn, boolean synthetic) {
            this.rawTick = rawTick;
            this.midiTick = midiTick;
            this.timebase = timebase;
            this.tempo = tempo;
            this.mpqn = mpqn;
            this.synthetic = synthetic;
        }
    }

    /** Host transport metadata for one proven native infinite execution cycle. */
    public static final class LoopInfo {
        public final boolean hasLoop;
        public final long loopStartMidiTick;
        public final long loopEndMidiTick;
        public LoopInfo(boolean hasLoop, long loopStartMidiTick, long loopEndMidiTick) {
            this.hasLoop = hasLoop;
            this.loopStartMidiTick = loopStartMidiTick;
            this.loopEndMidiTick = loopEndMidiTick;
        }
    }

    public static final class CompiledNote {
        public final int sourceTrack;
        public final int sourceVoice;
        public final int logicalChannel;
        public final int midiChannel;
        public final int midiTrackIndex;
        public final int midiNote;
        public final int velocity;
        public final int rawStartTick;
        public final int rawEndTick;
        public final long midiStartTick;
        public final long midiEndTick;
        public final int startOrder;
        public final int endOrder;

        public CompiledNote(
                int sourceTrack,
                int sourceVoice,
                int logicalChannel,
                int midiChannel,
                int midiTrackIndex,
                int midiNote,
                int velocity,
                int rawStartTick,
                int rawEndTick,
                long midiStartTick,
                long midiEndTick,
                int startOrder,
                int endOrder) {
            this.sourceTrack = sourceTrack;
            this.sourceVoice = sourceVoice;
            this.logicalChannel = logicalChannel;
            this.midiChannel = midiChannel;
            this.midiTrackIndex = midiTrackIndex;
            this.midiNote = midiNote;
            this.velocity = velocity;
            this.rawStartTick = rawStartTick;
            this.rawEndTick = rawEndTick;
            this.midiStartTick = midiStartTick;
            this.midiEndTick = midiEndTick;
            this.startOrder = startOrder;
            this.endOrder = endOrder;
        }
    }

    public static final class MappedControlEvent {
        public final int sourceTrack;
        public final int sourceCommand;
        public final String sourceName;
        public final int rawTick;
        public final int midiChannel;
        public final int logicalChannel;
        public final int midiTrackIndex;
        public final long midiTick;
        public final int status;
        public final int data1;
        public final int data2;
        public final int patchWord;
        public final int rawPatchWord;
        public final String patchSource;
        public final int nativeMode;
        public final int nativeBank;
        public final int nativeProgram;
        public final int nativeKind;
        public final int nativeSub;
        public final int nativeValue;
        public final String hostMapping;
        public final boolean hostMappingProxy;
        public final int sourceOrder;
        public final int order;

        /** Primed segment controls execute before source events. */
        public int executionOrder() {
            return order < 0 ? Integer.MIN_VALUE : sourceOrder;
        }

        /** Copies provenance while changing the output fields used by plan transformations. */
        MappedControlEvent(
                MappedControlEvent source,
                int midiChannel,
                int midiTrackIndex,
                long midiTick,
                int data2,
                String sourceName,
                int order) {
            this(
                    source.sourceTrack, source.sourceCommand, sourceName, source.rawTick,
                    midiChannel, source.logicalChannel, midiTrackIndex, midiTick,
                    source.status, source.data1, data2, source.patchWord, source.rawPatchWord,
                    source.patchSource, source.nativeMode, source.nativeBank,
                    source.nativeProgram, source.nativeKind, source.nativeSub, source.nativeValue,
                    source.hostMapping, source.hostMappingProxy, source.sourceOrder, order);
        }

        public MappedControlEvent(
                int sourceTrack,
                int sourceCommand,
                String sourceName,
                int rawTick,
                int midiChannel,
                int logicalChannel,
                int midiTrackIndex,
                long midiTick,
                int status,
                int data1,
                int data2,
                int patchWord,
                int rawPatchWord,
                String patchSource,
                int nativeMode,
                int nativeBank,
                int nativeProgram,
                int nativeKind,
                int nativeSub,
                int nativeValue,
                String hostMapping,
                boolean hostMappingProxy,
                int sourceOrder,
                int order) {
            this.sourceTrack = sourceTrack;
            this.sourceCommand = sourceCommand;
            this.sourceName = sourceName;
            this.rawTick = rawTick;
            this.midiChannel = midiChannel;
            this.logicalChannel = logicalChannel;
            this.midiTrackIndex = midiTrackIndex;
            this.midiTick = midiTick;
            this.status = status;
            this.data1 = data1;
            this.data2 = data2;
            this.patchWord = patchWord;
            this.rawPatchWord = rawPatchWord;
            this.patchSource = patchSource;
            this.nativeMode = nativeMode;
            this.nativeBank = nativeBank;
            this.nativeProgram = nativeProgram;
            this.nativeKind = nativeKind;
            this.nativeSub = nativeSub;
            this.nativeValue = nativeValue;
            this.hostMapping = hostMapping;
            this.hostMappingProxy = hostMappingProxy;
            this.sourceOrder = sourceOrder;
            this.order = order;
        }
    }
}
