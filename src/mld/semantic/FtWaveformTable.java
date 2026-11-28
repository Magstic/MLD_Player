package mld.semantic;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/** Upload state shared by the FT waveform commands on the native event timeline. */
final class FtWaveformTable {
    private enum State { RECEIVING, INTERRUPTED, INVALID }

    private final Upload[] uploads = new Upload[128];
    private int currentWave = -1;

    void apply(MachineSynthCommand command) {
        switch (command.ftEffect) {
            case WAVE_CLEAR:
                Arrays.fill(uploads, null);
                currentWave = -1;
                break;
            case WAVE_DEFINE:
                define(command.waveform);
                break;
            case WAVE_APPEND:
                append(command.waveform);
                break;
            default:
                break;
        }
    }

    private void define(MachineSynthCommand.WaveformTransfer wave) {
        Upload previous = uploads[wave.waveId];
        if (previous == null || previous.state != State.INVALID) {
            uploads[wave.waveId] = new Upload(wave);
        }
    }

    private void append(MachineSynthCommand.WaveformTransfer fragment) {
        int id = fragment.waveId;
        Upload upload = uploads[id];
        if (upload == null || upload.state == State.INVALID) return;
        if (upload.state == State.INTERRUPTED) {
            upload.invalidate();
            return;
        }
        if (currentWave >= 0 && currentWave != id) {
            uploads[currentWave].state = State.INTERRUPTED;
        }
        currentWave = id;
        if (upload.lastPart >= 0 && fragment.part != upload.lastPart + 1) {
            upload.invalidate();
            return;
        }
        upload.lastPart = fragment.part;
        if (upload.completed == null) {
            upload.written += fragment.appendSamplesTo(upload.samples, upload.written);
            if (upload.written == upload.samples.length) {
                upload.completed = new MelodyProgram.SynthWaveform(id, upload.loopStart, upload.loopEnd, upload.samples);
                upload.samples = null;
            }
        }
    }

    List<MelodyProgram.SynthWaveform> completedWaveforms() {
        List<MelodyProgram.SynthWaveform> results = new ArrayList<MelodyProgram.SynthWaveform>();
        for (Upload upload : uploads) {
            if (upload != null && upload.completed != null) results.add(upload.completed);
        }
        return results;
    }

    private static final class Upload {
        final int loopStart;
        final int loopEnd;
        State state = State.RECEIVING;
        int lastPart = -1;
        int written;
        byte[] samples;
        MelodyProgram.SynthWaveform completed;

        Upload(MachineSynthCommand.WaveformTransfer wave) {
            loopStart = wave.loopStart;
            loopEnd = wave.loopEnd;
            samples = new byte[wave.sampleCount];
        }

        void invalidate() {
            state = State.INVALID;
            samples = null;
            completed = null;
        }
    }
}
