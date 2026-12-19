package playback;

import java.util.List;
import java.util.function.BooleanSupplier;

import javax.sound.midi.MidiDevice;
import javax.sound.midi.MidiMessage;
import javax.sound.midi.MidiSystem;
import javax.sound.midi.MidiUnavailableException;

/** One output, driven exclusively by the playback thread. */
abstract class MidiOutputConnection implements AutoCloseable {
    private int volume = -1;

    static MidiOutputConnection open(MidiOutput requested, PlaybackContent content,
            BooleanSupplier stopRequested) throws MidiUnavailableException, InterruptedException {
        if (requested != null && requested.backend == MidiOutput.Backend.FLUIDSYNTH) {
            return FluidSynthBackend.openReceiver(requested, content, stopRequested);
        }
        MidiDevice device = requested == null ? MidiOutputCatalog.configuredDevice() : null;
        if (device != null) {
            try {
                return openDevice(device);
            } catch (MidiUnavailableException ignored) {
                // The preferred device is busy. Use the Java synthesizer.
            }
        }
        return openDevice(MidiSystem.getSynthesizer());
    }

    private static MidiOutputConnection openDevice(MidiDevice device) throws MidiUnavailableException {
        device.open();
        try {
            MasterVolumeReceiver receiver = new MasterVolumeReceiver(device.getReceiver());
            return new MidiOutputConnection() {
                @Override String description() { return device.getDeviceInfo().getName(); }
                @Override void applyVolume(int value) { receiver.setMasterVolume(value); }

                @Override
                void sendBatch(List<? extends MidiMessage> messages) {
                    for (MidiMessage message : messages) receiver.send(message, -1L);
                }

                @Override
                public void close() {
                    try {
                        receiver.close();
                    } finally {
                        device.close();
                    }
                }
            };
        } catch (MidiUnavailableException | RuntimeException e) {
            device.close();
            throw e;
        }
    }

    final void syncVolume(MasterVolume master) {
        int value = master == null ? 127 : master.getValue();
        if (value == volume) return;
        volume = value;
        applyVolume(value);
    }

    abstract void applyVolume(int value);
    abstract void sendBatch(List<? extends MidiMessage> messages);
    abstract String description();
    void checkHealth() throws MidiUnavailableException { }
    @Override public abstract void close();
}
