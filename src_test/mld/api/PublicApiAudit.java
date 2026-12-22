package mld.api;

import java.io.ByteArrayOutputStream;
import java.util.Collections;

import mld.format.MldWriter;

/** Regression coverage for the public conversion API. */
public final class PublicApiAudit {
    private PublicApiAudit() {
    }

    public static void main(String[] args) throws Exception {
        stablePublicSurface();
        melodyConversion();
        loopedMelodyConversion();
        System.out.println("PublicApiAudit: PASS");
    }

    private static void stablePublicSurface() {
        Class<?>[] apiTypes = {
                MldConverter.class, MldConversion.class, MldMidiPlayback.class, MldPcm16.class
        };
        for (Class<?> type : apiTypes) {
            for (java.lang.reflect.Method method : type.getMethods()) {
                if (method.getDeclaringClass() == Object.class) continue;
                assertNoInternalType(type, method.getName(), method.getReturnType());
                for (Class<?> parameter : method.getParameterTypes()) {
                    assertNoInternalType(type, method.getName(), parameter);
                }
            }
        }
    }

    private static void assertNoInternalType(Class<?> owner, String method, Class<?> type) {
        Class<?> component = type;
        while (component.isArray()) component = component.getComponentType();
        Package pkg = component.getPackage();
        String name = pkg == null ? "" : pkg.getName();
        if (name.equals("audio") || name.equals("midi") || name.startsWith("mld.compile")
                || name.startsWith("mld.decode") || name.startsWith("mld.format")
                || name.startsWith("mld.semantic")) {
            throw new AssertionError(owner.getName() + "." + method
                    + " leaks internal type " + component.getName());
        }
    }

    private static void melodyConversion() throws Exception {
        MldConversion conversion = melody(new byte[] {
                0, 0x05, 24,
                24, (byte) 0xFF, (byte) 0xDF, 0
        });
        yes("melody present", conversion.hasMidi());
        no("sampled absent", conversion.hasRenderableSampledAudio());
        MldMidiPlayback playback = conversion.createMidiPlayback();
        eq("linear MIDI segment count", 1, playback.getSegmentCount());
        eq("linear MIDI loop segment", -1, playback.getLoopSegmentIndex());
        try {
            conversion.renderSampledPcm16();
            throw new AssertionError("A melody with no samples must reject PCM rendering");
        } catch (IllegalStateException expected) {
            // No sampled audio is available.
        }
    }

    private static void loopedMelodyConversion() throws Exception {
        MldMidiPlayback audible = loopPlayback(true);
        eq("audible intro segment count", 2, audible.getSegmentCount());
        eq("audible intro loop segment", 1, audible.getLoopSegmentIndex());
        eq("first pass includes the intro and loop", 801L, audible.createSegmentSequence(0).getTickLength());
        eq("repeat contains only the loop", 401L, audible.createSegmentSequence(1).getTickLength());

        MldMidiPlayback silent = loopPlayback(false);
        eq("silent intro folded segment count", 1, silent.getSegmentCount());
        eq("silent intro folded loop segment", 0, silent.getLoopSegmentIndex());
        eq("silent intro omitted from the first pass", 401L, silent.createSegmentSequence(0).getTickLength());
    }

    private static MldConversion melody(byte[] track) throws Exception {
        byte[] mld = new MldWriter().writeMelody("0301", null, false, -1, Collections.singletonList(track));
        return MldConverter.convert(mld);
    }

    private static MldMidiPlayback loopPlayback(boolean audibleIntro) throws Exception {
        ByteArrayOutputStream track = new ByteArrayOutputStream();
        if (audibleIntro) track.write(new byte[] {0, 0x05, 4});
        track.write(new byte[] {
                10, (byte) 0xFF, (byte) 0xDD, 0,
                2, 0x09, 4,
                8, (byte) 0xFF, (byte) 0xDD, 1
        });
        return melody(track.toByteArray()).createMidiPlayback();
    }

    private static void yes(String label, boolean value) {
        if (!value) throw new AssertionError(label + ": expected true");
    }

    private static void no(String label, boolean value) {
        if (value) throw new AssertionError(label + ": expected false");
    }

    private static void eq(String label, long expected, long actual) {
        if (expected != actual) throw new AssertionError(label + ": expected " + expected + ", got " + actual);
    }
}
