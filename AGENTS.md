# AGENTS.md

## 目的

本文件定義模組責任與修改邊界。修改格式、事件與播放行為時，對照現有實作、`src_test/` 與相關規格。

- `docs/mld_canonical_spec.md`
- `docs/mld_mapping_spec.md`
- `docs/mld_audio_effects_spec.md`

## 固定資料流

```text
讀取 MLD → MldReader → TrackDecoder → NativeCompiler → NativeProgram
   ├─ MidiProjector → MidiPlan → 即時播放或 MidiSequenceEncoder
   └─ AudioRenderer → 即時播放或離線 PCM

MIDI → MidiMelodyEncoder → MldWriter → MLD bytes
MIDI → StandardMidiFile → 即時播放
WAV／MLD 的取樣 → PCM → SampledMldEncoder → MldWriter → MLD bytes
```

MLD 讀取流程由 `MldCompiler` 編排，依播放模式決定是否解碼音軌。播放與轉換共用這套流程。匯出編碼器產生目標版本的事件，來源 MLD 的解讀由讀取流程負責。

## Package 邊界

- `mld.format`：讀寫 MLD 容器與區塊結構。寫入時接收已編碼的音軌資料，讀取時提供音軌資料給解碼器。
- `mld.decode`：只負責事件 framing、解碼與 descriptor matching。
- `mld.semantic`：只表達 MLD 原生語意；不得依賴 MIDI、Java Sound、Swing、播放設備或檔案匯出。
- `mld.compile`：唯一的 application-neutral `read → decode → native compile → MIDI projection` 編排；不得加入 UI、設備、檔案輸出或播放政策。
- `mld.api`：`mld-player.jar` 對外的穩定 conversion facade；不得在 public signature 暴露 `mld.compile`、`mld.format`、`mld.decode`、`mld.semantic`、`midi` 或 `audio` 內部型別。
- `midi`：投影 MLD 語意，負責標準 MIDI 讀取、時間換算、區段擷取與 `Sequence` 序列化。設備和檔案操作由呼叫方負責。
- `audio`：負責取樣編解碼、原生音色合成、混音、重取樣與 PCM 播放來源，不直接操作音訊設備。
- `normalize`：保留 machine-dependent forensic normalization，CLI 仍有 production 用途。
- `playback`：負責 MIDI／PCM transport、設備與程序生命週期。
- `export`：編排使用者轉換與輸出，處理 WAV 讀寫和目標 MFi 的事件編碼。編碼器產生位元組或寫入呼叫方提供的串流。
- `main`：負責 CLI、Swing 與應用編排。輸入探索可解開外層封裝，MLD 邊界由 `MldReader` 判定。
- `src_test`：只放測試、fixture 與 test support。

## 責任歸屬

- `NativeCompiler`：原生事件排序與語意編譯入口。
- `MldReader`／`MldWriter`：MLD 容器讀取與序列化。
- `MidiSequenceEncoder`：`MidiPlan → Sequence` 序列化。
- `MidiPlanSegmenter`：API 與匯出共用的 MIDI 區段擷取及起始狀態補齊。
- `ExportService`：使用者輸出檔案的命名、建立、寫入與失敗清理，包括完整／intro／loop MIDI 編排。失敗時只清理由該次操作建立的輸出。
- `MldCompiler`：唯一的 application-neutral load/read → decode → native compile → MIDI projection 流程。
- `TrackWorkflow`：CLI／Swing 共用的曲目載入和播放準備，使用 `MldCompiler` 或 `StandardMidiFile` 的結果。
- `EmbeddedTrackScanner`：探索並暫存外層封裝中的 MLD 和 MIDI，供播放流程以共用入口載入。
- `MidiOutputCatalog`：MIDI 設備列舉。
- `FluidSynthBackend`：FluidSynth 程序與協定。
- `PcmOutputConnection`：Java Sound output line。

共用規則集中在負責該行為的模組。獨立的播放、匯出與顯示策略各自使用共用結果。

## 語意修改規則

- 新增或改變 MFi 語意必須有程式碼證據、逆向證據或可復現樣本，並加入 deterministic regression。
- 未驗證的 sampled-audio／machine-dependent 路徑必須保留為 typed evidence 或 structured diagnostic；不得猜測渲染。
- 部分可辨識但無法可靠執行的音訊路徑維持 fail-closed。
- 修正既有行為時直接修正 authoritative path，刪除被取代的舊路徑。
- 新 abstraction 必須有當前 production caller；不要為未出現的需求預建框架。
- 保持 immutable model 邊界，不得重新暴露可變 byte array 或集合。

## 修改與驗證

- 使用 Java 8；不得引入較新語法或 API。
- 優先使用現有相依套件，不要重複實作已有能力。
- 修改範圍保持最小，避免順手重構無關程式。
- 缺陷修復必須加入能重現缺陷的測試。純重構沿用既有行為驗證，架構檢查以依賴方向與責任歸屬為準。
- 若本次只修改說明文件（含 `AGENTS.md`），檢查文件差異即可，不執行 `ant clean jar`。
- 其他修改完成後執行 `ant clean jar`，不得略過 architecture audit 或失敗測試。
