package mld.semantic;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

import mld.decode.MachineDependentEvent;
import mld.decode.MachineDescriptorMatcher;

/** A machine-dependent synthesizer command and its verified branch-specific operands. */
public final class MachineSynthCommand {
    public enum FtEffect {
        NONE, WAVE_CLEAR, WAVE_DEFINE, WAVE_APPEND, PATCH_PARAMETERS,
        BIND_PATCH, UNBIND_PATCH, AUXILIARY_VOICE, VELOCITY_CONTROL
    }

    public final int sourceTrack;
    public final int eventIndex;
    public final int rawTick;
    public final int order;
    public final int handlerId;
    public final int subtype;
    public final int logicalChannel;
    public final int sustainValue;
    public final List<PatchRegistration> normalPatches;
    public final RohmCommand rohm;
    public final FtEffect ftEffect;
    public final WaveformTransfer waveform;
    public final WaveformUpdate waveformUpdate;
    public final FtPatchCommand patchCommand;
    public final FtPatchBinding patchBinding;
    public final FtAuxiliaryVoice auxiliaryVoice;
    public final FtVelocityControl velocityControl;

    private MachineSynthCommand(int track, int event, int tick, int order, int handler, int subtype,
            int channel, int sustain, List<PatchRegistration> patches, RohmCommand rohm,
            FtEffect ftEffect, WaveformTransfer waveform, WaveformUpdate waveformUpdate,
            FtPatchCommand patchCommand, FtPatchBinding patchBinding,
            FtAuxiliaryVoice auxiliaryVoice, FtVelocityControl velocityControl) {
        sourceTrack = track;
        eventIndex = event;
        rawTick = tick;
        this.order = order;
        handlerId = handler;
        this.subtype = subtype;
        logicalChannel = channel;
        sustainValue = sustain;
        normalPatches = patches;
        this.rohm = rohm;
        this.ftEffect = ftEffect;
        this.waveform = waveform;
        this.waveformUpdate = waveformUpdate;
        this.patchCommand = patchCommand;
        this.patchBinding = patchBinding;
        this.auxiliaryVoice = auxiliaryVoice;
        this.velocityControl = velocityControl;
    }

    MachineSynthCommand atRawTick(int tick) {
        return onTimeline(tick, order, waveformUpdate);
    }

    MachineSynthCommand onTimeline(int tick, int order, WaveformUpdate wave) {
        return new MachineSynthCommand(sourceTrack, eventIndex, tick, order, handlerId, subtype,
                logicalChannel, sustainValue, normalPatches, rohm, ftEffect, waveform, wave,
                patchCommand, patchBinding, auxiliaryVoice, velocityControl);
    }

    static MachineSynthCommand decode(MachineDependentEvent event,
            MachineDescriptorMatcher.Match match, byte[] payload) {
        RohmCommand rohm = RohmCommand.decode(payload);
        // SSW can select a tone group with 94 even when no descriptor matches.
        if (match == null) {
            if (rohm == null) return null;
            return new MachineSynthCommand(event.trackIndex, event.eventIndex, event.rawTick, -1,
                    -1, -1, -1, -1, Collections.<PatchRegistration>emptyList(), rohm,
                    FtEffect.NONE, null, null, null, null, null, null);
        }
        MachineDescriptorMatcher.SynthRequest request = match.synthRequest(payload);
        if (request == null) {
            int body = match.bodyOffset;
            if (payload.length - body < 2) return null;
            int command = u8(payload, body);
            boolean sustain = (match.handlerId == 0x402 && (command & 63) == 12)
                    || (match.handlerId == 0x401 && (command & 15) == 7);
            if (!sustain) return null;
            return new MachineSynthCommand(event.trackIndex, event.eventIndex, event.rawTick, -1,
                    match.handlerId, -1, u8(payload, body) >> 6, u8(payload, body + 1) >= 64 ? 127 : 0,
                    Collections.<PatchRegistration>emptyList(), null, FtEffect.NONE, null,
                    null, null, null, null, null);
        }
        byte[] forwarded = Arrays.copyOfRange(payload, request.payloadOffset, payload.length);
        List<PatchRegistration> patches = normalPatches(forwarded, request.subtype);
        FtPatchCommand parameters = FtPatchCommand.decode(forwarded);
        FtEffect ft = parameters != null ? FtEffect.PATCH_PARAMETERS : ftEffect(forwarded);
        FtAuxiliaryVoice auxiliary = ft == FtEffect.AUXILIARY_VOICE ? new FtAuxiliaryVoice(forwarded) : null;
        FtVelocityControl velocity = ft == FtEffect.VELOCITY_CONTROL ? new FtVelocityControl(forwarded) : null;
        int channel = auxiliary != null ? auxiliary.sourceChannel : velocity != null ? velocity.channel : -1;
        return new MachineSynthCommand(event.trackIndex, event.eventIndex, event.rawTick, -1,
                match.handlerId, request.subtype, channel, -1,
                Collections.unmodifiableList(patches), rohm, ft, waveform(forwarded, ft),
                null, parameters, patchBinding(forwarded, ft), auxiliary, velocity);
    }

    private static List<PatchRegistration> normalPatches(byte[] p, int subtype) {
        List<PatchRegistration> patches = new ArrayList<PatchRegistration>();
        if (p.length == 0) return patches;
        int command = u8(p, 0);
        if (subtype == 0 && (command == 0x12 || command == 0x32) && p.length >= 8
                && p[2] == 0 && (p[5] & 7) <= 1) {
            patches.add(patch(p[5] & 1, p[6] & 63, p[7] & 63, true, p[4] < 0));
        } else if (subtype == 1 && command == 0x93 && p.length >= 6 && (p[2] & 7) <= 1) {
            PatchRegistration registration = patch93(p, 2);
            if (registration != null) patches.add(registration);
        } else if (subtype == 2 && p.length >= 3) {
            if (command == 4 || command == 5) {
                if (command == 5 || (p[1] & 0x40) == 0) {
                    patches.add(patch(u8(p, 1) >> 7, p[1] & 63, p[2] & 63, false, true));
                }
            } else if (command == 0xF0 && p[1] == 5) {
                for (int offset = 2; offset + 18 <= p.length; offset += 18) {
                    patches.add(patch(u8(p, offset) >> 7, p[offset] & 63, p[offset + 1] & 63, false, true));
                }
            } else if (command == 0xF0 && p[1] == 4) {
                int stride = p[2] == 1 ? 19 : 33;
                int records = (p.length - 2) / stride;
                for (int index = 0, offset = 3; index < records && offset + 1 < p.length;
                        index++, offset += stride + 1) {
                    patches.add(patch(u8(p, offset) >> 7, p[offset] & 63, p[offset + 1] & 63, false, true));
                }
            }
        }
        return patches;
    }

    private static PatchRegistration patch(int mode, int bank, int value, boolean kind123ForBank4, boolean add) {
        if (mode == 1) {
            int kind = bank == 52 || bank == 53 ? 20 : 120;
            return new PatchRegistration(add, kind, 0, value + 35);
        }
        int kind = 121;
        if (bank <= 1) kind = 125;
        else if (bank == 54 || bank == 55) kind = 17;
        else if (kind123ForBank4 && bank == 4) kind = 123;
        return new PatchRegistration(add, kind, pageProgram(bank, value), 0);
    }

    private static int pageProgram(int bank, int program) {
        return program + ((bank & 1) << 6);
    }

    static PatchRegistration patch93(byte[] p, int offset) {
        int mode = p[offset] & 1;
        int bank = p[offset + 1] & 63;
        int kind = patch93Kind(mode, bank);
        if (kind < 0) return null;
        int program = mode == 0 ? pageProgram(bank, p[offset + 2] & 63) : (bank == 4 ? 25 : 0);
        int note = mode == 0 ? 0 : 35 + (p[offset + 3] & 63);
        return new PatchRegistration(true, kind, program, note);
    }

    private static int patch93Kind(int mode, int bank) {
        if (bank >= 2 && bank < 52) return mode == 0 ? 121 : 120;
        if (mode == 0 && bank == 0) return 125;
        if (mode == 1 && bank == 52) return 20;
        if (bank == 54) return mode == 0 ? 17 : 16;
        return -1;
    }

    private static FtEffect ftEffect(byte[] p) {
        if (p.length == 0) return FtEffect.NONE;
        switch (u8(p, 0)) {
            case 0x10:
                if (p.length < 3 || p[1] < 0) return FtEffect.NONE;
                if (p[2] == 0) return FtEffect.WAVE_CLEAR;
                if (p[2] == 1 && p.length >= 12) {
                    int length = be24(p, 3);
                    int end = Math.min(length - 1, be24(p, 9));
                    int start = be24(p, 6);
                    if (length >= 2 && length <= 0xFFFB && (start >= length ? 0 : start) < end) {
                        return FtEffect.WAVE_DEFINE;
                    }
                }
                if (u8(p, 2) >= 2 && p.length >= 5) {
                    int length = (u8(p, 3) << 8) | u8(p, 4);
                    if (length >= 2 && length <= 0xFFFB && length <= p.length - 5) {
                        return FtEffect.WAVE_APPEND;
                    }
                }
                return FtEffect.NONE;
            case 0x12:
                if (p.length < 8 || p[1] < 0 || p[2] != 0 || u8(p, 3) < 4
                        || (p[4] & 127) != 0 || u8(p, 5) > 1
                        || (p[6] & 0xC0) != 0 || (p[7] & 0xC0) != 0) return FtEffect.NONE;
                int bank = u8(p, 6);
                boolean valid = p[5] == 0 ? bank <= 3 || bank == 54 || bank == 55
                        : bank == 2 || bank == 3 || bank == 52 || bank == 53;
                if (!valid) return FtEffect.NONE;
                return p[4] < 0 ? FtEffect.BIND_PATCH : FtEffect.UNBIND_PATCH;
            case 0x40:
                return p.length >= 12 && (p[1] & 0x3C) == 0 && (p[4] & 0x78) == 0
                        && (p[5] | p[6] | p[8] | p[9] | p[11]) >= 0
                        && (p[10] & 0xC0) == 0 ? FtEffect.AUXILIARY_VOICE : FtEffect.NONE;
            case 0x41:
                return p.length >= 4 && (p[1] & 0x3E) == 0 && p[2] >= 0
                        ? FtEffect.VELOCITY_CONTROL : FtEffect.NONE;
            default:
                return FtEffect.NONE;
        }
    }

    private static FtPatchBinding patchBinding(byte[] p, FtEffect effect) {
        if (effect != FtEffect.BIND_PATCH && effect != FtEffect.UNBIND_PATCH) return null;
        int bank = u8(p, 6);
        int value = u8(p, 7);
        boolean percussion = p[5] == 1;
        int kind = percussion ? (bank >= 52 ? 20 : 120)
                : bank >= 54 ? 17 : bank <= 1 ? 125 : 121;
        return new FtPatchBinding(u8(p, 1), kind,
                percussion ? 0 : pageProgram(bank, value), percussion ? value + 35 : -1);
    }

    private static WaveformTransfer waveform(byte[] p, FtEffect effect) {
        if (effect == FtEffect.WAVE_DEFINE) {
            int length = be24(p, 3);
            int start = be24(p, 6);
            int end = Math.min(length - 1, be24(p, 9));
            return new WaveformTransfer(u8(p, 1), length, start >= length ? 0 : start, end, -1, new byte[0]);
        }
        if (effect == FtEffect.WAVE_APPEND) {
            int length = (u8(p, 3) << 8) | u8(p, 4);
            byte[] samples = new byte[length];
            for (int i = 0; i < length; i++) samples[i] = (byte) (p[i + 5] / 4);
            return new WaveformTransfer(u8(p, 1), length, -1, -1, u8(p, 2) - 2, samples);
        }
        return null;
    }

    private static int u8(byte[] p, int offset) {
        return p[offset] & 255;
    }

    private static int be24(byte[] p, int offset) {
        return (u8(p, offset) << 16) | (u8(p, offset + 1) << 8) | u8(p, offset + 2);
    }

    private static int signedMagnitude(int magnitude, boolean negative) {
        return negative ? -magnitude : magnitude;
    }

    public static final class FtPatchBinding {
        public final int patchSlot;
        public final int kind;
        public final int program;
        public final int note;

        private FtPatchBinding(int patchSlot, int kind, int program, int note) {
            this.patchSlot = patchSlot;
            this.kind = kind;
            this.program = program;
            this.note = note;
        }
    }

    public static final class FtAuxiliaryVoice {
        public final int slot;
        public final int sourceChannel;
        public final boolean enabled;
        public final boolean releaseExisting;
        public final int delayTicks;
        public final int patchKind;
        public final int patchProgram;
        public final int levelNumerator;
        public final int panOffset;
        public final int tuningOffset;
        public final int modulationOffset;

        private FtAuxiliaryVoice(byte[] p) {
            slot = p[1] & 3;
            sourceChannel = u8(p, 7) >> 6;
            enabled = p[1] < 0;
            releaseExisting = (p[1] & 0x40) != 0;
            delayTicks = (u8(p, 2) << 8) | u8(p, 3);
            int bank = p[5] & 63;
            patchKind = p[4] < 0 ? overrideKind(p[4] & 7, bank) : -1;
            patchProgram = pageProgram(bank, p[6] & 63);
            levelNumerator = 2 * (p[7] & 63) + 1;
            panOffset = signedMagnitude(2 * (p[8] & 63), (p[8] & 0x40) != 0);
            tuningOffset = signedMagnitude(((p[9] & 63) << 6) | (p[10] & 63), (p[9] & 0x40) != 0);
            modulationOffset = signedMagnitude(2 * (p[11] & 63), (p[11] & 0x40) != 0);
        }

        private static int overrideKind(int mode, int bank) {
            if (mode == 0) {
                if (bank == 0) return 125;
                if (bank >= 2 && bank < 52) return 121;
                if (bank == 54) return 17;
            }
            if (mode == 1) {
                if (bank >= 2 && bank < 52) return 120;
                if (bank == 52) return 20;
                if (bank == 54) return 16;
            }
            return 255;
        }
    }

    public static final class FtVelocityControl {
        public final int channel;
        public final boolean enabled;
        public final int referenceNote;
        public final int slope64;

        private FtVelocityControl(byte[] p) {
            channel = u8(p, 1) >> 6;
            enabled = (p[1] & 1) != 0;
            referenceNote = u8(p, 2);
            slope64 = enabled ? signedMagnitude(p[3] & 127, p[3] < 0) : 0;
        }
    }

    public static final class PatchRegistration {
        public final boolean register;
        public final int kind;
        public final int program;
        public final int note;

        private PatchRegistration(boolean register, int kind, int program, int note) {
            this.register = register;
            this.kind = kind;
            this.program = program;
            this.note = (kind & 1) == 0 ? note : 0;
        }

        int key() {
            return key(kind, program, note);
        }

        static int key(int kind, int program, int note) {
            return (kind << 14) | (program << 7) | ((kind & 1) == 0 ? note & 127 : 0);
        }
    }

    /** FT wave allocation or signed waveform fragment before oscillator playback. */
    public static final class WaveformTransfer {
        public final int waveId;
        public final int sampleCount;
        public final int loopStart;
        public final int loopEnd;
        public final int part;
        private final byte[] samples;

        private WaveformTransfer(int waveId, int sampleCount, int loopStart, int loopEnd, int part, byte[] samples) {
            this.waveId = waveId;
            this.sampleCount = sampleCount;
            this.loopStart = loopStart;
            this.loopEnd = loopEnd;
            this.part = part;
            this.samples = samples;
        }

        public void copySamplesTo(byte[] output, int offset, int count) {
            System.arraycopy(samples, 0, output, offset, count);
        }
    }

    /** Effect of a waveform packet after applying the native upload sequence rules. */
    public static final class WaveformUpdate {
        public final boolean invalidated;
        public final int offset;
        public final int count;

        WaveformUpdate(boolean invalidated, int offset, int count) {
            this.invalidated = invalidated;
            this.offset = offset;
            this.count = count;
        }
    }
}
