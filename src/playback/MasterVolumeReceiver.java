package playback;

import java.util.Arrays;

import javax.sound.midi.InvalidMidiDataException;
import javax.sound.midi.MidiMessage;
import javax.sound.midi.Receiver;
import javax.sound.midi.ShortMessage;

/** Applies GUI master volume while preserving per-channel CC7 state. */
final class MasterVolumeReceiver implements Receiver {
    private final Receiver delegate;
    private final int[] channelVolumes = new int[16];
    private int masterVolume = 127;

    MasterVolumeReceiver(Receiver delegate) {
        this.delegate = delegate;
        Arrays.fill(channelVolumes, 100);
    }

    @Override
    public void send(MidiMessage message, long timeStamp) {
        if (message instanceof ShortMessage) {
            ShortMessage source = (ShortMessage) message;
            if (source.getCommand() == ShortMessage.CONTROL_CHANGE && source.getData1() == 7) {
                int channel = source.getChannel();
                channelVolumes[channel] = source.getData2();
                sendChannelVolume(channel, timeStamp);
                return;
            }
        }
        delegate.send(message, timeStamp);
    }

    void setMasterVolume(int value) {
        masterVolume = value;
        for (int channel = 0; channel < channelVolumes.length; channel++) {
            sendChannelVolume(channel, -1L);
        }
    }

    private void sendChannelVolume(int channel, long timeStamp) {
        ShortMessage volume = new ShortMessage();
        try {
            volume.setMessage(
                    ShortMessage.CONTROL_CHANGE,
                    channel,
                    7,
                    MasterVolume.scaleChannelVolume(channelVolumes[channel], masterVolume));
            delegate.send(volume, timeStamp);
        } catch (InvalidMidiDataException ignored) {
            // Values are clamped above; keep playback alive if a provider rejects the message.
        }
    }

    @Override
    public void close() {
        delegate.close();
    }
}
