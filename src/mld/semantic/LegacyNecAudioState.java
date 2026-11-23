package mld.semantic;

import java.util.Arrays;
import java.util.Base64;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.NavigableSet;
import java.util.TreeSet;

import mld.decode.MachineDependentEvent;
import mld.decode.MachineDescriptorMatcher.LegacyNecCommand;
import mld.format.MldDocument;
import mld.format.TopLevelChunk;

/** Track-zero MFi 2 sampled slots and gates for the original NEC commands. */
final class LegacyNecAudioState {
    private static final int MAX_SLOT = 62;
    private final Map<Integer, AudioProgram.AudioAction> samples =
            new LinkedHashMap<Integer, AudioProgram.AudioAction>();
    private final Map<Integer, NavigableSet<Integer>> gates =
            new LinkedHashMap<Integer, NavigableSet<Integer>>();
    private AudioProgram.AudioAction voice;
    private int level = 127;

    static boolean appliesTo(MldDocument document) {
        TopLevelChunk version = document.firstTopLevelChunk("vers");
        return version != null && version.payloadLength() == 4
                && version.payloadByte(0) == '0' && version.payloadByte(1) == '2';
    }

    void handle(MachineDependentEvent event, LegacyNecCommand command, int order,
            List<AudioProgram.AudioAction> actions, List<AudioProgram.AudioAction> execution,
            List<Diagnostic> diagnostics) {
        if (event.trackIndex != 0) return;
        int length = event.payloadLength();
        switch (command) {
            case LOAD:
                if (length < 6 || event.payloadByte(3) > MAX_SLOT || event.payloadByte(4) > 1) {
                    unsupported(event, order, actions, diagnostics, "Invalid legacy NEC sample header.");
                    return;
                }
                int slot = event.payloadByte(3);
                int rate = event.payloadByte(4) == 0 ? 4000 : 8000;
                byte[] data = Arrays.copyOfRange(event.copyPayload(), 5, length);
                AudioProgram.AudioAction load = action(order, event.eventIndex, event.rawTick,
                        AudioProgram.ActionKind.SLOT_LOAD, slot, rate, -1, data,
                        AudioProgram.RendererSupport.VERIFIED_NEC_LEGACY_ADPCM);
                samples.put(Integer.valueOf(slot), load);
                actions.add(load);
                break;
            case PLAY:
                if (length != 5) {
                    unsupported(event, order, actions, diagnostics, "Invalid legacy NEC play event length.");
                    return;
                }
                play(event, order, actions, execution);
                break;
            case LEVEL:
                if (length != 4) {
                    unsupported(event, order, actions, diagnostics, "Invalid legacy NEC level event length.");
                    return;
                }
                if (event.payloadByte(3) <= 0x3F) {
                    level = 2 * event.payloadByte(3);
                    actions.add(action(order, event.eventIndex, event.rawTick,
                            AudioProgram.ActionKind.CHANNEL_LEVEL, -1, -1, level, null,
                            AudioProgram.RendererSupport.CONTROL_ONLY));
                }
                break;
            default:
                break;
        }
    }

    private void play(MachineDependentEvent event, int order, List<AudioProgram.AudioAction> actions,
            List<AudioProgram.AudioAction> execution) {
        int slot = event.payloadByte(3);
        int gate = event.payloadByte(4);
        if (slot == 0 || slot > MAX_SLOT || gate == 0) return;
        actions.add(action(order, event.eventIndex, event.rawTick, AudioProgram.ActionKind.SLOT_START,
                slot, -1, gate, null, AudioProgram.RendererSupport.CONTROL_ONLY));

        Integer key = Integer.valueOf(slot);
        NavigableSet<Integer> pending = gates.get(key);
        if (pending == null) {
            pending = new TreeSet<Integer>();
            gates.put(key, pending);
        }
        int expires = (int)Math.min(Integer.MAX_VALUE, (long)event.rawTick + gate);
        NavigableSet<Integer> earlier = pending.headSet(Integer.valueOf(expires), false);
        boolean refresh = !earlier.isEmpty();
        earlier.clear();
        pending.add(Integer.valueOf(expires));
        if (refresh) return;

        stop(event.rawTick, execution);
        AudioProgram.AudioAction loaded = samples.get(key);
        if (loaded != null) {
            voice = action(order, event.eventIndex, event.rawTick, AudioProgram.ActionKind.SLOT_START,
                    slot, loaded.sampleRate, level, loaded.copyEncodedPayload(),
                    AudioProgram.RendererSupport.VERIFIED_NEC_LEGACY_ADPCM);
            execution.add(voice);
        }
    }

    void advance(int rawTick, List<AudioProgram.AudioAction> execution) {
        if (voice != null) {
            int expires = gates.get(Integer.valueOf(voice.slot)).first().intValue();
            if (expires <= rawTick) stop(expires, execution);
        }
        Iterator<NavigableSet<Integer>> entries = gates.values().iterator();
        while (entries.hasNext()) {
            NavigableSet<Integer> pending = entries.next();
            pending.headSet(Integer.valueOf(rawTick), true).clear();
            if (pending.isEmpty()) entries.remove();
        }
    }

    private void stop(int rawTick, List<AudioProgram.AudioAction> execution) {
        if (voice == null) return;
        execution.add(action(voice.order, voice.eventIndex, rawTick, AudioProgram.ActionKind.SLOT_STOP,
                voice.slot, -1, -1, null, AudioProgram.RendererSupport.CONTROL_ONLY));
        voice = null;
    }

    void appendFingerprint(StringBuilder out, int rawOrigin) {
        out.append(level).append(':').append(voice == null ? -1 : voice.slot).append('|');
        for (Map.Entry<Integer, AudioProgram.AudioAction> entry : samples.entrySet()) {
            AudioProgram.AudioAction sample = entry.getValue();
            out.append(entry.getKey()).append(':').append(sample.sampleRate).append(',')
                    .append(Base64.getEncoder().encodeToString(sample.copyEncodedPayload())).append(';');
        }
        out.append('|');
        for (Map.Entry<Integer, NavigableSet<Integer>> entry : gates.entrySet()) {
            out.append(entry.getKey()).append(':');
            for (int expires : entry.getValue()) out.append(expires - rawOrigin).append(',');
            out.append(';');
        }
    }

    private static AudioProgram.AudioAction action(int order, int eventIndex, int rawTick,
            AudioProgram.ActionKind kind, int slot, int rate, int value, byte[] data,
            AudioProgram.RendererSupport support) {
        return new AudioProgram.AudioAction(order, AudioProgram.SourceKind.MACHINE_DEPENDENT, kind,
                0, eventIndex, rawTick, -1, -1, 0, slot, -1, -1, AudioProgram.AudioType.NEC_LEGACY_ADPCM,
                -1, -1, rate, rate > 0 ? 4 : -1, rate > 0 ? 1 : -1, -1, -1, -1L, value,
                false, false, true, support, AudioProgram.BranchEffect.BACKEND_ACTION,
                AudioProgram.BranchEffect.NO_ACTION, data);
    }

    private static void unsupported(MachineDependentEvent event, int order,
            List<AudioProgram.AudioAction> actions, List<Diagnostic> diagnostics, String message) {
        diagnostics.add(new Diagnostic("AUDIO_NEC_LEGACY_UNSUPPORTED", Diagnostic.Severity.UNSUPPORTED,
                event.trackIndex, event.eventIndex, event.rawTick, message));
        actions.add(action(order, event.eventIndex, event.rawTick, AudioProgram.ActionKind.SLOT_CONTROL,
                -1, -1, -1, null, AudioProgram.RendererSupport.RECOGNIZED_UNSUPPORTED));
    }
}
