package playback;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

import javax.sound.midi.MidiDevice;
import javax.sound.midi.MidiSystem;
import javax.sound.midi.MidiUnavailableException;
import javax.sound.midi.Sequencer;

/** Discovers selectable host MIDI outputs without opening playback resources. */
public final class MidiOutputCatalog {
    private static final MidiOutput SYSTEM_GM = new MidiOutput(
            "System GM", MidiOutput.Backend.JAVA_SYNTH, null, null);
    private static final MidiOutput FLUID_SYNTH = FluidSynthBackend.discoverOutput();

    private MidiOutputCatalog() {
    }

    public static List<MidiOutput> availableOutputs() {
        List<MidiOutput> outputs = new ArrayList<MidiOutput>();
        try {
            MidiSystem.getSynthesizer();
            outputs.add(SYSTEM_GM);
        } catch (MidiUnavailableException ignored) {
            // The Java runtime has no synthesizer provider.
        }
        if (FLUID_SYNTH != null) {
            outputs.add(FLUID_SYNTH);
        }
        return Collections.unmodifiableList(outputs);
    }

    static MidiDevice configuredDevice() {
        String name = System.getProperty("mld.midi.device", "").trim();
        if (name.isEmpty() || "auto".equalsIgnoreCase(name)
                || "default".equalsIgnoreCase(name) || "gervill".equalsIgnoreCase(name)) {
            return null;
        }
        for (MidiDevice.Info info : MidiSystem.getMidiDeviceInfo()) {
            if (!matchesDeviceName(name, info.getName())) continue;
            try {
                MidiDevice device = MidiSystem.getMidiDevice(info);
                if (!(device instanceof Sequencer) && device.getMaxReceivers() != 0) return device;
            } catch (MidiUnavailableException ignored) {
                // Unavailable devices are not selectable output candidates.
            }
        }
        return null;
    }

    static boolean matchesDeviceName(String requested, String available) {
        return requested.equalsIgnoreCase(available);
    }
}
