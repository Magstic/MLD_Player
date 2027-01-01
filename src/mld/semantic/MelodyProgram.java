package mld.semantic;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

/**
 * Immutable native ordinary-track semantic result.
 */
public final class MelodyProgram {
    public final List<NativeNote> notes;
    public final List<NoteAction> noteActions;
    public final List<GateSchedule> gateSchedules;
    public final List<NativeControl> controls;
    public final List<UnmappedControl> unmappedControls;
    public final List<MachineSynthCommand> machineSynthCommands;
    private final int[] finalVoiceMap;

    MelodyProgram(
            List<NativeNote> notes,
            List<NoteAction> noteActions,
            List<GateSchedule> gateSchedules,
            List<NativeControl> controls,
            List<UnmappedControl> unmappedControls,
            List<MachineSynthCommand> machineSynthCommands,
            int[] finalVoiceMap) {
        this.notes = immutable(notes);
        this.noteActions = immutable(noteActions);
        this.gateSchedules = immutable(gateSchedules);
        this.controls = immutable(controls);
        this.unmappedControls = immutable(unmappedControls);
        this.machineSynthCommands = immutable(machineSynthCommands);
        this.finalVoiceMap = Arrays.copyOf(finalVoiceMap, finalVoiceMap.length);
    }

    /** The patch last applied to the sound source. A melodic E1 can leave a bank change pending. */
    public static final class NativePatchState {
        public final int kind;
        public final int sub;
        public final int value;

        NativePatchState(int kind, int sub, int value) {
            this.kind = kind;
            this.sub = sub;
            this.value = value;
        }
    }

    /** Immediate native note transition used by the live semantic transport. */
    public static final class NoteAction {
        public final boolean noteOn;
        public final int sourceTrack;
        public final int sourceVoice;
        public final int logicalChannel;
        public final int pitchOffset;
        public final int velocity;
        public final int rawTick;
        public final int order;
        public final int startOrder;
        public final ChannelSnapshot channel;
        public final NativePatchState appliedPatch;
        public final int nativeKey;
        /** The factory replacement's key, or -1 when the normal backend uses the selected patch. */
        public final int normalReplacementKey;
        public final int synthRoute;

        NoteAction(
                boolean noteOn,
                int sourceTrack,
                int sourceVoice,
                int logicalChannel,
                int pitchOffset,
                int velocity,
                int rawTick,
                int order,
                int startOrder,
                ChannelSnapshot channel,
                NativePatchState appliedPatch,
                int nativeKey,
                int normalReplacementKey,
                int synthRoute) {
            this.noteOn = noteOn;
            this.sourceTrack = sourceTrack;
            this.sourceVoice = sourceVoice;
            this.logicalChannel = logicalChannel;
            this.pitchOffset = pitchOffset;
            this.velocity = velocity;
            this.rawTick = rawTick;
            this.order = order;
            this.startOrder = startOrder;
            this.channel = channel;
            this.appliedPatch = appliedPatch;
            this.nativeKey = nativeKey;
            this.normalReplacementKey = normalReplacementKey;
            this.synthRoute = synthRoute;
        }
    }

    public int[] copyFinalVoiceMap() {
        return Arrays.copyOf(finalVoiceMap, finalVoiceMap.length);
    }

    private static <T> List<T> immutable(List<T> values) {
        return Collections.unmodifiableList(new ArrayList<T>(values));
    }

    public static final class ChannelSnapshot {
        public final int mode;
        public final boolean percussion;
        public final int bank;
        public final int program;
        public final int level;
        public final int pan;
        public final int pitchCoarse;
        public final int pitchFine;
        public final int pitchRange;
        public final int modulation;
        public final boolean noteOnSuppressed;
        public final int nativeKind;
        public final int nativeSub;
        public final int nativeValue;

        public ChannelSnapshot(int a, boolean b, int c, int d, int e, int f, int g, int h, int i, int j, boolean k, int l, int m, int n) {
            mode = a;
            percussion = b;
            bank = c;
            program = d;
            level = e;
            pan = f;
            pitchCoarse = g;
            pitchFine = h;
            pitchRange = i;
            modulation = j;
            noteOnSuppressed = k;
            nativeKind = l;
            nativeSub = m;
            nativeValue = n;
        }
    }

    public static final class NativeNote {
        public final int sourceTrack;
        public final int sourceVoice;
        public final int logicalChannel;
        public final int nativeNote;
        public final int pitchOffset;
        public final int velocity;
        public final int rawStartTick;
        public final int rawEndTick;
        public final int order;
        public final int endOrder;
        public final ChannelSnapshot channel;

        NativeNote(int a, int b, int c, int d, int e, int f, int g, int h, int i, int endOrder,
                ChannelSnapshot j) {
            sourceTrack = a;
            sourceVoice = b;
            logicalChannel = c;
            nativeNote = d;
            pitchOffset = e;
            velocity = f;
            rawStartTick = g;
            rawEndTick = h;
            order = i;
            this.endOrder = endOrder;
            channel = j;
        }
    }

    /**
     * One native gate scheduling action after voice mapping and scheduler-state resolution.
     */
    public static final class GateSchedule {
        public final int sourceTrack;
        public final int sourceVoice;
        public final int logicalChannel;
        public final int nativeNote;
        public final int rawStartTick;
        public final int rawEndTick;
        public final boolean sounding;

        public GateSchedule(int a, int b, int c, int d, int e, int f, boolean g) {
            sourceTrack = a;
            sourceVoice = b;
            logicalChannel = c;
            nativeNote = d;
            rawStartTick = e;
            rawEndTick = f;
            sounding = g;
        }
    }

    public static final class NativeControl {
        public final int sourceTrack;
        public final int sourceCommand;
        public final int rawTick;
        public final int logicalChannel;
        public final int value;
        public final int part;
        public final int masterVolume;
        public final int continuityWindowSamples;
        public final int order;
        public final String sourceName;
        public final String nativePath;
        public final boolean selectedHalfAware;
        public final boolean writesReplacementHalfWhenPendingSwap;
        public final ChannelSnapshot channel;

        public NativeControl(int a, int b, String c, int d, int e, int f, int g, int h, String i, boolean j, boolean k, int l, int m, ChannelSnapshot n) {
            sourceTrack = a;
            sourceCommand = b;
            sourceName = c;
            rawTick = d;
            logicalChannel = e;
            value = f;
            part = g;
            masterVolume = h;
            nativePath = i;
            selectedHalfAware = j;
            writesReplacementHalfWhenPendingSwap = k;
            continuityWindowSamples = l;
            order = m;
            channel = n;
        }
    }

    public static final class UnmappedControl {
        public final int sourceTrack;
        public final int sourceCommand;
        public final int rawTick;
        public final int value;
        public final int part;
        public final String sourceName;

        public UnmappedControl(int a, int b, String c, int d, int e, int f) {
            sourceTrack = a;
            sourceCommand = b;
            sourceName = c;
            rawTick = d;
            value = e;
            part = f;
        }
    }
}
