package mld.semantic;

import java.util.Arrays;

/** Upload state shared by the FT waveform commands on the native event timeline. */
final class FtWaveformTable {
    private enum State { RECEIVING, INTERRUPTED, INVALID }

    private final Upload[] uploads = new Upload[128];
    private int currentWave = -1;

    MachineSynthCommand.WaveformUpdate apply(MachineSynthCommand command) {
        switch (command.ftEffect) {
            case WAVE_CLEAR:
                Arrays.fill(uploads, null);
                currentWave = -1;
                return null;
            case WAVE_DEFINE:
                return define(command.waveform);
            case WAVE_APPEND:
                return append(command.waveform);
            default:
                return null;
        }
    }

    private MachineSynthCommand.WaveformUpdate define(MachineSynthCommand.WaveformTransfer wave) {
        Upload previous = uploads[wave.waveId];
        if (previous != null && previous.state == State.INVALID) return null;
        uploads[wave.waveId] = new Upload(wave.sampleCount);
        return new MachineSynthCommand.WaveformUpdate(false, 0, 0);
    }

    private MachineSynthCommand.WaveformUpdate append(MachineSynthCommand.WaveformTransfer fragment) {
        int id = fragment.waveId;
        Upload upload = uploads[id];
        if (upload == null || upload.state == State.INVALID) return null;
        if (upload.state == State.INTERRUPTED) {
            upload.invalidate();
            return new MachineSynthCommand.WaveformUpdate(true, 0, 0);
        }
        if (currentWave >= 0 && currentWave != id) {
            uploads[currentWave].state = State.INTERRUPTED;
        }
        currentWave = id;
        if (upload.lastPart >= 0 && fragment.part != upload.lastPart + 1) {
            upload.invalidate();
            return new MachineSynthCommand.WaveformUpdate(true, 0, 0);
        }
        upload.lastPart = fragment.part;
        int remaining = upload.sampleCount - upload.written;
        if (remaining == 0) return null;
        int offset = upload.written;
        int count = Math.min(fragment.sampleCount, remaining);
        upload.written += count;
        return new MachineSynthCommand.WaveformUpdate(false, offset, count);
    }

    private static final class Upload {
        final int sampleCount;
        State state = State.RECEIVING;
        int lastPart = -1;
        int written;

        Upload(int sampleCount) {
            this.sampleCount = sampleCount;
        }

        void invalidate() {
            state = State.INVALID;
        }
    }
}
