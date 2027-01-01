package normalize;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

import mld.decode.MachineDependentEvent;
import mld.decode.DecodedTrack;
import mld.decode.TrackEvent;

/** Standalone regression audit for native MFi5 FF-FF machine-dependent dispatch. */
public final class MachineDependentSemanticsAudit {
    public static void main(String[] args) {
        auditEffectiveDescriptorProfile();
        auditRohmEvidence();

        List<MachineDependentEvent> source = new ArrayList<MachineDependentEvent>();
        source.add(md(0, 0x71, 0x81, 0x42));
        source.add(md(1, 0x41, 0x81, 0x43));
        source.add(md(2, 0x71, 0x82, 0x44));
        source.add(md(3, 0x71, 0x83, 0x02, 0x04, 0x55, 0x66));
        source.add(md(4, 0x61, 0x83, 0x01, 0x04, 0x01, 0x11, 0x22, 0x33));
        source.add(md(5, 0x71, 0x84, 0x01, 0x04, 0x01, 0x00, 0x00, 0x00, 0x10, 0x11, 0x22, 0x33));
        source.add(md(6, 0x11, 0x01, 0xF0, 0x07, 0x02, 0x81, 0x1F, 0x40, 0x55));
        source.add(md(7, 0x31, 0x10, 0x07, 0x03, 0x80, 0x1F, 0x40, 0x66));
        source.add(md(8, 0x71, 0x92, 0x40, 0x10, 0x20, 0x30, 0x40));
        source.add(md(9, 0x71, 0x92, 0x93, 0x66));
        source.add(md(10, 0x71, 0x93, 0x10, 0x20, 0x30, 0x40));
        source.add(md(11, 0x11, 0x01, 0xF0, 0x04, 0x12, 0x34));
        source.add(md(12, 0x71, 0x12, 0x00, 0x11, 0x22, 0x33, 0x44, 0x55, 0x66));
        source.add(md(13, 0x71, 0x10, 0x55, 0x66));
        source.add(md(14, 0x31, 0x32, 0x22, 0x33));
        source.add(md(15, 0x31, 0x10, 0x10, 0x55));
        source.add(md(16, 0x71, 0xB0, 0x01));
        source.add(md(17,
                0x11, 0x01, 0xF2, 0x07,
                0x10, 0x24, 0x38, 0x4C, 0x10, 0x24, 0x38, 0x4C,
                0x10, 0x24, 0x38, 0x4C, 0x10, 0x24, 0x38, 0x4C));

        List<TrackEvent> events = new ArrayList<TrackEvent>(source);
        DecodedTrack track = new DecodedTrack(
                0, 0, 0, 0, 0, 0, source.size(), events, Collections.<String>emptyList());
        MdNormalizationResult result = new MdNormalizer().normalize(Collections.singletonList(track));

        eq("known count", 17, result.normalizedEvents.size());
        eq("unknown count", 1, result.unknownEvents.size());

        MdNormalizedEvent e0 = at(result, 0);
        eq("71 81 first matching handler", 0x000, intDetail(e0, "handlerId"));
        eq("71 81 channel", 1, intDetail(e0, "channel"));
        eq("71 81 value2x", 4, intDetail(e0, "value2x"));

        MdNormalizedEvent e1 = at(result, 1);
        eq("41 81 first matching handler", 0x000, intDetail(e1, "handlerId"));

        MdNormalizedEvent e2 = at(result, 2);
        eq("71 82 phase wrapper", 0x105, intDetail(e2, "handlerId"));
        bool("71 82 phase1 gate", true, boolDetail(e2, "phase1Ignored"));

        MdNormalizedEvent e3 = at(result, 3);
        eq("71 83 handler", 0x002, intDetail(e3, "handlerId"));
        eq("71 83 load operation", 0, intDetail(e3, "operation"));
        eq("71 83 format", 4, intDetail(e3, "formatCode"));
        eq("71 83 rate", 4000, intDetail(e3, "sampleRate"));
        eq("71 83 third header byte is not coded data", 1, intDetail(e3, "codedPayloadLength"));

        MdNormalizedEvent e4 = at(result, 4);
        eq("61 83 handler", 0x109, intDetail(e4, "handlerId"));
        eq("61 83 inline duration count", 3, intDetail(e4, "durationByteCount"));
        eq("61 83 inline coded length", 3, intDetail(e4, "codedPayloadLength"));
        eq("61 83 native duration ms", 2, intDetail(e4, "durationMs"));

        MdNormalizedEvent e5 = at(result, 5);
        eq("71 84 handler", 0x106, intDetail(e5, "handlerId"));
        eq("71 84 BE32 duration count", 16, intDetail(e5, "durationByteCount"));
        eq("71 84 actual coded payload length", 3, intDetail(e5, "codedPayloadLength"));
        eq("71 84 native duration ms", 8, intDetail(e5, "durationMs"));

        MdNormalizedEvent e6 = at(result, 6);
        eq("compact 8002 handler", 0x400, intDetail(e6, "handlerId"));
        eq("compact 8002 rate field", 0x1F40, intDetail(e6, "rateField"));
        eq("compact 8002 coded bits", 4, intDetail(e6, "codedBits"));
        eq("compact 8002 channel count", 2, intDetail(e6, "channelCount"));
        eq("compact 8002 payload length", 1, intDetail(e6, "codedPayloadLength"));
        eq("compact 8002 native duration ms", 0, intDetail(e6, "durationMs"));

        MdNormalizedEvent e7 = at(result, 7);
        eq("31 10 handler", 0x402, intDetail(e7, "handlerId"));
        eq("31 10 dispatch code", 7, intDetail(e7, "dispatchCode"));
        eq("31 10 delegates 8002", 0x400, intDetail(e7, "delegateHandlerId"));
        eq("31 10 delegated slot", 3, intDetail(e7, "slot"));

        // Some prefixes pass their last byte to the synth, others start at the body.
        synthRequest(at(result, 8), 1, 0x40);
        synthRequest(at(result, 9), 1, 0x93);
        synthRequest(at(result, 10), 1, 0x93);
        MdNormalizedEvent compact = at(result, 11);
        synthRequest(compact, 2, 0xF0);
        eq("compact forwarded subcommand", 0x04, intDetail(compact, "forwardedF0Subcommand"));
        synthRequest(at(result, 12), 0, 0x12);
        synthRequest(at(result, 13), 0, 0x10);
        synthRequest(at(result, 14), 0, 0x32);
        synthRequest(at(result, 15), 2, 0x10);

        MdNormalizedEvent unknown = result.unknownEvents.get(0);
        eq("71 B0 remains unknown", 0x71, unknown.prefix);
        eq("71 B0 selector", 0xB0, unknown.selector);

        MdNormalizedEvent e17 = at(result, 17);
        eq("route map handler", 0x407, intDetail(e17, "handlerId"));
        eq("route map lane count", 16, intDetail(e17, "laneCount"));

        System.out.println("MachineDependentSemanticsAudit: PASS");
    }

    private static void synthRequest(MdNormalizedEvent event, int subtype, int command) {
        eq("synth subtype", subtype, intDetail(event, "synthRequestSubtype"));
        eq("forwarded synth command", command, intDetail(event, "forwardedFirstByte"));
    }

    private static void auditRohmEvidence() {
        List<TrackEvent> events = new ArrayList<TrackEvent>();
        events.add(md(0, 0x41, 0xA0, 3));
        events.add(md(1, 0x21, 0xA4, 127));
        events.add(md(2, 0x61, 0xAC, 16));
        events.add(md(3, 0x81, 0xA3, 254, 32));
        events.add(md(4, 0x21, 0xA7, 0, 254));
        events.add(md(5, 0x41, 0xA1, 0xB0));
        events.add(md(6, 0x41, 0xA5, 0xE0));
        events.add(md(7, 0x71, 0xB0, 1, 0, 3, 16, 0));
        events.add(md(8, 0x41, 0xB1, 1, 1, 2, 0, 1));
        events.add(md(9, 0x21, 0xA1, 0x50)); // Observed, unlike the SSW encoding.
        events.add(md(10, 0x41, 0xA3, 3, 0));
        events.add(md(11, 0x11, 0xA0, 3));
        DecodedTrack track = new DecodedTrack(
                0, 0, 0, 0, 0, 0, events.size(), events, Collections.<String>emptyList());
        List<MdNormalizedEvent> evidence = new MdNormalizer().normalize(Collections.singletonList(track)).unknownEvents;
        eq("ROHM evidence has no playback handler", events.size(), evidence.size());
        eq("reverb", 3, intDetail(evidence.get(0), "reverbType"));
        eq("chorus rate", 127, intDetail(evidence.get(1), "chorusModRate"));
        bool("chorus send", true, boolDetail(evidence.get(2), "chorusSendToReverbAtLeast64"));
        eq("A3 source", 0, intDetail(evidence.get(3), "sswSubcommand"));
        eq("A3 first", 127, intDetail(evidence.get(3), "sswFirstValue"));
        eq("A7 source", 1, intDetail(evidence.get(4), "sswSubcommand"));
        eq("A7 second", 127, intDetail(evidence.get(4), "sswSecondValue"));
        eq("A1 flags", 2, intDetail(evidence.get(5), "sswFirstValueLowBits"));
        bool("A1 high", true, boolDetail(evidence.get(5), "sswSecondValueAtLeast64"));
        bool("A5 low", false, boolDetail(evidence.get(6), "sswSecondValueAtLeast64"));
        eq("B0 program", 16, intDetail(evidence.get(7), "program"));
        eq("B1 key offset", 1, intDetail(evidence.get(8), "keyOffset"));
        for (int i = 9; i < evidence.size(); i++) {
            if (!"unknown".equals(evidence.get(i).family)) fail("ROHM control", "assumed an SSW layout");
        }
    }

    private static void auditEffectiveDescriptorProfile() {
        descriptor(0x104, 0x61, 0x81);
        descriptor(0x105, 0x61, 0x82);
        descriptor(0x109, 0x61, 0x83);
        descriptor(0x106, 0x61, 0x84);
        descriptor(0x000, 0x21, 0x81);
        descriptor(0x001, 0x21, 0x82);
        descriptor(0x002, 0x21, 0x83);
        descriptor(0x003, 0x21, 0x86);
        descriptor(0x400, 0x11, 0x01, 0xF0, 0x07);
        descriptor(0x401, 0x11, 0x01, 0xF1);
        descriptor(0x001, 0x41, 0x80);
        descriptor(0x000, 0x41, 0x81);
        descriptor(0x105, 0x41, 0x82);
        descriptor(0x002, 0x41, 0x83);
        descriptor(0x106, 0x41, 0x84);
        descriptor(0x003, 0x41, 0x86);
        descriptor(0x103, 0x41, 0x8F);
        descriptor(0x000, 0x71, 0x81);
        descriptor(0x105, 0x71, 0x82);
        descriptor(0x002, 0x71, 0x83);
        descriptor(0x106, 0x71, 0x84);
        descriptor(0x003, 0x71, 0x86);
        descriptor(0x103, 0x71, 0x8F);
        descriptor(0x402, 0x31, 0x10);
        descriptor(0x104, 0x31, 0x81);
        descriptor(0x105, 0x31, 0x82);
        descriptor(0x106, 0x31, 0x84);
        descriptor(0x103, 0x31, 0x8F);
        descriptor(0x100, 0x61, 0x10);
        descriptor(0x101, 0x61, 0x11);
        descriptor(0x102, 0x61, 0x12);
        descriptor(0x004, 0x21, 0x90);
        descriptor(0x005, 0x21, 0x91);
        descriptor(0x006, 0x21, 0x92);
        descriptor(0x007, 0x21, 0x93);
        descriptor(0x403, 0x11, 0x01, 0xF0, 0x05);
        descriptor(0x404, 0x11, 0x01, 0xF0, 0x06);
        descriptor(0x100, 0x41, 0x10);
        descriptor(0x101, 0x41, 0x11);
        descriptor(0x102, 0x41, 0x12);
        descriptor(0x004, 0x41, 0x90);
        descriptor(0x005, 0x41, 0x91);
        descriptor(0x006, 0x41, 0x92);
        descriptor(0x007, 0x41, 0x93);
        descriptor(0x100, 0x71, 0x10);
        descriptor(0x101, 0x71, 0x11);
        descriptor(0x102, 0x71, 0x12);
        descriptor(0x004, 0x71, 0x90);
        descriptor(0x005, 0x71, 0x91);
        descriptor(0x006, 0x71, 0x92);
        descriptor(0x007, 0x71, 0x93);
        descriptor(0x100, 0x31, 0x30);
        descriptor(0x101, 0x31, 0x31);
        descriptor(0x102, 0x31, 0x32);
        descriptor(0x100, 0x01, 0x10);
        descriptor(0x101, 0x01, 0x11);
        descriptor(0x102, 0x01, 0x12);
        descriptor(0x405, 0x11, 0x01, 0xF0, 0x03);
        descriptor(0x406, 0x11, 0x01, 0xF0, 0x04);
        descriptor(0x407, 0x11, 0x01, 0xF2, 0x07);
    }

    private static void descriptor(int expectedHandler, int... bytes) {
        MachineDependentEvent source = md(0, bytes);
        DecodedTrack track = new DecodedTrack(
                0, 0, 0, 0, 0, 0, 1, Collections.<TrackEvent>singletonList(source), Collections.<String>emptyList());
        MdNormalizationResult result = new MdNormalizer().normalize(Collections.singletonList(track));
        String prefix = java.util.Arrays.toString(bytes);
        if (result.normalizedEvents.size() != 1 || !result.unknownEvents.isEmpty()) {
            fail(prefix, "did not normalize as known");
        }
        eq("handler for " + prefix, expectedHandler, intDetail(result.normalizedEvents.get(0), "handlerId"));
    }

    private static MachineDependentEvent md(int eventIndex, int... bytes) {
        byte[] payload = new byte[bytes.length];
        for (int i = 0; i < bytes.length; i++) payload[i] = (byte) bytes[i];
        return new MachineDependentEvent(0, eventIndex, 0, eventIndex, 0xFF, payload);
    }

    private static MdNormalizedEvent at(MdNormalizationResult result, int eventIndex) {
        for (MdNormalizedEvent event : result.normalizedEvents) {
            if (event.eventIndex == eventIndex) return event;
        }
        fail("event " + eventIndex, "missing normalized event");
        return null;
    }

    private static int intDetail(MdNormalizedEvent event, String key) {
        Object value = event.details.get(key);
        if (!(value instanceof Number)) fail(key, "expected number, got " + value);
        return ((Number) value).intValue();
    }

    private static boolean boolDetail(MdNormalizedEvent event, String key) {
        Object value = event.details.get(key);
        if (!(value instanceof Boolean)) fail(key, "expected boolean, got " + value);
        return ((Boolean) value).booleanValue();
    }

    private static void eq(String label, int expected, int actual) {
        if (expected != actual) fail(label, "expected " + expected + ", got " + actual);
    }

    private static void bool(String label, boolean expected, boolean actual) {
        if (expected != actual) fail(label, "expected " + expected + ", got " + actual);
    }

    private static void fail(String label, String message) {
        throw new IllegalStateException(label + ": " + message);
    }
}
