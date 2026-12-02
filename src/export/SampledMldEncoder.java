package export;

import java.io.ByteArrayOutputStream;
import java.io.DataOutputStream;
import java.io.IOException;
import java.nio.ByteBuffer;

import audio.SampledAudioEncoder;
import audio.StereoPcm;
import mld.format.MldWriter;

/** Writes one rendered sampled timeline using the target container's playback commands. */
final class SampledMldEncoder {
    private static final int TICKS_PER_SECOND = 4000;

    byte[] encode(StereoPcm pcm, SampledMldTarget target, String title) throws IOException {
        long ticks = ((long) pcm.getFrameCount() * TICKS_PER_SECOND + target.sampleRate - 1) / target.sampleRate;
        if (ticks > Integer.MAX_VALUE) throw new IOException("The sampled timeline is too long.");
        MldWriter writer = new MldWriter();
        SampledAudioEncoder encoder = new SampledAudioEncoder();
        if (target.codec.layout != SampledMldTarget.Layout.ADAT) {
            byte[][] slots = encoder.encodeSlots(pcm, target.codec.type, target.codec.bits, target.channels);
            byte[] track = machineTrack(target, slots, (int) ticks);
            return writer.writeSampleTrack(target.version.header, title,
                    target.codec.layout == SampledMldTarget.Layout.COMPACT_AWC2, track);
        }
        byte[] codes = encoder.encode(pcm, target.codec.type, target.codec.bits, target.channels);
        return writer.writeSample(target.version.header, title, target.codec.prefix, target.sampleRate,
                target.codec.bits, target.channels, codes, resourceTrack((int) ticks));
    }

    private static byte[] resourceTrack(int ticks) throws IOException {
        ByteArrayOutputStream bytes = new ByteArrayOutputStream();
        DataOutputStream track = new DataOutputStream(bytes);
        writeTempo(track);
        track.write(new byte[] {0, 0x7F, 0, 0, 0x3F});
        track.writeByte(writeRest(track, ticks));
        track.write(new byte[] {0x7F, 1, 0, 0});
        track.writeInt(0x00FFDF00);
        return bytes.toByteArray();
    }

    private static byte[] machineTrack(SampledMldTarget target, byte[][] slots, int ticks) throws IOException {
        ByteArrayOutputStream bytes = new ByteArrayOutputStream();
        DataOutputStream track = new DataOutputStream(bytes);
        writeTempo(track);
        track.writeInt(0x00FFB07F);
        switch (target.codec.layout) {
            case LEGACY_GATE:
                ticks = writeLegacyGate(track, target, slots[0], ticks);
                break;
            case INLINE_ADPCM:
            case CACHED_ADPCM:
                writeAdpcm(track, target, slots[0]);
                break;
            case INLINE_G726:
            case COUNTED_G726:
                writeG726(track, target, slots);
                break;
            case COMPACT_AWC2:
                writeAwc2(track, target.sampleRate, slots, ticks);
                ticks = 0;
                break;
            default:
                throw new IllegalArgumentException("Unsupported machine sample layout.");
        }
        track.writeByte(writeRest(track, ticks));
        track.write(new byte[] {(byte)0xFF, (byte)0xDF, 0});
        return bytes.toByteArray();
    }

    private static int writeLegacyGate(DataOutputStream track, SampledMldTarget target, byte[] codes, int ticks)
            throws IOException {
        boolean nec = target.codec.prefix == 0x11;
        byte vendor = (byte)target.codec.prefix;
        byte rate = (byte)(target.sampleRate == 4000 ? 0 : 1);
        byte[] load = {vendor, (byte)(nec ? 0xF0 : 1), (byte)(nec ? 2 : 3), 1, rate};
        byte[] play = {vendor, (byte)(nec ? 0xF1 : 1), (byte)(nec ? 0x20 : 5), 1, (byte)255};
        writeMachine(track, 0, load, codes);
        writeMachine(track, 0, new byte[] {vendor, (byte)(nec ? 0xF2 : 1), (byte)(nec ? 1 : 6), 0x3F}, null);
        int delta = 0;
        while (ticks > 255) {
            writeMachine(track, delta, play, null);
            ticks -= 254;
            delta = 254;
        }
        play[4] = (byte)ticks;
        writeMachine(track, delta, play, null);
        return ticks;
    }

    private static void writeAdpcm(DataOutputStream track, SampledMldTarget target, byte[] codes) throws IOException {
        int format = target.sampleRate == 4000 ? 4 : target.sampleRate == 8000 ? 5 : 6;
        byte vendor = (byte)target.codec.prefix;
        byte command = (byte)(target.codec.layout == SampledMldTarget.Layout.INLINE_ADPCM ? 0x83 : 0x86);
        writeMachine(track, 0, new byte[] {vendor, (byte)0x81, 0x3F}, null);
        writeMachine(track, 0, new byte[] {vendor, command, 0, (byte)(0x40 | format), 8}, codes);
    }

    private static void writeG726(DataOutputStream track, SampledMldTarget target, byte[][] slots) throws IOException {
        int rateCode = target.sampleRate == 8000 ? 1 : target.sampleRate == 16000 ? 2 : 3;
        int format = (rateCode - 1) * 8 + (target.codec.bits == 2 ? 4 : 5);
        byte vendor = (byte)target.codec.prefix;
        boolean counted = target.codec.layout == SampledMldTarget.Layout.COUNTED_G726;
        if (target.version != SampledMldTarget.Version.MFI_2) {
            byte output = (byte)(rateCode == 1 ? 2 : 4);
            writeMachine(track, 0, new byte[] {vendor, (byte)0x8F,
                    (byte)0x81, 1, (byte)rateCode, (byte)0x89, 1, (byte)rateCode,
                    (byte)0x83, 1, output, (byte)0x8B, 1, output}, null);
        }
        for (int channel = 0; channel < slots.length; channel++) {
            int selector = channel << 6;
            writeMachine(track, 0, new byte[] {vendor, (byte)0x81, (byte)(selector | 0x3F)}, null);
            if (slots.length == 2) {
                writeMachine(track, 0, new byte[] {vendor, (byte)0x82, (byte)(selector | pan(channel))}, null);
            }
        }
        for (int channel = 0; channel < slots.length; channel++) {
            byte[] load = g726Command(vendor, counted, channel,
                    format | (slots.length == 2 ? 0 : 0x40), slots[channel].length);
            writeMachine(track, 0, load, slots[channel]);
        }
        if (slots.length == 2) {
            for (int channel = 0; channel < slots.length; channel++) {
                writeMachine(track, 0, g726Command(vendor, counted, channel,
                        format | 0x80, slots[channel].length), null);
            }
        }
    }

    private static byte[] g726Command(byte vendor, boolean counted, int channel, int format, int byteCount) {
        ByteBuffer command = ByteBuffer.allocate(counted ? 9 : 5);
        command.put(vendor).put((byte)(counted ? 0x84 : 0x83)).put((byte)((channel << 6) | channel))
                .put((byte)format).put((byte)0);
        if (counted) command.putInt(byteCount);
        return command.array();
    }

    private static void writeAwc2(DataOutputStream track, int rate, byte[][] slots, int ticks) throws IOException {
        writeMachine(track, 0, new byte[] {0x11, 1, (byte)0xF3, 3, 0}, null);
        writeMachine(track, 0, new byte[] {0x11, 1, (byte)0xF3, 4, 2}, null);
        for (int channel = 0; channel < slots.length; channel++) {
            byte slot = (byte)channel;
            int selector = channel << 6;
            writeMachine(track, 0, new byte[] {0x11, 1, (byte)0xF0, 7, slot, 1,
                    (byte)(rate >> 8), (byte)rate}, slots[channel]);
            if (slots.length == 2) {
                writeMachine(track, 0, new byte[] {0x11, 1, (byte)0xF1, (byte)(selector | 6),
                        slot, (byte)pan(channel)}, null);
            }
            writeMachine(track, 0, new byte[] {0x11, 1, (byte)0xF1, (byte)(selector | 3), slot, 0x7F}, null);
        }
        int delta = writeRest(track, ticks);
        for (int channel = 0; channel < slots.length; channel++) {
            writeMachine(track, delta, new byte[] {0x11, 1, (byte)0xF1, (byte)((channel << 6) | 5),
                    (byte)channel}, null);
            delta = 0;
        }
    }

    private static int pan(int channel) {
        return channel == 0 ? 63 : 0;
    }

    private static void writeTempo(DataOutputStream track) throws IOException {
        track.writeInt(0x00FFCEFA); // 960 PPQ at 250 BPM.
    }

    private static void writeMachine(DataOutputStream track, int delta, byte[] command, byte[] codes)
            throws IOException {
        int codedLength = codes == null ? 0 : codes.length;
        if (codedLength > 0xFFFF - command.length) {
            throw new IOException("This device format cannot store the sample in one command.");
        }
        track.writeByte(delta);
        track.writeShort(0xFFFF);
        track.writeShort(command.length + codedLength);
        track.write(command);
        if (codes != null) track.write(codes);
    }

    private static int writeRest(DataOutputStream track, int ticks) throws IOException {
        while (ticks > 255) {
            track.writeInt(0xFFFFDE00);
            ticks -= 255;
        }
        return ticks;
    }
}
