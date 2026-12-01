package playback;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Locale;
import java.util.concurrent.TimeUnit;

import javax.sound.midi.MidiDevice;
import javax.sound.midi.MidiSystem;
import javax.sound.midi.MidiUnavailableException;
import javax.sound.midi.Sequencer;

/** Discovers selectable host MIDI outputs without opening playback resources. */
public final class MidiOutputCatalog {
    private static final MidiOutput SYSTEM_GM = new MidiOutput(
            "System GM", MidiOutput.Backend.JAVA_SYNTH, null, null, null);
    private static final MidiOutput VIRTUAL_MIDI_SYNTH = new MidiOutput(
            "VirtualMIDISynth", MidiOutput.Backend.MIDI_DEVICE, "VirtualMIDISynth", null, null);
    private static final MidiOutput FLUID_SYNTH = FluidSynthBackend.discoverOutput();
    private static final String VIRTUAL_SYNTH_REGISTRY_KEY =
            "HKLM\\SOFTWARE\\Microsoft\\Windows\\CurrentVersion\\Uninstall\\CoolSoft VirtualMIDISynth";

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
        if (findReceiverDevice(VIRTUAL_MIDI_SYNTH.deviceNameFragment) != null) {
            outputs.add(VIRTUAL_MIDI_SYNTH);
        }
        return Collections.unmodifiableList(outputs);
    }

    public static void openVirtualMidiSynthConfigurator() throws IOException, InterruptedException {
        Path executable = null;
        for (String registryView : new String[] {"/reg:64", "/reg:32"}) {
            Path directory = virtualMidiSynthInstallDirectory(registryView);
            if (directory != null) {
                Path candidate = directory.resolve("VirtualMIDISynth.exe");
                if (Files.isRegularFile(candidate)) {
                    executable = candidate;
                    break;
                }
            }
        }
        if (executable == null) {
            throw new IOException("VirtualMIDISynth Configurator could not be found.");
        }
        new ProcessBuilder(executable.toString(), "--configurator").inheritIO().start();
    }

    private static Path virtualMidiSynthInstallDirectory(String registryView)
            throws IOException, InterruptedException {
        String windows = System.getenv("SystemRoot");
        if (windows == null) {
            return null;
        }
        Path registry = Paths.get(windows, "System32", "reg.exe");
        Process query = new ProcessBuilder(registry.toString(), "query", VIRTUAL_SYNTH_REGISTRY_KEY,
                "/v", "InstallLocation", registryView).redirectErrorStream(true).start();
        try (BufferedReader output = new BufferedReader(new InputStreamReader(query.getInputStream()))) {
            if (!query.waitFor(2, TimeUnit.SECONDS) || query.exitValue() != 0) {
                return null;
            }
            String line;
            while ((line = output.readLine()) != null) {
                String[] entry = line.trim().split("\\s{2,}", 3);
                if (entry.length == 3 && "InstallLocation".equalsIgnoreCase(entry[0])) {
                    Path directory = Paths.get(entry[2]);
                    return directory.isAbsolute() ? directory : null;
                }
            }
            return null;
        } finally {
            if (query.isAlive()) {
                query.destroyForcibly();
            }
        }
    }

    static MidiOutput preferredAutomaticOutput() {
        String preference = System.getProperty("mld.midi.device", "auto");
        if ("default".equalsIgnoreCase(preference) || "gervill".equalsIgnoreCase(preference)) {
            return SYSTEM_GM;
        }
        if (!"auto".equalsIgnoreCase(preference) && !"virtual".equalsIgnoreCase(preference)) {
            MidiDevice requested = findReceiverDevice(preference);
            if (requested != null) {
                return new MidiOutput(
                        requested.getDeviceInfo().getName(),
                        MidiOutput.Backend.MIDI_DEVICE,
                        preference,
                        null,
                        null);
            }
        }
        if (findReceiverDevice(VIRTUAL_MIDI_SYNTH.deviceNameFragment) != null) {
            return VIRTUAL_MIDI_SYNTH;
        }
        return SYSTEM_GM;
    }

    static MidiDevice findReceiverDevice(String nameFragment) {
        if (nameFragment == null || nameFragment.isEmpty()) {
            return null;
        }
        MidiDevice.Info[] infos = MidiSystem.getMidiDeviceInfo();
        for (MidiDevice.Info info : infos) {
            try {
                MidiDevice device = MidiSystem.getMidiDevice(info);
                if (device instanceof Sequencer || device.getMaxReceivers() == 0) {
                    continue;
                }
                String name = info.getName();
                if (name != null && name.toLowerCase(Locale.ROOT).contains(nameFragment.toLowerCase(Locale.ROOT))) {
                    return device;
                }
            } catch (MidiUnavailableException ignored) {
                // Unavailable devices are not selectable output candidates.
            }
        }
        return null;
    }
}
