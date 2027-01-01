package audio;

import static mld.semantic.SemanticTestSupport.compile;

import java.io.ByteArrayOutputStream;
import java.io.DataOutputStream;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.function.IntPredicate;
import java.util.zip.CRC32;

import mld.compile.MldCompiler;
import mld.decode.DecodedTrack;
import mld.decode.MachineDependentEvent;
import mld.decode.NoteEvent;
import mld.decode.ResourceEvent;
import mld.decode.SystemEvent;
import mld.decode.TrackDecoder;
import mld.decode.TrackEvent;
import mld.format.MldDocument;
import mld.format.TopLevelChunk;
import mld.semantic.AudioProgram;
import mld.semantic.Diagnostic;
import mld.semantic.MachineSynthCommand;
import mld.semantic.MelodyProgram;
import mld.semantic.NativeCompiler;
import mld.semantic.NativeLoopRuntime;
import mld.semantic.NativeProgram;
import mld.semantic.RohmCommand;
import mld.semantic.SemanticTestSupport;

/** Deterministic codec, mixer, and sampled playback regressions. */
public final class AudioRendererAudit {
    public static void main(String[] args) throws IOException {
        auditVerifiedDecoderVector();
        auditMfi8001ProfileFraming();
        auditAdpcmVectors();
        auditMachine8000Playback();
        auditLegacyNecPlayback();
        auditMfi8002ProfileAndRendererWiring();
        auditMfi8002ControlClosure();
        auditNativeVoicePoolLimit();
        Sfx8001FixtureVectors.audit();
        Sfx8001TwoBitFixtureVectors.audit();
        auditVerifiedMixerVectors();
        auditMixedPlaybackBalance();
        auditVerifiedLegacyRendererWiring();
        auditActiveAdatRendererWiring();
        auditAdatSelectorSubchunks();
        auditAdatSharedSlotCache();
        auditCrossCodecFirstDecode();
        auditFtSynthesis();
        auditFtFactory();
        auditFtVoiceLimit();
        auditNormalSynthReplacement();
        auditRohmFactory();
        auditRohmControls();
        auditRohmTones();
        auditMfi4DirectAdatPlayback();
        auditActiveAdatTwoBitMatrix();
        auditActiveAdatResourceStop();
        auditActiveAdatResourceLevelOwnership();
        auditActiveAdatLiveChannelControls();
        auditSharedLogicalSampledChannelOwners();
        auditSampledRoutes();
        auditChannelConfigRouting();
        auditAuxiliary3dPlayback();
        auditAuxiliary3dNativeLoops();
        auditFixedAndOutOfRangeRoutes();
        auditMachineDurationLimit();
        auditZeroDurationSampledStart();
        auditMachine8001TwoBitRuntime();
        auditMachineLiveControls();
        auditLegacyMachineControlVersionGate();
        auditLightweightLinearDuration();
        auditVoiceStartStateAndTiming();
        auditUnverifiedControlDoesNotPolluteVerifiedMix();
        auditAudioProfileMetadataDoesNotGateRenderer();
        auditMixedUnsupportedProgramFailsClosed();
        auditSampledInfiniteLoopClock();
        auditEvolvingSampledLoop();
        auditEvolvingFtSynthLoop();
        auditFractionalLoopFramePhase();
        auditStrictRendererBoundary();
        System.out.println("AudioRendererAudit: PASS");
    }

    private static void auditFtSynthesis() throws IOException {
        AudioRenderer renderer = new AudioRenderer();
        MldCompiler compiler = new MldCompiler();
        auditFtAmplitudeEnvelope(compiler);
        auditFtLfo(renderer, compiler);
        auditFtPitchBends();
        NativeProgram uploaded = compiler.compile(ftFixture(false, false, false)).getNativeProgram();
        AudioPlaybackSource source = renderer.preparePlayback(uploaded);
        eq("FT sample rate", 32000, source.getSampleRate());
        if (!source.rendersNote(uploaded.melody.notes.get(0).order)) {
            fail("FT custom playback", "native PCM must own the bound note");
        }
        assertSynthPcmPrefix("FT upload, oscillator, gate and release", source.renderLinear(), 4096, 0x6C2A5ABBL);
        NativeProgram reselected = compiler.compile(ftFixture(false, false, false,
                new int[] {0x11, 0, 0x10, 0, 1, 0, 0, 0, 0, 60})).getNativeProgram();
        assertSynthPcmPrefix("Reselecting an uploaded FT waveform retains oscillator tuning",
                renderer.render(reselected), 4096, 0x6C2A5ABBL);
        assertSilent("FT zero waveform", renderer.render(
                compiler.compile(ftFixture(true, false, false)).getNativeProgram()));
        NativeProgram auxiliary = compiler.compile(ftFixture(false, true, false)).getNativeProgram();
        assertSynthPcmPrefix("FT delayed auxiliary voice with pan and tuning",
                renderer.render(auxiliary), 3968, 0xF0DB7ED2L);
        auditFtTransport(renderer, auxiliary);
        NativeProgram dual = compiler.compile(ftFixture(false, false, true)).getNativeProgram();
        assertSynthPcmPrefix("FT complete patch block with two oscillators", renderer.render(dual), 4096, 0x4FBDFA97L);
        byte[] factoryTrack = {
            0, (byte)0xFF, (byte)0xFF, 0, 14, 0x71, (byte)0x92, 0x40, (byte)0x80,
            0, 10, 0, 0, 0, 63, 0x1F, 2, 0, 0,
            0, 15, 20, 0, (byte)0xFF, (byte)0xDF, 0
        };
        NativeProgram factory = compiler.compile(trackFile(factoryTrack)).getNativeProgram();
        assertSynthPcmPrefix("Bundled FT factory auxiliary voice", renderer.render(factory), 4096, 0xD6E92368L);
        NativeProgram routed = compiler.compile(withThrd(trackFile(factoryTrack), 0, 0, 1)).getNativeProgram();
        assertSynthPcmPrefix("FT auxiliary part keeps the main stereo bus", renderer.render(routed), 4096, 0xD6E92368L);
        byte[] heldTrack = {
                0, (byte)0xFF, (byte)0xFF, 0, 6, 0x71, (byte)0x92, 0x41, 1, 60, 0,
                0, 15, 50, 20, (byte)0xFF, (byte)0xB0, 0, 80, (byte)0xFF, (byte)0xDF, 0
        };
        StereoPcm muted = renderer.render(compiler.compile(trackFile(heldTrack)).getNativeProgram());
        assertSignalInRange("FT note sounds before master mute", muted, 0, 4096);
        short[] mutedSamples = muted.copyInterleavedPcm16();
        for (int i = 6656 * 2; i < 12000 * 2; i++) {
            if (mutedSamples[i] != 0) fail("FT master mute while held", Integer.toString(i));
        }
    }

    private static void auditFtFactory() throws IOException {
        AudioRenderer renderer = AudioRenderer.fuetrek();
        // PCM16 from the reference synthesizer, including the release after block 20.
        assertFtPreset(0, 2, 60, false, 0xDBFF1C14L);
        assertFtPreset(2, 2, 60, false, 0xF3582F08L);
        assertFtPreset(0, 7, 60, false, 0x6A36B61EL);
        assertFtPreset(3, 63, 60, false, 0x40DF7633L);
        assertFtPreset(52, 0, 66, true, 0x4FCBA312L);
        assertFtPreset(52, 0, 67, true, 0xD3F20DD3L);
        assertFtPreset(4, 0, 46, true, 0xB5EFFE6BL);
        assertFtPreset(2, 0, 46, true, 0x3CE0DFAFL);

        MldCompiler compiler = new MldCompiler();
        NativeProgram pending = compiler.compile(trackFile(new byte[] {
                0, -1, (byte)0xE0, 2, 0, -1, (byte)0xE1, 2, 0, 15, 8, 20, -1, (byte)0xDF, 0
        })).getNativeProgram();
        assertSynthPcmPrefix("FT pending bank waits for program change", renderer.render(pending), 4096, 0xDBFF1C14L);

        NativeProgram cross = compiler.compile(trackFile(new byte[] {
                0, -1, (byte)0xBA, 1, 0, 11, 8, 4, -1, (byte)0xE5, 9, 0, 7, 4, 20, -1, (byte)0xDF, 0
        })).getNativeProgram();
        assertSynthPcmPrefix("FT channel 9 cuts off channel 0", renderer.render(cross), 4096, 0xB3FF4D52L);

        NativeProgram sustained = compiler.compile(trackFile(new byte[] {
                0, 15, 4, 2, -1, -1, 0, 4, 0x31, 0x10, 12, 127, 38, -1, (byte)0xDF, 0
        })).getNativeProgram();
        NativeProgram longNote = compiler.compile(trackFile(new byte[] {
                0, 15, 40, 40, -1, (byte)0xDF, 0
        })).getNativeProgram();
        eqShorts("FT final pedal holds through the rest of the song",
                Arrays.copyOf(renderer.render(longNote).copyInterleavedPcm16(), 24000),
                Arrays.copyOf(renderer.render(sustained).copyInterleavedPcm16(), 24000));

        NativeProgram held = factoryControls(0);
        NativeProgram drums = factoryControls(42);
        assertSynthPcmPrefix("FT held piano and controllers", renderer.render(held), 8192, 0x0EB36FC4L);
        assertSynthPcmPrefix("FT closed hi-hat fades open hi-hat", renderer.render(drums), 8192, 0x4E51D05FL);
        assertSynthPcmPrefix("FT pedal hi-hat stops open hi-hat", renderer.render(factoryControls(44)), 8192, 0xE902954FL);
        assertSynthPcmPrefix("FT crash leaves hi-hat sounding", renderer.render(factoryControls(49)), 8192, 0x85724651L);

        NativeProgram unbound = compiler.compile(ftFixture(false, false, false,
                new int[] {0x12, 0, 0, 4, 0, 0, 0, 0})).getNativeProgram();
        NativeProgram plain = compiler.compile(trackFile(new byte[] {
                0, -1, (byte)0xCB, 125, 0, 15, 16, 0, -1, (byte)0xDF, 0
        })).getNativeProgram();
        eqShorts("FT unbound instrument uses factory tone", renderer.render(plain).copyInterleavedPcm16(),
                renderer.render(unbound).copyInterleavedPcm16());
        NativeProgram custom = compiler.compile(ftFixture(false, true, false)).getNativeProgram();
        assertSynthPcmPrefix("FT custom and delayed voices", renderer.render(custom), 3968, 0xF0DB7ED2L);
        assertSynthPcmPrefix("FT direct slot 0", renderer.render(
                compiler.compile(ftDirectSlot()).getNativeProgram()), 4096, 0x6C2A5ABBL);

        AudioPlaybackSource source = renderer.preparePlayback(drums);
        AudioPcmTimeline live = source.forTransport(0, source.getLinearDurationMicros());
        short[] expected = renderer.render(drums).copyInterleavedPcm16();
        eqLong("FT live length", expected.length / 2, live.getTotalFrames());
        for (int start = 0; start < live.getTotalFrames(); start += 509) {
            checkWindow("FT playback", expected, start, live.renderFrames(start, 509));
        }
        checkWindow("FT backward seek", expected, 1400, live.renderFrames(1400, 513));
    }

    private static void assertFtPreset(int bank, int program, int key, boolean drum, long expected) throws IOException {
        NativeProgram song = new MldCompiler().compile(trackFile(new byte[] {
                0, -1, (byte)0xBA, (byte)(drum ? 1 : 0), 0, -1, (byte)0xE1, (byte)bank,
                0, -1, (byte)0xE0, (byte)program, 0, (byte)(key - (drum ? 35 : 45)), 8, 20, -1, (byte)0xDF, 0
        })).getNativeProgram();
        assertSynthPcmPrefix("FT bank " + bank + " program " + program + " key " + key,
                AudioRenderer.fuetrek().render(song), 4096, expected);
    }

    private static void auditFtVoiceLimit() throws IOException {
        ByteArrayOutputStream track = new ByteArrayOutputStream();
        for (int channel = 0; channel < 3; channel++) {
            for (int pitch = 0; pitch < 32; pitch++) {
                int gate = channel == 0 && pitch == 4 ? 2 : 12;
                track.write(new byte[] {0, (byte)(channel * 64 + pitch), (byte)gate});
            }
        }
        // The 97th note replaces the fifth voice, which has already entered release.
        track.write(new byte[] {4, 33, 8, 8, -1, (byte)0xDF, 0});
        NativeProgram program = new MldCompiler().compile(trackFile(track.toByteArray())).getNativeProgram();
        assertSynthPcmPrefix("FT voice limit", AudioRenderer.fuetrek().render(program), 3072, 0xDD19846FL);
    }

    private static void auditFtTransport(AudioRenderer renderer, NativeProgram program) {
        // Overlap a delayed voice with the next pass, off the 4 ms synth grid.
        long passMicros = 78740L;
        List<AudioPlaybackSource.Voice> voices = new ArrayList<AudioPlaybackSource.Voice>();
        FtSynthRenderer.render(program, voices, null);
        AudioPcmTimeline reference = new AudioPcmTimeline(voices, 2, passMicros, 0L, null, null, null, null);
        AudioPlaybackSource source = renderer.preparePlayback(program);
        AudioPcmTimeline live = source.forTransport(2, passMicros);
        eq("FT release duration", (int) reference.getTotalFrames(), (int) live.getTotalFrames());
        for (int start = 0; start < reference.getTotalFrames(); start += 509) {
            if (!Arrays.equals(reference.renderFrames(start, 509), live.renderFrames(start, 509))) {
                fail("FT streamed release and repeat", Integer.toString(start));
            }
        }
        long seek = live.frameAtMicros(passMicros);
        if (!Arrays.equals(reference.renderFrames(seek, 2048, passMicros), live.renderFrames(seek, 2048, passMicros))) {
            fail("FT seek", "notes from before the seek leaked into the new pass");
        }
        if (!Arrays.equals(reference.renderFrames(seek, 2048), live.renderFrames(seek, 2048))) {
            fail("FT replay", "missing notes sustained across the pass boundary");
        }
    }

    private static void auditFtAmplitudeEnvelope(MldCompiler compiler) throws IOException {
        ByteArrayOutputStream bytes = new ByteArrayOutputStream();
        DataOutputStream track = new DataOutputStream(bytes);
        ftEvent(track, 0x11, 0, 0x40, 0, 0x35, 0xE4, 0x3F, 0xC8, 0x3F, 0x60, 110);
        track.write(new byte[] {0, (byte)0xFF, (byte)0xDF, 0});
        NativeProgram program = compiler.compile(trackFile(bytes.toByteArray())).getNativeProgram();
        FtSynthPatch patch = new FtSynthPatch();
        patch.apply(program.melody.machineSynthCommands.get(0).patchCommand.edits.get(0));
        eq("FT attack rounds 1401 up to 1680", 1680 << 4, patch.attack);
        eq("FT decay retains 2034", 2034, patch.decay);
        eq("FT release retains 2008", 2008, patch.release);
        eq("FT sustain level", 23 << 10, patch.sustain);
    }

    private static void auditFtLfo(AudioRenderer renderer, MldCompiler compiler) throws IOException {
        NativeProgram steady = compiler.compile(ftFixture(false, false, false)).getNativeProgram();
        NativeProgram vibrato = compiler.compile(ftFixture(false, false, false,
                new int[] {0x11, 0, 0x61, 0, 0x23, 0x10}, // Rate 49.
                new int[] {0x11, 0, 0x62, 0, 0x20, 0x50}, // Pitch depth 5.
                new int[] {0x11, 0, 0x64, 0, 2})).getNativeProgram(); // Delay 192 ms.
        int onset = 6144 * 2;
        short[] reference = renderer.render(steady).copyInterleavedPcm16();
        short[] actual = renderer.render(vibrato).copyInterleavedPcm16();
        eqShorts("FT vibrato leaves the first 192 ms steady",
                Arrays.copyOf(reference, onset), Arrays.copyOf(actual, onset));
        int end = Math.min(reference.length, actual.length);
        for (int i = onset; i < end; i++) {
            if (reference[i] != actual[i]) return;
        }
        fail("FT vibrato changes pitch after the delay", "no difference in PCM");
    }

    private static void auditFtPitchBends() {
        byte[] wave = {0, 16, 23, 25, 24, 15, 3, -8, -14, -22, -25, -23, -11, 5, 11, 19, 6, 0, 16, 23, 25};
        FtSynthPatch patch = new FtSynthPatch();
        patch.first = new FtSynthPatch.Wave(wave, 0, 17 << 12, 64, 1024, 0);
        patch.second = new FtSynthPatch.Wave(wave, 0, 17 << 12, 58, 1000, 0);
        patch.firstGain = 511;
        patch.secondGain = 180;
        patch.level = 52;
        patch.attack = 1680 << 4;
        patch.decay = 1984;
        patch.release = 1932;
        patch.sustain = 25 << 10;
        patch.filterAttack = 900 << 4;
        patch.filterDecay = 1900;
        patch.filterRelease = 1980;
        patch.filterSustain = 16 << 10;
        patch.cutoff = 900 << 4;
        patch.resonance = -749;
        patch.filterDepth = 960;
        patch.lfoRate = 40;
        patch.lfoPitch = 179;
        patch.lfoAmplitude = 20;

        FtSynthVoice high = new FtSynthVoice(patch, 119, 10 << 16, 12);
        FtSynthPatch fixedPatch = patch.copy();
        fixedPatch.fixedKey = 72;
        fixedPatch.lfoDelay = 1;
        FtSynthVoice fixed = new FtSynthVoice(fixedPatch, 64, 0, 12);
        high.gain(21000, 14000);
        fixed.gain(21000, 14000);

        // Packed stereo samples for the original FT engine at the same synthesis phases.
        for (int frame = 0; frame <= 1172; frame++) {
            if (frame == 1147) fixed.pitch(-(2 * 65536 + 32768));
            int phase = (frame + 120) & 127;
            int highPcm = high.nextFrame(phase);
            int fixedPcm = fixed.nextFrame(phase);
            if (frame == 2) eq("FT oscillator reads the bent key as a signed byte", 0x3DD93DD9, highPcm);
            if (frame == 1172) eq("FT bend uses the incoming key after a fixed-key start", 0x9C229C22, fixedPcm);
        }
    }

    private static void auditNormalSynthReplacement() throws IOException {
        AudioRenderer renderer = new AudioRenderer();
        MldCompiler compiler = new MldCompiler();
        int[] register = {0x71, 0x12, 7, 0, 4, 0x80, 0, 0, 4};
        for (int[] command : new int[][] {
                register,
                {0x31, 0x32, 7, 0, 4, 0x80, 0, 0, 4},
                {0x71, 0x93, 3, 0, 0, 4, 25},
                {0x31, 0x10, 4, 0, 4},
                {0x31, 0x10, 5, 0, 4},
                {0x11, 1, 0xF0, 4, 1, 0, 4, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0},
                Arrays.copyOf(new int[] {0x11, 1, 0xF0, 4, 2, 0, 4}, 38),
                {0x11, 1, 0xF0, 5, 0, 4, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0}
        }) {
            ByteArrayOutputStream bytes = new ByteArrayOutputStream();
            DataOutputStream track = new DataOutputStream(bytes);
            track.write(new byte[] {0, (byte)0xFF, (byte)0xE0, 4});
            synthMachineEvent(track, command);
            track.write(new byte[] {0, 15, 30, 120, (byte)0xFF, (byte)0xDF, 0});
            NativeProgram program = compiler.compile(trackFile(bytes.toByteArray())).getNativeProgram();
            AudioPlaybackSource source = renderer.preparePlayback(program);
            if (!renderer.hasRenderableAudio(program) || renderer.hasPlayableAudio(program)
                    || source.rendersNote(program.melody.notes.get(0).order)) {
                fail("normal synth replacement", Arrays.toString(command));
            }
            assertSilent("normal synth playback PCM " + Arrays.toString(command), source.renderLinear());
            assertSynthPcmPrefix("normal synth factory piano " + Arrays.toString(command),
                    renderer.render(program), 16384, 0xB1A2C037L);
        }

        ByteArrayOutputStream bytes = new ByteArrayOutputStream();
        DataOutputStream track = new DataOutputStream(bytes);
        track.write(new byte[] {0, (byte)0xFF, (byte)0xE0, 4});
        synthMachineEvent(track, register);
        track.write(new byte[] {
                0, 15, 40,
                13, (byte)0xFF, (byte)0xE3, 6,
                8, (byte)0xFF, (byte)0xE2, 33,
                3, (byte)0xFF, (byte)0xB0, 92,
                4, (byte)0xFF, (byte)0xB1, 82,
                120, (byte)0xFF, (byte)0xDF, 0
        });
        assertSynthPcmPrefix("normal synth held note receives pan and level",
                renderer.render(compiler.compile(trackFile(bytes.toByteArray())).getNativeProgram()),
                16000, 0xC1C99F90L);

        bytes.reset();
        track.write(new byte[] {0, (byte)0xFF, (byte)0xE0, 4});
        synthMachineEvent(track, register);
        track.write(new byte[] {
                0, 15, 37,
                8, (byte)0xFF, (byte)0xE7, 12,
                2, (byte)0xFF, (byte)0xE4, 52,
                3, (byte)0xFF, (byte)0xE9, 43,
                2, (byte)0xFF, (byte)0xE8, 39,
                3, (byte)0xFF, (byte)0xEA, 48,
                120, (byte)0xFF, (byte)0xDF, 0
        });
        assertSynthPcmPrefix("normal synth held note receives pitch and modulation",
                renderer.render(compiler.compile(trackFile(bytes.toByteArray())).getNativeProgram()),
                16000, 0xB0306178L);

        bytes.reset();
        track.write(new byte[] {
                0, (byte)0xFF, (byte)0xE5, 9,
                0, (byte)0xFF, (byte)0xBA, 73,
                0, (byte)0xFF, (byte)0xE1, 2
        });
        synthMachineEvent(track, 0x71, 0x12, 7, 0, 4, 0x80, 1, 2, 25);
        track.write(new byte[] {0, 25, 1, 120, (byte)0xFF, (byte)0xDF, 0});
        assertSynthPcmPrefix("normal synth bass drum uses both layers and retains native release matching",
                renderer.render(compiler.compile(trackFile(bytes.toByteArray())).getNativeProgram()),
                16384, 0x77F7760BL);
    }

    private static void auditRohmFactory() throws IOException {
        // Compare 40 stereo blocks with the reference synthesizer, releasing the note at block 28.
        long[] drum = {0xDD34507FL, 0x44F0A5FAL, 0x5E4706E8L, 0xDD34507FL, 0xBD552CD5L};
        for (int set = 0; set < drum.length; set++) {
            RohmPresetBank bank = RohmPresetBank.bundled(set);
            assertRohmVoice(bank.lookup(120, 0, 36, 0), 36, drum[set]);
            if (set == 0) {
                assertRohmVoice(bank.lookup(121, 108, 120, 1), 120, 0xA3E9862CL);
                assertRohmVoice(bank.lookup(121, 3, 120, 1), 120, 0xAFBCCA83L);
                if (bank.lookup(120, 0, 34, 0) != null || bank.lookup(121, 0, 8, 0) != null
                        || bank.lookup(121, 0, 44, 0) == bank.lookup(121, 0, 45, 0)) {
                    fail("ROHM tone boundaries", "invalid drum key or piano split");
                }
            }
        }

        MldCompiler compiler = new MldCompiler();
        AudioRenderer renderer = AudioRenderer.rohm(0);
        assertRohmDrumBank(renderer, 52, 0, 66, 0xC65DAF3BL);
        assertRohmDrumBank(renderer, 52, 0, 67, 0x339E2665L);
        assertRohmDrumBank(renderer, 54, 0, 46, 0x54794585L);
        assertRohmDrumBank(renderer, 54, 9, 46, 0xC04E4588L);

        NativeProgram program = compiler.compile(trackFile(new byte[] {
                0, (byte)0xFF, (byte)0xE1, 2, 0, 15, 8,
                10, (byte)0xFF, (byte)0xE0, 3, 0, 19, 23,
                6, (byte)0xFF, (byte)0xEA, 28, 40, (byte)0xFF, (byte)0xDF, 0
        })).getNativeProgram();
        eq("melodic E1 waits for E0", 125, program.melody.noteActions.get(0).appliedPatch.kind);
        eq("E0 applies the pending bank", 121, program.melody.noteActions.get(2).appliedPatch.kind);
        StereoPcm linear = renderer.render(program);
        assertSignalInRange("ROHM ordinary melody", linear, 0, 2048);
        AudioPlaybackSource source = renderer.preparePlayback(program);
        AudioPcmTimeline live = source.forTransport(0, source.getLinearDurationMicros());
        eqLong("ROHM live length", linear.getFrameCount(), live.getTotalFrames());
        for (int start = 0; start < linear.getFrameCount(); start += 509) {
            byte[] chunk = live.renderFrames(start, 509);
            for (int i = 0; i < chunk.length; i += 2) {
                short sample = (short)((chunk[i] & 255) | (chunk[i + 1] << 8));
                eq("ROHM streamed samples", linear.sampleAt(start * 2 + i / 2), sample);
            }
        }
        if (!Arrays.equals(live.renderFrames(1, 512, 1L), new byte[2048])
                || Arrays.equals(live.renderFrames(1, 512), new byte[2048])) {
            fail("ROHM seek", "incorrect note ownership after backward seek");
        }

        NativeProgram loop = compile(Arrays.<TrackEvent>asList(
                system(0, 0, 0xDD, 0), new NoteEvent(0, 1, 1, 1, 15, 0, 15, 3, 63, 0, 0),
                system(2, 9, 0xDD, 1)), 9);
        AudioPlaybackSource looping = AudioRenderer.rohm(1).preparePlayback(loop);
        NativeLoopRuntime.Cycle cycle = loop.nativeLoop.openRuntime().nextCycle();
        if (!looping.liveSynthNotes().apply(cycle).test(cycle.program.melody.noteActions.get(0).order)) {
            fail("ROHM loop", "cycle note was not claimed");
        }
        AudioPcmTimeline timeline = looping.forTransport(0, looping.getLinearDurationMicros());
        int count = (int)timeline.frameAtMicros(cycle.transportEndMicros);
        byte[] whole = timeline.renderFrames(0, count);
        int boundary = (int)timeline.frameAtMicros(cycle.transportStartMicros);
        if (Arrays.equals(Arrays.copyOfRange(whole, boundary * 4, whole.length), new byte[whole.length - boundary * 4])) {
            fail("ROHM loop", "silent second pass");
        }
        for (int i = 0; i < count; i += 97) {
            int end = Math.min(count, i + 97);
            if (!Arrays.equals(Arrays.copyOfRange(whole, i * 4, end * 4), timeline.renderFrames(i, end - i))) {
                fail("ROHM loop split block", Integer.toString(i));
            }
        }
    }

    private static void assertRohmDrumBank(AudioRenderer renderer, int bank, int channel, int key,
            long expected) throws IOException {
        NativeProgram program = new MldCompiler().compile(trackFile(new byte[] {
                0, -1, (byte)0xE5, (byte)channel, 0, -1, (byte)0xBA, (byte)(channel * 8 + 1),
                0, -1, (byte)0xE1, (byte)bank, 0, -1, (byte)0xE0, 5, 0, (byte)(key - 35), 6,
                2, -1, (byte)0xE3, 42, 2, -1, (byte)0xE2, 47, 20, -1, (byte)0xDF, 0
        })).getNativeProgram();
        assertSynthPcmPrefix("ROHM bank " + bank + " channel " + channel + " key " + key,
                renderer.render(program), 2048, expected);
    }

    private static void auditRohmControls() throws IOException {
        // Reference PCM16 from 64 stereo blocks per set, shifted right by six bits.
        long[] piano = {0x1A52BF96L, 0x72613C3FL, 0xF45268F6L, 0x72613C3FL, 0x72613C3FL};
        long[] hats = {0xBD099F12L, 0x798C2262L, 0x2BEDCDA6L, 0xBD099F12L, 0xBD099F12L};
        NativeProgram melody = factoryControls(0);
        NativeProgram drums = factoryControls(42);
        for (int set = 0; set < piano.length; set++) {
            AudioRenderer renderer = AudioRenderer.rohm(set);
            assertSynthPcmPrefix("ROHM held piano " + set, renderer.render(melody), 8192, piano[set]);
            assertSynthPcmPrefix("ROHM hi-hat pan and choke " + set, renderer.render(drums), 8192, hats[set]);
        }
    }

    private static NativeProgram factoryControls(int secondDrum) throws IOException {
        boolean drums = secondDrum != 0;
        ByteArrayOutputStream track = new ByteArrayOutputStream();
        track.write(new byte[] {
                0, -1, (byte)0xBA, (byte)(drums ? 1 : 0), 0, -1, (byte)0xE1, 2, 0, -1, (byte)0xE0, 0,
                0, (byte)(drums ? 11 : 15), 18,
                2, -1, (byte)0xE3, 42, 2, -1, (byte)0xE2, 47,
                2, -1, (byte)0xB0, 85, 2, -1, (byte)0xB1, 53
        });
        if (drums) track.write(new byte[] {2, (byte)(secondDrum - 35), 8});
        else track.write(new byte[] {2, -1, (byte)0xE9, 32});
        track.write(new byte[] {
                2, -1, (byte)0xEA, 60, 2, -1, (byte)0xE7, 5, 0, -1, (byte)0xE4, 48,
                2, -1, -1, 0, 4, 0x31, 0x10, 12, 127, 4, -1, -1, 0, 4, 0x31, 0x10, 12, 0,
                20, -1, (byte)0xDF, 0
        });
        return new MldCompiler().compile(trackFile(track.toByteArray())).getNativeProgram();
    }

    private static void auditRohmTones() throws IOException {
        // Signed triangle, at byte offset 4. Reference output uses sound set 0.
        int[] wave = {0x41, 0x90, 0, 4, 0, 18, 0, 30, 60, 90, 120, 90, 60, 30,
                0, -30, -60, -90, -120, -90, -60, -30, 0, 30};
        int[] descriptor = {0x41, 0x91, 0, 10, 0x80, 1, 0, 0, 0, 16, 0x34, 0x62, 0, 0x9C};
        int[] tone = {0x41, 0x92, 0, 32, 255, 0xC8, 60, 0, 0, 44, 0, 0, 0, 0, 0, 0, 0,
                128, 128, 128, 128, 127, 0, 0, 0, 128, 128, 128, 128, 0, 0, 40, 0, 127, 127, 0};
        ByteArrayOutputStream bytes = new ByteArrayOutputStream();
        DataOutputStream track = new DataOutputStream(bytes);
        int[] preset = tone.clone();
        preset[2] = 7 * 32;
        preset[5] = 0;
        synthMachineEvent(track, preset);
        synthMachineEvent(track, 0x41, 0x94, 1);
        synthMachineEvent(track, wave);
        synthMachineEvent(track, descriptor);
        synthMachineEvent(track, tone);
        synthMachineEvent(track, 0x41, 0x93, 7, 0, 2, 4, 0);
        synthMachineEvent(track, 0x41, 0x94, 0);
        synthMachineEvent(track, 0x41, 0x93, 8, 0, 2, 3, 0);
        track.write(new byte[] {
                0, (byte)0xFF, (byte)0xE1, 2, 0, (byte)0xFF, (byte)0xE0, 3, 0, 15, 8,
                10, (byte)0xFF, (byte)0xE0, 4, 0, 15, 8,
                10, (byte)0xFF, (byte)0xE1, 54, 0, (byte)0xFF, (byte)0xE0, 8, 0, 15, 8});
        synthMachineEvent(track, 0x41, 0x93, 8, 1, 4, 0, 3);
        track.write(new byte[] {
                10, (byte)0xFF, (byte)0xE1, 2, 0, (byte)0xFF, (byte)0xE0, 3, 0, 15, 8,
                10, (byte)0xFF, (byte)0xE5, 9, 0, (byte)0xFF, (byte)0xE1, 4,
                0, (byte)0xFF, (byte)0xE0, 0, 0, 3, 8, 20, (byte)0xFF, (byte)0xDF, 0});
        MldCompiler compiler = new MldCompiler();
        NativeProgram program = compiler.compile(trackFile(bytes.toByteArray())).getNativeProgram();
        RohmPresetBank factory = RohmPresetBank.bundled(0);
        RohmToneBank bank = new RohmToneBank(factory);
        List<RohmToneBank.Tone> selected = new ArrayList<RohmToneBank.Tone>();
        for (SynthEvent event : SynthEvent.timeline(program, false, 0, Integer.MAX_VALUE)) {
            if (event.machine != null) bank.apply(event.machine.rohm);
            if (event.note != null && event.note.noteOn) selected.add(bank.select(event.note));
        }
        eq("ROHM selection count", 5, selected.size());
        assertRohmVoice(selected.get(0).first, 60, 0x5E3CF70EL);
        assertRohmVoice(selected.get(1).first, 60, 0xD3D0F722L);
        if (selected.get(0).second != null || selected.get(2).first != selected.get(0).first
                || selected.get(3).first != factory.lookup(121, 3, 60, 0)) {
            fail("ROHM groups", "direct slot, layer or reassignment mismatch");
        }
        eq("ROHM default percussion channel", 120, program.melody.noteActions.get(8).appliedPatch.kind);
        eq("ROHM drum kit", 25, program.melody.noteActions.get(8).appliedPatch.value);
        eq("ROHM drum key", 38, selected.get(4).key);
        assertRohmVoice(selected.get(4).first, 38, 0xA967D22CL);

        AudioRenderer renderer = AudioRenderer.rohm(0);
        StereoPcm pcm = renderer.render(program);
        AudioPlaybackSource source = renderer.preparePlayback(program);
        AudioPcmTimeline live = source.forTransport(0, source.getLinearDurationMicros());
        byte[] start = live.renderFrames(0, 512);
        assertSignalInRange("ROHM waveform", pcm, 0, 512);
        for (int i = 0; i < start.length; i += 2) {
            eq("ROHM live PCM", pcm.sampleAt(i / 2), (short)((start[i] & 255) | (start[i + 1] << 8)));
        }

        // Type 4 accepts nonzero factory indices. Wave 90 differs between sets 3 and 4.
        bytes.reset();
        preset[5] = 90;
        synthMachineEvent(track, preset);
        track.write(new byte[] {0, -1, (byte)0xE1, 54, 0, -1, (byte)0xE0, 7, 0, 15, 4, 8, -1, (byte)0xDF, 0});
        program = compiler.compile(trackFile(bytes.toByteArray())).getNativeProgram();
        long[] wave90 = {0x7CFA6C9AL, 0xA57CFBEAL, 0xC6D879CBL, 0x7CFA6C9AL, 0x034114B7L};
        for (int set = 0; set < wave90.length; set++) {
            bank = new RohmToneBank(RohmPresetBank.bundled(set));
            bank.apply(program.melody.machineSynthCommands.get(0).rohm);
            assertRohmVoice(bank.select(program.melody.noteActions.get(0)).first, 60, wave90[set]);
        }

        // Tone 8 reads descriptor 0. Replacing that descriptor must invalidate the cached region.
        bytes.reset();
        synthMachineEvent(track, wave);
        synthMachineEvent(track, descriptor);
        synthMachineEvent(track, 0x41, 0x94, 1);
        tone[5] = 0xC0;
        synthMachineEvent(track, tone);
        track.write(new byte[] {0, -1, (byte)0xE1, 54, 0, -1, (byte)0xE0, 8, 0, 15, 4});
        synthMachineEvent(track, 0x41, 0x94, 0);
        descriptor[7] = 16;
        synthMachineEvent(track, descriptor);
        track.write(new byte[] {8, 15, 4, 10, -1, (byte)0xDF, 0});
        program = compiler.compile(trackFile(bytes.toByteArray())).getNativeProgram();
        bank = new RohmToneBank(factory);
        for (SynthEvent event : SynthEvent.timeline(program, false, 0, Integer.MAX_VALUE)) {
            if (event.machine != null) bank.apply(event.machine.rohm);
            if (event.note != null && event.note.noteOn) {
                assertRohmVoice(bank.select(event.note).first, 60, event.tick == 0 ? 0x5E3CF70EL : 0x0B4172A6L);
            }
        }

        // No 93. Bank 54 reads the slot directly. The second note lacks the interpolation sample.
        for (int vendor : new int[] {0x21, 0x41, 0x61, 0x71, 0x81}) {
            bytes.reset();
            wave[0] = descriptor[0] = tone[0] = vendor;
            tone[5] = 0xC0;
            descriptor[7] = 16;
            synthMachineEvent(track, wave);
            synthMachineEvent(track, descriptor);
            synthMachineEvent(track, tone);
            track.write(new byte[] {0, (byte)0xFF, (byte)0xE1, 54, 0, (byte)0xFF, (byte)0xE0, 0, 0, 15, 4});
            descriptor[9] = 18;
            synthMachineEvent(track, descriptor);
            descriptor[9] = 16;
            track.write(new byte[] {8, 15, 4, 10, (byte)0xFF, (byte)0xDF, 0});
            program = compiler.compile(trackFile(bytes.toByteArray())).getNativeProgram();
            bank = new RohmToneBank(factory);
            for (SynthEvent event : SynthEvent.timeline(program, false, 0, Integer.MAX_VALUE)) {
                if (event.machine != null) bank.apply(event.machine.rohm);
                if (event.note == null || !event.note.noteOn) continue;
                RohmToneBank.Tone result = bank.select(event.note);
                if (event.tick == 0) assertRohmVoice(result.first, 60, 0x0B4172A6L);
                else if (result != null) fail("ROHM incomplete waveform", "read beyond uploaded data");
            }
        }

        // The loop repeats without uploading the filter/envelopes or the incomplete second slot.
        bytes.reset();
        wave[0] = descriptor[0] = 0x41;
        descriptor[7] = 0;
        synthMachineEvent(track, wave);
        synthMachineEvent(track, descriptor);
        synthMachineEvent(track, 0x41, 0x92, 0, 32, 255, 0xC0, 59, -12, 3, 45, 26, 9, 10, 5, 3, 10, 9,
                128, 132, 128, 146, 85, 12, 62, 51, 128, 126, 128, 162, 5, 100, 40, 0, 107, 127, 49);
        tone[0] = 0x41;
        tone[2] = 32;
        tone[5] = 0xC1;
        synthMachineEvent(track, tone);
        track.write(new byte[] {0, (byte)0xFF, (byte)0xE1, 54, 1, (byte)0xFF, (byte)0xDD, 0,
                1, (byte)0xFF, (byte)0xE0, 0, 0, 15, 4, 5, (byte)0xFF, (byte)0xE0, 1,
                0, 15, 4, 5, (byte)0xFF, (byte)0xDD, 1,
                0, (byte)0xFF, (byte)0xDF, 0});
        program = compiler.compile(trackFile(bytes.toByteArray())).getNativeProgram();
        bank = new RohmToneBank(factory);
        for (MachineSynthCommand command : program.melody.machineSynthCommands) bank.apply(command.rohm);
        assertRohmVoice(bank.select(program.melody.noteActions.get(0)).first, 60, 0xF6D926CBL);
        NativeLoopRuntime.Cycle cycle = program.nativeLoop.openRuntime().nextCycle();
        source = renderer.preparePlayback(program);
        IntPredicate claimed = source.liveSynthNotes().apply(cycle);
        if (!claimed.test(cycle.program.melody.noteActions.get(0).order)
                || claimed.test(cycle.program.melody.noteActions.get(2).order)) {
            fail("ROHM loop", "incorrect note ownership after the loop restarted");
        }

        bytes.reset();
        synthMachineEvent(track, 0x41, 0xB0, 1, 0, 2, 6, 0);
        synthMachineEvent(track, 0x41, 0x90, 0x1F, 0xFC, 0, 5, 1, 2, 3, 4, 5);
        synthMachineEvent(track, 0x41, 0x91, 0, 10);
        track.write(new byte[] {0, (byte)0xFF, (byte)0xDF, 0});
        program = compiler.compile(trackFile(bytes.toByteArray())).getNativeProgram();
        eq("ROHM preserved commands", 3, program.melody.machineSynthCommands.size());
        for (MachineSynthCommand command : program.melody.machineSynthCommands) {
            if (command.rohm.type != RohmCommand.Type.UNVERIFIED) fail("ROHM evidence", "executed invalid data");
        }
        eq("ROHM ignored commands", 0, SynthEvent.timeline(program, false, 0, Integer.MAX_VALUE).size());
    }

    private static void assertRohmVoice(NormalSynthVoice.Region region, int key, long expected) {
        NormalSynthVoice voice = new NormalSynthVoice(region, key, 0, 13, 4111, 5277);
        CRC32 crc = new CRC32();
        boolean active = true;
        for (int block = 0; block < 40; block++) {
            int[] samples = new int[256];
            if (block == 28) voice.release(false);
            if (active) active = voice.renderBlock(samples, 0);
            for (int sample : samples) {
                for (int shift = 0; shift < 32; shift += 8) crc.update(sample >>> shift);
            }
        }
        eqLong("ROHM native stereo bus", expected, crc.getValue());
    }

    private static void synthMachineEvent(DataOutputStream track, int... payload) throws IOException {
        track.write(new byte[] {0, (byte)0xFF, (byte)0xFF});
        track.writeShort(payload.length);
        for (int value : payload) track.writeByte(value);
    }

    private static byte[] ftFixture(boolean silent, boolean auxiliary, boolean bulk, int[]... edits) throws IOException {
        ByteArrayOutputStream bytes = new ByteArrayOutputStream();
        DataOutputStream track = new DataOutputStream(bytes);
        writeFtPatch(track, silent, auxiliary, bulk);
        ftEvent(track, 0x12, 0, 0, 4, 0x80, 0, 0, 0);
        for (int[] edit : edits) ftEvent(track, edit);
        track.write(new byte[] {0, 15, (byte)(auxiliary ? 20 : 16), 0, (byte)0xFF, (byte)0xDF, 0});
        return trackFile(bytes.toByteArray());
    }

    private static byte[] ftDirectSlot() throws IOException {
        ByteArrayOutputStream bytes = new ByteArrayOutputStream();
        DataOutputStream track = new DataOutputStream(bytes);
        writeFtPatch(track, false, false, false);
        track.write(new byte[] {0, -1, (byte)0xE1, 54, 0, -1, (byte)0xE0, 0,
                0, 15, 16, 0, -1, (byte)0xDF, 0});
        return trackFile(bytes.toByteArray());
    }

    private static void writeFtPatch(DataOutputStream track, boolean silent, boolean auxiliary, boolean bulk)
            throws IOException {
        if (auxiliary) {
            ftEvent(track, 0x92, 0x40, 0x80, 0, 10, 0, 0, 0, 63, 0x1F, 2, 0, 0);
        } else {
            track.write(new byte[] {0, (byte)0xFF, (byte)0xCB, 125});
        }
        ftEvent(track, 0x10, 0, 1, 0, 0, 16, 0, 0, 0, 0, 0, 12);
        int[] firstFragment = {0x10, 0, 2, 0, 8, 0, 64, 100, 64, 0, 192, 156, 192};
        int[] lastFragment = {0x10, 0, 3, 0, 8, 0, 64, 100, 64, 0, 192, 156, 192};
        if (silent) {
            Arrays.fill(firstFragment, 5, firstFragment.length, 0);
            Arrays.fill(lastFragment, 5, lastFragment.length, 0);
        }
        ftEvent(track, firstFragment);
        ftEvent(track, lastFragment);
        ftEvent(track, 0x11, 0, 0, 0);
        if (bulk) {
            ftEvent(track, 0x11, 1, 0, 0);
            ftEvent(track, 0x11, 1, 0x10, 0, 1, 0, 0, 0, 0, 60);
            ftEvent(track, 0x11, 1, 0x11, 0, 62, 55);
            ftEvent(track, 0x11, 0, 2, 0,
                    1, 0, 0, 0, 0, 60, 60, 44, 1, 127, 0x3F, 0xFF,
                    0x3F, 0xFF, 0, 0, 0x3F, 0xFF, 126, 0x20, 0, 0x20, 0, 0x20, 0, 64,
                    1, 0x3F, 0xFF, 0x3F, 0xFF, 0x20, 0, 60, 0x20, 0,
                    0, 0x20, 0, 0x20, 0, 0x20, 0, 0);
        } else {
            ftEvent(track, 0x11, 0, 0x10, 0, 1, 0, 0, 0, 0, 60);
            ftEvent(track, 0x11, 0, 0x11, 0, 60, 44);
            ftEvent(track, 0x11, 0, 0x21, 0, 127);
            ftEvent(track, 0x11, 0, 0x40, 0, 0x3F, 0xFF, 0, 0, 0x3F, 0xFF, 126);
            ftEvent(track, 0x11, 0, 0x52, 0, 0x3F, 0xFF);
            ftEvent(track, 0x11, 0, 0x53, 0, 0x3F, 0xFF);
            ftEvent(track, 0x11, 0, 0x51, 0, 1);
            ftEvent(track, 0x11, 0, 0x30, 0, 0x3F, 0xFF);
        }
    }

    private static byte[] trackFile(byte[] track) {
        int size = track.length;
        return ByteBuffer.allocate(21 + size)
                .putInt(0x6D656C6F).putInt(13 + size).putShort((short)0)
                .put(new byte[] {1, 1, 1}).putInt(0x74726163).putInt(size)
                .put(track).array();
    }

    private static byte[] withThrd(byte[] bytes, int... payload) {
        int headerLength = Math.max(3, ByteBuffer.wrap(bytes).getShort(8) & 0xFFFF);
        int end = 10 + headerLength;
        int chunkLength = 6 + payload.length;
        ByteBuffer file = ByteBuffer.allocate(bytes.length + chunkLength);
        file.put(bytes, 0, end);
        file.putInt(4, file.capacity() - 8);
        file.putShort(8, (short)(headerLength + chunkLength));
        file.putInt(0x74687264).putShort((short)payload.length);
        for (int value : payload) file.put((byte)value);
        return file.put(bytes, end, bytes.length - end).array();
    }

    private static void ftEvent(DataOutputStream track, int... body) throws IOException {
        track.write(new byte[] {0, (byte)0xFF, (byte)0xFF});
        track.writeShort(1 + body.length);
        track.writeByte(0x71);
        for (int value : body) track.writeByte(value);
    }

    private static void assertSynthPcmPrefix(String name, StereoPcm pcm, int frames, long expectedCrc) {
        short[] samples = pcm.copyInterleavedPcm16();
        if (samples.length < 2 * frames) fail(name, "PCM ends before the reference");
        CRC32 crc = new CRC32();
        for (int i = 0; i < 2 * frames; i++) {
            crc.update(samples[i] & 255);
            crc.update((samples[i] >> 8) & 255);
        }
        eq(name, (int)expectedCrc, (int)crc.getValue());
    }

    private static void auditVerifiedDecoderVector() {
        byte[] encoded = new byte[] {
                0x00, 0x12, 0x34, 0x56, 0x78,
                (byte) 0x9A, (byte) 0xBC, (byte) 0xDE, (byte) 0xF0
        };
        short[] expected = new short[] {
                0, 0, 16, 8, 36, 28, 68, 76, -132,
                468, -920, -1500, -1056, -1428, -620, -836, -332, -244
        };
        eqShorts("G.726 predictor vector", expected,
                MfiG726Decoder.decode4BitLittleEndian(encoded));

        eqShorts("MFiAudio G.726 reconstruction saturation", new short[] {
                88, 104, 128, 192, 260, 416, 640, 1128, 2244, 5008, 14620, 32764
        }, MfiG726Decoder.decode4BitLittleEndian(new byte[] {
                0x77, 0x77, 0x77, 0x77, 0x77, 0x77
        }));

        eqShorts("MFiAudio 2-bit G.726 predictor vector", new short[] {
                12, 12, 12, 12, -60, 16, 72, 24, 24, 80, -28, 32,
                -112, 200, 348, 616, 324, -724, -356, 1104, -1772, -3024,
                4344, -7392, 2896, -2788, -2092, -6192, -9544, -5400,
                9288, -5040, 3956, 1652, -2804, -1048
        }, MfiG726Decoder.decode2BitLittleEndian(new byte[] {
                0x00, 0x12, 0x34, 0x56, 0x78,
                (byte)0x9A, (byte)0xBC, (byte)0xDE, (byte)0xF0
        }));
    }

    private static void auditAdpcmVectors() {
        byte[] adpcm = {0x71, (byte)0x8F, (byte)0xED, (byte)0xC3, 1, 0x23, 0x27, (byte)0xAB};
        // Reference values cover decoding and conversion to the shared PCM cache.
        eq("0x8000 mono cache", 0x61762AF7,
                nativeCacheHash(Mfi8000Decoder.decode(adpcm, 8000, 4, 1), 1));
        eq("0x8000 stereo cache", 0x5534D47A,
                nativeCacheHash(Mfi8000Decoder.decode(adpcm, 16000, 4, 2), 2));
        eq("0x8000 single-byte stereo cache", 0xB111D292,
                nativeCacheHash(Mfi8000Decoder.decode(Arrays.copyOf(adpcm, 1), 16000, 4, 2), 2));

        byte[] imaStereo = {
            0x34, 0x12, 10, 0, (byte)0xCC, (byte)0xED, 88, 0,
            0x71, (byte)0x8F, (byte)0xED, (byte)0xC3, 1, 0x23, 0x27, (byte)0xAB
        };
        byte[] imaMono = new byte[512];
        System.arraycopy(imaStereo, 0, imaMono, 0, 4);
        System.arraycopy(adpcm, 0, imaMono, 4, adpcm.length);
        System.arraycopy(imaStereo, 4, imaMono, 256, 4);
        System.arraycopy(adpcm, 0, imaMono, 260, adpcm.length);
        eq("0x8003 mono multiblock cache", 0x54EFB46D,
                nativeCacheHash(Mfi8003Decoder.decode(imaMono, 8000, 4, 1), 1));
        eq("0x8003 stereo partial block cache", 0xA42E40C5,
                nativeCacheHash(Mfi8003Decoder.decode(imaStereo, 32000, 4, 2), 2));

        short[] source = {123, -321, 5432, -1000, 32767, -32768, 9000, 151, 0};
        eq("6400 Hz native phase cache", 0xCD459BBA,
                nativeCacheHash(MfiPcmCache.convert(source, 6400, 1), 1));
        eq("1280 Hz native phase accumulation", 0x6469CBAE,
                nativeCacheHash(MfiPcmCache.convert(source, 1280, 1), 1));
        List<TrackEvent> start = Collections.<TrackEvent>singletonList(
                resource(0, 0, 0x00, 0x00, 0x3C));
        AudioRenderer renderer = new AudioRenderer();
        NativeProgram ima = compile(activeAdatDocument(0x83, 32, 4, 10, imaStereo), start, 0);
        assertPcmHash("0x8003 active adat", renderer.render(ima), 32, 0x22332E2A);
        NativeProgram legacy = compile(activeAdatDocument(0x80, 16, 4, 10, adpcm), start, 0);
        assertPcmHash("0x8000 active adat", renderer.render(legacy), 16, 0x77BC0659);
        NativeProgram oddStereo = compile(
                activeAdatDocument(0x80, 16, 4, 10, Arrays.copyOf(adpcm, 7)), start, 0);
        assertPcmHash("0x8000 odd stereo active adat", renderer.render(oddStereo), 14, 0x08E2C003);
        NativeProgram awc = compile(activeAdatDocument(0x82, 2, 4, 1, repeatedEncoded(81)), start, 0);
        assertPcmHash("0x8002 active adat at 2 kHz", renderer.render(awc), 2592, 0xD677D9FD);

        imaStereo[6] = 89;
        NativeProgram invalidIma = compile(activeAdatDocument(0x83, 32, 4, 10, imaStereo), start, 0);
        assertPrepareRejected("0x8003 invalid initial index", invalidIma);
    }

    private static void auditLegacyNecPlayback() throws IOException {
        int[] expected = MfiPcmCache.convert(new short[] {46, 282, 548, 718}, 8000, 1)
                .copyInterleavedStereo();
        int[] actual = LegacyNecAdpcmDecoder.decode(new byte[] {0x71, 0x23}, 8000).copyInterleavedStereo();
        if (!Arrays.equals(expected, actual)) fail("NEC ADPCM", "unexpected low-nibble-first PCM");

        AudioRenderer renderer = new AudioRenderer();
        NativeProgram refreshed = new MldCompiler().compile(legacyNecFixture(true)).getNativeProgram();
        NativeProgram held = new MldCompiler().compile(legacyNecFixture(false)).getNativeProgram();
        StereoPcm pcm = renderer.render(refreshed);
        eqShorts("NEC gate refresh continues the original waveform",
                renderer.render(held).copyInterleavedPcm16(), pcm.copyInterleavedPcm16());
        assertSignalInRange("NEC refresh extends past the original gate", pcm,
                controlFrame(refreshed, 4), controlFrame(refreshed, 7));
        assertSilentRange("NEC gate expires", pcm, controlFrame(refreshed, 7), controlFrame(refreshed, 9));
        assertSignalInRange("NEC starts after expiry", pcm,
                controlFrame(refreshed, 9), controlFrame(refreshed, 11));
        assertSilentRange("NEC second gate expires", pcm,
                controlFrame(refreshed, 11), pcm.getFrameCount());
    }

    private static byte[] legacyNecFixture(boolean refresh) {
        byte[] encoded = repeatedEncoded(256);
        int trackSize = 4 + 10 + encoded.length + 9 + 10 + (refresh ? 10 : 4) + 10 + 4;
        ByteBuffer file = ByteBuffer.allocate(31 + trackSize);
        file.putInt(0x6D656C6F).putInt(file.capacity() - 8).putShort((short)13);
        file.put(new byte[] {1, 1, 1, 'v', 'e', 'r', 's', 0, 4, '0', '2', '0', '0'});
        file.putInt(0x74726163).putInt(trackSize);
        file.put(new byte[] {0, (byte)0xFF, (byte)0xCB, 125, 0, (byte)0xFF, (byte)0xFF});
        file.putShort((short)(5 + encoded.length));
        file.put(new byte[] {0x11, (byte)0xF0, 0x02, 1, 1}).put(encoded);
        file.put(new byte[] {0, (byte)0xFF, (byte)0xFF, 0, 4, 0x11, (byte)0xF2, 1, 0x3F});
        file.put(new byte[] {
            1, (byte)0xFF, (byte)0xFF, 0, 5, 0x11, (byte)0xF1, 0x20, 1, (byte)(refresh ? 3 : 6)
        });
        if (refresh) {
            file.put(new byte[] {2, (byte)0xFF, (byte)0xFF, 0, 5, 0x11, (byte)0xF1, 0x20, 1, 4});
        } else {
            file.put(new byte[] {2, (byte)0xFF, (byte)0xDE, 0});
        }
        file.put(new byte[] {6, (byte)0xFF, (byte)0xFF, 0, 5, 0x11, (byte)0xF1, 0x20, 1, 2});
        file.put(new byte[] {5, (byte)0xFF, (byte)0xDF, 0});
        return file.array();
    }

    private static void auditMachine8000Playback() throws IOException {
        AudioRenderer renderer = new AudioRenderer();
        short[] expected = {
            0, 0, -1, -1, -1, -1, -1, -1, 0, 0, 1, 1, 3, 3, 3, 3,
            0, 0, -8, -8, -15, -15, -15, -15, 0, 0, 32, 32, 78, 78, 127, 127
        };
        NativeProgram direct = compile(Collections.<TrackEvent>singletonList(
                md(0, 0, 0x71, 0x83, 0x00, 0x05, 0xFF, 0x71, 0x23)), 0);
        eqShorts("0x002 skips the third header byte", expected,
                renderer.render(direct).copyInterleavedPcm16());

        byte[] mld = {
            'm', 'e', 'l', 'o', 0, 0, 0, 0x27, 0, 0, 1, 1, 1,
            't', 'r', 'a', 'c', 0, 0, 0, 0x1A,
            0, (byte)0xFF, (byte)0xFF, 0, 6, 0x71, (byte)0x86, 0, 0x45, 1, 0x71,
            0, (byte)0xFF, (byte)0xFF, 0, 6, 0x71, (byte)0x86, (byte)0x80, (byte)0x85, 0, 0x23,
            0, (byte)0xFF, (byte)0xDF, 0
        };
        NativeProgram appended = new MldCompiler().compile(mld).getNativeProgram();
        eqShorts("0x003 restores cached channel and operation before append/start",
                expected, renderer.render(appended).copyInterleavedPcm16());

        TrackEvent start = compact8002Control(1, 0, 0x03, 0, 127);
        byte[] encoded = repeatedEncoded(81);
        NativeProgram awc = compile(Arrays.asList(
                compact8002Load(0, 0, 0, 0x01, 6400, encoded), start), 0);
        assertPcmHash("compact AWC2 at 6400 Hz", renderer.render(awc), 800, 0x0EBD9B09);
        int[] rates = {3200, 11025, 44100};
        int[] frames = {1621, 471, 118};
        int[] hashes = {0x35BE68B5, 0xFE44F527, 0xD711576D};
        for (int i = 0; i < rates.length; i++) {
            int rate = rates[i];
            NativeProgram program = compile(Arrays.asList(
                    compact8002Load(0, 0, 0, 0x01, rate, encoded), start), 0);
            assertPcmHash("compact AWC2 at " + rate + " Hz", renderer.render(program), frames[i], hashes[i]);
            eq("AWC2 duration estimate at " + rate + " Hz", (frames[i] + 31) / 32,
                    Math.toIntExact(renderer.estimateLinearDurationMillis(program)));
        }
    }

    private static void auditMfi8001ProfileFraming() {
        int[] rates = {8000, 16000, 32000};

        byte[] leftEncoded = new byte[] {0x12, 0x34};
        byte[] rightEncoded = new byte[] {0x56, 0x78};
        byte[] stereoEncoded = new byte[] {0x12, 0x34, 0x56, 0x78};
        DecodedSampledResource left4 = Mfi8001Decoder.decode(leftEncoded, 8000, 4, 1);
        DecodedSampledResource right4 = Mfi8001Decoder.decode(rightEncoded, 8000, 4, 1);
        DecodedSampledResource stereo4 = Mfi8001Decoder.decode(stereoEncoded, 8000, 4, 2);
        assertPlanarStereoSplit("4-bit stereo split", left4, right4, stereo4);

        DecodedSampledResource left2 = Mfi8001Decoder.decode(leftEncoded, 16000, 2, 1);
        DecodedSampledResource right2 = Mfi8001Decoder.decode(rightEncoded, 16000, 2, 1);
        DecodedSampledResource stereo2 = Mfi8001Decoder.decode(stereoEncoded, 16000, 2, 2);
        assertPlanarStereoSplit("2-bit stereo split", left2, right2, stereo2);

        byte[] probe = {
                0x12, 0x34, 0x56, 0x78, (byte)0x9A, (byte)0xBC, (byte)0xDE, (byte)0xF0, 0x1E
        };
        // Captured from the native decoded cache, including odd stereo and the 32-kHz bypass.
        int[][] nativeFrames = {{128, 72, 64, 36}, {64, 36, 32, 18}, {32, 18, 16, 9}};
        int[][] nativeHashes = {
                {0x6AB0C9C5, 0x98786205, 0x350CDFC5, 0xB1C32865},
                {0xEEE1C3C5, 0xC2B95D65, 0xA2104145, 0x4D714895},
                {0x0030EE45, 0xA55A2595, 0x6D5C2005, 0xB369A30D}
        };
        for (int i = 0; i < rates.length; i++) {
            int profile = 0;
            for (int bits : new int[] {2, 4}) {
                for (int channels : new int[] {1, 2}) {
                    byte[] encoded = channels == 1 ? Arrays.copyOf(probe, 8) : probe;
                    DecodedSampledResource decoded = Mfi8001Decoder.decode(encoded, rates[i], bits, channels);
                    String name = "0x8001 native " + rates[i] + "/" + bits + "/" + channels;
                    eq(name + " frames", nativeFrames[i][profile], decoded.getFrameCount());
                    eq(name + " cache", nativeHashes[i][profile], nativeCacheHash(decoded, channels));
                    profile++;
                }
            }
        }
    }

    private static void assertPlanarStereoSplit(
            String label,
            DecodedSampledResource left,
            DecodedSampledResource right,
            DecodedSampledResource stereo) {
        eq(label + " left frames", left.getFrameCount(), stereo.getFrameCount());
        eq(label + " right frames", right.getFrameCount(), stereo.getFrameCount());
        int[] leftSamples = left.copyInterleavedStereo();
        int[] rightSamples = right.copyInterleavedStereo();
        int[] stereoSamples = stereo.copyInterleavedStereo();
        for (int frame = 0; frame < stereo.getFrameCount(); frame++) {
            eq(label + " left " + frame, leftSamples[frame * 2], stereoSamples[frame * 2]);
            eq(label + " right " + frame, rightSamples[frame * 2], stereoSamples[frame * 2 + 1]);
        }
    }

    private static void auditMfi8002ProfileAndRendererWiring() {
        eqShorts("AWC2 low-nibble-first predictor vector", new short[] {236, 274},
                Mfi8002Decoder.decodeAwc2Mono(new byte[] {0x07}));
        eqShorts("AWC2 stereo nibble ownership and native zero tail", new short[] {
                15, 236, -221, 198, 0, 0, 0, 0
        }, Mfi8002Decoder.decodeAwc2Stereo(new byte[] {0x70, (byte)0x8F}));
        eqShorts("AWC2 stereo odd-tail is capped at one frame per byte",
                new short[] {15, 236, 0, 0},
                Mfi8002Decoder.decodeAwc2Stereo(new byte[] {0x70}));

        byte[] nativeMonoProbe = nativeAwc2ProbeEncoded(81);
        eqPrefixShorts("AWC2 native mono export prefix", new short[] {
                236, 274, 308, 766, -333, -508, -350, -209,
                -2118, -6700, 4288, 6045, 7623, 28896, -17184, -20256
        }, Mfi8002Decoder.decodeAwc2Mono(nativeMonoProbe));
        byte[] nativeStereoProbe = nativeAwc2ProbeEncoded(163);
        short[] nativeStereoDecoded = Mfi8002Decoder.decodeAwc2Stereo(nativeStereoProbe);
        eqPrefixShorts("AWC2 native stereo export prefix", new short[] {
                236, 15, 274, 251, -237, 213, -156, 247,
                -1255, -211, 1381, -138, 1802, 848, -3879, 691
        }, nativeStereoDecoded);
        assertShortZeroRange("AWC2 native odd stereo zero tail",
                nativeStereoDecoded, 163 * 2, nativeStereoDecoded.length);

        int[] standardRates = {4000, 8000, 16000, 32000};
        for (int rate : standardRates) {
            for (int channels = 1; channels <= 2; channels++) {
                byte[] minimumPayload = new byte[81 * channels];
                DecodedSampledResource decoded = Mfi8002Decoder.decode(minimumPayload, rate, 4, channels);
                int expectedFrames = minimumPayload.length * 2 * 32000 / rate;
                eq("0x8002 frames at " + rate + " Hz, " + channels + " channels",
                        expectedFrames, decoded.getFrameCount());
            }
        }
        assert8002DecodeRejected("0x8002 mono 80-byte native minimum", new byte[80], 1);
        assert8002DecodeRejected("0x8002 stereo 161-byte native minimum", new byte[161], 2);

        byte[] stereoMinimum = new byte[162];
        stereoMinimum[0] = 0x70;
        DecodedSampledResource stereo16kVector = Mfi8002Decoder.decode(
                stereoMinimum, 16000, 4, 2);
        eq("0x8002 16k stereo FIR frame count", 648, stereo16kVector.getFrameCount());
        eqPrefixInts("0x8002 16k stereo independent FIR vector", new int[] {
                0, 0, -4, -52, 0, 0, 36, 618
        }, stereo16kVector.copyInterleavedStereo());

        byte[] monoMinimum = new byte[81];
        DecodedSampledResource decoded4k = Mfi8002Decoder.decode(
                monoMinimum, 4000, 4, 1);
        eq("0x8002 4k FIR frame count", 1296, decoded4k.getFrameCount());
        eqPrefixInts("0x8002 native 4k-to-32k FIR vector", new int[] {
                0, 0, -1, -1, -1, -1, -2, -2, -4, -4, -5, -5, -6, -6, -4, -4,
                0, 0, 7, 7, 16, 16, 27, 27, 36, 36, 41, 41, 38, 38, 24, 24
        }, decoded4k.copyInterleavedStereo());

        DecodedSampledResource decoded8k = Mfi8002Decoder.decode(
                monoMinimum, 8000, 4, 1);
        eq("0x8002 8k FIR frame count", 648, decoded8k.getFrameCount());
        eqPrefixInts("0x8002 native 8k-to-32k FIR vector", new int[] {
                0, 0, -1, -1, -4, -4, -6, -6,
                0, 0, 16, 16, 36, 36, 38, 38
        }, decoded8k.copyInterleavedStereo());

        DecodedSampledResource nativeMono8k = Mfi8002Decoder.decode(
                nativeMonoProbe, 8000, 4, 1);
        eqPrefixInts("original MFiAudio mono AWC2/FIR cache prefix", new int[] {
                0, 0, -15, -15, -52, -52, -82, -82,
                0, 0, 270, 270, 618, 618, 669, 669,
                0, 0, -1423, -1423, -2853, -2853, -2860, -2860
        }, nativeMono8k.copyInterleavedStereo());

        DecodedSampledResource nativeStereo8k = Mfi8002Decoder.decode(
                nativeStereoProbe, 8000, 4, 2);
        eqPrefixInts("original MFiAudio stereo AWC2/FIR cache prefix", new int[] {
                0, 0, -15, -1, -52, -4, -82, -6,
                0, 0, 270, 2, 618, -12, 669, -38,
                0, 0, -1389, 182, -2734, 447, -2672, 507
        }, nativeStereo8k.copyInterleavedStereo());

        byte[] randomMonoProbe = nativeAwc2RandomProbeEncoded(81);
        byte[] randomStereoProbe = nativeAwc2RandomProbeEncoded(163);
        int[] nativeMonoHashes = {1360533651, 1045531234, 1827661998, -65197875};
        int[] nativeStereoHashes = {-575504625, -419919779, -1284633272, -1660909899};
        for (int i = 0; i < standardRates.length; i++) {
            int rate = standardRates[i];
            eq("original MFiAudio mono decoded-cache hash " + rate,
                    nativeMonoHashes[i], nativeCacheHash(
                            Mfi8002Decoder.decode(randomMonoProbe, rate, 4, 1), 1));
            eq("original MFiAudio stereo decoded-cache hash " + rate,
                    nativeStereoHashes[i], nativeCacheHash(
                            Mfi8002Decoder.decode(randomStereoProbe, rate, 4, 2), 2));
        }

        DecodedSampledResource decoded16k = Mfi8002Decoder.decode(
                monoMinimum, 16000, 4, 1);
        eq("0x8002 16k FIR frame count", 324, decoded16k.getFrameCount());
        eqPrefixInts("0x8002 native 16k-to-32k FIR vector", new int[] {
                0, 0, -4, -4, 0, 0, 36, 36
        }, decoded16k.copyInterleavedStereo());

        DecodedSampledResource decoded32k = Mfi8002Decoder.decode(
                monoMinimum, 32000, 4, 1);
        eq("0x8002 32k FIR frame count", 162, decoded32k.getFrameCount());
        eqPrefixInts("0x8002 native 32k FIR phase-0 vector", new int[] {
                0, 0, 0, 0, 0, 0, 0, 0,
                1920, 1920, 3840, 3840, 5760, 5760, 7680, 7680
        }, decoded32k.copyInterleavedStereo());

        byte[] encoded = repeatedEncoded(512);
        List<TrackEvent> events = new ArrayList<TrackEvent>();
        events.add(compact8002Load(0, 0, 0, 0x01, 8000, encoded));
        events.add(compact8002Control(1, 0, 0x03, 0, 127));
        events.add(compact8002Control(2, 1, 0x05, 0));
        events.add(compact8002Control(3, 2, 0x03, 0, 127));
        NativeProgram program = compile(events, 2);

        AudioProgram.AudioAction load = program.audio.actions.get(0);
        same("0x8002 renderer support",
                AudioProgram.RendererSupport.VERIFIED_8002_AWC2_4BIT,
                load.rendererSupport);
        same("0x8002 type", AudioProgram.AudioType.MFI_8002, load.audioType);
        eq("0x8002 source rate", 8000, load.sampleRate);
        eq("0x8002 coded bits", 4, load.codedBits);
        eq("0x8002 channels", 1, load.channelCount);
        eq("0x8002 encoded bytes", encoded.length, load.encodedPayloadLength());
        if (!load.phaseGated) fail("0x8002 phase gate", "0x400 lost its runtime phase gate");

        AudioRenderer renderer = new AudioRenderer();
        if (!renderer.hasRenderableAudio(program)) fail("0x8002 renderer", "not renderable");
        StereoPcm rendered = renderer.render(program);
        int stopFrame = controlFrame(program, 1);
        int restartFrame = controlFrame(program, 2);
        assertSignalInRange("0x8002 first start", rendered, 0, stopFrame);
        assertSilentRange("0x8002 slot stop", rendered, stopFrame, restartFrame);
        assertSignalInRange("0x8002 cached-slot restart", rendered,
                restartFrame, Math.min(rendered.getFrameCount(), restartFrame + 1024));

        List<TrackEvent> stereoEvents = new ArrayList<TrackEvent>();
        stereoEvents.add(compact8002Load(0, 0, 0, 0x81, 16000, encoded));
        stereoEvents.add(compact8002Control(1, 0, 0x03, 0, 127));
        NativeProgram stereo16k = compile(stereoEvents, 0);
        same("0x8002 16k stereo support",
                AudioProgram.RendererSupport.VERIFIED_8002_AWC2_4BIT,
                stereo16k.audio.actions.get(0).rendererSupport);
        eq("0x8002 16k stereo channels", 2, stereo16k.audio.actions.get(0).channelCount);
        StereoPcm renderedStereo = new AudioRenderer().render(stereo16k);
        eq("0x8002 16k stereo duration frame count", 2048, renderedStereo.getFrameCount());
        assertSignalInRange("0x8002 16k stereo signal", renderedStereo, 0, 1024);

        NativeProgram unsupported = compile(Collections.<TrackEvent>singletonList(
                compact8002Load(0, 0, 0, 0x01, 0, encoded)), 0);
        same("0x8002 zero rate remains typed only",
                AudioProgram.RendererSupport.RECOGNIZED_UNSUPPORTED,
                unsupported.audio.actions.get(0).rendererSupport);
        assertDiagnostic(unsupported, Diagnostic.Severity.UNSUPPORTED, 0);

        NativeProgram unloadedStart = compile(Collections.<TrackEvent>singletonList(
                compact8002Control(0, 0, 0x03, 0, 127)), 0);
        AudioRenderer unloadedRenderer = new AudioRenderer();
        if (unloadedRenderer.hasRenderableAudio(unloadedStart)) {
            fail("0x8002 unloaded start", "renderer reported a missing cached slot as playable");
        }
        assertSilent("0x8002 unloaded start is a no-op", unloadedRenderer.render(unloadedStart));
    }

    private static void auditMfi8002ControlClosure() {
        byte[] encoded = repeatedEncoded(512);

        List<List<TrackEvent>> crossTrack = emptyTrackEvents(3);
        crossTrack.get(0).add(compact8002LoadOnTrack(0, 0, 0, 0, 0x01, 8000, encoded));
        crossTrack.get(2).add(compact8002ControlOnTrack(2, 0, 1, 0x83, 0, 127));
        crossTrack.get(2).add(compact8002ControlOnTrack(2, 1, 2, 0x85, 0));
        NativeProgram crossTrackProgram = compileTracks(crossTrack, 2);
        AudioProgram.AudioAction crossTrackStart = crossTrackProgram.audio.actions.get(1);
        eq("compact channel comes from command high2", 2, crossTrackStart.logicalChannel);
        if (!new AudioRenderer().hasRenderableAudio(crossTrackProgram)) {
            fail("cross-track compact slot", "track-0 load was not visible to track-2 start");
        }
        StereoPcm crossTrackPcm = new AudioRenderer().render(crossTrackProgram);
        int crossTrackStop = controlFrame(crossTrackProgram, 2);
        assertSignalInRange("cross-track compact start", crossTrackPcm, 0, crossTrackStop);
        eq("cross-track compact stop frame", crossTrackStop, crossTrackPcm.getFrameCount());

        List<TrackEvent> reload = new ArrayList<TrackEvent>();
        reload.add(compact8002Load(0, 0, 0, 0x01, 8000, encoded));
        reload.add(compact8002Control(1, 0, 0x03, 0, 127));
        reload.add(compact8002Control(2, 0, 0x43, 0, 127));
        reload.add(compact8002Load(3, 1, 0, 0x01, 8000, encoded));
        reload.add(compact8002Control(4, 2, 0x03, 0, 127));
        NativeProgram reloadProgram = compile(reload, 3);
        StereoPcm reloadPcm = new AudioRenderer().render(reloadProgram);
        int reloadFrame = controlFrame(reloadProgram, 1);
        int restartFrame = controlFrame(reloadProgram, 2);
        assertSilentRange("0x8002 reload releases all slot voices", reloadPcm, reloadFrame, restartFrame);
        assertSignalInRange("0x8002 reload replacement restarts", reloadPcm, restartFrame, reloadPcm.getFrameCount());

        List<TrackEvent> mixed = new ArrayList<TrackEvent>();
        mixed.add(mixed8002Load(0, 0, 0, 0x01, 8000, encoded));
        mixed.add(mixed8002Control(1, 0, 0x49, 0, 127));
        mixed.add(mixed8002Control(2, 1, 0x4B, 0, 0));
        mixed.add(mixed8002Control(3, 2, 0x4A, 0));
        NativeProgram mixedProgram = compile(mixed, 3);
        if (!new AudioRenderer().hasRenderableAudio(mixedProgram)) {
            fail("0x402 aliases", "mixed-dispatch backend aliases were not renderable");
        }
        StereoPcm mixedPcm = new AudioRenderer().render(mixedProgram);
        int panFrame = controlFrame(mixedProgram, 1);
        int stopFrame = controlFrame(mixedProgram, 2);
        assertLeftSilentAfter("0x402 pan alias", mixedPcm, panFrame);
        eq("0x402 stop alias frame", stopFrame, mixedPcm.getFrameCount());

        NativeProgram emptyLoad = compile(Collections.<TrackEvent>singletonList(
                compact8002Load(0, 0, 0, 0x01, 8000, new byte[0])), 0);
        same("empty AWC2 load remains unsupported",
                AudioProgram.RendererSupport.RECOGNIZED_UNSUPPORTED,
                emptyLoad.audio.actions.get(0).rendererSupport);

        NativeProgram shortMonoLoad = compile(Collections.<TrackEvent>singletonList(
                compact8002Load(0, 0, 0, 0x01, 8000, new byte[80])), 0);
        same("80-byte mono AWC2 load remains unsupported",
                AudioProgram.RendererSupport.RECOGNIZED_UNSUPPORTED,
                shortMonoLoad.audio.actions.get(0).rendererSupport);

        NativeProgram shortStereoLoad = compile(Collections.<TrackEvent>singletonList(
                compact8002Load(0, 0, 0, 0x81, 8000, new byte[161])), 0);
        same("161-byte stereo AWC2 load remains unsupported",
                AudioProgram.RendererSupport.RECOGNIZED_UNSUPPORTED,
                shortStereoLoad.audio.actions.get(0).rendererSupport);

        NativeProgram outOfRangeSlot = compile(Collections.<TrackEvent>singletonList(
                compact8002Load(0, 0, 64, 0x01, 8000, encoded)), 0);
        same("0x8002 slot 64 remains unsupported",
                AudioProgram.RendererSupport.RECOGNIZED_UNSUPPORTED,
                outOfRangeSlot.audio.actions.get(0).rendererSupport);

        byte[] machineEncoded = repeatedEncoded(512);
        List<TrackEvent> machineThen8002Reload = new ArrayList<TrackEvent>();
        machineThen8002Reload.add(machineStart(0, 0, machineEncoded.length, machineEncoded));
        machineThen8002Reload.add(compact8002Load(1, 1, 0, 0x01, 8000, encoded));
        NativeProgram machineThen8002Program = compile(machineThen8002Reload, 3);
        StereoPcm machineThen8002Pcm = new AudioRenderer().render(machineThen8002Program);
        int crossCodecReloadFrame = controlFrame(machineThen8002Program, 1);
        assertSignalInRange("0x8001 voice before 0x8002 reload",
                machineThen8002Pcm, 0, crossCodecReloadFrame);
        eq("0x8002 load releases active 0x8001 voice on the same slot",
                crossCodecReloadFrame, machineThen8002Pcm.getFrameCount());

        List<List<TrackEvent>> machineThenCompactStop = emptyTrackEvents(3);
        machineThenCompactStop.get(2).add(machineStartOnTrack(
                2, 0, 0, machineEncoded.length, machineEncoded));
        machineThenCompactStop.get(0).add(compact8002ControlOnTrack(0, 0, 1, 0x05, 0));
        NativeProgram machineThenStopProgram = compileTracks(machineThenCompactStop, 3);
        AudioProgram.AudioAction crossTrackMachineStart = machineThenStopProgram.audio.actions.get(0);
        eq("0x106 channel comes from command high2", 0, crossTrackMachineStart.logicalChannel);
        if (!new AudioRenderer().hasRenderableAudio(machineThenStopProgram)) {
            fail("generic compact slot stop", "verified 0x8001 voice made compact stop fail-closed");
        }
        StereoPcm machineThenStopPcm = new AudioRenderer().render(machineThenStopProgram);
        int genericStopFrame = controlFrame(machineThenStopProgram, 1);
        assertSignalInRange("cross-track 0x8001 voice before compact stop",
                machineThenStopPcm, 0, genericStopFrame);
        eq("compact stop uses codec-agnostic channel+slot identity",
                genericStopFrame, machineThenStopPcm.getFrameCount());

        List<TrackEvent> awcBaseline = new ArrayList<TrackEvent>();
        awcBaseline.add(compact8002Load(0, 0, 0, 0x01, 8000, encoded));
        awcBaseline.add(compact8002Control(1, 0, 0x43, 0, 127));
        StereoPcm awcBaselinePcm = new AudioRenderer().render(compile(awcBaseline, 4));

        List<TrackEvent> awcThenFirstMachine = new ArrayList<TrackEvent>(awcBaseline);
        awcThenFirstMachine.add(machineStart(2, 1, machineEncoded.length, machineEncoded));
        NativeProgram awcThenFirstMachineProgram = compile(awcThenFirstMachine, 4);
        StereoPcm awcThenFirstMachinePcm = new AudioRenderer().render(awcThenFirstMachineProgram);
        eqShorts("first raw-0 0x106 consumes 0x400 cached state without replacing 0x8002",
                awcBaselinePcm.copyInterleavedPcm16(),
                awcThenFirstMachinePcm.copyInterleavedPcm16());

        List<TrackEvent> awcWithGeneralPendingAttempts = new ArrayList<TrackEvent>(awcBaseline);
        awcWithGeneralPendingAttempts.add(inlineMachineWithControl(
                2, 1, 0x44, 0x01, machineEncoded));
        awcWithGeneralPendingAttempts.add(machineStartWithControl(
                3, 2, 0x85, 0x00, machineEncoded.length, machineEncoded));
        NativeProgram generalPendingProgram = compile(awcWithGeneralPendingAttempts, 4);
        if (!new AudioRenderer().hasRenderableAudio(generalPendingProgram)) {
            fail("general 0x106 pending override",
                    "native type-mismatch no-op was incorrectly treated as unsupported execution");
        }
        eqShorts("pending raw-1 2-bit and raw-0 op2 attempts preserve 0x8002 PCM",
                awcBaselinePcm.copyInterleavedPcm16(),
                new AudioRenderer().render(generalPendingProgram).copyInterleavedPcm16());

        List<TrackEvent> suppressedOnly = new ArrayList<TrackEvent>();
        suppressedOnly.add(compact8002Load(0, 0, 0, 0x01, 8000, encoded));
        suppressedOnly.add(machineStart(1, 1, machineEncoded.length, machineEncoded));
        NativeProgram suppressedOnlyProgram = compile(suppressedOnly, 2);
        if (new AudioRenderer().hasRenderableAudio(suppressedOnlyProgram)) {
            fail("0x400 cached-state machine suppression",
                    "first raw-0 0x106 was incorrectly reported as an audible start");
        }

        List<TrackEvent> awcThenSecondMachine = new ArrayList<TrackEvent>(awcThenFirstMachine);
        awcThenSecondMachine.add(machineStart(3, 2, machineEncoded.length, machineEncoded));
        NativeProgram awcThenSecondMachineProgram = compile(awcThenSecondMachine, 4);
        StereoPcm awcThenSecondMachinePcm = new AudioRenderer().render(awcThenSecondMachineProgram);

        List<TrackEvent> machineOnly = new ArrayList<TrackEvent>();
        machineOnly.add(machineStart(0, 2, machineEncoded.length, machineEncoded));
        NativeProgram machineOnlyProgram = compile(machineOnly, 4);
        StereoPcm machineOnlyPcm = new AudioRenderer().render(machineOnlyProgram);
        int secondMachineFrame = controlFrame(awcThenSecondMachineProgram, 2);
        assertPcmEqualsFrom("second raw-0 0x106 releases 0x8002 and starts 0x8001",
                machineOnlyPcm, awcThenSecondMachinePcm, secondMachineFrame);

        List<TrackEvent> compactRestart8001 = new ArrayList<TrackEvent>(awcThenSecondMachine);
        compactRestart8001.add(compact8002Control(4, 3, 0x05, 0));
        compactRestart8001.add(compact8002Control(5, 4, 0x03, 0, 127));
        NativeProgram compactRestart8001Program = compile(compactRestart8001, 6);
        if (!new AudioRenderer().hasRenderableAudio(compactRestart8001Program)) {
            fail("compact restart of cached 0x8001", "generic MFiAudio slot start was rejected");
        }
        StereoPcm compactRestart8001Pcm = new AudioRenderer().render(compactRestart8001Program);
        int compactStopFrame = controlFrame(compactRestart8001Program, 3);
        int compactRestartFrame = controlFrame(compactRestart8001Program, 4);
        assertSilentRange("compact stop halts cached 0x8001 before restart",
                compactRestart8001Pcm, compactStopFrame, compactRestartFrame);
        assertSignalInRange("compact start restarts cached 0x8001 with shared slot duration",
                compactRestart8001Pcm, compactRestartFrame,
                Math.min(compactRestart8001Pcm.getFrameCount(), compactRestartFrame + 1024));

    }

    private static void auditNativeVoicePoolLimit() {
        byte[] encoded = repeatedEncoded(512);
        List<TrackEvent> events = new ArrayList<TrackEvent>();
        events.add(compact8002Load(0, 0, 0, 0x01, 8000, encoded));
        for (int i = 0; i < 17; i++) {
            events.add(compact8002Control(
                    i + 1, 0, 0x03, 0, i == 0 ? 127 : 0));
        }
        StereoPcm rendered = new AudioRenderer().render(compile(events, 0));
        assertSilent(
                "MFiAudio seventeenth start steals the oldest of sixteen voices", rendered);
    }

    private static void auditVerifiedMixerVectors() {
        eq("default gain", 16641,
                MfiAudioMixer.combinedGain(127, 127, 127, 64));
        eq("default combined pan", 64, MfiAudioMixer.combinedPan(64, 64));
        eq("default left gain", 11693,
                MfiAudioMixer.leftVoiceGain(127, 127, 127, 64, 64, 64));
        eq("default right gain", 11693,
                MfiAudioMixer.rightVoiceGain(127, 127, 127, 64, 64, 64));
        eq("low part-level gain", 32,
                MfiAudioMixer.combinedGain(127, 127, 4, 90));
        eq("low part-level left", 1,
                MfiAudioMixer.leftVoiceGain(127, 127, 4, 90, 64, 6));
        eq("low part-level right", 31,
                MfiAudioMixer.rightVoiceGain(127, 127, 4, 90, 64, 6));
        eq("fixed-point sample multiply", 6269,
                MfiAudioMixer.applyVoiceGain(12345, 16641));
    }

    private static void auditVerifiedLegacyRendererWiring() {
        NativeProgram program = compile(Collections.<TrackEvent>singletonList(md(
                0, 0,
                0x71, 0x84,
                0x00, 0x45, 0x00,
                0x00, 0x00, 0x00, 0x02,
                0x12, 0x34)), 0);
        AudioProgram.AudioAction action = program.audio.actions.get(0);
        same("verified support", AudioProgram.RendererSupport.VERIFIED_8001_4BIT,
                action.rendererSupport);

        AudioRenderer renderer = new AudioRenderer();
        eq("native sample rate", 32000, renderer.preparePlayback(program).getSampleRate());
        StereoPcm rendered = renderer.render(program);
        eq("stereo rate", 32000, rendered.getSampleRate());
        eq("stereo frames", 16, rendered.getFrameCount());
        eqShorts("exact 0x8001 integration vector",
                new short[] {
                        0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0,
                        0, 0, 2, 2, 4, 4, 7, 7, 9, 9, 9, 9, 9, 9, 9, 9
                },
                rendered.copyInterleavedPcm16());
    }

    private static void auditActiveAdatRendererWiring() {
        byte[] encoded = new byte[] {0x12, 0x34};
        List<TrackEvent> events = new ArrayList<TrackEvent>();
        events.add(resource(0, 0, 0x80, 0x3C));
        events.add(resource(1, 0, 0x00, 0x00, 0x3C));
        NativeProgram program = compile(activeAdatDocument(0x08, 0x04, 0x01, encoded), events, 0);
        AudioProgram.AudioAction start = null;
        for (AudioProgram.AudioAction action : program.audio.actions) {
            if (action.kind == AudioProgram.ActionKind.RESOURCE_START) start = action;
        }
        if (start == null) fail("active adat start", "missing");
        same("active adat support", AudioProgram.RendererSupport.VERIFIED_8001_4BIT, start.rendererSupport);
        eq("active adat start level", 120, start.value);
        eq("active adat source rate", 8000, start.sampleRate);
        eq("active adat coded bits", 4, start.codedBits);
        eq("active adat channels", 1, start.channelCount);

        AudioRenderer renderer = new AudioRenderer();
        if (!renderer.hasRenderableAudio(program)) fail("active adat renderable", "false");
        StereoPcm rendered = renderer.render(program);
        eq("active adat native rate", 32000, rendered.getSampleRate());
        eq("active adat frames", 16, rendered.getFrameCount());
        eqShorts("active adat exact fixture vector", new short[] {
                0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0,
                0, 0, 1, 1, 3, 3, 5, 5, 7, 7, 7, 7, 7, 7, 7, 7
        }, rendered.copyInterleavedPcm16());
    }

    private static void auditActiveAdatTwoBitMatrix() {
        int[] ratesKHz = {8, 16, 32};
        int[][] frames = {{64, 32}, {32, 16}, {16, 8}};
        byte[] encoded = new byte[] {0x12, 0x34, 0x56, 0x78};
        List<TrackEvent> start = Collections.<TrackEvent>singletonList(
                resource(0, 0, 0x00, 0x00, 0x3C));
        AudioRenderer renderer = new AudioRenderer();
        for (int i = 0; i < ratesKHz.length; i++) {
            for (int channels = 1; channels <= 2; channels++) {
                String name = "active 2-bit adat " + ratesKHz[i] + " kHz / " + channels + " ch";
                NativeProgram program = compile(activeAdatDocument(ratesKHz[i], 2, channels, encoded), start, 0);
                if (!renderer.hasRenderableAudio(program)) fail(name, "not renderable");
                StereoPcm pcm = renderer.render(program);
                eq(name + " frames", frames[i][channels - 1], pcm.getFrameCount());
                assertSignalInRange(name, pcm, 0, pcm.getFrameCount());
            }
        }
    }

    private static void auditAdatSelectorSubchunks() throws IOException {
        byte[] encoded = {0x12, 0x34};
        byte[] track = {0, 0x7F, 0, 0};
        byte[] adpm = {'a', 'd', 'p', 'm', 0, 3, 8, 4, 1};
        byte[] duplicate = {
                't', 'e', 's', 't', 0, 1, 42,
                'a', 'd', 'p', 'm', 0, 3, 8, 4, 1,
                'a', 'd', 'p', 'm', 0, 3, 32, 2, 1
        };
        MldCompiler compiler = new MldCompiler();
        AudioRenderer renderer = new AudioRenderer();
        NativeProgram baseline = compiler.compile(adatFixture(
                '5', 1, adatWithSubchunks(adpm, encoded), null, track)).getNativeProgram();
        NativeProgram extra = compiler.compile(adatFixture(
                '5', 1, adatWithSubchunks(duplicate, encoded), null, track)).getNativeProgram();
        eqShorts("first adpm determines decoded PCM", renderer.render(baseline).copyInterleavedPcm16(),
                renderer.render(extra).copyInterleavedPcm16());

        byte[][] malformed = {
                {'a', 'd', 'p', 'm', 0, 2, 8, 4, 'a', 'd', 'p', 'm', 0, 3, 8, 4, 1},
                {'a', 'd', 'p', 'm', 0, 3, 8, 4, 1, 't'},
                {'a', 'd', 'p', 'm', 0, 3, 8, 4, 1, 't', 'e', 's', 't', 0, 1}
        };
        for (byte[] subchunks : malformed) {
            NativeProgram rejected = compiler.compile(adatFixture(
                    '5', 1, adatWithSubchunks(subchunks, encoded), null, track)).getNativeProgram();
            if (renderer.hasRenderableAudio(rejected)) fail("malformed adat subchunk", "started a voice");
        }
    }

    private static byte[] adatWithSubchunks(byte[] subchunks, byte[] encoded) {
        return ByteBuffer.allocate(4 + subchunks.length + encoded.length)
                .putShort((short)(2 + subchunks.length)).put((byte)0x81).put((byte)3)
                .put(subchunks).put(encoded).array();
    }

    private static void auditAdatSharedSlotCache() {
        byte[] first = repeatedEncoded(512);
        byte[] replacement = new byte[2048];
        Arrays.fill(replacement, (byte)0x77);
        MldDocument document = activeAdatDocument(8, 4, 1, first);
        AudioRenderer renderer = new AudioRenderer();
        ResourceEvent start = resource(0, 0, 0x00, 0);
        ResourceEvent restart = resource(2, 2, 0x00, 0);
        MachineDependentEvent replace = machineStartWithControl(1, 1, 0x15, 0, replacement.length, replacement);
        NativeProgram replaced = compile(document, Arrays.<TrackEvent>asList(start, replace, restart), 2);
        StereoPcm before = renderer.render(compile(document, Collections.<TrackEvent>singletonList(start), 2));
        StereoPcm after = renderer.render(compile(activeAdatDocument(32, 4, 1, replacement),
                Collections.<TrackEvent>singletonList(restart), 2));
        int release = controlFrame(replaced, 1);
        int restartFrame = controlFrame(replaced, 2);
        short[] expected = after.copyInterleavedPcm16();
        System.arraycopy(before.copyInterleavedPcm16(), 0, expected, 0, release * 2);
        assertSignalInRange("replacement fixture old voice", before, release, restartFrame);
        assertSignalInRange("replacement fixture new voice", after, restartFrame, after.getFrameCount());
        eqShorts("machine load releases adat voice and supplies the next 7F:00",
                expected, renderer.render(replaced).copyInterleavedPcm16());

        List<TrackEvent> machine = Collections.<TrackEvent>singletonList(machineStart(0, 0, first.length, first));
        NativeProgram stopped = compile(Arrays.<TrackEvent>asList(machine.get(0), resource(1, 1, 0x01, 0)), 2);
        assertSilentAfter("7F:01 stops a machine voice on the same slot",
                renderer.render(compile(machine, 2)), renderer.render(stopped), controlFrame(stopped, 1));

        MachineDependentEvent pending = machineStartWithControl(0, 0, 0x45, 1, 1024, new byte[] {0x12, 0x34});
        ResourceEvent initial = resource(1, 0, 0x00, 0);
        ResourceEvent repeat = resource(3, 0, 0x00, 0);
        NativeProgram appended = compile(document, Arrays.<TrackEvent>asList(pending, initial,
                machineStartWithControl(2, 0, 0x55, 0, 1024, replacement), repeat), 0);
        NativeProgram emptyAppend = compile(document, Arrays.<TrackEvent>asList(pending, initial,
                machineStartWithControl(2, 0, 0x45, 0, 1024, new byte[0]), repeat), 0);
        same("resource and machine starts reuse the first decoded cache",
                appended.audio.executionActions.get(1).cachedSample, appended.audio.executionActions.get(2).cachedSample);
        eqShorts("same-slot append preserves mixed PCM and decoded length",
                renderer.render(emptyAppend).copyInterleavedPcm16(),
                renderer.render(appended).copyInterleavedPcm16());
    }

    private static void auditMixedPlaybackBalance() throws IOException {
        MldCompiler compiler = new MldCompiler();
        AudioRenderer renderer = new AudioRenderer();
        byte[] start = {0, 0x7F, 0, 0};
        byte[] mix = {0, 0x7F, 0, 0, 8, 15, 16};
        byte[] loud = new byte[4096];
        Arrays.fill(loud, (byte)0x77);
        byte[] adat = adatPayload(0x81, 3, 16, 4, 1, loud);
        NativeProgram sampled = compiler.compile(adatFixture('5', 1, adat, null, start)).getNativeProgram();
        NativeProgram mixed = compiler.compile(adatFixture('5', 1, adat, null, mix)).getNativeProgram();
        eq("mixed balance fixture contains melody", 1, mixed.melody.notes.size());
        short[] original = renderer.render(sampled).copyInterleavedPcm16();
        int frames = original.length / 2;
        eqShorts("sample-only playback keeps native PCM", original, playbackSamples(renderer, sampled, frames));
        eqShorts("mixed sample export keeps native PCM", original,
                Arrays.copyOf(renderer.renderSampled(mixed, 32000).copyInterleavedPcm16(), original.length));

        AudioRenderer ft = AudioRenderer.fuetrek();
        eqShorts("FT sample-only export omits the melody", original,
                Arrays.copyOf(ft.renderSampled(mixed, 32000).copyInterleavedPcm16(), original.length));
        short[] nativeMix = ft.render(mixed).copyInterleavedPcm16();
        if (Arrays.equals(original, Arrays.copyOf(nativeMix, original.length))) {
            fail("FT mixed export", "only the sample was rendered");
        }
        eqShorts("FT mixed export includes the sample before the first note",
                Arrays.copyOf(original, 1024), Arrays.copyOf(nativeMix, 1024));

        short[] balanced = playbackSamples(renderer, mixed, frames);
        MelodyProgram.NativeNote note = mixed.melody.notes.get(0);
        long onset = AudioPlaybackSource.playbackMicrosAt(mixed, note.rawStartTick);
        long release = AudioPlaybackSource.playbackMicrosAt(mixed, note.rawEndTick);
        int onsetFrame = (int)AudioPlaybackSource.microsToFrameCeil(onset, 32000);
        int fullGainFrame = (int)AudioPlaybackSource.microsToFrameCeil(release + 100000L, 32000);
        eqShorts("loud sample keeps its level before melody", Arrays.copyOf(original, onsetFrame * 2),
                Arrays.copyOf(balanced, onsetFrame * 2));
        if (fullGainFrame >= frames) fail("fixture has a sample tail", Integer.toString(fullGainFrame));
        eqShorts("loud sample regains its level after melody",
                Arrays.copyOfRange(original, fullGainFrame * 2, original.length),
                Arrays.copyOfRange(balanced, fullGainFrame * 2, balanced.length));
        int originalPeak = 0;
        int balancedPeak = 0;
        int fullyDucked = (int)AudioPlaybackSource.microsToFrameCeil(onset + 8000L, 32000);
        int releaseFrame = (int)AudioPlaybackSource.microsToFrameFloor(release, 32000);
        for (int i = fullyDucked * 2; i < releaseFrame * 2; i++) {
            originalPeak = Math.max(originalPeak, Math.abs((int)original[i]));
            balancedPeak = Math.max(balancedPeak, Math.abs((int)balanced[i]));
        }
        if (balancedPeak <= 2048 || balancedPeak >= originalPeak) {
            fail("mixed playback adds headroom for loud samples", originalPeak + " -> " + balancedPeak);
        }
        float settledGain = balancedPeak / (float)originalPeak;
        int duringAttack = onsetFrame + 128;
        float attackGain = balanced[duringAttack * 2] / (float)original[duringAttack * 2];
        int duringRelease = releaseFrame + 1600;
        float releaseGain = balanced[duringRelease * 2] / (float)original[duringRelease * 2];
        if (!(settledGain < attackGain && attackGain < 1.0f)
                || !(settledGain < releaseGain && releaseGain < 1.0f)) {
            fail("mixed playback fades into and out of attenuation", attackGain + " / " + releaseGain);
        }

        AudioPlaybackSource mixedSource = renderer.preparePlayback(mixed);
        AudioPcmTimeline mixedTimeline = mixedSource.forTransport(0, mixedSource.getLinearDurationMicros());
        short[] seek = new short[257 * 2];
        ByteBuffer.wrap(mixedTimeline.renderFrames(duringAttack, 257))
                .order(java.nio.ByteOrder.LITTLE_ENDIAN).asShortBuffer().get(seek);
        eqShorts("mix envelope is independent of the render window",
                Arrays.copyOfRange(balanced, duringAttack * 2, (duringAttack + 257) * 2), seek);

        byte[] loopTrack = ByteBuffer.allocate(mix.length + 8)
                .put(new byte[] {0, (byte)0xFF, (byte)0xDD, 0})
                .put(mix)
                .put(new byte[] {64, (byte)0xFF, (byte)0xDD, 1}).array();
        NativeProgram looped = compiler.compile(adatFixture('5', 1, adat, null, loopTrack)).getNativeProgram();
        AudioPlaybackSource source = renderer.preparePlayback(looped);
        AudioPcmTimeline timeline = source.forTransport(0, source.getLinearDurationMicros());
        long repeat = timeline.frameAtMicros(looped.nativeLoop.initialEndMicros());
        ByteBuffer repeatedPcm = ByteBuffer.wrap(timeline.renderFrames(repeat, frames))
                .order(java.nio.ByteOrder.LITTLE_ENDIAN);
        for (short sample : balanced) eq("native loop retains mixed sample balance", sample, repeatedPcm.getShort());

        byte[] quiet = adatPayload(0x81, 3, 16, 4, 1, new byte[] {0x12, 0x34});
        NativeProgram quietMix = compiler.compile(adatFixture('5', 1, quiet, null, mix)).getNativeProgram();
        short[] quietPcm = renderer.renderSampled(quietMix, 32000).copyInterleavedPcm16();
        eqShorts("quiet samples in mixed playback keep their level", quietPcm,
                playbackSamples(renderer, quietMix, quietPcm.length / 2));

        MldDocument cueDocument = activeAdatDocument(16, 4, 1, loud);
        NativeProgram cue = compile(cueDocument, Arrays.asList(
                new SystemEvent(0, 0, 0, 0, 0xE5, 9, TrackDecoder.commandName(0xE5), 0, -1),
                resource(1, 0, 0x00, 0),
                new NoteEvent(0, 2, 8, 8, 7, 0, 7, 16, 1, 0, 1)), 24);
        eq("timing cue uses the quietest nominal drum velocity", 2, cue.melody.notes.get(0).velocity);
        if (!cue.melody.notes.get(0).channel.percussion) fail("timing cue", "expected percussion");
        StereoPcm cuePcm = renderer.renderSampled(cue, 32000);
        assertSignalInRange("timing cue overlaps a sample", cuePcm, onsetFrame, releaseFrame);
        eqShorts("minimum-velocity drum cues do not attenuate the sample", cuePcm.copyInterleavedPcm16(),
                playbackSamples(renderer, cue, cuePcm.getFrameCount()));
    }

    private static short[] playbackSamples(AudioRenderer renderer, NativeProgram program, int frames) {
        AudioPlaybackSource source = renderer.preparePlayback(program);
        byte[] bytes = source.forTransport(0, source.getLinearDurationMicros()).renderFrames(0, frames);
        short[] samples = new short[bytes.length / 2];
        ByteBuffer.wrap(bytes).order(java.nio.ByteOrder.LITTLE_ENDIAN).asShortBuffer().get(samples);
        return samples;
    }

    private static void auditMfi4DirectAdatPlayback() throws IOException {
        byte[] adat = adatPayload(0x81, 3, 8, 4, 1, new byte[] {0x12, 0x34});
        byte[] extraAdat = adatPayload(0x81, 3, 8, 4, 1, repeatedEncoded(128));
        MldCompiler compiler = new MldCompiler();
        AudioRenderer renderer = new AudioRenderer();

        // The trailing trac is structurally complete; its single byte cannot frame a track event.
        NativeProgram program = compiler.compile(adatFixture(
                '4', 0x42, adat, extraAdat, new byte[] {0x7F})).getNativeProgram();
        eq("direct adat starts once", 1, program.audio.executionActions.size());
        AudioProgram.AudioAction action = program.audio.executionActions.get(0);
        same("direct adat provenance", AudioProgram.SourceKind.HEADER, action.sourceKind);
        eq("direct adat start level", 127, action.value);
        eq("direct adat starts at raw tick zero", 0, action.rawTick);
        eq("direct adat uses channel zero", 0, action.logicalChannel);
        eq("direct adat uses resource zero", 0, action.resourceIndex);
        eq("direct adat duration in ms", 1, (int)renderer.estimateLinearDurationMillis(program));
        eqShorts("direct adat PCM", new short[] {
                0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0,
                0, 0, 2, 2, 4, 4, 7, 7, 9, 9, 9, 9, 9, 9, 9, 9
        }, renderer.render(program).copyInterleavedPcm16());

        byte[] track = {48, 0x05, 0x04};
        NativeProgram ordinary = compiler.compile(adatFixture(
                '4', 0x01, adat, null, track)).getNativeProgram();
        eq("MFi 4 resource table keeps track notes", 1, ordinary.melody.notes.size());
        if (renderer.hasRenderableAudio(ordinary)) fail("MFi 4 resource table", "started without a resource event");
        NativeProgram otherVersion = compiler.compile(adatFixture(
                '5', 0x41, adat, null, track)).getNativeProgram();
        eq("non-MFi 4 keeps track notes", 1, otherVersion.melody.notes.size());
        if (renderer.hasRenderableAudio(otherVersion)) fail("non-MFi 4 direct gate", "started a sampled voice");

        byte[] ima = adatPayload(0x83, 3, 32, 4, 1, new byte[] {0x12, 0x34, 0, 0, 0x11});
        NativeProgram rejected = compiler.compile(adatFixture(
                '4', 0x41, ima, adat, track)).getNativeProgram();
        eq("rejected direct adat keeps tracks inactive", 0, rejected.melody.notes.size());
        assertDiagnostic(rejected, Diagnostic.Severity.UNSUPPORTED, -1);
        if (renderer.hasRenderableAudio(rejected)) fail("direct adat selector gate", "started a sampled voice");
        NativeProgram zeroCount = compiler.compile(adatFixture(
                '4', 0x40, adat, null, null)).getNativeProgram();
        if (renderer.hasRenderableAudio(zeroCount)) fail("direct adat count gate", "started a sampled voice");
    }

    private static void auditCrossCodecFirstDecode() {
        byte[] coded = repeatedEncoded(256);
        int[] load8000 = new int[5 + coded.length];
        load8000[0] = 0x71;
        load8000[1] = 0x86;
        load8000[3] = 0x05;
        for (int i = 0; i < coded.length; i++) load8000[i + 5] = coded[i] & 255;
        MldDocument adat = activeAdatDocument(8, 4, 1, coded);
        List<TrackEvent> events = new ArrayList<TrackEvent>();
        events.add(md(0, 0, load8000));
        events.add(compact8002Load(1, 1, 1, 0x01, 8000, coded));
        events.add(md(2, 2, 0x71, 0x86, 0, 0x85, 0));
        events.add(resource(3, 3, 0x00, 0));
        events.add(compact8002Control(4, 4, 0x03, 1, 127));
        load8000[2] = 2;
        events.add(md(5, 31, load8000));
        events.add(md(6, 32, 0x71, 0x86, 0, 0x85, 0));
        events.add(compact8002Load(7, 60, 1, 0x01, 8000, coded));
        events.add(md(8, 64, 0x71, 0x86, 0, 0x85, 0));

        NativeProgram program = compile(adat, events, 96);
        StereoPcm pcm = new AudioRenderer().render(program);
        int awcStart = controlFrame(program, 4);
        int firstStart = controlFrame(program, 32);
        int cachedStart = controlFrame(program, 64);
        assertSilentRange("first start with the wrong codec leaves no voice", pcm, 0, awcStart);
        assertSignalInRange("rejected cross-type append leaves the active decoder selected",
                pcm, awcStart, firstStart);
        assertSignalInRange("matching codec permits the first decode", pcm, firstStart, cachedStart);
        short[] samples = pcm.copyInterleavedPcm16();
        int length = 2 * Mfi8000Decoder.decode(coded, 8000, 4, 1).getFrameCount();
        eqShorts("cached start after a different codec load uses the original decoded samples",
                Arrays.copyOfRange(samples, 2 * firstStart, 2 * firstStart + length),
                Arrays.copyOfRange(samples, 2 * cachedStart, 2 * cachedStart + length));
    }

    private static byte[] adatFixture(
            char versionMajor, int ainf, byte[] adat, byte[] extraAdat, byte[] track) {
        int headerLength = 3 + 10 + 7;
        int size = 10 + headerLength + 8 + adat.length;
        if (extraAdat != null) size += 8 + extraAdat.length;
        if (track != null) size += 8 + track.length;
        ByteBuffer file = ByteBuffer.allocate(size);
        file.putInt(0x6D656C6F).putInt(size - 8).putShort((short)headerLength); // melo
        file.put((byte)0).put((byte)0).put((byte)(track == null ? 0 : 1));
        file.putInt(0x76657273).putShort((short)4); // vers
        file.put((byte)'0').put((byte)versionMajor).put((byte)'0').put((byte)'1');
        file.putInt(0x61696E66).putShort((short)1).put((byte)ainf); // ainf
        file.putInt(0x61646174).putInt(adat.length).put(adat); // adat
        if (extraAdat != null) file.putInt(0x61646174).putInt(extraAdat.length).put(extraAdat);
        if (track != null) file.putInt(0x74726163).putInt(track.length).put(track); // trac
        return file.array();
    }

    private static void auditActiveAdatResourceStop() {
        byte[] encoded = repeatedEncoded(128);
        List<TrackEvent> baselineEvents = new ArrayList<TrackEvent>();
        baselineEvents.add(resource(0, 0, 0x80, 0x3C));
        baselineEvents.add(resource(1, 0, 0x00, 0x00, 0x3C));
        NativeProgram baselineProgram = compile(
                activeAdatDocument(0x08, 0x04, 0x01, encoded), baselineEvents, 2);
        StereoPcm baseline = new AudioRenderer().render(baselineProgram);

        List<TrackEvent> stoppedEvents = new ArrayList<TrackEvent>(baselineEvents);
        stoppedEvents.add(resource(2, 1, 0x01, 0x00));
        NativeProgram stoppedProgram = compile(
                activeAdatDocument(0x08, 0x04, 0x01, encoded), stoppedEvents, 2);
        AudioRenderer renderer = new AudioRenderer();
        if (!renderer.hasRenderableAudio(stoppedProgram)) {
            fail("active adat stop renderable", "false");
        }
        int stopFrame = controlFrame(stoppedProgram, 1);
        assertSilentAfter("7F:01 stops the matching active resource voice",
                baseline, renderer.render(stoppedProgram), stopFrame);
    }

    private static void auditActiveAdatResourceLevelOwnership() {
        byte[] encoded = new byte[] {0x12, 0x34};
        List<TrackEvent> events = new ArrayList<TrackEvent>();
        events.add(system(0, 0, 0xB0, 108));
        events.add(resource(1, 0, 0x80, 0x3C));
        events.add(resource(2, 0, 0x00, 0x00, 0x3C));
        NativeProgram program = compile(
                activeAdatDocument(0x08, 0x04, 0x01, encoded), events, 0);
        eq("B0 sampled resource level", 108, program.audio.resourceLevel);
        eq("B0 leaves sampled global level independent", 64, program.audio.globalSampledLevel);
        eqShorts("active adat consumes B0 as resource level", new short[] {
                0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0,
                0, 0, 1, 1, 2, 2, 4, 4, 5, 5, 5, 5, 5, 5, 5, 5
        }, new AudioRenderer().render(program).copyInterleavedPcm16());
    }

    private static void auditActiveAdatLiveChannelControls() {
        byte[] encoded = repeatedEncoded(128);

        List<TrackEvent> baselineEvents = new ArrayList<TrackEvent>();
        baselineEvents.add(resource(0, 0, 0x80, 0x3C));
        baselineEvents.add(resource(1, 0, 0x00, 0x00, 0x3C));
        StereoPcm baseline = new AudioRenderer().render(compile(
                activeAdatDocument(0x08, 0x04, 0x01, encoded), baselineEvents, 2));

        List<TrackEvent> mutedEvents = new ArrayList<TrackEvent>();
        mutedEvents.add(resource(0, 0, 0x80, 0x3C));
        mutedEvents.add(resource(1, 0, 0x00, 0x00, 0x3C));
        mutedEvents.add(resource(2, 1, 0x80, 0x00));
        StereoPcm muted = new AudioRenderer().render(compile(
                activeAdatDocument(0x08, 0x04, 0x01, encoded), mutedEvents, 2));

        int controlFrame = controlFrame(
                compile(activeAdatDocument(0x08, 0x04, 0x01, encoded), mutedEvents, 2), 1);
        short[] basePcm = baseline.copyInterleavedPcm16();
        short[] mutedPcm = muted.copyInterleavedPcm16();
        boolean baselineHasPostControlSignal = false;
        for (int frame = controlFrame; frame < Math.min(1024, baseline.getFrameCount()); frame++) {
            int sample = frame * 2;
            if (basePcm[sample] != 0 || basePcm[sample + 1] != 0) {
                baselineHasPostControlSignal = true;
            }
            if (mutedPcm[sample] != 0 || mutedPcm[sample + 1] != 0) {
                fail("live sampled channel level", "active voice ignored post-start 7F:80 at frame " + frame);
            }
        }
        if (!baselineHasPostControlSignal) {
            fail("live sampled channel level baseline", "fixture has no post-control signal");
        }

        List<TrackEvent> pannedEvents = new ArrayList<TrackEvent>();
        pannedEvents.add(resource(0, 0, 0x80, 0x3C));
        pannedEvents.add(resource(1, 0, 0x00, 0x00, 0x3C));
        pannedEvents.add(resource(2, 1, 0x81, 0x00));
        NativeProgram pannedProgram = compile(
                activeAdatDocument(0x08, 0x04, 0x01, encoded), pannedEvents, 2);
        assertLeftSilentAfter("7F:81 updates an active sampled voice",
                new AudioRenderer().render(pannedProgram), controlFrame(pannedProgram, 1));
    }

    private static void auditSharedLogicalSampledChannelOwners() {
        MachineDependentEvent machineStart = md(1, 0,
                0x71, 0x84, 0x00, 0x45, 0x00,
                0x00, 0x00, 0x00, 0x02, 0x12, 0x34);
        List<TrackEvent> resourceControlBeforeMachine = new ArrayList<TrackEvent>();
        resourceControlBeforeMachine.add(resource(0, 0, 0x80, 0x00));
        resourceControlBeforeMachine.add(machineStart);
        assertSilent("7F:80 owns machine logical sampled channel level",
                new AudioRenderer().render(compile(resourceControlBeforeMachine, 0)));

        List<List<TrackEvent>> crossTrackMachineLevel = emptyTrackEvents(3);
        crossTrackMachineLevel.get(0).add(machineStartOnTrack(
                0, 0, 0, 128, repeatedEncoded(128)));
        crossTrackMachineLevel.get(2).add(mdOnTrack(2, 0, 1, 0x71, 0x81, 0x00));
        NativeProgram crossTrackMachineLevelProgram = compileTracks(crossTrackMachineLevel, 2);
        StereoPcm crossTrackMachineLevelPcm = new AudioRenderer().render(crossTrackMachineLevelProgram);
        assertSignalInRange("71:81 outside track zero leaves the sample sounding",
                crossTrackMachineLevelPcm, controlFrame(crossTrackMachineLevelProgram, 1),
                crossTrackMachineLevelPcm.getFrameCount());

        List<TrackEvent> resourcePanBeforeMachine = new ArrayList<TrackEvent>();
        resourcePanBeforeMachine.add(resource(0, 0, 0x81, 0x00));
        resourcePanBeforeMachine.add(machineStart);
        assertLeftSilentAfter("7F:81 owns machine logical sampled channel pan",
                new AudioRenderer().render(compile(resourcePanBeforeMachine, 0)), 0);

        byte[] encoded = new byte[] {0x12, 0x34};
        List<TrackEvent> machineControlBeforeResource = new ArrayList<TrackEvent>();
        machineControlBeforeResource.add(md(0, 0, 0x71, 0x81, 0x00));
        machineControlBeforeResource.add(resource(1, 0, 0x00, 0x00, 0x3C));
        assertSilent("71:81 owns active-adat logical sampled channel level",
                new AudioRenderer().render(compile(
                        activeAdatDocument(0x08, 0x04, 0x01, encoded),
                        machineControlBeforeResource, 0)));

        List<TrackEvent> machinePanBeforeResource = new ArrayList<TrackEvent>();
        machinePanBeforeResource.add(md(0, 0, 0x71, 0x82, 0x00));
        machinePanBeforeResource.add(resource(1, 0, 0x00, 0x00, 0x3C));
        assertLeftSilentAfter("71:82 owns active-adat logical sampled channel pan",
                new AudioRenderer().render(compile(
                        activeAdatDocument(0x08, 0x04, 0x01, encoded),
                        machinePanBeforeResource, 0)), 0);
    }

    private static void auditFixedAndOutOfRangeRoutes() {
        byte[] encoded = repeatedEncoded(512);
        MldDocument ordinary = activeAdatDocument(8, 4, 1, encoded);
        MldDocument fixed = activeAdatDocument(0x81, 0x07, 8, 4, 1, encoded);
        TrackEvent pan = resource(0, 0, 0x81, 0x00);
        TrackEvent route9 = resource(1, 0, 0x90, 0x27);
        TrackEvent start = resource(2, 0, 0x00, 0x00, 0x3C);
        TrackEvent route2 = resource(4, 2, 0x90, 0x20);
        TrackEvent reset = resource(6, 4, 0x90, 0x3F);
        List<TrackEvent> routed = Arrays.asList(pan, route9, start, route2, reset);
        List<TrackEvent> invalid = Arrays.asList(
                pan, route9, start, resource(3, 1, 0x90, 0x28),
                route2, resource(5, 3, 0x90, 0x3E), reset);
        AudioRenderer renderer = new AudioRenderer();
        eqShorts("selectors 8 and 30 retain the previous sampled route",
                renderer.render(compile(ordinary, routed, 4)).copyInterleavedPcm16(),
                renderer.render(compile(ordinary, invalid, 4)).copyInterleavedPcm16());
        StereoPcm mainRoute = renderer.render(compile(ordinary, Arrays.asList(pan, start, reset), 4));
        assertLeftSilentAfter("audible route-0 reference", mainRoute, 0);
        eqShorts("fixed resource remains on route 0 through channel route changes",
                mainRoute.copyInterleavedPcm16(),
                renderer.render(compile(fixed, routed, 4)).copyInterleavedPcm16());
    }

    private static void auditSampledRoutes() {
        int[] samples = {100000, -20000, 3000, -5000, 7000, -11000, 13000, -17000, 19000, -23000};
        MfiAudioMixer.Buses buses = new MfiAudioMixer.Buses(1);
        buses.add(0, 0, samples[0], samples[1]);
        for (int route = 2; route <= 9; route++) buses.add(0, route, samples[route], 0);
        int pcm = buses.pcmFrame(0);
        eq("ten-bus downmix left", 1407, (short)pcm);
        eq("ten-bus downmix right", -468, (short)(pcm >>> 16));

        byte[] encoded = repeatedEncoded(1024);
        List<TrackEvent> events = new ArrayList<TrackEvent>();
        events.add(resource(0, 0, 0x81, 0x00));
        events.add(machineStart(1, 0, encoded.length, encoded));
        events.add(resource(2, 1, 0x90, 0x27));
        events.add(resource(3, 2, 0x90, 0x3F));
        NativeProgram program = compile(events, 2);
        AudioPlaybackSource playback = new AudioRenderer().preparePlayback(program);
        StereoPcm rendered = playback.renderLinear();
        int firstRouted = controlFrame(program, 1);
        int firstRestored = controlFrame(program, 2);
        short[] data = rendered.copyInterleavedPcm16();
        int audible = 0;
        for (int frame = 0; frame < rendered.getFrameCount(); frame++) {
            if (frame >= firstRouted && frame < firstRestored) {
                eq("live route9 mono downmix", data[2 * frame + 1], data[2 * frame]);
                if (data[2 * frame] != 0) audible++;
            } else {
                eq("live route0 preserves pan", 0, data[2 * frame]);
            }
        }
        if (audible == 0) fail("route9", "live route did not carry the playing slot");
        int transportStart = firstRouted - 1;
        int transportFrames = firstRestored + 1 - transportStart;
        byte[] streamed = playback.forTransport(0, playback.getLinearDurationMicros())
                .renderFrames(transportStart, transportFrames);
        eq("transport route window byte count", transportFrames * 4, streamed.length);
        for (int i = 0; i < streamed.length / 2; i++) {
            short sample = (short)((streamed[i * 2] & 0xFF) | (streamed[i * 2 + 1] << 8));
            eq("transport route downmix sample " + i, data[transportStart * 2 + i], sample);
        }
    }

    private static void auditChannelConfigRouting() throws IOException {
        MldCompiler compiler = new MldCompiler();
        AudioRenderer renderer = new AudioRenderer();
        byte[] adat = adatPayload(0x81, 0x03, 8, 4, 1, repeatedEncoded(4096));
        byte[] sampledTrack = {
            0, 0x7F, (byte)0x81, 0,
            0, 0x7F, 0, 0,
            40, 0x7F, (byte)0x90, 0x3F,
            40, (byte)0xFF, (byte)0xDF, 0
        };
        byte[] sampledFile = adatFixture('5', 1, adat, null, sampledTrack);
        NativeProgram sampled = compiler.compile(withThrd(sampledFile, 0xC3, 0, 0x21, 0, 0x27)).getNativeProgram();
        AudioProgram.AudioAction initial = sampled.audio.executionActions.get(0);
        eq("first audio thrd selector resolves to its bus", 3, initial.value);
        StereoPcm samplePcm = renderer.render(sampled);
        int clearFrame = controlFrame(sampled, 40);
        assertMonoSignal("thrd routes the first decoded sample to the mono bus",
                samplePcm.copyInterleavedPcm16(), 0, clearFrame);
        assertLeftSilentAfter("live selector 31 restores stereo on the active sample", samplePcm, clearFrame);

        byte[] resetTrack = {
            0, 0x7F, 0, 0,
            40, (byte)0xFF, (byte)0xBF, 0,
            5, 0x7F, 0, 0,
            40, (byte)0xFF, (byte)0xDF, 0
        };
        NativeProgram reset = compiler.compile(withThrd(
                adatFixture('5', 1, adat, null, resetTrack), 0, 0, 0x21)).getNativeProgram();
        StereoPcm resetPcm = renderer.render(reset);
        assertSignalInRange("the sampled voice is audible before BF", resetPcm, clearFrame - 128, clearFrame);
        int restartFrame = controlFrame(reset, 45);
        assertSilentRange("BF stops the current sampled voice", resetPcm, clearFrame, restartFrame);
        assertSignalInRange("a new voice uses the cached resource after BF", resetPcm, restartFrame, restartFrame + 128);
        if (!reset.audio.configBindings.isEmpty()) fail("BF route reset", "startup config reapplied");

        ByteArrayOutputStream bytes = new ByteArrayOutputStream();
        DataOutputStream ft = new DataOutputStream(bytes);
        ftEvent(ft, 0x92, 0x41, 1, 72, 64);
        ft.write(new byte[] {
            0, (byte)0xFF, (byte)0xE3, 0,
            0, 15, 30,
            0, 0x7F, (byte)0x90, 2,
            4, 0x7F, (byte)0x90, 8,
            0, 16, 15,
            4, 0x7F, (byte)0x90, 31,
            72, 15, 22,
            30, (byte)0xFF, (byte)0xDF, 0
        });
        byte[] ftFile = trackFile(bytes.toByteArray());
        NativeProgram synth = compiler.compile(withThrd(ftFile, 0, 0, 1)).getNativeProgram();
        int count = 0;
        for (AudioProgram.AudioAction action : synth.audio.executionActions) {
            if (action.kind == AudioProgram.ActionKind.SYNTH_ROUTE) count++;
        }
        eq("the startup selection, live selection, and clear execute", 3, count);
        int[] routes = {3, 4, 0};
        int noteIndex = 0;
        for (mld.semantic.MelodyProgram.NoteAction note : synth.melody.noteActions) {
            if (note.noteOn) eq("note-on captures route in stream order", routes[noteIndex++], note.synthRoute);
        }
        eq("routed note-on count", routes.length, noteIndex);
        StereoPcm synthPcm = renderer.render(synth);
        assertMonoSignal("an active FT note keeps the route selected at note-on",
                synthPcm.copyInterleavedPcm16(), 3200, 6400);
        int second = controlFrame(synth, 80);
        assertSignalInRange("a subsequent FT note still sounds", synthPcm, second, second + 1024);
        short[] stereo = synthPcm.copyInterleavedPcm16();
        boolean hasStereo = false;
        for (int frame = second; frame < second + 1024; frame++) {
            hasStereo |= stereo[frame * 2] != stereo[frame * 2 + 1];
        }
        if (!hasStereo) fail("a later FT note uses the cleared stereo route", "both channels match");

        NativeProgram ignored = compiler.compile(withThrd(ftFile, 0, 0, 31, 0, 1)).getNativeProgram();
        eqShorts("invalid first thrd selector neither clears nor admits the duplicate",
                renderer.render(compiler.compile(ftFile).getNativeProgram()).copyInterleavedPcm16(),
                renderer.render(ignored).copyInterleavedPcm16());
    }

    private static void assertMonoSignal(String name, short[] pcm, int from, int until) {
        boolean audible = false;
        for (int frame = from; frame < until; frame++) {
            eq(name, pcm[frame * 2], pcm[frame * 2 + 1]);
            audible |= pcm[frame * 2] != 0;
        }
        if (!audible) fail(name, "no audible frames");
    }

    private static void auditVoiceStartStateAndTiming() {
        List<TrackEvent> events = new ArrayList<TrackEvent>();
        events.add(md(0, 0, 0x71, 0x81, 0x28)); // part volume = 80
        events.add(md(1, 0, 0x71, 0x82, 0x10)); // part pan = 32
        events.add(system(2, 0, 0xB0, 90));
        events.add(md(
                3, 2,
                0x71, 0x84,
                0x00, 0x45, 0x00,
                0x00, 0x00, 0x00, 0x02,
                0x12, 0x34));
        StereoPcm rendered = new AudioRenderer().render(compile(events, 2));
        eq("timed render frames", 656, rendered.getFrameCount());
        short[] pcm = rendered.copyInterleavedPcm16();
        for (int i = 0; i < 1280; i++) {
            if (pcm[i] != 0) fail("timed render silence", "nonzero sample before raw-tick start");
        }
        eqShorts("voice-start resource/channel/global state",
                new short[] {0, 1, 0, 1, 0, 2, 1, 2},
                Arrays.copyOfRange(pcm, 1300, 1308));
    }

    private static void auditAuxiliary3dPlayback() throws IOException {
        byte[] adat = adatPayload(0x81, 0x03, 8, 4, 1, repeatedEncoded(8192));
        byte[] track = {
            0, 0x7F, (byte)0x90, 0x21,
            0, 0x7F, 0, 0,
            0, 0x7F, (byte)0xF0, 0, 6, (byte)0xE1, 64, (byte)158, (byte)128, 0, 100,
            20, 0x7F, (byte)0xF0, 0, 6, 1, 64, 98, (byte)128, 0, 100,
            120, (byte)0xFF, (byte)0xDF, 0
        };
        AudioRenderer renderer = new AudioRenderer();
        MldCompiler compiler = new MldCompiler();
        NativeProgram moving = compiler.compile(adatFixture('5', 1, adat, null, track)).getNativeProgram();
        AudioPlaybackSource source = renderer.preparePlayback(moving);
        short[] pcm = source.renderLinear().copyInterleavedPcm16();
        int block = Auxiliary3dTimeline.BLOCK_FRAMES;

        track[13] = 8;
        track[24] = 8;
        NativeProgram outOfRange = compiler.compile(adatFixture('5', 1, adat, null, track)).getNativeProgram();
        short[] ordinary = renderer.render(outOfRange).copyInterleavedPcm16();
        eqShorts("3D motion first affects the following native output block",
                Arrays.copyOf(ordinary, block * 2), Arrays.copyOf(pcm, block * 2));
        eq("3D rightward target keeps the first left block silent", 0, blockPeak(pcm, block, 0));
        if (blockPeak(pcm, block, 1) < 100 || blockPeak(ordinary, block, 0) < 100) {
            fail("3D routed signal", "expected both an audible route and a rightward position");
        }
        eq("3D retarget starts at the previous right-hand target", 0, blockPeak(pcm, block * 2, 0));
        eq("3D far left target", 0, blockPeak(pcm, block * 9, 1));
        int farLeft = blockPeak(pcm, block * 9, 0);
        if (farLeft < 100 || farLeft * 3 >= blockPeak(ordinary, block * 9, 0)) {
            fail("3D distance attenuation", "expected an audible attenuated far-left block");
        }

        track[3] = 0x20;
        track[13] = 1;
        track[24] = 1;
        NativeProgram otherSource = compiler.compile(adatFixture('5', 1, adat, null, track)).getNativeProgram();
        eqShorts("3D moves only its selected auxiliary bus",
                ordinary, renderer.render(otherSource).copyInterleavedPcm16());

        AudioPcmTimeline transport = source.forTransport(0, source.getLinearDurationMicros());
        for (int at = block - 17; at < block * 10; at += 509) {
            ByteBuffer window = ByteBuffer.wrap(transport.renderFrames(at, 509)).order(java.nio.ByteOrder.LITTLE_ENDIAN);
            for (int i = 0; i < 1018; i++) {
                eq("3D transport preserves PCM across block windows", pcm[at * 2 + i], window.getShort());
            }
        }
    }

    private static int blockPeak(short[] pcm, int frame, int channel) {
        int end = (frame + Auxiliary3dTimeline.BLOCK_FRAMES) * 2;
        int peak = 0;
        for (int i = frame * 2 + channel; i < end; i += 2) {
            peak = Math.max(peak, Math.abs((int)pcm[i]));
        }
        return peak;
    }

    private static void auditAuxiliary3dNativeLoops() {
        byte[] encoded = repeatedEncoded(8192);
        MldDocument adat = activeAdatDocument(8, 4, 1, encoded);
        AudioRenderer renderer = new AudioRenderer();
        for (boolean evolving : new boolean[] {false, true}) {
            List<TrackEvent> events = new ArrayList<TrackEvent>();
            events.add(resource(0, 0, 0x90, 0x21));
            events.add(resource(1, 0, 0x00, 0x00));
            events.add(system(2, 10, 0xDD, 0x00));
            events.add(resource(3, 14, 0xF0, 1, 64, 158, 128, 0, 40));
            if (evolving) events.add(system(4, 15, 0xBC, 0x3E));
            events.add(resource(5, 33, 0xF0, 1, 64, 98, 128, 0, 40));
            events.add(system(6, 42, 0xDD, 0x01));
            NativeProgram infinite = compile(adat, events, 42);
            AudioPlaybackSource source = renderer.preparePlayback(infinite);
            AudioPcmTimeline transport = source.forTransport(0, source.getLinearDurationMicros());

            events.set(events.size() - 1, system(6, 42, 0xDD, 0x15));
            short[] finite = renderer.render(compile(adat, events, 42)).copyInterleavedPcm16();
            for (int start = 0; start < 48000; start += 1051) {
                ByteBuffer window = ByteBuffer.wrap(transport.renderFrames(start, 1051))
                        .order(java.nio.ByteOrder.LITTLE_ENDIAN);
                for (int i = 0; i < 2102; i++) {
                    eq("3D continues on the native loop clock", finite[start * 2 + i], window.getShort());
                }
            }
        }
    }


    private static void auditMachineDurationLimit() {
        byte[] encoded = new byte[] {0x12, 0x34, 0x56, 0x78, (byte)0x9A};
        NativeProgram program = compile(Collections.<TrackEvent>singletonList(
                machineStart(0, 0, 3, encoded)), 0);
        AudioProgram.AudioAction action = program.audio.actions.get(0);
        eq("machine duration byte count", 3, action.durationByteCount);
        eq("machine load keeps full body remainder", 5, action.encodedPayloadLength());
        eqLong("machine rounded duration", 1L, action.durationMs);

        AudioRenderer renderer = new AudioRenderer();
        StereoPcm rendered = renderer.render(program);
        eq("machine voice duration cap", 32, rendered.getFrameCount());
        eqLong("machine capped linear duration", 1L,
                renderer.estimateLinearDurationMillis(program));
    }

    private static void auditZeroDurationSampledStart() {
        int startTick = 2; // 20 ms, on a native frame boundary.
        byte[] encoded = repeatedEncoded(16);
        NativeProgram program = compile(Collections.<TrackEvent>singletonList(
                machineStart(0, startTick, 1, encoded)), startTick);
        eqLong("single counted byte rounds to 0 ms", 0L, program.audio.executionActions.get(1).durationMs);

        AudioRenderer renderer = new AudioRenderer();
        int startFrame = controlFrame(program, startTick);
        StereoPcm rendered = renderer.render(program);
        eq("zero-ms start extends the rendered timeline by one frame", startFrame + 1, rendered.getFrameCount());
        eqLong("zero-ms start extends the estimated duration", 21L, renderer.estimateLinearDurationMillis(program));

        NativeProgram longer = compile(Collections.<TrackEvent>singletonList(
                machineStart(0, startTick, encoded.length, encoded)), startTick);
        StereoPcm reference = renderer.render(longer);
        assertSignalInRange("zero-ms start fixture", reference, startFrame + 1, reference.getFrameCount());
        eqShorts("zero-ms start renders only the first decoded frame",
                Arrays.copyOf(reference.copyInterleavedPcm16(), (startFrame + 1) * 2),
                rendered.copyInterleavedPcm16());
    }

    private static void auditMachine8001TwoBitRuntime() {
        byte[] encoded8 = repeatedEncoded(8);

        NativeProgram counted8k = compile(Collections.<TrackEvent>singletonList(
                machineStartWithControl(0, 0, 0x44, 0x00, 8, encoded8)), 0);
        AudioRenderer renderer = new AudioRenderer();
        if (!renderer.hasRenderableAudio(counted8k)) {
            fail("0x106 8k 2-bit direct start", "not renderable");
        }
        eq("0x106 8k 2-bit frame count", 128, renderer.render(counted8k).getFrameCount());

        NativeProgram inline16k = compile(Collections.<TrackEvent>singletonList(
                inlineMachineWithControl(0, 0, 0x4C, 0x00, encoded8)), 0);
        if (!renderer.hasRenderableAudio(inline16k)) {
            fail("0x109 16k 2-bit direct start", "not renderable");
        }
        eq("0x109 16k 2-bit frame count", 64, renderer.render(inline16k).getFrameCount());

        List<TrackEvent> loadThenStart = new ArrayList<TrackEvent>();
        loadThenStart.add(inlineMachineWithControl(0, 0, 0x14, 0x00, encoded8));
        loadThenStart.add(inlineMachineWithControl(1, 0, 0x94, 0x00, new byte[0]));
        NativeProgram startExisting32k = compile(loadThenStart, 0);
        if (!renderer.hasRenderableAudio(startExisting32k)) {
            fail("0x109 32k 2-bit start-existing", "not renderable");
        }
        eq("0x109 32k 2-bit start-existing frames", 32,
                renderer.render(startExisting32k).getFrameCount());

        List<TrackEvent> pendingAppend = new ArrayList<TrackEvent>();
        pendingAppend.add(machineStartWithControl(0, 0, 0x4C, 0x01, 4,
                new byte[] {0x12, 0x34, 0x56, 0x78}));
        pendingAppend.add(machineStartWithControl(1, 0, 0x0C, 0x00, 4,
                new byte[] {(byte)0x9A, (byte)0xBC, (byte)0xDE, (byte)0xF0}));
        NativeProgram pendingAppendProgram = compile(pendingAppend, 0);
        if (!renderer.hasRenderableAudio(pendingAppendProgram)) {
            fail("0x106 pending append restored op1", "not renderable");
        }
        eq("0x106 pending duration cache frames", 32,
                renderer.render(pendingAppendProgram).getFrameCount());

        List<TrackEvent> typeMismatch = new ArrayList<TrackEvent>();
        typeMismatch.add(compact8002Load(
                0, 0, 0, 0x00, 8000, nativeAwc2ProbeEncoded(81)));
        typeMismatch.add(machineStartWithControl(1, 0, 0x44, 0x00, 8, encoded8));
        NativeProgram typeMismatchProgram = compile(typeMismatch, 0);
        if (renderer.hasRenderableAudio(typeMismatchProgram)) {
            fail("pending 0x8002 to 0x8001 type mismatch", "unexpected voice");
        }
        renderer.preparePlayback(typeMismatchProgram);
    }

    private static void auditMachineLiveControls() {
        byte[] encoded = repeatedEncoded(128);
        MachineDependentEvent start = machineStart(0, 0, encoded.length, encoded);
        StereoPcm baseline = new AudioRenderer().render(compile(
                Collections.<TrackEvent>singletonList(start), 2));

        List<TrackEvent> mutedByChannel = new ArrayList<TrackEvent>();
        mutedByChannel.add(start);
        mutedByChannel.add(md(1, 1, 0x71, 0x81, 0x00));
        NativeProgram channelProgram = compile(mutedByChannel, 2);
        StereoPcm mutedPcm = new AudioRenderer().render(channelProgram);
        assertSilentAfter("71:81 updates an active machine voice",
                baseline, mutedPcm,
                controlFrame(channelProgram, 1));

        for (int manufacturer : new int[] {0x21, 0x31, 0x41, 0x61}) {
            mutedByChannel.set(1, md(1, 1, manufacturer, 0x81, 0x00));
            eqShorts("machine aliases apply the same live channel level as 71:81",
                    mutedPcm.copyInterleavedPcm16(),
                    new AudioRenderer().render(compile(mutedByChannel, 2)).copyInterleavedPcm16());
        }

        List<TrackEvent> pannedByChannel = new ArrayList<TrackEvent>();
        pannedByChannel.add(start);
        pannedByChannel.add(md(1, 1, 0x71, 0x82, 0x00));
        NativeProgram channelPanProgram = compile(pannedByChannel, 2);
        StereoPcm pannedPcm = new AudioRenderer().render(channelPanProgram);
        assertLeftSilentAfter("71:82 updates an active machine voice", pannedPcm, controlFrame(channelPanProgram, 1));
        for (int manufacturer : new int[] {0x21, 0x31, 0x41, 0x61}) {
            pannedByChannel.set(1, md(1, 1, manufacturer, manufacturer == 0x41 ? 0x80 : 0x82, 0x00));
            eqShorts("machine aliases apply the same live channel pan as 71:82",
                    pannedPcm.copyInterleavedPcm16(),
                    new AudioRenderer().render(compile(pannedByChannel, 2)).copyInterleavedPcm16());
        }

        List<TrackEvent> mutedByResource = new ArrayList<TrackEvent>();
        mutedByResource.add(start);
        mutedByResource.add(system(1, 1, 0xB0, 0));
        NativeProgram resourceProgram = compile(mutedByResource, 2);
        assertSilentAfter("B0 updates an active machine voice",
                baseline, new AudioRenderer().render(resourceProgram),
                controlFrame(resourceProgram, 1));

        List<TrackEvent> pannedByResource = new ArrayList<TrackEvent>();
        pannedByResource.add(start);
        pannedByResource.add(system(1, 1, 0xB1, 127));
        NativeProgram panProgram = compile(pannedByResource, 2);
        StereoPcm panned = new AudioRenderer().render(panProgram);
        assertRightSilentAfter("B1 updates an active machine voice",
                panned, controlFrame(panProgram, 1));
    }

    private static void auditLightweightLinearDuration() {
        List<TrackEvent> events = new ArrayList<TrackEvent>();
        events.add(md(
                0, 0,
                0x71, 0x84,
                0x00, 0x45, 0x00,
                0x00, 0x00, 0x00, 0x03,
                0x12, 0x34, 0x56));
        events.add(md(
                1, 1,
                0x71, 0x84,
                0x01, 0x4D, 0x00,
                0x00, 0x00, 0x00, 0x02,
                0x12, 0x34));
        NativeProgram program = compile(events, 1);
        AudioRenderer renderer = new AudioRenderer();
        StereoPcm rendered = renderer.render(program);
        long expectedMillis = ((long) rendered.getFrameCount() * 1000L
                + rendered.getSampleRate() - 1L) / rendered.getSampleRate();
        eqLong(
                "lightweight linear duration matches rendered frames",
                expectedMillis,
                renderer.estimateLinearDurationMillis(program));
    }


    private static void auditUnverifiedControlDoesNotPolluteVerifiedMix() {
        MachineDependentEvent start = md(1, 0,
                0x71, 0x84, 0x00, 0x45, 0x00,
                0x00, 0x00, 0x00, 0x02, 0x12, 0x34);
        StereoPcm baseline = new AudioRenderer().render(compile(
                Collections.<TrackEvent>singletonList(start), 0));

        List<TrackEvent> validPan = new ArrayList<TrackEvent>();
        validPan.add(md(0, 0, 0x11, 0x01, 0xF1, 0x06, 0x00, 0x00));
        validPan.add(start);
        StereoPcm panned = new AudioRenderer().render(compile(validPan, 0));
        assertLeftSilentAfter("compact native pan applies to sampled voice", panned, 0);

        List<TrackEvent> invalidPan = new ArrayList<TrackEvent>();
        invalidPan.add(md(0, 0, 0x11, 0x01, 0xF1, 0x06, 0x00, 0x40));
        invalidPan.add(start);
        NativeProgram invalidProgram = compile(invalidPan, 0);
        eq("invalid compact pan is semantic no-op", 1, invalidProgram.audio.actions.size());
        eqShorts("invalid compact pan leaves PCM unchanged",
                baseline.copyInterleavedPcm16(),
                new AudioRenderer().render(invalidProgram).copyInterleavedPcm16());
    }

    private static void auditAudioProfileMetadataDoesNotGateRenderer() {
        MachineDependentEvent start = md(1, 0,
                0x71, 0x84, 0x00, 0x45, 0x00,
                0x00, 0x00, 0x00, 0x02, 0x12, 0x34);
        NativeProgram baselineProgram = compile(
                Collections.<TrackEvent>singletonList(start), 0);
        StereoPcm baseline = new AudioRenderer().render(baselineProgram);

        List<TrackEvent> realWorldMixedProfile = new ArrayList<TrackEvent>();
        realWorldMixedProfile.add(md(0, 0,
                0x71, 0x8F,
                0x81, 0x01, 0x01,
                0x89, 0x01, 0x01,
                0x83, 0x01, 0x02,
                0x8B, 0x01, 0x02));
        realWorldMixedProfile.add(start);
        NativeProgram mixed = compile(realWorldMixedProfile, 0);
        if (!new AudioRenderer().hasRenderableAudio(mixed)) {
            fail("mixed 71:8F metadata", "Player no-op metadata blocked verified 71:84 audio");
        }
        eqShorts("mixed 71:8F metadata leaves PCM unchanged",
                baseline.copyInterleavedPcm16(),
                new AudioRenderer().render(mixed).copyInterleavedPcm16());

        List<TrackEvent> malformedMetadata = new ArrayList<TrackEvent>();
        malformedMetadata.add(md(0, 0, 0x71, 0x8F, 0x81, 0x01, 0x05));
        malformedMetadata.add(start);
        NativeProgram malformed = compile(malformedMetadata, 0);
        if (!new AudioRenderer().hasRenderableAudio(malformed)) {
            fail("unmodeled 71:8F metadata", "no-op metadata blocked verified 71:84 audio");
        }
        eqShorts("unmodeled 71:8F metadata leaves PCM unchanged",
                baseline.copyInterleavedPcm16(),
                new AudioRenderer().render(malformed).copyInterleavedPcm16());
        assertDiagnostic(malformed, Diagnostic.Severity.WARNING, 0);
    }

    private static void auditMixedUnsupportedProgramFailsClosed() {
        List<TrackEvent> events = new ArrayList<TrackEvent>();
        events.add(md(0, 0,
                0x71, 0x84, 0x00, 0x45, 0x00,
                0x00, 0x00, 0x00, 0x02, 0x12, 0x34));
        events.add(compact8002Load(1, 0, 1, 0x01, 0, repeatedEncoded(81)));
        NativeProgram program = compile(events, 0);
        if (new AudioRenderer().hasRenderableAudio(program)) {
            fail("mixed unsupported sampled path", "partial renderer output remained enabled");
        }
        assertPrepareRejected("mixed unsupported sampled path fail-closed", program);
    }

    private static void auditSampledInfiniteLoopClock() {
        byte[] encoded = repeatedEncoded(32);
        List<TrackEvent> events = new ArrayList<TrackEvent>();
        events.add(new SystemEvent(0, 0, 0, 0, 0xC3, 120, "tempo", -1, 48));
        events.add(system(1, 0, 0xB0, 110));
        events.add(system(2, 2, 0xDD, 0x00));
        events.add(machineStart(3, 3, encoded.length, encoded));
        events.add(system(4, 7, 0xB0, 90));
        events.add(system(5, 9, 0xDD, 0x01));

        NativeProgram program = compile(events, 9);
        AudioRenderer renderer = new AudioRenderer();
        if (!renderer.hasRenderableAudio(program)) {
            fail("sampled infinite loop", "stable sampled cycle was rejected");
        }
        NativeLoopRuntime.Cycle continued = program.nativeLoop.openRuntime().nextCycle();
        eqLong("native loop clock counts the tempo segment once",
                72916L, continued.transportEndMicros - continued.transportStartMicros);
        eqLong("cycle duration matches its event timestamps",
                continued.transportEndMicros, continued.transportMicrosAtRawTick(continued.rawEndTick));

        AudioPlaybackSource source = renderer.preparePlayback(program);
        AudioPcmTimeline timeline = source.forTransport(0, source.getLinearDurationMicros());
        byte[] first = timeline.renderFrames(1000L, 256);
        byte[] proof = timeline.renderFrames(3333L, 256);
        byte[] repeated = timeline.renderFrames(5666L, 256);
        eq("repeated sampled voice byte count", 1024, repeated.length);
        if (Arrays.equals(proof, new byte[1024]) || Arrays.equals(first, proof)) {
            fail("sampled infinite loop", "audible proof pass should reflect the carried resource level");
        }
        if (!Arrays.equals(proof, repeated)) {
            fail("sampled infinite loop", "transport did not repeat the proven sampled pass");
        }
    }

    private static void auditEvolvingSampledLoop() {
        List<TrackEvent> events = new ArrayList<TrackEvent>();
        events.add(system(0, 0, 0xB0, 100));
        byte[] encoded = repeatedEncoded(4096);
        events.add(machineStart(1, 1, encoded.length, encoded));
        events.add(system(2, 2, 0xDD, 0x00));
        events.add(system(3, 7, 0xBD, 0x43));
        events.add(system(4, 9, 0xDD, 0x01));
        NativeProgram evolving = compile(events, 9);
        events.set(4, system(4, 9, 0xDD, 0x15)); // Five finite rewinds.
        short[] expected = new AudioRenderer().render(compile(events, 9)).copyInterleavedPcm16();
        int continuedFrame = (int)((evolving.nativeLoop.initialEndMicros() + 10000L) * 32 / 1000);
        AudioPcmTimeline timeline = checkLoopFrames("sampled loop", evolving, expected, continuedFrame + 2 * 2240);
        byte[] restored = timeline.renderFrames(continuedFrame, 128);
        eq("backward read bytes", 512, restored.length);
        if (Arrays.equals(restored, new byte[512])) {
            fail("evolving native PCM", "backward read did not restore the pre-loop voice tail");
        }
        checkWindow("backward read", expected, continuedFrame, restored);
        byte[] seek = timeline.renderFrames(continuedFrame, 128, 20000L);
        if (!Arrays.equals(seek, new byte[512])) {
            fail("evolving native PCM seek", "a voice started before the seek was replayed");
        }
    }

    private static void auditEvolvingFtSynthLoop() throws IOException {
        byte[] prefix = {
                0, (byte)0xFF, (byte)0xFF, 0, 6, 0x71, (byte)0x92, 0x41, 1, 60, 0
        };
        byte[] loop = {
            2, (byte)0xFF, (byte)0xDD, 0,
            1, 15, 5,
            4, (byte)0xFF, (byte)0xBD, 0x43,
            2, (byte)0xFF, (byte)0xDD, 1
        };
        byte[] track = ByteBuffer.allocate(prefix.length + loop.length).put(prefix).put(loop).array();
        MldCompiler compiler = new MldCompiler();
        NativeProgram evolving = compiler.compile(trackFile(track)).getNativeProgram();
        track[track.length - 1] = 0x15;
        NativeProgram finite = compiler.compile(trackFile(track)).getNativeProgram();
        int end = (int)(evolving.nativeLoop.initialEndMicros() * 32 / 1000) + 4000;
        checkLoopFrames("FT synth loop", evolving, new AudioRenderer().render(finite).copyInterleavedPcm16(), end);

        // Without any FT command, the ordinary notes must still follow the evolving loop.
        loop[loop.length - 1] = 1;
        NativeProgram nativeLoop = compiler.compile(trackFile(loop)).getNativeProgram();
        loop[loop.length - 1] = 0x15;
        AudioRenderer ft = AudioRenderer.fuetrek();
        short[] expected = ft.render(compiler.compile(trackFile(loop)).getNativeProgram()).copyInterleavedPcm16();
        AudioPlaybackSource source = ft.preparePlayback(nativeLoop);
        AudioPcmTimeline live = source.forTransport(0, source.getLinearDurationMicros());
        if (!live.isInfinite()) fail("FT factory loop", "no continuation");
        checkWindow("FT factory loop", expected, 0, live.renderFrames(0, end));
    }

    private static AudioPcmTimeline checkLoopFrames(
            String name, NativeProgram evolving, short[] expected, int end) {
        AudioPlaybackSource source = new AudioRenderer().preparePlayback(evolving);
        AudioPcmTimeline timeline = source.forTransport(0, source.getLinearDurationMicros());
        if (!timeline.isInfinite()) fail(name, "continuation did not use native PCM");
        for (int start = 0; start < end; start += 509) {
            int count = Math.min(509, end - start);
            byte[] window = timeline.renderFrames(start, count);
            eq(name + " bytes", count * 4, window.length);
            checkWindow(name, expected, start, window);
        }
        return timeline;
    }

    private static void checkWindow(String name, short[] expected, int start, byte[] window) {
        ByteBuffer actual = ByteBuffer.wrap(window).order(java.nio.ByteOrder.LITTLE_ENDIAN);
        for (int i = start * 2; actual.hasRemaining(); i++) {
            if (expected[i] != actual.getShort()) fail(name + " sample", Integer.toString(i));
        }
    }

    private static void auditLegacyMachineControlVersionGate() {
        byte[] encoded = repeatedEncoded(192);
        List<TrackEvent> events = Arrays.<TrackEvent>asList(
                compact8002Load(0, 0, 0, 0x00, 8000, encoded),
                compact8002Control(1, 0, 0x03, 0, 127),
                md(2, 0, 0x61, 0x81, 0));
        TopLevelChunk version = new TopLevelChunk("vers", 13, 4, 2, "info",
                new byte[] {'0', '4', '0', '1'}, 0, "0401");
        MldDocument document = new MldDocument(
                "melo", 0, 13, 0, 0, 1, 0, 0,
                Collections.emptyList(), Collections.singletonList(version), Collections.emptyList());
        AudioRenderer renderer = new AudioRenderer();
        assertSilent("legacy machine level applies before MFi 4", renderer.render(compile(events, 0)));
        StereoPcm modern = renderer.render(compile(document, events, 0));
        assertSignalInRange("MFi 4 ignores the legacy machine level", modern, 0, modern.getFrameCount());
    }

    private static void auditFractionalLoopFramePhase() {
        long passMicros = 78740L;
        AudioPlaybackSource.Voice impulse = new AudioPlaybackSource.Voice(0L, 0L, 1, 1) {
            @Override
            void mix(MfiAudioMixer.Buses buses, int sourceIndex, int targetIndex, int count) {
                buses.add(targetIndex, 0, 6400, 6400);
            }
        };
        AudioPcmTimeline timeline = new AudioPcmTimeline(
                Collections.singletonList(impulse),
                -1,
                passMicros,
                1L,
                null,
                null,
                null,
                null);
        long frame = passMicros * 1000L * AudioPlaybackSource.NATIVE_SAMPLE_RATE / 1000000L;
        ByteBuffer pcm = ByteBuffer.wrap(timeline.renderFrames(frame - 1, 3))
                .order(java.nio.ByteOrder.LITTLE_ENDIAN);
        eq("before pass 1000", 0, pcm.getInt());
        eq("pass 1000 starts on the absolute clock", 100, pcm.getShort());
        eq("pass 1000 right channel", 100, pcm.getShort());
        eq("after pass 1000", 0, pcm.getInt());
    }

    private static void assertDiagnostic(NativeProgram program, Diagnostic.Severity severity, int eventIndex) {
        for (Diagnostic diagnostic : program.audio.diagnostics) {
            if (diagnostic.severity == severity && diagnostic.eventIndex == eventIndex) return;
        }
        fail("event " + eventIndex, "missing " + severity + " diagnostic");
    }

    private static void assertPrepareRejected(String name, NativeProgram program) {
        try {
            new AudioRenderer().preparePlayback(program);
            fail(name, "expected strict renderer rejection");
        } catch (IllegalArgumentException expected) {
            // expected
        }
    }

    private static void auditStrictRendererBoundary() {
        List<TrackEvent> events = new ArrayList<TrackEvent>();
        events.add(md(
                0, 0,
                0x71, 0x84,
                0x00, 0x45, 0x01,
                0x00, 0x00, 0x00, 0x01,
                0x12));
        NativeProgram program = compile(events, 0);
        same("nonzero raw control byte keeps 0x8001 support",
                AudioProgram.RendererSupport.VERIFIED_8001_4BIT,
                program.audio.actions.get(0).rendererSupport);
        if (new AudioRenderer().hasRenderableAudio(program)) {
            fail("pending load without start", "expected no sampled-audio voice");
        }

        List<TrackEvent> forcedOp3Load = new ArrayList<TrackEvent>();
        forcedOp3Load.add(machineStartWithControl(
                0, 0, 0xC5, 0x01, 2, new byte[] {0x12, 0x34}));
        forcedOp3Load.add(compact8002Control(1, 1, 0x03, 0, 127));
        NativeProgram forcedOp3Program = compile(forcedOp3Load, 1);
        if (!new AudioRenderer().hasRenderableAudio(forcedOp3Program)) {
            fail("raw-1 incoming op3 forced load", "compact start did not reach loaded 0x8001");
        }

    }


    private static MachineDependentEvent compact8002Load(
            int eventIndex, int rawTick, int slot, int control, int sampleRate, byte[] encoded) {
        return compact8002LoadOnTrack(0, eventIndex, rawTick, slot, control, sampleRate, encoded);
    }

    private static MachineDependentEvent compact8002LoadOnTrack(
            int trackIndex, int eventIndex, int rawTick, int slot, int control,
            int sampleRate, byte[] encoded) {
        int[] body = new int[8 + encoded.length];
        body[0] = 0x11;
        body[1] = 0x01;
        body[2] = 0xF0;
        body[3] = 0x07;
        body[4] = slot;
        body[5] = control;
        body[6] = (sampleRate >>> 8) & 0xFF;
        body[7] = sampleRate & 0xFF;
        for (int i = 0; i < encoded.length; i++) body[8 + i] = encoded[i] & 0xFF;
        return mdOnTrack(trackIndex, eventIndex, rawTick, body);
    }

    private static MachineDependentEvent compact8002Control(
            int eventIndex, int rawTick, int command, int... operands) {
        return compact8002ControlOnTrack(0, eventIndex, rawTick, command, operands);
    }

    private static MachineDependentEvent compact8002ControlOnTrack(
            int trackIndex, int eventIndex, int rawTick, int command, int... operands) {
        int[] body = new int[4 + operands.length];
        body[0] = 0x11;
        body[1] = 0x01;
        body[2] = 0xF1;
        body[3] = command;
        for (int i = 0; i < operands.length; i++) body[4 + i] = operands[i];
        return mdOnTrack(trackIndex, eventIndex, rawTick, body);
    }

    private static MachineDependentEvent mixed8002Load(
            int eventIndex, int rawTick, int slot, int control, int sampleRate, byte[] encoded) {
        int[] body = new int[7 + encoded.length];
        body[0] = 0x31;
        body[1] = 0x10;
        body[2] = 0x07;
        body[3] = slot;
        body[4] = control;
        body[5] = (sampleRate >>> 8) & 0xFF;
        body[6] = sampleRate & 0xFF;
        for (int i = 0; i < encoded.length; i++) body[7 + i] = encoded[i] & 0xFF;
        return md(eventIndex, rawTick, body);
    }

    private static MachineDependentEvent mixed8002Control(
            int eventIndex, int rawTick, int command, int... operands) {
        int[] body = new int[3 + operands.length];
        body[0] = 0x31;
        body[1] = 0x10;
        body[2] = command;
        for (int i = 0; i < operands.length; i++) body[3 + i] = operands[i];
        return md(eventIndex, rawTick, body);
    }

    private static MachineDependentEvent machineStart(
            int eventIndex, int rawTick, int durationByteCount, byte[] encoded) {
        return machineStartOnTrack(0, eventIndex, rawTick, durationByteCount, encoded);
    }

    private static MachineDependentEvent machineStartWithControl(
            int eventIndex,
            int rawTick,
            int opFormat,
            int control,
            int durationByteCount,
            byte[] encoded) {
        int[] body = new int[9 + encoded.length];
        body[0] = 0x71;
        body[1] = 0x84;
        body[2] = 0x00;
        body[3] = opFormat;
        body[4] = control;
        body[5] = (durationByteCount >>> 24) & 0xFF;
        body[6] = (durationByteCount >>> 16) & 0xFF;
        body[7] = (durationByteCount >>> 8) & 0xFF;
        body[8] = durationByteCount & 0xFF;
        for (int i = 0; i < encoded.length; i++) body[9 + i] = encoded[i] & 0xFF;
        return md(eventIndex, rawTick, body);
    }

    private static MachineDependentEvent inlineMachineWithControl(
            int eventIndex, int rawTick, int opFormat, int control, byte[] encoded) {
        int[] body = new int[5 + encoded.length];
        body[0] = 0x61;
        body[1] = 0x83;
        body[2] = 0x00;
        body[3] = opFormat;
        body[4] = control;
        for (int i = 0; i < encoded.length; i++) body[5 + i] = encoded[i] & 0xFF;
        return md(eventIndex, rawTick, body);
    }

    private static MachineDependentEvent machineStartOnTrack(
            int trackIndex, int eventIndex, int rawTick, int durationByteCount, byte[] encoded) {
        int[] body = new int[9 + encoded.length];
        body[0] = 0x71;
        body[1] = 0x84;
        body[2] = 0x00;
        body[3] = 0x45;
        body[4] = 0x00;
        body[5] = (durationByteCount >>> 24) & 0xFF;
        body[6] = (durationByteCount >>> 16) & 0xFF;
        body[7] = (durationByteCount >>> 8) & 0xFF;
        body[8] = durationByteCount & 0xFF;
        for (int i = 0; i < encoded.length; i++) body[9 + i] = encoded[i] & 0xFF;
        return mdOnTrack(trackIndex, eventIndex, rawTick, body);
    }

    private static byte[] repeatedEncoded(int length) {
        byte[] encoded = new byte[length];
        for (int i = 0; i < encoded.length; i++) {
            encoded[i] = (byte)((i & 1) == 0 ? 0x12 : 0x34);
        }
        return encoded;
    }

    private static byte[] nativeAwc2ProbeEncoded(int length) {
        byte[] seed = new byte[] {0x07, 0x70, (byte)0x8F, 0x00, (byte)0xFF};
        byte[] encoded = new byte[length];
        for (int i = 0; i < encoded.length; i++) encoded[i] = seed[i % seed.length];
        return encoded;
    }

    private static byte[] nativeAwc2RandomProbeEncoded(int length) {
        byte[] encoded = new byte[length];
        int state = 0x6D2B79F5;
        for (int i = 0; i < encoded.length; i++) {
            state ^= state << 13;
            state ^= state >>> 17;
            state ^= state << 5;
            encoded[i] = (byte)state;
        }
        return encoded;
    }

    private static int nativeCacheHash(DecodedSampledResource decoded, int channels) {
        int hash = 0x811C9DC5;
        int[] stereo = decoded.copyInterleavedStereo();
        for (int i = 0; i < stereo.length; i += channels == 1 ? 2 : 1) {
            hash = (hash ^ stereo[i]) * 16777619;
        }
        return hash;
    }

    private static void assertPcmHash(String name, StereoPcm pcm, int frames, int expectedHash) {
        eq(name + " frames", frames, pcm.getFrameCount());
        int hash = 0x811C9DC5;
        for (short sample : pcm.copyInterleavedPcm16()) {
            hash = (hash ^ sample) * 16777619;
        }
        eq(name + " PCM", expectedHash, hash);
    }

    private static int controlFrame(NativeProgram program, int rawTick) {
        return (int)AudioPlaybackSource.microsToFrameFloor(
                program.timing.rawTickToMicros(rawTick), AudioPlaybackSource.NATIVE_SAMPLE_RATE);
    }

    private static void assertPcmEqualsFrom(
            String name, StereoPcm expected, StereoPcm actual, int firstFrame) {
        eq(name + " frame count", expected.getFrameCount(), actual.getFrameCount());
        if (firstFrame < 0 || firstFrame >= expected.getFrameCount()) {
            fail(name, "no PCM to compare at frame " + firstFrame);
        }
        short[] expectedSamples = expected.copyInterleavedPcm16();
        short[] actualSamples = actual.copyInterleavedPcm16();
        for (int frame = firstFrame; frame < expected.getFrameCount(); frame++) {
            int sample = frame * 2;
            if (expectedSamples[sample] != actualSamples[sample]
                    || expectedSamples[sample + 1] != actualSamples[sample + 1]) {
                fail(name, "PCM mismatch at frame " + frame);
            }
        }
    }

    private static void assertSignalInRange(
            String name, StereoPcm pcm, int firstFrame, int endFrame) {
        short[] samples = pcm.copyInterleavedPcm16();
        for (int frame = Math.max(0, firstFrame); frame < Math.min(endFrame, pcm.getFrameCount()); frame++) {
            int sample = frame * 2;
            if (samples[sample] != 0 || samples[sample + 1] != 0) return;
        }
        fail(name, "no nonzero sample in frame range");
    }

    private static void assertSilentRange(
            String name, StereoPcm pcm, int firstFrame, int endFrame) {
        if (firstFrame < 0 || firstFrame >= endFrame || endFrame > pcm.getFrameCount()) {
            fail(name, "invalid silence range " + firstFrame + ".." + endFrame
                    + " in " + pcm.getFrameCount() + " frames");
        }
        short[] samples = pcm.copyInterleavedPcm16();
        for (int frame = firstFrame; frame < endFrame; frame++) {
            int sample = frame * 2;
            if (samples[sample] != 0 || samples[sample + 1] != 0) {
                fail(name, "nonzero sample at frame " + frame);
            }
        }
    }

    private static void assertLeftSilentAfter(String name, StereoPcm pcm, int firstFrame) {
        short[] samples = pcm.copyInterleavedPcm16();
        boolean rightSignal = false;
        for (int frame = firstFrame; frame < pcm.getFrameCount(); frame++) {
            int sample = frame * 2;
            if (samples[sample] != 0) fail(name, "left channel audible at frame " + frame);
            if (samples[sample + 1] != 0) rightSignal = true;
        }
        if (!rightSignal) fail(name, "fixture has no right-channel signal");
    }

    private static void assertRightSilentAfter(String name, StereoPcm pcm, int firstFrame) {
        short[] samples = pcm.copyInterleavedPcm16();
        boolean leftSignal = false;
        for (int frame = firstFrame; frame < pcm.getFrameCount(); frame++) {
            int sample = frame * 2;
            if (samples[sample] != 0) leftSignal = true;
            if (samples[sample + 1] != 0) fail(name, "right channel audible at frame " + frame);
        }
        if (!leftSignal) fail(name, "fixture has no left-channel signal");
    }

    private static void assertSilent(String name, StereoPcm pcm) {
        if (pcm.getFrameCount() > 0) assertSilentRange(name, pcm, 0, pcm.getFrameCount());
    }

    private static void assertSilentAfter(
            String name, StereoPcm baseline, StereoPcm actual, int firstFrame) {
        assertSignalInRange(name + " baseline", baseline, firstFrame, baseline.getFrameCount());
        if (firstFrame < actual.getFrameCount()) {
            assertSilentRange(name, actual, firstFrame, actual.getFrameCount());
        }
    }

    private static NativeProgram compileTracks(
            List<List<TrackEvent>> trackEvents, int totalRawTicks) {
        MldDocument document = new MldDocument(
                "melo", 0, 0, 0, 0, trackEvents.size(), 0, 0,
                Collections.<Long>emptyList(), Collections.emptyList(), Collections.emptyList());
        List<DecodedTrack> tracks = new ArrayList<DecodedTrack>();
        for (int trackIndex = 0; trackIndex < trackEvents.size(); trackIndex++) {
            tracks.add(SemanticTestSupport.decodedTrack(trackIndex, trackEvents.get(trackIndex), totalRawTicks));
        }
        return new NativeCompiler().compile(document, tracks);
    }

    private static List<List<TrackEvent>> emptyTrackEvents(int count) {
        List<List<TrackEvent>> tracks = new ArrayList<List<TrackEvent>>();
        for (int i = 0; i < count; i++) tracks.add(new ArrayList<TrackEvent>());
        return tracks;
    }

    private static MldDocument activeAdatDocument(
            int rateKHz, int codedBits, int channels, byte[] encoded) {
        return activeAdatDocument(0x81, rateKHz, codedBits, channels, encoded);
    }

    private static MldDocument activeAdatDocument(
            int selector, int rateKHz, int codedBits, int channelFormat, byte[] encoded) {
        return activeAdatDocument(selector, 0x03, rateKHz, codedBits, channelFormat, encoded);
    }

    private static MldDocument activeAdatDocument(
            int selector, int flags, int rateKHz, int codedBits, int channelFormat, byte[] encoded) {
        byte[] payload = adatPayload(selector, flags, rateKHz, codedBits, channelFormat, encoded);
        List<TopLevelChunk> chunks = new ArrayList<TopLevelChunk>();
        chunks.add(new TopLevelChunk(
                "ainf", 13, 1, 2, "header", new byte[] {0x01}, 0, null));
        chunks.add(new TopLevelChunk(
                "adat", 42, payload.length, 4, "resource", payload, 0, null));
        return new MldDocument(
                "melo", 0, 32, 0, 0, 1, 0, 0,
                Collections.<Long>emptyList(), chunks, Collections.emptyList());
    }

    private static byte[] adatPayload(
            int selector, int flags, int rateKHz, int codedBits, int channelFormat, byte[] encoded) {
        byte[] payload = new byte[13 + encoded.length];
        payload[0] = 0x00;
        payload[1] = 0x0B;
        payload[2] = (byte)selector;
        payload[3] = (byte)flags;
        payload[4] = 'a';
        payload[5] = 'd';
        payload[6] = 'p';
        payload[7] = 'm';
        payload[8] = 0x00;
        payload[9] = 0x03;
        payload[10] = (byte)rateKHz;
        payload[11] = (byte)codedBits;
        payload[12] = (byte)channelFormat;
        System.arraycopy(encoded, 0, payload, 13, encoded.length);
        return payload;
    }

    private static MachineDependentEvent md(int eventIndex, int rawTick, int... values) {
        return mdOnTrack(0, eventIndex, rawTick, values);
    }

    private static MachineDependentEvent mdOnTrack(
            int trackIndex, int eventIndex, int rawTick, int... values) {
        byte[] payload = new byte[values.length];
        for (int i = 0; i < values.length; i++) payload[i] = (byte) values[i];
        return new MachineDependentEvent(trackIndex, eventIndex, 0, rawTick, 0xFF, payload);
    }


    private static ResourceEvent resource(
            int eventIndex, int rawTick, int command, int... values) {
        byte[] body = new byte[values.length];
        for (int i = 0; i < values.length; i++) body[i] = (byte)values[i];
        return new ResourceEvent(
                0, eventIndex, 0, rawTick, command,
                TrackDecoder.resourceName(command), body, command >= 0xF0);
    }

    private static SystemEvent system(int eventIndex, int rawTick, int command, int value) {
        return new SystemEvent(
                0, eventIndex, 0, rawTick, command, value,
                TrackDecoder.commandName(command), -1, -1);
    }

    private static void eq(String name, int expected, int actual) {
        if (expected != actual) fail(name, "expected " + expected + ", got " + actual);
    }

    private static void eqLong(String name, long expected, long actual) {
        if (expected != actual) fail(name, "expected " + expected + ", got " + actual);
    }

    private static void eqShorts(String name, short[] expected, short[] actual) {
        if (!Arrays.equals(expected, actual)) {
            fail(name, "expected " + Arrays.toString(expected)
                    + ", got " + Arrays.toString(actual));
        }
    }

    private static void eqPrefixShorts(String name, short[] expected, short[] actual) {
        if (actual.length < expected.length) {
            fail(name, "expected at least " + expected.length + " values, got " + actual.length);
        }
        for (int i = 0; i < expected.length; i++) {
            if (expected[i] != actual[i]) {
                fail(name, "mismatch at " + i + ": expected " + expected[i]
                        + ", got " + actual[i]);
            }
        }
    }

    private static void assertShortZeroRange(
            String name, short[] actual, int fromInclusive, int toExclusive) {
        for (int i = fromInclusive; i < toExclusive; i++) {
            if (actual[i] != 0) fail(name, "nonzero value " + actual[i] + " at " + i);
        }
    }

    private static void eqPrefixInts(String name, int[] expected, int[] actual) {
        if (actual.length < expected.length) {
            fail(name, "expected at least " + expected.length + " values, got " + actual.length);
        }
        for (int i = 0; i < expected.length; i++) {
            if (expected[i] != actual[i]) {
                fail(name, "mismatch at " + i + ": expected " + expected[i]
                        + ", got " + actual[i]);
            }
        }
    }

    private static void assert8002DecodeRejected(String name, byte[] encoded, int channels) {
        try {
            Mfi8002Decoder.decode(encoded, 8000, 4, channels);
            fail(name, "native AWC2 rejection was not preserved");
        } catch (IllegalArgumentException expected) {
            // expected
        }
    }

    private static void same(String name, Object expected, Object actual) {
        if (expected != actual) fail(name, "expected " + expected + ", got " + actual);
    }

    private static void fail(String name, String detail) {
        throw new AssertionError(name + ": " + detail);
    }
}
