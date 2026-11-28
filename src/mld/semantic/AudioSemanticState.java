package mld.semantic;

import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;

import mld.decode.MachineDependentEvent;
import mld.decode.MachineDescriptorMatcher;
import mld.decode.ResourceEvent;
import mld.decode.SystemEvent;
import mld.format.MldDocument;

/**
 * Single mutable owner for native sampled-audio state.
 *
 * Structural resource parsing stays in {@link AudioState}; machine payload interpretation stays
 * pure in {@link MachineAudioInterpreter}. This class owns cross-family channel/slot/config/route
 * state and freezes it into {@link AudioProgram}.
 */
final class AudioSemanticState {
    private static final int INITIAL_MASTER_VOLUME = 100;
    private static final int DEFAULT_RESOURCE_LEVEL = 127;
    private static final int DEFAULT_RESOURCE_PAN = 64;
    private static final int DEFAULT_GLOBAL_SAMPLED_LEVEL = 64;

    private final List<AudioProgram.ResourceCatalogEntry> catalog;
    private final List<AudioProgram.InitialChannelConfig> initialConfigs;
    private final List<AudioProgram.ResourceEventState> resourceEvents =
            new ArrayList<AudioProgram.ResourceEventState>();
    private final List<AudioProgram.AudioAction> actions =
            new ArrayList<AudioProgram.AudioAction>();
    private final List<AudioProgram.AudioAction> executionActions =
            new ArrayList<AudioProgram.AudioAction>();
    private final List<Diagnostic> diagnostics = new ArrayList<Diagnostic>();
    private final Map<Integer, MutableChannelState> channels =
            new LinkedHashMap<Integer, MutableChannelState>();
    private final Map<Integer, MutableSlotState> slots =
            new LinkedHashMap<Integer, MutableSlotState>();
    private final Map<Integer, SharedSlotCache> sharedSlotCaches =
            new LinkedHashMap<Integer, SharedSlotCache>();
    // The adat loader and direct machine 0x002 share the registration marker.
    private final boolean[] registeredResourceSlots = new boolean[64];
    private final Map<String, MutableConfigBinding> configs =
            new LinkedHashMap<String, MutableConfigBinding>();
    private final int[] routeFlags = filled(16, -1);
    private final int[] routeClasses = filled(16, -1);
    private final MachineDescriptorMatcher descriptorMatcher = new MachineDescriptorMatcher();
    private final LegacyNecAudioState legacyNec;
    private final List<String> warnings;
    private final Set<String> warningKeys;
    private AudioProgram.AudioType loadedCodec = AudioProgram.AudioType.NONE;
    private int masterVolume = INITIAL_MASTER_VOLUME;
    private int resourceLevel = DEFAULT_RESOURCE_LEVEL;
    private int resourcePan = DEFAULT_RESOURCE_PAN;

    AudioSemanticState(MldDocument document, List<String> warnings, Set<String> warningKeys) {
        this.warnings = warnings;
        this.warningKeys = warningKeys;
        this.legacyNec = LegacyNecAudioState.appliesTo(document) ? new LegacyNecAudioState() : null;
        boolean directAdat = AudioState.declaresDirectAdat(document);
        this.catalog = AudioState.buildCatalog(document, directAdat, warnings, warningKeys);
        this.initialConfigs = directAdat ? Collections.<AudioProgram.InitialChannelConfig>emptyList()
                : AudioState.buildInitialChannelConfigs(document, warnings, warningKeys);
        for (AudioProgram.InitialChannelConfig config : initialConfigs) {
            configs.put(
                    configKey(config.target, config.logicalChannel),
                    new MutableConfigBinding(
                            config.target,
                            config.logicalChannel,
                            config.rawSubvalue,
                            false,
                            -1,
                            -1));
        }
        if (directAdat) startDirectAdat(document);
    }

    private void startDirectAdat(MldDocument document) {
        AudioProgram.ResourceCatalogEntry entry = AudioState.findActiveAdatByIndex(catalog, 0);
        if (AudioState.hasDirectAdatLayout(document) && entry != null
                && entry.selectorId >= 0x80 && entry.selectorId <= 0x82
                && entry.sampledResource != null && entry.sampledResource.encodedPayloadLength() > 0) {
            AudioProgram.AudioAction action = resourceStart(
                    entry, AudioProgram.SourceKind.HEADER, 0, -1, -1, 0, 0, 0, 127);
            if (action.rendererSupport.isVerifiedCodec()) {
                actions.add(action);
                startResourceSlot(action);
                return;
            }
        }
        diagnostics.add(new Diagnostic(
                "AUDIO_DIRECT_ADAT_UNSUPPORTED",
                Diagnostic.Severity.UNSUPPORTED,
                -1, -1, 0,
                "MFi 4 direct playback requires a nonzero ainf count and a supported first adat at the resource-stage boundary."));
    }

    void handleResource(
            ResourceEvent event,
            int order,
            int[] voiceMap,
            TimingState.Runtime timingState) {
        int before = resourceEvents.size();
        AudioState.handleEvent(
                event,
                catalog,
                resourceEvents,
                voiceMap,
                timingState,
                warnings,
                warningKeys);
        if (resourceEvents.size() == before) {
            return;
        }
        AudioProgram.ResourceEventState state = resourceEvents.get(resourceEvents.size() - 1);
        AudioProgram.AudioAction action = resourceAction(event, state, order);
        if (action == null) {
            return;
        }
        actions.add(action);
        if (action.kind == AudioProgram.ActionKind.RESOURCE_START) {
            if (!startResourceSlot(action)) {
                executionActions.add(action);
                diagnostics.add(new Diagnostic(
                        "AUDIO_RENDERER_RESOURCE_ADAT_UNSUPPORTED",
                        Diagnostic.Severity.UNSUPPORTED,
                        event.trackIndex,
                        event.eventIndex,
                        event.rawTick,
                        "Active-adat resource is outside the supported sampled codec profiles."));
            }
            return;
        }
        apply(action);
        addResourceExecutionAction(action);
        if (action.kind == AudioProgram.ActionKind.CONFIG_SELECT) {
            diagnostics.add(new Diagnostic(
                    "AUDIO_CONFIG_TABLE_UNRESOLVED",
                    Diagnostic.Severity.INFO,
                    event.trackIndex,
                    event.eventIndex,
                    event.rawTick,
                    "Live 0x7F90 selector state is preserved; backend config-table contents are not present in the MLD file."));
        }
    }

    private boolean startResourceSlot(AudioProgram.AudioAction action) {
        AudioProgram.ResourceCatalogEntry entry = catalogEntry(action.linkedCatalogIndex);
        if (entry == null || entry.length < 4) return false;
        int index = action.slot;
        Integer key = Integer.valueOf(index);
        if (!registeredResourceSlots[index]) {
            if (!action.rendererSupport.isVerifiedCodec()) return false;
            AudioProgram.SampledResource resource = entry.sampledResource;
            if (!loadWithoutRelease(key, action, resource.copyEncodedPayload(), resource.followsChannelRoute())) {
                return true;
            }
            registeredResourceSlots[index] = true;
        }
        if (action.logicalChannel >= 0 && action.logicalChannel < 16) {
            startSlot(key, action, action.logicalChannel, -1L);
        }
        return true;
    }

    void advance(int rawTick) {
        if (legacyNec != null) legacyNec.advance(rawTick, executionActions);
    }

    void handleMachine(MachineDependentEvent event, MachineDescriptorMatcher.Match match, int order) {
        if (match == null) {
            if (legacyNec != null) {
                MachineDescriptorMatcher.LegacyNecCommand command = descriptorMatcher.matchLegacyNec(event);
                if (command != null) {
                    legacyNec.handle(event, command, order, actions, executionActions, diagnostics);
                }
            }
            return;
        }
        AudioProgram.AudioAction action =
                MachineAudioInterpreter.interpret(event, match, order, diagnostics);
        if (action == null) {
            return;
        }
        actions.add(action);
        applyMachineAction(action);
    }

    void handleSystem(SystemEvent event, int order) {
        if (event.trackIndex != 0) {
            return;
        }
        if (event.command == 0xBF) {
            masterVolume = INITIAL_MASTER_VOLUME;
            return;
        }
        if (event.value < 0 || event.value >= 0x80) {
            return;
        }

        AudioProgram.ActionKind kind;
        int value;
        if (event.command == 0xB0) {
            masterVolume = event.value;
            resourceLevel = masterVolume;
            kind = AudioProgram.ActionKind.RESOURCE_LEVEL;
            value = resourceLevel;
        } else if (event.command == 0xBD) {
            masterVolume = clamp(0, 127, masterVolume + event.value - 0x40);
            resourceLevel = masterVolume;
            kind = AudioProgram.ActionKind.RESOURCE_LEVEL;
            value = resourceLevel;
        } else if (event.command == 0xB1) {
            resourcePan = event.value;
            kind = AudioProgram.ActionKind.RESOURCE_PAN;
            value = resourcePan;
        } else {
            return;
        }
        AudioProgram.AudioAction action = systemControlAction(event, order, kind, value);
        actions.add(action);
        executionActions.add(action);
    }

    private static AudioProgram.AudioAction systemControlAction(
            SystemEvent event, int order, AudioProgram.ActionKind kind, int value) {
        return new AudioProgram.AudioAction(
                order,
                AudioProgram.SourceKind.SYSTEM,
                kind,
                event.trackIndex,
                event.eventIndex,
                event.rawTick,
                -1,
                -1,
                -1,
                -1,
                -1,
                -1,
                AudioProgram.AudioType.NONE,
                -1,
                -1,
                -1,
                -1,
                -1,
                -1,
                -1,
                -1L,
                value,
                false,
                false,
                true,
                AudioProgram.RendererSupport.CONTROL_ONLY,
                AudioProgram.BranchEffect.BACKEND_ACTION,
                AudioProgram.BranchEffect.STATE_ONLY,
                null);
    }

    AudioProgram finish() {
        List<AudioProgram.ChannelState> channelSnapshots = new ArrayList<AudioProgram.ChannelState>();
        for (MutableChannelState state : channels.values()) {
            channelSnapshots.add(new AudioProgram.ChannelState(
                    state.logicalChannel,
                    state.levelKnown,
                    state.level,
                    state.levelPhaseGated,
                    state.panKnown,
                    state.pan,
                    state.panPhaseGated,
                    state.routeKnown,
                    state.route));
        }

        List<AudioProgram.SlotState> slotSnapshots = new ArrayList<AudioProgram.SlotState>();
        for (MutableSlotState state : slots.values()) {
            slotSnapshots.add(state.snapshot());
        }

        List<AudioProgram.ConfigBinding> configSnapshots = new ArrayList<AudioProgram.ConfigBinding>();
        for (MutableConfigBinding state : configs.values()) {
            configSnapshots.add(new AudioProgram.ConfigBinding(
                    state.target,
                    state.logicalChannel,
                    state.selector,
                    state.clearWhenOutOfRange,
                    state.sourceTrack,
                    state.rawTick));
        }

        return new AudioProgram(
                catalog,
                initialConfigs,
                resourceEvents,
                actions,
                executionActions,
                channelSnapshots,
                slotSnapshots,
                configSnapshots,
                new AudioProgram.RouteState(routeFlags, routeClasses),
                resourceLevel,
                resourcePan,
                DEFAULT_GLOBAL_SAMPLED_LEVEL,
                diagnostics);
    }

    AudioProgram drain() {
        AudioProgram result = finish();
        resourceEvents.clear();
        actions.clear();
        executionActions.clear();
        diagnostics.clear();
        return result;
    }

    String runtimeFingerprint(int rawOrigin) {
        StringBuilder out = new StringBuilder();
        out.append(masterVolume).append(',')
                .append(resourceLevel).append(',')
                .append(resourcePan).append(',')
                .append(loadedCodec).append('|');
        if (legacyNec != null) legacyNec.appendFingerprint(out, rawOrigin);
        for (Map.Entry<Integer, MutableChannelState> entry : channels.entrySet()) {
            MutableChannelState state = entry.getValue();
            out.append(entry.getKey()).append(':')
                    .append(state.levelKnown ? 1 : 0).append(',')
                    .append(state.level).append(',')
                    .append(state.levelPhaseGated ? 1 : 0).append(',')
                    .append(state.panKnown ? 1 : 0).append(',')
                    .append(state.pan).append(',')
                    .append(state.panPhaseGated ? 1 : 0).append(',')
                    .append(state.routeKnown ? 1 : 0).append(',')
                    .append(state.route).append(';');
        }
        out.append('|');
        for (Map.Entry<Integer, MutableSlotState> entry : slots.entrySet()) {
            MutableSlotState state = entry.getValue();
            AudioProgram.AudioAction action = state.action;
            out.append(entry.getKey()).append(':')
                    .append(action.kind).append(',')
                    .append(action.cacheAware ? 1 : 0).append(',')
                    .append(action.audioType).append(',')
                    .append(action.formatCode).append(',')
                    .append(action.sampleRate).append(',')
                    .append(action.codedBits).append(',')
                    .append(action.channelCount).append(',')
                    .append(action.controlFlag).append(',')
                    .append(action.durationByteCount).append(',')
                    .append(action.durationMs).append(',')
                    .append(java.util.Base64.getEncoder().encodeToString(state.encodedPayload));
            out.append(',').append(state.followsChannelRoute);
            if (state.cachedSample != null) {
                out.append(',').append(state.cachedSample.sampleRate).append(',')
                        .append(state.cachedSample.codedBits).append(',')
                        .append(state.cachedSample.channelCount).append(',')
                        .append(java.util.Base64.getEncoder().encodeToString(state.cachedSample.copyEncodedPayload()));
            }
            out.append(';');
        }
        out.append('|');
        for (Map.Entry<Integer, SharedSlotCache> entry : sharedSlotCaches.entrySet()) {
            SharedSlotCache state = entry.getValue();
            out.append(entry.getKey()).append(':')
                    .append(state.pending ? 1 : 0).append(',')
                    .append(state.operation).append(',')
                    .append(state.formatCode).append(',')
                    .append(state.logicalChannel).append(',')
                    .append(state.durationMs).append(';');
        }
        out.append('|');
        for (Map.Entry<String, MutableConfigBinding> entry : configs.entrySet()) {
            MutableConfigBinding state = entry.getValue();
            out.append(entry.getKey()).append(':')
                    .append(state.selector).append(',')
                    .append(state.clearWhenOutOfRange ? 1 : 0).append(';');
        }
        out.append('|');
        for (int value : routeFlags) out.append(value).append(',');
        out.append('|');
        for (int value : routeClasses) out.append(value).append(',');
        for (boolean registered : registeredResourceSlots) out.append(registered ? '1' : '0');
        return out.toString();
    }

    private AudioProgram.AudioAction resourceAction(
            ResourceEvent event,
            AudioProgram.ResourceEventState state,
            int order) {
        AudioProgram.ActionKind kind;
        int value = -1;
        int slot = -1;
        AudioProgram.BranchEffect layeredEffect = AudioProgram.BranchEffect.BACKEND_ACTION;
        switch (state.command) {
            case 0x00:
                return resourceStart(catalogEntry(state.linkedCatalogIndex), AudioProgram.SourceKind.RESOURCE_7F,
                        order, event.trackIndex, event.eventIndex, event.rawTick,
                        state.logicalChannel, state.resourceIndex, state.extraParam2x);
            case 0x01:
                kind = AudioProgram.ActionKind.RESOURCE_STOP;
                slot = state.resourceIndex;
                break;
            case 0x80:
                kind = AudioProgram.ActionKind.CHANNEL_LEVEL;
                value = state.value2x;
                break;
            case 0x81:
                kind = AudioProgram.ActionKind.CHANNEL_PAN;
                value = state.value2x;
                break;
            case 0x90:
                if ("audio".equals(state.target)) {
                    kind = AudioProgram.ActionKind.CHANNEL_ROUTE;
                    value = state.clearWhenOutOfRange ? 0 : state.rawSubvalue + 2;
                    if (!state.channelDispatchEligible) {
                        layeredEffect = AudioProgram.BranchEffect.NO_ACTION;
                    }
                } else {
                    kind = AudioProgram.ActionKind.CONFIG_SELECT;
                    value = state.rawSubvalue;
                }
                break;
            default:
                return null;
        }
        return new AudioProgram.AudioAction(
                order,
                AudioProgram.SourceKind.RESOURCE_7F,
                kind,
                event.trackIndex,
                event.eventIndex,
                event.rawTick,
                -1,
                -1,
                state.logicalChannel,
                slot,
                state.resourceIndex,
                state.linkedCatalogIndex,
                AudioProgram.AudioType.NONE,
                -1,
                -1,
                -1,
                -1,
                -1,
                -1,
                -1,
                -1L,
                value,
                false,
                false,
                state.channelDispatchEligible
                        || (kind != AudioProgram.ActionKind.CONFIG_SELECT
                        && kind != AudioProgram.ActionKind.CHANNEL_ROUTE),
                AudioProgram.RendererSupport.CONTROL_ONLY,
                layeredEffect,
                monolithicResourceEffect(kind),
                null);
    }

    private static AudioProgram.AudioAction resourceStart(
            AudioProgram.ResourceCatalogEntry entry, AudioProgram.SourceKind source,
            int order, int track, int eventIndex, int rawTick, int channel, int resourceIndex, int level) {
        AudioProgram.SampledResource resource = entry == null ? null : entry.sampledResource;
        int rate = resource == null ? -1 : resource.sampleRate;
        int bits = resource == null ? -1 : resource.codedBits;
        int channels = resource == null ? -1 : resource.channelCount;
        int bytes = resource == null ? -1 : resource.encodedPayloadLength();
        long durationMs = rate > 0 && bits > 0 && channels > 0
                ? (bytes * 8000L) / ((long)rate * bits * channels) : -1L;
        return new AudioProgram.AudioAction(
                order, source, AudioProgram.ActionKind.RESOURCE_START,
                track, eventIndex, rawTick, -1, -1, channel, resourceIndex,
                resourceIndex, entry == null ? -1 : entry.catalogIndex,
                resource == null ? AudioProgram.AudioType.RESOURCE_ADAT : resource.audioType,
                -1, -1, rate, bits, channels, -1, bytes, durationMs, level,
                false, false, true,
                resource == null ? AudioProgram.RendererSupport.RECOGNIZED_UNSUPPORTED : resourceRendererSupport(entry),
                AudioProgram.BranchEffect.BACKEND_ACTION,
                source == AudioProgram.SourceKind.HEADER
                        ? AudioProgram.BranchEffect.UNRESOLVED : AudioProgram.BranchEffect.BACKEND_ACTION,
                null);
    }

    private static AudioProgram.RendererSupport resourceRendererSupport(
            AudioProgram.ResourceCatalogEntry entry) {
        AudioProgram.SampledResource resource = entry.sampledResource;
        AudioProgram.RendererSupport unsupported = AudioProgram.RendererSupport.RECOGNIZED_UNSUPPORTED;
        int rate = resource.sampleRate;
        int bits = resource.codedBits;
        int channels = resource.channelCount;
        int bytes = resource.encodedPayloadLength();
        if (resource.audioType == AudioProgram.AudioType.MFI_8001) {
            if ((rate == 8000 || rate == 16000 || rate == 32000)
                    && (channels == 1 || channels == 2)) {
                if (bits == 2) return AudioProgram.RendererSupport.VERIFIED_8001_2BIT;
                if (bits == 4) return AudioProgram.RendererSupport.VERIFIED_8001_4BIT;
            }
            return unsupported;
        }
        if (entry.adpmByte2Bit3 != channels - 1) return unsupported;
        switch (resource.audioType) {
            case MFI_8000:
                return SampledAudioFormat.supports8000(rate, bits, channels, bytes)
                        ? AudioProgram.RendererSupport.VERIFIED_8000_4BIT : unsupported;
            case MFI_8002:
                return SampledAudioFormat.supports8002(rate, bits, channels, bytes)
                        ? AudioProgram.RendererSupport.VERIFIED_8002_AWC2_4BIT : unsupported;
            case MFI_8003:
                return SampledAudioFormat.supports8003(rate, bits, channels, resource.copyEncodedPayload())
                        ? AudioProgram.RendererSupport.VERIFIED_8003_IMA_4BIT : unsupported;
            default:
                return unsupported;
        }
    }

    private static AudioProgram.BranchEffect monolithicResourceEffect(AudioProgram.ActionKind kind) {
        if (kind == AudioProgram.ActionKind.CONFIG_SELECT
                || kind == AudioProgram.ActionKind.CHANNEL_ROUTE) {
            return AudioProgram.BranchEffect.STATE_ONLY;
        }
        return AudioProgram.BranchEffect.NO_ACTION;
    }

    private void addResourceExecutionAction(AudioProgram.AudioAction action) {
        if (action.layeredEffect == AudioProgram.BranchEffect.NO_ACTION) return;
        if (action.kind == AudioProgram.ActionKind.RESOURCE_STOP
                || ((action.kind == AudioProgram.ActionKind.CHANNEL_LEVEL
                        || action.kind == AudioProgram.ActionKind.CHANNEL_PAN
                        || action.kind == AudioProgram.ActionKind.CHANNEL_ROUTE)
                        && action.logicalChannel >= 0)) {
            executionActions.add(action);
        }
    }

    private void applyMachineAction(AudioProgram.AudioAction action) {
        if (applySharedCachedSlotState(action)) return;
        apply(action);

        if (action.audioType == AudioProgram.AudioType.MFI_8002
                && action.kind == AudioProgram.ActionKind.SLOT_LOAD
                && action.slot >= 0 && action.slot < 64) {
            executionActions.add(slotReleaseAction(action));
            return;
        }
        if (action.audioType == AudioProgram.AudioType.NONE
                && action.kind == AudioProgram.ActionKind.SLOT_START) {
            Integer slot = Integer.valueOf(action.slot);
            SharedSlotCache cache = sharedSlotCaches.get(slot);
            startSlot(slot, action, action.logicalChannel, cache == null ? 0L : cache.durationMs);
            return;
        }
        if (action.kind == AudioProgram.ActionKind.SLOT_STOP
                || action.kind == AudioProgram.ActionKind.CHANNEL_LEVEL
                || action.kind == AudioProgram.ActionKind.CHANNEL_PAN) {
            executionActions.add(action);
        }
    }

    private static AudioProgram.AudioAction slotReleaseAction(AudioProgram.AudioAction source) {
        return new AudioProgram.AudioAction(
                source.order,
                source.sourceKind,
                AudioProgram.ActionKind.SLOT_RELEASE,
                source.sourceTrack,
                source.eventIndex,
                source.rawTick,
                source.descriptorIndex,
                source.handlerId,
                -1,
                source.slot,
                -1,
                -1,
                source.audioType,
                source.operation,
                source.formatCode,
                source.sampleRate,
                source.codedBits,
                source.channelCount,
                source.controlFlag,
                source.durationByteCount,
                source.durationMs,
                -1,
                source.cacheAware,
                source.phaseGated,
                true,
                source.rendererSupport,
                source.layeredEffect,
                source.monolithicEffect,
                null);
    }

    private void startSlot(
            Integer key, AudioProgram.AudioAction trigger, int channel, long durationMs) {
        MutableSlotState slot = slots.get(key);
        if (slot == null || !slot.canStart()) return;
        // The player selects one decoder when a load succeeds. A decoded slot bypasses
        // the codec-type check, while a failed first start leaves it undecoded.
        if (slot.cachedSample == null && slot.action.audioType != loadedCodec) return;
        executionActions.add(resolvedSlotStart(trigger, slot, channel, durationMs));
    }

    private static AudioProgram.AudioAction resolvedSlotStart(
            AudioProgram.AudioAction trigger,
            MutableSlotState slot,
            int logicalChannel,
            long durationMs) {
        if (slot.cachedSample == null) {
            // Later appends change the coded buffer while this decode snapshot survives.
            slot.decodedAction = slot.action;
            slot.cachedSample = new AudioProgram.SampledResource(
                    slot.action.audioType, -1, 0, slot.action.sampleRate, slot.action.codedBits,
                    slot.action.channelCount, slot.encodedPayload);
        }
        AudioProgram.AudioAction loaded = slot.decodedAction;
        boolean resourceStart = trigger.kind == AudioProgram.ActionKind.RESOURCE_START;
        return new AudioProgram.AudioAction(
                trigger.order,
                trigger.sourceKind,
                resourceStart ? AudioProgram.ActionKind.RESOURCE_START : AudioProgram.ActionKind.SLOT_START,
                trigger.sourceTrack,
                trigger.eventIndex,
                trigger.rawTick,
                trigger.descriptorIndex,
                trigger.handlerId,
                logicalChannel,
                trigger.slot,
                trigger.resourceIndex,
                trigger.linkedCatalogIndex,
                loaded.audioType,
                trigger.operation,
                loaded.formatCode,
                loaded.sampleRate,
                loaded.codedBits,
                loaded.channelCount,
                trigger.controlFlag,
                loaded.durationByteCount,
                durationMs,
                trigger.value,
                loaded.cacheAware,
                trigger.phaseGated,
                true,
                loaded.rendererSupport,
                trigger.layeredEffect,
                trigger.monolithicEffect,
                null, slot.cachedSample, slot.followsChannelRoute);
    }

    private void apply(AudioProgram.AudioAction action) {
        if (applySharedCachedSlotState(action)) return;
        if (action.kind == AudioProgram.ActionKind.CHANNEL_LEVEL && action.logicalChannel >= 0) {
            MutableChannelState state = channel(action.logicalChannel);
            state.levelKnown = true;
            state.level = action.value;
            state.levelPhaseGated = action.phaseGated;
            return;
        }
        if (action.kind == AudioProgram.ActionKind.CHANNEL_PAN && action.logicalChannel >= 0) {
            MutableChannelState state = channel(action.logicalChannel);
            state.panKnown = true;
            state.pan = action.value;
            state.panPhaseGated = action.phaseGated;
            return;
        }
        if (action.kind == AudioProgram.ActionKind.CHANNEL_ROUTE && action.logicalChannel >= 0) {
            if (action.layeredEffect == AudioProgram.BranchEffect.BACKEND_ACTION) {
                MutableChannelState state = channel(action.logicalChannel);
                state.routeKnown = true;
                state.route = action.value;
            }
            return;
        }
        if (action.kind == AudioProgram.ActionKind.CONFIG_SELECT && action.logicalChannel >= 0) {
            applyConfig(action);
            return;
        }
        if (action.kind == AudioProgram.ActionKind.SLOT_LOAD
                || action.kind == AudioProgram.ActionKind.SLOT_LOAD_AND_START) {
            applySlotLoad(action);
            return;
        }
        if (action.kind == AudioProgram.ActionKind.ROUTE_UPDATE) {
            applyRoute(action.copyEncodedPayload());
        }
    }

    private void applyConfig(AudioProgram.AudioAction action) {
        String target = "audio";
        AudioProgram.ResourceEventState resource = findResourceEvent(action.sourceTrack, action.rawTick, action.order);
        if (resource != null && resource.target != null) {
            target = resource.target;
        }
        boolean conditionalClear = resource != null && resource.clearWhenOutOfRange;
        configs.put(
                configKey(target, action.logicalChannel),
                new MutableConfigBinding(
                        target,
                        action.logicalChannel,
                        action.value,
                        conditionalClear,
                        action.sourceTrack,
                        action.rawTick));
    }

    private AudioProgram.ResourceEventState findResourceEvent(int sourceTrack, int rawTick, int order) {
        // Resource events preserve stream order, and one state record is emitted per resource action.
        for (int i = resourceEvents.size() - 1; i >= 0; i--) {
            AudioProgram.ResourceEventState state = resourceEvents.get(i);
            if (state.sourceTrack == sourceTrack && state.rawTick == rawTick) {
                return state;
            }
        }
        return null;
    }

    private AudioProgram.ResourceCatalogEntry catalogEntry(int catalogIndex) {
        if (catalogIndex < 0) return null;
        for (AudioProgram.ResourceCatalogEntry entry : catalog) {
            if (entry.catalogIndex == catalogIndex) return entry;
        }
        return null;
    }

    private void applySlotLoad(AudioProgram.AudioAction action) {
        if (action.slot < 0 || action.kind == AudioProgram.ActionKind.NO_ACTION) {
            return;
        }
        Integer slot = Integer.valueOf(action.slot);
        if (isCompact8002Load(action)) {
            SharedSlotCache cache = sharedSlotCache(slot);
            cache.pending = true;
            cache.formatCode = action.formatCode;
            cache.logicalChannel = 0;
            cache.durationMs = action.durationMs;
            // Handler 0x400 keeps the raw byte as its plugin-cache index, but both
            // MFiAudio release/load entry points reject backend slots outside 0..63.
            if (action.slot < 64) {
                putLoadedSlot(slot, new MutableSlotState(action));
            }
            return;
        }
        putLoadedSlot(slot, new MutableSlotState(action));
    }

    private static boolean isCompact8002Load(AudioProgram.AudioAction action) {
        return action.kind == AudioProgram.ActionKind.SLOT_LOAD
                && action.audioType == AudioProgram.AudioType.MFI_8002;
    }

    private boolean applySharedCachedSlotState(AudioProgram.AudioAction action) {
        if (action.audioType == AudioProgram.AudioType.MFI_8000 && action.slot >= 0) {
            if (action.handlerId == 0x003) {
                applyCached8000State(action);
            } else {
                applyDirect8000State(action);
            }
            return true;
        }
        return applyCached8001State(action);
    }

    private void applyDirect8000State(AudioProgram.AudioAction action) {
        Integer slot = Integer.valueOf(action.slot);
        if (action.operation == 3) return;
        if (action.operation < 2) {
            if (action.sampleRate <= 0) return;
            if (registeredResourceSlots[action.slot]) {
                release8000Slot(slot, action);
            }
            registeredResourceSlots[action.slot] = true;
            if (!loadWithoutRelease(slot, action)) return;
        }
        start8000Slot(slot, action, action.logicalChannel);
    }

    private void applyCached8000State(AudioProgram.AudioAction action) {
        Integer slot = Integer.valueOf(action.slot);
        SharedSlotCache cache = sharedSlotCache(slot);
        if (cache.pending) {
            int effectiveOperation = action.controlFlag == 0 ? cache.operation : 0;
            if (action.controlFlag == 0) cache.pending = false;
            int effectiveSampleRate = MachineSlotInterpreter.format8000Rate(cache.formatCode, true);
            if (effectiveOperation == 0 || effectiveOperation == 1) {
                if (effectiveSampleRate <= 0 || !loadWithoutRelease(slot,
                        resolved8000Load(
                                action,
                                effectiveOperation,
                                cache.formatCode,
                                effectiveSampleRate,
                                cache.logicalChannel))) return;
            }
            if (effectiveOperation == 1 || effectiveOperation == 2) {
                start8000Slot(slot, action, cache.logicalChannel);
            }
            return;
        }

        if (action.controlFlag == 1 && action.operation != 2) {
            cache.operation = action.operation;
            cache.formatCode = action.formatCode;
            cache.logicalChannel = action.logicalChannel;
            cache.pending = true;
            // Cached 0x003 releases before format dispatch, then forces operation 0.
            release8000Slot(slot, action);
            if (action.sampleRate > 0) {
                putLoadedSlot(slot, new MutableSlotState(
                        resolved8000Load(
                                action,
                                0,
                                action.formatCode,
                                action.sampleRate,
                                action.logicalChannel)));
            }
            return;
        }

        if (action.operation == 0 || action.operation == 1) {
            // The native wrapper releases before validating the cached 0x8000 format.
            release8000Slot(slot, action);
            if (action.sampleRate <= 0) return;
            putLoadedSlot(slot, new MutableSlotState(action));
        }
        if (action.operation == 1 || action.operation == 2) {
            start8000Slot(slot, action, action.logicalChannel);
        }
    }

    private void release8000Slot(Integer slot, AudioProgram.AudioAction trigger) {
        slots.remove(slot);
        executionActions.add(slotReleaseAction(trigger));
    }

    private void start8000Slot(Integer slot, AudioProgram.AudioAction trigger, int channel) {
        if (channel <= 1) {
            startSlot(slot, trigger, channel, -1L);
        }
    }

    private boolean applyCached8001State(AudioProgram.AudioAction action) {
        if (!isCached8001Handler(action)) return false;
        if (action.sampleRate <= 0 || action.codedBits <= 0 || action.channelCount != 1) {
            // Both native handlers return during format dispatch without touching cache state.
            return true;
        }
        Integer slotKey = Integer.valueOf(action.slot);
        SharedSlotCache cache = sharedSlotCache(slotKey);
        if (cache.pending) {
            int effectiveOperation = action.controlFlag == 0 ? cache.operation : 0;
            int startChannel = cache.logicalChannel;
            long startDurationMs = cache.durationMs;
            if (action.controlFlag == 0) cache.pending = false;
            if (effectiveOperation == 0 || effectiveOperation == 1) {
                boolean loaded = loadWithoutRelease(slotKey, action);
                if (effectiveOperation == 1 && loaded) {
                    startSlot(slotKey, action, startChannel, startDurationMs);
                }
            }
            return true;
        }

        if (action.controlFlag == 1 && action.operation != 2) {
            cache.operation = action.operation;
            cache.formatCode = action.formatCode;
            cache.logicalChannel = action.logicalChannel;
            cache.durationMs = action.durationMs;
            cache.pending = true;
            // Native cached load forces operation 0 and releases the previous slot.
            executionActions.add(slotReleaseAction(action));
            putLoadedSlot(slotKey, new MutableSlotState(action));
            return true;
        }

        if (action.operation == 0 || action.operation == 1) {
            executionActions.add(slotReleaseAction(action));
            putLoadedSlot(slotKey, new MutableSlotState(action));
            if (action.operation == 1) {
                startSlot(slotKey, action, action.logicalChannel, action.durationMs);
            }
            return true;
        }

        if (action.operation == 2) {
            startSlot(slotKey, action, action.logicalChannel, action.durationMs);
        }
        return true;
    }

    private static boolean isCached8001Handler(AudioProgram.AudioAction action) {
        return action.sourceKind == AudioProgram.SourceKind.MACHINE_DEPENDENT
                && (action.handlerId == 0x109 || action.handlerId == 0x106)
                && action.audioType == AudioProgram.AudioType.MFI_8001
                && action.slot >= 0 && action.slot < 64;
    }

    private SharedSlotCache sharedSlotCache(Integer slot) {
        SharedSlotCache cache = sharedSlotCaches.get(slot);
        if (cache == null) {
            cache = new SharedSlotCache();
            sharedSlotCaches.put(slot, cache);
        }
        return cache;
    }

    private static AudioProgram.AudioAction resolved8000Load(
            AudioProgram.AudioAction action,
            int operation,
            int formatCode,
            int sampleRate,
            int logicalChannel) {
        return new AudioProgram.AudioAction(
                action.order,
                action.sourceKind,
                operation == 1
                        ? AudioProgram.ActionKind.SLOT_LOAD_AND_START
                        : AudioProgram.ActionKind.SLOT_LOAD,
                action.sourceTrack,
                action.eventIndex,
                action.rawTick,
                action.descriptorIndex,
                action.handlerId,
                logicalChannel,
                action.slot,
                action.resourceIndex,
                action.linkedCatalogIndex,
                action.audioType,
                operation,
                formatCode,
                sampleRate,
                action.codedBits,
                action.channelCount,
                action.controlFlag,
                action.durationByteCount,
                action.durationMs,
                action.value,
                action.cacheAware,
                action.phaseGated,
                logicalChannel <= 1,
                action.rendererSupport,
                action.layeredEffect,
                action.monolithicEffect,
                action.copyEncodedPayload());
    }

    private boolean loadWithoutRelease(Integer slot, AudioProgram.AudioAction action) {
        return loadWithoutRelease(slot, action, action.copyEncodedPayload(), true);
    }

    private boolean loadWithoutRelease(
            Integer slot, AudioProgram.AudioAction action, byte[] payload, boolean followsChannelRoute) {
        MutableSlotState current = slots.get(slot);
        if (current == null) {
            putLoadedSlot(slot, new MutableSlotState(action, payload, followsChannelRoute));
            return true;
        }
        if (current.action.audioType != action.audioType) return false;
        if (current.followsChannelRoute != followsChannelRoute) {
            executionActions.add(new AudioProgram.AudioAction(
                    action.order, action.sourceKind, AudioProgram.ActionKind.SLOT_ROUTE, action.sourceTrack,
                    action.eventIndex, action.rawTick, action.descriptorIndex, action.handlerId, -1,
                    action.slot, action.resourceIndex, action.linkedCatalogIndex, action.audioType,
                    action.operation, action.formatCode, action.sampleRate, action.codedBits, action.channelCount,
                    action.controlFlag, action.durationByteCount, action.durationMs, -1, action.cacheAware,
                    action.phaseGated, true, action.rendererSupport, action.layeredEffect, action.monolithicEffect,
                    null, null, followsChannelRoute));
        }
        current.append(action, payload, followsChannelRoute);
        loadedCodec = action.audioType;
        return true;
    }

    private void putLoadedSlot(Integer key, MutableSlotState slot) {
        slots.put(key, slot);
        loadedCodec = slot.action.audioType;
    }

    private void applyRoute(byte[] payload) {
        if (payload.length < 16) {
            return;
        }
        for (int lane = 0; lane < 16; lane++) {
            int value = payload[lane] & 0xFF;
            int classA = (value >> 4) & 0x03;
            int classB = (value >> 2) & 0x03;
            if (classA == 1) {
                routeFlags[lane] = 0;
            } else if (classA == 3) {
                routeFlags[lane] = 1;
            }
            routeClasses[lane] = classB;
        }
    }

    private MutableChannelState channel(int logicalChannel) {
        Integer key = Integer.valueOf(logicalChannel);
        MutableChannelState state = channels.get(key);
        if (state == null) {
            state = new MutableChannelState(logicalChannel);
            channels.put(key, state);
        }
        return state;
    }

    private static String configKey(String target, int logicalChannel) {
        return target + ':' + logicalChannel;
    }

    private static int[] filled(int count, int value) {
        int[] result = new int[count];
        for (int i = 0; i < result.length; i++) {
            result[i] = value;
        }
        return result;
    }

    private static int clamp(int min, int max, int value) {
        return Math.max(min, Math.min(max, value));
    }

    private static final class MutableChannelState {
        final int logicalChannel;
        boolean levelKnown;
        int level;
        boolean levelPhaseGated;
        boolean panKnown;
        int pan;
        boolean panPhaseGated;
        boolean routeKnown;
        int route;

        MutableChannelState(int logicalChannel) {
            this.logicalChannel = logicalChannel;
        }
    }

    private static final class MutableSlotState {
        AudioProgram.AudioAction action;
        byte[] encodedPayload;
        AudioProgram.AudioAction decodedAction;
        AudioProgram.SampledResource cachedSample;
        boolean followsChannelRoute;

        MutableSlotState(AudioProgram.AudioAction action) {
            this(action, action.copyEncodedPayload(), true);
        }

        MutableSlotState(AudioProgram.AudioAction action, byte[] payload, boolean followsChannelRoute) {
            this.action = action;
            this.encodedPayload = payload;
            this.followsChannelRoute = followsChannelRoute;
        }

        boolean canStart() {
            return cachedSample != null || (action.rendererSupport.isVerifiedCodec() && encodedPayload.length != 0);
        }

        void append(AudioProgram.AudioAction appended, byte[] suffix, boolean followsChannelRoute) {
            byte[] combined = new byte[encodedPayload.length + suffix.length];
            System.arraycopy(encodedPayload, 0, combined, 0, encodedPayload.length);
            System.arraycopy(suffix, 0, combined, encodedPayload.length, suffix.length);
            action = appended;
            encodedPayload = combined;
            this.followsChannelRoute = followsChannelRoute;
        }

        AudioProgram.SlotState snapshot() {
            return new AudioProgram.SlotState(
                    action.slot,
                    true,
                    action.cacheAware,
                    action.audioType,
                    action.formatCode,
                    action.sampleRate,
                    action.codedBits,
                    action.channelCount,
                    action.controlFlag,
                    action.durationByteCount,
                    action.durationMs,
                    action.sourceTrack,
                    action.rawTick,
                    encodedPayload);
        }
    }

    private static final class SharedSlotCache {
        boolean pending;
        int operation;
        int formatCode;
        int logicalChannel;
        long durationMs;
    }

    private static final class MutableConfigBinding {
        final String target;
        final int logicalChannel;
        final int selector;
        final boolean clearWhenOutOfRange;
        final int sourceTrack;
        final int rawTick;

        MutableConfigBinding(
                String target,
                int logicalChannel,
                int selector,
                boolean clearWhenOutOfRange,
                int sourceTrack,
                int rawTick) {
            this.target = target;
            this.logicalChannel = logicalChannel;
            this.selector = selector;
            this.clearWhenOutOfRange = clearWhenOutOfRange;
            this.sourceTrack = sourceTrack;
            this.rawTick = rawTick;
        }
    }
}
