package audio;

/** Factory FT waveforms and tone parameters. */
final class FtPresetData {
    private FtPresetData() {}

    static FtPresetBank.Preset[][] load() {
        byte[][] waves = waveforms();
        FtPresetBank.Preset[][] banks = new FtPresetBank.Preset[128][];
        banks[121] = bank121(waves);
        banks[120] = bank120(waves);
        banks[125] = bank125(waves);
        banks[20] = bank20(waves);
        return banks;
    }

    private static FtPresetBank.Preset[] bank121(byte[][] waves) {
        FtPresetBank.Preset[] bank = new FtPresetBank.Preset[128];
        bank[0] = bank121Program0(waves);
        bank[1] = bank121Program1(waves);
        bank[2] = bank121Program2(waves);
        bank[3] = bank121Program3(waves);
        bank[4] = bank121Program4(waves);
        bank[5] = bank121Program5(waves);
        bank[6] = bank121Program6(waves);
        bank[7] = bank121Program7(waves);
        bank[8] = bank121Program8(waves);
        bank[9] = bank121Program9(waves);
        bank[10] = bank121Program10(waves);
        bank[11] = bank121Program11(waves);
        bank[12] = bank121Program12(waves);
        bank[13] = bank121Program13(waves);
        bank[14] = bank121Program14(waves);
        bank[15] = bank121Program15(waves);
        bank[16] = bank121Program16(waves);
        bank[17] = bank121Program17(waves);
        bank[18] = bank121Program18(waves);
        bank[19] = bank121Program19(waves);
        bank[20] = bank121Program20(waves);
        bank[21] = bank121Program21(waves);
        bank[22] = bank121Program22(waves);
        bank[23] = bank121Program23(waves);
        bank[24] = bank121Program24(waves);
        bank[25] = bank121Program25(waves);
        bank[26] = bank121Program26(waves);
        bank[27] = bank121Program27(waves);
        bank[28] = bank121Program28(waves);
        bank[29] = bank121Program29(waves);
        bank[30] = bank121Program30(waves);
        bank[31] = bank121Program31(waves);
        bank[32] = bank121Program32(waves);
        bank[33] = bank121Program33(waves);
        bank[34] = bank121Program34(waves);
        bank[35] = bank121Program35(waves);
        bank[36] = bank121Program36(waves);
        bank[37] = bank121Program37(waves);
        bank[38] = bank121Program38(waves);
        bank[39] = bank121Program39(waves);
        bank[40] = bank121Program40(waves);
        bank[41] = bank121Program41(waves);
        bank[42] = bank121Program42(waves);
        bank[43] = bank121Program43(waves);
        bank[44] = bank121Program44(waves);
        bank[45] = bank121Program45(waves);
        bank[46] = bank121Program46(waves);
        bank[47] = bank121Program47(waves);
        bank[48] = bank121Program48(waves);
        bank[49] = bank121Program49(waves);
        bank[50] = bank121Program50(waves);
        bank[51] = bank121Program51(waves);
        bank[52] = bank121Program52(waves);
        bank[53] = bank121Program53(waves);
        bank[54] = bank121Program54(waves);
        bank[55] = bank121Program55(waves);
        bank[56] = bank121Program56(waves);
        bank[57] = bank121Program57(waves);
        bank[58] = bank121Program58(waves);
        bank[59] = bank121Program59(waves);
        bank[60] = bank121Program60(waves);
        bank[61] = bank121Program61(waves);
        bank[62] = bank121Program62(waves);
        bank[63] = bank121Program63(waves);
        bank[64] = bank121Program64(waves);
        bank[65] = bank121Program65(waves);
        bank[66] = bank121Program66(waves);
        bank[67] = bank121Program67(waves);
        bank[68] = bank121Program68(waves);
        bank[69] = bank121Program69(waves);
        bank[70] = bank121Program70(waves);
        bank[71] = bank121Program71(waves);
        bank[72] = bank121Program72(waves);
        bank[73] = bank121Program73(waves);
        bank[74] = bank121Program74(waves);
        bank[75] = bank121Program75(waves);
        bank[76] = bank121Program76(waves);
        bank[77] = bank121Program77(waves);
        bank[78] = bank121Program78(waves);
        bank[79] = bank121Program79(waves);
        bank[80] = bank121Program80(waves);
        bank[81] = bank121Program81(waves);
        bank[82] = bank121Program82(waves);
        bank[83] = bank121Program83(waves);
        bank[84] = bank121Program84(waves);
        bank[85] = bank121Program85(waves);
        bank[86] = bank121Program86(waves);
        bank[87] = bank121Program87(waves);
        bank[88] = bank121Program88(waves);
        bank[89] = bank121Program89(waves);
        bank[90] = bank121Program90(waves);
        bank[91] = bank121Program91(waves);
        bank[92] = bank121Program92(waves);
        bank[93] = bank121Program93(waves);
        bank[94] = bank121Program94(waves);
        bank[95] = bank121Program95(waves);
        bank[96] = bank121Program96(waves);
        bank[97] = bank121Program97(waves);
        bank[98] = bank121Program98(waves);
        bank[99] = bank121Program99(waves);
        bank[100] = bank121Program100(waves);
        bank[101] = bank121Program101(waves);
        bank[102] = bank121Program102(waves);
        bank[103] = bank121Program103(waves);
        bank[104] = bank121Program104(waves);
        bank[105] = bank121Program105(waves);
        bank[106] = bank121Program106(waves);
        bank[107] = bank121Program107(waves);
        bank[108] = bank121Program108(waves);
        bank[109] = bank121Program109(waves);
        bank[110] = bank121Program110(waves);
        bank[111] = bank121Program111(waves);
        bank[112] = bank121Program112(waves);
        bank[113] = bank121Program113(waves);
        bank[114] = bank121Program114(waves);
        bank[115] = bank121Program115(waves);
        bank[116] = bank121Program116(waves);
        bank[117] = bank121Program117(waves);
        bank[118] = bank121Program118(waves);
        bank[119] = bank121Program119(waves);
        bank[120] = bank121Program120(waves);
        bank[121] = bank121Program121(waves);
        bank[122] = bank121Program122(waves);
        bank[123] = bank121Program123(waves);
        bank[124] = bank121Program124(waves);
        bank[125] = bank121Program125(waves);
        bank[126] = bank121Program126(waves);
        bank[127] = bank121Program127(waves);
        return bank;
    }

    private static FtPresetBank.Preset[] bank120(byte[][] waves) {
        FtPresetBank.Preset[] bank = new FtPresetBank.Preset[128];
        bank[35] = bank120Program35(waves);
        bank[36] = bank120Program36(waves);
        bank[37] = bank120Program37(waves);
        bank[38] = bank120Program38(waves);
        bank[39] = bank120Program39(waves);
        bank[40] = bank120Program40(waves);
        bank[41] = bank120Program41(waves);
        bank[42] = bank120Program42(waves);
        bank[43] = bank120Program43(waves);
        bank[44] = bank120Program44(waves);
        bank[45] = bank120Program45(waves);
        bank[46] = bank120Program46(waves);
        bank[47] = bank120Program47(waves);
        bank[48] = bank120Program48(waves);
        bank[49] = bank120Program49(waves);
        bank[50] = bank120Program50(waves);
        bank[51] = bank120Program51(waves);
        bank[52] = bank120Program52(waves);
        bank[53] = bank120Program53(waves);
        bank[54] = bank120Program54(waves);
        bank[55] = bank120Program55(waves);
        bank[56] = bank120Program56(waves);
        bank[57] = bank120Program57(waves);
        bank[58] = bank120Program58(waves);
        bank[59] = bank120Program59(waves);
        bank[60] = bank120Program60(waves);
        bank[61] = bank120Program61(waves);
        bank[62] = bank120Program62(waves);
        bank[63] = bank120Program63(waves);
        bank[64] = bank120Program64(waves);
        bank[65] = bank120Program65(waves);
        bank[66] = bank120Program66(waves);
        bank[67] = bank120Program67(waves);
        bank[68] = bank120Program68(waves);
        bank[69] = bank120Program69(waves);
        bank[70] = bank120Program70(waves);
        bank[71] = bank120Program71(waves);
        bank[72] = bank120Program72(waves);
        bank[73] = bank120Program73(waves);
        bank[74] = bank120Program74(waves);
        bank[75] = bank120Program75(waves);
        bank[76] = bank120Program76(waves);
        bank[77] = bank120Program77(waves);
        bank[78] = bank120Program78(waves);
        bank[79] = bank120Program79(waves);
        bank[80] = bank120Program80(waves);
        bank[81] = bank120Program81(waves);
        return bank;
    }

    private static FtPresetBank.Preset[] bank125(byte[][] waves) {
        FtPresetBank.Preset[] bank = new FtPresetBank.Preset[128];
        bank[0] = bank125Program0(waves);
        bank[1] = bank125Program1(waves);
        bank[2] = bank125Program2(waves);
        bank[3] = bank125Program3(waves);
        bank[4] = bank125Program4(waves);
        bank[5] = bank125Program5(waves);
        return bank;
    }

    private static FtPresetBank.Preset[] bank20(byte[][] waves) {
        FtPresetBank.Preset[] bank = new FtPresetBank.Preset[128];
        bank[35] = bank20Program35(waves);
        bank[36] = bank20Program36(waves);
        bank[37] = bank20Program37(waves);
        bank[38] = bank20Program38(waves);
        bank[39] = bank20Program39(waves);
        bank[40] = bank20Program40(waves);
        bank[41] = bank20Program41(waves);
        bank[42] = bank20Program42(waves);
        bank[43] = bank20Program43(waves);
        bank[44] = bank20Program44(waves);
        bank[45] = bank20Program45(waves);
        bank[46] = bank20Program46(waves);
        bank[47] = bank20Program47(waves);
        bank[48] = bank20Program48(waves);
        bank[49] = bank20Program49(waves);
        bank[50] = bank20Program50(waves);
        bank[51] = bank20Program51(waves);
        bank[52] = bank20Program52(waves);
        bank[53] = bank20Program53(waves);
        bank[54] = bank20Program54(waves);
        bank[55] = bank20Program55(waves);
        bank[56] = bank20Program56(waves);
        bank[57] = bank20Program57(waves);
        bank[58] = bank20Program58(waves);
        bank[59] = bank20Program59(waves);
        bank[60] = bank20Program60(waves);
        bank[61] = bank20Program61(waves);
        bank[62] = bank20Program62(waves);
        bank[63] = bank20Program63(waves);
        bank[64] = bank20Program64(waves);
        bank[65] = bank20Program65(waves);
        bank[66] = bank20Program66(waves);
        return bank;
    }

    private static FtPresetBank.Preset bank121Program0(byte[][] waves) {
        return new FtPresetBank.Preset(21, new int[] {44, 56, 68, 76, 92, 108}, new FtSynthPatch[] {
            patch(
                    new FtSynthPatch.Wave(waves[0], 19316736, 20697088, 42, 999, 0),
                    new FtSynthPatch.Wave(waves[1], 21360640, 24125440, 54, 1001, 0),
                    511, 160, 25, -1,
                    32752, 2040, 1972, 0,
                    32752, 1940, 1940, 1024,
                    0, 4080, -1448, 80, 24, 64,
                    0, 46, 0, 0, 0),
            patch(
                    new FtSynthPatch.Wave(waves[1], 21360640, 24125440, 54, 1001, 0),
                    new FtSynthPatch.Wave(waves[2], 11661312, 22384640, 66, 1002, 0),
                    511, 160, 25, -1,
                    32752, 2040, 1966, 0,
                    32752, 1970, 1970, 4096,
                    0, 3680, -1448, 360, 45, 192,
                    0, 46, 0, 0, 0),
            patch(
                    new FtSynthPatch.Wave(waves[2], 11661312, 22384640, 66, 1002, 0),
                    new FtSynthPatch.Wave(waves[3], 6021120, 6193152, 78, 998, 0),
                    511, 20, 24, -1,
                    32752, 2040, 1958, 0,
                    32752, 1990, 1990, 4096,
                    0, 4160, -1448, 400, 57, 224,
                    0, 46, 0, 0, 0),
            patch(
                    new FtSynthPatch.Wave(waves[3], 6021120, 6193152, 78, 998, 0),
                    new FtSynthPatch.Wave(waves[4], 10342400, 10842112, 84, 1024, 0),
                    511, 28, 17, -1,
                    32752, 2040, 1956, 0,
                    32752, 1980, 1980, 4096,
                    0, 4432, -1448, 560, 69, 224,
                    0, 46, 0, 0, 0),
            patch(
                    new FtSynthPatch.Wave(waves[4], 10342400, 10842112, 84, 1024, 0),
                    new FtSynthPatch.Wave(waves[3], 6021120, 6193152, 78, 998, 0),
                    344, 511, 17, -1,
                    32752, 2040, 1950, 0,
                    32752, 1990, 1990, 4096,
                    0, 3200, -1448, 400, 77, 48,
                    0, 46, 0, 0, 0),
            patch(
                    new FtSynthPatch.Wave(waves[4], 10342400, 10842112, 84, 1024, 0),
                    new FtSynthPatch.Wave(waves[3], 6021120, 6193152, 78, 998, 0),
                    511, 44, 21, -1,
                    32752, 2040, 1950, 0,
                    32752, 1990, 1990, 4096,
                    0, 3680, -1448, 520, 93, 32,
                    0, 46, 0, 0, 0)
        });
    }

    private static FtPresetBank.Preset bank121Program1(byte[][] waves) {
        return new FtPresetBank.Preset(21, new int[] {44, 56, 68, 76, 92, 108}, new FtSynthPatch[] {
            patch(
                    new FtSynthPatch.Wave(waves[0], 19316736, 20697088, 42, 999, 0),
                    new FtSynthPatch.Wave(waves[1], 21360640, 24125440, 54, 1001, 0),
                    511, 160, 23, -1,
                    32752, 2040, 1972, 0,
                    32752, 1940, 1940, 1024,
                    0, 4432, -1448, 280, 24, 64,
                    0, 46, 0, 0, 0),
            patch(
                    new FtSynthPatch.Wave(waves[1], 21360640, 24125440, 54, 1001, 0),
                    new FtSynthPatch.Wave(waves[2], 11661312, 22384640, 66, 1002, 0),
                    511, 160, 25, -1,
                    32752, 2040, 1966, 0,
                    32752, 1970, 1970, 4096,
                    0, 3680, -1448, 600, 45, 192,
                    0, 46, 0, 0, 0),
            patch(
                    new FtSynthPatch.Wave(waves[2], 11661312, 22384640, 66, 1002, 0),
                    new FtSynthPatch.Wave(waves[3], 6021120, 6193152, 78, 998, 0),
                    511, 20, 24, -1,
                    32752, 2040, 1958, 0,
                    32752, 1990, 1990, 1024,
                    0, 4432, -1448, 520, 57, 384,
                    0, 46, 0, 0, 0),
            patch(
                    new FtSynthPatch.Wave(waves[3], 6021120, 6193152, 78, 998, 0),
                    new FtSynthPatch.Wave(waves[4], 10342400, 10842112, 84, 1024, 0),
                    511, 28, 17, -1,
                    32752, 2040, 1956, 0,
                    32752, 1980, 1980, 3072,
                    0, 5056, -1448, 720, 69, 224,
                    0, 46, 0, 0, 0),
            patch(
                    new FtSynthPatch.Wave(waves[4], 10342400, 10842112, 84, 1024, 0),
                    new FtSynthPatch.Wave(waves[3], 6021120, 6193152, 78, 998, 0),
                    344, 511, 17, -1,
                    32752, 2040, 1950, 0,
                    32752, 1990, 1990, 4096,
                    0, 3648, -1448, 692, 77, 80,
                    0, 46, 0, 0, 0),
            patch(
                    new FtSynthPatch.Wave(waves[4], 10342400, 10842112, 84, 1024, 0),
                    new FtSynthPatch.Wave(waves[3], 6021120, 6193152, 78, 998, 0),
                    511, 44, 23, -1,
                    32752, 2040, 1950, 0,
                    32752, 1990, 1990, 4096,
                    0, 4960, -1448, 692, 93, 32,
                    0, 46, 0, 0, 0)
        });
    }

    private static FtPresetBank.Preset bank121Program2(byte[][] waves) {
        return new FtPresetBank.Preset(21, new int[] {44, 56, 68, 76, 108}, new FtSynthPatch[] {
            patch(
                    new FtSynthPatch.Wave(waves[0], 19316736, 20697088, 42, 999, 0),
                    new FtSynthPatch.Wave(waves[5], 0, 1003520, 48, 1028, 0),
                    511, 260, 12, -1,
                    32752, 2033, 1900, 0,
                    32752, 1970, 1970, 11264,
                    0, 3648, -1448, 360, 31, 96,
                    0, 46, 0, 0, 0),
            patch(
                    new FtSynthPatch.Wave(waves[1], 21360640, 24125440, 54, 1001, 0),
                    new FtSynthPatch.Wave(waves[5], 0, 1003520, 48, 1028, 0),
                    511, 260, 17, -1,
                    32752, 2033, 1900, 0,
                    32752, 1970, 1970, 10240,
                    0, 2400, -1448, 480, 45, 192,
                    0, 46, 0, 0, 0),
            patch(
                    new FtSynthPatch.Wave(waves[2], 11661312, 22384640, 66, 1002, 0),
                    new FtSynthPatch.Wave(waves[6], 0, 495616, 60, 1015, 0),
                    511, 200, 17, -1,
                    32752, 2033, 1900, 0,
                    32752, 1970, 1970, 10240,
                    0, 3200, -1448, 560, 57, 224,
                    0, 46, 0, 0, 0),
            patch(
                    new FtSynthPatch.Wave(waves[3], 6021120, 6193152, 78, 998, 0),
                    new FtSynthPatch.Wave(waves[6], 0, 495616, 60, 1015, 0),
                    511, 120, 16, -1,
                    32752, 2033, 1900, 0,
                    32752, 1970, 1970, 10240,
                    0, 3680, -1448, 400, 69, 400,
                    0, 46, 0, 0, 0),
            patch(
                    new FtSynthPatch.Wave(waves[4], 10342400, 10842112, 84, 1024, 0),
                    new FtSynthPatch.Wave(waves[7], 0, 122880, 84, 1007, 0),
                    511, 324, 16, -1,
                    32752, 2033, 1900, 0,
                    32752, 1970, 1970, 10240,
                    0, 4160, -1448, 480, 77, 96,
                    0, 46, 0, 0, 0)
        });
    }

    private static FtPresetBank.Preset bank121Program3(byte[][] waves) {
        return new FtPresetBank.Preset(21, new int[] {44, 56, 68, 76, 92, 108}, new FtSynthPatch[] {
            patch(
                    new FtSynthPatch.Wave(waves[0], 19316736, 20697088, 42, 999, 0),
                    new FtSynthPatch.Wave(waves[1], 21360640, 24125440, 54, 1013, 0),
                    511, 160, 24, -1,
                    32752, 2040, 1972, 0,
                    32752, 1940, 1940, 1024,
                    0, 4080, -1448, 80, 24, 64,
                    0, 46, 0, 0, 0),
            patch(
                    new FtSynthPatch.Wave(waves[1], 21360640, 24125440, 54, 1001, 0),
                    new FtSynthPatch.Wave(waves[2], 11661312, 22384640, 66, 1014, 0),
                    511, 260, 23, -1,
                    32752, 2040, 1966, 0,
                    32752, 1970, 1970, 4096,
                    0, 3680, -1448, 360, 45, 192,
                    0, 46, 0, 0, 0),
            patch(
                    new FtSynthPatch.Wave(waves[2], 11661312, 22384640, 66, 1002, 0),
                    new FtSynthPatch.Wave(waves[3], 6021120, 6193152, 78, 1011, 0),
                    511, 128, 24, -1,
                    32752, 2040, 1958, 0,
                    32752, 1990, 1990, 4096,
                    0, 4160, -1448, 400, 57, 224,
                    0, 46, 0, 0, 0),
            patch(
                    new FtSynthPatch.Wave(waves[3], 6021120, 6193152, 78, 998, 0),
                    new FtSynthPatch.Wave(waves[4], 10342400, 10842112, 84, 1039, 0),
                    511, 260, 17, -1,
                    32752, 2040, 1956, 0,
                    32752, 1980, 1980, 4096,
                    0, 4432, -1448, 560, 69, 224,
                    0, 46, 0, 0, 0),
            patch(
                    new FtSynthPatch.Wave(waves[4], 10342400, 10842112, 84, 1024, 0),
                    new FtSynthPatch.Wave(waves[3], 6021120, 6193152, 78, 1003, 0),
                    344, 511, 17, -1,
                    32752, 2040, 1950, 0,
                    32752, 1990, 1990, 4096,
                    0, 3200, -1448, 400, 77, 48,
                    0, 46, 0, 0, 0),
            patch(
                    new FtSynthPatch.Wave(waves[4], 10342400, 10842112, 84, 1024, 0),
                    new FtSynthPatch.Wave(waves[3], 6021120, 6193152, 78, 1003, 0),
                    511, 100, 21, -1,
                    32752, 2040, 1950, 0,
                    32752, 1990, 1990, 4096,
                    0, 3680, -1448, 600, 93, 48,
                    0, 46, 0, 0, 0)
        });
    }

    private static FtPresetBank.Preset bank121Program4(byte[][] waves) {
        return new FtPresetBank.Preset(21, new int[] {64, 80, 108}, new FtSynthPatch[] {
            patch(
                    new FtSynthPatch.Wave(waves[8], 0, 487424, 60, 997, 0),
                    new FtSynthPatch.Wave(waves[9], 4096, 266240, 71, 1012, 0),
                    511, 160, 16, -1,
                    32752, 2032, 1916, 0,
                    32752, 2032, 2032, 8192,
                    0, 9600, -1024, 120, 36, 256,
                    0, 46, 0, 0, 0),
            patch(
                    new FtSynthPatch.Wave(waves[10], 0, 245760, 72, 1009, 0),
                    new FtSynthPatch.Wave(waves[11], 4096, 135168, 83, 1012, 0),
                    511, 160, 18, -1,
                    32752, 2032, 1908, 0,
                    32752, 2019, 2032, 8192,
                    0, 6400, -1024, 120, 65, 208,
                    0, 46, 0, 0, 0),
            patch(
                    new FtSynthPatch.Wave(waves[12], 0, 57344, 98, 1053, 0),
                    new FtSynthPatch.Wave(waves[13], 4096, 36864, 107, 1012, 0),
                    511, 160, 17, -1,
                    32752, 2032, 1908, 0,
                    32752, 2019, 2032, 8192,
                    0, 8000, -1024, 120, 0, 0,
                    0, 46, 0, 0, 0)
        });
    }

    private static FtPresetBank.Preset bank121Program5(byte[][] waves) {
        return new FtPresetBank.Preset(21, new int[] {56, 72, 108}, new FtSynthPatch[] {
            patch(
                    new FtSynthPatch.Wave(waves[5], 0, 1003520, 48, 1026, 0),
                    new FtSynthPatch.Wave(waves[5], 0, 1003520, 48, 1027, 0),
                    511, 508, 10, -1,
                    32752, 2035, 1856, 0,
                    32752, 2020, 2032, 8192,
                    0, 3200, -1024, 440, 36, 80,
                    0, 46, 0, 0, 0),
            patch(
                    new FtSynthPatch.Wave(waves[6], 0, 495616, 60, 1013, 0),
                    new FtSynthPatch.Wave(waves[6], 0, 495616, 60, 1016, 0),
                    511, 508, 8, -1,
                    32752, 2028, 1856, 0,
                    32752, 2020, 2032, 8192,
                    0, 3200, -1024, 400, 57, 16,
                    0, 46, 0, 0, 0),
            patch(
                    new FtSynthPatch.Wave(waves[7], 0, 122880, 84, 1005, 0),
                    new FtSynthPatch.Wave(waves[7], 0, 122880, 84, 1009, 0),
                    511, 508, 6, -1,
                    32752, 2032, 1856, 0,
                    32752, 2020, 2032, 8192,
                    0, 5328, -1000, 440, 73, 192,
                    0, 46, 0, 0, 0)
        });
    }

    private static FtPresetBank.Preset bank121Program6(byte[][] waves) {
        return new FtPresetBank.Preset(21, new int[] {64, 72, 84, 100, 104, 108}, new FtSynthPatch[] {
            patch(
                    new FtSynthPatch.Wave(waves[14], 8413184, 8912896, 60, 1024, 0),
                    new FtSynthPatch.Wave(waves[15], 5554176, 5885952, 67, 1017, 0),
                    511, 120, 17, -1,
                    32752, 2033, 1836, 0,
                    32752, 2047, 2047, 31744,
                    0, 16384, -830, 0, 21, 160,
                    0, 40, 0, 0, 0),
            patch(
                    new FtSynthPatch.Wave(waves[15], 5554176, 5885952, 67, 1017, 0),
                    new FtSynthPatch.Wave(waves[14], 8413184, 8912896, 60, 1026, 0),
                    511, 56, 20, -1,
                    32752, 2033, 1836, 0,
                    32752, 2047, 2047, 31744,
                    0, 14544, -1448, 0, 65, 576,
                    0, 40, 0, 0, 0),
            patch(
                    new FtSynthPatch.Wave(waves[16], 5672960, 5840896, 79, 1028, 0),
                    new FtSynthPatch.Wave(waves[15], 5554176, 5885952, 67, 1017, 0),
                    511, 188, 20, -1,
                    32752, 2033, 1836, 0,
                    32752, 2047, 2047, 31744,
                    0, 16384, -1448, 0, 73, 160,
                    0, 40, 0, 0, 0),
            patch(
                    new FtSynthPatch.Wave(waves[17], 5275648, 5451776, 90, 1020, 0),
                    new FtSynthPatch.Wave(waves[16], 5672960, 5840896, 79, 1029, 0),
                    511, 228, 15, -1,
                    32752, 2033, 1836, 0,
                    32752, 2047, 2047, 31744,
                    0, 14544, -1448, 0, 85, 112,
                    0, 40, 0, 0, 0),
            patch(
                    new FtSynthPatch.Wave(waves[17], 5275648, 5451776, 90, 1020, 0),
                    new FtSynthPatch.Wave(waves[17], 5275648, 5451776, 90, 1020, 0),
                    511, 140, 14, -1,
                    32752, 2033, 1836, 0,
                    32752, 2047, 2047, 31744,
                    0, 12800, -1448, 0, 85, 0,
                    0, 40, 0, 0, 0),
            patch(
                    new FtSynthPatch.Wave(waves[17], 5275648, 5451776, 90, 1020, 0),
                    new FtSynthPatch.Wave(waves[17], 5275648, 5451776, 90, 1020, 0),
                    511, 140, 15, -1,
                    32752, 2033, 1836, 0,
                    32752, 2047, 2047, 31744,
                    0, 12800, -1448, 0, 0, 0,
                    0, 40, 0, 0, 0)
        });
    }

    private static FtPresetBank.Preset bank121Program7(byte[][] waves) {
        return new FtPresetBank.Preset(21, new int[] {56, 68, 108}, new FtSynthPatch[] {
            patch(
                    new FtSynthPatch.Wave(waves[18], 0, 1589248, 40, 1023, 0),
                    new FtSynthPatch.Wave(waves[18], 0, 1589248, 40, 1023, 0),
                    511, 508, 10, -1,
                    32752, 2032, 1720, 0,
                    32752, 2008, 2000, 0,
                    0, 4800, -1024, 480, 36, 176,
                    0, 46, 0, 0, 0),
            patch(
                    new FtSynthPatch.Wave(waves[19], 0, 200704, 76, 1034, 0),
                    new FtSynthPatch.Wave(waves[19], 0, 200704, 76, 1034, 0),
                    511, 508, 11, -1,
                    32752, 2032, 1720, 0,
                    32752, 2008, 2000, 0,
                    0, 6400, -1024, 480, 57, 672,
                    0, 46, 0, 0, 0),
            patch(
                    new FtSynthPatch.Wave(waves[20], 0, 114688, 86, 1053, 0),
                    new FtSynthPatch.Wave(waves[20], 0, 114688, 86, 1053, 0),
                    511, 508, 9, -1,
                    32752, 2024, 1720, 0,
                    32752, 2008, 2000, 0,
                    0, 7280, -1024, 480, 69, 192,
                    0, 46, 0, 0, 0)
        });
    }

    private static FtPresetBank.Preset bank121Program8(byte[][] waves) {
        return new FtPresetBank.Preset(21, new int[] {108}, new FtSynthPatch[] {
            patch(
                    new FtSynthPatch.Wave(waves[21], 1142784, 1302528, 80, 1037, 0),
                    new FtSynthPatch.Wave(waves[22], 3239936, 3407872, 79, 1029, 0),
                    511, 208, 44, -1,
                    26880, 2028, 1996, 0,
                    32752, 2047, 2047, 31744,
                    0, 16384, -1024, 0, 77, 128,
                    0, 46, 0, 0, 0)
        });
    }

    private static FtPresetBank.Preset bank121Program9(byte[][] waves) {
        return new FtPresetBank.Preset(21, new int[] {92, 108}, new FtSynthPatch[] {
            patch(
                    new FtSynthPatch.Wave(waves[21], 1142784, 1302528, 80, 1037, 0),
                    new FtSynthPatch.Wave(waves[21], 1142784, 1302528, 80, 1037, 0),
                    511, 508, 9, -1,
                    32752, 2032, 2012, 0,
                    32752, 2047, 2047, 31744,
                    0, 11200, -1024, 0, 60, 160,
                    0, 46, 0, 0, 0),
            patch(
                    new FtSynthPatch.Wave(waves[23], 442368, 524288, 91, 1004, 0),
                    new FtSynthPatch.Wave(waves[23], 442368, 524288, 91, 1004, 0),
                    511, 508, 9, -1,
                    22400, 2032, 2012, 0,
                    32752, 2047, 2047, 31744,
                    0, 16384, -1024, 0, 0, 0,
                    0, 46, 0, 0, 0)
        });
    }

    private static FtPresetBank.Preset bank121Program10(byte[][] waves) {
        return new FtPresetBank.Preset(21, new int[] {92, 108}, new FtSynthPatch[] {
            patch(
                    new FtSynthPatch.Wave(waves[22], 3239936, 3407872, 79, 1029, 0),
                    new FtSynthPatch.Wave(waves[22], 3239936, 3407872, 79, 1029, 0),
                    511, 508, 17, -1,
                    32752, 2036, 2022, 0,
                    32752, 2047, 2047, 0,
                    0, 16384, -1024, 0, 48, 96,
                    0, 46, 0, 0, 0),
            patch(
                    new FtSynthPatch.Wave(waves[24], 1089536, 1155072, 95, 1012, 0),
                    new FtSynthPatch.Wave(waves[24], 1089536, 1155072, 95, 1012, 0),
                    511, 508, 18, -1,
                    16000, 2036, 2022, 0,
                    32752, 2047, 2047, 0,
                    0, 12800, -830, 0, 0, 0,
                    0, 46, 0, 0, 0)
        });
    }

    private static FtPresetBank.Preset bank121Program11(byte[][] waves) {
        return new FtPresetBank.Preset(21, new int[] {60, 76, 88, 96, 108}, new FtSynthPatch[] {
            patch(
                    new FtSynthPatch.Wave(waves[25], 0, 339968, 67, 1041, 0),
                    new FtSynthPatch.Wave(waves[25], 0, 339968, 67, 1044, 0),
                    511, 508, 15, -1,
                    32752, 2030, 1940, 0,
                    32752, 2047, 2047, 0,
                    0, 14544, -1448, 0, 36, 32,
                    0, 25, 0, 110, 1),
            patch(
                    new FtSynthPatch.Wave(waves[26], 0, 167936, 79, 1029, 0),
                    new FtSynthPatch.Wave(waves[26], 0, 167936, 79, 1034, 0),
                    511, 508, 15, -1,
                    32752, 2030, 1940, 0,
                    32752, 2047, 2047, 0,
                    0, 14544, -1448, 0, 61, 240,
                    0, 25, 0, 110, 1),
            patch(
                    new FtSynthPatch.Wave(waves[27], 0, 110592, 86, 1015, 0),
                    new FtSynthPatch.Wave(waves[27], 0, 110592, 86, 1021, 0),
                    511, 508, 13, -1,
                    32752, 2030, 1940, 0,
                    32752, 2047, 2047, 0,
                    0, 16384, -1448, 0, 77, 0,
                    0, 25, 0, 110, 1),
            patch(
                    new FtSynthPatch.Wave(waves[28], 0, 53248, 99, 1036, 0),
                    new FtSynthPatch.Wave(waves[28], 0, 53248, 99, 1041, 0),
                    511, 508, 12, -1,
                    32752, 2030, 1940, 0,
                    32752, 2047, 2047, 0,
                    0, 16384, -1448, 0, 0, 0,
                    0, 25, 0, 110, 1),
            patch(
                    new FtSynthPatch.Wave(waves[29], 0, 24576, 112, 1013, 0),
                    new FtSynthPatch.Wave(waves[29], 0, 24576, 112, 1018, 0),
                    511, 508, 10, -1,
                    32752, 2030, 1940, 0,
                    32752, 2047, 2047, 0,
                    0, 16384, -1448, 0, 0, 0,
                    0, 25, 0, 110, 1)
        });
    }

    private static FtPresetBank.Preset bank121Program12(byte[][] waves) {
        return new FtPresetBank.Preset(21, new int[] {88, 108}, new FtSynthPatch[] {
            patch(
                    new FtSynthPatch.Wave(waves[22], 3239936, 3407872, 79, 1029, 0),
                    new FtSynthPatch.Wave(waves[11], 4096, 135168, 83, 1012, 0),
                    511, 44, 36, -1,
                    32752, 2024, 1970, 0,
                    32752, 2000, 2047, 0,
                    0, 1600, -1024, 800, 36, 0,
                    0, 46, 0, 0, 0),
            patch(
                    new FtSynthPatch.Wave(waves[24], 1089536, 1155072, 95, 1012, 0),
                    new FtSynthPatch.Wave(waves[13], 4096, 36864, 107, 1012, 0),
                    511, 344, 42, -1,
                    16000, 2000, 1970, 0,
                    32752, 2047, 2047, 0,
                    0, 7280, -1448, 0, 0, 0,
                    0, 46, 0, 0, 0)
        });
    }

    private static FtPresetBank.Preset bank121Program13(byte[][] waves) {
        return new FtPresetBank.Preset(21, new int[] {80, 84, 108}, new FtSynthPatch[] {
            patch(
                    new FtSynthPatch.Wave(waves[21], 1142784, 1302528, 80, 1037, 0),
                    new FtSynthPatch.Wave(waves[21], 1142784, 1302528, 80, 1039, 0),
                    511, 508, 12, -1,
                    32752, 1986, 1864, 0,
                    32752, 2047, 2047, 0,
                    0, 16384, -1024, 0, 47, 32,
                    0, 46, 0, 0, 0),
            patch(
                    new FtSynthPatch.Wave(waves[21], 1142784, 1302528, 80, 1037, 0),
                    new FtSynthPatch.Wave(waves[21], 1142784, 1302528, 80, 1040, 0),
                    511, 508, 16, -1,
                    32752, 1976, 1864, 0,
                    32752, 2047, 2047, 0,
                    0, 11200, -1024, 0, 81, 1008,
                    0, 46, 0, 0, 0),
            patch(
                    new FtSynthPatch.Wave(waves[23], 442368, 524288, 91, 1004, 0),
                    new FtSynthPatch.Wave(waves[23], 442368, 524288, 91, 1009, 0),
                    511, 508, 20, -1,
                    32752, 1966, 1864, 0,
                    32752, 2047, 2047, 0,
                    0, 16384, -400, 0, 85, 720,
                    0, 46, 0, 0, 0)
        });
    }

    private static FtPresetBank.Preset bank121Program14(byte[][] waves) {
        return new FtPresetBank.Preset(21, new int[] {108}, new FtSynthPatch[] {
            patch(
                    new FtSynthPatch.Wave(waves[30], 0, 2592768, 91, 1054, 0),
                    new FtSynthPatch.Wave(waves[30], 0, 2592768, 91, 1059, 0),
                    511, 188, 24, -1,
                    32752, 2024, 2024, 0,
                    32752, 2047, 2047, 0,
                    0, 5120, -260, 0, 0, 0,
                    0, 46, 0, 0, 0)
        });
    }

    private static FtPresetBank.Preset bank121Program15(byte[][] waves) {
        return new FtPresetBank.Preset(21, new int[] {56, 68, 76, 88, 96, 108}, new FtSynthPatch[] {
            patch(
                    new FtSynthPatch.Wave(waves[31], 5181440, 5869568, 54, 995, 0),
                    new FtSynthPatch.Wave(waves[32], 4096, 1052672, 47, 1018, 0),
                    511, 128, 39, -1,
                    32752, 2016, 2004, 0,
                    32752, 2036, 2032, 0,
                    0, 5856, -1448, 500, 36, 144,
                    2, 70, -10, 0, 0),
            patch(
                    new FtSynthPatch.Wave(waves[33], 2629632, 2973696, 66, 995, 0),
                    new FtSynthPatch.Wave(waves[32], 4096, 1052672, 47, 1018, 0),
                    511, 120, 34, -1,
                    32752, 2016, 2004, 0,
                    32752, 2036, 2032, 0,
                    0, 5120, -1448, 500, 57, 720,
                    2, 70, -10, 0, 0),
            patch(
                    new FtSynthPatch.Wave(waves[34], 1630208, 1802240, 78, 995, 0),
                    new FtSynthPatch.Wave(waves[9], 4096, 266240, 71, 1022, 0),
                    511, 108, 30, -1,
                    32752, 2012, 2004, 0,
                    32752, 2036, 2032, 0,
                    0, 5120, -1448, 500, 69, 160,
                    2, 70, -10, 0, 0),
            patch(
                    new FtSynthPatch.Wave(waves[35], 339968, 425984, 90, 995, 0),
                    new FtSynthPatch.Wave(waves[11], 4096, 135168, 83, 1024, 0),
                    511, 108, 30, -1,
                    32752, 2000, 1992, 0,
                    32752, 2036, 2032, 0,
                    0, 6400, -1448, 500, 0, 0,
                    2, 70, -10, 0, 0),
            patch(
                    new FtSynthPatch.Wave(waves[36], 77824, 135168, 98, 1052, 0),
                    new FtSynthPatch.Wave(waves[11], 4096, 135168, 83, 1019, 0),
                    511, 108, 28, -1,
                    32752, 2000, 1992, 0,
                    32752, 2036, 2032, 0,
                    0, 6400, -1448, 500, 0, 0,
                    2, 70, -10, 0, 0),
            patch(
                    new FtSynthPatch.Wave(waves[36], 77824, 135168, 98, 1052, 0),
                    new FtSynthPatch.Wave(waves[11], 4096, 135168, 83, 1021, 0),
                    511, 108, 26, -1,
                    32752, 2000, 1992, 0,
                    32752, 2036, 2032, 0,
                    0, 5120, -1448, 500, 97, 848,
                    2, 70, -10, 0, 0)
        });
    }

    private static FtPresetBank.Preset bank121Program16(byte[][] waves) {
        return new FtPresetBank.Preset(21, new int[] {60, 80, 96, 108}, new FtSynthPatch[] {
            patch(
                    new FtSynthPatch.Wave(waves[37], 0, 253952, 84, 1038, 0),
                    new FtSynthPatch.Wave(waves[37], 0, 253952, 84, 1042, 0),
                    511, 160, 19, -1,
                    32752, 2047, 1692, 31744,
                    32752, 1928, 2000, 31744,
                    0, 8000, -1448, 400, 30, 416,
                    0, 60, 1, 0, 0),
            patch(
                    new FtSynthPatch.Wave(waves[38], 0, 126976, 96, 1040, 0),
                    new FtSynthPatch.Wave(waves[38], 0, 126976, 96, 1045, 0),
                    511, 160, 20, -1,
                    32752, 2047, 1692, 31744,
                    32752, 1928, 2000, 31744,
                    0, 6400, -1448, 240, 61, 288,
                    0, 60, 0, 0, 0),
            patch(
                    new FtSynthPatch.Wave(waves[38], 0, 126976, 96, 1040, 0),
                    new FtSynthPatch.Wave(waves[38], 0, 126976, 96, 1045, 0),
                    511, 160, 16, -1,
                    32752, 2047, 1692, 31744,
                    32752, 1928, 2000, 31744,
                    0, 6400, -1448, 240, 81, 288,
                    0, 60, 0, 0, 0),
            patch(
                    new FtSynthPatch.Wave(waves[39], 0, 53248, 111, 1036, 0),
                    new FtSynthPatch.Wave(waves[39], 0, 53248, 111, 1044, 0),
                    511, 160, 28, -1,
                    32752, 2047, 1692, 31744,
                    32752, 1928, 2000, 31744,
                    0, 4432, -1448, 360, 0, 0,
                    0, 60, 0, 0, 0)
        });
    }

    private static FtPresetBank.Preset bank121Program17(byte[][] waves) {
        return new FtPresetBank.Preset(21, new int[] {68, 92, 108}, new FtSynthPatch[] {
            patch(
                    new FtSynthPatch.Wave(waves[37], 0, 253952, 84, 1038, 0),
                    new FtSynthPatch.Wave(waves[9], 4096, 266240, 71, 1019, 0),
                    511, 120, 12, -1,
                    32752, 2047, 1736, 31744,
                    32752, 1920, 1984, 2048,
                    0, 6400, -1000, 800, 36, 112,
                    0, 60, 0, 0, 0),
            patch(
                    new FtSynthPatch.Wave(waves[38], 0, 126976, 96, 1040, 0),
                    new FtSynthPatch.Wave(waves[40], 4096, 69632, 95, 1019, 0),
                    511, 200, 12, -1,
                    32752, 2047, 1736, 31744,
                    32752, 1920, 1984, 2048,
                    0, 5856, -1000, 800, 69, 160,
                    0, 60, 0, 0, 0),
            patch(
                    new FtSynthPatch.Wave(waves[39], 0, 53248, 111, 1036, 0),
                    new FtSynthPatch.Wave(waves[39], 0, 53248, 111, 1040, 0),
                    511, 344, 11, -1,
                    32752, 2047, 1736, 31744,
                    32752, 1920, 1984, 2048,
                    0, 8000, -700, 720, 0, 0,
                    0, 60, 0, 0, 0)
        });
    }

    private static FtPresetBank.Preset bank121Program18(byte[][] waves) {
        return new FtPresetBank.Preset(21, new int[] {60, 96, 108}, new FtSynthPatch[] {
            patch(
                    new FtSynthPatch.Wave(waves[37], 0, 253952, 84, 1038, 0),
                    new FtSynthPatch.Wave(waves[37], 0, 253952, 84, 1046, 0),
                    511, 344, 15, -1,
                    32752, 2047, 1044, 31744,
                    32752, 2047, 2047, 31744,
                    0, 4080, -128, 0, 0, 0,
                    0, 70, 0, 100, 0),
            patch(
                    new FtSynthPatch.Wave(waves[38], 0, 126976, 96, 1040, 0),
                    new FtSynthPatch.Wave(waves[38], 0, 126976, 96, 1048, 0),
                    511, 508, 14, -1,
                    32752, 2047, 1044, 31744,
                    32752, 2047, 2047, 31744,
                    0, 4160, -360, 0, 0, 0,
                    0, 70, 0, 100, 0),
            patch(
                    new FtSynthPatch.Wave(waves[39], 0, 53248, 111, 1036, 0),
                    new FtSynthPatch.Wave(waves[39], 0, 53248, 111, 1045, 0),
                    511, 344, 33, -1,
                    32752, 2044, 1044, 31744,
                    32752, 2047, 2047, 31744,
                    0, 4432, -260, 0, 0, 0,
                    0, 70, 0, 100, 0)
        });
    }

    private static FtPresetBank.Preset bank121Program19(byte[][] waves) {
        return new FtPresetBank.Preset(21, new int[] {92, 108}, new FtSynthPatch[] {
            patch(
                    new FtSynthPatch.Wave(waves[41], 0, 122880, 84, 1005, 0),
                    new FtSynthPatch.Wave(waves[42], 0, 122880, 96, 1007, 0),
                    511, 120, 16, -1,
                    3200, 2047, 1880, 31744,
                    32752, 2047, 2047, 31744,
                    0, 14400, -1024, 0, 48, 240,
                    0, 26, 2, 0, 0),
            patch(
                    new FtSynthPatch.Wave(waves[43], 0, 28672, 110, 1053, 0),
                    new FtSynthPatch.Wave(waves[42], 0, 122880, 96, 1007, 0),
                    511, 120, 16, -1,
                    3200, 2047, 1880, 31744,
                    32752, 2047, 2047, 31744,
                    0, 12800, -1024, 0, 93, 144,
                    0, 26, 1, 0, 0)
        });
    }

    private static FtPresetBank.Preset bank121Program20(byte[][] waves) {
        return new FtPresetBank.Preset(21, new int[] {64, 68, 84, 108}, new FtSynthPatch[] {
            patch(
                    new FtSynthPatch.Wave(waves[44], 0, 692224, 54, 1001, 0),
                    new FtSynthPatch.Wave(waves[44], 0, 692224, 54, 1001, 0),
                    511, 344, 27, -1,
                    3200, 2036, 1812, 22528,
                    160, 1928, 2000, 31744,
                    0, 4432, -1448, 40, 36, 48,
                    0, 46, 0, 0, 0),
            patch(
                    new FtSynthPatch.Wave(waves[45], 0, 344064, 66, 995, 0),
                    new FtSynthPatch.Wave(waves[45], 0, 344064, 66, 995, 0),
                    511, 508, 11, -1,
                    3200, 2036, 1812, 22528,
                    160, 1928, 2000, 31744,
                    0, 5120, -1000, 44, 0, 0,
                    0, 46, 0, 0, 0),
            patch(
                    new FtSynthPatch.Wave(waves[46], 0, 167936, 79, 1029, 0),
                    new FtSynthPatch.Wave(waves[46], 0, 167936, 79, 1029, 0),
                    511, 508, 15, -1,
                    3200, 2036, 1812, 22528,
                    160, 1928, 2000, 31744,
                    0, 8000, -1000, 44, 69, 208,
                    0, 46, 0, 0, 0),
            patch(
                    new FtSynthPatch.Wave(waves[47], 0, 40960, 103, 1004, 0),
                    new FtSynthPatch.Wave(waves[47], 0, 40960, 103, 1004, 0),
                    511, 508, 15, -1,
                    3200, 2036, 1812, 22528,
                    160, 1928, 2000, 31744,
                    0, 7280, -1448, 100, 0, 0,
                    0, 46, 0, 0, 0)
        });
    }

    private static FtPresetBank.Preset bank121Program21(byte[][] waves) {
        return new FtPresetBank.Preset(21, new int[] {56, 80, 88, 108}, new FtSynthPatch[] {
            patch(
                    new FtSynthPatch.Wave(waves[44], 0, 692224, 54, 1001, 0),
                    new FtSynthPatch.Wave(waves[44], 0, 692224, 54, 1008, 0),
                    511, 508, 18, -1,
                    3200, 2047, 1100, 31744,
                    32752, 2047, 2047, 0,
                    0, 6400, -1448, 0, 36, 32,
                    0, 46, 0, 0, 0),
            patch(
                    new FtSynthPatch.Wave(waves[45], 0, 344064, 66, 995, 0),
                    new FtSynthPatch.Wave(waves[45], 0, 344064, 66, 1003, 0),
                    511, 508, 12, -1,
                    3200, 2047, 1100, 31744,
                    32752, 2047, 2047, 0,
                    0, 11200, -1024, 0, 57, 224,
                    0, 46, 0, 0, 0),
            patch(
                    new FtSynthPatch.Wave(waves[46], 0, 167936, 79, 1029, 0),
                    new FtSynthPatch.Wave(waves[46], 0, 167936, 79, 1037, 0),
                    511, 508, 13, -1,
                    3200, 2047, 1100, 31744,
                    32752, 2047, 2047, 0,
                    0, 11200, -1024, 0, 81, 480,
                    0, 46, 0, 0, 0),
            patch(
                    new FtSynthPatch.Wave(waves[47], 0, 40960, 103, 1004, 0),
                    new FtSynthPatch.Wave(waves[47], 0, 40960, 103, 1007, 0),
                    511, 508, 11, -1,
                    3200, 2047, 1100, 31744,
                    32752, 2047, 2047, 0,
                    0, 16384, -1024, 0, 89, 400,
                    0, 46, 0, 0, 0)
        });
    }

    private static FtPresetBank.Preset bank121Program22(byte[][] waves) {
        return new FtPresetBank.Preset(21, new int[] {48, 56, 68, 88, 108}, new FtSynthPatch[] {
            patch(
                    new FtSynthPatch.Wave(waves[48], 0, 684032, 55, 1047, 0),
                    new FtSynthPatch.Wave(waves[48], 0, 684032, 55, 1047, 0),
                    511, 508, 11, -1,
                    2720, 2047, 1228, 31744,
                    1600, 2047, 2047, 14336,
                    0, 640, -1024, 560, 21, 48,
                    0, 36, 0, 80, 6),
            patch(
                    new FtSynthPatch.Wave(waves[49], 0, 339968, 67, 1041, 0),
                    new FtSynthPatch.Wave(waves[49], 0, 339968, 67, 1041, 0),
                    511, 508, 13, -1,
                    2720, 2047, 1228, 31744,
                    1600, 2047, 2047, 14336,
                    0, 1280, -1024, 560, 49, 720,
                    0, 36, 0, 80, 6),
            patch(
                    new FtSynthPatch.Wave(waves[50], 0, 114688, 86, 1052, 0),
                    new FtSynthPatch.Wave(waves[50], 0, 114688, 86, 1052, 0),
                    511, 508, 11, -1,
                    2720, 2047, 1228, 31744,
                    1600, 2047, 2047, 14336,
                    0, 1600, -1024, 680, 57, 352,
                    0, 36, 0, 80, 6),
            patch(
                    new FtSynthPatch.Wave(waves[51], 0, 77824, 92, 1010, 0),
                    new FtSynthPatch.Wave(waves[51], 0, 77824, 92, 1010, 0),
                    511, 508, 13, -1,
                    2720, 2047, 1228, 31744,
                    1600, 2047, 2047, 14336,
                    0, 1600, -1024, 840, 0, 0,
                    0, 36, 0, 80, 6),
            patch(
                    new FtSynthPatch.Wave(waves[52], 0, 36864, 105, 1014, 0),
                    new FtSynthPatch.Wave(waves[52], 0, 36864, 105, 1014, 0),
                    511, 508, 12, -1,
                    2720, 2047, 1228, 31744,
                    1600, 2047, 2047, 14336,
                    0, 1600, -1024, 800, 89, 304,
                    0, 36, 0, 80, 6)
        });
    }

    private static FtPresetBank.Preset bank121Program23(byte[][] waves) {
        return new FtPresetBank.Preset(21, new int[] {56, 76, 92, 108}, new FtSynthPatch[] {
            patch(
                    new FtSynthPatch.Wave(waves[44], 0, 692224, 54, 1001, 0),
                    new FtSynthPatch.Wave(waves[44], 0, 692224, 54, 1007, 0),
                    511, 508, 21, -1,
                    2080, 2047, 1228, 31744,
                    32752, 2008, 1936, 15360,
                    0, 3200, -1000, 200, 36, 64,
                    0, 19, 1, 0, 0),
            patch(
                    new FtSynthPatch.Wave(waves[45], 0, 344064, 66, 995, 0),
                    new FtSynthPatch.Wave(waves[45], 0, 344064, 66, 1005, 0),
                    511, 508, 18, -1,
                    2080, 2047, 1228, 31744,
                    32752, 2008, 1936, 15360,
                    0, 3680, -1009, 200, 57, 48,
                    0, 19, 1, 0, 0),
            patch(
                    new FtSynthPatch.Wave(waves[47], 0, 40960, 103, 1004, 0),
                    new FtSynthPatch.Wave(waves[47], 0, 40960, 103, 1013, 0),
                    511, 508, 17, -1,
                    2080, 2047, 1228, 31744,
                    32752, 2008, 1936, 15360,
                    0, 4432, -1000, 1040, 0, 0,
                    0, 19, 1, 0, 0),
            patch(
                    new FtSynthPatch.Wave(waves[47], 0, 40960, 103, 1004, 0),
                    new FtSynthPatch.Wave(waves[47], 0, 40960, 103, 1010, 0),
                    511, 508, 21, -1,
                    2080, 2047, 1228, 31744,
                    32752, 2008, 1936, 15360,
                    0, 5440, -830, 320, 93, 272,
                    0, 19, 1, 0, 0)
        });
    }

    private static FtPresetBank.Preset bank121Program24(byte[][] waves) {
        return new FtPresetBank.Preset(21, new int[] {64, 72, 76, 88, 108}, new FtSynthPatch[] {
            patch(
                    new FtSynthPatch.Wave(waves[53], 3731456, 4423680, 54, 1001, 0),
                    new FtSynthPatch.Wave(waves[53], 3731456, 4423680, 54, 1001, 0),
                    511, 508, 14, -1,
                    32752, 2020, 1760, 0,
                    32752, 2032, 2016, 3072,
                    0, 4800, -1000, 520, 36, 128,
                    2, 25, 0, 65, 0),
            patch(
                    new FtSynthPatch.Wave(waves[54], 352256, 528384, 78, 1019, 0),
                    new FtSynthPatch.Wave(waves[54], 352256, 528384, 78, 1019, 0),
                    511, 508, 10, -1,
                    32752, 2020, 1760, 0,
                    32752, 2032, 2016, 3072,
                    0, 4960, -1448, 400, 65, 640,
                    2, 25, 0, 65, 0),
            patch(
                    new FtSynthPatch.Wave(waves[54], 352256, 528384, 78, 1019, 0),
                    new FtSynthPatch.Wave(waves[54], 352256, 528384, 78, 1019, 0),
                    511, 508, 8, -1,
                    32752, 2020, 1760, 0,
                    32752, 2032, 2016, 3072,
                    0, 2944, -1000, 520, 73, 0,
                    2, 25, 0, 65, 0),
            patch(
                    new FtSynthPatch.Wave(waves[55], 0, 81920, 91, 1004, 0),
                    new FtSynthPatch.Wave(waves[55], 0, 81920, 91, 1004, 0),
                    511, 508, 8, -1,
                    32752, 2020, 1760, 0,
                    32752, 2032, 2016, 3072,
                    0, 5440, -1000, 520, 77, 176,
                    2, 25, 0, 65, 0),
            patch(
                    new FtSynthPatch.Wave(waves[56], 0, 49152, 100, 1013, 0),
                    new FtSynthPatch.Wave(waves[56], 0, 49152, 100, 1013, 0),
                    511, 508, 13, -1,
                    32752, 2020, 1760, 0,
                    32752, 2000, 2016, 2048,
                    0, 4800, -1024, 520, 89, 0,
                    2, 25, 0, 65, 0)
        });
    }

    private static FtPresetBank.Preset bank121Program25(byte[][] waves) {
        return new FtPresetBank.Preset(21, new int[] {52, 68, 76, 88, 108}, new FtSynthPatch[] {
            patch(
                    new FtSynthPatch.Wave(waves[31], 5181440, 5869568, 54, 995, 0),
                    new FtSynthPatch.Wave(waves[33], 2629632, 2973696, 66, 996, 0),
                    344, 511, 14, -1,
                    32752, 2028, 1900, 0,
                    32752, 1980, 1980, 1024,
                    0, 12800, -1000, 400, 0, 0,
                    0, 46, 0, 0, 0),
            patch(
                    new FtSynthPatch.Wave(waves[33], 2629632, 2973696, 66, 995, 0),
                    new FtSynthPatch.Wave(waves[33], 2629632, 2973696, 66, 996, 0),
                    511, 508, 12, -1,
                    32752, 2028, 1856, 0,
                    32752, 1980, 1980, 2048,
                    0, 11200, -1000, 560, 53, 336,
                    0, 46, 0, 0, 0),
            patch(
                    new FtSynthPatch.Wave(waves[34], 1630208, 1802240, 78, 995, 0),
                    new FtSynthPatch.Wave(waves[34], 1630208, 1802240, 78, 996, 0),
                    511, 508, 12, -1,
                    32752, 2028, 1864, 0,
                    32752, 1980, 1980, 1024,
                    0, 11200, -1000, 560, 69, 464,
                    0, 46, 0, 0, 0),
            patch(
                    new FtSynthPatch.Wave(waves[35], 339968, 425984, 90, 995, 0),
                    new FtSynthPatch.Wave(waves[35], 339968, 425984, 90, 996, 0),
                    511, 508, 12, -1,
                    32752, 2028, 1864, 0,
                    32752, 1980, 1980, 1024,
                    0, 11200, -1024, 560, 77, 656,
                    0, 46, 0, 0, 0),
            patch(
                    new FtSynthPatch.Wave(waves[36], 77824, 135168, 98, 1052, 0),
                    new FtSynthPatch.Wave(waves[36], 77824, 135168, 98, 1053, 0),
                    511, 508, 12, -1,
                    32752, 2028, 1864, 0,
                    32752, 1990, 1990, 1024,
                    0, 11200, -1000, 560, 89, 224,
                    0, 46, 0, 0, 0)
        });
    }

    private static FtPresetBank.Preset bank121Program26(byte[][] waves) {
        return new FtPresetBank.Preset(21, new int[] {52, 64, 76, 88, 108}, new FtSynthPatch[] {
            patch(
                    new FtSynthPatch.Wave(waves[57], 1626112, 3002368, 42, 995, 0),
                    new FtSynthPatch.Wave(waves[58], 1245184, 1925120, 55, 1044, 0),
                    511, 344, 33, -1,
                    32752, 2036, 1600, 0,
                    16000, 1800, 1870, 9216,
                    0, 1920, -1000, 400, 36, 0,
                    0, 47, 0, 0, 0),
            patch(
                    new FtSynthPatch.Wave(waves[58], 1245184, 1925120, 55, 1041, 0),
                    new FtSynthPatch.Wave(waves[59], 630784, 970752, 67, 1043, 0),
                    511, 324, 23, -1,
                    32752, 2036, 1600, 0,
                    16000, 1800, 1870, 9216,
                    0, 1920, -1000, 440, 53, 144,
                    0, 47, 0, 0, 0),
            patch(
                    new FtSynthPatch.Wave(waves[59], 630784, 970752, 67, 1041, 0),
                    new FtSynthPatch.Wave(waves[60], 208896, 290816, 91, 1006, 0),
                    511, 324, 19, -1,
                    26880, 2032, 1600, 0,
                    22400, 1800, 1870, 9216,
                    0, 1920, -1000, 440, 0, 0,
                    0, 47, 0, 0, 0),
            patch(
                    new FtSynthPatch.Wave(waves[60], 208896, 290816, 91, 1004, 0),
                    new FtSynthPatch.Wave(waves[59], 630784, 970752, 67, 1043, 0),
                    511, 324, 23, -1,
                    26880, 2030, 1600, 0,
                    22400, 1800, 1870, 9216,
                    0, 1600, -1000, 440, 0, 0,
                    0, 47, 0, 0, 0),
            patch(
                    new FtSynthPatch.Wave(waves[61], 77824, 106496, 110, 1053, 0),
                    new FtSynthPatch.Wave(waves[60], 208896, 290816, 91, 1005, 0),
                    511, 324, 41, -1,
                    8000, 2010, 1600, 0,
                    22400, 1800, 1870, 9216,
                    0, 1920, -1000, 360, 0, 0,
                    0, 47, 0, 0, 0)
        });
    }

    private static FtPresetBank.Preset bank121Program27(byte[][] waves) {
        return new FtPresetBank.Preset(21, new int[] {44, 56, 64, 68, 76, 108}, new FtSynthPatch[] {
            patch(
                    new FtSynthPatch.Wave(waves[62], 724992, 1396736, 55, 1029, 0),
                    new FtSynthPatch.Wave(waves[63], 2908160, 4272128, 43, 1048, 0),
                    511, 56, 20, -1,
                    32752, 2020, 1044, 0,
                    32752, 2000, 2047, 10240,
                    0, 5440, -1024, 720, 36, 0,
                    0, 46, 0, 0, 0),
            patch(
                    new FtSynthPatch.Wave(waves[62], 724992, 1396736, 55, 1029, 0),
                    new FtSynthPatch.Wave(waves[64], 393216, 729088, 67, 1031, 0),
                    511, 260, 23, -1,
                    32752, 2020, 1044, 0,
                    32752, 2020, 2047, 10240,
                    0, 3200, -1024, 720, 45, 496,
                    0, 46, 0, 0, 0),
            patch(
                    new FtSynthPatch.Wave(waves[64], 393216, 729088, 67, 1029, 0),
                    new FtSynthPatch.Wave(waves[65], 192512, 360448, 79, 1031, 0),
                    511, 260, 21, -1,
                    32752, 2020, 1044, 0,
                    32752, 2015, 2047, 10240,
                    0, 6400, -1024, 560, 57, 816,
                    0, 46, 0, 0, 0),
            patch(
                    new FtSynthPatch.Wave(waves[65], 192512, 360448, 79, 1029, 0),
                    new FtSynthPatch.Wave(waves[64], 393216, 729088, 67, 1031, 0),
                    511, 260, 24, -1,
                    32752, 2015, 1044, 0,
                    32752, 2015, 2047, 10240,
                    0, 5440, -1024, 440, 65, 1008,
                    0, 46, 0, 0, 0),
            patch(
                    new FtSynthPatch.Wave(waves[65], 192512, 360448, 79, 1029, 0),
                    new FtSynthPatch.Wave(waves[64], 393216, 729088, 67, 1032, 0),
                    511, 260, 24, -1,
                    32752, 2015, 1044, 0,
                    32752, 2015, 2047, 10240,
                    0, 5856, -1024, 400, 69, 912,
                    0, 46, 0, 0, 0),
            patch(
                    new FtSynthPatch.Wave(waves[66], 167936, 245760, 92, 1010, 0),
                    new FtSynthPatch.Wave(waves[65], 192512, 360448, 79, 1031, 0),
                    208, 511, 21, -1,
                    32752, 2015, 1044, 0,
                    32752, 2015, 2047, 10240,
                    0, 3200, -1024, 560, 77, 160,
                    0, 46, 0, 0, 0)
        });
    }

    private static FtPresetBank.Preset bank121Program28(byte[][] waves) {
        return new FtPresetBank.Preset(21, new int[] {44, 56, 68, 80, 108}, new FtSynthPatch[] {
            patch(
                    new FtSynthPatch.Wave(waves[57], 1626112, 3002368, 42, 995, 0),
                    new FtSynthPatch.Wave(waves[67], 593920, 606208, 64, 1024, 0),
                    511, 240, 30, -1,
                    32752, 2000, 1476, 0,
                    32752, 1900, 1900, 2048,
                    0, 2400, -1000, 1080, 0, 0,
                    0, 46, 0, 0, 0),
            patch(
                    new FtSynthPatch.Wave(waves[58], 1245184, 1925120, 55, 1041, 0),
                    new FtSynthPatch.Wave(waves[67], 593920, 606208, 64, 1024, 0),
                    511, 240, 28, -1,
                    32752, 2000, 1476, 0,
                    32752, 1920, 1920, 2048,
                    0, 2400, -1000, 1040, 45, 96,
                    0, 46, 0, 0, 0),
            patch(
                    new FtSynthPatch.Wave(waves[59], 630784, 970752, 67, 1041, 0),
                    new FtSynthPatch.Wave(waves[67], 593920, 606208, 64, 1024, 0),
                    511, 508, 25, -1,
                    32752, 2000, 1476, 0,
                    32752, 1900, 1900, 2048,
                    0, 2240, -1000, 1040, 57, 48,
                    0, 46, 0, 0, 0),
            patch(
                    new FtSynthPatch.Wave(waves[68], 434176, 602112, 79, 1029, 0),
                    new FtSynthPatch.Wave(waves[67], 593920, 606208, 64, 1024, 0),
                    344, 511, 30, -1,
                    32752, 2000, 1476, 0,
                    32752, 1878, 1878, 5120,
                    0, 2400, -1000, 920, 69, 368,
                    0, 46, 0, 0, 0),
            patch(
                    new FtSynthPatch.Wave(waves[60], 208896, 290816, 91, 1004, 0),
                    new FtSynthPatch.Wave(waves[69], 761856, 778240, 89, 1024, 0),
                    511, 324, 30, -1,
                    32752, 2000, 1476, 0,
                    32752, 1920, 2047, 5120,
                    0, 1600, -1000, 560, 0, 0,
                    0, 46, 0, 0, 0)
        });
    }

    private static FtPresetBank.Preset bank121Program29(byte[][] waves) {
        return new FtPresetBank.Preset(21, new int[] {60, 76, 84, 108}, new FtSynthPatch[] {
            patch(
                    new FtSynthPatch.Wave(waves[70], 0, 339968, 67, 1041, 0),
                    new FtSynthPatch.Wave(waves[71], 434176, 602112, 79, 1030, 0),
                    424, 511, 32, -1,
                    16000, 1680, 0, 10240,
                    32752, 1900, 1900, 1024,
                    0, 8000, -1000, 200, 36, 32,
                    0, 46, 0, 0, 0),
            patch(
                    new FtSynthPatch.Wave(waves[71], 434176, 602112, 79, 1029, 0),
                    new FtSynthPatch.Wave(waves[70], 0, 339968, 67, 1042, 0),
                    511, 160, 40, -1,
                    16000, 1680, 0, 10240,
                    32752, 1900, 1900, 1024,
                    0, 8000, -1000, 200, 61, 0,
                    0, 46, 0, 0, 0),
            patch(
                    new FtSynthPatch.Wave(waves[72], 217088, 299008, 91, 1004, 0),
                    new FtSynthPatch.Wave(waves[71], 434176, 602112, 79, 1030, 0),
                    511, 160, 57, -1,
                    16000, 1680, 0, 10240,
                    32752, 1900, 1900, 1024,
                    0, 8000, -1448, 200, 77, 496,
                    0, 46, 0, 0, 0),
            patch(
                    new FtSynthPatch.Wave(waves[73], 176128, 212992, 105, 1014, 0),
                    new FtSynthPatch.Wave(waves[72], 217088, 299008, 91, 1004, 0),
                    511, 160, 60, -1,
                    16000, 1680, 0, 10240,
                    32752, 1900, 1900, 1024,
                    0, 8000, -1448, 200, 0, 0,
                    0, 46, 0, 0, 0)
        });
    }

    private static FtPresetBank.Preset bank121Program30(byte[][] waves) {
        return new FtPresetBank.Preset(21, new int[] {44, 56, 68, 80, 88, 108}, new FtSynthPatch[] {
            patch(
                    new FtSynthPatch.Wave(waves[74], 0, 1101824, 46, 1004, 0),
                    new FtSynthPatch.Wave(waves[67], 593920, 606208, 64, 1024, 0),
                    511, 324, 27, -1,
                    16000, 1820, 1044, 15360,
                    32752, 2000, 2000, 2048,
                    0, 11200, -1000, 400, 30, 352,
                    0, 46, 0, 0, 0),
            patch(
                    new FtSynthPatch.Wave(waves[75], 0, 679936, 55, 1041, 0),
                    new FtSynthPatch.Wave(waves[67], 593920, 606208, 64, 1024, 0),
                    511, 324, 27, -1,
                    16000, 1820, 1044, 15360,
                    32752, 2000, 2000, 2048,
                    0, 11200, -1000, 400, 45, 64,
                    0, 46, 0, 0, 0),
            patch(
                    new FtSynthPatch.Wave(waves[76], 0, 331776, 67, 1016, 0),
                    new FtSynthPatch.Wave(waves[67], 593920, 606208, 64, 1024, 0),
                    511, 324, 27, -1,
                    16000, 1820, 1044, 15360,
                    32752, 2000, 2000, 2048,
                    0, 11200, -1000, 400, 57, 320,
                    0, 46, 0, 0, 0),
            patch(
                    new FtSynthPatch.Wave(waves[77], 0, 163840, 79, 1004, 0),
                    new FtSynthPatch.Wave(waves[69], 761856, 778240, 89, 1024, 0),
                    511, 324, 27, -1,
                    16000, 1820, 1044, 15360,
                    32752, 2000, 2000, 2048,
                    0, 11200, -1000, 400, 69, 272,
                    0, 46, 0, 0, 0),
            patch(
                    new FtSynthPatch.Wave(waves[78], 0, 77824, 92, 1010, 0),
                    new FtSynthPatch.Wave(waves[69], 761856, 778240, 89, 1024, 0),
                    511, 160, 27, -1,
                    16000, 1820, 1044, 15360,
                    32752, 2000, 2000, 2048,
                    0, 11200, -1000, 400, 0, 0,
                    0, 46, 0, 0, 0),
            patch(
                    new FtSynthPatch.Wave(waves[79], 0, 36864, 105, 1014, 0),
                    new FtSynthPatch.Wave(waves[69], 761856, 778240, 89, 1024, 0),
                    511, 324, 27, -1,
                    16000, 1820, 1044, 15360,
                    32752, 2000, 2000, 2048,
                    0, 11200, -1000, 400, 0, 0,
                    0, 46, 0, 0, 0)
        });
    }

    private static FtPresetBank.Preset bank121Program31(byte[][] waves) {
        return new FtPresetBank.Preset(21, new int[] {108}, new FtSynthPatch[] {
            patch(
                    new FtSynthPatch.Wave(waves[80], 2519040, 2600960, 67, 1004, 0),
                    new FtSynthPatch.Wave(waves[80], 2519040, 2600960, 67, 1004, 0),
                    511, 508, 25, -1,
                    32752, 2036, 1044, 0,
                    32752, 2047, 2047, 0,
                    0, 8000, -1024, 0, 36, 32,
                    0, 46, 0, 0, 0)
        });
    }

    private static FtPresetBank.Preset bank121Program32(byte[][] waves) {
        return new FtPresetBank.Preset(21, new int[] {64, 68, 76, 88, 108}, new FtSynthPatch[] {
            patch(
                    new FtSynthPatch.Wave(waves[31], 5181440, 5869568, 54, 995, 0),
                    new FtSynthPatch.Wave(waves[9], 4096, 266240, 71, 1015, 0),
                    511, 324, 45, -1,
                    32752, 2036, 1872, 0,
                    32752, 1988, 2000, 14336,
                    0, 960, -1448, 120, 0, 0,
                    0, 46, 0, 0, 0),
            patch(
                    new FtSynthPatch.Wave(waves[33], 2629632, 2973696, 66, 995, 0),
                    new FtSynthPatch.Wave(waves[9], 4096, 266240, 71, 1013, 0),
                    511, 160, 46, -1,
                    32752, 2036, 1872, 0,
                    32752, 1988, 2000, 14336,
                    0, 640, -1024, 120, 0, 0,
                    0, 46, 0, 0, 0),
            patch(
                    new FtSynthPatch.Wave(waves[33], 2629632, 2973696, 66, 995, 0),
                    new FtSynthPatch.Wave(waves[9], 4096, 266240, 71, 1013, 0),
                    511, 160, 32, -1,
                    32752, 2036, 1872, 0,
                    32752, 1988, 2000, 16384,
                    0, 816, -1024, 200, 0, 0,
                    0, 46, 0, 0, 0),
            patch(
                    new FtSynthPatch.Wave(waves[35], 339968, 425984, 90, 995, 0),
                    new FtSynthPatch.Wave(waves[40], 4096, 69632, 95, 1013, 0),
                    511, 160, 52, -1,
                    32752, 2036, 1872, 0,
                    32752, 1988, 2000, 16384,
                    0, 816, -1448, 160, 0, 0,
                    0, 46, 0, 0, 0),
            patch(
                    new FtSynthPatch.Wave(waves[36], 77824, 135168, 98, 1052, 0),
                    new FtSynthPatch.Wave(waves[40], 4096, 69632, 95, 1014, 0),
                    511, 160, 63, -1,
                    32752, 2036, 1872, 0,
                    32752, 1988, 2000, 16384,
                    0, 640, -1024, 200, 0, 0,
                    0, 46, 0, 0, 0)
        });
    }

    private static FtPresetBank.Preset bank121Program33(byte[][] waves) {
        return new FtPresetBank.Preset(21, new int[] {64, 80, 92, 108}, new FtSynthPatch[] {
            patch(
                    new FtSynthPatch.Wave(waves[53], 3731456, 4423680, 54, 1001, 0),
                    new FtSynthPatch.Wave(waves[53], 3731456, 4423680, 54, 1001, 0),
                    511, 508, 36, -1,
                    32752, 2036, 1100, 0,
                    32752, 2008, 2008, 14336,
                    0, 1600, -1000, 280, 28, 0,
                    0, 46, 0, 0, 0),
            patch(
                    new FtSynthPatch.Wave(waves[54], 352256, 528384, 78, 1019, 0),
                    new FtSynthPatch.Wave(waves[54], 352256, 528384, 78, 1019, 0),
                    511, 508, 18, -1,
                    32752, 2036, 1100, 0,
                    32752, 2008, 2008, 14336,
                    0, 2400, -1000, 280, 65, 16,
                    0, 46, 0, 0, 0),
            patch(
                    new FtSynthPatch.Wave(waves[55], 0, 81920, 91, 1004, 0),
                    new FtSynthPatch.Wave(waves[55], 0, 81920, 91, 1004, 0),
                    511, 508, 19, -1,
                    32752, 2030, 1100, 0,
                    32752, 2008, 2008, 14336,
                    0, 2400, -1000, 280, 81, 0,
                    0, 46, 0, 0, 0),
            patch(
                    new FtSynthPatch.Wave(waves[56], 0, 49152, 100, 1013, 0),
                    new FtSynthPatch.Wave(waves[56], 0, 49152, 100, 1013, 0),
                    511, 508, 38, -1,
                    32752, 2028, 1100, 0,
                    32752, 2008, 2008, 14336,
                    0, 1600, -1024, 280, 0, 0,
                    0, 46, 0, 0, 0)
        });
    }

    private static FtPresetBank.Preset bank121Program34(byte[][] waves) {
        return new FtPresetBank.Preset(21, new int[] {64, 80, 88, 108}, new FtSynthPatch[] {
            patch(
                    new FtSynthPatch.Wave(waves[53], 3731456, 4423680, 54, 1001, 0),
                    new FtSynthPatch.Wave(waves[53], 3731456, 4423680, 54, 1001, 0),
                    511, 508, 37, -1,
                    32752, 2036, 1044, 0,
                    32752, 1694, 1694, 1024,
                    0, 1600, -1024, 320, 0, 0,
                    0, 46, 0, 0, 0),
            patch(
                    new FtSynthPatch.Wave(waves[54], 352256, 528384, 78, 1019, 0),
                    new FtSynthPatch.Wave(waves[54], 352256, 528384, 78, 1019, 0),
                    511, 508, 19, -1,
                    32752, 2036, 1044, 0,
                    32752, 1694, 1694, 4096,
                    0, 1600, -800, 280, 0, 0,
                    0, 46, 0, 0, 0),
            patch(
                    new FtSynthPatch.Wave(waves[55], 0, 81920, 91, 1004, 0),
                    new FtSynthPatch.Wave(waves[55], 0, 81920, 91, 1004, 0),
                    511, 508, 33, -1,
                    32752, 2036, 1044, 0,
                    32752, 1694, 1694, 8192,
                    0, 1600, -1024, 200, 0, 0,
                    0, 46, 0, 0, 0),
            patch(
                    new FtSynthPatch.Wave(waves[56], 0, 49152, 100, 1013, 0),
                    new FtSynthPatch.Wave(waves[56], 0, 49152, 100, 1013, 0),
                    511, 508, 52, -1,
                    32752, 2036, 1044, 0,
                    32752, 1840, 1694, 15360,
                    0, 1600, -1024, 120, 0, 0,
                    0, 46, 0, 0, 0)
        });
    }

    private static FtPresetBank.Preset bank121Program35(byte[][] waves) {
        return new FtPresetBank.Preset(21, new int[] {56, 92, 108}, new FtSynthPatch[] {
            patch(
                    new FtSynthPatch.Wave(waves[81], 0, 688128, 54, 995, 0),
                    new FtSynthPatch.Wave(waves[81], 0, 688128, 54, 997, 0),
                    511, 240, 32, -1,
                    11200, 2044, 1100, 0,
                    3200, 2026, 2026, 8192,
                    0, 640, -1024, 240, 0, 0,
                    0, 46, 0, 0, 0),
            patch(
                    new FtSynthPatch.Wave(waves[82], 0, 167936, 79, 1029, 0),
                    new FtSynthPatch.Wave(waves[82], 0, 167936, 79, 1031, 0),
                    511, 240, 29, -1,
                    11200, 2044, 1100, 0,
                    3200, 2026, 2026, 8192,
                    0, 640, -1024, 320, 0, 0,
                    0, 46, 0, 0, 0),
            patch(
                    new FtSynthPatch.Wave(waves[83], 0, 69632, 94, 1015, 0),
                    new FtSynthPatch.Wave(waves[83], 0, 69632, 94, 1017, 0),
                    511, 0, 25, -1,
                    11200, 2044, 1100, 0,
                    4800, 2026, 2026, 16384,
                    0, 640, -1024, 400, 0, 0,
                    0, 46, 0, 0, 0)
        });
    }

    private static FtPresetBank.Preset bank121Program36(byte[][] waves) {
        return new FtPresetBank.Preset(21, new int[] {44, 68, 80, 108}, new FtSynthPatch[] {
            patch(
                    new FtSynthPatch.Wave(waves[84], 2486272, 3883008, 42, 1010, 0),
                    new FtSynthPatch.Wave(waves[84], 2486272, 3883008, 42, 1010, 0),
                    511, 508, 25, -1,
                    32752, 2036, 0, 0,
                    32752, 1990, 1990, 3072,
                    0, 1600, -1024, 600, 21, 144,
                    0, 46, 0, 0, 0),
            patch(
                    new FtSynthPatch.Wave(waves[85], 745472, 1085440, 67, 1041, 0),
                    new FtSynthPatch.Wave(waves[85], 745472, 1085440, 67, 1041, 0),
                    511, 508, 22, -1,
                    32752, 2032, 0, 0,
                    32752, 1990, 1990, 5120,
                    0, 1280, -1000, 1200, 45, 144,
                    0, 46, 0, 0, 0),
            patch(
                    new FtSynthPatch.Wave(waves[19], 0, 200704, 76, 1034, 0),
                    new FtSynthPatch.Wave(waves[19], 0, 200704, 76, 1034, 0),
                    511, 508, 23, -1,
                    32752, 2032, 0, 0,
                    32752, 1950, 1950, 4096,
                    0, 1600, -1024, 1000, 0, 0,
                    0, 46, 0, 0, 0),
            patch(
                    new FtSynthPatch.Wave(waves[20], 0, 114688, 86, 1053, 0),
                    new FtSynthPatch.Wave(waves[20], 0, 114688, 86, 1053, 0),
                    511, 508, 21, -1,
                    32752, 2032, 0, 0,
                    32752, 1950, 1950, 4096,
                    0, 1600, -1024, 1000, 81, 128,
                    0, 46, 0, 0, 0)
        });
    }

    private static FtPresetBank.Preset bank121Program37(byte[][] waves) {
        return new FtPresetBank.Preset(21, new int[] {44, 68, 80, 108}, new FtSynthPatch[] {
            patch(
                    new FtSynthPatch.Wave(waves[84], 2486272, 3883008, 42, 1010, 0),
                    new FtSynthPatch.Wave(waves[84], 2486272, 3883008, 42, 1012, 0),
                    511, 508, 28, -1,
                    32752, 2036, 0, 0,
                    32752, 1990, 1990, 3072,
                    0, 1600, -1024, 600, 21, 144,
                    0, 46, 0, 0, 0),
            patch(
                    new FtSynthPatch.Wave(waves[85], 745472, 1085440, 67, 1041, 0),
                    new FtSynthPatch.Wave(waves[85], 745472, 1085440, 67, 1043, 0),
                    511, 508, 24, -1,
                    32752, 2032, 0, 0,
                    32752, 1990, 1990, 5120,
                    0, 1280, -1000, 1200, 45, 144,
                    0, 46, 0, 0, 0),
            patch(
                    new FtSynthPatch.Wave(waves[19], 0, 200704, 76, 1034, 0),
                    new FtSynthPatch.Wave(waves[19], 0, 200704, 76, 1038, 0),
                    511, 508, 31, -1,
                    32752, 2036, 0, 0,
                    32752, 1950, 1950, 4096,
                    0, 1600, -1024, 1000, 0, 0,
                    0, 46, 0, 0, 0),
            patch(
                    new FtSynthPatch.Wave(waves[20], 0, 114688, 86, 1053, 0),
                    new FtSynthPatch.Wave(waves[20], 0, 114688, 86, 1057, 0),
                    511, 508, 22, -1,
                    32752, 2032, 0, 0,
                    32752, 1950, 1950, 4096,
                    0, 1600, -1024, 1000, 81, 128,
                    0, 46, 0, 0, 0)
        });
    }

    private static FtPresetBank.Preset bank121Program38(byte[][] waves) {
        return new FtPresetBank.Preset(21, new int[] {56, 76, 108}, new FtSynthPatch[] {
            patch(
                    new FtSynthPatch.Wave(waves[86], 0, 294912, 69, 1014, 0),
                    new FtSynthPatch.Wave(waves[86], 0, 294912, 69, 1014, 0),
                    511, 508, 16, -1,
                    32752, 2031, 1793, 0,
                    8000, 1870, 1870, 1024,
                    0, 480, -470, 1320, 0, 0,
                    0, 46, 0, 0, 0),
            patch(
                    new FtSynthPatch.Wave(waves[87], 0, 135168, 83, 1043, 0),
                    new FtSynthPatch.Wave(waves[87], 0, 135168, 83, 1043, 0),
                    511, 508, 16, -1,
                    32752, 2031, 1793, 0,
                    8000, 1870, 1870, 1024,
                    0, 1600, -470, 1320, 57, 48,
                    0, 46, 0, 0, 0),
            patch(
                    new FtSynthPatch.Wave(waves[88], 0, 61440, 96, 1005, 0),
                    new FtSynthPatch.Wave(waves[88], 0, 61440, 96, 1005, 0),
                    511, 508, 23, -1,
                    32752, 2032, 1792, 0,
                    8000, 1870, 1870, 1024,
                    0, 1600, -470, 1160, 77, 80,
                    0, 46, 0, 0, 0)
        });
    }

    private static FtPresetBank.Preset bank121Program39(byte[][] waves) {
        return new FtPresetBank.Preset(21, new int[] {52, 72, 80, 108}, new FtSynthPatch[] {
            patch(
                    new FtSynthPatch.Wave(waves[74], 0, 1101824, 46, 1004, 0),
                    new FtSynthPatch.Wave(waves[86], 0, 294912, 69, 1014, 0),
                    408, 511, 16, -1,
                    32752, 2047, 1700, 10240,
                    32752, 1870, 1870, 2048,
                    0, 800, -1024, 1040, 21, 32,
                    0, 46, 0, 0, 0),
            patch(
                    new FtSynthPatch.Wave(waves[76], 0, 331776, 67, 1016, 0),
                    new FtSynthPatch.Wave(waves[89], 0, 200704, 76, 1034, 0),
                    224, 511, 17, -1,
                    32752, 2046, 1700, 10240,
                    32752, 1870, 1870, 2048,
                    0, 640, -1024, 1080, 53, 48,
                    0, 46, 0, 0, 0),
            patch(
                    new FtSynthPatch.Wave(waves[82], 0, 167936, 79, 1029, 0),
                    new FtSynthPatch.Wave(waves[87], 0, 135168, 83, 1043, 0),
                    511, 208, 16, -1,
                    32752, 2047, 1700, 10240,
                    32752, 1870, 1870, 2048,
                    0, 960, -1024, 1160, 0, 0,
                    0, 46, 0, 0, 0),
            patch(
                    new FtSynthPatch.Wave(waves[88], 0, 61440, 96, 1005, 0),
                    new FtSynthPatch.Wave(waves[88], 0, 61440, 96, 1005, 0),
                    511, 208, 13, -1,
                    32752, 2047, 1700, 10240,
                    32752, 1870, 1870, 2048,
                    0, 800, -1024, 1080, 81, 64,
                    0, 46, 0, 0, 0)
        });
    }

    private static FtPresetBank.Preset bank121Program40(byte[][] waves) {
        return new FtPresetBank.Preset(21, new int[] {68, 76, 92, 108}, new FtSynthPatch[] {
            patch(
                    new FtSynthPatch.Wave(waves[90], 0, 344064, 66, 995, 0),
                    new FtSynthPatch.Wave(waves[90], 0, 344064, 66, 995, 0),
                    511, 508, 8, -1,
                    4800, 2040, 1860, 30720,
                    32752, 2016, 2016, 9216,
                    0, 6400, -1024, 560, 48, 224,
                    0, 47, 6, 0, 6),
            patch(
                    new FtSynthPatch.Wave(waves[91], 0, 163840, 79, 1004, 0),
                    new FtSynthPatch.Wave(waves[91], 0, 163840, 79, 1004, 0),
                    511, 508, 9, -1,
                    4800, 2040, 1860, 30720,
                    32752, 2004, 2016, 10240,
                    0, 2944, -1024, 600, 0, 0,
                    0, 47, 6, 0, 6),
            patch(
                    new FtSynthPatch.Wave(waves[92], 0, 77824, 92, 1010, 0),
                    new FtSynthPatch.Wave(waves[92], 0, 77824, 92, 1010, 0),
                    511, 508, 11, -1,
                    4800, 2040, 1860, 30720,
                    32752, 2016, 2016, 6144,
                    0, 3680, -1024, 680, 77, 336,
                    0, 47, 5, 0, 6),
            patch(
                    new FtSynthPatch.Wave(waves[93], 0, 36864, 105, 1014, 0),
                    new FtSynthPatch.Wave(waves[93], 0, 36864, 105, 1014, 0),
                    511, 508, 19, -1,
                    3200, 2040, 1860, 30720,
                    32752, 2016, 2016, 13312,
                    0, 1120, -1024, 800, 93, 352,
                    0, 47, 5, 0, 6)
        });
    }

    private static FtPresetBank.Preset bank121Program41(byte[][] waves) {
        return new FtPresetBank.Preset(21, new int[] {76, 80, 84, 108}, new FtSynthPatch[] {
            patch(
                    new FtSynthPatch.Wave(waves[90], 0, 344064, 66, 995, 0),
                    new FtSynthPatch.Wave(waves[76], 0, 331776, 67, 1016, 0),
                    511, 80, 23, -1,
                    1760, 2047, 1860, 30720,
                    32752, 2016, 2016, 5120,
                    0, 3200, -1024, 600, 43, 80,
                    0, 49, 6, 0, 5),
            patch(
                    new FtSynthPatch.Wave(waves[91], 0, 163840, 79, 1004, 0),
                    new FtSynthPatch.Wave(waves[77], 0, 163840, 79, 1004, 0),
                    511, 80, 21, -1,
                    1760, 2047, 1860, 30720,
                    32752, 2016, 2016, 5120,
                    0, 2400, -1024, 600, 77, 816,
                    0, 49, 6, 0, 5),
            patch(
                    new FtSynthPatch.Wave(waves[92], 0, 77824, 92, 1010, 0),
                    new FtSynthPatch.Wave(waves[77], 0, 163840, 79, 1004, 0),
                    511, 80, 23, -1,
                    1760, 2047, 1860, 30720,
                    32752, 2016, 2016, 5120,
                    0, 6400, -1024, 480, 81, 1008,
                    0, 49, 6, 0, 5),
            patch(
                    new FtSynthPatch.Wave(waves[93], 0, 36864, 105, 1014, 0),
                    new FtSynthPatch.Wave(waves[79], 0, 36864, 105, 1014, 0),
                    511, 80, 62, -1,
                    1760, 2047, 1860, 30720,
                    32752, 2016, 2016, 5120,
                    0, 3200, -1024, 560, 85, 160,
                    0, 49, 6, 0, 5)
        });
    }

    private static FtPresetBank.Preset bank121Program42(byte[][] waves) {
        return new FtPresetBank.Preset(21, new int[] {72, 80, 108}, new FtSynthPatch[] {
            patch(
                    new FtSynthPatch.Wave(waves[90], 0, 344064, 66, 995, 0),
                    new FtSynthPatch.Wave(waves[64], 393216, 729088, 67, 1029, 0),
                    511, 108, 17, -1,
                    1920, 2040, 1868, 30720,
                    4800, 2047, 1988, 2048,
                    0, 4800, -1024, 400, 36, 80,
                    0, 47, 5, 0, 6),
            patch(
                    new FtSynthPatch.Wave(waves[91], 0, 163840, 79, 1004, 0),
                    new FtSynthPatch.Wave(waves[65], 192512, 360448, 79, 1029, 0),
                    511, 108, 14, -1,
                    2560, 2040, 1868, 30720,
                    4800, 2047, 1988, 2048,
                    0, 4432, -1000, 400, 73, 752,
                    0, 47, 5, 0, 6),
            patch(
                    new FtSynthPatch.Wave(waves[92], 0, 77824, 92, 1010, 0),
                    new FtSynthPatch.Wave(waves[66], 167936, 245760, 92, 1010, 0),
                    511, 108, 18, -1,
                    2560, 2040, 1868, 30720,
                    4800, 2047, 1988, 2048,
                    0, 5440, -1024, 400, 81, 160,
                    0, 47, 5, 0, 6)
        });
    }

    private static FtPresetBank.Preset bank121Program43(byte[][] waves) {
        return new FtPresetBank.Preset(21, new int[] {48, 76, 84, 108}, new FtSynthPatch[] {
            patch(
                    new FtSynthPatch.Wave(waves[94], 0, 487424, 60, 997, 0),
                    new FtSynthPatch.Wave(waves[31], 5181440, 5869568, 54, 997, 0),
                    511, 508, 24, -1,
                    3200, 2040, 1920, 30720,
                    32752, 1970, 1970, 13312,
                    0, 1920, -1024, 1080, 28, 48,
                    0, 45, 0, 0, 0),
            patch(
                    new FtSynthPatch.Wave(waves[90], 0, 344064, 66, 995, 0),
                    new FtSynthPatch.Wave(waves[33], 2629632, 2973696, 66, 996, 0),
                    511, 508, 24, -1,
                    1600, 2040, 1920, 30720,
                    32752, 1970, 1970, 11264,
                    0, 960, -1024, 1160, 49, 96,
                    0, 45, 0, 0, 0),
            patch(
                    new FtSynthPatch.Wave(waves[92], 0, 77824, 92, 1010, 0),
                    new FtSynthPatch.Wave(waves[35], 339968, 425984, 90, 995, 0),
                    511, 508, 24, -1,
                    1600, 2040, 1844, 30720,
                    32752, 1970, 1970, 11264,
                    0, 5328, -1024, 960, 84, 192,
                    0, 45, 0, 0, 0),
            patch(
                    new FtSynthPatch.Wave(waves[93], 0, 36864, 105, 1014, 0),
                    new FtSynthPatch.Wave(waves[93], 0, 36864, 105, 1014, 0),
                    511, 108, 63, -1,
                    1600, 2040, 1844, 30720,
                    32752, 1970, 1970, 11264,
                    0, 2880, -1024, 1000, 0, 0,
                    0, 45, 0, 0, 0)
        });
    }

    private static FtPresetBank.Preset bank121Program44(byte[][] waves) {
        return new FtPresetBank.Preset(21, new int[] {84, 96, 108}, new FtSynthPatch[] {
            patch(
                    new FtSynthPatch.Wave(waves[95], 0, 16302080, 78, 1003, 0),
                    new FtSynthPatch.Wave(waves[95], 0, 16302080, 78, 1003, 0),
                    511, 508, 14, -1,
                    4320, 2040, 1960, 28672,
                    32752, 2047, 2047, 0,
                    0, 12800, -1024, 0, 48, 64,
                    0, 100, 0, 180, 0),
            patch(
                    new FtSynthPatch.Wave(waves[96], 0, 12541952, 95, 1004, 0),
                    new FtSynthPatch.Wave(waves[96], 0, 12541952, 95, 1004, 0),
                    511, 508, 15, -1,
                    4320, 2040, 1960, 28672,
                    32752, 2047, 2047, 0,
                    0, 12800, -1024, 0, 85, 304,
                    0, 100, 0, 180, 0),
            patch(
                    new FtSynthPatch.Wave(waves[97], 0, 12070912, 102, 1001, 0),
                    new FtSynthPatch.Wave(waves[97], 0, 12070912, 102, 1001, 0),
                    511, 508, 14, -1,
                    4320, 2040, 1960, 28672,
                    32752, 2047, 2047, 0,
                    0, 12800, -1024, 0, 97, 592,
                    0, 100, 0, 180, 0)
        });
    }

    private static FtPresetBank.Preset bank121Program45(byte[][] waves) {
        return new FtPresetBank.Preset(21, new int[] {80, 108}, new FtSynthPatch[] {
            patch(
                    new FtSynthPatch.Wave(waves[98], 0, 258048, 71, 996, 0),
                    new FtSynthPatch.Wave(waves[98], 0, 258048, 71, 1000, 0),
                    511, 508, 20, -1,
                    32752, 1934, 1934, 0,
                    32752, 2047, 2047, 0,
                    0, 12800, -1024, 0, 28, 64,
                    0, 46, 0, 0, 0),
            patch(
                    new FtSynthPatch.Wave(waves[99], 0, 131072, 83, 1012, 0),
                    new FtSynthPatch.Wave(waves[99], 0, 131072, 83, 1016, 0),
                    511, 508, 16, -1,
                    32752, 1910, 1934, 0,
                    32752, 2024, 2032, 0,
                    0, 11200, -1024, 0, 81, 80,
                    0, 46, 0, 0, 0)
        });
    }

    private static FtPresetBank.Preset bank121Program46(byte[][] waves) {
        return new FtPresetBank.Preset(21, new int[] {76, 80, 88, 108}, new FtSynthPatch[] {
            patch(
                    new FtSynthPatch.Wave(waves[53], 3731456, 4423680, 54, 1001, 0),
                    new FtSynthPatch.Wave(waves[31], 5181440, 5869568, 54, 998, 0),
                    511, 100, 63, -1,
                    32752, 2032, 1980, 0,
                    32752, 1934, 2025, 2048,
                    0, 1120, -1024, 320, 0, 0,
                    0, 46, 0, 0, 0),
            patch(
                    new FtSynthPatch.Wave(waves[54], 352256, 528384, 78, 1019, 0),
                    new FtSynthPatch.Wave(waves[33], 2629632, 2973696, 66, 999, 0),
                    511, 100, 21, -1,
                    32752, 2032, 1985, 0,
                    32752, 1934, 2025, 2048,
                    0, 1120, -1024, 320, 0, 0,
                    0, 46, 0, 0, 0),
            patch(
                    new FtSynthPatch.Wave(waves[55], 0, 81920, 91, 1004, 0),
                    new FtSynthPatch.Wave(waves[34], 1630208, 1802240, 78, 998, 0),
                    511, 120, 29, -1,
                    32752, 2032, 1985, 0,
                    32752, 1934, 2025, 2048,
                    0, 816, -1000, 320, 0, 0,
                    0, 46, 0, 0, 0),
            patch(
                    new FtSynthPatch.Wave(waves[56], 0, 49152, 100, 1013, 0),
                    new FtSynthPatch.Wave(waves[36], 77824, 135168, 98, 1057, 0),
                    511, 168, 60, -1,
                    32752, 2032, 1980, 0,
                    32752, 1934, 2025, 2048,
                    0, 1120, -1024, 320, 0, 0,
                    0, 46, 0, 0, 0)
        });
    }

    private static FtPresetBank.Preset bank121Program47(byte[][] waves) {
        return new FtPresetBank.Preset(21, new int[] {108}, new FtSynthPatch[] {
            patch(
                    new FtSynthPatch.Wave(waves[100], 1925120, 2625536, 66, 1004, 0),
                    new FtSynthPatch.Wave(waves[101], 8351744, 11259904, 66, 1024, 0),
                    511, 0, 63, -1,
                    32752, 2000, 1980, 0,
                    32752, 2010, 2047, 15360,
                    0, 12800, -1000, 0, 0, 0,
                    3, 46, 12, 0, 0)
        });
    }

    private static FtPresetBank.Preset bank121Program48(byte[][] waves) {
        return new FtPresetBank.Preset(21, new int[] {84, 96, 108}, new FtSynthPatch[] {
            patch(
                    new FtSynthPatch.Wave(waves[95], 0, 16302080, 78, 1003, 0),
                    new FtSynthPatch.Wave(waves[95], 0, 16302080, 78, 1003, 0),
                    511, 508, 13, -1,
                    4320, 2040, 1960, 28672,
                    32752, 2047, 2047, 0,
                    0, 12800, -1024, 0, 48, 64,
                    0, 46, 0, 0, 0),
            patch(
                    new FtSynthPatch.Wave(waves[96], 0, 12541952, 95, 1004, 0),
                    new FtSynthPatch.Wave(waves[96], 0, 12541952, 95, 1004, 0),
                    511, 508, 14, -1,
                    4320, 2040, 1960, 28672,
                    32752, 2047, 2047, 0,
                    0, 12800, -1024, 0, 85, 304,
                    0, 46, 0, 0, 0),
            patch(
                    new FtSynthPatch.Wave(waves[97], 0, 12070912, 102, 1001, 0),
                    new FtSynthPatch.Wave(waves[97], 0, 12070912, 102, 1001, 0),
                    511, 508, 13, -1,
                    4320, 2040, 1960, 28672,
                    32752, 2047, 2047, 0,
                    0, 12800, -1024, 0, 97, 592,
                    0, 46, 0, 0, 0)
        });
    }

    private static FtPresetBank.Preset bank121Program49(byte[][] waves) {
        return new FtPresetBank.Preset(21, new int[] {84, 96, 108}, new FtSynthPatch[] {
            patch(
                    new FtSynthPatch.Wave(waves[95], 0, 16302080, 78, 1003, 0),
                    new FtSynthPatch.Wave(waves[95], 0, 16302080, 78, 1003, 0),
                    511, 508, 14, -1,
                    800, 2040, 2012, 28672,
                    32752, 2047, 2047, 0,
                    0, 12800, -1024, 0, 48, 64,
                    0, 46, 0, 0, 0),
            patch(
                    new FtSynthPatch.Wave(waves[96], 0, 12541952, 95, 1004, 0),
                    new FtSynthPatch.Wave(waves[96], 0, 12541952, 95, 1004, 0),
                    511, 508, 13, -1,
                    800, 2040, 2012, 28672,
                    32752, 2047, 2047, 0,
                    0, 12800, -1024, 0, 85, 304,
                    0, 46, 0, 0, 0),
            patch(
                    new FtSynthPatch.Wave(waves[97], 0, 12070912, 102, 1001, 0),
                    new FtSynthPatch.Wave(waves[97], 0, 12070912, 102, 1001, 0),
                    511, 508, 13, -1,
                    800, 2040, 2012, 28672,
                    32752, 2047, 2047, 0,
                    0, 12800, -1024, 0, 97, 592,
                    0, 46, 0, 0, 2)
        });
    }

    private static FtPresetBank.Preset bank121Program50(byte[][] waves) {
        return new FtPresetBank.Preset(21, new int[] {68, 80, 108}, new FtSynthPatch[] {
            patch(
                    new FtSynthPatch.Wave(waves[102], 0, 23994368, 60, 1022, 0),
                    new FtSynthPatch.Wave(waves[9], 4096, 266240, 71, 1012, 0),
                    232, 511, 18, -1,
                    1920, 2040, 2016, 26624,
                    32752, 2047, 2047, 0,
                    0, 6400, -700, 0, 36, 32,
                    0, 46, 0, 0, 0),
            patch(
                    new FtSynthPatch.Wave(waves[103], 0, 23650304, 72, 1029, 0),
                    new FtSynthPatch.Wave(waves[11], 4096, 135168, 83, 1012, 0),
                    232, 511, 15, -1,
                    1920, 2040, 2016, 26624,
                    32752, 2047, 2047, 0,
                    0, 6400, -700, 0, 69, 0,
                    0, 46, 0, 0, 0),
            patch(
                    new FtSynthPatch.Wave(waves[104], 0, 11825152, 84, 1029, 0),
                    new FtSynthPatch.Wave(waves[40], 4096, 69632, 95, 1012, 0),
                    232, 511, 13, -1,
                    1920, 2040, 2016, 26624,
                    32752, 2047, 2047, 0,
                    0, 6400, -700, 0, 0, 0,
                    0, 46, 0, 0, 0)
        });
    }

    private static FtPresetBank.Preset bank121Program51(byte[][] waves) {
        return new FtPresetBank.Preset(21, new int[] {68, 80, 108}, new FtSynthPatch[] {
            patch(
                    new FtSynthPatch.Wave(waves[95], 0, 16302080, 78, 1003, 0),
                    new FtSynthPatch.Wave(waves[9], 4096, 266240, 71, 1014, 0),
                    160, 511, 18, -1,
                    1600, 1952, 2016, 28672,
                    1600, 2030, 2044, 7168,
                    0, 256, -1024, 1080, 36, 128,
                    3, 50, 90, 0, 0),
            patch(
                    new FtSynthPatch.Wave(waves[96], 0, 12541952, 95, 1004, 0),
                    new FtSynthPatch.Wave(waves[11], 4096, 135168, 83, 1014, 0),
                    160, 511, 19, -1,
                    1600, 1952, 2016, 28672,
                    1600, 2030, 2044, 7168,
                    0, 160, -1024, 1080, 69, 272,
                    3, 50, 90, 0, 0),
            patch(
                    new FtSynthPatch.Wave(waves[97], 0, 12070912, 102, 1001, 0),
                    new FtSynthPatch.Wave(waves[40], 4096, 69632, 95, 1014, 0),
                    160, 511, 16, -1,
                    1600, 1952, 2012, 28672,
                    1600, 2030, 2044, 7168,
                    0, 480, -700, 1080, 81, 192,
                    3, 50, 90, 0, 0)
        });
    }

    private static FtPresetBank.Preset bank121Program52(byte[][] waves) {
        return new FtPresetBank.Preset(21, new int[] {68, 108}, new FtSynthPatch[] {
            patch(
                    new FtSynthPatch.Wave(waves[105], 0, 17502208, 70, 1028, 0),
                    new FtSynthPatch.Wave(waves[105], 0, 17502208, 70, 1030, 0),
                    511, 188, 30, -1,
                    3200, 2036, 1976, 27648,
                    32752, 2047, 2047, 0,
                    0, 14400, -1024, 0, 36, 0,
                    0, 46, 0, 0, 0),
            patch(
                    new FtSynthPatch.Wave(waves[106], 0, 8753152, 82, 1028, 0),
                    new FtSynthPatch.Wave(waves[106], 0, 8753152, 82, 1030, 0),
                    511, 108, 30, -1,
                    3200, 2036, 1976, 27648,
                    32752, 2047, 2047, 0,
                    0, 14400, -1024, 0, 69, 256,
                    0, 46, 0, 0, 0)
        });
    }

    private static FtPresetBank.Preset bank121Program53(byte[][] waves) {
        return new FtPresetBank.Preset(21, new int[] {68, 80, 108}, new FtSynthPatch[] {
            patch(
                    new FtSynthPatch.Wave(waves[107], 0, 13271040, 60, 1043, 0),
                    new FtSynthPatch.Wave(waves[108], 0, 6635520, 72, 1046, 0),
                    511, 508, 17, -1,
                    32752, 2020, 1860, 17408,
                    32752, 2047, 2047, 0,
                    0, 11200, -1024, 0, 0, 0,
                    0, 46, 0, 0, 0),
            patch(
                    new FtSynthPatch.Wave(waves[108], 0, 6635520, 72, 1044, 0),
                    new FtSynthPatch.Wave(waves[107], 0, 13271040, 60, 1045, 0),
                    511, 508, 17, -1,
                    32752, 2020, 1860, 17408,
                    32752, 2047, 2047, 0,
                    0, 11200, -1024, 0, 0, 0,
                    0, 46, 0, 0, 0),
            patch(
                    new FtSynthPatch.Wave(waves[109], 0, 2633728, 88, 1044, 0),
                    new FtSynthPatch.Wave(waves[109], 0, 2633728, 88, 1046, 0),
                    511, 508, 16, -1,
                    32752, 2020, 1860, 20480,
                    32752, 2047, 2047, 0,
                    0, 11200, -1024, 0, 0, 0,
                    0, 46, 0, 0, 0)
        });
    }

    private static FtPresetBank.Preset bank121Program54(byte[][] waves) {
        return new FtPresetBank.Preset(21, new int[] {80, 108}, new FtSynthPatch[] {
            patch(
                    new FtSynthPatch.Wave(waves[105], 0, 17502208, 70, 1028, 0),
                    new FtSynthPatch.Wave(waves[9], 4096, 266240, 71, 1012, 0),
                    511, 108, 21, -1,
                    1280, 1960, 1990, 25600,
                    32752, 2047, 2047, 0,
                    0, 12800, -1024, 0, 0, 0,
                    0, 46, 0, 0, 0),
            patch(
                    new FtSynthPatch.Wave(waves[106], 0, 8753152, 82, 1028, 0),
                    new FtSynthPatch.Wave(waves[11], 4096, 135168, 83, 1012, 0),
                    511, 108, 23, -1,
                    1280, 1960, 1990, 25600,
                    32752, 2047, 2047, 0,
                    0, 12800, -1024, 0, 0, 0,
                    0, 46, 0, 0, 0)
        });
    }

    private static FtPresetBank.Preset bank121Program55(byte[][] waves) {
        return new FtPresetBank.Preset(21, new int[] {108}, new FtSynthPatch[] {
            patch(
                    new FtSynthPatch.Wave(waves[110], 29335552, 29360128, 78, 995, 0),
                    new FtSynthPatch.Wave(waves[110], 29335552, 29360128, 78, 1000, 0),
                    511, 100, 60, -1,
                    32752, 2047, 2000, 0,
                    32752, 2020, 2047, 0,
                    0, 7280, -1024, 800, 48, 16,
                    0, 46, 0, 0, 0)
        });
    }

    private static FtPresetBank.Preset bank121Program56(byte[][] waves) {
        return new FtPresetBank.Preset(21, new int[] {56, 68, 76, 84, 92, 108}, new FtSynthPatch[] {
            patch(
                    new FtSynthPatch.Wave(waves[111], 0, 684032, 55, 1048, 0),
                    new FtSynthPatch.Wave(waves[112], 0, 335872, 67, 1029, 0),
                    511, 508, 21, -1,
                    19200, 2030, 1680, 24576,
                    4800, 2021, 2023, 15360,
                    0, 2400, -1024, 520, 36, 0,
                    0, 46, 0, 20, 5),
            patch(
                    new FtSynthPatch.Wave(waves[112], 0, 335872, 67, 1029, 0),
                    new FtSynthPatch.Wave(waves[111], 0, 684032, 55, 1048, 0),
                    511, 508, 27, -1,
                    19200, 2030, 1680, 24576,
                    4800, 2021, 2023, 15360,
                    0, 3200, -1009, 520, 57, 144,
                    0, 46, 0, 20, 5),
            patch(
                    new FtSynthPatch.Wave(waves[113], 0, 163840, 79, 1004, 0),
                    new FtSynthPatch.Wave(waves[112], 0, 335872, 67, 1029, 0),
                    511, 508, 21, -1,
                    19200, 2030, 1680, 24576,
                    3200, 2021, 2023, 15360,
                    0, 6384, -1024, 520, 69, 1008,
                    0, 46, 0, 20, 5),
            patch(
                    new FtSynthPatch.Wave(waves[114], 0, 77824, 92, 1010, 0),
                    new FtSynthPatch.Wave(waves[113], 0, 163840, 79, 1004, 0),
                    511, 508, 20, -1,
                    9600, 2030, 1680, 24576,
                    2240, 2021, 2023, 15360,
                    0, 6032, -1024, 520, 77, 0,
                    0, 46, 0, 20, 5),
            patch(
                    new FtSynthPatch.Wave(waves[115], 0, 57344, 98, 1053, 0),
                    new FtSynthPatch.Wave(waves[114], 0, 77824, 92, 1010, 0),
                    511, 508, 25, -1,
                    11200, 2030, 1680, 24576,
                    3200, 2021, 2023, 15360,
                    0, 4960, -1448, 520, 85, 496,
                    0, 46, 0, 20, 5),
            patch(
                    new FtSynthPatch.Wave(waves[116], 0, 36864, 105, 1014, 0),
                    new FtSynthPatch.Wave(waves[115], 0, 57344, 98, 1053, 0),
                    511, 508, 16, -1,
                    11200, 2030, 1680, 24576,
                    3200, 2021, 2023, 15360,
                    0, 6400, -1024, 520, 93, 784,
                    0, 46, 0, 20, 5)
        });
    }

    private static FtPresetBank.Preset bank121Program57(byte[][] waves) {
        return new FtPresetBank.Preset(21, new int[] {56, 68, 76, 92, 108}, new FtSynthPatch[] {
            patch(
                    new FtSynthPatch.Wave(waves[111], 0, 684032, 55, 1048, 0),
                    new FtSynthPatch.Wave(waves[112], 0, 335872, 67, 1029, 0),
                    511, 508, 31, -1,
                    16000, 2040, 1680, 28672,
                    1600, 2028, 2028, 31744,
                    0, 320, -1024, 320, 34, 0,
                    0, 40, 0, 25, 4),
            patch(
                    new FtSynthPatch.Wave(waves[112], 0, 335872, 67, 1029, 0),
                    new FtSynthPatch.Wave(waves[113], 0, 163840, 79, 1004, 0),
                    511, 508, 30, -1,
                    4800, 2040, 1680, 28672,
                    1600, 2028, 2028, 31744,
                    0, 1600, -1024, 320, 57, 112,
                    0, 40, 0, 25, 4),
            patch(
                    new FtSynthPatch.Wave(waves[113], 0, 163840, 79, 1004, 0),
                    new FtSynthPatch.Wave(waves[112], 0, 335872, 67, 1029, 0),
                    511, 508, 30, -1,
                    16000, 2040, 1680, 28672,
                    2400, 2028, 2028, 31744,
                    0, 816, -1024, 320, 69, 160,
                    0, 40, 0, 25, 4),
            patch(
                    new FtSynthPatch.Wave(waves[114], 0, 77824, 92, 1010, 0),
                    new FtSynthPatch.Wave(waves[113], 0, 163840, 79, 1004, 0),
                    511, 508, 19, -1,
                    9600, 2040, 1680, 28672,
                    2400, 2028, 2028, 31744,
                    0, 2400, -1024, 400, 0, 0,
                    0, 40, 0, 25, 4),
            patch(
                    new FtSynthPatch.Wave(waves[116], 0, 36864, 105, 1014, 0),
                    new FtSynthPatch.Wave(waves[115], 0, 57344, 98, 1053, 0),
                    511, 508, 16, -1,
                    4800, 2040, 1680, 28672,
                    4800, 2028, 2028, 31744,
                    0, 816, -1024, 480, 0, 0,
                    0, 40, 0, 25, 4)
        });
    }

    private static FtPresetBank.Preset bank121Program58(byte[][] waves) {
        return new FtPresetBank.Preset(21, new int[] {56, 68, 76, 92, 108}, new FtSynthPatch[] {
            patch(
                    new FtSynthPatch.Wave(waves[111], 0, 684032, 55, 1048, 0),
                    new FtSynthPatch.Wave(waves[112], 0, 335872, 67, 1033, 0),
                    511, 508, 27, -1,
                    16000, 2040, 1680, 28672,
                    1600, 2028, 2028, 31744,
                    0, 1600, -700, 320, 29, 128,
                    0, 30, 0, 32, 5),
            patch(
                    new FtSynthPatch.Wave(waves[112], 0, 335872, 67, 1029, 0),
                    new FtSynthPatch.Wave(waves[113], 0, 163840, 79, 1008, 0),
                    511, 508, 19, -1,
                    4800, 2040, 1680, 28672,
                    1600, 2028, 2028, 31744,
                    0, 1280, -700, 320, 0, 0,
                    0, 30, 0, 32, 5),
            patch(
                    new FtSynthPatch.Wave(waves[113], 0, 163840, 79, 1004, 0),
                    new FtSynthPatch.Wave(waves[112], 0, 335872, 67, 1033, 0),
                    511, 508, 23, -1,
                    16000, 2040, 1680, 28672,
                    2400, 2028, 2028, 31744,
                    0, 816, -700, 320, 0, 0,
                    0, 30, 0, 32, 5),
            patch(
                    new FtSynthPatch.Wave(waves[114], 0, 77824, 92, 1010, 0),
                    new FtSynthPatch.Wave(waves[113], 0, 163840, 79, 1008, 0),
                    511, 508, 19, -1,
                    9600, 2040, 1680, 28672,
                    2400, 2028, 2028, 31744,
                    0, 1600, -700, 400, 0, 0,
                    0, 30, 0, 32, 5),
            patch(
                    new FtSynthPatch.Wave(waves[116], 0, 36864, 105, 1014, 0),
                    new FtSynthPatch.Wave(waves[115], 0, 57344, 98, 1057, 0),
                    511, 508, 16, -1,
                    4800, 2040, 1680, 28672,
                    4800, 2028, 2028, 31744,
                    0, 160, -700, 480, 0, 0,
                    0, 30, 0, 32, 5)
        });
    }

    private static FtPresetBank.Preset bank121Program59(byte[][] waves) {
        return new FtPresetBank.Preset(21, new int[] {76, 108}, new FtSynthPatch[] {
            patch(
                    new FtSynthPatch.Wave(waves[117], 606208, 692224, 90, 995, 0),
                    new FtSynthPatch.Wave(waves[118], 118784, 159744, 103, 1004, 0),
                    511, 188, 29, -1,
                    32752, 2036, 1228, 18432,
                    3200, 2005, 2005, 2048,
                    0, 16384, -700, 324, 36, 80,
                    0, 40, 0, 32, 5),
            patch(
                    new FtSynthPatch.Wave(waves[118], 118784, 159744, 103, 1004, 0),
                    new FtSynthPatch.Wave(waves[117], 606208, 692224, 90, 995, 0),
                    511, 508, 21, -1,
                    32752, 2036, 1228, 18432,
                    3200, 2005, 2005, 2048,
                    0, 16384, -700, 324, 77, 256,
                    0, 40, 0, 32, 5)
        });
    }

    private static FtPresetBank.Preset bank121Program60(byte[][] waves) {
        return new FtPresetBank.Preset(21, new int[] {72, 80, 108}, new FtSynthPatch[] {
            patch(
                    new FtSynthPatch.Wave(waves[119], 6123520, 6488064, 65, 995, 0),
                    new FtSynthPatch.Wave(waves[120], 4530176, 4710400, 78, 1047, 0),
                    511, 508, 21, -1,
                    32752, 1952, 1880, 27648,
                    32752, 2047, 2047, 31744,
                    0, 6400, -700, 0, 0, 0,
                    0, 40, 0, 0, 0),
            patch(
                    new FtSynthPatch.Wave(waves[121], 2187264, 2301952, 86, 1053, 0),
                    new FtSynthPatch.Wave(waves[122], 880640, 921600, 103, 1008, 0),
                    511, 324, 21, -1,
                    32752, 1952, 1880, 27648,
                    32752, 2047, 2047, 31744,
                    0, 4432, -700, 0, 0, 0,
                    0, 40, 0, 0, 0),
            patch(
                    new FtSynthPatch.Wave(waves[122], 880640, 921600, 103, 1004, 0),
                    new FtSynthPatch.Wave(waves[121], 2187264, 2301952, 86, 1057, 0),
                    511, 324, 21, -1,
                    32752, 1952, 1880, 27648,
                    32752, 2047, 2047, 31744,
                    0, 6400, -1000, 0, 81, 112,
                    0, 40, 0, 0, 0)
        });
    }

    private static FtPresetBank.Preset bank121Program61(byte[][] waves) {
        return new FtPresetBank.Preset(21, new int[] {64, 80, 108}, new FtSynthPatch[] {
            patch(
                    new FtSynthPatch.Wave(waves[102], 0, 23994368, 60, 1022, 0),
                    new FtSynthPatch.Wave(waves[102], 0, 23994368, 60, 1023, 0),
                    511, 508, 20, -1,
                    16000, 2000, 1793, 25600,
                    3200, 2000, 2000, 10240,
                    0, 8688, -1000, 400, 36, 32,
                    0, 46, 0, 0, 0),
            patch(
                    new FtSynthPatch.Wave(waves[103], 0, 23650304, 72, 1029, 0),
                    new FtSynthPatch.Wave(waves[103], 0, 23650304, 72, 1030, 0),
                    511, 508, 21, -1,
                    16000, 2000, 1793, 25600,
                    3200, 2000, 2000, 10240,
                    0, 8688, -1000, 400, 0, 0,
                    0, 46, 0, 0, 0),
            patch(
                    new FtSynthPatch.Wave(waves[104], 0, 11825152, 84, 1029, 0),
                    new FtSynthPatch.Wave(waves[104], 0, 11825152, 84, 1030, 0),
                    511, 508, 20, -1,
                    16000, 2000, 1793, 25600,
                    3200, 2000, 2000, 10240,
                    0, 6400, -800, 400, 0, 0,
                    0, 46, 0, 0, 0)
        });
    }

    private static FtPresetBank.Preset bank121Program62(byte[][] waves) {
        return new FtPresetBank.Preset(21, new int[] {64, 80, 108}, new FtSynthPatch[] {
            patch(
                    new FtSynthPatch.Wave(waves[102], 0, 23994368, 60, 1022, 0),
                    new FtSynthPatch.Wave(waves[89], 0, 200704, 76, 1041, 0),
                    511, 344, 19, -1,
                    32752, 1680, 1600, 28672,
                    4800, 2036, 2036, 5120,
                    0, 1920, -1000, 880, 36, 96,
                    0, 46, 0, 0, 3),
            patch(
                    new FtSynthPatch.Wave(waves[103], 0, 23650304, 72, 1029, 0),
                    new FtSynthPatch.Wave(waves[89], 0, 200704, 76, 1041, 0),
                    511, 228, 24, -1,
                    16000, 1680, 1600, 28672,
                    4800, 2036, 2036, 5120,
                    0, 1600, -1000, 880, 65, 224,
                    0, 46, 0, 0, 3),
            patch(
                    new FtSynthPatch.Wave(waves[104], 0, 11825152, 84, 1029, 0),
                    new FtSynthPatch.Wave(waves[123], 0, 36864, 105, 1021, 0),
                    511, 228, 25, -1,
                    16000, 1680, 1600, 28672,
                    4800, 2036, 2036, 10240,
                    0, 1600, -1000, 880, 81, 256,
                    0, 46, 0, 0, 3)
        });
    }

    private static FtPresetBank.Preset bank121Program63(byte[][] waves) {
        return new FtPresetBank.Preset(21, new int[] {64, 80, 108}, new FtSynthPatch[] {
            patch(
                    new FtSynthPatch.Wave(waves[102], 0, 23994368, 60, 1022, 0),
                    new FtSynthPatch.Wave(waves[124], 0, 77824, 92, 1016, 0),
                    511, 76, 28, -1,
                    8000, 1588, 1793, 28672,
                    1600, 1970, 1970, 5120,
                    0, 320, -749, 440, 36, 0,
                    0, 25, 5, 0, 3),
            patch(
                    new FtSynthPatch.Wave(waves[103], 0, 23650304, 72, 1029, 0),
                    new FtSynthPatch.Wave(waves[124], 0, 77824, 92, 1017, 0),
                    511, 76, 36, -1,
                    8000, 1588, 1793, 28672,
                    1600, 1970, 1970, 5120,
                    0, 320, -749, 440, 0, 0,
                    0, 25, 5, 0, 3),
            patch(
                    new FtSynthPatch.Wave(waves[104], 0, 11825152, 84, 1029, 0),
                    new FtSynthPatch.Wave(waves[125], 0, 36864, 105, 1021, 0),
                    511, 76, 31, -1,
                    8000, 1588, 1793, 28672,
                    1600, 1970, 1970, 5120,
                    0, 320, -749, 440, 81, 48,
                    0, 25, 5, 0, 3)
        });
    }

    private static FtPresetBank.Preset bank121Program64(byte[][] waves) {
        return new FtPresetBank.Preset(21, new int[] {68, 76, 88, 108}, new FtSynthPatch[] {
            patch(
                    new FtSynthPatch.Wave(waves[126], 0, 339968, 67, 1041, 0),
                    new FtSynthPatch.Wave(waves[127], 0, 163840, 79, 1004, 0),
                    511, 508, 24, -1,
                    6400, 2015, 1408, 18432,
                    32752, 1980, 1980, 13312,
                    0, 3680, -1024, 324, 36, 48,
                    0, 42, 0, 80, 6),
            patch(
                    new FtSynthPatch.Wave(waves[127], 0, 163840, 79, 1004, 0),
                    new FtSynthPatch.Wave(waves[126], 0, 339968, 67, 1041, 0),
                    511, 508, 23, -1,
                    6400, 2015, 1408, 18432,
                    32752, 1980, 1980, 13312,
                    0, 2944, -1024, 400, 0, 0,
                    0, 42, 0, 80, 6),
            patch(
                    new FtSynthPatch.Wave(waves[128], 0, 81920, 91, 1004, 0),
                    new FtSynthPatch.Wave(waves[127], 0, 163840, 79, 1004, 0),
                    511, 508, 23, -1,
                    6400, 2015, 1408, 18432,
                    32752, 1980, 1980, 13312,
                    0, 3200, -1024, 400, 77, 320,
                    0, 42, 0, 80, 6),
            patch(
                    new FtSynthPatch.Wave(waves[129], 0, 36864, 105, 1014, 0),
                    new FtSynthPatch.Wave(waves[128], 0, 81920, 91, 1004, 0),
                    511, 508, 18, -1,
                    4800, 2015, 1408, 18432,
                    32752, 1980, 1980, 13312,
                    0, 2944, -1024, 400, 89, 272,
                    0, 42, 0, 80, 6)
        });
    }

    private static FtPresetBank.Preset bank121Program65(byte[][] waves) {
        return new FtPresetBank.Preset(21, new int[] {68, 76, 88, 108}, new FtSynthPatch[] {
            patch(
                    new FtSynthPatch.Wave(waves[126], 0, 339968, 67, 1041, 0),
                    new FtSynthPatch.Wave(waves[126], 0, 339968, 67, 1041, 0),
                    511, 508, 19, -1,
                    8000, 2030, 1100, 20480,
                    32752, 2015, 2015, 6144,
                    0, 6032, -1024, 600, 36, 208,
                    0, 42, 0, 70, 5),
            patch(
                    new FtSynthPatch.Wave(waves[127], 0, 163840, 79, 1004, 0),
                    new FtSynthPatch.Wave(waves[127], 0, 163840, 79, 1004, 0),
                    511, 508, 18, -1,
                    8000, 2030, 1100, 20480,
                    32752, 2015, 2015, 6144,
                    0, 5856, -1024, 324, 68, 384,
                    0, 42, 0, 70, 5),
            patch(
                    new FtSynthPatch.Wave(waves[128], 0, 81920, 91, 1004, 0),
                    new FtSynthPatch.Wave(waves[128], 0, 81920, 91, 1004, 0),
                    511, 508, 17, -1,
                    8000, 2030, 1100, 20480,
                    32752, 2015, 2015, 20480,
                    0, 6384, -1024, 400, 77, 256,
                    0, 42, 0, 70, 5),
            patch(
                    new FtSynthPatch.Wave(waves[129], 0, 36864, 105, 1014, 0),
                    new FtSynthPatch.Wave(waves[123], 0, 36864, 105, 1014, 0),
                    511, 508, 21, -1,
                    8000, 2030, 1100, 20480,
                    32752, 2015, 2015, 14336,
                    0, 4800, -1024, 920, 89, 480,
                    0, 42, 0, 70, 5)
        });
    }

    private static FtPresetBank.Preset bank121Program66(byte[][] waves) {
        return new FtPresetBank.Preset(21, new int[] {68, 76, 88, 108}, new FtSynthPatch[] {
            patch(
                    new FtSynthPatch.Wave(waves[126], 0, 339968, 67, 1041, 0),
                    new FtSynthPatch.Wave(waves[126], 0, 339968, 67, 1041, 0),
                    511, 508, 22, -1,
                    16000, 1880, 1100, 25600,
                    32752, 1920, 1920, 6144,
                    0, 9600, -1024, 400, 36, 32,
                    0, 45, 0, 60, 6),
            patch(
                    new FtSynthPatch.Wave(waves[127], 0, 163840, 79, 1004, 0),
                    new FtSynthPatch.Wave(waves[127], 0, 163840, 79, 1004, 0),
                    511, 508, 19, -1,
                    16000, 1880, 1100, 25600,
                    32752, 1920, 1920, 6144,
                    0, 8688, -1024, 400, 69, 944,
                    0, 45, 0, 60, 6),
            patch(
                    new FtSynthPatch.Wave(waves[128], 0, 81920, 91, 1004, 0),
                    new FtSynthPatch.Wave(waves[127], 0, 163840, 79, 1004, 0),
                    424, 511, 25, -1,
                    11200, 1880, 1100, 25600,
                    32752, 1920, 1920, 6144,
                    0, 6400, -1000, 480, 77, 480,
                    0, 45, 0, 60, 6),
            patch(
                    new FtSynthPatch.Wave(waves[129], 0, 36864, 105, 1014, 0),
                    new FtSynthPatch.Wave(waves[123], 0, 36864, 105, 1014, 0),
                    511, 508, 17, -1,
                    16000, 1880, 1100, 25600,
                    32752, 1920, 1920, 6144,
                    0, 9600, -1024, 400, 89, 208,
                    0, 45, 0, 60, 6)
        });
    }

    private static FtPresetBank.Preset bank121Program67(byte[][] waves) {
        return new FtPresetBank.Preset(21, new int[] {60, 76, 88, 108}, new FtSynthPatch[] {
            patch(
                    new FtSynthPatch.Wave(waves[126], 0, 339968, 67, 1041, 0),
                    new FtSynthPatch.Wave(waves[126], 0, 339968, 67, 1041, 0),
                    511, 508, 19, -1,
                    11200, 2036, 1100, 28672,
                    32752, 2016, 2016, 10240,
                    0, 6384, -800, 800, 24, 64,
                    0, 42, 0, 65, 6),
            patch(
                    new FtSynthPatch.Wave(waves[127], 0, 163840, 79, 1004, 0),
                    new FtSynthPatch.Wave(waves[127], 0, 163840, 79, 1004, 0),
                    511, 508, 15, -1,
                    10880, 2036, 1100, 28672,
                    32752, 2016, 2016, 10240,
                    0, 5120, -800, 800, 61, 496,
                    0, 42, 0, 65, 6),
            patch(
                    new FtSynthPatch.Wave(waves[128], 0, 81920, 91, 1004, 0),
                    new FtSynthPatch.Wave(waves[128], 0, 81920, 91, 1004, 0),
                    511, 508, 16, -1,
                    9600, 2036, 1100, 28672,
                    32752, 2016, 2016, 10240,
                    0, 7280, -800, 800, 77, 816,
                    0, 42, 0, 65, 6),
            patch(
                    new FtSynthPatch.Wave(waves[129], 0, 36864, 105, 1014, 0),
                    new FtSynthPatch.Wave(waves[123], 0, 36864, 105, 1014, 0),
                    511, 508, 18, -1,
                    11200, 2036, 1100, 28672,
                    32752, 2016, 2016, 10240,
                    0, 5440, -800, 1000, 89, 224,
                    0, 42, 0, 65, 6)
        });
    }

    private static FtPresetBank.Preset bank121Program68(byte[][] waves) {
        return new FtPresetBank.Preset(21, new int[] {64, 76, 88, 108}, new FtSynthPatch[] {
            patch(
                    new FtSynthPatch.Wave(waves[130], 0, 696320, 54, 1006, 0),
                    new FtSynthPatch.Wave(waves[131], 0, 339968, 67, 1041, 0),
                    511, 260, 31, -1,
                    8000, 2030, 1228, 24576,
                    32752, 2047, 2047, 0,
                    0, 8000, -700, 100, 36, 96,
                    0, 46, 0, 0, 6),
            patch(
                    new FtSynthPatch.Wave(waves[131], 0, 339968, 67, 1041, 0),
                    new FtSynthPatch.Wave(waves[130], 0, 696320, 54, 1006, 0),
                    511, 260, 31, -1,
                    8000, 2030, 1228, 24576,
                    32752, 2047, 2047, 0,
                    0, 7200, -800, 100, 65, 48,
                    0, 46, 0, 0, 0),
            patch(
                    new FtSynthPatch.Wave(waves[132], 0, 77824, 92, 1010, 0),
                    new FtSynthPatch.Wave(waves[131], 0, 339968, 67, 1041, 0),
                    511, 324, 23, -1,
                    6400, 2030, 1228, 24576,
                    32752, 2047, 2047, 0,
                    0, 6400, -800, 100, 77, 192,
                    0, 46, 0, 0, 0),
            patch(
                    new FtSynthPatch.Wave(waves[133], 0, 36864, 105, 1014, 0),
                    new FtSynthPatch.Wave(waves[132], 0, 77824, 92, 1010, 0),
                    511, 260, 22, -1,
                    6400, 2030, 1228, 26624,
                    4800, 2047, 2047, 31744,
                    0, 8688, -800, 0, 89, 192,
                    0, 46, 0, 0, 0)
        });
    }

    private static FtPresetBank.Preset bank121Program69(byte[][] waves) {
        return new FtPresetBank.Preset(21, new int[] {60, 76, 84, 108}, new FtSynthPatch[] {
            patch(
                    new FtSynthPatch.Wave(waves[131], 0, 339968, 67, 1041, 0),
                    new FtSynthPatch.Wave(waves[134], 0, 163840, 79, 1004, 0),
                    511, 56, 31, -1,
                    6400, 2044, 1100, 20480,
                    32752, 2047, 2047, 31744,
                    0, 1600, -1000, 520, 36, 48,
                    0, 40, 0, 40, 7),
            patch(
                    new FtSynthPatch.Wave(waves[134], 0, 163840, 79, 1004, 0),
                    new FtSynthPatch.Wave(waves[131], 0, 339968, 67, 1041, 0),
                    511, 100, 31, -1,
                    10880, 2044, 1100, 20480,
                    32752, 2047, 2047, 31744,
                    0, 2400, -1000, 400, 61, 192,
                    0, 40, 0, 40, 7),
            patch(
                    new FtSynthPatch.Wave(waves[132], 0, 77824, 92, 1010, 0),
                    new FtSynthPatch.Wave(waves[134], 0, 163840, 79, 1004, 0),
                    511, 508, 19, -1,
                    9600, 2044, 1100, 20480,
                    32752, 2047, 2047, 31744,
                    0, 1280, -1000, 400, 77, 384,
                    0, 40, 0, 40, 7),
            patch(
                    new FtSynthPatch.Wave(waves[133], 0, 36864, 105, 1014, 0),
                    new FtSynthPatch.Wave(waves[132], 0, 77824, 92, 1010, 0),
                    511, 56, 30, -1,
                    5120, 2044, 1100, 20480,
                    32752, 2047, 2047, 31744,
                    0, 1280, -1000, 400, 85, 224,
                    0, 40, 0, 40, 7)
        });
    }

    private static FtPresetBank.Preset bank121Program70(byte[][] waves) {
        return new FtPresetBank.Preset(21, new int[] {56, 64, 84, 108}, new FtSynthPatch[] {
            patch(
                    new FtSynthPatch.Wave(waves[126], 0, 339968, 67, 1041, 0),
                    new FtSynthPatch.Wave(waves[126], 0, 339968, 67, 1041, 0),
                    511, 508, 26, -1,
                    4800, 2040, 1100, 20480,
                    32752, 2047, 2047, 2048,
                    0, 6032, -800, 0, 36, 144,
                    0, 46, 0, 32, 2),
            patch(
                    new FtSynthPatch.Wave(waves[127], 0, 163840, 79, 1004, 0),
                    new FtSynthPatch.Wave(waves[127], 0, 163840, 79, 1004, 0),
                    511, 508, 22, -1,
                    4800, 2047, 1100, 20480,
                    32752, 2047, 2047, 2048,
                    0, 4160, -1000, 0, 57, 48,
                    0, 46, 0, 32, 2),
            patch(
                    new FtSynthPatch.Wave(waves[128], 0, 81920, 91, 1004, 0),
                    new FtSynthPatch.Wave(waves[128], 0, 81920, 91, 1004, 0),
                    511, 508, 17, -1,
                    4800, 2047, 1100, 20480,
                    32752, 2047, 2047, 2048,
                    0, 5120, -800, 0, 65, 128,
                    0, 46, 0, 32, 2),
            patch(
                    new FtSynthPatch.Wave(waves[129], 0, 36864, 105, 1014, 0),
                    new FtSynthPatch.Wave(waves[129], 0, 36864, 105, 1014, 0),
                    511, 508, 16, -1,
                    4800, 2047, 1100, 20480,
                    32752, 2047, 2047, 2048,
                    0, 5120, -800, 0, 85, 112,
                    0, 46, 0, 32, 2)
        });
    }

    private static FtPresetBank.Preset bank121Program71(byte[][] waves) {
        return new FtPresetBank.Preset(21, new int[] {56, 68, 76, 88, 108}, new FtSynthPatch[] {
            patch(
                    new FtSynthPatch.Wave(waves[130], 0, 696320, 54, 1006, 0),
                    new FtSynthPatch.Wave(waves[131], 0, 339968, 67, 1041, 0),
                    511, 508, 30, -1,
                    6400, 1990, 1408, 29696,
                    32752, 2000, 2000, 19456,
                    0, 1920, -700, 640, 36, 32,
                    0, 40, 0, 0, 0),
            patch(
                    new FtSynthPatch.Wave(waves[131], 0, 339968, 67, 1041, 0),
                    new FtSynthPatch.Wave(waves[134], 0, 163840, 79, 1004, 0),
                    511, 508, 25, -1,
                    6400, 1990, 1408, 29696,
                    32752, 2000, 2000, 19456,
                    0, 1600, -700, 640, 57, 80,
                    0, 40, 0, 0, 0),
            patch(
                    new FtSynthPatch.Wave(waves[134], 0, 163840, 79, 1004, 0),
                    new FtSynthPatch.Wave(waves[131], 0, 339968, 67, 1041, 0),
                    511, 508, 22, -1,
                    6400, 1990, 1408, 29696,
                    32752, 2000, 2000, 19456,
                    0, 1600, -700, 640, 69, 64,
                    0, 40, 0, 0, 0),
            patch(
                    new FtSynthPatch.Wave(waves[132], 0, 77824, 92, 1010, 0),
                    new FtSynthPatch.Wave(waves[131], 0, 339968, 67, 1041, 0),
                    511, 508, 20, -1,
                    6400, 1990, 1408, 29696,
                    32752, 2000, 2000, 19456,
                    0, 1600, -700, 640, 77, 320,
                    0, 40, 0, 0, 0),
            patch(
                    new FtSynthPatch.Wave(waves[133], 0, 36864, 105, 1014, 0),
                    new FtSynthPatch.Wave(waves[132], 0, 77824, 92, 1010, 0),
                    511, 508, 20, -1,
                    6400, 1990, 1408, 29696,
                    32752, 2000, 2000, 19456,
                    0, 960, -700, 640, 0, 0,
                    0, 40, 0, 0, 0)
        });
    }

    private static FtPresetBank.Preset bank121Program72(byte[][] waves) {
        return new FtPresetBank.Preset(21, new int[] {56, 68, 76, 88, 108}, new FtSynthPatch[] {
            patch(
                    new FtSynthPatch.Wave(waves[130], 0, 696320, 54, 1006, 0),
                    new FtSynthPatch.Wave(waves[130], 0, 696320, 54, 1006, 0),
                    511, 0, 33, -1,
                    3200, 1316, 1408, 28672,
                    3200, 1860, 2047, 16384,
                    0, 800, -1024, 400, 0, 0,
                    0, 42, 0, 65, 6),
            patch(
                    new FtSynthPatch.Wave(waves[131], 0, 339968, 67, 1041, 0),
                    new FtSynthPatch.Wave(waves[131], 0, 339968, 67, 1041, 0),
                    511, 108, 26, -1,
                    5120, 1316, 1408, 28672,
                    3200, 1860, 2047, 16384,
                    0, 1120, -1024, 360, 0, 0,
                    0, 42, 0, 65, 6),
            patch(
                    new FtSynthPatch.Wave(waves[134], 0, 163840, 79, 1004, 0),
                    new FtSynthPatch.Wave(waves[134], 0, 163840, 79, 1004, 0),
                    511, 108, 34, -1,
                    5120, 1316, 1408, 28672,
                    3200, 1860, 2047, 18432,
                    0, 800, -1024, 240, 0, 0,
                    0, 42, 0, 65, 6),
            patch(
                    new FtSynthPatch.Wave(waves[132], 0, 77824, 92, 1010, 0),
                    new FtSynthPatch.Wave(waves[132], 0, 77824, 92, 1010, 0),
                    511, 168, 19, -1,
                    5120, 1316, 1408, 28672,
                    3200, 1860, 2047, 20480,
                    0, 1600, -1024, 280, 0, 0,
                    0, 42, 0, 65, 6),
            patch(
                    new FtSynthPatch.Wave(waves[133], 0, 36864, 105, 1014, 0),
                    new FtSynthPatch.Wave(waves[133], 0, 36864, 105, 1014, 0),
                    511, 108, 13, -1,
                    5120, 1316, 1408, 31744,
                    3200, 1860, 2047, 31744,
                    0, 1280, -1024, 480, 0, 0,
                    0, 42, 0, 65, 6)
        });
    }

    private static FtPresetBank.Preset bank121Program73(byte[][] waves) {
        return new FtPresetBank.Preset(21, new int[] {56, 68, 76, 88, 108}, new FtSynthPatch[] {
            patch(
                    new FtSynthPatch.Wave(waves[130], 0, 696320, 54, 1006, 0),
                    new FtSynthPatch.Wave(waves[131], 0, 339968, 67, 1041, 0),
                    511, 228, 38, -1,
                    4480, 1960, 1408, 24576,
                    32752, 1990, 1990, 12288,
                    0, 2400, -1000, 720, 24, 64,
                    0, 40, 0, 100, 6),
            patch(
                    new FtSynthPatch.Wave(waves[131], 0, 339968, 67, 1041, 0),
                    new FtSynthPatch.Wave(waves[134], 0, 163840, 79, 1004, 0),
                    511, 228, 34, -1,
                    4480, 1960, 1408, 24576,
                    32752, 1990, 1990, 12288,
                    0, 2400, -1000, 720, 57, 48,
                    0, 40, 0, 100, 6),
            patch(
                    new FtSynthPatch.Wave(waves[134], 0, 163840, 79, 1004, 0),
                    new FtSynthPatch.Wave(waves[132], 0, 77824, 92, 1010, 0),
                    511, 168, 34, -1,
                    4480, 1960, 1408, 24576,
                    32752, 1990, 1990, 12288,
                    0, 1120, -1000, 720, 0, 0,
                    0, 40, 0, 100, 6),
            patch(
                    new FtSynthPatch.Wave(waves[132], 0, 77824, 92, 1010, 0),
                    new FtSynthPatch.Wave(waves[133], 0, 36864, 105, 1014, 0),
                    511, 228, 31, -1,
                    2720, 1960, 1408, 24576,
                    32752, 1990, 1990, 12288,
                    0, 1280, -1000, 600, 0, 0,
                    0, 40, 0, 100, 6),
            patch(
                    new FtSynthPatch.Wave(waves[133], 0, 36864, 105, 1014, 0),
                    new FtSynthPatch.Wave(waves[132], 0, 77824, 92, 1010, 0),
                    511, 228, 30, -1,
                    2720, 1960, 1408, 24576,
                    32752, 1990, 1990, 12288,
                    0, 2400, -1000, 720, 0, 0,
                    0, 40, 0, 100, 6)
        });
    }

    private static FtPresetBank.Preset bank121Program74(byte[][] waves) {
        return new FtPresetBank.Preset(21, new int[] {56, 68, 76, 88, 96, 108}, new FtSynthPatch[] {
            patch(
                    new FtSynthPatch.Wave(waves[130], 0, 696320, 54, 1006, 0),
                    new FtSynthPatch.Wave(waves[131], 0, 339968, 67, 1041, 0),
                    511, 260, 23, -1,
                    6400, 1864, 1228, 28672,
                    9600, 2020, 2020, 10240,
                    0, 1280, -1448, 360, 24, 16,
                    0, 40, 0, 0, 0),
            patch(
                    new FtSynthPatch.Wave(waves[131], 0, 339968, 67, 1041, 0),
                    new FtSynthPatch.Wave(waves[131], 0, 339968, 67, 1041, 0),
                    511, 260, 23, -1,
                    5120, 1864, 1228, 28672,
                    22528, 2020, 2020, 10240,
                    0, 0, -1448, 360, 57, 32,
                    0, 40, 0, 0, 0),
            patch(
                    new FtSynthPatch.Wave(waves[134], 0, 163840, 79, 1004, 0),
                    new FtSynthPatch.Wave(waves[132], 0, 77824, 92, 1010, 0),
                    511, 260, 18, -1,
                    6400, 1864, 1228, 28672,
                    16000, 2020, 2020, 10240,
                    0, 320, -1000, 360, 0, 0,
                    0, 40, 0, 0, 0),
            patch(
                    new FtSynthPatch.Wave(waves[132], 0, 77824, 92, 1010, 0),
                    new FtSynthPatch.Wave(waves[133], 0, 36864, 105, 1014, 0),
                    511, 260, 16, -1,
                    6400, 2000, 1228, 22528,
                    9600, 2020, 2020, 10240,
                    0, 1600, -1000, 360, 0, 0,
                    0, 40, 0, 0, 0),
            patch(
                    new FtSynthPatch.Wave(waves[133], 0, 36864, 105, 1014, 0),
                    new FtSynthPatch.Wave(waves[135], 0, 32768, 119, 1012, 0),
                    511, 260, 18, -1,
                    6400, 2000, 1228, 24576,
                    9600, 2020, 2020, 10240,
                    0, 1600, -1000, 360, 0, 0,
                    0, 40, 0, 0, 0),
            patch(
                    new FtSynthPatch.Wave(waves[135], 0, 32768, 119, 1012, 0),
                    new FtSynthPatch.Wave(waves[133], 0, 36864, 105, 1014, 0),
                    511, 260, 22, -1,
                    6400, 2000, 1228, 20480,
                    9600, 2020, 2020, 10240,
                    0, 1600, -1000, 360, 0, 0,
                    0, 40, 0, 0, 0)
        });
    }

    private static FtPresetBank.Preset bank121Program75(byte[][] waves) {
        return new FtPresetBank.Preset(21, new int[] {56, 68, 76, 88, 100, 108}, new FtSynthPatch[] {
            patch(
                    new FtSynthPatch.Wave(waves[130], 0, 696320, 54, 1006, 0),
                    new FtSynthPatch.Wave(waves[107], 0, 13271040, 60, 1050, 0),
                    344, 511, 16, -1,
                    14400, 2047, 1476, 31744,
                    1600, 2040, 2047, 9216,
                    0, 9600, -1024, 520, 0, 0,
                    0, 40, 0, 130, 2),
            patch(
                    new FtSynthPatch.Wave(waves[131], 0, 339968, 67, 1041, 0),
                    new FtSynthPatch.Wave(waves[107], 0, 13271040, 60, 1050, 0),
                    344, 511, 16, -1,
                    14400, 2047, 1476, 31744,
                    1600, 2040, 2047, 9216,
                    0, 9600, -1024, 520, 0, 0,
                    0, 40, 4, 130, 2),
            patch(
                    new FtSynthPatch.Wave(waves[134], 0, 163840, 79, 1004, 0),
                    new FtSynthPatch.Wave(waves[108], 0, 6635520, 72, 1051, 0),
                    344, 511, 15, -1,
                    14400, 2047, 1476, 31744,
                    1600, 2040, 2047, 22528,
                    0, 9600, -1024, 520, 0, 0,
                    0, 40, 4, 130, 2),
            patch(
                    new FtSynthPatch.Wave(waves[132], 0, 77824, 92, 1010, 0),
                    new FtSynthPatch.Wave(waves[108], 0, 6635520, 72, 1051, 0),
                    344, 511, 14, -1,
                    14400, 2047, 1476, 31744,
                    1600, 2040, 2047, 25600,
                    0, 9600, -1024, 520, 0, 0,
                    0, 40, 4, 130, 2),
            patch(
                    new FtSynthPatch.Wave(waves[133], 0, 36864, 105, 1014, 0),
                    new FtSynthPatch.Wave(waves[109], 0, 2633728, 88, 1051, 0),
                    344, 511, 16, -1,
                    14400, 2047, 1476, 31744,
                    1600, 2040, 2047, 25600,
                    0, 9600, -1024, 520, 0, 0,
                    0, 40, 2, 130, 2),
            patch(
                    new FtSynthPatch.Wave(waves[135], 0, 32768, 119, 1012, 0),
                    new FtSynthPatch.Wave(waves[109], 0, 2633728, 88, 1051, 0),
                    344, 511, 13, -1,
                    14400, 2047, 1476, 31744,
                    1600, 2040, 2047, 25600,
                    0, 9600, -1024, 520, 0, 0,
                    0, 40, 2, 130, 2)
        });
    }

    private static FtPresetBank.Preset bank121Program76(byte[][] waves) {
        return new FtPresetBank.Preset(21, new int[] {56, 68, 76, 88, 96, 108}, new FtSynthPatch[] {
            patch(
                    new FtSynthPatch.Wave(waves[130], 0, 696320, 54, 1006, 0),
                    new FtSynthPatch.Wave(waves[136], 0, 11350016, 60, 1024, 0),
                    511, 168, 27, -1,
                    2560, 1952, 1500, 18432,
                    1600, 2024, 2047, 31744,
                    0, 6032, -1448, 480, 0, 0,
                    0, 42, 0, 0, 0),
            patch(
                    new FtSynthPatch.Wave(waves[131], 0, 339968, 67, 1041, 0),
                    new FtSynthPatch.Wave(waves[136], 0, 11350016, 60, 1027, 0),
                    511, 200, 26, -1,
                    2560, 1952, 1500, 18432,
                    1600, 2024, 2047, 31744,
                    0, 6032, -1448, 400, 0, 0,
                    0, 42, 0, 0, 0),
            patch(
                    new FtSynthPatch.Wave(waves[134], 0, 163840, 79, 1004, 0),
                    new FtSynthPatch.Wave(waves[136], 0, 11350016, 60, 1029, 0),
                    511, 200, 30, -1,
                    2560, 1952, 1500, 18432,
                    6400, 2024, 2047, 31744,
                    0, 6032, -1448, 240, 0, 0,
                    0, 42, 0, 0, 0),
            patch(
                    new FtSynthPatch.Wave(waves[132], 0, 77824, 92, 1010, 0),
                    new FtSynthPatch.Wave(waves[136], 0, 11350016, 60, 1030, 0),
                    511, 200, 26, -1,
                    2560, 1952, 1500, 18432,
                    6400, 2024, 2047, 31744,
                    0, 6032, -1448, 240, 0, 0,
                    0, 42, 0, 0, 0),
            patch(
                    new FtSynthPatch.Wave(waves[133], 0, 36864, 105, 1014, 0),
                    new FtSynthPatch.Wave(waves[136], 0, 11350016, 60, 1030, 0),
                    511, 200, 25, -1,
                    2560, 1952, 1500, 20480,
                    6400, 2024, 2047, 31744,
                    0, 6032, -1448, 240, 0, 0,
                    0, 42, 0, 0, 0),
            patch(
                    new FtSynthPatch.Wave(waves[135], 0, 32768, 119, 1012, 0),
                    new FtSynthPatch.Wave(waves[136], 0, 11350016, 60, 1030, 0),
                    511, 200, 29, -1,
                    2560, 1952, 1500, 20480,
                    6400, 2024, 2047, 31744,
                    0, 6032, -1448, 240, 0, 0,
                    0, 42, 0, 0, 0)
        });
    }

    private static FtPresetBank.Preset bank121Program77(byte[][] waves) {
        return new FtPresetBank.Preset(21, new int[] {56, 68, 76, 88, 100, 108}, new FtSynthPatch[] {
            patch(
                    new FtSynthPatch.Wave(waves[130], 0, 696320, 54, 1006, 0),
                    new FtSynthPatch.Wave(waves[136], 0, 11350016, 60, 1024, 0),
                    511, 56, 24, -1,
                    2560, 2005, 1228, 28672,
                    800, 1988, 1988, 15360,
                    0, 1600, -1000, 800, 0, 0,
                    0, 40, 0, 150, 5),
            patch(
                    new FtSynthPatch.Wave(waves[131], 0, 339968, 67, 1041, 0),
                    new FtSynthPatch.Wave(waves[136], 0, 11350016, 60, 1024, 0),
                    511, 56, 27, -1,
                    2560, 2005, 1228, 28672,
                    800, 1988, 1988, 15360,
                    0, 1600, -1000, 800, 0, 0,
                    0, 40, 0, 150, 5),
            patch(
                    new FtSynthPatch.Wave(waves[134], 0, 163840, 79, 1004, 0),
                    new FtSynthPatch.Wave(waves[136], 0, 11350016, 60, 1024, 0),
                    511, 56, 23, -1,
                    2560, 2005, 1228, 28672,
                    800, 1988, 1988, 15360,
                    0, 1600, -1000, 800, 0, 0,
                    0, 40, 0, 150, 5),
            patch(
                    new FtSynthPatch.Wave(waves[132], 0, 77824, 92, 1010, 0),
                    new FtSynthPatch.Wave(waves[136], 0, 11350016, 60, 1024, 0),
                    511, 56, 16, -1,
                    2560, 2005, 1228, 28672,
                    800, 1988, 1988, 15360,
                    0, 1600, -1000, 800, 0, 0,
                    0, 40, 0, 150, 5),
            patch(
                    new FtSynthPatch.Wave(waves[133], 0, 36864, 105, 1014, 0),
                    new FtSynthPatch.Wave(waves[136], 0, 11350016, 60, 1024, 0),
                    511, 56, 19, -1,
                    2560, 2005, 1228, 28672,
                    800, 1988, 1988, 15360,
                    0, 1600, -1000, 800, 0, 0,
                    0, 40, 0, 150, 5),
            patch(
                    new FtSynthPatch.Wave(waves[135], 0, 32768, 119, 1012, 0),
                    new FtSynthPatch.Wave(waves[136], 0, 11350016, 60, 1024, 0),
                    511, 56, 10, -1,
                    16000, 2005, 1228, 28672,
                    800, 1988, 1988, 15360,
                    0, 1600, -1000, 800, 0, 0,
                    0, 40, 0, 150, 5)
        });
    }

    private static FtPresetBank.Preset bank121Program78(byte[][] waves) {
        return new FtPresetBank.Preset(21, new int[] {60, 80, 88, 108}, new FtSynthPatch[] {
            patch(
                    new FtSynthPatch.Wave(waves[9], 4096, 266240, 71, 1012, 0),
                    new FtSynthPatch.Wave(waves[11], 4096, 135168, 83, 1012, 0),
                    511, 508, 19, -1,
                    400, 2005, 1736, 27648,
                    1600, 1920, 1920, 12288,
                    0, 160, -1448, 440, 0, 0,
                    0, 39, 0, 32, 3),
            patch(
                    new FtSynthPatch.Wave(waves[11], 4096, 135168, 83, 1012, 0),
                    new FtSynthPatch.Wave(waves[9], 4096, 266240, 71, 1012, 0),
                    511, 508, 18, -1,
                    400, 2005, 1736, 27648,
                    1600, 1920, 1920, 12288,
                    0, 960, -1448, 440, 0, 0,
                    0, 39, 0, 32, 3),
            patch(
                    new FtSynthPatch.Wave(waves[40], 4096, 69632, 95, 1012, 0),
                    new FtSynthPatch.Wave(waves[11], 4096, 135168, 83, 1012, 0),
                    511, 508, 18, -1,
                    400, 2005, 1736, 27648,
                    1600, 1920, 1920, 12288,
                    0, 640, -1448, 440, 0, 0,
                    0, 39, 0, 32, 3),
            patch(
                    new FtSynthPatch.Wave(waves[13], 4096, 36864, 107, 1012, 0),
                    new FtSynthPatch.Wave(waves[40], 4096, 69632, 95, 1012, 0),
                    511, 508, 23, -1,
                    400, 2005, 1736, 27648,
                    1600, 1920, 1920, 12288,
                    0, 640, -1448, 440, 0, 0,
                    0, 39, 0, 32, 3)
        });
    }

    private static FtPresetBank.Preset bank121Program79(byte[][] waves) {
        return new FtPresetBank.Preset(21, new int[] {56, 68, 76, 88, 108}, new FtSynthPatch[] {
            patch(
                    new FtSynthPatch.Wave(waves[32], 4096, 1052672, 47, 1012, 0),
                    new FtSynthPatch.Wave(waves[9], 4096, 266240, 71, 1012, 0),
                    511, 76, 19, -1,
                    4800, 2047, 1100, 28672,
                    1600, 1990, 2047, 20480,
                    0, 1280, -1024, 240, 36, 112,
                    0, 46, 0, 0, 0),
            patch(
                    new FtSynthPatch.Wave(waves[9], 4096, 266240, 71, 1012, 0),
                    new FtSynthPatch.Wave(waves[11], 4096, 135168, 83, 1012, 0),
                    511, 44, 19, -1,
                    4800, 2047, 1100, 28672,
                    1600, 1990, 2047, 20480,
                    0, 1600, -1000, 240, 57, 240,
                    0, 46, 0, 0, 0),
            patch(
                    new FtSynthPatch.Wave(waves[11], 4096, 135168, 83, 1012, 0),
                    new FtSynthPatch.Wave(waves[40], 4096, 69632, 95, 1012, 0),
                    511, 160, 16, -1,
                    4800, 2047, 1100, 28672,
                    1600, 1990, 2047, 20480,
                    0, 960, -1024, 200, 0, 0,
                    0, 46, 0, 0, 0),
            patch(
                    new FtSynthPatch.Wave(waves[40], 4096, 69632, 95, 1012, 0),
                    new FtSynthPatch.Wave(waves[13], 4096, 36864, 107, 1012, 0),
                    511, 160, 13, -1,
                    4800, 2047, 1100, 28672,
                    1600, 1990, 2047, 20480,
                    0, 960, -1024, 240, 0, 0,
                    0, 46, 0, 0, 0),
            patch(
                    new FtSynthPatch.Wave(waves[13], 4096, 36864, 107, 1012, 0),
                    new FtSynthPatch.Wave(waves[40], 4096, 69632, 95, 1012, 0),
                    511, 160, 9, -1,
                    4800, 2047, 1100, 28672,
                    1600, 1990, 2047, 20480,
                    0, 960, -1024, 560, 0, 0,
                    0, 46, 0, 0, 0)
        });
    }

    private static FtPresetBank.Preset bank121Program80(byte[][] waves) {
        return new FtPresetBank.Preset(21, new int[] {72, 88, 108}, new FtSynthPatch[] {
            patch(
                    new FtSynthPatch.Wave(waves[137], 0, 286720, 70, 1050, 0),
                    new FtSynthPatch.Wave(waves[137], 0, 286720, 70, 1054, 0),
                    511, 344, 16, -1,
                    16000, 1500, 1100, 31744,
                    32752, 2047, 2047, 0,
                    0, 9600, -1024, 0, 21, 32,
                    0, 46, 0, 0, 0),
            patch(
                    new FtSynthPatch.Wave(waves[124], 0, 77824, 92, 1010, 0),
                    new FtSynthPatch.Wave(waves[124], 0, 77824, 92, 1015, 0),
                    511, 344, 13, -1,
                    16000, 1500, 1100, 31744,
                    32752, 2047, 2047, 0,
                    0, 12800, -1024, 0, 73, 528,
                    0, 46, 0, 0, 0),
            patch(
                    new FtSynthPatch.Wave(waves[125], 0, 36864, 105, 1014, 0),
                    new FtSynthPatch.Wave(waves[125], 0, 36864, 105, 1019, 0),
                    511, 344, 11, -1,
                    16000, 1500, 1100, 31744,
                    32752, 2047, 2047, 0,
                    0, 11200, -1024, 0, 0, 0,
                    0, 46, 0, 0, 0)
        });
    }

    private static FtPresetBank.Preset bank121Program81(byte[][] waves) {
        return new FtPresetBank.Preset(21, new int[] {44, 56, 80, 84, 92, 108}, new FtSynthPatch[] {
            patch(
                    new FtSynthPatch.Wave(waves[86], 0, 294912, 69, 1014, 0),
                    new FtSynthPatch.Wave(waves[86], 0, 294912, 69, 1020, 0),
                    511, 508, 11, -1,
                    16000, 1316, 1044, 31744,
                    32752, 2047, 2047, 0,
                    0, 16384, -1024, 0, 0, 0,
                    0, 46, 0, 0, 0),
            patch(
                    new FtSynthPatch.Wave(waves[89], 0, 200704, 76, 1034, 0),
                    new FtSynthPatch.Wave(waves[89], 0, 200704, 76, 1040, 0),
                    511, 508, 12, -1,
                    16000, 1316, 1044, 31744,
                    32752, 2047, 2047, 0,
                    0, 16384, -1024, 0, 45, 912,
                    0, 46, 0, 0, 0),
            patch(
                    new FtSynthPatch.Wave(waves[87], 0, 135168, 83, 1043, 0),
                    new FtSynthPatch.Wave(waves[87], 0, 135168, 83, 1049, 0),
                    511, 508, 14, -1,
                    16000, 1316, 1044, 31744,
                    32752, 2047, 2047, 0,
                    0, 11200, -1024, 0, 69, 304,
                    0, 46, 0, 0, 0),
            patch(
                    new FtSynthPatch.Wave(waves[138], 0, 77824, 92, 1010, 0),
                    new FtSynthPatch.Wave(waves[138], 0, 77824, 92, 1016, 0),
                    511, 508, 12, -1,
                    16000, 1316, 1044, 31744,
                    32752, 2047, 2047, 0,
                    0, 11200, -1024, 0, 0, 0,
                    0, 46, 0, 0, 0),
            patch(
                    new FtSynthPatch.Wave(waves[123], 0, 36864, 105, 1014, 0),
                    new FtSynthPatch.Wave(waves[123], 0, 36864, 105, 1020, 0),
                    511, 508, 14, -1,
                    16000, 1316, 1044, 31744,
                    32752, 2047, 2047, 0,
                    0, 11200, -1024, 0, 85, 496,
                    0, 46, 0, 0, 0),
            patch(
                    new FtSynthPatch.Wave(waves[139], 0, 28672, 110, 1053, 0),
                    new FtSynthPatch.Wave(waves[139], 0, 28672, 110, 1059, 0),
                    511, 508, 14, -1,
                    16000, 1316, 1044, 31744,
                    32752, 2047, 2047, 0,
                    0, 11200, -1024, 0, 93, 384,
                    0, 46, 0, 0, 0)
        });
    }

    private static FtPresetBank.Preset bank121Program82(byte[][] waves) {
        return new FtPresetBank.Preset(21, new int[] {56, 68, 76, 88, 100, 108}, new FtSynthPatch[] {
            patch(
                    new FtSynthPatch.Wave(waves[130], 0, 696320, 54, 1006, 0),
                    new FtSynthPatch.Wave(waves[136], 0, 11350016, 60, 960, 0),
                    511, 188, 23, -1,
                    16000, 1680, 1044, 31744,
                    32752, 1920, 2000, 15360,
                    0, 8000, -1000, 500, 0, 0,
                    0, 32, 4, 0, 0),
            patch(
                    new FtSynthPatch.Wave(waves[131], 0, 339968, 67, 1041, 0),
                    new FtSynthPatch.Wave(waves[136], 0, 11350016, 60, 960, 0),
                    511, 188, 24, -1,
                    16000, 1680, 1044, 31744,
                    32752, 1920, 2000, 15360,
                    0, 8000, -1000, 500, 0, 0,
                    0, 32, 4, 0, 0),
            patch(
                    new FtSynthPatch.Wave(waves[134], 0, 163840, 79, 1004, 0),
                    new FtSynthPatch.Wave(waves[136], 0, 11350016, 60, 960, 0),
                    511, 188, 24, -1,
                    16000, 1680, 1044, 31744,
                    32752, 1920, 2000, 15360,
                    0, 8000, -1000, 500, 0, 0,
                    0, 32, 4, 0, 0),
            patch(
                    new FtSynthPatch.Wave(waves[132], 0, 77824, 92, 1010, 0),
                    new FtSynthPatch.Wave(waves[136], 0, 11350016, 60, 960, 0),
                    511, 188, 20, -1,
                    16000, 1680, 1044, 31744,
                    32752, 1920, 2000, 15360,
                    0, 8000, -1000, 500, 0, 0,
                    0, 32, 4, 0, 0),
            patch(
                    new FtSynthPatch.Wave(waves[133], 0, 36864, 105, 1014, 0),
                    new FtSynthPatch.Wave(waves[136], 0, 11350016, 60, 960, 0),
                    511, 188, 21, -1,
                    16000, 1680, 1044, 31744,
                    32752, 1920, 2000, 15360,
                    0, 8000, -1000, 680, 0, 0,
                    0, 32, 4, 0, 0),
            patch(
                    new FtSynthPatch.Wave(waves[135], 0, 32768, 119, 1012, 0),
                    new FtSynthPatch.Wave(waves[136], 0, 11350016, 60, 960, 0),
                    511, 188, 22, -1,
                    16000, 1680, 1044, 31744,
                    32704, 1920, 2000, 15360,
                    0, 8000, -1000, 680, 0, 0,
                    0, 32, 4, 0, 0)
        });
    }

    private static FtPresetBank.Preset bank121Program83(byte[][] waves) {
        return new FtPresetBank.Preset(21, new int[] {68, 80, 108}, new FtSynthPatch[] {
            patch(
                    new FtSynthPatch.Wave(waves[102], 0, 23994368, 60, 1022, 0),
                    new FtSynthPatch.Wave(waves[9], 4096, 266240, 71, 1012, 0),
                    511, 108, 51, -1,
                    32752, 1772, 1500, 18432,
                    22528, 2000, 2047, 1024,
                    0, 1600, -1024, 920, 36, 0,
                    3, 100, 120, 0, 0),
            patch(
                    new FtSynthPatch.Wave(waves[103], 0, 23650304, 72, 1029, 0),
                    new FtSynthPatch.Wave(waves[9], 4096, 266240, 71, 1012, 0),
                    511, 56, 39, -1,
                    32752, 1772, 1500, 27648,
                    22528, 2000, 2047, 1024,
                    0, 1600, -1024, 920, 0, 0,
                    3, 150, 120, 0, 0),
            patch(
                    new FtSynthPatch.Wave(waves[104], 0, 11825152, 84, 1029, 0),
                    new FtSynthPatch.Wave(waves[11], 4096, 135168, 83, 1012, 0),
                    511, 0, 62, -1,
                    32752, 1772, 1500, 28672,
                    22528, 2000, 2000, 1024,
                    0, 1600, -1024, 640, 81, 112,
                    3, 150, 120, 0, 0)
        });
    }

    private static FtPresetBank.Preset bank121Program84(byte[][] waves) {
        return new FtPresetBank.Preset(21, new int[] {44, 56, 68, 80, 88, 108}, new FtSynthPatch[] {
            patch(
                    new FtSynthPatch.Wave(waves[74], 0, 1101824, 46, 1004, 0),
                    new FtSynthPatch.Wave(waves[32], 4096, 1052672, 47, 1012, 0),
                    511, 0, 7, -1,
                    32752, 2047, 1500, 31744,
                    32752, 0, 2047, 20480,
                    0, 1600, -1448, 800, 0, 0,
                    0, 40, 0, 0, 4),
            patch(
                    new FtSynthPatch.Wave(waves[75], 0, 679936, 55, 1041, 0),
                    new FtSynthPatch.Wave(waves[9], 4096, 266240, 71, 1012, 0),
                    511, 76, 8, -1,
                    32752, 2047, 1680, 31744,
                    32752, 0, 2047, 20480,
                    0, 1600, -1024, 800, 45, 272,
                    0, 40, 0, 0, 4),
            patch(
                    new FtSynthPatch.Wave(waves[76], 0, 331776, 67, 1016, 0),
                    new FtSynthPatch.Wave(waves[9], 4096, 266240, 71, 1012, 0),
                    511, 108, 8, -1,
                    32752, 2047, 1650, 31744,
                    32752, 0, 2047, 20480,
                    0, 1600, -1024, 800, 57, 432,
                    0, 40, 0, 0, 4),
            patch(
                    new FtSynthPatch.Wave(waves[77], 0, 163840, 79, 1004, 0),
                    new FtSynthPatch.Wave(waves[9], 4096, 266240, 71, 1012, 0),
                    511, 108, 8, -1,
                    32752, 2047, 1630, 31744,
                    32752, 0, 2047, 20480,
                    0, 1600, -1024, 800, 69, 352,
                    0, 40, 0, 0, 4),
            patch(
                    new FtSynthPatch.Wave(waves[78], 0, 77824, 92, 1010, 0),
                    new FtSynthPatch.Wave(waves[11], 4096, 135168, 83, 1012, 0),
                    511, 108, 8, -1,
                    32752, 2047, 1620, 31744,
                    32752, 0, 2047, 20480,
                    0, 1600, -1024, 1000, 0, 0,
                    0, 40, 0, 0, 4),
            patch(
                    new FtSynthPatch.Wave(waves[79], 0, 36864, 105, 1014, 0),
                    new FtSynthPatch.Wave(waves[13], 4096, 36864, 107, 1012, 0),
                    511, 108, 9, -1,
                    32752, 2047, 1600, 31744,
                    32752, 0, 2047, 20480,
                    0, 1600, -1024, 1120, 0, 0,
                    0, 40, 0, 0, 4)
        });
    }

    private static FtPresetBank.Preset bank121Program85(byte[][] waves) {
        return new FtPresetBank.Preset(21, new int[] {64, 108}, new FtSynthPatch[] {
            patch(
                    new FtSynthPatch.Wave(waves[105], 0, 17502208, 70, 1028, 0),
                    new FtSynthPatch.Wave(waves[131], 0, 339968, 67, 1041, 0),
                    511, 160, 30, -1,
                    4800, 2047, 1638, 25600,
                    2400, 1920, 2000, 20480,
                    0, 2240, -1024, 880, 0, 0,
                    0, 50, 0, 0, 0),
            patch(
                    new FtSynthPatch.Wave(waves[106], 0, 8753152, 82, 1028, 0),
                    new FtSynthPatch.Wave(waves[134], 0, 163840, 79, 1004, 0),
                    511, 160, 39, -1,
                    4800, 2047, 1638, 25600,
                    2400, 1920, 2000, 20480,
                    0, 1920, -1024, 880, 0, 0,
                    0, 50, 0, 0, 0)
        });
    }

    private static FtPresetBank.Preset bank121Program86(byte[][] waves) {
        return new FtPresetBank.Preset(21, new int[] {80, 108}, new FtSynthPatch[] {
            patch(
                    new FtSynthPatch.Wave(waves[140], 0, 61440, 101, 1005, 0),
                    new FtSynthPatch.Wave(waves[98], 0, 258048, 71, 996, 0),
                    208, 511, 16, -1,
                    32752, 1136, 1920, 31744,
                    16000, 2040, 2000, 1024,
                    0, 640, -539, 1040, 0, 0,
                    0, 24, 0, 32, 7),
            patch(
                    new FtSynthPatch.Wave(waves[140], 0, 61440, 101, 1005, 0),
                    new FtSynthPatch.Wave(waves[99], 0, 131072, 83, 1012, 0),
                    208, 511, 13, -1,
                    32752, 1136, 1920, 31744,
                    16000, 2040, 2000, 1024,
                    0, 640, -519, 1040, 0, 0,
                    0, 24, 0, 32, 7)
        });
    }

    private static FtPresetBank.Preset bank121Program87(byte[][] waves) {
        return new FtPresetBank.Preset(21, new int[] {52, 64, 76, 88, 108}, new FtSynthPatch[] {
            patch(
                    new FtSynthPatch.Wave(waves[86], 0, 294912, 69, 1014, 0),
                    new FtSynthPatch.Wave(waves[137], 0, 286720, 70, 1050, 0),
                    511, 188, 28, -1,
                    32752, 2047, 1100, 31744,
                    32752, 2035, 2000, 2048,
                    0, 1920, -1024, 160, 0, 0,
                    0, 46, 0, 0, 0),
            patch(
                    new FtSynthPatch.Wave(waves[89], 0, 200704, 76, 1034, 0),
                    new FtSynthPatch.Wave(waves[137], 0, 286720, 70, 1051, 0),
                    511, 188, 24, -1,
                    32752, 2047, 1100, 31744,
                    32752, 2035, 2000, 2048,
                    0, 816, -1024, 360, 0, 0,
                    0, 46, 0, 0, 0),
            patch(
                    new FtSynthPatch.Wave(waves[87], 0, 135168, 83, 1043, 0),
                    new FtSynthPatch.Wave(waves[124], 0, 77824, 92, 1012, 0),
                    511, 188, 25, -1,
                    32752, 2047, 1100, 31744,
                    32752, 2035, 2000, 2048,
                    0, 4080, -1024, 160, 0, 0,
                    0, 46, 0, 0, 0),
            patch(
                    new FtSynthPatch.Wave(waves[88], 0, 61440, 96, 1005, 0),
                    new FtSynthPatch.Wave(waves[124], 0, 77824, 92, 1010, 0),
                    511, 188, 26, -1,
                    32752, 2047, 1100, 31744,
                    32752, 2030, 2000, 21504,
                    0, 640, -1024, 680, 77, 0,
                    0, 46, 0, 0, 0),
            patch(
                    new FtSynthPatch.Wave(waves[123], 0, 36864, 105, 1014, 0),
                    new FtSynthPatch.Wave(waves[125], 0, 36864, 105, 1017, 0),
                    511, 324, 16, -1,
                    16000, 2047, 1100, 31744,
                    32752, 2030, 2000, 18432,
                    0, 1280, -1024, 680, 0, 0,
                    0, 46, 0, 0, 0)
        });
    }

    private static FtPresetBank.Preset bank121Program88(byte[][] waves) {
        return new FtPresetBank.Preset(21, new int[] {72, 92, 108}, new FtSynthPatch[] {
            patch(
                    new FtSynthPatch.Wave(waves[141], 0, 495616, 60, 1013, 0),
                    new FtSynthPatch.Wave(waves[141], 0, 495616, 60, 1017, 0),
                    511, 324, 27, -1,
                    32752, 2035, 2014, 10240,
                    32752, 2047, 2047, 0,
                    0, 12800, -470, 0, 36, 48,
                    0, 50, 0, 80, 1),
            patch(
                    new FtSynthPatch.Wave(waves[142], 0, 61440, 96, 1005, 0),
                    new FtSynthPatch.Wave(waves[142], 0, 61440, 96, 1009, 0),
                    511, 324, 26, -1,
                    16000, 2035, 2020, 10240,
                    32752, 2047, 2047, 0,
                    0, 12800, -470, 0, 73, 480,
                    0, 50, 0, 80, 1),
            patch(
                    new FtSynthPatch.Wave(waves[143], 0, 28672, 110, 1053, 0),
                    new FtSynthPatch.Wave(waves[142], 0, 61440, 96, 1010, 0),
                    511, 324, 30, -1,
                    16000, 2035, 2020, 10240,
                    32752, 2047, 2047, 0,
                    0, 9600, -470, 0, 93, 480,
                    0, 50, 0, 80, 1)
        });
    }

    private static FtPresetBank.Preset bank121Program89(byte[][] waves) {
        return new FtPresetBank.Preset(21, new int[] {68, 72, 92, 96, 108}, new FtSynthPatch[] {
            patch(
                    new FtSynthPatch.Wave(waves[95], 0, 16302080, 78, 1003, 0),
                    new FtSynthPatch.Wave(waves[95], 0, 16302080, 78, 1003, 0),
                    511, 508, 20, -1,
                    400, 2040, 1992, 28672,
                    32752, 2028, 2032, 0,
                    0, 1600, -800, 0, 43, 0,
                    0, 42, 0, 0, 2),
            patch(
                    new FtSynthPatch.Wave(waves[95], 0, 16302080, 78, 1003, 0),
                    new FtSynthPatch.Wave(waves[96], 0, 12541952, 95, 1004, 0),
                    511, 508, 26, -1,
                    400, 2040, 1992, 28672,
                    32752, 2028, 2032, 0,
                    0, 1600, -800, 0, 69, 0,
                    0, 42, 0, 0, 2),
            patch(
                    new FtSynthPatch.Wave(waves[96], 0, 12541952, 95, 1004, 0),
                    new FtSynthPatch.Wave(waves[96], 0, 12541952, 95, 1004, 0),
                    511, 508, 21, -1,
                    400, 2040, 1992, 28672,
                    32752, 2028, 2032, 0,
                    0, 1600, -800, 0, 73, -48,
                    0, 42, 0, 0, 2),
            patch(
                    new FtSynthPatch.Wave(waves[96], 0, 12541952, 95, 1004, 0),
                    new FtSynthPatch.Wave(waves[97], 0, 12070912, 102, 1001, 0),
                    511, 508, 35, -1,
                    400, 2040, 1992, 28672,
                    32704, 2028, 2032, 0,
                    0, 2240, -800, 0, 96, 0,
                    0, 42, 0, 0, 2),
            patch(
                    new FtSynthPatch.Wave(waves[97], 0, 12070912, 102, 1001, 0),
                    new FtSynthPatch.Wave(waves[97], 0, 12070912, 102, 1001, 0),
                    511, 508, 24, -1,
                    400, 2040, 1992, 28672,
                    32704, 2028, 2032, 0,
                    0, 2240, -800, 0, 97, 0,
                    0, 42, 0, 0, 2)
        });
    }

    private static FtPresetBank.Preset bank121Program90(byte[][] waves) {
        return new FtPresetBank.Preset(21, new int[] {52, 64, 76, 88, 108}, new FtSynthPatch[] {
            patch(
                    new FtSynthPatch.Wave(waves[86], 0, 294912, 69, 1014, 0),
                    new FtSynthPatch.Wave(waves[137], 0, 286720, 70, 1055, 0),
                    511, 188, 15, -1,
                    32752, 2047, 2000, 31744,
                    32752, 2035, 2000, 2048,
                    0, 1920, -1024, 160, 0, 0,
                    3, 46, 240, 0, 0),
            patch(
                    new FtSynthPatch.Wave(waves[89], 0, 200704, 76, 1034, 0),
                    new FtSynthPatch.Wave(waves[137], 0, 286720, 70, 1054, 0),
                    511, 188, 12, -1,
                    32752, 2047, 2000, 31744,
                    32752, 2035, 2000, 2048,
                    0, 256, -1024, 360, 0, 0,
                    3, 46, 240, 0, 0),
            patch(
                    new FtSynthPatch.Wave(waves[87], 0, 135168, 83, 1043, 0),
                    new FtSynthPatch.Wave(waves[124], 0, 77824, 92, 1015, 0),
                    511, 188, 13, -1,
                    32752, 2047, 2000, 31744,
                    32752, 2035, 2000, 2048,
                    0, 4080, -1024, 160, 0, 0,
                    3, 46, 240, 0, 0),
            patch(
                    new FtSynthPatch.Wave(waves[88], 0, 61440, 96, 1005, 0),
                    new FtSynthPatch.Wave(waves[124], 0, 77824, 92, 1014, 0),
                    511, 188, 12, -1,
                    32752, 2047, 2000, 31744,
                    32752, 2030, 2000, 21504,
                    0, 640, -1024, 680, 77, 0,
                    3, 46, 240, 0, 0),
            patch(
                    new FtSynthPatch.Wave(waves[123], 0, 36864, 105, 1014, 0),
                    new FtSynthPatch.Wave(waves[125], 0, 36864, 105, 1021, 0),
                    511, 324, 10, -1,
                    32752, 2047, 2000, 31744,
                    32752, 2030, 2000, 18432,
                    0, 1280, -1024, 680, 89, 144,
                    3, 46, 240, 0, 0)
        });
    }

    private static FtPresetBank.Preset bank121Program91(byte[][] waves) {
        return new FtPresetBank.Preset(21, new int[] {72, 108}, new FtSynthPatch[] {
            patch(
                    new FtSynthPatch.Wave(waves[105], 0, 17502208, 70, 1028, 0),
                    new FtSynthPatch.Wave(waves[105], 0, 17502208, 70, 1034, 0),
                    511, 324, 25, -1,
                    1600, 2045, 2020, 10240,
                    32752, 2040, 2047, 10240,
                    0, 2240, -1024, 1040, 0, 0,
                    0, 46, 0, 0, 3),
            patch(
                    new FtSynthPatch.Wave(waves[106], 0, 8753152, 82, 1028, 0),
                    new FtSynthPatch.Wave(waves[106], 0, 8753152, 82, 1034, 0),
                    511, 324, 24, -1,
                    1600, 2045, 2020, 10240,
                    32752, 2040, 2047, 10240,
                    0, 2240, -1024, 1040, 73, 208,
                    0, 46, 0, 0, 3)
        });
    }

    private static FtPresetBank.Preset bank121Program92(byte[][] waves) {
        return new FtPresetBank.Preset(21, new int[] {68, 80, 108}, new FtSynthPatch[] {
            patch(
                    new FtSynthPatch.Wave(waves[11], 4096, 135168, 83, 1012, 0),
                    new FtSynthPatch.Wave(waves[11], 4096, 135168, 83, 1018, 0),
                    511, 508, 10, -1,
                    800, 2038, 2019, 19456,
                    32752, 2005, 2047, 5120,
                    0, 1600, -1024, 960, 0, 0,
                    0, 40, 0, 10, 0),
            patch(
                    new FtSynthPatch.Wave(waves[11], 4096, 135168, 83, 1012, 0),
                    new FtSynthPatch.Wave(waves[11], 4096, 135168, 83, 1018, 0),
                    511, 508, 10, -1,
                    800, 2038, 2019, 19456,
                    32752, 2005, 2047, 5120,
                    0, 1600, -1024, 960, 0, 0,
                    0, 40, 0, 10, 0),
            patch(
                    new FtSynthPatch.Wave(waves[13], 4096, 36864, 107, 1012, 0),
                    new FtSynthPatch.Wave(waves[13], 4096, 36864, 107, 1018, 0),
                    511, 508, 10, -1,
                    800, 2038, 2019, 19456,
                    32752, 2005, 2047, 1024,
                    0, 1600, -1024, 960, 0, 0,
                    0, 40, 0, 10, 0)
        });
    }

    private static FtPresetBank.Preset bank121Program93(byte[][] waves) {
        return new FtPresetBank.Preset(21, new int[] {44, 56, 68, 80, 88, 108}, new FtSynthPatch[] {
            patch(
                    new FtSynthPatch.Wave(waves[57], 1626112, 3002368, 42, 995, 0),
                    new FtSynthPatch.Wave(waves[32], 4096, 1052672, 47, 1012, 0),
                    344, 511, 16, -1,
                    240, 2043, 2023, 0,
                    32752, 2036, 2047, 4096,
                    0, 1280, -1024, 1120, 0, 0,
                    3, 70, 300, 0, 0),
            patch(
                    new FtSynthPatch.Wave(waves[58], 1245184, 1925120, 55, 1041, 0),
                    new FtSynthPatch.Wave(waves[9], 4096, 266240, 71, 1012, 0),
                    200, 511, 18, -1,
                    240, 2043, 2023, 0,
                    32704, 2036, 2047, 4096,
                    0, 1280, -1024, 1120, 0, 0,
                    3, 70, 300, 0, 0),
            patch(
                    new FtSynthPatch.Wave(waves[59], 630784, 970752, 67, 1041, 0),
                    new FtSynthPatch.Wave(waves[9], 4096, 266240, 71, 1012, 0),
                    200, 511, 18, -1,
                    240, 2043, 2023, 0,
                    32752, 2036, 2047, 4096,
                    0, 1280, -1024, 1120, 0, 0,
                    3, 70, 300, 0, 0),
            patch(
                    new FtSynthPatch.Wave(waves[68], 434176, 602112, 79, 1029, 0),
                    new FtSynthPatch.Wave(waves[11], 4096, 135168, 83, 1013, 0),
                    200, 511, 20, -1,
                    240, 2043, 2023, 0,
                    32752, 2036, 2047, 4096,
                    0, 1280, -1024, 1120, 0, 0,
                    3, 70, 300, 0, 0),
            patch(
                    new FtSynthPatch.Wave(waves[60], 208896, 290816, 91, 1004, 0),
                    new FtSynthPatch.Wave(waves[40], 4096, 69632, 95, 1013, 0),
                    200, 511, 18, -1,
                    240, 2043, 2023, 0,
                    32752, 2036, 2047, 4096,
                    0, 1280, -1024, 1120, 0, 0,
                    3, 70, 300, 0, 0),
            patch(
                    new FtSynthPatch.Wave(waves[144], 106496, 155648, 100, 1013, 0),
                    new FtSynthPatch.Wave(waves[13], 4096, 36864, 107, 1012, 0),
                    200, 511, 14, -1,
                    240, 2043, 2023, 0,
                    32752, 2036, 2047, 4096,
                    0, 1280, -1024, 1120, 0, 0,
                    3, 70, 300, 0, 0)
        });
    }

    private static FtPresetBank.Preset bank121Program94(byte[][] waves) {
        return new FtPresetBank.Preset(21, new int[] {72, 108}, new FtSynthPatch[] {
            patch(
                    new FtSynthPatch.Wave(waves[105], 0, 17502208, 70, 1028, 0),
                    new FtSynthPatch.Wave(waves[131], 0, 339968, 67, 1043, 0),
                    511, 344, 26, -1,
                    8000, 2040, 1970, 24576,
                    32752, 2036, 2047, 3072,
                    0, 480, -1024, 1120, 0, 0,
                    0, 40, 0, 0, 1),
            patch(
                    new FtSynthPatch.Wave(waves[106], 0, 8753152, 82, 1028, 0),
                    new FtSynthPatch.Wave(waves[134], 0, 163840, 79, 1006, 0),
                    511, 344, 27, -1,
                    8000, 2040, 1970, 24576,
                    32752, 2036, 2047, 3072,
                    0, 480, -1024, 1120, 0, 0,
                    0, 40, 0, 0, 1)
        });
    }

    private static FtPresetBank.Preset bank121Program95(byte[][] waves) {
        return new FtPresetBank.Preset(21, new int[] {76, 92, 108}, new FtSynthPatch[] {
            patch(
                    new FtSynthPatch.Wave(waves[95], 0, 16302080, 78, 1003, 0),
                    new FtSynthPatch.Wave(waves[86], 0, 294912, 69, 1020, 0),
                    511, 324, 21, -1,
                    160, 2040, 2020, 15360,
                    64, 2033, 2047, 1024,
                    0, 480, -500, 400, 0, 0,
                    0, 46, 0, 0, 6),
            patch(
                    new FtSynthPatch.Wave(waves[96], 0, 12541952, 95, 1004, 0),
                    new FtSynthPatch.Wave(waves[138], 0, 77824, 92, 1016, 0),
                    511, 324, 15, -1,
                    160, 2040, 2020, 15360,
                    64, 2040, 2047, 1024,
                    0, 480, -500, 1200, 0, 0,
                    0, 46, 0, 0, 6),
            patch(
                    new FtSynthPatch.Wave(waves[97], 0, 12070912, 102, 1001, 0),
                    new FtSynthPatch.Wave(waves[123], 0, 36864, 105, 1020, 0),
                    511, 324, 23, -1,
                    160, 2040, 2020, 15360,
                    64, 2040, 2047, 1024,
                    0, 480, -1024, 1000, 0, 0,
                    0, 46, 0, 0, 6)
        });
    }

    private static FtPresetBank.Preset bank121Program96(byte[][] waves) {
        return new FtPresetBank.Preset(21, new int[] {44, 56, 80, 84, 108}, new FtSynthPatch[] {
            patch(
                    new FtSynthPatch.Wave(waves[86], 0, 294912, 69, 1014, 0),
                    new FtSynthPatch.Wave(waves[22], 3239936, 3407872, 79, 1029, 0),
                    511, 240, 20, -1,
                    32752, 2042, 2016, 0,
                    32752, 1976, 2047, 10240,
                    0, 1280, -1024, 560, 0, 0,
                    0, 46, 0, 0, 0),
            patch(
                    new FtSynthPatch.Wave(waves[89], 0, 200704, 76, 1034, 0),
                    new FtSynthPatch.Wave(waves[22], 3239936, 3407872, 79, 1029, 0),
                    511, 240, 20, -1,
                    32752, 2042, 2016, 0,
                    32752, 1976, 2047, 10240,
                    0, 1280, -1024, 560, 0, 0,
                    0, 46, 0, 0, 0),
            patch(
                    new FtSynthPatch.Wave(waves[87], 0, 135168, 83, 1043, 0),
                    new FtSynthPatch.Wave(waves[22], 3239936, 3407872, 79, 1029, 0),
                    511, 240, 20, -1,
                    32752, 2042, 2016, 0,
                    32752, 1976, 2047, 10240,
                    0, 1280, -1024, 560, 0, 0,
                    0, 46, 0, 0, 0),
            patch(
                    new FtSynthPatch.Wave(waves[138], 0, 77824, 92, 1010, 0),
                    new FtSynthPatch.Wave(waves[22], 3239936, 3407872, 79, 1029, 0),
                    511, 240, 20, -1,
                    32752, 2042, 2016, 0,
                    32752, 1976, 2047, 10240,
                    0, 1280, -1024, 560, 0, 0,
                    0, 46, 0, 0, 0),
            patch(
                    new FtSynthPatch.Wave(waves[123], 0, 36864, 105, 1014, 0),
                    new FtSynthPatch.Wave(waves[24], 1089536, 1155072, 95, 1012, 0),
                    511, 324, 20, -1,
                    32752, 2042, 2016, 0,
                    32752, 1976, 2047, 10240,
                    0, 1280, -1024, 560, 0, 0,
                    0, 46, 0, 0, 0)
        });
    }

    private static FtPresetBank.Preset bank121Program97(byte[][] waves) {
        return new FtPresetBank.Preset(21, new int[] {56, 68, 76, 88, 92, 108}, new FtSynthPatch[] {
            patch(
                    new FtSynthPatch.Wave(waves[130], 0, 696320, 54, 1006, 0),
                    new FtSynthPatch.Wave(waves[145], 4096, 135168, 76, 1012, 0),
                    511, 260, 20, -1,
                    1600, 1864, 2028, 25600,
                    4800, 2030, 2047, 3072,
                    0, 640, -400, 640, 0, 0,
                    3, 46, 8, 0, 0),
            patch(
                    new FtSynthPatch.Wave(waves[131], 0, 339968, 67, 1041, 0),
                    new FtSynthPatch.Wave(waves[145], 4096, 135168, 76, 1012, 0),
                    511, 260, 16, -1,
                    1600, 1864, 2028, 25600,
                    4800, 2030, 2047, 3072,
                    0, 640, -400, 640, 0, 0,
                    3, 46, 8, 0, 0),
            patch(
                    new FtSynthPatch.Wave(waves[134], 0, 163840, 79, 1004, 0),
                    new FtSynthPatch.Wave(waves[145], 4096, 135168, 76, 1012, 0),
                    511, 260, 18, -1,
                    1600, 1864, 2028, 25600,
                    4800, 2030, 2047, 3072,
                    0, 640, -700, 640, 0, 0,
                    3, 46, 8, 0, 0),
            patch(
                    new FtSynthPatch.Wave(waves[132], 0, 77824, 92, 1010, 0),
                    new FtSynthPatch.Wave(waves[145], 4096, 135168, 76, 1012, 0),
                    511, 260, 13, -1,
                    1600, 1864, 2028, 25600,
                    4800, 2030, 2047, 5120,
                    0, 640, -400, 640, 0, 0,
                    3, 46, 8, 0, 0),
            patch(
                    new FtSynthPatch.Wave(waves[133], 0, 36864, 105, 1014, 0),
                    new FtSynthPatch.Wave(waves[146], 4096, 36864, 100, 1012, 0),
                    511, 260, 13, -1,
                    1600, 1864, 2028, 25600,
                    4800, 2040, 2047, 5120,
                    0, 640, -400, 640, 0, 0,
                    3, 46, 8, 0, 0),
            patch(
                    new FtSynthPatch.Wave(waves[135], 0, 32768, 119, 1012, 0),
                    new FtSynthPatch.Wave(waves[146], 4096, 36864, 100, 1012, 0),
                    511, 260, 14, -1,
                    1600, 1864, 2028, 25600,
                    4800, 2040, 2047, 5120,
                    0, 640, -400, 640, 0, 0,
                    3, 46, 8, 0, 0)
        });
    }

    private static FtPresetBank.Preset bank121Program98(byte[][] waves) {
        return new FtPresetBank.Preset(21, new int[] {88, 108}, new FtSynthPatch[] {
            patch(
                    new FtSynthPatch.Wave(waves[22], 3239936, 3407872, 79, 1029, 0),
                    new FtSynthPatch.Wave(waves[28], 0, 53248, 99, 1040, 0),
                    511, 324, 26, -1,
                    32752, 2016, 2016, 0,
                    32752, 2047, 2047, 0,
                    0, 11200, -400, 0, 0, 0,
                    0, 46, 0, 0, 0),
            patch(
                    new FtSynthPatch.Wave(waves[24], 1089536, 1155072, 95, 1012, 0),
                    new FtSynthPatch.Wave(waves[29], 0, 24576, 112, 1017, 0),
                    511, 324, 28, -1,
                    16000, 2016, 2016, 0,
                    32752, 2047, 2047, 0,
                    0, 11200, -400, 0, 89, 464,
                    0, 46, 0, 0, 0)
        });
    }

    private static FtPresetBank.Preset bank121Program99(byte[][] waves) {
        return new FtPresetBank.Preset(21, new int[] {56, 68, 76, 88, 108}, new FtSynthPatch[] {
            patch(
                    new FtSynthPatch.Wave(waves[31], 5181440, 5869568, 54, 995, 0),
                    new FtSynthPatch.Wave(waves[102], 0, 23994368, 60, 1026, 0),
                    511, 324, 22, -1,
                    32752, 2042, 2008, 10240,
                    32752, 2023, 2023, 6144,
                    0, 3200, -700, 440, 24, 0,
                    0, 46, 0, 0, 0),
            patch(
                    new FtSynthPatch.Wave(waves[33], 2629632, 2973696, 66, 995, 0),
                    new FtSynthPatch.Wave(waves[102], 0, 23994368, 60, 1026, 0),
                    511, 324, 23, -1,
                    32752, 2042, 2008, 10240,
                    32752, 2026, 2026, 6144,
                    0, 1600, -539, 520, 57, 80,
                    0, 46, 0, 0, 0),
            patch(
                    new FtSynthPatch.Wave(waves[34], 1630208, 1802240, 78, 995, 0),
                    new FtSynthPatch.Wave(waves[103], 0, 23650304, 72, 1029, 0),
                    511, 324, 24, -1,
                    16000, 2042, 2008, 10240,
                    32752, 2036, 2036, 6144,
                    0, 1600, -700, 520, 69, 288,
                    0, 46, 0, 0, 0),
            patch(
                    new FtSynthPatch.Wave(waves[35], 339968, 425984, 90, 995, 0),
                    new FtSynthPatch.Wave(waves[104], 0, 11825152, 84, 1029, 0),
                    511, 324, 23, -1,
                    32752, 2042, 2008, 10240,
                    32752, 2035, 2036, 6144,
                    0, 1600, -700, 480, 0, 0,
                    0, 46, 0, 0, 0),
            patch(
                    new FtSynthPatch.Wave(waves[36], 77824, 135168, 98, 1052, 0),
                    new FtSynthPatch.Wave(waves[104], 0, 11825152, 84, 1029, 0),
                    511, 324, 20, -1,
                    32752, 2042, 2008, 10240,
                    32752, 2036, 2036, 6144,
                    0, 160, -700, 600, 89, 160,
                    0, 46, 0, 0, 0)
        });
    }

    private static FtPresetBank.Preset bank121Program100(byte[][] waves) {
        return new FtPresetBank.Preset(21, new int[] {72, 88, 108}, new FtSynthPatch[] {
            patch(
                    new FtSynthPatch.Wave(waves[105], 0, 17502208, 70, 1028, 0),
                    new FtSynthPatch.Wave(waves[91], 0, 163840, 79, 1008, 0),
                    511, 128, 38, -1,
                    32752, 2032, 2014, 0,
                    32704, 2044, 2047, 31744,
                    0, 6400, -1000, 560, 0, 0,
                    0, 42, 0, 0, 0),
            patch(
                    new FtSynthPatch.Wave(waves[106], 0, 8753152, 82, 1028, 0),
                    new FtSynthPatch.Wave(waves[108], 0, 6635520, 72, 1048, 0),
                    511, 100, 34, -1,
                    32752, 2032, 2014, 0,
                    32752, 2044, 2047, 31744,
                    0, 8000, -1024, 560, 0, 0,
                    0, 42, 0, 0, 0),
            patch(
                    new FtSynthPatch.Wave(waves[106], 0, 8753152, 82, 1028, 0),
                    new FtSynthPatch.Wave(waves[93], 0, 36864, 105, 1014, 0),
                    511, 100, 34, -1,
                    32752, 2032, 2014, 0,
                    32752, 2047, 2047, 31744,
                    0, 6400, -1024, 560, 89, 832,
                    0, 42, 0, 0, 0)
        });
    }

    private static FtPresetBank.Preset bank121Program101(byte[][] waves) {
        return new FtPresetBank.Preset(21, new int[] {60, 88, 108}, new FtSynthPatch[] {
            patch(
                    new FtSynthPatch.Wave(waves[107], 0, 13271040, 60, 1043, 0),
                    new FtSynthPatch.Wave(waves[107], 0, 13271040, 60, 1043, 0),
                    511, 508, 10, -1,
                    160, 2047, 2012, 31744,
                    32, 2000, 2047, 2048,
                    0, 480, -200, 1160, 0, 0,
                    0, 46, 0, 0, 0),
            patch(
                    new FtSynthPatch.Wave(waves[108], 0, 6635520, 72, 1044, 0),
                    new FtSynthPatch.Wave(waves[108], 0, 6635520, 72, 1044, 0),
                    511, 508, 11, -1,
                    160, 2047, 2012, 31744,
                    32, 2000, 2047, 2048,
                    0, 480, -800, 1200, 0, 0,
                    0, 46, 0, 0, 0),
            patch(
                    new FtSynthPatch.Wave(waves[109], 0, 2633728, 88, 1044, 0),
                    new FtSynthPatch.Wave(waves[109], 0, 2633728, 88, 1044, 0),
                    511, 508, 10, -1,
                    160, 2047, 2012, 31744,
                    32, 2000, 2047, 4096,
                    0, 480, -800, 1200, 0, 0,
                    0, 46, 0, 0, 0)
        });
    }

    private static FtPresetBank.Preset bank121Program102(byte[][] waves) {
        return new FtPresetBank.Preset(21, new int[] {80, 108}, new FtSynthPatch[] {
            patch(
                    new FtSynthPatch.Wave(waves[105], 0, 17502208, 70, 1028, 0),
                    new FtSynthPatch.Wave(waves[131], 0, 339968, 67, 1051, 0),
                    511, 188, 30, -1,
                    32752, 2016, 2028, 23552,
                    32752, 1800, 2047, 3072,
                    0, 800, -1000, 920, 0, 0,
                    0, 33, 2, 80, 0),
            patch(
                    new FtSynthPatch.Wave(waves[106], 0, 8753152, 82, 1028, 0),
                    new FtSynthPatch.Wave(waves[134], 0, 163840, 79, 1014, 0),
                    511, 188, 32, -1,
                    32752, 2016, 2028, 23552,
                    32752, 1800, 2047, 3072,
                    0, 800, -1000, 920, 0, 0,
                    0, 33, 2, 80, 0)
        });
    }

    private static FtPresetBank.Preset bank121Program103(byte[][] waves) {
        return new FtPresetBank.Preset(21, new int[] {56, 68, 80, 84, 96, 108}, new FtSynthPatch[] {
            patch(
                    new FtSynthPatch.Wave(waves[31], 5181440, 5869568, 54, 995, 0),
                    new FtSynthPatch.Wave(waves[95], 0, 16302080, 78, 1005, 0),
                    511, 120, 29, -1,
                    3200, 2012, 2025, 17408,
                    8000, 2040, 2047, 17408,
                    0, 960, -800, 600, 0, 0,
                    0, 46, 0, 0, 0),
            patch(
                    new FtSynthPatch.Wave(waves[33], 2629632, 2973696, 66, 995, 0),
                    new FtSynthPatch.Wave(waves[95], 0, 16302080, 78, 1005, 0),
                    511, 120, 27, -1,
                    3200, 2012, 2025, 17408,
                    8000, 2040, 2047, 17408,
                    0, 640, -1024, 600, 0, 0,
                    0, 46, 0, 0, 0),
            patch(
                    new FtSynthPatch.Wave(waves[34], 1630208, 1802240, 78, 995, 0),
                    new FtSynthPatch.Wave(waves[96], 0, 12541952, 95, 1006, 0),
                    511, 120, 20, -1,
                    3200, 2012, 2025, 17408,
                    8000, 2040, 2047, 17408,
                    0, 800, -1024, 800, 0, 0,
                    0, 46, 0, 0, 0),
            patch(
                    new FtSynthPatch.Wave(waves[35], 339968, 425984, 90, 995, 0),
                    new FtSynthPatch.Wave(waves[96], 0, 12541952, 95, 1006, 0),
                    511, 120, 22, -1,
                    3200, 2012, 2025, 17408,
                    8000, 2040, 2047, 17408,
                    0, 5440, -749, 600, 0, 0,
                    0, 46, 0, 0, 0),
            patch(
                    new FtSynthPatch.Wave(waves[36], 77824, 135168, 98, 1052, 0),
                    new FtSynthPatch.Wave(waves[96], 0, 12541952, 95, 1006, 0),
                    511, 120, 29, -1,
                    3200, 2012, 2025, 17408,
                    8000, 2040, 2047, 17408,
                    0, 816, -1024, 600, 0, 0,
                    0, 46, 0, 0, 0),
            patch(
                    new FtSynthPatch.Wave(waves[147], 0, 36864, 105, 1014, 0),
                    new FtSynthPatch.Wave(waves[97], 0, 12070912, 102, 1003, 0),
                    511, 120, 32, -1,
                    3200, 2012, 2025, 17408,
                    8000, 2040, 2047, 17408,
                    0, 800, -1024, 600, 0, 0,
                    0, 46, 0, 0, 0)
        });
    }

    private static FtPresetBank.Preset bank121Program104(byte[][] waves) {
        return new FtPresetBank.Preset(21, new int[] {60, 68, 80, 88, 108}, new FtSynthPatch[] {
            patch(
                    new FtSynthPatch.Wave(waves[31], 5181440, 5869568, 54, 995, 0),
                    new FtSynthPatch.Wave(waves[33], 2629632, 2973696, 66, 1000, 0),
                    511, 100, 23, -1,
                    32752, 2040, 2028, 0,
                    800, 2026, 2026, 6144,
                    0, 960, -1000, 1040, 0, 0,
                    3, 40, 80, 0, 0),
            patch(
                    new FtSynthPatch.Wave(waves[33], 2629632, 2973696, 66, 995, 0),
                    new FtSynthPatch.Wave(waves[33], 2629632, 2973696, 66, 999, 0),
                    511, 188, 20, -1,
                    4800, 2040, 2028, 0,
                    800, 2026, 2026, 6144,
                    0, 1120, -1000, 1040, 61, 0,
                    3, 40, 80, 0, 0),
            patch(
                    new FtSynthPatch.Wave(waves[34], 1630208, 1802240, 78, 995, 0),
                    new FtSynthPatch.Wave(waves[34], 1630208, 1802240, 78, 1000, 0),
                    511, 208, 18, -1,
                    4480, 2040, 2028, 0,
                    1600, 2026, 2026, 6144,
                    0, 1120, -1000, 1040, 69, 0,
                    3, 40, 80, 0, 0),
            patch(
                    new FtSynthPatch.Wave(waves[35], 339968, 425984, 90, 995, 0),
                    new FtSynthPatch.Wave(waves[34], 1630208, 1802240, 78, 1000, 0),
                    511, 508, 14, -1,
                    4480, 2040, 2028, 0,
                    1600, 2026, 2026, 6144,
                    0, 1600, -1000, 1040, 77, 0,
                    3, 40, 80, 0, 0),
            patch(
                    new FtSynthPatch.Wave(waves[36], 77824, 135168, 98, 1052, 0),
                    new FtSynthPatch.Wave(waves[35], 339968, 425984, 90, 1000, 0),
                    511, 344, 16, -1,
                    4480, 2040, 2028, 0,
                    1600, 2026, 2026, 6144,
                    0, 1120, -1000, 1040, 89, 96,
                    3, 46, 80, 0, 0)
        });
    }

    private static FtPresetBank.Preset bank121Program105(byte[][] waves) {
        return new FtPresetBank.Preset(21, new int[] {56, 68, 76, 88, 108}, new FtSynthPatch[] {
            patch(
                    new FtSynthPatch.Wave(waves[31], 5181440, 5869568, 54, 995, 0),
                    new FtSynthPatch.Wave(waves[33], 2629632, 2973696, 66, 1000, 0),
                    511, 260, 63, -1,
                    32752, 2035, 1892, 0,
                    32752, 1980, 2000, 4096,
                    2, 4960, -1000, 440, 36, 64,
                    2, 46, 0, 0, 1),
            patch(
                    new FtSynthPatch.Wave(waves[33], 2629632, 2973696, 66, 995, 0),
                    new FtSynthPatch.Wave(waves[34], 1630208, 1802240, 78, 1000, 0),
                    511, 108, 57, -1,
                    32752, 2035, 1892, 0,
                    32752, 1980, 2000, 4096,
                    2, 3680, -1000, 440, 57, 320,
                    2, 46, 3, 0, 1),
            patch(
                    new FtSynthPatch.Wave(waves[34], 1630208, 1802240, 78, 995, 0),
                    new FtSynthPatch.Wave(waves[35], 339968, 425984, 90, 1000, 0),
                    511, 108, 49, -1,
                    32752, 2035, 1892, 0,
                    32752, 1980, 2000, 4096,
                    2, 3648, -1000, 440, 69, 144,
                    2, 46, 3, 0, 0),
            patch(
                    new FtSynthPatch.Wave(waves[35], 339968, 425984, 90, 995, 0),
                    new FtSynthPatch.Wave(waves[36], 77824, 135168, 98, 1057, 0),
                    511, 44, 42, -1,
                    32752, 2035, 1892, 0,
                    32752, 1980, 2000, 4096,
                    2, 3680, -1000, 440, 77, 304,
                    2, 46, 3, 0, 1),
            patch(
                    new FtSynthPatch.Wave(waves[36], 77824, 135168, 98, 1052, 0),
                    new FtSynthPatch.Wave(waves[35], 339968, 425984, 90, 1000, 0),
                    511, 108, 33, -1,
                    32752, 2035, 1892, 0,
                    32752, 1980, 2000, 4096,
                    2, 2400, -1000, 440, 89, 160,
                    2, 46, 3, 0, 1)
        });
    }

    private static FtPresetBank.Preset bank121Program106(byte[][] waves) {
        return new FtPresetBank.Preset(21, new int[] {52, 64, 72, 108}, new FtSynthPatch[] {
            patch(
                    new FtSynthPatch.Wave(waves[148], 1282048, 1966080, 55, 1048, 0),
                    new FtSynthPatch.Wave(waves[149], 757760, 1097728, 67, 1042, 0),
                    511, 508, 20, -1,
                    32752, 2023, 1995, 0,
                    32752, 1870, 2005, 5120,
                    0, 1600, -1024, 880, 0, 0,
                    0, 46, 0, 0, 0),
            patch(
                    new FtSynthPatch.Wave(waves[149], 757760, 1097728, 67, 1041, 0),
                    new FtSynthPatch.Wave(waves[148], 1282048, 1966080, 55, 1049, 0),
                    511, 200, 30, -1,
                    32752, 2018, 1990, 0,
                    32752, 1870, 2005, 5120,
                    0, 1280, -1024, 920, 0, 0,
                    0, 46, 0, 0, 0),
            patch(
                    new FtSynthPatch.Wave(waves[150], 520192, 692224, 78, 995, 0),
                    new FtSynthPatch.Wave(waves[149], 757760, 1097728, 67, 1042, 0),
                    344, 511, 26, -1,
                    32752, 2012, 1980, 0,
                    32752, 1870, 2005, 5120,
                    0, 2400, -1024, 800, 65, 320,
                    0, 46, 0, 0, 0),
            patch(
                    new FtSynthPatch.Wave(waves[151], 471040, 552960, 91, 1004, 0),
                    new FtSynthPatch.Wave(waves[150], 520192, 692224, 78, 996, 0),
                    511, 324, 20, -1,
                    32752, 2008, 1977, 0,
                    32752, 1870, 2005, 5120,
                    0, 4432, -1000, 800, 0, 0,
                    0, 46, 0, 0, 0)
        });
    }

    private static FtPresetBank.Preset bank121Program107(byte[][] waves) {
        return new FtPresetBank.Preset(21, new int[] {64, 68, 76, 108}, new FtSynthPatch[] {
            patch(
                    new FtSynthPatch.Wave(waves[148], 1282048, 1966080, 55, 1048, 0),
                    new FtSynthPatch.Wave(waves[149], 757760, 1097728, 67, 1042, 0),
                    344, 511, 36, -1,
                    32752, 2008, 2008, 0,
                    32752, 32, 2047, 12288,
                    0, 1600, -700, 600, 0, 0,
                    0, 46, 0, 0, 0),
            patch(
                    new FtSynthPatch.Wave(waves[149], 757760, 1097728, 67, 1041, 0),
                    new FtSynthPatch.Wave(waves[150], 520192, 692224, 78, 996, 0),
                    511, 228, 38, -1,
                    32752, 2008, 2008, 0,
                    32752, 32, 2047, 12288,
                    0, 2240, -700, 600, 0, 0,
                    0, 46, 0, 0, 0),
            patch(
                    new FtSynthPatch.Wave(waves[150], 520192, 692224, 78, 995, 0),
                    new FtSynthPatch.Wave(waves[149], 757760, 1097728, 67, 1042, 0),
                    511, 508, 24, -1,
                    32752, 2008, 2008, 0,
                    32752, 32, 2047, 12288,
                    0, 2400, -700, 480, 0, 0,
                    0, 46, 0, 0, 0),
            patch(
                    new FtSynthPatch.Wave(waves[151], 471040, 552960, 91, 1004, 0),
                    new FtSynthPatch.Wave(waves[150], 520192, 692224, 78, 996, 0),
                    232, 511, 49, -1,
                    32752, 2008, 2008, 0,
                    32752, 32, 2000, 12288,
                    0, 4432, -830, 80, 0, 0,
                    0, 46, 0, 0, 0)
        });
    }

    private static FtPresetBank.Preset bank121Program108(byte[][] waves) {
        return new FtPresetBank.Preset(21, new int[] {84, 108}, new FtSynthPatch[] {
            patch(
                    new FtSynthPatch.Wave(waves[21], 1142784, 1302528, 80, 1037, 0),
                    new FtSynthPatch.Wave(waves[11], 4096, 135168, 83, 1018, 0),
                    511, 240, 28, -1,
                    32752, 2028, 1970, 0,
                    32752, 1800, 2047, 5120,
                    0, 640, -1024, 1120, 36, 32,
                    0, 46, 0, 0, 0),
            patch(
                    new FtSynthPatch.Wave(waves[23], 442368, 524288, 91, 1004, 0),
                    new FtSynthPatch.Wave(waves[13], 4096, 36864, 107, 1016, 0),
                    511, 240, 36, -1,
                    32752, 2028, 1970, 0,
                    32752, 1800, 2047, 5120,
                    0, 960, -1000, 1120, 0, 0,
                    0, 46, 0, 0, 0)
        });
    }

    private static FtPresetBank.Preset bank121Program109(byte[][] waves) {
        return new FtPresetBank.Preset(21, new int[] {64, 76, 88, 108}, new FtSynthPatch[] {
            patch(
                    new FtSynthPatch.Wave(waves[117], 606208, 692224, 90, 995, 0),
                    new FtSynthPatch.Wave(waves[111], 0, 684032, 55, 1063, 0),
                    511, 508, 16, -1,
                    6400, 1772, 1844, 29696,
                    32752, 2040, 2000, 2048,
                    0, 11200, -700, 0, 0, 0,
                    3, 46, 34, 0, 0),
            patch(
                    new FtSynthPatch.Wave(waves[117], 606208, 692224, 90, 995, 0),
                    new FtSynthPatch.Wave(waves[112], 0, 335872, 67, 1044, 0),
                    511, 508, 21, -1,
                    6400, 1772, 1844, 29696,
                    32752, 2040, 2000, 2048,
                    0, 11200, -700, 0, 65, 528,
                    3, 46, 34, 0, 0),
            patch(
                    new FtSynthPatch.Wave(waves[118], 118784, 159744, 103, 1004, 0),
                    new FtSynthPatch.Wave(waves[113], 0, 163840, 79, 1019, 0),
                    511, 508, 16, -1,
                    6400, 1772, 1844, 29696,
                    32752, 2040, 2000, 2048,
                    0, 11200, -700, 0, 77, 272,
                    3, 46, 34, 0, 0),
            patch(
                    new FtSynthPatch.Wave(waves[118], 118784, 159744, 103, 1004, 0),
                    new FtSynthPatch.Wave(waves[114], 0, 77824, 92, 1025, 0),
                    511, 508, 12, -1,
                    6400, 1772, 1844, 29696,
                    32752, 2040, 2000, 2048,
                    0, 11200, -700, 0, 89, 176,
                    3, 46, 34, 0, 0)
        });
    }

    private static FtPresetBank.Preset bank121Program110(byte[][] waves) {
        return new FtPresetBank.Preset(21, new int[] {68, 80, 92, 108}, new FtSynthPatch[] {
            patch(
                    new FtSynthPatch.Wave(waves[90], 0, 344064, 66, 995, 0),
                    new FtSynthPatch.Wave(waves[91], 0, 163840, 79, 1004, 0),
                    511, 208, 27, -1,
                    1920, 1952, 1700, 29696,
                    16000, 2032, 2000, 17408,
                    0, 3200, -1024, 1000, 36, 96,
                    3, 50, 34, 0, 0),
            patch(
                    new FtSynthPatch.Wave(waves[91], 0, 163840, 79, 1004, 0),
                    new FtSynthPatch.Wave(waves[92], 0, 77824, 92, 1013, 0),
                    511, 344, 25, -1,
                    3200, 1952, 1700, 29696,
                    16000, 2032, 2000, 17408,
                    0, 640, -1024, 960, 69, 240,
                    3, 50, 34, 0, 0),
            patch(
                    new FtSynthPatch.Wave(waves[92], 0, 77824, 92, 1010, 0),
                    new FtSynthPatch.Wave(waves[93], 0, 36864, 105, 1016, 0),
                    511, 208, 30, -1,
                    3200, 1952, 1700, 29696,
                    16000, 2032, 2000, 17408,
                    0, 6032, -1024, 600, 81, 0,
                    3, 50, 34, 0, 0),
            patch(
                    new FtSynthPatch.Wave(waves[93], 0, 36864, 105, 1014, 0),
                    new FtSynthPatch.Wave(waves[92], 0, 77824, 92, 1013, 0),
                    511, 208, 63, -1,
                    3200, 1952, 1694, 29696,
                    16000, 2032, 2000, 17408,
                    0, 1600, -1024, 600, 93, 352,
                    3, 50, 34, 0, 0)
        });
    }

    private static FtPresetBank.Preset bank121Program111(byte[][] waves) {
        return new FtPresetBank.Preset(21, new int[] {56, 68, 76, 88, 92, 108}, new FtSynthPatch[] {
            patch(
                    new FtSynthPatch.Wave(waves[117], 606208, 692224, 90, 995, 0),
                    new FtSynthPatch.Wave(waves[74], 0, 1101824, 46, 1004, 0),
                    511, 108, 22, -1,
                    6400, 1228, 1500, 29696,
                    8000, 2047, 2047, 16384,
                    0, 448, -270, 320, 0, 0,
                    0, 60, 1, 20, 2),
            patch(
                    new FtSynthPatch.Wave(waves[117], 606208, 692224, 90, 995, 0),
                    new FtSynthPatch.Wave(waves[76], 0, 331776, 67, 1016, 0),
                    511, 108, 23, -1,
                    6400, 1228, 1500, 29696,
                    8000, 2047, 2047, 16384,
                    0, 448, -270, 320, 0, 0,
                    0, 60, 1, 20, 2),
            patch(
                    new FtSynthPatch.Wave(waves[118], 118784, 159744, 103, 1004, 0),
                    new FtSynthPatch.Wave(waves[76], 0, 331776, 67, 1016, 0),
                    511, 324, 15, -1,
                    6400, 1228, 1500, 29696,
                    8000, 2047, 2047, 16384,
                    0, 320, -270, 360, 0, 0,
                    0, 60, 1, 10, 2),
            patch(
                    new FtSynthPatch.Wave(waves[118], 118784, 159744, 103, 1004, 0),
                    new FtSynthPatch.Wave(waves[77], 0, 163840, 79, 1004, 0),
                    511, 188, 27, -1,
                    6400, 1228, 1500, 29696,
                    8000, 2047, 2047, 16384,
                    0, 1120, -800, 400, 0, 0,
                    0, 60, 1, 20, 2),
            patch(
                    new FtSynthPatch.Wave(waves[118], 118784, 159744, 103, 1004, 0),
                    new FtSynthPatch.Wave(waves[78], 0, 77824, 92, 1010, 0),
                    511, 228, 33, -1,
                    6400, 1228, 1500, 29696,
                    8000, 2047, 2047, 16384,
                    0, 320, -749, 280, 0, 0,
                    0, 60, 0, 20, 2),
            patch(
                    new FtSynthPatch.Wave(waves[118], 118784, 159744, 103, 1004, 0),
                    new FtSynthPatch.Wave(waves[79], 0, 36864, 105, 1014, 0),
                    511, 108, 62, -1,
                    6400, 1228, 1500, 29696,
                    8000, 2047, 2047, 16384,
                    0, 448, -1000, 280, 0, 0,
                    0, 60, 0, 20, 2)
        });
    }

    private static FtPresetBank.Preset bank121Program112(byte[][] waves) {
        return new FtPresetBank.Preset(21, new int[] {108}, new FtSynthPatch[] {
            patch(
                    new FtSynthPatch.Wave(waves[30], 0, 2592768, 83, 1054, 0),
                    new FtSynthPatch.Wave(waves[30], 0, 2592768, 83, 1056, 0),
                    511, 508, 20, -1,
                    32752, 2032, 2010, 0,
                    19200, 2016, 2047, 8192,
                    2, 2400, -470, 0, 0, 0,
                    0, 46, 0, 0, 0)
        });
    }

    private static FtPresetBank.Preset bank121Program113(byte[][] waves) {
        return new FtPresetBank.Preset(21, new int[] {108}, new FtSynthPatch[] {
            patch(
                    new FtSynthPatch.Wave(waves[152], 13504512, 13590528, 75, 1024, 0),
                    new FtSynthPatch.Wave(waves[152], 13504512, 13590528, 75, 1027, 0),
                    511, 508, 14, -1,
                    32752, 1976, 1044, 0,
                    32752, 1980, 2000, 0,
                    0, 640, -1024, 1000, 0, 0,
                    0, 46, 0, 0, 0)
        });
    }

    private static FtPresetBank.Preset bank121Program114(byte[][] waves) {
        return new FtPresetBank.Preset(21, new int[] {108}, new FtSynthPatch[] {
            patch(
                    new FtSynthPatch.Wave(waves[153], 10854400, 11104256, 84, 1024, 0),
                    new FtSynthPatch.Wave(waves[153], 10854400, 11104256, 84, 1030, 0),
                    511, 324, 34, -1,
                    32752, 2020, 2003, 0,
                    32752, 1976, 2005, 11264,
                    0, 3200, -539, 480, 36, 0,
                    0, 46, 0, 0, 0)
        });
    }

    private static FtPresetBank.Preset bank121Program115(byte[][] waves) {
        return new FtPresetBank.Preset(21, new int[] {108}, new FtSynthPatch[] {
            patch(
                    new FtSynthPatch.Wave(waves[154], 7159808, 7196672, 65, 1024, 0),
                    new FtSynthPatch.Wave(waves[154], 7159808, 7196672, 65, 1024, 0),
                    511, 508, 20, -1,
                    32752, 1680, 1100, 0,
                    32752, 2016, 2047, 10240,
                    0, 640, -1024, 480, 0, 0,
                    0, 46, 0, 0, 0)
        });
    }

    private static FtPresetBank.Preset bank121Program116(byte[][] waves) {
        return new FtPresetBank.Preset(21, new int[] {108}, new FtSynthPatch[] {
            patch(
                    new FtSynthPatch.Wave(waves[155], 3420160, 4861952, 96, 1024, 0),
                    new FtSynthPatch.Wave(waves[155], 3420160, 4861952, 96, 1024, 0),
                    511, 508, 20, -1,
                    16000, 1948, 1948, 0,
                    32752, 2047, 2047, 0,
                    0, 8000, -700, 0, 0, 0,
                    0, 46, 0, 0, 0)
        });
    }

    private static FtPresetBank.Preset bank121Program117(byte[][] waves) {
        return new FtPresetBank.Preset(21, new int[] {108}, new FtSynthPatch[] {
            patch(
                    new FtSynthPatch.Wave(waves[155], 3420160, 4861952, 96, 1024, 0),
                    new FtSynthPatch.Wave(waves[155], 3420160, 4861952, 96, 1026, 0),
                    511, 508, 20, -1,
                    32752, 1910, 1910, 0,
                    32752, 2047, 2047, 0,
                    0, 16384, -1024, 0, 0, 0,
                    0, 46, 0, 0, 0)
        });
    }

    private static FtPresetBank.Preset bank121Program118(byte[][] waves) {
        return new FtPresetBank.Preset(21, new int[] {108}, new FtSynthPatch[] {
            patch(
                    new FtSynthPatch.Wave(waves[156], 1175552, 1355776, 88, 1043, 0),
                    new FtSynthPatch.Wave(waves[156], 1175552, 1355776, 88, 1046, 0),
                    511, 324, 23, -1,
                    32752, 1970, 1970, 0,
                    32752, 1920, 2047, 0,
                    0, 640, -1024, 1000, 0, 0,
                    2, 6, 293, 0, 0)
        });
    }

    private static FtPresetBank.Preset bank121Program119(byte[][] waves) {
        return new FtPresetBank.Preset(21, new int[] {108}, new FtSynthPatch[] {
            patch(
                    new FtSynthPatch.Wave(waves[136], 0, 11350016, 60, 1024, 0),
                    new FtSynthPatch.Wave(waves[136], 0, 11350016, 60, 1024, 0),
                    511, 508, 8, -1,
                    112, 0, 1408, 0,
                    160, 1960, 2000, 31744,
                    0, 3200, -1024, 920, 0, 0,
                    0, 46, 0, 0, 0)
        });
    }

    private static FtPresetBank.Preset bank121Program120(byte[][] waves) {
        return new FtPresetBank.Preset(21, new int[] {108}, new FtSynthPatch[] {
            patch(
                    new FtSynthPatch.Wave(waves[136], 0, 11350016, 72, 1024, 0),
                    new FtSynthPatch.Wave(waves[136], 0, 11350016, 72, 1024, 0),
                    511, 0, 25, -1,
                    32752, 1820, 1700, 0,
                    32752, 2047, 2047, 0,
                    0, 16384, -1024, 0, 0, 0,
                    3, 18, -512, 0, 0)
        });
    }

    private static FtPresetBank.Preset bank121Program121(byte[][] waves) {
        return new FtPresetBank.Preset(21, new int[] {108}, new FtSynthPatch[] {
            patch(
                    new FtSynthPatch.Wave(waves[157], 0, 3796992, 78, 998, 0),
                    new FtSynthPatch.Wave(waves[157], 0, 3796992, 78, 998, 0),
                    511, 508, 27, -1,
                    6400, 1968, 1824, 0,
                    32752, 1950, 2047, 28672,
                    2, 640, -300, 1240, 0, 0,
                    2, 7, 0, 430, 0)
        });
    }

    private static FtPresetBank.Preset bank121Program122(byte[][] waves) {
        return new FtPresetBank.Preset(21, new int[] {108}, new FtSynthPatch[] {
            patch(
                    new FtSynthPatch.Wave(waves[136], 0, 11350016, 60, 1024, 0),
                    new FtSynthPatch.Wave(waves[158], 8192, 53248, 74, 1008, 1),
                    511, 160, 60, -1,
                    64, 2040, 1990, 0,
                    32752, 2047, 2047, 20480,
                    0, 1600, -1024, 320, 0, 0,
                    0, 420, 80, 0, 0)
        });
    }

    private static FtPresetBank.Preset bank121Program123(byte[][] waves) {
        return new FtPresetBank.Preset(21, new int[] {108}, new FtSynthPatch[] {
            patch(
                    new FtSynthPatch.Wave(waves[11], 4096, 135168, 43, 1012, 0),
                    new FtSynthPatch.Wave(waves[11], 4096, 135168, 43, 1012, 0),
                    511, 508, 10, -1,
                    800, 1980, 1950, 0,
                    8000, 1952, 2000, 17408,
                    1, 1280, -1024, -40, 0, 0,
                    0, 100, 79, 0, 2)
        });
    }

    private static FtPresetBank.Preset bank121Program124(byte[][] waves) {
        return new FtPresetBank.Preset(21, new int[] {108}, new FtSynthPatch[] {
            patch(
                    new FtSynthPatch.Wave(waves[30], 0, 2592768, 56, 1054, 0),
                    new FtSynthPatch.Wave(waves[30], 0, 2592768, 56, 1054, 0),
                    511, 508, 10, -1,
                    32752, 952, 1044, 31744,
                    32752, 1920, 2000, 31744,
                    0, 6400, -1024, 240, 0, 0,
                    1, 140, 39, 0, 0)
        });
    }

    private static FtPresetBank.Preset bank121Program125(byte[][] waves) {
        return new FtPresetBank.Preset(21, new int[] {108}, new FtSynthPatch[] {
            patch(
                    new FtSynthPatch.Wave(waves[159], 0, 4497408, 76, 1024, 0),
                    new FtSynthPatch.Wave(waves[159], 0, 4497408, 76, 1024, 0),
                    511, 160, 14, -1,
                    160, 1680, 1856, 31744,
                    32752, 2047, 2047, 0,
                    0, 16384, -1024, 0, 0, 0,
                    0, 20, 26, 0, 0)
        });
    }

    private static FtPresetBank.Preset bank121Program126(byte[][] waves) {
        return new FtPresetBank.Preset(21, new int[] {108}, new FtSynthPatch[] {
            patch(
                    new FtSynthPatch.Wave(waves[136], 0, 11350016, 60, 1024, 0),
                    new FtSynthPatch.Wave(waves[158], 8192, 53248, 74, 1008, 1),
                    511, 208, 63, -1,
                    160, 2010, 1928, 26624,
                    32752, 2047, 2047, 18432,
                    2, 1280, -1448, 80, 0, 0,
                    1, 150, 130, 200, 0)
        });
    }

    private static FtPresetBank.Preset bank121Program127(byte[][] waves) {
        return new FtPresetBank.Preset(21, new int[] {108}, new FtSynthPatch[] {
            patch(
                    new FtSynthPatch.Wave(waves[136], 0, 11350016, 60, 1024, 0),
                    new FtSynthPatch.Wave(waves[158], 8192, 53248, 74, 1008, 1),
                    511, 508, 12, -1,
                    32752, 2005, 1793, 0,
                    32752, 2000, 2000, 0,
                    0, 640, -1000, 1200, 0, 0,
                    2, 1, 80, 511, 0)
        });
    }

    private static FtPresetBank.Preset bank120Program35(byte[][] waves) {
        return new FtPresetBank.Preset(35, new int[] {35}, new FtSynthPatch[] {
            patch(
                    new FtSynthPatch.Wave(waves[101], 8351744, 11259904, 66, 1024, 0),
                    new FtSynthPatch.Wave(waves[101], 8351744, 11259904, 66, 1024, 0),
                    511, 508, 36, 60,
                    32752, 1820, 1820, 0,
                    32752, 2047, 2047, 31744,
                    0, 16384, -1024, 0, 0, 0,
                    2, 90, 53, 0, 0)
        });
    }

    private static FtPresetBank.Preset bank120Program36(byte[][] waves) {
        return new FtPresetBank.Preset(36, new int[] {36}, new FtSynthPatch[] {
            patch(
                    new FtSynthPatch.Wave(waves[101], 8351744, 11259904, 69, 1024, 0),
                    new FtSynthPatch.Wave(waves[101], 8351744, 11259904, 69, 1024, 0),
                    511, 508, 31, 60,
                    32752, 1820, 1820, 0,
                    32752, 2047, 2047, 31744,
                    0, 16384, -1024, 0, 0, 0,
                    2, 80, 166, 0, 0)
        });
    }

    private static FtPresetBank.Preset bank120Program37(byte[][] waves) {
        return new FtPresetBank.Preset(37, new int[] {37}, new FtSynthPatch[] {
            patch(
                    new FtSynthPatch.Wave(waves[160], 4808704, 4874240, 62, 1024, 0),
                    new FtSynthPatch.Wave(waves[160], 4808704, 4874240, 62, 1024, 0),
                    511, 508, 23, 60,
                    32752, 1740, 1736, 0,
                    32752, 2047, 2047, 31744,
                    0, 16384, -1024, 0, 0, 0,
                    2, 30, 0, 0, 0)
        });
    }

    private static FtPresetBank.Preset bank120Program38(byte[][] waves) {
        return new FtPresetBank.Preset(38, new int[] {38}, new FtSynthPatch[] {
            patch(
                    new FtSynthPatch.Wave(waves[161], 27357184, 27377664, 60, 1024, 0),
                    new FtSynthPatch.Wave(waves[161], 27357184, 27377664, 60, 1024, 0),
                    511, 324, 49, 60,
                    22400, 1932, 1932, 0,
                    32752, 2047, 2047, 31744,
                    0, 14544, -1448, 0, 0, 0,
                    0, 40, 0, 0, 0)
        });
    }

    private static FtPresetBank.Preset bank120Program39(byte[][] waves) {
        return new FtPresetBank.Preset(39, new int[] {39}, new FtSynthPatch[] {
            patch(
                    new FtSynthPatch.Wave(waves[162], 12820480, 12845056, 56, 1024, 0),
                    new FtSynthPatch.Wave(waves[162], 12820480, 12845056, 56, 1024, 0),
                    511, 324, 26, 60,
                    32752, 1920, 1920, 0,
                    32752, 2035, 2035, 8192,
                    0, 4432, -1024, 840, 0, 0,
                    0, 0, 0, 0, 0)
        });
    }

    private static FtPresetBank.Preset bank120Program40(byte[][] waves) {
        return new FtPresetBank.Preset(40, new int[] {40}, new FtSynthPatch[] {
            patch(
                    new FtSynthPatch.Wave(waves[163], 33415168, 33439744, 60, 1024, 0),
                    new FtSynthPatch.Wave(waves[163], 33415168, 33439744, 60, 1024, 0),
                    511, 344, 40, 60,
                    32752, 1952, 1950, 0,
                    32752, 2047, 2047, 31744,
                    0, 12800, -1448, 0, 0, 0,
                    0, 0, 0, 0, 0)
        });
    }

    private static FtPresetBank.Preset bank120Program41(byte[][] waves) {
        return new FtPresetBank.Preset(41, new int[] {41}, new FtSynthPatch[] {
            patch(
                    new FtSynthPatch.Wave(waves[164], 18837504, 25362432, 66, 1024, 0),
                    new FtSynthPatch.Wave(waves[164], 18837504, 25362432, 66, 1024, 0),
                    511, 508, 31, 60,
                    32752, 1908, 1892, 0,
                    32752, 2047, 2047, 31744,
                    0, 16384, -1024, 0, 0, 0,
                    2, 50, 67, 0, 0)
        });
    }

    private static FtPresetBank.Preset bank120Program42(byte[][] waves) {
        return new FtPresetBank.Preset(42, new int[] {42}, new FtSynthPatch[] {
            patch(
                    new FtSynthPatch.Wave(waves[136], 0, 11350016, 65, 1024, 0),
                    new FtSynthPatch.Wave(waves[136], 0, 11350016, 65, 1024, 0),
                    511, 508, 21, 60,
                    32752, 1740, 1732, 0,
                    32704, 2047, 2047, 31744,
                    2, 8688, -1024, 200, 0, 0,
                    0, 0, 0, 0, 0)
        });
    }

    private static FtPresetBank.Preset bank120Program43(byte[][] waves) {
        return new FtPresetBank.Preset(43, new int[] {43}, new FtSynthPatch[] {
            patch(
                    new FtSynthPatch.Wave(waves[164], 18837504, 25362432, 64, 1024, 0),
                    new FtSynthPatch.Wave(waves[164], 18837504, 25362432, 64, 1024, 0),
                    511, 508, 22, 60,
                    32752, 1880, 1880, 0,
                    32752, 2047, 2047, 31744,
                    0, 16384, -1024, 0, 0, 0,
                    2, 20, 222, 0, 0)
        });
    }

    private static FtPresetBank.Preset bank120Program44(byte[][] waves) {
        return new FtPresetBank.Preset(44, new int[] {44}, new FtSynthPatch[] {
            patch(
                    new FtSynthPatch.Wave(waves[136], 0, 11350016, 60, 1024, 0),
                    new FtSynthPatch.Wave(waves[136], 0, 11350016, 60, 1024, 0),
                    511, 508, 10, 60,
                    32752, 1760, 1760, 0,
                    32704, 2044, 2044, 31744,
                    2, 9600, -1024, 0, 0, 0,
                    3, 0, 238, 0, 0)
        });
    }

    private static FtPresetBank.Preset bank120Program45(byte[][] waves) {
        return new FtPresetBank.Preset(45, new int[] {45}, new FtSynthPatch[] {
            patch(
                    new FtSynthPatch.Wave(waves[164], 18837504, 25362432, 62, 1024, 0),
                    new FtSynthPatch.Wave(waves[164], 18837504, 25362432, 62, 1024, 0),
                    511, 508, 22, 60,
                    32752, 1880, 1880, 0,
                    32752, 2047, 2047, 31744,
                    0, 16384, -1024, 0, 0, 0,
                    2, 5, 110, 0, 0)
        });
    }

    private static FtPresetBank.Preset bank120Program46(byte[][] waves) {
        return new FtPresetBank.Preset(46, new int[] {46}, new FtSynthPatch[] {
            patch(
                    new FtSynthPatch.Wave(waves[136], 0, 11350016, 60, 1024, 0),
                    new FtSynthPatch.Wave(waves[136], 0, 11350016, 60, 1024, 0),
                    511, 508, 14, 60,
                    32752, 2007, 2007, 0,
                    32704, 2045, 2047, 0,
                    0, 4160, -1024, 880, 0, 0,
                    3, 0, 238, 0, 0)
        });
    }

    private static FtPresetBank.Preset bank120Program47(byte[][] waves) {
        return new FtPresetBank.Preset(47, new int[] {47}, new FtSynthPatch[] {
            patch(
                    new FtSynthPatch.Wave(waves[164], 18837504, 25362432, 64, 1024, 0),
                    new FtSynthPatch.Wave(waves[164], 18837504, 25362432, 64, 1024, 0),
                    511, 508, 23, 60,
                    32752, 1880, 1880, 0,
                    32752, 2047, 2047, 31744,
                    0, 16384, -1024, 0, 0, 0,
                    2, 2, 238, 0, 0)
        });
    }

    private static FtPresetBank.Preset bank120Program48(byte[][] waves) {
        return new FtPresetBank.Preset(48, new int[] {48}, new FtSynthPatch[] {
            patch(
                    new FtSynthPatch.Wave(waves[164], 18837504, 25362432, 62, 1024, 0),
                    new FtSynthPatch.Wave(waves[164], 18837504, 25362432, 62, 1024, 0),
                    511, 508, 21, 60,
                    32752, 1880, 1880, 0,
                    32752, 2047, 2047, 31744,
                    0, 16384, -1024, 0, 0, 0,
                    2, 2, 264, 0, 0)
        });
    }

    private static FtPresetBank.Preset bank120Program49(byte[][] waves) {
        return new FtPresetBank.Preset(49, new int[] {49}, new FtSynthPatch[] {
            patch(
                    new FtSynthPatch.Wave(waves[136], 0, 11350016, 74, 1024, 0),
                    new FtSynthPatch.Wave(waves[136], 0, 11350016, 74, 1024, 0),
                    511, 508, 19, 60,
                    32752, 2014, 2014, 0,
                    32752, 2047, 2047, 31744,
                    0, 16384, -1024, 0, 0, 0,
                    0, 46, 0, 0, 0)
        });
    }

    private static FtPresetBank.Preset bank120Program50(byte[][] waves) {
        return new FtPresetBank.Preset(50, new int[] {50}, new FtSynthPatch[] {
            patch(
                    new FtSynthPatch.Wave(waves[164], 18837504, 25362432, 64, 1024, 0),
                    new FtSynthPatch.Wave(waves[164], 18837504, 25362432, 64, 1024, 0),
                    511, 508, 28, 60,
                    32752, 1880, 1880, 0,
                    32704, 2044, 2032, 31744,
                    0, 12800, -1448, 0, 0, 0,
                    2, 1, 480, 0, 0)
        });
    }

    private static FtPresetBank.Preset bank120Program51(byte[][] waves) {
        return new FtPresetBank.Preset(51, new int[] {51}, new FtSynthPatch[] {
            patch(
                    new FtSynthPatch.Wave(waves[165], 17412096, 25628672, 71, 1024, 0),
                    new FtSynthPatch.Wave(waves[165], 17412096, 25628672, 71, 1024, 0),
                    511, 508, 25, 60,
                    32752, 2000, 2000, 0,
                    32704, 2044, 2016, 0,
                    0, 16384, -1024, 0, 0, 0,
                    2, 208, 50, 0, 0)
        });
    }

    private static FtPresetBank.Preset bank120Program52(byte[][] waves) {
        return new FtPresetBank.Preset(52, new int[] {52}, new FtSynthPatch[] {
            patch(
                    new FtSynthPatch.Wave(waves[136], 0, 11350016, 70, 1024, 0),
                    new FtSynthPatch.Wave(waves[136], 0, 11350016, 70, 1024, 0),
                    511, 508, 17, 60,
                    32752, 2003, 2003, 0,
                    9600, 2047, 2047, 18432,
                    0, 3200, -1024, 840, 0, 0,
                    3, 90, 15, 0, 0)
        });
    }

    private static FtPresetBank.Preset bank120Program53(byte[][] waves) {
        return new FtPresetBank.Preset(53, new int[] {53}, new FtSynthPatch[] {
            patch(
                    new FtSynthPatch.Wave(waves[165], 17412096, 25628672, 70, 1024, 0),
                    new FtSynthPatch.Wave(waves[165], 17412096, 25628672, 70, 1024, 0),
                    511, 508, 25, 60,
                    32752, 2004, 2004, 0,
                    32752, 2047, 2047, 31744,
                    0, 14544, -470, 0, 0, 0,
                    2, 0, 100, 0, 0)
        });
    }

    private static FtPresetBank.Preset bank120Program54(byte[][] waves) {
        return new FtPresetBank.Preset(54, new int[] {54}, new FtSynthPatch[] {
            patch(
                    new FtSynthPatch.Wave(waves[166], 23367680, 23429120, 60, 1024, 0),
                    new FtSynthPatch.Wave(waves[166], 23367680, 23429120, 60, 1024, 0),
                    511, 324, 19, 60,
                    32752, 1948, 1948, 0,
                    32752, 2047, 2047, 31744,
                    0, 16384, -1024, 0, 0, 0,
                    0, 0, 0, 0, 0)
        });
    }

    private static FtPresetBank.Preset bank120Program55(byte[][] waves) {
        return new FtPresetBank.Preset(55, new int[] {55}, new FtSynthPatch[] {
            patch(
                    new FtSynthPatch.Wave(waves[136], 0, 11350016, 63, 1024, 0),
                    new FtSynthPatch.Wave(waves[136], 0, 11350016, 63, 1024, 0),
                    511, 508, 18, 60,
                    32752, 2003, 2003, 0,
                    4080, 2020, 2020, 3072,
                    0, 6384, -1024, 692, 0, 0,
                    3, 150, 173, 0, 0)
        });
    }

    private static FtPresetBank.Preset bank120Program56(byte[][] waves) {
        return new FtPresetBank.Preset(56, new int[] {56}, new FtSynthPatch[] {
            patch(
                    new FtSynthPatch.Wave(waves[154], 7159808, 7196672, 65, 1024, 0),
                    new FtSynthPatch.Wave(waves[154], 7159808, 7196672, 65, 1024, 0),
                    511, 508, 18, 60,
                    32752, 1928, 1928, 0,
                    32752, 2047, 2047, 31744,
                    0, 16384, -1024, 0, 0, 0,
                    0, 0, 0, 0, 0)
        });
    }

    private static FtPresetBank.Preset bank120Program57(byte[][] waves) {
        return new FtPresetBank.Preset(57, new int[] {57}, new FtSynthPatch[] {
            patch(
                    new FtSynthPatch.Wave(waves[136], 0, 11350016, 71, 1024, 0),
                    new FtSynthPatch.Wave(waves[136], 0, 11350016, 71, 1024, 0),
                    511, 508, 16, 60,
                    32752, 2024, 2024, 0,
                    18080, 2010, 2047, 4096,
                    0, 16384, -1024, 0, 0, 0,
                    3, 170, 257, 0, 0)
        });
    }

    private static FtPresetBank.Preset bank120Program58(byte[][] waves) {
        return new FtPresetBank.Preset(58, new int[] {58}, new FtSynthPatch[] {
            patch(
                    new FtSynthPatch.Wave(waves[167], 0, 1449984, 78, 1024, 0),
                    new FtSynthPatch.Wave(waves[167], 0, 1449984, 78, 1024, 0),
                    511, 508, 12, 60,
                    32752, 2022, 2022, 0,
                    32752, 2047, 2047, 31744,
                    0, 16384, -1024, 0, 0, 0,
                    0, 0, 0, 0, 0)
        });
    }

    private static FtPresetBank.Preset bank120Program59(byte[][] waves) {
        return new FtPresetBank.Preset(59, new int[] {59}, new FtSynthPatch[] {
            patch(
                    new FtSynthPatch.Wave(waves[165], 17412096, 25628672, 70, 1024, 0),
                    new FtSynthPatch.Wave(waves[165], 17412096, 25628672, 70, 1024, 0),
                    511, 508, 17, 60,
                    32752, 2024, 2024, 0,
                    32752, 2047, 2047, 31744,
                    0, 16384, -1024, 0, 0, 0,
                    3, 240, 130, 0, 0)
        });
    }

    private static FtPresetBank.Preset bank120Program60(byte[][] waves) {
        return new FtPresetBank.Preset(60, new int[] {60}, new FtSynthPatch[] {
            patch(
                    new FtSynthPatch.Wave(waves[168], 3477504, 3502080, 58, 1024, 0),
                    new FtSynthPatch.Wave(waves[168], 3477504, 3502080, 58, 1024, 0),
                    511, 508, 22, 60,
                    32752, 1820, 1820, 0,
                    32752, 2047, 2047, 31744,
                    0, 16384, -1000, 0, 0, 0,
                    0, 0, 0, 0, 0)
        });
    }

    private static FtPresetBank.Preset bank120Program61(byte[][] waves) {
        return new FtPresetBank.Preset(61, new int[] {61}, new FtSynthPatch[] {
            patch(
                    new FtSynthPatch.Wave(waves[169], 9007104, 9035776, 64, 1003, 0),
                    new FtSynthPatch.Wave(waves[169], 9007104, 9035776, 64, 1003, 0),
                    511, 508, 22, 60,
                    32752, 1880, 1880, 0,
                    32752, 2047, 2047, 31744,
                    0, 16384, -1024, 0, 0, 0,
                    0, 0, 0, 0, 0)
        });
    }

    private static FtPresetBank.Preset bank120Program62(byte[][] waves) {
        return new FtPresetBank.Preset(62, new int[] {62}, new FtSynthPatch[] {
            patch(
                    new FtSynthPatch.Wave(waves[168], 3477504, 3502080, 57, 1024, 0),
                    new FtSynthPatch.Wave(waves[168], 3477504, 3502080, 57, 1024, 0),
                    511, 508, 18, 60,
                    32752, 1793, 1793, 0,
                    32752, 2047, 2047, 31744,
                    0, 16384, -1024, 0, 0, 0,
                    0, 0, 0, 0, 0)
        });
    }

    private static FtPresetBank.Preset bank120Program63(byte[][] waves) {
        return new FtPresetBank.Preset(63, new int[] {63}, new FtSynthPatch[] {
            patch(
                    new FtSynthPatch.Wave(waves[169], 9007104, 9035776, 61, 1003, 0),
                    new FtSynthPatch.Wave(waves[169], 9007104, 9035776, 61, 1003, 0),
                    511, 508, 13, 60,
                    32752, 1793, 1793, 0,
                    32752, 2047, 2047, 31744,
                    0, 16384, -1024, 0, 0, 0,
                    0, 0, 0, 0, 0)
        });
    }

    private static FtPresetBank.Preset bank120Program64(byte[][] waves) {
        return new FtPresetBank.Preset(64, new int[] {64}, new FtSynthPatch[] {
            patch(
                    new FtSynthPatch.Wave(waves[169], 9007104, 9035776, 69, 1003, 0),
                    new FtSynthPatch.Wave(waves[169], 9007104, 9035776, 69, 1003, 0),
                    511, 508, 21, 60,
                    32752, 1820, 1820, 0,
                    32752, 1960, 2032, 31744,
                    0, 16384, -1024, 0, 0, 0,
                    2, 150, 53, 0, 0)
        });
    }

    private static FtPresetBank.Preset bank120Program65(byte[][] waves) {
        return new FtPresetBank.Preset(65, new int[] {65}, new FtSynthPatch[] {
            patch(
                    new FtSynthPatch.Wave(waves[170], 9158656, 9216000, 78, 1001, 0),
                    new FtSynthPatch.Wave(waves[170], 9158656, 9216000, 78, 1001, 0),
                    511, 508, 38, 60,
                    32752, 1952, 1952, 0,
                    32752, 2047, 2047, 31744,
                    0, 16384, -1024, 0, 0, 0,
                    2, 1, 307, 0, 0)
        });
    }

    private static FtPresetBank.Preset bank120Program66(byte[][] waves) {
        return new FtPresetBank.Preset(66, new int[] {66}, new FtSynthPatch[] {
            patch(
                    new FtSynthPatch.Wave(waves[170], 9158656, 9216000, 78, 1001, 0),
                    new FtSynthPatch.Wave(waves[170], 9158656, 9216000, 78, 1001, 0),
                    511, 508, 40, 60,
                    32752, 2019, 2019, 0,
                    32752, 2047, 2047, 31744,
                    0, 16384, -1024, 0, 0, 0,
                    3, 183, 137, 0, 0)
        });
    }

    private static FtPresetBank.Preset bank120Program67(byte[][] waves) {
        return new FtPresetBank.Preset(67, new int[] {67}, new FtSynthPatch[] {
            patch(
                    new FtSynthPatch.Wave(waves[152], 13504512, 13590528, 63, 1024, 0),
                    new FtSynthPatch.Wave(waves[152], 13504512, 13590528, 63, 1024, 0),
                    511, 508, 14, 60,
                    32752, 1804, 1804, 0,
                    32752, 2047, 2047, 31744,
                    0, 16384, -1024, 0, 0, 0,
                    0, 0, 0, 0, 0)
        });
    }

    private static FtPresetBank.Preset bank120Program68(byte[][] waves) {
        return new FtPresetBank.Preset(68, new int[] {68}, new FtSynthPatch[] {
            patch(
                    new FtSynthPatch.Wave(waves[152], 13504512, 13590528, 69, 1024, 0),
                    new FtSynthPatch.Wave(waves[152], 13504512, 13590528, 69, 1024, 0),
                    511, 508, 22, 60,
                    32752, 1640, 1640, 0,
                    32752, 2047, 2047, 31744,
                    0, 16384, -1024, 0, 0, 0,
                    1, 0, 0, 0, 0)
        });
    }

    private static FtPresetBank.Preset bank120Program69(byte[][] waves) {
        return new FtPresetBank.Preset(69, new int[] {69}, new FtSynthPatch[] {
            patch(
                    new FtSynthPatch.Wave(waves[136], 0, 11350016, 47, 1024, 0),
                    new FtSynthPatch.Wave(waves[136], 0, 11350016, 47, 1024, 0),
                    511, 508, 13, 60,
                    3840, 1680, 1694, 0,
                    32752, 2047, 2047, 31744,
                    2, 8000, -1448, 0, 0, 0,
                    2, 0, 11, 0, 0)
        });
    }

    private static FtPresetBank.Preset bank120Program70(byte[][] waves) {
        return new FtPresetBank.Preset(70, new int[] {70}, new FtSynthPatch[] {
            patch(
                    new FtSynthPatch.Wave(waves[136], 0, 11350016, 36, 1024, 0),
                    new FtSynthPatch.Wave(waves[136], 0, 11350016, 36, 1024, 0),
                    511, 0, 24, 60,
                    26880, 1000, 1100, 0,
                    32752, 2047, 2047, 31744,
                    2, 9600, -479, 0, 0, 0,
                    2, 0, 280, 0, 0)
        });
    }

    private static FtPresetBank.Preset bank120Program71(byte[][] waves) {
        return new FtPresetBank.Preset(71, new int[] {71}, new FtSynthPatch[] {
            patch(
                    new FtSynthPatch.Wave(waves[171], 1282048, 2191360, 78, 1024, 0),
                    new FtSynthPatch.Wave(waves[171], 1282048, 2191360, 78, 1024, 0),
                    511, 508, 27, 60,
                    32752, 1880, 1820, 0,
                    32752, 2047, 2047, 31744,
                    0, 16384, -1024, 0, 0, 0,
                    1, 0, 18, 220, 0)
        });
    }

    private static FtPresetBank.Preset bank120Program72(byte[][] waves) {
        return new FtPresetBank.Preset(72, new int[] {72}, new FtSynthPatch[] {
            patch(
                    new FtSynthPatch.Wave(waves[171], 1282048, 2191360, 80, 1024, 0),
                    new FtSynthPatch.Wave(waves[171], 1282048, 2191360, 80, 1024, 0),
                    511, 508, 22, 60,
                    32752, 1990, 1990, 0,
                    32752, 2047, 2047, 31744,
                    0, 16384, -1024, 0, 0, 0,
                    0, 0, 18, 220, 0)
        });
    }

    private static FtPresetBank.Preset bank120Program73(byte[][] waves) {
        return new FtPresetBank.Preset(73, new int[] {73}, new FtSynthPatch[] {
            patch(
                    new FtSynthPatch.Wave(waves[172], 3727360, 3751936, 68, 1024, 0),
                    new FtSynthPatch.Wave(waves[172], 3727360, 3751936, 68, 1024, 0),
                    511, 508, 22, 60,
                    32752, 1948, 1948, 0,
                    32752, 2047, 2047, 31744,
                    0, 16384, -1024, 0, 0, 0,
                    0, 0, 0, 0, 0)
        });
    }

    private static FtPresetBank.Preset bank120Program74(byte[][] waves) {
        return new FtPresetBank.Preset(74, new int[] {74}, new FtSynthPatch[] {
            patch(
                    new FtSynthPatch.Wave(waves[173], 5357568, 5382144, 78, 1024, 0),
                    new FtSynthPatch.Wave(waves[173], 5357568, 5382144, 78, 1024, 0),
                    511, 508, 32, 60,
                    32752, 1976, 1976, 0,
                    32704, 2044, 2044, 31744,
                    0, 16384, -1024, 0, 0, 0,
                    1, 0, 0, 0, 0)
        });
    }

    private static FtPresetBank.Preset bank120Program75(byte[][] waves) {
        return new FtPresetBank.Preset(75, new int[] {75}, new FtSynthPatch[] {
            patch(
                    new FtSynthPatch.Wave(waves[174], 3710976, 3727360, 71, 1024, 0),
                    new FtSynthPatch.Wave(waves[174], 3710976, 3727360, 71, 1022, 0),
                    511, 508, 49, 60,
                    32752, 1500, 1500, 0,
                    32752, 2047, 2047, 31744,
                    0, 8688, -830, 0, 0, 0,
                    1, 0, 478, 0, 0)
        });
    }

    private static FtPresetBank.Preset bank120Program76(byte[][] waves) {
        return new FtPresetBank.Preset(76, new int[] {76}, new FtSynthPatch[] {
            patch(
                    new FtSynthPatch.Wave(waves[154], 7159808, 7196672, 65, 1024, 0),
                    new FtSynthPatch.Wave(waves[154], 7159808, 7196672, 65, 1024, 0),
                    511, 508, 11, 60,
                    32752, 1772, 1772, 0,
                    32752, 2047, 2047, 31744,
                    0, 16384, -1024, 0, 0, 0,
                    2, 0, 329, 0, 0)
        });
    }

    private static FtPresetBank.Preset bank120Program77(byte[][] waves) {
        return new FtPresetBank.Preset(77, new int[] {77}, new FtSynthPatch[] {
            patch(
                    new FtSynthPatch.Wave(waves[154], 7159808, 7196672, 65, 1024, 0),
                    new FtSynthPatch.Wave(waves[154], 7159808, 7196672, 65, 1024, 0),
                    511, 508, 12, 60,
                    32752, 1772, 1772, 0,
                    32752, 2047, 2047, 31744,
                    0, 16384, -1024, 0, 0, 0,
                    2, 0, 141, 0, 0)
        });
    }

    private static FtPresetBank.Preset bank120Program78(byte[][] waves) {
        return new FtPresetBank.Preset(78, new int[] {78}, new FtSynthPatch[] {
            patch(
                    new FtSynthPatch.Wave(waves[175], 585728, 647168, 79, 1005, 0),
                    new FtSynthPatch.Wave(waves[175], 585728, 647168, 79, 1005, 0),
                    511, 508, 22, 60,
                    32752, 1910, 1910, 0,
                    32752, 1878, 1878, 0,
                    0, 7280, -1024, 760, 0, 0,
                    2, 16, 25, 0, 1)
        });
    }

    private static FtPresetBank.Preset bank120Program79(byte[][] waves) {
        return new FtPresetBank.Preset(79, new int[] {79}, new FtSynthPatch[] {
            patch(
                    new FtSynthPatch.Wave(waves[175], 585728, 647168, 96, 1005, 0),
                    new FtSynthPatch.Wave(waves[175], 585728, 647168, 96, 1005, 0),
                    511, 508, 24, 60,
                    32752, 1920, 1920, 0,
                    32752, 1878, 1878, 6144,
                    0, 4800, -1024, 760, 0, 0,
                    3, 39, 11, 0, 1)
        });
    }

    private static FtPresetBank.Preset bank120Program80(byte[][] waves) {
        return new FtPresetBank.Preset(80, new int[] {80}, new FtSynthPatch[] {
            patch(
                    new FtSynthPatch.Wave(waves[30], 0, 2592768, 51, 1054, 0),
                    new FtSynthPatch.Wave(waves[30], 0, 2592768, 51, 1054, 0),
                    511, 508, 11, 60,
                    32752, 1600, 1600, 0,
                    32752, 2047, 2047, 31744,
                    0, 16384, -1024, 0, 0, 0,
                    2, 0, 10, 0, 0)
        });
    }

    private static FtPresetBank.Preset bank120Program81(byte[][] waves) {
        return new FtPresetBank.Preset(81, new int[] {81}, new FtSynthPatch[] {
            patch(
                    new FtSynthPatch.Wave(waves[30], 0, 2592768, 51, 1054, 0),
                    new FtSynthPatch.Wave(waves[30], 0, 2592768, 51, 1054, 0),
                    511, 508, 10, 60,
                    32752, 2012, 2013, 0,
                    32752, 2047, 2047, 31744,
                    0, 16384, -1000, 0, 0, 0,
                    2, 0, 10, 0, 0)
        });
    }

    private static FtPresetBank.Preset bank125Program0(byte[][] waves) {
        return new FtPresetBank.Preset(21, new int[] {108}, new FtSynthPatch[] {
            patch(
                    new FtSynthPatch.Wave(waves[176], 4096, 253952, 72, 1024, 0),
                    new FtSynthPatch.Wave(waves[176], 4096, 253952, 72, 1024, 0),
                    511, 0, 30, -1,
                    22400, 2019, 1044, 0,
                    32752, 2047, 2047, 31744,
                    0, 11200, -1000, 0, 48, 32,
                    0, 0, 0, 0, 0)
        });
    }

    private static FtPresetBank.Preset bank125Program1(byte[][] waves) {
        return new FtPresetBank.Preset(21, new int[] {108}, new FtSynthPatch[] {
            patch(
                    new FtSynthPatch.Wave(waves[176], 4096, 253952, 72, 1024, 0),
                    new FtSynthPatch.Wave(waves[176], 4096, 253952, 72, 1024, 0),
                    511, 0, 26, -1,
                    22400, 1996, 1044, 0,
                    32752, 2047, 2047, 31744,
                    0, 11200, -1000, 0, 48, 32,
                    0, 0, 0, 0, 0)
        });
    }

    private static FtPresetBank.Preset bank125Program2(byte[][] waves) {
        return new FtPresetBank.Preset(21, new int[] {108}, new FtSynthPatch[] {
            patch(
                    new FtSynthPatch.Wave(waves[176], 4096, 253952, 72, 1024, 0),
                    new FtSynthPatch.Wave(waves[176], 4096, 253952, 72, 1024, 0),
                    511, 0, 26, -1,
                    22400, 2047, 1044, 31744,
                    32752, 2047, 2047, 31744,
                    0, 11200, -1000, 0, 48, 32,
                    0, 0, 0, 0, 0)
        });
    }

    private static FtPresetBank.Preset bank125Program3(byte[][] waves) {
        return new FtPresetBank.Preset(21, new int[] {108}, new FtSynthPatch[] {
            patch(
                    new FtSynthPatch.Wave(waves[177], 8192, 258048, 72, 1024, 0),
                    new FtSynthPatch.Wave(waves[177], 8192, 258048, 72, 1024, 0),
                    511, 0, 25, -1,
                    19200, 2019, 1044, 0,
                    32752, 2047, 2047, 31744,
                    0, 8688, -1448, 0, 48, 32,
                    0, 0, 0, 0, 0)
        });
    }

    private static FtPresetBank.Preset bank125Program4(byte[][] waves) {
        return new FtPresetBank.Preset(21, new int[] {108}, new FtSynthPatch[] {
            patch(
                    new FtSynthPatch.Wave(waves[177], 8192, 258048, 72, 1024, 0),
                    new FtSynthPatch.Wave(waves[177], 8192, 258048, 72, 1024, 0),
                    511, 0, 25, -1,
                    19200, 1990, 1044, 0,
                    32752, 2047, 2047, 31744,
                    0, 8688, -1448, 0, 48, 32,
                    0, 0, 0, 0, 0)
        });
    }

    private static FtPresetBank.Preset bank125Program5(byte[][] waves) {
        return new FtPresetBank.Preset(21, new int[] {108}, new FtSynthPatch[] {
            patch(
                    new FtSynthPatch.Wave(waves[177], 8192, 258048, 72, 1024, 0),
                    new FtSynthPatch.Wave(waves[177], 8192, 258048, 72, 1024, 0),
                    511, 0, 25, -1,
                    32752, 2047, 1400, 31744,
                    32752, 2047, 2047, 31744,
                    0, 8688, -1448, 0, 48, 32,
                    0, 0, 0, 0, 0)
        });
    }

    private static FtPresetBank.Preset bank20Program35(byte[][] waves) {
        return new FtPresetBank.Preset(35, new int[] {35}, new FtSynthPatch[] {
            patch(
                    new FtSynthPatch.Wave(waves[6], 0, 495616, 53, 1013, 0),
                    new FtSynthPatch.Wave(waves[6], 0, 495616, 53, 1013, 0),
                    511, 508, 60, 60,
                    32752, 1500, 1500, 0,
                    32752, 2047, 2047, 31744,
                    0, 6400, -300, 0, 0, 0,
                    1, 0, 180, 0, 0)
        });
    }

    private static FtPresetBank.Preset bank20Program36(byte[][] waves) {
        return new FtPresetBank.Preset(36, new int[] {36}, new FtSynthPatch[] {
            patch(
                    new FtSynthPatch.Wave(waves[6], 0, 495616, 53, 1013, 0),
                    new FtSynthPatch.Wave(waves[6], 0, 495616, 53, 1013, 0),
                    511, 508, 44, 60,
                    32752, 1990, 1992, 0,
                    32752, 2047, 2047, 0,
                    0, 6400, -300, 0, 0, 0,
                    1, 0, 180, 0, 0)
        });
    }

    private static FtPresetBank.Preset bank20Program37(byte[][] waves) {
        return new FtPresetBank.Preset(37, new int[] {37}, new FtSynthPatch[] {
            patch(
                    new FtSynthPatch.Wave(waves[37], 0, 253952, 84, 1038, 0),
                    new FtSynthPatch.Wave(waves[91], 0, 163840, 79, 1004, 0),
                    511, 208, 63, 60,
                    32752, 1793, 1964, 0,
                    32752, 2047, 2047, 31744,
                    0, 12800, -220, 0, 0, 0,
                    1, 330, 260, 200, 0)
        });
    }

    private static FtPresetBank.Preset bank20Program38(byte[][] waves) {
        return new FtPresetBank.Preset(38, new int[] {38}, new FtSynthPatch[] {
            patch(
                    new FtSynthPatch.Wave(waves[8], 0, 487424, 52, 997, 0),
                    new FtSynthPatch.Wave(waves[8], 0, 487424, 52, 997, 0),
                    511, 508, 21, 60,
                    3840, 1912, 1991, 0,
                    32752, 2047, 2047, 0,
                    2, 4800, -270, 0, 0, 0,
                    1, 50, 460, 480, 0)
        });
    }

    private static FtPresetBank.Preset bank20Program39(byte[][] waves) {
        return new FtPresetBank.Preset(39, new int[] {39}, new FtSynthPatch[] {
            patch(
                    new FtSynthPatch.Wave(waves[9], 4096, 266240, 56, 1012, 0),
                    new FtSynthPatch.Wave(waves[9], 4096, 266240, 56, 1012, 0),
                    511, 508, 16, 60,
                    240, 1984, 1984, 16384,
                    32752, 1920, 2047, 31744,
                    0, 8000, -260, 0, 0, 0,
                    0, 30, 240, 0, 0)
        });
    }

    private static FtPresetBank.Preset bank20Program40(byte[][] waves) {
        return new FtPresetBank.Preset(40, new int[] {40}, new FtSynthPatch[] {
            patch(
                    new FtSynthPatch.Wave(waves[40], 4096, 69632, 62, 1012, 0),
                    new FtSynthPatch.Wave(waves[40], 4096, 69632, 62, 1012, 0),
                    511, 508, 39, 60,
                    4320, 1932, 1928, 0,
                    320, 1864, 2047, 8192,
                    0, 6400, -150, 680, 0, 0,
                    3, 10, 380, 0, 0)
        });
    }

    private static FtPresetBank.Preset bank20Program41(byte[][] waves) {
        return new FtPresetBank.Preset(41, new int[] {41}, new FtSynthPatch[] {
            patch(
                    new FtSynthPatch.Wave(waves[6], 0, 495616, 35, 1013, 0),
                    new FtSynthPatch.Wave(waves[6], 0, 495616, 35, 1013, 0),
                    511, 508, 37, 60,
                    6400, 1912, 1912, 0,
                    32752, 2047, 2047, 31744,
                    0, 4800, -400, 0, 0, 0,
                    1, 120, 130, 270, 0)
        });
    }

    private static FtPresetBank.Preset bank20Program42(byte[][] waves) {
        return new FtPresetBank.Preset(42, new int[] {42}, new FtSynthPatch[] {
            patch(
                    new FtSynthPatch.Wave(waves[32], 4096, 1052672, 47, 1012, 0),
                    new FtSynthPatch.Wave(waves[32], 4096, 1052672, 47, 1012, 0),
                    511, 56, 51, 60,
                    6400, 1986, 1980, 0,
                    1280, 2000, 2000, 1024,
                    0, 1600, 0, 800, 0, 0,
                    3, 14, 480, 0, 0)
        });
    }

    private static FtPresetBank.Preset bank20Program43(byte[][] waves) {
        return new FtPresetBank.Preset(43, new int[] {43}, new FtSynthPatch[] {
            patch(
                    new FtSynthPatch.Wave(waves[9], 4096, 266240, 42, 1012, 0),
                    new FtSynthPatch.Wave(waves[158], 8192, 53248, 45, 1008, 1),
                    511, 20, 63, 60,
                    9600, 2012, 2012, 0,
                    1600, 2020, 2000, 0,
                    0, 1280, -80, 320, 0, 0,
                    2, 3, 480, 0, 0)
        });
    }

    private static FtPresetBank.Preset bank20Program44(byte[][] waves) {
        return new FtPresetBank.Preset(44, new int[] {44}, new FtSynthPatch[] {
            patch(
                    new FtSynthPatch.Wave(waves[136], 0, 11350016, 35, 1024, 0),
                    new FtSynthPatch.Wave(waves[136], 0, 11350016, 35, 1024, 0),
                    511, 508, 36, 60,
                    6400, 1804, 1804, 0,
                    1600, 1952, 2000, 6144,
                    2, 3648, -64, 680, 0, 0,
                    2, 208, 380, 0, 0)
        });
    }

    private static FtPresetBank.Preset bank20Program45(byte[][] waves) {
        return new FtPresetBank.Preset(45, new int[] {45}, new FtSynthPatch[] {
            patch(
                    new FtSynthPatch.Wave(waves[158], 8192, 53248, 74, 1008, 1),
                    new FtSynthPatch.Wave(waves[158], 8192, 53248, 74, 1009, 1),
                    511, 20, 63, 60,
                    32752, 1920, 1920, 0,
                    32752, 2035, 2035, 8192,
                    2, 5328, -40, 760, 0, 0,
                    2, 32, 480, 511, 2)
        });
    }

    private static FtPresetBank.Preset bank20Program46(byte[][] waves) {
        return new FtPresetBank.Preset(46, new int[] {46}, new FtSynthPatch[] {
            patch(
                    new FtSynthPatch.Wave(waves[32], 4096, 1052672, 36, 1012, 0),
                    new FtSynthPatch.Wave(waves[32], 4096, 1052672, 36, 1012, 0),
                    511, 508, 16, 60,
                    1920, 1864, 1864, 0,
                    1600, 2000, 2000, 0,
                    0, 2400, -170, 324, 0, 0,
                    3, 14, -512, 0, 0)
        });
    }

    private static FtPresetBank.Preset bank20Program47(byte[][] waves) {
        return new FtPresetBank.Preset(47, new int[] {47}, new FtSynthPatch[] {
            patch(
                    new FtSynthPatch.Wave(waves[157], 0, 3796992, 78, 998, 0),
                    new FtSynthPatch.Wave(waves[157], 0, 3796992, 78, 998, 0),
                    511, 28, 39, 60,
                    16000, 1990, 1992, 0,
                    160, 2036, 2000, 23552,
                    0, 5056, -136, 760, 0, 0,
                    2, 0, 480, 0, 0)
        });
    }

    private static FtPresetBank.Preset bank20Program48(byte[][] waves) {
        return new FtPresetBank.Preset(48, new int[] {48}, new FtSynthPatch[] {
            patch(
                    new FtSynthPatch.Wave(waves[11], 4096, 135168, 76, 1012, 0),
                    new FtSynthPatch.Wave(waves[11], 4096, 135168, 76, 1012, 0),
                    511, 508, 9, 60,
                    32752, 1972, 1864, 0,
                    1600, 2000, 2000, 4096,
                    0, 640, -150, 400, 0, 0,
                    2, 30, 480, 0, 0)
        });
    }

    private static FtPresetBank.Preset bank20Program49(byte[][] waves) {
        return new FtPresetBank.Preset(49, new int[] {49}, new FtSynthPatch[] {
            patch(
                    new FtSynthPatch.Wave(waves[168], 3477504, 3502080, 58, 1024, 0),
                    new FtSynthPatch.Wave(waves[168], 3477504, 3502080, 58, 1024, 0),
                    511, 508, 20, 60,
                    32752, 1864, 1680, 0,
                    16, 0, 2000, 22528,
                    2, 3200, -90, 0, 0, 0,
                    3, 0, 50, 0, 0)
        });
    }

    private static FtPresetBank.Preset bank20Program50(byte[][] waves) {
        return new FtPresetBank.Preset(50, new int[] {50}, new FtSynthPatch[] {
            patch(
                    new FtSynthPatch.Wave(waves[25], 0, 339968, 35, 1041, 0),
                    new FtSynthPatch.Wave(waves[11], 4096, 135168, 51, 1012, 0),
                    511, 0, 45, 60,
                    32752, 1908, 1904, 0,
                    1120, 2047, 2047, 31744,
                    0, 1600, -300, 400, 0, 0,
                    3, 20, 200, 0, 0)
        });
    }

    private static FtPresetBank.Preset bank20Program51(byte[][] waves) {
        return new FtPresetBank.Preset(51, new int[] {51}, new FtSynthPatch[] {
            patch(
                    new FtSynthPatch.Wave(waves[21], 1142784, 1302528, 70, 1037, 0),
                    new FtSynthPatch.Wave(waves[11], 4096, 135168, 73, 1012, 0),
                    511, 508, 22, 60,
                    32752, 1952, 2014, 0,
                    1600, 2000, 2000, 31744,
                    2, 320, -360, 600, 0, 0,
                    2, 0, 260, 0, 0)
        });
    }

    private static FtPresetBank.Preset bank20Program52(byte[][] waves) {
        return new FtPresetBank.Preset(52, new int[] {52}, new FtSynthPatch[] {
            patch(
                    new FtSynthPatch.Wave(waves[158], 8192, 53248, 74, 1008, 1),
                    new FtSynthPatch.Wave(waves[158], 8192, 53248, 74, 1008, 1),
                    511, 508, 17, 60,
                    32752, 1928, 1952, 0,
                    32752, 2000, 2000, 0,
                    2, 0, -80, 1000, 0, 0,
                    1, 340, 480, 0, 0)
        });
    }

    private static FtPresetBank.Preset bank20Program53(byte[][] waves) {
        return new FtPresetBank.Preset(53, new int[] {53}, new FtSynthPatch[] {
            patch(
                    new FtSynthPatch.Wave(waves[164], 18837504, 25362432, 68, 1024, 0),
                    new FtSynthPatch.Wave(waves[169], 9007104, 9035776, 65, 1003, 0),
                    160, 511, 31, 60,
                    32752, 1880, 2025, 0,
                    32752, 2000, 2000, 1024,
                    0, 160, -300, 1000, 0, 0,
                    0, 0, 230, 0, 0)
        });
    }

    private static FtPresetBank.Preset bank20Program54(byte[][] waves) {
        return new FtPresetBank.Preset(54, new int[] {54}, new FtSynthPatch[] {
            patch(
                    new FtSynthPatch.Wave(waves[101], 8351744, 11259904, 66, 1024, 0),
                    new FtSynthPatch.Wave(waves[158], 8192, 53248, 74, 1008, 1),
                    160, 511, 30, 60,
                    32752, 1928, 1928, 0,
                    16, 0, 2000, 12288,
                    0, 5760, -200, 0, 0, 0,
                    2, 0, 0, 0, 0)
        });
    }

    private static FtPresetBank.Preset bank20Program55(byte[][] waves) {
        return new FtPresetBank.Preset(55, new int[] {55}, new FtSynthPatch[] {
            patch(
                    new FtSynthPatch.Wave(waves[101], 8351744, 11259904, 66, 1024, 0),
                    new FtSynthPatch.Wave(waves[158], 8192, 53248, 74, 1008, 1),
                    160, 511, 14, 60,
                    32752, 2012, 2012, 0,
                    32752, 2047, 2047, 0,
                    0, 5760, -200, 320, 0, 0,
                    2, 0, 0, 0, 0)
        });
    }

    private static FtPresetBank.Preset bank20Program56(byte[][] waves) {
        return new FtPresetBank.Preset(56, new int[] {56}, new FtSynthPatch[] {
            patch(
                    new FtSynthPatch.Wave(waves[101], 8351744, 11259904, 66, 1024, 0),
                    new FtSynthPatch.Wave(waves[158], 8192, 53248, 74, 1008, 1),
                    424, 511, 15, 60,
                    32752, 2022, 2020, 0,
                    32752, 2044, 2044, 0,
                    0, 1600, -128, 480, 0, 0,
                    0, 0, 0, 0, 0)
        });
    }

    private static FtPresetBank.Preset bank20Program57(byte[][] waves) {
        return new FtPresetBank.Preset(57, new int[] {57}, new FtSynthPatch[] {
            patch(
                    new FtSynthPatch.Wave(waves[31], 5181440, 5869568, 54, 995, 0),
                    new FtSynthPatch.Wave(waves[31], 5181440, 5869568, 54, 995, 0),
                    511, 508, 3, 60,
                    32752, 2000, 2000, 0,
                    32000, 2000, 2000, 0,
                    0, 0, 0, 920, 0, 0,
                    0, 420, 148, 0, 0)
        });
    }

    private static FtPresetBank.Preset bank20Program58(byte[][] waves) {
        return new FtPresetBank.Preset(58, new int[] {58}, new FtSynthPatch[] {
            patch(
                    new FtSynthPatch.Wave(waves[169], 9007104, 9035776, 61, 1003, 0),
                    new FtSynthPatch.Wave(waves[158], 8192, 53248, 74, 1008, 1),
                    511, 108, 63, 60,
                    32752, 2000, 2000, 0,
                    22400, 2025, 2025, 31744,
                    2, 800, -40, 120, 0, 0,
                    0, 0, 0, 0, 0)
        });
    }

    private static FtPresetBank.Preset bank20Program59(byte[][] waves) {
        return new FtPresetBank.Preset(59, new int[] {59}, new FtSynthPatch[] {
            patch(
                    new FtSynthPatch.Wave(waves[175], 585728, 647168, 88, 1005, 0),
                    new FtSynthPatch.Wave(waves[178], 4096, 135168, 74, 1012, 0),
                    511, 248, 13, 60,
                    32752, 2005, 2005, 0,
                    640, 2035, 2035, 31744,
                    0, 480, -80, 800, 0, 0,
                    0, 25, 240, 0, 0)
        });
    }

    private static FtPresetBank.Preset bank20Program60(byte[][] waves) {
        return new FtPresetBank.Preset(60, new int[] {60}, new FtSynthPatch[] {
            patch(
                    new FtSynthPatch.Wave(waves[136], 0, 11350016, 79, 1024, 0),
                    new FtSynthPatch.Wave(waves[32], 4096, 1052672, 66, 1012, 0),
                    511, 56, 45, 60,
                    16000, 2019, 1820, 31744,
                    4080, 2044, 2044, 8192,
                    0, 2176, -128, 0, 0, 0,
                    0, 90, 0, 270, 0)
        });
    }

    private static FtPresetBank.Preset bank20Program61(byte[][] waves) {
        return new FtPresetBank.Preset(61, new int[] {61}, new FtSynthPatch[] {
            patch(
                    new FtSynthPatch.Wave(waves[136], 0, 11350016, 60, 1024, 0),
                    new FtSynthPatch.Wave(waves[32], 4096, 1052672, 47, 1012, 0),
                    511, 248, 9, 60,
                    64, 2047, 2032, 31744,
                    32752, 2047, 2047, 5120,
                    0, 2240, -30, 600, 0, 0,
                    0, 55, 375, 0, 0)
        });
    }

    private static FtPresetBank.Preset bank20Program62(byte[][] waves) {
        return new FtPresetBank.Preset(62, new int[] {62}, new FtSynthPatch[] {
            patch(
                    new FtSynthPatch.Wave(waves[136], 0, 11350016, 60, 1024, 0),
                    new FtSynthPatch.Wave(waves[32], 4096, 1052672, 47, 1012, 0),
                    160, 511, 15, 60,
                    32752, 2040, 2000, 0,
                    32752, 2047, 2047, 0,
                    0, 0, -136, 400, 0, 0,
                    0, 55, 450, 0, 0)
        });
    }

    private static FtPresetBank.Preset bank20Program63(byte[][] waves) {
        return new FtPresetBank.Preset(63, new int[] {63}, new FtSynthPatch[] {
            patch(
                    new FtSynthPatch.Wave(waves[87], 0, 135168, 85, 1043, 0),
                    new FtSynthPatch.Wave(waves[32], 4096, 1052672, 49, 1012, 0),
                    511, 208, 17, 60,
                    32752, 2047, 2032, 0,
                    240, 2043, 2047, 0,
                    0, 800, -40, 1120, 0, 0,
                    3, 0, 340, 0, 0)
        });
    }

    private static FtPresetBank.Preset bank20Program64(byte[][] waves) {
        return new FtPresetBank.Preset(64, new int[] {64}, new FtSynthPatch[] {
            patch(
                    new FtSynthPatch.Wave(waves[158], 8192, 53248, 74, 1008, 1),
                    new FtSynthPatch.Wave(waves[32], 4096, 1052672, 47, 1012, 0),
                    511, 248, 10, 60,
                    32752, 2047, 2032, 6144,
                    160, 2044, 2000, 0,
                    1, 320, -30, 600, 0, 0,
                    0, 50, 20, 0, 7)
        });
    }

    private static FtPresetBank.Preset bank20Program65(byte[][] waves) {
        return new FtPresetBank.Preset(65, new int[] {65}, new FtSynthPatch[] {
            patch(
                    new FtSynthPatch.Wave(waves[11], 4096, 135168, 83, 1012, 0),
                    new FtSynthPatch.Wave(waves[11], 4096, 135168, 83, 1012, 0),
                    511, 508, 28, 60,
                    6400, 1948, 1948, 0,
                    32752, 2047, 2047, 31744,
                    0, 0, -80, 200, 0, 0,
                    3, 20, 480, 0, 0)
        });
    }

    private static FtPresetBank.Preset bank20Program66(byte[][] waves) {
        return new FtPresetBank.Preset(66, new int[] {66}, new FtSynthPatch[] {
            patch(
                    new FtSynthPatch.Wave(waves[11], 4096, 135168, 71, 1012, 0),
                    new FtSynthPatch.Wave(waves[11], 4096, 135168, 71, 1012, 0),
                    511, 508, 33, 60,
                    6400, 1800, 1800, 0,
                    32752, 2047, 2047, 20480,
                    0, 3200, -400, 80, 0, 0,
                    3, 40, 369, 0, 0)
        });
    }

    private static FtSynthPatch patch(FtSynthPatch.Wave first, FtSynthPatch.Wave second,
            int firstGain, int secondGain, int level, int fixedKey,
            int attack, int decay, int release, int sustain,
            int filterAttack, int filterDecay, int filterRelease, int filterSustain,
            int filterMode, int cutoff, int resonance, int filterDepth, int filterKey, int keyTrack,
            int lfoShape, int lfoPitch, int lfoRate, int lfoDelay, int lfoAmplitude) {
        FtSynthPatch patch = new FtSynthPatch();
        patch.first = first;
        patch.second = second;
        patch.firstGain = firstGain;
        patch.secondGain = secondGain;
        patch.level = level;
        patch.fixedKey = fixedKey;
        patch.attack = attack;
        patch.decay = decay;
        patch.release = release;
        patch.sustain = sustain;
        patch.filterAttack = filterAttack;
        patch.filterDecay = filterDecay;
        patch.filterRelease = filterRelease;
        patch.filterSustain = filterSustain;
        patch.filterMode = filterMode;
        patch.cutoff = cutoff;
        patch.resonance = resonance;
        patch.filterDepth = filterDepth;
        patch.filterKey = filterKey;
        patch.keyTrack = keyTrack;
        patch.lfoShape = lfoShape;
        patch.lfoPitch = lfoPitch;
        patch.lfoRate = lfoRate;
        patch.lfoDelay = lfoDelay;
        patch.lfoAmplitude = lfoAmplitude;
        return patch;
    }

    private static byte[][] waveforms() {
        return new byte[][] {
            wave000(), wave001(), wave002(), wave003(), wave004(), wave005(), wave006(),
            wave007(), wave008(), wave009(), wave010(), wave011(), wave012(), wave013(),
            wave014(), wave015(), wave016(), wave017(), wave018(), wave019(), wave020(),
            wave021(), wave022(), wave023(), wave024(), wave025(), wave026(), wave027(),
            wave028(), wave029(), wave030(), wave031(), wave032(), wave033(), wave034(),
            wave035(), wave036(), wave037(), wave038(), wave039(), wave040(), wave041(),
            wave042(), wave043(), wave044(), wave045(), wave046(), wave047(), wave048(),
            wave049(), wave050(), wave051(), wave052(), wave053(), wave054(), wave055(),
            wave056(), wave057(), wave058(), wave059(), wave060(), wave061(), wave062(),
            wave063(), wave064(), wave065(), wave066(), wave067(), wave068(), wave069(),
            wave070(), wave071(), wave072(), wave073(), wave074(), wave075(), wave076(),
            wave077(), wave078(), wave079(), wave080(), wave081(), wave082(), wave083(),
            wave084(), wave085(), wave086(), wave087(), wave088(), wave089(), wave090(),
            wave091(), wave092(), wave093(), wave094(), wave095(), wave096(), wave097(),
            wave098(), wave099(), wave100(), wave101(), wave102(), wave103(), wave104(),
            wave105(), wave106(), wave107(), wave108(), wave109(), wave110(), wave111(),
            wave112(), wave113(), wave114(), wave115(), wave116(), wave117(), wave118(),
            wave119(), wave120(), wave121(), wave122(), wave123(), wave124(), wave125(),
            wave126(), wave127(), wave128(), wave129(), wave130(), wave131(), wave132(),
            wave133(), wave134(), wave135(), wave136(), wave137(), wave138(), wave139(),
            wave140(), wave141(), wave142(), wave143(), wave144(), wave145(), wave146(),
            wave147(), wave148(), wave149(), wave150(), wave151(), wave152(), wave153(),
            wave154(), wave155(), wave156(), wave157(), wave158(), wave159(), wave160(),
            wave161(), wave162(), wave163(), wave164(), wave165(), wave166(), wave167(),
            wave168(), wave169(), wave170(), wave171(), wave172(), wave173(), wave174(),
            wave175(), wave176(), wave177(), wave178(),
        };
    }

    private static byte[] wave000() {
        return new byte[] {
            0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, -1, -2, -2, -1, 0, 2, 3, 2, 1,
            0, 0, 0, 0, -1, -2, -3, -2, 1, 4, 4, 2, 0, -2, -2, -1, 0, 0, 0, 0,
            0, 0, 3, 4, 1, -2, -4, -5, -4, -2, 0, 3, 5, 6, 5, 3, 2, 1, 0, -2,
            -3, -3, -2, 2, 7, 7, 4, 0, -1, -3, -5, -3, 1, 6, 8, 5, 2, 0, 0, 0,
            -2, -1, 0, 1, 1, 3, 6, 4, -1, -6, -7, -4, 0, 4, 6, 6, 5, 2, -1, -5,
            -6, -6, -5, -3, -1, 0, 0, 0, 0, -3, -6, -6, -4, -2, 0, 2, 6, 9, 11, 10,
            5, 0, -4, -7, -8, -8, -7, -4, 0, 4, 7, 6, 3, 1, 1, 4, 8, 13, 15, 16,
            15, 12, 7, 3, 0, -4, -8, -10, -8, -4, 0, 4, 8, 12, 12, 9, 4, 0, -2, -4,
            -6, -9, -10, -10, -8, -4, -2, 0, 0, 0, 0, -1, 0, 1, 1, 1, 1, 0, 0, 0,
            0, 0, -2, -3, -3, -5, -6, -6, -6, -7, -9, -10, -9, -4, 0, 3, 1, 1, 5, 11,
            13, 15, 14, 12, 10, 11, 11, 10, 9, 9, 9, 10, 11, 12, 12, 13, 15, 14, 11, 8,
            8, 7, 7, 9, 11, 11, 12, 13, 15, 15, 16, 13, 8, 3, 0, -1, -1, 0, 2, 4,
            5, 6, 5, 4, 5, 5, 3, -1, -6, -9, -9, -7, -4, -3, -3, -2, -1, -1, -1, 0,
            0, -1, -3, -2, -1, -1, 0, 0, 0, 0, 0, 0, -1, -2, -4, -7, -10, -11, -10, -7,
            -3, 2, 5, 4, 2, 1, 1, 2, 6, 8, 9, 8, 7, 5, 5, 6, 5, 0, -4, -3,
            1, 5, 9, 12, 14, 12, 8, 3, 0, 0, 2, 5, 5, 4, 3, 0, -1, 0, 0, 0,
            0, 0, 1, 2, 4, 7, 6, 2, 0, 0, 0, 1, 2, 0, -3, -7, -11, -14, -13, -10,
            -9, -12, -12, -9, -5, -3, -1, 0, -1, -3, -7, -11, -13, -10, -5, -4, -6, -9, -15, -19,
            -20, -17, -15, -14, -14, -13, -13, -10, -7, -4, -4, -3, -2, -3, -4, -2, -1, 0, -1, -2,
            -5, -8, -10, -12, -13, -13, -8, -4, -1, -1, -2, -3, -5, -6, -3, 1, 6, 9, 8, 5,
            2, 0, -4, -8, -8, -6, -5, -6, -7, -7, -5, -2, 1, 3, 3, 3, 4, 5, 10, 15,
            17, 14, 10, 3, -3, -6, -1, 3, 5, 4, 2, 2, 6, 12, 16, 18, 19, 21, 22, 24,
            25, 24, 20, 16, 14, 14, 15, 17, 21, 23, 22, 19, 16, 12, 8, 5, 1, -2, -4, -6,
            -7, -5, 0, 4, 6, 5, 6, 6, 5, 2, -1, -7, -13, -18, -22, -23, -22, -20, -20, -21,
            -21, -19, -17, -13, -9, -7, -8, -9, -8, -7, -6, -3, 0, 1, 0, 0, 0, 4, 9, 10,
            6, 0, -3, -3, -4, -3, -1, 1, 3, 5, 5, 5, 6, 8, 8, 6, 3, 0, -4, -6,
            -5, -6, -7, -8, -8, -9, -9, -6, -2, -1, -2, -2, 0, 1, 2, 3, 3, 5, 10, 14,
            16, 17, 17, 14, 7, 2, 0, -2, -3, -1, 1, 3, 4, 6, 8, 11, 15, 18, 18, 16,
            13, 8, 3, 2, 3, 3, 1, 0, 0, 0, 0, 2, 1, -3, -8, -11, -11, -9, -5, -3,
            -3, -3, -3, -5, -8, -10, -9, -9, -11, -11, -11, -12, -12, -9, -7, -6, -5, -3, 0, 3,
            6, 7, 6, 3, 0, -4, -6, -4, 0, 1, -1, -6, -9, -9, -6, -2, 0, -1, -2, -2,
            -1, 2, 6, 7, 5, 2, 0, -2, -1, 2, 5, 6, 7, 7, 4, 1, 0, 1, 4, 6,
            8, 9, 10, 11, 10, 7, 5, 4, 3, 2, 1, 2, 5, 8, 10, 10, 7, 5, 5, 5,
            5, 6, 7, 8, 10, 13, 13, 8, 0, -9, -15, -16, -11, -3, 0, 0, -3, -7, -10, -11,
            -10, -8, -7, -7, -6, -4, -1, 0, -1, -7, -12, -16, -20, -22, -19, -14, -11, -11, -12, -15,
            -19, -21, -20, -16, -11, -4, 0, 2, 3, 5, 4, 1, -2, -4, -5, -5, -4, -4, -5, -7,
            -9, -12, -15, -14, -9, -4, 0, 3, 6, 8, 11, 15, 14, 11, 8, 5, 2, 0, 0, -3,
            -7, -10, -11, -11, -10, -7, -3, 0, 4, 9, 12, 14, 16, 17, 16, 14, 9, 4, 0, 1,
            5, 10, 12, 13, 11, 8, 6, 6, 6, 5, 5, 5, 6, 10, 19, 27, 29, 28, 26, 24,
            23, 22, 22, 20, 18, 15, 8, 0, -6, -9, -9, -8, -5, -3, -1, 2, 7, 10, 10, 7,
            3, -2, -6, -9, -10, -10, -10, -11, -14, -17, -18, -19, -22, -24, -24, -23, -21, -17, -12, -10,
            -9, -10, -11, -11, -8, -3, 1, 2, 2, 0, -1, -3, -4, -6, -8, -7, -3, 0, 0, 3,
            8, 12, 14, 11, 6, 2, 1, 2, 2, 2, 2, 1, 0, -2, -1, 0, -1, -5, -11, -16,
            -18, -15, -13, -11, -9, -6, -4, -1, 1, 4, 5, 3, 0, -3, -4, -2, 0, 0, -1, -2,
            -2, -1, 0, 3, 6, 9, 11, 10, 8, 5, 4, 4, 5, 8, 10, 9, 6, 5, 5, 6,
            5, 4, 0, -3, -6, -5, -1, 3, 6, 5, 1, -2, -3, -4, -5, -6, -6, -6, -4, -1,
            -1, -4, -8, -10, -11, -11, -7, -2, 1, 4, 6, 7, 6, 4, 2, 0, -2, -2, -2, -1,
            0, 5, 8, 8, 4, 0, -5, -8, -6, -3, 2, 9, 12, 10, 5, 0, -3, -6, -6, -4,
            -1, 0, 4, 7, 8, 7, 5, 2, -2, -4, -1, 3, 9, 15, 17, 15, 11, 7, 2, -2,
            -5, -3, 0, 4, 8, 10, 10, 9, 7, 4, 2, 2, 6, 10, 14, 18, 20, 18, 13, 8,
            3, 1, 1, 0, -1, -2, -2, 0, 0, 0, -1, -4, -5, -5, -3, -3, -1, 1, 3, 3,
            2, 0, -3, -5, -8, -11, -15, -17, -17, -15, -13, -12, -13, -16, -19, -20, -19, -15, -8, -3,
            -1, 0, 2, 4, 4, 3, 0, -3, -5, -7, -7, -7, -6, -6, -9, -15, -19, -19, -14, -7,
            0, 8, 14, 17, 16, 11, 5, 0, -3, -6, -10, -13, -12, -8, -3, 0, -1, -4, -6, -8,
            -9, -9, -6, -2, 0, 0, 0, 1, 3, 5, 4, 2, 1, 4, 9, 12, 12, 10, 3, -3,
            -8, -10, -10, -7, -1, 4, 9, 16, 22, 26, 28, 28, 26, 23, 21, 20, 19, 18, 18, 17,
            14, 11, 8, 6, 5, 5, 6, 6, 7, 8, 9, 9, 10, 10, 10, 8, 5, 3, 2, 4,
            5, 3, -2, -10, -16, -20, -22, -24, -25, -25, -23, -17, -11, -5, -1, -2, -6, -11, -17, -19,
            -18, -15, -10, -5, -2, 0, -1, -4, -7, -7, -7, -9, -9, -7, -3, 2, 7, 9, 8, 7,
            6, 4, 3, 5, 8, 10, 8, 4, -1, -7, -12, -15, -18, -18, -13, -6, -1, 1, 1, 0,
            -2, -6, -9, -11, -8, -3, 1, 3, 3, 2, 0, -2, -4, -6, -9, -9, -7, -2, 3, 9,
            13, 12, 9, 5, 1, 0, 2, 9, 15, 18, 17, 13, 7, 1, 0, -1, -2, -1, 0, 4,
            9, 14, 16, 12, 6, 0, -3, -5, -4, -1, 1, 3, 1, -1, -6, -10, -12, -14, -14, -11,
            -6, 0, 4, 8, 9, 8, 4, 0, -5, -6, -1, 5, 8, 7, 4, 1, 0, -2, -3, -4,
            -3, -2, 0, 3, 7, 10, 11, 8, 5, 1, -1, -2, -2, -3, -3, -1, 1, 2, 2, 1,
            1, 0, 0, 0, 0, 3, 9, 15, 18, 18, 16, 11, 5, 0, 0, 0, 2, 3, 4, 3,
            4, 6, 7, 6, 3, 0, 0, 3, 11, 18, 22, 21, 19, 14, 7, 3, 1, 0, 0, 0,
            0, -1, -3, -5, -8, -10, -12, -11, -10, -5, 0, 3, 5, 6, 5, 1, -2, -5, -8, -9,
            -9, -9, -10, -14, -18, -21, -25, -28, -30, -31, -30, -24, -13, -3, 4, 7, 4, 0, -4, -6,
            -8, -10, -13, -15, -17, -16, -15, -13, -13, -14, -15, -15, -12, -6, -1, 0, 2, 3, 3, 0,
            -2, -3, -2, 0, 0, -1, -1, 0, 1, 1, -1, -5, -11, -16, -19, -17, -11, -4, 1, 5,
            6, 9, 12, 15, 15, 12, 7, 2, 0, 0, 1, 2, 0, -1, -5, -9, -10, -6, 0, 8,
            14, 18, 20, 21, 22, 21, 21, 20, 20, 21, 22, 24, 25, 25, 23, 19, 12, 4, 0, -2,
            0, 5, 12, 19, 22, 24, 24, 22, 19, 14, 9, 4, 3, 5, 9, 9, 6, 1, -5, -10,
            -14, -15, -13, -12, -12, -13, -14, -13, -11, -10, -11, -13, -13, -11, -8, -5, -3, -2, -2, -5,
            -12, -20, -24, -22, -17, -11, -6, -2, 0, 3, 4, 3, 3, 3, 1, 1, 3, 8, 11, 12,
            9, 3, -2, -7, -10, -11, -10, -8, -7, -6, -4, -4, -5, -7, -8, -9, -8, -7, -5, -2,
            0, 1, 0, -4, -9, -13, -16, -15, -10, -6, -5, -4, -4, -3, -2, 1, 4, 4, 3, 2,
            4, 8, 10, 10, 7, 4, 2, 1, 0, 1, 3, 3, 3, 3, 6, 9, 13, 14, 12, 8,
            2, 0, -1, 0, 3, 4, 3, 0, -3, -7, -10, -11, -9, -8, -7, -5, -1, 3, 6, 7,
            5, 1, -3, -7, -8, -3, 3, 8, 10, 8, 3, -2, -6, -6, -3, -1, 0, 2, 5, 8,
            12, 12, 8, 2, -2, -4, -4, -1, 1, 3, 3, 2, 1, -1, -3, -3, -1, 0, 2, 3,
            6, 10, 13, 15, 13, 9, 4, 0, 0, 3, 7, 9, 7, 5, 2, 0, 0, 0, 2, 2,
            3, 5, 9, 14, 18, 18, 16, 12, 8, 6, 7, 9, 11, 9, 6, 3, 0, -2, -4, -7,
            -10, -12, -13, -10, -3, 5, 12, 14, 12, 9, 5, 1, -1, -2, -5, -9, -13, -17, -20, -22,
            -22, -20, -20, -22, -22, -20, -14, -5, 0, 1, 0, -5, -12, -17, -18, -14, -10, -8, -7, -6,
            -5, -3, -4, -9, -15, -19, -21, -20, -17, -10, -4, 0, 2, 2, 1, 2, 4, 6, 6, 5,
            3, 0, -2, -4, -8, -12, -17, -20, -20, -16, -7, 2, 9, 10, 8, 5, 1, 0, 1, 4,
            5, 6, 5, 6, 6, 6, 4, 0, -6, -11, -14, -15, -11, -3, 4, 10, 15, 18, 18, 20,
            22, 24, 25, 25, 23, 21, 20, 20, 19, 18, 15, 11, 8, 8, 13, 18, 20, 19, 16, 14,
            13, 14, 16, 19, 20, 21, 20, 20, 21, 20, 15, 9, 2, -4, -10, -12, -11, -9, -9, -10,
            -10, -11, -11, -10, -8, -6, -5, -7, -9, -10, -8, -8, -9, -12, -15, -18, -20, -20, -18, -16,
            -14, -13, -12, -11, -7, -1, 2, 4, 3, 1, 0, 1, 7, 12, 13, 8, 2, -4, -9, -10,
            -8, -7, -8, -8, -8, -7, -5, -3, -3, -5, -6, -8, -9, -7, -3, 0, 0, -1, -8, -15,
            -20, -20, -17, -12, -9, -7, -7, -7, -5, -2, -1, -1, -1, -2, -2, 1, 6, 9, 8, 4,
            0, -4, -5, -3, 0, 4, 6, 7, 7, 9, 11, 11, 9, 8, 6, 3, 2, 5, 9, 10,
            8, 4, 0, -4, -6, -7, -7, -6, -4, -2, -1, 0, 1, 1, 0, 0, -1, -3, -3, 0,
            2, 3, 3, 2, 1, -1, -1, 0, 1, 3, 2, 0, 0, 3, 7, 8, 6, 3, 0, -2,
            -2, 1, 4, 5, 4, 1, -2, -3, -2, -1, 0, 1, 3, 3, 4, 7, 10, 11, 11, 9,
            4, 0, 0, 2, 6, 10, 11, 9, 6, 3, 2, 1, 1, 1, 0, 1, 5, 11, 17, 20,
            19, 17, 14, 13, 14, 14, 14, 11, 7, 2, -2, -5, -6, -7, -6, -4, -1, 1, 6, 12,
            17, 18, 15, 8, 0, -8, -10, -8, -4, -1, -2, -8, -12, -14, -13, -13, -13, -15, -18, -20,
            -19, -16, -13, -12, -12, -13, -16, -15, -11, -7, -5, -5, -7, -10, -13, -17, -21, -23, -23, -22,
            -21, -19, -14, -7, -2, 0, 0, -2, -4, -5, -4, -3, -1, 0, 0, -1, -3, -3, -5, -6,
            -8, -11, -16, -18, -15, -10, -5, -1, 1, 2, 3, 6, 9, 10, 10, 7, 1, -2, -3, -2,
            -3, -4, -6, -8, -8, -6, -3, -1, 0, 0, 1, 3, 6, 10, 12, 14, 17, 18, 18, 18,
            20, 23, 24, 23, 20, 14, 8, 5, 5, 9, 13, 17, 17, 17, 19, 22, 23, 23, 23, 21,
            19, 20, 22, 24, 24, 21, 15, 8, 0, -2, -2, -1, 0, 0, -2, -5, -6, -6, -7, -7,
            -7, -7, -7, -5, -4, -3, -6, -9, -14, -17, -19, -19, -18, -16, -14, -13, -13, -14, -13, -12,
            -10, -5, -1, 0, 0, 0, 3, 5, 6, 5, 2, -1, -3, -4, -4, -3, -2, -3, -5, -6,
            -5, -4, -4, -3, -3, -3, -4, -3, -4, -5, -6, -8, -11, -13, -14, -13, -12, -10, -8, -9,
            -10, -9, -8, -7, -6, -6, -6, -8, -8, -6, -3, 0, 3, 2, 0, -1, -2, -2, 0, 1,
            4, 4, 4, 6, 7, 9, 10, 9, 8, 6, 5, 4, 4, 4, 5, 5, 4, 3, 2, 0,
            -1, 0, 1, 1, 0, 0, 0, 0, 0, -1, -3, -4, -3, 0, 2, 5, 5, 3, 0, -1,
            0, 1, 4, 6, 6, 4, 5, 7, 8, 8, 7, 5, 1, -2, -4, -3, 0, 5, 7, 6,
            3, 0, 0, 0, 2, 4, 4, 4, 3, 2, 2, 3, 6, 8, 9, 8, 7, 6, 6, 6,
            5, 2, -2, -5, -5, -4, 0, 3, 5, 7, 10, 14, 18, 21, 22, 19, 14, 10, 7, 5,
            3, 2, 0, 0, 0, 2, 3, 5, 6, 8, 7, 6, 5, 5, 4, 4, 4, 4, 4, 5,
            3, 1, 2, 3, 2, -1, -4, -7, -11, -14, -16, -18, -20, -19, -16, -14, -10, -6, -5, -7,
            -8, -9, -12, -15, -16, -16, -17, -17, -16, -15, -13, -13, -14, -17, -21, -24, -23, -20, -14, -7,
            -3, -2, 0, 0, 0, -1, -2, -3, -4, -4, -3, -4, -7, -9, -12, -14, -15, -14, -12, -9,
            -3, 1, 4, 4, 2, 0, -2, -2, 0, 2, 4, 4, 4, 3, 1, 0, -4, -8, -10, -11,
            -10, -8, -5, -2, 0, 0, 2, 2, 4, 8, 12, 15, 17, 17, 17, 16, 16, 17, 17, 15,
            13, 11, 10, 10, 12, 15, 16, 18, 20, 21, 22, 23, 24, 25, 25, 25, 24, 24, 24, 23,
            20, 17, 15, 11, 8, 7, 7, 6, 4, 3, 3, 2, 1, 0, 0, -1, -3, -5, -7, -6,
            -4, -3, -4, -7, -11, -16, -20, -20, -17, -16, -15, -14, -14, -13, -10, -7, -6, -4, -2, -1,
            -1, 0, 0, 0, -1, 0, -1, -2, -4, -4, -4, -2, 0, 2, 3, 2, 0, -2, -6, -8,
            -8, -7, -6, -5, -5, -6, -8, -9, -10, -12, -13, -12, -11, -11, -11, -10, -10, -9, -7, -6,
            -6, -8, -11, -13, -13, -10, -6, -4, -4, -5, -6, -5, -3, 0, 2, 3, 5, 5, 3, 3,
            3, 4, 4, 5, 6, 6, 5, 4, 3, 4, 5, 6, 4, 1, 0, 0, 1, 2, 3, 2,
            1, 1, 2, 2, 1, 0, -3, -7, -8, -6, -3, 0, 2, 4, 5, 5, 5, 5, 4, 5,
            5, 4, 3, 3, 4, 5, 6, 7, 5, 2, 0, 1, 2, 3, 3, 2, 0, -3, -3, -3,
            -2, 0, 3, 7, 11, 15, 17, 16, 14, 10, 4, -1, -5, -7, -8, -6, -4, -2, -1, 0,
            3, 5, 8, 10, 11, 10, 11, 12, 13, 13, 11, 8, 5, 3, 4, 6, 8, 11, 11, 9,
            5, 0, -2, -5, -3, 0, 4, 7, 11, 15, 17, 17, 14, 9, 3, 0, 0, 0, 1, 2,
            1, -2, -5, -7, -10, -12, -12, -12, -12, -12, -10, -8, -7, -6, -6, -6, -8, -9, -9, -9,
            -10, -12, -15, -20, -23, -24, -25, -24, -20, -17, -16, -15, -13, -10, -7, -4, -1, -3, -5, -6,
            -7, -7, -7, -6, -6, -7, -7, -6, -8, -10, -11, -13, -15, -14, -11, -8, -5, -2, 0, 1,
            1, 2, 1, 0, 1, 1, 0, -1, -1, -1, -3, -4, -7, -11, -14, -15, -13, -9, -4, 0,
            2, 2, 0, 0, 0, 2, 7, 11, 13, 13, 12, 12, 12, 12, 12, 10, 7, 6, 7, 10,
            16, 21, 23, 23, 22, 22, 20, 20, 20, 22, 23, 26, 28, 28, 26, 24, 20, 17, 15, 15,
            14, 12, 13, 13, 12, 10, 9, 7, 6, 6, 6, 4, 2, 1, 0, -1, -2, -4, -8, -14,
            -17, -19, -18, -14, -9, -6, -7, -8, -10, -11, -12, -11, -9, -9, -8, -7, -6, -4, -2, 0,
            0, -2, -4, -6, -6, -5, -1, 1, 1, 1, 1, 0, 0, 0, -2, -5, -8, -9, -9, -8,
            -6, -5, -7, -10, -12, -13, -13, -11, -7, -6, -6, -7, -9, -12, -12, -12, -13, -15, -15, -14,
            -12, -8, -5, -4, -6, -9, -11, -12, -10, -5, -1, 1, 4, 6, 6, 5, 3, 2, 0, 0,
            -1, -1, 0, 4, 9, 9, 7, 5, 3, 2, 2, 5, 6, 6, 5, 2, 0, 0, 0, -1,
            -3, -5, -4, -2, 1, 4, 6, 5, 1, -1, -5, -7, -5, -1, 4, 8, 12, 14, 14, 14,
            12, 10, 6, 2, 0, -3, -4, -2, -1, -2, -4, -4, -3, 0, 6, 12, 15, 15, 14, 11,
            8, 6, 5, 3, 0, 0, 0, 1, 3, 4, 3, 0, -2, -4, -5, -4, -1, 3, 6, 9,
            12, 12, 13, 14, 16, 16, 14, 11, 7, 4, 4, 6, 6, 6, 6, 5, 3, 3, 3, 3,
            4, 5, 7, 9, 11, 14, 17, 16, 14, 11, 8, 6, 7, 7, 5, 1, -2, -6, -8, -8,
            -8, -9, -10, -9, -7, -4, 0, 4, 3, 0, -5, -9, -13, -15, -14, -11, -9, -10, -14, -19,
            -23, -24, -24, -23, -21, -19, -17, -15, -12, -7, -5, -4, -5, -8, -10, -10, -8, -6, -5, -4,
            -5, -8, -11, -13, -15, -18, -19, -16, -12, -9, -5, -3, -3, -3, -3, -4, -3, 0, 2, 4,
            4, 3, 0, -3, -5, -7, -9, -12, -15, -16, -15, -11, -4, 0, 2, 0, -1, -4, -5, -3,
            0, 3, 6, 7, 6, 5, 6, 8, 7, 6, 5, 5, 5, 8, 12, 14, 15, 16, 16, 15,
            16, 20, 24, 25, 26, 27, 27, 26, 25, 23, 20, 17, 15, 13, 13, 16, 20, 23, 25, 24,
            21, 16, 12, 10, 8, 8, 9, 8, 6, 4, 4, 2, 0, -5, -10, -13, -13, -11, -8, -7,
            -6, -6, -8, -9, -10, -11, -11, -11, -9, -7, -7, -7, -6, -7, -8, -9, -9, -9, -7, -2,
            2, 5, 6, 4, 0, -4, -6, -5, -4, -3, -2, -3, -3, -3, -2, -2, -4, -8, -13, -16,
            -15, -10, -6, -4, -3, -4, -7, -9, -10, -12, -14, -14, -13, -13, -13, -13, -13, -13, -12, -12,
            -13, -12, -9, -4, 0, 1, 2, 0, -3, -5, -5, -3, -2, 0, 1, 3, 5, 7, 8, 9,
            8, 5, 1, -1, 0, 1, 3, 4, 5, 5, 4, 6, 8, 9, 8, 5, 0, -4, -7, -8,
            -8, -7, -6, -5, -3, 0, 2, 5, 8, 11, 13, 12, 11, 9, 7, 4, 1, 0, -2, -3,
            -1, 1, 2, 3, 2, 0, -3, -4, -2, 0, 4, 6, 8, 8, 11, 13, 14, 11, 6, 1,
            -2, -3, -1, 0, 2, 3, 2, -1, -6, -7, -6, -3, 0, 5, 8, 9, 10, 10, 10, 11,
            12, 11, 10, 9, 10, 10, 9, 9, 6, 2, -1, -2, -3, -2, 1, 6, 10, 13, 15, 17,
            17, 15, 12, 8, 7, 8, 10, 11, 10, 8, 4, 0, -4, -5, -5, -4, -3, -4, -3, -1,
            1, 3, 2, 1, -1, -4, -6, -6, -5, -5, -5, -6, -10, -15, -20, -23, -25, -24, -21, -19,
            -17, -16, -13, -12, -11, -10, -10, -12, -12, -10, -7, -4, -2, -3, -6, -11, -14, -16, -18, -19,
            -19, -18, -17, -15, -11, -7, -4, -2, -2, -3, -4, -3, -2, -1, 0, 2, 1, 0, -4, -8,
            -10, -11, -10, -10, -10, -9, -7, -6, -5, -5, -7, -9, -10, -7, -3, 1, 6, 7, 6, 5,
            3, 1, -1, -4, -5, -4, 0, 4, 8, 11, 14, 15, 13, 12, 13, 15, 17, 21, 24, 24,
            24, 23, 21, 20, 20, 20, 19, 18, 19, 20, 21, 23, 25, 25, 23, 20, 19, 19, 20, 21,
            20, 18, 16, 12, 8, 4, 1, 0, -2, -4, -4, -2, -1, 0, -1, -4, -8, -10, -11, -12,
            -11, -10, -10, -9, -8, -7, -8, -8, -8, -8, -8, -8, -7, -6, -5, -3, -1, 0, 0, -1,
            -3, -3, -1, 1, 0, -1, -3, -5, -5, -5, -4, -5, -7, -7, -5, -5, -4, -4, -3, -3,
            -4, -7, -9, -13, -15, -17, -18, -15, -11, -7, -6, -6, -7, -8, -12, -14, -16, -16, -15, -11,
            -9, -7, -5, -2, -1, 0, 0, 0, 0, 0, 0, 0, 0, 0, 1, 0, -2, -2, 0, 2,
            8, 13, 17, 16, 12, 7, 1, -1, -2, -2, -2, -2, -1, 0, 0, -1, -2, -4, -4, -3,
            -2, 0, 1, 4, 8, 10, 11, 10, 7, 5, 3, 1, 0, 1, 2, 1, 1, 0, 0, -2,
            -3, -2, -1, 1, 4, 6, 7, 7, 7, 6, 5, 5, 6, 7, 6, 6, 5, 4, 4, 2,
            0, -4, -7, -9, -8, -6, -3, 0, 4, 8, 10, 9, 8, 8, 9, 9, 10, 10, 9, 9,
            9, 8, 6, 4, 2, 0, 0, 1, 4, 7, 8, 8, 9, 10, 11, 13, 14, 14, 15, 14,
            13, 12, 11, 10, 7, 5, 2, 0, -1, -1, 0, 0, 3, 5, 5, 3, 1, 0, 0, 0,
            0, 0, 0, 0, 0, 0, -2, -7, -12, -17, -20, -22, -22, -23, -21, -19, -17, -15, -13, -11,
            -10, -9, -8, -7, -6, -5, -4, -6, -9, -13, -16, -19, -19, -17, -16, -15, -12, -11, -11, -12,
            -13, -13, -12, -10, -8, -5, -3, 0, 1, 3, 5, 5, 1, -5, -10, -12, -12, -12, -11, -11,
            -11, -10, -8, -6, -6, -5, -5, -4, -3, -1, 0, 0, 0, -1, -2, -3, -3, -3, -3, -3,
            -2, 0, 1, 2, 2, 3, 5, 9, 11, 12, 13, 15, 18, 21, 23, 22, 19, 16, 15, 15,
            16, 18, 20, 20, 20, 22, 23, 25, 26, 27, 25, 22, 20, 18, 19, 20, 22, 22, 19, 16,
            13, 11, 9, 6, 3, 1, 0, 0, 0, -1, -3, -5, -7, -8, -8, -8, -7, -6, -5, -6,
            -8, -10, -12, -13, -13, -13, -11, -8, -5, -1, 0, 2, 1, -2, -7, -11, -12, -10, -6, -2,
            0, 1, 0, 0, -1, -2, -1, -1, -2, -4, -6, -7, -8, -8, -8, -9, -9, -9, -7, -6,
            -5, -4, -4, -7, -11, -15, -18, -19, -19, -17, -15, -12, -10, -7, -6, -5, -4, -6, -9, -10,
            -10, -7, -5, -3, -3, -4, -3, -2, -1, 0, 1, 2, 1, 3, 5, 8, 9, 10, 9, 7,
            5, 3, 2, 1, 0, 1, 0, 0, -2, -4, -4, -3, -1, 0, 0, 0, 1, 3, 5, 5,
            4, 2, 1, 1, 3, 4, 6, 7, 5, 3, 0, -1, -2, -1, 0, -1, -2, -2, 0, 1,
            4, 7, 8, 9, 9, 8, 7, 5, 5, 5, 5, 4, 2, 0, 0, -1, -2, -2, -2, -3,
            -3, -2, 0, 1, 4, 4, 4, 4, 4, 7, 10, 12, 11, 9, 6, 5, 5, 5, 3, 0,
            0, 0, 3, 7, 10, 12, 10, 8, 7, 8, 10, 12, 13, 12, 12, 13, 13, 12, 10, 10,
            9, 7, 5, 3, 1, 0, 1, 3, 3, 2, 2, 3, 4, 7, 9, 9, 7, 5, 2, -1,
            -3, -5, -8, -11, -15, -17, -17, -15, -13, -12, -13, -15, -16, -16, -14, -12, -11, -11, -11, -10,
            -8, -6, -4, -5, -8, -12, -16, -18, -19, -18, -18, -18, -18, -17, -16, -14, -11, -8, -7, -6,
            -5, -4, -4, -3, -1, 0, 0, -2, -5, -8, -9, -9, -9, -9, -9, -9, -10, -10, -9, -7,
            -7, -7, -6, -5, -2, 0, 0, 0, -1, -3, -7, -9, -9, -8, -6, -4, -3, -1, 0, 2,
            4, 4, 4, 3, 4, 6, 8, 11, 15, 17, 17, 15, 13, 13, 15, 19, 21, 22, 21, 20,
            18, 18, 19, 20, 20, 21, 22, 24, 27, 28, 28, 26, 23, 20, 16, 14, 13, 13, 13, 12,
            12, 10, 8, 6, 5, 2, 0, -3, -6, -8, -8, -8, -8, -8, -9, -9, -8, -6, -4, -3,
            -4, -6, -8, -10, -11, -10, -9, -8, -8, -7, -6, -4, -1, 0, 0, 0, -1, -3, -4, -4,
            -4, -4, -4, -3, -3, -2, -1, 0, 0, -1, -2, -5, -7, -8, -7, -7, -8, -9, -10, -11,
            -12, -13, -11, -9, -8, -9, -12, -14, -14, -10, -7, -5, -6, -9, -12, -13, -12, -10, -9, -9,
            -9, -7, -5, -1, 0, 2, 2, 2, 3, 5, 7, 8, 7, 6, 4, 3, 2, 1, 0, 1,
            1, 1, 1, 0, 0, 0, 0, -1, -2, -2, -2, 0, 2, 4, 6, 7, 6, 4, 3, 4,
            4, 4, 2, 0, -1, -2, -2, -1, 0, 2, 1, 0, 0, 0, 1, 4, 6, 6, 6, 5,
            5, 7, 8, 8, 6, 4, 2, 1, 0, 0, 0, -1, -3, -4, -3, -1, 0, 2, 3, 4,
            5, 4, 4, 4, 5, 4, 3, 2, 3, 4, 5, 7, 8, 7, 5, 3, 2, 2, 3, 4,
            4, 5, 6, 7, 9, 12, 15, 17, 17, 15, 12, 11, 10, 9, 7, 6, 4, 2, 1, 2,
            4, 7, 10, 11, 10, 8, 6, 6, 6, 7, 6, 4, 3, 4, 4, 4, 2, 0, -5, -9,
            -12, -13, -14, -15, -15, -15, -15, -14, -13, -12, -11, -9, -8, -7, -7, -6, -7, -8, -9, -12,
            -15, -18, -20, -19, -17, -15, -14, -15, -16, -17, -17, -15, -13, -10, -9, -7, -5, -3, -2, -1,
            -2, -4, -6, -7, -8, -8, -8, -9, -9, -10, -10, -9, -7, -6, -4, -3, -4, -5, -5, -6,
            -7, -7, -7, -6, -6, -5, -4, -4, -3, -3, -4, -5, -5, -5, -5, -4, -1, 0, 1, 1,
            2, 5, 8, 12, 14, 13, 11, 10, 10, 11, 13, 14, 14, 15, 17, 20, 23, 25, 25, 23,
            19, 17, 18, 20, 21, 22, 22, 23, 24, 25, 26, 26, 24, 22, 19, 15, 12, 9, 7, 6,
            5, 4, 1, 0, -2, -2, -1, 0, 0, -2, -4, -6, -8, -10, -10, -11, -11, -9, -7, -5,
            -4, -4, -4, -5, -6, -8, -9, -8, -6, -4, -3, -3, -3, -4, -4, -4, -3, -4, -4, -2,
            0, 1, 2, 2, 0, -2, -5, -7, -8, -8, -8, -8, -8, -9, -9, -9, -9, -8, -7, -7,
            -8, -8, -9, -9, -9, -9, -10, -12, -14, -16, -16, -15, -13, -11, -9, -7, -6, -5, -5, -4,
            -4, -4, -3, -1, 1, 4, 6, 8, 8, 8, 7, 4, 1, 0, -2, -2, -1, -1, 0, -1,
            0, 0, 0, 0, 0, 0, 0, 2, 4, 6, 5, 3, 2, 1, 1, 3, 3, 2, 1, 0,
            0, -1, -1, -1, -3, -4, -3, -1, 1, 4, 7, 10, 11, 11, 9, 5, 3, 2, 2, 2,
            2, 2, 1, 1, 2, 3, 3, 2, 0, -2, -2, -1, 0, 1, 1, 1, 2, 2, 4, 5,
            7, 7, 7, 6, 5, 3, 1, 0, -1, -2, -2, 0, 2, 6, 9, 10, 11, 11, 10, 9,
            9, 9, 10, 10, 11, 12, 11, 9, 8, 8, 8, 8, 6, 4, 4, 4, 6, 7, 8, 9,
            8, 8, 10, 13, 14, 13, 11, 8, 5, 5, 4, 2, 0, -3, -6, -8, -9, -9, -9, -10,
            -11, -11, -10, -9, -9, -10, -11, -10, -9, -8, -7, -6, -6, -7, -9, -12, -15, -19, -21, -21,
            -20, -19, -16, -14, -13, -12, -11, -10, -11, -11, -11, -10, -9, -8, -6, -5, -5, -6, -7, -8,
            -8, -6, -5, -5, -5, -6, -8, -9, -8, -8, -8, -7, -7, -6, -5, -3, -2, -2, -3, -5,
            -8, -10, -11, -10, -8, -6, -4, -2, -2, -1, -2, -3, -3, -3, -3, -2, 0, 1, 3, 5,
            8, 9, 9, 9, 10, 12, 13, 15, 15, 15, 15, 15, 16, 17, 18, 18, 19, 19, 21, 23,
            24, 25, 24, 23, 22, 22, 22, 23, 24, 23, 22, 20, 17, 15, 12, 10, 9, 7, 4, 2,
            1, 0, 0, 0, 0, -2, -4, -6, -7, -8, -8, -8, -8, -7, -6, -5, -4, -4, -5, -6,
            -7, -8, -8, -9, -8, -6, -4, -4, -4, -5, -4, -4, -2, -1, -1, 0, 0, 0, 0, 0,
            0, -3, -6, -7, -6, -6, -5, -5, -6, -7, -8, -8, -9, -9, -8, -8, -8, -8, -7, -7,
            -8, -8, -9, -11, -14, -15, -16, -16, -14, -13, -12, -10, -9, -7, -6, -5, -4, -3, -2, -1,
            0, 2, 4, 6, 6, 6, 5, 4, 3, 1, 0, 0, 0, -1, -1, -2, -2, -1, 0, 0,
            0, 0, 0, 2, 4, 6, 6, 4, 2, 1, 0, 1, 2, 2, 1, 0, 0, 0, -1, 0,
            -1, -2, -2, -2, -1, 1, 4, 7, 9, 10, 10, 8, 5, 4, 3, 3, 2, 2, 1, 1,
            0, 1, 2, 2, 1, 0, -1, -1, 0, 1, 2, 2, 2, 2, 2, 3, 5, 6, 6, 6,
            6, 4, 3, 1, 0, -1, -2, -1, 0, 2, 6, 9, 10, 11, 11, 10, 9, 9, 10, 10,
            10, 11, 12, 11, 9, 8, 8, 8, 8, 6, 4, 4, 4, 11, 9, 8, 8, 8, 8, 6,
            4,
        };
    }

    private static byte[] wave001() {
        return new byte[] {
            0, 0, 0, 1, 1, 0, 0, 0, 0, -3, -3, 0, 0, -1, 0, 0, 0, 1, 3, 2,
            -1, 0, 2, 0, -2, -3, -3, -2, 0, -1, -3, -2, 1, 2, 1, 0, 1, 3, 5, 4,
            0, -3, -2, 0, -1, -5, -6, -2, 1, 2, 2, 5, 10, 12, 11, 9, 9, 10, 9, 7,
            5, 3, 1, 2, 4, 1, -6, -9, -8, -7, -7, -7, -5, -3, 1, 2, -2, -7, -8, -5,
            -3, -5, -6, -3, 1, 4, 3, 1, 1, 7, 13, 14, 10, 7, 8, 12, 14, 15, 12, 10,
            10, 10, 5, -2, -5, -4, -6, -12, -18, -20, -18, -15, -14, -16, -17, -15, -16, -18, -20, -21,
            -19, -20, -22, -24, -23, -22, -21, -20, -23, -25, -21, -15, -13, -14, -13, -11, -9, -6, -6, -6,
            -2, 4, 7, 7, 9, 13, 15, 15, 11, 6, 4, 6, 11, 14, 13, 12, 12, 12, 15, 16,
            17, 20, 24, 25, 21, 17, 19, 22, 22, 20, 16, 12, 9, 8, 6, 2, 0, 1, 1, -2,
            -6, -9, -11, -11, -11, -14, -15, -9, -2, 0, -1, 0, 3, 5, 3, 2, 0, 0, 0, 0,
            2, 2, 4, 7, 6, 3, 0, -1, 0, 2, 2, 2, 3, 9, 13, 14, 13, 12, 12, 13,
            14, 11, 7, 8, 13, 13, 6, 0, 0, 0, 1, -2, -8, -12, -11, -10, -12, -16, -19, -17,
            -13, -10, -10, -10, -7, -2, 0, -2, -9, -12, -10, -9, -7, -3, 4, 12, 19, 20, 16, 13,
            13, 12, 12, 13, 16, 20, 22, 22, 21, 19, 15, 10, 4, -1, -4, -4, -4, -6, -10, -14,
            -15, -16, -17, -18, -19, -17, -14, -13, -16, -19, -21, -24, -27, -30, -31, -30, -28, -26, -24, -26,
            -26, -21, -16, -14, -16, -17, -15, -9, -2, 3, 7, 10, 12, 9, 4, 1, 3, 6, 9, 10,
            8, 6, 6, 7, 7, 7, 9, 12, 15, 15, 14, 15, 19, 22, 20, 16, 14, 11, 9, 7,
            4, 3, 3, 2, 1, -2, -7, -12, -16, -17, -19, -20, -17, -14, -11, -8, -4, -2, 0, 3,
            2, -2, -5, -5, -2, 0, 2, 1, 3, 7, 8, 3, 0, 0, 3, 5, 3, 0, 0, 2,
            5, 8, 8, 7, 11, 19, 24, 23, 21, 21, 20, 19, 14, 8, 7, 10, 12, 10, 6, 2,
            0, -3, -8, -13, -14, -14, -14, -13, -12, -9, -5, -2, -2, -4, -7, -10, -12, -13, -11, -6,
            0, 5, 8, 9, 10, 12, 13, 12, 10, 11, 15, 19, 20, 19, 19, 19, 17, 16, 15, 12,
            10, 9, 5, 0, -4, -9, -12, -12, -13, -16, -17, -12, -8, -7, -8, -10, -13, -13, -13, -15,
            -18, -21, -23, -25, -26, -24, -21, -17, -14, -16, -20, -22, -17, -10, -6, -3, 1, 5, 5, 2,
            0, 1, 4, 6, 7, 5, 3, 3, 5, 5, 4, 4, 5, 6, 8, 9, 11, 13, 17, 19,
            19, 19, 17, 15, 14, 12, 9, 7, 8, 9, 7, 1, -4, -6, -6, -9, -14, -18, -20, -19,
            -16, -14, -12, -6, 0, 4, 4, 0, -2, -3, 0, 2, 0, -1, 0, 6, 9, 9, 6, 5,
            6, 6, 4, 1, 1, 3, 5, 4, 2, 4, 8, 12, 14, 16, 18, 19, 19, 17, 14, 13,
            14, 14, 13, 11, 9, 7, 7, 5, 0, -2, -3, -5, -10, -14, -13, -8, -2, 0, 0, -1,
            -3, -6, -9, -12, -14, -14, -10, -5, -2, -1, 1, 5, 6, 5, 3, 3, 6, 11, 11, 9,
            9, 10, 11, 10, 8, 5, 3, 2, 2, -1, -7, -12, -15, -17, -20, -22, -20, -15, -13, -15,
            -15, -14, -10, -6, -6, -9, -12, -16, -20, -23, -23, -21, -17, -13, -12, -16, -18, -16, -14, -10,
            -6, -3, 0, 1, 4, 7, 8, 8, 8, 10, 10, 6, 5, 7, 9, 10, 7, 5, 6, 7,
            6, 3, 2, 6, 10, 14, 16, 14, 13, 14, 15, 14, 11, 9, 11, 13, 12, 9, 5, 4,
            4, 3, -4, -13, -18, -17, -15, -15, -13, -8, -2, 1, 4, 3, 3, 4, 4, 2, 0, 1,
            2, 3, 6, 7, 6, 6, 7, 6, 3, 3, 3, 3, 0, -2, -4, -2, 0, 0, 1, 3,
            7, 9, 10, 10, 9, 11, 13, 13, 10, 7, 5, 7, 9, 9, 6, 2, 0, -3, -9, -14,
            -14, -10, -5, -1, -1, 0, 0, -1, -5, -10, -15, -17, -14, -9, -7, -7, -4, 0, 3, 3,
            1, 2, 5, 7, 7, 9, 12, 13, 14, 13, 9, 8, 11, 14, 14, 11, 7, 3, 0, -5,
            -8, -10, -12, -15, -18, -19, -17, -14, -9, -4, -1, -3, -8, -12, -13, -13, -14, -14, -13, -13,
            -15, -18, -20, -19, -17, -15, -15, -14, -11, -5, -1, 1, 2, 4, 7, 9, 9, 6, 4, 6,
            9, 11, 9, 6, 5, 5, 3, 0, -1, 0, 5, 10, 9, 7, 8, 11, 12, 12, 11, 10,
            10, 10, 11, 10, 12, 14, 14, 11, 6, 0, -3, -6, -10, -14, -15, -12, -8, -5, -3, 0,
            4, 6, 4, 2, 1, 2, 3, 4, 3, 3, 3, 5, 6, 4, 3, 2, 2, 2, 0, -4,
            -7, -5, -2, -3, -4, -2, 0, 1, 4, 7, 9, 11, 12, 12, 10, 6, 6, 10, 12, 11,
            9, 7, 5, 2, -4, -10, -14, -13, -10, -8, -5, -3, -2, -2, -5, -11, -15, -15, -16, -18,
            -19, -17, -13, -10, -9, -9, -8, -8, -6, -3, 1, 4, 5, 5, 6, 4, 5, 7, 9, 11,
            11, 9, 7, 6, 6, 5, 2, -2, -7, -12, -16, -18, -18, -14, -9, -7, -7, -8, -9, -8,
            -6, -6, -8, -10, -10, -11, -13, -16, -21, -22, -19, -18, -20, -21, -19, -15, -12, -11, -10, -5,
            0, 3, 2, 1, 1, 4, 7, 9, 10, 8, 7, 8, 7, 3, 2, 4, 6, 5, 4, 5,
            10, 15, 16, 16, 14, 14, 15, 15, 14, 15, 18, 22, 22, 22, 21, 17, 14, 10, 2, -5,
            -8, -8, -6, -5, -4, -1, 2, 5, 4, 4, 3, 3, 4, 4, 3, 0, 0, 2, 4, 5,
            5, 5, 7, 6, 3, 0, 0, 0, 0, -1, -3, -5, -4, 0, 2, 4, 7, 10, 12, 11,
            10, 10, 12, 14, 15, 17, 19, 19, 16, 10, 4, -1, -6, -8, -9, -8, -7, -6, -4, -2,
            -2, -5, -8, -12, -15, -16, -15, -14, -13, -11, -12, -14, -15, -13, -10, -7, -5, -4, -2, -2,
            -1, 0, 1, 4, 7, 8, 6, 4, 5, 9, 14, 14, 9, 3, -1, -4, -6, -11, -15, -13,
            -10, -10, -12, -13, -12, -10, -8, -6, -6, -6, -5, -5, -8, -13, -17, -18, -17, -19, -22, -24,
            -24, -22, -21, -20, -19, -15, -11, -11, -12, -9, -6, 0, 2, 3, 3, 4, 6, 8, 8, 7,
            5, 5, 6, 4, 2, 4, 8, 12, 13, 12, 13, 14, 14, 13, 12, 12, 13, 17, 21, 23,
            22, 23, 23, 18, 12, 5, 0, -2, -4, -6, -7, -7, -5, -4, -3, -2, 0, 1, 3, 2,
            -1, -2, -1, 0, 0, 0, 2, 5, 5, 4, 4, 6, 5, 3, 0, -2, -3, -4, -3, -3,
            -1, 1, 5, 7, 8, 9, 8, 7, 9, 13, 18, 22, 24, 25, 23, 20, 16, 12, 7, 3,
            0, -2, -3, -1, 1, 2, 1, 0, -2, -5, -7, -7, -7, -8, -9, -10, -12, -17, -18, -13,
            -8, -6, -8, -10, -9, -5, -3, -2, -1, 0, 1, 2, 2, 1, 4, 9, 13, 14, 11, 9,
            7, 6, 2, -2, -5, -4, -5, -6, -10, -13, -11, -10, -9, -8, -5, -2, 0, -1, -3, -6,
            -7, -7, -8, -13, -18, -21, -20, -19, -19, -20, -20, -19, -19, -19, -17, -15, -11, -7, -4, -3,
            -1, 1, 4, 7, 8, 7, 6, 7, 6, 5, 4, 4, 5, 7, 8, 9, 10, 12, 13, 12,
            10, 9, 10, 13, 14, 15, 20, 25, 25, 23, 20, 16, 12, 8, 4, 0, -2, -4, -6, -7,
            -6, -3, 0, 0, 0, 0, -1, -1, -1, -2, -2, -2, -1, 0, 2, 3, 4, 4, 5, 6,
            4, 1, -1, -4, -6, -6, -5, -2, 0, 1, 1, 0, 0, 0, 2, 5, 10, 14, 16, 20,
            24, 25, 22, 19, 16, 12, 7, 2, 1, 3, 5, 4, 1, -2, -4, -2, 0, 0, -1, -3,
            -5, -7, -10, -12, -13, -10, -8, -9, -12, -13, -10, -7, -7, -7, -7, -5, -3, -4, -3, -2,
            0, 4, 8, 10, 9, 9, 11, 10, 6, 3, 3, 4, 2, -2, -8, -11, -11, -11, -10, -10,
            -9, -8, -6, -4, -4, -3, -2, -2, -6, -10, -13, -15, -15, -16, -19, -21, -23, -24, -23, -22,
            -22, -22, -19, -17, -16, -14, -10, -5, -1, 0, 1, 4, 7, 8, 7, 5, 5, 5, 5, 4,
            4, 6, 9, 12, 12, 11, 10, 9, 7, 7, 8, 11, 14, 18, 20, 21, 22, 22, 20, 19,
            14, 8, 3, 0, -1, -2, -4, -5, -3, -2, -1, -1, 0, 0, -1, -1, 0, 0, -2, -2,
            -1, 0, 1, 3, 8, 11, 9, 5, 0, -1, -3, -4, -4, -4, -2, 0, -1, -2, -3, -2,
            -1, 0, 0, 0, 3, 11, 19, 22, 21, 18, 15, 14, 11, 8, 7, 8, 6, 1, -2, -4,
            -3, -1, 0, 0, -2, -3, -3, -4, -6, -9, -9, -8, -9, -12, -14, -13, -11, -10, -10, -10,
            -10, -8, -7, -8, -9, -9, -5, 0, 3, 4, 5, 7, 8, 9, 9, 10, 10, 9, 6, 2,
            -1, -3, -4, -4, -6, -10, -10, -8, -6, -5, -4, -2, 0, 0, -1, -3, -3, -4, -5, -9,
            -13, -15, -15, -16, -18, -20, -20, -19, -19, -20, -21, -19, -16, -13, -9, -6, -2, 0, 3, 5,
            6, 6, 5, 4, 4, 3, 3, 5, 9, 11, 11, 9, 8, 6, 5, 5, 5, 6, 6, 7,
            11, 15, 16, 17, 19, 20, 18, 15, 11, 7, 4, 1, -2, -4, -3, -3, -3, -4, -4, -2,
            0, 2, 1, 0, -2, -3, -4, -3, -1, 1, 7, 11, 10, 6, 4, 4, 3, 1, -1, -3,
            -3, -1, 0, 0, 0, -1, -3, -5, -8, -7, -1, 6, 12, 14, 14, 15, 16, 17, 16, 15,
            14, 13, 10, 6, 3, 0, 0, 0, 0, -2, -3, -2, -2, -3, -5, -5, -6, -7, -8, -11,
            -14, -16, -16, -14, -12, -11, -11, -11, -12, -14, -15, -13, -9, -6, -4, -4, -3, 0, 3, 5,
            7, 9, 10, 10, 9, 7, 6, 6, 4, 0, -4, -7, -7, -6, -7, -8, -6, -5, -4, -3,
            -2, -1, -1, -1, -2, -4, -7, -10, -12, -12, -14, -17, -17, -18, -19, -22, -23, -23, -22, -21,
            -19, -16, -13, -9, -4, 1, 3, 3, 2, 1, 2, 2, 3, 5, 7, 9, 10, 9, 9, 9,
            9, 7, 6, 6, 6, 6, 8, 9, 10, 14, 18, 22, 23, 21, 18, 17, 15, 11, 7, 5,
            3, 2, 0, -2, -2, 0, 3, 5, 3, 0, -2, -2, -2, -1, -1, 1, 4, 5, 5, 7,
            9, 10, 8, 3, 0, -2, 0, 2, 3, 3, 1, 0, -2, -5, -7, -5, -2, 1, 3, 5,
            7, 10, 14, 18, 19, 19, 19, 18, 17, 15, 11, 9, 7, 6, 4, 2, 1, 1, 0, -1,
            -2, -1, 0, -1, -5, -10, -12, -13, -12, -11, -11, -11, -10, -12, -14, -15, -14, -12, -11, -12,
            -13, -10, -7, -5, -2, 0, 1, 3, 6, 9, 10, 10, 10, 10, 8, 5, 1, 0, -1, -3,
            -4, -5, -6, -7, -6, -4, -3, -3, -1, 0, 0, -1, -3, -5, -6, -6, -8, -11, -13, -14,
            -15, -16, -18, -20, -22, -23, -24, -23, -21, -17, -12, -7, -4, -3, -2, 0, 0, 0, 0, 0,
            3, 6, 7, 7, 7, 8, 9, 9, 8, 6, 5, 4, 4, 4, 4, 8, 13, 16, 18, 18,
            19, 20, 20, 19, 17, 13, 9, 5, 1, 0, 0, 3, 5, 3, 0, 0, 0, 0, -1, -3,
            -5, -5, -3, 0, 2, 5, 7, 8, 6, 2, 0, 0, 1, 3, 4, 3, 1, 0, 0, -3,
            -5, -5, -4, -3, -2, -2, 0, 4, 7, 9, 12, 16, 19, 21, 20, 17, 16, 17, 17, 14,
            11, 9, 6, 3, 2, 2, 3, 5, 4, 2, -1, -4, -6, -6, -6, -8, -9, -9, -9, -9,
            -9, -10, -10, -11, -12, -13, -12, -11, -10, -9, -7, -5, -4, -2, 1, 4, 8, 10, 11, 11,
            12, 11, 8, 5, 4, 2, 0, -1, -3, -5, -6, -5, -4, -4, -4, -4, -3, -2, -3, -3,
            -2, -3, -5, -8, -9, -9, -9, -11, -13, -16, -19, -20, -22, -24, -25, -23, -19, -16, -13, -11,
            -8, -6, -5, -5, -4, -2, 0, 1, 1, 2, 3, 6, 8, 9, 8, 6, 5, 3, 1, 0,
            2, 5, 6, 7, 8, 10, 15, 20, 23, 23, 20, 17, 14, 11, 8, 6, 5, 5, 4, 4,
            3, 3, 3, 3, 0, -4, -6, -7, -5, -2, 1, 3, 4, 4, 2, 0, 0, 2, 3, 3,
            3, 4, 5, 4, 0, -2, -3, -4, -4, -5, -5, -6, -6, -4, -2, 0, 3, 7, 11, 12,
            12, 13, 16, 18, 19, 16, 13, 9, 7, 6, 5, 5, 6, 5, 4, 3, 1, 0, -1, -3,
            -4, -5, -7, -7, -7, -6, -6, -7, -8, -9, -10, -10, -11, -11, -11, -11, -9, -9, -9, -8,
            -5, -1, 1, 3, 6, 9, 11, 11, 11, 11, 10, 8, 5, 1, -1, -1, -1, -1, -4, -6,
            -5, -4, -4, -4, -4, -4, -3, -3, -3, -5, -6, -5, -4, -6, -8, -11, -12, -14, -18, -22,
            -23, -23, -21, -21, -20, -18, -16, -13, -11, -9, -7, -5, -3, -4, -4, -4, -1, 3, 6, 7,
            6, 5, 4, 4, 4, 3, 1, 0, -1, -1, 0, 2, 8, 12, 15, 17, 16, 17, 17, 15,
            12, 9, 7, 5, 3, 3, 6, 8, 7, 3, 0, -3, -5, -6, -6, -5, -3, 0, 2, 2,
            1, 0, 0, 1, 2, 3, 5, 7, 7, 6, 3, 1, 1, 1, 0, -2, -5, -7, -7, -6,
            -4, -3, -2, -1, 0, 3, 6, 9, 13, 17, 17, 16, 15, 13, 11, 9, 9, 8, 6, 6,
            6, 7, 5, 3, 1, 0, -1, -3, -4, -4, -5, -5, -5, -6, -7, -8, -8, -8, -9, -10,
            -9, -9, -11, -12, -13, -11, -9, -8, -6, -5, -2, 2, 6, 9, 10, 11, 11, 11, 9, 6,
            4, 4, 3, 0, -1, -3, -3, -3, -3, -4, -4, -3, -2, -3, -3, -4, -4, -2, -1, -2,
            -2, -3, -5, -7, -11, -15, -17, -17, -18, -20, -22, -23, -22, -19, -14, -12, -11, -10, -9, -9,
            -9, -6, -2, 0, 0, 0, 2, 4, 7, 8, 7, 6, 4, 1, 0, -2, -1, 0, 2, 4,
            6, 9, 14, 18, 20, 19, 16, 13, 10, 8, 7, 7, 9, 10, 10, 8, 5, 2, -1, -4,
            -6, -6, -4, -2, 0, 0, -1, -2, -2, 0, 1, 2, 3, 3, 3, 4, 5, 6, 6, 4,
            2, 0, -3, -5, -5, -5, -4, -5, -6, -6, -5, -3, 0, 2, 6, 9, 13, 16, 16, 15,
            15, 14, 12, 10, 9, 10, 10, 10, 9, 8, 7, 5, 3, 1, 0, -1, -1, 0, -2, -4,
            -5, -5, -5, -5, -6, -8, -8, -9, -10, -11, -12, -12, -11, -12, -12, -11, -9, -5, -2, 0,
            4, 7, 10, 12, 11, 10, 10, 9, 7, 4, 2, 1, 0, 0, 0, -1, -1, -1, -1, -1,
            -4, -5, -4, -1, 0, 0, 0, 0, 0, -3, -4, -6, -7, -10, -13, -17, -20, -21, -20, -19,
            -19, -18, -17, -16, -14, -13, -10, -8, -7, -6, -6, -5, -2, 2, 5, 6, 7, 8, 7, 6,
            4, 2, 0, -1, -2, -1, 0, 4, 9, 14, 17, 18, 18, 17, 15, 13, 11, 10, 11, 13,
            14, 14, 12, 8, 3, 1, 0, -1, -1, -1, -1, -2, -2, -2, -1, 0, 0, 0, 0, 0,
            0, 3, 6, 7, 6, 5, 4, 2, 0, 0, -1, -2, -3, -4, -6, -7, -7, -8, -7, -5,
            -3, 1, 6, 10, 11, 13, 15, 15, 14, 12, 11, 12, 13, 13, 13, 11, 10, 9, 7, 5,
            4, 3, 2, 1, 0, -1, -1, -1, -2, -4, -4, -4, -5, -6, -7, -8, -9, -10, -10, -11,
            -13, -14, -13, -10, -8, -7, -4, 0, 4, 7, 8, 10, 11, 13, 12, 10, 7, 5, 3, 2,
            2, 3, 3, 3, 0, -1, -3, -4, -2, -1, -1, -1, -1, 0, 0, 1, 1, 0, 0, -4,
            -9, -12, -14, -15, -16, -18, -20, -21, -21, -20, -18, -16, -15, -14, -13, -12, -12, -10, -7, -5,
            -3, 0, 2, 4, 6, 8, 8, 5, 2, 0, -2, -3, -4, -2, 0, 5, 10, 14, 15, 15,
            13, 12, 11, 11, 12, 15, 16, 15, 13, 11, 9, 8, 7, 4, 2, 0, -1, -1, -1, -1,
            0, 0, 0, -1, -2, -2, -1, 1, 3, 4, 4, 5, 6, 5, 3, 2, 2, 1, 0, -1,
            -3, -5, -6, -8, -9, -10, -9, -6, -2, 0, 4, 7, 10, 10, 10, 11, 12, 12, 12, 13,
            13, 12, 12, 11, 10, 8, 6, 5, 4, 3, 1, 0, 0, 0, -1, -3, -4, -4, -3, -4,
            -5, -6, -6, -7, -8, -11, -13, -14, -14, -15, -14, -13, -11, -8, -5, -3, 0, 3, 8, 11,
            11, 9, 8, 7, 5, 5, 5, 4, 4, 3, 1, 0, -1, -1, -1, -2, -4, -5, -5, -3,
            0, 0, 1, 1, 0, -1, -3, -4, -7, -9, -11, -14, -17, -19, -19, -19, -19, -19, -18, -18,
            -17, -15, -14, -14, -13, -12, -10, -7, -4, -1, 2, 6, 8, 8, 7, 5, 1, -2, -5, -6,
            -3, 0, 5, 8, 9, 9, 9, 10, 12, 12, 12, 14, 15, 15, 14, 14, 14, 14, 12, 9,
            6, 4, 3, 2, 1, 0, 0, 0, 0, -2, -3, -3, -2, 0, 0, 1, 2, 3, 3, 4,
            4, 4, 4, 4, 3, 3, 1, 0, -2, -5, -8, -10, -10, -9, -7, -5, -3, 0, 2, 5,
            5, 6, 8, 10, 11, 11, 11, 12, 13, 13, 12, 10, 9, 8, 7, 5, 3, 2, 2, 1,
            0, -2, -3, -3, -4, -4, -5, -4, -3, -4, -5, -8, -11, -12, -13, -13, -15, -16, -16, -15,
            -14, -12, -7, -2, 0, 3, 5, 6, 6, 7, 9, 8, 7, 5, 4, 3, 2, 3, 3, 2,
            0, -1, -3, -5, -5, -4, -3, -2, -1, -1, 0, 1, 1, 0, -1, -3, -6, -8, -11, -13,
            -15, -17, -18, -19, -19, -18, -18, -18, -17, -18, -17, -16, -15, -14, -13, -11, -6, 0, 4, 7,
            8, 6, 3, 0, -2, -4, -3, -1, 1, 2, 2, 4, 6, 8, 8, 9, 10, 12, 12, 13,
            14, 15, 16, 15, 14, 13, 11, 9, 8, 7, 6, 4, 3, 1, 0, -1, -2, -3, -2, -1,
            -1, -1, 0, 2, 3, 2, 2, 3, 4, 6, 6, 6, 7, 6, 3, 0, -3, -6, -7, -7,
            -8, -8, -6, -4, -1, 0, 1, 2, 5, 6, 7, 9, 10, 11, 13, 13, 12, 12, 13, 13,
            11, 9, 8, 7, 6, 5, 4, 2, 0, -1, -2, -3, -2, -1, -1, -1, -3, -4, -5, -6,
            -7, -9, -11, -14, -16, -17, -17, -15, -12, -10, -7, -5, -3, 0, 3, 6, 8, 7, 6, 5,
            5, 6, 6, 5, 4, 4, 3, 1, 0, 0, -2, -3, -3, -4, -4, -3, -1, 0, 0, 0,
            1, 1, 0, -1, -4, -8, -10, -12, -13, -15, -17, -18, -18, -17, -17, -17, -17, -17, -18, -20,
            -21, -19, -14, -8, -3, 1, 4, 4, 4, 3, 1, 0, 0, -1, 0, 0, 0, 1, 3, 5,
            6, 6, 7, 9, 11, 11, 12, 15, 17, 17, 16, 15, 14, 14, 14, 13, 11, 10, 9, 8,
            5, 2, 0, 0, 0, -1, -1, 0, 1, 2, 2, 1, 1, 1, 3, 4, 6, 7, 8, 10,
            8, 5, 2, 0, -1, -4, -7, -7, -7, -6, -5, -4, -3, -2, 0, 2, 3, 4, 6, 8,
            9, 10, 12, 13, 13, 13, 12, 11, 11, 11, 11, 10, 7, 5, 3, 1, 1, 0, 0, 0,
            0, -1, -1, -2, -1, 0, -1, -4, -7, -10, -12, -14, -14, -15, -16, -16, -14, -12, -9, -6,
            -3, 0, 2, 3, 4, 5, 6, 7, 6, 6, 5, 5, 5, 6, 4, 1, 0, 0, 0, -2,
            -4, -4, -3, -2, -1, 0, 1, 3, 2, 1, 0, -1, -3, -4, -7, -10, -13, -16, -16, -15,
            -14, -14, -15, -16, -19, -22, -23, -23, -20, -16, -12, -8, -4, 0, 1, 2, 1, 1, 0, 0,
            0, -1, -1, 0, 2, 2, 2, 2, 3, 5, 6, 7, 9, 11, 13, 15, 15, 14, 14, 15,
            15, 14, 13, 14, 14, 13, 11, 8, 5, 3, 1, 0, -1, 0, 0, 1, 1, 0, 0, 0,
            1, 1, 2, 4, 7, 9, 9, 9, 8, 5, 3, 0, -2, -4, -5, -6, -6, -6, -6, -5,
            -4, -2, -2, -1, 0, 2, 5, 7, 8, 10, 10, 10, 10, 12, 13, 14, 14, 13, 11, 8,
            7, 7, 6, 4, 2, 0, 0, -1, 0, 0, 1, 1, 1, 0, -1, -4, -5, -7, -9, -12,
            -16, -17, -15, -14, -14, -13, -10, -7, -4, -2, 0, 1, 3, 4, 5, 6, 6, 6, 6, 5,
            5, 4, 4, 3, 3, 1, -1, -4, -4, -3, -3, -3, -2, -1, 0, 0, 1, 2, 2, 1,
            -2, -7, -10, -11, -12, -12, -12, -12, -12, -14, -17, -20, -23, -24, -24, -22, -21, -18, -14, -9,
            -5, -3, -2, -1, 0, 0, -1, -2, -1, 0, 0, 0, 0, 0, 0, 1, 1, 2, 4, 7,
            9, 10, 11, 12, 13, 13, 13, 13, 13, 15, 16, 16, 14, 13, 11, 8, 5, 3, 2, 0,
            0, 1, 1, 0, 0, 0, 0, -1, -1, 0, 3, 5, 6, 8, 8, 8, 7, 5, 3, 0,
            -2, -3, -4, -6, -5, -5, -5, -6, -6, -6, -4, -1, 0, 2, 3, 4, 4, 6, 9, 10,
            11, 12, 13, 13, 12, 11, 11, 11, 10, 7, 4, 2, 2, 1, 0, 0, 0, 0, 0, 1,
            1, 0, -1, -2, -4, -7, -11, -13, -15, -16, -16, -16, -15, -13, -11, -9, -7, -6, -3, 0,
            1, 2, 3, 4, 4, 4, 4, 6, 7, 6, 4, 2, 1, 0, 0, -1, -2, -4, -4, -4,
            -3, -2, 0, 2, 5, 4, 1, -2, -4, -6, -7, -9, -9, -9, -8, -9, -12, -16, -18, -20,
            -22, -24, -25, -23, -20, -17, -14, -11, -9, -5, -3, -3, -3, -2, -1, -1, 0, 0, 0, 0,
            0, 0, 0, 0, 0, 2, 5, 6, 8, 9, 10, 11, 10, 11, 12, 14, 15, 16, 16, 16,
            16, 14, 11, 8, 6, 4, 4, 4, 2, 1, 1, 0, 0, -1, -1, -1, 0, 1, 2, 4,
            6, 8, 9, 9, 7, 4, 1, 1, 0, -1, -3, -4, -5, -6, -7, -7, -6, -4, -3, -3,
            -2, -1, 0, 2, 4, 6, 7, 8, 9, 10, 12, 13, 13, 13, 12, 11, 9, 7, 5, 4,
            2, 1, 0, 0, 1, 2, 2, 2, 2, 2, 0, -1, -3, -7, -10, -13, -14, -15, -15, -14,
            -14, -14, -13, -11, -8, -5, -4, -3, -1, 0, 2, 3, 4, 6, 7, 6, 5, 3, 4, 5,
            5, 3, 0, -1, -2, -4, -4, -4, -2, 1, 4, 4, 2, 1, 0, 0, -3, -5, -5, -4,
            -5, -6, -6, -8, -11, -13, -16, -20, -23, -23, -23, -21, -20, -17, -14, -11, -9, -8, -6, -5,
            -4, -2, -1, -1, 0, 0, 0, -1, -2, -2, -1, 0, 1, 2, 3, 6, 7, 7, 7, 8,
            9, 10, 12, 14, 16, 17, 17, 17, 15, 13, 11, 10, 10, 9, 6, 4, 3, 3, 2, 0,
            0, -1, -1, -1, 0, 2, 4, 6, 7, 8, 7, 6, 6, 6, 5, 4, 1, 0, -2, -4,
            -4, -4, -5, -5, -5, -4, -4, -4, -2, 0, 0, 1, 2, 4, 6, 7, 9, 11, 12, 14,
            14, 14, 13, 12, 11, 9, 6, 5, 4, 3, 2, 0, 0, 2, 5, 6, 4, 2, 1, 0,
            -2, -5, -8, -10, -11, -13, -15, -16, -15, -12, -10, -10, -10, -9, -6, -3, -2, -1, 1, 4,
            4, 4, 3, 4, 5, 7, 7, 6, 4, 2, 0, -1, -3, -4, -3, -1, 0, 1, 2, 3,
            2, 1, 0, -1, -1, -2, -2, -2, -2, -3, -4, -6, -9, -13, -16, -18, -20, -21, -22, -21,
            -18, -17, -15, -13, -11, -9, -8, -6, -4, -2, -1, -1, 0, 0, -1, -2, -2, -1, 0, 0,
            0, 2, 4, 5, 4, 4, 5, 7, 9, 11, 13, 14, 15, 16, 16, 16, 15, 15, 13, 12,
            10, 9, 8, 6, 6, 4, 1, -1, -1, -1, 0, 0, 1, 2, 3, 4, 5, 6, 8, 8,
            8, 7, 5, 3, 2, 0, -1, -2, -3, -4, -4, -5, -6, -5, -4, -3, -4, -3, -1, 0,
            2, 2, 2, 5, 8, 11, 12, 12, 12, 13, 14, 13, 10, 9, 8, 6, 2, 0, 1, 3,
            4, 4, 3, 4, 5, 4, 3, 1, -1, -4, -6, -9, -12, -14, -13, -13, -13, -14, -14, -13,
            -11, -9, -7, -5, -3, -1, 0, 0, 1, 1, 3, 6, 7, 7, 7, 6, 4, 1, -1, -2,
            -2, -1, -2, -1, 0, 2, 2, 1, 0, 0, 0, -1, -1, 0, 0, 0, 0, -1, -3, -6,
            -10, -13, -15, -17, -20, -21, -20, -19, -19, -19, -17, -15, -13, -11, -10, -8, -5, -3, -2, -2,
            -2, -2, -3, -3, -3, -1, 0, 0, 1, 2, 1, 1, 2, 3, 5, 6, 8, 9, 11, 13,
            15, 15, 16, 15, 14, 14, 13, 13, 12, 12, 10, 7, 4, 2, 1, 1, 0, 0, 0, 0,
            0, 1, 2, 4, 6, 7, 7, 6, 6, 7, 6, 4, 1, 0, 0, 0, -2, -5, -6, -5,
            -4, -5, -6, -5, -4, -3, -3, -3, -1, 1, 4, 5, 5, 7, 10, 13, 14, 14, 13, 12,
            11, 9, 6, 5, 4, 4, 3, 3, 3, 3, 4, 6, 6, 5, 3, 1, 0, -3, -6, -8,
            -9, -10, -12, -14, -15, -14, -14, -13, -12, -9, -7, -6, -6, -5, -3, -1, 0, 1, 4, 5,
            6, 6, 6, 4, 2, 0, 0, -1, -1, -1, -1, 0, 1, 1, 0, 0, 0, 0, -1, -1,
            0, 0, 1, 0, 0, 0, -3, -6, -9, -11, -14, -16, -18, -19, -20, -20, -20, -19, -18, -17,
            -16, -13, -11, -8, -6, -4, -5, -5, -5, -5, -4, -3, -2, -1, -1, 0, 0, 0, 0, 1,
            1, 1, 2, 4, 7, 9, 11, 12, 12, 13, 14, 14, 14, 14, 16, 16, 13, 10, 8, 8,
            7, 4, 1, 0, 0, 0, 0, -1, 0, 1, 3, 3, 4, 5, 7, 7, 7, 5, 4, 5,
            5, 2, -1, -2, -2, -2, -3, -4, -5, -5, -6, -5, -5, -5, -3, -2, -1, 0, 0, 1,
            5, 9, 11, 12, 12, 13, 13, 12, 10, 9, 9, 7, 4, 3, 3, 4, 4, 5, 6, 7,
            7, 5, 3, 2, 0, -1, -3, -4, -7, -11, -13, -14, -14, -14, -13, -12, -11, -9, -9, -9,
            -8, -6, -4, -3, -1, 1, 4, 6, 6, 5, 5, 3, 2, 0, 0, 0, 0, 0, 0, 0,
            1, 0, 0, 0, -1, -1, 0, 0, 1, 1, 2, 2, 1, 0, -1, -4, -6, -10, -12, -14,
            -15, -17, -18, -20, -20, -20, -20, -18, -15, -12, -10, -8, -8, -8, -6, -5, -5, -5, -5, -3,
            -1, -1, -1, 0, 0, 0, -1, -2, -1, 1, 4, 5, 6, 7, 9, 11, 12, 12, 13, 15,
            16, 16, 15, 15, 15, 14, 11, 8, 6, 5, 4, 2, 0, 0, 0, 0, 1, 2, 2, 2,
            4, 6, 7, 7, 7, 7, 7, 5, 2, 1, 1, 1, 0, -2, -3, -3, -4, -5, -5, -4,
            -4, -5, -5, -4, -4, -2, 0, 3, 5, 7, 9, 11, 12, 13, 13, 13, 12, 11, 8, 5,
            4, 4, 5, 6, 6, 7, 7, 7, 6, 5, 5, 5, 4, 1, -1, -4, -6, -9, -11, -12,
            -12, -12, -12, -11, -11, -11, -10, -10, -9, -8, -6, -3, -1, 1, 3, 5, 5, 5, 4, 3,
            2, 1, 0, 0, 1, 2, 1, 0, 0, 0, 0, 0, -1, -1, 0, 1, 2, 2, 3, 3,
            3, 0, -2, -4, -4, -5, -8, -12, -14, -16, -18, -19, -21, -20, -18, -16, -15, -15, -12, -10,
            -7, -7, -8, -9, -7, -5, -4, -3, -2, 0, 0, -1, -2, -2, -1, 0, 0, 0, 1, 3,
            5, 6, 7, 7, 9, 12, 14, 15, 15, 15, 15, 16, 15, 13, 12, 11, 9, 5, 3, 2,
            2, 2, 1, 0, 0, 1, 2, 3, 5, 6, 7, 7, 6, 6, 6, 5, 5, 4, 3, 0,
            0, -1, -1, -2, -3, -3, -3, -4, -6, -7, -6, -4, -3, -2, -1, 0, 3, 5, 7, 10,
            13, 14, 14, 12, 10, 8, 7, 7, 6, 6, 6, 6, 6, 6, 6, 7, 7, 8, 7, 6,
            5, 2, 0, -3, -5, -8, -10, -10, -11, -11, -10, -11, -11, -12, -12, -11, -10, -9, -8, -5,
            -1, 1, 2, 2, 3, 4, 3, 1, 1, 2, 3, 2, 1, 1, 2, 2, 0, -1, -2, -2,
            -1, 0, 0, 1, 3, 4, 3, 1, 1, 1, 1, 0, -3, -6, -7, -10, -13, -15, -17, -18,
            -19, -19, -19, -17, -15, -13, -11, -11, -12, -11, -9, -7, -6, -6, -5, -3, -1, -2, -3, -3,
            -2, -2, -1, -1, 0, 0, 0, 1, 1, 3, 6, 8, 9, 10, 11, 13, 14, 15, 16, 16,
            15, 14, 12, 11, 8, 7, 6, 4, 2, 0, 0, 0, 1, 2, 2, 3, 5, 5, 5, 5,
            6, 7, 7, 5, 4, 3, 2, 1, 0, 0, 0, 0, -2, -3, -5, -6, -5, -5, -5, -6,
            -6, -5, -3, -1, 1, 5, 8, 10, 11, 11, 11, 10, 10, 9, 8, 7, 7, 6, 5, 5,
            6, 6, 6, 6, 8, 9, 9, 7, 4, 3, 1, -2, -5, -7, -8, -9, -9, -10, -11, -11,
            -11, -13, -14, -14, -12, -9, -7, -6, -4, -1, 0, 1, 1, 2, 2, 2, 1, 0, 1, 2,
            4, 3, 1, 0, -1, -1, -2, -1, -1, 0, 0, 1, 1, 1, 2, 4, 4, 2, 0, 0,
            0, -1, -5, -9, -13, -15, -16, -17, -18, -18, -17, -16, -16, -15, -14, -13, -12, -12, -11, -9,
            -7, -6, -5, -4, -5, -4, -3, -2, -1, -2, -2, -2, -1, -1, -1, 0, 2, 3, 3, 4,
            6, 9, 12, 13, 14, 15, 15, 15, 14, 14, 14, 13, 11, 8, 5, 3, 2, 2, 1, 0,
            1, 2, 2, 2, 3, 4, 6, 7, 7, 6, 5, 4, 4, 4, 3, 3, 2, 1, 0, -2,
            -2, -2, -3, -4, -5, -6, -7, -8, -8, -6, -3, -1, 0, 3, 6, 8, 10, 10, 9, 10,
            10, 10, 9, 8, 7, 7, 6, 5, 5, 6, 8, 8, 8, 8, 9, 8, 6, 3, 0, 0,
            -2, -4, -6, -7, -7, -9, -11, -13, -13, -13, -12, -12, -12, -11, -9, -7, -4, -2, -1, 0,
            0, 1, 1, 1, 2, 4, 4, 3, 0, 0, 0, 1, 0, -1, -1, -1, -1, 0, 0, 0,
            1, 1, 1, 2, 3, 3, 3, 2, 0, -2, -4, -7, -10, -13, -15, -16, -16, -16, -17, -17,
            -17, -17, -16, -15, -13, -11, -9, -8, -9, -8, -7, -5, -4, -4, -3, -3, -2, -2, -2, -1,
            -1, 0, -1, -1, 0, 1, 3, 5, 7, 8, 10, 11, 12, 13, 14, 15, 16, 16, 15, 13,
            11, 10, 7, 6, 4, 3, 2, 1, 0, 0, 2, 3, 4, 4, 5, 5, 6, 6, 5, 6,
            7, 6, 4, 2, 1, 1, 1, 0, -1, -1, -2, -3, -5, -7, -7, -7, -7, -6, -5, -2,
            0, 2, 3, 5, 7, 9, 10, 10, 11, 11, 10, 9, 8, 7, 5, 5, 5, 6, 7, 8,
            9, 10, 8, 7, 5, 4, 4, 2, 0, -2, -3, -5, -8, -10, -11, -11, -11, -13, -13, -13,
            -12, -10, -9, -8, -7, -5, -3, -1, 0, 1, 2, 3, 3, 3, 2, 2, 2, 1, 0, 0,
            0, 0, 0, 0, -1, -1, 0, 0, 0, 0, 1, 3, 4, 4, 4, 3, 1, -1, -4, -6,
            -7, -9, -11, -13, -15, -17, -18, -18, -18, -17, -15, -14, -13, -12, -11, -9, -8, -8, -7, -7,
            -6, -5, -3, -2, -2, -1, -1, -2, -2, -2, -1, 0, 0, 1, 3, 5, 6, 7, 7, 9,
            12, 14, 15, 15, 15, 15, 15, 14, 13, 12, 11, 8, 5, 3, 2, 2, 2, 2, 1, 2,
            3, 3, 4, 5, 6, 7, 7, 6, 6, 5, 5, 4, 3, 2, 1, 0, 0, 0, -1, -3,
            -4, -5, -6, -7, -7, -6, -4, -3, -2, 0, 1, 4, 6, 7, 9, 12, 13, 12, 10, 9,
            8, 7, 6, 6, 6, 7, 7, 8, 7, 7, 7, 8, 8, 7, 5, 3, 1, 0, -2, -4,
            -6, -8, -10, -11, -11, -11, -11, -11, -12, -12, -11, -9, -8, -7, -5, -2, 0, 1, 2, 2,
            3, 3, 2, 1, 2, 2, 1, 1, 0, 1, 1, 0, 0, -2, -2, -1, 0, 0, 1, 3,
            4, 4, 2, 1, 1, 0, 0, -3, -6, -8, -10, -13, -15, -16, -17, -18, -18, -18, -17, -15,
            -13, -12, -12, -12, -11, -9, -7, -7, -7, -5, -3, -2, -2, -3, -3, -2, -2, -2, -1, 0,
            0, 0, 0, 1, 3, 6, 8, 9, 10, 11, 13, 14, 15, 16, 16, 15, 14, 12, 10, 8,
            7, 6, 4, 2, 1, 0, 1, 1, 2, 2, 4, 5, 5, 5, 5, 6, 7, 6, 5, 4,
            3, 3, 2, 1, 0, 0, 0, -2, -4, -6, -6, -6, -6, -6, -6, -5, -4, -3, -1, 1,
            5, 8, 10, 11, 11, 10, 9, 9, 8, 7, 7, 7, 6, 6, 6, 6, 7, 7, 7, 8,
            9, 8, 6, 4, 3, 1, -1, -4, -7, -8, -8, -9, -10, -11, -11, -11, -13, -14, -14, -12,
            -9, -7, -6, -4, -1, 0, 1, 1, 2, 2, 2, 1, 0, 0, 2, 3, 3, 1, 0, -1,
            -2, -2, -1, -1, 0, 0, 1, 1, 1, 2, 4, 4, 2, 0, 0, -1, -2, -5, -9, -13,
            -14, -16, -17, -18, -18, -17, -16, -16, -15, -14, -13, -12, -12, -11, -9, -7, -6, -5, -4, -5,
            -4, -3, -2, -1, -2, -2, -2, -1, -1, -1, 0, 2, 3, 3, 4, 6, 9, 12,
        };
    }

    private static byte[] wave002() {
        return new byte[] {
            0, -1, 0, -1, 0, 0, -1, 0, 0, 0, 2, 1, 0, 0, 2, 0, 0, 2, 2, 5,
            5, -1, -1, 0, -2, 0, 1, -1, -1, 1, 2, 4, 5, 4, 2, 7, 11, 9, 11, 8,
            6, 8, 4, 3, 2, -2, -1, 0, -2, -2, 3, 7, 7, 8, 9, 11, 12, 11, 8, 4,
            -1, -8, -9, -14, -16, -11, -14, -20, -25, -26, -20, -14, -14, -18, -20, -15, -13, -10, -7, -6,
            -7, -5, 0, 0, -1, -2, -2, 0, 0, 1, 5, 6, 4, 9, 12, 13, 11, 5, 7, 12,
            16, 21, 17, 12, 11, 7, 5, 2, 2, 0, -4, 0, 2, 0, -1, -2, -3, -3, 0, 3,
            4, 5, 10, 10, 6, 5, 4, 4, -1, -9, -8, -7, -8, -3, 0, 3, 6, 10, 13, 14,
            16, 14, 12, 7, 0, -2, 0, 3, -3, -14, -19, -21, -20, -15, -12, -14, -19, -19, -13, -11,
            -11, -7, -6, -4, -3, -5, 0, 0, -4, -3, -5, -2, -1, -2, -4, -2, 3, 4, 1, -1,
            -1, -3, 0, 7, 9, 7, 6, 9, 9, 6, 5, 2, -1, 0, 0, 3, 1, -2, 2, 1,
            0, 0, 6, 10, 10, 12, 14, 16, 15, 14, 11, 5, 2, -1, -4, -2, 0, 1, 9, 11,
            10, 13, 20, 25, 21, 11, 8, 4, 3, 8, 4, -1, -11, -19, -18, -18, -20, -20, -19, -21,
            -22, -21, -19, -17, -14, -11, -12, -8, -5, -6, -6, -2, -1, -2, -6, -5, -4, -6, 0, 4,
            4, 0, -3, -2, -2, -1, 1, 3, 2, 4, 10, 10, 5, 2, 2, 1, -2, -1, 1, 0,
            0, -1, -4, -3, 0, 0, 2, 5, 6, 10, 13, 17, 14, 11, 14, 8, 0, -1, 0, 4,
            5, 4, 6, 9, 15, 24, 29, 25, 16, 13, 15, 16, 15, 13, 4, -3, -8, -14, -15, -16,
            -17, -21, -26, -21, -21, -25, -23, -18, -14, -13, -12, -11, -10, -9, -5, -1, -4, -9, -9, -8,
            -5, -1, 3, 3, -1, -1, 1, 0, -4, -1, 0, 3, 5, 5, 8, 8, 7, 3, 0, 1,
            0, 0, 2, -1, -6, -5, -4, -3, -3, -1, 2, 3, 3, 7, 12, 16, 15, 11, 9, 3,
            0, 5, 4, 2, -1, 0, 7, 16, 24, 25, 21, 21, 20, 18, 20, 23, 19, 10, 3, -1,
            -4, -9, -13, -13, -17, -20, -21, -22, -25, -25, -20, -15, -15, -17, -12, -12, -10, -2, -2, -5,
            -11, -11, -7, -6, -3, -1, 0, 3, 2, -1, -1, -2, -3, -3, 0, 1, 3, 6, 8, 5,
            1, 1, 0, 2, 0, -1, 0, -3, -7, -6, -4, -3, -3, -1, -2, -3, 3, 11, 15, 14,
            11, 7, 6, 12, 10, 3, -1, -1, 2, 5, 14, 22, 24, 21, 22, 23, 24, 25, 24, 26,
            19, 12, 10, 3, -3, -6, -6, -10, -17, -20, -21, -26, -25, -21, -21, -22, -23, -22, -16, -10,
            -10, -9, -10, -10, -13, -15, -11, -11, -7, -3, -1, 0, -1, -1, 0, -2, -5, -3, 2, 5,
            5, 9, 9, 6, 3, 4, 4, 2, 5, 2, 0, -2, -2, -1, 0, -1, -6, -8, -5, 5,
            9, 8, 9, 9, 10, 11, 11, 12, 5, -2, -2, 0, 4, 10, 17, 21, 20, 22, 25, 24,
            25, 29, 30, 27, 22, 15, 10, 6, 3, 0, -3, -8, -17, -20, -17, -18, -21, -24, -25, -23,
            -22, -19, -16, -13, -11, -10, -9, -14, -18, -16, -11, -11, -12, -7, -5, -4, -3, -3, -6, -7,
            -5, -3, 0, 2, 5, 4, 2, 3, 1, 2, 5, 4, 0, -4, -3, 3, 2, -2, -5, -6,
            -6, -4, 2, 6, 5, 5, 11, 12, 13, 16, 13, 7, 1, 0, 0, 1, 6, 11, 15, 19,
            18, 19, 23, 25, 28, 29, 30, 24, 17, 13, 12, 11, 4, -2, -9, -12, -16, -17, -17, -22,
            -26, -24, -23, -27, -26, -20, -16, -13, -13, -13, -15, -17, -16, -16, -17, -13, -12, -9, -6, -4,
            -4, -7, -8, -7, -6, -3, 2, 5, 2, -1, 0, 7, 6, 3, 2, 0, -1, 2, 5, 3,
            -1, -4, -4, -6, -1, 0, 0, 1, 3, 7, 12, 16, 14, 14, 12, 7, 1, 0, 2, 4,
            8, 13, 16, 16, 15, 18, 25, 31, 30, 29, 28, 22, 21, 22, 18, 10, 3, 2, -1, -9,
            -10, -12, -15, -16, -20, -24, -25, -23, -20, -16, -14, -11, -11, -12, -12, -14, -15, -17, -16, -11,
            -10, -9, -3, -3, -9, -13, -10, -5, -4, 0, 0, -2, -1, 3, 6, 5, 3, 0, 0, 1,
            3, 5, 3, 0, -4, -4, -1, -2, -3, -3, 0, 0, 4, 8, 14, 17, 15, 14, 13, 5,
            0, 1, 6, 10, 10, 12, 11, 11, 17, 25, 27, 26, 26, 27, 28, 27, 24, 21, 17, 14,
            8, 1, -3, -7, -8, -11, -15, -17, -24, -27, -25, -22, -21, -21, -15, -13, -15, -15, -12, -15,
            -19, -19, -17, -12, -7, -6, -8, -12, -13, -10, -7, -5, -6, -7, -5, -1, 0, 3, 3, -1,
            -2, -1, 1, 3, 1, 0, 0, -1, -4, -4, -3, -5, -8, -5, -2, -2, 1, 9, 13, 16,
            15, 11, 5, 0, 3, 7, 8, 8, 5, 8, 12, 16, 20, 21, 24, 27, 29, 28, 28, 29,
            26, 23, 20, 16, 7, 1, 1, -1, -7, -10, -13, -19, -24, -25, -23, -22, -21, -19, -16, -13,
            -10, -12, -15, -18, -21, -15, -10, -9, -10, -12, -12, -11, -10, -8, -7, -9, -10, -7, 0, 1,
            0, 0, 1, -1, -1, 2, 3, 2, 1, 2, 1, -2, -1, -2, -3, -5, -6, -6, -7, -3,
            4, 13, 15, 13, 9, 6, 6, 7, 7, 4, 4, 7, 6, 7, 12, 15, 16, 20, 25, 25,
            24, 27, 30, 30, 27, 24, 20, 14, 10, 6, 4, 2, -3, -8, -12, -17, -19, -20, -22, -23,
            -21, -16, -11, -10, -13, -16, -18, -16, -15, -11, -8, -12, -13, -11, -7, -8, -10, -9, -10, -10,
            -7, -2, 0, 0, 0, 0, 0, 0, 0, 1, 1, 1, 1, 0, -1, -2, -1, -1, -3, -6,
            -12, -13, -6, 2, 6, 7, 10, 9, 7, 7, 8, 5, 2, 4, 5, 4, 5, 6, 11, 16,
            17, 19, 21, 22, 25, 28, 30, 29, 27, 22, 19, 14, 13, 9, 5, 1, -5, -7, -9, -15,
            -21, -24, -23, -22, -19, -13, -12, -16, -18, -17, -15, -14, -13, -12, -13, -13, -10, -8, -8, -10,
            -11, -11, -10, -8, -4, -2, -1, 0, 0, 0, 0, 1, 1, 3, 4, 3, 0, -1, 2, 4,
            1, -1, -5, -10, -10, -7, -1, 1, 4, 7, 10, 10, 8, 7, 7, 7, 4, 4, 3, 2,
            5, 8, 11, 13, 14, 15, 18, 22, 25, 28, 30, 27, 23, 22, 22, 17, 12, 10, 6, 2,
            0, -2, -9, -17, -22, -22, -19, -17, -15, -15, -17, -17, -16, -13, -14, -14, -13, -13, -12, -10,
            -9, -9, -10, -11, -12, -12, -8, -7, -7, -3, 0, -2, -4, -2, 0, 3, 2, 1, 0, -1,
            0, 3, 5, 2, -2, -5, -7, -9, -9, -7, -3, 1, 4, 6, 6, 7, 8, 8, 8, 6,
            2, 2, 3, 3, 5, 9, 11, 9, 10, 15, 19, 22, 24, 26, 26, 25, 25, 24, 21, 15,
            11, 11, 9, 6, 3, -4, -12, -17, -18, -17, -17, -16, -17, -18, -17, -15, -16, -15, -14, -15,
            -15, -12, -9, -9, -11, -9, -10, -12, -13, -13, -9, -5, -4, -3, -4, -5, -3, 1, 3, 2,
            0, -1, 0, 2, 4, 4, 3, 2, -1, -5, -7, -9, -9, -5, -1, 0, 1, 5, 7, 7,
            8, 10, 8, 3, 1, 2, 4, 5, 6, 7, 7, 8, 12, 16, 18, 20, 23, 25, 26, 27,
            26, 21, 17, 17, 15, 15, 13, 8, 0, -5, -9, -13, -15, -15, -15, -17, -18, -16, -14, -15,
            -17, -16, -14, -14, -13, -11, -9, -8, -8, -9, -12, -14, -12, -8, -5, -5, -7, -8, -5, -1,
            0, 0, 1, 0, -1, 0, 2, 3, 4, 6, 5, 1, -2, -4, -6, -8, -7, -3, -1, -1,
            1, 5, 8, 9, 9, 8, 4, 2, 4, 4, 4, 5, 4, 4, 6, 10, 11, 12, 15, 18,
            21, 26, 27, 24, 20, 19, 18, 18, 17, 16, 12, 6, 0, -4, -6, -11, -15, -15, -16, -17,
            -17, -17, -17, -16, -16, -16, -16, -15, -13, -10, -6, -8, -12, -14, -12, -11, -10, -8, -9, -10,
            -9, -5, -4, -3, -2, 0, 0, -2, -2, 0, 2, 3, 5, 7, 3, -1, -3, -5, -6, -6,
            -6, -6, -5, -1, 2, 6, 8, 9, 6, 5, 5, 5, 5, 4, 4, 3, 4, 6, 8, 7,
            7, 10, 15, 19, 22, 25, 24, 21, 19, 20, 21, 20, 18, 15, 11, 7, 2, -2, -6, -9,
            -13, -14, -14, -16, -18, -16, -14, -16, -18, -18, -16, -12, -9, -7, -9, -12, -12, -10, -9, -10,
            -10, -8, -9, -10, -8, -5, -4, -3, 0, -1, -2, -2, -1, 0, 3, 7, 6, 5, 2, 0,
            -1, -2, -4, -6, -8, -7, -3, 0, 3, 6, 7, 6, 6, 7, 8, 5, 3, 4, 5, 5,
            5, 6, 5, 4, 6, 10, 16, 20, 21, 21, 21, 21, 20, 21, 22, 19, 18, 16, 13, 7,
            2, 0, -3, -7, -12, -14, -15, -15, -14, -14, -17, -21, -20, -15, -13, -12, -10, -9, -11, -12,
            -10, -10, -10, -9, -10, -11, -10, -9, -8, -6, -3, -3, -3, -4, -4, -4, -1, 2, 5, 5,
            4, 3, 3, 1, 0, -2, -5, -9, -9, -5, -2, 0, 1, 4, 5, 6, 7, 6, 6, 5,
            3, 5, 7, 6, 4, 2, 3, 3, 7, 12, 16, 17, 18, 20, 20, 20, 20, 21, 22, 21,
            18, 16, 12, 8, 6, 3, -4, -10, -10, -10, -11, -12, -14, -17, -19, -18, -17, -15, -13, -11,
            -11, -11, -10, -10, -10, -9, -9, -9, -11, -11, -10, -9, -7, -4, -2, -4, -6, -5, -4, -3,
            0, 3, 4, 3, 5, 6, 6, 3, 0, -4, -6, -7, -7, -5, -2, 0, 0, 4, 7, 7,
            6, 5, 4, 4, 5, 8, 7, 4, 1, 1, 3, 4, 7, 12, 14, 15, 17, 18, 17, 18,
            22, 23, 21, 18, 17, 16, 14, 11, 5, 0, -4, -6, -7, -8, -9, -12, -15, -18, -19, -18,
            -17, -15, -13, -13, -12, -11, -10, -10, -10, -8, -9, -11, -12, -11, -10, -8, -5, -4, -5, -7,
            -7, -6, -3, -2, -2, 0, 3, 4, 6, 7, 6, 2, -2, -4, -5, -6, -7, -6, -4, -2,
            1, 5, 6, 4, 3, 4, 5, 6, 8, 7, 4, 2, 2, 1, 1, 4, 8, 11, 12, 13,
            13, 16, 19, 20, 20, 19, 19, 20, 19, 18, 15, 10, 4, 0, -1, -3, -5, -6, -9, -13,
            -16, -16, -17, -18, -16, -14, -14, -13, -13, -11, -9, -8, -8, -8, -10, -12, -12, -10, -6, -6,
            -6, -6, -6, -7, -6, -5, -4, -4, -3, 0, 4, 6, 7, 8, 5, 1, 0, -1, -4, -7,
            -7, -6, -4, 0, 3, 3, 3, 3, 4, 6, 6, 7, 8, 7, 5, 2, 0, 1, 4, 7,
            7, 8, 10, 12, 14, 17, 18, 18, 18, 20, 21, 21, 21, 19, 14, 9, 6, 3, 1, -1,
            -3, -5, -8, -12, -15, -16, -16, -16, -16, -15, -15, -15, -14, -10, -8, -7, -9, -10, -11, -12,
            -11, -8, -6, -7, -7, -6, -6, -7, -6, -5, -7, -6, -2, 1, 4, 6, 7, 6, 5, 4,
            1, -2, -6, -8, -7, -4, -2, 0, 1, 1, 2, 2, 2, 4, 8, 9, 7, 5, 3, 1,
            1, 3, 3, 3, 5, 7, 9, 11, 14, 14, 15, 15, 17, 20, 21, 21, 20, 18, 14, 10,
            6, 5, 3, 0, -2, -5, -8, -12, -15, -15, -14, -16, -17, -17, -16, -15, -12, -8, -8, -10,
            -10, -11, -11, -11, -8, -7, -8, -8, -7, -6, -5, -6, -7, -9, -8, -5, -1, 1, 2, 5,
            7, 8, 7, 4, 0, -2, -4, -6, -6, -4, -1, 0, 0, 0, 0, 1, 4, 7, 8, 7,
            6, 4, 3, 3, 3, 3, 3, 3, 4, 7, 10, 10, 11, 12, 14, 15, 17, 20, 22, 21,
            19, 17, 15, 10, 8, 8, 6, 2, -1, -4, -8, -11, -11, -11, -14, -16, -17, -17, -16, -13,
            -10, -8, -9, -10, -10, -10, -9, -9, -8, -9, -8, -6, -4, -4, -6, -8, -9, -8, -6, -6,
            -4, 0, 3, 5, 7, 9, 7, 4, 1, -2, -5, -6, -4, -2, -1, -2, -3, -1, 0, 2,
            5, 7, 7, 5, 5, 5, 4, 3, 1, 1, 2, 2, 4, 7, 9, 8, 8, 11, 12, 14,
            17, 21, 21, 20, 19, 16, 13, 12, 11, 9, 6, 2, -1, -4, -6, -8, -9, -12, -15, -17,
            -18, -17, -14, -11, -11, -11, -11, -11, -10, -9, -9, -11, -11, -7, -6, -5, -5, -6, -7, -8,
            -8, -9, -8, -7, -4, 0, 2, 5, 8, 10, 8, 3, 0, -2, -3, -2, -2, -2, -2, -4,
            -4, -1, 1, 2, 3, 5, 6, 5, 5, 6, 4, 2, 1, 2, 2, 3, 5, 6, 6, 6,
            7, 9, 11, 14, 18, 20, 20, 18, 17, 16, 15, 14, 13, 10, 6, 3, 0, -2, -2, -5,
            -8, -12, -16, -18, -16, -14, -13, -14, -13, -11, -10, -9, -10, -11, -11, -10, -8, -7, -5, -5,
            -4, -5, -6, -8, -8, -9, -8, -8, -6, -1, 3, 7, 9, 9, 7, 2, 0, 0, 0, -1,
            -2, -2, -4, -4, -2, 0, 0, 1, 3, 4, 5, 6, 6, 6, 3, 2, 2, 2, 2, 4,
            6, 5, 5, 5, 5, 7, 11, 15, 17, 18, 18, 17, 16, 17, 17, 15, 13, 9, 5, 2,
            2, 1, -1, -6, -10, -13, -14, -15, -16, -15, -15, -14, -12, -11, -11, -11, -11, -11, -11, -10,
            -9, -6, -4, -5, -6, -5, -5, -8, -9, -9, -10, -10, -6, 0, 4, 6, 8, 7, 5, 3,
            2, 2, 0, 0, -2, -3, -4, -3, -2, -1, 0, 0, 3, 4, 5, 6, 6, 4, 3, 2,
            1, 2, 4, 5, 5, 4, 3, 3, 4, 8, 11, 14, 16, 16, 16, 16, 17, 19, 18, 15,
            11, 8, 7, 7, 5, 1, -2, -5, -8, -10, -13, -15, -16, -15, -14, -14, -13, -11, -10, -12,
            -12, -11, -11, -10, -8, -5, -5, -5, -4, -4, -5, -7, -9, -11, -12, -10, -5, 0, 3, 5,
            6, 5, 5, 5, 4, 2, 1, 0, -2, -2, -2, -3, -3, -2, 0, 0, 2, 5, 5, 6,
            5, 3, 2, 1, 3, 4, 5, 5, 4, 3, 1, 2, 5, 9, 11, 12, 12, 13, 15, 19,
            19, 18, 15, 13, 11, 11, 10, 7, 4, 3, 0, -4, -7, -9, -12, -15, -15, -15, -15, -14,
            -12, -11, -12, -13, -13, -11, -10, -10, -8, -7, -6, -4, -2, -3, -5, -8, -11, -13, -12, -8,
            -4, -1, 2, 3, 4, 6, 6, 5, 4, 3, 1, 0, 0, -1, -2, -3, -3, -2, -1, 0,
            2, 5, 5, 4, 4, 2, 2, 2, 4, 6, 6, 5, 1, 0, 1, 4, 6, 8, 8, 8,
            10, 15, 17, 17, 17, 17, 15, 13, 13, 12, 10, 8, 6, 4, 0, -3, -5, -8, -12, -14,
            -15, -15, -14, -13, -12, -13, -13, -12, -12, -11, -10, -10, -9, -7, -4, -2, -1, -2, -6, -9,
            -12, -12, -10, -8, -5, -2, 0, 2, 4, 6, 6, 5, 5, 4, 2, 1, 0, 0, -2, -3,
            -3, -3, -1, 0, 2, 4, 5, 4, 1, 1, 2, 4, 7, 7, 4, 1, 1, 3, 4, 3,
            4, 5, 6, 7, 11, 15, 16, 16, 17, 16, 15, 14, 14, 13, 11, 9, 6, 4, 1, 0,
            -4, -8, -11, -13, -14, -13, -13, -13, -14, -13, -13, -12, -12, -12, -12, -12, -9, -6, -3, -1,
            -2, -3, -7, -9, -10, -11, -10, -9, -6, -3, -1, 1, 3, 5, 6, 5, 4, 4, 4, 2,
            0, 0, -1, -3, -4, -3, -1, 1, 4, 5, 2, 0, 0, 3, 5, 5, 5, 5, 3, 2,
            3, 4, 3, 2, 3, 3, 5, 8, 10, 13, 15, 16, 15, 15, 15, 15, 14, 13, 11, 9,
            8, 6, 3, 0, -4, -8, -10, -12, -12, -12, -13, -14, -14, -12, -12, -12, -13, -14, -14, -12,
            -8, -5, -3, -1, -2, -4, -6, -8, -10, -10, -9, -9, -7, -4, -1, 0, 2, 4, 5, 5,
            6, 5, 4, 3, 3, 1, -2, -5, -4, 0, 1, 2, 3, 1, 0, 0, 3, 4, 5, 5,
            4, 4, 4, 4, 4, 4, 3, 2, 1, 2, 4, 7, 10, 12, 13, 14, 15, 16, 16, 15,
            13, 12, 11, 10, 9, 8, 3, 0, -3, -6, -8, -10, -11, -13, -14, -13, -13, -12, -12, -14,
            -15, -15, -13, -12, -8, -4, -2, -2, -3, -3, -5, -8, -9, -10, -10, -10, -7, -4, -3, -1,
            2, 4, 4, 3, 5, 7, 7, 6, 2, -1, -4, -3, -1, 0, 1, 0, 0, 0, 0, 1,
            2, 4, 4, 4, 4, 4, 5, 5, 5, 4, 2, 0, 1, 3, 5, 6, 9, 10, 12, 13,
            16, 16, 15, 14, 13, 13, 13, 12, 10, 7, 4, 0, -1, -4, -6, -10, -12, -12, -13, -12,
            -12, -12, -13, -15, -16, -15, -14, -12, -8, -5, -4, -3, -1, -3, -6, -9, -8, -9, -10, -10,
            -8, -5, -2, 0, 0, 0, 2, 4, 7, 9, 7, 4, 0, -1, -2, -1, 0, 0, 0, 0,
            0, 0, 0, 1, 2, 4, 3, 2, 4, 6, 6, 6, 5, 2, 1, 1, 2, 3, 4, 5,
            7, 9, 12, 14, 15, 15, 14, 13, 14, 15, 14, 12, 10, 8, 6, 2, 0, -2, -6, -10,
            -11, -11, -12, -11, -10, -12, -15, -16, -15, -15, -15, -12, -9, -5, -3, -3, -3, -4, -5, -6,
            -8, -10, -11, -10, -7, -4, -3, -3, -2, 0, 3, 6, 8, 8, 6, 2, 0, 0, 0, 0,
            1, 0, 0, -1, 0, 0, 0, 2, 1, 1, 2, 3, 5, 7, 7, 5, 4, 3, 2, 2,
            2, 2, 2, 3, 6, 10, 12, 13, 13, 14, 14, 14, 15, 15, 13, 12, 12, 10, 6, 4,
            1, -2, -7, -9, -9, -9, -10, -11, -12, -13, -14, -16, -17, -17, -15, -12, -9, -7, -5, -3,
            -2, -2, -4, -8, -10, -10, -10, -8, -6, -6, -7, -6, -3, 0, 3, 7, 8, 7, 4, 2,
            0, 1, 2, 1, 0, 0, -1, -1, 0, 1, 0, 0, 0, 0, 2, 3, 6, 7, 6, 4,
            4, 5, 3, 1, 1, 1, 1, 3, 7, 9, 10, 12, 13, 14, 14, 15, 16, 15, 14, 13,
            13, 12, 9, 4, 1, -2, -5, -6, -8, -9, -9, -10, -11, -13, -15, -17, -17, -16, -14, -13,
            -10, -8, -5, -2, -1, -4, -6, -8, -9, -8, -8, -7, -8, -8, -8, -7, -4, 0, 4, 6,
            6, 5, 3, 2, 3, 3, 3, 0, 0, 0, 0, 0, 0, 1, -1, -2, 0, 1, 2, 4,
            6, 5, 5, 6, 6, 5, 3, 1, 1, 0, 1, 3, 6, 8, 9, 10, 12, 14, 15, 14,
            14, 14, 15, 15, 14, 12, 9, 5, 2, 0, -4, -7, -7, -7, -8, -9, -11, -14, -16, -16,
            -16, -17, -16, -15, -11, -7, -4, -3, -3, -5, -7, -7, -7, -7, -6, -8, -9, -10, -10, -7,
            -3, 2, 3, 3, 4, 4, 3, 3, 5, 4, 1, 0, 0, 0, 0, 1, 0, -1, -2, -2,
            0, 1, 1, 3, 5, 6, 6, 7, 7, 5, 3, 1, 0, 1, 2, 3, 4, 7, 9, 11,
            12, 13, 12, 13, 15, 15, 15, 15, 14, 13, 10, 8, 3, -1, -3, -4, -4, -6, -8, -9,
            -11, -12, -14, -16, -18, -18, -17, -14, -11, -6, -4, -5, -5, -5, -7, -7, -4, -4, -7, -10,
            -10, -11, -10, -6, -2, 0, 1, 2, 3, 4, 5, 5, 4, 2, 0, 0, 2, 2, 1, 0,
            0, -1, -2, -2, 0, 0, 1, 1, 3, 7, 7, 7, 6, 4, 2, 2, 2, 0, 0, 2,
            4, 7, 8, 10, 10, 12, 13, 14, 14, 14, 15, 16, 16, 14, 11, 6, 3, 1, 0, -3,
            -4, -5, -7, -8, -10, -11, -15, -18, -18, -18, -18, -14, -9, -7, -6, -7, -7, -6, -5, -4,
            -3, -5, -8, -11, -11, -11, -9, -5, -2, -2, -1, 1, 3, 5, 5, 3, 2, 2, 2, 2,
            3, 3, 1, 0, 0, -1, -1, -1, -1, -1, 0, 2, 5, 6, 7, 7, 6, 5, 4, 2,
            0, 0, 1, 3, 4, 5, 7, 9, 11, 12, 12, 12, 13, 16, 17, 16, 16, 14, 10, 7,
            6, 3, 0, -2, -3, -4, -6, -7, -8, -11, -15, -18, -19, -19, -16, -13, -10, -9, -9, -8,
            -7, -6, -3, -2, -3, -6, -10, -11, -10, -8, -8, -7, -5, -3, -1, 1, 4, 4, 3, 3,
            2, 2, 3, 4, 3, 2, 1, 0, 0, 0, -1, -2, -3, -1, 0, 2, 3, 5, 7, 8,
            7, 5, 3, 1, 1, 2, 1, 1, 3, 5, 7, 8, 10, 10, 10, 12, 14, 16, 16, 17,
            16, 15, 12, 8, 7, 3, 0, -1, -2, -3, -4, -4, -7, -12, -16, -18, -19, -17, -15, -13,
            -11, -11, -12, -10, -6, -3, -2, -3, -5, -7, -9, -9, -9, -9, -9, -8, -7, -4, 0, 2,
            3, 2, 1, 2, 3, 3, 4, 4, 3, 3, 3, 1, 0, 0, -2, -3, -2, -1, -1, 0,
            4, 7, 7, 7, 7, 5, 4, 3, 2, 1, 0, 1, 4, 5, 6, 7, 9, 9, 10, 12,
            14, 16, 17, 17, 16, 15, 13, 10, 7, 4, 1, 0, 0, 0, -2, -4, -7, -12, -17, -18,
            -16, -15, -14, -14, -14, -14, -12, -8, -5, -4, -3, -4, -6, -7, -7, -7, -9, -10, -10, -9,
            -6, -3, 0, 0, 0, 1, 2, 2, 3, 3, 3, 3, 5, 4, 2, 1, 1, 0, -1, -3,
            -4, -3, -2, 1, 4, 5, 6, 7, 8, 6, 4, 3, 1, 1, 1, 2, 3, 4, 6, 6,
            7, 8, 9, 11, 14, 15, 16, 17, 17, 16, 13, 11, 8, 4, 1, 1, 1, 2, 0, -5,
            -9, -14, -15, -15, -14, -15, -15, -16, -16, -15, -11, -8, -6, -5, -5, -5, -5, -4, -6, -9,
            -10, -11, -10, -8, -5, -4, -3, -1, 0, 1, 0, 1, 2, 4, 4, 4, 4, 3, 3, 4,
            3, 0, -3, -4, -4, -3, -1, 0, 2, 5, 6, 7, 7, 6, 4, 3, 2, 1, 1, 2,
            4, 4, 4, 5, 6, 8, 9, 11, 13, 15, 16, 17, 18, 17, 14, 11, 6, 4, 4, 5,
            4, 2, 0, -5, -10, -11, -12, -13, -14, -15, -18, -18, -16, -13, -11, -9, -7, -7, -6, -4,
            -3, -4, -7, -9, -9, -9, -10, -8, -6, -4, -3, -1, 0, -1, 0, 2, 3, 3, 3, 3,
            4, 6, 5, 4, 2, 0, -2, -4, -3, -4, -2, 0, 2, 4, 5, 7, 8, 6, 4, 3,
            2, 1, 1, 2, 3, 3, 3, 5, 5, 7, 9, 10, 11, 13, 17, 18, 19, 17, 13, 9,
            7, 7, 7, 7, 6, 2, -2, -6, -7, -8, -10, -12, -14, -17, -18, -17, -14, -13, -13, -11,
            -8, -6, -5, -3, -4, -5, -7, -8, -9, -10, -9, -8, -5, -4, -5, -4, -1, 0, 0, 1,
            1, 1, 2, 4, 6, 6, 5, 5, 3, 0, -2, -3, -3, -4, -3, -1, 1, 3, 5, 7,
            6, 6, 5, 3, 2, 2, 3, 2, 2, 3, 3, 4, 6, 6, 6, 8, 11, 14, 17, 19,
            18, 15, 11, 9, 9, 10, 9, 8, 5, 0, -2, -3, -4, -7, -10, -13, -15, -16, -16, -16,
            -16, -15, -14, -12, -9, -7, -6, -4, -3, -5, -8, -9, -9, -9, -8, -7, -7, -6, -5, -3,
            -1, -1, 0, 0, 1, 0, 2, 4, 6, 7, 6, 5, 3, 0, -1, -3, -5, -4, -3, -1,
            0, 4, 6, 6, 6, 5, 4, 4, 4, 3, 2, 2, 2, 3, 4, 4, 5, 4, 4, 7,
            12, 16, 17, 19, 16, 12, 11, 12, 13, 12, 10, 7, 4, 2, 0, -1, -3, -7, -10, -12,
            -13, -15, -16, -17, -15, -16, -15, -13, -10, -7, -5, -4, -4, -7, -8, -8, -7, -8, -9, -7,
            -7, -7, -5, -3, -2, -1, -1, -1, -1, 0, 3, 4, 6, 8, 7, 5, 3, 1, 0, -3,
            -4, -5, -4, -1, 1, 3, 4, 5, 6, 5, 4, 5, 4, 2, 1, 2, 3, 4, 4, 4,
            2, 1, 4, 8, 14, 17, 16, 15, 14, 13, 13, 14, 14, 11, 9, 8, 6, 4, 1, 0,
            -2, -5, -9, -11, -12, -14, -15, -15, -17, -18, -16, -12, -9, -7, -6, -5, -6, -7, -6, -7,
            -8, -7, -8, -9, -8, -6, -4, -4, -3, -2, -2, -2, -1, 0, 2, 5, 7, 7, 6, 6,
            5, 2, -1, -3, -4, -5, -4, -1, 0, 2, 3, 5, 6, 6, 5, 4, 3, 2, 1, 3,
            6, 5, 3, 0, 0, 1, 6, 10, 13, 14, 13, 14, 15, 15, 14, 14, 14, 12, 10, 9,
            7, 4, 3, 1, -2, -6, -7, -9, -10, -12, -15, -17, -18, -17, -15, -13, -10, -8, -7, -7,
            -6, -6, -6, -7, -8, -8, -9, -9, -7, -6, -5, -3, -2, -4, -5, -3, -1, 0, 2, 4,
            6, 6, 8, 7, 6, 2, -1, -3, -4, -4, -4, -1, 0, 1, 2, 4, 7, 6, 4, 3,
            2, 3, 4, 6, 6, 2, 0, 0, 1, 4, 6, 9, 11, 11, 13, 14, 14, 14, 15, 15,
            14, 12, 11, 10, 9, 7, 3, 0, -2, -4, -5, -7, -10, -12, -15, -18, -18, -16, -15, -13,
            -10, -10, -9, -7, -6, -6, -7, -6, -7, -9, -9, -8, -7, -5, -4, -4, -4, -5, -5, -4,
            -2, 0, 0, 3, 6, 7, 8, 8, 6, 2, -1, -2, -3, -3, -4, -3, -1, 0, 3, 6,
            7, 4, 1, 2, 4, 5, 7, 6, 3, 0, 0, 0, 1, 3, 6, 8, 10, 10, 11, 13,
            15, 15, 15, 14, 13, 14, 13, 12, 10, 7, 3, 0, 0, -2, -4, -5, -9, -13, -16, -16,
            -17, -17, -15, -13, -12, -11, -10, -8, -6, -5, -6, -7, -8, -9, -9, -7, -5, -5, -5, -5,
            -5, -5, -5, -4, -3, -2, 0, 3, 7, 8, 9, 8, 5, 2, 0, 0, -2, -5, -5, -4,
            -1, 2, 5, 4, 2, 2, 2, 4, 6, 6, 6, 5, 3, 1, 0, 0, 2, 5, 5, 6,
            8, 10, 11, 13, 14, 14, 13, 14, 15, 15, 14, 13, 10, 6, 4, 2, 1, 0, -2, -5,
            -9, -12, -15, -16, -16, -16, -15, -14, -13, -12, -10, -8, -6, -6, -7, -8, -8, -9, -8, -6,
            -5, -6, -6, -5, -5, -6, -5, -5, -5, -4, 0, 3, 7, 8, 8, 7, 6, 5, 3, 0,
            -4, -6, -4, -2, 0, 1, 2, 1, 2, 2, 2, 4, 7, 7, 6, 3, 2, 1, 1, 2,
            2, 2, 4, 6, 7, 9, 11, 12, 12, 12, 13, 15, 16, 16, 14, 13, 10, 7, 5, 4,
            3, 1, -2, -5, -8, -12, -14, -15, -14, -16, -16, -16, -14, -13, -10, -6, -6, -8, -8, -8,
            -9, -8, -6, -6, -6, -6, -5, -4, -4, -5, -7, -8, -6, -3, 0, 3, 4, 6, 7, 9,
            9, 6, 1, -2, -3, -4, -4, -1, 0, 1, 0, 0, 0, 1, 4, 6, 7, 6, 5, 3,
            2, 2, 2, 2, 2, 2, 3, 6, 8, 9, 9, 10, 11, 12, 14, 16, 17, 16, 14, 12,
            11, 8, 6, 6, 5, 1, -1, -4, -8, -11, -11, -13, -15, -17, -17, -16, -15, -12, -9, -8,
            -8, -9, -9, -8, -8, -7, -7, -7, -7, -4, -3, -4, -5, -8, -9, -7, -4, -3, -2, 0,
            4, 7, 9, 10, 8, 5, 2, -1, -3, -3, -1, 0, 0, 0, -1, 0, 0, 2, 5, 6,
            6, 5, 4, 4, 4, 3, 1, 1, 2, 2, 3, 6, 8, 7, 7, 9, 10, 12, 14, 17,
            17, 15, 15, 12, 10, 9, 9, 8, 5, 2, -1, -3, -6, -8, -9, -12, -15, -17, -17, -16,
            -13, -11, -10, -10, -10, -9, -8, -7, -7, -9, -9, -6, -4, -3, -4, -5, -7, -7, -7, -8,
            -7, -5, -3, 0, 3, 6, 9, 10, 8, 4, 1, 0, -1, -1, 0, 0, -1, -2, -2, 0,
            2, 2, 3, 5, 6, 5, 4, 6, 4, 2, 1, 1, 2, 3, 5, 6, 6, 6, 6, 8,
            9, 12, 15, 17, 16, 15, 14, 12, 12, 12, 11, 8, 5, 2, 0, -2, -3, -6, -9, -13,
            -16, -17, -16, -14, -13, -13, -13, -11, -9, -8, -9, -10, -10, -8, -7, -5, -4, -4, -4, -5,
            -6, -8, -8, -8, -8, -7, -5, 0, 4, 7, 9, 9, 7, 3, 1, 1, 1, 0, -1, -1,
            -2, -3, -1, 0, 1, 1, 3, 4, 5, 5, 6, 5, 3, 1, 2, 2, 2, 3, 5, 5,
            4, 5, 5, 6, 10, 13, 15, 15, 16, 14, 13, 14, 14, 13, 11, 8, 5, 2, 2, 1,
            -1, -6, -10, -13, -14, -14, -15, -15, -15, -14, -11, -10, -10, -10, -10, -10, -10, -8, -7, -5,
            -4, -4, -5, -5, -5, -7, -8, -8, -9, -9, -5, 0, 4, 7, 8, 7, 6, 4, 3, 3,
            1, 0, -1, -1, -2, -2, -1, 0, 0, 1, 3, 4, 5, 6, 5, 4, 3, 2, 1, 2,
            4, 4, 4, 4, 3, 2, 4, 7, 10, 12, 14, 14, 14, 14, 15, 17, 16, 13, 9, 7,
            7, 6, 5, 1, -2, -6, -8, -10, -13, -15, -16, -15, -14, -14, -12, -10, -10, -11, -12, -10,
            -10, -9, -7, -5, -4, -5, -4, -3, -4, -7, -9, -11, -11, -9, -4, 0, 3, 5, 6, 6,
            5, 6, 5, 3, 2, 0, -1, -1, -1, -2, -2, -1, 0, 0, 2, 5, 5, 5, 5, 3,
            2, 1, 2, 4, 5, 5, 4, 3, 1, 2, 4, 8, 11, 11, 11, 11, 14, 17, 17, 16,
            14, 12, 10, 10, 9, 6, 4, 2, 0, -4, -7, -9, -12, -15, -15, -15, -14, -14, -12, -11,
            -11, -12, -12, -10, -10, -9, -7, -6, -5, -4, -2, -2, -5, -7, -11, -12, -11, -8, -4, 0,
            2, 3, 4, 6, 6, 6, 5, 4, 2, 0, 0, 0, -1, -2, -2, -2, -1, 0, 2, 5,
            5, 4, 4, 2, 2, 2, 4, 5, 6, 5, 1, 0, 1, 4, 6, 7, 7, 7, 10, 14,
            16, 16, 16, 16, 14, 12, 12, 11, 10, 7, 5, 3, 0, -3, -6, -8, -12, -14, -15, -15,
            -14, -13, -12, -13, -13, -12, -12, -11, -10, -10, -9, -7, -4, -2, -1, -2, -5, -9, -11, -11,
            -10, -8, -5, -2, 0, 2, 4, 6, 6, 6, 5, 4, 3, 1, 1, 0, -1, -2, -3, -2,
            -1, 1, 2, 4, 5, 3, 1, 1, 2, 4, 7, 7, 4, 1, 1, 3, 4, 3, 4, 5,
            6, 7, 10, 14, 15, 15, 16, 16, 14, 13, 13, 12, 10, 9, 6, 4, 1, 0, -4, -8,
            -11, -13, -14, -13, -13, -13, -14, -13, -13, -12, -12, -12, -12, -11, -9, -6, -2, -1, -1, -3,
            -6, -9, -10, -10, -10, -9, -6, -3, -1, 1, 3, 5, 6, 6, 4, 4, 5, 3, 1, 0,
            -1, -3, -3, -2, -1, 1, 4, 5, 2, 0, 0, 3, 5, 5, 5, 5, 3, 2, 3, 4,
            3, 2, 3, 3, 4, 7, 10, 13, 14, 15, 15, 14, 15, 14, 14, 12, 10, 9, 8, 6,
            3, 0, -4, -8, -10, -12, -12, -12, -13, -14, -14, -12, -12, -12, -13, -14, -14, -12, -8, -5,
            -2, -1, -2, -4, -6, -8, -10, -10, -9, -9, -7, -4, -1, 0, 2, 4, 5, 5, 6, 5,
            4, 3, 3, 1, -2, -5, -4, 0, 1, 2, 3, 1, 0, 0, 3, 4, 5, 5, 4, 4,
            4, 4, 4, 4, 3, 2, 1, 2, 4, 7, 10, 12, 13, 14, 15, 16, 16, 15, 13, 12,
            11, 10, 9, 8, 3, 0, -3, -6, -8, -10, -11, -13, -14,
        };
    }

    private static byte[] wave003() {
        return new byte[] {
            5, 5, 4, 2, 1, 0, 1, 3, 4, 6, 6, 5, 4, 5, 7, 6, 0, -1, 0, -2,
            -1, 1, 3, 0, -6, -6, -2, 2, 5, 2, -3, -10, -10, -8, -9, -12, -13, -14, -16, -12,
            -6, 1, 9, 13, 9, 4, 4, 2, 3, 0, -7, -7, -4, 0, 5, 9, 11, 11, 8, 4,
            -3, 0, 4, 2, -1, -5, -7, -10, -5, 3, 4, 3, 0, -1, 0, -1, -2, 1, 2, -3,
            -10, -7, 4, 18, 28, 25, 16, 13, 10, 3, -3, -11, -15, -14, -14, -13, -12, -7, -2, 0,
            -1, -8, -5, 1, 2, 3, 3, -5, -12, -9, -3, -3, -2, 0, -4, -5, -6, -7, 0, 3,
            -7, -18, -16, -7, 9, 20, 23, 24, 27, 27, 17, 12, 8, 3, 1, 0, 0, 0, 5, 11,
            10, 4, 0, -2, -1, 2, 6, 5, -3, -8, -10, -8, -6, -6, -6, -6, -12, -14, -7, -1,
            3, -3, -16, -18, -12, 0, 9, 20, 26, 28, 27, 21, 16, 12, 6, 2, 3, -2, -7, -4,
            0, 0, -2, -5, -15, -18, -10, -5, -6, -7, -14, -18, -15, -13, -8, -5, -3, -9, -15, -10,
            -4, 3, 1, -10, -20, -19, -15, -9, 0, 11, 15, 15, 17, 11, 4, 0, 0, -3, -7, -8,
            -6, -2, 3, 8, 6, 0, -5, -1, 9, 10, 10, 6, 1, -1, -2, 0, 2, 6, 2, -7,
            -8, 0, 6, 10, 2, -8, -13, -18, -15, -5, 6, 12, 19, 25, 20, 12, 11, 8, 2, 1,
            -3, -5, -2, 4, 12, 12, 7, 0, -1, 6, 10, 9, 9, 5, 0, -4, -4, 2, 5, 3,
            -8, -16, -8, -1, 2, 3, -1, -13, -21, -22, -18, -13, -2, 9, 13, 17, 13, 10, 9, 3,
            0, -3, -9, -12, -5, 3, 7, 3, -3, -7, -4, 2, 2, 6, 8, 4, -3, -4, 2, 9,
            9, -1, -9, -9, -4, -1, 7, 7, -6, -14, -20, -24, -22, -13, 0, 6, 13, 17, 12, 10,
            10, 6, 3, -4, -11, -9, 0, 9, 6, 4, 0, -1, 3, 7, 10, 17, 17, 5, 0, 6,
            14, 12, 9, 2, -9, -7, -1, 3, 6, 0, -8, -15, -25, -30, -25, -15, -6, 1, 9, 6,
            3, 5, 3, 1, -7, -18, -20, -11, -3, -2, -4, -6, -10, -11, -6, -1, 9, 12, 1, -3,
            0, 5, 10, 12, 7, -4, -9, -1, 1, 6, 10, 4, -3, -13, -21, -25, -20, -9, 0, 9,
            13, 10, 10, 17, 14, 6, -5, -13, -9, -2, 1, 0, 2, 1, -8, -8, 3, 11, 15, 12,
            4, 2, 4, 12, 16, 14, 4, -3, 0, 0, 4, 12, 12, 4, -2, -13, -24, -25, -20, -9,
            0, 7, 7, 8, 19, 21, 15, 5, -5, -6, -3, -2, 1, 4, 3, -7, -13, -2, 4, 9,
            12, 5, -3, -3, 5, 9, 10, 6, -2, -7, -4, -2, 3, 12, 9, 3, -3, -14, -25, -25,
            -16, -7, 0, 4, 4, 13, 25, 21, 13, 6, -2, -5, -6, 1, 5, 3, -4, -14, -12, -6,
            0, 6, 3, -7, -7, -2, 3, 8, 8, 3, -4, -5, -4, 0, 7, 11, 8, 5, -5, -20,
            -28, -26, -15, -10, -7, -4, 3, 18, 20, 17, 15, 7, -4, -6, 1, 6, 6, 4, -4, -13,
            -7, 0, 4, 6, -1, -8, -6, 0, 4, 7, 6, -1, -8, -6, -5, -1, 7, 9, 11, 6,
            -8, -21, -23, -14, -11, -11, -7, 0, 9, 16, 19, 21, 13, 0, -6, -5, 0, 3, 4, -3,
            -15, -16, -8, -2, 1, 0, -9, -10, -7, -1, 4, 6, 3, -5, -7, -6, -8, -3, 6, 12,
            12, 1, -15, -20, -15, -14, -16, -9, -3, -1, 10, 21, 24, 22, 14, 1, -2, 2, 8, 11,
            7, -1, -10, -5, 1, 4, 7, 0, -5, -4, 0, 5, 11, 10, 4, 0, -1, -5, -8, 2,
            13, 18, 9, -3, -10, -12, -13, -13, -9, -7, -6, 1, 16, 23, 26, 24, 10, 1, 1, 8,
            12, 10, 4, -6, -9, -2, 0, 3, 3, -5, -10, -6, 0, 4, 7, 7, 1, 0, -5, -15,
            -7, 9, 13, 11, 6, -3, -10, -14, -13, -13, -13, -11, -10, 1, 14, 21, 25, 17, 4, 0,
            4, 9, 11, 6, -2, -10, -8, -5, -1, 1, -5, -13, -14, -9, -5, -2, 0, 3, 0, -10,
            -20, -20, -6, 0, 4, 6, -2, -11, -16, -16, -17, -19, -18, -19, -14, 2, 15, 21, 23, 12,
            3, 4, 11, 12, 11, 7, -3, -7, -3, 0, 4, 3, -7, -11, -6, -6, -6, 0, 11, 8,
            -1, -9, -16, -11, -1, 5, 10, 8, 0, -4, -8, -8, -9, -12, -14, -15, -4, 10, 22, 27,
            22, 12, 9, 12, 16, 17, 14, 7, -3, -4, 1, 4, 4, -2, -7, -6, -9, -13, -5, 6,
            9, 2, -4, -13, -20, -11, -2, 3, 7, 3, -4, -8, -7, -9, -12, -15, -19, -17, -2, 12,
            20, 23, 16, 9, 9, 13, 16, 17, 12, 0, -4, 2, 4, 1, 2, 0, -3, -8, -13, -8,
            1, 11, 11, 5, -3, -14, -13, -6, 1, 7, 8, 2, -2, -3, -4, -6, -11, -16, -22, -13,
            3, 13, 21, 22, 15, 10, 12, 18, 23, 17, 6, -1, 1, 3, -2, 1, 3, -3, -9, -14,
            -17, -11, 1, 7, 5, 0, -11, -20, -16, -8, -2, 3, 1, -3, -5, -4, -4, -8, -14, -22,
            -22, -10, 2, 11, 20, 17, 8, 7, 14, 21, 16, 9, 3, 0, -1, -4, -3, 1, 0, -6,
            -12, -19, -18, -8, 2, 7, 4, -2, -14, -18, -12, -7, -1, 2, -3, -6, -4, -2, -4, -11,
            -17, -23, -20, -9, 1, 15, 18, 8, 7, 15, 20, 19, 16, 13, 6, 2, 1, -1, 3, 7,
            1, -5, -12, -18, -14, -3, 6, 9, 4, -3, -13, -14, -8, -3, 3, 1, -2, -1, 3, 3,
            -1, -6, -12, -19, -14, 1, 14, 20, 16, 14, 19, 23, 25, 24, 22, 17, 10, 6, 2, 2,
            9, 9, 2, -4, -14, -17, -10, 0, 7, 8, 3, -7, -14, -11, -6, -2, 0, -4, -4, 0,
            0, 0, -2, -9, -23, -24, -10, 1, 8, 10, 9, 11, 17, 19, 21, 21, 20, 13, 5, 1,
            -2, 1, 6, 3, -4, -14, -23, -22, -15, -5, 0, 0, -7, -18, -20, -14, -12, -10, -9, -9,
            -8, -5, -1, 0, -5, -18, -26, -18, -6, 0, 7, 9, 9, 14, 17, 19, 22, 25, 20, 12,
            7, 2, 0, 8, 11, 4, -3, -14, -20, -18, -9, 0, 5, 2, -8, -12, -9, -9, -10, -4,
            -4, -9, -6, 1, 6, 1, -8, -19, -21, -12, -5, 0, 6, 8, 10, 13, 15, 19, 23, 25,
            19, 12, 6, 2, 6, 12, 11, 5, -2, -14, -20, -14, -3, 4, 2, -1, -7, -10, -11, -12,
            -6, -6, -12, -11, -3, 4, 5, -2, -12, -18, -16, -10, -6, 1, 6, 7, 10, 13, 16, 21,
            26, 25, 17, 9, 3, 2, 7, 11, 9, 5, -8, -20, -19, -9, -1, 0, 2, 0, -8, -10,
            -8, -5, -4, -9, -12, -6, 3, 8, 5, -1, -9, -13, -10, -7, -1, 4, 7, 8, 11, 13,
            17, 25, 29, 25, 17, 11, 6, 5, 12, 16, 14, 1, -13, -17, -13, -9, -3, 1, 1, -6,
            -11, -8, -7, -6, -10, -16, -15, -5, 0, 1, -1, -7, -14, -16, -13, -11, -5, 0, 1, 3,
            5, 8, 15, 23, 24, 19, 14, 6, 0, 5, 14, 13, 5, -5, -15, -19, -18, -12, -5, -1,
            -6, -13, -12, -7, -7, -10, -16, -18, -12, -5, 0, 0, -3, -9, -14, -14, -13, -10, -2, 1,
            1, 2, 5, 12, 19, 25, 27, 23, 13, 4, 5, 15, 18, 15, 8, -1, -12, -15, -12, -5,
            0, -2, -8, -10, -4, -4, -7, -11, -16, -15, -8, -2, 1, 0, -2, -8, -12, -12, -12, -5,
            1, 0, 0, 4, 7, 12, 22, 31, 30, 20, 11, 8, 12, 18, 19, 18, 10, -2, -12, -12,
            -7, -1, -1, -5, -8, -4, -1, -3, -6, -11, -14, -11, -4, 0, 2, 2, 0, -6, -10, -11,
            -7, -1, 0, 0, 3, 3, 4, 14, 26, 30, 24, 16, 10, 8, 13, 17, 19, 17, 5, -8,
            -13, -10, -6, -6, -7, -10, -11, -6, -5, -7, -11, -17, -17, -12, -7, -4, 0, 0, -6, -12,
            -12, -12, -10, -5, -2, -1, -3, -4, 3, 15, 23, 23, 18, 12, 6, 6, 11, 18, 20, 13,
            0, -9, -10, -8, -7, -8, -10, -12, -9, -5, -6, -10, -15, -18, -17, -14, -9, -2, 0, -3,
            -9, -10, -12, -13, -7, 0, 0, -3, -4, -1, 9, 20, 25, 24, 20, 13, 6, 9, 17, 22,
            21, 11, -1, -7, -7, -6, -5, -7, -10, -10, -6, -3, -6, -9, -13, -17, -17, -13, -8, -2,
            0, -3, -8, -10, -12, -12, -6, 0, 0, -3, -4, -1, 9, 20, 25, 24, 20, 13, 6, 9,
        };
    }

    private static byte[] wave004() {
        return new byte[] {
            0, 0, -1, 0, 1, 0, -1, -1, 2, 3, 4, 3, 2, 2, 5, 5, 2, 1, 1, 0,
            0, 1, 0, -4, -5, -3, -4, -7, -8, -7, -7, -7, -3, 0, 1, 2, 4, 4, 4, 5,
            1, -3, -2, 0, 0, -1, 0, 0, -1, 2, 5, 3, -1, -3, -5, -6, -4, -2, -1, -2,
            -3, -3, -2, 0, 1, 2, 3, 4, 4, 1, -1, -1, -3, -6, -7, -6, -9, -10, -3, 5,
            10, 10, 7, 3, 4, 5, 5, 6, 10, 11, 11, 11, 12, 13, 13, 8, 4, 0, -7, -13,
            -15, -17, -19, -18, -18, -22, -21, -17, -10, -1, 2, 0, -3, 0, 0, 0, 2, 6, 9, 11,
            12, 14, 19, 19, 17, 17, 17, 12, 7, 2, -3, -6, -7, -11, -14, -16, -19, -19, -11, -5,
            -4, -4, -2, -3, -4, -5, -3, 3, 8, 9, 14, 22, 23, 22, 24, 23, 18, 15, 10, 5,
            2, -1, -7, -11, -14, -22, -27, -23, -19, -18, -17, -16, -13, -12, -16, -17, -13, -11, -7, 1,
            9, 14, 20, 25, 27, 29, 29, 25, 20, 17, 9, 1, -2, -7, -15, -21, -24, -22, -20, -20,
            -18, -11, -9, -13, -13, -12, -12, -10, -4, 2, 10, 19, 22, 25, 30, 31, 28, 28, 28, 22,
            16, 11, 6, 0, -8, -16, -17, -18, -21, -20, -15, -12, -13, -13, -15, -17, -17, -18, -16, -7,
            0, 3, 9, 17, 21, 22, 26, 28, 27, 21, 16, 15, 12, 3, -5, -9, -13, -18, -18, -16,
            -12, -8, -7, -9, -9, -11, -17, -18, -14, -12, -10, -5, 0, 6, 11, 15, 21, 25, 22, 18,
            19, 19, 13, 8, 3, -2, -8, -12, -14, -12, -7, -6, -6, -5, -6, -12, -16, -17, -16, -14,
            -11, -5, 1, 6, 10, 19, 27, 27, 25, 26, 26, 24, 20, 14, 8, 2, -6, -14, -16, -15,
            -16, -16, -14, -13, -16, -20, -23, -22, -21, -22, -18, -12, -9, -5, 3, 12, 17, 20, 22, 24,
            27, 26, 22, 20, 17, 7, -2, -7, -10, -12, -14, -12, -9, -9, -13, -16, -16, -19, -22, -19,
            -15, -14, -13, -9, -1, 7, 13, 15, 19, 24, 25, 23, 24, 23, 17, 9, 1, -4, -8, -13,
            -14, -10, -9, -10, -10, -11, -15, -18, -19, -18, -15, -14, -14, -9, 0, 7, 11, 18, 24, 27,
            28, 28, 29, 29, 22, 14, 9, 3, -5, -9, -7, -7, -7, -6, -5, -6, -9, -13, -14, -12,
            -12, -16, -15, -9, -4, 0, 6, 13, 19, 22, 22, 26, 28, 24, 19, 16, 9, -1, -7, -11,
            -13, -14, -13, -11, -9, -10, -15, -16, -13, -14, -17, -18, -16, -13, -10, -6, 0, 8, 11, 13,
            19, 23, 23, 22, 21, 17, 10, 3, -4, -8, -10, -13, -12, -7, -6, -10, -13, -12, -11, -13,
            -16, -17, -15, -15, -15, -8, 0, 3, 7, 13, 18, 21, 23, 24, 23, 20, 13, 6, 1, -4,
            -10, -11, -7, -4, -4, -6, -7, -5, -6, -10, -10, -9, -11, -14, -11, -6, -2, 2, 6, 12,
            17, 19, 20, 24, 24, 20, 15, 11, 5, -2, -7, -8, -5, -3, -5, -6, -4, -5, -9, -9,
            -8, -10, -13, -14, -13, -8, -5, -2, 4, 10, 13, 15, 21, 24, 23, 21, 18, 15, 8, -1,
            -6, -5, -4, -6, -5, -4, -5, -7, -9, -9, -11, -14, -19, -20, -17, -16, -14, -7, 0, 3,
            7, 13, 18, 21, 21, 20, 21, 17, 7, 0, -3, -5, -7, -7, -6, -5, -7, -9, -9, -9,
            -12, -17, -19, -19, -21, -20, -16, -11, -5, -1, 3, 11, 17, 18, 20, 25, 25, 19, 13, 8,
            3, 0, -2, -2, -1, -2, -5, -6, -6, -8, -12, -15, -17, -19, -21, -21, -17, -12, -8, -4,
            3, 11, 14, 17, 23, 28, 28, 25, 20, 16, 11, 5, 3, 3, 2, -1, -2, -3, -4, -8,
            -12, -14, -17, -21, -25, -24, -21, -21, -18, -11, -3, 1, 5, 12, 20, 25, 26, 25, 24, 19,
            12, 8, 7, 5, 3, 1, 0, 0, -2, -6, -7, -9, -13, -18, -20, -19, -20, -19, -15, -9,
            -4, -1, 2, 10, 18, 22, 25, 27, 24, 19, 13, 9, 7, 4, 1, 0, 1, 0, -4, -5,
            -4, -8, -13, -16, -17, -18, -21, -21, -17, -12, -10, -7, -1, 4, 9, 15, 21, 24, 22, 17,
            13, 11, 8, 4, 2, 3, 2, 0, 0, 0, -1, -5, -9, -11, -13, -17, -21, -19, -16, -15,
            -12, -8, -4, 0, 6, 12, 20, 24, 22, 19, 18, 14, 9, 6, 6, 5, 3, 1, 2, 3,
            0, -3, -5, -7, -12, -17, -19, -19, -18, -17, -15, -11, -7, -4, 0, 9, 17, 20, 21, 21,
            19, 15, 10, 8, 7, 5, 1, 2, 3, 1, -2, -3, -5, -9, -14, -18, -20, -20, -21, -20,
            -17, -14, -13, -10, -2, 6, 13, 18, 21, 23, 21, 16, 14, 13, 9, 5, 4, 4, 3, 0,
            -1, -2, -3, -7, -13, -15, -17, -19, -21, -19, -16, -15, -14, -10, -3, 3, 9, 16, 23, 24,
            21, 19, 18, 15, 11, 8, 7, 6, 5, 2, 1, 1, -2, -6, -9, -12, -16, -19, -20, -18,
            -17, -18, -18, -13, -9, -4, 2, 12, 17, 19, 19, 18, 17, 14, 10, 7, 7, 6, 3, 3,
            4, 2, 0, -3, -6, -10, -16, -19, -18, -17, -19, -19, -17, -15, -13, -8, 0, 8, 14, 17,
            18, 20, 18, 14, 11, 10, 8, 5, 4, 4, 3, 1, 0, -1, -4, -9, -14, -15, -16, -18,
            -19, -18, -17, -17, -15, -10, -2, 5, 10, 15, 19, 20, 18, 16, 14, 12, 9, 7, 7, 7,
            6, 3, 4, 3, 0, -6, -9, -10, -13, -14, -15, -14, -15, -17, -16, -11, -4, 0, 7, 14,
            19, 20, 19, 18, 17, 13, 9, 7, 7, 4, 2, 2, 3, 1, -2, -5, -8, -11, -13, -14,
            -14, -14, -16, -18, -16, -12, -8, -2, 4, 12, 16, 18, 18, 19, 17, 13, 10, 9, 6, 3,
            3, 3, 4, 2, -1, -3, -6, -10, -13, -14, -13, -15, -17, -18, -16, -14, -12, -5, 3, 10,
            13, 17, 20, 20, 17, 15, 14, 11, 7, 5, 4, 5, 5, 3, 2, 0, -4, -9, -11, -12,
            -13, -16, -18, -18, -18, -18, -15, -8, -1, 3, 10, 15, 19, 19, 18, 18, 16, 13, 9, 7,
            6, 6, 5, 5, 4, 1, -3, -8, -10, -11, -14, -17, -18, -19, -22, -23, -19, -15, -10, -3,
            3, 10, 13, 15, 16, 17, 16, 13, 10, 9, 8, 7, 7, 8, 8, 5, 0, -2, -5, -9,
            -12, -13, -15, -19, -22, -23, -21, -18, -13, -6, 1, 7, 11, 14, 17, 18, 17, 15, 13, 11,
            9, 7, 8, 9, 8, 4, 1, -1, -6, -10, -12, -13, -16, -19, -22, -23, -22, -21, -17, -10,
            -2, 4, 9, 13, 18, 20, 19, 19, 18, 15, 11, 11, 12, 12, 10, 8, 6, 1, -3, -7,
            -9, -12, -15, -19, -21, -23, -24, -24, -20, -13, -6, 0, 5, 12, 17, 19, 20, 22, 20, 16,
            14, 13, 13, 12, 11, 10, 7, 2, -2, -5, -8, -11, -15, -18, -20, -22, -25, -25, -21, -16,
            -11, -4, 3, 9, 12, 16, 20, 21, 18, 15, 13, 12, 10, 10, 10, 9, 6, 1, -2, -5,
            -7, -11, -14, -16, -18, -22, -25, -24, -22, -19, -14, -7, 0, 4, 10, 15, 19, 20, 19, 18,
            16, 13, 12, 12, 13, 12, 9, 5, 2, 0, -4, -8, -10, -12, -16, -20, -22, -23, -23, -21,
            -16, -9, -3, 1, 7, 13, 17, 19, 20, 19, 17, 14, 13, 14, 15, 13, 11, 8, 6, 1,
            -2, -5, -7, -10, -14, -17, -20, -23, -24, -22, -18, -13, -7, -1, 4, 10, 15, 18, 19, 19,
            17, 14, 13, 14, 14, 12, 11, 9, 6, 2, 0, -3, -5, -8, -11, -14, -18, -22, -24, -23,
            -20, -16, -12, -7, 0, 5, 10, 14, 17, 17, 14, 12, 13, 12, 11, 11, 11, 8, 5, 1,
            0, -3, -6, -9, -11, -15, -19, -23, -24, -24, -22, -20, -16, -10, -4, 1, 7, 14, 17, 17,
            16, 16, 15, 14, 13, 13, 12, 10, 7, 4, 1, -1, -4, -6, -9, -12, -16, -21, -22, -22,
            -22, -21, -16, -11, -6, 0, 7, 13, 17, 18, 18, 17, 16, 15, 15, 15, 14, 12, 9, 6,
            3, 0, -2, -4, -6, -10, -15, -18, -20, -22, -23, -21, -18, -15, -11, -4, 3, 9, 13, 16,
            18, 17, 16, 15, 15, 15, 14, 13, 11, 8, 5, 1, 0, 0, -4, -9, -12, -16, -20, -23,
            -23, -22, -21, -19, -14, -8, -1, 5, 11, 15, 16, 16, 16, 16, 16, 16, 14, 14, 13, 10,
            6, 4, 3, 0, -2, -5, -8, -12, -17, -20, -21, -22, -21, -20, -16, -11, -4, 2, 8, 13,
            16, 16, 16, 16, 16, 15, 15, 15, 13, 9, 7, 5, 4, 1, 0, -2, -6, -11, -15, -18,
            -20, -22, -22, -21, -19, -14, -7, 0, 6, 11, 14, 15, 17, 17, 15, 15, 16, 16, 14, 11,
            9, 7, 4, 3, 1, -1, -5, -9, -13, -17, -20, -22, -23, -23, -21, -18, -12, -4, 2, 7,
            11, 14, 16, 15, 15, 16, 16, 15, 14, 12, 10, 8, 6, 5, 3, 1, -2, -6, -11, -14,
            -17, -20, -22, -22, -22, -20, -14, -7, -1, 3, 9, 12, 13, 13, 14, 15, 15, 15, 14, 12,
            10, 8, 6, 5, 4, 1, -2, -5, -9, -14, -17, -19, -21, -24, -24, -22, -17, -11, -5, 1,
            7, 10, 12, 13, 14, 15, 16, 16, 15, 14, 12, 9, 7, 6, 5, 2, 0, -3, -7, -11,
            -14, -16, -20, -23, -24, -22, -19, -15, -8, -2, 3, 8, 10, 12, 13, 14, 15, 16, 16, 15,
            12, 10, 9, 7, 5, 3, 1, -2, -6, -9, -11, -14, -18, -21, -22, -22, -20, -17, -11, -4,
            1, 6, 9, 12, 13, 14, 15, 16, 16, 15, 13, 11, 9, 8, 7, 6, 3, 0, -3, -6,
            -9, -12, -16, -19, -21, -22, -21, -19, -13, -7, -1, 3, 7, 10, 12, 13, 15, 16, 16, 15,
            14, 12, 10, 9, 8, 7, 4, 1, 0, -3, -6, -10, -13, -17, -19, -22, -23, -21, -16, -11,
            -5, 0, 5, 8, 10, 12, 14, 15, 16, 16, 15, 13, 11, 10, 9, 8, 6, 3, 0, -1,
            -4, -8, -12, -15, -18, -22, -23, -22, -19, -15, -9, -2, 1, 5, 8, 11, 13, 15, 17, 17,
            16, 14, 13, 12, 12, 10, 8, 6, 4, 1, -2, -5, -8, -12, -16, -20, -22, -23, -21, -17,
            -12, -7, -2, 2, 6, 8, 11, 14, 16, 17, 16, 15, 14, 13, 13, 11, 9, 8, 6, 2,
            0, -3, -6, -10, -14, -18, -22, -24, -23, -20, -16, -10, -5, 0, 2, 5, 8, 12, 14, 15,
            15, 14, 14, 13, 12, 11, 10, 8, 6, 3, 0, -1, -5, -8, -12, -17, -21, -23, -23, -22,
            -18, -13, -8, -4, 0, 2, 6, 10, 13, 14, 14, 14, 14, 13, 12, 11, 10, 8, 6, 4,
            1, -1, -3, -6, -10, -15, -19, -22, -24, -23, -21, -16, -11, -6, -2, 0, 5, 9, 12, 13,
            14, 15, 14, 13, 13, 12, 10, 9, 8, 5, 3, 1, -1, -4, -7, -12, -16, -20, -22, -23,
            -21, -17, -12, -8, -4, 0, 4, 8, 11, 13, 15, 15, 15, 14, 13, 13, 12, 11, 9, 7,
            5, 3, 1, -1, -5, -9, -13, -17, -21, -22, -21, -17, -14, -10, -6, -2, 1, 5, 9, 12,
            13, 14, 15, 14, 13, 13, 13, 12, 10, 8, 6, 4, 2, 0, -2, -6, -10, -15, -20, -22,
            -21, -19, -16, -12, -9, -5, -1, 3, 6, 9, 12, 13, 14, 14, 13, 14, 13, 12, 11, 9,
            7, 6, 4, 2, 0, -3, -7, -13, -17, -20, -21, -20, -17, -15, -11, -7, -3, 0, 4, 8,
            11, 13, 14, 14, 14, 14, 14, 13, 11, 10, 9, 7, 5, 3, 1, 0, -5, -10, -15, -19,
            -21, -21, -19, -17, -14, -10, -6, -2, 1, 6, 9, 11, 13, 14, 14, 14, 15, 14, 13, 12,
            10, 8, 6, 5, 3, 1, -2, -7, -13, -17, -20, -21, -20, -18, -16, -12, -9, -4, 0, 3,
            7, 10, 11, 12, 13, 14, 13, 13, 13, 12, 10, 8, 7, 6, 4, 2, 0, -5, -11, -15,
            -18, -20, -20, -19, -17, -14, -10, -6, -2, 1, 6, 8, 10, 12, 13, 13, 13, 13, 12, 11,
            10, 8, 6, 6, 5, 3, 0, -4, -9, -13, -17, -20, -21, -20, -19, -16, -13, -10, -5, -1,
            2, 6, 8, 10, 11, 12, 12, 13, 13, 12, 10, 8, 7, 7, 6, 4, 2, -1, -6, -11,
            -15, -18, -20, -20, -18, -17, -15, -11, -7, -3, 0, 4, 7, 9, 10, 12, 12, 13, 13, 13,
            11, 9, 8, 8, 7, 7, 5, 1, -2, -6, -11, -15, -17, -18, -18, -17, -16, -13, -9, -5,
            -1, 2, 5, 8, 10, 10, 11, 13, 13, 13, 11, 10, 9, 9, 9, 8, 6, 4, 0, -3,
            -8, -12, -15, -17, -18, -18, -16, -14, -11, -7, -3, 0, 3, 6, 8, 9, 11, 12, 13, 13,
            12, 10, 9, 9, 9, 9, 8, 6, 3, -1, -6, -10, -13, -16, -18, -18, -18, -16, -13, -10,
            -6, -2, 1, 4, 6, 8, 10, 12, 14, 14, 13, 12, 11, 11, 11, 10, 10, 8, 5, 1,
            -3, -7, -11, -14, -17, -19, -19, -17, -15, -13, -9, -4, 0, 2, 5, 7, 9, 11, 13, 13,
            13, 12, 12, 11, 11, 12, 11, 10, 7, 4, 0, -4, -8, -12, -16, -18, -19, -19, -17, -15,
            -12, -8, -3, 0, 1, 4, 7, 9, 11, 12, 12, 12, 11, 10, 11, 11, 11, 10, 8, 5,
            1, -2, -6, -10, -14, -17, -18, -19, -18, -17, -14, -10, -6, -3, 0, 2, 5, 7, 10, 11,
            11, 11, 11, 10, 10, 10, 11, 10, 9, 6, 3, 0, -4, -8, -12, -15, -17, -18, -19, -18,
            -15, -11, -8, -5, -1, 0, 3, 6, 9, 10, 11, 11, 10, 10, 10, 10, 11, 11, 10, 8,
            5, 2, -1, -6, -10, -13, -15, -18, -19, -18, -16, -13, -10, -6, -3, 0, 2, 5, 8, 10,
            11, 12, 11, 11, 11, 11, 11, 12, 11, 10, 8, 5, 1, -3, -7, -10, -14, -17, -19, -19,
            -18, -15, -12, -9, -6, -3, 0, 3, 6, 9, 10, 11, 11, 11, 10, 11, 12, 12, 12, 11,
            10, 7, 3, 0, -3, -7, -12, -15, -18, -19, -18, -16, -14, -11, -8, -5, -2, 0, 4, 7,
            9, 11, 11, 11, 11, 12, 12, 13, 13, 13, 12, 10, 7, 3, 0, -4, -8, -13, -16, -18,
            -18, -17, -15, -13, -10, -7, -4, -1, 2, 5, 8, 10, 10, 10, 11, 11, 11, 12, 13, 13,
            13, 11, 8, 5, 2, -1, -6, -10, -14, -17, -18, -18, -16, -14, -12, -9, -6, -3, 0, 3,
            6, 8, 9, 10, 10, 10, 11, 12, 12, 13, 13, 11, 9, 7, 3, 0, -4, -9, -13, -16,
            -18, -18, -17, -15, -13, -10, -8, -4, -1, 2, 5, 7, 9, 10, 10, 10, 10, 11, 12, 13,
            13, 12, 10, 8, 5, 1, -2, -7, -11, -15, -17, -18, -18, -16, -14, -12, -9, -6, -3, 0,
            3, 6, 8, 10, 10, 10, 10, 11, 12, 12, 13, 13, 12, 10, 7, 4, 0, -4, -8, -12,
            -16, -18, -18, -17, -15, -13, -10, -8, -5, -1, 1, 5, 8, 9, 10, 10, 10, 11, 11, 12,
            13, 13, 13, 11, 8, 5, 2, -1, -6, -10, -14, -17, -18, -18, -16,
        };
    }

    private static byte[] wave005() {
        return new byte[] {
            -2, 0, 4, 6, 5, 6, 8, 12, 15, 16, 14, 11, 7, 3, 1, 0, -2, -5, -7, -8,
            -7, -4, -1, 1, 2, 4, 5, 8, 10, 10, 8, 4, 0, -2, -2, -2, -1, -2, -5, -7,
            -7, -6, -2, 1, 5, 8, 11, 14, 15, 14, 12, 7, 3, 0, 0, 1, 2, 2, 0, -3,
            -8, -10, -10, -9, -6, -3, -1, 0, 0, -1, -4, -8, -11, -13, -12, -9, -5, -2, 0, -2,
            -4, -6, -7, -6, -3, 0, 5, 7, 9, 8, 6, 5, 4, 4, 7, 11, 16, 20, 23, 24,
            22, 19, 16, 14, 13, 14, 17, 18, 17, 15, 12, 9, 8, 9, 12, 15, 18, 21, 23, 25,
            25, 23, 20, 15, 12, 10, 10, 10, 8, 5, 2, 0, 1, 3, 6, 9, 11, 13, 15, 17,
            19, 20, 19, 15, 11, 8, 5, 4, 1, -1, -3, -5, -3, 0, 4, 7, 8, 8, 8, 9,
            11, 14, 15, 14, 11, 7, 3, 0, -2, -6, -8, -9, -7, -4, 0, 2, 2, 0, -3, -4,
            -3, -1, 1, 2, 1, -1, -5, -9, -14, -17, -19, -20, -18, -15, -11, -9, -11, -14, -18, -22,
            -23, -22, -19, -16, -14, -14, -16, -19, -23, -26, -27, -26, -23, -20, -17, -16, -17, -21, -25, -28,
            -30, -31, -29, -26, -22, -18, -16, -16, -17, -17, -16, -14, -9, -5, -2, -1, -2, -4, -6, -8,
            -10, -11, -11, -9, -5, -2, 0, 4, 6, 5, 6, 8, 12,
        };
    }

    private static byte[] wave006() {
        return new byte[] {
            3, 7, 10, 16, 18, 12, 3, -3, -9, -11, -4, 0, 4, 11, 11, 3, -1, -3, -7, -10,
            -6, 2, 11, 17, 16, 7, 2, 2, 0, -7, -11, -7, 0, 3, 0, -9, -12, -7, -2, -5,
            -10, -7, 3, 9, 7, 2, 4, 13, 22, 23, 17, 13, 17, 19, 14, 8, 10, 17, 24, 28,
            23, 14, 12, 10, 3, 0, 3, 10, 16, 22, 21, 14, 8, 2, -3, -5, 0, 7, 9, 13,
            17, 14, 6, -2, -9, -9, -3, 1, 0, -1, 2, 3, -2, -13, -20, -20, -14, -11, -16, -22,
            -20, -14, -15, -23, -29, -26, -19, -18, -24, -30, -31, -23, -16, -17, -17, -10, -2, 0, -3, -10,
            -11, 3, 7, 10, 16, 18, 12, 3, -3,
        };
    }

    private static byte[] wave007() {
        return new byte[] {
            1, 6, 2, 3, 5, -6, -2, 14, 5, -14, -16, -9, 1, 12, 19, 28, 25, 8, 8, 19,
            9, 0, 7, 3, -13, -20, -23, -28, -31, -25, 1, 6, 2, 3, 5, -6, -2, 14,
        };
    }

    private static byte[] wave008() {
        return new byte[] {
            0, 3, 9, 14, 17, 19, 19, 17, 15, 12, 11, 12, 14, 17, 20, 21, 22, 21, 20, 18,
            16, 13, 10, 8, 7, 7, 7, 7, 6, 5, 4, 4, 5, 6, 8, 9, 10, 13, 17, 20,
            22, 23, 23, 23, 24, 27, 29, 31, 31, 28, 25, 23, 21, 20, 21, 21, 23, 24, 24, 22,
            21, 19, 16, 12, 8, 1, -4, -10, -14, -16, -18, -19, -20, -21, -21, -20, -20, -20, -20, -21,
            -23, -23, -22, -19, -15, -12, -8, -5, -3, -1, -1, -3, -5, -7, -9, -10, -10, -10, -11, -13,
            -15, -18, -20, -23, -25, -28, -29, -29, -29, -29, -28, -28, -27, -26, -27, -25, -21, -17, -11, 0,
            3, 9, 14, 17, 19, 19, 17,
        };
    }

    private static byte[] wave009() {
        return new byte[] {
            0, 0, 3, 6, 9, 12, 14, 17, 19, 22, 24, 26, 27, 29, 30, 30, 31, 31, 31, 30,
            30, 29, 27, 26, 24, 22, 19, 17, 14, 12, 9, 6, 3, 0, -3, -6, -9, -12, -14, -17,
            -19, -22, -24, -26, -27, -29, -30, -30, -31, -31, -31, -30, -30, -29, -27, -26, -24, -22, -19, -17,
            -14, -12, -9, -6, -3, 0, 3, 6, 9, 12, 14, 17, 19,
        };
    }

    private static byte[] wave010() {
        return new byte[] {
            0, 9, 18, 19, 15, 12, 14, 20, 22, 20, 16, 10, 7, 7, 6, 4, 5, 8, 10, 17,
            23, 23, 24, 30, 31, 26, 21, 21, 23, 24, 21, 16, 8, -4, -14, -19, -21, -22, -20, -21,
            -23, -22, -16, -8, -3, -1, -5, -10, -10, -12, -16, -21, -26, -30, -30, -28, -27, -27, -22, -11,
            0, 9, 18, 19, 15, 12, 14, 20,
        };
    }

    private static byte[] wave011() {
        return new byte[] {
            0, 0, 6, 12, 17, 22, 26, 29, 30, 31, 30, 29, 26, 22, 17, 12, 6, 0, -6, -12,
            -17, -22, -26, -29, -30, -31, -30, -29, -26, -22, -17, -12, -6, 0, 6, 12, 17, 22, 26, 29,
            30,
        };
    }

    private static byte[] wave012() {
        return new byte[] {
            5, 17, 26, 30, 29, 24, 15, 4, -8, -19, -27, -31, -30, -24, 5, 17, 26, 30, 29, 24,
            15, 4,
        };
    }

    private static byte[] wave013() {
        return new byte[] {
            0, 0, 22, 31, 22, 0, -22, -31, -22, 0, 22, 31, 22, 0, -22, -31, -22,
        };
    }

    private static byte[] wave014() {
        return new byte[] {
            0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0,
            0, 0, 0, 0, 0, 0, 0, 0, 0, 0, -1, 0, -1, -1, 0, 0, 0, -1, 0, -1,
            0, 0, 0, 0, 0, 0, 0, 0, 1, 0, -2, -1, 0, 0, -1, 0, -1, 0, 0, -2,
            1, 0, 0, 1, -1, 0, 1, 0, 0, 3, 2, -1, -2, 1, 0, 0, 1, 2, 2, 1,
            2, 0, 2, 1, 0, 3, 0, 1, 1, -2, 0, 0, -2, -3, -1, 1, 1, -1, 2, 0,
            -3, -1, 0, -1, -1, 2, 0, 0, -2, 0, 0, 0, 4, 0, 0, 2, -1, 2, 4, 0,
            1, 1, -5, 2, 3, -1, 0, 2, 2, 1, 1, 4, 5, 1, 1, -1, -4, 2, 4, 1,
            0, 0, -4, -4, -1, -1, 1, 0, 4, 5, 0, -1, -5, -1, -7, -6, -1, -4, -1, -2,
            0, 0, -2, -3, -3, 0, 2, 0, 0, 4, 5, -3, -10, 0, -5, -1, -1, -4, 4, -4,
            -1, 1, -4, 1, 1, -4, 0, 1, 0, -3, 2, 8, 1, -3, -3, 2, -4, -2, 5, 0,
            8, 4, 0, 5, -1, 2, 2, 2, 4, 1, 0, 1, 0, 2, -6, -11, 4, -1, -1, 2,
            7, -2, 1, 0, -3, -1, -1, 5, 3, -2, 4, -4, -3, 4, 2, 2, 5, -2, 1, 6,
            0, 7, 4, -4, -2, 2, 1, -1, 1, 7, 3, -1, 7, 4, 4, 11, 3, -4, -2, 2,
            1, 7, 2, 0, -4, -9, 0, -1, -3, 2, 5, 9, -4, 0, -4, -7, -8, -10, -6, -6,
            -6, -4, -1, -3, -2, -7, -3, 2, 6, -7, -3, 17, -2, 1, -8, -10, 1, -11, -5, 0,
            -8, -3, -1, -8, -6, 0, -2, -10, 3, 1, -9, -7, 2, 13, -2, -1, 0, -11, 0, -6,
            0, 10, 3, 8, 6, 0, 6, 3, 2, 13, 4, 9, -5, 2, 8, 0, -16, -3, 5, -7,
            0, 10, 5, 4, -1, 4, -7, -6, 8, 0, 5, 7, -4, -4, 0, -8, 9, 5, -5, 5,
            2, -2, 8, 9, 0, -3, -2, 4, 2, -2, 16, 8, 1, 7, 9, 2, 16, 17, 3, 1,
            1, 2, 11, 8, 12, -5, -5, -9, 2, -1, -10, 7, 11, 0, 0, 0, -5, -8, -11, -13,
            -12, -10, -11, -12, 0, -9, 0, -21, 0, 10, -10, 0, 0, 9, 7, -12, -5, -6, -16, -7,
            -6, -9, -6, -3, -6, -13, 1, -2, -6, -10, 3, 4, -21, 0, 12, -1, 11, -1, -4, 0,
            -10, -4, 4, 0, 10, 4, 8, 1, 0, 2, 0, 10, 14, 0, -6, 9, 8, -13, -9, -5,
            -2, -4, -1, 16, 2, 5, 12, 0, -8, 7, -3, 7, 15, 0, 5, 0, -7, 3, 7, 1,
            2, 5, -3, 2, 6, 10, -4, -6, 4, -3, -3, 8, 10, 5, 8, 6, 3, 13, 11, 22,
            4, 3, 4, 0, 10, 15, 12, 0, -8, 3, -2, -5, -3, 8, 6, 3, 0, 6, -8, -1,
            -16, -11, -13, -13, -7, -22, 3, -4, -22, -5, -5, 1, -2, -12, 6, 10, -9, -1, -5, -13,
            -16, -4, -16, -11, 0, -7, -9, -9, -1, 1, -19, 3, 4, -13, -6, -6, 2, 7, 2, 6,
            0, -6, -2, -8, 1, 1, 4, 8, 4, 1, 3, -2, -4, 17, 12, -8, 6, 8, 3, -11,
            -7, -4, -9, -8, 9, 1, 2, 13, 1, 3, 1, -4, 9, 7, 9, 9, 4, -4, 0, 0,
            3, 6, 2, 11, -4, 0, 13, 1, -5, 5, 3, -7, 5, 0, 5, 10, 4, 8, 2, 15,
            20, 16, 15, 6, 10, 0, 14, 23, 13, 0, 6, 2, 0, -8, -1, 2, 1, 6, -5, 7,
            -8, -8, -9, -25, -6, -15, -25, -10, -5, -14, -19, -19, 4, -4, -10, -3, 5, 0, -3, 3,
            -6, -11, -5, -14, -10, -11, 2, -4, -21, 5, -4, -11, 0, 1, 1, -1, -17, -2, -1, 0,
            7, 4, 1, -2, -5, -5, -2, 2, 4, 5, -1, 8, -4, -11, 3, 10, 2, -5, 3, 12,
            -5, -6, 3, -15, -10, 3, -6, 4, 5, 3, 9, 2, -4, 4, 6, 2, 18, 9, 5, 1,
            0, 4, 1, 8, 12, 2, -3, 13, 8, -2, 8, 1, 2, -2, 1, 7, 2, 16, 6, 3,
            4, 16, 19, 15, 18, 13, 1, 0, 16, 19, 14, 0, 13, 0, -5, -4, -7, 6, -2, 4,
            0, -5, 3, -12, -17, -7, -15, -16, -21, -14, -1, -19, -24, -9, 0, -10, -7, 5, -5, 1,
            3, -3, 0, -13, -1, -13, -19, 0, -2, -18, -3, -5, -5, -8, -4, 7, 0, -5, -10, -11,
            -3, -3, 5, 5, 2, -3, 0, -5, -8, 7, -1, -1, 10, 1, -8, -8, 0, 6, -7, -4,
            13, -2, -1, 3, -11, -8, -7, -5, 0, 0, 1, 10, 5, 0, 4, 1, 7, 8, 15, 15,
            6, 7, 9, 0, 0, 25, 5, 1, 11, 4, 7, 2, 7, 4, 0, 2, 2, 7, 5, 16,
            7, 0, 6, 18, 6, 19, 20, 11, 0, -2, 20, 12, 15, 8, 8, 9, -10, 1, -4, -3,
            6, -4, -6, 5, -5, -9, -13, -7, -11, -22, -20, -8, -4, -26, -21, -4, -14, -5, -4, 0,
            -1, -1, 7, -2, -7, 5, -11, -16, -5, -7, -6, -10, -8, 0, -11, -9, -2, 3, -1, -4,
            -9, -13, -5, -11, 4, 2, -1, 4, -6, -8, -1, -3, -5, 1, 7, 1, -15, -5, 6, -11,
            -2, 5, -3, 4, 1, -1, -6, -8, -11, 0, -8, -3, 7, 4, 8, 7, 5, 2, 9, 8,
            23, 12, 9, 22, 0, -1, 15, 16, 8, 3, 16, 2, 5, 5, 7, 2, 3, 0, 2, 0,
            8, 13, 1, 7, 4, 13, 5, 19, 28, 2, 5, 0, 15, 14, 8, 16, 13, 5, 4, -7,
            0, 2, 0, -2, -2, 5, -4, -14, -8, -4, -13, -29, -11, -3, -15, -15, -20, -12, -10, -13,
            0, -9, -7, 10, -2, -4, 6, -1, -11, -13, -5, -6, -11, -9, -6, -2, -17, -9, -4, 1,
            1, -4, -3, -14, -13, -4, -7, 0, 2, -2, -7, -7, -5, -4, -13, 2, 11, -15, -6, -1,
            -5, -8, 0, -3, 0, 2, 0, 7, -7, -5, -4, -4, -7, 0, 4, 9, 10, 7, 11, 0,
            8, 21, 7, 21, 19, 15, 0, 4, 16, 12, 7, 10, 11, 4, 4, 7, 6, -2, 8, -3,
            -5, 5, 2, 11, -2, 11, 7, 2, 14, 21, 27, 8, -1, 12, 7, 10, 16, 10, 17, 13,
            0, 0, 1, 5, -2, 0, 2, 7, -1, -18, 3, -3, -26, -17, -14, -8, -13, -17, -11, -20,
            -13, -5, -13, -8, 1, -1, -3, -3, 6, -4, -11, -13, -5, -11, -16, -7, -7, -8, -14, -16,
            -2, -5, -1, 0, -7, -13, -9, -11, -7, 0, 3, 0, -8, 2, -3, -16, -2, 4, 0, -7,
            -1, -6, 0, -8, 0, 0, -5, 3, 6, 2, -4, -2, -7, -4, -8, -9, 9, -4, 11, 12,
            0, 6, 13, 12, 6, 23, 21, 8, 5, 11, 12, 13, 8, 14, 11, 2, 14, 4, 8, 4,
            5, 1, -7, 12, 2, 2, 11, 6, 8, 2, 10, 29, 17, 7, 7, 2, 11, 8, 14, 14,
            19, 13, -2, 5, 3, 5, -2, -6, 13, 0, -12, 0, -1, -3, -21, -16, -5, -15, -12, -6,
            -23, -17, -11, -12, -15, -4, -1, -6, -3, -1, 6, -1, -14, -4, -9, -15, -17, -8, -7, -13,
            -15, -13, -12, -4, -1, -1, -7, -12, -12, -11, -16, 7, 0, -6, 1, 4, -14, -6, 1, 0,
            4, -5, -1, -4, -5, -5, 1, -4, -6, 7, 0, 6, -6, -3, -1, -14, -4, -9, -5, 2,
            10, 5, 0, 10, 11, 2, 11, 26, 19, 11, 7, 16, 7, 10, 18, 6, 17, 7, 12, 8,
            4, 17, 1, -1, 2, 2, 3, 0, 10, 16, -4, 5, 14, 21, 21, 8, 10, 4, 11, 7,
            10, 20, 15, 14, 1, 0, 20, -4, -6, 8, 7, 0, -6, 0, 6, -13, -13, -9, -15, -12,
            -9, -12, -22, -14, -14, -19, -11, -8, -3, -11, -8, 2, 1, -3, -9, -6, -8, -21, -14, -10,
            -11, -13, -11, -18, -8, -9, 1, -2, -7, -4, -13, -16, -5, 2, -8, 2, 3, -1, -9, -7,
            1, -1, 1, -2, 0, -11, -3, -3, -9, -1, -11, 5, 5, -4, 2, -2, -7, -4, -4, -12,
            -4, 6, 6, -1, 8, 8, 4, 2, 8, 31, 11, 15, 17, 8, 13, 9, 18, 8, 12, 19,
            1, 9, 14, 8, 7, -4, 4, 7, -6, 7, 14, 12, 0, 4, 16, 18, 23, 12, 8, 14,
            3, 11, 8, 17, 25, 3, 3, 14, 8, 0, -4, 10, 7, -11, 2, 3, -2, -5, -8, -13,
            -17, -8, -14, -16, -15, -18, -14, -23, -14, -4, -11, -12, -7, 1, -1, -3, -4, -2, -12, -14,
            -16, -11, -10, -14, -6, -18, -13, -3, -4, -6, 1, -7, -18, -6, -8, -4, -8, 0, 1, -1,
            -9, -7, 1, -9, 4, -2, -7, -5, -9, 0, -7, -11, -3, 3, 0, 4, 1, -1, -7, 0,
            -8, -15, 2, 0, 3, 0, 9, 12, -5, 7, 14, 18, 20, 10, 19, 5, 10, 17, 7, 13,
            17, 10, 10, 6, 19, 10, 1, 8, 4, 2, -1, 6, 17, 6, 4, 2, 14, 21, 16, 20,
            7, 13, 11, -3, 14, 24, 12, 9, 5, 17, 6, -6, 6, 8, -2, -5, 4, 0, -4, 2,
            -13, -13, -11, -10, -12, -16, -13, -14, -20, -20, -11, -5, -14, -14, -3, -1, -7, 3, -2, -1,
            -10, -15, -12, -15, -11, -7, -10, -23, -8, -12, -10, 0, -1, -9, -17, -5, -14, -8, -11, 2,
            2, -9, -3, -9, -3, -2, -1, 3, -6, -12, 0, -3, -7, -5, -3, 0, 0, 9, -1, -1,
            3, -5, -7, -14, 0, 4, -10, 10, 7, 4, -2, 4, 13, 11, 19, 19, 7, 15, 11, 10,
            14, 9, 21, 10, 5, 16, 13, 9, 5, 11, 6, -3, 4, 3, 18, 8, 1, 11, 9, 20,
            23, 10, 18, 14, 0, 3, 13, 23, 8, 5, 17, 11, 1, 0, 10, 3, 0, 0, -1, 1,
            1, 0, -7, -14, -6, -10, -14, -11, -8, -16, -20, -22, -8, -11, -16, -10, -7, -4, -8, 1,
            0, -4, -10, -10, -17, -18, -4, -16, -10, -17, -13, -18, -9, -1, -4, -7, -15, -2, -13, -15,
            -2, -3, 0, -2, -7, -2, -5, -4, 5, -2, -8, -9, 0, -5, -7, 0, -10, -1, 6, -1,
            2, -2, 7, -4, -12, -2, -4, -3, -5, 6, 10, -5, 3, 8, 1, 19, 16, 13, 13, 12,
            16, 7, 12, 18, 13, 12, 8, 20, 11, 7, 12, 8, 7, -2, 1, 12, 7, 10, 4, -2,
            17, 16, 14, 17, 17, 14, -1, 3, 21, 16, 6, 14, 21, 5, 5, 8, 4, 7, 0, 0,
            0, 3, 3, 1, -8, -7, -7, -9, -13, -10, -4, -20, -21, -17, -15, -15, -17, -11, -9, -8,
            -13, 4, -5, -4, -4, -14, -16, -12, -8, -16, -6, -15, -18, -16, -11, 2, -8, -8, -5, -8,
            -13, -13, -8, 0, -5, -2, -1, -8, -5, -2, 4, -5, -9, -3, -10, -1, -3, -7, -6, -5,
            8, -3, 0, 9, 1, -3, -7, -2, -2, -12, 2, 5, 1, 5, 0, 4, 6, 12, 20, 7,
            15, 16, 10, 8, 13, 18, 7, 10, 14, 13, 15, 5, 13, 17, -1, 3, 2, 2, 16, 6,
            0, 7, 12, 15, 10, 22, 23, 10, -1, 11, 21, 7, 13, 18, 16, 9, 9, 7, 7, 5,
            5, 0, 0, 7, 2, 1, -6, -6, -3, -14, -10, -8, -8, -21, -19, -19, -15, -18, -19, -9,
            -18, -10, -9, -2, -3, 0, -6, -14, -8, -14, -9, -14, -7, -10, -22, -16, -5, -8, -5, -5,
            -7, -5, -17, -11, -7, -7, -4, -1, -1, -14, -5, 3, -6, 0, -9, -7, -8, -4, 0, -12,
            -7, 2, -1, -1, 1, 11, 3, -7, 5, -2, -9, -2, -3, 6, 3, 3, 2, -1, 8, 11,
            13, 10, 15, 17, 3, 11, 14, 9, 10, 6, 14, 16, 4, 13, 14, 9, 10, -2, 2, 8,
            14, 6, 1, 10, 13, 9, 10, 31, 20, 5, 8, 14, 11, 11, 14, 17, 16, 8, 11, 7,
            8, 9, 2, 1, -1, 7, 2, -2, -1, -1, -6, -12, -5, -8, -6, -22, -16, -15, -21, -16,
            -13, -14, -18, -9, -16, -5, 1, -4, -5, -11, -10, -10, -16, -11, -5, -19, -19, -17, -11, -8,
            -10, -2, -5, -9, -14, -12, -6, -13, 0, 0, -5, -7, -5, 1, -4, 0, -5, -10, -4, -2,
            -3, -10, -6, 2, -2, -2, 4, 9, 2, -4, 4, -1, -9, -2, -3, 5, 0, 0, 0, 0,
            0, 0, 0, 0,
        };
    }

    private static byte[] wave015() {
        return new byte[] {
            0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, -1, -1, 0, 0, 0, -1, -1,
            -1, -1, -1, -1, -1, -1, -1, -1, 0, -1, 0, -1, 0, -1, 0, 0, 0, -3, -3, -1,
            1, 1, 1, 0, -2, -3, 0, -1, 6, 8, 1, 2, -1, 2, 2, 3, 6, 5, 3, 0,
            5, 2, 1, 6, 4, 2, 1, 0, 4, 1, -2, 0, 0, 0, -3, 0, 3, -2, -3, 0,
            1, -5, -7, -2, -1, -2, -5, -4, 5, -4, -2, -5, -6, -3, -2, 0, -5, -5, -5, -4,
            -4, -4, -3, 6, 3, 4, -4, -1, 0, 1, 2, 3, 5, 4, 0, 0, 0, 4, 6, 1,
            0, 3, 5, 2, 0, 0, -3, 0, -2, 1, 4, 2, -2, 1, 7, 0, 0, -1, 4, 3,
            3, 5, 3, 0, 1, 3, 3, -2, 2, 0, 3, 4, -6, 2, 3, -6, -4, -4, 1, -2,
            -3, 0, -6, -6, -9, -1, -4, -9, 0, -3, 2, -1, -9, -1, -1, -2, -1, -6, -2, -1,
            2, 4, -4, -4, 0, 8, 2, -1, 2, 4, 5, 2, 3, 6, 5, 3, 0, -1, 2, 2,
            0, 0, -2, 0, 0, 2, 0, 6, 1, -3, -2, 0, 1, -4, 0, 3, 5, -1, -2, 3,
            3, 4, 8, 3, 2, 0, 7, 2, 0, 0, -4, 6, 0, -6, 5, 2, 0, -6, -4, 0,
            -6, -2, -1, -2, -7, -12, 0, -9, -7, -6, -8, 3, -1, -6, 1, -2, 0, -3, -6, -5,
            -4, 4, 3, 2, -5, 0, 6, 2, 1, 0, 5, 6, 4, 3, 8, 4, 5, -2, -1, 2,
            2, 0, 0, -1, -1, 5, -1, 1, 5, 3, -2, -1, 0, 0, -2, -4, 4, 7, 0, 2,
            1, 1, 6, 8, 7, 0, 1, 4, 2, 5, -5, -4, 4, -3, -5, 0, 4, -1, -9, -2,
            -2, -4, -5, -4, 0, -10, -7, -4, -8, -6, -12, -8, 4, -1, -1, -1, 0, 2, -2, -1,
            -4, -3, 0, 6, 5, -5, 0, 2, 2, 0, 0, 1, 7, 0, 4, 5, 7, 6, 0, -2,
            0, 2, 0, 3, -5, 0, 2, 1, 2, 8, 8, 1, 1, 2, 5, 0, -4, 6, 7, 4,
            6, 1, 2, 4, 10, 11, 1, 5, 0, 8, 8, -6, -5, 0, -4, -5, -3, 10, -2, -6,
            -12, -14, -2, -13, 0, -6, -11, -9, -15, -10, -7, -17, -13, -5, -2, -7, -7, -1, 0, 0,
            -6, -2, -2, 0, 7, 5, 0, 0, -2, 6, 5, -2, 2, 13, 15, 8, 8, 11, 14, 5,
            -6, 5, 0, 6, 8, 0, 0, 2, 3, 4, 12, 12, 8, 4, 2, -2, -7, -10, 5, 3,
            3, 0, 0, -1, -3, 5, 4, 4, 2, -5, 0, 4, -6, -6, -6, 0, -8, -4, 8, 0,
            0, -10, -2, -6, -6, -3, -11, -5, -3, -10, -3, -6, -16, -14, -11, -1, -5, -7, -7, 4,
            -2, -1, -4, -11, 0, 4, 1, 7, 2, 2, 3, 3, 1, 0, 12, 12, 14, 7, 14, 22,
            2, 5, -2, 0, 10, 3, 0, 0, 2, 3, 0, 6, 5, 4, 4, 8, 6, -8, -3, -1,
            1, 0, 0, 4, 0, -1, 5, 3, 10, 2, -2, 4, 4, 0, -6, 0, -2, -12, -6, -8,
            0, -4, -7, -3, -10, -3, -6, -13, -8, -9, -9, -6, -8, -15, -20, -13, -6, -2, -11, -4,
            2, 1, 8, 0, -3, 2, 0, 4, 6, 7, 6, 5, 10, 2, 4, 8, 15, 20, 3, 20,
            19, 13, 12, -4, -2, 4, -1, -1, -6, 2, -2, 0, 0, 1, 2, -4, 9, 2, -6, -5,
            -6, 0, -2, -2, 5, -2, 0, 2, 4, 16, 3, 5, 2, 12, 2, -2, 5, -4, -1, -9,
            -6, 1, -5, -3, -3, -11, -2, -7, -13, -12, -13, -12, -8, -7, -17, -19, -21, -8, -6, -11,
            -6, -4, 1, 7, 0, -2, 1, 1, 5, 10, 15, 5, 8, 8, 7, 6, 2, 18, 13, 8,
            17, 16, 21, 13, -1, -1, 1, 1, -3, -5, -1, -3, -4, -2, 4, -2, -3, 8, 4, 1,
            -6, -3, 0, -1, 1, 6, 1, 2, -3, 8, 13, 11, 2, 2, 13, 1, 5, 1, 1, -1,
            -12, -8, -4, -8, -3, -9, -12, -5, -8, -14, -15, -16, -18, -7, -9, -11, -22, -24, -11, -12,
            -9, -6, -6, 1, 8, 3, 3, 0, 4, -1, 13, 13, 11, 12, 6, 15, 2, 8, 17, 11,
            16, 11, 14, 26, 17, 6, -2, 0, 2, -2, -4, -2, 0, -11, -3, 2, -3, -1, 2, 6,
            4, -7, 0, -1, -2, 0, -3, 6, -1, -2, 0, 12, 12, 1, 9, 8, 4, 4, 0, 6,
            0, -10, -5, -10, -7, -4, -8, -8, -5, -8, -11, -10, -17, -15, -14, -10, -9, -20, -20, -14,
            -13, -8, -7, -8, 0, 4, 9, 0, 4, 0, -2, 11, 9, 15, 4, 12, 13, 1, 7, 11,
            10, 16, 6, 10, 19, 20, 13, 0, 2, 3, 4, -6, 0, 0, -9, -2, 0, -3, 0, 0,
            10, 6, -4, 2, -3, 4, -2, 2, 4, 3, -1, -8, 13, 10, 5, 9, 8, 10, 3, 0,
            8, 0, -5, -7, -11, -10, -6, -14, -10, -7, -12, -9, -15, -18, -19, -19, -13, -10, -23, -21,
            -21, -15, -11, -10, -8, -8, 7, 4, 8, 9, 0, 2, 5, 18, 17, 9, 19, 15, 10, 13,
            12, 17, 15, 11, 10, 19, 23, 17, 6, -1, 4, 0, -6, 0, -4, -10, -6, -6, -3, -8,
            -4, 4, 1, 0, -5, -3, -3, -2, 0, 0, 8, -4, -6, 8, 9, 10, 8, 11, 14, 4,
            7, 10, 5, 1, -2, -10, -7, -4, -13, -7, -7, -8, -6, -12, -15, -18, -25, -13, -14, -19,
            -22, -26, -17, -21, -10, -17, -10, 0, 0, 8, 4, 3, -2, -4, 16, 13, 11, 20, 14, 16,
            10, 14, 18, 18, 14, 12, 17, 21, 25, 13, 3, 9, 2, -2, 5, -4, -4, -10, -4, -2,
            -13, -3, -3, 4, 0, -2, -2, -4, 2, -4, 1, 6, -4, -3, 0, 8, 11, 3, 13, 14,
            5, 7, 10, 6, 6, 0, -9, -5, -8, -11, -10, -11, -7, -6, -13, -10, -23, -25, -17, -17,
            -16, -25, -23, -23, -17, -13, -18, -9, -7, 0, 5, 5, 10, -4, -2, 13, 11, 15, 19, 18,
            18, 13, 15, 18, 20, 13, 14, 13, 19, 28, 17, 9, 11, 0, 0, 0, -3, -3, -12, -1,
            -7, -8, -10, -4, 0, -1, 0, -6, -1, 0, -7, 1, 3, -1, -1, -2, 9, 10, 6, 13,
            16, 6, 9, 11, 6, 12, 1, -5, -5, -8, -8, -12, -14, -4, -11, -9, -10, -22, -23, -25,
            -15, -21, -20, -25, -28, -16, -21, -15, -13, -10, -2, -4, 10, 13, -4, -1, 5, 10, 15, 17,
            19, 20, 17, 13, 21, 20, 19, 18, 10, 19, 28, 17, 19, 9, 4, 0, 0, 2, -6, -8,
            -5, -3, -8, -12, -6, -5, 0, 0, -8, 2, -2, -7, 0, 1, 2, -2, -1, 6, 8, 6,
            13, 15, 8, 10, 7, 9, 12, 5, 0, -4, -8, -5, -15, -12, -6, -13, -4, -13, -16, -26,
            -23, -20, -22, -15, -26, -26, -21, -22, -17, -20, -11, -7, -12, 9, 10, 1, 0, 3, 8, 14,
            16, 17, 22, 18, 16, 19, 19, 21, 22, 8, 23, 22, 23, 24, 14, 12, 0, 3, 1, -3,
            -8, -7, 0, -9, -10, -10, -10, 3, -4, -6, 1, -5, -7, -4, 1, 1, -2, -4, 6, 5,
            4, 14, 13, 13, 11, 7, 11, 13, 7, 6, -5, -1, -6, -14, -11, -13, -9, -8, -6, -17,
            -25, -22, -27, -20, -18, -25, -25, -28, -21, -21, -22, -10, -14, -15, 4, 11, 5, 2, 2, 4,
            12, 15, 18, 22, 17, 18, 18, 18, 27, 19, 15, 19, 19, 26, 23, 22, 14, 5, 4, 4,
            1, -10, -5, -2, -8, -5, -15, -10, -1, -5, -4, 0, -2, -9, -7, -3, 3, -5, -5, 5,
            1, 2, 10, 10, 13, 13, 6, 13, 9, 17, 6, -2, 2, -8, -8, -12, -11, -12, -9, -3,
            -17, -19, -24, -27, -18, -22, -18, -24, -29, -19, -28, -23, -12, -16, -19, -2, 8, 6, 4, 1,
            3, 9, 12, 20, 22, 17, 25, 12, 19, 26, 19, 21, 15, 21, 23, 25, 25, 20, 10, 2,
            8, 1, -7, -2, -8, -5, -6, -17, -12, -5, -6, -5, -1, -3, -6, -11, -3, 3, -5, -5,
            5, 1, 2, 10, 10,
        };
    }

    private static byte[] wave016() {
        return new byte[] {
            0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0,
            -1, 0, 0, 0, -1, 0, -1, 0, 0, 0, 0, 0, 0, 0, 1, 0, 0, 0, 1, 1,
            0, 1, 0, 1, 1, 1, 2, 2, -1, 0, 0, 0, 1, 0, 0, 0, 0, -2, -1, -1,
            -3, -3, 0, -1, -2, -1, -2, -1, 0, 0, -1, 0, -1, -1, 1, 4, 1, 1, 2, 1,
            2, 1, 1, 1, 3, 2, 3, 5, 2, -1, -1, 0, 0, 1, 0, -1, 0, -2, -2, -1,
            -2, -5, -3, 0, -1, -4, -2, -2, -1, 0, -2, -1, 0, -2, -3, 6, 3, 2, 2, 2,
            3, 1, 4, 1, 3, 4, 3, 5, 7, 0, -1, 0, 0, 1, 1, 0, -1, 1, -4, -4,
            -1, -4, -8, -2, 0, -5, -4, -4, -4, -2, -1, -3, -1, -2, -5, -2, 5, 5, 0, 5,
            2, 4, 4, 3, 4, 5, 6, 5, 9, 8, 0, -1, 0, 0, 2, 1, -3, 0, -1, -7,
            -4, -1, -11, -7, -2, -3, -5, -5, -5, -4, 0, -2, -3, -3, 0, -9, 2, 7, 2, 4,
            3, 5, 3, 7, 2, 5, 7, 8, 8, 11, 9, -1, 0, 0, 1, 1, -1, -2, 0, -5,
            -6, -3, -5, -11, -10, -2, -6, -3, -7, -5, -2, 0, -2, -4, 0, -6, -6, 3, 9, 2,
            5, 5, 3, 5, 5, 1, 5, 10, 5, 12, 14, 4, -2, 0, 2, 0, 5, -2, -2, 0,
            -5, -8, 0, -6, -14, -5, -3, -5, -4, -7, -7, 2, -4, -1, -7, -1, -9, -10, 9, 2,
            3, 3, 4, 2, 8, 3, 3, 10, 9, 9, 16, 16, 1, 1, 0, 0, 4, 4, -2, 0,
            1, -11, -6, 0, -10, -13, -2, -6, -4, -7, -8, -7, -2, -1, -11, -3, -8, -13, -7, 8,
            4, 0, 6, 2, 5, 8, 4, 6, 13, 10, 12, 20, 14, 5, -1, 2, 3, 6, 1, 2,
            -2, -2, -10, -6, 0, -16, -10, -2, -7, -3, -7, -14, 0, -5, -3, -9, -6, -9, -25, 0,
            5, 1, -1, 5, -2, 4, 10, 0, 12, 14, 12, 18, 28, 17, 4, 5, 8, 4, 10, 4,
            -1, 5, -4, -11, -5, -6, -21, -10, -10, -8, -6, -17, -10, -7, -1, -11, -8, -5, -17, -19,
            1, 8, 1, 6, 2, 2, 6, 7, 3, 17, 18, 8, 29, 26, 11, 6, 5, 2, 8, 6,
            2, -2, 2, -8, -14, -1, -13, -22, -11, -7, -12, -4, -17, -12, -2, -6, -7, -7, -3, -20,
            -13, 3, 9, 1, 8, 5, 2, 11, 3, 8, 16, 14, 13, 28, 21, 9, 5, 4, 5, 5,
            4, -1, 0, 0, -12, -11, 0, -21, -15, -9, -14, -2, -13, -10, -11, 0, -6, -11, 0, -10,
            -17, -8, 8, 4, 2, 8, 3, 3, 13, 2, 6, 22, 8, 17, 28, 17, 4, 7, 2, 6,
            6, 0, 0, 0, -2, -13, -5, -6, -17, -16, -5, -13, -5, -11, -14, 0, -4, -6, -9, -1,
            -14, -16, -3, 6, 2, 3, 7, 0, 10, 7, -1, 15, 17, 5, 26, 27, 10, 10, 4, 5,
            3, 5, 1, -1, 2, -4, -15, 0, -9, -21, -7, -13, -7, -10, -12, -11, -3, 0, -10, -5,
            -7, -13, -16, 0, 5, 1, 4, 3, 6, 7, 7, 2, 17, 11, 10, 28, 24, 8, 11, 3,
            4, 6, 0, 0, -1, 3, -11, -5, -4, -13, -17, -9, -8, -10, -6, -14, -9, 0, -2, -11,
            -2, -10, -18, -12, 1, 5, -2, 7, 2, 4, 11, 3, 7, 18, 8, 13, 31, 18, 13, 9,
            4, 7, 4, 0, 1, -1, 0, -9, -8, -1, -20, -11, -12, -10, -6, -11, -12, -10, 2, -9,
            -7, -2, -13, -17, -6, 0, 2, 6, 4, 5, 7, 9, 0, 13, 16, 7, 20, 29, 15, 11,
            8, 4, 6, 5, 1, -5, 6, -6, -9, -4, -8, -16, -17, -6, -11, -6, -12, -14, -4, 0,
            -8, -4, -4, -13, -13, -9, 3, 2, 1, 4, 5, 7, 6, 1, 14, 14, 4, 27, 24, 13,
            13, 4, 6, 8, 3, 0, 1, 2, -6, -11, 1, -13, -16, -12, -9, -8, -10, -9, -18, 0,
            -3, -9, -3, -5, -13, -16, -1, 0, 0, 2, 4, 4, 9, 1, 4, 15, 9, 11, 26, 23,
            15, 11, 6, 10, 5, 5, -2, 4, 1, -11, -3, -5, -11, -16, -12, -11, -9, -10, -14, -12,
            1, -7, -11, 1, -12, -16, -10, -3, 1, 1, 3, 3, 5, 7, 0, 6, 17, 6, 15, 29,
            21, 13, 13, 6, 6, 11, 1, 3, 5, 1, -10, -3, -5, -15, -15, -13, -8, -13, -10, -18,
            -9, -2, -9, -7, -4, -10, -17, -8, -4, 2, 1, 4, 4, 9, 5, 0, 15, 12, 6, 23,
            26, 20, 18, 7, 9, 6, 9, 0, 2, 10, -8, -5, -4, -8, -16, -17, -9, -12, -11, -12,
            -21, -8, -1, -12, -5, -2, -14, -14, -6, -2, 1, 2, 3, 7, 7, 4, 5, 14, 10, 10,
            22, 26, 19, 14, 10, 8, 12, 3, 0, 5, 4, -7, -4, -3, -13, -14, -17, -10, -13, -8,
            -17, -19, 0, -8, -11, -1, -5, -17, -10, -6, 0, 0, 5, 3, 6, 10, 0, 8, 14, 5,
            12, 25, 23, 21, 11, 11, 10, 9, 6, -3, 9, 0, -6, -2, -6, -11, -18, -16, -12, -11,
            -13, -17, -14, -3, -9, -10, 0, -10, -16, -7, -5, 0, 4, 2, 5, 11, 4, 0, 14, 9,
            7, 16, 22, 24, 14, 13, 7, 10, 11, 0, 2, 7, -2, -5, 0, -6, -12, -19, -11, -14,
            -10, -10, -21, -8, -5, -10, -6, 0, -13, -14, -9, -3, 0, 0, 3, 5, 9, 2, 4, 12,
            9, 7, 18, 21, 25, 16, 9, 12, 10, 12, -2, 7, 7, -6, -1, -3, -8, -13, -14, -14,
            -13, -10, -17, -19, -7, -7, -12, -3, -3, -15, -15, -5, -5, -1, 4, 0, 9, 11, 0, 9,
            12, 8, 11, 16, 29, 20, 15, 11, 9, 14, 4, 1, 7, 2, -5, -2, -6, -7, -15, -16,
            -11, -12, -11, -19, -15, -6, -10, -11, 1, -8, -16, -11, -8, -2, 1, 0, 1, 12, 5, 1,
            11, 13, 6, 12, 20, 25, 21, 13, 13, 10, 14, 1, 0, 9, -1, -4, -5, -4, -11, -16,
            -14, -14, -9, -14, -19, -12, -7, -11, -7, 0, -6, -17, -11, -4, -4, 1, 0, 2, 13, 2,
            3, 14, 6, 10, 12, 21, 27, 17, 15, 10, 16, 11, -1, 5, 7, -4, -2, -3, -6, -11,
            -16, -14, -14, -9, -16, -18, -10, -6, -13, -4, 1, -11, -16, -6, -6, -3, 4, -2, 8, 9,
            1, 5, 11, 8, 7, 14, 23, 26, 16, 13, 12, 14, 8, 0, 8, 2, -1, -4, -3, -5,
            -13, -14, -16, -10, -10, -19, -16, -6, -13, -10, 0, -2, -11, -14, -6, -6, 0, 1, -3, 11,
            8, -3, 11, 9, 6, 8, 13, 28, 21, 17, 11, 12, 16, 5, 2, 8, 3, -3, -4, -2,
            -7, -12, -15, -16, -7, -14, -17, -13, -8, -11, -9, 0, -3, -15, -12, -8, -7, 1, -5, 0,
            11, 2, 1, 9, 9, 5, 9, 17, 27, 24, 16, 11, 17, 17, 1, 6, 6, 1, -3, -3,
            -1, -11, -12, -17, -15, -7, -14, -21, -9, -8, -13, -4, 0, -6, -16, -10, -7, -4, 0, -5,
            1, 11, 0, 2, 11, 6, 9, 8, 21, 28, 22, 14, 13, 19, 12, 4, 6, 6, 0, -4,
            -1, -5, -11, -13, -20, -10, -9, -20, -16, -8, -13, -11, -3, 0, -9, -14, -7, -9, 0, -2,
            -6, 9, 7, 0, 4, 10, 9, 5, 11, 23, 25, 21, 13, 13, 20, 7, 5, 7, 4, 0,
            -4, 0, -7, -12, -17, -16, -9, -11, -19, -14, -9, -15, -10, -2, -1, -9, -12, -9, -4, 0,
            -4, -3, 9, 5, -2, 9, 9, 9, 7, 12, 22, 25, 19, 10, 18, 17, 6, 6, 6, 4,
            -4, -2, 0, -10, -10, -18, -17, -7, -14, -21, -11, -11, -13, -9, -2, -1, -13, -9, -9, -3,
            1, -8, 1, 9, 2, 3, 8, 11, 8, 7, 14, 23, 24, 16, 11, 21, 14, 5, 7, 6,
            1, -5, -1, -4, -7, -13, -20, -13, -7, -18, -19, -8, -12, -13, -6, 0, -6, -10, -11, -9,
            -1, -1, -7, 1, 9, 1, 3, 8, 11, 8, 7, 14, 23, 24,
        };
    }

    private static byte[] wave017() {
        return new byte[] {
            0, 0, 0, 0, 0, 0, -1, -1, 0, 0, 0, -1, 0, 0, -1, -3, 3, 3, 2, 6,
            0, -3, -5, 0, 1, 3, 2, 0, 3, -2, -4, -3, -9, -3, 9, 5, -2, 0, 3, 1,
            7, 4, -3, -6, -7, 3, 7, -1, -6, 2, 4, -2, 0, -7, -11, 3, 8, 0, -3, 3,
            3, 3, 8, 0, -4, -7, -1, 8, 2, -6, -4, 4, -2, -4, -1, -10, 0, 11, 2, -3,
            2, 6, 0, 6, 5, 0, -3, -9, 1, 3, -8, -7, 6, 6, -3, 1, -5, -12, 1, 3,
            0, 1, 7, 6, 4, 9, 2, -5, -14, -6, 7, -1, -5, 0, 4, -1, 2, 7, -10, -10,
            1, 0, 0, 2, 9, 6, 5, 8, 2, -8, -19, 1, 8, -3, -3, 1, 0, -2, 8, -1,
            -13, -1, 0, -2, 3, 9, 8, 3, 7, 4, -2, -17, -10, 11, 3, -5, -1, 1, -5, 1,
            6, -9, -5, 2, -1, -1, 2, 8, 3, 3, 7, 5, -7, -19, 2, 9, -2, -5, 2, 0,
            -6, 4, -1, -9, 0, 2, -1, 0, 5, 4, 1, 7, 6, 2, -13, -7, 9, 1, -7, -4,
            2, -4, 2, 6, -6, -6, 0, -2, -2, 2, 8, 5, 8, 7, 4, -7, -19, 0, 7, 0,
            -6, 1, 0, -3, 4, -1, -9, -1, 1, -2, -1, 5, 6, 5, 7, 5, 3, -15, -11, 5,
            4, -5, -4, 4, -2, 1, 2, -7, -6, 1, 0, -2, 1, 7, 4, 6, 5, 7, -4, -18,
            -1, 7, 1, -7, 0, 0, -2, 3, -1, -6, 0, 0, -3, -2, 5, 6, 5, 7, 7, 6,
            -14, -10, 2, 3, -5, -4, 3, -1, 0, 1, -4, -2, 0, -2, -5, 0, 7, 4, 8, 5,
            9, -3, -14, -2, 3, 0, -7, 0, 0, -1, 1, -1, -4, 0, 0, -3, -5, 5, 6, 7,
            6, 7, 7, -12, -9, 1, 4, -5, -4, 3, 0, 0, 0, -4, -1, 3, -3, -9, -1, 3,
            6, 11, 7, 10, -3, -15, -6, 4, -3, -6, 6, 5, 6, 3, -12, -10, 1, 1, -6, -7,
            1, 2, 12, 10, 14, 3, -16, -6, 6, 1, -10, -2, 3, 6, 9, -4, -14, -3, 2, -3,
            -10, -1, 0, 7, 13, 9, 12, -9, -12, 0, 7, -5, -6, 4, 3, 9, 0, -15, -7, 1,
            -1, -9, -6, 0, 1, 12, 7, 16, 6, -9, 0, 5, -3, -15, -2, 1, 5, 12, -3, -8,
            -3, -3, -5, -15, -4, -1, 10, 15, 15, 16, -7, -7, 0, 3, -5, -8, -4, -5, 10, 10,
            -6, -4, -3, 0, -12, -14, 0, 0, 12, 11, 26, 6, -11, -3, 2, 1, -9, -5, -6, 2,
            14, -2, -6, 0, -3, -6, -18, -3, -2, 7, 12, 20, 20, -9, -7, 0, 4, -5, -5, -3,
            -4, 10, 4, -9, 0, -3, 0, -12, -12, 0, 0, 9, 10, 26, 4, -9, -3, 3, 0, -7,
            -1, -2, 2, 9, -5, -7, -2, -2, -1, -14, -3, -3, 7, 6, 16, 16, -4, -3, 1, 7,
            -5, -6, -6, -3, 8, 4, -8, -1, -3, 2, -11, -13, -7, 1, 10, 9, 25, 6, -4, -4,
            5, 1, -7, -5, -4, 3, 11, -5, -7, -3, 1, 0, -16, -8, -5, 8, 3, 19, 18, 0,
            -4, 0, 7, -5, -8, -5, -1, 10, 4, -9, -3, -3, 3, -12, -12, -9, 2, 5, 7, 24,
            6, -2, -3, 7, 3, -7, -7, -3, 4, 9, -6, -4, -2, 1, -2, -14, -11, -7, 7, 2,
            19, 16, 3, -2, 1, 7, -3, -9, -5, 0, 10, 1, -7, -3, -2, 4, -10, -12, -15, 4,
            4, 8, 20, 7, 0, -3, 7, 4, -6, -8, -3, 5, 8, -6, -5, -6, 5, -2, -12, -16,
            -8, 7, 0, 19, 14, 5, -2, 2, 7, -2, -9, -7, 0, 13, 1, -6, -6, 0, 3, -10,
            -12, -17, 5, 0, 9, 19, 9, 1, -1, 8, 3, -8, -10, -5, 9, 9, -4, -3, -6, 4,
            -6, -9, -19, -7, 6, 1, 18, 12, 6, -1, 3, 8, -2, -10, -8, 1, 14, 0, -2, -7,
            0, 0, -7, -13, -21, 4, 0, 10, 16, 9, 2, 0, 9, 5, -6, -10, -7, 10, 8, -1,
            -3, -7, 6, -3, -6, -25, -9, 4, 1, 16, 11, 7, 1, 6, 9, -1, -10, -13, 0, 15,
            1, 0, -10, 2, 2, -4, -16, -24, 3, -1, 10, 15, 10, 3, 2, 9, 6, -5, -13, -11,
            12, 8, 0, -5, -6, 7, -3, -4, -28, -9, 0, 2, 15, 11, 7, 1, 7, 10, 0, -9,
            -17, 1, 15, 1, 1, -10, 3, 0, 0, -15, -24, 0, -1, 11, 11, 9, 2, 4, 10, 7,
            -3, -14, -13, 13, 5, 4, -5, -6, 5, 0, -1, -28, -10, -1, 3, 11, 9, 5, 2, 7,
            11, 2, -7, -19, 0, 13, 5, 4, -12, 3, 1, 4, -18, -23, -2, -1, 9, 10, 9, 2,
            3, 11, 8, 0, -13, -15, 14, 7, 7, -9, -6, 3, 2, -1, -26, -10, -4, 4, 10, 9,
            4, 1, 7, 12, 5, -4, -22, 1, 13, 6, 2, -12, 1, 0, 7, -16, -22, -8, -2, 9,
            10, 7, 2, 3, 11, 9, 2, -16, -15, 14, 7, 9, -7, -5, -2, 5, 0, -25, -13, -6,
            5, 9, 8, 4, 2, 8, 13, 6, -3, -24, 0, 9, 9, 3, -10, -1, 0, 10, -17, -22,
            -11, -1, 9, 10, 6, 2, 4, 12, 9, 5, -17, -18, 9, 9, 13, -7, -5, -3, 8, -3,
            -25, -16, -8, 5, 11, 10, 4, 2, 8, 11, 9, -2, -27, 0, 9, 13, 1, -8, -5, 0,
            11, -15, -20, -16, -2, 9, 11, 7, 2, 3, 12, 10, 9, -20, -18, 7, 9, 11, -5, -5,
            -7, 11, 0, -18, -19, -12, 4, 11, 9, 3, 0, 10, 13, 12, -1, -26, -3, 3, 15, 3,
            -5, -9, 2, 13, -12, -19, -18, -4, 8, 11, 6, 0, 3, 13, 11, 12, -18, -17, -1, 10,
            13, -3, -6, -8, 14, 0, -16, -20, -14, 2, 11, 9, 3, 0, 9, 11, 16, 0, -25, -8,
            2, 17, 2, -2, -11, 4, 12, -9, -17, -21, -7, 7, 10, 5, 0, 3, 12, 15, 16, -19,
            -17, -5, 11, 12, 0, -6, -10, 15, 2, -12, -21, -18, 0, 10, 8, 3, -2, 9, 12, 22,
            0, -21, -10, -1, 16, 4, -1, -16, 4, 14, -4, -16, -23, -11, 5, 9, 6, -1, 4, 11,
            17, 18, -15, -16, -12, 10, 12, 4, -10, -10, 15, 3, -10, -21, -20, -2, 9, 9, 3, -1,
            8, 9, 26, 3, -17, -16, -2, 16, 6, 0, -17, 4, 11, -3, -14, -23, -12, 5, 9, 7,
            -1, 3, 6, 20, 23, -11, -16, -15, 10, 9, 5, -9, -10, 12, 4, -6, -19, -22, -4, 8,
            10, 3, -1, 6, 10, 29, 3, -14, -18, -4, 12, 8, 2, -18, 1, 10, 0, -12, -23, -15,
            3, 11, 9, -2, 3, 3, 21, 21, -7, -15, -18, 7, 9, 9, -11, -11, 11, 7, -3, -18,
            -24, -7, 6, 11, 3, 0, 3, 9, 28, 5, -11, -22, -6, 11, 12, 2, -16, 2, 11, 2,
            -10, -23, -18, 0, 8, 9, -1, 2, 0, 23, 22, -2, -16, -19, 6, 9, 12, -9, -9, 9,
            8, -1, -17, -25, -9, 3, 11, 2, 0, 0, 9, 31, 8, -7, -22, -6, 7, 14, 5, -14,
            0, 10, 4, -8, -24, -20, -4, 7, 9, 0, 1, -1, 25, 21, 2, -14, -18, 1, 10, 16,
            -8, -10, 5, 8, 0, -15, -27, -13, 1, 12, 2, 2, -3, 8, 29, 12, -1, -22, -9, 4,
            17, 5, -14, -3, 7, 6, -5, -23, -21, -6, 8, 8, 1, 1, -6, 23, 23, 10, -14, -18,
            -2, 10, 15, -7, -11, 1, 7, 3, -12, -24, -14, 1, 12, 2, 2, -3, 8, 29, 12,
        };
    }

    private static byte[] wave018() {
        return new byte[] {
            0, 0, 0, 1, 2, 4, 5, 7, 9, 10, 11, 12, 12, 12, 11, 10, 8, 6, 3, 1,
            2, 6, 11, 17, 22, 26, 27, 28, 28, 28, 29, 30, 30, 31, 30, 28, 25, 21, 18, 17,
            17, 19, 20, 22, 23, 24, 23, 22, 19, 17, 14, 13, 12, 11, 11, 12, 12, 11, 10, 8,
            5, 2, 1, 2, 4, 7, 9, 11, 10, 8, 5, 2, 0, 0, 0, 0, 1, 0, -1, -4,
            -8, -11, -12, -10, -6, -2, 2, 6, 7, 6, 4, 1, -1, -3, -3, -2, -1, 0, 0, 0,
            -2, -4, -7, -9, -9, -8, -5, -1, 2, 5, 6, 5, 1, -2, -6, -10, -11, -11, -9, -6,
            -4, -2, -2, -3, -6, -7, -7, -5, -1, 1, 3, 3, 1, -3, -9, -14, -19, -21, -21, -19,
            -15, -11, -6, -3, -1, -1, -2, -3, -4, -5, -6, -6, -7, -8, -10, -13, -15, -16, -16, -15,
            -12, -9, -5, -2, 0, 2, 3, 2, 0, -1, -3, -5, -6, -6, -6, -6, -6, -5, -4, -3,
            -1, 0, 1, 4, 6, 9, 9, 8, 6, 3, 1, 0, -1, -1, -1, -1, -1, -1, -1, -1,
            -1, 0, 1, 3, 5, 6, 5, 4, 2, 0, 0, -1, -2, -3, -3, -3, -3, -3, -3, -3,
            -4, -4, -4, -3, -2, -1, -1, 0, 0, -1, -2, -4, -6, -9, -10, -10, -9, -8, -7, -6,
            -6, -6, -6, -7, -7, -7, -6, -4, -3, -3, -3, -5, -7, -9, -11, -12, -12, -11, -11, -9,
            -7, -6, -5, -4, -4, -5, -6, -6, -6, -6, -5, -4, -3, -3, -3, -5, -6, -8, -9, -8,
            -6, -2, 0, 2, 3, 0, -2, -6, -10, -11, -11, -9, -6, -4, -4, -4, -5, -7, -8, -9,
            -8, -5, -2, 0, 1, 1, 0, -1, -3, -5, -7, -9, -8, -6, -3, 1, 4, 4, 2, 0,
            -4, -7, -7, -4, -1, 3, 6, 8, 6, 3, -1, -4, -6, -5, -1, 2, 6, 9, 10, 9,
            8, 5, 3, 2, 2, 3, 5, 6, 6, 5, 3, 0, -1, -3, -5, -5, -4, -2, 0, 0,
            0, 0, -2, -4, -5, -5, -4, -3, -1, 0, 0, 1, 0, 0, -1, -4, -7, -10, -12, -14,
            -14, -12, -10, -9, -8, -9, -8, -10, 0, 0, 0, 1, 2, 4, 5, 7,
        };
    }

    private static byte[] wave019() {
        return new byte[] {
            0, 5, 8, 14, 31, 25, 22, 11, 10, 3, -5, 0, -1, -5, 1, -12, 1, -11, -13, -1,
            -17, 0, -6, 1, 6, -2, 4, -2, -4, -4, -8, -7, -8, -7, -6, -5, -1, -13, 0, -3,
            -6, 5, -2, 7, 3, -5, -1, 0, -14, 0, 5, 8, 14, 31, 25, 22, 11,
        };
    }

    private static byte[] wave020() {
        return new byte[] {
            -1, 10, 31, 30, 13, 6, -2, -5, -1, 2, -18, -15, 0, 2, -3, 1, -5, -11, -10, -8,
            -1, -13, -4, 6, 4, -1, 0, -18, -1, 10, 31, 30, 13, 6, -2, -5,
        };
    }

    private static byte[] wave021() {
        return new byte[] {
            0, 0, 0, 0, -3, -8, -8, 5, 28, 31, 31, 6, -23, -31, -30, -6, 15, 17, -3, -24,
            -31, -18, 3, 26, 29, 8, -20, -31, -25, -1, 20, 31, 29, 12, -12, -31, -28, -8, 18, 31,
            31, 12, -18, -31, -24, 0, 23, 31, 27, 3, -25, -31, -31, -8, 19, 31, 25, -1, -31, -31,
            -26, -1, 18, 24, 15, -2, -20, -26, -15, 6, 27, 31, 20, -3, -22, -23, -4, 17, 28, 24,
            13, -1, -11, -14, -4, 9, 20, 21, 7, -14, -29, -28, -8, 12, 20, 12, -2, -16, -22, -18,
            -6, 6, 12, 6, -7, -21, -25, -14, 5, 23, 24, 12, -2, -11, -11, -2, 10, 21, 22, 13,
            0, -10, -11, 0, 15, 25, 21, 5, -9, -17, -15, -7, 2, 9, 8, 0, -13, -21, -19, -7,
            6, 12, 3, -12, -22, -21, -10, 0, 8, 10, 6, -2, -9, -9, -1, 11, 22, 22, 10, -5,
            -13, -7, 5, 18, 22, 18, 8, -3, -9, -9, -1, 6, 13, 9, -2, -16, -22, -16, -2, 6,
            7, 0, -9, -17, -19, -14, -5, 2, 4, 0, -9, -17, -15, -2, 10, 17, 14, 5, -3, -7,
            -3, 4, 15, 20, 19, 11, 0, -6, -3, 6, 15, 16, 8, -2, -11, -13, -10, -3, 2, 4,
            1, -5, -14, -19, -15, -5, 3, 3, -3, -13, -16, -12, -4, 3, 7, 8, 4, 0, -3, -3,
            1, 11, 17, 16, 7, 0, -3, 1, 9, 16, 16, 11, 3, -3, -6, -5, 0, 5, 7, 1,
            -7, -14, -14, -9, -2, 1, 0, -6, -13, -17, -15, -9, -1, 3, 5, 0, -6, -9, -4, 3,
            10, 13, 9, 3, 0, 0, 2, 8, 14, 16, 14, 7, 0, -3, 0, 6, 10, 8, 0, -7,
            -11, -10, -6, -1, 0, 0, -4, -11, -17, -18, -12, -3, 0, 0, -6, -11, -12, -6, 3, 10,
            13, 9, 3, 0, 0, 2,
        };
    }

    private static byte[] wave022() {
        return new byte[] {
            0, 0, 0, 0, 0, 0, 0, 0, 0, 0, -1, 0, -1, -2, -1, -2, -2, 2, 9, 13,
            14, 10, 7, 2, 0, 2, -1, -15, -30, -31, -21, -11, -18, -18, -12, -2, 8, 11, 14, 23,
            17, 9, 9, 15, 23, 21, 11, 20, 26, 21, 8, -4, -3, 1, -10, -23, -25, -19, -9, -16,
            -26, -19, -3, 0, -12, -29, -22, -2, 5, -6, -13, -3, 11, 12, -1, -10, 9, 24, 20, 7,
            0, 18, 31, 27, 14, 12, 21, 31, 20, -3, -2, 3, 8, 2, -22, -18, -4, -5, -12, -30,
            -31, -6, -3, -17, -27, -29, -11, -4, -23, -30, -21, -7, 2, -8, -12, 2, 19, 22, 12, 3,
            13, 27, 27, 12, 8, 18, 28, 28, 14, 6, 18, 20, 15, 5, -6, 4, 11, -1, -9, -17,
            -16, -3, -15, -24, -21, -22, -12, -12, -29, -20, -13, -13, -7, -19, -15, 2, 0, 0, -1, -4,
            10, 12, 3, 7, 9, 17, 24, 14, 12, 17, 18, 18, 9, 3, 10, 14, 10, 3, 0, 2,
            7, 3, -6, -10, -5, -3, -7, -17, -23, -12, -8, -14, -18, -22, -14, -3, -12, -12, -8, -5,
            7, 3, -5, 6, 9, 13, 18, 5, 13, 25, 17, 20, 13, 6, 21, 11, 2, 5, -2, 6,
            8, -8, -5, -4, -8, 0, -15, -22, -11, -15, -13, -14, -23, -11, -4, -8, -7, -10, -6, 5,
            0, -2, 0, 2, 9, 9, 4, 7, 13, 17, 16, 13, 12, 15, 19, 13, 8, 8, 7, 9,
            4, -5, 0, 1, -2, -1, -12, -13, -5, -13, -14, -14, -21, -10, -11, -20, -12, -16, -14, -3,
            -15, -11, -2, -6, 3, 3, -2, 13, 13, 13, 22, 15, 20, 28, 18, 20, 17, 10, 17, 10,
            3, 6, 1, 2, 2, -7, -7, -6, -10, -11, -15, -17, -14, -13, -15, -16, -14, -12, -10, -9,
            -13, -10, -7, -9, -6, -6, -6, 2, 0, 1, 9, 7, 14, 19, 13, 20, 21, 16, 23, 16,
            12, 19, 11, 11, 12, 1, 6, 3, -7, -4, -11, -16, -10, -20, -21, -17, -23, -16, -14, -19,
            -11, -11, -12, -6, -9, -7, -1, -3, 0, 2, 3, 9, 11, 11, 14, 16, 17, 16, 14, 13,
            13, 13, 8, 6, 7, 5, 8, 5, 0, 2, -1, -5, -4, -12, -11, -7, -15, -11, -11, -16,
            -8, -12, -15, -8, -14, -11, -7, -14, -8, -4, -7, 0, 0, 0, 11, 9, 12, 17, 13, 19,
            21, 14, 18, 15, 13, 16, 10, 8, 9, 5, 4, 0, -5, -5, -7, -10, -13, -15, -15, -15,
            -15, -17, -17, -14, -14, -14, -13, -15, -10, -7, -8, -2, -2, 0, 8, 6, 9, 15, 13, 19,
            20, 14, 20, 18, 15, 18, 11, 11, 14, 7, 8, 6, -1, 2, -2, -9, -8, -14, -14, -11,
            -18, -16, -15, -17, -12, -14, -16, -11, -12, -11, -8, -11, -6, -2, -2, 0, 2, 5, 9, 11,
            11, 13, 16, 17, 17, 17, 15, 16, 17, 13, 13, 11, 8, 10, 5, 0, 0, -5, -6, -7,
            -15, -14, -13, -17, -13, -17, -19, -13, -16, -16, -14, -17, -11, -7, -11, -4, -2, -1, 6, 4,
            6, 12, 11, 15, 17, 13, 18, 19, 16, 17, 13, 13, 15, 10, 8, 6, 2, 2, 0, -5,
            -7, -9, -10, -11, -13, -15, -14, -13, -14, -15, -15, -15, -13, -12, -13, -9, -8, -5, 0, -1,
            0, 6, 6, 10, 11, 10, 17, 17, 16, 19, 15, 16, 18, 12, 12, 11, 6, 8, 3, -1,
            0, -4, -7, -7, -13, -12, -11, -14, -12, -14, -16, -12, -14, -14, -12, -13, -10, -7, -8, -5,
            -2, 0, 2, 3, 4, 8, 10, 12, 14, 14, 16, 18, 17, 15, 15, 14, 12, 11, 8, 4,
            4, 1, -1, -3, -7, -8, -8, -12, -12, -14, -15, -12, -15, -15, -13, -15, -12, -10, -12, -8,
            -6, -5, 0, -1, 0, 5, 4, 7, 10, 10, 15, 16, 16, 18, 17, 16, 17, 13, 11, 10,
            7, 6, 3, 0, 0, -3, -5, -7, -10, -11, -12, -13, -14, -15, -15, -14, -14, -14, -14, -11,
            -10, -8, -6, -5, -3, 0, 0, 2, 5, 7, 11, 13, 13, 17, 17, 18, 19, 16, 16, 15,
            12, 11, 8, 4, 5, 1, -1, -2, -6, -7, -8, -13, -13, -14, -16, -14, -15, -16, -14, -15,
            -13, -11, -11, -8, -6, -5, -2, -2, 0, 3, 4, 7, 9, 11, 14, 16, 17, 18, 18, 17,
            16, 14, 12, 10, 9, 7, 4, 2, 0, -1, -3, -7, -9, -11, -14, -14, -15, -16, -15, -16,
            -14, -13, -14, -11, -10, -9, -6, -6, -4, 0, 0, 1, 5, 6, 10, 12, 13, 16, 17, 17,
            18, 16, 15, 14, 12, 10, 9, 6, 5, 2, 0, -1, -5, -7, -8, -11, -13, -14, -15, -15,
            -15, -15, -14, -13, -12, -11, -10, -9, -7, -5, -4, -2, 1, 5, 6, 10, 12, 13, 16, 17,
        };
    }

    private static byte[] wave023() {
        return new byte[] {
            0, 0, 0, 0, -1, -6, -13, -13, 1, 22, 31, 31, 31, 15, -9, -30, -31, -30, -17, -5,
            1, 4, 2, 3, 6, 8, 2, -5, -12, -15, -10, 2, 16, 23, 19, 6, -9, -21, -25, -22,
            -12, -1, 7, 11, 13, 12, 5, -4, -10, -5, 6, 17, 20, 14, 6, -2, -9, -14, -14, -11,
            -6, -4, -6, -9, -9, -5, 0, 5, 10, 15, 18, 19, 16, 10, 4, -1, -6, -8, -10, -13,
            -15, -16, -15, -13, -8, -2, 3, 6, 9, 11, 14, 18, 19, 17, 11, 5, 0, -3, -7, -11,
            -13, -14, -14, -13, -11, -9, -6, -1, 3, 8, 12, 15, 16, 17, 15, 11, 6, 2, -1, -6,
            -10, -13, -15, -15, -14, -12, -9, -5, 3, 8, 12, 15, 16, 17, 15, 11,
        };
    }

    private static byte[] wave024() {
        return new byte[] {
            0, 8, 1, -14, -1, 14, 13, 12, 6, 10, 22, -2, -30, 26, -19, -12, -1, 17, 25, 11,
            1, 17, 7, 0, 5, 9, 12, 0, -22, -31, -22, -6, 2, 12, 15, 13, 8, 13, 11, -1,
            0, 6, 6, -2, -14, -20, -14, 3, 4, 0, 4, 6, 4, 4, 11, 10, 9, 10, 3, -1,
            -5, -11, -19, -20, -10, 5, 7, 4, 8, 14, 15, 8, -1, 1, 2, -3, -8, -6, -6, -11,
            -9, 1, 9, 5, 2, 3, 8, 11, 9, 5, 3, 0, -5, -9, -11, -14, -13, -6, 7, 10,
            10, 14, 6, 2, 3, 1, 0, 0, -2, -4, -2, -2, -8, -8, -4, -1, -4, 2, 6, 2,
            4, 4, 6, 10, 6, -1, -7, -6, -10, -13, -10, 0, 6, 7, 9, 10, 8, 4, -2, 0,
            2, -1, -5, -6, -5, -7, -6, -2, 0, 1, 6, 9, 5, 3, 2, 1, 2, -2, -2, -1,
            -6, -9, -5, 0, 5, 3, 1, 4, 8, 6, 0, -2, -1, 0, 0, 0, 0, 0, -2, -4,
            -2, 0, 1, 0, -1, 2, 5, 3, 0, 0, 0, 0, -2, -5, -5, -2, 0, 1, 2, 2,
            3, 3, 2, 0, 0, 0, -2, -2, -2, -1, -1, -1, 0, 2, 3, 1, -1, -1, 2, 2,
            0, 0, 0, 1, 0, -2, -2, -2, -2, -4, -2, 0, 1, 0, 0, 3, 7, 6, 3, 1,
            2, 1, -1, -5, -7, -7, -6, -5, -4, 0, 6, 8, 7, 7, 8, 6, 2, -2, -3, -2,
            -5, -11, -11, -7, -2, -2, -1, 1, 7, 10, 10, 6, 3, 2, 2, 0, -6, -10, -10, -8,
            -7, -5, -1, 1, 7, 10, 10, 6, 3, 2,
        };
    }

    private static byte[] wave025() {
        return new byte[] {
            -1, 4, 6, 4, 1, 0, 2, 8, 15, 22, 24, 23, 19, 15, 12, 11, 14, 18, 22, 23,
            20, 13, 8, 8, 13, 21, 28, 29, 25, 20, 15, 12, 13, 18, 20, 19, 15, 8, 0, -4,
            -5, -4, -1, 1, 2, 0, -5, -11, -14, -12, -6, 0, 1, -2, -11, -19, -24, -24, -20, -16,
            -15, -18, -23, -28, -31, -30, -25, -18, -13, -10, -10, -13, -16, -18, -16, -12, -6, 0, -1, -7,
            -14, -18, -16, -1, 4, 6, 4, 1, 0, 2, 8,
        };
    }

    private static byte[] wave026() {
        return new byte[] {
            0, 9, 14, 15, 14, 12, 10, 7, 7, 11, 19, 27, 31, 31, 26, 21, 14, 6, 0, -1,
            0, 5, 8, 7, 2, -4, -11, -19, -26, -30, -28, -22, -15, -11, -10, -12, -15, -18, -21, -23,
            -19, 0, 9, 14, 15, 14, 12, 10, 7,
        };
    }

    private static byte[] wave027() {
        return new byte[] {
            0, 10, 14, 14, 13, 14, 20, 27, 31, 28, 21, 12, 5, 4, 4, 2, -3, -13, -23, -28,
            -27, -22, -18, -17, -19, -22, -19, 0, 10, 14, 14, 13, 14, 20, 27,
        };
    }

    private static byte[] wave028() {
        return new byte[] {
            0, 14, 13, 20, 31, 21, 5, 4, -3, -23, -27, -18, -20, 0, 14, 13, 20, 31, 21, 5,
            4,
        };
    }

    private static byte[] wave029() {
        return new byte[] {
            0, 13, 31, 5, -3, -27, 0, 13, 31, 5, -3, -27, 0, 13,
        };
    }

    private static byte[] wave030() {
        return new byte[] {
            0, -1, -1, 0, 0, 3, 5, 7, 8, 6, -1, -14, -27, -31, -22, -5, 10, 18, 19, 13,
            5, -1, -5, -7, -6, -3, 0, 2, 4, 7, 10, 8, 0, -10, -15, -10, 1, 15, 23, 22,
            13, 0, -11, -19, -22, -19, -12, -5, 0, 2, 5, 10, 11, 6, -3, -10, -11, -4, 7, 17,
            19, 12, 1, -8, -15, -17, -11, 0, 9, 14, 14, 13, 12, 9, 2, -7, -18, -23, -20, -9,
            3, 9, 9, 3, -5, -12, -14, -9, 1, 12, 17, 16, 11, 6, 2, -1, -6, -13, -17, -13,
            -2, 11, 20, 22, 16, 6, -6, -15, -16, -9, 0, 5, 5, 0, -5, -8, -9, -9, -10, -11,
            -7, 2, 13, 21, 23, 19, 8, -5, -17, -20, -14, -2, 8, 13, 12, 6, 1, 0, 0, -2,
            -5, -5, -1, 3, 7, 8, 5, -3, -14, -23, -26, -19, -5, 10, 20, 21, 15, 7, 2, 0,
            -3, -5, -5, -3, 0, 5, 9, 9, 5, -1, -10, -15, -12, -2, 10, 20, 19, 10, -1, -11,
            -17, -19, -17, -13, -7, -1, 5, 11, 14, 12, 7, 0, -7, -10, -4, 6, 16, 18, 12, 0,
            -9, -15, -14, -10, -3, 2, 8, 12, 13, 11, 7, 0, -8, -18, -23, -20, -9, 3, 11, 12,
            5, -3, -8, -8, -3, 2, 9, 14, 15, 13, 9, 3, -1, -7, -14, -18, -15, -5, 7, 18,
            21, 14, 2, -8, -13, -14, -10, -4, 1, 3, 2, -1, -3, -5, -6, -8, -8, -5, 2, 13,
            23, 26, 20, 6, -6, -15, -17, -14, -5, 3, 9, 9, 6, 2, 0, -2, -4, -6, -8, -6,
            0, 7, 11, 7, -2, -13, -20, -21, -15, -3, 10, 19, 21, 18, 11, 4, 0, -2, -5, -7,
            -7, -2, 4, 10, 9, 3, -5, -12, -16, -12, -3, 7, 15, 16, 10, 0, -9, -15, -16, -14,
            -12, -8, -1, 8, 16, 19, 16, 8, -1, -7, -8, -3, 4, 12, 15, 10, 0, -9, -15, -15,
            -11, -6, -2, 3, 9, 13, 14, 9, 0, -10, -19, -21, -17, -7, 3, 12, 14, 9, 0, -5,
            -5, -1, 3, 7, 10, 12, 12, 11, 6, -2, -12, -18, -20, -17, -7, 5, 16, 19, 13, 2,
            -7, -13, -12, -8, -3, 0, 1, 2, 4, 3, 0, -5, -7, -7, -4, 3, 14, 23, 26, 19,
            6, -8, -18, -19, -14, -7, -1, 2, 5, 6, 5, 1, -2, -6, -9, -9, -6, 1, 9, 13,
            10, 0, -11, -20, -19, -10, 0, 10, 16, 19, 19, 14, 7, 0, -5, -10, -12, -11, -5, 1,
            8, 10, 4, -7, -16, -18, -11, -1, 7, 13, 14, 10, 3, -4, -10, -14, -14, -12, -7, 0,
            9, 18, 24, 20, 9, -3, -10, -9, -3, 3, 9, 9, 5, -1, -8, -14, -16, -13, -9, -3,
            1, 7, 14, 18, 14, 3, -10, -20, -21, -14, -3, 7, 13, 13, 10, 4, -1, -3, -1, 2,
            5, 6, 7, 9, 11, 7, -2, -14, -24, -26, -19, -6, 6, 15, 17, 13, 5, -4, -11, -11,
            -6, -2, 0, 0, 3, 7, 8, 5, -1, -9, -11, -6, 4, 16, 23, 24, 17, 4, -10, -20,
            -22, -16, -9, -4, 0, 1, 5, 8, 7, 1, -6, -12, -11, -4, 5, 12, 16, 13, 2, -10,
            -18, -18, -10, 1, 11, 16, 17, 15, 14, 11, 2, -7, -16, -18, -15, -8, 0, 8, 9, 3,
            -6, -16, -18, -11, 0, 12, 16, 14, 9, 5, 1, -4, -11, -15, -14, -9, 0, 10, 20, 25,
            20, 9, -5, -14, -15, -6, 4, 8, 6, 0, -4, -8, -12, -14, -14, -11, -6, 1, 10, 18,
            21, 18, 7, -7, -20, -24, -14, 0, 11, 14, 12, 8, 3, 0, -1, -1, 0, 0, 3, 5,
            7,
        };
    }

    private static byte[] wave031() {
        return new byte[] {
            0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0,
            0, 0, 4, 2, 3, 5, 2, 7, 7, 6, 3, 9, 11, 7, 3, 4, -3, -1, -6, -9,
            -11, -14, -18, -20, -17, -20, -23, -17, -14, -15, -10, -10, -16, -18, -19, -21, -14, -10, -5, -9,
            -5, -1, 0, 0, 1, -1, 3, 5, 4, 5, 8, 12, 14, 11, 12, 9, 10, 9, 10, 11,
            9, 7, 9, 12, 14, 14, 14, 14, 9, 6, 6, 9, 16, 18, 17, 16, 15, 12, 9, 9,
            7, 8, 6, 7, 8, 6, 4, 8, 13, 11, 11, 5, 5, 3, 1, 0, 0, 0, -4, -5,
            -4, 0, -2, -1, -6, -6, -6, -6, -4, -7, -10, -13, -15, -16, -13, -11, -13, -17, -18, -20,
            -18, -15, -18, -17, -19, -15, -12, -12, -15, -13, -11, -14, -11, -8, -4, -4, -9, -7, -7, -8,
            -7, -6, -1, -4, -5, -2, 0, 0, -2, -9, -5, -7, -6, -5, -1, 2, 1, 1, 1, 4,
            5, 6, 1, 2, 6, 8, 10, 12, 11, 12, 15, 19, 22, 23, 24, 27, 27, 21, 17, 24,
            26, 30, 25, 16, 16, 16, 15, 11, 3, 0, -4, -9, -15, -15, -13, -12, -10, -12, -20, -22,
            -24, -25, -27, -28, -23, -18, -15, -16, -13, -9, -6, -5, -9, -8, -12, -13, -7, 0, 0, -1,
            -3, -3, -6, -9, -7, -5, -1, -7, -8, -6, -2, 4, 7, 6, 2, 2, 1, 1, 8, 9,
            10, 15, 16, 14, 13, 12, 16, 16, 14, 11, 12, 12, 14, 17, 18, 20, 21, 17, 18, 19,
            21, 17, 18, 19, 19, 21, 20, 27, 24, 21, 20, 22, 21, 20, 16, 16, 14, 8, 6, 5,
            5, -1, -2, -6, -10, -12, -15, -17, -19, -18, -18, -15, -13, -14, -15, -17, -14, -15, -12, -9,
            -10, -11, -9, -11, -9, -11, -14, -16, -15, -13, -16, -17, -16, -18, -16, -22, -22, -19, -22, -22,
            -20, -21, -21, -13, -8, -9, -13, -15, -14, -10, -10, -12, -10, -10, -5, -7, -11, -9, 0, 5,
            5, 3, 4, 8, 10, 11, 15, 19, 22, 23, 23, 23, 23, 26, 24, 18, 12, 5, 3, 2,
            0, 1, 0, -2, -4, -7, -12, -15, -16, -14, -12, -15, -20, -14, -8, -3, 0, 1, -1, -1,
            -2, -4, -2, 1, 3, 4, 2, -1, -1, -1, 2, 1, -1, -4, -1, 0, 0, 2, 5, 6,
            9, 6, 3, 1, 2, 8, 10, 12, 12, 13, 11, 12, 14, 16, 11, 9, 9, 9, 9, 11,
            11, 10, 7, 7, 10, 10, 8, 9, 6, 6, 4, 12, 15, 14, 15, 14, 15, 20, 21, 22,
            21, 19, 16, 13, 17, 14, 12, 11, 3, 2, 1, 0, -3, -9, -16, -17, -15, -12, -10, -9,
            -14, -13, -10, -11, -10, -8, -8, -8, -6, -4, -2, -2, -3, -3, -8, -13, -10, -5, -5, -7,
            -13, -13, -11, -9, -12, -17, -18, -16, -13, -13, -12, -6, -4, -9, -12, -14, -9, -5, -4, -8,
            -11, -12, -12, -8, -7, -6, -3, -3, -4, -3, -3, 0, 0, 3, 6, 10, 7, 10, 15, 15,
            13, 14, 12, 8, 1, -4, -7, -5, -2, -5, -8, -15, -17, -17, -17, -18, -22, -26, -27, -28,
            -24, -19, -11, -6, -6, -11, -14, -12, -7, -4, -4, -4, -5, -4, -1, -2, -2, 0, -1, -3,
            -6, -5, -3, -3, 2, 7, 9, 8, 5, 8, 8, 8, 12, 14, 15, 15, 18, 22, 23, 25,
            23, 19, 20, 18, 20, 23, 21, 18, 17, 17, 17, 19, 18, 16, 14, 11, 11, 15, 16, 17,
            17, 15, 14, 18, 21, 22, 23, 21, 18, 18, 18, 19, 16, 11, 11, 9, 7, 5, 2, -2,
            -7, -8, -11, -14, -13, -11, -10, -11, -15, -16, -12, -10, -11, -13, -13, -10, -4, -5, -8, -11,
            -9, -8, -10, -14, -14, -11, -12, -14, -15, -16, -15, -15, -19, -21, -22, -18, -13, -11, -12, -12,
            -13, -14, -11, -6, -5, -4, -5, -6, -7, -8, -6, -2, -1, -2, -4, -2, 0, 1, 1, 2,
            5, 8, 9, 9, 11, 13, 18, 22, 21, 17, 9, 4, 4, 1, 0, -2, -4, -6, -12, -12,
            -13, -14, -13, -19, -27, -31, -30, -23, -18, -15, -13, -13, -14, -14, -11, -10, -10, -8, -7, -10,
            -11, -8, -6, -3, -3, -7, -10, -13, -15, -11, -7, -5, -5, -4, -4, -2, 0, 0, 0, 0,
            0, 2, 7, 10, 14, 14, 13, 14, 15, 18, 18, 18, 18, 17, 16, 17, 19, 19, 17, 19,
            17, 14, 15, 18, 18, 16, 16, 16, 19, 20, 21, 21, 22, 24, 27, 29, 27, 23, 21, 20,
            22, 21, 18, 17, 14, 12, 7, 1, 1, 1, 0, -4, -8, -6, -2, -1, -6, -9, -9, -8,
            -5, -3, -4, -4, -2, -1, -3, -4, -2, -3, -7, -11, -11, -10, -7, -7, -10, -13, -19, -21,
            -19, -17, -16, -18, -17, -16, -17, -17, -17, -13, -10, -12, -10, -10, -8, -8, -11, -10, -9, -8,
            -5, -5, -7, -9, -6, -1, 0, 2, 0, 0, 2, 7, 11, 14, 16, 16, 15, 9, 6, 8,
            8, 4, 0, -5, -9, -8, -7, -6, -9, -15, -21, -24, -26, -28, -24, -21, -18, -16, -16, -15,
            -13, -11, -9, -7, -7, -9, -10, -8, -5, -2, -1, -1, -4, -8, -9, -8, -8, -6, -5, -6,
            -5, 0, 0, 0, 0, -1, -2, -1, 2, 5, 7, 8, 9, 11, 12, 15, 18, 17, 15, 14,
            14, 16, 17, 18, 16, 13, 12, 14, 16, 16, 14, 11, 10, 13, 15, 15, 13, 12, 14, 17,
            18, 19, 24, 26, 22, 17, 16, 19, 21, 21, 17, 11, 10, 10, 8, 5, 0, 0, -2, -4,
            -5, -4, -3, -5, -8, -9, -8, -5, -2, -1, -2, -4, -3, 0, 2, 1, -2, -5, -5, -4,
            -2, -1, 0, -2, -8, -12, -12, -11, -9, -9, -11, -13, -13, -12, -9, -8, -10, -9, -7, -5,
            -4, -4, -7, -6, -2, -2, -3, -4, -5, -5, -4, -3, 0, 2, 1, -1, -1, 0, 5, 12,
            16, 14, 12, 11, 13, 15, 13, 10, 5, 0, -4, -4, -4, -4, -5, -9, -13, -19, -24, -26,
            -26, -26, -26, -25, -25, -23, -20, -18, -15, -13, -14, -14, -16, -14, -10, -8, -6, -6, -6, -8,
            -8, -7, -8, -9, -11, -10, -7, -6, -3, -2, -2, -3, -4, -4, -3, 0, 1, 3, 4, 5,
            9, 12, 14, 15, 13, 12, 13, 18, 19, 15, 14, 16, 18, 17, 14, 15, 16, 17, 15, 12,
            13, 15, 17, 15, 10, 10, 15, 20, 22, 22, 22, 22, 22, 21, 21, 21, 21, 20, 19, 16,
            12, 10, 8, 5, 2, 0, 0, 0, -2, -6, -8, -7, -7, -7, -8, -8, -7, -6, -4, 0,
            0, -1, -1, -4, -6, -6, -4, -2, 0, -1, -5, -7, -8, -9, -10, -13, -13, -11, -10, -12,
            -15, -15, -13, -10, -8, -8, -9, -10, -9, -6, -4, -2, -1, -3, -5, -7, -6, -2, 2, 2,
            0, -1, -3, -1, 3, 8, 10, 11, 12, 13, 15, 18, 19, 19, 16, 11, 7, 3, 3, 3,
            3, 2, 0, -5, -11, -14, -17, -18, -20, -23, -23, -24, -22, -19, -15, -13, -14, -16, -15, -14,
            -11, -9, -8, -7, -7, -5, -4, -5, -6, -8, -9, -10, -9, -6, -6, -5, -4, -4, -6, -5,
            -3, -3, -5, -7, -3, 1, 5, 5, 5, 5, 8, 10, 11, 10, 11, 13, 13, 12, 11, 13,
            16, 15, 12, 10, 11, 14, 14, 13, 11, 11, 10, 10, 11, 12, 13, 16, 17, 19, 19, 19,
            21, 22, 20, 18, 20, 21, 20, 16, 11, 8, 7, 6, 4, 2, 0, -1, -3, -6, -6, -5,
            -6, -8, -9, -10, -7, -4, 0, 1, 0, -3, -3, -3, -3, -3, -2, -1, 0, 0, -3, -5,
            -7, -8, -9, -10, -10, -10, -11, -13, -14, -13, -10, -8, -8, -9, -10, -10, -7, -4, -2, -2,
            -4, -6, -7, -5, -2, 0, 1, 0, -1, -3, -3, 0, 4, 7, 9, 10, 12, 14, 17, 19,
            19, 17, 13, 9, 5, 3, 4, 4, 3, 0, -3, -8, -12, -15, -17, -18, -21, -23, -24, -23,
            -20, -17, -14, -14, -15, -15, -14, -12, -10, -9, -7, -7, -6, -4, -4, -5, -7, -9, -9, -9,
            -7, -6, -5, -4, -4, -5, -6, -4, -2, -4, -6, -5, -1, 0, 0, 0, 0, 0, 0, 0,
            0,
        };
    }

    private static byte[] wave032() {
        return new byte[] {
            0, 0, 0, 1, 2, 3, 3, 4, 5, 6, 6, 7, 8, 9, 9, 10, 11, 12, 12, 13,
            14, 14, 15, 16, 16, 17, 18, 18, 19, 19, 20, 21, 21, 22, 22, 23, 23, 24, 24, 25,
            25, 26, 26, 27, 27, 27, 28, 28, 28, 29, 29, 29, 29, 30, 30, 30, 30, 30, 31, 31,
            31, 31, 31, 31, 31, 31, 31, 31, 31, 31, 31, 31, 31, 30, 30, 30, 30, 30, 29, 29,
            29, 29, 28, 28, 28, 27, 27, 27, 26, 26, 25, 25, 24, 24, 23, 23, 22, 22, 21, 21,
            20, 19, 19, 18, 18, 17, 16, 16, 15, 14, 14, 13, 12, 12, 11, 10, 9, 9, 8, 7,
            6, 6, 5, 4, 3, 3, 2, 1, 0, 0, 0, -1, -2, -3, -3, -4, -5, -6, -6, -7,
            -8, -9, -9, -10, -11, -12, -12, -13, -14, -14, -15, -16, -16, -17, -18, -18, -19, -19, -20, -21,
            -21, -22, -22, -23, -23, -24, -24, -25, -25, -26, -26, -27, -27, -27, -28, -28, -28, -29, -29, -29,
            -29, -30, -30, -30, -30, -30, -31, -31, -31, -31, -31, -31, -31, -31, -31, -31, -31, -31, -31, -31,
            -31, -30, -30, -30, -30, -30, -29, -29, -29, -29, -28, -28, -28, -27, -27, -27, -26, -26, -25, -25,
            -24, -24, -23, -23, -22, -22, -21, -21, -20, -19, -19, -18, -18, -17, -16, -16, -15, -14, -14, -13,
            -12, -12, -11, -10, -9, -9, -8, -7, -6, -6, -5, -4, -3, -3, -2, -1, 0, 0, 0, 1,
            2, 3, 3, 4, 5,
        };
    }

    private static byte[] wave033() {
        return new byte[] {
            0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 1, 3,
            0, 0, 6, -1, -5, -2, -6, -4, -1, -3, -8, -10, -12, -14, -18, -8, -1, -7, -4, -1,
            1, 0, -5, -3, -5, -5, -3, -2, -2, 0, -1, 2, 6, 10, 6, 5, 10, 17, 20, 16,
            10, 9, 8, 13, 15, 12, 10, 7, 8, 10, 12, 9, 8, 13, 13, 7, 3, 0, 6, 9,
            8, 8, 9, 4, 3, 5, 3, 3, -5, -10, -7, -5, -6, -10, -13, -4, -3, -7, -10, -10,
            -6, 6, 4, 2, -2, -6, 0, 1, -3, -4, -10, -11, -5, -6, -6, -19, -31, -17, -11, -12,
            -17, -22, -13, -13, -16, -16, -19, -21, -23, -23, -21, -18, -20, -28, -25, -14, -11, -7, -12, -6,
            -1, 0, 2, -3, -3, 0, 0, 2, -1, -6, -6, -3, 3, 5, 4, 3, 11, 15, 8, 5,
            5, 12, 14, 14, 16, 17, 17, 16, 15, 19, 16, 12, 11, 15, 15, 14, 10, 9, 10, 11,
            8, 5, 4, 8, 14, 22, 23, 16, 18, 17, 18, 20, 13, 15, 11, 8, 19, 9, -2, -8,
            -7, 2, -4, -11, -8, -5, -2, -10, -12, -11, -11, -15, -23, -21, -17, -19, -24, -28, -22, -16,
            -11, -7, -6, -3, -3, -1, -1, -1, -2, -5, -6, -4, -7, -12, -17, -13, -8, -7, -4, 0,
            5, -1, -3, 0, 3, 7, 5, 4, 10, 13, 9, 6, 5, 6, 9, 6, 6, 7, 7, 11,
            11, 8, 10, 2, 6, 6, 4, 12, 13, 15, 23, 15, 18, 16, 12, 21, 16, 11, 11, 14,
            15, 3, -6, -4, -2, -4, -10, -4, 0, -5, -11, -17, -12, -6, -15, -23, -25, -21, -17, -23,
            -30, -28, -26, -17, -8, -8, -6, -4, -4, 1, 1, -5, -9, -12, -4, -6, -14, -23, -22, -16,
            -15, -16, -8, -6, -6, -7, -6, -2, 1, -3, -2, 3, 8, 7, 1, -1, 2, 2, 2, -2,
            -1, 2, 1, 6, 6, 0, 4, 2, 2, 7, 2, 9, 16, 18, 26, 21, 18, 22, 27, 30,
            18, 17, 25, 26, 21, 8, 7, 10, 4, 4, 5, 9, 11, 0, -3, 0, 3, 1, -9, -12,
            -6, -6, -8, -15, -19, -19, -13, -6, -1, 0, 1, 0, 6, 11, 4, -2, -4, -1, 5, -4,
            -15, -13, -12, -13, -10, -9, -3, 0, -5, -4, -1, 0, 0, -3, -2, 5, 5, 3, 0, -3,
            0, -3, -5, -1, -8, -4, -2, -3, 0, -4, -6, -3, -6, -2, -1, 0, 7, 14, 17, 9,
            13, 22, 21, 17, 10, 18, 25, 15, 10, 4, 4, 4, -3, -2, 4, 6, 1, -6, -7, -3,
            -3, -10, -13, -13, -13, -11, -14, -20, -23, -23, -18, -9, -2, -3, -5, 0, 5, 9, 0, -7,
            -2, 3, 0, -3, -9, -11, -12, -12, -10, -1, -1, -2, -5, -1, 4, 0, -2, -2, -1, 8,
            3, 0, 2, -7, -3, -1, -6, -3, -11, -8, -1, -3, 0, -6, -7, -4, -3, -1, -5, 0,
            13, 14, 15, 12, 19, 23, 17, 15, 18, 22, 20, 13, 10, 10, 5, 0, -3, 2, 8, 6,
            -2, -2, -3, 0, -2, -7, -10, -12, -9, -7, -14, -14, -23, -21, -9, -3, 0, -1, -4, 10,
            16, 8, 3, 2, 5, 11, 6, 0, 0, -6, -6, -3, 0, 6, 2, 1, 6, 6, 10, 4,
            0, 6, 5, 8, 10, 4, 3, -1, 0, 0, -2, -4, -8, -4, -2, -2, 0, -8, -6, -1,
            -6, -5, -6, 3, 12, 8, 8, 16, 16, 17, 13, 14, 19, 18, 13, 12, 8, 6, -1, -6,
            -2, 3, 2, -3, -5, -4, -6, -4, -9, -15, -12, -16, -15, -15, -20, -24, -28, -27, -15, -8,
            -11, -11, -2, 3, 6, 0, -2, 0, 2, 3, 1, -2, -4, -11, -9, -2, -1, 2, 1, -1,
            8, 6, 5, 6, 1, 5, 6, 8, 11, 5, 0, 0, 0, 1, -2, -4, -8, -5, 0, 0,
            -3, -6, -5, -2, -7, -6, 0, 3, 7, 8, 14, 19, 16, 13, 17, 21, 23, 18, 15, 16,
            15, 6, 0, -1, 5, 3, 2, 1, -2, -1, -1, -7, -6, -9, -14, -12, -14, -15, -15, -28,
            -30, -19, -15, -12, -11, -8, -2, 3, 6, 0, -2, 0, 2, 3,
        };
    }

    private static byte[] wave034() {
        return new byte[] {
            0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, -2, -4, -1, -2, 1,
            0, 6, -2, 6, -1, 3, 11, -3, -3, -11, -2, -3, 0, -6, -7, -10, -9, -11, -15, -2,
            -4, -5, -3, 2, 3, -1, -10, -5, 0, -3, -3, -7, -5, 2, 0, -2, -4, 2, 3, 2,
            -1, 2, 8, 17, 26, 26, 21, 21, 22, 16, 13, 17, 14, 11, 12, 6, 7, 4, 4, -4,
            -6, 3, 11, 5, 6, 9, 17, 8, 1, 1, 1, -5, -10, -15, -16, -7, -7, -16, -21, -15,
            -16, -18, -19, -15, -10, -4, 2, 6, 5, 14, 18, 6, -7, -5, -14, -8, -9, -6, -7, -10,
            -11, -19, -23, -11, -14, -24, -18, -7, 0, -6, -10, -10, -9, -16, -21, -25, -19, -13, -13, -22,
            -21, -18, -20, -19, -16, -15, -11, -2, 10, 11, 15, 22, 25, 11, 7, 6, -2, -1, 1, 10,
            6, 6, 7, 3, 0, 13, 5, -4, 0, 19, 24, 14, 11, 11, 10, 2, -3, -6, 0, 5,
            5, -5, -5, -2, -3, -3, -2, -1, 2, 12, 20, 20, 23, 31, 31, 16, 18, 14, 8, 3,
            8, 13, 8, 7, 6, -3, -1, 10, 0, -8, -3, 12, 11, 5, 0, 1, 0, -6, -15, -16,
            -11, -4, -6, -16, -18, -19, -19, -17, -15, -12, -8, -1, 5, 5, 6, 19, 15, 3, 8, 3,
            -1, -8, -2, 1, 1, 0, 0, -10, -1, 5, -5, -14, -6, 10, 11, 4, -1, 1, 3, -1,
            -9, -7, -2, 2, -3, -12, -15, -15, -13, -8, -6, -3, 0, 7, 10, 11, 14, 29, 22, 15,
            16, 12, 4, -1, 2, 5, 5, 6, 1, -9, 3, 7, -2, -13, -4, 10, 11, 2, -2, 0,
            2, -4, -10, -10, -5, -1, -8, -18, -21, -22, -19, -16, -14, -12, -7, 0, 2, 2, 10, 23,
            11, 8, 9, 5, -5, -8, -5, -2, -3, 0, -9, -16, -2, 0, -10, -19, -7, 6, 8, 0,
            -3, 0, 0, -7, -11, -10, -3, 0, -7, -16, -19, -23, -19, -17, -13, -11, -5, 2, 7, 6,
            19, 27, 16, 15, 15, 11, 2, 0, 2, 4, 5, 9, -3, -6, 4, 8, -4, -12, 1, 16,
            16, 10, 6, 9, 8, 1, -2, 0, 7, 11, 4, -3, -9, -13, -11, -9, -6, -5, 1, 8,
            12, 10, 25, 27, 19, 19, 19, 14, 6, 2, 5, 3, 7, 9, -6, -7, 3, 6, -9, -14,
            0, 13, 12, 5, 2, 5, 1, -3, -8, -7, 1, 5, -3, -10, -18, -21, -19, -17, -15, -13,
            1, 8, 12, 10, 25, 27, 19, 19,
        };
    }

    private static byte[] wave035() {
        return new byte[] {
            2, 23, 19, 6, 2, -3, 3, 16, 17, 4, 2, -13, -16, -6, 2, 18, 27, 9, -2, -6,
            -5, 8, 31, 28, 12, 3, -1, 3, 16, 15, 3, 1, -18, -21, -9, -1, 13, 18, 2, -9,
            -17, -13, 1, 27, 19, 0, -10, -12, -6, 10, 6, -5, -8, -24, -25, -12, -6, 11, 15, 0,
            -11, -16, -14, 3, 27, 20, 5, -3, -6, 0, 16, 9, 1, -2, -19, -18, -7, -1, 15, 19,
            5, -9, -13, -13, 6, 28, 20, 6, 0, -4, 0, 14, 8, -1, -4, -23, -22, -13, -6, 10,
            13, -3, -14, -20, -13, 6, 28, 20, 6, 0, -4, 0,
        };
    }

    private static byte[] wave036() {
        return new byte[] {
            -15, 6, 17, -1, -16, -7, 24, 16, -9, -9, 9, 4, -13, -26, -19, 0, 14, -3, -17, -6,
            24, 19, -2, -3, 11, 8, -7, -19, -12, 5, 19, 2, -13, -6, 24, 19, -2, -3, 11, 8,
            -7,
        };
    }

    private static byte[] wave037() {
        return new byte[] {
            0, 0, 2, 4, 3, 1, -2, -3, 0, 5, 12, 16, 17, 13, 7, 0, -4, -4, -1, 6,
            15, 23, 29, 31, 28, 24, 19, 16, 16, 18, 21, 22, 21, 15, 5, -5, -15, -22, -24, -22,
            -16, -10, -5, -4, -6, -11, -16, -19, -19, -16, -11, -6, -3, -3, -8, -16, -23, -28, -28, -22,
            -13, -5, 0, 0, 2, 4, 3, 1, -2, -3,
        };
    }

    private static byte[] wave038() {
        return new byte[] {
            0, 4, 1, -3, 5, 16, 13, 0, -4, 6, 23, 31, 24, 16, 18, 22, 15, -5, -22, -22,
            -10, -4, -11, -19, -16, -6, -3, -16, -28, -22, -5, 0, 4, 1, -3, 5, 16, 13, 0,
        };
    }

    private static byte[] wave039() {
        return new byte[] {
            -1, 15, 13, 0, -10, -8, 1, 8, 6, 0, -12, -22, -17, -1, 15, 13, 0, -10, -8, 1,
            8,
        };
    }

    private static byte[] wave040() {
        return new byte[] {
            0, 0, 12, 22, 29, 31, 29, 22, 12, 0, -12, -22, -29, -31, -29, -22, -12, 0, 12, 22,
            29, 31, 29, 22, 12,
        };
    }

    private static byte[] wave041() {
        return new byte[] {
            -12, 0, 7, 16, 21, 13, 7, 17, 25, 21, 12, 10, 2, -17, -23, -11, 0, 6, 8, 8,
            -5, -20, -17, -5, -2, -6, -6, -7, -22, -31, -12, 0, 7, 16, 21, 13, 7, 17,
        };
    }

    private static byte[] wave042() {
        return new byte[] {
            -12, 0, 7, 16, 21, 13, 7, 17, 25, 21, 12, 10, 2, -17, -23, -11, 0, 6, 8, 8,
            -5, -20, -17, -5, -2, -6, -6, -7, -22, -31, -12, 0, 7, 16, 21, 13, 7, 17,
        };
    }

    private static byte[] wave043() {
        return new byte[] {
            0, 14, 24, 20, 5, -20, -31, 0, 14, 24, 20, 5, -20, -31, 0,
        };
    }

    private static byte[] wave044() {
        return new byte[] {
            -2, 1, 6, 12, 20, 25, 28, 31, 31, 29, 26, 23, 17, 11, 7, 6, 8, 11, 11, 9,
            7, 7, 9, 10, 6, 0, -3, -4, -6, -6, -6, -5, -4, -2, -2, -2, -4, -5, -5, -6,
            -8, -7, -6, -5, -4, -4, -7, -11, -12, -11, -13, -20, -19, -14, -8, -4, 0, 1, 1, 2,
            4, 3, 2, 1, 2, 2, -2, -4, 5, 12, 10, 7, 7, 6, 7, 9, 9, 6, 4, 4,
            4, 2, 2, 4, 2, -1, -4, -4, -4, -2, 0, 0, 1, 3, 5, 5, 4, 1, 0, -1,
            0, 2, 5, 5, 3, 2, 4, 8, 11, 10, 5, 2, 1, 0, -1, -1, 0, 0, 2, 2,
            1, 0, 0, -1, -2, -3, -3, -2, -1, 0, 0, -1, -4, -5, -2, -3, -9, -12, -5, 0,
            1, 1, 0, -3, -3, -1, -3, -7, -11, -13, -16, -21, -24, -13, -5, -6, -7, -7, -8, -8,
            -8, -10, -11, -11, -9, -10, -14, -14, -7, -2, 1, 6, 12, 20, 25, 28, 31,
        };
    }

    private static byte[] wave045() {
        return new byte[] {
            -4, 5, 14, 15, 24, 31, 29, 24, 21, 24, 28, 27, 24, 21, 17, 10, 0, -5, -10, -12,
            -13, -13, -10, -5, -7, -12, -12, -13, -16, -18, -16, -10, -3, 0, -2, -6, -5, -3, -4, -5,
            -4, 0, 3, 3, -3, -17, -25, -18, -13, -13, -15, -14, -7, -1, 0, -4, -9, -8, -3, 1,
            3, 3, 5, 10, 17, 23, 19, 9, 10, 21, 24, 18, 7, 0, -1, 0, -1, -11, -19, -19,
            -17, -14, -14, -15, -4, 5, 14, 15, 24, 31, 29, 24,
        };
    }

    private static byte[] wave046() {
        return new byte[] {
            -1, 2, 4, 15, 21, 25, 31, 30, 22, 17, 7, 1, 3, 5, 4, 3, -1, -7, 0, 0,
            1, 8, 7, -1, -4, -10, -19, -20, -18, -15, -11, -14, -13, -5, -2, -5, -7, -13, -17, -10,
            -8, -1, 2, 4, 15, 21, 25, 31, 30,
        };
    }

    private static byte[] wave047() {
        return new byte[] {
            -1, 12, 31, 30, 6, -12, -21, -22, -9, -3, -1, 12, 31, 30, 6, -12, -21, -22,
        };
    }

    private static byte[] wave048() {
        return new byte[] {
            0, 5, 7, 2, 0, 3, 4, 0, -4, -9, -11, -10, -8, -4, 0, 5, 9, 10, 11, 11,
            10, 10, 9, 7, 6, 4, 2, 1, 3, 5, 7, 9, 10, 9, 7, 7, 7, 6, 4, 1,
            0, 0, 0, -2, -5, -6, -6, -6, -5, -4, -3, -3, -1, 0, 1, 2, 3, 4, 5, 7,
            9, 11, 11, 10, 9, 7, 6, 4, 4, 4, 4, 3, 0, 3, 13, 20, 20, 12, 6, 8,
            11, 13, 17, 19, 19, 16, 14, 13, 10, 6, 3, 4, 6, 8, 11, 11, 9, 7, 5, 3,
            0, 0, -2, -1, 0, 1, 1, 0, -1, 0, 0, 0, 0, 1, 1, 0, 0, 1, 1, 0,
            -1, -1, -3, -5, -8, -9, -11, -13, -15, -15, -14, -13, -12, -9, -6, -4, -3, -2, 0, 0,
            1, 1, 0, -3, -7, -9, -11, -13, -17, -19, -20, -19, -18, -21, -23, -22, -21, -23, -28, -31,
            -29, -21, -7, 0, -4, -12, -10, 0, 5, 7, 2, 0, 3, 4, 0,
        };
    }

    private static byte[] wave049() {
        return new byte[] {
            0, 4, 2, 3, -2, -9, -9, -2, 6, 9, 9, 8, 7, 3, 3, 6, 9, 8, 7, 6,
            1, 0, -3, -6, -5, -4, -2, 0, 2, 4, 7, 10, 9, 7, 4, 5, 2, 10, 18, 11,
            10, 16, 19, 17, 12, 6, 7, 11, 11, 7, 3, 0, 0, 1, 0, 0, 0, 1, 0, 1,
            0, -2, -6, -9, -14, -14, -12, -8, -4, -2, 0, 0, -6, -10, -16, -19, -19, -22, -23, -27,
            -31, -14, -7, 0, 4, 2, 3, -2, -9, -9, -2,
        };
    }

    private static byte[] wave050() {
        return new byte[] {
            1, 26, 15, 14, 5, 16, 26, 3, 8, 0, -13, -10, -9, -12, -10, 5, 10, 17, 25, 24,
            11, 0, -31, -21, -15, -19, 0, -21, 1, 26, 15, 14, 5, 16, 26, 3,
        };
    }

    private static byte[] wave051() {
        return new byte[] {
            1, 2, 15, 11, -1, 7, 23, 16, -4, -2, 4, 9, -14, -31, -8, 7, 0, -15, -5, 1,
            2, 15, 11, -1, 7, 23, 16,
        };
    }

    private static byte[] wave052() {
        return new byte[] {
            -8, 16, 6, 20, 14, 0, -2, -31, 6, -8, 16, 6, 20, 14, 0, -2, -31,
        };
    }

    private static byte[] wave053() {
        return new byte[] {
            0, 0, 0, -1, -5, 1, 2, 1, 0, 0, 1, 0, 0, 0, 0, 1, 0, 0, 0, 0,
            0, 0, 0, 0, 0, 3, 0, -3, -6, -6, -3, -1, 0, -2, -1, -1, -2, -3, 0, -1,
            -4, 0, 3, -1, -7, -6, -4, -3, 0, 0, 0, -1, -1, 0, -2, -2, 0, 3, 4, 5,
            5, 2, 0, 2, 5, 5, 4, 3, 5, 5, 2, 1, 3, 4, 5, 7, 6, 4, 4, 6,
            5, 4, 5, 4, 4, 2, 2, 4, 4, 5, 6, 6, 6, 6, 5, 3, 2, 2, 3, 3,
            3, 3, 3, 3, 3, 3, 1, 0, -1, -1, -1, 0, 0, 0, 0, 0, 0, -2, -2, -1,
            -1, -1, -1, -1, -1, -2, -3, -3, -5, -4, -3, -2, -2, -3, -2, -2, -4, -3, -2, -2,
            -2, 0, 1, 0, 0, 0, 0, 0, 1, 2, 1, 2, 1, 1, 2, 4, 4, 2, -1, -4,
            -2, 0, 0, 3, 4, 2, 0, 0, 0, -1, -3, -2, -1, -1, -5, -6, -8, -7, -3, 0,
            0, -1, -3, -4, -5, -4, -5, -7, -8, -5, -3, -5, -10, -14, -15, -16, -16, -14, -13, -15,
            -17, -16, -16, -18, -17, -16, -15, -13, -13, -16, -18, -20, -20, -20, -18, -16, -12, -11, -10, -9,
            -9, -9, -8, -4, 0, 0, -2, -2, -2, -2, 0, 0, 1, 2, 3, 3, 1, 0, 1, 3,
            5, 7, 10, 11, 12, 13, 11, 10, 8, 8, 8, 7, 7, 6, 6, 6, 8, 8, 8, 8,
            7, 8, 8, 7, 7, 7, 7, 7, 8, 8, 8, 10, 10, 10, 10, 9, 7, 6, 8, 10,
            11, 12, 10, 10, 11, 12, 12, 10, 9, 9, 11, 11, 11, 11, 10, 8, 8, 10, 10, 9,
            9, 9, 10, 10, 10, 10, 11, 12, 14, 16, 16, 15, 13, 12, 12, 14, 15, 13, 11, 11,
            13, 16, 17, 16, 13, 10, 8, 8, 9, 10, 11, 11, 11, 10, 9, 7, 6, 6, 7, 7,
            5, 3, 0, -1, 0, 3, 5, 4, 3, 2, 1, 0, -2, -3, -4, -4, -3, -3, -4, -8,
            -13, -16, -18, -19, -18, -18, -19, -20, -21, -23, -24, -24, -24, -24, -23, -23, -25, -28, -30, -31,
            -31, -31, -31, -28, -26, -25, -26, -25, -24, -22, -21, -19, -18, -18, -17, -17, -17, -17, -15, -13,
            -12, -11, -11, -11, -11, -10, -9, -8, -6, -4, -1, 0, 0, 0, 0, 0, 0, 0, -1, -2,
            -2, -2, -2, -1, -1, -1, 0, 0, 0, 0, 0, 1, 1, 1, 1, 0, 0, 1, 2, 4,
            4, 4, 2, 1, 1, 2, 4, 5, 5, 5, 5, 7, 9, 9, 8, 6, 7, 9, 10, 10,
            9, 9, 9, 9, 10, 9, 9, 9, 9, 9, 9, 9, 8, 8, 10, 14, 16, 16, 14, 13,
            13, 13, 14, 14, 13, 12, 13, 15, 17, 19, 18, 16, 14, 13, 13, 13, 14, 15, 16, 16,
            16, 15, 13, 13, 14, 15, 15, 13, 11, 10, 9, 9, 10, 12, 13, 14, 14, 14, 12, 10,
            8, 7, 8, 8, 9, 8, 7, 4, 0, -2, -3, -4, -4, -5, -5, -7, -9, -11, -11, -11,
            -11, -11, -11, -12, -14, -17, -19, -21, -22, -21, -19, -18, -18, -18, -17, -17, -16, -14, -12, -11,
            -10, -10, -11, -11, -11, -10, -9, -8, -7, -6, -6, -6, -7, -7, -7, -6, -3, -1, 0, 0,
            0, 0, 0, 0, 0, -1, -2, -3, -4, -5, -5, -6, -6, -6, -6, -6, -6, -6, -7, -7,
            -7, -8, -8, -9, -8, -7, -6, -5, -5, -7, -8, -7, -7, -7, -7, -6, -6, -5, -4, -3,
            -3, -3, -3, -3, -2, -2, -1, 0, 0, -1, -1, 0, 0, -1, -1, 0, 0, 0, 0, -1,
            0, 1, 3, 5, 6, 6, 5, 6, 7, 7, 6, 5, 5, 6, 7, 9, 11, 12, 12, 11,
            10, 9, 8, 9, 10, 11, 12, 12, 11, 10, 11, 11, 12, 12, 12, 10, 9, 8, 8, 8,
            9, 10, 12, 14, 14, 13, 11, 9, 8, 8, 9, 10, 10, 9, 8, 5, 1, 0, -2, -2,
            -2, -3, -4, -6, -8, -9, -10, -10, -9, -8, -8, -10, -12, -15, -16, -18, -18, -17, -16, -15,
            -15, -15, -14, -14, -12, -10, -8, -7, -6, -6, -6, -5, -5, -4, -3, -1, 0, 0, 0, 0,
            0, 0, 0, 2, 3, 5, 6, 7, 8, 9, 9, 9, 8, 7, 6, 5, 4, 4, 3, 2,
            1, 1, 1, 0, 0, 0, 0, 0, 0, -2, -2, -1, -1, 0, 0, 0, 0, -1, 0, -1,
            -1, -2, -2, -2, -1, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 1, 0, 0, 0,
            0, 0, 0, 0, 0, -1, -2, -1, 0, 0, 1, 1, 1, 2, 3, 4, 4, 2, 1, 1,
            1, 2, 4, 5, 6, 6, 6, 5, 3, 2, 3, 4, 5, 5, 5, 4, 4, 4, 5, 5,
            6, 6, 5, 4, 3, 2, 1, 0, 2, 4, 6, 7, 7, 6, 4, 3, 2, 3, 3, 4,
            4, 4, 2, 0, -2, -5, -6, -7, -7, -8, -10, -12, -13, -14, -15, -15, -13, -13, -13, -15,
            -17, -19, -20, -21, -21, -21, -20, -20, -19, -19, -19, -17, -15, -13, -11, -10, -9, -9, -8, -8,
            -7, -6, -4, -2, -1, 0, 0, 0, -1, 0, 0, 0, 2, 3, 5, 7, 8, 9, 10, 10,
            9, 9, 8, 7, 6, 6, 6, 5, 4, 3, 3, 3, 3, 3, 3, 1, 0, 0, 0, 1,
            1, 1, 1, 2, 2, 2, 2, 2, 1, 0, 0, 1, 2, 2, 2, 3, 3, 3, 3, 3,
            3, 4, 5, 5, 4, 3, 3, 4, 4, 4, 4, 3, 2, 1, 1, 2, 2, 3, 3, 3,
            4, 6, 7, 7, 6, 5, 4, 4, 4, 5, 6, 8, 9, 9, 8, 6, 5, 5, 6, 7,
            7, 7, 6, 5, 5, 5, 6, 6, 7, 7, 6, 5, 4, 2, 1, 1, 2, 4, 6, 7,
            7, 5, 4, 2, 2, 3, 3, 3, 3, 3, 1, 0, -2, -5, -7, -7, -8, -9, -11, -13,
            -15, -16, -17, -16, -15, -15, -16, -17, -19, -21, -22, -23, -23, -23, -23, -23, -22, -22, -21, -20,
            -19, -16, -15, -13, -12, -12, -11, -10, -9, -8, -6, -5, -4, -3, -3, -3, -3, -2, -2, -1,
            0, 2, 3, 5, 7, 8, 9, 10,
        };
    }

    private static byte[] wave054() {
        return new byte[] {
            4, 6, 12, 22, 15, 17, 25, 22, 12, 8, 20, 26, 13, 17, 27, 31, 20, 16, 14, 7,
            15, 25, 20, 16, 18, 18, 7, 0, -6, -17, -20, -14, -15, -11, -2, -5, -19, -31, -27, -17,
            -22, -14, -8, -6, 2, 4, 2, 7, 12, 10, -1, -1, 13, 10, 3, 7, 21, 18, 9, 9,
            1, -1, 10, 13, 9, 7, 11, 8, -1, -6, -15, -28, -24, -22, -22, -15, -8, -8, -27, -31,
            -22, -21, -20, -10, -9, -1, 5, 7, 9, 12, 18, 13, 1, 10, 17, 14, 6, 15, 26, 19,
            16, 13, 2, 6, 14, 14, 9, 9, 14, 7, 0, -2, -17, -25, -24, -24, -22, -17, -9, -13,
            -31, -31, -27, -30, -25, -21, -16, -8, -5, 5, 7, 9, 12, 18, 13, 1, 10,
        };
    }

    private static byte[] wave055() {
        return new byte[] {
            -14, 6, 16, 6, -8, -6, 1, 10, 5, -4, 6, 24, 31, 27, 12, -9, -14, -12, -18, -20,
            -14, 6, 16, 6, -8, -6, 1, 10,
        };
    }

    private static byte[] wave056() {
        return new byte[] {
            4, -4, -11, 8, 4, -2, 9, 24, 10, -1, -4, -14, 4, -4, -11, 8, 4, -2, 9, 24,
        };
    }

    private static byte[] wave057() {
        return new byte[] {
            0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0,
            0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, -1, -1, -1, -1, -1, -1, -1, -1,
            -1, -2, -2, -2, -2, -3, -3, -3, -4, -4, -5, -5, -5, -6, -6, -6, -7, -8, -9, -9,
            -10, -10, -11, -10, -10, -9, -7, -5, -2, 0, 5, 9, 14, 20, 26, 29, 29, 26, 23, 19,
            15, 13, 13, 14, 17, 20, 23, 25, 26, 26, 24, 22, 18, 15, 12, 10, 8, 6, 5, 4,
            4, 4, 5, 5, 5, 4, 4, 4, 3, 1, 0, -1, -3, -5, -6, -7, -7, -6, -6, -6,
            -6, -6, -7, -7, -9, -10, -11, -11, -12, -12, -12, -13, -13, -13, -13, -13, -13, -12, -12, -12,
            -11, -12, -12, -13, -13, -13, -14, -14, -14, -14, -14, -13, -13, -13, -13, -13, -14, -14, -14, -14,
            -14, -14, -13, -12, -12, -11, -11, -10, -10, -10, -10, -10, -10, -10, -9, -8, -7, -7, -6, -5,
            -4, -4, -3, -3, -2, -2, -1, 0, 0, 0, 1, 2, 2, 3, 3, 3, 4, 4, 4, 4,
            4, 5, 5, 5, 6, 6, 7, 7, 7, 8, 8, 8, 7, 7, 7, 7, 8, 8, 8, 8,
            8, 8, 8, 8, 8, 9, 9, 9, 9, 9, 8, 8, 8, 8, 8, 8, 8, 8, 8, 7,
            7, 7, 7, 7, 7, 7, 6, 6, 6, 5, 5, 5, 4, 4, 4, 4, 3, 3, 3, 3,
            3, 3, 3, 3, 3, 3, 3, 2, 2, 1, 1, 1, 1, 1, 1, 1, 0, 0, 1, 1,
            1, 1, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, -1, -1, 0, 0, 0,
            0, -1, -2, -2, -1, 0, 0, 0, -1, -2, -2, -2, -1, -1, -1, -1, -1, -1, -1, -1,
            -1, -1, 0, 0, 0, 0, -2, -4, -6, -7, -6, -4, 0, 2, 4, 4, 3, 1, -1, -4,
            -5, -6, -5, -2, 0, 2, 4, 5, 6, 6, 5, 4, 2, 1, 0, -3, -5, -7, -9, -10,
            -11, -11, -11, -11, -10, -10, -9, -9, -10, -11, -12, -14, -15, -16, -16, -16, -15, -14, -13, -13,
            -13, -14, -15, -16, -17, -17, -17, -16, -15, -14, -12, -10, -8, -5, -3, 0, 1, 3, 4, 5,
            7, 7, 8, 10, 11, 14, 16, 19, 22, 25, 27, 29, 31, 31, 31, 31, 31, 31, 31, 30,
            29, 27, 26, 24, 23, 23, 22, 21, 21, 20, 19, 18, 18, 17, 16, 16, 15, 14, 14, 13,
            12, 11, 10, 9, 8, 7, 6, 5, 4, 4, 3, 2, 2, 1, 1, 0, 0, 0, -1, -2,
            -2, -3, -4, -4, -5, -6, -6, -7, -8, -8, -9, -10, -11, -12, -13, -13, -14, -15, -16, -16,
            -17, -17, -17, -17, -17, -18, -18, -19, -19, -20, -21, -21, -21, -22, -22, -22, -22, -22, -22, -22,
            -22, -22, -21, -21, -21, -20, -20, -19, -19, -18, -17, -17, -16, -16, -15, -15, -15, -14, -14, -13,
            -12, -11, -10, -9, -9, -8, -7, -6, -6, -5, -4, -3, -3, -2, -1, -1, 0, 0, 0, 0,
            1, 2, 2, 3, 4, 4, 4, 4, 5, 5, 6, 6, 6, 6, 7, 7, 7, 7, 7, 8,
            8, 8, 8, 9, 9, 9, 9, 9, 9, 9, 9, 9, 8, 8, 8, 8, 8, 8, 8, 8,
            8, 8, 8, 7, 7, 7, 7, 7, 6, 6, 5, 5, 5, 5, 4, 4, 4, 4, 4, 4,
            4, 4, 4, 4, 4, 4, 4, 3, 3, 3, 3, 3, 3, 3, 3, 3, 2, 2, 1, 1,
            1, 1, 2, 2, 2, 2, 1, 1, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0,
            0, 0, -1, -2, -2, -2, -3, -3, -3, -2, -2, -2, -2, -2, -2, -2, -2, -3, -4, -5,
            -5, -5, -5, -5, -4, -3, -3, -2, -2, -1, -1, -1, -1, -1, -1, 0, 0, 0, 0, 0,
            0, 1, 1, 1, 1, 1, 1, 0, 0, 0, -2, -3, -4, -5, -6, -6, -7, -7, -7, -7,
            -7, -7, -7, -7, -7, -7, -7, -8, -8, -9, -9, -10, -11, -12, -12, -13, -13, -14, -14, -14,
            -13, -12, -12, -11, -9, -8, -7, -5, -4, -3, -1, 0, 0, 3, 4, 5, 7, 7, 8, 10,
            11,
        };
    }

    private static byte[] wave058() {
        return new byte[] {
            0, 0, 0, 0, 0, 0, 0, 0, 1, 1, 1, 1, 1, 0, 0, 0, 0, 0, 0, 0,
            0, 0, 0, 0, 0, 0, 0, 0, 0, 1, 1, 1, 1, 1, 1, 1, 1, 1, 0, 0,
            0, 0, 0, 0, 0, 0, 0, 0, -1, -1, -1, -1, 0, 0, 0, 0, 0, 0, 0, 0,
            0, 0, 0, 0, 0, 0, 0, 0, 0, -1, -1, -1, -1, -1, 0, 0, 0, 0, 0, 0,
            0, 1, 1, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 1,
            1, 1, 1, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0,
            -1, -1, -2, -2, -2, -2, -3, -3, -4, -4, -5, -6, -7, -7, -8, -8, -7, -7, -5, -4,
            -2, 0, 4, 8, 15, 23, 31, 31, 31, 31, 23, 16, 11, 11, 12, 12, 9, 5, 2, 2,
            5, 10, 13, 13, 9, 4, -1, -5, -6, -5, -5, -5, -5, -6, -6, -7, -6, -5, -6, -6,
            -7, -8, -9, -10, -10, -11, -11, -11, -11, -11, -10, -10, -11, -12, -13, -12, -11, -10, -9, -10,
            -11, -12, -12, -12, -11, -11, -11, -11, -11, -12, -12, -12, -11, -11, -10, -9, -8, -7, -7, -6,
            -7, -7, -7, -7, -7, -6, -5, -4, -3, -1, -1, 0, 0, 1, 2, 3, 3, 4, 4, 5,
            5, 5, 5, 5, 5, 5, 6, 6, 7, 7, 8, 9, 9, 9, 9, 9, 10, 10, 11, 11,
            10, 9, 10, 10, 11, 11, 11, 10, 8, 8, 8, 8, 8, 9, 11, 12, 12, 10, 7, 5,
            4, 4, 4, 2, -3, -12, -20, -26, -28, -27, -24, -21, -18, -18, -18, -18, -18, -17, -16, -15,
            -14, -14, -12, -10, -5, 0, 6, 11, 16, 19, 21, 21, 21, 22, 22, 24, 26, 28, 29, 29,
            27, 25, 22, 20, 19, 17, 16, 15, 14, 13, 13, 14, 14, 14, 13, 12, 9, 7, 4, 2,
            1, 0, 0, 0, 0, 0, 0, 0, 0, -1, -1, -1, -2, -2, -2, -3, -4, -4, -5, -6,
            -7, -8, -8, -9, -9, -9, -9, -9, -9, -10, -10, -11, -11, -12, -13, -13, -14, -14, -14, -14,
            -13, -13, -14, -13, -13, -13, -13, -12, -11, -11, -11, -11, -10, -11, -10, -10, -9, -8, -8, -7,
            -6, -5, -4, -4, -3, -3, -3, -3, -3, -3, -3, -3, -2, -1, -1, -1, -1, 0, 0, 0,
            0, 1, 1, 2, 2, 3, 4, 5, 6, 6, 5, 5, 5, 5, 6, 7, 7, 6, 6, 5,
            6, 7, 8, 9, 8, 7, 5, 3, 2, 1, 0, -1, -4, -7, -11, -13, -15, -16, -16, -16,
            -16, -16, -16, -15, -15, -14, -14, -14, -14, -12, -5, 0, 6, 11, 16, 19, 21, 21,
        };
    }

    private static byte[] wave059() {
        return new byte[] {
            0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0,
            0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0,
            0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, -1, -2,
            -3, -5, -5, -6, -6, -7, -8, -9, -10, -11, -9, -7, 0, 9, 25, 31, 31, 31, 17, 5,
            0, -3, -4, -2, 1, 7, 12, 17, 18, 12, 3, -3, -9, -11, -10, -7, -3, 0, 2, 3,
            1, -1, -4, -6, -6, -6, -5, -4, -4, -3, -3, -4, -5, -7, -9, -8, -5, -2, -1, 0,
            0, -2, -3, -4, -4, -5, -5, -2, -1, -2, -1, -1, -3, -4, -2, 0, 0, 0, -3, -7,
            -12, -18, -24, -30, -31, -29, -22, -16, -12, -9, -8, -8, -6, -2, 1, 8, 16, 20, 23, 24,
            25, 26, 24, 19, 13, 8, 7, 10, 15, 17, 17, 15, 12, 9, 7, 4, 2, 2, 3, 4,
            5, 7, 7, 7, 6, 4, 3, 1, 0, 1, 1, 1, 1, 0, 0, 0, 0, 0, 2, 3,
            2, 1, 0, 0, -1, -2, -3, -3, -3, -2, -1, -1, -1, -2, -3, -3, -3, -4, -4, -5,
            -6, -8, -11, -14, -19, -24, -29, -31, -29, -27, -23, -19, -16, -14, -15, -14, -9, 1, 8, 16,
            20, 23, 24, 25, 26,
        };
    }

    private static byte[] wave060() {
        return new byte[] {
            0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 1, 1, 0, 0, 0, 0, 0, 0, 0,
            0, 0, -1, -2, -2, -1, -2, -4, -5, -4, -3, 0, 8, 23, 29, 10, -8, -8, 4, 10,
            9, 6, 2, -7, -11, -8, -3, -4, -12, -25, 27, -26, 1, 24, 26, 10, -9, -16, -6, 10,
            18, 14, 4, -6, -11, -8, -2, 0, -4, -10, -21, -26, 1, 24, 26, 10, -9, -16, -6,
        };
    }

    private static byte[] wave061() {
        return new byte[] {
            0, 0, 0, 0, 0, 0, 0, 0, 0, 0, -2, -5, -2, 31, 16, -7, -7, -23, -5, 0,
            20, 11, -6, -5, -16, -3, 0, 20, 11, -6, -5, -16, -3, 0,
        };
    }

    private static byte[] wave062() {
        return new byte[] {
            0, -1, 0, -1, -1, -1, -1, -2, -2, -2, -3, -3, -3, -4, -5, -6, 0, 17, 28, 28,
            20, 13, 12, 15, 18, 17, 14, 14, 14, 9, 2, -2, -3, -1, 0, 0, 0, -1, -1, 0,
            0, 0, 0, 0, -2, -2, 0, 3, 3, 0, -2, -3, -3, 0, 0, -2, -2, -2, -1, -3,
            -6, -6, -4, -2, 0, 0, 0, -1, -2, -1, 0, 0, 0, -1, -1, -1, -1, -1, -1, -1,
            0, 0, -1, -1, -1, -1, 0, 0, -1, 0, 0, -1, -1, -1, -1, -1, 0, 0, -1, -1,
            -1, -1, -1, -1, 0, -1, 0, -1, -1, -1, -1, -1, -1, 0, 0, 0, 0, -1, -1, -1,
            0, 0, 0, 0, 0, 0, 0, -1, -1, -1, -1, 0, 0, 0, 0, -1, -1, -1, 0, -1,
            -1, -1, 0, 0, 0, -1, -2, -1, 0, 0, -1, -2, -2, -1, 0, 2, 1, 0, -2, -4,
            -5, -7, -10, -12, -12, -8, -6, -12, -19, -21, -19, -14, -10, -3, -3, -15, -23, -17, -1, 17,
            26, 24, 19, 17, 20, 15, 8, 11, 21, 27, 22, 9, -1, -4, 0, 3, 2, -3, -6, -5,
            -1, 0, 0, 0, 0, 0, -1, -2, -1, 0, 1, -1, -5, -6, -4, -2, -2, -3, -2, -1,
            -1, -2, -4, -3, 0, 2, 3, 3, 1, 0, 0, -1, 0, 1, 1, 0, -1, -2, -1, 0,
            0, 0, -1, -1, 0, 0, 0, 0, -2, -1, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0,
            0, 0, -1, -1, 0, -1, -1, -1, 0, 0, -1, -1, -1, 0, 0, 0, 0, -1, -1, -1,
            -1, 0, 0, 0, 0, 0, 0, 0, -1, 0, 0, 1, 1, 0, 0, 0, 0, 1, 0, -1,
            -1, -1, 0, 2, 1, -1, -4, -1, 2, 1, 0, -1, 0, 0, -1, -2, -3, -2, 0, 3,
            4, 4, 2, -3, -9, -8, -1, 2, -1, -10, -17, -17, -11, -8, -11, -15, -12, -7, -10, -22,
            -31, -17, -1, 17, 26, 24, 19, 17, 20,
        };
    }

    private static byte[] wave063() {
        return new byte[] {
            0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, -1, 0,
            -1, 0, -1, -1, -1, -1, -1, -1, -1, -1, -1, -2, -2, -2, -2, -2, -2, -2, -2, -2,
            -3, -4, -4, -4, -4, -5, -7, -6, 2, 15, 26, 31, 30, 25, 19, 16, 16, 18, 20, 19,
            19, 18, 16, 13, 12, 13, 15, 17, 17, 13, 8, 4, 0, 0, 0, 0, 0, 0, 0, -1,
            -1, -1, 0, 0, 0, -1, -1, 0, 0, 0, 0, -1, -2, -2, -1, 0, 2, 2, 1, 0,
            -1, -1, -2, -2, -2, -1, 0, -1, -2, -3, -4, -4, -2, 0, 0, 0, -2, -4, -5, -5,
            -4, -3, -2, -2, -2, -2, -2, -2, -1, -1, -1, -1, -1, -1, -1, -1, -1, 0, -1, -1,
            -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, 0, 0, -1, -1, -1, -1, -1, -1,
            -1, 0, -1, -1, -1, -1, -1, -1, 0, -1, 0, -1, -1, -1, -1, -1, 0, -1, -1, -1,
            -1, -1, -1, -1, 0, 0, -1, -1, -1, -1, -1, 0, -1, 0, -1, 0, -1, 0, -1, 0,
            -1, 0, -1, 0, -1, 0, -1, 0, -1, 0, 0, -1, -1, -1, -1, -1, 0, -1, -1, -1,
            -1, 0, 0, 0, 0, 0, -1, 0, -1, -1, -1, -1, -1, 0, -1, 0, 0, -1, -1, 0,
            0, 0, 0, 0, -1, -1, -1, -1, -1, 0, 0, 0, 0, -1, -1, 0, 0, 0, 0, 0,
            0, 0, -1, -1, -1, 0, 0, 0, 0, 0, -1, -1, 0, 0, 0, 0, 0, 0, 0, -1,
            -1, -1, 0, 0, 0, 0, -1, -2, -2, -1, 0, 0, 0, 0, -1, -1, -1, 0, 0, 0,
            0, 0, 0, 0, -1, -1, -1, -1, -1, -1, -1, 0, 0, 0, 0, 0, 0, -1, -2, -3,
            -2, -1, 0, 0, 0, -2, -4, -4, -1, 1, 4, 4, 3, 0, -1, -3, -3, -4, -4, -5,
            -4, -4, -4, -4, -5, -6, -7, -8, -9, -10, -12, -13, -14, -16, -17, -18, -17, -16, -14, -11,
            -9, -7, -7, -8, -13, -20, -24, -22, -13, -6, -4, -9, -16, -20, -17, -5, 7, 16, 18, 18,
            18, 16, 13, 11, 13, 19, 26, 29, 27, 21, 15, 14, 18, 23, 26, 25, 21, 14, 10, 7,
            7, 6, 5, 4, 2, 0, 0, 0, 0, 0, 0, 0, 0, -1, -2, -1, -1, 0, 0, 0,
            0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, -1,
            -1, -1, -2, -2, -2, -2, -2, -2, -2, -2, -2, -2, -2, -2, -2, -2, -2, -1, 0, 0,
            0, -1, -1, 0, 0, 0, 0, 0, 0, 0, 0, -1, 0, 0, 0, 0, 0, 0, -1, -1,
            0, 0, 0, 0, 0, 0, -1, -1, -1, 0, 0, 0, 0, 0, -1, -1, -1, -1, 0, 0,
            1, 0, 0, -1, -1, -1, 0, 0, 0, 0, 0, 0, -1, -1, -1, -1, 0, 0, 0, -1,
            -1, -1, 0, 0, 0, -1, -1, -1, -1, 0, 0, 0, 0, 0, -1, 0, -1, 0, 0, 0,
            0, 0, 0, -1, -1, 0, 0, 0, 0, 0, -1, 0, 0, 0, 0, 0, 0, 0, 0, 0,
            0, 0, 0, 0, 0, 0, 0, -1, -1, 0, 1, 1, 0, -1, -1, -1, 0, 0, 0, 0,
            0, -1, -1, 0, 0, 1, 0, 0, -2, -3, -2, -1, 0, 0, 0, 0, 0, 0, 0, -1,
            -2, -2, -1, 0, 2, 0, 0, -2, -2, 0, 0, 0, 0, 0, 0, 1, 1, 0, -1, -2,
            -2, 0, 2, 4, 4, 2, 0, -1, -2, -2, -1, 0, 0, 0, 0, 0, 0, 0, 0, 1,
            2, 3, 2, 0, -3, -5, -5, -4, -2, 0, 0, 1, 0, 0, 0, 0, 0, 0, 0, 0,
            0, 0, 0, 0, 0, 0, 0, 1, 1, 1, 0, -1, -2, -4, -5, -6, -7, -7, -7, -8,
            -9, -10, -10, -11, -11, -10, -8, -8, -8, -9, -11, -12, -13, -15, -16, -17, -18, -19, -19, -18,
            -15, -13, -10, -7, -5, -6, -7, -8, -7, -5, -1, 2, 7, 11, 13, 15, 18, 21, 24, 27,
            28, 28, 27, 25, 23, 21, 20, 20, 19, 17, 15, 11, 9, 7, 6, 5, 4, 4, 2, 2,
            0, 0, 0, 0, 0, 1, 1, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0,
            0, 0, 0, 1, 1, 0, 0, 0, 0, 0, 0, 0, -1, -1, -1, -1, -1, -1, -1, -2,
            -2, -2, -2, -2, -2, -1, -1, -1, -2, -2, -2, -1, 0, 1, 1, 0, 0, -1, -1, -1,
            0, 0, 0, 0, 0, 0, -1, 0, 0, 1, 1, 1, 0, 0, -1, -1, 0, 0, 0, 0,
            0, 0, -1, -1, 0, 1, 2, 1, 0, -2, -2, 0, 0, 2, 1, 0, -1, -2, 0, 0,
            0, 0, 0, 0, 0, 0, -1, -1, -1, -1, 0, 0, 0, -1, -3, -2, 0, 1, 1, 1,
            0, -2, -2, -1, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 1, 0, 0, 0,
            0, -1, -1, -1, 0, 0, 0, 1, 1, 1, 0, 0, -1, -1, 0, 0, 1, 1, 1, 0,
            -1, -2, -1, 0, 1, 2, 2, 1, 0, -1, -2, -2, -1, 0, 1, 1, 0, 0, -1, -1,
            0, 0, 0, 0, 0, -1, -2, -3, -3, -1, 0, 1, 2, 2, 0, 0, -2, -2, -2, -2,
            0, 0, 0, 0, 0, 0, 1, 1, 2, 2, 1, 0, 0, -1, -1, -1, 0, 0, 0, 0,
            0, 1, 2, 2, 2, 1, 0, 0, 0, -1, 0, 0, 0, 0, 0, 0, 0, 0, -1, 0,
            0, 0, -1, -1, -1, 0, 0, 0, 0, -1, 0, 0, 1, 2, 3, 3, 3, 2, 1, 0,
            0, -1, -2, -2, -2, -3, -4, -5, -5, -4, -4, -3, -4, -5, -6, -7, -8, -9, -9, -10,
            -10, -11, -12, -13, -14, -14, -14, -13, -13, -14, -15, -16, -16, -15, -15, -15, -15, -14, -12, -11,
            -9, -8, -7, -1, 2, 7, 11, 13, 15, 18, 21,
        };
    }

    private static byte[] wave064() {
        return new byte[] {
            0, 0, 0, 0, 0, 0, 0, 0, 0, 0, -1, -1, -1, -2, -3, -4, -4, -4, 6, 24,
            31, 27, 16, 11, 11, 8, 1, -3, -4, -1, 1, 2, 1, 0, 0, 0, -1, -4, -6, -4,
            -4, -5, -4, -2, 0, 1, 0, -1, -2, -1, 0, 0, 0, 0, 0, 0, 0, 0, -1, -1,
            -1, -1, 0, 0, 0, 0, 0, 0, 0, -1, -1, 0, 0, -1, -1, 0, 0, 0, 0, -1,
            -1, 0, -1, -2, -1, 1, 2, -3, -10, -13, -14, -13, -15, -19, -15, -3, -2, -1, 5, 19,
            30, 26, 15, 14, 12, 6, 0, -5, -8, -6, -4, -4, -3, -4, -4, -2, -1, -1, 0, -1,
            0, 0, 1, 0, 0, 2, 1, 1, -1, -1, -1, 0, 0, 0, 0, 0, 0, 0, 0, -1,
            -2, -1, 0, 0, -1, 0, 0, 0, 0, -1, 0, 0, 0, 0, 0, -1, 0, 0, 0, -1,
            -1, 0, 1, -1, -2, -2, -1, 4, 3, -2, -6, -7, -9, -11, -18, -18, -10, -11, -2, -1,
            5, 19, 30, 26, 15, 14,
        };
    }

    private static byte[] wave065() {
        return new byte[] {
            0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, -1, -3, -1, 6, 12, 9, 0,
            -7, -5, 0, 5, 6, 1, -2, -4, -2, 0, 1, 0, -1, -2, -3, -2, -1, -1, 0, 0,
            0, 0, 0, 0, -2, -13, -20, -14, 8, 31, 28, 8, -5, -5, 0, 3, 0, -4, -8, -8,
            -4, 0, 2, 1, -1, -3, -3, 0, 2, 2, 1, 1, 1, 2, 0, -1, -4, -4, -1, 3,
            4, 1, -2, -3, -1, 0, -6, -17, -14, 8, 31, 28, 8, -5, -5, 0,
        };
    }

    private static byte[] wave066() {
        return new byte[] {
            0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, -2, -2, -3,
            -6, -8, 4, 25, 31, 21, 0, -13, -15, -11, -10, -8, -3, 0, 2, 2, 0, -1, -3, -3,
            -3, -3, 5, 18, 24, 18, 0, -16, -20, -14, -1, 2, -1, -5, -5, 0, 3, 2, -1, -3,
            -3, 5, 18, 24, 18, 0, -16, -20,
        };
    }

    private static byte[] wave067() {
        return new byte[] {
            0, 0, 2, 4, 1, -2, -4, -2, -1, -2, -1, 0, 5, 13, 10, 3, 0, 0, 1, 0,
            -10, -15, -10, -6, -5, -5, -4, -2, 8, 15, 8, 2, -1, -2, -2, 0, 0, -6, -17, -12,
            -5, -1, 5, 15, 13, 7, 3, 2, 3, 4, 3, 1, -11, -18, -11, -5, -1, -1, -1, 0,
            5, 6, 8, 9, 7, -4, -15, -11, 6, 15, 5, -2, -1, 4, 7, 6, 4, 2, 0, -1,
            -2, 0, 0, -4, -16, -14, -6, -4, -2, 3, 15, 16, -3, -14, -6, -2, 0, 0, 0, 0,
            0, 0, 4, 12, 14, 7, 0, -7, 4, 8, -2, -15, -14, -4, 3, -3, -4, -4, -4, -5,
            10, 28, 19, 11, 7, 5, 5, 3, 3, -18, -31, -12, -3, -2, 9, 24, 10, -13, -14, -2,
            1, -2, 0, 0, 0, 0, 0, 0, 0, 0, 2, 4, 1, -2, -4, -2,
        };
    }

    private static byte[] wave068() {
        return new byte[] {
            0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0,
            0, 0, 0, 0, 1, 1, 1, 1, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0,
            0, 0, 0, 0, 0, 0, -1, -2, -2, -2, -1, -1, -1, -1, -2, -2, -3, -4, -5, -5,
            -4, -3, -3, -1, 0, 3, 7, 13, 22, 31, 31, 27, 14, 0, -10, -15, -13, -6, 0, 6,
            9, 9, 7, 6, 6, 6, 3, -1, -7, -11, -13, -11, -9, -6, -3, -2, -2, -5, -9, -15,
            -21, -30, -31, -31, -30, -17, 0, 15, 27, 31, 31, 28, 18, 5, -6, -15, -18, -17, -11, -2,
            6, 14, 18, 17, 15, 11, 6, 0, -5, -10, -12, -13, -11, -7, -3, 0, 0, 0, -2, -5,
            -8, -12, -18, -25, -31, -31, -26, 0, 15, 27, 31, 31, 28, 18, 5,
        };
    }

    private static byte[] wave069() {
        return new byte[] {
            0, 0, 2, 4, 1, -2, -4, -2, -1, -2, -1, 0, 5, 13, 10, 3, 0, 0, 1, 0,
            -10, -15, -10, -6, -5, -5, -4, -2, 8, 15, 8, 2, -1, -2, -2, 0, 0, -6, -17, -12,
            -5, -1, 5, 15, 13, 7, 3, 2, 3, 4, 3, 1, -11, -18, -11, -5, -1, -1, -1, 0,
            5, 6, 8, 9, 7, -4, -15, -11, 6, 15, 5, -2, -1, 4, 7, 6, 4, 2, 0, -1,
            -2, 0, 0, -4, -16, -14, -6, -4, -2, 3, 15, 16, -3, -14, -6, -2, 0, 0, 0, 0,
            0, 0, 4, 12, 14, 7, 0, -7, 4, 8, -2, -15, -14, -4, 3, -3, -4, -4, -4, -5,
            10, 28, 19, 11, 7, 5, 5, 3, 3, -18, -31, -12, -3, -2, 9, 24, 10, -13, -14, -2,
            1, -2, -1, 1, -8, -10, -7, -5, -1, 4, -2, -7, -4, -4, 1, 21, 20, 10, 6, 3,
            5, 4, 3, 1, 2, 0, 2, 3, 2, 4, 4, -19, -29, -9, -4, 3, 22, 12, -9, -11,
            -5, -1, 4, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0,
        };
    }

    private static byte[] wave070() {
        return new byte[] {
            7, 2, -3, -18, -15, -9, -15, -10, -12, -11, -9, -5, -9, -11, 1, 0, -9, -2, 0, 1,
            -5, -6, -6, -5, -8, -7, -19, -10, -6, -12, -13, -3, 3, -7, -4, -4, -1, 0, -5, -18,
            -12, 2, 5, -7, -10, 4, 7, 3, -1, 11, 20, 7, 6, 6, 11, 2, -1, -4, 6, 12,
            12, 26, 25, 13, 5, 12, 7, 3, 14, -5, -10, 5, 5, 0, -1, 0, 2, 10, 27, 23,
            19, 20, 11, 7, 2, -3, -18, -15, -9, -15, -10,
        };
    }

    private static byte[] wave071() {
        return new byte[] {
            0, 6, 17, 16, -6, -14, -5, -3, -1, 0, 0, 0, 0, 0, 5, 12, 13, 4, -2, -8,
            4, 6, -5, -16, -12, -1, 4, -3, -2, -2, -3, -4, 12, 29, 15, 8, 5, 2, 1, 0,
            0, -22, -31, -6, -1, 0, 13, 27, 8, -16, -13, -1, 0, -4, 0, 2, -9, -8, -5, -4,
            0, 6, -2, -6, -2, -4, 2, 23, 18, 7, 5, 1, 3, 2, 0, 0, 1, 0, 2, 2,
            2, 4, 3, -22, -28, -4, -2, 5, 26, 10, -11, -9, -4, -2, 4, -2, -7, -2, -5, -6,
            -7, -5, -1, -3, -4, 0, -2, -6, 14, 28, 12, 7, 3, 0, 0, 3, 1, -1, -12, 0,
            7, -12, 0, 12, 0, -25, -26, -7, 4, 13, 15, 11, 3, 3, 3, 4, -2, -4, -6, -9,
            -8, -9, -8, -4, -4, -7, -3, -2, -6, 14, 28, 12, 7, 3, 0,
        };
    }

    private static byte[] wave072() {
        return new byte[] {
            0, 17, -6, -5, -1, 0, 0, 5, 13, -3, 4, -5, -12, 4, -2, -3, 13, 15, 5, 1,
            0, -31, -1, 13, 8, -13, 0, 0, -9, -5, 0, -2, -2, 2, 18, 5, 3, 0, 1, 2,
            2, 3, -28, -2, 26, -11, -4, 4, -7, -5, -7, -1, -4, -2, 15, 12, 3, 0, 1, -12,
            6, 0, -1, -26, 4, 15, 3, 3, -2, -6, -8, -8, -4, -2, 15, 12, 3, 0, 1, -12,
            6,
        };
    }

    private static byte[] wave073() {
        return new byte[] {
            0, 0, -1, 10, 0, -6, 4, 0, 0, 0, 8, 3, -9, 1, 9, 0, 0, 2, 0, -9,
            18, -4, 0, 12, 4, -10, -5, 16, 1, -31, 14, -7, -8, 0, -2, 12, 1, 2, -6, 21,
            -8, -7, -6, -5, 14, 0, -9, 2, -4, 3, -4, -8, -5, 14, 0, -9, 2, -4, 3, -4,
        };
    }

    private static byte[] wave074() {
        return new byte[] {
            0, 2, 5, 8, 10, 12, 14, 15, 16, 18, 19, 20, 20, 21, 22, 23, 23, 24, 24, 22,
            16, 14, 18, 21, 22, 23, 24, 25, 25, 26, 26, 26, 27, 27, 27, 27, 27, 25, 18, 9,
            2, -1, -5, -8, -10, -12, -14, -14, -13, -9, -1, 4, 7, 10, 12, 14, 16, 17, 18, 19,
            19, 20, 12, 2, -2, -6, -9, -6, 2, 7, 10, 12, 14, 16, 17, 18, 19, 20, 20, 21,
            21, 21, 22, 22, 22, 12, 2, -1, -5, -9, -12, -14, -16, -17, -19, -20, -21, -22, -23, -24,
            -25, -25, -26, -27, -27, -28, -28, -29, -29, -29, -30, -30, -30, -30, -30, -31, -31, -31, -31, -31,
            -30, -19, -10, -5, -1, 2, 5, 7, 9, 11, 13, 14, 15, 16, 17, 18, 19, 20, 20, 20,
            11, 1, -2, -6, -9, -12, -14, -16, -17, -19, -16, -5, 0, 5, 8, 10, 13, 15, 16, 17,
            18, 19, 20, 21, 21, 22, 23, 23, 24, 24, 24, 24, 24, 15, 5, 0, -3, -7, -10, -12,
            -14, -16, -17, -19, -19, -21, -21, -22, -23, -24, -24, -25, -25, -26, -26, -27, -27, -27, -27, -28,
            -21, -10, -5, 0, 2, 6, 8, 10, 12, 14, 15, 16, 17, 18, 19, 20, 20, 21, 21, 22,
            23, 23, 24, 24, 24, 24, 25, 23, 12, 4, 0, -4, -7, -10, -12, -14, -16, -17, -18, -20,
            -20, -21, -22, -23, -23, -24, -25, -25, -26, -26, -26, -27, -27, -27, -28, -28, -28, -29, -29, -29,
            -29, -29, -29, -29, -29, -29, -29, -28, -18, 0, 2, 5, 8, 10, 12, 14, 15,
        };
    }

    private static byte[] wave075() {
        return new byte[] {
            1, 5, 8, 11, 13, 13, 3, -5, -9, -13, -16, -18, -21, -22, -23, -24, -25, -22, -9, -2,
            2, 6, 10, 12, 14, 16, 18, 19, 21, 21, 23, 22, 11, 1, -3, -8, -11, -14, -16, -18,
            -19, -21, -22, -23, -24, -25, -26, -26, -27, -27, -28, -23, -9, -3, 2, 5, 9, 12, 14, 16,
            18, 19, 21, 21, 23, 13, 2, -2, -7, -10, -13, -15, -17, -19, -20, -21, -23, -23, -24, -25,
            -26, -22, -9, -2, 3, 7, 4, -5, -10, -14, -9, 0, 6, 10, 13, 16, 18, 19, 21, 22,
            23, 24, 25, 22, 9, 2, -3, -6, -10, -12, -15, -16, -18, -19, -19, -8, 1, 6, 10, 13,
            16, 18, 20, 21, 23, 23, 25, 25, 26, 27, 27, 28, 29, 29, 29, 30, 30, 30, 31, 31,
            31, 31, 30, 18, 8, 2, -2, -6, -9, -11, -14, -16, -18, -19, -21, -22, -23, -24, -25, -25,
            -26, -27, -28, -27, -24, -16, 1, 5, 8, 11, 13, 13, 3, -5,
        };
    }

    private static byte[] wave076() {
        return new byte[] {
            1, 7, 12, 8, -3, -9, 0, 10, 14, 18, 20, 23, 25, 14, 2, -3, -8, -11, -15, -17,
            -17, -4, 6, 11, 15, 19, 22, 21, 8, 0, -6, -10, -13, -16, -16, -3, 7, 8, -3, -10,
            -13, -16, -12, 2, 8, 14, 17, 21, 22, 25, 14, 2, -3, -7, -12, -5, 8, 13, 18, 21,
            24, 26, 28, 29, 31, 22, 8, 1, -4, -8, -12, -14, -17, -18, -21, -22, -23, -24, -25, -26,
            -27, 1, 7, 12, 8, -3, -9, 0, 10,
        };
    }

    private static byte[] wave077() {
        return new byte[] {
            0, 7, 13, 3, -11, -16, -22, -10, 3, 10, 15, 21, 14, -3, -10, -18, -10, 5, 12, 18,
            21, 25, 12, -2, -10, -5, 10, 16, 21, 24, 29, 21, 3, -5, -12, -18, -21, -25, -27, -31,
            0, 7, 13, 3, -11, -16, -22, -10,
        };
    }

    private static byte[] wave078() {
        return new byte[] {
            0, 9, 15, 20, 24, 28, 31, 31, 13, -1, -8, -15, -20, -25, -26, -10, 5, -3, -16, 0,
            9, 15, 20, 24, 28, 31, 31,
        };
    }

    private static byte[] wave079() {
        return new byte[] {
            1, 24, 26, 28, 24, 13, -23, -23, -15, 1, 24, 26, 28, 24, 13, -23, -23,
        };
    }

    private static byte[] wave080() {
        return new byte[] {
            -2, 0, 1, 1, 0, -3, -6, -8, -7, -8, -9, -7, -1, 5, 9, 8, 10, 13, 16, 17,
            14, 7, 0, -3, -3, -6, -11, -15, -16, -16, -13, -6, 0, 3, 3, 6, 12, 15, 16, 17,
            17, 15, 11, 8, 6, 4, 0, -4, -9, -14, -17, -19, -20, -22, -23, -23, -22, -20, -16, -7,
            3, 8, 10, 13, 19, 23, 24, 24, 21, 16, 9, 4, 1, -2, -7, -10, -11, -11, -9, -7,
            -4, -1, 1, 4, 6, 9, 11, 12, 13, 11, 5, -1, -5, -7, -9, -13, -16, -18, -19, -19,
            -15, -8, -1, 2, 3, 7, 12, 15, 17, 17, 13, 6, 0, -1, -2, -6, -11, -14, -13, -8,
            -1, 1, 1, 2, 6, 10, 10, 5, -1, -5, -5, -4, -8, -12, -14, -12, -6, 1, 5, 5,
            5, 10, 14, 13, 8, 0, -3, -2, -3, -7, -9, -6, 1, 5, 4, 4, 7, 10, 11, 8,
            1, -4, -6, -6, -8, -12, -15, -15, -12, -7, -1, 2, 4, 6, 10, 14, 15, 12, 6, 0,
            -2, -2, -5, -10, -13, -14, -14, -10, -2, 4, 4, 4, 8, 13, 16, 15, 13, 8, 1, -2,
            -2, -2, -3, -1, 0, 0, -4, -8, -12, -13, -13, -13, -14, -13, -9, 0, 6, 8, 8, 12,
            16, 17, 14, 8, 2, 0, 0, -3, -7, -11, -11, -10, -8, -6, -3, 0, 4, 7, 10, 11,
            12, 12, 10, 8, 5, 2, -1, -4, -7, -8, -8, -7, -4, 0, 3, 4, 6, 8, 11, 12,
            12, 9, 2, -4, -7, -7, -10, -14, -17, -18, -19, -19, -17, -13, -7, 0, 4, 8, 11, 15,
            18, 20, 21, 22, 22, 22, 20, 19, 17, 15, 12, 9, 4, -4, -15, -21, -21, -23, -27, -31,
            -31, -28, -18, -8, -5, -5, -1, 6, 11, 13, 14, 11, 2, -3, -2, -1, -6, -12, -14, -14,
            -16, -17, -12, -2, 3, 3, 3, 8, 13, 15, 16, 17, 12, 2, -3, -3, -3, -8, -14, -16,
            -16, -17, -18, -14, -4, 3, 4, 4, 9, 15, 18, 19, 20, 19, 12, 2, -2, -1, -3, -9,
            -14, -15, -16, -18, -18, -12, -2, 4, 4, 5, 10, 16, 18, 19, 20, 20, 13, 3, -1, 0,
            -2, -8, -14, -16, -16, -18, -17, -10, 0, 4, 3, 5, 12, 16, 18, 19, 20, 20, 13, 3,
            -2, -2, -3, -9, -15, -17, -18, -19, -19, -13, -3, 3, 3, 4, 10, 16, 18, 19, 20, 19,
            13, 2, -2, -1, -3, -9, -14, -16, -17, -18, -15, -5, 2, 2, 2, 7, 13, 16, 17, 18,
            18, 14, 4, -2, -3, -3, -8, -14, -17, -18, -18, -16, -7, 0, 2, 1, 5, 11, 15, 16,
            17, 18, 13, 3, -3, -3, -3, -9, -14, -17, -18, -19, -19, -14, -4, 2, 3, 4, 9, 14,
            17, 18, 19, 20, 20, 16, 7, -2, -5, -6, -10, -16, -20, -21, -22, -20, -13, -4, 0, 0,
            2, 9, 13, 14, 13, 7, 1, -1, 0, -2, -6, -7, -2, 3, 5, 3, 4, 7, 9, 7,
            1, -4, -7, -8, -9, -12, -15, -17, -17, -17, -14, -7, 2, 6, 6, 9, 14, 18, 20, 20,
            20, 17, 8, 0, -2, -3, -7, -13, -17, -18, -19, -19, -14, -5, 0, 1, 3, 8, 13, 16,
            17, 19, 20, 17, 11, 3, -2, -4, -7, -11, -16, -19, -20, -21, -21, -19, -11, -2, 2, 4,
            7, 12, 17, 19, 20, 18, 12, 4, 0, 0, -3, -8, -12, -12, -9, -2, 1, 1, 1, 5,
            9, 11, 12, 11, 7, 0, -5, -6, -6, -10, -14, -17, -17, -18, -17, -10, 0, 4, 4, 6,
            11, 16, 18, 19, 19, 14, 5, -1, -2, -3, -7, -13, -16, -17, -18, -10, 0, 4, 4, 6,
            11, 16, 18,
        };
    }

    private static byte[] wave081() {
        return new byte[] {
            0, 0, 0, 0, 0, 0, 1, 1, 2, 2, 2, 2, 2, 3, 3, 3, 4, 4, 4, 5,
            5, 5, 5, 5, 5, 5, 5, 5, 5, 5, 5, 5, 5, 5, 5, 5, 5, 5, 5, 5,
            5, 5, 5, 5, 5, 5, 5, 5, 6, 6, 6, 6, 6, 6, 6, 7, 7, 7, 7, 7,
            7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7,
            7, 7, 7, 8, 8, 8, 8, 8, 8, 8, 8, 8, 8, 8, 8, 7, 7, 7, 7, 6,
            6, 5, 5, 5, 5, 4, 3, 2, 2, 2, 1, 0, 0, 0, 0, -1, -1, -1, -1, -1,
            -1, -1, -1, -2, -3, -5, -7, -10, -12, -15, -19, -21, -24, -26, -28, -30, -30, -31, -30, -30,
            -29, -27, -25, -23, -21, -18, -16, -14, -12, -11, -10, -8, -7, -7, -6, -5, -5, -5, -4, -4,
            -3, -3, -2, -2, -2, -2, -1, -1, 0, 0, 0, 0, 0, 0, 1, 1,
        };
    }

    private static byte[] wave082() {
        return new byte[] {
            0, 0, 1, 2, 3, 4, 5, 5, 6, 6, 5, 5, 5, 5, 5, 5, 6, 6, 6, 5,
            5, 4, 3, 3, 5, 7, 10, 13, 13, 8, -1, -13, -25, -31, -31, -26, -19, -12, -7, -4,
            -2, 0, 0, 1, 2, 3, 4, 5, 5,
        };
    }

    private static byte[] wave083() {
        return new byte[] {
            0, 2, 4, 6, 7, 8, 8, 8, 8, 8, 7, 6, 5, -2, -23, -31, -16, 0, 2, 4,
            6, 7, 8, 8, 8,
        };
    }

    private static byte[] wave084() {
        return new byte[] {
            0, 0, 0, 0, 0, 0, 0, 0, 0, 1, 1, 1, 1, 1, 2, 2, 2, 2, 3, 3,
            3, 3, 4, 4, 4, 5, 5, 6, 6, 6, 7, 7, 7, 7, 8, 8, 9, 9, 10, 11,
            11, 12, 12, 13, 13, 13, 14, 15, 16, 16, 17, 17, 18, 19, 19, 20, 21, 22, 23, 23,
            23, 23, 23, 23, 23, 22, 22, 22, 22, 21, 22, 21, 21, 20, 21, 19, 19, -5, 3, 15,
            7, 10, 10, 8, 3, 0, 1, 0, 2, -6, -8, -3, -13, -18, -14, -4, -8, -14, -17, -24,
            -30, -30, -30, -30, -30, -30, -30, -29, -30, -29, -29, -29, -28, -6, -5, -6, -25, -30, -11, -5,
            -24, -3, -5, -4, -5, -4, -6, -25, -29, -28, -29, -28, -28, -28, -28, -28, -28, -27, -27, -27,
            -27, -27, -26, -26, -26, -26, -26, -26, -25, -25, -25, -25, -25, -22, -18, -17, -15, -13, -10, -9,
            -8, -5, -2, -3, 0, 2, 3, 4, 6, 10, 8, 6, 18, 13, 13, 22, 19, 20, 18, 22,
            27, 18, 23, 24, 26, 31, 26, 29, 29, 22, 28, 30, 29, 23, 28, 24, 25, 31, 27, 16,
            18, 29, 22, 17, 24, 11, 3, 22, 23, 23, 12, 7, 4, 25, 6, 4, 5, -5, 5, 0,
            10, 16, -6, -2, -13, 4, 17, -18, -19, -11, 0, 1, -5, 7, -12, -21, -12, -6, 2, -10,
            -22, -19, -8, 7, -10, -11, -5, -14, -13, -11, -2, -6, -17, -17, -8, 1, 0, -15, -8, -1,
            -6, -7, -7, -11, -9, -4, 1, 5, 7, -2, -9, -4, 4, 2, -1, -2, -4, -1, 5, 8,
            7, 5, 2, 0, 4, 8, 6, 5, 4, 3, 7, 8, 10, 8, 10, 11, 8, 9, 9, 8,
            10, 9, 11, 11, 8, 8, 9, 10, 11, 9, 9, 11, 12, 14, 11, 14, 14, 7, 9, 10,
            14, 13, 8, 11, 13, 10, 12, 10, 13, 10, 8, 9, 11, 12, 8, 7, 9, 6, 8, 6,
            6, 10, 5, 5, 5, 5, 7, 2, 2, 4, 2, 1, -1, 2, 3, -2, 0, -2, -1, 1,
            -5, -2, 0, -4, -5, -5, -2, -6, -8, -2, -7, -7, -7, -6, -8, -7, -8, -11, -9, -6,
            -10, -11, -5, -9, -12, -10, -12, -9, -11, -11, -10, -10, -9, -16, -8, -6, -19, -7, -10, -13,
            -7, -11, -10, -12, -9, -8, -15, -6, -9, -13, -8, -12, -6, -9, -8, -5, -9, -9, -9, -7,
            -6, -10, -6, -7, -7, -5, -4, -2, -6, -7, -4, -8, -6, -3, -7, -7, -3, -3, -8, -5,
            -3, -8, -8, -2, -3, -10, -8, -4, -1, -2, -9, -12, -5, -4, -7, -8, -5, -8, -10, -7,
            -4, -2, -8, -16, -13, -4, -4, -12, -11, -5, -9, -8, -4, -6, -11, -12, -10, -4, -1, -7,
            -13, -9, -1, -2, -4, -7, -11, -7, -2, 0, 1, -5, -7, -6, 1, 6, 3, -1, -7, -4,
            6, 9, 8, 2, -3, 1, 6, 9, 9, 4, 1, 0, 7, 13, 11, 6, 2, 7, 8, 6,
            5, 2, 5, 10, 10, 13, 9, 5, 2, 4, 11, 4, -5, -3, 0, 9, 8, 7, 3, -8,
            -6, -2, 3, 5, -3, -10, -7, -1, 0, 0, -1, -4, -7, -9, -8, -6, -6, -10, -9, -3,
            -4, -4, -8, -7, -11, -15, -12, -17, -11, -6, -11, -5, -4, -8, -13, -15, -6, -13, -13, -10,
            -13, -7, -7, -10, -5, -7, -10, -13, -9, -9, -12, -9, -10, -10, -4, -7, -5, -1, -3, -7,
            -6, -2, -6, -7, -1, -2, -3, -2, -1, 0, 2, 0, -2, -1, 2, 3, 2, 4, 4, 0,
            2, 2, 5, 8, 4, 5, 8, 8, 7, 9, 11, 6, 4, 10, 8, 5, 9, 10, 6, 6,
            12, 8, 7, 11, 10, 9, 12, 10, 8, 11, 12, 10, 10, 11, 11, 11, 11, 12, 15, 13,
            7, 10, 14, 13, 9, 11, 15, 7, 7, 12, 11, 12, 9, 5, 9, 14, 12, 3, 6, 12,
            4, 2, 7, 12, 10, 1, -1, 5, 9, 4, 0, 4, 3, 1, 0, 2, 4, 1, -3, -1,
            1, 1, -3, -4, 0, -1, -3, -4, -4, -3, -4, -2, -3, -5, -7, -7, -5, -1, -3, -7,
            -9, -9, -6, -3, -2, -9, -13, -9, -5, -4, -4, -7, -9, -10, -8, -7, -3, -6, -15, -9,
            -3, -4, -4, -9, -11, -6, -4, -5, -8, -8, -9, -9, -1, 0, -6, -12, -9, -3, 0, -2,
            -7, -10, -7, -4, 1, 2, -3, -11, -10, -1, 1, -1, -3, -9, -9, -1, -1, -2, -2, -5,
            -11, -6, 1, -3, -8, -4, -4, -7, -4, -4, -5, -3, -8, -11, -2, -2, -12, -12, -4, -5,
            -7, -8, -8, -6, -7, -13, -11, -1, -3, -15, -13, -2, -4, -7, -6, -9, -11, -10, -7, -1,
            0, -7, -14, -9, 0, -1, -4, -5, -8, -5, 1, 2, 1, -4, -7, -5, 4, 10, 4, -1,
            -4, 0, 8, 12, 9, 1, -3, 2, 8, 11, 9, 4, 1, 1, 10, 16, 13, 4, 0, 7,
            9, 7, 6, 3, 6, 13, 12, 12, 7, 2, -1, 3, 13, 5, -9, -5, 1, 12, 9, 5,
            0, -12, -9, -2, 5, 7, -5, -14, -8, 1, 2, 0, -3, -6, -9, -12, -9, -5, -5, -11,
            -11, -2, -3, -5, -10, -9, -12, -17, -13, -19, -10, -4, -11, -5, -3, -9, -16, -16, -4, -12,
            -14, -10, -13, -5, -6, -10, -3, -6, -11, -15, -8, -8, -13, -9, -10, -10, -2, -6, -5, 0,
            -1, -8, -7, 0, -5, -7, 0, 0, -2, -1, 0, 2, 0, -2, -1, 2,
        };
    }

    private static byte[] wave085() {
        return new byte[] {
            0, 0, 0, 0, 0, 0, 1, 2, 3, 4, 5, 7, 8, 10, 11, 13, 15, 17, 19, 21,
            23, 26, 28, 26, 25, 24, 23, 21, 9, 5, 2, -6, -6, -20, -12, -28, -31, -31, -31, -31,
            -2, -12, -20, 0, -7, -31, -31, -28, -25, -25, -27, -27, -27, -22, -12, -5, 0, 7, 5, 6,
            12, 12, 6, 7, 14, 14, 8, 3, 0, 10, 0, 0, -6, 3, 3, 8, 0, -1, 9, 6,
            -1, -3, 5, 5, -4, 3, 3, 7, 1, 3, 1, 6, 6, -3, 3, 8, 3, 4, 11, 0,
            10, 14, 5, 13, 11, 8, 18, 20, 8, 9, 16, 11, 15, 11, 11, 13, 17, 12, 10, 9,
            8, 6, 2, 5, 6, 5, 0, 2, 2, 0, -1, 1, 0, 0, 0, 2, 0, 3, 4, 4,
            5, 2, 4, 1, 3, 0, 0, -1, -6, -7, -15, -14, -19, -10, -18, -22, -17, -20, -18, -28,
            -20, -23, -17, -27, -21, -20, -13, -18, -18, -22, -20, -14, -15, -19, -16, -10, -9, -9, -6, -5,
            -6, -4, 0, 7, 0, 1, 4, 9, 6, 6, 9, 8, 7, 13, 15, 11, 8, 8, 10, 16,
            11, 7, 6, 13, 9, 9, 6, 7, 12, 4, 2, 1, 8, 2, 3, 3, 6, 5, 4, 7,
            13, 8, 11, 8, 16, 8, 13, 6, 10, 5, 5, 3, 0, -8, -6, -9, -13, -11, -17, -21,
            -20, -16, -16, -20, -16, -15, -17, -22, -16, -4, -14, -19, -23, -6, -14, -15, -12, -8, -10, -5,
            -2, -4, -3, -6, 0, 0, 7, 0, 1, 4, 9, 6, 6,
        };
    }

    private static byte[] wave086() {
        return new byte[] {
            -1, 0, 0, 1, 2, 3, 4, 4, 5, 6, 7, 8, 8, 9, 10, 11, 12, 12, 14, 14,
            15, 16, 17, 17, 18, 19, 20, 20, 22, 22, 23, 23, 25, 25, 27, 26, 31, 21, -31, -27,
            -28, -26, -26, -24, -24, -23, -23, -21, -21, -20, -19, -18, -18, -17, -16, -15, -14, -13, -13, -12,
            -11, -10, -9, -9, -8, -7, -6, -5, -5, -4, -3, -2, -1, 0, 0, 1, 2, 3, 4, 4,
        };
    }

    private static byte[] wave087() {
        return new byte[] {
            1, 2, 4, 6, 8, 10, 12, 14, 16, 18, 20, 21, 23, 25, 27, 29, 31, -30, -28, -26,
            -24, -22, -20, -18, -16, -15, -12, -11, -9, -7, -5, -3, -1, 1, 2, 4, 6, 8, 10, 12,
            14,
        };
    }

    private static byte[] wave088() {
        return new byte[] {
            -8, -11, -14, -16, -16, -14, -11, 31, 26, 21, 16, 10, 5, 0, -4, -8, -11, -14, -16, -16,
            -14, -11, 31,
        };
    }

    private static byte[] wave089() {
        return new byte[] {
            0, 1, 3, 4, 5, 7, 8, 9, 10, 12, 13, 14, 15, 17, 18, 19, 21, 22, 23, 24,
            26, 27, 28, 30, 31, -31, -30, -28, -27, -26, -24, -23, -22, -21, -19, -18, -17, -15, -14, -13,
            -12, -10, -9, -8, -7, -5, -4, -3, -2, 0, 1, 3, 4, 5, 7, 8, 9,
        };
    }

    private static byte[] wave090() {
        return new byte[] {
            2, 10, 13, 12, 13, 16, 20, 23, 22, 19, 15, 13, 12, 14, 16, 18, 16, 10, 1, -6,
            -10, -8, -5, -3, -1, 2, 9, 15, 21, 24, 26, 25, 24, 22, 21, 19, 16, 12, 8, 2,
            -4, -11, -19, -26, -31, -30, -22, -12, -4, 0, 3, 5, 7, 4, 1, -3, -5, -4, -2, -2,
            -3, -4, -4, -5, -7, -11, -18, -25, -25, -16, -8, -5, -12, -23, -31, -30, -22, -12, -7, -8,
            -13, -18, -18, -10, 2, 10, 13, 12, 13, 16, 20, 23,
        };
    }

    private static byte[] wave091() {
        return new byte[] {
            1, 6, 3, 0, 2, 7, 6, -1, -12, -20, -17, 0, 16, 18, 10, -3, -12, -7, 5, 14,
            19, 24, 28, 30, 26, 14, 0, -4, 0, 7, 7, -1, -17, -30, -31, -19, -10, -9, -16, -25,
            1, 6, 3, 0, 2, 7, 6, -1,
        };
    }

    private static byte[] wave092() {
        return new byte[] {
            0, 3, 4, 5, 3, 4, 9, 20, 31, 31, 17, 0, -11, -14, -10, -10, -14, -17, -20, 0,
            3, 4, 5, 3, 4, 9, 20,
        };
    }

    private static byte[] wave093() {
        return new byte[] {
            5, 18, 1, -9, 3, 15, 14, 3, -14, 5, 18, 1, -9, 3, 15, 14, 3,
        };
    }

    private static byte[] wave094() {
        return new byte[] {
            0, 3, 9, 14, 17, 19, 19, 17, 15, 12, 11, 12, 14, 17, 20, 21, 22, 21, 20, 18,
            16, 13, 10, 8, 7, 7, 7, 7, 6, 5, 4, 4, 5, 6, 8, 9, 10, 13, 17, 20,
            22, 23, 23, 23, 24, 27, 29, 31, 31, 28, 25, 23, 21, 20, 21, 21, 23, 24, 24, 22,
            21, 19, 16, 12, 8, 1, -4, -10, -14, -16, -18, -19, -20, -21, -21, -20, -20, -20, -20, -21,
            -23, -23, -22, -19, -15, -12, -8, -5, -3, -1, -1, -3, -5, -7, -9, -10, -10, -10, -11, -13,
            -15, -18, -20, -23, -25, -28, -29, -29, -29, -29, -28, -28, -27, -26, -27, -25, -21, -17, -11, 0,
            3, 9, 14, 17, 19, 19, 17,
        };
    }

    private static byte[] wave095() {
        return new byte[] {
            11, 0, -4, -9, -12, -11, -7, 6, 21, 24, 20, 9, 1, 0, -6, -4, 3, 9, 5, -1,
            -6, -13, -13, -12, -16, -22, -18, -9, -6, -6, -6, -7, -8, -10, -8, 1, 12, 20, 24, 26,
            22, 14, 5, -4, -7, -10, -14, -12, -6, 5, 18, 24, 22, 14, 5, 0, -4, -4, 0, 5,
            5, 0, -5, -13, -15, -11, -13, -18, -17, -9, -5, -7, -8, -9, -8, -9, -7, 0, 10, 16,
            19, 23, 20, 13, 5, -2, -7, -9, -12, -9, -5, 3, 14, 22, 24, 19, 12, 5, -1, -2,
            0, 1, 3, 0, -4, -12, -16, -13, -13, -15, -16, -11, -6, -8, -9, -12, -10, -6, -4, 0,
            7, 15, 17, 20, 18, 13, 5, -1, -6, -8, -11, -8, -3, 2, 10, 17, 22, 22, 15, 9,
            2, 1, 0, 0, 0, 0, -4, -11, -14, -12, -13, -13, -13, -10, -7, -9, -10, -13, -12, -4,
            -2, -1, 3, 11, 14, 17, 15, 11, 4, -1, -4, -6, -10, -6, -2, 2, 8, 12, 20, 24,
            18, 14, 9, 5, 2, -2, -3, -3, -6, -10, -13, -13, -14, -12, -11, -10, -9, -10, -11, -12,
            -13, -4, 1, 1, 2, 8, 13, 15, 11, 8, 5, -2, -5, -5, -7, -5, -1, 3, 8, 9,
            15, 22, 21, 15, 13, 10, 6, -1, -5, -5, -7, -9, -10, -13, -15, -13, -9, -8, -9, -12,
            -13, -11, -12, -6, 1, 4, 4, 6, 10, 11, 9, 7, 4, -1, -5, -5, -6, -4, 0, 4,
            9, 8, 12, 17, 18, 16, 17, 16, 8, 0, -6, -7, -6, -9, -11, -11, -14, -14, -10, -8,
            -8, -12, -15, -12, -10, -7, -1, 6, 8, 5, 8, 8, 8, 5, 3, 0, -4, -5, -7, -3,
            0, 6, 10, 8, 11, 13, 14, 17, 19, 19, 13, 3, -4, -9, -8, -8, -9, -10, -13, -15,
            -11, -7, -7, -11, -17, -13, -9, -7, -2, 4, 10, 6, 5, 5, 5, 4, 1, -1, -4, -7,
            -8, -2, 2, 6, 12, 11, 13, 12, 10, 15, 20, 23, 18, 7, -3, -8, -11, -8, -9, -11,
            -13, -15, -13, -10, -7, -9, -13, -15, -12, -8, -3, 4, 10, 7, 6, 6, 3, 1, 3, 0,
            -4, -7, -9, -3, 2, 6, 13, 14, 13, 12, 8, 12, 17, 22, 20, 10, 0, -7, -10, -9,
            -7, -12, -13, -13, -13, -12, -9, -7, -9, -14, -14, -8, -2, 3, 5, 6, 7, 8, 4, 0,
            1, 0, -6, -7, -9, -4, 1, 7, 12, 15, 16, 13, 8, 9, 15, 21, 21, 11, 2, -1,
            -7, -9, -7, -11, -15, -15, -13, -13, -12, -7, -5, -11, -15, -12, -4, 3, 4, 3, 8, 11,
            6, -2, 0, 0, -6, -7, -9, -7, -1, 6, 11, 14, 16, 16, 11, 9, 13, 19, 20, 11,
            5, 3, -2, -8, -9, -11, -13, -14, -13, -13, -15, -11, -3, -6, -15, -17, -8, 3, 3, 2,
            7, 12, 9, 0, -1, 0, -5, -6, -7, -7, -4, 4, 10, 12, 14, 16, 14, 11, 11, 15,
            18, 12, 6, 6, 2, -6, -10, -11, -12, -12, -13, -13, -15, -15, -5, -3, -10, -15, -12, 0,
            2, 0, 5, 13, 13, 2, -3, 0, -4, -7, -8, -8, -9, 0, 10, 11, 12, 17, 18, 15,
            12, 13, 15, 10, 5, 6, 8, -1, -8, -11, -13, -11, -12, -13, -16, -17, -8, -2, -7, -13,
            -13, -4, 1, 0, 3, 12, 14, 6, 0, -1, -3, -7, -8, -8, -10, -3, 8, 12, 11, 14,
            19, 17, 16, 14, 12, 9, 6, 6, 10, 4, -5, -9, -12, -11, -12, -15, -17, -19, -12, -5,
            -4, -8, -14, -11, -4, 0, 4, 12, 16, 9, 2, 0, -1, -7, -8, -8, -9, -6, 3, 12,
            12, 12, 18, 19, 18, 15, 8, 4, 4, 5, 10, 9, 0, -6, -12, -11, -11, -14, -18, -18,
            -15, -8, -4, -4, -12, -14, -9, -1, 6, 11, 14, 11, 5, 3, 0, -6, -9, -10, -10, -8,
            0, 9, 13, 12, 16, 20, 20, 17, 10, 3, 3, 6, 10, 11, 7, -3, -12, -11, -12, -15,
            -19, -20, -16, -10, -5, -3, -10, -16, -12, -3, 5, 11, 15, 11, 9, 7, 1, -4, -9, -12,
            -11, -7, -3, 5, 12, 13, 16, 21, 21, 17, 10, 1, 0, 4, 11, 14, 11, 1, -9, -11,
            -11, -15, -19, -21, -18, -12, -8, -4, -8, -16, -16, -7, 4, 12, 14, 12, 12, 12, 5, -4,
            -9, -14, -13, -7, -3, 1, 8, 13, 17, 20, 21, 17, 9, 2, 0, 4, 10, 15, 13, 4,
            -6, -11, -11, -14, -19, -21, -17, -12, -8, -8, -9, -15, -17, -9, 0, 10, 14, 13, 14, 15,
            9, 0, -8, -15, -16, -8, -2, 0, 4, 11, 19, 22, 18, 15, 8, 2, 1, 3, 9, 16,
            17, 7, -2, -11, -12, -14, -19, -20, -18, -12, -9, -10, -12, -15, -18, -12, -2, 8, 14, 15,
            17, 18, 12, 1, -6, -15, -18, -10, -2, 0, 0, 9, 20, 24, 17, 14, 8, 1, 2, 5,
            9, 16, 19, 9, -1, -10, -14, -14, -19, -20, -19, -13, -8, -10, -14, -18, -20, -13, -4, 4,
            13, 18, 20, 20, 16, 5, -5, -13, -18, -12, -4, 1, 0, 7, 17, 23, 19, 11, 4, 0,
            3, 8, 11, 14, 18, 11, 0, -8, -13, -15, -18, -19, -17, -12, -9, -12, -16, -21, -21, -15,
            -5, 3, 11, 20, 23, 22, 19, 7, -4, -11, -14, -13, -8, 0, 2, 6, 14, 20, 19, 11,
            3, 0, 5, 11, 13, 15, 17, 11, 1, -6, -12, -16, -18, -18, -16, -11, -10, -13, -18, -22,
            -23, -16, -6, 3, 10, 18, 25, 24, 22, 9, -2, -9, -12, -13, -10, -2, 1, 7, 13, 15,
            15, 10, 3, 0, 6, 11, 15, 18, 17, 11, 1, -5, -12, -17, -18, -15, -13, -12, -12, -14,
            -18, -24, -24, -19, -7, 2, 10, 17, 25, 27, 25, 13, 0, -9, -10, -12, -12, -4, 2, 7,
            11, 9, 10, 10, 4, 1, 6, 11, 17, 19, 18, 10, 1, -6, -13, -16, -17, -13, -12, -11,
            -13, -15, -19, -27, -26, -19, -9, 3, 11, 17, 23, 28, 27, 16, 1, -6, -7, -10, -11, -4,
            1, 6, 10, 6, 5, 6, 2, 2, 7, 13, 18, 21, 20, 11, 1, -7, -14, -16, -16, -12,
            -11, -12, -13, -16, -20, -28, -27, -19, -10, 2, 11, 16, 22, 29, 29, 18, 3, -6, -7, -8,
            -10, -5, 0, 6, 8, 4, 1, 1, 2, 4, 8, 15, 18, 21, 21, 12, 4, -5, -17, -19,
            -15, -10, -10, -12, -11, -17, -21, -29, -31, -20, -9, 1, 9, 15, 21, 28, 30, 20, 6, -2,
            -3, -5, -8, -3, 0, 5, 6, 2, -2, -3, 0, 4, 10, 17, 20, 21, 23, 12, 5, -4,
            -18, -20, -15, -10, -9, -12, -12, -17, -21, -27, -31, -21, -8, -1, 5, 13, 21, 27, 29, 21,
            9, 0, -2, -4, -6, -2, 0, 4, 3, -1, -4, -4, -1, 5, 11, 21, 21, 21, 24, 13,
            4, -4, -16, -20, -18, -12, -8, -10, -12, -19, -24, -26, -29, -21, -8, -1, 3, 13, 22, 26,
            25, 21, 14, 3, 0, -1, -3, -1, 1, 2, 0, -5, -7, -5, -3, 4, 12, 22, 23, 22,
            23, 14, 4, -2, -15, -21, -19, -13, -7, -9, -13, -21, -22, -25, -26, -22, -11, -1, 2, 10,
            21, 23, 22, 23, 18, 6, 0, 1, 0, -1, 0, 2, 0, -7, -10, -8, -4, 4, 12, 22,
            26, 23, 22, 15, 6, -2, -14, -21, -20, -14, -8, -8, -12, -22, -23, -22, -24, -20, -14, -3,
            2, 9, 19, 20, 22, 22, 19, 9, 2, 5, 2, 0, 2, 1, -4, -10, -12, -9, -4, 3,
            12, 22, 26, 23, 22, 17, 7, -2, -14, -21, -21, -14, -9, -8, -13, -23, -22, -21, -22, -19,
            -14, -3, 2, 8, 17, 18, 20, 21, 19, 11, 5, 8, 5, 0, 1, 1, -3, -9, -13, -11,
            -6, 1, 12, 22, 26, 23, 20, 19, 9, -1, -14, -21, -20, -16, -10, -9, -13, -23, -22, -19,
            -21, -19, -14, -4, 2, 7, 15, 18, 20, 20, 18, 14, 8, 10, 7, 0, 0, 0, -2, -8,
            -13, -12, -9, 0, 13, 23, 24, 22, 21, 21, 9, -3, -14, -19, -19, -17, -13, -10, -12, -21,
            -22, -19, -20, -19, -15, -6, 3, 8, 15, 17, 19, 19, 16, 15, 11, 10, 9, 2, 0, -2,
            -1, -5, -12, -13, -11, 0, 13, 23, 24, 23, 22, 20, 8, -2, -12, -18, -18, -18, -16, -10,
            -12, -23, -24, -19, -19, -19, -16, -6, 3, 8, 14, 17, 18, 20, 16, 15, 12, 10, 9, 4,
            0, -1, -1, -2, -10, -14, -13, -2, 10, 19, 22, 23, 24, 19, 8, 0, -10, -18, -18, -18,
            -17, -11, -11, -21, -24, -20, -18, -18, -16, -8, 3, 8, 15, 18, 18, 19, 15, 12, 13, 10,
            10, 7, 0, -2, -2, -2, -7, -13, -14, -4, 10, 18, 22, 24, 23, 19, 8, 0, -7, -16,
            -18, -18, -17, -15, -13, -19, -23, -20, -18, -17, -17, -10, 3, 10, 15, 19, 18, 16, 13, 12,
            13, 9, 11, 9, 2, 0, 0, -2, -9, -11, -13, -6, 8, 15, 19, 24, 25, 20, 7, 0,
            -4, -13, -19, -19, -19, -18, -16, -19, -20, -18, -18, -18, -17, -12, 2, 12, 15, 20, 19, 15,
            13, 12, 13, 10, 10, 10, 3, 0, -1, -3, -9, -10, -9, -6, 4, 14, 17, 21, 25, 21,
            8, 0, -1, -9, -17, -20, -21, -20, -17, -20, -21, -17, -17, -18, -15, -10, 1, 10, 14, 19,
            18, 13, 12, 13, 11, 10, 11, 10, 1, -1, 0, -1, -7, -9, -8, -4, 3, 10, 15, 20,
            24, 21, 11, 1, 0, -6, -15, -20, -21, -21, -19, -21, -21, -16, -15, -18, -15, -10, 1, 9,
            12, 17, 18, 14, 11, 12, 11, 10, 11, 11, 1, -3, 0, 0, -4, -7, -7, -3, 2, 8,
            12, 18, 23, 21, 13, 4, 0, -6, -13, -19, -21, -22, -21, -23, -22, -15, -15, -17, -13, -9,
            0, 10, 11, 14, 17, 15, 12, 11, 10, 10, 10, 10, 2, -5, -2, 1, 0, -4, -5, -3,
            2, 7, 11, 18, 22, 20, 14, 6, 0, -5, -12, -16, -19, -22, -23, -23, -23, -17, -15, -15,
            -10, -8, 0, 8, 11, 11, 15, 18, 14, 11, 10, 9, 8, 9, 2, -5, -5, 1, 3, -1,
            -4, -3, 1, 7, 10, 16, 19, 20, 16, 8, 1, -5, -11, -15, -17, -20, -24, -26, -23, -19,
            -15, -15, -10, -6, -2, 6, 8, 9, 12, 18, 14, 11, 11, 9, 7, 7, 2, -4, -6, 0,
            4, 1, -3, -2, 0, 7, 11, 15, 17, 19, 16, 9, 1, -5, -10, -13, -16, -18, -22, -26,
            -24, -18, -16, -15, -9, -4, -2, 3, 5, 8, 12, 16, 15, 13, 14, 9, 6, 5, 1, -4,
            -6, -1, 2, 2, 0, -1, 0, 5, 10, 16, 16, 17, 18, 13, 4, -3, -8, -12, -16, -16,
            -20, -27, -26, -22, -17, -14, -9, -2, -1, 0, 3, 4, 10, 14, 14, 14, 16, 12, 5, 2,
            0, -5, -5, -1, 0, 1, 2, 1, 2, 4, 10, 19, 16, 13, 15, 13, 6, -3, -6, -10,
            -15, -14, -18, -24, -26, -26, -19, -15, -10, -2, 2, 0, 0, 4, 9, 12, 12, 14, 17, 12,
            5, 2, 1, -4, -6, -3, -1, -1, 0, 3, 4, 5, 10, 19, 18, 12, 14, 15, 9, -2,
            -6, -9, -13, -13, -15, -21, -23, -26, -22, -15, -10, -5, 2, 0, -3, 0, 5, 10, 11, 13,
            19, 13, 5, 3, 1, -2, -6, -4, -3, -3, 0, 3, 6, 10, 10, 16, 18, 13, 13, 13,
            8, 0, -4, -6, -12, -13, -14, -18, -20, -27, -27, -17, -10, -4, 2, 4, -1, -3, 1, 6,
            9, 12, 19, 13, 6, 3, 2, 0, -5, -7, -5, -6, -2, 2, 8, 13, 13, 16, 19, 15,
            13, 13, 8, 0, -4, -5, -11, -12, -11, -15, -16, -25, -30, -21, -13, -6, 0, 5, 3, -4,
            -3, 3, 9, 11, 17, 13, 4, 2, 4, 3, -1, -6, -7, -8, -4, 1, 10, 15, 15, 16,
            19, 16, 12, 12, 10, 0, -3, -4, -9, -10, -10, -13, -15, -22, -31, -27, -17, -8, 0, 5,
            5, -1, -7, -3, 6, 11, 14, 13, 5, 1, 6, 5, 0, -3, -7, -10, -8, -2, 8, 18,
            18, 19, 20, 17, 13, 11, 10, 1, -4, -4, -8, -8, -8, -11, -13, -20, -28, -30, -21, -11,
            0, 6, 7, 0, -10, -9, 4, 11, 10, 11, 7, 2, 6, 7, 3, -2, -7, -10, -10, -5,
            6, 18, 21, 23, 21, 18, 15, 11, 9, 2, -4, -6, -8, -6, -5, -8, -11, -17, -24, -30,
            -27, -15, -1, 6, 6, 2, -8, -10, 1, 8, 6, 7, 7, 4, 7, 7, 3, -1, -6, -11,
            -13, -9, 3, 17, 23, 25, 24, 21, 17, 12, 9, 2, -3, -7, -9, -3, -3, -5, -9, -15,
            -20, -28, -29, -20, -2, 4, 4, 2, -6, -10, 0, 5, 3, 3, 8, 6, 8, 9, 3, 0,
            -5, -11, -12, -10, 0, 14, 22, 26, 26, 23, 20, 14, 9, 2, -3, -6, -7, -5, -3, -4,
            -9, -14, -15, -24, -29, -23, -6, 3, 2, 0, -3, -9, -3, 3, 0, 0, 7, 9, 9, 9,
            3, -1, -6, -11, -11, -9, -3, 12, 21, 26, 29, 24, 19, 16, 12, 2, -3, -5, -6, -6,
            -5, -2, -8, -13, -14, -20, -26, -24, -10, 0, 0, -1, -1, -6, -5, 0, -2, -3, 5, 10,
            10, 10, 3, -2, -6, -9, -9, -6, -2, 8, 20, 27, 30, 25, 19, 18, 15, 4, -2, -5,
            -5, -6, -7, -4, -6, -12, -13, -17, -20, -23, -15, -3, -2, -3, -2, -4, -4, -1, -4, -6,
            3, 10, 10, 9, 4, -4, -8, -9, -8, -5, 0, 6, 17, 25, 30, 28, 19, 18, 18, 8,
            -1, -3, -3, -5, -8, -6, -5, -9, -13, -15, -18, -20, -15, -7, -5, -4, -3, -2, -5, -6,
            -7, -6, 0, 9, 11, 8, 4, -4, -10, -8, -6, -3, 0, 6, 16, 25, 28, 28, 22, 18,
            19, 11, 1, -1, -3, -7, -8, -8, -8, -7, -12, -14, -16, -17, -14, -10, -8, -4, -1, -1,
            -5, -8, -9, -7, 0, 8, 11, 7, 2, -4, -11, -11, -4, -1, 2, 6, 14, 22, 26, 27,
            23, 19, 19, 14, 4, 0, -3, -6, -7, -7, -7, -6, -10, -15, -15, -13, -12, -12, -12, -8,
            -1, -1, -6, -9, -12, -10, -2, 7, 11, 7, 1, -4, -9, -10, -4, 0, 4, 8, 13, 20,
            25, 26, 23, 20, 16, 15, 9, 2, -3, -8, -7, -7, -7, -7, -10, -14, -14, -10, -8, -11,
            -15, -9, -1, 0, -6, -9, -13, -11, -1, 6, 7, 5, 0, -5, -9, -12, -5, 1, 5, 9,
            12, 19, 25, 26, 24, 21, 14, 13, 13, 6, 0, -6, -7, -8, -7, -9, -11, -12, -14, -10,
            -6, -11, -14, -10, -2, -1, -6, -10, -13, -14, -4, 5, 6, 5, 1, -5, -9, -11, -5, 2,
            8, 9, 12, 19, 25, 25, 23, 20, 15, 12, 13, 10, 1, -4, -7, -9, -8, -8, -12, -11,
            -11, -10, -5, -7, -11, -11, -4, -2, -4, -10, -14, -15, -6, 2, 2, 2, 0, -4, -9, -11,
            -5, 2, 9, 11, 13, 19, 24, 24, 23, 19, 13, 10, 11, 12, 4, -1, -5, -8, -8, -9,
            -12, -11, -10, -10, -7, -5, -8, -10, -6, -3, -4, -8, -15, -16, -8, -1, 1, 0, 0, -2,
            -9, -10, -5, 2, 8, 11, 15, 20, 22, 22, 24, 22, 13, 7, 7, 12, 7, 0, -5, -8,
            -9, -9, -12, -11, -9, -8, -8, -5, -3, -7, -5, -4, -4, -5, -13, -18, -10, -4, 0, -3,
            -4, -2, -6, -9, -5, 0, 7, 10, 15, 19, 22, 21, 25, 24, 14, 7, 6, 10, 8, 2,
            -3, -6, -8, -9, -12, -10, -9, -9, -9, -6, -2, -6, -5, -5, -5, -6, -10, -15, -12, -7,
            -3, -5, -6, -3, -4, -7, -4, 1, 6, 9, 16, 20, 21, 19, 23, 25, 16, 6, 4, 8,
            6, 2, -2, -6, -7, -8, -11, -9, -8, -9, -10, -6, 0, -1, -3, -6, -5, -5, -10, -12,
            -11, -8, -6, -8, -10, -4, -3, -4, -3, 0, 5, 8, 14, 20, 21, 19, 22, 25, 19, 9,
            5, 5, 4, 2, 0, -4, -6, -9, -10, -8, -8, -9, -12, -7, 0, 0, -2, -6, -8, -5,
            -10, -9, -8, -10, -8, -10, -12, -6, -1, -1, -2, 0, 6, 7, 13, 18, 19, 18, 19, 26,
            22, 11, 5, 2, 1, 0, 0, -1, -6, -8, -7, -7, -8, -11, -14, -7, 2, 2, 0, -6,
            -7, -6, -10, -8, -5, -10, -11, -11, -13, -10, -3, 0, 0, 2, 5, 8, 13, 17, 17, 16,
            18, 26, 26, 13, 4, 1, 0, -1, -1, -1, -5, -6, -6, -8, -7, -11, -15, -8, 2, 5,
            1, -4, -5, -7, -9, -9, -4, -7, -13, -13, -13, -13, -6, 1, 0, 2, 5, 7, 12, 17,
            16, 15, 16, 24, 29, 18, 6, 1, -3, -3, -2, -1, -4, -4, -3, -7, -7, -9, -16, -10,
            1, 5, 3, 0, -3, -7, -8, -8, -5, -5, -14, -15, -13, -14, -9, 1, 2, 1, 5, 7,
            12, 16, 13, 12, 14, 22, 29, 22, 10, 1, -5, -5, -3, -2, -3, -3, -3, -7, -6, -6,
            -14, -11, -1, 5, 5, 2, -1, -8, -9, -9, -7, -4, -12, -16, -13, -13, -9, -1, 2, 1,
            4, 8, 11, 16, 14, 12, 14, 19, 26, 23, 12, 1, -9, -8, -3, -1, -2, -2, -4, -6,
            -6, -6, -11, -11, -3, 3, 6, 8, 3, -7, -10, -8, -7, -6, -11, -15, -12, -11, -10, -4,
            1, 0, 4, 6, 7, 12, 14, 13, 15, 19, 23, 22, 13, 3, -7, -10, -4, 0, 0, -1,
            -5, -7, -6, -5, -9, -11, -5, 3, 5, 9, 5, -5, -10, -10, -9, -7, -10, -13, -12, -10,
            -7, -5, -1, -1, 4, 6, 5, 11, 15, 15, 18, 19, 20, 19, 12, 3, -6, -10, -5, 0,
            0, -3, -6, -7, -6, -5, -8, -8, -4, 2, 6, 10, 7, -3, -9, -11, -11, -10, -9, -10,
            -12, -8, -4, -5, -4, -2, 4, 4, 2, 9, 13, 17, 21, 20, 20, 17, 9, 2, -4, -9,
            -4, 0, 0, -2, -5, -6, -6, -6, -8, -7, -3, 0, 8, 12, 8, -2, -8, -12, -12, -10,
            -8, -10, -12, -7, -3, -5, -5, -5, 2, 4, 1, 6, 12, 17, 24, 23, 20, 15, 7, 0,
            -4, -6, -4, 0, 0, -2, -7, -6, -5, -5, -7, -7, -4, -1, 8, 14, 9, 0, -7, -14,
            -12, -8, -7, -9, -10, -5, -2, -4, -6, -8, -2, 4, 0, 4, 10, 14, 23, 25, 23, 14,
            5, -1, -4, -3, -4, -2, 0, 0, -8, -7, -3, -2, -6, -7, -4, -2, 8, 16, 9, 0,
            -7, -16, -12, -6, -5, -7, -9, -4, -2, -2, -5, -11, -4, 4, 1, 2, 8, 12, 22, 28,
            26, 16, 3, -2, -5, -4, -4, -3, 1, 0, -8, -8, -3, -1, -6, -7, -3, -1, 8, 15,
            10, 0, -8, -16, -14, -6, -3, -4, -6, -5, -3, -2, -5, -11, -6, 2, 0, 1, 7, 10,
            19, 29, 28, 19, 4, -6, -7, -4, -3, -5, 0, 0, -7, -9, -5, -1, -3, -6, -4, -1,
            6, 15, 10, 2, -6, -15, -15, -7, -1, 0, -2, -4, -5, -3, -5, -11, -7, 1, 0, 1,
            6, 8, 16, 27, 29, 22, 7, -7, -12, -5, -1, -5, -2, 1, -6, -9, -5, -1, -1, -6,
            -4, 0, 7, 11, 7, 2, -5, -13, -15, -9, 0, 2, 0, -2, -6, -6, -4, -8, -8, -1,
            -1, 0, 5, 8, 15, 26, 28, 24, 11, -7, -14, -6, 0, -3, -3, -1, -6, -8, -5, 0,
            0, -4, -4, 0, 5, 9, 5, 2, -2, -12, -15, -11, -3, 4, 2, -1, -5, -7, -6, -7,
            -6, -1, -1, -1, 4, 10, 15, 24, 25, 23, 13, -4, -15, -7, 3, -2, -6, -4, -7, -8,
            -5, -1, -1, -2, -1, 0, 5, 7, 2, 0, 0, -8, -13, -12, -5, 4, 6, 0, -4, -8,
            -8, -9, -7, -2, -2, -2, 4, 10, 15, 22, 23, 19, 13, 1, -9, -7, 4, 1, -3, -4,
            -9, -10, -6, -2, -1, -1, 0, 2, 4, 4, 0, -2, -2, -5, -12, -12, -6, 3, 6, 0,
            -4, -6, -8, -10, -8, -4, -1, -1, 3, 10, 16, 23, 20, 16, 12, 4, -3, -5, 4, 4,
            -1, -4, -10, -11, -6, -2, -2, -1, 2, 5, 5, 3, 0, -5, -4, -3, -9, -11, -6, 2,
            6, 0, -5, -6, -9, -10, -11, -6, -2, -1, 2, 10, 19, 24, 19, 13, 12, 7, 0, -2,
            3, 5, 0, -3, -11, -11, -7, -5, -4, -2, 2, 6, 7, 3, -2, -5, -6, -4, -6, -8,
            -6, -2, 3, 0, -6, -5, -7, -10, -11, -9, -3, -1, 2, 9, 19, 25, 20, 13, 12, 8,
            2, 1, 3, 3, 1, -1, -8, -12, -10, -8, -5, -2, 2, 8, 8, 3, -3, -6, -8, -6,
            -4, -5, -5, -5, 0, 0, -6, -6, -7, -9, -11, -10, -5, -2, 1, 8, 18, 26, 23, 16,
            13, 9, 3, 3, 3, 3, 1, 0, -5, -11, -11, -10, -7, -2, 2, 9, 8, 3, -2, -5,
            -8, -7, -3, -2, -4, -7, -3, -1, -8, -8, -7, -8, -10, -10, -7, -4, 0, 7, 17, 24,
            26, 19, 15, 12, 5, 3, 3, 2, 0, 0, -2, -8, -12, -11, -7, -1, 1, 6, 9, 3,
            -2, -4, -6, -7, -2, 0, -4, -6, -6, -5, -9, -10, -7, -7, -8, -11, -9, -7, -2, 4,
            13, 21, 27, 23, 19, 14, 7, 3, 2, 0, 0, 0, -1, -6, -10, -9, -5, 0, 1, 4,
            7, 2, -2, -2, -2, -4, -3, -1, -2, -7, -8, -9, -12, -12, -9, -7, -5, -9, -9, -7,
            -4, 1, 8, 18, 26, 27, 24, 19, 9, 2, 1, 0, -2, -2, -1, -4, -8, -6, -2, 1,
            2, 0, 3, 1, -2, 0, 0, -2, -2, -1, -2, -7, -9, -10, -14, -15, -11, -8, -4, -6,
            -9, -8, -6, -1, 4, 15, 26, 28, 28, 23, 12, 3, 0, -1, -5, -5, -3, -4, -5, -3,
            1, 7, 5, -1, -1, 0, -2, 0, 4, 2, 0, -2, -3, -8, -11, -12, -16, -17, -13, -10,
            -3, -3, -9, -9, -7, -3, 0, 10, 23, 30, 30, 26, 15, 6, 1, -1, -6, -8, -7, -5,
            -3, 2, 8, 11, 6, -1, -3, -2, -3, 0, 6, 5, 1, -3, -6, -8, -11, -12, -18, -18,
            -14, -11, -4, -1, -6, -9, -8, -6, -2, 6, 20, 29, 29, 26, 18, 8, 1, -2, -7, -10,
            -10, -7, -2, 6, 14, 18, 10, 0, -3, -2, -4, -1, 6, 8, 3, -4, -9, -9, -10, -13,
            -19, -21, -15, -11, -5, 0, -5, -9, -9, -9, -4, 4, 16, 27, 29, 27, 20, 12, 2, -2,
            -8, -11, -13, -10, -5, 7, 19, 23, 16, 3, -1, -2, -6, -4, 5, 10, 4, -3, -9, -11,
            -11, -11, -17, -23, -17, -10, -5, -2, -4, -8, -10, -11, -6, 2, 13, 23, 27, 28, 21, 14,
            11, 0, -4, -9, -12, -11, -7, 6,
        };
    }

    private static byte[] wave096() {
        return new byte[] {
            0, -11, -1, -7, -14, -9, -9, 0, 13, 17, 28, 7, -1, 0, -11, 3, -5, -11, -3, -9,
            -11, -9, -10, 5, 15, 20, 27, 2, -1, -2, -9, 3, -9, -10, -3, -8, -10, -11, -8, 7,
            14, 24, 23, 0, 2, -4, -6, 0, -11, -9, -4, -9, -11, -11, -4, 9, 15, 27, 17, -2,
            4, -4, -4, -1, -12, -8, -4, -10, -13, -10, 0, 10, 18, 27, 11, -1, 4, -5, -5, -3,
            -11, -9, -3, -11, -13, -8, 1, 11, 21, 25, 6, 1, 5, -6, -5, -4, -13, -6, -4, -14,
            -11, -5, 3, 13, 23, 22, 3, 3, 4, -7, -6, -6, -13, -4, -6, -16, -8, -3, 6, 15,
            24, 16, 1, 7, 2, -10, -5, -7, -13, -2, -11, -15, -6, -1, 8, 17, 23, 11, 2, 9,
            0, -12, -3, -9, -10, -2, -17, -12, -4, 0, 11, 18, 21, 8, 5, 11, -6, -11, -2, -13,
            -6, -6, -19, -8, -3, 3, 13, 19, 18, 5, 9, 8, -13, -7, -2, -14, -3, -12, -18, -4,
            -2, 5, 14, 19, 15, 6, 13, 3, -16, -1, -6, -12, -3, -17, -15, -3, 0, 7, 16, 18,
            12, 7, 15, -4, -15, 1, -11, -8, -5, -21, -12, 0, 2, 10, 15, 16, 11, 9, 13, -11,
            -8, 1, -13, -4, -10, -22, -9, 1, 3, 11, 15, 15, 9, 12, 8, -15, -1, -3, -11, -3,
            -17, -21, -6, 3, 6, 11, 16, 16, 7, 14, 0, -13, 2, -8, -8, -3, -21, -20, -3, 6,
            7, 10, 17, 14, 8, 12, -6, -7, 2, -10, -3, -8, -24, -18, 0, 8, 6, 11, 20, 10,
            8, 9, -9, -1, -2, -10, -1, -11, -26, -15, 7, 8, 3, 15, 21, 5, 9, 3, -7, 2,
            -6, -8, -1, -16, -28, -10, 11, 8, 1, 21, 20, 1, 9, -2, -2, 2, -8, -5, -2, -22,
            -28, -4, 14, 4, 4, 28, 13, 0, 7, -2, 1, 0, -9, -3, -4, -29, -24, 2, 14, 0,
            9, 31, 6, 0, 5, 0, 3, -2, -9, -1, -10, -31, -18, 7, 14, -2, 16, 29, 0, 0,
            4, 2, 3, -3, -8, -1, -16, -31, -13, 11, 10, -3, 26, 22, -5, 0, 6, 3, 2, -3,
            -8, -1, -23, -30, -7, 14, 4, 1, 31, 12, -8, 3, 9, 0, 3, -4, -7, -4, -26, -26,
            0, 15, 0, 9, 30, 3, -9, 6, 9, 1, 6, -6, -7, -8, -28, -21, 3, 11, -2, 19,
            24, -3, -7, 9, 7, 1, 6, -9, -6, -12, -27, -15, 9, 6, 0, 25, 15, -7, -4, 11,
            5, 4, 4, -11, -7, -15, -26, -9, 12, 0, 8, 26, 6, -9, -1, 12, 3, 7, 1, -12,
            -7, -19, -23, -2, 10, 0, 16, 21, 0, -8, 2, 11, 3, 9, -2, -12, -9, -19, -20, 2,
            7, 0, 22, 14, -5, -5, 5, 10, 5, 7, -5, -11, -10, -20, -15, 6, 2, 5, 22, 7,
            -8, -3, 7, 11, 6, 5, -8, -10, -11, -21, -9, 6, 1, 8, 20, 0, -8, -1, 9, 12,
            6, 2, -10, -8, -13, -18, -2, 5, 0, 11, 16, -6, -7, 0, 12, 12, 5, 0, -10, -7,
            -16, -14, 0, 5, 2, 12, 11, -10, -7, 3, 14, 11, 6, -3, -9, -8, -17, -9, 1, 5,
            3, 13, 4, -12, -5, 6, 15, 8, 3, -5, -6, -10, -15, -4, 2, 6, 4, 11, -1, -13,
            -3, 10, 14, 7, 1, -7, -5, -12, -11, -2, 4, 6, 3, 8, -6, -13, 1, 14, 12, 5,
            0, -7, -5, -13, -7, -1, 7, 5, 2, 4, -11, -11, 4, 16, 9, 5, -2, -6, -5, -12,
            -3, 0, 9, 4, 1, 0, -13, -9, 8, 18, 6, 5, -4, -4, -5, -10, -2, 1, 10, 0,
            0, -4, -14, -8, 13, 17, 4, 5, -6, -1, -5, -9, 0, 4, 9, -1, -2, -7, -13, -5,
            17, 13, 3, 3, -6, 1, -7, -7, 0, 7, 7, -4, -3, -10, -13, -1, 20, 8, 2, 1,
            -5, 4, -7, -4, 2, 8, 3, -6, -5, -12, -12, 3, 21, 4, 4, -1, -2, 5, -8, 0,
            3, 8, 0, -8, -6, -13, -10, 8, 19, 3, 3, -3, 1, 3, -7, 2, 4, 6, -5, -8,
            -8, -14, -7, 11, 16, 2, 3, -3, 5, 1, -6, 5, 4, 4, -9, -7, -9, -13, -4, 13,
            13, 3, 2, -1, 8, -1, -1, 5, 2, 0, -10, -7, -12, -11, -1, 14, 12, 3, 0, 2,
            8, -3, 1, 5, 0, -4, -11, -7, -14, -10, 1, 13, 11, 3, 1, 6, 7, -3, 5, 3,
            -2, -6, -11, -8, -15, -8, 1, 13, 11, 3, 2, 9, 4, -1, 7, 0, -3, -8, -11, -9,
            -14, -6, 1, 14, 10, 2, 4, 11, 3, 1, 8, -3, -4, -11, -10, -11, -14, -5, 1, 15,
            10, 3, 7, 12, 0, 5, 6, -8, -4, -11, -8, -13, -13, -5, 4, 15, 8, 3, 11, 11,
            0, 9, 2, -9, -6, -10, -7, -14, -12, -6, 6, 15, 7, 4, 14, 9, 0, 11, -2, -10,
            -6, -10, -7, -15, -12, -4, 8, 15, 6, 6, 16, 5, 2, 10, -7, -9, -7, -8, -8, -16,
            -11, -3, 10, 12, 6, 9, 16, 4, 5, 8, -10, -9, -6, -7, -10, -16, -11, 0, 12, 9,
            8, 13, 15, 2, 5, 5, -12, -9, -5, -5, -12, -15, -11, 2, 11, 7, 11, 14, 15, 0,
            6, 2, -13, -8, -4, -6, -14, -13, -12, 5, 9, 7, 14, 16, 13, -1, 8, -2, -14, -7,
            -2, -9, -13, -12, -11, 9, 6, 9, 16, 16, 9, -2, 8, -5, -14, -5, -1, -13, -10, -13,
            -9, 11, 1, 14, 17, 16, 5, 0, 8, -10, -13, -2, -3, -14, -7, -16, -4, 10, 0, 18,
            18, 15, 0, 1, 4, -12, -10, 0, -7, -13, -5, -18, 0, 5, 3, 21, 18, 12, -1, 3,
            0, -12, -7, 0, -11, -9, -6, -17, 2, 1, 7, 23, 18, 8, -1, 3, -3, -12, -4, 0,
            -14, -6, -8, -15, 3, 0, 12, 25, 16, 4, 0, 1, -6, -10, 0, -2, -15, -2, -13, -11,
            2, 0, 18, 25, 13, 2, 1, 0, -7, -8, 0, -6, -12, -1, -16, -7, -1, 1, 23, 24,
            10, 0, 3, -3, -7, -6, 1, -10, -9, -2, -15, -4, -5, 6, 26, 21, 6, 0, 3, -3,
            -7, -4, 0, -13, -5, -5, -13, -4, -6, 13, 27, 17, 1, 0, 2, -4, -7, -2, 0, -13,
            -2, -8, -11, -6, -5, 20, 26, 12, 0, 2, 0, -4, -6, 0, -3, -12, -1, -11, -8, -9,
            -1, 25, 24, 8, -1, 3, 0, -4, -6, 0, -7, -9, -2, -11, -8, -11, 5, 28, 20, 3,
            -1, 3, 0, -4, -4, 1, -10, -7, -2, -12, -9, -10, 11, 27, 16, -1, 0, 5, 0, -5,
            -2, 0, -11, -4, -5, -11, -10, -7, 16, 26, 12, -5, 1, 5, 1, -4, -1, -2, -11, -3,
            -8, -11, -11, 0, 18, 25, 7, -7, 4, 4, 1, -4, 0, -4, -8, -2, -10, -12, -10, 3,
            18, 24, 0, -5, 6, 4, 2, -3, 0, -7, -6, -5, -12, -12, -7, 5, 20, 22, -4, -1,
            7, 5, 2, -2, -3, -7, -3, -7, -13, -12, -3, 6, 22, 17, -8, 1, 7, 5, 3, 0,
            -5, -7, -2, -11, -14, -9, -1, 6, 24, 10, -8, 4, 7, 4, 4, 0, -8, -4, -4, -13,
            -15, -6, -1, 9, 25, 4, -7, 5, 7, 4, 5, -2, -9, -1, -6, -16, -12, -4, -3, 14,
            25, 0, -4, 6, 7, 5, 6, -4, -9, -1, -9, -18, -8, -5, -3, 19, 21, -3, -2, 8,
            7, 6, 7, -7, -8, -3, -14, -19, -4, -7, 0, 24, 16, -4, -1, 10, 6, 8, 5, -8,
            -7, -4, -18, -16, -2, -10, 4, 24, 13, -6, 1, 11, 8, 9, 3, -8, -8, -6, -22, -12,
            -3, -11, 9, 25, 10, -8, 4, 11, 10, 8, 2, -9, -9, -8, -25, -7, -6, -10, 14, 25,
            5, -8, 7, 13, 12, 6, 2, -11, -9, -12, -24, -5, -9, -6, 17, 25, 0, -7, 10, 15,
            12, 4, 2, -14, -7, -17, -23, -3, -12, -2, 20, 22, -3, -4, 10, 18, 10, 5, 1, -16,
            -6, -22, -19, -3, -12, 1, 22, 19, -7, -1, 13, 19, 7, 7, -2, -14, -7, -27, -14, -6,
            -12, 5, 25, 13, -8, 2, 16, 19, 6, 8, -8, -12, -11, -28, -10, -8, -9, 10, 25, 9,
            -7, 6, 19, 16, 8, 5, -13, -9, -16, -27, -8, -10, -7, 15, 23, 3, -3, 9, 20, 14,
            8, 0, -14, -6, -23, -24, -7, -13, -3, 18, 18, 1, 0, 13, 21, 14, 9, -6, -11, -9,
            -27, -20, -9, -13, 1, 21, 13, 1, 3, 16, 19, 15, 6, -11, -7, -14, -28, -16, -11, -13,
            8, 20, 9, 1, 6, 18, 18, 16, 1, -10, -6, -18, -27, -13, -14, -10, 14, 15, 7, 3,
            10, 19, 18, 15, -4, -9, -6, -22, -24, -12, -16, -5, 16, 10, 6, 6, 13, 18, 18, 11,
            -7, -7, -9, -24, -20, -12, -17, 1, 16, 7, 8, 7, 16, 17, 17, 6, -8, -5, -13, -26,
            -16, -14, -17, 8, 11, 7, 9, 11, 17, 17, 16, 1, -7, -7, -17, -25, -13, -16, -12, 12,
            7, 7, 10, 14, 17, 16, 13, 0, -7, -9, -21, -23, -11, -21, -5, 11, 5, 10, 13, 16,
            16, 15, 10, -1, -8, -10, -23, -17, -13, -21, 1, 6, 5, 11, 14, 17, 15, 14, 9, -2,
            -8, -14, -23, -12, -18, -17, 5, 2, 7, 12, 17, 16, 13, 12, 8, -5, -8, -16, -21, -10,
            -21, -10, 3, 0, 10, 13, 18, 15, 11, 11, 7, -6, -9, -19, -17, -10, -23, -5, 1, 0,
            12, 15, 19, 13, 10, 11, 5, -8, -11, -20, -13, -14, -21, 0, -2, 3, 13, 18, 19, 9,
            10, 11, 2, -9, -13, -17, -9, -18, -17, 0, -3, 5, 15, 20, 16, 7, 11, 10, 0, -10,
            -14, -15, -11, -20, -12, 0, -3, 7, 18, 21, 12, 6, 13, 7, -1, -11, -14, -12, -12, -20,
            -8, -2, -3, 11, 19, 20, 7, 7, 13, 4, -1, -14, -12, -11, -14, -17, -6, -3, -2, 15,
            20, 18, 4, 10, 10, 4, -2, -15, -9, -13, -15, -15, -3, -6, 2, 18, 18, 16, 1, 12,
            7, 5, -5, -14, -7, -15, -16, -12, -3, -8, 9, 18, 18, 11, 2, 14, 3, 6, -8, -11,
            -8, -16, -15, -8, -5, -8, 15, 15, 16, 6, 5, 12, 2, 5, -10, -8, -11, -17, -13, -5,
            -10, -1, 18, 12, 15, 3, 9, 8, 3, 3, -10, -6, -14, -16, -9, -4, -12, 6, 17, 9,
            13, 3, 9, 5, 5, 0, -8, -6, -16, -16, -6, -7, -11, 14, 13, 7, 11, 4, 8, 3,
            5, -1, -5, -8, -18, -12, -4, -10, -5, 18, 7, 7, 11, 4, 7, 2, 5, -2, -3, -10,
            -17, -9, -4, -10, 1, 18, 1, 8, 9, 3, 5, 2, 4, -2, -2, -14, -15, -6, -5, -8,
            8, 13, -1, 12, 6, 4, 4, 2, 2, -2, -3, -16, -11, -7, -5, -5, 13, 6, 0, 14,
            3, 5, 1, 3, 0, 0, -4, -17, -7, -8, -4, 1, 12, 0, 4, 13, 2, 4, 0, 5,
            -2, 3, -9, -15, -6, -10, 0, 3, 9, -3, 10, 8, 1, 3, 0, 5, -3, 5, -12, -11,
            -8, -7, 3, 4, 3, -2, 15, 1, 3, 0, 2, 1, -1, 7, -15, -7, -13, -1, 5, 3,
            0, 3, 15, -2, 5, -2, 4, -4, 3, 4, -15, -7, -13, 7, 3, 1, -2, 9, 8, -2,
            4, -2, 3, -6, 9, 0, -13, -11, -8, 11, 0, 0, 0, 15, 2, 0, 1, -3, 0, -5,
            14, -5, -10, -13, -1, 10, -3, -1, 4, 15, -2, 1, -2, 0, -5, 0, 15, -9, -10, -13,
            7, 6, -6, 0, 9, 11, -3, 1, -4, 0, -9, 6, 12, -9, -12, -8, 12, 0, -5, 2,
            11, 6, -1, -1, -4, -2, -9, 13, 8, -11, -12, 0, 10, -5, -3, 6, 10, 3, 0, -4,
            -3, -7, -6, 17, 6, -13, -9, 6, 5, -7, 0, 7, 6, 4, 0, -6, -5, -9, -1, 18,
            1, -15, -2, 8, 0, -7, 4, 6, 5, 5, -2, -7, -8, -9, 2, 18, -4, -13, 3, 8,
            -4, -3, 9, 1, 6, 4, -4, -9, -10, -7, 8, 17, -10, -9, 8, 4, -7, 3, 8, 0,
            8, 2, -5, -12, -9, -5, 12, 13, -14, -3, 9, 0, -8, 8, 3, 0, 9, 1, -8, -14,
            -8, -3, 16, 6, -13, 2, 8, -4, -4, 12, -2, 2, 9, -1, -10, -14, -6, 0, 19, 0,
            -11, 5, 6, -7, 1, 10, -6, 7, 7, -2, -14, -11, -6, 3, 19, -5, -6, 7, 3, -8,
            7, 5, -6, 10, 4, -4, -16, -10, -6, 9, 14, -7, -1, 7, 0, -5, 10, -1, -3, 11,
            2, -6, -16, -9, -5, 15, 8, -6, 1, 4, -1, -1, 10, -5, 1, 10, 1, -9, -14, -9,
            -2, 16, 3, -3, 0, 2, 0, 2, 6, -6, 5, 8, 0, -11, -12, -10, 2, 15, 0, 0,
            0, 2, 0, 4, 2, -6, 7, 6, -1, -12, -10, -10, 7, 11, 0, 0, -2, 2, 2, 5,
            0, -2, 7, 6, -5, -11, -10, -9, 11, 7, 0, 0, -3, 3, 2, 4, -2, 0, 8, 3,
            -7, -8, -13, -6, 12, 4, 2, -2, -2, 3, 2, 5, -3, 0, 9, 2, -8, -7, -14, -3,
            11, 2, 3, -5, 0, 2, 3, 5, -4, 3, 10, 0, -7, -7, -14, 0, 8, 3, 1, -6,
            2, 1, 6, 3, -5, 7, 8, -2, -5, -8, -14, 2, 8, 4, -2, -4, 1, 0, 7, -1,
            -1, 10, 5, -2, -4, -11, -13, 2, 8, 3, -4, -2, 0, 2, 8, -3, 2, 11, 2, 0,
            -4, -14, -11, 4, 7, 0, -4, -1, -2, 4, 7, -4, 8, 10, 0, 1, -7, -15, -9, 6,
            7, -2, -2, -2, -3, 7, 3, -3, 13, 7, 0, 3, -9, -19, -6, 10, 2, -3, -1, -5,
            -1, 9, 0, 0, 14, 4, 2, 3, -13, -19, -1, 9, -1, -1, -3, -7, 1, 10, -1, 5,
            14, 1, 3, 2, -18, -17, 5, 6, -2, 0, -4, -8, 5, 7, -2, 10, 13, 0, 6, 0,
            -22, -11, 7, 1, -3, 0, -9, -6, 9, 5, 0, 12, 11, 0, 8, -4, -23, -4, 7, -3,
            -1, -1, -12, -4, 10, 4, 2, 15, 10, 1, 8, -10, -21, 0, 3, -5, 0, -5, -14, 0,
            11, 2, 3, 17, 7, 3, 6, -15, -15, 3, 0, -6, 0, -9, -14, 3, 11, 0, 7, 17,
            7, 5, 1, -15, -10, 3, -3, -5, 0, -13, -11, 7, 10, 0, 9, 15, 7, 6, -3, -13,
            -4, 2, -7, -3, -3, -17, -7, 9, 9, 0, 11, 15, 7, 4, -5, -10, 0, 0, -7, -3,
            -9, -17, -4, 9, 7, 2, 13, 14, 8, 2, -7, -6, 1, -3, -7, -4, -14, -16, 0, 9,
            7, 3, 14, 15, 8, 0, -7, -3, 1, -6, -6, -7, -16, -12, 0, 9, 6, 2, 15, 15,
            7, 0, -5, 1, 0, -6, -6, -12, -17, -11, 2, 10, 4, 4, 17, 14, 5, -2, -2, 3,
            -2, -5, -7, -16, -16, -9, 3, 10, 2, 6, 18, 14, 4, -2, 0, 3, -3, -5, -12, -18,
            -14, -9, 6, 9, 1, 8, 18, 12, 2, -1, 4, 2, -3, -5, -17, -19, -14, -7, 9, 8,
            1, 11, 19, 10, 1, 0, 5, 1, -3, -7, -20, -18, -14, -5, 10, 5, 1, 14, 19, 9,
            0, 3, 7, 0, -2, -13, -23, -17, -13, -1, 9, 4, 3, 15, 18, 7, 1, 5, 6, 0,
            -3, -17, -23, -18, -11, 1, 8, 2, 5, 18, 16, 6, 3, 8, 5, 0, -6, -20, -24, -17,
            -9, 2, 7, 1, 8, 19, 14, 5, 6, 9, 6, 0, -9, -22, -24, -15, -7, 3, 5, 1,
            10, 18, 12, 6, 9, 9, 7, -1, -14, -23, -25, -13, -6, 2, 3, 3, 12, 17, 11, 7,
            10, 8, 7, -4, -15, -25, -23, -10, -6, 2, 2, 5, 13, 17, 11, 9, 10, 8, 7, -10,
            -16, -25, -19, -8, -6, 1, 1, 6, 13, 16, 11, 12, 10, 9, 4, -13, -17, -25, -15, -7,
            -8, 1, 1, 7, 14, 16, 11, 13, 8, 10, 0, -15, -16, -24, -10, -9, -8, 0, 0, 8,
            15, 16, 12, 13, 7, 10, -3, -15, -16, -21, -7, -11, -8, 0, 0, 9, 17, 16, 13, 11,
            7, 9, -7, -13, -17, -18, -6, -13, -7, -2, 0, 11, 19, 14, 14, 10, 7, 5, -9, -11,
            -18, -14, -7, -13, -7, -3, 0, 14, 19, 14, 15, 9, 7, 1, -9, -11, -17, -11, -9, -13,
            -7, -5, 2, 16, 18, 14, 15, 8, 5, -1, -8, -11, -15, -10, -9, -11, -9, -5, 6, 18,
            16, 14, 15, 6, 4, -1, -7, -11, -13, -8, -9, -11, -11, -5, 9, 18, 14, 15, 14, 5,
            2, -2, -7, -12, -11, -8, -9, -11, -13, -3, 12, 16, 13, 16, 14, 3, 1, -3, -8, -10,
            -9, -7, -9, -11, -14, 0, 12, 14, 13, 17, 12, 3, 1, -5, -8, -9, -7, -7, -8, -12,
            -15, 1, 12, 13, 14, 18, 10, 2, 0, -6, -8, -8, -7, -8, -7, -15, -13, 5, 12, 12,
            15, 17, 8, 3, -1, -7, -7, -6, -7, -8, -7, -16, -11, 5, 10, 13, 16, 17, 8, 2,
            -4, -8, -6, -4, -7, -6, -7, -18, -8, 5, 8, 13, 18, 16, 8, 1, -5, -9, -4, -5,
            -9, -4, -9, -17, -5, 3, 7, 14, 17, 17, 6, 0, -6, -9, 0, -6, -8, -2, -12, -15,
            -3, 0, 8, 15, 18, 19, 3, 0, -7, -8, 1, -9, -7, -2, -14, -12, -4, 0, 10, 14,
            21, 18, 0, 0, -10, -4, 1, -12, -4, -4, -15, -9, -6, 0, 13, 15, 25, 14, -3, 0,
            -12, 0, 0, -11, -1, -7, -14, -9, -9, 0,
        };
    }

    private static byte[] wave097() {
        return new byte[] {
            13, -8, -15, -4, 1, 0, 1, -1, -8, 9, 21, 2, -15, -11, 1, 1, 0, 3, -7, -4,
            19, 15, -9, -15, -4, 4, 0, 3, 0, -11, 5, 22, 3, -16, -11, 2, 2, 0, 5, -6,
            -8, 16, 17, -8, -17, -4, 5, 0, 3, 3, -13, 0, 21, 5, -15, -12, 3, 4, 0, 6,
            -4, -11, 13, 17, -6, -17, -4, 6, 1, 3, 3, -12, -2, 18, 7, -14, -13, 3, 5, 1,
            5, -3, -12, 8, 16, -3, -17, -5, 7, 3, 4, 3, -10, -4, 15, 7, -12, -14, 2, 7,
            4, 6, -3, -11, 5, 14, -2, -16, -7, 6, 5, 6, 3, -9, -4, 11, 7, -10, -15, 0,
            7, 6, 6, -3, -9, 4, 10, 0, -15, -9, 5, 7, 8, 2, -8, -2, 9, 5, -8, -15,
            -2, 6, 8, 8, -4, -7, 4, 7, 0, -12, -11, 2, 7, 11, 3, -9, -1, 7, 3, -5,
            -14, -5, 6, 9, 10, -4, -7, 5, 5, 0, -10, -14, 0, 7, 11, 5, -9, 0, 6, 1,
            -4, -14, -8, 6, 8, 12, -3, -7, 6, 4, 0, -8, -15, 0, 7, 10, 7, -9, 0, 7,
            1, -2, -13, -11, 4, 7, 12, -1, -8, 6, 4, 0, -7, -16, -4, 7, 10, 9, -8, -1,
            8, 2, -1, -13, -14, 3, 8, 12, 1, -9, 5, 6, 1, -5, -17, -6, 7, 10, 10, -6,
            -3, 7, 4, 0, -12, -15, 1, 8, 12, 2, -8, 3, 7, 3, -5, -17, -8, 6, 11, 11,
            -5, -5, 6, 6, 0, -11, -15, -1, 8, 13, 3, -8, 1, 8, 4, -5, -16, -10, 2, 11,
            12, -4, -5, 6, 7, 1, -10, -15, -5, 6, 14, 3, -8, 1, 8, 6, -3, -14, -11, -1,
            10, 12, -4, -5, 6, 8, 2, -9, -14, -7, 3, 14, 4, -7, 2, 7, 6, -1, -12, -12,
            -4, 9, 13, -4, -3, 7, 7, 2, -5, -14, -10, 0, 14, 5, -8, 3, 8, 5, 0, -8,
            -13, -8, 6, 14, -4, -3, 8, 6, 2, -1, -12, -12, -2, 13, 5, -8, 3, 9, 3, 2,
            -4, -14, -9, 4, 12, -4, -3, 9, 6, 0, 1, -8, -14, -5, 10, 5, -7, 4, 10, 2,
            1, -1, -13, -11, 2, 10, -3, -2, 9, 6, 0, 2, -5, -14, -6, 7, 3, -5, 5, 10,
            2, 0, 1, -10, -13, 0, 6, -4, 0, 10, 6, 0, 3, -2, -14, -7, 5, 0, -3, 7,
            9, 2, 1, 2, -7, -13, 0, 1, -5, 2, 11, 5, 1, 3, -1, -11, -8, 3, -4, -2,
            10, 8, 1, 2, 1, -5, -11, -1, -1, -8, 5, 12, 3, 1, 3, -1, -8, -7, 1, -8,
            -3, 13, 9, 0, 4, 1, -4, -8, -2, -3, -11, 5, 14, 2, 1, 5, -2, -6, -6, 0,
            -10, -4, 13, 9, -1, 6, 2, -4, -5, -3, -5, -12, 5, 16, 1, 0, 8, -2, -4, -4,
            -3, -11, -6, 13, 10, -3, 7, 4, -5, -3, -3, -6, -12, 4, 16, 2, -2, 9, -1, -4,
            -2, -4, -11, -6, 12, 12, -3, 4, 6, -5, -2, -2, -8, -11, 2, 15, 4, -3, 10, 0,
            -5, -1, -5, -12, -6, 10, 12, -3, 3, 9, -4, -2, -1, -10, -11, 1, 14, 5, -4, 8,
            3, -4, 0, -4, -13, -7, 7, 13, -1, 1, 9, -1, -2, 0, -11, -12, 0, 12, 7, -4,
            7, 4, -3, 1, -3, -15, -7, 5, 13, 1, 0, 7, 0, -2, 2, -10, -14, -1, 10, 9,
            -2, 3, 5, -2, 1, -1, -16, -8, 3, 12, 3, -2, 5, 2, 0, 4, -9, -15, -3, 7,
            9, 0, 1, 4, 0, 3, 1, -15, -10, 1, 11, 5, -1, 1, 1, 0, 6, -6, -15, -5,
            5, 10, 1, 0, 0, 1, 4, 3, -13, -12, -1, 10, 6, 0, -1, 0, 2, 7, -3, -15,
            -8, 4, 11, 2, 0, -2, 1, 6, 5, -10, -12, -4, 8, 8, 2, -3, -2, 4, 8, -1,
            -12, -10, 0, 11, 5, 0, -5, 0, 9, 5, -8, -11, -7, 7, 9, 3, -3, -6, 5, 10,
            -1, -10, -10, -2, 10, 5, 0, -7, -2, 11, 7, -6, -10, -9, 4, 9, 4, -2, -9, 4,
            12, 1, -7, -10, -5, 8, 6, 2, -7, -5, 11, 9, -4, -8, -10, 1, 8, 5, -1, -10,
            1, 15, 2, -6, -9, -7, 6, 6, 3, -6, -9, 11, 12, -3, -6, -11, 0, 6, 4, 0,
            -10, -2, 16, 5, -3, -7, -9, 3, 6, 4, -5, -10, 8, 13, -1, -3, -10, -4, 5, 5,
            1, -9, -4, 15, 6, -2, -4, -10, 0, 5, 5, -3, -10, 4, 14, 0, 0, -7, -7, 1,
            6, 3, -7, -6, 12, 6, -1, 0, -9, -4, 3, 6, 0, -10, 1, 13, 0, 1, -3, -10,
            -1, 5, 5, -6, -8, 10, 7, 0, 3, -8, -8, 0, 6, 2, -9, 0, 12, 0, 3, 0,
            -11, -6, 4, 6, -2, -8, 6, 5, 0, 7, -5, -12, -2, 6, 5, -7, -3, 9, 0, 5,
            5, -11, -10, 1, 8, 0, -8, 3, 4, 0, 11, -1, -14, -6, 6, 7, -4, -5, 6, -1,
            6, 9, -10, -13, 0, 8, 4, -7, 0, 2, -1, 13, 2, -15, -9, 4, 8, 0, -6, 3,
            -2, 7, 14, -8, -16, -3, 7, 8, -4, -3, 1, -2, 15, 6, -15, -13, 1, 9, 4, -6,
            0, -2, 4, 16, -5, -18, -6, 6, 9, 0, -4, 0, -3, 13, 10, -14, -15, 0, 8, 8,
            -3, -2, -2, 2, 18, -1, -20, -8, 4, 10, 4, -4, -1, -3, 10, 13, -12, -17, -1, 7,
            10, 0, -4, -2, 0, 16, 2, -20, -10, 3, 9, 7, -3, -3, -2, 6, 14, -10, -19, -2,
            5, 10, 2, -4, -2, 0, 12, 6, -20, -11, 2, 8, 8, -2, -3, -1, 4, 13, -7, -20,
            -2, 5, 10, 4, -4, -2, 0, 9, 7, -18, -13, 2, 7, 9, 0, -4, 0, 3, 10, -4,
            -20, -4, 4, 9, 6, -2, -3, 0, 6, 7, -14, -14, 1, 7, 9, 2, -3, -1, 3, 7,
            -2, -19, -5, 5, 8, 7, 0, -3, 0, 5, 5, -12, -15, 0, 7, 8, 5, -3, -2, 3,
            5, -2, -16, -7, 4, 7, 8, 2, -4, 0, 4, 2, -11, -14, 0, 7, 8, 7, -2, -3,
            3, 4, -4, -15, -8, 4, 7, 8, 4, -4, 0, 5, 0, -11, -13, -1, 7, 7, 9, 0,
            -4, 3, 4, -5, -14, -8, 4, 7, 9, 6, -5, -2, 6, 0, -11, -12, -1, 7, 7, 11,
            0, -7, 2, 5, -7, -14, -7, 4, 6, 10, 9, -6, -4, 7, 0, -13, -11, -1, 6, 7,
            13, 3, -9, 1, 7, -9, -15, -6, 4, 7, 10, 12, -5, -7, 8, 0, -16, -11, -1, 6,
            7, 14, 5, -11, 0, 9, -10, -16, -6, 2, 7, 12, 14, -4, -10, 8, 1, -18, -11, -1,
            5, 8, 15, 7, -11, -1, 11, -11, -19, -6, 2, 7, 13, 15, -2, -12, 8, 2, -20, -13,
            -1, 5, 10, 16, 9, -10, -4, 12, -10, -21, -6, 1, 7, 14, 15, 0, -11, 6, 4, -21,
            -15, -1, 3, 11, 17, 10, -8, -6, 11, -9, -23, -7, 1, 6, 15, 15, 1, -10, 3, 5,
            -21, -16, -1, 2, 12, 18, 9, -5, -6, 9, -7, -24, -8, 0, 5, 17, 14, 2, -7, 2,
            4, -19, -18, -2, 1, 11, 18, 9, -2, -4, 6, -7, -22, -9, 0, 4, 17, 15, 3, -4,
            1, 1, -17, -18, -3, 1, 11, 19, 8, 0, -1, 3, -8, -20, -11, -1, 4, 17, 15, 3,
            0, 2, -1, -17, -18, -5, 1, 10, 18, 8, 1, 2, 1, -10, -19, -12, -2, 5, 15, 14,
            3, 3, 4, -5, -16, -16, -8, 0, 10, 16, 8, 2, 6, 1, -12, -17, -12, -4, 5, 14,
            12, 3, 5, 6, -7, -16, -14, -9, 0, 10, 14, 8, 3, 9, 0, -13, -15, -12, -6, 4,
            12, 10, 5, 7, 8, -8, -16, -14, -9, 0, 10, 11, 6, 5, 11, 1, -14, -15, -11, -5,
            4, 11, 7, 5, 9, 9, -8, -15, -14, -7, 0, 9, 8, 4, 7, 13, 2, -13, -15, -11,
            -4, 4, 11, 4, 4, 11, 10, -6, -15, -14, -7, 0, 8, 7, 0, 8, 14, 3, -11, -16,
            -13, -2, 4, 8, 2, 2, 12, 11, -3, -14, -16, -6, 2, 6, 5, -1, 9, 14, 5, -9,
            -17, -14, 0, 5, 6, 0, 0, 14, 11, 0, -13, -19, -7, 6, 6, 4, -3, 6, 14, 7,
            -5, -17, -16, 1, 6, 5, -1, -1, 12, 12, 2, -11, -20, -6, 9, 6, 1, -5, 3, 13,
            9, -3, -16, -16, 4, 9, 3, -3, -3, 9, 13, 4, -10, -19, -6, 10, 7, 0, -6, 1,
            11, 11, -1, -15, -15, 4, 11, 3, -5, -4, 5, 13, 6, -10, -18, -6, 11, 8, -2, -8,
            -1, 8, 13, 0, -14, -13, 4, 12, 3, -7, -5, 3, 13, 8, -9, -16, -5, 11, 9, -2,
            -9, -2, 6, 14, 0, -13, -11, 4, 12, 4, -8, -7, 1, 11, 9, -8, -13, -4, 11, 10,
            -2, -11, -3, 4, 13, 0, -11, -9, 4, 12, 5, -9, -8, 0, 9, 8, -7, -9, -2, 10,
            11, -1, -13, -4, 2, 11, 0, -10, -5, 4, 12, 7, -10, -10, -1, 6, 8, -7, -7, 0,
            9, 12, -1, -14, -4, 0, 9, 0, -9, -3, 5, 11, 9, -10, -11, -2, 3, 6, -5, -6,
            2, 9, 12, 0, -15, -5, -1, 5, 1, -6, -2, 5, 11, 10, -9, -11, -2, -1, 4, -2,
            -5, 2, 9, 13, 2, -14, -5, -4, 0, 2, -4, -1, 5, 10, 11, -6, -10, -3, -5, 1,
            0, -3, 2, 8, 13, 4, -11, -5, -7, -3, 1, -2, 0, 5, 11, 12, -5, -9, -5, -8,
            0, 0, -1, 2, 8, 13, 5, -9, -5, -10, -6, 1, 0, 0, 5, 10, 12, -3, -7, -8,
            -11, -2, 1, 0, 2, 7, 14, 6, -6, -6, -14, -8, 0, 3, 1, 3, 10, 14, 0, -5,
            -11, -13, -3, 1, 3, 1, 5, 14, 8, -2, -7, -16, -9, 0, 3, 2, 2, 10, 15, 1,
            -3, -13, -15, -4, 1, 4, 1, 4, 15, 10, 0, -6, -18, -10, -1, 3, 2, 1, 10, 16,
            4, -1, -14, -17, -5, 1, 3, 0, 4, 16, 11, 1, -5, -19, -12, -1, 3, 2, 0, 10,
            17, 5, 0, -13, -19, -6, 1, 3, 0, 3, 16, 12, 2, -4, -19, -13, -1, 1, 1, 0,
            11, 17, 6, 1, -12, -20, -5, 1, 0, 0, 3, 17, 12, 3, -3, -18, -14, 0, 0, 0,
            0, 12, 18, 5, 2, -10, -19, -6, 1, -2, -2, 3, 19, 12, 3, -1, -16, -14, 0, -2,
            -4, 0, 12, 19, 5, 2, -7, -18, -6, 1, -5, -2, 4, 18, 12, 2, 0, -13, -14, 0,
            -3, -6, 0, 11, 18, 5, 2, -6, -16, -6, 0, -7, -2, 6, 17, 11, 3, 0, -12, -13,
            0, -4, -8, 2, 11, 15, 6, 3, -5, -14, -7, 0, -10, -3, 8, 14, 9, 5, 1, -10,
            -12, 0, -5, -11, 4, 12, 11, 7, 5, -4, -12, -7, 0, -12, -3, 11, 11, 6, 6, 1,
            -8, -10, -1, -6, -13, 6, 13, 6, 5, 6, -2, -9, -6, 0, -13, -5, 14, 9, 3, 7,
            2, -6, -8, -2, -6, -15, 7, 15, 2, 4, 7, -1, -6, -6, -1, -13, -7, 17, 8, 0,
            7, 4, -3, -5, -3, -7, -16, 6, 18, 0, 1, 7, 0, -3, -4, -4, -13, -7, 18, 8,
            -4, 5, 4, -1, -2, -4, -8, -14, 6, 18, -2, -1, 7, 0, -1, -2, -6, -12, -6, 17,
            8, -6, 4, 5, 0, 1, -4, -10, -12, 6, 17, -3, -3, 7, 1, 0, 0, -8, -12, -5,
            16, 7, -8, 2, 5, 0, 3, -3, -11, -10, 5, 15, -3, -5, 5, 1, 2, 2, -8, -11,
            -3, 13, 7, -8, 0, 4, 0, 5, -2, -12, -8, 5, 13, -3, -7, 4, 2, 3, 4, -8,
            -11, -2, 11, 7, -8, -1, 4, 1, 5, -1, -11, -6, 4, 10, -1, -8, 3, 3, 5, 4,
            -8, -10, 0, 9, 6, -7, -4, 4, 3, 7, -1, -11, -5, 5, 8, -1, -8, 0, 3, 5,
            5, -7, -9, 0, 8, 3, -6, -6, 3, 4, 7, 0, -10, -4, 5, 6, -1, -8, -2, 4,
            5, 5, -6, -9, 2, 8, 2, -7, -8, 1, 6, 6, 0, -9, -3, 6, 6, -2, -9, -4,
            5, 7, 4, -4, -7, 1, 7, 2, -6, -9, 0, 8, 6, 0, -8, -3, 6, 7, -2, -10,
            -7, 4, 9, 5, -3, -7, 1, 7, 4, -6, -11, -2, 8, 7, 1, -6, -3, 5, 7, 0,
            -10, -10, 3, 9, 5, -2, -6, 0, 7, 4, -5, -12, -5, 8, 8, 2, -4, -3, 4, 7,
            0, -10, -12, 1, 10, 6, 0, -5, 0, 6, 5, -4, -13, -7, 7, 9, 4, -3, -4, 2,
            6, 1, -8, -14, 0, 8, 9, 1, -4, -1, 5, 4, -2, -13, -9, 3, 9, 8, -1, -4,
            2, 6, 0, -8, -15, -3, 5, 11, 5, -3, -2, 6, 4, -2, -12, -10, 0, 6, 11, 1,
            -4, 3, 7, 0, -6, -14, -5, 0, 10, 9, -3, -2, 7, 3, -2, -10, -10, -3, 4, 14,
            3, -6, 4, 8, 0, -5, -12, -7, -3, 9, 12, -3, -2, 9, 3, -3, -9, -9, -6, 0,
            14, 4, -6, 5, 9, -1, -5, -9, -8, -6, 8, 14, -2, -2, 10, 3, -4, -7, -7, -9,
            -1, 14, 6, -5, 6, 10, -2, -6, -7, -7, -9, 7, 14, -1, -1, 12, 3, -6, -7, -6,
            -10, -3, 14, 7, -4, 8, 11, -4, -7, -6, -7, -11, 5, 13, 0, 0, 14, 3, -7, -7,
            -5, -10, -5, 11, 6, -2, 9, 13, -3, -8, -6, -7, -11, 3, 11, 0, 1, 15, 5, -7,
            -7, -6, -10, -6, 9, 6, -1, 9, 13, -2, -8, -6, -8, -11, 1, 10, 1, 2, 15, 6,
            -6, -7, -6, -11, -6, 7, 6, 0, 10, 14, -1, -7, -6, -9, -11, 0, 8, 2, 3, 16,
            6, -6, -6, -7, -13, -5, 6, 6, 0, 10, 15, 0, -6, -4, -11, -13, 0, 7, 3, 3,
            15, 7, -6, -5, -5, -15, -8, 4, 6, 2, 10, 14, 0, -6, -3, -10, -15, -1, 6, 5,
            6, 14, 8, -6, -5, -4, -15, -10, 3, 5, 4, 10, 13, 1, -7, -2, -9, -17, -3, 5,
            5, 7, 13, 9, -4, -5, -2, -15, -14, 2, 6, 6, 10, 13, 1, -7, -1, -6, -19, -6,
            4, 5, 9, 13, 9, -3, -5, 0, -15, -17, 0, 5, 8, 12, 12, 3, -6, -1, -5, -21,
            -10, 4, 6, 10, 13, 9, -3, -5, 0, -14, -19, -2, 5, 8, 13, 12, 3, -6, -1, -4,
            -20, -13, 2, 6, 11, 14, 9, -2, -4, 0, -13, -20, -4, 4, 8, 14, 14, 3, -4, 0,
            -5, -20, -14, 1, 6, 11, 15, 10, -2, -3, 0, -13, -20, -5, 3, 7, 14, 15, 3, -3,
            0, -5, -19, -14, 0, 4, 10, 18, 11, -2, -2, -2, -13, -19, -5, 2, 5, 15, 18, 3,
            -3, -1, -7, -19, -13, 0, 2, 9, 20, 13, -2, -3, -3, -13, -18, -5, 1, 3, 16, 21,
            4, -3, -2, -8, -18, -12, 0, 0, 7, 23, 14, -1, -3, -4, -13, -17, -4, 0, 0, 16,
            24, 6, -4, -4, -9, -16, -11, 0, -1, 4, 24, 17, 0, -4, -7, -14, -15, -3, 1, -3,
            14, 26, 8, -3, -6, -10, -16, -10, 0, -2, 1, 25, 20, 2, -5, -9, -14, -14, -3, 1,
            -5, 12, 28, 11, -1, -8, -13, -15, -8, 1, -3, -1, 24, 23, 3, -5, -12, -15, -12, -2,
            1, -6, 10, 28, 14, 0, -8, -15, -14, -7, 1, -2, -2, 22, 25, 6, -4, -13, -16, -11,
            -2, 1, -5, 7, 27, 16, 1, -9, -18, -14, -6, 0, -2, -2, 19, 25, 9, -3, -15, -18,
            -10, -2, 0, -4, 6, 25, 18, 4, -9, -19, -15, -4, 0, -2, -2, 17, 24, 12, 0, -16,
            -20, -9, -1, 0, -4, 6, 21, 18, 8, -7, -21, -16, -4, 0, -3, -1, 15, 21, 14, 3,
            -15, -21, -10, -1, -2, -4, 6, 19, 17, 11, -4, -21, -16, -4, -1, -4, 0, 14, 19, 15,
            6, -14, -21, -11, -1, -2, -4, 6, 17, 16, 12, -2, -20, -17, -5, -1, -4, 0, 12, 16,
            15, 8, -12, -20, -11, -2, -2, -3, 6, 14, 15, 14, 0, -18, -15, -6, -1, -3, 0, 10,
            13, 15, 9, -10, -18, -10, -3, -2, -3, 5, 11, 13, 14, 0, -16, -14, -6, -2, -3, -1,
            7, 11, 16, 11, -8, -17, -10, -3, -3, -3, 3, 8, 13, 16, 1, -14, -12, -5, -2, -4,
            -2, 4, 9, 17, 12, -7, -15, -8, -2, -2, -3, 0, 4, 13, 18, 2, -14, -12, -4, -1,
            -3, -1, 1, 6, 17, 12, -7, -15, -7, -1, -2, -2, 0, 0, 12, 19, 1, -14, -11, -2,
            0, -2, 0, -2, 3, 19, 12, -8, -15, -5, 0, -1, 0, -1, -4, 11, 20, 2, -14, -11,
            0, 0, -1, 0, -5, 0, 19, 13, -8, -15, -4, 1, 0, 1, -1,
        };
    }

    private static byte[] wave098() {
        return new byte[] {
            1, 5, 9, 10, 12, 14, 16, 19, 20, 22, 24, 26, 29, 31, 31, 30, 27, 25, 22, 19,
            17, 15, 13, 12, 11, 9, 8, 7, 6, 4, 1, -1, -4, -7, -10, -12, -13, -14, -14, -16,
            -18, -21, -24, -27, -28, -29, -29, -28, -28, -27, -26, -26, -25, -24, -24, -22, -20, -16, -12, -9,
            -4, 1, 4, 1, 5, 9, 10, 12, 14, 16, 19,
        };
    }

    private static byte[] wave099() {
        return new byte[] {
            1, 9, 12, 16, 20, 24, 29, 31, 27, 21, 17, 13, 10, 8, 5, 1, -4, -10, -13, -15,
            -19, -25, -29, -29, -28, -26, -25, -24, -20, -12, -4, 4, 1, 9, 12, 16, 20, 24, 29, 31,
        };
    }

    private static byte[] wave100() {
        return new byte[] {
            0, 1, 3, 5, 8, 9, 10, 9, 7, 5, 2, 0, -2, -4, -6, -7, -9, -13, -14, -13,
            -10, -9, -7, -6, -5, -3, -2, -1, -1, -1, -1, -1, 0, 1, 2, 3, 4, 7, 7, 11,
            14, 23, 28, 25, 19, 10, 1, -3, -7, -8, -10, -12, -14, -14, -13, -12, -11, -10, -10, -9,
            -10, -10, -10, -10, -10, -10, -14, -17, -18, -17, -17, -13, -8, -4, 1, 8, 18, 25, 29, 29,
            28, 26, 25, 28, 31, 30, 27, 21, 12, 5, -1, -4, -3, -1, 1, 2, 3, 3, 4, 5,
            5, 4, 0, -4, -7, -10, -13, -15, -18, -21, -22, -25, -25, -21, -16, -13, -11, -9, -5, 2,
            8, 8, 6, 3, 3, 4, 5, 8, 10, 11, 11, 9, 8, 2, 0, -3, -5, -4, -5, -6,
            -4, -3, -2, 0, 3, 0, -2, -1, 1, 2, 2, 0, -4, -7, -9, -10, -12, -12, -10, -8,
            -4, 0, 1, 3, 2, 4, 8, 8, 5, 4, 5, 6, 7, 7, 5, 1, -2, -3, 0, 3,
            7, 12, 18, 20, 21, 19, 18, 15, 13, 10, 6, 3, 3, 2, -2, -7, -13, -16, -15, -10,
            -4, -3, -2, -1, -4, -7, -8, -10, -13, -13, -13, -16, -16, -15, -11, -8, -7, -8, -11, -10,
            -5, 0, 3, 3, 5, 6, 5, 5, 4, 3, 0, -2, -2, -2, 0, 3, 4, 3, 5, 4,
            1, 0, 5, 10, 11, 10, 5, 2, 1, 0, 1, 4, 3, 2, 3, 5, 7, 9, 9, 7,
            5, 3, 0, 0, -1, -1, 0, 1, 4, 5, 7, 9, 11, 10, 4, -1, -4, -5, -6, -5,
            -5, -6, -7, -7, -6, -5, -4, -3, -4, -3, -2, -4, -6, -6, -5, -6, -9, -10, -10, -11,
            -11, -10, -8, -8, -7, -8, -8, -7, -5, -2, 3, 6, 8, 8, 6, 4, 2, 0, -3, -6,
            -6, -6, -4, -1, 2, 7, 5, 4, 6, 10, 16, 23, 25, 23, 15, 9, 5, 2, -2, -4,
            -3, 0, 2, 4, 6, 6, 5, 4, 4, 5, 7, 6, 5, 3, 4, 6, 7, 5, 4, 1,
            -3, -5, -5, -7, -7, -6, -3, -3, -6, -11, -13, -9, -5, -1, -1, -4, -7, -8, -10, -13,
            -14, -15, -14, -13, -11, -11, -12, -9, -10, -10, -8, -7, -6, -4, -4, -3, -1, 0, 3, 4,
            5, 7, 9, 8, 7, 6, 5, 4, 6, 9, 13, 15, 16, 18, 19, 19, 20, 19, 17, 14,
            11, 8, 6, 4, 4, 4, 3, 1, 0, 0, -2, -2, 0, 0, 0, 0, -2, -3, -3, -5,
            -7, -9, -9, -10, -11, -12, -11, -10, -7, -6, -5, -5, -6, -6, -3, -4, -6, -7, -8, -11,
            -9, -4, 0, 0, -4, -7, -8, -8, -5, -3, -2, 0, 2, 4, 4, 5, 5, 3, 1, 0,
            0, 2, 2, 2, 4, 5, 5, 4, 4, 1, -1, 0, 2, 3, 4, 5, 4, 4, 6, 9,
            10, 9, 8, 7, 8, 9, 7, 4, 2, 0, -2, 0, 2, 4, 6, 6, 7, 9, 8, 7,
            3, 0, 2, 3, 2, 0, -5, -10, -11, -9, -9, -9, -9, -9, -6, -4, -6, -11, -13, -14,
            -14, -13, -12, -14, -16, -15, -15, -14, -13, -11, -10, -8, -8, -6, 0, 5, 9, 8, 6, 5,
            7, 10, 10, 9, 10, 12, 12, 13, 16, 16, 10, 6, 4, 5, 6, 8, 9, 13, 15, 15,
            13, 10, 8, 7, 6, 6, 4, 1, -2, -4, -6, -7, -5, -2, -1, -2, -4, -3, -4, -3,
            -5, -8, -11, -8, -6, -5, -6, -6, -6, -5, -2, 0, 1, 0, -2, -4, -6, -5, -5, -5,
            -4, -3, -3, -2, -2, -1, -2, -2, -1, -2, -5, -7, -6, -4, -2, -3, -4, -6, -7, -5,
            -2, -2, 0, 2, 4, 4, 5, 5, 3,
        };
    }

    private static byte[] wave101() {
        return new byte[] {
            0, 0, 0, 0, -6, -2, 7, -10, 9, -5, 0, 2, 0, -3, 1, -4, 0, -4, -3, 0,
            0, -1, 0, -1, 0, 0, -2, -2, 1, -3, -1, 0, -1, -4, -2, -2, -1, 0, 2, 0,
            -2, -2, -3, -5, 4, -10, 6, -15, 11, -15, 10, -14, 2, 0, -8, -1, -20, 1, 0, 0,
            -26, -10, 1, 21, -5, -14, -8, 16, -10, -14, -4, 20, -8, -5, 3, -15, -2, 2, -4, 15,
            0, -3, 15, -10, -17, 19, -14, 6, 14, -8, -12, 20, 8, 0, -11, -6, 31, -2, 4, -13,
            14, 24, 3, 12, 3, -16, 21, 25, -4, 21, 16, 10, 13, 9, 13, 17, 16, 15, 13, 11,
            13, 7, 18, 20, 15, 17, 20, 16, 15, 27, 22, 18, 21, 20, 16, 15, 16, 18, 18, 16,
            18, 17, 18, 17, 16, 18, 14, 17, 15, 13, 19, 15, 9, 14, 11, 12, 16, 10, 14, 7,
            4, 9, 6, 4, 5, 3, 3, 5, 1, -1, -1, -3, -1, 0, -8, -6, -5, -7, -7, -9,
            -9, -10, -10, -11, -12, -13, -13, -14, -15, -16, -17, -17, -18, -19, -20, -20, -21, -22, -22, -23,
            -24, -24, -25, -26, -26, -27, -27, -28, -28, -28, -29, -29, -29, -30, -30, -30, -31, -31, -31, -31,
            -31, -31, -31, -31, -31, -31, -31, -31, -31, -30, -31, -30, -30, -29, -30, -25, -27, -25, -22, -27,
            -31, -25, -25, -22, -21, -22, -18, -21, -18, -19, -21, -19, -14, -16, -17, -14, -11, -13, -12, -11,
            -9, -7, -7, -7, -6, -5, -6, -6, -1, -1, -1, -2, -1, 2, 3, 6, 5, 3, 6, 9,
            8, 7, 11, 10, 8, 12, 13, 12, 13, 17, 17, 17, 22, 19, 19, 16, 17, 24, 22, 21,
            21, 23, 21, 26, 23, 24, 20, 29, 26, 24, 27, 26, 26, 29, 27, 28, 28, 28, 30, 28,
            29, 29, 30, 30, 30, 30, 30, 30, 30, 30, 30, 30, 30, 30, 30, 30, 30, 30, 30, 30,
            30, 29, 29, 29, 29, 28, 28, 28, 28, 27, 27, 27, 26, 26, 26, 25, 25, 24, 24, 23,
            24, 22, 22, 18, 21, 26, 19, 20, 23, 20, 20, 15, 14, 19, 20, 17, 11, 11, 17, 19,
            12, 12, 10, 12, 10, 7, 8, 9, 6, 6, 5, 2, 1, 7, 5, 0, 1, 2, 1, -1,
            -4, -2, -1, -5, -2, -2, -8, -6, -5, -7, -6, -6, -7, -12, -13, -10, -12, -13, -11, -11,
            -13, -15, -18, -15, -16, -18, -15, -19, -20, -15, -20, -24, -22, -20, -18, -23, -25, -24, -23, -22,
            -22, -27, -28, -27, -23, -21, -25, -26, -26, -28, -26, -27, -30, -29, -26, -26, -28, -29, -28, -26,
            -28, -29, -28, -28, -27, -29, -29, -26, -28, -28, -27, -28, -29, -26, -26, -30, -28, -26, -28, -27,
            -27, -26, -26, -26, -25, -25, -24, -24, -24, -23, -23, -22, -22, -22, -21, -21, -20, -20, -20, -19,
            -19, -18, -18, -17, -17, -16, -16, -15, -15, -14, -14, -13, -13, -12, -12, -11, -11, -10, -9, -9,
            -8, -8, -7, -6, -6, -5, -5, -4, -3, -3, -2, -2, -1, 0, 0, 0, 0, 0, 0, 1,
            1, 4, 4, 1, 2, 5, 6, 6, 8, 5, 6, 8, 7, 9, 9, 9, 8, 10, 12, 8,
            10, 14, 14, 12, 10, 12, 16, 15, 13, 16, 15, 14, 15, 15, 16, 18, 16, 14, 14, 18,
            20, 18, 19, 18, 18, 18, 17, 18, 20, 19, 21, 20, 18, 20, 20, 20, 21, 20, 22, 22,
            20, 22, 19, 19, 24, 22, 18, 21, 21, 20, 20, 20, 20, 19, 21, 21, 17, 18, 22, 21,
            19, 18, 17, 20, 20, 18, 18, 17, 16, 19, 18, 14, 15, 16, 16, 16, 15, 15, 14, 14,
            13, 10, 11, 14, 14, 11, 8, 10, 12, 8, 6, 9, 10, 10, 8, 5, 5, 7, 7, 4,
            3, 5, 3, 2, 3, 0, 1, 3, 0, 0, 1, 0, 0, -1, -3, -1, -2, -2, -1, -4,
            -5, -2, -1, -5, -7, -5, -3, -5, -8, -8, -7, -6, -5, -8, -9, -8, -8, -7, -9, -9,
            -7, -9, -10, -9, -10, -9, -8, -10, -11, -11, -10, -8, -10, -12, -11, -9, -8, -11, -12, -9,
            -10, -11, -11, -10, -9, -9, -11, -11, -10, -8, -9, -11, -10, -9, -10, -9, -10, -8, -9, -10,
            -8, -8, -10, -10, -7, -8, -8, -9, -9, -7, -8, -7, -8, -9, -7, -7, -7, -6, -7, -7,
            -7, -6, -5, -6, -7, -5, -5, -6, -6, -6, -6, -4, -5, -6, -5, -5, -4, -5, -6, -5,
            -5, -4, -5, -5, -4, -4, -5, -5, -3, -2, -3, -5, -4, -3, -4, -4, -3, -2, -1, -3,
            -4, -4, -2, -3, -3, -3, -4, -3, -3, -1, -2, -4, -2, -3, -2, -2, -2, -3, -2, -2,
            -2, -2, -2, -1, -3, -4, -1, 0, -2, -4, -3, -1, -2, -3, -2, -1, 0, -1, -2, -2,
            -1, -1, -1, -1, 0, -1, -2, 0, 0, -1, -1, 0, 0, 0, -1, 0, 0, 0, -1, 0,
            0, 2, 0, -2, 0, 2, 2, 0, 1, 2, 0, 0, 0, 2, 3, 2, 2, 2, 3, 3,
            3, 2, 3, 4, 3, 3, 4, 4, 3, 4, 6, 4, 4, 4, 5, 6, 5, 5, 5, 6,
            6, 6, 5, 5, 8, 7, 6, 5, 7, 8, 7, 7, 7, 8, 8, 7, 7, 8, 7, 6,
            7, 7, 8, 7, 7, 8, 8, 7, 8, 8, 7, 6, 7, 8, 8, 7, 6, 6, 8, 6,
            5, 6, 6, 7, 7, 5, 5, 6, 7, 6, 4, 5, 5, 4, 5, 4, 4, 5, 4, 3,
            4, 3, 2, 2, 3, 3, 2, 2, 2, 2, 2, 2, 2, 1, 0, 1, 0, 0, 0, 0,
            0, 0, 0, 0, 0, 0, -1, -1, 0, -1, -3, -3, -2, 0, -1, -3, -2, -2, -3, -3,
            -3, -4, -3, -3, -4, -4, -4, -3, -4, -5, -5, -5, -5, -5, -5, -5, -6, -6, -5, -6,
            -6, -6, -6, -6, -6, -7, -6, -5, -6, -6, -7, -7, -6, -7, -7, -6, -6, -6, -6, -7,
            -6, -5, -5, -6, -6, -6, -5, -6, -5, -5, -6, -5, -4, -5, -5, -5, -4, -4, -4, -4,
            -3, -3, -3, -3, -3, -3, -2, -2, -2, -2, -2, -1, -1, -1, -1, 0, 0, 0, 0, 0,
            0, 1, 1, 0, 0, 2, 2, 1, 1, 2, 3, 3, 2, 3, 3, 3, 4, 3, 3, 4,
            5, 5, 5, 5, 5, 5, 6, 6, 4, 5, 6, 7, 7, 5, 6, 7, 5, 6, 7, 7,
            8, 6, 6, 7, 6, 6, 6, 6, 8, 6, 6, 7, 6, 7, 6, 5, 6, 6, 5, 6,
            6, 5, 5, 5, 5, 5, 4, 4, 4, 4, 4, 3, 4, 3, 3, 2, 2, 3, 2, 1,
            1, 2, 1, 1, 0, 1, 0, 0, 0, 0, 0, 0, 0, 0, -1, -1, -1, -1, -2, -2,
            -1, -2, -3, -3, -3, -3, -3, -4, -4, -4, -5, -5, -4, -4, -5, -5, -6, -6, -6, -6,
            -6, -6, -6, -7, -6, -6, -7, -7, -6, -7, -7, -7, -8, -6, -7, -8, -7, -7, -7, -8,
            -9, -8, -7, -6, -8, -7, -8, -8, -8, -8, -7, -6, -6, -7, -7, -8, -8, -6, -7, -6,
            -6, -7, -6, -6, -6, -6, -5, -5, -5, -6, -5, -5, -5, -4, -4, -4, -3, -4, -4, -3,
            -3, -2, -2, -3, -2, -2, -2, -1, -2, -2, -1, 0, 0, 0, 0, 0, 0, 0, 0, 0,
            0, 0, 2, 1, 0, 1, 1, 1, 2, 2, 3, 2, 2, 3, 3, 4, 4, 3, 3, 3,
            4, 5, 4, 5, 5, 4, 4, 5, 4, 4, 6, 6, 5, 4, 5, 6, 6, 6, 6, 6,
            6, 6, 6, 6, 6, 7, 7, 6, 6, 6, 6, 6, 7, 6, 6, 7, 6, 6, 6, 6,
            7, 7, 5, 6, 6, 6, 6, 6, 5, 6, 7, 6, 5, 5, 6, 6, 5, 5, 5, 5,
            5, 5, 6, 5, 5, 5, 4, 4, 4, 4, 3, 4, 4, 3, 4, 3, 4, 3, 2, 3,
            3, 2, 2, 2, 2, 2, 1, 1, 1, 1, 1, 1, 0, 0, 0, 0, 0, 0, 0, -1,
            0, 0, -1, -1, -1, -1, -1, -1, -2, -2, -2, -3, -3, -2, -2, -3, -4, -3, -3, -4,
            -5, -5, -4, -4, -5, -5, -5, -5, -5, -5, -6, -5, -5, -6, -7, -6, -6, -6, -6, -7,
            -6, -6, -6, -6, -6, -6, -6, -5, -6, -7, -7, -6, -6, -6, -6, -6, -7, -6, -6, -5,
            -6, -5, -5, -6, -6, -4, -5, -5, -4, -5, -5, -5, -4, -5, -4, -3, -4, -4, -3, -3,
            -3, -4, -3, -2, -2, -3, -2, -2, -3, -2, -2, -3, -2, -1, -1, -2, -2, -1, 0, -1,
            -1, -2, -1, -1, 0, 0, -1, -1, 0, -1, -1, 0, 0, 0, 0, 0, 0, 0, 0, 0,
            0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 1, 0, 0,
            0, 1, 1, 1, 1, 1, 1, 1, 1, 2, 1, 1, 2, 1, 2, 2, 2, 2, 3, 3,
            2, 2, 2, 3, 3, 3, 2, 3, 3, 3, 3, 3, 3, 3, 4, 3, 3, 4, 4, 4,
            4, 4, 4, 4, 4, 4, 4, 4, 4, 4, 4, 4, 4, 4, 4, 3, 4, 4, 4, 4,
            3, 3, 4, 4, 4, 3, 3, 4, 3, 3, 3, 3, 3, 3, 2, 2, 2, 2, 2, 2,
            2, 2, 2, 1, 1, 1, 2, 1, 1, 1, 1, 1, 1, 0, 0, 0, 0, 0, 0, 0,
            0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, -1, 0, 0, -1, -1, -1, -1, -1,
            -1, -1, -1, -1, -1, -1, -1, -2, -1, -1, -2, -1, -2, -2, -1, -2, -2, -2, -2, -1,
            -2, -2, -2, -2, -2, -2, -3, -2, -2, -2, -2, -2, -2, -2, -2, -2, -2, -2, -2, -2,
            -3, -2, -2, -2, -2, -2, -2, -2, -2, -2, -2, -1, -2, -2, -2, -2, -1, -1, -2, -2,
            -1, -1, -1, -1, -1, -1, -1, 0, -1, -1, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0,
            0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 1, 1,
            0, 0, 1, 0, 0, 0, 0, 1, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0,
            0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, -1, 0, 0, 0, 0, -1, -1, 0,
            -1, -1, -1, -1, -1, -1, -1, -1, -1, -2, -2, -1, -2, -1, -2, -1, -2, -1, -2, -2,
            -1, -2, -2, -1, -2, -1, -2, -1, -1, -1, -1, -1, -1, -1, 0, 0, -1, -1, 0, 0,
            0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 1, 1, 1, 1, 1,
            2, 1, 2, 2, 2, 2, 2, 2, 3, 3, 2, 3, 3, 3, 3, 3, 3, 4, 4, 4,
            4, 4, 4, 4, 4, 4, 4, 4, 4, 4, 4, 4, 4, 4, 4, 4, 4, 4, 4, 4,
            4, 4, 4, 4, 3, 4, 4, 3, 3, 3, 3, 3, 3, 3, 3, 3, 2, 2, 2, 2,
            2, 2, 1, 2, 1, 1, 1, 1, 1, 1, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0,
            0, 0, 0, 0, 0, -1, -1, -1, -1, -2, -2, -2, -1, -2, -2, -3, -2, -2, -2, -3,
            -3, -3, -3, -3, -3, -3, -3, -3, -4, -3, -4, -4, -4, -4, -4, -4, -4, -4, -4, -4,
            -4, -4, -4, -4, -5, -5, -4, -4, -4, -4, -4, -4, -4, -4, -4, -4, -4, -4, -4, -4,
            -3, -4, -3, -4, -4, -3, -3, -3, -3, -3, -3, -3, -3, -2, -3, -3, -2, -2, -2, -2,
            -2, -1, -2, -2, -2, -2, -1, -1, -1, -1, -1, -1, -1, 0, 0, 0, 0, 0, 0, 0,
            0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 1, 1, 1,
            1, 1, 1, 1, 1, 1, 1, 1, 1, 2, 1, 1, 1, 2, 1, 2, 2, 1, 1, 2,
            2, 2, 1, 1, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2,
            1, 2, 2, 2, 2, 1, 2, 2, 2, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1,
            1, 1, 1, 1, 0, 1, 0, 1, 1, 1, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0,
            0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0,
            0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0,
            0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0,
            0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0,
            0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0,
            0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, -1, 0, -1, -1, -1,
            -1, -1, -1, -1, -1, -1, -2, -1, -2, -1, -1, -2, -2, -2, -2, -2, -2, -2, -2, -2,
            -2, -2, -2, -2, -3, -2, -3, -2, -3, -3, -3, -2, -3, -3, -3, -3, -3, -2, -3, -3,
            -3, -2, -3, -3, -2, -2, -2, -3, -2, -2, -2, -2, -2, -2, -2, -2, -2, -2, -2, -1,
            -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, 0, -1, 0, 0, 0, 0, 0, 0, 0,
            0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 1, 0,
            0, 0, 0, 1, 1, 1, 0, 0, 1, 1, 0, 1, 1, 1, 1, 0, 1, 1, 1, 1,
            1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1,
            1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 2,
            1, 2, 1, 2, 1, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2,
            2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 1, 1, 2, 2, 1, 1, 1,
            1, 1, 1, 1, 1, 1, 1, 1, 0, 1, 1, 0, 0, 0, 0, 0, 0, 0, 0, 0,
            0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, -1, 0, 0, -1, -1, -1, -1, -1,
            -1, -1, -1, -1, -1, -1, -1, -1, -2, -1, -2, -2, -2, -2, -2, -2, -2, -2, -2, -2,
            -2, -2, -2, -2, -2, -2, -2, -2, -2, -2, -2, -2, -2, -2, -2, -2, -2, -2, -2, -1,
            -2, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, 0, -1, 0, 0, -1,
            0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0,
            0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 1, 0, 0, 1, 0, 1, 1, 1, 1, 1,
            1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1,
            1, 1, 1, 1, 1, 0, 0, 1, 0, 1, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0,
            0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, -1, -1, -1,
            -1, -1, -1, -1, -1, -1, -1, -1, -2, -2, -2, -2, -2, -2, -2, -2, -2, -2, -2, -2,
            -2, -2, -3, -2, -2, -3, -2, -3, -2, -3, -2, -3, -2, -3, -2, -3, -3, -3, -2, -2,
            -3, -2, -3, -2, -3, -2, -3, -2, -2, -2, -2, -2, -2, -2, -2, -2, -2, -2, -2, -2,
            -2, -2, -1, -2, -1, -1, -2, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, 0, -1, 0,
            0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0,
        };
    }

    private static byte[] wave102() {
        return new byte[] {
            0, 0, -2, -3, -5, -6, -7, -6, -6, -6, -6, -8, -9, -12, -15, -18, -22, -25, -27, -28,
            -26, -24, -20, -16, -12, -7, -3, 0, 2, 4, 6, 10, 12, 14, 14, 14, 12, 9, 5, 2,
            0, -1, -3, -4, -5, -5, -4, -2, 0, -1, -4, -7, -10, -12, -12, -10, -11, -13, -17, -20,
            -21, -18, -13, -9, -8, -9, -10, -9, -6, -3, -1, 1, 4, 7, 9, 9, 9, 9, 10, 12,
            11, 9, 7, 5, 4, 3, 1, 0, -1, 0, 1, 4, 6, 8, 10, 12, 10, 9, 8, 9,
            11, 12, 12, 12, 10, 10, 10, 9, 9, 7, 6, 5, 5, 5, 4, 2, 1, 1, 0, 0,
            0, 0, 0, 0, -1, -2, -4, -5, -6, -6, -6, -6, -6, -7, -9, -12, -15, -19, -23, -26,
            -28, -28, -26, -23, -18, -14, -9, -6, -1, 2, 4, 6, 8, 10, 12, 14, 14, 14, 13, 12,
            8, 4, 1, -1, -2, -4, -5, -6, -6, -5, -5, -4, -5, -8, -11, -13, -13, -12, -12, -12,
            -14, -18, -21, -20, -17, -12, -8, -7, -8, -8, -6, -4, -1, 1, 4, 6, 8, 9, 9, 9,
            10, 12, 12, 10, 8, 6, 5, 4, 1, 0, -2, -2, -1, 1, 5, 8, 10, 12, 12, 11,
            10, 9, 10, 12, 13, 13, 12, 11, 10, 9, 9, 8, 7, 5, 5, 4, 4, 3, 2, 1,
            0, 0, 0, 0, 0, 0, -1, -2, -4, -5, -6, -8, -8, -7, -6, -7, -10, -13, -17, -20,
            -24, -26, -28, -28, -26, -22, -17, -13, -8, -4, 0, 2, 5, 8, 9, 10, 12, 13, 14, 14,
            14, 13, 10, 7, 4, 1, 0, -1, -3, -5, -6, -7, -8, -9, -10, -11, -13, -14, -14, -13,
            -12, -12, -12, -15, -19, -22, -21, -17, -12, -6, -5, -4, -5, -5, -2, 1, 4, 5, 7, 8,
            10, 10, 11, 12, 13, 12, 10, 8, 6, 4, 1, 0, -2, -3, -2, 0, 2, 5, 8, 11,
            13, 13, 12, 10, 9, 10, 11, 12, 12, 12, 10, 9, 8, 8, 7, 6, 4, 4, 4, 4,
            3, 2, 1, 0, -1, -1, -1, -1, -1, -2, -3, -4, -5, -6, -7, -8, -8, -9, -10, -13,
            -17, -21, -25, -28, -29, -28, -26, -21, -16, -10, -6, -2, 1, 4, 6, 9, 11, 13, 13, 13,
            14, 14, 13, 12, 10, 8, 5, 2, 0, -1, -2, -4, -5, -8, -10, -13, -16, -16, -16, -14,
            -14, -13, -12, -11, -10, -11, -14, -18, -21, -21, -17, -12, -6, -2, -2, -4, -3, -1, 2, 6,
            8, 8, 8, 9, 11, 12, 12, 12, 11, 9, 8, 6, 3, 1, -1, -2, -2, -1, 0, 2,
            6, 10, 13, 14, 14, 13, 10, 9, 9, 10, 11, 11, 11, 10, 9, 8, 7, 6, 5, 3,
            2, 2, 2, 3, 2, 0, 0, -1, -1, -2, -3, -4, -4, -4, -5, -6, -6, -7, -8, -9,
            -10, -13, -16, -20, -24, -27, -29, -29, -26, -22, -18, -13, -7, -2, 1, 4, 6, 9, 11, 13,
            14, 14, 14, 14, 13, 12, 12, 10, 8, 5, 2, 0, 0, -1, -2, -5, -9, -13, -18, -21,
            -21, -20, -17, -14, -13, -12, -11, -12, -13, -15, -17, -20, -20, -16, -10, -4, 0, 0, -1, -1,
            0, 4, 8, 9, 9, 8, 9, 12, 13, 12, 11, 9, 9, 7, 5, 2, 0, 0, -1, -1,
            0, 1, 4, 7, 10, 13, 14, 14, 13, 10, 9, 9, 10, 10, 10, 10, 9, 8, 6, 6,
            5, 4, 2, 1, 2, 2, 2, 1, 0, -1, -2, -2, -3, -4, -4, -4, -4, -5, -5, -6,
            -8, -9, -11, -13, -16, -20, -24, -28, -29, -29, -26, -22, -17, -12, -6, -2, 1, 4, 6, 9,
            11, 13, 15, 16, 15, 14, 13, 12, 10, 9, 8, 7, 5, 2, 0, -1, -2, -4, -7, -12,
            -17, -21, -23, -22, -20, -17, -14, -13, -12, -12, -13, -14, -16, -18, -20, -18, -14, -8, -2, 1,
            1, 0, 0, 2, 6, 10, 10, 9, 9, 10, 12, 13, 12, 9, 9, 8, 6, 4, 2, 0,
            0, 0, 0, 0, 1, 4, 7, 10, 12, 13, 13, 13, 10, 9, 9, 9, 10, 10, 10, 9,
            8, 6, 5, 4, 3, 1, 1, 1, 1, 1, 0, 0, -2, -3, -4, -5, -5, -5, -5, -5,
            -5, -6, -7, -9, -11, -14, -17, -21, -24, -27, -29, -29, -26, -21, -16, -10, -5, -1, 2, 6,
            9, 11, 13, 14, 16, 16, 16, 14, 13, 12, 10, 9, 8, 6, 6, 4, 2, 0, -1, -4,
            -6, -11, -16, -21, -24, -24, -22, -20, -17, -14, -12, -12, -12, -13, -15, -17, -19, -19, -16, -10,
            -4, 1, 2, 1, 0, 0, 4, 8, 10, 10, 10, 10, 12, 13, 12, 10, 9, 8, 7, 5,
            4, 2, 1, 1, 1, 0, 0, 1, 3, 6, 9, 12, 13, 14, 13, 11, 9, 8, 9, 9,
            10, 9, 8, 7, 6, 5, 4, 3, 2, 1, 1, 1, 1, 0, -1, -3, -5, -6, -6, -6,
            -6, -5, -5, -6, -8, -10, -12, -16, -19, -22, -25, -27, -28, -28, -25, -21, -16, -10, -5, 0,
            3, 6, 9, 11, 13, 14, 16, 17, 17, 16, 13, 11, 9, 8, 8, 6, 6, 5, 4, 1,
            0, -3, -6, -10, -14, -19, -22, -23, -23, -21, -19, -17, -14, -13, -13, -13, -13, -14, -16, -16,
            -16, -14, -10, -4, 0, 3, 2, 1, 2, 5, 9, 12, 12, 10, 10, 11, 12, 12, 10, 8,
            6, 6, 5, 5, 3, 2, 2, 2, 2, 2, 2, 4, 6, 9, 11, 12, 13, 13, 11, 8,
            8, 8, 9, 9, 8, 7, 6, 5, 4, 3, 3, 2, 1, 0, 0, 0, -1, -3, -5, -6,
            -7, -7, -6, -6, -6, -7, -8, -9, -12, -17, -21, -25, -28, -29, -28, -26, -23, -18, -13, -8,
            -2, 1, 5, 8, 11, 13, 15, 16, 17, 17, 17, 16, 14, 12, 10, 8, 7, 6, 6, 5,
            4, 2, 0, -3, -7, -12, -17, -20, -22, -23, -22, -21, -20, -18, -16, -14, -14, -14, -14, -14,
            -14, -14, -14, -14, -11, -6, -1, 2, 4, 2, 2, 2, 6, 10, 12, 12, 11, 10, 10, 11,
            10, 9, 6, 5, 5, 5, 4, 3, 3, 4, 4, 4, 3, 2, 4, 6, 8, 10, 13, 14,
            13, 10, 8, 6, 6, 8, 8, 8, 6, 5, 4, 2, 2, 2, 1, 0, 0, 0, 0, -1,
            -4, -5, -6, -7, -6, -6, -6, -7, -8, -10, -13, -17, -21, -25, -28, -29, -29, -27, -24, -19,
            -14, -8, -3, 1, 5, 8, 11, 13, 15, 17, 17, 17, 17, 16, 15, 13, 10, 8, 7, 7,
            6, 5, 5, 4, 1, -1, -6, -12, -16, -19, -21, -22, -21, -21, -21, -20, -18, -17, -16, -16,
            -15, -14, -13, -13, -13, -13, -12, -9, -4, 0, 4, 5, 4, 3, 5, 9, 12, 13, 12, 10,
            9, 9, 9, 9, 6, 5, 5, 5, 5, 4, 4, 4, 5, 5, 5, 3, 2, 3, 5, 8,
            10, 13, 14, 13, 11, 8, 6, 6, 7, 8, 7, 5, 4, 4, 3, 3, 2, 1, 0, -1,
            -1, -1, -3, -5, -7, -8, -8, -7, -7, -8, -9, -12, -14, -18, -23, -28, -30, -31, -30, -26,
            -22, -17, -11, -6, -2, 1, 5, 9, 12, 13, 16, 17, 18, 18, 18, 17, 16, 14, 12, 9,
            8, 7, 6, 5, 5, 4, 2, 0, -5, -10, -15, -18, -20, -20, -19, -18, -18, -19, -20, -20,
            -19, -18, -17, -16, -14, -12, -10, -9, -9, -9, -7, -5, 0, 2, 4, 5, 5, 6, 10, 13,
            13, 12, 10, 9, 9, 9, 8, 5, 5, 5, 5, 6, 5, 5, 5, 6, 5, 4, 3, 2,
            4, 5, 8, 11, 13, 13, 13, 12, 9, 6, 6, 7, 6, 6, 5, 4, 2, 2, 2, 1,
            0, -1, -2, -3, -4, -5, -6, -8, -8, -8, -7, -8, -9, -11, -13, -17, -20, -24, -28, -30,
            -30, -28, -24, -18, -12, -7, -2, 1, 5, 8, 10, 13, 16, 17, 18, 18, 18, 17, 16, 14,
            12, 10, 9, 7, 6, 5, 5, 4, 2, 0, -4, -9, -15, -19, -21, -20, -18, -17, -17, -18,
            -19, -20, -20, -20, -18, -17, -16, -13, -10, -9, -8, -8, -8, -6, -2, 1, 5, 6, 5, 5,
            8, 12, 13, 13, 11, 8, 8, 8, 8, 7, 6, 5, 6, 7, 7, 6, 6, 6, 6, 5,
            4, 3, 2, 3, 5, 7, 9, 12, 13, 13, 11, 9, 6, 4, 5, 5, 5, 5, 4, 2,
            2, 1, 1, 0, -1, -3, -4, -5, -5, -6, -8, -8, -8, -8, -9, -12, -14, -17, -21, -24,
            -28, -30, -30, -28, -24, -19, -13, -8, -2, 1, 5, 8, 11, 14, 16, 18, 18, 19, 18, 18,
            16, 14, 13, 11, 9, 8, 6, 5, 4, 3, 2, 0, -3, -8, -13, -18, -20, -20, -18, -17,
            -16, -16, -17, -19, -21, -21, -21, -19, -17, -14, -11, -8, -6, -5, -6, -7, -6, -3, 1, 5,
            6, 6, 7, 9, 12, 14, 13, 10, 8, 6, 7, 7, 6, 6, 6, 6, 8, 8, 8, 7,
            6, 6, 5, 4, 4, 4, 4, 5, 6, 9, 10, 12, 12, 11, 8, 5, 4, 4, 4, 4,
            4, 3, 2, 1, 1, 0, -1, -2, -5, -6, -6, -6, -8, -8, -9, -9, -10, -12, -14, -18,
            -21, -25, -28, -30, -30, -28, -24, -19, -13, -6, -1, 2, 5, 8, 11, 14, 16, 18, 19, 19,
            19, 18, 17, 15, 13, 12, 10, 9, 7, 6, 4, 3, 1, -1, -4, -8, -13, -16, -19, -20,
            -18, -17, -14, -14, -16, -18, -19, -20, -20, -18, -17, -15, -12, -9, -6, -5, -6, -7, -8, -6,
            -2, 2, 6, 8, 8, 8, 9, 12, 13, 12, 9, 8, 7, 7, 8, 7, 6, 6, 7, 8,
            8, 7, 6, 5, 5, 5, 5, 5, 4, 5, 5, 6, 8, 10, 11, 12, 10, 8, 5, 3,
            3, 4, 4, 4, 3, 1, 0, 0, -1, -1, -4, -5, -7, -8, -8, -8, -9, -10, -11, -13,
            -15, -18, -22, -25, -28, -29, -29, -28, -24, -18, -13, -7, -2, 1, 5, 9, 12, 14, 17, 18,
            19, 19, 19, 18, 17, 16, 14, 12, 10, 9, 8, 6, 4, 2, 1, -1, -5, -8, -12, -16,
            -18, -19, -19, -18, -16, -14, -15, -17, -19, -20, -20, -19, -17, -15, -12, -9, -6, -4, -3, -4,
            -5, -5, -4, 0, 4, 7, 8, 8, 8, 9, 10, 11, 10, 9, 7, 6, 7, 8, 7, 7,
            7, 7, 8, 8, 6, 6, 5, 5, 5, 6, 6, 5, 5, 5, 6, 8, 9, 10, 11, 10,
            7, 5, 3, 3, 4, 4, 4, 2, 1, 0, -1, -2, -4, -5, -6, -8, -9, -9, -10, -11,
            -12, -14, -17, -20, -24, -26, -28, -29, -28, -25, -22, -18, -13, -7, -2, 2, 6, 9, 12, 15,
            17, 18, 19, 19, 19, 18, 17, 16, 14, 13, 11, 10, 8, 6, 5, 3, 1, -1, -5, -9,
            -12, -15, -17, -19, -20, -18, -17, -15, -15, -16, -18, -20, -20, -19, -17, -15, -12, -9, -6, -4,
            -2, -1, -2, -4, -4, -2, 0, 5, 8, 9, 9, 8, 9, 9, 10, 10, 8, 6, 6, 7,
            8, 7, 7, 6, 7, 7, 6, 5, 4, 4, 5, 6, 6, 6, 5, 5, 5, 6, 8, 9,
            10, 10, 9, 7, 5, 2, 2, 3, 3, 2, 1, 0, -1, -2, -3, -4, -6, -8, -9, -9,
            -10, -11, -13, -15, -17, -20, -22, -25, -27, -28, -26, -25, -22, -18, -13, -8, -3, 1, 5, 9,
            12, 15, 17, 18, 19, 20, 19, 18, 17, 16, 14, 13, 12, 10, 9, 7, 5, 3, 1, -2,
            -6, -9, -12, -14, -17, -18, -18, -18, -17, -16, -15, -16, -17, -18, -19, -18, -17, -15, -13, -10,
            -8, -5, -2, -1, -2, -2, -4, -3, 0, 3, 7, 9, 9, 8, 8, 9, 10, 10, 8, 6,
            6, 6, 8, 8, 7, 7, 7, 7, 6, 5, 4, 4, 5, 6, 7, 6, 6, 6, 5, 4,
            5, 6, 8, 9, 9, 9, 7, 5, 3, 2, 2, 2, 1, 0, -2, -4, -4, -5, -5, -6,
            -8, -9, -10, -11, -12, -14, -16, -19, -22, -24, -26, -26, -26, -24, -21, -18, -15, -10, -5, 0,
            4, 7, 10, 13, 16, 18, 18, 19, 19, 18, 17, 16, 14, 13, 12, 11, 9, 8, 6, 4,
            1, -2, -6, -9, -12, -13, -14, -16, -17, -18, -18, -18, -17, -16, -16, -16, -17, -17, -16, -14,
            -13, -10, -8, -5, -3, -2, -1, -2, -2, -3, -2, 0, 5, 9, 10, 9, 8, 7, 9, 10,
            9, 8, 6, 6, 6, 8, 7, 6, 6, 6, 6, 5, 4, 4, 5, 6, 7, 8, 8, 7,
            6, 5, 5, 6, 7, 8, 9, 9, 9, 7, 5, 2, 1, 1, 1, 0, -1, -2, -4, -5,
            -5, -5, -6, -8, -10, -12, -13, -15, -17, -19, -22, -24, -26, -26, -26, -25, -22, -19, -16, -11,
            -6, -1, 3, 7, 10, 13, 16, 18, 19, 19, 19, 18, 18, 17, 15, 14, 12, 11, 10, 9,
            6, 4, 1, -1, -5, -9, -12, -14, -14, -14, -16, -17, -18, -18, -18, -17, -16, -15, -16, -16,
            -14, -13, -12, -10, -9, -6, -5, -3, -1, -1, -1, -1, -1, -1, 1, 4, 8, 10, 9, 8,
            7, 8, 9, 10, 8, 7, 6, 6, 7, 7, 6, 5, 5, 5, 5, 5, 5, 5, 6, 8,
            8, 8, 7, 6, 5, 4, 5, 5, 6, 8, 8, 8, 6, 5, 2, 0, 0, 0, 0, -2,
            -3, -4, -5, -5, -6, -7, -9, -12, -14, -16, -18, -21, -22, -24, -25, -26, -25, -24, -21, -17,
            -14, -10, -7, -3, 1, 6, 10, 13, 15, 17, 18, 20, 20, 19, 18, 16, 15, 14, 13, 11,
            10, 8, 6, 4, 1, -1, -6, -9, -12, -12, -13, -13, -13, -15, -17, -19, -19, -17, -16, -15,
            -15, -15, -14, -14, -13, -11, -10, -8, -6, -4, -2, -1, 0, 0, 0, 0, 0, 1, 4, 7,
            9, 8, 7, 6, 7, 9, 9, 9, 7, 6, 6, 7, 7, 5, 4, 4, 4, 5, 6, 6,
            7, 8, 9, 9, 9, 8, 6, 5, 4, 4, 5, 6, 8, 8, 8, 7, 5, 1, 0, -1,
            -1, -2, -3, -4, -5, -6, -6, -7, -9, -11, -14, -17, -20, -22, -24, -25, -26, -26, -25, -24,
            -21, -17, -14, -10, -7, -3, 1, 5, 9, 13, 15, 16, 18, 18, 20, 19, 18, 16, 15, 14,
            13, 12, 10, 9, 7, 5, 2, -1, -5, -8, -10, -12, -12, -12, -13, -14, -17, -18, -19, -18,
            -17, -16, -15, -15, -14, -12, -12, -11, -10, -8, -6, -5, -2, 0, 0, 0, 0, 0, 0, 0,
            2, 5, 8, 9, 8, 7, 8, 9, 10, 10, 8, 6, 6, 7, 6, 5, 4, 2, 3, 4,
            5, 6, 6, 8, 8, 9, 9, 9, 8, 6, 5, 4, 4, 5, 6, 7, 8, 7, 6, 4,
            0, -1, -2, -2, -3, -4, -5, -6, -6, -8, -9, -10, -13, -17, -21, -24, -25, -25, -26, -25,
            -24, -22, -20, -17, -13, -10, -6, -3, 0, 3, 8, 12, 14, 16, 17, 17, 18, 18, 18, 16,
            16, 14, 14, 13, 12, 9, 8, 5, 2, 0, -4, -8, -9, -10, -12, -12, -13, -14, -16, -18,
            -20, -19, -17, -16, -16, -15, -14, -13, -11, -10, -9, -9, -8, -6, -3, -1, 0, 0, 0, 0,
            0, 0, 2, 4, 7, 9, 8, 7, 7, 8, 9, 9, 8, 7, 6, 6, 6, 5, 4, 2,
            3, 4, 5, 6, 8, 8, 9, 9, 9, 9, 8, 7, 6, 5, 4, 4, 4, 6, 6, 6,
            6, 5, 2, 0, -2, -3, -3, -3, -4, -5, -6, -7, -8, -10, -12, -14, -18, -22, -25, -26,
            -26, -26, -25, -23, -21, -18, -14, -10, -7, -3, 0, 2, 6, 9, 13, 16, 17, 17, 18, 17,
            17, 17, 16, 14, 13, 13, 11, 9, 7, 5, 2, 0, -4, -6, -8, -9, -9, -10, -11, -12,
            -15, -17, -20, -20, -19, -17, -15, -14, -13, -13, -11, -9, -9, -8, -8, -6, -4, -2, 0, 1,
            2, 1, 1, 0, 0, 2, 4, 7, 8, 8, 8, 7, 8, 9, 9, 8, 6, 5, 4, 4,
            3, 2, 2, 4, 5, 6, 8, 9, 9, 10, 10, 9, 9, 8, 7, 6, 5, 4, 4, 5,
            5, 6, 6, 5, 4, 1, -1, -3, -4, -4, -4, -5, -6, -8, -9, -10, -12, -14, -18, -22,
            -25, -26, -26, -25, -24, -22, -21, -18, -15, -11, -7, -3, 0, 2, 5, 8, 11, 14, 16, 17,
            17, 17, 17, 17, 16, 14, 14, 13, 12, 10, 8, 5, 2, 0, -3, -5, -6, -7, -8, -9,
            -10, -12, -15, -18, -20, -20, -19, -17, -15, -14, -13, -12, -10, -9, -8, -8, -8, -7, -5, -2,
            0, 1, 2, 3, 2, 1, 0, 1, 2, 4, 6, 8, 8, 7, 7, 8, 9, 9, 8, 6,
            4, 4, 3, 3, 3, 3, 4, 6, 7, 8, 9, 9, 9, 9, 9, 8, 7, 5, 5, 4,
            4, 4, 4, 4, 5, 5, 4, 2, 0, -2, -4, -4, -5, -5, -6, -7, -9, -10, -12, -13,
            -16, -19, -22, -25, -26, -27, -26, -24, -22, -20, -16, -13, -8, -4, 0, 4, 6, 8, 9, 12,
            14, 17, 17, 17, 16, 16, 16, 16, 15, 14, 12, 10, 8, 6, 2, 0, -3, -4, -5, -5,
            -6, -7, -9, -11, -14, -17, -20, -21, -20, -18, -16, -14, -14, -13, -11, -9, -7, -6, -7, -8,
            -6, -4, -1, 1, 2, 3, 3, 3, 1, 0, 0, 1, 4, 6, 8, 8, 8, 7, 8, 9,
            9, 8, 5, 3, 3, 3, 4, 4, 5, 6, 7, 8, 9, 9, 9, 10, 9, 9, 8, 6,
            5, 5, 4, 4, 4, 4, 4, 4, 4, 3, 1, 0, -2, -5, -5, -5, -6, -7, -9, -11,
            -13, -16, -18, -20, -23, -26, -28, -29, -28, -25, -22, -20, -16, -12, -8, -2, 1, 5, 8, 9,
            10, 10, 12, 14, 17, 17, 16, 15, 14, 14, 14, 14, 13, 10, 8, 5, 2, 0, -2, -4,
            -4, -4, -4, -5, -7, -10, -13, -16, -18, -20, -20, -19, -17, -14, -13, -13, -12, -10, -8, -6,
            -6, -6, -6, -5, -3, 0, 2, 3, 4, 4, 2, 1, 0, 1, 3, 6, 8, 8, 8, 7,
            8, 8, 8, 7, 5, 2, 2, 2, 4, 5, 6, 6, 8, 8, 9, 9, 9, 9, 9, 9,
            8, 8, 6, 6, 5, 4, 3, 2, 2, 3, 3, 2, 2, 1, -1, -3, -5, -7, -8, -8,
            -9, -10, -13, -16, -18, -20, -21, -24, -26, -28, -28, -26, -24, -20, -17, -13, -9, -3, 1, 5,
            9, 11, 12, 12, 11, 12, 13, 15, 16, 15, 14, 13, 13, 13, 13, 11, 9, 5, 2, 0,
            -1, -2, -3, -3, -3, -4, -5, -8, -11, -14, -17, -19, -20, -20, -18, -15, -13, -12, -12, -11,
            -9, -7, -5, -4, -5, -5, -4, -2, 0, 2, 3, 3, 2, 1, 0, 1, 3, 6, 8, 8,
            8, 7, 8, 8, 8, 7, 5, 2, 2, 3, 4, 5, 6, 7, 8, 8, 8, 8, 9, 9,
            9, 9, 8, 8, 8, 6, 5, 4, 3, 2, 2, 2, 2, 2, 2, 1, 0, -1, -4, -6,
            -7, -8, -9, -10, -13, -15, -17, -20, -21, -22, -24, -26, -27, -27, -25, -22, -18, -14, -10, -5,
            0, 4, 8, 11, 13, 14, 13, 12, 12, 12, 13, 13, 14, 14, 13, 12, 11, 10, 9, 7,
            4, 1, 0, -1, -1, -2, -2, -3, -4, -6, -9, -13, -16, -18, -20, -20, -19, -17, -15, -13,
            -12, -12, -10, -9, -6, -3, -2, -2, -3, -2, -1, 0, 2, 3, 4, 2, 1, 1, 2, 4,
            6, 8, 8, 7, 7, 8, 8, 6, 5, 3, 2, 2, 3, 5, 6, 8, 9, 9, 9, 9,
            8, 8, 8, 8, 8, 8, 8, 8, 6, 5, 4, 2, 1, 0, 1, 1, 1, 1, 0, 0,
            -2, -4, -6, -9, -9, -10, -12, -14, -17, -19, -21, -22, -23, -25, -26, -27, -26, -25, -21, -17,
            -12, -6, -1, 2, 7, 10, 13, 15, 15, 14, 13, 12, 11, 11, 12, 13, 13, 12, 10, 8,
            7, 6, 4, 1, 0, -1, -1, -1, -1, -2, -4, -6, -9, -12, -14, -17, -19, -20, -19, -17,
            -14, -12, -11, -10, -10, -9, -6, -3, -1, -1, -1, -1, -1, -1, 0, 1, 3, 4, 2, 1,
            1, 2, 4, 6, 8, 8, 6, 6, 6, 6, 5, 3, 2, 2, 4, 5, 6, 8, 9, 9,
            9, 10, 9, 9, 8, 8, 8, 8, 8, 7, 6, 6, 5, 4, 2, 0, 0, 0, 0, 1,
            0, 0, -1, -4, -6, -8, -10, -12, -13, -14, -16, -19, -21, -22, -23, -24, -25, -27, -27, -26,
            -23, -18, -13, -7, -2, 2, 6, 10, 13, 15, 16, 16, 15, 13, 12, 10, 9, 9, 10, 11,
            10, 9, 6, 5, 4, 4, 2, 1, 0, 0, 0, -1, -2, -5, -8, -11, -13, -16, -18, -20,
            -20, -18, -16, -13, -11, -10, -10, -9, -7, -4, -2, -1, 0, 0, -1, -1, 0, 0, 2, 3,
            3, 2, 2, 2, 4, 6, 7, 8, 7, 6, 6, 5, 5, 4, 3, 3, 4, 5, 6, 7,
            8, 9, 10, 10, 10, 9, 9, 8, 8, 7, 7, 7, 6, 6, 5, 4, 2, 1, 0, -1,
            0, 0, 0, 0, 0, -2, -4, -6, -9, -11, -12, -14, -16, -18, -20, -21, -22, -22, -23, -24,
            -25, -26, -25, -22, -17, -10, -5, 0, 5, 8, 12, 13, 16, 16, 16, 15, 13, 12, 9, 8,
            8, 8, 9, 9, 6, 4, 2, 2, 2, 2, 2, 1, 0, 0, -2, -5, -8, -10, -12, -14,
            -16, -17, -19, -19, -17, -14, -12, -10, -10, -9, -8, -5, -2, 0, 0, 0, 0, 0, 0, 0,
            0, 1, 3, 4, 4, 3, 2, 3, 5, 7, 8, 6, 5, 3, 2, 2, 2, 3, 4, 4,
            6, 8, 8, 9, 10, 10, 11, 10, 9, 8, 8, 8, 8, 7, 7, 6, 5, 4, 3, 2,
            0, -1, -1, -2, -1, -1, -1, -2, -3, -5, -8, -11, -13, -14, -16, -17, -19, -21, -22, -23,
            -24, -24, -25, -26, -26, -23, -18, -12, -5, 0, 4, 8, 11, 14, 16, 17, 17, 16, 15, 13,
            11, 9, 7, 5, 5, 5, 5, 4, 2, 1, 2, 3, 4, 4, 2, 0, -2, -4, -7, -9,
            -12, -14, -16, -17, -18, -19, -18, -15, -12, -10, -9, -9, -8, -6, -4, -1, 0, 1, 1, 2,
            1, 0, 0, 0, 2, 4, 5, 4, 4, 4, 4, 6, 8, 7, 5, 2, 1, 2, 2, 4,
            4, 5, 6, 8, 9, 9, 10, 10, 11, 11, 10, 9, 8, 8, 8, 7, 6, 5, 4, 4,
            3, 2, 1, 0, -1, -2, -2, -2, -2, -2, -2, -4, -6, -9, -12, -14, -16, -17, -18, -19,
            -21, -22, -22, -24, -24, -25, -26, -26, -22, -17, -10, -3, 2, 6, 9, 12, 14, 16, 17, 17,
            17, 15, 13, 11, 9, 6, 4, 3, 3, 4, 4, 2, 2, 2, 4, 5, 4, 1, -1, -4,
            -6, -8, -10, -12, -14, -15, -17, -18, -18, -17, -14, -11, -9, -8, -8, -7, -5, -2, 0, 0,
            1, 1, 2, 2, 1, 0, 0, 2, 4, 4, 4, 4, 4, 5, 6, 6, 5, 2, 1, 0,
            2, 4, 5, 6, 7, 9, 9, 9, 10, 10, 11, 11, 10, 9, 9, 8, 8, 7, 6, 5,
            4, 4, 2, 2, 1, 1, 0, -1, -2, -2, -2, -2, -3, -4, -5, -8, -10, -13, -14, -16,
            -17, -18, -20, -21, -22, -22, -24, -24, -24, -24, -22, -20, -14, -8, -1, 3, 8, 10, 13, 14,
            16, 17, 17, 16, 15, 13, 10, 7, 4, 1, 0, 1, 2, 3, 2, 2, 3, 4, 5, 3,
            0, -4, -6, -9, -10, -11, -13, -15, -16, -17, -17, -17, -15, -12, -9, -8, -7, -6, -4, -2,
            -1, 0, 1, 2, 3, 4, 2, 1, 1, 1, 2, 4, 4, 4, 4, 4, 4, 5, 4, 2,
            1, 0, 1, 3, 5, 7, 8, 9, 9, 10, 10, 10, 10, 11, 11, 10, 10, 9, 9, 8,
            6, 5, 4, 3, 2, 1, 1, 0, 0, -1, -2, -3, -4, -4, -4, -4, -5, -7, -9, -12,
            -14, -16, -17, -18, -19, -20, -22, -23, -24, -24, -24, -23, -22, -20, -16, -9, -4, 1, 6, 10,
            12, 14, 16, 17, 17, 17, 16, 14, 12, 9, 6, 1, -1, -2, 0, 1, 4, 4, 4, 4,
            4, 3, 1, -2, -6, -9, -10, -11, -12, -13, -15, -17, -17, -17, -15, -13, -11, -9, -8, -6,
            -5, -2, -1, 0, 0, 1, 2, 4, 5, 4, 2, 2, 2, 2, 4, 4, 4, 4, 5, 4,
            4, 2, 1, 0, 0, 2, 4, 6, 8, 9, 9, 10, 10, 10, 10, 11, 11, 11, 10, 9,
            9, 8, 7, 6, 5, 4, 2, 2, 1, 0, 0, 0, -1, -2, -4, -5, -5, -5, -5, -6,
            -8, -10, -12, -14, -16, -17, -18, -20, -21, -23, -24, -24, -24, -22, -21, -18, -16, -13, -8, -2,
            2, 6, 10, 12, 14, 16, 17, 17, 17, 16, 14, 11, 8, 5, 1, -1, -3, -2, 0, 3,
            5, 5, 3, 1, 0, -1, -4, -7, -9, -10, -11, -11, -12, -14, -16, -17, -15, -12, -10, -9,
            -8, -7, -5, -3, -1, 0, 0, 0, 2, 4, 5, 5, 5, 4, 3, 3, 4, 4, 4, 4,
            4, 4, 3, 1, 1, 1, 1, 2, 4, 5, 8, 9, 10, 10, 10, 10, 10, 10, 10, 10,
            10, 10, 9, 8, 7, 6, 4, 3, 1, 0, 0, 0, 0, -1, -1, -2, -4, -4, -5, -5,
            -6, -7, -8, -9, -11, -13, -15, -17, -18, -19, -21, -22, -24, -24, -24, -22, -19, -16, -13, -11,
            -9, -5, -1, 3, 6, 10, 12, 14, 16, 16, 17, 16, 14, 12, 9, 6, 4, 1, -2, -4,
            -2, 0, 3, 4, 3, 1, -1, -3, -5, -7, -9, -10, -11, -11, -11, -12, -14, -16, -15, -13,
            -10, -8, -7, -6, -5, -3, -1, 0, 0, 0, 1, 2, 4, 6, 6, 6, 6, 5, 4, 3,
            3, 4, 4, 3, 2, 1, 0, 0, 1, 3, 4, 6, 7, 9, 10, 10, 10, 10, 10, 9,
            9, 10, 10, 10, 9, 9, 8, 7, 5, 4, 2, 2, 1, 0, 0, 0, -1, -2, -3, -4,
            -5, -6, -8, -8, -8, -9, -10, -12, -14, -16, -18, -20, -22, -24, -25, -25, -24, -22, -18, -14,
            -12, -9, -8, -6, -3, 0, 5, 9, 12, 13, 14, 16, 16, 16, 14, 13, 10, 8, 5, 3,
            0, -2, -4, -2, 0, 2, 4, 2, -1, -5, -6, -8, -8, -9, -10, -10, -9, -9, -10, -13,
            -14, -14, -12, -9, -8, -6, -6, -5, -3, -1, 0, 0, 0, 1, 3, 5, 7, 8, 8, 6,
            5, 3, 3, 3, 3, 3, 2, 1, 0, 0, 1, 3, 5, 6, 7, 8, 9, 10, 11, 11,
            10, 10, 9, 9, 10, 10, 9, 9, 9, 8, 6, 4, 2, 1, 1, 0, 0, 0, -1, -2,
            -3, -5, -6, -7, -8, -9, -9, -9, -10, -11, -12, -14, -17, -21, -23, -25, -26, -28, -26, -24,
            -20, -14, -9, -5, -4, -2, -2, -1, 1, 5, 8, 11, 13, 14, 15, 15, 14, 12, 10, 8,
            6, 5, 2, 0, -2, -3, -2, 0, 2, 2, 0, -5, -7, -8, -8, -8, -9, -10, -10, -10,
            -12, -13, -14, -13, -11, -8, -5, -5, -5, -5, -3, -1, 0, 0, 0, 0, 2, 5, 6, 8,
            8, 9, 8, 6, 4, 2, 1, 1, 0, 0, 0, 1, 1, 2, 5, 6, 8, 8, 9, 10,
            11, 12, 11, 10, 10, 9, 9, 10, 9, 9, 9, 8, 7, 5, 4, 2, 1, 1, 0, 0,
            -1, -2, -3, -4, -5, -6, -8, -9, -10, -10, -10, -11, -12, -13, -16, -18, -22, -25, -26, -27,
            -26, -24, -20, -15, -10, -5, -2, 0, 0, -1, 0, 2, 5, 8, 10, 12, 13, 13, 13, 12,
            10, 9, 7, 6, 5, 3, 1, -1, -3, -3, -1, 0, -1, -4, -8, -10, -10, -9, -9, -9,
            -9, -10, -11, -12, -13, -13, -12, -9, -6, -3, -2, -3, -2, -1, 0, 1, 1, 1, 1, 3,
            5, 7, 8, 9, 9, 8, 5, 2, 0, -1, -1, 0, 1, 2, 2, 4, 5, 7, 8, 9,
            9, 9, 10, 11, 11, 11, 10, 9, 9, 9, 9, 8, 8, 6, 6, 5, 4, 2, 1, 0,
            0, 0, -1, -2, -3, -4, -5, -6, -8, -8, -9, -9, -9, -10, -10, -12, -14, -18, -21, -25,
            -27, -28, -28, -25, -21, -16, -11, -6, -1, 0, 1, 1, 1, 2, 4, 6, 8, 9, 11, 12,
            12, 11, 10, 9, 7, 6, 6, 5, 4, 2, 0, -3, -5, -6, -6, -6, -6, -9, -10, -11,
            -10, -8, -8, -10, -12, -13, -13, -12, -10, -8, -5, -1, 0, -1, -1, 0, 1, 2, 2, 1,
            1, 2, 4, 6, 7, 8, 9, 9, 8, 5, 1, -1, -2, -1, 0, 1, 3, 4, 5, 6,
            8, 9, 9, 10, 10, 11, 12, 12, 12, 10, 9, 8, 8, 8, 8, 6, 6, 5, 4, 2,
            1, 0, 0, 0, -1, -2, -3, -4, -5, -6, -7, -8, -9, -9, -9, -10, -10, -12, -14, -18,
            -21, -24, -27, -28, -27, -25, -21, -16, -11, -6, -2, 1, 3, 4, 3, 2, 2, 4, 5, 6,
            8, 9, 9, 9, 9, 9, 8, 7, 6, 5, 6, 5, 2, -1, -5, -9, -10, -10, -8, -8,
            -9, -11, -11, -9, -8, -8, -10, -12, -13, -13, -10, -8, -4, -1, 0, 0, 0, 1, 1, 2,
            2, 1, 2, 2, 4, 5, 6, 7, 8, 9, 9, 7, 4, 0, -2, -2, 0, 2, 4, 5,
            6, 7, 8, 9, 9, 10, 9, 9, 10, 11, 11, 11, 10, 9, 8, 7, 7, 6, 6, 5,
            4, 3, 2, 1, 0, 0, -1, -2, -3, -4, -6, -7, -8, -9, -9, -10, -10, -10, -11, -13,
            -14, -17, -21, -24, -26, -28, -27, -25, -21, -17, -12, -6, -2, 1, 4, 6, 6, 5, 4, 3,
            4, 5, 5, 6, 7, 7, 8, 8, 8, 8, 6, 6, 6, 5, 4, 1, -4, -9, -13, -14,
            -13, -10, -9, -10, -10, -10, -9, -8, -8, -9, -11, -12, -11, -8, -5, -2, 0, 1, 1, 1,
            2, 2, 2, 2, 2, 2, 3, 4, 5, 5, 6, 8, 9, 8, 6, 2, 0, -2, -1, 1,
            4, 5, 7, 8, 8, 9, 10, 10, 10, 10, 9, 10, 10, 11, 10, 9, 8, 6, 6, 6,
            5, 5, 4, 4, 3, 2, 1, 0, -1, -2, -3, -4, -5, -6, -7, -8, -9, -9, -9, -10,
            -10, -12, -14, -17, -20, -23, -26, -28, -28, -26, -22, -18, -13, -8, -3, 0, 4, 6, 8, 8,
            6, 5, 4, 4, 4, 4, 4, 4, 5, 6, 6, 7, 7, 6, 5, 5, 5, 3, 0, -6,
            -13, -18, -17, -14, -10, -9, -9, -10, -11, -10, -9, -8, -9, -11, -12, -10, -5, -1, 1, 2,
            2, 2, 3, 3, 3, 2, 2, 2, 3, 4, 5, 5, 6, 8, 8, 8, 7, 5, 2, 0,
            0, 0, 2, 5, 8, 9, 9, 9, 9, 10, 10, 10, 10, 9, 10, 10, 10, 9, 8, 6,
            5, 4, 4, 4, 4, 4, 3, 2, 1, 0, -1, -2, -3, -4, -5, -6, -7, -7, -8, -9,
            -9, -9, -10, -12, -14, -17, -20, -23, -25, -27, -27, -25, -22, -18, -14, -9, -4, 0, 3, 6,
            8, 10, 10, 9, 6, 5, 3, 2, 1, 0, 1, 2, 4, 5, 6, 6, 6, 5, 5, 3,
            1, -3, -10, -16, -20, -20, -17, -13, -9, -9, -11, -12, -11, -9, -7, -8, -9, -10, -7, -2,
            1, 4, 5, 5, 5, 5, 5, 5, 4, 4, 4, 4, 4, 5, 5, 5, 6, 6, 6, 5,
            4, 2, 1, 0, 1, 4, 7, 9, 10, 10, 10, 10, 10, 10, 10, 9, 9, 9, 9, 9,
            8, 7, 5, 5, 4, 3, 3, 3, 3, 3, 2, 1, 0, -2, -4, -4, -5, -6, -7, -8,
            -8, -9, -9, -9, -10, -12, -15, -18, -22, -25, -27, -28, -27, -24, -20, -15, -10, -6, -3, 0,
            4, 6, 9, 11, 12, 12, 10, 6, 4, 2, 0, 0, -1, -1, 0, 1, 4, 5, 6, 5,
            4, 1, -1, -4, -8, -13, -17, -20, -21, -18, -14, -10, -9, -10, -11, -11, -9, -8, -7, -7,
            -7, -5, 0, 5, 6, 6, 5, 5, 6, 8, 6, 5, 5, 5, 5, 5, 4, 4, 4, 5,
            5, 5, 4, 4, 4, 2, 2, 4, 6, 9, 10, 10, 10, 10, 10, 10, 10, 10, 9, 8,
            8, 9, 8, 7, 6, 5, 3, 2, 2, 2, 2, 2, 2, 1, 0, -1, -2, -4, -5, -6,
            -6, -6, -7, -7, -8, -8, -9, -11, -14, -17, -20, -24, -26, -27, -27, -25, -22, -18, -13, -9,
            -5, -1, 1, 4, 7, 10, 12, 13, 12, 10, 7, 4, 2, 0, -1, -2, -3, -2, -1, 1,
            3, 4, 3, 1, -2, -5, -8, -10, -13, -16, -20, -20, -17, -13, -10, -9, -10, -12, -12, -10,
            -8, -6, -6, -5, -1, 4, 6, 8, 7, 6, 8, 9, 9, 7, 6, 5, 5, 5, 4, 3,
            3, 3, 3, 4, 4, 5, 5, 5, 5, 5, 5, 8, 9, 11, 12, 12, 11, 11, 11, 11,
            10, 10, 9, 8, 8, 8, 6, 5, 2, 1, 1, 1, 2, 2, 2, 1, 0, 0, -2, -4,
            -5, -6, -6, -6, -6, -6, -7, -8, -9, -12, -14, -17, -21, -24, -26, -28, -28, -25, -22, -18,
            -12, -8, -4, -1, 1, 4, 7, 10, 12, 13, 14, 13, 10, 6, 3, 1, -1, -2, -4, -4,
            -4, -2, 0, 2, 2, 1, -2, -6, -9, -10, -11, -13, -16, -19, -20, -19, -16, -11, -9, -9,
            -10, -11, -9, -6, -4, -3, -1, 2, 7, 10, 9, 8, 8, 9, 10, 10, 9, 6, 5, 5,
            4, 2, 1, 0, 0, 1, 2, 4, 6, 7, 8, 8, 6, 6, 8, 10, 12, 12, 12, 12,
            11, 10, 10, 10, 9, 8, 8, 7, 7, 6, 4, 2, 1, 1, 1, 1, 1, 0, 0, 0,
            -2, -3, -5, -6, -7, -6,
        };
    }

    private static byte[] wave103() {
        return new byte[] {
            4, 13, 14, 14, 14, 10, 8, 6, 5, 5, 6, 6, 6, 3, 0, -4, -7, -9, -9, -6,
            -4, -2, 1, 6, 9, 7, 3, 4, 4, 2, -1, -5, -8, -5, 0, 4, 7, 10, 11, 11,
            9, 6, 4, 2, 0, -1, -2, -4, -5, -6, -9, -11, -14, -17, -20, -24, -27, -27, -21, -14,
            -7, 3, 12, 13, 15, 14, 11, 9, 6, 5, 5, 6, 7, 7, 4, 0, -3, -6, -8, -9,
            -7, -5, -3, 0, 4, 8, 8, 4, 3, 5, 3, -1, -5, -6, -4, 1, 5, 7, 10, 11,
            11, 10, 6, 3, 2, 0, -1, -2, -4, -5, -6, -9, -11, -12, -15, -18, -22, -25, -27, -23,
            -16, -10, 0, 9, 13, 15, 15, 11, 9, 7, 5, 5, 6, 7, 7, 5, 1, -3, -6, -7,
            -9, -8, -6, -4, -1, 1, 6, 8, 6, 3, 4, 4, 0, -4, -4, -3, 0, 5, 7, 10,
            11, 11, 10, 7, 3, 1, 0, -2, -3, -4, -5, -6, -8, -10, -12, -13, -16, -20, -24, -26,
            -23, -18, -12, -3, 7, 12, 14, 16, 12, 9, 7, 5, 5, 6, 7, 7, 5, 2, -1, -5,
            -7, -9, -9, -7, -5, -2, 0, 3, 7, 7, 4, 3, 3, 0, -4, -4, -2, 0, 5, 8,
            10, 11, 11, 10, 8, 4, 1, 0, -1, -3, -4, -5, -7, -7, -9, -11, -12, -15, -19, -23,
            -27, -25, -20, -14, -5, 4, 11, 14, 17, 14, 10, 8, 6, 5, 7, 7, 7, 5, 2, -1,
            -4, -7, -9, -9, -8, -6, -3, -1, 1, 5, 7, 5, 3, 3, 0, -4, -3, 0, 1, 5,
            8, 10, 10, 11, 10, 8, 5, 2, 0, -1, -3, -5, -6, -7, -8, -9, -10, -11, -13, -16,
            -20, -24, -24, -21, -16, -9, 1, 10, 13, 16, 15, 10, 9, 6, 5, 7, 7, 6, 5, 3,
            0, -3, -6, -9, -9, -8, -6, -4, -2, 0, 3, 7, 7, 3, 2, 0, -3, -1, 1, 3,
            5, 9, 10, 10, 11, 10, 9, 5, 2, 0, -1, -4, -6, -7, -8, -7, -9, -10, -11, -13,
            -16, -20, -23, -25, -23, -19, -10, 1, 9, 12, 16, 16, 11, 9, 7, 6, 7, 7, 6, 5,
            3, 0, -2, -6, -9, -10, -9, -7, -5, -4, -2, 1, 5, 8, 6, 1, 0, -1, 0, 2,
            4, 5, 8, 11, 11, 10, 10, 9, 6, 3, 0, -1, -3, -5, -7, -8, -9, -9, -9, -10,
            -12, -15, -19, -22, -24, -23, -19, -12, 0, 8, 12, 16, 16, 12, 10, 8, 6, 7, 7, 6,
            5, 3, 0, -2, -5, -8, -10, -10, -7, -5, -4, -3, -1, 3, 6, 7, 2, -1, -1, 0,
            3, 5, 7, 8, 10, 11, 10, 9, 9, 7, 4, 1, -1, -3, -5, -7, -8, -9, -10, -9,
            -10, -11, -13, -17, -20, -23, -25, -23, -16, -2, 6, 10, 15, 16, 13, 11, 9, 7, 7, 7,
            6, 5, 3, 1, -1, -4, -7, -10, -10, -8, -6, -4, -4, -2, 2, 6, 6, 2, -2, 0,
            2, 4, 6, 8, 8, 10, 11, 10, 9, 7, 6, 5, 2, -1, -3, -4, -6, -8, -9, -10,
            -9, -10, -11, -13, -16, -20, -23, -24, -23, -17, -4, 6, 10, 14, 16, 14, 12, 10, 8, 8,
            7, 6, 4, 3, 1, -1, -4, -7, -9, -10, -8, -6, -4, -4, -2, 0, 4, 7, 4, -2,
            -1, 2, 4, 5, 7, 9, 9, 11, 10, 9, 7, 6, 5, 3, 0, -3, -5, -6, -7, -9,
            -9, -9, -9, -10, -12, -14, -18, -22, -24, -24, -21, -10, 3, 9, 11, 16, 14, 13, 12, 9,
            9, 7, 5, 4, 3, 1, 0, -3, -6, -9, -10, -9, -7, -5, -4, -3, -1, 2, 5, 3,
            0, -2, 2, 6, 7, 7, 10, 9, 10, 10, 9, 7, 6, 5, 4, 1, -2, -4, -5, -7,
            -8, -9, -9, -9, -10, -12, -14, -16, -21, -24, -25, -23, -12, 1, 7, 11, 15, 14, 13, 13,
            10, 9, 7, 5, 4, 3, 2, 0, -2, -6, -9, -10, -9, -7, -5, -4, -2, -1, 0, 3,
            3, 1, -1, 1, 6, 7, 8, 9, 10, 10, 10, 9, 7, 5, 4, 3, 2, -1, -3, -5,
            -6, -8, -9, -9, -9, -10, -12, -14, -17, -21, -24, -26, -24, -14, 0, 6, 10, 14, 14, 13,
            14, 12, 10, 8, 5, 5, 4, 2, 0, -2, -5, -8, -10, -10, -8, -6, -4, -2, -1, 0,
            0, 0, 1, 1, 1, 6, 8, 9, 10, 11, 9, 10, 9, 7, 5, 4, 3, 2, 0, -2,
            -4, -5, -7, -8, -9, -9, -10, -12, -14, -17, -21, -24, -27, -24, -13, 0, 5, 10, 15, 14,
            13, 14, 12, 10, 7, 5, 5, 4, 2, 0, -2, -4, -8, -10, -10, -9, -7, -4, -2, 0,
            0, 0, -1, 0, 2, 2, 4, 8, 10, 10, 11, 10, 9, 9, 7, 5, 4, 3, 2, 0,
            -2, -4, -4, -6, -8, -8, -9, -10, -11, -13, -16, -19, -23, -27, -27, -16, -2, 4, 8, 14,
            14, 14, 15, 14, 11, 8, 5, 5, 4, 2, 0, -2, -5, -7, -10, -10, -9, -7, -5, -2,
            0, 0, 0, -2, -1, 2, 3, 4, 7, 10, 10, 10, 11, 9, 9, 8, 6, 5, 4, 2,
            1, -1, -3, -4, -5, -7, -8, -9, -10, -11, -12, -15, -18, -22, -27, -29, -20, -5, 2, 6,
            13, 14, 13, 16, 14, 12, 9, 6, 5, 4, 3, 1, -1, -4, -7, -10, -10, -9, -7, -4,
            -2, 0, 0, 0, -2, -1, 2, 3, 4, 6, 9, 10, 10, 10, 9, 8, 8, 6, 5, 4,
            2, 1, -1, -3, -4, -4, -5, -7, -9, -10, -11, -12, -15, -19, -22, -26, -28, -21, -7, 2,
            5, 11, 14, 13, 15, 15, 12, 9, 6, 5, 4, 3, 1, -1, -4, -7, -9, -10, -10, -8,
            -5, -3, -1, 0, -1, -3, 0, 2, 4, 4, 6, 9, 10, 10, 10, 9, 7, 7, 7, 5,
            4, 3, 1, 0, -3, -4, -5, -5, -7, -9, -10, -11, -12, -14, -18, -21, -26, -29, -22, -8,
            0, 5, 10, 13, 14, 15, 15, 13, 10, 6, 6, 5, 4, 2, -1, -3, -6, -9, -10, -11,
            -9, -5, -3, -1, 0, -1, -3, -1, 3, 5, 4, 4, 8, 10, 10, 10, 9, 7, 7, 7,
            5, 4, 3, 1, 0, -2, -4, -4, -4, -5, -7, -10, -11, -12, -14, -17, -20, -24, -29, -24,
            -11, -1, 3, 9, 12, 14, 15, 15, 13, 10, 7, 6, 5, 4, 2, 0, -3, -6, -9, -10,
            -11, -9, -6, -2, -1, 0, -1, -3, -1, 2, 6, 6, 4, 6, 9, 9, 9, 9, 8, 7,
            7, 6, 4, 3, 2, 0, -1, -3, -4, -4, -5, -6, -7, -11, -12, -14, -17, -20, -25, -29,
            -26, -13, -2, 3, 8, 11, 14, 15, 14, 12, 11, 7, 6, 6, 4, 2, 0, -3, -6, -8,
            -10, -11, -9, -6, -3, -1, 0, -2, -4, -2, 2, 6, 7, 5, 5, 7, 9, 9, 9, 9,
            7, 7, 6, 4, 3, 2, 1, 0, -2, -4, -4, -5, -6, -7, -9, -12, -14, -16, -19, -24,
            -28, -27, -16, -4, 1, 7, 11, 12, 15, 14, 12, 11, 8, 6, 7, 5, 3, 1, -2, -5,
            -7, -9, -10, -10, -7, -4, -1, -1, -2, -3, -1, 1, 5, 7, 7, 5, 6, 8, 8, 8,
            8, 7, 7, 7, 5, 3, 2, 1, 0, -1, -3, -3, -4, -5, -6, -8, -11, -14, -16, -19,
            -23, -27, -28, -20, -7, 0, 5, 10, 12, 14, 15, 12, 11, 9, 7, 7, 5, 3, 1, -1,
            -4, -7, -9, -11, -10, -7, -4, -1, 0, -3, -3, 0, 1, 4, 7, 8, 5, 4, 6, 7,
            7, 7, 7, 6, 7, 5, 3, 2, 1, 0, 0, -2, -3, -4, -5, -6, -7, -10, -13, -16,
            -19, -22, -27, -29, -21, -9, -1, 4, 10, 12, 13, 14, 12, 11, 10, 8, 7, 6, 4, 2,
            0, -3, -6, -9, -11, -10, -7, -4, -1, 0, -2, -3, 0, 1, 4, 7, 9, 6, 4, 5,
            6, 7, 7, 7, 7, 7, 6, 4, 2, 1, 0, 0, 0, -1, -3, -4, -6, -7, -10, -13,
            -15, -18, -21, -25, -28, -24, -11, -3, 2, 9, 12, 13, 13, 12, 11, 10, 9, 7, 6, 5,
            2, 0, -3, -6, -9, -10, -10, -7, -5, -2, -1, -2, -2, 0, 2, 4, 6, 9, 7, 4,
            4, 5, 5, 6, 7, 6, 6, 6, 4, 3, 2, 1, 0, 0, -1, -2, -3, -5, -7, -9,
            -12, -15, -18, -22, -25, -28, -25, -14, -4, 1, 7, 11, 13, 12, 11, 11, 10, 9, 8, 6,
            5, 3, 0, -3, -5, -8, -10, -10, -8, -5, -3, -2, -2, -2, 0, 2, 4, 6, 9, 9,
            5, 4, 4, 4, 4, 6, 6, 5, 6, 5, 3, 2, 1, 1, 1, 0, -2, -3, -4, -6,
            -9, -12, -14, -17, -20, -24, -27, -27, -18, -6, 0, 6, 11, 12, 12, 10, 9, 11, 9, 8,
            7, 5, 3, 0, -2, -4, -7, -9, -10, -8, -5, -3, -2, -2, -1, 0, 2, 4, 6, 7,
            9, 6, 3, 4, 4, 4, 5, 6, 5, 5, 5, 3, 2, 2, 1, 1, 0, -1, -3, -4,
            -5, -8, -12, -14, -16, -19, -22, -27, -28, -21, -9, -1, 6, 11, 12, 12, 11, 9, 10, 10,
            8, 7, 6, 3, 1, -1, -4, -6, -9, -9, -8, -6, -3, -3, -3, -1, 1, 3, 4, 5,
            7, 8, 8, 4, 3, 4, 4, 3, 5, 6, 5, 5, 4, 2, 2, 2, 2, 1, 0, -2,
            -3, -5, -7, -10, -14, -16, -19, -22, -27, -29, -24, -11, -1, 4, 11, 12, 11, 11, 9, 9,
            10, 9, 7, 6, 4, 1, -1, -3, -6, -8, -9, -9, -7, -4, -3, -3, -1, 2, 3, 4,
            5, 6, 7, 8, 6, 3, 3, 4, 4, 3, 5, 5, 4, 4, 3, 2, 2, 2, 1, 0,
            -2, -3, -4, -6, -10, -13, -16, -18, -20, -24, -29, -25, -14, -4, 3, 10, 11, 10, 10, 10,
            9, 8, 9, 8, 6, 4, 2, 0, -2, -6, -7, -8, -9, -7, -5, -4, -3, -1, 2, 5,
            5, 5, 6, 7, 7, 7, 3, 2, 4, 4, 3, 3, 4, 4, 4, 3, 3, 2, 3, 2,
            0, -1, -3, -4, -6, -9, -12, -16, -19, -20, -24, -29, -28, -17, -5, 2, 9, 12, 11, 10,
            10, 9, 8, 8, 9, 7, 5, 3, 0, -2, -5, -7, -8, -9, -8, -6, -5, -3, 0, 2,
            5, 6, 6, 6, 7, 7, 6, 4, 1, 2, 3, 3, 3, 3, 4, 3, 3, 3, 3, 3,
            2, 1, 0, -1, -3, -5, -7, -11, -15, -18, -21, -24, -29, -29, -20, -7, 1, 8, 12, 11,
            10, 9, 9, 8, 7, 8, 8, 5, 3, 0, -2, -4, -6, -7, -8, -8, -7, -6, -3, 0,
            2, 5, 7, 6, 6, 6, 6, 6, 5, 2, 1, 3, 3, 2, 2, 4, 3, 3, 4, 3,
            3, 3, 1, 0, -1, -3, -4, -7, -10, -14, -17, -20, -23, -28, -29, -22, -10, -1, 6, 11,
            11, 11, 10, 9, 9, 7, 6, 7, 5, 3, 1, -1, -4, -6, -7, -8, -8, -7, -6, -4,
            0, 2, 5, 6, 7, 6, 5, 6, 6, 5, 3, 1, 2, 4, 3, 2, 3, 3, 3, 4,
            4, 3, 3, 2, 1, 0, -2, -3, -5, -8, -12, -15, -19, -22, -27, -30, -25, -14, -4, 3,
            9, 10, 11, 11, 9, 9, 8, 6, 6, 6, 3, 1, 0, -3, -5, -7, -8, -8, -7, -7,
            -4, 0, 3, 5, 6, 7, 7, 5, 5, 5, 4, 3, 1, 1, 3, 4, 3, 2, 3, 3,
            4, 4, 4, 3, 2, 1, 0, -1, -3, -5, -7, -10, -13, -16, -20, -25, -30, -28, -18, -8,
            -1, 6, 10, 11, 12, 10, 8, 8, 6, 5, 5, 4, 1, 0, -2, -4, -5, -7, -8, -8,
            -7, -4, 0, 3, 6, 7, 8, 8, 6, 5, 4, 4, 3, 2, 0, 2, 3, 3, 2, 2,
            3, 4, 4, 4, 3, 2, 1, 0, -1, -2, -4, -6, -9, -11, -15, -19, -23, -29, -29, -21,
            -12, -4, 3, 8, 10, 12, 11, 9, 7, 7, 5, 3, 4, 3, 1, 0, -2, -4, -6, -8,
            -9, -9, -5, -1, 3, 6, 7, 7, 8, 7, 5, 4, 4, 3, 2, 1, 1, 3, 3, 3,
            2, 2, 3, 4, 4, 3, 3, 1, 1, -1, -2, -4, -6, -9, -11, -14, -18, -22, -27, -29,
            -23, -13, -6, 0, 7, 10, 12, 12, 10, 7, 6, 5, 3, 3, 3, 1, 0, 0, -3, -5,
            -7, -10, -9, -6, -2, 2, 5, 7, 8, 7, 7, 5, 4, 4, 3, 2, 1, 0, 2, 3,
            3, 2, 2, 3, 4, 4, 3, 3, 1, 1, 0, -1, -3, -5, -7, -9, -12, -16, -20, -25,
            -29, -25, -16, -9, -3, 4, 8, 11, 12, 10, 7, 6, 6, 3, 2, 3, 2, 0, 0, -1,
            -4, -6, -10, -10, -7, -3, 1, 4, 7, 8, 8, 7, 6, 4, 3, 3, 3, 2, 0, 1,
            2, 3, 3, 2, 2, 3, 4, 4, 3, 3, 1, 0, -1, -2, -4, -6, -9, -11, -14, -18,
            -23, -27, -26, -18, -11, -6, 1, 7, 10, 12, 11, 8, 6, 5, 4, 2, 2, 2, 0, 0,
            0, -3, -6, -9, -10, -7, -3, 0, 4, 7, 9, 9, 7, 7, 5, 3, 3, 3, 2, 1,
            0, 2, 3, 3, 3, 2, 3, 4, 4, 3, 3, 1, 0, -1, -2, -4, -5, -7, -10, -13,
            -17, -21, -26, -26, -20, -13, -8, -1, 5, 9, 11, 11, 10, 6, 4, 3, 2, 1, 2, 2,
            1, 1, 0, -4, -7, -10, -8, -4, 0, 3, 6, 8, 9, 7, 7, 6, 3, 2, 3, 3,
            1, 0, 1, 2, 3, 3, 2, 2, 3, 4, 3, 3, 2, 0, 0, -1, -3, -4, -6, -9,
            -13, -16, -20, -24, -25, -20, -14, -10, -4, 2, 6, 10, 11, 10, 8, 4, 2, 3, 1, 0,
            2, 2, 1, 0, -3, -7, -9, -8, -4, 0, 2, 5, 7, 9, 8, 7, 6, 4, 2, 2,
            3, 1, 0, 0, 2, 3, 4, 3, 2, 2, 4, 3, 2, 2, 1, 0, -1, -2, -4, -5,
            -8, -11, -15, -18, -22, -25, -22, -16, -12, -7, 0, 5, 8, 10, 10, 8, 4, 1, 2, 2,
            0, 2, 3, 1, 0, -1, -6, -8, -7, -4, -1, 1, 4, 6, 8, 8, 7, 5, 5, 3,
            2, 2, 2, 0, 0, 1, 2, 3, 4, 3, 2, 3, 4, 3, 2, 1, 0, 0, -1, -3,
            -4, -7, -10, -13, -16, -20, -23, -23, -18, -12, -9, -4, 2, 6, 8, 9, 9, 5, 1, 1,
            2, 1, 1, 3, 2, 1, 0, -4, -7, -6, -5, -2, 0, 3, 5, 7, 8, 7, 5, 5,
            4, 2, 2, 2, 1, 0, 1, 2, 3, 4, 4, 3, 1, 2, 3, 1, 1, 1, 0, -1,
            -2, -4, -6, -9, -12, -16, -19, -22, -22, -18, -12, -9, -6, -1, 3, 6, 7, 8, 6, 2,
            0, 2, 3, 1, 2, 4, 2, 0, -2, -6, -5, -4, -2, 0, 2, 4, 6, 7, 8, 6,
            5, 5, 3, 2, 2, 1, 0, 0, 1, 3, 4, 4, 4, 2, 2, 3, 2, 0, 1, 0,
            -1, -1, -3, -6, -8, -12, -15, -18, -20, -21, -18, -11, -8, -7, -3, 0, 3, 5, 6, 5,
            3, 1, 0, 2, 3, 2, 3, 3, 0, -2, -4, -4, -3, -2, 0, 1, 3, 5, 7, 7,
            6, 4, 4, 4, 2, 2, 2, 1, 0, 1, 3, 3, 3, 3, 2, 1, 2, 2, 1, 1,
            0, 0, -1, -2, -5, -7, -11, -14, -17, -19, -20, -18, -10, -6, -5, -4, -2, 0, 3, 3,
            2, 2, 1, 0, 1, 4, 3, 2, 3, 1, -2, -2, -3, -2, -1, 0, 1, 2, 3, 5,
            7, 6, 5, 4, 5, 3, 2, 2, 2, 1, 1, 2, 3, 3, 3, 3, 1, 1, 2, 1,
            0, 1, 0, 0, -1, -4, -6, -9, -12, -15, -18, -20, -18, -12, -6, -5, -4, -4, -2, 0,
            2, 1, 1, 2, 1, 1, 4, 5, 2, 2, 2, -1, -2, -1, -1, 0, 0, 0, 1, 2,
            4, 5, 6, 5, 4, 4, 4, 3, 2, 2, 2, 0, 2, 3, 3, 3, 3, 1, 0, 1,
            1, 0, 1, 1, 0, -1, -3, -5, -8, -11, -14, -17, -19, -18, -12, -6, -5, -4, -4, -5,
            -2, 0, 0, 0, 2, 2, 1, 2, 5, 4, 1, 1, 0, -2, -1, 0, 0, 1, 1, 1,
            1, 2, 4, 5, 6, 5, 4, 4, 3, 2, 3, 3, 2, 1, 2, 3, 3, 3, 2, 1,
            0, 0, 1, 0, 1, 1, 0, -2, -4, -7, -10, -13, -16, -19, -19, -13, -7, -5, -4, -4,
            -6, -5, -2, -1, -1, 0, 2, 2, 2, 4, 5, 2, 1, 0, 0, 0, 0, 1, 2, 1,
            1, 1, 1, 2, 4, 5, 5, 4, 4, 4, 2, 2, 2, 2, 1, 2, 2, 3, 3, 3,
            2, 0, 0, 1, 1, 0, 1, 0, -2, -3, -6, -9, -12, -15, -18, -18, -13, -7, -4, -2,
            -2, -4, -7, -6, -4, -4, -2, 1, 3, 2, 3, 6, 4, 0, 0, 0, -1, 1, 1, 2,
            2, 1, 0, 1, 1, 3, 5, 5, 5, 4, 4, 4, 3, 3, 3, 1, 1, 2, 2, 2,
            3, 2, 0, -1, 0, 1, 0, 0, 0, -1, -2, -5, -8, -11, -14, -16, -16, -13, -7, -3,
            -2, -1, -2, -7, -9, -9, -7, -4, -1, 3, 4, 3, 4, 5, 2, 0, 1, 0, 0, 2,
            2, 2, 2, 1, 0, 0, 1, 4, 5, 6, 4, 3, 4, 3, 3, 3, 3, 1, 1, 2,
            2, 2, 2, 2, 0, -1, 0, 1, 0, 0, 0, -2, -4, -7, -10, -12, -15, -15, -13, -9,
            -3, -1, 0, 0, -4, -9, -13, -12, -7, -3, 0, 3, 3, 3, 5, 4, 0, 0, 1, 1,
            2, 3, 3, 3, 2, 1, 0, 0, 2, 4, 6, 5, 3, 4, 4, 3, 3, 3, 1, 0,
            2, 2, 2, 2, 2, 1, 0, -1, 0, 1, 0, 0, -1, -4, -6, -9, -12, -14, -14, -12,
            -8, -3, -1, 0, 0, -2, -7, -14, -15, -11, -5, -1, 2, 4, 3, 3, 4, 2, 0, 2,
            2, 2, 4, 3, 4, 3, 1, 0, 0, 0, 3, 5, 5, 3, 3, 4, 4, 4, 4, 2,
            0, 1, 2, 2, 2, 1, 1, 0, -1, -1, 0, 0, 0, 0, -2, -5, -8, -11, -13, -13,
            -12, -9, -4, -1, 0, 0, -1, -6, -13, -17, -14, -8, -3, 0, 3, 3, 3, 4, 4, 1,
            2, 3, 2, 4, 4, 4, 5, 3, 1, 0, -1, 0, 3, 4, 4, 2, 3, 4, 4, 4,
            3, 1, 0, 2, 2, 1, 1, 2, 1, 0, -1, -1, 0, 0, -1, -2, -4, -7, -11, -13,
            -13, -11, -9, -5, -1, 0, 0, 0, -4, -11, -17, -18, -12, -5, 0, 3, 4, 2, 2, 4,
            2, 1, 3, 3, 3, 4, 4, 4, 4, 2, 0, 0, -1, 1, 3, 4, 3, 3, 5, 5,
            4, 3, 2, 0, 1, 2, 1, 1, 1, 1, 1, 0, -1, 0, 0, -1, -1, -3, -6, -10,
            -12, -13, -11, -9, -5, -1, 0, 0, -1, -4, -11, -16, -18, -14, -7, -1, 2, 4, 3, 1,
            4, 4, 2, 3, 4, 3, 4, 4, 4, 4, 3, 1, 0, -1, 0, 2, 4, 4, 3, 4,
            5, 4, 4, 3, 1, 0, 2, 1, 1, 1, 2, 1, 0, -1, -2, 0, 0, -2, -2, -4,
            -8, -11, -11, -10, -7, -5, -2, 0, 0, 0, -4, -9, -13, -18, -17, -12, -5, 0, 3, 3,
            1, 2, 5, 3, 2, 4, 4, 4, 5, 5, 5, 4, 2, 1, 0, -1, 0, 3, 4, 4,
            3, 5, 5, 4, 3, 2, 0, 0, 1, 1, 1, 1, 2, 1, 0, -2, -1, 0, -2, -3,
            -4, -8, -11, -11, -9, -7, -5, -2, 0, 0, 0, -3, -7, -11, -14, -17, -15, -9, -3, 0,
            2, 1, 0, 3, 5, 3, 4, 5, 4, 4, 5, 4, 4, 3, 2, 0, -1, -1, 2, 4,
            5, 4, 4, 5, 4, 3, 3, 1, 0, 1, 1, 0, 1, 2, 1, 0, -1, -3, -1, 0,
            -2, -4, -6, -10, -11, -9, -7, -5, -2, 0, 0, 0, -3, -8, -10, -12, -15, -16, -13, -6,
            -1, 1, 0, 0, 2, 5, 4, 4, 6, 4, 4, 5, 4, 4, 4, 3, 1, 0, -2, -1,
            2, 5, 5, 4, 4, 5, 4, 3, 2, 0, 0, 1, 1, 1, 1, 1, 0, 0, -2, -3,
            -1, -1, -4, -6, -9, -10, -7, -5, -4, -1, 0, 0, 0, -2, -7, -9, -10, -12, -14, -15,
            -11, -5, -1, 0, -1, 0, 4, 5, 4, 5, 6, 4, 5, 5, 5, 5, 4, 3, 1, -1,
            -2, 0, 4, 6, 5, 4, 4, 4, 4, 3, 2, -1, 0, 1, 0, 1, 1, 0, 0, -1,
            -3, -2, -1, -3, -6, -8, -9, -7, -4, -3, -1, 1, 0, 0, -3, -7, -9, -9, -10, -13,
            -15, -13, -7, -3, -1, 0, -1, 1, 6, 5, 5, 6, 5, 5, 5, 5, 5, 5, 4, 3,
            0, -2, -1, 2, 5, 6, 3, 3, 4, 4, 3, 2, 0, -1, 0, 1, 1, 1, 1, 0,
            0, -2, -3, -2, -2, -6, -8, -8, -7, -4, -2, -1, 0, 1, 0, -3, -7, -9, -9, -9,
            -11, -14, -14, -11, -5, -1, 0, 0, 0, 4, 6, 5, 6, 6, 5, 5, 6, 5, 6, 5,
            3, 1, -1, -3, 0, 3, 5, 4, 2, 4, 4, 4, 3, 1, -1, 0, 1, 1, 1, 1,
            0, 0, -1, -3, -3, -2, -5, -8, -7, -6, -4, -2, -1, 0, 1, -1, -4, -7, -9, -9,
            -9, -10, -12, -15, -13, -8, -2, 0, 0, -1, 2, 7, 6, 5, 7, 5, 5, 5, 5, 6,
            5, 4, 2, 0, -2, -2, 1, 4, 5, 3, 3, 5, 5, 4, 2, 0, -1, 1, 1, 1,
            0, 0, 0, 0, -2, -3, -3, -5, -8, -7, -6, -4, -1, 0, 0, 1, 0, -4, -7, -8,
            -8, -8, -8, -10, -14, -15, -12, -6, -2, -1, -2, 0, 6, 7, 5, 7, 6, 5, 6, 5,
            6, 6, 5, 3, 0, -2, -3, 0, 3, 5, 4, 3, 4, 5, 4, 3, 1, -1, 0, 1,
            0, 0, 0, 0, 0, 0, -3, -5, -5, -7, -7, -6, -4, -2, 0, 1, 1, 0, -4, -6,
            -7, -7, -6, -7, -8, -11, -16, -15, -10, -4, -2, -3, -2, 4, 8, 6, 7, 7, 5, 6,
            6, 6, 6, 5, 4, 2, 0, -2, -2, 1, 4, 5, 3, 3, 5, 5, 3, 2, 0, 0,
            0, 0, 0, 0, 0, 0, 0, -2, -4, -6, -5, -6, -6, -3, -1, 0, 1, 2, 0, -4,
            -7, -7, -7, -6, -6, -6, -8, -13, -16, -14, -9, -4, -4, -4, 0, 6, 7, 6, 8, 7,
            5, 6, 6, 7, 6, 5, 3, 1, -1, -3, -2, 2, 5, 5, 3, 4, 5, 4, 3, 3,
            0, 0, 0, 0, 0, 0, 0, 0, -1, -5, -7, -6, -5, -5, -3, 0, 0, 1, 2, 0,
            -5, -7, -6, -5, -5, -5, -5, -6, -11, -16, -17, -12, -6, -3, -3, -2, 2, 8, 7, 7,
            8, 6, 6, 7, 7, 7, 6, 4, 3, 0, -2, -4, -1, 3, 5, 4, 2, 4, 4, 4,
            4, 2, 0, 0, 0, -1, 0, 0, 0, 0, -3, -7, -7, -6, -5, -3, 0, 1, 1, 2,
            0, -4, -7, -6, -5, -4, -4, -5, -6, -9, -14, -17, -15, -10, -5, -4, -4, 0, 7, 8,
            7, 9, 7, 7, 8, 6, 7, 6, 5, 4, 1, -1, -4, -4, 0, 4, 5, 3, 2, 4,
            5, 5, 4, 1, 0, 0, -1, -1, 0, 0, 0, -2, -6, -8, -6, -4, -3, 0, 2, 2,
            2, 1, -4, -6, -6, -4, -3, -4, -5, -6, -9, -13, -18, -19, -14, -7, -5, -5, 0, 7,
            9, 8, 9, 7, 7, 8, 7, 7, 7, 6, 5, 2, 0, -4, -5, -2, 2, 5, 4, 2,
            4, 6, 6, 5, 3, 0, -1, -1, -2, -1, -1, -1, -2, -5, -7, -7, -5, -3, 0, 2,
            2, 2, 0, -3, -5, -4, -3, -2, -3, -4, -5, -7, -11, -16, -20, -18, -11, -6, -6, -4,
            3, 9, 8, 9, 9, 7, 8, 8, 6, 7, 6, 6, 4, 1, -3, -5, -4, 0, 4, 5,
            2, 3, 5, 6, 6, 4, 1, -1, -1, -1, -1, -1, -1, -2, -4, -6, -7, -6, -3, -1,
            1, 2, 2, 0, -3, -4, -3, -2, -2, -2, -3, -5, -7, -10, -15, -20, -20, -14, -7, -6,
            -6, 0, 8, 9, 9, 11, 9, 8, 9, 7, 7, 7, 6, 4, 2, -2, -5, -6, -2, 2,
            5, 3, 2, 5, 7, 7, 5, 2, -1, -1, -1, -2, -2, -1, -2, -3, -5, -6, -6, -4,
            -1, 1, 2, 2, 0, -2, -3, -2, -1, -2, -2, -3, -5, -7, -10, -14, -19, -21, -17, -10,
            -6, -7, -3, 5, 10, 9, 11, 11, 9, 9, 8, 7, 7, 6, 5, 3, 0, -4, -6, -5,
            0, 3, 4, 2, 3, 7, 8, 6, 4, 1, -1, -1, -2, -2, -2, -3, -3, -3, -5, -6,
            -5, -2, 0, 1, 1, -1, -3, -2, -1, 0, 0, -1, -2, -4, -6, -9, -13, -19, -23, -21,
            -13, -7, -7, -6, 2, 9, 9, 11, 12, 10, 9, 9, 7, 7, 7, 5, 4, 0, -3, -5,
            -6, -2, 2, 4, 4, 3, 6, 8, 7, 4, 2, 0, -1, -2, -3, -3, -3, -3, -3, -4,
            -6, -5, -2, 0, 2, 1, -1, -3, -1, 0, 1, 1, 0, -1, -4, -6, -9, -12, -16, -21,
            -23, -18, -11, -10, -9, 0, 8, 10, 11, 13, 11, 10, 10, 8, 7, 7, 6, 4, 1, -1,
            -4, -6, -5, 0, 3, 5, 3, 5, 8, 7, 5, 4, 1, -1, -1, -3, -4, -4, -4, -3,
            -3, -5, -5, -3, 0, 2, 0, -2, -3, -1, 1, 2, 2, 1, 0, -2, -5, -7, -11, -15,
            -20, -23, -22, -16, -11, -10, -5, 5, 10, 11, 14, 13, 10, 10, 9, 7, 7, 6, 5, 2,
            0, -3, -6, -6, -3, 2, 5, 6, 5, 7, 8, 6, 4, 3, 0, -1, -2, -4, -5, -5,
            -3, -3, -4, -4, -3, -1, 1, 0, -4, -3, 0, 2, 4, 3, 2, 0, -1, -4, -7, -10,
            -14, -19, -22, -24, -20, -13, -10, -8, 1, 10, 11, 14, 14, 11, 10, 10, 8, 7, 6, 4,
            3, 1, -1, -4, -6, -5, 0, 4, 6, 5, 5, 8, 7, 5, 4, 1, -2, -2, -4, -6,
            -6, -4, -3, -3, -4, -3, -2, 0, 0, -3, -3, 0, 3, 4, 4, 3, 1, -1, -3, -6,
            -10, -14, -19, -22, -24, -22, -15, -11, -9, -1, 8, 11, 14, 15, 13, 10, 10, 9, 7, 6,
            4, 3, 2, 0, -3, -6, -6, -3, 2, 6, 7, 5, 6, 7, 6, 4, 3, -1, -2, -3,
            -5, -6, -4, -3, -3, -3, -3, -2, 0, -1, -3, -2, 1, 3, 5, 5, 5, 3, 0, -2,
            -6, -10, -14, -19, -23, -26, -25, -18, -10, -8, -5, 5, 12, 13, 15, 14, 11, 11, 10, 8,
            7, 4, 3, 2, 0, -2, -5, -7, -6, 0, 5, 8, 6, 5, 7, 6, 5, 3, 0, -2,
            -3, -5, -6, -5, -4, -3, -2, -3, -2, -2, -3, -4, -2, 1, 4, 5, 6, 5, 4, 1,
            -1, -5, -9, -13, -18, -22, -26, -27, -22, -13, -9, -6, 2, 11, 13, 14, 15, 12, 11, 10,
            9, 7, 5, 3, 2, 1, -1, -4, -7, -6, -2, 4, 8, 8, 4, 6, 7, 5, 3, 1,
            -2, -3, -4, -5, -5, -5, -3, -2, -2, -2, -3, -4, -4, -1, 2, 5, 6, 6, 6, 4,
            2, 0, -4, -8, -12, -16, -21, -25, -28, -24, -16, -10, -8, 0, 10, 13, 14, 16, 14, 11,
            10, 9, 7, 5, 3, 2, 1, -1, -4, -7, -7, -3, 3, 7, 9, 6, 4, 7, 7, 4,
            2, 0, -4, -4, -5, -6, -5, -3, -2, -1, -2, -3, -5, -4, -1, 2, 5, 6, 7, 7,
            5, 3, 0, -3, -7, -11, -14, -19, -25, -28, -27, -21, -13, -9, -4, 5, 12, 13, 16, 16,
            12, 11, 9, 8, 6, 4, 3, 2, 0, -3, -6, -7, -4, 0, 6, 9, 7, 4, 6, 7,
            5, 3, 1, -3, -4, -4, -5, -5, -4, -2, -1, -1, -4, -7, -5, 0, 3, 5, 6, 7,
            7, 6, 3, 1, -2, -6, -11, -14, -19, -24, -28, -28, -23, -15, -9, -5, 3, 11, 13, 14,
            16, 13, 11, 10, 7, 6, 4, 3, 2, 0, -2, -5, -6, -5, -1, 4, 8, 9, 5, 5,
            7, 6, 3, 1, -1, -5, -4, -4, -5, -4, -3, -1, -1, -4, -7, -5, -1, 3, 5, 7,
            7, 7, 6, 4, 2, -1, -5, -9, -13, -18, -24, -29, -30, -25, -16, -9, -5, 0, 9, 13,
            14, 16, 14, 12, 10, 7, 6, 5, 3, 2, 1, -1, -4, -6, -5, -2, 1, 6, 8, 7,
            4, 5, 6, 4, 2, 0, -3, -4, -4, -5, -4, -3, -2, -1, -4, -7, -5, 0, 4, 6,
            7, 8, 7, 6, 5, 2, 0, -4, -9, -12, -17, -22, -28, -31, -28, -19, -10, -6, -1, 7,
            13, 14, 15, 15, 12, 10, 8, 6, 6, 4, 2, 0, -1, -3, -5, -4, -3, 0, 4, 7,
            9, 6, 4, 5, 5, 2, 0, -2, -5, -5, -4, -4, -4, -2, -2, -4, -6, -5, -1, 4,
            6, 7, 8, 8, 7, 5, 3, 0, -4, -8, -11, -15, -21, -27, -30, -29, -22, -13, -7, -2,
            5, 12, 13, 15, 16, 13, 11, 8, 6, 6, 5, 2, 1, -1, -2, -4, -5, -3, -1, 1,
            5, 9, 8, 4, 4, 5, 4, 1, 0, -3, -5, -4, -4, -4, -3, -3, -5, -5, -4, 0,
            3, 6, 7, 8, 7, 6, 5, 3, 0, -3, -7, -11, -15, -20, -25, -29, -30, -25, -16, -9,
            -4, 2, 10, 13, 14, 16, 13, 11, 9, 7, 7, 6, 3, 1, 0, -2, -3, -4, -4, -2,
            0, 3, 7, 9, 6, 3, 5, 4, 2, 0, -1, -5, -4, -4, -3, -3, -4, -6, -5, -2,
            0, 3, 6, 7, 9, 9, 7, 6, 3, 0, -2, -5, -10, -14, -19, -24, -29, -31, -27, -18,
            -10, -6, 0, 9, 13, 13, 15, 14, 11, 9, 8, 7, 6, 4, 2, 0, -2, -2, -3, -4,
            -2, -1, 1, 6, 9, 8, 4, 3, 4, 3, 0, 0, -3, -5, -3, -3, -3, -5, -7, -4,
            0, 1, 4, 6, 7, 8, 8, 7, 5, 3, 0, -2, -5, -9, -13, -17, -22, -27, -30, -29,
            -22, -13, -6, -2, 5, 13, 13, 14, 14, 11, 9, 9, 7, 6, 5, 2, 0, 0, -1, -2,
            -3, -4, -2, 0, 4, 8, 9, 5, 2, 4, 4, 1, 0, -2, -5, -4, -3, -4, -6, -7,
            -4, 0, 3, 3, 6, 8, 8, 7, 6, 5, 3, 1, -1, -4, -7, -12, -15, -20, -25, -30,
            -30, -24, -15, -8, -5, 3, 12, 13, 13, 15, 11, 9, 9, 7, 6, 6, 3, 1, 0, 0,
            -2, -4, -4, -3, -1, 1, 6, 9, 7, 3, 3, 4, 3, 0, 0, -3, -4, -3, -4, -7,
            -8, -4, 1, 4, 4, 5, 7, 8, 7, 6, 5, 2, 0, -1, -4, -7, -11, -15, -19, -23,
            -28, -30, -27, -18, -10, -6, 1, 11, 14, 13, 14, 12, 9, 9, 7, 6, 6, 4, 2, 0,
            0, 0, -3, -5, -5, -2, 0, 3, 7, 9, 6, 2, 3, 4, 1, 0, -1, -4, -4, -5,
            -9, -8, -3, 1, 6, 6, 6, 7, 8, 6, 5, 4, 2, 1, -1, -3, -7, -11, -15, -18,
            -23, -28, -31, -28, -20, -11, -6, 0, 10, 15, 13, 13, 12, 9, 9, 8, 6, 6, 4, 3,
            1, 1, 0, -3, -5, -6, -4, -1, 1, 5, 8, 8, 4, 3, 4, 2, 0, 0, -2, -5,
            -5, -9, -7, -2, 2, 6, 8, 7, 7, 7, 6, 4, 3, 2, 0, 0, -3, -6, -10, -13,
            -17, -20, -25, -29, -30, -24, -15, -9, -3, 8, 15, 13, 14, 12, 9, 9, 8, 6, 6, 5,
            4, 3, 1, 0, -2, -5, -6, -5, -3, -1, 2, 6, 8, 6, 2, 3, 3, 1, 0, 0,
            -4, -7, -8, -6, -1, 3, 7, 9, 9, 7, 7, 6, 5, 3, 1, 0, 0, -3, -6, -10,
            -12, -16, -19, -23, -28, -29, -25, -18, -11, -5, 5, 14, 14, 13, 13, 10, 9, 8, 6, 6,
            5, 5, 5, 3, 0, -3, -5, -6, -5, -3, -1, 0, 4, 8, 8, 4, 2, 4, 2, 0,
            0, -3, -8, -8, -5, -1, 4, 7, 9, 10, 8, 7, 6, 4, 2, 0, 0, -1, -3, -5,
            -9, -11, -14, -18, -21, -25, -29, -28, -21, -13, -7, 1, 12, 15, 13, 13, 11, 9, 8, 6,
            5, 6, 5, 6, 4, 1, -2, -5, -7, -7, -5, -3, -1, 1, 6, 9, 6, 3, 4, 4,
            2, 0, -2, -8, -9, -4, 0, 4, 7, 10, 11, 10, 6, 5, 4, 2, 0, 0, -1, -3,
            -5, -9, -12, -14, -18, -20, -24, -27, -27, -23, -15, -9, -1, 10, 14, 13, 14, 12, 10, 8,
            6, 6, 6, 6, 7, 5, 2, -1, -5, -7, -8, -6, -4, -2, 0, 4, 8, 9, 4, 3,
            4, 3, 1, -1, -7, -9, -4, 1, 4, 7, 10, 11, 10, 7, 5, 3, 2, 0, 0, -2,
            -3, -5, -8, -11, -13, -16, -19, -22, -26, -27, -23, -16, -11, -3, 4, 13, 14, 14, 14, 10,
            8, 6,
        };
    }

    private static byte[] wave104() {
        return new byte[] {
            4, 14, 14, 8, 5, 6, 6, -1, -7, -9, -4, 1, 9, 3, 4, -1, -8, 0, 7, 11,
            9, 3, 0, -3, -5, -9, -14, -21, -28, -21, -7, 12, 15, 10, 6, 5, 7, 4, -3, -8,
            -7, -3, 4, 8, 3, 3, -5, -4, 5, 10, 11, 6, 1, -1, -4, -7, -11, -15, -22, -27,
            -16, 0, 13, 15, 8, 5, 6, 7, 0, -6, -9, -6, -1, 6, 6, 4, 0, -4, 0, 7,
            11, 10, 3, 0, -3, -6, -9, -12, -17, -25, -23, -12, 7, 14, 12, 7, 5, 7, 5, -2,
            -8, -9, -5, 0, 7, 4, 3, -5, -2, 5, 10, 11, 8, 1, -2, -5, -7, -9, -12, -19,
            -27, -20, -5, 11, 17, 10, 5, 7, 6, 2, -4, -9, -8, -3, 1, 7, 2, 0, -3, 1,
            8, 10, 9, 5, 0, -4, -7, -9, -11, -13, -21, -24, -16, 1, 13, 15, 8, 5, 7, 5,
            0, -6, -9, -6, -2, 3, 7, 1, -3, 1, 5, 10, 10, 8, 2, -2, -7, -8, -9, -11,
            -16, -24, -23, -10, 9, 16, 11, 6, 7, 6, 2, -3, -9, -9, -5, -2, 5, 5, 0, 0,
            4, 8, 10, 10, 6, 0, -4, -7, -9, -10, -13, -20, -25, -19, 0, 12, 16, 10, 6, 7,
            4, 0, -5, -10, -7, -4, -1, 6, 2, -1, 3, 7, 10, 10, 8, 4, -1, -6, -9, -10,
            -10, -14, -21, -25, -16, 6, 15, 13, 9, 7, 6, 3, -1, -8, -10, -6, -4, 2, 6, -3,
            2, 6, 8, 11, 8, 6, 2, -3, -7, -9, -9, -11, -17, -23, -23, -4, 10, 16, 12, 8,
            6, 4, 1, -4, -10, -8, -4, -2, 4, 3, -1, 4, 7, 9, 10, 7, 5, 0, -5, -8,
            -10, -9, -12, -18, -24, -21, 3, 11, 14, 12, 8, 5, 2, -1, -6, -10, -7, -4, -1, 5,
            0, 2, 7, 10, 10, 8, 5, 3, -2, -5, -9, -9, -10, -14, -21, -25, -12, 7, 15, 13,
            10, 7, 4, 1, -3, -9, -9, -5, -2, 0, 3, -1, 6, 8, 9, 10, 7, 4, 1, -4,
            -7, -9, -9, -12, -17, -24, -24, 0, 10, 14, 13, 9, 5, 3, 0, -5, -10, -8, -4, -1,
            0, 1, 1, 8, 10, 9, 9, 5, 3, 0, -4, -7, -9, -10, -14, -21, -27, -13, 5, 15,
            13, 12, 7, 4, 2, -2, -8, -10, -7, -2, 0, -1, 2, 4, 10, 11, 9, 7, 4, 1,
            -3, -5, -9, -9, -11, -16, -23, -27, -1, 8, 13, 15, 11, 5, 4, 0, -5, -10, -9, -5,
            0, -1, -1, 3, 7, 10, 10, 9, 6, 3, 0, -4, -6, -8, -10, -12, -19, -27, -20, 2,
            13, 13, 14, 8, 4, 2, -2, -7, -10, -7, -2, 0, -3, 2, 4, 9, 10, 9, 8, 4,
            2, -1, -4, -6, -9, -11, -15, -23, -28, -6, 5, 14, 15, 12, 6, 4, 1, -4, -9, -10,
            -5, -1, -1, 0, 4, 6, 10, 10, 7, 6, 4, 1, -3, -5, -7, -10, -12, -18, -26, -22,
            1, 10, 14, 14, 9, 5, 3, -1, -6, -11, -9, -3, 0, -3, 3, 4, 8, 9, 9, 7,
            5, 3, 0, -4, -5, -7, -12, -14, -20, -29, -10, 4, 12, 15, 13, 7, 5, 2, -3, -9,
            -11, -6, -1, -2, -1, 6, 4, 9, 9, 8, 7, 4, 1, -1, -4, -5, -8, -13, -17, -25,
            -25, -2, 8, 14, 14, 10, 6, 4, 0, -6, -10, -9, -3, -1, -4, 2, 6, 5, 9, 9,
            6, 6, 3, 0, -3, -5, -6, -10, -14, -20, -29, -15, 2, 11, 15, 12, 7, 6, 3, -2,
            -7, -11, -7, -1, -3, -1, 5, 6, 6, 8, 7, 7, 4, 1, 0, -3, -4, -7, -12, -16,
            -23, -28, -6, 5, 12, 15, 11, 6, 5, 1, -4, -10, -10, -4, -1, -3, 1, 7, 5, 6,
            7, 7, 6, 3, 1, 0, -3, -6, -8, -14, -19, -27, -21, -1, 10, 13, 12, 9, 6, 3,
            -1, -6, -11, -7, -1, -3, 0, 4, 8, 3, 6, 7, 7, 5, 2, 0, -1, -3, -6, -10,
            -16, -22, -28, -10, 3, 12, 12, 11, 9, 6, 2, -3, -9, -10, -5, -1, -2, 2, 6, 7,
            4, 5, 7, 6, 4, 1, 0, -1, -4, -7, -13, -19, -25, -24, -3, 8, 13, 11, 10, 8,
            5, 0, -5, -10, -8, -3, -2, 0, 4, 9, 5, 4, 4, 6, 6, 3, 1, 0, -2, -4,
            -9, -15, -21, -28, -16, 1, 11, 12, 9, 9, 7, 3, -2, -7, -10, -5, -2, -1, 2, 6,
            8, 3, 4, 5, 5, 5, 2, 1, 0, -3, -6, -12, -17, -23, -28, -8, 6, 12, 11, 10,
            8, 5, 0, -4, -9, -8, -3, -3, 1, 4, 7, 7, 3, 3, 5, 4, 4, 2, 2, 0,
            -3, -7, -14, -19, -27, -23, -1, 11, 11, 9, 10, 7, 4, -1, -6, -10, -7, -3, -1, 3,
            5, 7, 5, 3, 3, 5, 4, 2, 2, 1, -2, -4, -10, -16, -21, -29, -13, 4, 10, 10,
            8, 9, 6, 1, -3, -8, -9, -5, -3, 2, 5, 6, 7, 3, 4, 3, 4, 3, 2, 3,
            0, -3, -6, -13, -19, -24, -27, -4, 9, 10, 10, 8, 8, 4, 0, -6, -9, -8, -5, 0,
            5, 6, 7, 6, 1, 3, 2, 4, 3, 2, 2, 0, -3, -8, -16, -21, -29, -18, 2, 12,
            9, 9, 7, 7, 3, -2, -7, -9, -7, -3, 2, 7, 5, 6, 4, 1, 3, 2, 3, 3,
            3, 1, -1, -5, -11, -18, -24, -29, -9, 7, 11, 9, 9, 6, 4, 1, -4, -8, -8, -6,
            0, 5, 7, 5, 5, 3, 2, 3, 3, 3, 3, 2, 0, -2, -5, -12, -19, -28, -24, -3,
            9, 11, 9, 8, 6, 3, -1, -5, -9, -7, -4, 3, 6, 6, 5, 4, 0, 3, 2, 3,
            4, 3, 2, 0, -3, -8, -13, -21, -30, -17, 0, 10, 11, 8, 6, 5, 1, -2, -6, -9,
            -7, 0, 6, 8, 6, 4, 3, 0, 3, 2, 3, 4, 3, 1, -1, -5, -9, -15, -24, -29,
            -11, 3, 10, 11, 7, 5, 3, 0, -2, -6, -9, -5, 3, 7, 7, 5, 4, 2, 1, 3,
            2, 3, 4, 2, 0, -3, -6, -11, -18, -28, -22, -5, 7, 12, 9, 6, 3, 3, 0, -3,
            -8, -9, -2, 5, 7, 7, 4, 3, 1, 2, 2, 2, 4, 3, 1, 0, -3, -7, -13, -21,
            -29, -15, -2, 9, 12, 7, 5, 2, 1, 0, -4, -10, -7, 1, 7, 7, 6, 3, 3, 0,
            2, 2, 2, 4, 3, 1, -1, -5, -9, -15, -24, -25, -11, 2, 11, 10, 6, 3, 2, 0,
            -1, -6, -10, -3, 4, 9, 7, 4, 3, 2, 0, 3, 2, 3, 4, 2, 0, -3, -6, -11,
            -18, -27, -19, -7, 6, 11, 9, 3, 2, 2, 1, -1, -8, -7, 0, 6, 9, 7, 3, 3,
            1, 1, 3, 2, 3, 3, 2, 0, -3, -7, -13, -21, -25, -14, -3, 6, 10, 7, 2, 1,
            2, 0, -4, -9, -4, 2, 7, 8, 6, 2, 2, 0, 2, 4, 2, 4, 2, 0, -1, -4,
            -9, -15, -23, -21, -11, 0, 8, 10, 4, 2, 0, 2, 0, -7, -7, 0, 4, 8, 6, 4,
            2, 2, 0, 2, 4, 2, 3, 1, 0, -2, -5, -11, -17, -24, -17, -9, 2, 8, 8, 0,
            2, 1, 2, -1, -7, -5, 1, 5, 8, 5, 3, 2, 1, 1, 3, 4, 1, 3, 1, 0,
            -2, -7, -13, -20, -22, -12, -5, 3, 7, 6, 0, 2, 2, 1, -3, -5, -2, 2, 6, 7,
            5, 3, 1, 0, 1, 4, 3, 2, 1, 1, -1, -4, -9, -16, -21, -16, -8, -3, 3, 5,
            2, 0, 3, 3, 0, -4, -3, 0, 3, 7, 6, 4, 2, 2, 0, 3, 3, 2, 2, 1,
            0, -1, -6, -11, -18, -20, -10, -5, -2, 3, 2, 1, 2, 3, 3, -2, -3, -1, 1, 4,
            7, 5, 4, 2, 1, 1, 3, 3, 1, 2, 0, 0, -2, -7, -13, -19, -17, -6, -4, -2,
            2, 1, 0, 4, 2, 1, -2, -1, 0, 1, 4, 6, 4, 4, 2, 1, 2, 3, 2, 0,
            1, 1, 0, -4, -9, -15, -20, -11, -5, -4, -2, 0, 2, 1, 5, 1, -1, -1, 0, 0,
            1, 4, 5, 4, 3, 3, 1, 2, 2, 2, 0, 1, 1, 0, -5, -11, -16, -18, -6, -4,
            -6, -1, -1, 2, 2, 5, 1, -1, 0, 2, 0, 1, 4, 5, 4, 2, 2, 1, 2, 3,
            1, 0, 0, 0, -2, -7, -12, -18, -12, -3, -2, -7, -4, -1, 3, 3, 3, 0, -1, 1,
            2, 0, 1, 5, 5, 4, 2, 2, 1, 2, 3, 0, 0, 0, 0, -3, -9, -14, -16, -7,
            -2, -3, -10, -6, 0, 3, 4, 1, 1, 0, 2, 2, 0, 2, 5, 4, 4, 3, 2, 1,
            1, 2, 0, 0, 0, 0, -5, -10, -15, -12, -3, 0, -5, -13, -6, 1, 3, 5, 0, 1,
            2, 3, 2, 0, 2, 5, 3, 4, 3, 1, 2, 2, 2, -1, 0, 0, -2, -7, -13, -14,
            -7, -1, 0, -9, -14, -4, 2, 2, 4, 0, 2, 4, 4, 1, 0, 3, 4, 3, 4, 3,
            0, 2, 1, 1, -1, 0, -1, -3, -9, -14, -11, -4, 0, -2, -14, -13, -2, 3, 3, 3,
            2, 2, 4, 4, 1, -1, 3, 3, 3, 4, 3, 0, 1, 1, 1, -1, 0, -1, -5, -11,
            -13, -9, 0, 0, -6, -18, -11, 0, 4, 3, 2, 3, 3, 4, 4, 0, -1, 4, 3, 5,
            4, 1, 1, 1, 1, 1, -2, 0, -2, -7, -12, -10, -5, 0, -1, -12, -18, -6, 2, 2,
            4, 1, 3, 4, 4, 2, 0, 0, 4, 3, 5, 3, 0, 2, 1, 2, 0, -2, -1, -2,
            -9, -11, -7, -1, 0, -5, -14, -16, -4, 3, 0, 4, 2, 4, 5, 4, 2, -1, 0, 4,
            3, 5, 3, 0, 1, 1, 1, -1, -1, -2, -5, -11, -9, -4, 0, -1, -9, -15, -14, -2,
            2, 0, 4, 4, 3, 5, 4, 2, -1, 2, 5, 4, 4, 3, 0, 0, 1, 1, -2, -1,
            -3, -7, -11, -7, -1, 0, -4, -11, -15, -12, 0, 0, 3, 4, 5, 4, 4, 4, 1, -2,
            3, 5, 4, 4, 2, 0, 0, 1, 0, -3, -1, -4, -9, -7, -4, 0, 0, -8, -10, -15,
            -10, -1, -1, 4, 4, 5, 5, 5, 4, 0, -2, 4, 4, 4, 3, 1, 0, 0, 1, 0,
            -3, -1, -7, -9, -4, -1, 0, -4, -10, -11, -15, -6, -1, -1, 6, 5, 5, 5, 5, 4,
            0, -1, 5, 3, 4, 3, -1, 1, 1, 1, -1, -3, -3, -8, -7, -2, 0, -1, -7, -9,
            -12, -14, -4, 0, 0, 6, 6, 4, 5, 6, 3, -2, 0, 5, 2, 4, 3, -2, 1, 1,
            0, -2, -3, -6, -7, -3, -1, 0, -5, -9, -9, -13, -12, -2, -1, 3, 5, 6, 5, 5,
            5, 1, -3, 2, 4, 3, 4, 2, -1, 1, 0, 0, -2, -3, -8, -5, -1, 0, -1, -7,
            -8, -9, -14, -11, -1, -2, 7, 5, 5, 6, 6, 4, 0, -3, 4, 4, 5, 3, 0, 0,
            0, 0, 0, -4, -5, -7, -4, 0, 1, -5, -7, -6, -9, -16, -9, -2, -1, 7, 7, 5,
            6, 6, 3, -1, -2, 4, 3, 5, 3, 0, 0, 0, 0, 0, -5, -6, -5, -1, 1, -1,
            -8, -7, -6, -9, -16, -8, -4, 1, 7, 8, 5, 6, 6, 3, -2, -1, 5, 2, 4, 3,
            0, 0, 0, -1, -2, -7, -5, -2, 0, 1, -6, -6, -5, -5, -13, -16, -5, -3, 4, 6,
            7, 6, 7, 5, 2, -3, 0, 5, 2, 4, 4, 0, 0, 0, 0, -4, -7, -5, 0, 1,
            -1, -7, -5, -5, -7, -15, -14, -5, -4, 8, 7, 7, 7, 7, 5, 0, -4, 1, 4, 3,
            5, 3, -1, -1, 0, -1, -7, -6, -3, 2, 2, -5, -5, -4, -5, -10, -19, -12, -6, 1,
            8, 9, 7, 7, 7, 4, -1, -5, 3, 3, 4, 5, 2, -1, -2, -1, -3, -8, -5, 0,
            2, 0, -5, -3, -3, -6, -12, -20, -10, -7, 5, 8, 9, 8, 6, 6, 3, -4, -3, 4,
            2, 6, 5, 0, -1, -1, -1, -5, -7, -3, 1, 1, -3, -3, -3, -4, -8, -17, -19, -7,
            -5, 9, 10, 8, 8, 7, 5, 1, -6, -1, 4, 2, 7, 4, -1, -2, -2, -3, -5, -6,
            0, 2, -1, -3, -1, -2, -6, -11, -20, -15, -6, -1, 10, 11, 9, 7, 7, 4, -1, -6,
            0, 3, 4, 7, 3, -1, -2, -3, -3, -5, -4, 0, 0, -3, 0, 0, -2, -7, -15, -23,
            -11, -8, 4, 9, 12, 9, 7, 6, 3, -4, -5, 2, 3, 7, 6, 1, -2, -3, -3, -4,
            -6, -1, 2, -2, 0, 1, -1, -5, -10, -18, -22, -11, -7, 9, 12, 10, 9, 7, 5, 0,
            -5, -4, 4, 3, 8, 5, 0, -1, -4, -4, -4, -5, 1, 0, -3, 2, 2, -1, -6, -12,
            -21, -20, -11, -2, 10, 14, 10, 8, 6, 4, -1, -6, -1, 5, 5, 8, 4, -1, -3, -5,
            -3, -4, -3, 1, -4, 0, 3, 2, -2, -8, -15, -23, -18, -10, 4, 11, 13, 10, 8, 5,
            2, -2, -6, 0, 6, 6, 6, 3, -2, -5, -5, -3, -4, -1, -1, -2, 3, 4, 0, -4,
            -12, -20, -24, -14, -7, 10, 14, 12, 10, 7, 3, 1, -4, -6, 3, 6, 7, 5, 1, -2,
            -6, -4, -3, -3, 0, -4, 1, 5, 4, 0, -7, -16, -24, -23, -9, -3, 12, 15, 11, 9,
            6, 2, 0, -6, -5, 6, 5, 7, 4, 0, -3, -6, -4, -3, -2, -3, -1, 5, 6, 3,
            -2, -11, -19, -27, -19, -9, 5, 13, 15, 10, 8, 4, 2, -2, -7, 0, 9, 4, 6, 2,
            -3, -5, -5, -3, -2, -3, -3, 3, 6, 6, 1, -5, -14, -23, -28, -14, -6, 11, 14, 13,
            10, 6, 3, 0, -5, -6, 4, 8, 5, 6, 2, -4, -6, -5, -1, -3, -6, 0, 5, 7,
            4, -1, -8, -16, -27, -26, -11, -1, 13, 16, 12, 9, 5, 2, -1, -6, -3, 7, 6, 6,
            4, 0, -4, -6, -4, -1, -5, -4, 4, 6, 6, 2, -4, -12, -20, -28, -21, -8, 6, 13,
            15, 11, 6, 3, 1, -3, -6, 0, 9, 4, 7, 3, -3, -4, -5, -2, -2, -7, 0, 6,
            7, 6, 1, -7, -14, -26, -29, -14, -4, 11, 14, 13, 9, 6, 3, 0, -5, -5, 2, 8,
            4, 5, 1, -4, -4, -4, -1, -5, -4, 4, 7, 7, 4, -2, -10, -19, -30, -26, -9, 1,
            13, 16, 11, 7, 5, 1, -2, -5, -2, 5, 8, 4, 4, 0, -5, -4, -4, -3, -6, 0,
            7, 8, 6, 2, -5, -13, -23, -31, -19, -6, 8, 13, 15, 10, 6, 4, 0, -3, -5, 0,
            6, 7, 5, 3, -1, -5, -4, -3, -6, -3, 4, 7, 7, 4, -1, -9, -16, -27, -29, -13,
            -2, 12, 15, 12, 8, 6, 2, -1, -4, -3, 0, 8, 5, 5, 1, -3, -4, -3, -5, -4,
            0, 6, 9, 6, 2, -3, -12, -21, -31, -25, -8, 3, 13, 15, 10, 7, 5, 1, -2, -4,
            -2, 3, 9, 3, 4, 0, -4, -3, -4, -7, 0, 4, 7, 7, 4, 0, -6, -14, -23, -31,
            -19, -5, 8, 13, 13, 9, 7, 4, 0, -1, -4, -2, 5, 7, 2, 3, 0, -5, -3, -7,
            -2, 3, 6, 7, 6, 2, -2, -9, -17, -27, -29, -12, -3, 13, 14, 10, 9, 6, 2, 0,
            -3, -4, 0, 7, 6, 3, 2, -1, -4, -5, -7, 2, 4, 8, 6, 4, 0, -5, -13, -20,
            -29, -24, -9, 4, 13, 13, 9, 7, 5, 1, 0, -4, -4, 1, 8, 4, 4, 0, -2, -4,
            -9, -1, 6, 6, 7, 4, 2, -2, -8, -16, -25, -31, -16, -4, 12, 13, 10, 8, 6, 4,
            1, -1, -6, -3, 2, 8, 3, 3, 0, -3, -6, -6, 3, 8, 7, 5, 2, 0, -4, -11,
            -18, -27, -29, -13, 0, 14, 13, 9, 7, 6, 4, 1, -3, -6, -2, 3, 7, 2, 2, 0,
            -5, -8, 0, 8, 9, 6, 4, 1, -1, -7, -14, -21, -29, -23, -9, 9, 13, 12, 8, 6,
            5, 4, -1, -6, -5, -1, 6, 7, 3, 1, -1, -9, -4, 5, 10, 7, 5, 1, -1, -4,
            -10, -16, -23, -29, -18, -5, 14, 13, 10, 7, 5, 5, 2, -3, -7, -4, 0, 7, 5, 4,
            1, -4, -8, 1, 8, 11, 6, 3, 0, -2, -7, -13, -19, -25, -26, -13, 3, 13, 13, 9,
            6, 5, 6, 0, -6, -8, -4, 1, 9, 3, 4, 0, -9, -2, 5, 10, 9, 4, 1, -1,
            -4, -9, -14, -20, -27, -21, -8, 4, 14, 14, 8, 5, 6, 6, -1,
        };
    }

    private static byte[] wave105() {
        return new byte[] {
            1, 3, 5, 7, 11, 15, 21, 25, 25, 23, 21, 18, 16, 13, 10, 6, 0, -5, -11, -17,
            -22, -25, -26, -26, -26, -25, -23, -20, -17, -13, -8, -5, -1, 2, 6, 10, 12, 15, 17, 18,
            18, 19, 20, 19, 19, 18, 16, 13, 8, 3, 0, -5, -8, -10, -10, -11, -12, -14, -16, -17,
            -16, -16, -17, -15, -11, -8, -6, -3, 0, 0, 1, 4, 7, 12, 16, 21, 25, 24, 21, 18,
            17, 15, 13, 11, 6, 0, -6, -11, -17, -22, -24, -23, -24, -25, -24, -22, -19, -17, -13, -9,
            -5, -1, 1, 5, 9, 11, 13, 15, 16, 17, 17, 19, 20, 19, 18, 17, 13, 9, 4, 0,
            -3, -6, -8, -9, -9, -11, -14, -16, -16, -15, -16, -17, -15, -10, -7, -5, -4, -3, -1, 0,
            2, 6, 11, 16, 21, 23, 23, 20, 17, 16, 15, 14, 12, 8, 2, -4, -11, -17, -21, -22,
            -23, -23, -22, -22, -22, -20, -17, -14, -10, -6, -1, 1, 4, 8, 10, 11, 13, 15, 16, 17,
            18, 19, 19, 19, 18, 14, 9, 4, 0, -2, -5, -6, -6, -7, -9, -12, -15, -15, -15, -16,
            -16, -14, -10, -7, -6, -5, -3, -3, -1, 1, 5, 11, 16, 20, 23, 22, 18, 16, 16, 15,
            13, 11, 9, 3, -4, -11, -16, -20, -23, -23, -22, -22, -21, -20, -18, -17, -15, -10, -5, -2,
            1, 5, 8, 9, 11, 11, 13, 15, 16, 16, 18, 19, 18, 17, 13, 10, 5, 1, -2, -3,
            -4, -4, -5, -7, -11, -14, -15, -16, -17, -17, -13, -9, -7, -6, -6, -5, -3, -2, 0, 6,
            11, 16, 20, 21, 20, 17, 16, 15, 14, 13, 11, 8, 2, -5, -11, -16, -20, -22, -22, -21,
            -20, -20, -18, -16, -15, -13, -9, -4, -1, 1, 4, 6, 8, 8, 9, 11, 13, 14, 15, 17,
            19, 18, 17, 14, 10, 7, 3, 0, -1, -1, -3, -4, -6, -10, -13, -14, -15, -16, -15, -12,
            -8, -6, -6, -6, -5, -5, -3, 0, 5, 10, 14, 18, 18, 17, 16, 15, 15, 14, 13, 12,
            8, 3, -3, -8, -14, -19, -21, -20, -20, -20, -19, -18, -17, -16, -14, -10, -6, -1, 1, 4,
            6, 7, 8, 8, 9, 11, 13, 15, 17, 18, 18, 17, 14, 10, 7, 4, 2, 0, 0, 0,
            -2, -5, -8, -11, -14, -16, -17, -16, -13, -10, -7, -6, -7, -7, -6, -4, 0, 5, 11, 15,
            18, 17, 15, 13, 13, 13, 13, 12, 11, 8, 2, -3, -8, -12, -17, -19, -19, -18, -18, -17,
            -17, -15, -15, -14, -10, -6, -2, 0, 2, 3, 4, 5, 6, 7, 9, 12, 14, 16, 17, 17,
            17, 15, 13, 9, 6, 4, 2, 1, 0, -1, -3, -7, -10, -14, -16, -18, -17, -14, -11, -8,
            -7, -7, -7, -6, -4, -1, 3, 10, 14, 17, 16, 14, 13, 13, 13, 13, 12, 10, 7, 3,
            -2, -7, -10, -14, -16, -17, -18, -17, -16, -16, -15, -13, -12, -11, -8, -4, 0, 1, 2, 3,
            4, 5, 6, 8, 10, 14, 16, 17, 17, 17, 16, 14, 10, 7, 6, 4, 2, 0, 0, -3,
            -6, -10, -14, -16, -18, -18, -15, -11, -9, -8, -8, -8, -7, -5, -1, 2, 8, 13, 15, 14,
            13, 12, 13, 13, 13, 12, 10, 7, 3, -1, -5, -8, -11, -14, -16, -17, -17, -16, -15, -15,
            -13, -12, -11, -9, -5, -2, 0, 1, 2, 3, 4, 5, 7, 11, 13, 15, 17, 17, 17, 17,
            15, 13, 10, 7, 5, 3, 1, 0, -3, -6, -10, -13, -15, -18, -18, -16, -13, -10, -8, -8,
            -8, -7, -4, -2, 1, 7, 12, 13, 13, 12, 12, 13, 13, 12, 11, 10, 7, 3, 0, -3,
            -6, -9, -11, -14, -17, -17, -15, -15, -15, -14, -12, -11, -10, -7, -3, 0, 0, 1, 2, 4,
            5, 7, 10, 13, 16, 17, 17, 16, 16, 16, 14, 11, 8, 6, 4, 2, 0, -3, -6, -9,
            -12, -15, -18, -18, -15, -13, -11, -9, -8, -7, -6, -4, -2, 1, 5, 8, 10, 10, 11, 11,
            11, 12, 12, 11, 8, 6, 3, 1, 0, -3, -5, -8, -13, -15, -16, -15, -15, -14, -13, -12,
            -11, -11, -8, -4, -1, -1, 0, 1, 3, 5, 6, 10, 13, 15, 16, 16, 16, 16, 16, 14,
            13, 11, 8, 6, 3, 0, -3, -6, -8, -10, -14, -17, -17, -16, -15, -13, -10, -9, -8, -6,
            -5, -2, 0, 3, 6, 8, 9, 10, 11, 12, 13, 12, 11, 8, 5, 4, 3, 1, -1, -3,
            -7, -12, -15, -16, -16, -14, -13, -12, -12, -11, -10, -8, -5, -3, -1, 0, 0, 1, 4, 6,
            9, 11, 13, 14, 15, 15, 15, 16, 17, 15, 13, 10, 8, 5, 1, -2, -5, -6, -9, -13,
            -16, -17, -17, -17, -15, -12, -9, -7, -6, -4, -3, -1, 0, 3, 6, 8, 9, 10, 12, 12,
            10, 9, 7, 5, 4, 4, 3, 0, -3, -6, -9, -13, -14, -14, -13, -12, -12, -11, -11, -10,
            -9, -6, -3, -2, -1, 0, 1, 3, 5, 7, 10, 12, 13, 14, 14, 15, 15, 16, 15, 14,
            12, 9, 6, 2, -1, -3, -5, -7, -11, -15, -17, -17, -17, -15, -11, -8, -6, -6, -5, -5,
            -5, -2, 1, 5, 7, 8, 9, 10, 10, 10, 8, 7, 6, 6, 7, 5, 2, 0, -3, -7,
            -11, -12, -12, -12, -11, -12, -11, -10, -10, -10, -7, -5, -3, -2, -1, 0, 2, 4, 5, 8,
            10, 11, 13, 14, 14, 15, 16, 16, 16, 14, 11, 8, 4, 0, -2, -3, -5, -9, -13, -15,
            -17, -17, -16, -13, -10, -7, -6, -6, -6, -6, -4, 0, 3, 5, 7, 9, 9, 9, 8, 7,
            7, 8, 8, 9, 7, 3, 0, -2, -6, -9, -10, -10, -10, -11, -12, -11, -11, -10, -9, -8,
            -5, -3, -2, -2, 0, 1, 2, 4, 6, 8, 10, 11, 13, 15, 16, 16, 17, 16, 14, 12,
            8, 5, 2, 0, -1, -4, -9, -13, -15, -17, -16, -14, -11, -8, -7, -7, -8, -8, -9, -6,
            -2, 1, 4, 6, 7, 7, 6, 6, 7, 8, 8, 10, 10, 8, 5, 0, -2, -5, -7, -9,
            -9, -9, -10, -11, -12, -11, -9, -8, -7, -5, -4, -3, -2, -1, 0, 1, 2, 4, 6, 8,
            10, 13, 14, 15, 15, 16, 16, 15, 13, 11, 8, 4, 1, 0, -3, -8, -11, -14, -16, -16,
            -13, -11, -8, -7, -7, -9, -10, -9, -6, -3, 0, 3, 5, 6, 5, 4, 4, 6, 8, 10,
            11, 11, 8, 4, 0, -1, -4, -6, -6, -6, -8, -9, -10, -11, -11, -9, -8, -7, -5, -4,
            -3, -1, -1, -1, 0, 1, 3, 5, 8, 10, 13, 14, 15, 15, 16, 16, 16, 14, 11, 9,
            6, 3, 0, -3, -8, -12, -14, -15, -15, -13, -10, -8, -8, -9, -10, -11, -9, -6, -2, 0,
            2, 4, 4, 4, 3, 3, 5, 8, 10, 10, 10, 7, 4, 1, 0, -2, -4, -5, -5, -6,
            -8, -10, -10, -10, -8, -8, -7, -6, -5, -4, -3, -2, -2, -2, 0, 1, 3, 6, 10, 13,
            15, 15, 16, 16, 17, 16, 15, 13, 11, 8, 5, 1, -3, -8, -11, -13, -14, -13, -10, -8,
            -7, -9, -12, -15, -15, -12, -8, -4, 0, 1, 1, 1, 0, 0, 3, 7, 11, 13, 13, 11,
            8, 5, 1, 0, 0, -1, -3, -5, -6, -8, -9, -11, -10, -8, -7, -6, -6, -5, -4, -3,
            -3, -4, -3, -1, 0, 1, 5, 8, 11, 13, 15, 15, 16, 17, 16, 15, 15, 13, 11, 8,
            3, -1, -6, -9, -11, -11, -11, -10, -8, -8, -11, -15, -17, -17, -13, -9, -5, -1, 0, 0,
            0, 0, 0, 3, 7, 11, 14, 14, 11, 8, 5, 2, 0, 0, 0, -1, -3, -5, -6, -8,
            -10, -9, -8, -7, -7, -6, -5, -4, -5, -5, -5, -4, -3, -1, 0, 3, 7, 10, 12, 13,
            14, 15, 15, 16, 17, 16, 15, 13, 10, 5, 0, -5, -8, -9, -9, -9, -8, -8, -10, -13,
            -17, -19, -18, -13, -8, -5, -3, -1, -1, -1, -2, 0, 5, 9, 12, 13, 12, 9, 6, 4,
            2, 1, 0, 0, 0, -2, -5, -6, -7, -7, -7, -6, -5, -5, -5, -4, -4, -5, -6, -7,
            -6, -5, -3, 0, 3, 6, 9, 11, 13, 14, 15, 16, 18, 19, 18, 16, 14, 10, 4, -1,
            -5, -6, -7, -8, -8, -8, -9, -11, -14, -18, -18, -16, -12, -9, -6, -4, -3, -3, -4, -3,
            0, 4, 8, 11, 12, 11, 8, 5, 4, 3, 3, 3, 2, 1, 0, -3, -5, -6, -6, -5,
            -5, -4, -5, -5, -6, -6, -6, -8, -8, -7, -6, -3, 0, 2, 5, 7, 9, 10, 12, 14,
            16, 19, 20, 19, 16, 13, 10, 5, 1, 0, -1, -3, -3, -4, -7, -9, -12, -15, -18, -18,
            -17, -13, -10, -9, -8, -6, -6, -6, -4, 0, 6, 9, 11, 12, 11, 8, 5, 4, 5, 5,
            4, 2, 0, -1, -5, -6, -6, -5, -4, -3, -3, -3, -5, -5, -5, -5, -6, -6, -6, -5,
            -3, -1, 0, 3, 5, 7, 9, 11, 13, 16, 18, 20, 19, 16, 14, 10, 5, 1, 0, 0,
            -1, -1, -4, -7, -11, -15, -17, -18, -17, -15, -11, -10, -10, -10, -8, -7, -6, -3, 2, 6,
            9, 9, 9, 8, 6, 3, 3, 5, 5, 3, 2, 1, -1, -4, -5, -5, -3, -2, -2, -2,
            -3, -3, -5, -6, -6, -7, -8, -7, -5, -4, -1, 0, 2, 3, 5, 7, 10, 12, 15, 18,
            19, 18, 17, 13, 10, 6, 3, 3, 3, 1, 0, -2, -6, -11, -15, -17, -18, -16, -14, -11,
            -10, -11, -12, -11, -10, -7, -2, 2, 7, 9, 9, 8, 7, 4, 3, 4, 6, 6, 4, 2,
            1, -1, -4, -5, -4, -2, 0, 0, 0, -1, -3, -5, -6, -6, -7, -8, -7, -5, -4, -3,
            -1, 0, 1, 3, 5, 8, 12, 17, 20, 20, 19, 17, 14, 10, 7, 6, 6, 6, 4, 1,
            -3, -8, -14, -18, -18, -17, -16, -13, -11, -11, -12, -13, -13, -10, -6, -1, 3, 7, 8, 7,
            6, 5, 3, 3, 3, 5, 7, 5, 3, 1, 0, -3, -4, -3, -1, 0, 1, 0, 0, -2,
            -5, -7, -8, -8, -8, -7, -5, -4, -3, -2, -1, 0, 1, 4, 7, 12, 17, 19, 19, 17,
            16, 14, 10, 7, 8, 9, 8, 6, 3, -1, -7, -13, -17, -17, -15, -13, -12, -11, -11, -13,
            -15, -15, -12, -7, -1, 3, 7, 6, 5, 4, 3, 2, 3, 4, 6, 6, 6, 3, 1, 0,
            -3, -3, -2, 0, 0, 1, 1, 0, -1, -4, -6, -7, -7, -6, -5, -4, -3, -3, -3, -3,
            -2, 0, 2, 5, 10, 15, 18, 18, 17, 15, 14, 11, 9, 10, 12, 11, 8, 4, -1, -8,
            -14, -18, -18, -15, -13, -12, -12, -13, -15, -16, -15, -11, -5, 0, 4, 6, 6, 5, 3, 1,
            1, 3, 4, 5, 6, 5, 3, 1, 0, -2, -3, -1, 1, 3, 3, 3, 1, -1, -3, -6,
            -7, -6, -5, -5, -4, -4, -5, -5, -5, -4, -1, 1, 5, 10, 15, 17, 17, 16, 15, 13,
            11, 10, 13, 14, 12, 9, 5, 0, -7, -14, -17, -16, -13, -11, -10, -11, -13, -16, -17, -15,
            -11, -6, 0, 3, 4, 3, 2, 1, 1, 1, 3, 4, 5, 5, 5, 4, 2, 0, 0, -1,
            0, 1, 2, 3, 3, 1, 0, -3, -5, -6, -6, -5, -4, -4, -4, -4, -5, -6, -6, -4,
            -1, 3, 9, 13, 16, 16, 15, 14, 13, 12, 13, 15, 16, 14, 10, 5, 0, -7, -13, -16,
            -15, -13, -12, -11, -11, -13, -16, -17, -15, -11, -6, 0, 3, 4, 4, 2, 0, 0, 1, 2,
            3, 4, 4, 4, 3, 1, 0, 0, -1, 0, 3, 4, 4, 4, 3, 1, -1, -4, -5, -5,
            -4, -4, -5, -5, -6, -7, -8, -7, -5, -1, 3, 8, 12, 15, 15, 15, 15, 14, 13, 14,
            16, 17, 15, 11, 6, 1, -5, -11, -15, -15, -13, -12, -11, -12, -14, -17, -17, -15, -12, -6,
            -1, 2, 3, 2, 1, 0, 0, 0, 2, 4, 5, 5, 4, 3, 1, 0, 0, 0, 1, 3,
            5, 5, 4, 3, 1, 0, -3, -4, -3, -3, -3, -4, -5, -7, -8, -9, -9, -7, -2, 2,
            8, 11, 13, 13, 13, 14, 14, 15, 17, 19, 20, 17, 11, 6, 0, -6, -11, -13, -14, -13,
            -11, -12, -13, -15, -17, -17, -15, -10, -6, -1, 1, 1, 1, 0, 0, 0, 1, 2, 3, 4,
            3, 3, 3, 2, 1, 0, 1, 3, 4, 5, 6, 5, 3, 1, -1, -2, -3, -3, -3, -3,
            -5, -7, -9, -9, -9, -9, -7, -3, 1, 6, 9, 11, 12, 13, 13, 13, 15, 17, 19, 20,
            17, 12, 7, 0, -5, -8, -11, -11, -11, -10, -11, -13, -16, -17, -16, -14, -10, -6, -3, 0,
            0, 0, -1, -1, -1, 0, 1, 2, 3, 3, 3, 2, 1, 0, 0, 1, 3, 5, 6, 6,
            5, 4, 2, 0, 0, -1, -1, -1, -3, -5, -7, -8, -10, -11, -12, -9, -4, 0, 3, 7,
            10, 11, 11, 13, 15, 17, 19, 21, 20, 17, 13, 7, 0, -4, -7, -10, -11, -11, -10, -10,
            -12, -15, -16, -15, -13, -10, -6, -2, 0, -1, -2, -2, -2, -2, -1, 0, 1, 1, 1, 1,
            1, 1, 1, 1, 2, 5, 7, 8, 8, 7, 5, 3, 1, 0, 0, -1, -2, -3, -6, -8,
            -10, -11, -12, -12, -9, -5, 0, 2, 6, 9, 10, 11, 13, 15, 17, 19, 21, 20, 17, 13,
            7, 0, -4, -6, -8, -10, -10, -9, -10, -12, -15, -15, -13, -11, -8, -5, -3, -2, -2, -3,
            -3, -3, -2, -1, 0, 0, 0, 1, 0, 0, 0, 1, 1, 2, 5, 7, 8, 7, 6, 5,
            3, 1, 1, 1, 0, 0, -3, -6, -8, -10, -11, -13, -13, -10, -5, -2, 1, 3, 6, 8,
            9, 11, 15, 18, 20, 21, 20, 17, 14, 9, 3, -1, -3, -6, -8, -9, -9, -9, -11, -14,
            -15, -14, -12, -10, -7, -4, -3, -4, -5, -5, -5, -4, -2, 0, 0, 0, 1, 1, 0, 0,
            1, 2, 3, 5, 8, 9, 9, 7, 5, 4, 3, 1, 2, 2, 0, -2, -5, -8, -10, -12,
            -14, -13, -10, -7, -3, 0, 1, 4, 6, 8, 10, 14, 18, 20, 22, 21, 18, 14, 10, 3,
            0, -2, -5, -6, -7, -7, -8, -10, -13, -15, -13, -12, -10, -6, -4, -4, -5, -6, -6, -6,
            -6, -4, -1, -1, 0, 0, 0, 0, 0, 1, 2, 4, 6, 9, 10, 10, 8, 6, 5, 4,
            4, 3, 3, 1, -1, -5, -8, -11, -13, -15, -14, -11, -8, -5, -2, 0, 2, 3, 6, 10,
            14, 18, 20, 21, 20, 17, 15, 11, 6, 2, 0, -2, -5, -6, -6, -8, -10, -12, -14, -14,
            -13, -10, -6, -5, -6, -6, -7, -8, -7, -6, -3, -2, -1, 0, 0, 0, 0, 0, 1, 3,
            4, 6, 9, 11, 10, 8, 8, 6, 5, 4, 4, 4, 2, -1, -6, -9, -11, -15, -16, -15,
            -12, -9, -7, -5, -1, 1, 3, 6, 11, 16, 19, 21, 21, 20, 18, 15, 10, 6, 3, 0,
            -2, -5, -6, -6, -8, -10, -12, -13, -12, -11, -9, -6, -5, -6, -6, -7, -8, -8, -7, -5,
            -4, -3, -1, 0, 0, 0, 0, 2, 4, 6, 8, 11, 12, 11, 10, 8, 7, 5, 5, 5,
            3, 1, -2, -6, -10, -13, -16, -17, -15, -12, -9, -7, -5, -2, 0, 2, 6, 12, 16, 18,
            20, 20, 19, 18, 15, 11, 7, 3, 0, -2, -4, -5, -5, -6, -8, -11, -12, -12, -10, -8,
            -7, -5, -5, -7, -8, -9, -9, -8, -7, -5, -4, -2, -1, -1, -1, 0, 1, 3, 6, 9,
            12, 13, 12, 10, 9, 8, 7, 6, 6, 5, 1, -2, -6, -9, -13, -15, -16, -15, -13, -10,
            -8, -6, -4, -2, 0, 4, 10, 16, 19, 20, 19, 18, 17, 14, 11, 8, 6, 3, 0, -3,
            -4, -4, -5, -6, -8, -9, -9, -8, -7, -6, -6, -6, -8, -11, -12, -11, -10, -9, -8, -6,
            -3, -3, -3, -2, 0, 2, 5, 8, 11, 14, 15, 14, 12, 11, 10, 10, 8, 7, 6, 2,
            -2, -7, -10, -13, -16, -16, -15, -14, -13, -11, -8, -6, -3, 0, 5, 10, 14, 16, 18, 18,
            18, 17, 16, 12, 8, 6, 4, 1, 0, -1, -1, -2, -4, -6, -8, -8, -7, -6, -7, -7,
            -8, -10, -12, -14, -13, -11, -10, -9, -6, -4, -4, -4, -3, 0, 2, 5, 9, 12, 14, 15,
            14, 13, 11, 11, 10, 10, 9, 6, 3, 0, -5, -9, -13, -15, -15, -14, -14, -13, -12, -10,
            -9, -7, -2, 3, 9, 13, 15, 16, 16, 15, 16, 15, 13, 10, 9, 7, 3, 1, 0, 0,
            0, -1, -3, -5, -6, -6, -6, -8, -8, -9, -10, -13, -15, -15, -14, -13, -11, -9, -6, -5,
            -5, -3, 0, 2, 6, 10, 12, 14, 15, 14, 13, 13, 12, 12, 11, 8, 5, 2, -1, -6,
            -10, -13, -13, -14, -15, -15, -14, -13, -11, -9, -6, -1, 4, 9, 13, 15, 15, 15, 13, 13,
            12, 10, 10, 9, 7, 5, 3, 0, 0, 0, 0, -1, -1, -2, -3, -5, -7, -9, -11, -13,
            -14, -15, -15, -15, -15, -13, -10, -8, -6, -4, -2, 0, 3, 8, 11, 13, 14, 15, 15, 14,
            13, 13, 13, 11, 9, 5, 1, -1, -6, -10, -12, -12, -13, -14, -15, -15, -14, -13, -11, -7,
            -2, 3, 7, 10, 11, 12, 12, 13, 14, 12, 11, 11, 10, 8, 6, 5, 4, 2, 1, 1,
            1, 0, -1, -2, -4, -8, -11, -12, -13, -15, -17, -17, -17, -16, -15, -13, -9, -7, -5, -3,
            0, 3, 7, 10, 13, 15, 16, 15, 15, 15, 15, 15, 13, 10, 7, 3, -1, -6, -9, -11,
            -12, -13, -14, -15, -16, -17, -15, -13, -9, -3, 2, 7, 9, 10, 10, 11, 11, 12, 12, 12,
            11, 11, 10, 8, 6, 4, 3, 3, 3, 3, 2, 1, 0, -3, -7, -11, -13, -14, -16, -17,
            -18, -19, -18, -17, -15, -12, -9, -6, -3, 0, 3, 7, 11, 13, 15, 15, 16, 17, 16, 16,
            15, 14, 10, 7, 3, 0, -5, -8, -9, -10, -12, -14, -15, -17, -17, -17, -14, -10, -4, 0,
            4, 6, 6, 7, 8, 10, 11, 11, 12, 13, 12, 11, 10, 9, 7, 6, 5, 5, 5, 4,
            2, 0, -3, -8, -11, -14, -15, -17, -17, -18, -19, -19, -18, -17, -14, -10, -7, -4, 0, 2,
            6, 9, 11, 13, 15, 16, 16, 17, 18, 18, 15, 12, 8, 5, 0, -4, -7, -8, -9, -11,
            -13, -16, -17, -19, -19, -16, -10, -5, 0, 3, 5, 6, 6, 8, 8, 8, 9, 11, 12, 11,
            11, 10, 10, 8, 6, 5, 6, 7, 7, 6, 3, 0, -5, -9, -13, -15, -16, -17, -18, -20,
            -20, -19, -19, -17, -13, -9, -6, -2, 1, 5, 9, 11, 13, 15, 17, 18, 18, 19, 18, 15,
            12, 9, 5, 0, -3, -5, -6, -8, -11, -13, -15, -17, -19, -18, -15, -10, -5, -1, 1, 3,
            3, 3, 5, 6, 6, 7, 9, 11, 12, 12, 11, 11, 10, 8, 8, 8, 9, 10, 9, 5,
            0, -5, -10, -14, -16, -17, -18, -19, -21, -22, -22, -20, -18, -14, -10, -5, -1, 1, 4, 8,
            11, 13, 15, 17, 20, 20, 20, 18, 16, 13, 9, 5, 1, -1, -3, -6, -8, -11, -14, -17,
            -18, -20, -20, -16, -11, -7, -3, 0, 1, 2, 3, 5, 6, 6, 8, 11, 12, 12, 12, 12,
            11, 10, 9, 9, 9, 10, 11, 10, 6, 1, -3, -8, -13, -15, -16, -17, -18, -20, -23, -23,
            -23, -21, -17, -11, -7, -3, 0, 3, 6, 9, 12, 15, 18, 21, 22, 21, 19, 17, 15, 11,
            8, 4, 0, -2, -4, -7, -10, -13, -15, -18, -20, -20, -18, -13, -8, -5, -2, -1, 0, 0,
            2, 2, 3, 6, 10, 12, 13, 14, 14, 13, 12, 11, 11, 12, 13, 14, 13, 8, 1, -3,
            -8, -12, -16, -17, -18, -19, -22, -24, -25, -24, -23, -18, -12, -7, -4, 0, 3, 6, 8, 11,
            15, 19, 22, 22, 22, 20, 18, 15, 12, 8, 5, 2, 0, -2, -5, -9, -13, -16, -18, -21,
            -20, -18, -14, -9, -5, -4, -3, -2, -1, 0, 1, 2, 5, 9, 11, 12, 13, 13, 13, 13,
            12, 12, 14, 16, 17, 16, 10, 3, -1, -6, -11, -15, -15, -17, -19, -22, -25, -26, -26, -24,
            -20, -14, -9, -5, -2, 1, 5, 8, 11, 15, 19, 22, 23, 22, 20, 18, 16, 13, 10, 6,
            5, 1, -1, -5, -9, -12, -15, -18, -20, -20, -18, -15, -11, -8, -6, -5, -4, -2, 0, 0,
            0, 4, 8, 11, 13, 14, 14, 15, 15, 15, 15, 16, 18, 19, 17, 11, 4, 0, -5, -11,
            -15, -16, -18, -21, -24, -27, -28, -28, -26, -21, -15, -10, -6, -3, 0, 4, 7, 11, 16, 20,
            23, 24, 24, 22, 20, 17, 15, 12, 8, 5, 2, -1, -5, -8, -12, -15, -18, -21, -21, -19,
            -16, -12, -9, -7, -6, -4, -2, -3, -2, 0, 4, 8, 11, 13, 14, 13, 13, 14, 15, 16,
            18, 20, 20, 17, 11, 6, 1, -3, -8, -12, -15, -18, -21, -24, -27, -28, -28, -26, -23, -18,
            -12, -7, -3, 0, 3, 6, 11, 15, 19, 23, 25, 24, 22, 20, 17, 16, 13, 10, 7, 4,
            0, -3, -7, -11, -14, -18, -20, -20, -18, -16, -13, -10, -9, -8, -6, -5, -5, -5, -2, 2,
            6, 9, 12, 13, 14, 14, 14, 16, 18, 20, 22, 23, 20, 14, 8, 2, -2, -6, -11, -15,
            -18, -22, -25, -28, -30, -29, -27, -24, -19, -13, -8, -5, -1, 2, 6, 10, 14, 19, 23, 24,
            24, 22, 21, 19, 16, 13, 12, 9, 6, 2, -1, -6, -11, -15, -18, -19, -20, -18, -16, -13,
            -11, -11, -10, -8, -6, -6, -6, -3, 1, 4, 8, 10, 12, 13, 13, 14, 16, 19, 22, 24,
            24, 21, 16, 10, 4, 0, -4, -9, -13, -18, -22, -26, -29, -31, -31, -29, -25, -21, -15, -10,
            -6, -2, 1, 5, 11, 15, 19, 23, 25, 25, 24, 22, 20, 18, 16, 13, 10, 6, 2, -1,
            -6, -11, -15, -17, -18, -19, -18, -17, -14, -13, -13, -11, -9, -8, -8, -7, -4, 0, 3, 6,
            10, 12, 13, 13, 14, 17, 21, 24, 26, 25, 21, 16, 11, 5, 0, -4, -9, -13, -17, -22,
            -25, -29, -31, -30, -28, -25, -21, -15, -10, -6, -3, 0, 4, 9, 14, 17, 21, 23, 23, 23,
            22, 20, 17, 16, 15, 11, 8, 5, 1, -3, -8, -13, -16, -18, -18, -19, -17, -15, -14, -13,
            -12, -10, -8, -10, -10, -6, -2, 1, 5, 9, 11, 12, 12, 13, 17, 20, 24, 27, 26, 22,
            17, 13, 7, 1, -2, -6, -12, -17, -20, -24, -28, -31, -31, -29, -26, -23, -18, -12, -8, -5,
            -1, 1, 6, 11, 15, 19, 22, 23, 23, 22, 20, 18, 17, 15, 13, 11, 7, 3, 0, -6,
            -11, -15, -16, -16, -16, -16, -15, -15, -15, -15, -13, -12, -13, -11, -6, -2, 0, 4, 7, 10,
            11, 12, 13, 17, 22, 25, 26, 25, 21, 17, 14, 9, 3, 0, -4, -10, -16, -20, -24, -27,
            -29, -29, -28, -25, -22, -18, -13, -9, -6, -3, 1, 5, 10, 14, 17, 20, 21, 21, 21, 20,
            18, 17, 17, 15, 12, 10, 5, 0, -4, -9, -13, -15, -15, -15, -15, -15, -15, -15, -14, -12,
            -13, -14, -12, -8, -4, -1, 1, 5, 8, 10, 11, 13, 17, 21, 25, 27, 25, 22, 19, 15,
            11, 5, 0, -4, -9, -15, -19, -23, -26, -29, -29, -29, -26, -23, -20, -14, -10, -7, -3, 0,
            4, 9, 13, 17, 19, 20, 20, 21, 20, 19, 18, 17, 16, 13, 10, 5, 1, -3, -8, -12,
            -14, -14, -15, -15, -15, -16, -16, -14, -13, -15, -15, -12, -9, -5, -2, 0, 5, 8, 8, 9,
            12, 17, 22, 26, 27, 25, 22, 19, 16, 11, 6, 2, -2, -8, -14, -19, -23, -26, -28, -28,
            -27, -25, -23, -20, -16, -11, -7, -5, -2, 2, 7, 10, 13, 17, 20, 20, 20, 21, 21, 20,
            19, 18, 16, 13, 8, 3, -1, -6, -11, -13, -14, -14, -15, -16, -17, -17, -16, -15, -16, -15,
            -12, -9, -5, -2, 0, 2, 5, 7, 8, 12, 17, 21, 25, 26, 23, 20, 18, 15, 13, 9,
            4, 0, -6, -12, -17, -21, -25, -26, -27, -27, -26, -23, -20, -17, -13, -9, -5, -1, 2, 6,
            11, 14, 16, 18, 19, 20, 20, 21, 21, 20, 18, 15, 11, 7, 2, -2, -6, -10, -12, -12,
            -13, -14, -15, -16, -15, -14, -15, -17, -15, -11, -9, -6, -2, 1, 3, 5, 7, 11, 15, 21,
            25,
        };
    }

    private static byte[] wave106() {
        return new byte[] {
            1, 5, 11, 21, 25, 20, 15, 10, 0, -11, -22, -26, -26, -22, -17, -8, -1, 6, 12, 16,
            18, 19, 18, 16, 8, 0, -8, -10, -12, -16, -16, -17, -11, -6, 0, 1, 7, 16, 25, 20,
            16, 12, 6, -6, -17, -24, -24, -24, -19, -13, -5, 1, 9, 13, 16, 17, 20, 18, 13, 4,
            -4, -8, -9, -14, -16, -16, -14, -7, -4, -1, 2, 11, 21, 22, 16, 15, 11, 2, -11, -21,
            -23, -22, -22, -17, -10, -1, 4, 10, 13, 16, 18, 19, 17, 9, 0, -5, -6, -9, -15, -15,
            -16, -10, -6, -3, -1, 5, 16, 22, 18, 15, 13, 9, -4, -16, -23, -22, -21, -18, -15, -5,
            1, 8, 11, 13, 16, 17, 18, 13, 5, -2, -4, -5, -11, -15, -17, -13, -7, -6, -3, 0,
            11, 20, 19, 15, 14, 11, 1, -11, -20, -22, -20, -18, -15, -9, -1, 4, 8, 9, 12, 15,
            19, 16, 10, 2, -1, -3, -7, -13, -16, -15, -8, -7, -5, -3, 5, 14, 18, 15, 14, 13,
            8, -3, -14, -21, -20, -19, -17, -14, -6, 1, 6, 8, 9, 12, 17, 17, 14, 7, 1, 0,
            -3, -8, -14, -17, -13, -7, -7, -6, 0, 11, 18, 14, 13, 12, 11, 2, -8, -17, -19, -18,
            -16, -15, -10, -2, 2, 4, 6, 9, 14, 17, 16, 12, 6, 2, 0, -4, -11, -16, -16, -11,
            -7, -7, -4, 3, 14, 16, 13, 12, 12, 7, -3, -11, -16, -17, -16, -15, -12, -8, 0, 2,
            4, 6, 10, 16, 17, 16, 10, 6, 2, -1, -6, -14, -18, -14, -9, -8, -7, -1, 8, 15,
            12, 13, 12, 10, 2, -5, -11, -16, -16, -15, -13, -11, -5, 0, 2, 4, 7, 13, 16, 17,
            15, 9, 5, 1, -3, -10, -16, -18, -12, -8, -8, -4, 1, 12, 12, 12, 13, 11, 6, 0,
            -6, -11, -17, -15, -15, -12, -10, -3, 0, 2, 5, 10, 16, 17, 16, 14, 8, 4, 0, -6,
            -12, -18, -15, -11, -8, -6, -2, 5, 10, 11, 11, 12, 8, 3, 0, -5, -13, -16, -14, -13,
            -11, -8, -1, 0, 3, 6, 13, 16, 15, 15, 12, 8, 3, -3, -8, -14, -17, -15, -10, -8,
            -5, 0, 6, 9, 11, 13, 10, 5, 3, -1, -7, -15, -16, -13, -12, -10, -5, -1, 0, 4,
            9, 12, 15, 15, 16, 12, 7, 1, -5, -9, -16, -17, -15, -9, -6, -3, 0, 6, 9, 12,
            10, 7, 4, 3, -3, -9, -14, -13, -12, -11, -9, -3, -1, 1, 5, 9, 13, 14, 15, 15,
            12, 5, -1, -5, -11, -17, -17, -11, -6, -5, -4, 1, 7, 9, 10, 8, 6, 6, 2, -3,
            -11, -12, -12, -11, -10, -7, -3, -1, 2, 5, 10, 13, 14, 16, 16, 11, 3, -2, -6, -13,
            -17, -16, -10, -6, -6, -4, 3, 7, 9, 8, 7, 8, 7, 0, -6, -11, -10, -12, -11, -9,
            -5, -2, 0, 2, 6, 10, 13, 16, 16, 14, 8, 1, -1, -9, -15, -16, -11, -7, -8, -9,
            -1, 4, 7, 6, 7, 8, 10, 4, -3, -7, -9, -10, -12, -9, -7, -4, -2, 0, 2, 6,
            10, 14, 15, 16, 13, 7, 1, -4, -12, -16, -13, -8, -7, -10, -6, 0, 5, 4, 4, 8,
            11, 8, 0, -4, -6, -8, -10, -11, -8, -5, -3, -1, 0, 3, 8, 12, 15, 16, 16, 11,
            5, 0, -9, -14, -15, -10, -8, -11, -9, -2, 2, 4, 3, 5, 10, 9, 3, -1, -4, -5,
            -9, -10, -8, -7, -5, -3, -2, 0, 3, 10, 14, 16, 16, 15, 11, 4, -3, -11, -14, -10,
            -8, -12, -15, -8, 0, 1, 0, 3, 11, 13, 8, 1, -1, -3, -6, -9, -10, -7, -6, -4,
            -4, -3, 0, 5, 11, 14, 16, 16, 14, 11, 3, -6, -11, -11, -8, -12, -17, -13, -5, 0,
            0, 0, 7, 14, 11, 5, 0, 0, -3, -6, -10, -8, -7, -5, -5, -4, -3, 0, 7, 12,
            14, 15, 16, 14, 9, -1, -8, -9, -8, -10, -17, -17, -8, -3, -1, -2, 5, 12, 12, 6,
            2, 0, 0, -5, -7, -7, -5, -5, -4, -6, -6, -3, 3, 9, 12, 15, 18, 18, 13, 4,
            -5, -7, -8, -9, -15, -18, -12, -6, -3, -4, 0, 8, 12, 7, 3, 3, 2, 0, -6, -6,
            -4, -5, -6, -6, -8, -6, 0, 4, 9, 12, 16, 19, 16, 9, 0, -2, -4, -7, -12, -18,
            -16, -10, -8, -6, -4, 6, 11, 11, 5, 4, 4, 0, -5, -6, -4, -3, -5, -5, -6, -6,
            -3, 0, 5, 9, 13, 17, 19, 14, 4, 0, -1, -4, -11, -17, -17, -11, -10, -8, -6, 2,
            9, 9, 5, 3, 5, 1, -1, -5, -3, -2, -3, -5, -6, -8, -5, -1, 2, 5, 10, 16,
            19, 16, 9, 3, 3, 0, -7, -16, -17, -14, -10, -12, -10, -2, 7, 9, 6, 3, 6, 4,
            1, -4, -4, 0, 0, -3, -6, -8, -7, -4, -1, 1, 6, 12, 19, 19, 13, 7, 6, 4,
            -3, -14, -18, -16, -11, -12, -12, -6, 4, 8, 6, 3, 3, 6, 3, -1, -4, -1, 1, 0,
            -5, -8, -8, -4, -3, -1, 1, 8, 17, 19, 15, 9, 8, 8, 2, -8, -17, -15, -12, -11,
            -15, -12, -1, 7, 5, 3, 3, 6, 5, 1, -3, -2, 0, 1, -2, -6, -7, -5, -3, -3,
            -2, 2, 11, 17, 16, 13, 9, 12, 8, -1, -15, -17, -13, -12, -15, -15, -5, 4, 6, 2,
            1, 4, 6, 3, 0, -3, 1, 3, 1, -4, -7, -5, -4, -5, -5, -1, 5, 15, 16, 14,
            11, 13, 12, 4, -8, -17, -13, -10, -14, -17, -11, 0, 4, 2, 1, 3, 5, 5, 1, 0,
            0, 2, 2, 0, -6, -6, -4, -4, -5, -6, 0, 9, 16, 14, 13, 12, 16, 9, -1, -14,
            -15, -12, -12, -16, -14, -5, 3, 3, 0, 1, 3, 4, 3, 0, -1, 3, 4, 2, -2, -5,
            -4, -5, -6, -8, -5, 3, 12, 14, 15, 13, 16, 14, 5, -6, -15, -13, -12, -14, -17, -11,
            0, 2, 1, 0, 2, 4, 4, 1, -1, 1, 4, 4, 1, -3, -3, -4, -6, -8, -9, -2,
            8, 12, 13, 14, 17, 19, 11, 0, -11, -14, -11, -13, -17, -14, -5, 1, 0, 0, 1, 3,
            3, 2, 0, 1, 4, 6, 3, -1, -3, -3, -5, -9, -9, -7, 2, 9, 12, 13, 15, 19,
            16, 6, -5, -11, -11, -11, -16, -16, -10, -2, 0, -1, -1, 1, 3, 3, 1, 0, 3, 6,
            4, 1, 0, -1, -4, -7, -10, -12, -4, 4, 10, 11, 15, 19, 19, 12, 0, -8, -11, -10,
            -13, -16, -12, -5, 0, -2, -2, -1, 1, 1, 1, 1, 2, 7, 7, 5, 0, 0, -2, -6,
            -10, -12, -9, 0, 6, 10, 13, 17, 21, 16, 6, -4, -8, -10, -10, -15, -13, -8, -3, -3,
            -3, -2, 0, 0, 0, 0, 1, 5, 8, 6, 3, 1, 0, -3, -8, -11, -12, -5, 1, 6,
            9, 15, 20, 19, 13, 1, -4, -8, -9, -11, -15, -12, -6, -3, -5, -5, -1, 0, 1, 0,
            1, 3, 8, 8, 5, 2, 2, 0, -5, -11, -14, -10, -3, 2, 6, 11, 18, 21, 17, 8,
            0, -5, -7, -8, -14, -13, -9, -4, -5, -6, -6, -1, 0, 0, 0, 2, 6, 10, 7, 5,
            3, 3, -2, -9, -14, -14, -8, -2, 2, 6, 14, 20, 19, 14, 5, 0, -5, -6, -11, -14,
            -12, -6, -6, -7, -7, -3, -1, 0, 0, 1, 4, 9, 10, 7, 4, 4, 1, -6, -12, -16,
            -11, -7, -1, 3, 11, 19, 21, 17, 9, 2, -2, -6, -8, -12, -12, -8, -5, -7, -8, -7,
            -4, -1, -1, 0, 4, 8, 12, 9, 6, 4, 3, -3, -10, -16, -14, -9, -4, 0, 7, 16,
            20, 19, 14, 6, 0, -4, -5, -8, -12, -10, -6, -6, -8, -9, -6, -3, -1, -1, 1, 6,
            12, 12, 9, 6, 6, 1, -6, -13, -16, -12, -8, -4, 0, 11, 19, 19, 16, 10, 5, -1,
            -4, -5, -9, -9, -7, -6, -8, -12, -10, -8, -3, -3, 0, 5, 11, 15, 11, 10, 8, 5,
            -3, -11, -16, -15, -12, -8, -3, 6, 14, 17, 17, 15, 8, 3, 0, -1, -4, -9, -7, -7,
            -8, -12, -13, -10, -6, -4, -2, 3, 9, 14, 14, 11, 10, 8, 2, -6, -14, -14, -14, -11,
            -9, -1, 9, 16, 15, 16, 12, 9, 2, 0, 0, -4, -6, -7, -9, -11, -15, -14, -11, -5,
            -4, 0, 7, 12, 14, 13, 12, 10, 4, -2, -11, -14, -15, -14, -11, -6, 5, 13, 15, 13,
            11, 10, 7, 2, 0, -1, -1, -3, -8, -11, -14, -16, -15, -10, -6, -2, 4, 11, 14, 15,
            12, 13, 8, 1, -7, -12, -13, -15, -14, -10, -1, 8, 11, 12, 13, 11, 9, 6, 3, 1,
            0, -1, -4, -11, -14, -17, -16, -15, -9, -5, 0, 8, 13, 15, 15, 14, 12, 6, -3, -10,
            -12, -14, -16, -15, -8, 3, 9, 10, 11, 12, 11, 9, 6, 3, 3, 2, -1, -8, -13, -16,
            -19, -18, -14, -9, -3, 3, 11, 14, 16, 16, 15, 9, 2, -6, -9, -12, -16, -17, -13, -3,
            4, 6, 8, 11, 12, 12, 10, 7, 5, 4, 2, -4, -12, -16, -17, -19, -18, -13, -6, 0,
            6, 11, 15, 16, 17, 14, 7, -1, -7, -9, -14, -18, -19, -9, 0, 5, 6, 8, 9, 12,
            11, 9, 5, 6, 7, 3, -6, -13, -16, -19, -20, -19, -12, -5, 2, 9, 13, 17, 18, 17,
            11, 4, -4, -6, -11, -15, -19, -14, -4, 2, 2, 5, 6, 9, 12, 11, 9, 8, 9, 8,
            -1, -11, -16, -18, -21, -22, -17, -9, -1, 4, 11, 15, 20, 19, 15, 8, 0, -4, -9, -15,
            -19, -19, -10, -2, 1, 3, 6, 8, 12, 12, 11, 9, 9, 11, 5, -4, -13, -16, -19, -23,
            -23, -16, -6, 1, 6, 13, 19, 22, 18, 14, 6, 0, -4, -11, -16, -20, -17, -8, -2, 0,
            2, 3, 10, 13, 14, 12, 11, 13, 12, 0, -9, -16, -18, -23, -24, -22, -11, -3, 3, 9,
            16, 21, 22, 17, 11, 4, -1, -6, -14, -19, -20, -13, -5, -3, 0, 1, 6, 11, 13, 13,
            11, 14, 17, 9, -2, -12, -16, -20, -25, -26, -19, -8, -1, 6, 11, 19, 23, 19, 15, 9,
            4, -2, -10, -16, -20, -17, -10, -6, -3, 0, 1, 8, 13, 14, 14, 15, 18, 15, 3, -7,
            -15, -18, -25, -28, -25, -14, -5, 1, 8, 17, 23, 23, 19, 14, 7, 1, -6, -13, -19, -21,
            -15, -8, -6, -2, -2, 5, 11, 13, 13, 14, 18, 19, 10, 0, -9, -16, -22, -27, -28, -22,
            -11, -3, 3, 12, 19, 24, 21, 17, 12, 6, 0, -8, -15, -20, -18, -12, -9, -6, -5, -1,
            6, 12, 14, 14, 18, 22, 18, 6, -3, -12, -19, -25, -30, -26, -17, -7, -1, 7, 15, 23,
            23, 20, 15, 11, 4, -3, -12, -18, -19, -15, -11, -10, -6, -6, 1, 8, 12, 12, 17, 23,
            23, 14, 3, -5, -14, -23, -29, -30, -24, -14, -5, 2, 12, 20, 25, 23, 19, 15, 9, 1,
            -7, -16, -19, -18, -14, -13, -8, -8, -3, 3, 11, 13, 14, 21, 25, 19, 9, 0, -10, -18,
            -26, -31, -27, -20, -9, -2, 5, 14, 21, 22, 22, 16, 14, 7, 0, -9, -17, -19, -17, -14,
            -12, -9, -9, -1, 6, 11, 12, 17, 25, 25, 16, 6, -3, -13, -21, -29, -30, -25, -16, -7,
            -1, 8, 16, 22, 22, 19, 16, 12, 6, -1, -12, -16, -16, -15, -15, -12, -13, -5, 1, 8,
            11, 14, 23, 26, 20, 12, 2, -6, -17, -24, -29, -27, -21, -12, -6, 2, 11, 18, 21, 20,
            17, 16, 11, 3, -5, -14, -15, -15, -16, -14, -13, -11, -3, 2, 8, 11, 17, 26, 24, 18,
            9, -1, -11, -20, -27, -29, -25, -18, -9, -3, 5, 14, 19, 20, 20, 18, 16, 8, 0, -9,
            -14, -15, -15, -15, -14, -14, -8, -1, 5, 8, 13, 23, 27, 21, 14, 5, -4, -16, -24, -28,
            -27, -22, -14, -7, -1, 8, 14, 20, 20, 20, 19, 15, 7, -3, -12, -14, -15, -17, -16, -16,
            -11, -4, 0, 6, 9, 17, 25, 22, 17, 12, 2, -8, -18, -25, -27, -25, -19, -12, -4, 3,
            11, 16, 19, 20, 20, 17, 10, 1, -8, -12, -13, -16, -15, -16, -14, -8, -1, 1, 5, 11,
            21, 25, 20, 15, 10,
        };
    }

    private static byte[] wave107() {
        return new byte[] {
            0, -1, -2, -2, -2, -4, -6, -8, -9, -10, -11, -11, -12, -15, -15, -15, -16, -18, -18, -18,
            -18, -19, -20, -19, -18, -20, -21, -21, -20, -21, -22, -22, -22, -23, -24, -25, -25, -25, -25, -25,
            -25, -25, -23, -22, -22, -22, -21, -19, -18, -19, -19, -18, -16, -17, -18, -16, -14, -13, -14, -13,
            -10, -8, -8, -8, -6, -2, 0, -1, 0, 4, 6, 5, 5, 8, 10, 10, 9, 11, 14, 16,
            17, 18, 20, 23, 23, 22, 24, 27, 28, 27, 27, 29, 29, 29, 28, 28, 28, 27, 25, 24,
            25, 25, 24, 23, 24, 24, 23, 22, 22, 22, 19, 18, 17, 17, 15, 13, 12, 11, 9, 7,
            5, 4, 3, 2, 0, 0, 0, -1, -2, -3, -4, -6, -7, -8, -10, -10, -11, -12, -13, -15,
            -16, -16, -17, -18, -19, -19, -18, -19, -20, -20, -19, -19, -20, -21, -21, -21, -22, -23, -25, -24,
            -24, -25, -26, -25, -25, -25, -24, -23, -22, -21, -21, -20, -20, -19, -18, -18, -17, -17, -18, -16,
            -15, -15, -14, -13, -12, -10, -9, -8, -6, -4, -3, -1, 0, 0, 2, 6, 7, 6, 7, 10,
            12, 12, 11, 13, 16, 19, 19, 20, 22, 23, 23, 24, 25, 27, 29, 29, 28, 28, 28, 29,
            28, 27, 26, 27, 26, 24, 24, 25, 25, 23, 22, 22, 23, 22, 21, 19, 18, 17, 16, 14,
            14, 12, 10, 9, 8, 6, 4, 4, 3, 0, -1, -1, -1, -2, -4, -5, -6, -7, -9, -11,
            -11, -11, -12, -13, -14, -15, -16, -16, -17, -19, -19, -18, -19, -20, -21, -20, -20, -21, -22, -22,
            -21, -22, -23, -24, -23, -23, -24, -25, -25, -24, -24, -25, -24, -22, -22, -22, -21, -20, -20, -21,
            -19, -17, -16, -17, -17, -16, -13, -12, -13, -13, -11, -8, -8, -8, -5, -2, -1, -1, 0, 3,
            5, 4, 3, 7, 10, 10, 9, 11, 16, 18, 16, 16, 19, 23, 22, 21, 22, 25, 27, 27,
            28, 28, 28, 28, 27, 27, 27, 27, 26, 26, 26, 25, 24, 24, 24, 23, 23, 22, 21, 20,
            20, 18, 17, 16, 15, 13, 12, 11, 9, 7, 6, 5, 4, 3, 1, 1, 1, 0, -2, -3,
            -3, -4, -6, -8, -10, -11, -11, -12, -13, -14, -15, -15, -14, -16, -17, -17, -17, -17, -19, -19,
            -19, -19, -20, -21, -21, -21, -21, -23, -23, -24, -24, -24, -24, -24, -25, -24, -23, -22, -22, -21,
            -20, -20, -20, -19, -19, -19, -18, -17, -15, -16, -16, -16, -14, -12, -11, -11, -10, -7, -6, -5,
            -4, -3, 0, 1, 4, 4, 3, 5, 8, 9, 9, 10, 12, 13, 16, 17, 18, 20, 22, 22,
            23, 24, 25, 26, 28, 29, 29, 28, 28, 28, 29, 28, 27, 26, 26, 26, 27, 26, 24, 24,
            24, 24, 23, 22, 21, 20, 19, 18, 16, 16, 15, 14, 12, 10, 8, 7, 6, 5, 3, 2,
            1, 1, 0, -1, -2, -3, -4, -6, -7, -8, -9, -11, -12, -12, -13, -14, -15, -16, -16, -17,
            -18, -18, -18, -18, -18, -19, -19, -20, -20, -20, -20, -21, -22, -23, -23, -23, -24, -24, -24, -25,
            -25, -25, -23, -21, -22, -23, -22, -19, -18, -19, -19, -18, -17, -17, -17, -16, -14, -14, -14, -14,
            -11, -9, -8, -7, -5, -4, -4, -2, 0, 2, 3, 4, 5, 7, 9, 8, 9, 12, 13, 12,
            14, 18, 20, 21, 21, 22, 24, 26, 26, 26, 28, 29, 28, 28, 28, 29, 29, 28, 25, 25,
            27, 26, 24, 24, 24, 24, 23, 22, 22, 22, 22, 19, 17, 17, 16, 14, 14, 12, 10, 8,
            7, 6, 4, 3, 2, 1, 0, 0, -1, -1, -3, -5, -6, -6, -7, -9, -10, -11, -12, -14,
            -15, -16, -16, -16, -17, -18, -18, -18, -18, -18, -19, -19, -19, -19, -20, -21, -21, -22, -23, -24,
            -25, -24, -24, -24, -25, -25, -23, -23, -23, -23, -21, -20, -19, -19, -19, -18, -18, -18, -18, -17,
            -17, -16, -15, -14, -13, -12, -11, -8, -6, -4, -5, -4, -1, 0, 2, 3, 4, 6, 7, 7,
            8, 9, 11, 11, 12, 16, 18, 18, 19, 22, 24, 24, 23, 24, 28, 30, 28, 27, 28, 30,
            29, 28, 27, 27, 25, 25, 25, 25, 24, 24, 23, 23, 23, 22, 22, 21, 20, 18, 17, 15,
            14, 14, 13, 10, 8, 7, 6, 4, 3, 2, 1, 0, 0, 0, -1, -2, -4, -5, -6, -8,
            -9, -10, -11, -12, -14, -15, -16, -16, -16, -17, -18, -18, -19, -19, -18, -19, -19, -19, -19, -19,
            -21, -21, -22, -23, -24, -24, -25, -25, -25, -26, -26, -25, -24, -23, -22, -21, -21, -21, -20, -19,
            -18, -18, -17, -18, -18, -17, -16, -17, -16, -14, -12, -12, -11, -8, -6, -4, -2, -1, 0, 1,
            3, 4, 4, 5, 7, 9, 11, 12, 11, 12, 14, 16, 18, 20, 22, 23, 23, 25, 27, 28,
            29, 30, 30, 29, 28, 29, 29, 28, 28, 27, 26, 25, 26, 26, 25, 23, 23, 23, 23, 23,
            22, 21, 20, 19, 17, 16, 14, 13, 11, 9, 7, 6, 4, 4, 3, 1, 0, 0, -1, -2,
            -3, -3, -4, -6, -8, -9, -9, -11, -12, -14, -15, -16, -17, -17, -18, -18, -19, -19, -19, -19,
            -19, -19, -20, -20, -21, -21, -21, -22, -23, -23, -24, -25, -27, -27, -26, -26, -26, -25, -24, -22,
            -22, -22, -21, -19, -19, -21, -20, -17, -14, -16, -19, -17, -13, -12, -14, -15, -12, -7, -6, -8,
            -7, -2, 0, 0, 2, 4, 6, 6, 7, 8, 9, 11, 11, 12, 13, 16, 17, 19, 20, 21,
            23, 24, 24, 25, 28, 30, 31, 29, 28, 29, 30, 29, 27, 26, 26, 25, 26, 25, 23, 23,
            25, 24, 22, 21, 22, 23, 21, 18, 17, 17, 17, 15, 13, 11, 9, 7, 6, 4, 3, 2,
            1, 0, -1, -1, -1, -1, -4, -6, -5, -5, -8, -11, -11, -10, -12, -16, -17, -16, -16, -17,
            -19, -19, -18, -18, -18, -19, -19, -19, -19, -19, -20, -21, -21, -21, -23, -24, -24, -24, -25, -26,
            -27, -25, -22, -22, -23, -23, -21, -19, -19, -21, -19, -17, -16, -16, -17, -16, -14, -13, -14, -14,
            -12, -11, -9, -8, -7, -5, -2, -1, 0, 2, 4, 6, 6, 6, 8, 11, 12, 11, 12, 15,
            18, 18, 18, 20, 23, 23, 23, 23, 26, 28, 30, 30, 29, 29, 30, 30, 29, 28, 27, 27,
            27, 27, 26, 26, 25, 24, 23, 23, 23, 22, 21, 21, 19, 17, 17, 16, 15, 13, 11, 10,
            8, 6, 5, 5, 4, 1, 0, 0, 0, -2, -4, -4, -5, -7, -8, -9, -10, -11, -12, -13,
            -14, -14, -15, -16, -17, -18, -19, -18, -18, -19, -19, -19, -19, -21, -22, -21, -21, -22, -23, -24,
            -24, -24, -24, -25, -25, -25, -25, -23, -22, -23, -22, -21, -21, -21, -20, -19, -18, -19, -18, -17,
            -16, -15, -15, -14, -12, -11, -10, -9, -7, -6, -3, -2, -1, -1, 1, 4, 6, 5, 5, 8,
            11, 11, 12, 14, 15, 16, 18, 21, 22, 22, 22, 24, 26, 26, 26, 28, 30, 29, 28, 28,
            29, 29, 28, 28, 27, 26, 26, 26, 27, 25, 24, 23, 23, 23, 22, 21, 20, 18, 17, 17,
            16, 14, 12, 12, 10, 8, 6, 5, 5, 3, 1, 0, 0, -1, -2, -3, -4, -6, -8, -8,
            -9, -10, -12, -12, -13, -14, -16, -16, -16, -17, -18, -18, -18, -19, -19, -19, -19, -20, -21, -21,
            -21, -22, -23, -23, -23, -24, -26, -26, -25, -25, -26, -25, -23, -21, -22, -22, -21, -19, -19, -20,
            -20, -19, -18, -17, -18, -18, -16, -13, -13, -13, -11, -9, -8, -8, -6, -2, 0, 0, 0, 3,
            7, 6, 3, 5, 9, 10, 11, 12, 13, 15, 18, 19, 21, 22, 23, 24, 26, 26, 26, 29,
            31, 30, 29, 29, 29, 29, 28, 27, 27, 27, 26, 25, 26, 27, 26, 25, 25, 24, 23, 23,
            22, 19, 18, 18, 17, 15, 13, 12, 11, 8, 5, 4, 5, 5, 3, 1, 0, 0, 0, -1,
            -3, -5, -6, -7, -9, -11, -12, -12, -13, -14, -16, -17, -16, -16, -18, -19, -18, -18, -19, -18,
            -18, -18, -19, -21, -21, -21, -22, -23, -24, -24, -25, -25, -25, -25, -26, -25, -23, -22, -23, -22,
            -19, -17, -18, -20, -18, -16, -16, -19, -19, -16, -14, -15, -16, -13, -10, -9, -11, -9, -4, -2,
            -3, -2, 1, 4, 4, 4, 6, 8, 8, 8, 9, 11, 12, 13, 14, 18, 20, 21, 21, 22,
            25, 26, 26, 27, 29, 31, 30, 28, 29, 30, 29, 27, 26, 27, 27, 25, 24, 26, 27, 25,
            23, 23, 24, 23, 21, 20, 21, 19, 17, 16, 15, 14, 12, 9, 8, 7, 5, 4, 3, 1,
            0, 0, 0, -1, -3, -4, -4, -5, -7, -9, -9, -10, -12, -13, -14, -14, -16, -17, -18, -18,
            -19, -19, -20, -19, -19, -19, -20, -21, -21, -21, -21, -22, -23, -23, -24, -25, -26, -26, -26, -26,
            -25, -23, -23, -23, -23, -21, -19, -20, -21, -20, -17, -16, -18, -19, -16, -13, -15, -16, -13, -10,
            -9, -9, -9, -6, -2, -1, -2, -1, 2, 4, 4, 3, 6, 10, 11, 11, 11, 13, 17, 17,
            17, 19, 23, 24, 22, 23, 27, 28, 28, 28, 29, 29, 29, 28, 29, 29, 28, 27, 27, 28,
            27, 25, 25, 25, 24, 23, 23, 23, 23, 21, 19, 19, 18, 16, 14, 13, 12, 11, 9, 7,
            6, 5, 4, 2, 0, 0, 0, -1, -3, -5, -6, -6, -8, -10, -11, -11, -12, -14, -15, -15,
            -16, -16, -18, -19, -19, -18, -19, -20, -21, -21, -20, -21, -23, -23, -22, -21, -23, -25, -25, -24,
            -25, -27, -27, -26, -24, -23, -23, -23, -22, -21, -21, -20, -19, -19, -19, -18, -18, -17, -15, -14,
            -15, -14, -11, -10, -11, -10, -7, -5, -4, -4, -1, 1, 3, 2, 4, 7, 8, 7, 9, 12,
            13, 13, 13, 16, 19, 20, 20, 21, 23, 24, 24, 26, 28, 28, 29, 30, 29, 29, 30, 30,
            28, 28, 28, 27, 27, 26, 26, 26, 25, 23, 23, 24, 22, 20, 20, 20, 18, 17, 16, 16,
            14, 11, 10, 9, 8, 6, 4, 4, 2, 0, 0, -1, -2, -4, -5, -6, -7, -9, -9, -10,
            -11, -13, -13, -13, -14, -16, -17, -17, -17, -19, -19, -19, -19, -20, -21, -21, -21, -21, -22, -22,
            -22, -23, -23, -24, -24, -24, -24, -25, -25, -24, -22, -22, -23, -23, -21, -19, -21, -21, -18, -15,
            -16, -19, -18, -14, -13, -15, -15, -10, -7, -9, -11, -8, -3, -3, -5, -3, 2, 4, 3, 3,
            5, 9, 9, 7, 8, 12, 15, 15, 16, 19, 21, 22, 22, 23, 24, 25, 26, 27, 29, 30,
            30, 28, 29, 29, 29, 28, 27, 27, 27, 26, 25, 26, 27, 25, 24, 25, 24, 22, 21, 20,
            19, 18, 16, 16, 15, 14, 11, 9, 8, 7, 5, 4, 4, 2, 1, 1, 0, -2, -3, -4,
            -5, -7, -10, -11, -10, -11, -14, -15, -14, -14, -16, -18, -18, -17, -18, -20, -19, -18, -18, -20,
            -22, -21, -21, -22, -23, -24, -24, -24, -25, -26, -26, -25, -25, -25, -25, -24, -23, -22, -21, -20,
            -20, -19, -19, -19, -19, -18, -16, -15, -17, -17, -14, -11, -12, -13, -9, -5, -4, -6, -5, -1,
            2, 2, 1, 4, 7, 7, 7, 8, 10, 11, 12, 14, 16, 17, 19, 21, 22, 22, 23, 25,
            26, 27, 28, 29, 29, 29, 29, 29, 29, 28, 28, 27, 27, 27, 27, 26, 24, 24, 25, 25,
            23, 22, 22, 22, 20, 17, 17, 17, 16, 14, 11, 11, 9, 8, 6, 4, 3, 2, 1, 1,
            0, -1, -3, -3, -5, -7, -8, -8, -9, -11, -12, -12, -13, -15, -16, -16, -16, -18, -19, -19,
            -18, -19, -20, -21, -20, -20, -21, -22, -22, -22, -23, -23, -24, -24, -24, -25, -27, -27, -25, -23,
            -23, -24, -23, -21, -21, -20, -19, -18, -18, -18, -18, -17, -15, -14, -15, -15, -12, -11, -11, -10,
            -8, -6, -4, -3, -2, -1, 1, 3, 4, 6, 7, 7, 9, 11, 13, 13, 13, 15, 18, 20,
            21, 21, 22, 23, 24, 25, 27, 28, 29, 29, 29, 28, 29, 29, 29, 28, 28, 27, 26, 26,
            26, 26, 25, 23, 22, 23, 23, 21, 19, 19, 18, 17, 15, 14, 14, 12, 11, 8, 7, 6,
            5, 4, 2, 0, 0, -1, -2, -3, -4, -6, -8, -9, -9, -9, -11, -12, -13, -14, -15, -16,
            -17, -18, -18, -19, -19, -20, -20, -21, -21, -21, -21, -22, -22, -22, -22, -23, -24, -24, -24, -24,
            -25, -26, -26, -25, -24, -23, -23, -23, -22, -21, -21, -20, -19, -18, -18, -17, -16, -15, -15, -16,
            -13, -10, -10, -12, -10, -6, -4, -6, -4, -1, 0, 1, 2, 5, 7, 6, 6, 9, 12, 12,
            11, 14, 18, 19, 19, 20, 23, 24, 23, 24, 26, 28, 28, 28, 29, 29, 28, 28, 28, 28,
            27, 26, 25, 25, 25, 26, 25, 24, 24, 24, 23, 21, 20, 20, 19, 17, 15, 15, 15, 13,
            10, 9, 8, 5, 3, 3, 3, 1, 0, 0, 0, -2, -5, -5, -5, -7, -10, -11, -11, -12,
            -14, -15, -15, -16, -18, -19, -18, -19, -20, -21, -20, -20, -21, -21, -21, -21, -23, -23, -23, -24,
            -25, -26, -25, -26, -27, -27, -27, -26, -24, -23, -24, -24, -23, -21, -19, -20, -20, -19, -19, -18,
            -17, -15, -15, -17, -17, -13, -10, -10, -12, -9, -4, -2, -4, -3, 0, 3, 3, 3, 4, 7,
            8, 9, 11, 13, 13, 13, 16, 20, 21, 21, 20, 22, 24, 26, 27, 28, 29, 30, 30, 29,
            29, 29, 29, 29, 27, 26, 27, 28, 27, 26, 25, 24, 23, 24, 24, 23, 21, 20, 20, 19,
            18, 16, 15, 14, 11, 9, 8, 7, 5, 4, 3, 2, 0, 0, 0, 0, -3, -5, -7, -8,
            -9, -11, -11, -12, -14, -15, -16, -16, -17, -19, -19, -18, -19, -19, -20, -19, -19, -20, -21, -21,
            -21, -22, -23, -24, -24, -25, -26, -26, -26, -25, -26, -26, -25, -23, -22, -21, -21, -21, -20, -18,
            -17, -17, -17, -18, -17, -15, -15, -16, -16, -13, -10, -9, -10, -9, -6, -3, -3, -3, 1, 4,
            4, 4, 6, 8, 7, 7, 9, 12, 13, 13, 14, 17, 20, 20, 21, 23, 24, 24, 27, 29,
            29, 29, 30, 30, 30, 30, 29, 28, 28, 27, 25, 25, 25, 25, 25, 25, 24, 24, 24, 24,
            22, 21, 21, 19, 18, 16, 16, 15, 12, 9, 8, 7, 5, 3, 3, 2, 1, 0, 0, -1,
            -2, -3, -4, -6, -8, -9, -10, -11, -13, -15, -15, -14, -16, -18, -19, -18, -19, -20, -20, -19,
            -18, -19, -20, -20, -21, -22, -22, -22, -23, -25, -26, -25, -25, -27, -28, -27, -25, -24, -24, -23,
            -21, -19, -20, -21, -19, -18, -17, -17, -18, -17, -14, -13, -16, -16, -13, -10, -10, -10, -7, -3,
            -2, -4, -3, 1, 5, 4, 3, 7, 11, 10, 7, 8, 14, 17, 14, 13, 18, 23, 22, 21,
            22, 24, 26, 27, 28, 29, 30, 30, 30, 30, 30, 29, 28, 28, 28, 27, 26, 26, 26, 25,
            25, 23, 23, 23, 23, 22, 20, 19, 19, 17, 16, 15, 15, 12, 9, 8, 8, 6, 3, 1,
            1, 1, 0, -2, -2, -2, -4, -7, -8, -9, -10, -10, -11, -13, -15, -16, -15, -16, -18, -19,
            -18, -18, -20, -21, -20, -19, -21, -22, -22, -21, -22, -24, -24, -24, -24, -26, -27, -26, -25, -26,
            -26, -25, -24, -23, -22, -21, -21, -21, -20, -18, -18, -18, -18, -16, -15, -15, -15, -14, -11, -10,
            -10, -9, -7, -5, -4, -3, -1, 1, 3, 3, 3, 6, 8, 9, 8, 10, 12, 14, 15, 16,
            18, 22, 22, 21, 22, 25, 26, 27, 28, 29, 30, 29, 29, 30, 30, 29, 27, 27, 28, 27,
            26, 26, 26, 25, 24, 25, 25, 24, 23, 22, 21, 19, 18, 17, 16, 15, 13, 11, 10, 8,
            7, 5, 4, 2, 1, 1, 0, -1, -2, -3, -4, -6, -7, -8, -9, -11, -12, -13, -14, -15,
            -16, -17, -18, -19, -19, -19, -19, -21, -20, -20, -20, -22, -22, -21, -22, -23, -24, -24, -24, -25,
            -27, -27, -27, -27, -27, -25, -24, -24, -24, -22, -21, -21, -22, -19, -17, -17, -19, -18, -16, -15,
            -15, -16, -14, -11, -11, -12, -11, -7, -3, -2, -2, -1, 2, 5, 4, 3, 6, 9, 10, 9,
            11, 15, 16, 15, 16, 19, 23, 22, 21, 23, 26, 27, 27, 28, 30, 30, 30, 28, 28, 29,
            29, 28, 27, 27, 26, 26, 26, 26, 25, 24, 23, 23, 23, 22, 21, 20, 19, 18, 16, 15,
            14, 12, 10, 8, 6, 6, 5, 3, 2, 1, 0, 0, -2, -2, -3, -5, -7, -9, -10, -10,
            -12, -14, -15, -16, -16, -17, -18, -19, -19, -20, -20, -21, -20, -20, -21, -22, -22, -23, -23, -24,
            -24, -25, -25, -26, -27, -28, -27, -27, -27, -26, -25, -25, -23, -22, -22, -22, -21, -20, -19, -18,
            -18, -18, -17, -16, -16, -16, -14, -12, -11, -10, -8, -6, -6, -5, -3, 1, 4, 3, 2, 4,
            8, 9, 7, 7, 13, 16, 14, 13, 17, 22, 22, 20, 21, 23, 25, 27, 27, 28, 29, 29,
            29, 28, 29, 29, 28, 27, 27, 27, 27, 27, 25, 25, 25, 24, 23, 23, 23, 22, 20, 18,
            17, 17, 17, 16, 14, 12, 9, 8, 8, 6, 3, 3, 3, 1, 0, -1, -2, -3, -5, -7,
            -8, -8, -9, -11, -12, -13, -15, -15, -15, -16, -18, -18, -19, -20, -21, -21, -19, -19, -21, -23,
            -22, -22, -23, -25, -25, -24, -25, -27, -28, -27, -25, -26, -27, -25, -23, -23, -24, -24, -22, -21,
            -21, -21, -20, -18, -18, -18, -17, -14, -14, -16, -14, -11, -9, -10, -9, -5, -3, -3, -2, 0,
            3, 4, 3, 4, 8, 11, 10, 10, 12, 15, 15, 17, 19, 21, 21, 22, 22, 23, 27, 28,
            28, 29, 30, 30, 29, 29, 29, 30, 30, 28, 27, 28, 28, 27, 26, 25, 24, 24, 24, 23,
            23, 22, 21, 19, 19, 18, 16, 16, 14, 12, 10, 9, 8, 6, 4, 3, 2, 0, 0, -1,
            -2, -4, -6, -6, -7, -9, -10, -10, -10, -12, -14, -15, -15, -16, -18, -19, -19, -19, -20, -21,
            -21, -21, -21, -22, -22, -22, -22, -23, -24, -25, -25, -25, -25, -26, -27, -27, -26, -24, -25, -25,
            -23, -21, -21, -21, -21, -19, -18, -18, -19, -18, -16, -13, -13, -14, -13, -11, -10, -11, -9, -6,
            -4, -2, -1, 0, 3, 5, 6, 6, 7, 8, 10, 12, 14, 15, 15, 17, 19, 21, 21, 22,
            23, 23, 24, 27, 28, 28, 29, 30, 30, 30, 29, 30, 30, 29, 27, 26, 27, 26, 26, 26,
            25, 24, 23, 23, 23, 22, 21, 19, 19, 18, 17, 15, 14, 12, 10, 8, 6, 5, 5, 3,
            0, -1, -2, -2, -2, -4, -6, -8,
        };
    }

    private static byte[] wave108() {
        return new byte[] {
            0, -2, -2, -6, -9, -11, -13, -15, -16, -18, -18, -20, -19, -21, -20, -22, -22, -25, -25, -25,
            -25, -23, -22, -21, -18, -19, -16, -18, -14, -14, -10, -8, -6, -1, 0, 6, 5, 10, 9, 14,
            17, 20, 23, 24, 28, 27, 29, 27, 27, 25, 25, 23, 24, 22, 22, 19, 17, 15, 12, 9,
            5, 3, 0, 0, -2, -4, -7, -10, -11, -14, -16, -17, -19, -18, -20, -19, -21, -21, -22, -25,
            -24, -26, -25, -24, -22, -21, -20, -18, -17, -18, -15, -14, -12, -9, -6, -3, 0, 2, 7, 7,
            12, 11, 16, 19, 22, 23, 25, 29, 27, 28, 28, 26, 26, 24, 24, 22, 23, 20, 18, 16,
            13, 10, 8, 4, 3, -1, -1, -4, -6, -9, -11, -12, -15, -16, -17, -19, -19, -21, -21, -22,
            -21, -24, -23, -25, -25, -25, -24, -22, -21, -20, -19, -17, -17, -13, -14, -11, -8, -5, -1, 0,
            5, 3, 10, 9, 16, 16, 19, 22, 22, 27, 28, 28, 27, 27, 25, 26, 24, 24, 22, 20,
            19, 16, 14, 12, 9, 5, 4, 1, 1, -2, -3, -6, -10, -11, -13, -16, -14, -17, -17, -19,
            -19, -20, -21, -22, -24, -24, -24, -25, -23, -22, -20, -20, -19, -18, -15, -17, -14, -11, -10, -6,
            -4, 0, 4, 3, 8, 9, 12, 16, 18, 22, 23, 25, 28, 29, 28, 29, 27, 26, 26, 24,
            24, 22, 21, 19, 16, 15, 12, 8, 5, 3, 0, 0, -2, -5, -8, -9, -12, -13, -16, -16,
            -18, -18, -18, -19, -20, -20, -23, -23, -24, -24, -26, -23, -22, -22, -18, -19, -17, -17, -14, -14,
            -11, -8, -5, -4, 0, 3, 5, 9, 9, 13, 14, 20, 21, 24, 25, 28, 28, 28, 29, 25,
            27, 23, 24, 23, 22, 21, 17, 16, 13, 10, 7, 4, 2, 0, -1, -3, -6, -8, -11, -12,
            -15, -16, -17, -18, -18, -19, -19, -20, -22, -23, -25, -24, -26, -23, -23, -21, -19, -19, -18, -18,
            -17, -15, -13, -11, -6, -5, -1, 2, 4, 7, 8, 11, 12, 18, 19, 24, 23, 28, 28, 28,
            29, 27, 25, 25, 24, 23, 23, 21, 20, 17, 14, 12, 8, 5, 3, 1, 0, -1, -4, -6,
            -10, -11, -14, -16, -17, -18, -19, -18, -19, -19, -21, -22, -24, -25, -25, -26, -24, -22, -21, -20,
            -18, -17, -18, -16, -16, -12, -11, -6, -2, 0, 3, 4, 7, 11, 11, 14, 18, 22, 23, 27,
            29, 29, 28, 28, 28, 26, 26, 25, 23, 23, 22, 20, 17, 14, 11, 7, 4, 3, 0, -1,
            -3, -4, -8, -10, -13, -15, -17, -18, -19, -19, -19, -20, -21, -21, -23, -24, -27, -26, -26, -24,
            -22, -21, -19, -20, -14, -19, -13, -14, -12, -6, -7, 0, 2, 6, 7, 9, 11, 13, 17, 20,
            23, 24, 28, 30, 28, 30, 27, 25, 26, 23, 25, 22, 22, 21, 17, 17, 13, 9, 5, 3,
            1, -1, -1, -4, -5, -8, -11, -12, -17, -16, -19, -18, -19, -19, -19, -21, -21, -23, -24, -25,
            -27, -22, -24, -21, -20, -19, -16, -17, -14, -14, -12, -9, -7, -2, 0, 4, 5, 8, 12, 12,
            18, 18, 23, 23, 26, 30, 29, 30, 29, 27, 27, 26, 25, 23, 23, 21, 19, 16, 15, 11,
            8, 5, 3, 0, 0, -4, -5, -9, -10, -12, -14, -15, -17, -19, -18, -19, -20, -22, -21, -24,
            -24, -25, -25, -25, -22, -22, -21, -20, -19, -18, -16, -15, -12, -10, -7, -3, -1, 1, 6, 5,
            11, 12, 15, 18, 22, 22, 26, 26, 30, 28, 29, 28, 27, 26, 27, 23, 23, 21, 19, 17,
            16, 12, 10, 5, 5, 1, 0, -2, -4, -8, -9, -12, -13, -16, -16, -18, -18, -19, -19, -22,
            -21, -24, -23, -26, -25, -26, -23, -22, -21, -19, -20, -18, -18, -16, -13, -11, -8, -6, 0, 0,
            7, 3, 9, 11, 13, 18, 21, 23, 26, 26, 31, 29, 29, 28, 26, 26, 26, 25, 24, 23,
            21, 18, 17, 13, 10, 5, 5, 2, 0, -1, -3, -6, -9, -12, -13, -16, -16, -18, -18, -19,
            -18, -20, -22, -22, -24, -25, -25, -26, -23, -23, -19, -18, -18, -16, -19, -14, -16, -10, -11, -4,
            -3, 1, 4, 6, 8, 9, 12, 14, 20, 21, 25, 26, 29, 30, 29, 29, 26, 26, 24, 26,
            23, 24, 21, 20, 17, 15, 11, 8, 4, 3, 0, 0, -3, -4, -8, -10, -12, -14, -16, -18,
            -19, -20, -19, -20, -21, -21, -23, -24, -26, -26, -25, -23, -23, -19, -21, -17, -18, -16, -15, -13,
            -9, -9, -2, -2, 2, 3, 7, 11, 11, 17, 17, 23, 22, 27, 27, 29, 28, 29, 27, 27,
            26, 25, 24, 23, 23, 19, 18, 14, 12, 9, 6, 4, 0, 0, -3, -6, -8, -11, -12, -15,
            -16, -18, -19, -19, -21, -21, -23, -22, -23, -25, -25, -27, -24, -23, -22, -21, -19, -19, -18, -15,
            -16, -11, -11, -7, -4, -1, 2, 4, 7, 9, 13, 13, 19, 20, 23, 24, 28, 29, 29, 30,
            28, 28, 26, 26, 24, 23, 22, 20, 18, 16, 13, 9, 7, 4, 2, -1, -2, -5, -7, -10,
            -11, -13, -14, -17, -17, -20, -19, -21, -21, -22, -23, -23, -24, -24, -25, -22, -23, -20, -21, -18,
            -17, -17, -13, -14, -7, -11, -3, -5, 2, 3, 6, 9, 8, 15, 16, 21, 22, 24, 26, 29,
            29, 29, 29, 27, 27, 25, 26, 24, 24, 21, 19, 16, 15, 11, 8, 5, 3, 1, 0, -3,
            -5, -10, -10, -14, -14, -16, -18, -19, -19, -19, -22, -21, -23, -24, -25, -26, -25, -25, -23, -21,
            -20, -19, -19, -16, -17, -13, -12, -9, -5, -5, 2, 1, 7, 7, 10, 12, 16, 19, 22, 23,
            26, 28, 29, 29, 29, 27, 26, 27, 24, 25, 23, 22, 19, 17, 16, 11, 9, 5, 3, 1,
            0, -3, -5, -8, -9, -13, -13, -17, -16, -19, -18, -20, -20, -21, -22, -23, -24, -24, -27, -24,
            -23, -23, -21, -19, -18, -18, -15, -16, -12, -11, -8, -4, -2, 1, 4, 7, 9, 13, 13, 18,
            21, 22, 24, 27, 29, 29, 29, 28, 27, 26, 26, 24, 22, 22, 19, 18, 15, 13, 10, 7,
            5, 2, 0, -2, -5, -8, -9, -11, -13, -15, -17, -19, -20, -21, -21, -22, -22, -23, -24, -24,
            -25, -26, -24, -23, -22, -21, -19, -18, -16, -16, -13, -10, -10, -4, -4, 0, 3, 7, 6, 12,
            11, 18, 19, 23, 23, 26, 28, 29, 28, 28, 27, 25, 25, 24, 24, 23, 20, 19, 14, 15,
            10, 7, 3, 2, 0, -1, -5, -6, -10, -11, -15, -15, -18, -18, -20, -20, -21, -21, -23, -23,
            -25, -25, -27, -27, -24, -24, -23, -19, -20, -19, -17, -16, -17, -10, -12, -4, -4, 1, 3, 5,
            8, 11, 12, 16, 21, 20, 24, 27, 29, 29, 29, 29, 27, 27, 27, 25, 23, 24, 20, 20,
            17, 15, 11, 7, 5, 3, 0, 0, -3, -7, -9, -11, -14, -16, -18, -19, -19, -20, -19, -22,
            -21, -24, -24, -27, -26, -26, -25, -22, -22, -20, -17, -18, -17, -15, -16, -10, -10, -5, -4, 1,
            3, 7, 7, 9, 13, 14, 20, 22, 24, 27, 29, 30, 30, 28, 28, 25, 25, 25, 24, 24,
            22, 20, 17, 16, 12, 8, 5, 3, 0, 0, -2, -4, -8, -10, -13, -15, -17, -19, -19, -20,
            -19, -20, -21, -22, -24, -26, -26, -28, -25, -24, -20, -21, -19, -17, -19, -13, -16, -13, -11, -7,
            -2, -2, 5, 3, 11, 7, 15, 13, 19, 22, 23, 26, 28, 30, 30, 30, 28, 28, 26, 25,
            24, 23, 23, 20, 19, 15, 14, 8, 7, 2, 1, 0, -2, -4, -8, -10, -11, -15, -15, -19,
            -18, -21, -20, -21, -22, -23, -24, -24, -27, -25, -26, -24, -22, -21, -20, -18, -18, -15, -15, -11,
            -10, -7, -4, -1, 3, 3, 8, 8, 12, 15, 19, 22, 23, 26, 28, 29, 29, 29, 27, 28,
            26, 26, 24, 24, 22, 21, 17, 16, 13, 9, 6, 3, 1, 0, -2, -4, -7, -10, -12, -14,
            -16, -18, -19, -20, -20, -21, -22, -22, -24, -24, -27, -27, -26, -24, -24, -21, -22, -17, -19, -16,
            -15, -14, -11, -10, -3, -2, 3, 3, 6, 9, 12, 16, 16, 23, 21, 26, 27, 30, 29, 28,
            29, 27, 26, 26, 25, 23, 23, 21, 19, 16, 14, 9, 6, 5, 1, 0, -2, -4, -8, -10,
            -12, -15, -16, -19, -20, -21, -20, -21, -23, -23, -25, -25, -28, -27, -27, -25, -23, -22, -21, -19,
            -18, -17, -16, -14, -11, -8, -6, -2, 4, 2, 9, 6, 14, 14, 18, 22, 21, 25, 27, 29,
            28, 29, 28, 26, 27, 25, 25, 23, 22, 20, 17, 16, 14, 8, 7, 3, 3, 0, -2, -5,
            -8, -10, -12, -15, -16, -18, -19, -21, -19, -22, -22, -24, -24, -25, -28, -26, -27, -23, -24, -21,
            -21, -20, -18, -16, -14, -14, -10, -8, -3, -2, 3, 3, 8, 10, 13, 15, 19, 21, 22, 27,
            28, 30, 29, 29, 29, 27, 28, 25, 24, 23, 22, 20, 19, 16, 14, 9, 7, 4, 1, 0,
            -2, -6, -7, -10, -11, -15, -15, -19, -19, -21, -21, -21, -22, -22, -24, -25, -25, -28, -26, -25,
            -23, -21, -21, -18, -19, -15, -14, -13, -10, -9, -3, -1, 3, 6, 7, 10, 14, 15, 19, 21,
            23, 25, 28, 29, 30, 29, 29, 27, 26, 26, 25, 23, 23, 20, 19, 16, 14, 9, 6, 4,
            0, -2, -2, -6, -9, -11, -13, -15,
        };
    }

    private static byte[] wave109() {
        return new byte[] {
            0, -4, -11, -16, -19, -20, -22, -25, -25, -21, -19, -15, -9, -2, 6, 9, 18, 23, 28, 28,
            25, 23, 18, 12, 4, 0, -6, -11, -17, -19, -20, -23, -26, -24, -20, -18, -15, -9, 0, 7,
            11, 20, 25, 28, 27, 24, 23, 17, 10, 3, -1, -8, -12, -17, -20, -22, -24, -25, -24, -21,
            -17, -14, -8, -1, 5, 14, 21, 26, 28, 26, 24, 20, 15, 9, 3, -2, -9, -13, -16, -19,
            -21, -24, -25, -22, -19, -16, -12, -5, 3, 9, 15, 22, 27, 28, 26, 24, 21, 15, 8, 2,
            -2, -9, -14, -18, -19, -20, -23, -26, -23, -19, -17, -13, -5, 2, 9, 14, 22, 28, 29, 27,
            24, 21, 15, 7, 1, -3, -9, -16, -18, -19, -21, -25, -25, -21, -19, -17, -12, -5, 4, 9,
            17, 24, 28, 28, 25, 23, 20, 13, 5, 0, -4, -11, -16, -19, -20, -22, -25, -25, -21, -18,
            -16, -12, -2, 4, 11, 17, 24, 30, 29, 26, 23, 20, 13, 4, -1, -5, -11, -17, -20, -20,
            -23, -27, -25, -20, -16, -13, -7, 0, 6, 11, 19, 25, 29, 26, 23, 22, 17, 11, 3, -1,
            -5, -12, -16, -19, -20, -22, -25, -23, -20, -17, -14, -8, 1, 7, 13, 22, 28, 30, 27, 25,
            22, 16, 10, 3, -1, -9, -14, -17, -19, -22, -24, -25, -22, -20, -16, -12, -5, 2, 9, 16,
            22, 27, 29, 27, 24, 21, 16, 8, 1, -3, -9, -15, -19, -19, -22, -25, -26, -21, -20, -17,
            -11, -1, 7, 10, 19, 26, 31, 28, 26, 25, 20, 13, 5, 0, -5, -12, -16, -19, -19, -23,
            -25, -23, -19, -17, -16, -10, 0, 6, 11, 21, 26, 30, 27, 25, 24, 19, 12, 4, 0, -6,
            -12, -18, -20, -21, -24, -27, -23, -21, -18, -15, -8, 0, 8, 15, 23, 27, 29, 28, 25, 23,
            17, 10, 2, -3, -10, -15, -19, -21, -23, -25, -26, -23, -19, -15, -11, -4, 4, 10, 18, 23,
            29, 30, 27, 24, 20, 15, 8, 1, -5, -11, -15, -19, -21, -23, -25, -24, -20, -17, -14, -11,
            -5, 4, 9, 20, 24, 30, 28, 25, 24, 20, 14, 5, 0, -5, -12, -16, -20, -22, -24, -26,
            -24, -20, -17, -13, -6, 2, 7, 13, 21, 27, 29, 27, 24, 22, 17, 10, 3, -1, -8, -13,
            -16, -19, -21, -24, -27, -23, -19, -16, -12, -6, 2, 8, 14, 21, 27, 29, 27, 25, 21, 15,
            9, 2, -3, -10, -14, -19, -21, -23, -24, -26, -23, -19, -16, -10, -5, 3, 10, 19, 23, 28,
            28, 25, 24, 20, 15, 6, 0, -6, -11, -17, -20, -21, -24, -27, -24, -21, -19, -17, -11, -1,
            5, 12, 21, 27, 29, 28, 27, 24, 19, 11, 4, 0, -9, -14, -19, -20, -22, -25, -26, -22,
            -19, -17, -12, -5, 3, 7, 13, 22, 29, 30, 26, 25, 23, 17, 8, 2, -2, -9, -15, -19,
            -19, -22, -26, -27, -20, -18, -14, -11, -2, 3, 7, 17, 23, 30, 30, 26, 24, 21, 15, 8,
            1, -4, -10, -15, -19, -21, -24, -27, -25, -21, -19, -15, -9, 0, 6, 13, 21, 27, 29, 27,
            26, 24, 18, 11, 4, 0, -7, -13, -19, -20, -22, -25, -27, -24, -22, -18, -14, -6, 3, 8,
            16, 21, 28, 29, 27, 25, 23, 16, 8, 2, -3, -10, -16, -20, -21, -23, -27, -27, -23, -19,
            -17, -11, -5, 2, 11, 18, 24, 29, 29, 27, 23, 19, 15, 6, 0, -7, -12, -16, -21, -22,
            -25, -27, -23, -21, -18, -15, -8, 1, 9, 14, 21, 28, 29, 27, 25, 23, 18, 10, 3, -2,
            -9, -15, -19, -21, -23, -26, -27, -24, -19, -15, -11, -3, 5, 10, 18, 23, 29, 30, 26, 24,
            21, 15, 6, 0, -4, -11, -16, -19, -20, -22, -25,
        };
    }

    private static byte[] wave110() {
        return new byte[] {
            0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, -1, -1, 0, 0, 0, -1,
            -1, -1, -1, 0, 0, 0, -1, -2, -1, 0, -1, -1, -2, -1, -1, -1, 0, -1, -3, -3,
            -2, 0, 0, 0, -1, -1, -1, -2, 0, 1, 0, -3, -3, -1, 0, 0, -1, 0, 0, 0,
            0, -1, 0, -2, -3, 0, 2, 0, -1, -2, 0, -2, -5, -4, -3, -4, -5, -5, -2, -3,
            -5, -3, 0, 0, -2, -5, -3, -5, -8, -4, 2, 4, 2, -1, -1, 0, -2, -1, -1, -2,
            -3, -4, -3, -1, -2, -2, 0, 4, 5, 0, -2, -3, -7, -5, -1, 2, 4, 2, 1, 2,
            0, 1, 3, 2, 3, 2, 2, 5, 5, 3, 1, 2, 7, 10, 8, 4, 2, 2, 7, 12,
            14, 12, 10, 8, 7, 7, 6, 5, 7, 11, 10, 6, 2, 1, 3, 3, 2, 3, 0, -3,
            -4, -6, -3, -1, -1, -1, 1, -4, -5, -4, -5, -1, -2, 0, 1, 5, 5, 0, -1, 2,
            0, 5, 3, -2, -8, -11, -3, 4, 2, 5, 10, 7, 3, -2, -6, -7, -6, -2, -3, -4,
            -1, -2, -3, 0, -2, -6, -10, -13, -13, -14, -15, -16, -13, -10, -8, -9, -11, -13, -14, -15,
            -15, -14, -10, -8, -7, -9, -13, -14, -11, -7, -5, -8, -8, -8, -8, -5, -4, -1, 1, 2,
            1, 0, -3, -4, 0, 2, 4, 5, 5, 7, 7, 9, 6, 8, 9, 7, 11, 14, 10, 13,
            13, 13, 20, 14, 12, 12, 8, 6, 4, 4, 8, 11, 13, 15, 12, 13, 18, 16, 16, 12,
            7, 10, 14, 18, 19, 19, 18, 16, 15, 16, 12, 8, 11, 8, 13, 18, 21, 18, 19, 22,
            20, 23, 16, 16, 17, 15, 21, 23, 20, 11, 17, 13, 9, 13, 7, 6, 11, 9, 9, 11,
            13, 12, 12, 11, 11, 6, 1, 2, 1, 1, 4, 5, 6, 8, 6, 8, 0, -4, 1, 8,
            9, 0, -5, -1, 9, 10, 6, -1, 0, 7, 8, 3, 0, -1, 3, 2, 1, 6, 3, 0,
            1, 0, -3, -2, -3, 0, -8, -8, -2, -2, 0, -1, -7, -7, -7, -13, -16, -16, -14, -7,
            -3, 0, -4, -15, -14, -8, -1, 5, 0, -6, -4, -3, -2, -6, -8, -6, -7, -6, -5, -10,
            -10, -7, -10, -13, -13, -10, -5, -3, -4, -8, -12, -8, -4, -4, -9, -12, -11, -10, -14, -19,
            -23, -24, -23, -23, -22, -20, -18, -16, -15, -14, -14, -17, -20, -18, -16, -17, -15, -16, -15, -12,
            -14, -15, -11, -12, -10, -11, -15, -13, -10, -11, -8, -7, -10, -6, -9, -9, -8, -17, -14, -8,
            -11, -9, -10, -11, -9, -14, -10, -7, -13, -11, -10, -6, -3, -11, -13, -12, -11, -7, -11, -7,
            -2, -5, -1, -2, -5, 0, -9, -11, -6, -12, -10, -13, -14, -9, -9, -8, -7, -10, -9, -6,
            -5, 3, -3, -1, 5, -2, -4, -6, -7, -3, -7, -3, 0, 0, 7, 5, 5, 8, 3, 13,
            21, 15, 13, 6, 8, 16, 12, 6, 7, 11, 19, 11, 4, 8, 12, 20, 19, 16, 16, 10,
            13, 13, 11, 13, 10, 13, 19, 18, 18, 20, 19, 18, 15, 14, 11, 9, 13, 21, 25, 25,
            21, 22, 26, 21, 16, 10, 7, 10, 10, 11, 14, 17, 20, 10, 10, 7, 2, 8, 2, -3,
            -6, -9, 0, 1, 1, 3, -8, -11, -8, -9, -3, -10, -9, -1, -5, 3, 8, 8, 10, 0,
            -1, 2, 0, 8, 2, -5, 3, 3, 4, 2, -8, 1, 2, 0, 1, -11, -7, 3, 0, 8,
            9, 6, 0, -15, -10, -1, -1, 1, -9, -13, -4, -1, 2, -5, -9, -5, -14, -5, 2, -2,
            3, 4, 5, 10, 13, 19, 12, 3, 8, 0, -1, 5, 5, 10, 7, 8, 10, -5, -2, 4,
            0, 2, 2, 7, 8, 0, 8, 6, 1, 6, 4, 9, 9, 7, 16, 10, 9, 11, -5, 1,
            10, 10, 18, 16, 18, 18, 7, 11, 11, 2, 5, 2, 8, 17, 14, 18, 18, 9, 12, 3,
            3, 7, 7, 19, 15, 12, 13, 5, 13, 12, 1, 7, 6, 10, 16, 7, 7, 4, 2, 9,
            2, -7, -15, -15, -8, -10, -3, -4, -12, -3, 0, -7, -12, -18, -14, -15, -20, -18, -26, -20,
            -11, -16, -20, -24, -20, -17, -23, -21, -25, -30, -26, -24, -23, -28, -30, -19, -24, -25, -17, -28,
            -28, -23, -21, -23, -29, -22, -22, -22, -15, -25, -29, -26, -27, -12, -13, -17, -9, -16, -5, 3,
            -12, -18, -20, -10, -2, -7, 3, 0, -3, 6, -7, -10, -3, -1, 4, 3, 1, 1, -2, 6,
            10, 0, 1, -6, -3, -1, -7, 2, 2, -3, 5, 0, 2, 3, 2, 9, 2, 6, 9, -4,
            1, 0, -3, -5, -10, 2, 2, 6, 13, 4, 2, -2, -13, -14, -17, -12, -12, -13, -3, -6,
            -8, -1, -2, -2, -12, -9, 0, -5, -2, -2, -13, -5, -4, -3, -2, -6, 3, 0, 1, 19,
            11, 9, 15, 17, 14, 3, 3, 6, 3, 9, 9, 10, 4, 3, 11, 6, 5, 6, 7, 14,
            8, 10, 17, 13, 18, 16, 11, 13, 15, 21, 15, 10, 18, 7, 14, 14, 3, 9, 9, 17,
            18, 3, 17, 15, 8, 19, 8, 5, 8, 8, 20, 12, 13, 12, 3, 12, 6, -4, -4, -5,
            8, 8, 8, 12, -2, 10, 20, 9, 9, 1, 10, 14, 0, 5, -5, 1, 17, 6, 12, 3,
            -3, 16, 6, 7, 5, -7, 9, 7, 0, -4, -20, -8, -1, -3, 2, 0, 8, 12, 10, 11,
            2, 4, 20, 17, 18, 5, 0, 9, 0, 4, -3, -12, -5, -8, -3, -9, -21, -12, -8, -7,
            -12, -24, -18, -21, -13, -11, -29, -29, -22, -19, -22, -31, -26, -27, -31, -21, -17, -19, -25, -23,
            -13, -25, -25, -13, -9, 0, -7, -23, -26, -19, 3, 3, -13, -13, -16, -12, -7, -16, -15, -23,
            -12, 5, -4, -12, -11, -6, 1, -1, -13, -20, -13, 2, -1, -12, -20, -8, 8, 5, -2, -13,
            -16, 0, 6, -3, -3, -2, 2, 0, -15, -17, -18, -15, 0, 0, -7, -16, -16, -3, -5, -7,
            -11, -6, 3, 1, -8, -20, -19, 1, 8, 7, 1, 0, 13, 17, 12, 3, -3, 4, 10, 4,
            0, -3, 4, 11, 11, 5, 2, 12, 22, 8, 7, 4, 2, 25, 26, 25, 23, 12, 24, 19,
            19, 18, 13, 23, 18, 18, 26, 17, 22, 23, 27, 29, 12, 18, 24, 17, 25, 14, 21, 28,
            18, 27, 17, 15, 29, 21, 27, 26, 22, 28, 26, 27, 20, 6, 18, 24, 26, 26, 11, 16,
            20, 10, 16, 11, 7, 13, 14, 12, -3, 0, 12, 7, 4, -7, -14, -2, 8, 9, -4, -12,
            0, -9, -17, -13, -16, -14, -2, 7, 0, -10, 0, 3, 4, -1, -16, -16, -16, -11, -4, -21,
            -23, -13, -13, -14, -23, -15, -12, -8, -3, -16, -23, -3, 7, 11, 0, -4, -4, -11, 0, -8,
            -18, -7, -10, 2, 0, -13, -3, -13, -10, 0, -24, -20, -7, -4, 5, -13, -12, -15, -22, -7,
            -16, -16, -8, -4, 1, -8, -9, -6, -13, -1, -3, -24, -15, -24, -11, -5, -23, -15, -20, -17,
            -1, -8, -6, -6, -14, -8, -25, -21, -12, -20, -7, -12, -26, -21, -22, 0, -1, -16, -11, -21,
            -3, 3, 2, 5, 2, 8, 7, -3, 7, 1, 9, 22, 4, -8, -12, -3, 16, 11, 2, 6,
            0, 8, 9, 9, 3, -1, 3, -1, 4, 6, 2, 12, 1, -2, 0, -10, 10, 18, 3, 0,
            -16, -10, 2, 0, 9, 6, -1, 6, -7, -9, -13, -5, 15, 1, -4, -10, -15, 1, 2, 4,
            -2, -14, -2, -8, -11, -5, -7, 9, 7, -9, -16, -28, -15, 4, -2, -1, -6, -4, 11, 2,
            2, 0, -3, 1, 3, 10, 4, 3, 16, 6, 1, -6, -14, 10, 15, 10, 5, -10, 2, 10,
            9, 20, 11, 10, 23, 10, 10, 0, 0, 13, 10, 8, 1, -3, 17, 24, 23, 17, 10, 17,
            14, 20, 15, 0, 4, 13, 21, 22, 4, 12, 21, 17, 29, 12, -4, 10, 20, 27, 18, 10,
            20, 17, 26, 20, 8, 10, 12, 20, 11, -2, -4, -3, -2, -3, -11, -11, -2, 6, 5, -7,
            -8, -2, 2, 8, 4, 3, 6, 10, 20, 13, 6, 8, 7, 9, 7, -3, -7, 6, 15, 13,
            8, 0, -3, -7, -4, 0, 1, 0, 5, 5, 0, 0, -1, 4, 7, -2, -10, -7, 1, 5,
            -1, -2, -5, -9, -1, -4, -12, -11, -6, 1, 1, 0, 2, 9, 6, -7, -18, -24, -21, -13,
            -20, -27, -20, -22, -22, -21, -25, -15, -5, -9, -8, -20, -24, -19, -14, -18, -19, -25, -20, -9,
            -11, -15, -19, -16, -12, -16, -19, -23, -12, 0, 3, -10, -18, -11, -7, 5, 0, -17, -22, -14,
            -4, 0, -3, 0, 0, -1, -3, -12, -9, 0, 4, 0, -18, -21, -11, -7, -3, -8, -22, -13,
            -6, -9, -16, -18, -6, 1, 7, 0, -9, -7, 9, 5, 2, -10, -11, 1, 11, 10, 3, -13,
            -16, -7, -11, -10, 4, 9, 15, 21, 10, 8, 17, 18, 21, 12, -9, -2, 7, 12, 7, -5,
            -4, 4, 12, 18, 10, 8, 14, 13, 18, 14, 16, 21, 12, 19, 17, 0, 15, 25, 21, 20,
            5, 7, 7, 13, 17, 10, 24, 27, 18, 21, 13, 10, 18, 13, 21, 16, 2, 6, 8, 14,
            11, 6, 4, 11, 19, 8, 7, 16, 11, 13, 4, -7, 8, 13, 14, 9, -10, -8, 2, 5,
            9, -3, 4, 6, -6, -4, -12, -4, 17, 10, 9, 2, 0, 15, 18, 13, 4, -1, 1, -2,
            -6, -10, -19, -12, -17, -22, -18, -29, -19, -12, -27, -22, -22, -22, -10, -16, -24, -29, -21, -5,
            -2, 1, -1, 4, 14, -4, -14, -17, -12, 15, 14, 8, 4, -8, 9, 11, -5, -10, -20, -12,
            -3, -3, -6, -21, -7, 0, -15, -15, -16, -18, 1, 0, -15, -17, -15, 9, 24, 10, -7, -7,
            0, 6, 9, 5, 7, 15, 9, -6, -15, -18, -4, 6, 4, 0, 3, 18, 24, 11, 7, 3,
            4, 4, -9, -13, -5, 0, 13, 8, -3, -3, -5, -10, -2, 0, 0, 9, 13, 6, -2, -12,
            0, 8, 4, 7, 8, 17, 19, 20, 14, 4, 1, 4, 0, 0, 5, 8, 16, 18, 6, 3,
            4, 18, 13, -3, -6, -2, 5, 8, 0, -2, -5, 0, 6, -4, -5, 5, 6, 6, -2, -17,
            -15, 2, 11, 2, -10, -20, -13, -3, -4, -9, -20, -18, -9, -14, -18, -15, -10, 2, -4, -14,
            -11, -1, 4, -5, -18, -18, -17, -5, -5, -14, -23, -16, -10, -12, -15, -14, -11, -1, -2, -9,
            -12, -10, 4, 2, -11, -16, -12, 1, 14, 8, 8, 6, 3, 3, -2, -4, 1, 12, 17, 7,
            -6, -3, 6, 16, 5, -11, -17, -2, 17, 8, -8, -6, 3, 16, 12, -6, -14, -6, 9, 14,
            0, -11, -1, 13, 16, 2, -12, -12, 3, 18, 7, 0, 3, 11, 16, 2, -11, -17, -9, 12,
            11, 4, 6, 10, 27, 28, 20, 13, 15, 21, 20, 10, 7, 14, 15, 14, 11, 3, -5, 8,
            11, 9, 10, 11, 13, 20, 13, -6, -5, 3, 15, 5, -9, -4, 6, 13, 14, 1, -2, -4,
            6, 0, -16, -12, 5, 8, 12, 6, -5, 0, 14, 14, 2, -4, 1, 9, 14, 0, -2, -1,
            0, 8, -6, -18, -6, 4, 14, 5, -15, -27, -28, -21, -6, -13, -17, -7, -6, -12, -17, -18,
            -15, -9, -12, -16, -17, -13, 2, 11, 7, 4, -4, -8, -5, -8, -5, 2, 4, 4, -9, -16,
            -10, -3, 0, -2, -12, -9, -3, 3, 0, -12, -15, -19, -22, -18, -10, 0, 8, 22, 20, 1,
            -6, 1, 3, 1, 0, -3, -1, 10, 15, 5, -1, 6, 5, -6, -14, -8, 1, 14, 23, 16,
            1, 4, 5, 4, -1, -5, -3, 2, 12, 13, 0, -5, -3, -12, -18, -13, -2, 8, 17, 22,
            13, 3, 2, -4, -9, -8, 8, 17, 19, 22, 22, 15, 9, 8, 0, -10, -5, 4, 8, 8,
            -5, -10, -5, -4, 0, -2, -1, 12, 11, 4, -1, -13, -11, -2, -2, -1, -13, -3, 19, 17,
            16, 12, 9, 13, 16, 3, -5, -1, 8, 23, 25, 12, 6, 4, 4, 5, -6, -9, 3, 11,
            16, 7, -2, 0, -3, -9, -11, -11, 1, 8, 10, 4, -1, 4, -2, -12, -16, -16, -11, -2,
            0, -4, -15, -9, -3, -19, -23, -23, -24, -10, -1, -2, -11, -15, -8, -16, -23, -23, -22, -19,
            -16, -15, -24, -26, -20, -20, -22, -20, -23, -5, 9, 8, -2, -18, -15, -3, -6, -16, -18, -16,
            0, 14, 15, 5, 2, 7, 12, 9, 1, 2, 14, 21, 21, 10, 3, 5, 1, -5, -7, -8,
            2, 8, 2, -6, -6, 4, 14, 15, 6, 2, 2, 9, 11, 6, 19, 21, 14, 8, -10, -20,
            -4, 6, 6, 3, -3, 4, 9, 4, 0, -11, -3, 15, 21, 14, 6, 6, 14, 24, 13, -4,
            0, 14, 16, 19, 8, 2, 14, 12, 15, 8, -3, 14, 16, 15, 18, 14, 15, 19, 13, -2,
            -17, -7, 0, 2, 9, 12, 17, 16, 13, 11, 0, 5, 18, 16, 20, 6, -6, 2, 3, 8,
            4, -9, 0, -3, -7, -2, -2, 6, 18, 13, 0, -4, 4, 12, 19, 14, 2, 4, 7, 6,
            -2, -18, -13, -6, -11, -2, 0, 3, 7, 0, -11, -17, -10, 7, 16, 9, -9, -11, -2, 0,
            3, -6, -14, -12, -17, -17, -13, -8, 3, 3, -1, -14, -25, -9, 3, 3, 0, -3, 5, 17,
            13, 5, -3, -7, -2, -10, -19, -21, -13, -5, -5, -10, -20, -17, -9, -6, -8, -18, -16, -6,
            -11, -14, -13, -17, 0, -5, -15, -15, -22, -6, 7, 5, -4, -15, -3, 11, 14, 10, 4, 12,
            11, 6, 5, -4, 2, 7, -3, -16, -22, -14, -3, -12, -11, -16, -15, 5, 5, -6, -10, -4,
            3, 1, -3, -3, 4, 11, 7, -8, -17, -17, -2, 7, 4, -8, -18, 0, 12, 11, 6, 4,
            13, 20, 9, 0, 2, 13, 19, 3, -12, -19, -6, 7, 6, 0, -6, 6, 19, 19, 21, 11,
            5, 14, 8, 3, 0, 10, 19, 14, 5, -13, -17, 0, 11, 12, 2, -5, 3, 2, 1, -5,
            -13, 1, 5, -4, -14, -19, -7, 4, -8, -13, -16, -19, -11, -7, -8, -7, 3, 13, 5, -4,
            -11, -15, -8, -4, -17, -19, -14, 8, 12, -3, -12, -15, -13, -6, -4, -15, -16, -9, -9, -10,
            -15, -11, 4, 10, 3, -6, -21, -4, 12, 5, -5, -10, -4, 11, 8, 4, 5, 11, 19, 17,
            14, 11, 14, 19, 14, 10, 4, 4, 17, 17, 4, -4, 0, 8, 17, 17, 12, 9, 14, 11,
            3, 0, 9, 21, 19, 20, 15, 1, 4, 16, 15, 5, -2, 3, 8, 3, -1, 0, 8, 13,
            9, 3, 0, 7, 17, 7, 2, 0, 7, 19, 20, 13, 1, 1, 7, 0, -9, -12, -5, 4,
            9, 1, -10, -9, 13, 20, 15, 10, 3, 2, 2, -3, -12, -18, -6, -1, -4, -8, -16, 0,
            12, 12, 7, 1, 4, 12, 8, 3, 1, 1, 9, 1, -15, -21, -15, 2, -2, -13, -20, -17,
            -3, 1, -4, -13, -11, 3, 5, 0, -5, -2, 8, 5, -5, -15, -19, -9, 4, -4, -17, -21,
            -17, -8, -10, -17, -19, -13, -4, -7, -17, -17, -12, -1, -3, -16, -16, -19, -8, 1, -7, -16,
            -16, -10, -6, -14, -19, -15, -2, 0, -8, -18, -20, -6, 3, -12, -21, -20, -21, -15, -14, -17,
            -14, -1, 7, 0, -14, -18, -9, 3, 5, -7, -14, -4, 12, 13, 3, -4, -4, 9, 22, 19,
            11, 9, 18, 21, 12, 1, 2, 12, 16, 8, -1, 0, 15, 22, 21, 8, -8, 2, 13, 16,
            6, -1, 4, 12, 6, -10, -21, -11, 7, 8, 1, 0, 5, 20, 23, 15, 0, -1, 10, 22,
            16, 6, 9, 18, 20, 13, 0, -3, 8, 11, 1, -9, -7, 9, 18, 17, 9, -3, -6, 2,
            4, 1, 4, 10, 16, 15, 8, -4, -2, 9, 12, 3, -6, -2, 12, 17, 19, 4, -7, -2,
            6, 10, 8, 13, 17, 19, 19, 9, 0, 4, 14, 6, 1, 1, 9, 20, 23, 15, 3, 0,
            0, 0, -5, -4, 6, 8, 6, 4, -2, -8, -16, -20, -20, -15, -9, -5, 0, -1, -10, -15,
            -16, -16, -18, -19, -14, -12, -10, -10, -18, -15, -13, -19, -19, -19, -18, -20, -14, -4, -8, -15,
            -14, -20, -22, -23, -23, -7, 2, 7, 3, -1, 2, -1, -10, -15, -17, -12, -4, 0, 1, -1,
            -9, -7, -7, -5, -1, 7, 14, 9, 10, 11, 9, 9, 9, 0, -6, -5, -5, 1, 12, 18,
            15, 8, 9, 5, -3, -8, 3, 17, 18, 17, 17, 10, 5, -3, -12, -12, -1, 13, 21, 17,
            7, 2, -1, 0, 1, -1, 2, 8, 7, 3, 3, 5, 7, 3, 0, -8, -6, 5, 10, 9,
            8, -2, -11, -11, -11, -11, -9, -3, 5, 8, 4, 4, 6, 8, 2, -4, -7, -1, 2, 8,
            4, -6, -13, -9, -3, -1, -3, -3, -1, 0, -8, -10, -9, -5, 3, 2, -3, -6, -2, -3,
            -5, -7, -6, -2, -1, -3, -7, -9, -8, 0, 2, -1, -5, -6, -1, -1, -3, -2, -2, 0,
            3, 4, -2, -10, -11, -3, 7, 3, 1, -2, -5, 0, -3, -6, -6, -3, 2, 0, -3, -2,
            -5, -4, -3, -9, -10, 0, 0, -2, -2, -4, -9, -9, -10, -5, 0, 0, -2, 0, 2, 7,
            8, 3, 3, -1, -7, -6, -3, -1, 3, 11, 11, 5, 0, 3, 3, 7, 9, 5, 0, 1,
            9, 13, 12, 4, 0, 4, 10, 15, 12, 9, 16, 15, 8, -7, -14, -5, 6, 6, 1, -5,
            -5, 7, 11, 7, -1, -6, 1, 10, 11, 7, 1, 6, 7, 0, -4, -5, 4, 8, 7, 4,
            0, 2, 11, 12, 14, 11, 8, 18, 21, 15, 8, 5, 10, 11, 6, 0, 0, 17, 18, 14,
            3, 1, 8, 6, 4, -3, -2, -3, 0, 1, 0, -5, -6, -4, -5, -7, -4, 1, 6, 3,
            -3, -9, 0, 3, 2, 6, 5, 6, 7, 2, -5, -9, -2, 0, -8, -15, -20, -24, -15, -12,
            -19, -21, -20, -18, -15, -18, -19, -15, -12, -13, -17, -19, -17, -7, -2, -8, -15, -18, -16, -12,
            -11, -11, -14, -8, 0, -4, -5, 0, 4, 7, 0, -10, -16, -11, 0, 7, 1, -8, -6, 1,
            11, 15, 7, 1, 6, 6, 4, 7, 7, 13, 13, 4, -6, -11, -6, 1, 3, 1, 5, 12,
            18, 18, 9, 0, -3, 0, 7, 13, 16, 17, 18, 15, 0, -12, -6, 1, 2, 7, 2, 1,
            6, 1, -6, -14, -18, -8, -4, -6, -3, 1, 4, 3, -4, -9, -8, 4, 3, -4, -10, -8,
            0, 5, 0, -9, -9, 0, 7, 4, -4, -7, 7, 17, 13, 3, -3, 0, 7, 2, -6, -15,
            -13, -5, 2, 4, -7, -12, 0, 7, 1, -6, 0, 14, 18, 8, -3, -6, -3, 4, 7, 0,
            -4, 8, 16, 17, 6, -3, 6, 15, 16, 11, 2, 9, 19, 21, 16, 3, 1, 10, 15, 8,
            -1, -4, 7, 10, 4, -9, -19, -12, 2, 5, 0, -3, 5, 12, 10, -4, -12, -2, 3, 1,
            -6, -15, -12, 1, 2, -9, -20, -22, -14, -6, -3, -8, -12, -8, -4, -6, -18, -20, -14, -13,
            -16, -18, -19, -8, 0, 0, -7, -9, 0, 2, 0, 0, 2, 14, 21, 18, 7, 0, 5, 8,
            5, -1, -2, 5, 17, 20, 8, 0, 7, 17, 11, 0, -4, 2, 14, 16, 5, -7, -10, -6,
            2, 1, -3, -4, -3, 3, 0, -9, -10, -5, -2, -6, -15, -13, -4, 5, 8, 4, -1, 1,
            5, 4, 1, -3, -6, 2, 10, 6, 0, 0, 3, 5, 0, -5, -3, 3, 11, 14, 13, 6,
            0, -4, -6, -4, 1, 3, 4, 2, 0, 0, 4, 3, -1, -7, -8, -2, 8, 14, 2, 0,
            0, -7, -8, -13, -15, -6, 0, 1, 0, -5, -7, -6, -5, -6, -4, 5, 14, 22, 16, 4,
            2, -2, -1, 2, 0, 4, 9, 11, 8, 0, -1, -4, -4, 0, -8, -18, -13, -2, 7, 0,
            -1, 0, 3, 5, -2, -7, -5, -8, -10, -8, -6, -3, -6, -7, -7, -13, -12, -3, 2, 8,
            3, 3, 0, -2, -7, -4, -1, -1, 0, -1, 3, 9, 7, 2, -1, -2, -1, -1, -1, 2,
            4, 6, 11, 5, 0, -1, 0, 4, 4, 0, 0, 4, 7, 10, 9, 0, -4, -1, 7, 15,
            17, 14, 15, 12, 11, 7, 2, 6, 10, 8, 7, 0, 0, 6, 2, -3, -11, -16, -16, -9,
            -8, -7, -6, 0, 6, 5, 0, 0, 1, 5, 0, -6, -4, 0, 0, 0, -6, -13, -9, -6,
            -1, 3, 1, 0, -2, -6, -3, -5, -1, 5, 1, 0, -1, 0, 0, -3, -8, -15, -10, -7,
            -6, 1, 2, 0, -2, 0, 1, 0, 0, 6, 7, 4, 2, 5, 6, 5, 4, 1, -1, -5,
            -5, -3, -3, 0, 2, 0, 3, 3, -2, -2, -5, -9, -9, -4, -1, 2, -2, -3, -6, -10,
            -12, -15, -12, -10, -10, -7, -3, -1, -2, -9, -16, -14, -10, -3, 6, 9, 3, 3, 2, -1,
            -5, -11, -9, -2, 2, 1, -3, -4, -2, -4, -6, -10, -7, -3, -1, 3, 0, -2, 0, 0,
            -4, -11, -11, -4, 6, 14, 17, 17, 14, 12, 11, 8, 8, 13, 15, 20, 21, 20, 15, 11,
            9, 12, 8, 4, 8, 16, 18, 12, 6, 4, 9, 6, 1, -1, -5, -6, -5, -6, -7, -6,
            -6, -7, -10, -12, -11, -6, 3, 7, 0, 6, 8, 4, 0, -2, 0, 0, 2, 2, 0, 1,
            0, -2, -9, -12, -8, -4, 0, 6, 2, 5, 6, 2, 3, -4, -5, 0, 0, 2, 1, 0,
            3, 5, 0, -8, -15, -14, -5, 5, 7, 5, 6, 7, 5, 3, 0, 0, 0, 3, 2, 3,
            3, 6, 4, 1, 0, 5, 10, 15, 18, 17, 17, 20, 22, 19, 13, 9, 5, 5, 4, 1,
            4, 8, 6, 2, -5, -11, -8, -6, -2, -2, -6, -8, -4, -5, -10, -12, -11, -8, -7, -12,
            -16, -13, -14, -15, -20, -24, -19, -21, -17, -9, -12, -11, -7, -2, 1, -2, -5, -10, -12, -11,
            -14, -8, 0, 1, 0, -7, -11, -10, -10, -7, -6, -6, -2, 2, 7, 8, 7, 9, 7, 5,
            0, -7, 0, 13, 16, 9, 2, 1, 10, 15, 17, 10, 6, 14, 21, 20, 10, 3, 5, 3,
            1, 0, -1, 5, 14, 15, 6, -4, -8, -4, 0, 0, -1, -2, 1, 8, 9, 6, 6, 7,
            7, 3, 0, 0, 0, 3, 0, -5, -12, -14, -13, -15, -18, -16, -7, -1, 0, 0, -1, -6,
            -11, -18, -19, -18, -13, -6, -1, 0, -5, -15, -16, -16, -16, -16, -9, 0, 4, 3, 6, 6,
            6, 4, 0, -1, -1, 2, 9, 12, 11, 5, 5, 6, 9, 8, 10, 13, 15, 17, 17, 12,
            6, 0, -2, -6, -6, 2, 7, 12, 17, 15, 11, 6, 0, -3, -6, -1, 5, 7, 6, 7,
            4, 3, 0, -3, -7, -11, -8, -4, -2, 0, -3, -2, -2, -3, -6, -5, 2, 4, 1, -3,
            -7, -3, 0, -6, -12, -15, -16, -9, -4, 0, 2, 0, -4, -12, -15, -8, 0, 6, 10, 7,
            2, 1, 0, 1, 7, 5, 2, 1, 1, 9, 15, 15, 10, 4, 1, 5, 12, 18, 18, 9,
            2, -2, -4, -2, 2, 3, 3, 2, -4, -1, 2, 6, 9, 3, -3, -7, -6, 0, 6, 3,
            0, -3, -3, 2, 7, 5, 0, -1, -1, -2, -1, -2, 2, 4, 0, -6, -6, -3, 3, 4,
            0, -5, -10, -11, -8, -3, -2, -6, -8, -8, -8, -7, -3, 0, -6, -12, -10, -8, -2, 1,
            2, 4, 2, 1, 3, 2, 4, 2, 0, -2, -8, -7, -3, 1, 4, -1, -3, -1, 1, 7,
            7, 7, 5, 2, 1, -2, -2, 3, 9, 9, -3, -15, -14, -6, 3, 4, -1, -2, 0, 2,
            0, -4, -3, -3, 0, 1, -2, -4, 0, 1, -2, -12, -17, -14, -6, 1, -2, -8, -10, -10,
            -6, -3, -5, -3, -5, -3, -4, -10, -8, -2, 0, 0, -10, -17, -15, -3, 5, 4, 1, 1,
            5, 5, 1, 4, 4, 6, 11, 9, 11, 15, 10, 7, 4, 2, 5, 8, 9, 10, 12, 15,
            16, 17, 13, 9, 12, 8, 9, 9, 9, 12, 11, 9, 3, -2, 0, 2, 3, 2, 0, 8,
            11, 10, 4, -5, -9, -1, 5, 5, 1, 1, 2, 4, 1, -3, 0, 2, 7, 10, 0, -6,
            -4, 0, 1, -5, -11, -5, 1, 10, 8, 0, -1, -1, 3, 5, -1, -6, -6, -4, 0, 0,
            -3, -5, -3, -8, -16, -13, -8, -1, 5, 0, -5, -3, -4, -2, -3, -5, -7, -6, -6, -4,
            -1, 1, 4, 2, -2, -8, -5, -1, 1, -2, -4, -2, -5, -5, -3, -5, -5, -3, 0, 0,
            -5, -6, 0, -2, -8, -14, -15, -9, -2, -1, -4, -9, -8, -6, -6, -9, -9, -4, 0, 3,
            0, 0, 1, 5, 7, 2, -4, -2, 0, 2, 2, 1, 0, -2, -3, -2, -3, -3, -8, -10,
            -10, -11, -10, -9, -5, -2, -3, -3, -1, 0, 0, -1, 0, 3, 8, 8, 8, 7, 8, 11,
            11, 11, 13, 16, 17, 19, 14, 11, 12, 12, 8, 7, 4, 3, 6, 9, 7, 7, 6, 4,
            2, 3, 2, 1, 1, 0, 0, 0, 3, 4, 2, 2, -1, 0, 0, 0, 3, 4, 5, 7,
            4, 3, 5, 4, 4, 5, 6, 7, 5, 2, -2, -8, -12, -11, -10, -9, -8, -7, -3, 3,
            4, 0, -6, -12, -10, -4, -1, 0, 2, 0, 0, -6, -12, -6, -3, -2, 2, 1, 0, -2,
            0, 0, -1, 2, 5, 8, 10, 8, 7, 6, 4, 4, 4, 7, 8, 9, 10, 8, 8, 9,
            11, 10, 2, -4, -2, -2, -3, -1, -4, -8, -4, -6, -10, -14, -12, -8, -5, -7, -14, -16,
            -9, -3, -3, -7, -8, -5, 0, 0, -3, -4, -1, 0, 2, 1, -3, -6, -7, -7, -10, -9,
            -1, 3, 3, 0, -8, -12, -10, -6, -1, 0, -1, 0, 2, -2, -5, -6, -4, 0, 4, 1,
            3, 6, 3, 3, 0, -2, 3, 9, 8, 4, 0, -2, -4, -2, -2, 0, 0, 0, -2, -5,
            0, 5, 8, 8, 1, -2, 2, 6, 10, 8, 0, 0, -1, -1, 0, 0, 1, 1, 2, 1,
            -1, -3, -2, -2, -4, -3, 0, 4, 10, 8, 3, 0, -1, -2, 1, 2, 1, 1, -1, -4,
            -4, -4, 2, 10, 10, 6, 2, 3, 4, 3, 0, -1, 1, 2, 1, 0, -4, -4, -3, -1,
            -1, -2, -1, 2, 5, 2, 1, 1, 2, 4, 2, 0, 0, 0, 2, 1, 0, 2, 0, -3,
            -4, -7, -7, 0, 1, 1, 0, 0, 0, -1, -3, -5, -8, -10, -7, -6, -4, -2, -2, -3,
            -10, -15, -12, -6, -4, -5, -8, -7, 0, 2, 1, 3, 6, 6, 9, 10, 10, 11, 13, 14,
            13, 7, 2, 2, 3, 6, 8, 5, 5, 3, 0, 0, 0, -1, -1, -3, -3, -4, -4, 0,
            1, 0, 0, 0, 1, 0, -2, -4, 2, 2, 2, 1, 1, 3, 8, 10, 8, 6, 5, 8,
            13, 11, 6, 1, 1, 5, 7, 4, 2, 3, 7, 6, 0, -8, -9, -5, -1, 0, 0, 2,
            6, 8, 1, -7, -12, -7, -2, -1, -2, -8, -8, -3, -3, -7, -5, -2, -1, 0, 0, 0,
            5, 6, 2, -1, -7, -9, -4, 0, 1, 4, 1, 0, -1, -3, -7, -10, -13, -16, -15, -11,
            -5, 0, 1, -1, -6, -9, -3, 0, 0, 0, 0, 0, 2, 2, 2, 2, 2, 1, -1, -2,
            0, 6, 9, 9, 5, 2, 1, 0, 0, 2, 4, 5, 6, 3, 1, 0, 0, -1, -5, -6,
            -3, 0, 3, 2, 0, -1, -5, -4, -4, -5, -2, -1, 1, 1, 1, 1, 0, 2, 3, 0,
            0, 1, 3, 6, 4, 2, 0, 2, 2, -4, -8, -9, -6, -5, -7, -7, -6, -7, -8, -13,
            -16, -17, -12, -5, -3, 0, 0, -1, 1, 1, 0, 1, 3, 6, 7, 7, 6, 4, 4, 2,
            0, 0, 0, 0, 2, 5, 5, 5, 2, -1, -5, -6, 0, 2, 3, 0, 1, 5, 7, 5,
            0, 0, 5, 10, 13, 8, 4, 6, 8, 5, -1, -6, -2, 2, 8, 8, 4, 3, 6, 8,
            6, 3, 1, 2, 5, 2, 1, 2, 2, 7, 5, -3, -10, -8, 0, 6, 4, 0, -2, -1,
            0, -2, -6, -5, -6, -3, -2, 0, 0, 1, 1, -1, -3, -5, -3, 5, 8, 5, 2, 0,
            1, 0, -3, -5, -5, -3, 1, 1, 3, 5, 6, 4, -3, -8, -6, 0, 5, 7, 7, 6,
            3, 0, -2, -5, -3, 0, 0, 0, 1, 2, 2, -1, -5, -8, -10, -9, -9, -8, -5, -4,
            -2, -1, -4, -5, -5, -3, -3, -4, -7, -2, 2, 2, 0, -2, -4, -1, 1, 1, 2, 2,
            2, 0, -4, -11, -13, -11, -6, -5, -7, -9, -7, -4, -2, -4, -6, -6, -3, 1, 3, 4,
            3, 4, 3, 1, 1, 1, 3, 1, -1, 0, 0, 2, 5, 3, 0, -1, -2, 1, 6, 8,
            6, 3, 5, 2, -1, 0, 3, 5, 6, 2, 0, -3, -5, -6, -7, -8, -8, -6, -6, -5,
            0, 2, 2, 2, 0, 1, 7, 9, 7, 3, 2, 0, 0, 0, -1, 0, 2, 3, 5, 3,
            4, 6, 8, 6, -1, -8, -10, -3, 3, 3, 0, -3, -1, 0, -1, -3, -4, 0, 5, 5,
            4, 5, 8, 9, 5, 1, 0, 2, 5, 8, 6, 4, 3, 1, 3, 6, 6, 4, 4, 3,
            4, 7, 9, 8, 5, 2, 2, 3, 5, 7, 5, 5, 5, 3, 1, 0, 0, 2, 0, 0,
            -1, 0, 4, 5, 4, 0, -3, -1, 0, 3, 2, -3, -6, -5, -5, -6, -9, -8, -5, -6,
            -8, -8, -5, -1, -1, -5, -9, -9, -10, -9, -8, -8, -7, -5, -7, -7, -7, -5, -3, 0,
            2, 4, 3, 1, 1, 0, -2, -2, -1, 2, 6, 7, 6, 4, 4, 3, -1, -2, -1, 0,
            0, 0, -3, -2, -1, -2, -6, -8, -8, -3, 0, -1, -3, -5, -5, -4, -5, -8, -8, -5,
            -4, -4, -3, 0, 1, 0, -3, -4, -2, 0, 2, 7, 8, 6, 6, 5, 2, 1, 3, 4,
            4, 3, 1, 1, 2, 5, 5, 3, 1, 0, 0, 0, -1, -4, -4, -3, -2, -4, -4, -2,
            0, 1, 1, 0, 2, 5, 8, 6, 3, 0, 0, 3, 5, 4, 4, 3, 6, 5, 4, 3,
            3, 4, 3, 0, -2, -1, 3, 5, 6, 4, 1, 1, 3, 3, 2, 1, 0, 0, 0, -1,
            -1, 0, 0, 0, 2, 1, 1, 0, 0, 0, 0, 0, -2, -2, -2, 0, 0, 0, -2, -5,
            -4, -2, -3, -2, -3, -4, -2, -1, -2, -2, 0, 0, 0, -2, -3, -3, -4, -2, -2, -6,
            -6, -4, -1, 0, 0, 0, 0, 0, 1, 1, 0, -2, -3, -3, -2, 0, 0, 1, 2, 2,
            0, 0, 2, 3, 2, 0, 0, 0, 2, 5, 4, 4, 4, 4, 4, 3, 1, 1, 1, 0,
            -1, -2, -3, -3, -3, -1, 0, 0, 0, 1, 0, -1, -2, -2, -1, -1, 0, 1, 1, 0,
            1, 0, 0, -1, -2, 0, 3, 2, 2, 2, 3, 3, 2, 0, 0, -1, -2, -1, -1, -2,
            -2, -3, -6, -8, -9, -7, -3, 1, 3, 2, 1, 0, -2, 0, 0, 0, -1, 0, 2, 4,
            4, 2, 1, 0, -1, -1, -2, -1, 2, 4, 4, 3, 1, 1, 2, 3, 4, 3, 4, 5,
            6, 5, 2, -2, -5, -6, -5, -2, 0, 1, 1, 1, 1, 0, -1, 0, 0, 0, -1, -1,
            0, -1, -2, -2, -3, -4, -5, -5, -4, -1, 0, -1, -4, -6, -5, -3, -4, -5, -5, -4,
            -2, -3, -5, -6, -6, -5, -6, -8, -6, -3, -2, -2, -2, -3, -2, 0, 0, 0, -1, -2,
            -2, -1, 0, 1, 3, 1, -1, -2, 0, 0, 3, 5, 5, 3, 1, 1, 3, 4, 3, 2,
            3, 3, 3, 2, 0, 0, 0, -2, -4, -5, -2, 2, 4, 2, 0, 1, 4, 5, 4, 1,
            0, 1, 4, 7, 5, 3, 3, 5, 5, 5, 5, 8, 10, 11, 7, 3, 2, 4, 7, 8,
            7, 5, 5, 5, 3, 2, 2, 3, 4, 2, 0, 0, 0, 0, 0, 0, 0, 3, 7, 8,
            5, 2, 0, 1, 1, 0, 0, 0, 2, 2, 1, 1, 3, 4, 3, 1, 0, 1, 1, 3,
            3, 0, 0, 1, 1, 0, 0, 0, 1, 2, 1, 0, 0, 0, 0, 0, 0, 0, 0, 0,
            0, -2, -4, -5, -4, -2, -2, -4, -6, -7, -7, -7, -6, -4, -4, -4, -4, -5, -6, -6,
            -4, -4, -3, -2, -1, 0, 0, -2, -3, -4, -2, -1, -2, -3, -3, -3, -4, -4, -3, -2,
            -2, 0, -1, -3, -3, -2, -2, -1, -2, -5, -7, -8, -6, -1, -1, -1, 0, 0, -1, -1,
            -2, 0, 0, 0, -2, -2, -2, -2, -2, -3, -3, -2, -1, 0, 0, 0, -1, -1, -1, -1,
            0, 0, 0, 0, 2, 0, 0, 0, -1, 0, 0, -1, -1, 0, 2, 5, 6, 3, 2, 0,
            0, 0, 0, 1, 5, 4, 2, 1, 0, 0, 0, 0, -1, 0, 0, 1, 1, 0, 0, -1,
            -2, -2, 0, 1, 2, 2, 3, 2, 0, 0, -2, -4, -5, -6, -4, -1, 0, 1, 2, 1,
            1, 2, 2, 3, 5, 6, 5, 2, 1, 2, 4, 5, 5, 4, 4, 5, 7, 8, 6, 5,
            2, 1, 2, 2, 2, 4, 5, 4, 3, 2, 3, 1, -1, -3, -3, -2, -1, 0, 0, 0,
            -1, -3, -5, -5, -6, -3, -1, -2, -5, -6, -7, -7, -6, -4, -3, -2, -1, -1, -2, -4,
            -6, -7, -5, -4, -3, -2, 0, 1, 2, 2, 0, -1, -1, -3, -4, -4, -2, 0, 2, 3,
            2, 1, 2, 1, 2, 3, 4, 4, 4, 3, 2, 1, 0, -2, -2, 0, 0, 1, 2, 3,
            3, 2, 1, 0, -1, -1, 2, 4, 4, 4, 4, 3, 2, 2, 1, 1, 2, 4, 5, 4,
            2, 2, 4, 4, 2, 0, 0, 1, 4, 5, 5, 4, 3, 2, 2, 1, 2, 3, 3, 3,
            2, 0, 0, 0, 0, 0, 0, 0, 1, 2, 3, 3, 1, 0, -2, -1, 0, 0, -2, -2,
            0, 0, -1, -2, -1, 0, 0, 0, 0, 1, 3, 4, 2, 0, 0, -1, -1, 0, 0, 1,
            1, 0, 0, -2, -3, -1, -1, -3, -4, -4, -2, -1, 0, 0, 0, -1, -3, 0, 0, 0,
            0, 0, -1, -2, -2, -2, -2, -3, -4, -4, -4, -2, -2, -2, -3, -3, -3, -3, -2, -2,
            -2, -3, -3, -3, -1, 0, 0, 0, -1, -3, -3, 0, 0, 1, 1, 0, 0, 0, -1, -1,
            -1, -2, -2, -2, -2, -1, 0, 0, 0, -1, 0, 0, 1, 1, 1, 0, 0, -1, 0, 0,
            -1, -2, -3, -4, -4, -5, -5, -4, -2, -1, -2, -4, -4, -3, -2, -1, 0, 0, 0, 0,
            0, 0, 0, 0, 0, 0, -1, 0, 0, 0, 0, 0, 0, -1, -2, -2, -3, -2, 0, 0,
            0, 1, 0, 0, 0, 0, -1, -1, 0, 0, 2, 2, 2, 2, 2, 1, 0, 2, 3, 5,
            5, 2, 0, 0, 0, 0, 0, -1, -1, 0, 3, 5, 4, 3, 4, 4, 3, 2, 3, 5,
            8, 7, 5, 3, 2, 2, 3, 2, 1, 1, 2, 4, 5, 3, 1, 0, 0, 1, 2, 3,
            4, 4, 4, 3, 1, 0, 0, 0, 0, -2, -1, 0, 0, 0, -2, -3, -3, -3, -3, -4,
            -3, 0, 1, 1, -1, -3, -2, -2, -4, -5, -4, -3, -1, 0, 0, -1, -3, -2, -1, 0,
            0, 1, 2, 2, 1, 0, -1, -1, 0, -1, -3, -4, -3, -1, 0, 0, 0, 0, -1, -2,
            -2, -1, 0, 2, 3, 3, 3, 0, 0, 0, 0, 1, 2, 1, 0, 0, 0, 0, 0, -1,
            -1, 0, 2, 2, 2, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, -1, -1, -2, -2, -2,
            -3, -3, -1, 0, 0, 1, 1, 0, 0, 0, 0, 0, 0, 0, 0, -1, 0, 0, 0, 0,
            1, 1, 1, 1, 0, 0, 0, 0, 0, 0, 0, 0, 1, 1, 0, 0, 1, 1, 1, 1,
            0, 0, 0, 0, 0, 0, 0, 1, 1, 0, 0, 0, 0, 1, 1, 0, 0, -1, -2, -2,
            -2, -2, -1, 0, 0, 0, -1, -1, 0, 0, 0, 0, -1, -1, -2, 0, 0, 0, 0, 0,
            0, 0, 0, -1, -1, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, -1, -1,
            -1, 0, 0, 0, 1, 1, 1, 0, 0, 0, 0, -1, -1, -1, -1, -1, -1, 0, 0, 0,
            0, 0, 0, 1, 0, 0, 0, 0, -1, 0, 0, -1, 0, 0, 0, 0, -1, -2, -2, -2,
            -1, -1, -1, -1, -1, 0, 0, 1, 2, 2, 2, 1, 1, 0, 1, 1, 0, -1, -2, -1,
            0, 0, 0, 0, 0, 0, 0, 0, -1, -1, 0, 0, 0, 0, 0, 0, 0, 0, -1, -2,
            -2, -3, -2, -1, 0, 0, 1, 1, 1, 0, 0, 0, 0, 0, 0, 0, 0, 0, -1, -2,
            -3, -3, -2, -1, 1, 1, 0, 0, 0, 0, -1, -1, 0, 0, 1, 3, 4, 4, 2, 2,
            0, 0, -1, -1, 0, 2, 3, 4, 3, 2, 2, 3, 3, 3, 3, 3, 4, 3, 2, 0,
            0, -2, -2, -2, -1, 0, 0, -1, -1, -1, -2, -2, -1, -2, -3, -3, -3, -1, -1, -2,
            -2, -2, -3, -3, -4, -4, -2, -1, -1, -2, -2, -2, -1, -1, -1, -1, -2, -2, -3, -3,
            -4, -3, -2, -2, -3, -3, -2, -1, -1, -2, -2, -2, 0, 0, 0, 0, 0, -1, 0, 0,
            1, 2, 2, 0, 0, 0, 0, 1, 2, 2, 2, 2, 2, 2, 2, 2, 1, 2, 2, 3,
            3, 2, 1, 1, 0, -1, -1, 0, 1, 2, 1, 0, 0, 2, 2, 2, 0, 0, 1, 3,
            5, 4, 3, 3, 3, 3, 3, 3, 4, 5, 6, 4, 2, 2, 2, 3, 4, 4, 3, 3,
            3, 2, 1, 1, 2, 2, 1, 0, 0, 0, 0, 0, 0, 0, 0, 2, 2, 1, 0, -2,
            -1, -1, -2, -2, 0, 0, 0, -1, -1, -1, 0, 0, -1, -1, 0, 0, 1, 0, 0, 0,
            0, 0, 0, 0, 0, 1, 1, 0, 0, -1, -1, -1, -1, 0, 0, 0, 0, -1, -2, -2,
            -2, -2, -1, -1, -2, -2, -2, -2, -3, -3, -2, -2, -2, -2, -2, -3, -2, -2, -1, 0,
            0, 0, 0, 0, -1, -2, -2, 0, 0, 0, 0, 0, 0, -1, -2, -1, -1, -1, 0, 0,
            -1, -1, -1, -1, -1, -3, -4, -4, -4, -3, -1, -1, -1, 0, -1, -2, -3, -3, -1, 0,
            0, -1, -2, -1, -1, -2, -2, -2, -1, 0, 0, 0, 0, -1, 0, -1, -1, -1, -1, -1,
            0, 0, 0, 0, 0, 0, 0, 0, -1, 0, 0, 1, 3, 3, 2, 1, 0, 0, 0, 0,
            0, 2, 3, 1, 0, 0, 0, 0, 0, 0, 0, 0, 0, 1, 0, 0, 0, -1, -1, 0,
            0, 0, 1, 2, 1, 0, 0, -2, -3, -3, -4, -2, 0, 0, 1, 2, 1, 1, 2, 2,
            2, 3, 4, 3, 1, 1, 2, 3, 4, 4, 3, 3, 3, 5, 5, 3, 2, 0, 0, 0,
            0, 0, 1, 2, 2, 1, 1, 1, 0, -1, -3, -3, -2, -1, 0, 0, 0, 0, -2, -3,
            -3, -3, -1, 0, -1, -3, -4, -5, -4, -4, -3, -1, -1, 0, 0, -1, -2, -4, -4, -3,
            -2, -2, -1, 0, 0, 1, 2, 0, 0, -1, -2, -3, -3, -1, 0, 2, 3, 2, 1, 1,
            1, 1, 2, 3, 3, 3, 2, 1, 1, 0, -1, -1, 0, 1, 1, 2, 2, 3, 2, 1,
            0, 0, 0, 2, 3, 3, 3, 3, 2, 2, 2, 1, 1, 1, 2, 3, 3, 1, 2, 3,
            2, 1, 0, 0, 1, 3, 4, 4, 2, 1, 1, 1, 0, 1, 2, 2, 2, 1, 0, 0,
            0, 0, 0, 0, 0, 0, 1, 2, 2, 0, 0, -2, -1, -1, -1, -2, -2, -1, 0, -1,
            -2, -1, -1, 0, 0, 0, 1, 2, 3, 1, 0, 0, -1, -1, 0, 0, 1, 0, 0, 0,
            -2, -3, -1, -1, -3, -4, -4, -2, -1, -1, -1, 0, -1, -2, -1, 0, 0, 0, 0, -1,
            -1, -2, -1, -2, -3, -3, -4, -3, -2, -1, -1, -3, -2, -2, -2, -2, -2, -1, -2, -3,
            -2, -1, 0, 0, 0, -1, -3, -2, 0, 0, 1, 1, 0, 0, 0, -1, -1, -1, -1, -2,
            -2, -2, -1, 0, 0, 0, -1, 0, 0, 1, 1, 0, 0, 0, -1, 0, 0, -1, -2, -3,
            -4, -4, -4, -5, -4, -2, -1, -2, -3, -3, -2, -2, -1, 0, 0, 0, 0, 0, 0, 0,
            0, 0, 0, -1, 0, 0, 0, 0, 0, 0, -1, -2, -2, -3, -2, 0, 0, 0, 1, 0,
            0, 0, 0, -1, -1, 0, 0, 2, 2, 1, 2, 2, 1, 0, 2, 3, 4, 4, 2, 0,
            0, 0, 0, 0, -1, -2, 0, 3, 5, 4, 3, 4, 4, 3, 2, 3, 5, 7, 7, 5,
            3, 2, 2, 3, 2, 1, 1, 2, 4, 5, 3, 1, 0, 0, 1, 2, 3, 4, 4, 4,
            3, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0,
        };
    }

    private static byte[] wave111() {
        return new byte[] {
            0, -2, -4, -6, -9, -12, -16, -20, -24, -28, -31, -30, -24, -15, -7, -1, 2, 6, 9, 11,
            11, 11, 9, 6, 5, 3, 2, 1, 0, 0, -2, -4, -4, -4, -4, -4, -4, -3, -2, -1,
            -1, 0, 0, 1, 1, 1, 2, 2, 2, 2, 2, 2, 1, 1, 0, 0, 0, 0, 0, 0,
            0, -1, -1, -1, -1, 0, 0, 0, 0, 0, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1,
            1, 2, 2, 2, 3, 3, 3, 2, 2, 2, 1, 1, 1, 1, 1, 1, 0, 0, 0, 0,
            0, 0, 0, 0, 1, 2, 2, 3, 3, 3, 3, 2, 1, 1, 0, 0, 0, 0, 0, 0,
            -1, -1, -2, -2, -2, -2, -2, -2, -1, 0, 0, 1, 1, 1, 1, 1, 1, 1, 1, 2,
            2, 2, 2, 2, 2, 1, 1, 1, 1, 1, 1, 1, 2, 2, 2, 3, 3, 3, 3, 4,
            4, 4, 4, 3, 3, 2, 1, 0, -2, -4, -6, -9, -12, -16, -20,
        };
    }

    private static byte[] wave112() {
        return new byte[] {
            -1, -6, -13, -23, -31, -26, -12, 0, 6, 9, 7, 4, 2, 0, -1, -3, -3, -3, -2, 0,
            0, 1, 2, 2, 1, 0, 0, 0, 0, 0, 0, 0, 0, 0, 1, 1, 1, 1, 1, 1,
            3, 3, 3, 1, 1, 1, 0, 0, 0, 1, 1, 2, 3, 3, 2, 1, 0, 0, 0, -1,
            -2, -3, -2, -1, 0, 1, 1, 1, 2, 3, 3, 2, 2, 1, 1, 1, 2, 3, 4, 4,
            4, 3, -1, -6, -13, -23, -31, -26, -12, 0,
        };
    }

    private static byte[] wave113() {
        return new byte[] {
            -2, -8, -16, -27, -31, -19, -4, 5, 10, 10, 6, 5, 7, 9, 8, 5, 2, 0, 0, 0,
            0, 0, 0, 0, 0, 0, 0, 0, 0, 0, -1, 0, 0, 2, 4, 5, 5, 4, 4, 4,
            -2, -8, -16, -27, -31, -19, -4, 5,
        };
    }

    private static byte[] wave114() {
        return new byte[] {
            -2, -13, -31, -24, -7, 2, 9, 6, 1, 2, 5, 7, 8, 8, 6, 3, 1, 1, 3, -2,
            -13, -31, -24, -7, 2, 9, 6,
        };
    }

    private static byte[] wave115() {
        return new byte[] {
            7, 8, 1, 5, 8, 10, 8, 5, 1, 3, 4, 2, -7, -31, 7, 8, 1, 5, 8, 10,
            8, 5,
        };
    }

    private static byte[] wave116() {
        return new byte[] {
            -2, -31, -18, 10, 3, 6, 10, 9, 2, -2, -31, -18, 10, 3, 6, 10, 9,
        };
    }

    private static byte[] wave117() {
        return new byte[] {
            0, 4, 2, 0, 2, 5, 7, 7, 4, 1, 2, 5, 6, 2, -2, -4, -2, -3, -5, -11,
            -10, -1, 6, 0, -4, 3, 7, 8, 6, 3, -2, 2, 8, 9, 1, -7, -7, -3, 0, -4,
            -14, -16, -5, 18, 4, -8, 3, 12, 11, 10, 10, -6, -2, 9, 13, 5, -12, -11, -7, 2,
            -1, -16, -22, -18, 5, 30, -6, -15, 11, 17, 9, 13, 9, -18, 0, 15, 19, 2, -18, -8,
            -4, 8, -3, -16, -25, -18, 15, 31, -15, -12, 14, 12, 4, 15, 2, -24, 3, 12, 17, -2,
            -15, -8, -3, 9, -7, -14, -23, -11, 23, 16, -16, 0, 13, 4, 2, 14, -8, -16, 7, 9,
            11, -5, -7, -7, 1, 4, -11, -13, -18, 11, 23, -9, -5, 19, 8, -4, 8, 2, -16, 0,
            10, 7, -1, -8, -1, -2, 6, -8, -17, -11, 9, 21, -7, -11, 15, 19, -4, 1, 0, -15,
            0, 14, 4, -8, -12, 0, 6, 4, -8, -17, -11, 9, 21, -7, -11, 15, 19,
        };
    }

    private static byte[] wave118() {
        return new byte[] {
            0, -1, 12, 9, -1, -1, -1, -2, 3, -4, -18, -7, 24, 7, -3, -1, 0, -1, 8, -7,
            -24, -7, 28, 17, -10, -1, 0, 3, 9, -5, -30, -13, 31, 25, -12, -6, 0, 5, 11, -5,
            -30, -13, 31, 25, -12, -6, 0,
        };
    }

    private static byte[] wave119() {
        return new byte[] {
            0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0,
            0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 1, 1, 1, 1, 2, 2, 2,
            3, 3, 3, 3, 3, 4, 3, 3, 3, 3, 2, 2, 2, 1, 0, 0, -1, -1, -2, -2,
            -3, -4, -4, -5, -5, -5, -6, -6, -6, -6, -6, -6, -6, -5, -5, -5, -5, -4, -4, -4,
            -3, -3, -3, -2, -2, -1, -1, -1, -1, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0,
            0, 0, 0, 0, 0, 0, 0, 1, 1, 1, 1, 1, 1, 2, 2, 3, 3, 3, 4, 4,
            4, 5, 5, 5, 6, 6, 6, 6, 6, 6, 6, 6, 5, 5, 5, 4, 3, 3, 3, 2,
            1, 1, 0, 0, -1, -1, -2, -3, -3, -4, -5, -5, -6, -6, -7, -7, -7, -8, -8, -8,
            -8, -8, -8, -8, -9, -9, -9, -8, -9, -8, -8, -8, -8, -7, -7, -7, -6, -6, -5, -5,
            -4, -3, -3, -2, -1, 0, 0, 1, 1, 3, 3, 4, 5, 6, 7, 8, 9, 10, 11, 11,
            12, 13, 13, 14, 14, 14, 14, 14, 14, 14, 13, 13, 12, 12, 11, 10, 8, 7, 6, 5,
            4, 2, 1, 0, -1, -2, -4, -5, -6, -7, -8, -9, -10, -10, -11, -12, -12, -12, -13, -13,
            -13, -13, -13, -13, -13, -12, -12, -12, -11, -11, -10, -10, -9, -9, -8, -7, -7, -6, -5, -4,
            -4, -3, -2, -1, -1, 0, 0, 1, 2, 3, 3, 4, 5, 6, 6, 7, 7, 8, 9, 9,
            10, 10, 11, 11, 12, 12, 12, 13, 13, 13, 13, 13, 13, 13, 12, 12, 11, 11, 10, 9,
            8, 7, 6, 5, 4, 3, 1, 0, 0, -2, -3, -4, -5, -6, -8, -9, -10, -10, -11, -12,
            -13, -13, -13, -14, -14, -14, -14, -14, -14, -14, -14, -13, -13, -12, -12, -11, -11, -10, -10, -9,
            -8, -7, -6, -5, -5, -3, -3, -2, -1, 0, 0, 1, 2, 3, 4, 5, 5, 6, 7, 8,
            8, 9, 10, 11, 11, 12, 12, 13, 13, 14, 14, 15, 15, 15, 15, 15, 15, 15, 14, 14,
            13, 13, 12, 11, 10, 9, 8, 6, 5, 4, 2, 1, 0, -1, -3, -4, -6, -7, -8, -9,
            -11, -12, -13, -13, -14, -15, -16, -16, -16, -16, -17, -16, -16, -16, -16, -15, -15, -14, -14, -13,
            -12, -11, -11, -10, -9, -8, -7, -6, -5, -4, -3, -2, -1, 0, 0, 1, 2, 3, 4, 5,
            6, 7, 8, 8, 9, 10, 10, 11, 12, 12, 13, 13, 14, 14, 14, 15, 15, 15, 15, 15,
            15, 15, 15, 14, 14, 13, 12, 12, 11, 10, 9, 8, 6, 5, 4, 2, 0, 0, -2, -3,
            -5, -6, -8, -9, -11, -12, -13, -14, -15, -15, -16, -17, -17, -17, -18, -17, -17, -17, -17, -16,
            -16, -15, -15, -14, -13, -12, -11, -10, -10, -9, -8, -7, -6, -5, -4, -3, -2, -1, 0, 1,
            1, 3, 4, 5, 6, 7, 8, 9, 10, 11, 11, 12, 13, 14, 14, 15, 15, 16, 17, 17,
            17, 17, 17, 18, 17, 17, 17, 17, 16, 16, 14, 14, 12, 11, 10, 9, 7, 6, 4, 2,
            0, 0, -2, -4, -6, -7, -9, -10, -12, -13, -14, -15, -17, -17, -18, -19, -19, -19, -20, -20,
            -20, -19, -19, -18, -18, -17, -17, -16, -15, -14, -13, -12, -11, -9, -8, -7, -6, -4, -3, -2,
            -1, 0, 1, 3, 4, 5, 6, 7, 8, 9, 10, 11, 11, 12, 12, 13, 13, 14, 14, 14,
            14, 15, 15, 15, 15, 15, 15, 14, 14, 14, 13, 13, 12, 12, 11, 10, 9, 9, 7, 7,
            6, 5, 3, 2, 1, 0, -1, -2, -3, -5, -6, -7, -9, -10, -11, -12, -13, -13, -14, -15,
            -16, -16, -16, -16, -16, -16, -16, -15, -15, -15, -14, -13, -13, -12, -12, -11, -10, -9, -9, -8,
            -7, -6, -5, -4, -4, -2, -2, 0, 0, 1, 2, 3, 4, 5, 6, 7, 8, 8, 9, 10,
            10, 10, 11, 11, 11, 11, 11, 11, 11, 11, 11, 11, 11, 11, 11, 11, 10, 10, 10, 10,
            9, 9, 9, 8, 8, 7, 7, 6, 5, 4, 3, 3, 2, 1, 0, -1, -2, -3, -4, -5,
            -6, -7, -8, -8, -9, -10, -10, -11, -11, -11, -12, -12, -12, -12, -12, -12, -12, -12, -12, -11,
            -11, -10, -10, -10, -10, -9, -9, -8, -8, -7, -6, -6, -5, -4, -4, -3, -2, -1, 0, 0,
            1, 2, 3, 4, 4, 5, 6, 7, 7, 8, 8, 8, 9, 9, 9, 9, 9, 9, 9, 9,
            9, 9, 8, 8, 8, 8, 8, 7, 7, 7, 6, 6, 6, 6, 5, 5, 4, 4, 4, 4,
            3, 3, 3, 3, 2, 2, 1, 1, 1, 0, 0, 0, -1, -2, -3, -3, -4, -5, -6, -7,
            -8, -8, -9, -10, -10, -11, -12, -12, -12, -13, -13, -13, -13, -13, -13, -13, -13, -12, -12, -11,
            -11, -10, -10, -9, -8, -7, -6, -5, -4, -3, -2, -1, 0, 0, 1, 2, 3, 4, 5, 5,
            6, 7, 7, 8, 8, 9, 9, 10, 10, 10, 10, 10, 10, 10, 10, 10, 10, 10, 10, 10,
            10, 10, 10, 11, 11, 11, 11, 11, 11, 11, 11, 11, 10, 10, 10, 9, 8, 7, 6, 5,
            3, 2, 0, -1, -2, -4, -6, -8, -10, -11, -13, -14, -16, -17, -18, -19, -19, -20, -20, -21,
            -21, -20, -20, -20, -20, -19, -18, -17, -16, -15, -14, -13, -12, -10, -9, -8, -7, -5, -4, -3,
            -2, -1, 0, 1, 2, 3, 4, 5, 6, 7, 8, 8, 9, 10, 10, 11, 11, 12, 12, 12,
            12, 13, 13, 14, 14, 14, 14, 15, 15, 15, 15, 16, 16, 16, 16, 16, 16, 16, 16, 15,
            15, 14, 13, 13, 11, 10, 9, 7, 5, 3, 1, 0, -2, -5, -7, -9, -12, -14, -16, -18,
            -19, -21, -22, -23, -24, -25, -25, -26, -26, -25, -25, -24, -24, -23, -22, -21, -20, -18, -17, -15,
            -14, -12, -10, -9, -7, -5, -4, -2, -1, 0, 1, 2, 3, 5, 6, 7, 8, 9, 9, 10,
            11, 12, 12, 13, 13, 14, 14, 14, 14, 15, 15, 16, 16, 16, 17, 17, 17, 18, 18, 19,
            19, 19, 19, 19, 19, 19, 18, 18, 17, 16, 14, 13, 12, 10, 8, 6, 4, 2, 0, -2,
            -4, -7, -9, -12, -14, -17, -19, -21, -23, -25, -26, -27, -28, -28, -29, -29, -28, -28, -27, -26,
            -25, -24, -23, -21, -20, -18, -17, -15, -13, -11, -9, -8, -6, -4, -2, -1, 0, 2, 3, 4,
            6, 7, 8, 9, 10, 11, 12, 13, 13, 14, 14, 15, 15, 16, 16, 16, 16, 16, 16, 16,
            16, 17, 17, 17, 17, 17, 17, 18, 18, 18, 18, 18, 17, 17, 16, 16, 14, 13, 12, 11,
            9, 8, 6, 4, 2, 1, -1, -3, -5, -7, -9, -11, -13, -15, -17, -19, -21, -22, -24, -25,
            -26, -26, -27, -27, -27, -26, -26, -25, -24, -23, -22, -21, -20, -18, -17, -15, -14, -12, -10, -8,
            -7, -5, -4, -2, -1, 0, 1, 3, 4, 5, 6, 7, 8, 9, 10, 11, 11, 12, 12, 13,
            13, 14, 14, 14, 14, 15, 15, 15, 16, 16, 17, 17, 17, 18, 18, 19, 19, 19, 19, 19,
            19, 19, 18, 18, 17, 16, 14, 13, 12, 10, 9, 7, 5, 3, 1, -1, -3, -5, -8, -10,
            -12, -14, -16, -18, -20, -21, -23, -24, -25, -26, -26, -27, -27, -27, -26, -26, -25, -24, -23, -22,
            -21, -19, -18, -16, -14, -12, -11, -9, -7, -6, -4, -3, -1, 0, 1, 2, 3, 5, 5, 6,
            7, 8, 9, 9, 10, 10, 11, 11, 12, 12, 12, 13, 13, 13, 14, 14, 14, 15, 15, 16,
            16, 17, 17, 17, 17, 18, 18, 18, 17, 17, 17, 16, 15, 14, 13, 12, 11, 10, 8, 7,
            5, 4, 2, 1, 0, -2, -4, -5, -7, -9, -11, -13, -15, -17, -18, -20, -21, -22, -23, -24,
            -24, -25, -25, -25, -24, -24, -23, -22, -22, -21, -20, -18, -17, -15, -14, -12, -11, -9, -7, -5,
            -4, -2, -1, 0, 1, 3, 4, 5, 6, 7, 8, 9, 9, 10, 10, 11, 11, 11, 11, 12,
            12, 12, 12, 12, 12, 12, 12, 13, 13, 13, 13, 13, 13, 14, 14, 14, 14, 15, 15, 15,
            14, 14, 14, 14, 13, 13, 12, 12, 11, 10, 9, 8, 6, 5, 4, 2, 0, -1, -3, -5,
            -7, -9, -11, -13, -16, -17, -19, -21, -22, -24, -25, -25, -26, -26, -26, -26, -26, -25, -24, -23,
            -22, -21, -20, -18, -16, -14, -13, -11, -9, -7, -6, -4, -2, -1, 0, 1, 2, 4, 5, 6,
            7, 7, 8, 9, 9, 10, 10, 10, 11, 11, 11, 11, 11, 12, 12, 12, 12, 12, 12, 12,
            13, 13, 13, 14, 14, 14, 15, 15, 15, 16, 16, 16, 16, 16, 15, 15, 14, 13, 13, 12,
            11, 10, 8, 7, 6, 4, 2, 0, -1, -3, -5, -7, -9, -12, -14, -16, -18, -20, -22, -23,
            -24, -25, -26, -27, -27, -27, -27, -26, -25, -24, -23, -22, -21, -20, -18, -16, -15, -13, -11, -9,
            -8, -6, -4, -2, 1, 2, 4, 5, 6, 7, 7, 8,
        };
    }

    private static byte[] wave120() {
        return new byte[] {
            0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 1, 1, 2, 2,
            3, 3, 4, 3, 3, 2, 1, 0, -1, -2, -4, -5, -5, -6, -6, -6, -5, -5, -4, -4,
            -3, -2, -1, -1, 0, 0, 0, 0, 0, 0, 0, 0, 0, 1, 1, 1, 2, 3, 3, 4,
            5, 5, 6, 6, 6, 6, 5, 4, 3, 2, 1, 0, -1, -3, -4, -5, -6, -7, -8, -8,
            -8, -8, -9, -8, -8, -8, -7, -7, -6, -5, -3, -2, 0, 1, 3, 4, 6, 8, 10, 11,
            13, 14, 14, 14, 14, 13, 12, 10, 7, 5, 2, 0, -2, -5, -7, -9, -10, -12, -12, -13,
            -13, -13, -12, -12, -11, -10, -9, -7, -6, -4, -3, -1, 0, 1, 3, 4, 6, 7, 8, 9,
            10, 11, 12, 13, 13, 13, 13, 12, 11, 9, 7, 5, 3, 0, -2, -4, -6, -9, -10, -12,
            -13, -14, -14, -14, -14, -13, -12, -11, -10, -9, -7, -5, -3, -2, 0, 1, 3, 5, 6, 8,
            9, 11, 12, 13, 14, 15, 15, 15, 15, 14, 13, 11, 9, 6, 4, 1, -1, -4, -7, -9,
            -12, -13, -15, -16, -16, -16, -16, -15, -14, -13, -11, -10, -8, -6, -4, -2, 0, 1, 3, 5,
            7, 8, 10, 11, 12, 13, 14, 15, 15, 15, 15, 14, 13, 12, 10, 8, 5, 2, 0, -3,
            -6, -9, -12, -14, -15, -17, -17, -17, -17, -16, -15, -14, -12, -10, -9, -7, -5, -3, -1, 1,
            3, 5, 7, 9, 11, 12, 14, 15, 16, 17, 17, 18, 17, 17, 16, 14, 11, 9, 6, 2,
            0, -4, -7, -10, -13, -15, -17, -19, -19, -20, -19, -18, -17, -16, -14, -12, -9, -7, -4, -2,
            0, 3, 5, 7, 9, 11, 12, 13, 14, 14, 15, 15, 15, 14, 14, 13, 12, 10, 9, 7,
            5, 2, 0, -2, -5, -7, -10, -12, -13, -15, -16, -16, -16, -15, -15, -13, -12, -11, -9, -8,
            -6, -4, -2, 0, 1, 3, 5, 7, 8, 10, 10, 11, 11, 11, 11, 11, 11, 11, 10, 10,
            9, 8, 7, 6, 4, 3, 1, -1, -3, -5, -7, -8, -10, -11, -11, -12, -12, -12, -12, -11,
            -10, -10, -9, -8, -7, -6, -4, -3, -1, 0, 2, 4, 5, 7, 8, 8, 9, 9, 9, 9,
            9, 8, 8, 7, 7, 6, 6, 5, 4, 4, 3, 3, 2, 1, 0, 0, -2, -3, -5, -7,
            -8, -10, -11, -12, -13, -13, -13, -13, -12, -11, -10, -9, -7, -5, -3, -1, 0, 2, 4, 5,
            7, 8, 9, 10, 10, 10, 10, 10, 10, 10, 10, 11, 11, 11, 11, 11, 10, 9, 7, 5,
            2, -1, -4, -8, -11, -14, -17, -19, -20, -21, -20, -20, -19, -17, -15, -13, -10, -8, -5, -3,
            -1, 1, 3, 5, 7, 8, 10, 11, 12, 12, 13, 14, 14, 15, 15, 16, 16, 16, 16, 15,
            14, 13, 10, 7, 3, 0, -5, -9, -14, -18, -21, -23, -25, -26, -25, -24, -23, -21, -18, -15,
            -12, -9, -5, -2, 0, 2, 5, 7, 9, 10, 12, 13, 14, 14, 15, 16, 16, 17, 18, 19,
            19, 19, 19, 18, 16, 13, 10, 6, 2, -2, -7, -12, -17, -21, -25, -27, -28, -29, -28, -26,
            -24, -21, -18, -15, -11, -8, -4, -1, 2, 4, 7, 9, 11, 13, 14, 15, 16, 16, 16, 16,
            17, 17, 17, 18, 18, 18, 17, 16, 13, 11, 8, 4, 1, -3, -7, -11, -15, -19, -22, -25,
            -26, -27, -26, -25, -23, -21, -18, -15, -12, -8, -5, -2, 0, 3, 5, 7, 9, 11, 12, 13,
            14, 14, 15, 15, 16, 17, 18, 19, 19, 19, 19, 18, 16, 13, 10, 7, 3, -1, -5, -10,
            -14, -18, -21, -24, -26, -27, -27, -26, -24, -22, -19, -16, -12, -9, -6, -3, 0, 2, 5, 6,
            8, 9, 10, 11, 12, 13, 13, 14, 15, 16, 17, 17, 18, 18, 17, 16, 14, 12, 10, 7,
            4, 1, -2, -5, -9, -13, -17, -20, -22, -24, -25, -25, -24, -22, -21, -18, -15, -12, -9, -5,
            -2, 0, 3, 5, 7, 9, 10, 11, 11, 12, 12, 12, 12, 13, 13, 13, 14, 14, 15, 15,
            14, 14, 13, 12, 10, 8, 5, 2, -1, -5, -9, -13, -17, -21, -24, -25, -26, -26, -25, -23,
            -21, -18, -14, -11, -7, -4, -1, 1, 4, 6, 7, 9, 10, 10, 11, 11, 12, 12, 12, 12,
            13, 14, 15, 16, 16, 17, 17, 16, 15, 13, 11, 8, 5, 1, -3, -7, -12, -17, -21, -25,
            -27, -28, -28, -27, -26, -23, -20, -17, -13, -9, -6, -2, 1, 4, 6, 8, 10, 11, 11, 12,
            12, 12, 12, 12, 12, 13, 14, 15, 17, 18, 19, 20, 19, 18, 16, 13, 9, 5, 0, -4,
            -9, -14, -19, -23, -27, -29, -30, -30, -29, -27, -25, -21, -17, -13, -9, -5, -1, 2, 6, 8,
            10, 12, 13, 13, 13, 13, 12, 12, 12, 12, 12, 13, 15, 16, 18, 19, 20, 19, 18, 16,
            12, 8, 3, -1, -6, -11, -16, -20, -23, -26, -28, -29, -29, -28, -25, -23, -19, -16, -11, -7,
            -3, 0, 3, 6, 8, 10, 11, 11, 11, 11, 10, 10, 10, 10, 11, 12, 14, 16, 18, 20,
            22, 23, 22, 21, 18, 13, 9, 3, -2, -7, -12, -17, -21, -25, -28, -29, -30, -30, -28, -26,
            -23, -19, -14, -10, -6, -2, 1, 4, 7, 9, 10, 10, 11, 10, 10, 9, 9, 9, 9, 10,
            12, 14, 17, 19, 21, 23, 23, 22, 21, 17, 13, 8, 3, -2, -8, -13, -18, -22, -26, -28,
            -30, -30, -29, -28, -25, -22, -18, -13, -9, -5, 0, 2, 6, 8, 10, 11, 11, 11, 10, 10,
            9, 8, 8, 9, 10, 11, 13, 16, 18, 20, 21, 22, 21, 20, 17, 13, 9, 4, -1, -6,
            -11, -16, -21, -25, -28, -30, -30, -29, -28, -25, -22, -18, -13, -9, -5, -1, 2, 5, 7, 9,
            10, 11, 11, 10, 10, 9, 8, 8, 8, 9, 10, 12, 14, 17, 19, 20, 21, 22, 21, 18,
            15, 11, 6, 1, -4, -9, -14, -19, -24, -27, -29, -30, -30, -29, -26, -23, -20, -16, -11, -7,
            -3, 0, 3, 6, 8, 9, 10, 10, 10, 10, 9, 9, 8, 8, 9, 10, 12, 14, 16, 19,
            21, 22, 23, 22, 20, 17, 13, 8, 2, -3, -8, -14, -19, -23, -27, -29, -30, -30, -29, -27,
            -24, -21, -17, -12, -8, -4, 0, 2, 5, 7, 9, 10, 10, 10, 9, 9, 8, 8, 8, 8,
            9, 11, 13, 16, 18, 21, 22, 23, 22, 21, 18, 13, 8, 3, -2, -8, -14, -19, -23, -26,
            -29, -30, -30, -29, -27, -24, -21, -17, -12, -8, 0, 2, 5, 7, 9, 10, 10, 10,
        };
    }

    private static byte[] wave121() {
        return new byte[] {
            0, 0, 0, 0, 0, 0, 0, 0, 0, 1, 1, 1, 0, 0, 0, 0, 0, -1, -1, -1,
            -1, 0, 0, 0, 1, 0, 0, 0, 0, -1, -2, -2, -2, -1, 0, 0, 0, 1, 3, 3,
            3, 3, 2, 1, 0, 0, -1, -1, -2, -2, -1, 0, 0, 1, 0, 0, 0, -2, -3, -3,
            -3, -2, -1, 0, 0, 2, 3, 5, 5, 4, 3, 2, 1, 0, -1, -1, -1, -1, -1, -1,
            0, 0, -1, -2, -3, -4, -4, -3, -3, -2, 0, 0, 1, 1, 2, 4, 6, 7, 7, 5,
            4, 2, 0, -1, -2, -2, -2, -2, -2, -2, -1, -1, -2, -3, -4, -3, -3, -3, -3, -2,
            -1, 0, 0, 0, 2, 5, 7, 8, 7, 5, 4, 2, 0, 0, 0, 0, -1, -2, -3, -2,
            -2, -3, -4, -4, -3, -3, -3, -4, -4, -2, -1, 0, 1, 3, 6, 9, 11, 11, 8, 6,
            3, 1, 0, -1, -2, -4, -6, -8, -7, -5, -4, -4, -3, -1, 0, 0, -2, -4, -4, -4,
            -3, -2, 0, 4, 8, 12, 14, 14, 11, 8, 5, 2, 0, -2, -4, -7, -9, -10, -9, -7,
            -6, -5, -2, 0, 0, 0, -3, -4, -5, -4, -3, -1, 1, 6, 11, 15, 16, 14, 12, 9,
            5, 2, -1, -4, -7, -9, -11, -10, -8, -6, -4, -2, 0, 0, 0, -3, -5, -6, -5, -3,
            -1, 1, 4, 8, 12, 14, 13, 11, 9, 6, 2, 0, -3, -5, -6, -5, -5, -4, -2, -1,
            -1, -1, -2, -4, -6, -8, -9, -8, -5, -2, 0, 1, 5, 9, 10, 9, 8, 8, 7, 5,
            3, 1, 0, 0, 0, 1, 2, 3, 2, 0, -2, -5, -8, -11, -14, -16, -15, -11, -7, -4,
            0, 5, 10, 13, 11, 10, 10, 9, 6, 4, 2, 2, 3, 3, 4, 6, 7, 5, 0, -5,
            -9, -13, -16, -18, -19, -18, -13, -8, -4, 0, 6, 14, 17, 16, 13, 11, 9, 5, 3, 2,
            2, 2, 1, 2, 5, 5, 2, -3, -6, -10, -14, -16, -17, -17, -15, -12, -7, -2, 2, 9,
            16, 20, 19, 15, 12, 7, 2, 0, -2, -2, -1, -1, 0, 4, 5, 2, -2, -5, -5, -8,
            -11, -14, -15, -15, -13, -9, -4, 1, 8, 15, 19, 19, 15, 12, 7, 2, 0, -1, -1, 0,
            0, 0, 3, 4, 0, -4, -7, -7, -8, -9, -11, -12, -12, -11, -10, -7, -2, 4, 11, 16,
            17, 15, 12, 9, 4, 0, 0, 0, 2, 2, 3, 7, 7, 3, -3, -7, -7, -9, -11, -12,
            -13, -13, -13, -13, -10, -7, -1, 5, 11, 14, 13, 11, 10, 8, 5, 3, 4, 6, 7, 9,
            12, 12, 8, 1, -3, -6, -9, -13, -16, -18, -18, -19, -18, -16, -13, -7, 1, 8, 12, 12,
            11, 12, 11, 9, 7, 6, 8, 9, 11, 14, 14, 12, 7, 1, -4, -10, -16, -20, -22, -22,
            -22, -20, -15, -12, -7, 1, 9, 13, 11, 9, 8, 7, 5, 4, 6, 8, 10, 13, 16, 17,
            16, 12, 7, 1, -8, -17, -22, -25, -26, -26, -22, -18, -14, -7, 1, 10, 14, 12, 9, 7,
            4, 2, 1, 4, 9, 12, 16, 20, 22, 21, 16, 12, 5, -4, -16, -24, -29, -30, -31, -28,
            -25, -19, 1, 10, 14, 12, 9, 7, 4, 2,
        };
    }

    private static byte[] wave122() {
        return new byte[] {
            0, 3, 2, 1, 0, -2, -3, -3, -2, 0, 2, 3, 3, 2, 0, -2, -3, -3, -3, -1,
            3, 5, 5, 3, 0, -3, -5, -4, -3, -1, 3, 6, 6, 3, 0, -3, -5, -5, -4, -3,
            1, 6, 7, 4, 0, -2, -5, -4, -4, -4, -2, 4, 8, 6, 3, 0, -3, -6, -5, -4,
            -2, 1, 7, 7, 4, 2, -1, -5, -6, -6, -4, -2, 3, 9, 6, 3, 2, -1, -6, -6,
            -6, -4, -1, 6, 9, 6, 3, 0, -3, -6, -6, -6, -2, 0, 6, 7, 4, 3, 2, -3,
            -6, -8, -6, -2, 0, 7, 8, 4, 4, 3, -3, -7, -8, -8, -3, 0, 9, 9, 6, 6,
            1, -6, -9, -9, -7, -2, 3, 12, 9, 4, 1, -1, -7, -6, -8, -5, 0, 3, 10, 6,
            2, 0, 0, -3, -5, -9, -3, 0, 3, 7, 4, -2, 0, 3, 0, -3, -5, -3, 0, -1,
            0, 0, -2, 4, 7, 5, 2, -2, -4, -3, -7, -7, -3, 0, 9, 14, 9, 5, -2, -9,
            -9, -14, -12, 0, 6, 13, 18, 11, 4, -5, -14, -14, -16, -10, 4, 13, 15, 18, 11, 3,
            -8, -19, -18, -16, -6, 9, 15, 14, 17, 12, 3, -12, -25, -21, -12, 0, 14, 16, 12, 17,
            12, 0, -17, -27, -19, 0, 14, 16, 12, 17, 12, 0, -17,
        };
    }

    private static byte[] wave123() {
        return new byte[] {
            1, 8, 14, 20, 27, -31, -24, -17, -11, 1, 8, 14, 20, 27, -31, -24, -17,
        };
    }

    private static byte[] wave124() {
        return new byte[] {
            31, 31, 31, 31, 31, -31, -31, -31, -31, -31, -31, -31, -31, -31, -31, 31, 31, 31, 31, 31,
            31, 31, 31, 31, -31, -31, -31,
        };
    }

    private static byte[] wave125() {
        return new byte[] {
            31, 31, 31, -31, -31, -31, -31, -31, 31, 31, 31, 31, -31, -31, -31, -31, -31,
        };
    }

    private static byte[] wave126() {
        return new byte[] {
            0, 3, 4, 7, 9, 12, 15, 18, 21, 23, 26, 29, 31, 31, 28, 25, 20, 16, 12, 9,
            6, 4, 4, 4, 4, 5, 4, 4, 5, 7, 9, 13, 14, 11, 6, -2, -14, -23, -24, -17,
            -10, -7, -8, -12, -13, -11, -7, -6, -8, -13, -18, -22, -24, -23, -21, -20, -17, -15, -12, -7,
            -3, 0, 0, -1, 0, 1, 2, 0, 0, -3, -5, -6, -6, -5, -5, -6, -8, -11, -12, -10,
            -8, -4, -2, 0, 3, 4, 7, 9, 12, 15, 18,
        };
    }

    private static byte[] wave127() {
        return new byte[] {
            5, 21, 31, 31, 22, 15, 18, 23, 24, 23, 19, 14, 5, 0, -5, -8, -9, -7, -7, -6,
            -5, -2, -1, -2, -4, -5, -7, -8, -11, -11, -7, -3, -1, -2, -5, -11, -19, -26, -28, -25,
            5, 21, 31, 31, 22, 15, 18, 23,
        };
    }

    private static byte[] wave128() {
        return new byte[] {
            0, 2, 12, 19, 22, 24, 27, 31, 25, 4, -21, -27, -12, -11, -26, -31, -20, -14, -15, -8,
            0, 2, 12, 19, 22, 24, 27, 31,
        };
    }

    private static byte[] wave129() {
        return new byte[] {
            1, 17, 31, 21, 3, -5, -24, -25, -10, 1, 17, 31, 21, 3, -5, -24, -25,
        };
    }

    private static byte[] wave130() {
        return new byte[] {
            0, 0, 0, 0, 1, 2, 3, 4, 5, 6, 7, 8, 9, 11, 13, 14, 16, 18, 19, 21,
            23, 24, 26, 27, 27, 28, 28, 27, 27, 26, 25, 23, 21, 18, 16, 13, 11, 9, 6, 3,
            1, 0, -2, -4, -5, -7, -8, -9, -10, -10, -10, -10, -10, -9, -9, -8, -7, -6, -5, -3,
            -1, 0, 1, 2, 3, 4, 5, 6, 7, 7, 7, 8, 8, 8, 7, 7, 7, 7, 6, 6,
            5, 5, 4, 4, 3, 2, 2, 2, 1, 1, 1, 1, 1, 1, 1, 1, 2, 2, 3, 3,
            3, 3, 4, 4, 5, 5, 5, 5, 5, 5, 5, 5, 5, 5, 5, 4, 4, 4, 3, 3,
            2, 2, 1, 0, 0, 0, -1, -3, -4, -6, -8, -10, -12, -14, -17, -19, -21, -23, -25, -27,
            -28, -29, -30, -31, -31, -30, -30, -28, -27, -27, -26, -24, -22, -20, -18, -17, -16, -14, -13, -12,
            -10, -8, -7, -7, -6, -5, -4, -2, -1, -1, 0, 0, 0, 0, 1, 2, 3, 4,
        };
    }

    private static byte[] wave131() {
        return new byte[] {
            1, 4, 7, 12, 18, 22, 27, 30, 31, 31, 29, 25, 20, 14, 9, 3, -1, -5, -9, -11,
            -13, -13, -12, -10, -7, -4, -1, 1, 4, 5, 6, 7, 7, 7, 6, 5, 4, 4, 2, 2,
            1, 0, 0, 1, 1, 2, 3, 4, 6, 7, 7, 7, 7, 7, 6, 6, 5, 3, 1, -1,
            -5, -10, -15, -20, -23, -27, -28, -28, -27, -25, -23, -21, -18, -16, -14, -12, -10, -8, -7, -6,
            -5, -4, -3, 1, 4, 7, 12, 18, 22, 27, 30,
        };
    }

    private static byte[] wave132() {
        return new byte[] {
            3, 16, 24, 28, 26, 18, 11, 10, 11, 13, 12, 6, -2, -13, -23, -30, -31, -30, -26, 3,
            16, 24, 28, 26, 18, 11, 10,
        };
    }

    private static byte[] wave133() {
        return new byte[] {
            4, 22, 31, 27, 13, -6, -19, -24, -24, 4, 22, 31, 27, 13, -6, -19, -24,
        };
    }

    private static byte[] wave134() {
        return new byte[] {
            3, 11, 18, 25, 30, 31, 28, 22, 14, 7, 0, -6, -10, -12, -11, -7, -1, 3, 8, 10,
            10, 9, 6, 3, 0, -3, -7, -9, -11, -12, -13, -13, -13, -14, -14, -15, -15, -15, -15, -12,
            3, 11, 18, 25, 30, 31, 28, 22,
        };
    }

    private static byte[] wave135() {
        return new byte[] {
            0, 28, 22, -10, 0, 28, 22, -10, 0, 28, 22, -10, 0, 28, 22, -10,
        };
    }

    private static byte[] wave136() {
        return new byte[] {
            7, -12, -11, -10, 0, 13, -3, -4, 0, -2, 3, 10, 6, -8, -8, 3, 7, -7, 7, 2,
            -11, -1, -3, 11, -8, -6, 7, -11, -8, 9, 19, -12, -7, 4, -7, 11, 0, -2, 2, -18,
            2, 18, -13, 3, 1, -14, 16, -15, 1, 18, -18, 7, 7, -7, 8, 2, -6, 3, -3, -9,
            2, 11, -7, -8, 7, -6, -1, 3, 2, -1, -3, 11, -11, -7, 5, 0, 2, -3, 0, -6,
            0, 9, 1, -23, 9, 9, -12, 18, 4, -11, -2, 5, 2, -5, -1, 12, -4, -11, 1, 4,
            0, 2, -4, 1, -9, 4, 11, -14, -6, 2, -5, 8, 7, -8, -3, -7, 2, 7, 0, 5,
            7, -7, 3, 3, -10, 17, -6, -7, 7, -15, 7, 2, -13, 4, -12, 0, 12, -14, 2, -2,
            6, -8, 0, 17, -11, -7, 14, 2, -9, -1, 14, 3, -11, 10, -5, -4, -3, -6, 10, -11,
            -4, -2, -6, 0, -8, 3, 1, -1, 1, 0, 3, 0, -3, 7, 9, 0, 10, 13, 0, -19,
            6, -2, 0, -5, 0, -4, -6, -3, -6, 7, -9, 0, -2, 8, -8, 5, -3, -4, 14, -4,
            3, 22, 3, -11, 1, -4, 11, -5, 0, 14, -21, -6, 23, -12, -13, 12, -3, 7, 1, -10,
            0, -6, 1, 9, -4, -3, 1, 7, -6, -5, -2, 3, -5, 10, 3, -8, 12, -12, 1, -11,
            6, 6, 8, 0, -18, -3, 4, 23, -15, -6, 12, -10, -2, 12, -6, -5, 0, 5, 2, 0,
            9, -14, -1, -6, 2, 11, -8, 5, -1, -16, 11, 1, -3, -4, -4, 15, -18, 0, 18, -17,
            -3, 6, 6, -11, 0, 14, -23, 4, 9, -9, 8, -5, 0, 8, -5, 0, -2, 4, 6, -7,
            3, -3, 2, -10, 5, 7, -18, -6, 12, 8, -21, -14, 23, 0, -16, 9, 6, 0, -6, 12,
            0, -20, 5, 21, -15, -7, 3, -4, -3, 4, -3, -10, 6, 3, -6, 0, -3, 11, -10, -3,
            12, -15, 15, 8, -7, -7, -4, 20, -2, -3, 2, -5, 3, 8, -2, -5, -9, 0, 15, -11,
            -4, -8, 0, 6, -16, -1, -3, 8, 5, -22, -7, 5, 19, -5, 6, -4, -9, 22, 8, -13,
            -5, 12, 12, -11, 1, 4, -26, 10, 13, -12, -6, -6, 16, -9, -13, 9, 3, 0, 1, 1,
            0, -8, 19, -2, -12, 5, 7, 3, -4, -7, -4, -5, -2, 12, -10, -4, -10, 0, 14, -11,
            -9, 12, 9, -6, -8, 17, 2, -1, -9, 8, 9, -23, 21, 0, -20, -3, 0, 12, -12, 4,
            2, -11, -2, 2, 12, -6, -16, 12, 12, -13, 4, 0, -4, 1, -3, 11, -8, -1, 7, -4,
            -5, 0, -6, 7, 6, -14, -8, 14, -6, 0, -1, 5, 13, -14, 8, 0, -13, 6, 3, -2,
            -12, -3, 19, -11, -1, -6, -15, 12, 12, -5, -12, 9, -9, -1, 23, -6, 0, -1, 8, -5,
            -8, 6, 2, -4, -11, 11, 8, -20, 15, 3, -18, -2, 11, 18, -18, -10, 13, -2, 1, -2,
            -2, 7, -12, 3, 0, -9, 4, -8, 1, 12, -15, 0, 16, -5, -6, 0, 12, 1, -6, 2,
            0, -11, 8, 4, -11, -3, 2, 2, 3, -17, 8, 10, -16, 10, -2, 3, -16, 3, 19, -16,
            -7, 12, -12, -4, 11, -6, -5, 9, 0, -12, 9, 8, -7, 2, 1, -4, 0, 7, -3, -9,
            -6, -6, 0, -1, 3, -1, -1, -15, 7, 0, 2, 0, -3, 0, -2, 13, 0, -4, 10, -8,
            2, 5, -2, -5, -6, 2, -2, -13, 16, 4, -21, 1, -7, 10, -9, 7, 6, -14, 6, 21,
            -4, -12, 8, 5, -6, 2, -4, -6, -1, -5, 8, -8, -24, 14, 21, -23, -6, 8, 0, -2,
            -5, 5, 1, 0, -8, 15, 0, -15, 12, 11, -8, -6, 3, 9, -5, -5, 6, -2, -5, 1,
            0, 4, -13, -3, 25, -16, -3, 7, 12, -14, -12, 24, 0, -20, 6, 8, -22, 0, -4, 6,
            0, -18, 8, 5, -3, 2, -3, 3, 10, -5, 7, 4, -1, -9, 4, 15, -11, -4, -1, 5,
            -4, -11, -5, 5, -11, -11, 7, -7, 0, -2, -3, 3, 0, 0, 3, 8, -1, -15, 15, 1,
            0, -1, 4, -8, 6, -3, -7, 9, -17, 12, 8, -14, -6, 1, 7, -1, -11, 10, -3, 0,
            12, -4, -12, 12, -1, -4, 3, -1, -7, 1, 2, -5, -9, 6, 13, -7, -10, -10, 24, -11,
            -9, 10, 0, -11, 6, 8, -3, -5, -8, 13, 9, -11, -7, 11, 11, -9, 5, 3, -2, 6,
            1, 10, -8, -19, 10, 8, -17, -5, 6, 2, -22, 4, 3, -14, 0, -1, 16, -15, -2, 27,
            -5, -12, 7, 8, -1, 6, 3, -10, 6, 0, 3, -5, -4, 5, 3, -2, -5, -7, 0, 1,
            0, -14, 2, -3, 1, 6, -17, -4, 12, 4, 1, 0, -1, 4, 4, 9, 0, 8, -1, 4,
            -1, -3, -16, 7, -2, -10, -5, 1, 2, -4, -16, 8, -3, -9, 18, 15, -15, -11, 25, -3,
            -2, 5, 7, -3, -10, 11, 6, -19, 4, 6, -6, -5, 3, -3, -13, 3, -10, 1, -2, 4,
            0, 0, 0, -11, 5, 8, 0, 20, -14, 10, 0, -2, -5, -3, -1, 0, 6, -9, 0, -4,
            14, -6, -9, 7, 7, 0, 0, 11, -12, -14, 25, -16, -1, 7, -15, 0, 0, -2, -15, 2,
            14, -2, -16, 12, 8, -4, -3, 9, -5, 0, 1, 10, 0, -23, 8, 14, -20, 10, 8, -11,
            -17, 14, 5, -17, 4, 8, -8, 1, 7, -8, 9, -5, 7, -8, 12, -6, -1, -5, -5, -8,
            9, -2, 4, 0, -22, 17, 0, -11, 6, 8, -4, -3, -1, 5, -20, 0, 5, -7, -1, 12,
            -10, -6, 14, 4, -5, 6, 27, -19, -1, 16, -3, -7, 4, 5, -3, -16, 16, -3, -12, -8,
            6, -6, -7, 9, 5, -14, -7, 15, -5, -17, 12, 4, -5, 10, -1, -6, 1, 23, -2, -4,
            9, 0, 1, 11, -3, -8, -1, 5, 7, -20, 2, 1, -9, -17, 5, 2, -24, 19, 4, -25,
            6, 19, 6, -9, 0, 19, -1, -5, 18, -3, -23, 15, 12, -12, -11, 10, -7, -9, 0, -5,
            0, 0, 2, -3, -12, 17, 1, -2, 7, -8, 10, -2, 5, 3, -14, 9, 7, -6, -3, 10,
            -7, -23, 15, 0, -24, -3, 25, -14, -14, 15, 1, -14, 10, 4, -10, 9, 8, -4, -6, 6,
            4, 1, -9, 1, 0, -3, -3, 4, -10, -3, 8, -1, -2, 7, 0, -18, 18, 0, -7, 4,
            10, -17, 13, -13, 8, 5, -17, 15, 2, -3, -5, 7, 0, -11, 2, 3, -12, 12, -13, -5,
            -3, 4, -6, 0, 10, -12, 2, 6, -5, 10, -14, 11, 5, -12, 4, 18, -21, -3, 20, -5,
            -15, 15, 7, -10, -19, 3, 2, -7, 1, -6, -4, -2, -2, 1, 0, -4, 2, 17, 1, -2,
            14, -6, 12, 0, -11, 7, 2, -3, -19, 7, -17, -4, 20, -16, -15, 0, 7, -5, -4, 0,
            -6, 12, 6, 0, 8, -8, 11, 6, -1, 7, 6, -1, 0, -9, -4, -10, 0, 6, -13, -25,
            11, -1, -5, -15, 0, 7, -2, -2, 10, 0, -5, 18, -3, 2, 4, 1, 12, -4, -12, 12,
            1, 5, -5, -16, 13, -16, 6, -6, -16, 11, -20, 10, -8, -10, -4, 3, 0, -11, 10, 12,
            -9, -3, 9, 2, -3, 20, 0, -2, 13, 0, -9, 4, -2, -4, 8, -3, 0, -15, -1, 7,
            -20, -1, 0, -4, 2, -11, 13, 0, -4, 7, 6, 0, 0, 21, -3, 1, 4, -8, 5, 5,
            -17, -5, -4, -5, -12, -13, -5, -13, -7, 0, 10, -5, 9, 7, -5, 1, 12, -4, 13, -8,
            2, 3, -10, 17, -9, -13, 2, -9, 13, -3, -17, 12, -18, 1, 17, -11, -12, 17, 5, -16,
            8, 10, -12, 8, 1, -13, 15, -13, 10, -12, 1, 0, -2, 6, 3, -19, 7, 2, 12, -11,
            -2, 2, -12, 17, -17, 3, 6, -16, 11, 11, -24, 20, -10, -4, 2, 10, -8, -2, 0, 3,
            0, 0, -2, 0, 0, -7, 18, -6, 0, 2, 5, -17, -2, 6, 11, -12, -9, 0, -3, 4,
            0, 1, -11, 5, 0, 18, -8, -1, 9, -10, 17, -6, -4, 11, -8, 4, -2, -19, 21, -8,
            -5, -3, -7, 0, 3, -2, -9, 1, 1, 7, 2, -4, 1, 8, 1, -4, 1, 9, -1, 2,
            -5, -4, -3, -8, 1, 8, -17, -5, 12, -8, 0, -4, 9, 4, -3, -10, 18, 0, 1, 10,
            -10, 0, -8, 17, -1, -12, -4, 11, -16, 1, 7, -10, 0, -4, 0, 9, -6, 13, -2, -12,
            0, 0, 14, -8, 7, -12, -10, 17, -4, 2, -3, 2, -3, -2, -5, 18, -16, 11, -14, 0,
            24, -10, 0, 9, -14, 10, -4, 5, 7, -24, 7, 1, -15, 0, -9, -2, 3, -15, 6, -8,
            6, 3, 0, 1, 0, 6, 3, 0, 7, -8, 11, -1, 0, -2, -5, 0, 1, -17, -10, -2,
            8, -12, -8, 5, -15, 13, 11, -12, 4, -4, 9, 0, 0, 12, -7, 7, -2, 0, 2, -3,
            -2, -2, -5, -15, 7, 9, -19, -5, -4, 6, 4, -3, 0, 0, -7, 19, 1, -1, 0, 3,
            12, -2, 0, -1, 3, -5, -7, 6, -3, -8, 3, -6, 12, -19, -6, 22, -20, -7, 5, 8,
            -7, -6, 9, -5, 4, 1, 3, 4, -9, 0, 23, -14, 1, -8, 1, 6, -5, 4, -10, -6,
            0, -9, 17, -14, 1, 9, -12, 13, -5, 4, 11, -1, -8, 1, 12, 7, -15, 9, -6, -15,
            27, -14, -5, 7, -11, 1, 16, -20, 6, -14, 10, 4, -11, -6, 15, -8, -4, 11, -6, 2,
            0, 20, -12, -6, 4, 3, -3, -4, 0, 9, -5, 3, -1, -13, 14, -6, 0, 10, -19, 8,
            3, 9, -15, 14, -17, 2, 7, -5, -21, 21, -5, -9, 9, 1, 3, 10, -18, 9, -6, 12,
            1, 9, -11, -15, 3, 9, 2, -25, 8, 11, -26, 0, 4, -7, -1, -1, 12, -11, 3, 13,
            -4, 2, -1, 0, 17, 1, -18, 23, -18, 4, 0, -1, -19, 5, -9, -1, -7, -9, 18, -3,
            -14, 11, 1, -9, 24, -9, 6, -9, 12, 6, 0, -9, 8, -2, -3, -2, -1, 0, -20, 2,
            -2, -21, -1, 17, -12, -7, -8, 1, 15, -11, 3, 17, -6, 6, 7, 1, 10, -19, 16, 2,
            -12, 13, -12, 10, -13, -8, -3, 0, -2, -3, -13, -6, -5, 1, 20, -23, 9, 8, 7, -9,
            14, 4, -14, 15, 8, -7, 2, 1, 8, -14, -6, 9, -12, 0, 11, -14, -2, 0, 0, 0,
            -5, 5, 8, 0, -23, 26, -11, -11, 27, -16, -1, 8, -2, 16, -12, -8, 18, -23, 13, -7,
            9, -10, 0, -8, 6, 4, -1, -8, 3, 0, -9, 8, 4, -1, -18, 16, 7, -12, -1, 15,
            -12, -15, -1, 30, -16, -2, 10, -11, 2, 1, 2, -5, -2, -2, 8, -9, 5, 6, -3, -4,
            14, -8, -6, 5, 20, -16, -6, 10, 16, -9, -2, 6, 5, -12, -3, 26, -31, 3, 3, -8,
            3, -3, -1, 0, 1, -1, -8, 5, 9, -14, 5, 10, -9, 0, 20, 0, -5, -5, 24, -15,
            -12, 19, -1, -1, -8, 12, -15, -5, 12, -8, -16, -2, 12, -2, -4, 0, 7, -18, 17, 5,
            -4, -8, 20, -3, 4, -21, 20, -3, -14, -5, 11, -13, 0, 4, -25, 12, -13, 16, 1, 0,
            -7, 11, 6, 6, -13, -3, 14, -11, 7, -9, 8, -9, -11, 15, -6, -25, 19, 5, -13, -7,
            18, -2, -10, 15, -11, 2, -2, 24, -12, -3, 1, 8, -9, 4, -3, 8, -11, 0, 8, -16,
            -2, 10, -10, -4, -5, 1, 8, -14, 7, 1, 0, -1, -3, 10, -27, 14, -4, 4, 0, -11,
            -8, 13, -8, 0, -7, 19, -5, -7, 15, -6, -7, 9, -1, 1, -2, 6, 4, -12, 18, -5,
            -8, 3, 13, -9, -7, 3, -4, 1, -21, 17, -8, -9, 4, 10, -17, 2, 7, -4, 0, -3,
            14, -9, -12, 12, -9, -1, 2, 0, 3, -8, 2, 0, 10, -4, 5, -3, 11, -10, 1, 9,
            -1, -9, 4, 6, -10, 15, -24, 19, -9, -13, 14, -5, -16, 20, -22, 9, -4, 0, 8, -21,
            8, 5, 1, -6, 15, 0, -11, 2, 24, -12, -2, 2, -6, 5, -7, -1, 8, -20, -1, -10,
            12, -7, -3, 10, -10, 1, -2, 10, 4, -7, -2, 19, -10, -4, 18, -24, 3, 2, -2, 0,
            10, -20, 23, -18, -2, 17, -10, -1, 3, -2, 4, -16, 14, -5, -12, 8, -5, 3, -13, 5,
            6, -16, 7, 5, 1, -11, 19, -11, 4, -3, 1, -6, 23, -19, 13, 5, -29, 9, 6, -14,
            17, -18, 0, 2, -17, 24, -17, 9, -12, 8, 8, -2, 3, 5, -8, 4, 5, 8, 0, -12,
            18, -15, 2, -1, 7, -11, -9, 1, 1, -7, 7, -8, -5, 2, -6, 26, -22, 8, 1, 3,
            -2, 5, 1, 2, -13, 13, -8, -1, -5, 6, 1, -21, 7, 3, 0, -5, -4, 1, 1, -3,
            6, -15, 4, -3, 9, 2, -17, 19, -2, -1, 10, -7, -6, 17, -14, 6, 2, -2, -4, 17,
            -19, -7, 10, -13, 8, -17, 13, 5, -11, 8, -9, -1, 5, -6, 8, -8, -5, 23, -21, 18,
            -9, 10, -8, 7, 4, -3, -5, 19, -31, 7, -6, 1, 8, -12, -11, 11, 9, -1, 0, 1,
            8, -15, 27, -20, 17, -10, -10, 1, -4, 0, 14, -6, -23, 21, -3, 3, 1, 0, -11, -1,
            11, 6, -12, 6, -19, 5, 6, -15, 11, -11, -6, -11, 17, -8, 11, -10, 13, -9, 11, 12,
            2, -5, 0, 7, -8, 15, -7, -9, -7, -3, -7, 10, -17, -9, 0, 1, -12, 8, 4, 1,
            -4, 10, 7, -7, 13, 1, 0, -12, 11, 12, -13, 1, 5, -7, -2, 4, -11, 0, -4, -8,
            19, -18, -5, 3, -5, 3, -7, -1, 0, 1, 4, -5, 7, 3, 0, 9, 13, -7, 5, 9,
            -6, -12, 16, -8, 1, -14, -8, 4, -12, 3, -3, -16, -3, 10, -9, 4, -1, 9, -16, 20,
            -4, 6, -1, 0, 13, -13, 8, 5, -4, -12, 20, -19, 12, -16, 17, -8, -12, 1, 3, -5,
            0, -16, 21, -5, -8, 17, -12, 0, -1, -2, -1, 18, -15, 1, 17, 0, -2, -4, 5, 2,
            -4, 0, 6, -15, 3, -24, 22, -22, 2, 8, -9, 1, 6, -13, 6, 6, -10, 4, 6, 14,
            -16, 9, -8, 7, -11, 22, -4, -4, -12, 14, 2, -16, 6, 0, -22, -1, 9, -10, -12, 9,
            -6, -11, 8, 17, 4, -5, 11, -11, 15, 12, -4, 8, -19, 9, 0, -3, 0, -3, -1, -4,
            0, 13, -21, 0, 18, -25, 19, -10, 10, -6, 0, 6, -14, -1, 25, -13, -3, -3, 7, -7,
            3, 3, -11, 2, 0, 12, -16, -11, 22, -5, -9, 17, -12, 5, -2, 8, -5, -16, 12, 8,
            -8, -1, 12, -19, 10, -3, 13, -15, 13, 0, -4, -9, 2, 17, -29, 15, -10, -3, 21, 0,
            -14, 0, -14, 24, -19, 20, -5, -1, -4, -2, 13, -8, 0, 3, -8, -7, 11, -4, 13, -29,
            16, 2, -5, 13, -2, -2, -6, 11, -6, 13, 0, 0, -14, 13, -9, 0, -2, 5, -17, -5,
            -2, 24, -17, -11, 10, 8, -12, 8, 11, -14, 4, 4, 3, -1, 19, 2, -7, 4, -5, -13,
            18, -16, 0, -4, -8, 16, -18, 4, -5, 0, 0, 0, 0, 3, -3, 9, 2, -11, 3, 7,
            10, -24, 16, 0, -17, 19, 5, -25, 8, 9, -7, 8, 12, -13, -4, 2, -11, 0, 10, -11,
            11, -9, -21, 30, -10, -7, 6, -2, -2, -4, 17, -3, -11, -14, 16, 6, -3, 17, -1, -12,
            4, 25, -17, 7, -12, -3, -10, 8, -14, 10, -16, -10, -5, 4, 2, -5, 13, -8, -1, 4,
            18, 2, -1, 0, 12, 0, 13, -3, 0, -14, -2, -4, 10, -9, -14, 10, -9, -17, 8, 3,
            -17, -4, 17, -10, -2, 16, -11, 10, -3, 2, 13, 5, -8, -2, 2, -8, -2, 9, 0, -18,
            6, -4, -1, -17, 0, -8, 2, 5, -8, -1, 13, 7, -12, -11, -10, 0, 13, -3, -4,
        };
    }

    private static byte[] wave137() {
        return new byte[] {
            31, 31, 31, 31, 31, 31, 31, 31, 31, 31, 31, 31, 31, 31, 31, 31, 31, 31, -31, -31,
            -31, -31, -31, -31, -31, -31, -31, -31, -31, -31, -31, -31, -31, -31, -31, -31, -31, -31, -31, -31,
            -31, -31, -31, -31, -31, -31, -31, -31, -31, -31, -31, -31, -31, -31, 31, 31, 31, 31, 31, 31,
            31, 31, 31, 31, 31, 31, 31, 31, 31, 31, 31, 31, 31, 31, 31, 31, 31, 31,
        };
    }

    private static byte[] wave138() {
        return new byte[] {
            1, 4, 8, 11, 14, 17, 21, 24, 27, 31, -31, -28, -24, -21, -18, -15, -11, -8, -5, 1,
            4, 8, 11, 14, 17, 21, 24,
        };
    }

    private static byte[] wave139() {
        return new byte[] {
            1, 8, 14, 23, -31, -16, -10, 1, 8, 14, 23, -31, -16, -10, 1,
        };
    }

    private static byte[] wave140() {
        return new byte[] {
            -8, -11, -14, -16, -16, -14, -11, 31, 26, 21, 16, 10, 5, 0, -4, -8, -11, -14, -16, -16,
            -14, -11, 31,
        };
    }

    private static byte[] wave141() {
        return new byte[] {
            0, 1, -1, 3, 8, 8, 8, 12, 13, 13, 14, 15, 12, 12, 11, 11, 9, 8, 10, 11,
            7, 7, 11, 11, 8, 8, 8, 5, 3, 3, 1, 0, 0, 1, 1, 1, 3, 7, 7, 4,
            6, 9, 7, 5, 7, 5, 4, 6, 7, 6, 7, 9, 10, 9, 9, 11, 12, 8, 7, 9,
            8, 5, 7, 9, 6, 7, 11, 11, 9, 12, 14, 11, 9, 9, 10, 7, 3, 4, 5, 2,
            1, 4, 1, -1, 1, 0, -6, -7, -5, -11, -16, -17, -17, -20, -22, -23, -22, -24, -25, -23,
            -23, -27, -26, -23, -27, -31, -26, -24, -27, -26, -22, -20, -18, -14, -12, -10, -9, -6, -4, -4,
            -4, 0, 1, -1, 3, 8, 8, 8, 12,
        };
    }

    private static byte[] wave142() {
        return new byte[] {
            0, 15, 9, 8, 0, 7, 7, 14, 7, 9, 1, -6, -25, -31, -20, 0, 15, 9, 8, 0,
            7, 7, 14,
        };
    }

    private static byte[] wave143() {
        return new byte[] {
            1, 11, 1, 9, 8, 2, -31, 1, 11, 1, 9, 8, 2, -31, 1,
        };
    }

    private static byte[] wave144() {
        return new byte[] {
            0, 0, 0, 1, 0, 0, 0, 0, 0, 0, -2, -2, -3, -6, -3, 3, 28, 18, -12, 6,
            11, 5, -10, -9, -4, -17, 22, -12, 31, 12, -18, 0, 20, 9, -10, -8, -1, -7, 22, -12,
            31, 12, -18, 0, 20, 9,
        };
    }

    private static byte[] wave145() {
        return new byte[] {
            0, 0, 6, 12, 17, 22, 26, 29, 30, 31, 30, 29, 26, 22, 17, 12, 6, 0, -6, -12,
            -17, -22, -26, -29, -30, -31, -30, -29, -26, -22, -17, -12, -6, 0, 6, 12, 17, 22, 26, 29,
            30,
        };
    }

    private static byte[] wave146() {
        return new byte[] {
            0, 0, 22, 31, 22, 0, -22, -31, -22, 0, 22, 31, 22, 0, -22, -31, -22,
        };
    }

    private static byte[] wave147() {
        return new byte[] {
            3, 31, 21, -9, 2, 14, -4, -5, 1, 3, 31, 21, -9, 2, 14, -4, -5,
        };
    }

    private static byte[] wave148() {
        return new byte[] {
            0, 0, 0, 0, 0, 0, 0, -2, -11, -1, 8, 0, -1, 6, 3, 2, -4, -5, -3, 0,
            0, -5, 5, 24, 18, -6, -13, 3, -6, -31, -23, 7, 23, 23, 0, -9, 4, 17, 29, -3,
            -15, -14, -12, -22, -19, -7, 18, 11, 5, 16, 3, 2, -3, -11, -19, -7, 7, 0, 0, -1,
            7, 16, 12, 10, 6, 2, 0, -10, -29, -21, 0, 8, 20, 6, -3, -3, -4, -7, -2, 2,
            2, 3, -3, -9, -4, 9, 6, -1, -6, 2, 6, 2, 3, 0, 4, 11, 4, -5, -5, -1,
            -2, -10, -15, -3, 1, -1, -2, 1, 10, 12, 5, 2, 8, 8, 1, -2, -11, -20, -16, 0,
            5, 8, 4, 7, 5, 4, 7, 0, -8, -11, -11, -5, -3, -2, 3, 6, 7, 5, 0, 1,
            0, -2, -1, 1, 9, 8, 0, -7, -3, 0, -1, -7, -12, -11, -1, 8, 6, 0, 1, 7,
            5, -3, 0, 2, 0, -1, 0, 2, 4, 8, 7, 1, -5, -2, -7, -15, -19, -11, -2, -1,
            2, 5, 4, 6, 6, 8, 7, 10, 7, 0, -12, -14, -19, -17, -2, 17, 25, 21, 13, 4,
            3, 4, 3, -4, -11, -17, -19, -14, -9, -3, 3, 8, 12, 7, 0, -2, 0, -1, -5, 0,
            5, 6, 1, -7, -12, -8, 2, 10, 13, 12, 13, 10, 3, -3, -1, -3, -6, -9, -13, -15,
            -9, -2, -1, 0, 3, 5, 6, 4, 6, 5, 1, -5, -8, -6, -1, 2, 3, 2, 3, 4,
            2, 2, 2, -1, -3, -5, -5, -2, 4, 8, 7, 1, -1, -1, -4, -6, -5, -2, 3, 3,
            0, 0, 3, 5, 0, -2, -3, -4, -1, 2, 4, 4, 4, 0, -2, -5, -5, -4, -4, -1,
            0, 3, 4, 6, 6, 2, -3, 0, 1, 1, -3, -7, -8, -3, 0, 2, 3, 2, 4, 6,
            0, -2, -1, 0, 0, 0, 0, 3, 0, -2, -3, 0, 4, 6, 6, 6, 4, 0, -7, -8,
            -11, -10, -6, -3, 0, 4, 2, -3, -8, -5, 0, 11, 16, 14, 6, -2, -11, -13, -8, 1,
            5, 2, -2, -2, 2, 10, 16, 16, 10, 0, -9, -9, -10, -13, -13, -7, 0, 5, 7, 5,
            -1, -4, -4, -3, 0, 3, 4, 0, -7, -7, -2, 2, 3, 8, 9, 9, 9, 7, 2, 0,
            2, 0, -4, -8, -9, -7, -7, -5, -3, -3, 0, 3, 2, 0, 0, 1, 2, 2, 1, 2,
            0, -2, -3, -2, 0, 4, 7, 3, -1, -1, -2, -4, -1, 1, 5, 4, 2, 1, 0, -2,
            -2, -4, -6, -3, -1, -3, -2, 1, 4, 6, 5, 2, 0, -1, -1, 0, 1, 2, 3, 0,
            -3, -3, -2, -2, -1, 0, 1, 1, 2, 1, 1, 0, 2, 2, 1, 1, 0, -3, -5, -5,
            -3, 0, 2, 3, 2, 4, 6, 0,
        };
    }

    private static byte[] wave149() {
        return new byte[] {
            0, 0, 0, 0, -1, -4, -6, 9, -2, -1, 2, -4, -1, -6, -11, -3, -3, 2, 0, -14,
            0, 2, 4, 1, 11, 30, 19, 13, 11, -1, -8, 17, -3, -17, -30, -11, 2, -9, -19, -16,
            3, 10, 13, 1, -16, 3, 8, -10, -12, 2, 11, 11, 8, 3, 7, 2, 13, 11, 0, -2,
            9, 1, -21, -22, -10, -8, 9, 8, 2, -12, -9, 0, 4, -6, -3, 5, -10, -1, 6, 9,
            2, 5, 6, 4, 2, -1, 5, -1, -1, 2, 0, 7, 6, 9, -3, -6, -14, -27, 25, -31,
            -11, 2, 12, 15, 13, 3, 5, 19, 16, 12, 15, 25, 19, 6, 4, -1, -8, -11, -13, -13,
            -10, -8, -10, -19, -14, -8, -2, 2, 1, -3, -8, -8, 0, 10, 9, 10, 19, 18, 14, 1,
            0, -1, 1, 4, 3, 2, -3, -4, -5, -4, -5, -8, -10, -6, -5, -11, -7, -5, 1, -1,
            -2, 6, 16, 14, 5, 0, -3, 1, 3, 3, 2, 4, 4, 0, -4, -4, -3, 1, 1, 1,
            -7, -22, -28, -20, -11, -7, 0, 12, 12, 4, 3, 9, 10, 15, 23, 31, 24, 10, 0, -3,
            -11, -16, -15, -14, -12, -6, -9, -9, -7, -6, -4, -5, -7, 0, -2, -3, 2, 7, 6, 10,
            19, 22, 15, 5, 1, -1, -9, -9, -3, 0, 3, 5, 3, 0, -6, -12, -10, -8, -6, -5,
            -6, -1, 3, 3, 1, 3, 9, 8, 2, -5, -3, -1, 0, 0, 2, 6, 9, 6, 3, -1,
            -7, -5, -2, -3, -11, -20, -17, -10, -7, 0, 12, 12, 4, 3, 9, 10,
        };
    }

    private static byte[] wave150() {
        return new byte[] {
            0, 0, 0, 0, 0, 0, 0, 0, 0, 0, -1, -3, -6, 7, 5, -5, 5, 2, 0, -2,
            -6, -9, 0, -4, 3, -4, -10, 0, 4, -1, 7, 2, 29, 21, 14, 12, -3, -15, -4, 12,
            -9, -23, -24, -11, 6, -3, -24, -21, 1, 21, 13, 15, 0, 8, 22, 5, -5, -5, 0, -2,
            -8, -20, -31, -15, -12, 0, 6, 11, 15, 20, 15, 1, -6, -1, 7, 23, 30, 18, -3, -20,
            -15, -9, -11, -17, -11, -3, -12, -8, 0, 6, 7, 1, 3, 1, 2, 1, 2, 4, -2, 0,
            0, -7, -2, -3, -2, -4, 0, 0, -3, -1, -2, 3, 13, 16, 18, 11, 6, 9, 7, 3,
            -3, -6, -11, -18, -25, -16, -2, -1, -2, 3, 3, 5, 4, 1, 0, -1, -2, 1, 0, 2,
            10, 11, 1, -7, -11, -11, -6, -4, -10, -6, 1, 9, 12, 3, 0, 4, 15, 20, 21, 15,
            5, -4, -6, -9, -13, -17, -14, -10, -11, -1, -2, 3, 3, 5, 4, 1, 0,
        };
    }

    private static byte[] wave151() {
        return new byte[] {
            -1, 0, -5, 2, 3, 1, 0, -3, -5, -2, 3, -5, 0, 4, 0, 14, 13, 2, -9, -2,
            0, -18, 0, 15, -8, 0, 11, -1, -15, -21, -19, -9, 9, 13, 9, 15, 22, 25, 18, -1,
            -29, -31, -16, 10, 9, 1, 8, 0, -9, -27, -29, -8, 0, 13, 16, 19, 19, 14, 19, 8,
            -1, -9, -15, -19, -18, 0, 9, 12, -3, -13, -15, -21, -10, -4, 7, 17, 18, 21, 18, 23,
            3, -16, -15, -10, -5, -2, 1, 6, 0, -4, -8, -21, -25, -5, 8, 9, 10, 13, 15, 15,
            20, 6, -10, -7, -11, -15, 0, 8, 2, -1, -4, -10, -22, -17, -9, -7, 8, 18, 22, 15,
            12, 16, 3, -3, -5, -11, -10, -3, 3, -1, -2, -4, -10, -19, -15, -7, 8, 18, 22, 15,
            12, 16, 3,
        };
    }

    private static byte[] wave152() {
        return new byte[] {
            1, 5, 0, 0, 20, 19, -19, -25, 10, 16, -2, 0, -1, -17, -6, 12, 5, -2, -3, -8,
            0, 8, -5, -4, 15, 4, -8, 16, 26, -4, -14, 3, 4, -4, 0, 0, -15, -15, 9, 10,
            -23, -24, 7, 3, -9, 11, 10, -16, 0, 28, 12, 3, 10, -6, -10, 15, 16, 0, 4, -7,
            -28, -7, 16, -8, -26, -5, -1, -19, -2, 26, 6, -20, 1, 17, -4, -1, 26, 12, -9, 11,
            21, -5, -7, 7, -5, -14, -1, -3, -15, -8, 0, -4, -5, -3, -7, -6, 1, 4, 5, 15,
            14, -4, -1, 26, 21, -9, -4, 10, -8, -9, 15, 0, -29, -9, 9, -12, -18, -1, -7, -15,
            2, 13, 7, 8, 5, -2, 7, 24, 15, 1, 2, 1, -1, 9, 12, -12, -22, -5, -7, -23,
            -5, 9, -15, -20, 12, 10, -14, 1, 20, 0, -3, 23, 19, -5, 2, 20, 11, 0, -2, -10,
            -15, -4, 2, -4, -6, -9, -17, -10, 7, 3, -9, -1, 3, -4, 8, 25, 7, -7, 10, 14,
            -5, 0, 15, -2, -13, 5, 5, -15, -11, 0, -12, -20, -2, 5, -7, -8, 3, 8, 10, 10,
            -1, -3, 12, 11, 0, 11, 15, -6, -6, 13, -2, -21, -2, 2, -21, -16, 9, 1, -17, -2,
            11, -1, -5, 8, 3, -5, 12, 25, 8, 0, 7, 3, -5, 0, 1, -6, -6, -7, -12, -4,
            3, -7, -12, 0, -6, -16, 4, 21, 3, -2, 17, 13, -8, 5, 30, 7, -22, -4, 14, -4,
            -8, 7, -4, -22, -9, -2, -12, -6, 3, 0, 1, 4, 0, 5, 12, 2, 2, 19, 14, -8,
            0, 18, 3, -12, 1, -1, -26, -16, 14, -2, -28, -5, 13, -8, -9, 13, 4, -11, 7, 19,
            10, 13, 13, -2, -1, 12, 5, -2, 0, -15, -24, 1, 11, -12, -15, 0, -14, -25, 5, 22,
            -3, -10, 14, 9, -5, 16, 29, -2, -13, 12, 11, -8, 1, 10, -8, -14, -1, -5, -16, -10,
            -4, -5, 1, 3, -6, -3, 10, 9, 8, 16, 5, -13, 5, 30, 13, -5, 4, -2, -24, -7,
            15, -9, -27, -5, -1, -17, 0, 16, -6, -19, 1, 15, 11, 9, 8, 5, 9, 15, 12, 4,
            -5, -12, -8, 6, 4, -14, -15, -4, -16, -18, 10, 8, -26, -15, 20, 11, 0, 20, 16, -9,
            3, 27, 7, -12, 3, 9, -3, -2, 2, -12, -21, -12, -5, -4, -3, -11, -17, 0, 15, 10,
            7, 8, -5, -9, 18, 28, 2, -3, 11, -1, -14, 7, 14, -16, -23, -2, -2, -13, 0, 6,
            -12, -14, 7, 8, -5, 1, 13, 9, 12, 16, 5, 0, 6, 2, -1, 5, -5, -22, -9, 4,
            -9, -11, 2, -13, -29, 0, 20, -1, -7, 14, 12, -1, 13, 25, 5, -8, 6, 11, -1, -2,
            4, -7, -18, -7, -1, -9, -14, -17, -14, 2, 9, -1, 1, 8, -2, 0, 22, 17, -2, 6,
            16, -3, -7, 16, 9, -20, -15, 0, -13, -21, -1, 2, -14, -9, 4, -1, -6, 7, 13, 6,
            6, 8, 7, 12, 12, 3, 5, 7, -11, -20, 0, 3, -14, -9, 0, -17, -23, 2, 11, -9,
            -7, 12, 3, -8, 17, 31, 5, -3, 13, 5, -7, 7, 10, -8, -11, -3, -8, -10, -7, -12,
            -12, -5, -7, -5, 7, 8, -5, 2, 21, 13, 0, 8, 12, -3, 1, 20, 7, -17, -8, 4,
            -12, -18, -1, -3, -20, -11, 4, -1, -4, 5, 4, 0, 7, 11, 7, 7, 7, 8, 15, 9,
            -10, -11, 2, -2, -13, -3, -1, -24, -22, 8, 8, -11, -3, 3, -13, -6, 26, 26, 1, 0,
            10, 5, 4, 13, 6, -10, -11, -4, -4, -2, -4, -13, -13, -6, -8, -8, 0, -1, -7, 9,
            23, 6, -5, 11, 15, 0, 7, 19, -3, -19, 5, 13, -9, -11, -2, -17, -24, -1, 8, -5,
            -11, -2, 1, 6, 11, 7, 0, 2, 8, 12, 17, 8, -6, -4, 7, 0, -9, -4, -10, -26,
            -13, 12, 4, -15, -8, 0, -10, 0, 21, 10, -8, 4, 18, 10, 7, 13, 4, -7, -5, -1,
            -3, -5, -8, -9, -3, -3, -13, -14, -4, -4, -4, 11, 11, -8, -3, 22, 18, 3, 9, 9,
            -11, -8, 17, 14, -7, -9, -6, -16, -14, 2, 0, -17, -15, -2, 2, 3, 6, 4, 2, 4,
            5, 7, 12, 7, 0, 7, 13, 0, -9, 0, -7, -21, -5, 8, -11, -20, 0, 4, -10, -2,
            10, -2, -8, 9, 16, 7, 8, 14, 6, 0, 3, 1, -4, -6, -5, -3, 0, -6, -15, -11,
            -2, -5, -7, 0, 0, -10, 2, 21, 12, 1, 11, 9, -9, -1, 19, 10, -7, -2, 0, -11,
            -8, 2, -3, -16, -14, -7, -5, -1, 5, 4, 2, 1, 0, 5, 12, 7, 1, 10, 10, -2,
            0, 9, -2, -13, -2, -1, -18, -15, 3, 0, -12, -1, 5, -8, -10, 7, 11, 4, 7, 11,
            4, 2, 10, 9, 1, -3, -6, -5, 0, -1, -9, -5, -3, -14, -11, 4, -1, -15, -2, 12,
            3, 3, 15, 7, -8, 4, 20, 7, -5, 2, 1, -9, -2, 8, -1, -16, -14, -10, -8, -1,
            2, -2, -5, -2, 1, 9, 11, 1, 0, 10, 10, 0, 4, 11, -1, -7, 5, 1, -19, -15,
            0, -3, -9, 0, -1, -17, -11, 10, 12, 1, 0, 1, 0, 9, 19, 14, 3, -3, -6, 0,
            7, 0, -8, -7, -9, -13, -2, 5, -9, -18, -2, 6, -2, 0, 11, 3, -3, 13, 21, 3,
            -5, 5, 4, -1, 5, 7, -8, -16, -7, -2, -4, -6, -12, -13, -4, 1, 1, 5, 3, -3,
            4, 17, 9, -2, 5, 10, 1, 4, 13, 0, -19, -10, 4, -3, -11, -5, -10, -19, -4, 14,
            5, -7, -6, -1, 2, 11, 17, 11, 3, 0, 2, 9, 9, -2, -8, -4, -7, -11, -2, 0,
            -13, -13, 1, 0, -14, -7, 6, 3, 2, 16, 14, -2, 0, 15, 11, 2, 3, 0, -9, -5,
            4, 2, -6, -13, -15, -10, -4, -4, -4, 0, -1, -2, 8, 15, 4, -1, 8, 10, 1, 7,
            14, 0, -10, 2, 6, -9, -15, -6, -11, -15, -2, 4, -5, -8, -1, 0, 0, 5, 8, 7,
            6, 6, 8, 13, 8, 0, -1, 0, -8, -12, -3, -1, -11, -8, 0, -8, -18, -4, 6, -3,
            -3, 11, 8, -1, 9, 19, 11, 2, 4, 0, -7, -1, 6, 2, -5, -11, -12, -10, -7, -7,
            -5, -3, -8, -8, 7, 14, 6, 4, 11, 4, -3, 9, 17, 3, -3, 7, 3, -10, -7, -1,
            -12, -18, -7, -2, -8, -8, -1, 0, 0, 3, 5, 3, 2, 5, 12, 16, 10, 2, 2, 2,
            -5, -6, 0, -6, -17, -9, 1, -7, -13, -2, -2, -11, -2, 11, 2, -4, 9, 18, 11, 8,
            9, 1, -5, 0, 7, 4, -4, -11, -12, -8, -4, -4, -6, -11, -17, -10, 9, 13, 2, 2,
            9, 3, 1, 15, 15, -1, -1, 10, 4, -5, -1, 0, -12, -14, -4, -7, -17, -12, 0, 2,
            1, 1, 0, -2, 2, 10, 16, 13, 2, 0, 8, 12, 4, 1, -1, -14, -19, -2, 4, -10,
            -15, -5, -6, -9, 2, 6, -5, -7, 8, 17, 11, 9, 10, 3, 1, 8, 10, 0, -9, -11,
            -5, 0, -2, -8, -11, -13, -15, -5, 5, 0, -7, 3, 12, 5, 5, 16, 9, -2, 5, 14,
            2, -6, 1, 3, -5, -5, -3, -14, -22, -11, 1, 1, -3, -5, -5, 0, 8, 13, 12, 5,
            -2, 1, 14, 16, 7, 4, 0, -12, -11, 2, -1, -16, -14, -4, -7, -10, 0, 2, -7, -5,
            8, 8, 1, 7, 13, 10, 8, 11, 7, -1, -4, -2, 0, -2, -8, -11, -7, -7, -10, -4,
            -1, -10, -11, 3, 9, 2, 5, 14, 8, 2, 11, 14, 0, -4, 5, 5, -4, -3, -1, -11,
            -16, -7, -3, -8, -10, -7, -4, 0, 5, 9, 9, 3, -1, 4, 13, 11, 6, 9, 5, -6,
            -5, 4, -1, -14, -10, -6, -14, -12, 1, 2, -6, -4, 2, 0, -2, 7, 12, 7, 7, 11,
            8, 3, 2, 3, 1, -3, -10, -9, -5, -7, -7, -1, -2, -13, -13, 0, 2, -1, 6, 11,
            2, 0, 14, 17, 4, 1, 5, -1, -5, 2, 5, -6, -11, -7, -5, -8, -9, -8, -8, -5,
            0, 7, 8, 2, -1, 5, 11, 8, 6, 8, 2, -4, 3, 12, 1, -12, -9, -7, -14, -9,
            1, -3, -12, -3, 5, 0, -3, 3, 5, 3, 7, 11, 8, 4, 4, 8, 8, 0, -9, -10,
            -7, -5, -1, 2, -6, -18, -13, 1, 2, -2, 0, 0, -5, 2, 19, 18, 3, 1, 4, 0,
            0, 7, 3, -7, -7, -1, -2, -7, -10, -10, -9, -6, -2, 0, 0, -1, 1, 11, 12, 3,
            0, 4, 4, 4, 11, 11, -4, -10, 0, 0, -9, -9, -6, -12, -12, 0, 4, -4, -7, 0,
            3, 3, 6, 6, 2, 2, 9, 15, 11, 0, -7, -5, 0, -1, -1, -3, -11, -16, -6, 4,
            -1, -8, -4, -4, -7, 3, 16, 9, 0, 6, 10, 4, 2, 6, 2, -3, 0, 2, -3, -8,
            -7, -4, -4, -7, -9, -8, -6, -1, 5, 10, 5, -3, 0, 9, 9, 6, 9, 4, -5, -1,
            10, 5, -6, -7, -7, -13, -10, -1, -1, -9, -7, 0, 1, 0, 2, 3, 1, 3, 8, 11,
            8, 3, 2, 5, 4, -2, -3, -3, -9, -11, -2, 0, -8, -9, -2, -4, -8, 0, 6, 0,
            0, 9, 10, 4, 5, 10, 6, 0, 0, 1, -3, -4, -1, -1, -5, -9, -10, -8, -7, -6,
            -1, 3, 0, -4, 3, 10, 7, 6, 10, 4, -4, 2, 11, 6, 0, 0, -3, -12, -10, -1,
            -3, -10, -9, -5, -5, -2, 4, 5, 0, 0, 2, 7, 8, 7, 8, 9, 5, 1, 2, 1,
            -7, -9, -2, -3, -11, -9, -3, -7, -8, 0, 2, -6, -5, 4, 8, 7, 10, 11, 5, 2,
            7, 7, 1, -3, -3, -2, -2, -4, -6, -8, -11, -11, -4, 0, -6, -8, 0, 6, 6, 10,
            12, 3, -3, 5, 14, 8, 2, 2, -2, -8, -1, 4, -5, -15, -14, -9, -7, -2, 1, 0,
            -3, -1, 4, 7, 5, 3, 7, 11, 9, 5, 6, 3, -3, -1, 2, -5, -16, -12, -5, -5,
            -4, 0, -5, -15, -8, 6, 8, 3, 4, 5, 4, 9, 16, 13, 1, -4, -2, 0, 0, -2,
            -5, -8, -10, -8, -3, -5, -14, -12, -1, 4, 3, 7, 8, 2, 3, 14, 15, 3, -1, 4,
            3, 0, 4, 2, -8, -14, -8, -7, -10, -10, -7, -4, -2, 1, 4, 3, 0, 2, 10, 13,
            6, 4, 7, 7, 5, 7, 4, -9, -17, -9, -1, -5, -7, -5, -10, -14, -3, 6, 1, -4,
            0, 4, 6, 12, 16, 12, 4, 2, 4, 3, -1, -4, -2, -3, -7, -8, -6, -9, -13, -8,
            -1, -4, -7, 0, 8, 6, 8, 15, 12, 1, 0, 8, 8, 3, 1, 0, -4, -7, -5, -4,
            -9, -15, -14, -7, -3, -2, 0, 1, 0, 3, 12, 12, 4, 2, 8, 11, 7, 5, 5, -1,
            -8, -4, -2, -12, -15, -8, -6, -9, -3, 0, -4, -5, 0, 6, 8, 7, 6, 9, 10, 10,
            11, 7, 0, -4, -2, -2, -6, -7, -7, -8, -11, -9, -4, -5, -8, -3, 3, 2, 3, 11,
            11, 7, 9, 11, 6, 2, 4, 2, -1, -2, -1, -4, -9, -12, -11, -9, -9, -6, -2, -2,
            -2, 1, 7, 9, 6, 6, 8, 5, 5, 12, 13, 1, -4, -1, -3, -8, -7, -7, -12, -14,
            -7, -2, -4, -6, -1, 1, 0, 3, 8, 8, 6, 9, 13, 11, 5, 0, 0, 0, -3, -4,
            -4, -10, -15, -7, 0, -6, -10, -6, -4, -4, 3, 11, 8, 2, 6, 12, 11, 7, 6, 2,
            -2, -1, 3, 0, -7, -11, -9, -7, -6, -7, -8, -9, -7, 0, 8, 8, 2, 2, 6, 8,
            9, 11, 8, 0, 0, 6, 4, -3, -6, -7, -11, -11, -5, -5, -10, -8, -2, 0, 1, 2,
            1, 0, 4, 11, 13, 9, 2, 2, 7, 7, 1, -2, -7, -11, -9, -1, -1, -8, -11, -8,
            -6, -3, 2, 4, -1, -2, 7, 13, 10, 7, 7, 3, 1, 5, 5, -2, -7, -5, -2, -3,
            -7, -9, -10, -9, -7, -1, 2, -2, -4, 3, 10, 8, 7, 8, 3, 0, 6, 11, 4, -3,
            -2, -1, -4, -5, -5, -9, -13, -8, 0, 0, -4, -3, 0, 2, 5, 7, 6, 2, 2, 7,
            11, 8, 2, 0, -2, -5, -4, -1, -3, -11, -11, -4, -3, -4, -2, -2, -5, -2, 5, 7,
            4, 5, 9, 8, 6, 5, 2, 0, -1, 0, 0, -2, -6, -7, -6, -7, -6, -4, -5, -8,
            -4, 3, 6, 4, 4, 6, 4, 3, 7, 8, 2, 0, 4, 2, -2, -2, -1, -7, -11, -7,
            -5, -7, -6, -2, 0, 0, 1, 3, 3, 2, 2, 7, 9, 6, 5, 6, 3, -1, 0, 0,
            -4, -10, -7, -4, -6, -6, -1, -2, -7, -5, 0, 1, 1, 5, 7, 5, 5, 8, 8, 3,
            0, 1, 0, -1, -2, -3, -3, -5, -6, -5, -6, -9, -8, -2, 0, 0, 3, 5, 2, 2,
            8, 10, 4, 1, 2, 2, 2, 5, 3, -4, -9, -7, -5, -6, -7, -6, -5, -5, -1, 2,
            2, 0, 0, 3, 7, 7, 7, 6, 4, 3, 6, 6, -1, -8, -7, -4, -5, -4, -3, -7,
            -11, -5, 1, 0, -3, -1, 0, 2, 8, 12, 8, 3, 3, 6, 5, 2, -1, -3, -4, -3,
            -1, -1, -8, -13, -9, -2, -1, -3, -2, -2, -1, 6, 13, 9, 1, 0, 5, 7, 7, 7,
            2, -4, -5, 0, 0, -5, -10, -11, -9, -5, -1, 0, -3, -4, 0, 6, 7, 3, 2, 5,
            8, 9, 11, 7, -2, -4, 0, 1, -3, -7, -8, -11, -8, -1, 0, -5, -9, -5, 0, 3,
            6, 7, 4, 3, 8, 12, 9, 3, 0, 0, 0, 0, -1, -5, -9, -10, -5, -2, -6, -10,
            -8, -4, 0, 5, 8, 4, 0, 5, 10, 9, 7, 5, 2, 0, 2, 4, 0, -6, -8, -7,
            -7, -7, -7, -7, -7, -4, 1, 3, 1, 0, 3, 8, 8, 8, 8, 5, 1, 3, 7, 2,
            -4, -7, -7, -9, -7, -3, -4, -10, -9, -2, 0, 0, 1, 2, 2, 5, 9, 10, 8, 6,
            5, 4, 2, 0, -1, -2, -6, -7, -4, -5, -9, -10, -6, -5, -4, -1, 1, 1, 2, 8,
            10, 7, 7, 7, 5, 2, 3, 4, 0, -3, -4, -5, -7, -8, -8, -8, -9, -7, -3, 0,
            0, 1, 4, 6, 5, 6, 8, 7, 4, 6, 8, 4, 0, -1, -4, -8, -8, -5, -7, -10,
            -9, -5, -4, -1, 1, 1, -1, 0, 6, 10, 10, 9, 7, 5, 3, 3, 3, -1, -6, -7,
            -5, -5, -7, -7, -7, -8, -7, -2, 0, -2, -1, 5, 9, 9, 9, 8, 4, 2, 7, 8,
            2, -2, -4, -4, -4, -4, -5, -9, -13, -11, -4, 0, -1, -1, 1, 3, 5, 9, 10, 4,
            2, 6, 10, 7, 3, 0, -3, -5, -3, -2, -8, -14, -12, -6, -3, -1, 0, -3, -4, 0,
            7, 9, 7, 4, 6, 8, 9, 8, 5, -1, -5, -4, -1, -4, -9, -9, -8, -7, -4, -2,
            -5, -9, -3, 5, 8, 6, 5, 5, 5, 9, 12, 8, 0, -4, -1, 0, 0, -2, -6, -11,
            -12, -7, -3, -4, -8, -6, 0, 3, 6, 7, 5, 2, 5, 10, 10, 4, 1, 3, 1, 0,
            0, -3, -11, -13, -8, -4, -5, -6, -6, -5, -2, 2, 6, 3, 0, 2, 8, 10, 9, 7,
            5, 1, 0, 2, 0, -7, -10, -7, -4, -5, -5, -5, -8, -8, -1, 3, 1, 0, 2, 6,
            8, 10, 11, 6, 0, 0, 3, 2, 0, -3, -5, -7, -7, -5, -5, -8, -9, -5, -1, -1,
            0, 4, 5, 4, 6, 9, 7, 3, 4, 6, 4, 1, 1, -2, -6, -6, -3, -5, -9, -9,
            -6, -5, -2, 0, 2, 0, 0, 3, 6, 7, 7, 7, 7, 4, 3, 4, 2, -3, -5, -4,
            -5, -7, -6, -4, -7, -7, -2, -1, -2, -1, 2, 3, 4, 7, 10, 7, 4, 4, 5, 2,
            0, 0, -2, -5, -6, -3, -3, -6, -8, -7, -5, -5, -1, 2, 1, 0, 4, 8, 7, 5,
            6, 6, 2, 2, 4, 1, -2, -3, -1, -3, -7, -8, -8, -8, -6, 0, 0, -2, -2, 0,
            4, 6, 6, 6, 3, 2, 5, 9, 6, 0, -2, -2, -4, -5, -2, -4, -9, -8, -3, -1,
            -2, -2, -1, -1, 0, 5, 7, 4, 2, 6, 9, 7, 4, 0, -2, -4, -1, 0, -2, -7,
            -8, -5, -4, -4, -3, -4, -5, -3, 4, 8, 5, 2, 4, 5, 5, 6, 5, 0, -2, 1,
            4, 0, -4, -7, -7, -7, -4, -1, -4, -8, -5, 1, 5, 4, 2, 1, 0, 2, 8, 10,
            5, 0, 1, 2, 1, 0, -2, -6, -9, -6, -1, -2, -6, -5, -2, -1, 0, 1, 0, 0,
            2, 8, 10, 6, 3, 2, 2, 2, 2, 1, -4, -8, -5, -1, -1, -5, -6, -7, -7, -3,
            1, 1, -1, 0, 5, 7, 6, 5, 4, 1, 1, 5, 5, 0, -3, -2, -2, -3, -4, -5,
            -8, -9, -5, 0, 1, 0, 0, 1, 2, 4, 6, 6, 2, 2, 6, 7, 3, 0, 0, -2,
            -5, -4, -4, -7, -8, -4, -1, -3, -3, -1, -1, -1, 2, 6, 5, 3, 4, 7, 7, 5,
            4, 1, -2, -4, -1, 0, -3, -5, -5, -6, -7, -5, -2, -2, -4, 0, 3, 4, 4, 7,
            7, 4, 3, 5, 4, 1, 1, 1, 0, -3, -4, -4, -7, -8, -6, -4, -4, -4, -1, 0,
            0, 2, 5, 5, 3, 3, 7, 7, 5, 5, 4, 0, -3, -2, -2, -6, -7, -6, -5, -6,
            -4, -2, -3, -3, 0, 2, 3, 3, 5, 7, 7, 7, 7, 5, 0, -1, 0, 0, -1, -4,
            -5, -8, -8, -5, -2, -4, -7, -5, -1, 1, 4, 7, 6, 3, 5, 8, 7, 4, 2, 2,
            0, 0, 0, -2, -7, -8, -6, -4, -6, -8, -6, -3, -1, 2, 5, 3, 0, 3, 8, 9,
            7, 5, 3, 1, 1, 4, 1, -5, -9, -7, -6, -5, -5, -5, -7, -6, 0, 2, 1, 0,
            1, 5, 8, 9, 9, 5, 2, 2, 5, 4, -1, -6, -6, -6, -5, -3, -4, -9, -10, -5,
            -1, 0, 0, 1, 2, 4, 8, 11, 7, 3, 3, 5, 4, 2, 0, -3, -5, -4, -2, -4,
            -9, -11, -8, -4, -1, 0, 0, -1, 0, 6, 11, 8, 4, 3, 4, 4, 6, 6, 1, -4,
            -4, -2, -3, -6, -7, -7, -6, -4, -1, 0, -1, -1, 1, 4, 4, 4, 4, 3, 4, 5,
            5, 2, -1, -2, -1, -2, -2, -3, -4, -5, -4, -1, -1, -2, -2, 0, 0, 1, 3, 3,
            2, 2, 3, 3, 1, 0, 0, 0, 0, 0, 0, -2, -3, -2, -2, -1, -1, -1, -1, 0,
            0, 1, 1, 1, 0, 1, 1, 1, 1, 1, 0, 0, 0, 0, 0, -1, -1, -1, -1, 0,
            0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0,
            0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0,
            0, 0, 0, 0, 0, 0,
        };
    }

    private static byte[] wave153() {
        return new byte[] {
            0, 0, 0, 0, 0, 0, 0, 0, -1, -2, -3, -3, -4, -4, -4, -3, -1, 0, 1, 3,
            4, 7, 8, 9, 8, 8, 8, 8, 6, 5, 3, 1, -1, -5, -8, -12, -16, -18, -19, -18,
            -15, -11, -7, -3, -1, 0, 2, 5, 7, 8, 8, 11, 12, 12, 12, 11, 9, 6, 6, 5,
            3, 1, 2, 0, -3, -5, -7, -11, -15, -16, -16, -15, -13, -9, -5, -3, -1, 2, 4, 4,
            4, 5, 5, 5, 4, 3, 4, 6, 8, 10, 11, 12, 13, 12, 9, 2, -1, -6, -10, -13,
            -15, -16, -15, -13, -11, -12, -11, -6, -1, 0, 3, 4, 6, 8, 9, 7, 4, 3, 3, 4,
            6, 10, 13, 13, 12, 9, 4, 0, -3, -9, -17, -19, -15, -11, -9, -10, -10, -7, -1, 2,
            4, 1, 0, 2, 7, 8, 4, 0, 0, 0, 2, 4, 7, 10, 10, 10, 8, 4, 3, 1,
            -5, -13, -16, -14, -12, -13, -14, -10, -2, 5, 9, 8, 3, 3, 9, 13, 6, -2, -7, -8,
            -4, 2, 7, 11, 12, 10, 6, 3, 0, -2, -5, -14, -21, -19, -12, -10, -13, -10, -1, 7,
            12, 14, 10, 4, 6, 18, 20, 8, -4, -10, -9, -5, 0, 8, 11, 7, 1, -1, -1, -1,
            -3, -8, -18, -24, -19, -10, -8, -9, -2, 9, 14, 16, 16, 12, 8, 15, 23, 17, 0, -12,
            -11, -5, -2, 3, 9, 7, 0, -4, -3, -3, -4, -4, -10, -23, -25, -14, -7, -11, -9, 2,
            12, 13, 15, 15, 11, 12, 23, 26, 9, -11, -15, -10, -6, -1, 8, 12, 3, -4, -2, 0,
            -1, -1, -5, -18, -26, -19, -7, -6, -8, -2, 8, 12, 13, 16, 13, 6, 13, 24, 16, -6,
            -18, -13, -5, -3, 4, 15, 9, -5, -7, -2, -1, -3, -3, -13, -25, -25, -12, -2, -3, -2,
            8, 17, 16, 14, 14, 7, 5, 14, 16, 0, -19, -21, -10, -2, 1, 9, 12, 1, -6, -2,
            0, -1, -2, -8, -21, -27, -18, -5, 0, -2, 1, 14, 21, 18, 13, 6, 1, 7, 16, 8,
            -10, -21, -13, -2, 1, 6, 13, 8, -1, -4, -3, -5, -5, -7, -17, -26, -24, -12, -1, 0,
            1, 11, 21, 21, 19, 13, 3, 2, 11, 11, -2, -16, -15, -7, -2, 2, 9, 11, 7, 3,
            -2, -8, -6, -5, -14, -23, -22, -15, -6, -2, -2, 4, 17, 21, 18, 12, 2, -4, 2, 9,
            3, -7, -9, -6, -6, 0, 11, 14, 10, 10, 5, -7, -12, -5, -7, -18, -19, -13, -9, -9,
            -8, -1, 9, 16, 20, 19, 5, -9, -6, 5, 4, -4, -5, -2, -6, -6, 5, 16, 16, 18,
            18, 0, -17, -12, -5, -13, -16, -9, -6, -10, -13, -7, 5, 14, 19, 20, 10, -9, -17, -6,
            2, -1, -2, 3, -1, -11, -3, 12, 17, 20, 27, 13, -15, -22, -11, -11, -15, -7, 0, -6,
            -14, -11, 0, 12, 20, 25, 17, -5, -21, -14, -2, 0, 0, 6, 6, -8, -11, 4, 13, 14,
            23, 22, -4, -26, -20, -13, -14, -5, 8, 5, -12, -20, -8, 6, 17, 26, 25, 5, -18, -22,
            -10, -1, 2, 10, 12, -1, -14, -5, 8, 12, 21, 30, 9, -21, -28, -18, -16, -11, 4, 9,
            -7, -22, -15, 0, 11, 21, 28, 14, -10, -22, -15, -6, 0, 10, 20, 9, -10, -9, 5, 10,
            18, 31, 24, -9, -28, -23, -19, -16, 0, 12, 0, -22, -24, -8, 5, 16, 27, 22, -2, -21,
            -19, -11, -5, 4, 18, 15, -1, -7, 4, 11, 14, 27, 30, 3, -24, -26, -20, -20, -9, 8,
            7, -13, -24, -14, 1, 13, 25, 26, 5, -19, -23, -14, -9, 0, 15, 19, 3, -6, 0, 7,
            9, 21, 31, 16, -14, -26, -22, -22, -14, 6, 13, -4, -22, -18, -2, 11, 22, 28, 15, -11,
            -24, -17, -9, -5, 6, 17, 8, -4, -2, 6, 8, 14, 26, 20, -5, -23, -23, -24, -20, 0,
            13, 2, -13, -16, -6, 7, 21, 28, 21, -1, -19, -19, -12, -6, 3, 12, 7, -2, -1, 6,
            9, 10, 18, 19, 0, -17, -21, -24, -25, -10, 6, 4, -7, -11, -7, 1, 15, 27, 23, 4,
            -12, -17, -12, -6, 3, 12, 9, 1, 1, 6, 9, 11, 15, 15, 2, -14, -19, -21, -25, -15,
            2, 4, -7, -10, -5, 0, 8, 22, 23, 8, -9, -14, -12, -8, 1, 11, 8, -1, 0, 7,
            11, 10, 14, 18, 7, -10, -16, -14, -19, -16, 0, 4, -7, -12, -4, 0, 3, 15, 23, 11,
            -9, -16, -11, -11, -4, 10, 12, -1, -4, 5, 12, 13, 17, 20, 9, -10, -18, -13, -13, -15,
            -2, 5, -6, -15, -6, 4, 6, 12, 21, 16, -4, -17, -12, -8, -6, 7, 14, 0, -10, -1,
            10, 12, 14, 19, 13, -8, -23, -17, -10, -12, -5, 4, -1, -13, -8, 4, 9, 11, 20, 21,
            2, -17, -16, -8, -5, 5, 17, 7, -9, -8, 4, 11, 14, 18, 16, -3, -24, -23, -12, -10,
            -6, 3, 0, -14, -15, 0, 8, 11, 17, 22, 11, -9, -16, -10, -6, 1, 15, 14, -4, -13,
            -1, 10, 14, 20, 22, 6, -20, -29, -18, -10, -8, 0, 3, -9, -18, -8, 4, 9, 14, 21,
            14, -6, -17, -13, -6, 0, 13, 19, 4, -9, -4, 7, 14, 18, 24, 15, -10, -29, -24, -13,
            -9, -2, 4, -3, -17, -15, -1, 6, 10, 18, 18, 0, -18, -17, -8, -2, 7, 18, 11, -4,
            -7, 3, 11, 15, 21, 20, 0, -25, -28, -14, -5, 0, 6, 4, -9, -16, -6, 4, 8, 13,
            16, 3, -15, -19, -10, -3, 4, 13, 12, 0, -8, -2, 6, 11, 16, 21, 11, -13, -27, -19,
            -6, 0, 4, 5, -3, -13, -11, 0, 8, 13, 17, 10, -7, -19, -15, -6, 2, 10, 12, 3,
            -6, -7, 0, 9, 14, 17, 13, -4, -23, -24, -11, 0, 5, 5, 0, -8, -12, -4, 5, 12,
            15, 12, 0, -13, -17, -9, 1, 9, 11, 6, -1, -6, -2, 4, 11, 15, 14, 3, -15, -26,
            -19, -3, 6, 5, 0, -5, -10, -10, -1, 10, 15, 12, 2, -9, -15, -11, 0, 11, 13, 8,
            1, -3, -4, 0, 8, 14, 13, 6, -5, -17, -20, -9, 4, 8, 2, -4, -8, -12, -10, 2,
            14, 13, 3, -6, -13, -14, -6, 6, 12, 8, 1, 0, -1, 0, 5, 14, 17, 11, 1, -9,
            -17, -15, -2, 8, 6, -2, -6, -9, -12, -5, 10, 16, 5, -5, -10, -14, -13, 0, 11, 10,
            1, -2, -1, 0, 2, 10, 16, 12, 3, -3, -10, -14, -8, 5, 10, 2, -4, -6, -10, -10,
            2, 16, 11, -1, -9, -13, -14, -6, 8, 14, 6, -2, -3, -2, 0, 6, 13, 11, 3, -3,
            -7, -10, -9, 0, 9, 6, -2, -7, -9, -12, -3, 11, 15, 5, -5, -8, -9, -7, 3, 14,
            12, 1, -5, -5, -2, 3, 10, 13, 8, 0, -7, -9, -10, -5, 3, 6, 0, -7, -10, -13,
            -8, 5, 15, 10, 0, -8, -10, -8, 0, 11, 15, 8, 0, -4, -3, 3, 12, 15, 11, 2,
            -6, -11, -11, -7, -1, 3, 0, -5, -11, -14, -11, 0, 11, 11, 3, -5, -11, -11, -3, 7,
            13, 11, 4, -2, -6, 0, 11, 15, 12, 7, 0, -10, -12, -7, -1, 2, 2, 0, -5, -13,
            -14, -5, 7, 11, 6, -1, -11, -15, -8, 3, 11, 11, 6, 0, -8, -7, 5, 15, 13, 8,
            4, -4, -11, -7, 0, 2, 2, 2, -1, -10, -16, -9, 3, 10, 9, 4, -5, -15, -13, -1,
            8, 9, 7, 2, -6, -11, -1, 12, 14, 9, 7, 1, -9, -11, -2, 2, 1, 1, 2, -4,
            -14, -13, 0, 9, 9, 7, 0, -11, -17, -7, 5, 10, 9, 7, 0, -11, -8, 7, 15, 10,
            6, 3, -6, -14, -7, 1, 1, 0, 1, 0, -11, -15, -5, 6, 8, 7, 5, -4, -15, -10,
            4, 11, 10, 9, 4, -7, -12, 0, 11, 11, 7, 6, -1, -13, -12, 0, 4, 0, 0, 0,
            -6, -16, -12, 1, 6, 5, 6, 2, -10, -14, -1, 10, 11, 9, 8, -2, -13, -7, 8, 13,
            9, 9, 4, -7, -14, -4, 5, 2, -2, 0, -2, -13, -15, -4, 5, 5, 5, 5, -4, -16,
            -10, 5, 10, 8, 8, 3, -9, -11, 1, 12, 11, 9, 8, -1, -12, -9, 2, 5, 0, 0,
            0, -7, -15, -9, 2, 6, 5, 6, 0, -13, -16, 0, 10, 9, 7, 4, -5, -12, -4, 8,
            10, 8, 9, 3, -8, -12, -2, 6, 3, -1, 0, -3, -11, -11, -1, 5, 6, 7, 5, -6,
            -15, -7, 7, 10, 7, 5, -1, -12, -10, 1, 9, 8, 8, 6, -3, -11, -6, 3, 5, 0,
            -1, -2, -8, -12, -6, 3, 6, 6, 7, 0, -10, -10, 1, 10, 9, 7, 3, -6, -11, -2,
            7, 9, 9, 9, 0, -10, -11, -1, 4, 0, -3, -4, -7, -12, -9, 0, 4, 5, 5, 3,
            -5, -10, -2, 8, 11, 8, 6, 0, -8, -6, 3, 8, 9, 10, 5, -5, -12, -5, 3, 3,
            -2, -4, -6, -11, -13, -6, 1, 3, 3, 3, -1, -9, -7, 3, 10, 8, 5, 2, -4, -7,
            0, 8, 10, 10, 9, 1, -7, -7, 0, 4, 0, -5, -5, -8, -13, -10, -2, 3, 3, 4,
            0, -6, -8, 0, 7, 7, 4, 1, -2, -7, -3, 4, 9, 10, 10, 6, -1, -5, -1, 3,
            1, -3, -4, -5, -9, -10, -5, 2, 4, 4, 3, -2, -8, -6, 2, 6, 4, 1, 0, -4,
            -4, 1, 8, 10, 8, 5, 0, -5, -4, 0, 1, -3, -5, -4, -6, -9, -7, 0, 3, 4,
            4, 1, -3, -5, 0, 6, 6, 3, 0, -1, -4, -1, 4, 7, 6, 5, 1, -2, -4, -1,
            0, -2, -5, -5, -5, -7, -8, -3, 1, 3, 4, 3, 0, -3, 0, 4, 5, 3, 2, 0,
            -1, -1, 3, 7, 8, 6, 3, 0, -3, -2, 0, -1, -5, -7, -6, -7, -8, -5, -1, 1,
            2, 2, 0, -2, -1, 1, 3, 3, 1, 0, 0, 0, 3, 7, 9, 8, 5, 1, -1, -1,
            0, 0, -4, -6, -6, -6, -7, -5, -2, 0, 1, 1, 0, -3, -3, 0, 2, 2, 1, 0,
            -2, 0, 2, 6, 8, 7, 5, 2, 0, 0, 1, 1, -2, -5, -6, -6, -6, -5, -2, 0,
            2, 2, 1, -2, -3, 0, 2, 2, 1, 0, -4, -4, 0, 5, 7, 7, 5, 2, 0, -1,
            1, 3, 0, -3, -6, -7, -7, -5, -2, 0, 1, 3, 3, 0, -3, -1, 2, 3, 2, 0,
            -3, -5, -2, 3, 7, 8, 7, 4, 0, -2, 0, 2, 0, -4, -7, -8, -9, -8, -4, 0,
            1, 2, 3, 1, -2, -2, 0, 3, 3, 3, 0, -3, -3, 1, 7, 9, 8, 5, 0, -3,
            -3, 0, 2, 0, -5, -7, -9, -10, -7, -2, 0, 1, 2, 1, -1, -3, 0, 3, 5, 4,
            2, -1, -3, 0, 5, 10, 10, 8, 4, 0, -4, -2, 1, 1, -2, -6, -8, -11, -10, -5,
            -1, 1, 1, 1, 0, -4, -3, 0, 4, 5, 3, 0, -3, -2, 1, 7, 10, 9, 6, 2,
            -1, -2, 0, 3, 0, -3, -6, -9, -11, -8, -3, 0, 2, 2, 0, -3, -5, -2, 2, 4,
            3, 1, -2, -3, 0, 4, 9, 11, 9, 4, 0, -3, -1, 1, 1, 0, -4, -7, -10, -9,
            -5, 0, 2, 3, 2, -1, -4, -4, 0, 4, 5, 3, 0, -3, -3, 0, 5, 9, 9, 6,
            0, -3, -3, 0, 2, 0, -2, -6, -9, -9, -7, -3, 1, 4, 4, 1, -2, -4, -1, 2,
            5, 5, 1, -2, -4, -1, 3, 8, 10, 9, 3, -1, -4, -2, 0, 0, -2, -6, -9, -10,
            -9, -5, 0, 2, 4, 3, 0, -2, -2, 1, 4, 5, 3, 0, -2, -2, 0, 6, 10, 11,
            7, 1, -3, -4, -1, 0, -1, -4, -7, -9, -10, -8, -3, 1, 3, 3, 0, -2, -3, -1,
            2, 5, 4, 2, 0, -1, 0, 3, 8, 11, 9, 4, -1, -4, -3, 0, 0, -2, -5, -8,
            -10, -9, -5, 0, 2, 3, 2, 0, -3, -2, 0, 3, 3, 1, 0, -2, -1, 0, 5, 9,
            10, 6, 1, -2, -3, -1, 0, 0, -3, -6, -7, -8, -6, -1, 2, 4, 4, 1, -2, -3,
            -1, 2, 3, 1, 0, -1, -2, -1, 2, 7, 9, 7, 3, -1, -4, -3, -1, 0, -2, -5,
            -7, -8, -7, -3, 1, 5, 5, 3, 0, -2, -2, 0, 3, 3, 1, 0, -1, -1, 0, 5,
            8, 8, 4, -1, -5, -5, -3, -1, -2, -4, -6, -7, -7, -5, 0, 3, 4, 3, 1, -1,
            -2, 0, 4, 6, 4, 1, 0, -1, 0, 3, 8, 9, 6, 1, -3, -6, -4, -2, -1, -3,
            -6, -8, -9, -8, -3, 1, 4, 3, 1, 0, -2, -1, 2, 5, 4, 2, 0, 0, 0, 2,
            7, 9, 8, 4, 0, -4, -5, -3, -1, -2, -4, -6, -8, -8, -6, 0, 3, 3, 1, 0,
            -3, -3, 0, 3, 4, 2, 0, 0, 0, 1, 5, 9, 9, 6, 1, -2, -4, -4, -2, -1,
            -2, -5, -6, -7, -6, -2, 2, 4, 3, 0, -2, -4, -1, 2, 4, 3, 1, 0, 0, 0,
            2, 6, 7, 6, 2, -1, -4, -4, -2, 0, -1, -3, -5, -7, -7, -4, 0, 3, 4, 2,
            0, -3, -2, 1, 4, 5, 2, 0, -1, -1, 0, 4, 7, 7, 4, 0, -3, -4, -3, -1,
            -1, -2, -5, -7, -8, -6, -1, 2, 4, 3, 0, -2, -2, 0, 3, 5, 4, 1, 0, -1,
            0, 3, 6, 8, 6, 1, -2, -3, -3, -1, -1, -2, -4, -6, -8, -7, -4, 0, 2, 3,
            1, -1, -3, -1, 1, 4, 5, 3, 0, -1, 0, 3, 6, 8, 7, 4, 0, -3, -3, -2,
            -1, -1, -2, -5, -8, -9, -6, -1, 1, 2, 2, 0, -3, -2, 0, 4, 5, 4, 1, -1,
            -2, 0, 4, 6, 7, 6, 1, -1, -3, -1, 0, -1, -1, -3, -6, -8, -7, -3, 0, 3,
            3, 1, -2, -3, -1, 1, 3, 4, 2, 0, -2, -1, 2, 5, 6, 6, 3, 0, -2, -2,
            -1, -1, -1, -2, -4, -7, -8, -5, 0, 2, 4, 3, 0, -3, -2, 0, 3, 4, 3, 0,
            -2, -2, 0, 4, 6, 6, 4, 0, -2, -3, -1, -1, -2, -2, -3, -6, -7, -6, -2, 1,
            3, 4, 1, -2, -3, 0, 3, 5, 5, 3, 0, -2, 0, 2, 5, 6, 5, 1, -1, -3,
            -2, -1, -2, -3, -4, -6, -8, -7, -4, 0, 2, 4, 3, 0, -2, 0, 2, 4, 5, 4,
            1, -1, -1, 1, 5, 6, 6, 4, 0, -3, -3, -2, -2, -3, -4, -5, -7, -8, -6, -2,
            0, 2, 3, 0, -2, -2, 0, 3, 5, 5, 2, 0, -1, 0, 4, 7, 7, 5, 2, -1,
            -2, -2, -1, -2, -3, -5, -7, -8, -7, -4, 0, 1, 2, 1, -1, -2, -1, 1, 4, 5,
            3, 0, -1, 0, 2, 5, 7, 6, 3, 0, -2, -2, -1, -1, -2, -3, -5, -7, -7, -4,
            -1, 1, 3, 2, 0, -2, -2, 0, 3, 4, 3, 0, -2, -2, 0, 3, 6, 6, 3, 0,
            -1, -2, -1, 0, -1, -2, -4, -6, -6, -5, -1, 1, 3, 3, 1, -1, -2, 0, 2, 5,
            5, 2, 0, -2, -1, 1, 4, 6, 4, 1, -1, -3, -2, -1, -1, -2, -3, -6, -7, -6,
            -3, 0, 2, 3, 2, 0, -2, -1, 0, 4, 5, 4, 0, -1, -1, 0, 3, 5, 5, 3,
            0, -2, -2, -2, -1, -1, -2, -5, -6, -6, -5, -2, 1, 3, 3, 0, -1, -2, 0, 2,
            5, 5, 2, 0, -2, -1, 1, 4, 5, 4, 1, -1, -3, -2, -1, -1, -2, -3, -6,
        };
    }

    private static byte[] wave154() {
        return new byte[] {
            0, 0, 0, 0, 3, -5, -23, -26, -14, 2, 19, 25, 14, 4, 5, 5, 4, 6, 3, -2,
            0, 9, 17, 19, 7, -13, -29, -29, -15, 3, 16, 13, -7, -24, -24, -17, -8, 4, 12, 15,
            19, 8, -6, 3, 8, -15, -25, -1, 16, 14, 5, -7, -15, -11, -5, 2, 13, 21, 22, 22,
            21, 21, 22, 18, 7, -5, -8, -3, 0, -4, -7, -8, -10, -9, -6, -8, -11, -14, -16, -15,
            -12, -6, -1, 0, -4, -12, -20, -23, -17, -8, 0, 0, -7, -16, -22, -25, -19, -6, 7, 21,
            30, 30, 26, 23, 14, 7, 11, 22, 26, 21, 18, 20, 18, 9, 2, 0, -3, -5, -4, -2,
            -2, -4, -9, -12, -12, -5, 2, 4, 0, -8, -20, -30, -31, -27, -23, -20, -20, -22, -24, -22,
            -17, -9, -4, -3, -3, -2, 2, 10, 20, 28, 31, 29, 24, 18, 12, 8, 9, 17, 25, 26,
            21, 19, 22, 17, 4, -2, 0, 5, 9, 13, 12, 7, 0, -10, -18, -22, -22, -21, -19, -18,
            -20, -23, -26, -30, -31, -28, -21, -16, -14, -13, -13, -12, -8, 0, 8, 12, 13, 10, 7, 7,
            9, 11, 11, 11, 13, 20, 28, 29, 25, 23, 24, 22, 21, 21, 17, 10, 3, 0, 0, 1,
            1, -3, -10, -16, -20, -24, -24, -22, -18, -14, -9, -9, -12, -17, -20, -21, -19, -13, -9, -7,
            -7, -10, -14, -15, -11, -5, 3, 9, 12, 12, 12, 13, 16, 19, 23, 27, 27, 25, 24, 23,
            22, 21, 19, 14, 7, 1, -3, -6, -7, -7, -6, -4, -3, -3, -4, -7, -10, -12, -11, -8,
            -5, -4, -6, -11, -16, -21, -24, -24, -22, -20, -17, -14, -12, -10, -6, -2, 4, 12, 18, 21,
            21, 18, 16, 16, 18, 21, 22, 22, 20, 16, 12, 8, 5, 2, 0, 0, 1, 3, 4, 5,
            4, 3, 0, -1, -3, -4, -6, -7, -8, -9, -10, -10, -12, -16, -20, -24, -26, -25, -20, -15,
            -8, -1, 3, 5, 6, 7, 7, 8, 10, 12, 13, 13, 11, 8, 5, 4, 5, 7, 8, 9,
            8, 7, 6, 5, 5, 6, 7, 8, 8, 7, 5, 2, -1, -5, -7, -8, -8, -7, -7, -8,
            -9, -10, -11, -10, -9, -7, -6, -6, -6, -5, -3, 0, 2, 3, 3, 3, 1, 0, 0, 0,
            1, 2, 4, 4, 4, 4, 4, 5, 6, 8, 9, 8, 6, 4, 1, 0, 0, 0, 1, 2,
            2, 0, -2, -5, -7, -7, -6, -4, -1, 0, 1, 1, 0, -1, -2, -3, -3, -2, -2, -3,
            -4, -4, -3, -2, 0, 1, 1, 1, 1, 2, 3, 5, 7, 8, 8, 7, 4, 1, -1, -3,
            -4, -2, -2, -3, -3, -4, -4, -4, -3, -2, -1, 0, 0, 1, 1, 1, 1, 2, 3, 3,
            2, 1, -1, -2, -3, -3, -3, -2, -1, 1, 2, 2, 2, 2, 3, 4, 4, 5, 5, 5,
            4, 4, 4, 2, 0, -3, -6, -8, -9, -10, -10, -9, -8, -6, -4, -3, -1, 0, 1, 2,
            2, 3, 4, 3, 2, 1, 0, -1, -2, -2, -1, -1, 0, 0, 0, 1, 1, 2, 3, 4,
            6, 7, 8, 8, 7, 5, 3, 2, 2, 1, 0, -1, -3, -4, -5, -6, -7, -8, -8, -8,
            -7, -6, -5, -3, -2, 0, 1, 1, 1, 1, 0, 0, -2, -3, -3, -3, -4, -3, -3, -2,
            0, 1, 3, 5, 6, 7, 7, 7, 8, 8, 8, 8, 7, 5, 4, 2, 0, -1, -1, 0,
            0, 0, -1, -2, -4, -4, -5, -5, -5, -5, -5, -4, -4, -4, -4, -3, -3, -3, -4, -4,
            -4, -4, -3, -2, -2, -1, 0, 0, 0, 1, 2, 3, 4, 5, 6, 7, 7, 6, 6, 5,
            5, 4, 3, 2, 2, 2, 1, 1, 1, 1, 1, 0, 0, -1, -2, -3, -5, -5, -6, -6,
            -6, -6, -6, -5, -5, -4, -3, -3, -2, -2, -1, -1, 0, 0, 0, 0, -1, -1, 0, 0,
            0, 1, 2, 2, 2, 3, 3, 5, 5, 6, 6, 5, 4, 4, 4, 4, 3, 3, 2, 1,
            0, -1, -2, -3, -3, -4, -5, -5, -6, -6, -6, -5, -4, -3, -2, -2, -2, -1, -1, -1,
            -1, -1, -1, -1, -1, -1, -1, -2, -2, -1, 0, 1, 3, 4, 4, 5, 6, 6, 7, 6,
            6, 5, 4, 3, 2, 0, 0, -1, -1, -2, -2, -2, -3, -4, -4, -4, -3, -3, -2, -2,
            -2, -2, -2, -2, -1, -1, -1, -2, -2, -2, -1, -1, -1, -1, -1, -1, -1, 0, 0, 1,
            2, 3, 4, 4, 4, 4, 4, 4, 3, 3, 2, 2, 1, 0, 0, -1, -1, -1, -2, -2,
            -2, -2, -1, -1, -1, -1, -1, -1, -1, -1, -1, 0, -1, -1, -2, -2, -2, -2, -2, -1,
            0, 0, 0, -1, -1, -1, 0, 0, 2, 2, 2, 2, 2, 1, 1, 1, 2, 2, 2, 2,
            1, 0, 0, -1, -1, -1, 0, 0, 0, 0, -1, -1, -1, 0, 0, 0, 0, 0, 0, 0,
            0, 0, -1, -1, -1, -1, -1, -1, -1, -1, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0,
            0, 0, 0, 1, 1, 1, 1, 1, 1, 1, 0, 0, 0, 0, 0, 0, -1, -1, -2, -2,
            -2, -1, -1, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0,
            0, -1, -1, -2, -2, -1, 0, 0, 0, 0, 0, 0, 0, 1, 1, 1, 1, 1, 0, 0,
            0, 0, -1, -1, -1, -1, 0, 0, -1, -1, -1, 0, 0, 0, 1, 1, 1, 1, 1, 1,
            0, 0, 0, 0, 0, 0, 0, -1, -1, -2, -2, -1, -1, 0, 0, 0, 0, 1, 1, 0,
            0, 0, 0, 0, 0, 0, 0, 0, 0, -1, -1, -1, -2, -1, -1, -1, 0, 0, 0, 0,
            0, 0, 0, 0, 1, 2, 2, 2, 1, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, -1,
            -1, -1, 0, 0, 1, 1, 1, 0, 0, -1, -1, -1, 0, -1, -1, -1, -1, -2, -2, -2,
            -1, -1, -1, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 1, 2, 2, 2, 1, 0,
            0, 0, 0, 0, 1, 1, 1, 1, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, -1,
            -1, -2, -2, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, 0, 0, 0, 0, 0, 0,
            0, 0, 0, 1, 1, 2, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 0, 0, 0,
            0, 0, 0, 0, 0, 0, 0, 0, -1, -1, -1, -1, -1, 0, 0, 0, -1, -1, -2, -3,
            -3, -3, -2, -1, -1, 0, 0, 0, 0, 1, 1, 1, 1, 1, 1, 1, 2, 2, 2, 1,
            1, 0, 0, 1, 1, 1, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0,
            -1, -1, -2, -2, -2, -2, -2, -2, -2, -2, -2, -2, -2, -1, 0, 0, 0, 0, 1, 1,
            1, 1, 1, 1, 1, 0, 0, 0, 0, 0, 0, 0, 1, 1, 1, 1, 1, 1, 1, 1,
            1, 1, 1, 0, 0, 0, 0, -1, -1, -1, -1, -2, -2, -2, -2, -1, -1, -1, -1, -1,
            -1, -1, -1, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0,
            0, 0, 1, 1, 1, 1, 1, 1, 1, 0, 0, 0, 0, 0, 0, -1, -1, -1, -1, -1,
            0, 0, 0, 0, 0, -1, -1, -1, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0,
            0, 0, 0, 0, 0, 1, 1, 1, 1, 1, 1, 0, 0, 0, 0, 0, 0, 0, 0, 0,
            0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, -1, -1, -1, -1,
            -1, -1, 0, 0, 0, 0, 0, 0, 0, 1, 1, 0, 0, 0, 0, 0, 0, 0, 0, 0,
            0, 0, 0, 0, 0, 0, 0, 0, 1, 1, 0, 0, 0, 0, 0, 0, 0, 0, 0, -1,
            -1, -1, -1, -1, -1, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 1, 1, 0, 0, 0,
            0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0,
            0, 0, 0, 0, 0, -1, -1, 0, -1, -1, -1, -1, -1, 0, 0, 0, 0, 0, 0, 1,
            1, 0, 0, 0, 0, 0, 0, 0, 0, -1, -1, 0, 0, 0, 0, 0, -1, -1, 0, 0,
            0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, -1, -1, -1, 0, 0, 0,
            0, 0, 0, 0, 0, 0, 0, 1, 1, 1, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0,
            0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, -1, 0, 0,
            0, -1, -1, -1, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0,
            0, 0, 1, 1, 1, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0,
            0, 0, 0, 0, 0, 0, -1, -1, -1, -1, -1, -1, -1, -1, 0, 0, 0, 0, 0, -1,
            -1, 0, -1, -1, 0, 0, 0, 0, 0, 0, 0, 1, 1, 1, 1, 1, 1, 1, 1, 1,
            1, 1, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, -1, -1, -1,
            -1, -1, -1, -1, -1, -1, -2, -2, -2, -2, -1, -1, 0, 0, 0, 0, 0, 0, 0, 0,
            0, 0, 1, 1, 1, 1, 1, 0, 0, 1, 1, 1, 1, 1, 1, 0, 0, 0, 0, 0,
            0, 0, 0, 0, 0, 0, 0, -1, -1, -2, -1, -1, -1, 0, 0, -1, -1, -1, -1, -1,
            -1, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0,
            0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0,
            0, 0, 0, 0, 0, 0, 0, 0, -1, -1, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0,
            0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0,
            0, 0, 0, 0, 0,
        };
    }

    private static byte[] wave155() {
        return new byte[] {
            2, -13, -29, -5, -28, -14, -19, -23, -9, 26, 24, 8, 28, 21, 22, 11, 5, 12, 13, -6,
            4, -8, -15, 3, -8, -14, -16, -30, -30, -28, -27, -3, -7, 15, 31, 29, 28, 26, 30, 30,
            17, 2, -3, -11, -13, -18, -29, -30, -27, -27, -29, -27, -13, 3, 9, 17, 30, 30, 27, 26,
            26, 29, 11, -7, -18, -17, -28, -25, -30, -25, -24, -23, -24, -8, 1, 6, 25, 29, 26, 28,
            23, 24, 27, 27, 22, -3, -18, -26, -28, -30, -30, -20, -16, -19, -9, -2, 2, 1, 4, 15,
            22, 21, 18, 20, 19, 6, 3, 6, 11, 1, -15, -15, -10, -23, -25, -24, -17, -14, -12, -5,
            14, 16, 18, 10, 2, 2, 1, 9, 13, 22, 14, 14, 1, -3, -2, -3, -13, -12, -11, -20,
            -28, -24, -25, -14, -2, 2, 8, 19, 17, 21, 19, 15, 20, 19, 12, 13, 7, 3, -7, -12,
            -15, -24, -28, -26, -26, -20, -24, -12, -3, 6, 15, 16, 28, 28, 30, 25, 23, 17, 5, 2,
            -2, -7, -10, -11, -18, -20, -22, -21, -23, -22, -14, -7, 1, 7, 11, 27, 24, 22, 19, 18,
            11, 13, 9, 9, -1, -6, -13, -13, -16, -12, -16, -19, -20, -24, -17, -11, -3, 5, 14, 21,
            27, 25, 22, 22, 21, 15, 9, 8, 7, -8, -16, -22, -21, -22, -22, -22, -21, -22, -15, -4,
            2, 9, 15, 18, 23, 27, 26, 26, 20, 12, 8, 2, -4, -15, -21, -21, -17, -18, -21, -14,
            -10, -6, -8, -4, -1, 8, 13, 14, 21, 19, 15, 15, 7, 4, 3, -2, -6, -2, -7, -12,
            -13, -17, -12, -10, -4, -3, 0, -3, -5, -3, -2, 2, 8, 11, 11, 9, 10, 10, 9, 11,
            9, 4, 0, -2, -9, -12, -17, -13, -12, -11, -10, -7, -2, -1, -1, 3, 8, 10, 14, 13,
            15, 13, 11, 1, 1, 3, -2, -3, -5, -6, -7, -8, -8, -9, -10, -9, -5, -2, 1, 5,
            4, 8, 11, 12, 7, 5, 4, 6, -1, 0, 3, -2, -6, -7, -9, -8, -9, -9, -5, 0,
            2, 0, 2, 6, 4, 2, -3, 0, 1, 4, 0, -1, 1, -2, -5, -5, -1, 3, 3, 5,
            3, 4, 2, 2, 2, 2, 1, -3, -3, -6, -8, -10, -9, -8, -7, -5, -4, -1, 1, 4,
            5, 12, 17, 20, 13, 12, 8, 5, 0, -1, -2, -8, -11, -14, -14, -14, -14, -12, -9, -4,
            -1, 1, 5, 9, 10, 13, 14, 16, 11, 11, 7, 5, 1, -2, -6, -7, -8, -12, -11, -12,
            -13, -13, -9, -5, -4, -1, 0, 0, 3, 6, 9, 12, 13, 14, 16, 10, 5, 4, 0, -1,
            -6, -10, -9, -14, -17, -15, -16, -15, -13, -9, -3, 2, 4, 6, 11, 12, 16, 18, 17, 17,
            12, 7, 5, 4, 0, -4, -9, -12, -16, -21, -19, -14, -14, -15, -11, -6, 0, 4, 8, 12,
            16, 15, 17, 18, 16, 14, 10, 5, 0, -4, -5, -6, -10, -14, -15, -17, -19, -15, -13, -13,
            -7, -1, 0, 5, 11, 15, 15, 14, 12, 11, 10, 11, 9, 6, 3, 0, -5, -8, -11, -13,
            -13, -15, -14, -13, -10, -9, -6, -1, 2, 7, 9, 13, 12, 12, 13, 13, 14, 11, 8, 4,
            -1, -4, -7, -11, -12, -13, -13, -12, -12, -12, -9, -7, -5, 1, 5, 8, 11, 12, 13, 13,
            11, 9, 8, 4, 1, 0, -3, -5, -8, -9, -10, -11, -11, -9, -10, -7, -3, -2, -1, 0,
            3, 9, 10, 6, 3, 3, 5, 3, 6, 7, 7, 4, 0, -1, -2, -6, -7, -10, -10, -7,
            -5, -5, -5, -5, -5, -3, 0, 2, 5, 9, 8, 7, 9, 9, 9, 8, 6, 3, 0, -5,
            -6, -8, -8, -7, -7, -6, -5, -5, -4, -1, 0, 0, 2, 3, 5, 5, 5, 3, 3, 3,
            2, 2, 1, 0, -1, 0, 1, 1, -1, -3, -2, -1, -2, -3, -5, -5, -2, -3, -1, 0,
            -1, -1, 1, 0, 1, 4, 3, 3, 1, 2, 3, 1, 0, 1, 0, -1, -1, 0, 0, -1,
            -1, -3, -5, -8, -6, -4, -2, -1, 0, 0, 1, 2, 4, 4, 5, 5, 2, 3, 4, 5,
            4, 2, 0, -1, -4, -6, -6, -7, -8, -7, -6, -5, -3, 0, 2, 1, 3, 5, 5, 4,
            5, 6, 5, 5, 4, 3, 0, -3, -3, -4, -4, -6, -5, -3, -3, -2, -1, -2, -2, 0,
            0, 0, 1, 3, 2, 2, 3, 2, 3, 3, 3, 3, 1, 0, 0, -1, -2, -2, -2, -3,
            -3, -3, -3, -3, -2, -2, -2, -1, 0, 2, 4, 4, 3, 2, 1, 1, 0, 0, 0, -1,
            -1, -2, -1, -2, -2, -2, 0, 0, 0, 0, 0, 0, 0, 1, 1, 0, -2, -1, -1, -2,
            0, -2, -1, -1, 0, -1, 0, 1, 3, 4, 3, 3, 3, 2, 1, 0, -1, -2, -3, -4,
            -4, -3, -3, -4, -4, -3, -2, 0, 0, 0, 1, 2, 4, 3, 3, 4, 3, 2, 1, 1,
            2, 1, 0, -1, -2, -3, -5, -4, -4, -5, -5, -4, -2, -1, 0, 0, 1, 2, 2, 4,
            6, 7, 6, 4, 4, 4, 2, 0, -1, -1, -3, -6, -7, -8, -6, -5, -5, -3, -2, -2,
            -1, 0, 1, 2, 4, 6, 7, 7, 6, 4, 3, 2, 2, 0, -1, -2, -2, -4, -4, -4,
            -5, -7, -7, -5, -5, -3, -1, 0, 0, 1, 3, 5, 5, 6, 6, 6, 7, 6, 5, 3,
            0, -1, -3, -5, -6, -6, -6, -7, -7, -6, -5, -4, -4, -1, 1, 3, 3, 5, 5, 6,
            7, 6, 6, 4, 4, 3, 2, 0, -1, -3, -3, -4, -6, -7, -7, -7, -6, -6, -4, -2,
            -1, 0, 2, 4, 5, 5, 6, 7, 7, 6, 5, 5, 4, 1, 0, -2, -3, -5, -7, -7,
            -7, -7, -6, -6, -4, -2, -1, 0, 1, 2, 3, 3, 4, 5, 6, 6, 5, 4, 3, 2,
            1, 0, 0, -1, -3, -4, -5, -7, -7, -7, -7, -5, -5, -4, -2, 0, 2, 3, 5, 6,
            7, 7, 7, 7, 6, 6, 4, 3, 1, -1, -4, -6, -8, -9, -9, -8, -8, -7, -5, -4,
            -1, 0, 2, 3, 5, 7, 8, 8, 7, 7, 7, 5, 3, 1, 0, -1, -3, -4, -4, -6,
            -6, -6, -7, -6, -5, -5, -4, -2, 0, 1, 2, 4, 5, 5, 6, 6, 6, 6, 5, 4,
            3, 1, 0, -2, -3, -5, -6, -7, -8, -8, -7, -6, -5, -3, -1, 0, 1, 3, 5, 6,
            6, 7, 7, 7, 6, 5, 3, 1, 0, -2, -3, -4, -6, -6, -7, -6, -6, -6, -5, -5,
            -3, -1, 0, 1, 3, 5, 6, 7, 6, 6, 6, 5, 3, 1, 0, 0, -2, -3, -4, -5,
            -6, -6, -6, -6, -5, -4, -3, -1, 0, 1, 2, 3, 3, 4, 5, 5, 4, 4, 3, 2,
            2, 0, 0, -1, -2, -3, -3, 0, -1, -2, -3, -4, -4, -3, -3,
        };
    }

    private static byte[] wave156() {
        return new byte[] {
            0, -11, -12, -10, -12, -11, -15, -8, -17, -11, -4, -5, 1, -5, 3, 11, 8, 15, 19, 15,
            28, 8, 31, 15, 31, 10, 25, 5, 19, -4, 6, 1, -9, -3, -13, -16, -20, -19, -26, -20,
            -26, -13, -20, -20, -7, -12, -6, -9, -1, 11, 2, 16, 14, 17, 22, 17, 17, 22, 20, 26,
            23, 20, 16, 19, 2, 15, 1, -9, 5, -21, -8, -22, -19, -18, -26, -21, -27, -21, -21, -23,
            -17, -11, -10, -2, -5, 13, 3, 6, 5, 17, 10, 20, 21, 16, 21, 28, 21, 28, 20, 17,
            18, 11, 3, 7, -2, -4, -7, -16, -16, -17, -26, -13, -29, -20, -25, -22, -24, -18, -18, -15,
            -10, -7, -5, 0, 3, 4, 10, 13, 20, 18, 19, 24, 22, 27, 23, 28, 21, 23, 16, 11,
            9, 3, 0, -4, -8, -11, -15, -19, -20, -24, -23, -27, -25, -26, -19, -23, -17, -14, -19, -1,
            -13, 1, -3, 0, 6, 10, 16, 15, 18, 21, 23, 23, 27, 23, 28, 22, 23, 17, 12, 8,
            3, 2, -4, -4, -18, -8, -18, -17, -23, -21, -26, -25, -25, -25, -24, -21, -21, -17, -16, -10,
            -8, -3, -1, 6, 5, 11, 12, 15, 17, 22, 22, 24, 27, 23, 27, 25, 25, 23, 20, 16,
            12, 8, 3, 0, -4, -6, -11, -13, -16, -19, -18, -24, -22, -24, -26, -26, -24, -23, -21, -19,
            -17, -15, -11, -6, -3, 0, 4, 5, 10, 11, 15, 18, 19, 23, 22, 24, 25, 26, 25, 25,
            24, 21, 17, 14, 10, 5, 2, -1, -5, -8, -11, -14, -17, -18, -21, -22, -24, -25, -25, -25,
            -24, -22, -21, -19, -16, -13, -10, -7, -4, 0, 3, 6, 9, 12, 14, 16, 18, 20, 22, 23,
            24, 25, 25, 25, 24, 22, 20, 17, 13, 9, 5, 1, -2, -5, -8, -11, -14, -17, -18, -21,
            -22, -24, -25, -25, -25, -24, -22, -21, -19, -17, -13, -7, -4, 0, 3, 6, 9, 12, 14,
        };
    }

    private static byte[] wave157() {
        return new byte[] {
            0, -3, -5, -10, -17, -19, -19, -23, -22, -22, -23, -25, -28, -25, -21, -19, -15, -13, -10, -6,
            -3, -1, 1, 5, 11, 15, 18, 22, 25, 24, 20, 21, 27, 28, 25, 21, 17, 13, 9, 7,
            9, 6, 1, -3, -8, -14, -14, -14, -21, -25, -21, -18, -22, -28, -30, -25, -20, -16, -14, -14,
            -14, -11, -6, 0, 5, 10, 12, 10, 13, 21, 25, 24, 23, 25, 25, 23, 22, 22, 18, 14,
            15, 15, 8, 0, -3, -7, -11, -10, -9, -13, -19, -21, -23, -26, -24, -22, -24, -25, -22, -18,
            -18, -20, -15, -6, -2, 1, 7, 9, 6, 7, 12, 19, 23, 24, 27, 27, 25, 24, 21, 18,
            18, 19, 18, 12, 7, 2, -4, -7, -6, -7, -11, -16, -18, -18, -21, -25, -28, -27, -24, -21,
            -21, -20, -19, -17, -13, -10, -6, 0, 6, 10, 10, 9, 13, 17, 19, 23, 25, 26, 26, 27,
            25, 18, 15, 17, 16, 13, 10, 6, -1, -9, -10, -8, -9, -11, -16, -22, -24, -22, -22, -28,
            -31, -27, -20, -16, -17, -18, -14, -10, -5, 1, 6, 7, 6, 7, 13, 20, 23, 22, 22, 24,
            28, 30, 26, 18, 16, 15, 13, 12, 12, 5, -3, -5, -4, -4, -10, -18, -20, -19, -19, -21,
            -25, -29, -30, -24, -19, -19, -16, -16, -16, -12, -4, -1, 1, 5, 8, 11, 13, 16, 21, 25,
            24, 25, 28, 27, 22, 18, 18, 19, 18, 14, 6, 1, 1, -1, -4, -8, -12, -13, -17, -22,
            -23, -22, -25, -27, -25, -21, -20, -23, -23, -18, -11, -7, -4, -2, -1, 0, 8, 14, 15, 18,
            20, 20, 22, 27, 27, 24, 22, 23, 23, 19, 12, 10, 8, 5, 3, 2, -4, -11, -15, -15,
            -16, -16, -18, -24, -27, -26, -24, -25, -25, -23, -18, -14, -12, -10, -8, -5, -1, 3, 10, 14,
            14, 14, 15, 21, 28, 30, 26, 21, 21, 24, 22, 19, 15, 11, 8, 6, 3, 0, -5, -10,
            -12, -12, -13, -16, -23, -29, -28, -22, -20, -21, -25, -26, -23, -18, -12, -7, -6, -5, -1, 3,
            8, 10, 12, 13, 19, 26, 28, 25, 22, 20, 22, 24, 25, 23, 17, 9, 5, 5, 5, 1,
            -3, -9, -12, -13, -14, -19, -23, -24, -23, -22, -23, -24, -26, -26, -23, -16, -10, -8, -8, -7,
            -2, 3, 8, 11, 13, 16, 18, 21, 24, 25, 24, 24, 26, 26, 23, 19, 13, 10, 9, 9,
            5, 0, -4, -7, -10, -14, -16, -18, -20, -22, -23, -23, -25, -26, -27, -25, -19, -15, -12, -12,
            -9, -4, -1, 2, 6, 8, 12, 17, 20, 22, 21, 22, 24, 25, 27, 27, 24, 18, 13, 12,
            10, 7, 5, 1, -1, -5, -9, -14, -18, -19, -19, -19, -21, -24, -28, -28, -25, -23, -21, -18,
            -13, -9, -8, -7, -3, 0, 4, 11, 16, 16, 16, 19, 22, 25, 27, 25, 24, 24, 22, 21,
            18, 12, 8, 5, 3, 2, 1, -3, -12, -16, -14, -15, -19, -23, -24, -25, -26, -26, -23, -23,
            -22, -19, -16, -12, -7, -3, -3, -1, 4, 10, 12, 13, 16, 20, 23, 26, 28, 28, 23, 20,
            21, 20, 18, 15, 10, 7, 5, 3, 0, -6, -10, -12, -14, -16, -20, -23, -23, -24, -25, -25,
            -25, -24, -21, -18, -13, -12, -11, -11, -5, 2, 9, 12, 11, 12, 15, 19, 23, 24, 25, 25,
            26, 27, 24, 18, 12, 12, 14, 14, 8, 1, -5, -9, -10, -10, -12, -16, -19, -22, -23, -22,
            -24, -28, -28, -23, -18, -16, -16, -16, -13, -9, -2, 3, 6, 8, 9, 12, 18, 22, 22, 22,
            24, 27, 28, 25, 21, 18, 16, 16, 14, 12, 7, 1, -3, -7, -8, -9, -13, -18, -21, -22,
            -21, -22, -24, -26, -27, -25, -21, -19, -17, -14, -10, -7, -2, 2, 3, 4, 9, 14, 19, 22,
            22, 22, 19, 21, 27, 29, 26, 21, 17, 16, 12, 8, 4, 1, 0, -1, -3, -9, -17, -19,
            -21, -22, -19, -18, -23, -28, -29, -27, -24, -20, -16, -12, -9, -6, -4, -1, 1, 5, 10, 15,
            20, 23, 20, 17, 19, 25, 29, 29, 25, 21, 19, 14, 9, 7, 7, 5, 0, -3, -7, -10,
            -14, -18, -18, -18, -18, -21, -27, -30, -27, -24, -23, -20, -14, -12, -12, -9, -5, -2, 0, 5,
            12, 16, 17, 18, 19, 21, 25, 28, 27, 25, 24, 20, 16, 14, 14, 12, 8, 4, 1, -3,
            -8, -11, -14, -17, -17, -18, -20, -24, -26, -25, -26, -26, -22, -18, -17, -16, -14, -9, -4, 0,
            4, 6, 7, 11, 15, 17, 20, 24, 26, 25, 25, 26, 25, 21, 18, 15, 14, 11, 8, 4,
            -1, -4, -5, -7, -11, -14, -18, -22, -23, -24, -24, -27, -27, -24, -20, -18, -18, -17, -14, -10,
            -4, 1, 3, 3, 7, 9, 13, 19, 23, 25, 23, 25, 26, 26, 22, 18, 18, 20, 19, 15,
            8, 0, -3, -1, -3, -6, -9, -14, -19, -24, -23, -22, -23, -24, -23, -23, -24, -23, -21, -18,
            -13, -5, -1, -1, 0, 1, 5, 9, 16, 22, 24, 23, 20, 20, 22, 27, 29, 27, 20, 16,
            14, 9, 3, 2, 4, 3, -2, -7, -12, -18, -23, -21, -16, -17, -21, -25, -30, -31, -25, -19,
            -16, -14, -10, -7, -7, -5, -1, 1, 6, 12, 18, 21, 19, 20, 23, 22, 24, 27, 28, 25,
            19, 15, 12, 11, 8, 6, 3, 0, -3, -5, -10, -17, -19, -19, -23,
        };
    }

    private static byte[] wave158() {
        return new byte[] {
            -1, -1, -3, 3, -3, -1, 2, 0, 6, 2, 0, 0, -4, -4, -7, -2, 0, -1, -8, -3,
            -3, -2,
        };
    }

    private static byte[] wave159() {
        return new byte[] {
            1, 2, 1, 2, 3, 1, 0, 1, 1, 1, 1, 3, 1, 2, 2, 3, 2, 3, 2, 2,
            1, 2, 1, 1, 1, 1, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0,
            0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, -1, 0, -1, -2,
            -2, -2, -4, -2, -1, -3, -1, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, -2, -3,
            -2, -2, -2, -3, 0, 0, 0, 0, 0, 0, 0, -1, -2, 0, -1, 0, 0, 0, 0, 0,
            1, 1, 1, 1, 1, 0, 2, 1, 1, 2, 2, 1, 2, 3, 2, 3, 2, 1, 2, 1,
            3, 0, 0, 1, 1, 1, 1, 1, 2, 2, 1, 2, 3, 1, 2, 1, 3, 2, 2, 2,
            1, 1, 1, 0, 1, 1, 0, 1, 2, 1, 0, 0, 0, 1, 0, 1, 0, -1, -1, -2,
            -2, -3, -4, -3, -4, -4, -2, -4, -4, -3, -3, -2, -3, -1, -2, -1, -2, -2, -3, -3,
            -3, -3, -3, -3, -4, -3, -2, -3, -1, -2, -2, -3, -2, -1, -1, 0, 0, 0, 0, 0,
            0, 1, 1, 1, 2, 2, 1, 1, 2, 1, 2, 2, 3, 3, 4, 4, 3, 3, 5, 4,
            3, 3, 2, 0, 0, 0, 0, 0, 1, 1, 0, 0, 0, -1, -1, -2, -2, -2, -2, -1,
            -1, -1, -2, -2, -1, -1, 0, -1, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 1, 0,
            0, 0, 0, -1, -1, -1, -2, -1, -2, -1, -1, 0, -1, 0, 0, -1, -1, -2, -3, -3,
            -2, -1, -1, 0, 2, 0, 2, 2, 3, 3, 5, 4, 4, 4, 0, 0, 0, -3, -4, -3,
            -3, -3, -3, -3, -3, -2, -3, -3, -1, 0, -1, -1, 0, 0, -1, -1, 0, -1, -1, 0,
            -1, -1, -1, -1, -1, 0, 0, 0, 1, 1, 1, 4, 3, 4, 4, 4, 3, 3, 2, 2,
            1, 2, 0, 2, 1, 2, 1, 2, 2, 4, 4, 3, 3, 2, 2, 2, 0, 0, 0, 0,
            0, 0, 0, 0, 1, 2, 1, 3, 2, 2, 2, 3, 2, 1, 1, 1, 1, 0, 0, 0,
            0, -1, 0, 0, 0, 1, -1, -1, -1, -2, -3, -2, -2, -2, -2, -1, 0, 0, -1, -2,
            -1, 0, 0, -1, 0, 0, -2, 0, 1, 0, 2, 1, 3, 2, 1, 2, 1, 1, 4, 1,
            2, 1, 0, 0, 0, 0, 2, 5, 5, 5, 7, 8, 7, 7, 6, 5, 5, 2, 0, 0,
            0, -2, -1, 1, 3, 5, 6, 4, 4, 3, 1, -2, -2, -3, -4, -6, -9, -11, -12, -14,
            -11, -12, -6, -6, -2, 1, 6, 6, 6, 9, 11, 10, 10, 10, 9, 6, 2, 1, -1, -2,
            -2, -4, -9, -10, -10, -13, -14, -13, -17, -18, -16, -16, -11, -14, -13, -18, -19, -18, -18, -19,
            -16, -13, -10, -2, 0, 0, 6, 13, 12, 13, 16, 6, 5, 5, 0, -5, -5, -2, 0, 0,
            0, 1, 4, 13, 14, 9, 9, 15, 18, 24, 14, 13, 21, 18, 11, 6, 6, 0, 3, 8,
            4, 2, 6, 9, 11, 12, 7, 6, 3, -1, -11, -16, -22, -26, -26, -26, -29, -31, -12, -5,
            -11, 1, 22, 18, 16, 27, 30, 18, 12, 14, 4, 0, -5, -1, -1, -2, -2, -1, 1, 6,
            6, 3, 0, 0, -4, -8, -7, -7, -10, -5, -5, -1, -2, -1, 0, 0, 1, 0, 0, -1,
            -5, -5, -7, -9, -10, -9, -10, -11, -12, -10, -8, -5, -2, -2, 1, 3, 6, 7, 8, 8,
            7, 5, 6, 4, 3, 3, 1, 1, 1, 1, 2, 3, 2, 4, 4, 4, 3, 2, 1, 2,
            1, 0, 1, 2, 1, -1, 0, -1, -3, -2, -2, -3, -3, -4, -6, -6, -4, -4, -3, -3,
            -4, -2, -1, -1, 0, 0, 1, 1, 1, 1, 2, 0, 0, 0, 1, 0, 1, 1, 1, 1,
            0, 0, 0, 2, 2, 0, 0, 2, 1, 2, 2, 0, -1, -1, -1, -2, -2, -1, -2, -3,
            -1, -3, -2, -2, -4, 0, 0, -1, 0, -1, -4, -6, -3, -1, -2, -2, -2, -1, -1, -1,
            1, 3, 2, 4, 2, 3, 2, 0, -5, -2, -1, 0, -1, 1, 2, 2, 0, 0, 3, 4,
            4, 5, 6, 6, 4, 4, 2, 4, 5, 4, 6, 4, 3, 5, 3, 3, 2, 2, 3, 1,
            2, 2, 2, 1, 1, 3, 1, 2, 2, 2, 3, 2, 2, 3, 1, 0, 0, 1, 0, 0,
            0, -1, 0, -1, -1, -1, 0, -2, -2, -3, -3, -4, -4, -4, -4, -4, -3, -4, -4, -3,
            -3, -4, -3, -4, -3, -5, -3, -2, -3, -2, -3, -1, -1, -4, -2, -4, -5, -4, -3, -1,
            -2, -2, 0, 0, 0, 0, 2, 2, 1, 2, 2, 2, 1, 2, 3, 2, 3, 4, 3, 3,
            3, 3, 3, 4, 2, 2, 1, 2, 1, 0, 2, 1, 0, 0, 0, 0, 0, 0, 0, 0,
            0, -1, -1, -1, 0, 0, -1, -1, -1, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0,
            1, 0, 0, 0, 0, -1, 0, 0, 0, 1, 0, 0, 0, 0, 0, -1, -1, 0, 1, 3,
            3, 4, 2, 2, 0, 2, 1, 0, 0, 0, 0, 0, 0, 0, 0, -1, -1, 0, -2, -3,
            -3, -3, -3, -1, -4, -3, -4, -4, -4, -1, -3, -4, -1, -3, -1, -2, -2, -1, -2, -1,
            -1, 0, 0, 1, 1, 1, 1, 2, 1, 0, 0, 0, 1, 1, 1, 0, 1, 1, 1, 0,
            0, 0, 2, 0, 1, 2, 1, 0, 1, 2, 2, 1, 4, 2, 4, 2, 4, 3, 2, 2,
            2, 4, 3, 3, 3, 4, 2, 3, 3, 4, 2, 2, 0, 2, 0, 1, 0, 0, 0, 0,
            0, -1, 0, -1, -2, -2, -2, -2, -2, -3, -3, -2, -3, -2, -3, -2, -4, -4, -3, -4,
            -3, -2, -4, -3, -2, -4, -4, -3, -4, -3, -2, -3, -2, -2, -1, 0, 0, -2, 0, 0,
            0, 0, 0, 0, 0, 0, 0, 1, 2, 1, 1, 3, 3, 2, 3, 2, 2, 3, 2, 2,
            3, 2, 1, 1, 1, 1, 1, 0, 1, 0, 0, 0, 0, -1, 0, -1, 0, 0, -1, 0,
            0, -1, -1, -1, -1, -1, 0, 0, 1, 0, 0, 0, 0, 0, 0, 0, 0, 0, 1, 2,
            1, 2, 3, 1, 0, 1,
        };
    }

    private static byte[] wave160() {
        return new byte[] {
            -1, -5, -2, 8, 12, 4, -8, -12, -9, -2, 1, 0, 7, 20, 20, 3, -11, -10, -1, 5,
            10, 7, -5, -16, -17, -11, -5, 0, 1, -6, -19, -24, -15, 0, 18, 30, 27, 7, -12, -18,
            -15, -1, 17, 25, 15, 0, -10, -13, -6, 2, 6, 0, -14, -27, -31, -20, -1, 12, 12, 0,
            -14, -19, -13, 2, 21, 31, 28, 15, 0, -9, -11, -5, 5, 13, 14, 6, -6, -11, -6, 0,
            1, -1, -3, -7, -13, -12, -6, 1, 9, 15, 12, 0, -4, 4, 17, 25, 28, 24, 11, -3,
            -9, 0, 5, 7, 5, -3, -11, -15, -14, -12, -4, 1, 1, -2, -1, 8, 13, 7, -1, -3,
            2, 11, 16, 2, -9, 9, 29, 25, 9, -6, -12, -2, 6, -2, -15, -14, -8, -5, -3, -6,
            -9, -2, 9, 10, 9, 7, 2, 8, 13, 8, -1, -6, 0, 13, 20, 16, 3, -7, -10, -8,
            -1, -2, -8, -6, -3, -1, -2, 0, -1, -6, -4, 0, 0, -2, 2, 6, 9, 11, 8, 0,
            -8, -7, -5, -3, 0, 2, 0, -6, -16, -18, -13, -9, -6, -5, -6, -6, -4, -9, -11, -7,
            -4, -3, -5, -6, -3, -4, -3, -2, -5, -4, -5, -6, -6, -6, -9, -10, -8, -8, -8, -6,
            -8, -8, -5, -3, -3, -7, -10, -12, -10, -8, -5, -3, -4, -3, 0, -2, 0, 1, -2, -2,
            1, 3, 0, -2, -6, -4, -2, -2, -1, -5, -9, -4, 1, -1, 0, 2, -2, -1, 2, 3,
            1, 3, 5, 7, 10, 6, 2, 1, 4, 8, 5, 2, 2, 2, 3, 5, 4, 5, 3, 1,
            0, -3, 0, 7, 6, 4, 4, 0, -1, 0, 3, 6, 10, 11, 4, 2, 3, 4, 8, 6,
            2, 4, 3, 3, 2, 1, 1, -2, 1, 3, 8, 7, 4, 2, 1, 4, 5, 7, 5, 4,
            2, 3, 5, 5, 4, 2, -1, -1, 0, 0, 1, 1, 0, 1, 0, 1, 6, 4, 1, 1,
            2, 0, -1, 1, 2, 1, -1, -3, -3, -3, -2, -3, -4, -3, -4, -5, -1, -4, -1, -3,
            -6, 0, 1, 1, 0, 1, -1, 0, 0, -5, -5, -3, -3, -2, -5, -5, -7, -8, -9, -7,
            -3, -6, -7, -5, -5, -4, -3, -1, -4, -5, -3, -1, -1, -3, -2, -5, -2, 0, 0, -1,
            -5, -7, -8, -7, -4, -2, 3, 1, -2, -3, -4, -2, 0, 2, 1, 7, 5, -1, 0, -3,
            -4, -1, 1, 3, 0, -4, -2, 2, 5, 3, 3, 1, 1, 3, 5, 8, 4, 2, -2, 1,
            1, 0, 3, 0, 1, 2, 0, 1, 5, 2, 0, 0, 0, 2, 3, 3, 5, 7, 3, 1,
            3, 5, 4, 2, 0, 0, 1, 1, 2, 2, 3, 0, 0, 1, 0, 0, 0, 0, 0, -1,
            2, 5, 2, 1, -1, -3, 0, 0, 0, -2, -4, -3, 2, 3, 0, 0, -1, -1, 2, 3,
            1, -1, -4, -4, 0, 2, -1, -2, -4, 0, 3, 0, 0, -2, -1, 2, 0, -3, -6, -3,
            -1, 1, 1, 1, 0, -1, -1, -2, 0, 0, 2, 1, -5, -3, -2, 0, 2, 1, 1, -1,
            -2, -1, -1, -1, -2, -5, -4, 0, 1, -1, 0, 0, -3, -3, 0, 1, 3, -1, -3, -2,
            0, 1, -3, -3, -3, 0, 2, 0, 0, -4, -4, -3, -2, -2, 0, 5, 2, -3, -3, 1,
            2, 0, 0, -2, -3, 0, -1, -2, -1, 1, 2, 0, 0, 0, -2, -1, 2, 5, 5, 0,
            -2, -1, -2, 0, 2, 2, 1, 0, 3, 2, -2, 0, 4, 4, 1, -4, -3, 0, 3, 2,
            2, 1, -1, -2, 0, 2, 4, 3, 0, 1, 1, 0, 0, 0, 0, 3, 2, -2, -1, 0,
            2, 1, 1, 2, 2, 3, 1, -1, -2, 1, 2, 1, 2, 0, -1, -1, 0, 0, 0, -2,
            -3, 0, 1, 1, 0, 2, 3, 0, 0, 0, -2, 0, 0, 0, 3, 2, -3, -3, -4, -3,
            -2, -3, -1, 0, 0, 1, 1, 1, 1, 0, 0, -1, 0, 0, -2, -1, 3, 6, 0, -3,
            -3, 0, 2, 0, 0, -3, -1, 0, -2, -4, -2, 0, 0, 1, 1, 0, 2, 3, 3, 3,
            0, 0, 1, 0, 0, 0, -2, 0, 0, 0, 0, -3, -2, 1, 1, -3, -3, 4, 6, 2,
            -2, -1, 2, 2, 1, -1, -2, 2, 2, -1, 0, 0, 1, 0, -1, -2, -3, -3, -2, 0,
            0, 0, -1, -1, 1, 1, 1, 0, -2, -2, 0, 2, 2, 1, -1, -2, -2, -2, -2, 0,
            0, 0, -1, -2, -2, 0, 0, 0, 0, 0, 0, -2, -1, 0, 0, 0, 0, 0, 0, 1,
            0, -1, 0, 1, 3, -1, -4, -3, 0, 1, 1, 1, 0, 0, 1, 0, 0, 1, 0, 0,
            0, -2, -2, -1, -1, 0, 2, 2, 0, 0, 0, 2, 3, 3, 3, 0, -1, 2, 2, 0,
            0, 0, 0, 1, 0, 0, -2, -4, -2, 0, 1, 2, -2, 0, 2, 3, 3, 2, 3, 0,
            0, 0, -1, 0, 2, 0, -1, 0, 2, 2, 0, -1, -2, -1, 0, 1, 0, -1, 0, 1,
            2, 2, 1, 1, 0, 0, 1, 0, -2, -1, 0, 0, 0, 0, 0, 2, 1, 1, 2, -1,
            -3, -3, 0, 0, -1, 0, 0, 0, 1, 2, 1, 0, 0, 0, 0, 0, -2, -4, -2, 2,
            4, -1, -2, -2, -2, -2, -1, 0, 0, 1, 1, 2, 0, -2, 0, 2, 3, -1, -2, 0,
            0, -1, -2, -1, 0, 0, -1, -2, -1, -1, -1, 1, 2, 0, 0, 1, 1, 1, 0, 1,
            2, 1, -2, -4, -1, 1, 1, 0, -1, 0, 2, 1, -1, 0, 1, 1, 1, 0, 0, 1,
            1, 0, 0, -1, -1, 0, 2, 2, 0, 0, 2, 1, 0, 0, -1, 0, 0, 0, 1, 1,
            0, -1, -1, 0, 0, 0, 1, 3, 2, 0, 0, 0, 0, 0, 0, 0, -2, 0, 4, 4,
            1, 0, 0, -1, 0, 2, 0, -1, 0, -1, -1, 0, 0, -3, -5, 0, 5, 4, -1, -3,
            -3, 0, 2, 0, -1, 0, 0, 0, 0, -1, 0, 1, 1, 0, -1, -1, -1, -2, -2, 0,
            1, 0, -2, -3, -4, 0, 1, 0, 0, 0, 0, 0, -2, -2, -1, 0, -1, 0, 0, 0,
            -1, 0, 1, 0, -1, 0, 1, 1, 0, 0, -1, -1, 0, 0, 0, -1, 0, 0, -1, -2,
            -1, -1, 0, 2, 3, 1, 0, 0, -1, -1, 1, 0, -1, -1, 0, 2, 0, -1, -1, -1,
            -1, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 1, 1, 0, 0, 0, 0, 0, 1,
            0, 0, 1, 0, -1, -1, 0, 0, 0, 1, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0,
            0, 0, 0, 0, 1, 0, -1, 0, 1, 1, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0,
            0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0,
        };
    }

    private static byte[] wave161() {
        return new byte[] {
            0, 1, 5, 23, 26, 16, 26, 20, 19, 1, 23, 29, 4, 16, 11, -1, 18, 10, 7, 22,
            18, -5, -13, -12, -7, 0, 21, 17, 14, 11, 5, -2, -19, -3, -12, -15, -14, -26, -30, -21,
            -6, -24, -15, -4, -6, -13, -11, -14, -28, -25, -26, -8, 7, -13, -4, -3, 6, -11, -23, -27,
            -22, -28, -24, -21, -16, -16, -2, -5, -15, -19, -6, -16, -12, -27, -28, -21, -23, -24, -13, -9,
            12, 0, 5, -13, -10, 11, 0, 11, 6, -6, 0, 10, 3, 6, -9, -10, 11, 23, 5, 0,
            5, 0, 1, 17, 15, 14, 28, 12, 0, 14, 14, 8, 16, 3, 7, 17, 10, 12, 18, 24,
            20, 3, -6, 0, 12, 3, 3, 15, 21, 15, 9, 16, 17, 15, 15, 18, 3, 6, 19, 10,
            11, 15, 16, 17, 17, 19, 20, 29, 22, 18, 20, 26, 29, 24, 22, 22, 23, 23, 24, 25,
            27, 27, 28, 27, 27, 27, 25, 23, 21, 20, 21, 18, 20, 19, 19, 19, 15, 11, 14, 13,
            14, 11, 13, 10, 15, 7, 6, 6, 7, 12, 3, -1, -1, -7, -8, -13, -14, -10, -17, -19,
            -18, -14, -14, -13, -17, -18, -18, -18, -22, -22, -26, -26, -27, -27, -28, -28, -28, -27, -28, -27,
            -27, -27, -27, -27, -27, -27, -27, -26, -27, -26, -26, -26, -26, -26, -26, -25, -26, -25, -26, -25,
            -24, -19, -21, -24, -22, -19, -19, -22, -27, -27, -28, -27, -25, -28, -25, -19, -20, -19, -13, -13,
            -19, -17, -16, -16, -12, -18, -15, -6, -3, -10, -19, -17, -10, -4, -2, -7, -13, -14, -8, -8,
            -9, -11, -9, -10, -4, -1, 0, -1, 2, 8, 17, 19, 11, 17, 21, 23, 25, 28, 24, 25,
            28, 27, 27, 27, 27, 26, 27, 25, 23, 26, 27, 25, 27, 23, 26, 26, 26, 26, 26, 26,
            26, 26, 25, 25, 25, 25, 25, 25, 25, 25, 25, 24, 24, 24, 24, 23, 24, 23, 24, 19,
            18, 20, 17, 17, 13, 17, 21, 19, 25, 24, 19, 13, 12, 18, 12, 16, 11, 18, 16, 18,
            18, 17, 12, 4, 0, 6, -3, -11, -12, -15, -4, 1, -5, -15, -17, -16, -16, -19, -29, -15,
            -15, -15, -11, -3, -21, -27, -26, -9, -13, -8, -14, -13, -16, -19, -19, -23, -16, -15, -22, -17,
            -17, -15, -14, -20, -19, -18, -12, -21, -25, -23, -21, -18, -23, -25, -28, -26, -28, -27, -28, -27,
            -28, -27, -28, -27, -28, -28, -27, -27, -24, -24, -28, -25, -26, -23, -24, -23, -24, -18, -18, -17,
            -15, -22, -19, -13, -20, -17, -3, -14, -13, -8, -12, -6, -6, 0, -8, -2, 1, 3, 2, 3,
            1, 7, 6, 5, 8, 12, 12, 4, 6, 11, 15, 16, 19, 19, 20, 19, 20, 18, 20, 24,
            26, 29, 21, 22, 27, 28, 24, 17, 19, 26, 18, 20, 28, 23, 22, 25, 18, 19, 28, 23,
            24, 23, 22, 23, 26, 21, 28, 26, 19, 28, 22, 14, 21, 18, 14, 21, 16, 10, 3, 11,
            8, 18, 16, 21, 16, 10, 19, 23, 15, 18, 18, 25, 21, 15, 26, 28, 16, 15, 16, 21,
            17, 14, 11, 19, 23, 11, 1, 18, 23, 17, 8, 11, 23, 9, 0, 0, 1, 13, 13, 10,
            9, -8, 1, 1, -10, -12, -18, -16, -13, -7, -13, -3, -10, -20, -17, -15, -18, -16, -18, -27,
            -26, -17, -30, -27, -27, -21, -22, -27, -26, -26, -26, -28, -24, -23, -25, -19, -19, -23, -26, -26,
            -26, -24, -25, -26, -22, -22, -20, -17, -21, -23, -21, -20, -24, -27, -23, -22, -24, -29, -26, -20,
            -15, -11, -13, -12, -12, -8, -4, -6, -12, -10, -15, -5, -9, -21, -17, 0, -7, -16, -22, -9,
            -9, -9, -20, -18, 0, -2, -11, -5, -5, 0, 11, -3, -11, -2, 6, 7, 1, 3, 1, -1,
            7, 12, 16, 16, 15, 14, 12, 1, 25, 22, 19, 15, 5, 17, 20, 15, 18, 21, 21, 20,
            19, 22, 21, 28, 26, 17, 12, 13, 11, 21, 26, 25, 27, 19, 11, 23, 23, 25, 27, 26,
            10, 18, 23, 19, 17, 24, 27, 16, 17, 21, 24, 14, 14, 4, 23, 28, 19, 11, 14, 16,
            25, 18, 6, 1, 24, 26, 10, 8, 10, 10, 26, 13, 14, 9, 11, 19, 7, -2, 5, 0,
            5, 4, 3, 0, -4, 9, 6, 0, 4, 3, -3, 1, 2, -3, -10, -3, -4, 8, -2, -12,
            -5, -15, -11, -4, -2, -17, -23, -21, -16, -7, -13, -21, -14, -21, -20, -7, -22, -31, -14, -18,
            -26, -10, -19, -23, -21, -13, -20, -25, -23, -23, -22, -16, -17, -22, -24, -11, -18, -23, -19, -28,
            -27, -22, -25, -28, -24, -23, -17, -25, -23, -18, -20, -16, -24, -21, -13, -17, -18, -19, -12, -7,
            -16, -22, -22, -19, -14, -13, -22, -28, -15, -15, -17, -5, -14, -18, -16, 0, -6, -8, 5, -2,
            -2, -5, -3, 0, -5, -4, 0, -1, -8, -9, 1, 4, 6, 10, 7, 12, 12, 16, 10, 15,
            17, 17, 27, 23, 22, 28, 25, 25, 26, 22, 24, 12, 16, 27, 26, 25, 21, 10, 18, 19,
            16, 27, 20, 9, 8, 18, 29, 25, 16, 6, 22, 24, 22, 17, 16, 21, 29, 26, 17, 6,
            3, 5, 6, 9, 16, 0, 6, 11, 25, 16, 18, 15, 14, 26, 26, 20, 4, 19, 21, 23,
            24, 14, 8, 18, 15, 6, 8, 1, 18, 18, 8, 16, 20, 10, 0, 0, 2, 18, 18, 4,
            -2, -4, 6, -1, 3, -9, 1, 14, -2, -8, -3, -3, 3, -1, -10, -2, 3, -2, -11, -8,
            -18, -10, -8, -15, -16, -14, -8, -13, -20, -13, -16, -21, -18, -8, -14, -22, -19, -17, -20, -15,
            -11, -27, -26, -27, -20, -19, -19, -27, -27, -15, -14, -8, -18, -17, -14, -11, -8, -19, -15, -18,
            -10, -16, -15, -12, -12, -21, -23, -25, -18, -17, -18, -27, -14, -11, -11, -18, -30, -18, -14, -13,
            -12, -20, -25, -24, -17, -6, -8, -13, -20, -18, -13, -10, -11, -7, -8, -15, -13, -6, 10, -6,
            -3, -10, 0, 3, -10, -6, -4, -1, 0, -5, -6, 8, 5, -3, -1, 9, 14, 11, 12, 8,
            7, 10, 7, 1, 1, 9, 18, 20, 18, 17, 21, 17, 21, 20, 26, 21, 22, 19, 17, 28,
            24, 21, 25, 25, 14, 11, 16, 30, 19, 26, 21, 19, 26, 25, 20, 21, 16, 8, 15, 24,
            26, 16, 12, 21, 20, 25, 16, 13, 19, 23, 10, 5, 14, 22, 25, 10, 9, 8, 18, 16,
            18, 19, 12, 4, 8, 20, 27, 25, 15, 7, 12, 18, 20, 9, 6, 13, 18, 22, 12, 4,
            -4, -1, 7, 12, -2, -6, 5, 3, 2, -6, -1, 1, -1, -11, -9, 1, 11, -8, -5, -5,
            0, -4, -18, -12, -10, -17, -16, -23, -15, -10, -20, -17, -11, -14, -7, -15, -18, -21, -14, -19,
            -17, -27, -24, -18, -23, -23, -16, -19, -22, -15, -14, -14, -24, -23, -23, -25, -13, -11, -27, -24,
            -16, -5, -9, -19, -17, -24, -20, -19, -23, -18, -21, -22, -13, -13, -24, -31, -17, -6, -18, -23,
            -28, -22, -19, -19, -20, 0, -2, -7, -18, -27, -18, -2, -15, -12, -9, -16, -14, -7, -5, 0,
            -3, -16, -21, -13, -5, -1, -7, 0, -9, -6, 8, 9, 5, 0, -2, 0, 3, 8, 12, 0,
            3, 10, 14, 16, 18, 10, 10, 20, 17, 3, 13, 19, 8, 15, 19, 24, 29, 15, 4, 19,
            20, 15, 20, 19, 19, 14, 17, 15, 25, 22, 15, 14, 24, 30, 20, 20, 19, 16, 20, 18,
            20, 25, 29, 23, 11, 24, 19, 17, 13, 11, 13, 24, 18, 15, 20, 22, 24, 27, 14, 8,
            13, 15, 21, 13, 13, 12, 13, 24, 11, 0, 12, 18, 8, 1, 0, -3, 9, 7, 3, -1,
            8, 9, 9, -6, 0, 13, 10, -6, -9, 0, 10, 4, -11, -20, -8, -5, -11, -9, -22, -7,
            -16, -11, -11, 0, -12, -15, -12, -9, -11, -21, -15, -21, -25, -15, -5, -10, -15, -23, -18, -16,
            -16, -17, -21, -25, -30, -21, -21, -26, -25, -19, -4, -11, -22, -19, -10, -11, -17, -30, -27, -21,
            -9, -11, -15, -10, -5, -7, -16, -23, -23, -15, -10, -1, -6, -23, -4, -8, -9, -2, -4, -11,
            -19, -10, -11, -7, -21, -16, -9, -2, -9, 3, 4, -1, -2, 3, 5, 1, 2, -8, -13, 5,
            6, -7, -6, -4, -10, 1, 14, -7, -9, 6, 13, 9, 10, 10, 5, 2, 10, -3, -3, 1,
            10, 7, -1, 9, 5, 6, 11, 3, 13, 13, 7, 11, 10, 17, 13, 15, 22, 29, 26, 20,
            9, 21, 18, 13, 3, 17, 12, 12, 14, 19, 15, 10, 18, 8, 17, 19, 6, 16, 24, 20,
            13, 9, 18, 19, 25, 27, 28, 25, 13, 5, 9, 15, 13, 13, 4, 9, 15, 13, 15, 13,
            9, 22, 16, 5, 9, 11, 7, 6, 2, 5, -2, 6, 8, 3, 2, 0, -4, 16, 2, 0,
            16, 4, 15, 8, -8, -3, 6, -3, -2, -1, -4, -2, -8, -6, -1, -16, -9, -1, -6, -22,
            -26, -20, -5, -15, -17, -22, -10, -7, -7, -20, -19, -24, -12, -16, -28, -25, -20, -20, -19, -21,
            -26, -21, -14, -22, -20, -6, -9, -9, -15, -18, -5, -3, 8, -8, -11, -11, 1, 2, -7, -1,
            5, 3, -12, -7, -9, 6, -2, -18, -16, -12, -9, -5, -6, -17, -21, -4, -12, -13, -15, -8,
            -5, -19, -20, -19, -4, -9, -19, -11, -10, -16, -10, -17, -15, -12, -18, -1, 0, -16, -11, -10,
            0, -3, -2, -7, 0, 0, -3, 0, 0, -3, -10, -2, 5, 3, 2, -8, 5, 17, 7, 0,
            4, 1, 1, 4, 5, 9, 12, 4, 13, 9, 7, 14, 10, 18, 16, 11, 17, 14, 16, 21,
            13, 15, 9, 12, 11, 13, 8, 16, 23, 13, 17, 14, 13, 19, 18, 4, 11, 13, 17, 18,
            7, 10, 24, 16, 17, 10, 15, 16, 14, 9, 4, 14, 28, 23, 17, 13, 10, 16, 24, 18,
            5, -1, 4, 6, 7, 16, 10, 2, 0, -2, 11, 11, 4, 4, 5, 2, 6, -2, 3, 0,
            0, 9, 10, 3, -2, 0, -3, -2, -5, 6, -7, -10, -5, 3, 2, -4, -8, -6, -5, -6,
            1, 2, -10, -6, -5, -6, -7, -9, -8, -6, -9, -6, -17, -15, -18, -22, -18, -13, -8, -11,
            -10, -16, -20, -4, -11, -16, -13, -12, -10, -11, -7, -11, -17, -23, -8, -5, -12, -16, -18, -9,
            -3, -2, -11, -11, -7, -10, -7, -8, -14, -8, -12, -17, -8, -14, -5, -16, -15, 0, -8, -12,
            -16, -7, -6, -4, 0, 0, -6, -10, -16, -6, -10, -16, -13, -13, -7, -10, -9, -6, 2, 2,
            -7, -10, -6, 1, -2, -2, -5, -4, -9, -11, -6, 0, 1, -5, -1, 4, 10, -2, 3, 5,
            9, 8, 14, 7, 10, 1, 0, 9, 2, -1, 1, 5, 6, 4, -1, 3, 4, 19, 8, 8,
            14, 11, 6, 18, 18, 9, 14, 17, 11, 8, 18, 22, 17, 17, 15, 12, 7, 10, 18, 26,
            27, 24, 19, 23, 7, 8, 17, 17, 13, 12, 13, 14, 19, 17, 11, 15, 10, 10, 2, 0,
            2, 14, 10, -3, 7, 16, 11, 5, 5, 8, 6, 4, 1, 0, 0, 1, 4, -2, -1, -2,
            -2, -6, 0, -3, -1, 6, -2, -9, 0, 6, 11, -7, -5, -12, -2, 1, -12, -13, -11, -10,
            -9, -6, -10, -6, -11, -19, -20, -15, -9, -7, -14, -10, -2, 0, -10, -13, -10, -9, -8, -11,
            -15, -13, -6, -11, -11, -10, -7, -16, -9, -6, -5, -10, -20, -20, -15, -12, -11, -7, -25, -22,
            -11, -14, -8, -19, -11, -13, -7, -4, -21, -12, -8, -6, -7, -14, -18, -18, -7, 2, -1, -9,
            -1, -5, 5, 6, 0, -7, -8, -4, 0, 0, -5, -8, -12, -6, -3, 1, -3, -8, -2, 0,
            -6, -3, 0, 0, 4, -2, -6, -5, 4, 1, -4, 0, -5, -1, -1, -5, -5, 2, 1, 0,
            -2, -1, 5, 9, 3, 7, 15, 16, 8, 5, 7, 28, 21, 12, 6, 8, 8, 11, 14, 3,
            9, 13, 15, 13, 13, 3, 14, 15, 13, 15, 11, 16, 15, 6, 8, 13, 21, 15, 12, 12,
            8, 10, 16, 2, 9, 19, 15, 15, 3, 7, 25, 17, 12, 6, 8, 21, 18, 13, 1, -1,
            5, 16, 12, 4, 4, 6, 13, 12, -1, -2, 0, 8, 9, -3, -14, -10, -11, -11, -1, 0,
            -1, -3, -10, -8, -1, 0, -12, -8, -8, -7, -7, -9, -12, -11, -13, -6, -5, -12, -6, -5,
            -5, -3, -5, -8, -5, -7, -8, -8, -9, -6, -2, 0, -6, -9, -2, -3, 4, 3, -1, -7,
            -10, -5, -1, 0, -1, 0, 1, -3, -2, -4, -6, -3, -7, -1, -5, -7, -2, 1, -2, -6,
            -8, 0, 0, 0, -7, -8, -12, -8, 1, -2, -6, 0, -7, -3, -9, -15, -10, -8, 1, -1,
            -14, -18, -4, 0, -5, -6, -8, -7, -3, -5, -8, 2, 2, -8, -10, -10, -6, 2, 2, -6,
            -5, 4, 2, 14, 8, -9, 0, 3, 4, -4, 0, 7, 9, 9, 9, 8, 9, 11, 8, 7,
            9, 10, 1, 4, 8, 7, 10, 8, 11, 7, 0, 8, 11, 8, 3, 8, 18, 13, 15, 12,
            9, 9, 1, 7, 7, 6, 6, -1, 4, 7, 7, 5, -1, -2, -2, 0, 2, 0, 0, 0,
            0, -8, -5, 0, 4, -2, 4, 2, 1, 0, -3, 0, 1, 6, -2, -5, -2, -9, -1, 0,
            0, 0, 0, -3, 0, 1, -9, 1, 8, 5, -2, -5, 2, 0, -1, 5, -3, 3, 0, -8,
            -3, 7, 11, 5, -2, -8, 0, 4, 0, -8, -10, 0, -3, -12, -6, 0, 0, -10, -12, -9,
            -5, 1, -2, 2, 1, 3, -2, -6, -1, -2, 0, 3, -6, -10, -7, -11, -5, 7, -3, -8,
            -10, -10, 0, 7, -5, -6, 0, -2, -11, -8, -8, 0, -4, -5, 0, 4, 4, 2, 5, 8,
            10, 1, 7, 9, 1, 1, 3, 9, 10, 5, -6, 3, 15, 12, -3, -7, -6, -1, 6, 5,
            1, 6, 3, 1, 8, 0, 0, 2, 1, 2, 5, -4, 0, 8, 4, 0, 4, 0, -3, 1,
            -1, 2, 7, 0, -4, 6, 4, 1, 3, 5, 8, 2, 9, 8, 0, 5, 5, 1, -4, -6,
            -4, -4, 4, 2, 1, -6, -10, 1, 2, 0, 0, -3, -4, 0, 3, 10, 0, 4, -2, -4,
            4, 7, 6, 0, 1, 0, 0, -2, -5, -8, -9, -2, -5, -9, -8, -7, -5, -4, 0, 1,
            -4, -5, -8, -13, -8, -2, -2, -13, -12, -12, -13, -5, -10, -16, -8, -9, -6, 0, 3, -4,
            -8, 9, 2, -4, -8, -13, -11, -2, -8, -15, -10, -11, -12, -6, -4, -3, -8, -6, -5, -7,
            -1, 0, -2, -1, -3, -4, -1, -3, -8, -6, 1, 4, 0, 0, -5, 0, 7, 4, 1, 5,
            11, 8, 4, 3, 4, 3, -1, 3, 1, 10, 6, 11, 13, 4, 4, 10, 11, 7, 12, 13,
            9, 5, -2, 7, 15, 7, 5, 0, 4, 16, 11, 9, 10, 9, 1, -8, 4, 8, 6, 1,
            -2, 2, -1, 10, 10, 8, 9, 5, 1, 7, 8, 13, 14, 6, 4, 8, 5, 7, 9, 0,
            -2, -3, 10, 3, -5, 4, 7, 5, 3, 0, 1, 6, 3, 5, 4, 6, 6, 9, 7, 9,
            10, 3, 9, 5, -6, -6, 0, 10, 6, -8, -6, -5, -3, -1, 2, -5, -7, -6, -1, -4,
            -5, -9, -10, -11, -2, -3, -8, -13, -16, -12, -8, -8, -13, -11, -6, -2, -8, -7, -3, -6,
            -17, -17, -3, 3, -2, -9, -12, -6, 4, -1, -8, -15, -8, -4, -4, 3, 2, -2, -10, -10,
            -12, -5, -6, -8, -15, -14, -18, -12, 0, -5, -5, -5, -14, -4, -1, -4, -4, -11, -8, 0,
            -8, -5, -15, 0, 5, -6, -8, -9, 0, 0, -1, -6, -5, 0, 10, -3, -5, -4, -3, 4,
            1, -3, 1, 0, 4, 3, -4, -1, -2, 0, -3, -6, 4, 6, 0, 4, 4, 5, 8, -1,
            1, 9, 8, 3, -1, 16, 23, 11, 9, -3, -3, 4, 11, 3, 11, 9, 6, 14, 7, 2,
            13, 17, 6, 8, 7, 5, 10, 5, 14, 12, 4, 3, 2, 10, 19, 11, 8, 5, 9, 11,
            14, 15, 13, 7, 9, 17, 13, 6, 3, 6, 8, 6, 3, -2, 1, 12, 7, 6, 5, 4,
            6, 6, 0, 0, 0, 1, -2, 0, 5, 6, 7, 0, -1, -1, 0, 2, 11, -1, -9, 2,
            -3, 3, -3, -11, -11, -3, -1, -1, 2, -1, -3, -5, -6, -6, 2, 11, 0, -15, -3, -7,
            -2, 1, 0, -7, -8, -2, -4, -1, -7, -12, -18, -12, -7, -13, -20, -12, 0, -3, -8, -13,
            -13, -12, -5, -4, -9, -8, -7, -12, -5, -8, -8, -5, -10, -9, -16, -13, -6, -5, -2, -17,
            -21, -16, -11, -10, -4, -11, -17, -15, -11, 0, -2, -4, -9, 1, -1, -9, -6, -9, -9, -2,
            -5, -4, 1, 1, 2, 0, -3, -4, -8, -8, -3, -7, -3, 3, 0, 7, 5, 2, 0, 7,
            7, 8, 9, 10, 3, 3, 2, 8, 12, 3, 5, 8, 16, 17, 8, 8, 6, 1, 7, 11,
            7, 3, -1, 4, 15, 6, -4, 10, 14, 7, 2, 2, 2, 9, 11, 12, 6, 7, 16, 12,
            7, 6, 1, 9, 10, 7, 10, 0, 2, 5, 5, 0, -2, 2, 8, 8, 11, 5, -1, 7,
            14, 14, 11, 0, 0, -1, 0, 2, -1, -4, 1, -3, -4, 0, 1, 0, 2, 8, 6, 4,
            4, 1, 2, 4, -3, -5, -3, 5, 3, 0, -3, 1, 3, -5, -10, -7, 0, 6, 7, -5,
            -12, 2, 6, 3, 9, 5, -2, -1, -4, 1, -2, -9, -6, 2, 2, 2, 4, 3, -8, -11,
            -5, -2, -1, -1, -10, -11, 0, -3, -13, -10, -8, -11, -2, -7, -9, -10, 0, 1, -4, -15,
            -11, 0, 0, -9, -8, -4, -6, 0, -1, -4, -15, -6, 0, 0, 0, -9, -3, -4, -6, 0,
            -1, -3, -2, -1, 1, 0, 0, -2, -5, -6, 0, 2, -1, -2, 0, -6, 0, 0, -8, -7,
            -8, -8, -6, 0, 2, -3, -12, -12, 2, 9, 2, -3, -10, -4, 2, 5, 6, 0, -7, -9,
            0, 3, 3, 1, -2, 0, 3, 4, 1, 0, -3, 2, 6, -1, 1, 4, -5, 0, 6, 11,
            12, 12, 9, 3, 3, 5, -1, 4, 7, 0, 1, 4, 2, 5, 4, 0, -4, -8, -3, 4,
            5, 5, -2, -5, 0, 7, 12, 4, 1, -4, -2, 0, 3, 4, 4, 4, -1, -4, 3, 8,
            4, -2, 4, 4, -1, -3, 1, 0, 7, 5, 0, 3, 2, 8, 9, 8, 0, 0, 4, 6,
            11, 5, 1, 1, 5, 9, 10, 2, 2, 5, -6, 2, 8, 3, -5, 1, 5, 8, -1, 0,
            1, 7, 10, 4, 0, 6, 10, 0, -10, -6, -3, 5, 8, 6, 2, 3, 0, -5, -3, -3,
            1, 0, -3, -5, -4, -3, -2, 1, -3, -8, -6, -11, -5, 2, -10, -13, -11, -8, -1, -3,
            -9, -13, -10, -6, -9, -3, -10, -11, -13, -4, -6, 3, -6, -9, -2, -4, -8, -13, -9, -7,
            -4, 1, -1, -7, -7, -1, 0, -9, -5, 0, -2, -8, -1, -11, -6, -1, -1, 8, 8, -3,
            1, 0, -2, 0, 1, 3, 1, 1, -5, -3, -3, -2, -2, -8, 0, 4, -1, -5, -6, -12,
            2, 6, 7, 5, 4, 1, -2, -1, 1, 1, -11, -6, -2, 4, -3, -17, -11, -7, 1, 0,
            -8, -5, -2, 5, 1, -2, 1, 3, 3, 0, -7, -3, 3, 0, -3, 0, 3, 6, 8, 1,
            -7, 2, 11, 6, -4, 0, 4, 7, 3, 0, 7, 9, 1, -8, -1, 10, 6, 6, 2, -3,
            6, 14, 2, -4, -9, -2, 4, 8, 11, 10, 9, 5, 5, 11, 1, 0, 6, -1, 1, 9,
            5, 1, -3, -6, -4, 5, 11, 1, 0, 4, 0, -1, 7, 1, 2, 0, 5, 1, -2, 0,
            2, 6, 3, -4, -5, 3, 8, 8, 0, -2, 4, 9, 6, 3, 7, 7, -1, -10, -12, -7,
            -2, 0, 0, -1, 6, 7, 3, -8, -6, -2, -4, -6, -5, -15, 1, 6, 3, 2, -2, 10,
            10, 9, -2, 4, 10, -3, -3, -7, 1, 0, 0, 5, 6, -1, -10, 1, 0, -3, 0, -10,
            -9, 0, -7, -1, 0, -4, 5, 10, 0, -1, -2, -11, -6, -2, 0, -3, -9, -9, -10, -10,
            -11, 0, 0, -5, -9, -13, -16, -14, -4, 7, 1, -3, -9, -1, -4, 0, 2, -5, -1, -3,
            0, 0, 1, -5, -12, -1, 2, -2, 0, 1, -2, -4, 0, 1, 4, 1, -6, -6, 3, 8,
            3, -1, -5, -1, 0, 2, 2, 1, 2, 4, 3, 2, 0, 1, 1, -2, -6, -1, -3, -4,
            -9, -5, -5, -1, -1, 3, 0, 0, 0, 3, -1, -3, -3, -7, -2, 8, 1, -2, -9, -6,
            6, 0, 4, 4, -2, 4, 8, 0, -6, 1, 8, 1, -4, -7, 1, -9, -5, 12, 17, 7,
            2, 6, 10, 10, -2, -5, 0, -2, -4, 4, 9, 4, -6, 0, 0, 5, 4, 5, 10, 7,
            -1, 0, 0, 6, 4, 0, -6, 0, 6, 1, -7, -3, 4, 7, 10, 7, -1, -10, -10, -2,
            3, -2, -1, 0, 6, 5, -5, -5, -9, -9, -3, -5, 1, 1, 4, 5, 6, 0, 6, 10,
            -4, -7, 6, 6, 0, -9, -14, 0, 9, 8, 0, -1, -1, 7, 7, 2, 0, 7, 7, 6,
            0, -5, 0, 8, 11, 11, 0, -5, 1, 2, 5, 3, 4, 0, -7, -9, -3, -2, -3, -5,
            -6, 6, 10, 7, -4, -4, 2, 6, 0, -6, -10, 0, 10, 7, -3, -10, -5, -7, -8, -2,
            -1, -9, -6, -5, 0, 7, -5, -2, -4, 4, 14, 2, -6, -1, 7, 0, -6, -3, 1, -1,
            -2, 0, -4, -4, -2, 0, 0, 0, -7, -7, 8, 4, 2, -5, 0, 3, 7, 9, 6, -3,
            -3, 5, 4, -8, -16, -6, -3, -5, -9, -8, 0, -3, -5, -2, -4, 0, -1, -2, -7, -4,
            -1, -1, -4, -4, 0, -7, -11, -7, -3, 3, -8, -6, 0, -2, -2, 2, -1, -10, -3, -4,
            -7, 5, 1, 1, 0, -3, -3, -6, -6, 0, -4, -12, -6, -8, -10, -1, -2, -5, -1, 0,
            5, 12, 0, 0, 2, 0, 0, -3, -10, -12, -5, -1, -2, -2, 1, 1, -4, -6, 0, -2,
            2, 10, 11, 5, 0, 4, 12, 6, 4, 7, 5, 9, 7, 0, -3, -3, 0, 5, 3, 5,
            4, 6, 4, -1, 2, 7, 8, 6, 8, 13, 9, 0, -8, -7, 0, 11, 2, -4, 0, 5,
            7, 5, 4, 8, 14, 7, 8, 7, 5, 2, 3, 0, 2, 6, 4, 11, 10, 5, 4, 9,
            14, 7, -1, 4, 9, 6, 4, -1, -6, 3, 9, 16, 12, 9, 7, 0, 5, 4, -3, 0,
            5, 4, -3, -4, -4, -1, 2, -8, -13, -7, -4, -4, -8, -7, 3, 3, -8, -14, -13, -4,
            0, -1, -1, -11, -14, -3, 0, -3, -2, 0, -1, -2, -3, 5, 7, -1, -5, -10, -7, -9,
            -1, 0, -9, -8, -10, -11, 5, 0, -9, -9, -7, -6, -1, -3, -9, -2, 3, 5, 0, -12,
            -6, -2, -7, -13, -16, -9, -2, -8, -8, -5, -8, -1, -1, -4, -7, -9, -9, -10, -3, -1,
            -2, -4, -5, 0, 1, -3, 1, 6, 4, 0, -5, -1, 4, 2, -3, -8, -1, 1, 0, -5,
            -4, -1, -1, 0, -4, -3, 0, 2, 1, -2, -7, -4, -2, 0, -1, 0, 2, 0, 4, 6,
            4, -1, 0, 7, 10, 5, -9, 0, 3, 10, 7, -1, 3, 10, 17, 9, 10, 8, 7, 9,
            15, 14, 12, 10, 2, -1, 4, 8, 6, 7, 6, 6, 6, 2, 2, 6, 6, 11, 13, 10,
            9, 5, 6, 0, 5, 5, 1, 8, 6, 1, 2, 5, 1, -3, -3, -1, 5, 10, 8, 3,
            -2, 0, 0, 0, 5, 8, 5, 3, 8, 4, -2, 0, 2, 5, 3, -2, -4, -3, 2, 0,
            -4, -2, -3, -3, -6, -2, 5, 1, 0, -2, -8, -7, -3, 1, 0, 1, -2, -9, -6, 1,
            0, -8, -12, -8, -6, -8, -7, -6, -6, -6, -4, -5, -5, -7, -11, -10, -8, -9, -9, -6,
            -10, -6, -3, -6, -10, -9, -8, -6, -8, -14, -16, -11, -7, -4, -10, -8, -8, -13, -6, -5,
            -14, -11, -9, -5, -4, -4, -2, -3, -3, -3, -1, 3, 0, -10, -11, -3, 2, 2, 0, -9,
            -8, -5, -6, -4, -2, 0, 0, -10, -10, -3, 3, 1, 1, 3, 0, 2, 11, 9, 4, 8,
            5, 8, 14, 5, 0, 4, 11, 4, -4, -1, 7, 11, 8, 2, 0, 0, 3, 2, -1, 0,
            4, 8, 4, 5, 4, 3, 3, 7, 6, 3, 7, 4, 2, 8, 11, 6, 2, 3, 7, 4,
            2, 2, 5, 1, 3, 1, 7, 13, 12, 11, 9, 8, 2, 3, 15, 18, 12, 0, 0, 4,
            4, 4, 8, 3, 6, 5, 0, 3, 1, 1, 7, 10, 3, 3, 3, 5, 9, 9, 1, 0,
            0, 2, 11, 12, 6, 0, 2, 7, 9, 2, 6, 1, 0, 1, 3, 1, 0, 2, 3, -3,
            -7, -5, 1, 5, 3, 0, -8, 0, 0, -7, -6, -5, -2, -2, -8, -8, -5, -2, -7, -6,
            -2, -7, -11, -12, -9, -7, -13, -17, -11, -7, -5, -11, -13, -8, -6, -4, -8, -10, -8, -6,
            -9, -13, -11, -8, -4, -4, -8, -10, -11, -12, -13, -11, -7, -2, -1, -8, -6, 0, -5, -5,
            -5, -3, -1, -2, -4, -5, -1, 1, 1, 0, -2, -1, -2, -3, -1, 0, -4, -1, -6, -10,
            2, 3, -4, -5, -5, 0, 2, -1, -4, -5, -9, -4, 1, -3, -5, -6, -5, -4, -4, -3,
            -1, 1, 2, 1, 1, 0, -2, 1, 3, 2, 0, 5, 7, 4, 4, 1, 0, 1, 1, 9,
            8, 1, 0, 5, 10, 2, 6, 8, 5, 6, 3, 5, 5, 5, 7, 11, 8, 0, 0, 5,
            12, 8, 0, 1, 0, 5, 2, -3, 0, 8, 7, 9, 7, 0, 0, 7, 9, 9, 9, 0,
            0, 9, 15, 7, 4, 11, 10, 7, 8, 2, 0, 2, 9, 14, 7, 1, 4, 6, 5, 6,
            4, 6, 11, 1, 3, -1, 0, 3, 0, -1, -1, 1, 4, 2, 4, 7, 7, 1, 3, 5,
            1, 7, 12, 2, -8, -11, -1, 1, -2, -2, 0, 0, 1, -3, -9, -5, -2, 0, -2, -9,
            -9, -6, -3, -2, -2, -3, -8, -5, -4, -7, -9, -8, -10, -10, 0, -6, -14, -11, -2, -7,
            -14, -11, -10, -5, -2, -5, -2, -4, -11, -5, -6, -12, -12, -4, 5, 1, -6, -9, 1, 4,
            -2, -5, -4, -5, -2, -8, -10, -4, -2, -2, -4, -10, -8, -7, -10, -7, -5, -3, -2, -2,
            -3, -9, -8, -1, 0, -4, -7, -10, -5, -1, -3, -4, 1, 0, -2, -3, 1, 5, 1, -5,
            -1, 0, 2, 2, 2, 4, 0, 0, 2, 0, 3, 1, 3, 9, 11, 11, 5, 4, 3, 4,
            7, 7, 4, 5, 5, 11, 10, 1, -1, -4, 0, 3, 2, 4, 7, 8, 6, -4, -2, 5,
            5, 0, -7, -2, 4, 6, 7, 9, 6, 9, 17, 12, 2, 0, 0, 5, 3, -3, 5, 7,
            2, 0, 5, 7, 5, 3, 4, 10, 7, 1, 4, 11, 6, 8, 5, 2, 1, 1, 6, 1,
            4, 5, 0, 7, 10, 7, 8, 8, 6, 8, 5, 4, 3, 2, 0, 4, 5, 6, 6, 9,
            8, 6, 5, 3, 2, 1, -1, 0, -2, 0, 0, -5, -2, 0, 0, -1, -5, -11, -9, -4,
            -9, -10, -4, -9, -7, -4, -11, -10, -4, -9, -13, -8, -2, -5, -12, -11, -10, -4, -6, -13,
            -10, -5, -14, -9, -4, -7, -12, -15, -9, -4, -2, -7, -9, -9, -10, -7, -9, -7, -3, -7,
            -12, -12, -10, -5, -6, -6, -4, -4, -3, 0, -1, -3, -4, 0, 2, -1, -6, -3, 0, 0,
            -1, -8, -8, -2, 2, -2, -3, -1, 0, -7, -3, 2, 7, 13, 5, 0, 0, 0, 3, 4,
            4, 0, 1, 4, 4, 0, -3, -3, -6, 0, 4, 0, -2, -1, 0, 0, -1, 0, -1, 0,
            -2, 1, 7, 8, 3, -5, 2, 5, 12, 9, 3, -3, 0, 8, 10, 7, 9, 4, 3, 3,
            2, 3, 1, -1, 1, 4, 9, 11, 4, 0, 3, 9, 8, 2, 0, 2, 3, 3, 5, 0,
            -1, 2, 8, 8, 1, 0, 5, 7, -1, 0, 2, 8, 7, 5, 7, 6, 5, 5, 3, 4,
            10, 9, -3, -5, 0, 2, 1, 3, 3, 0, 1, 2, 2, -6, -2, 0, -3, 0, 2, -1,
            -3, -2, -1, -1, -2, -3, -1, 1, -1, -2, -5, -6, -4, -7, -8, -9, -11, -9, -1, -1,
            0, -3, -11, -10, -3, -4, -10, -8, -9, -5, -5, -3, -2, -5, -3, 0, 0, -6, -7, -9,
            -7, -2, -1, -5, -11, -4, 0, -2, -9, -11, -7, 0, 3, -5, -4, 0, 6, 8, 2, -1,
            0, -4, -4, -2, 1, -1, -2, -2, -1, 0, -1, 2, 2, 0, 0, 1, 0, 1, 4, 4,
            0, 0, 0, -3, -2, 2, 6, 1, 0, 1, 6, 4, 0, 0, -1, -1, -2, -1, 0, 3,
            3, 1, 0, 0, 1, 7, 5, 1, 3, 3, 3, 2, 2, 3, 0, 1, -2, 0, 0, -3,
            -1, 0, 1, 0, -1, -3, -2, 0, -1, -2, 2, 6, 1, -4, -2, 4, 5, 3, -4, -6,
            0, 0, 1, 1, 4, 6, -2, -5, 0, -2, -1, 0, -1, -4, -3, -7, -3, 5, 1, -2,
            -2, 0, 1, 8, 4, 0, 2, 1, 1, 0, -1, 0, 0, 0, -4, -3, 1, 0, -2, -1,
            -2, 0, 1, 0, 1, 4, 4, 4, 3, 0, 0, -2, 0, 5, 4, 1, -2, -5, 1, 2,
            -2, 0, 0, -2, 0, 0, -8, -6, -6, -5, -5, -6, -4, 1, 3, -1, -5, -4, 0, 4,
            -2, -11, -2, 3, 3, 0, 0, 1, -3, -2, -1, 2, 1, -2, -1, -1, 1, 3, 1, -2,
            -4, 0, 9, 6, 0, -2, -3, -1, 4, 4, -1, -1, -3, -1, -2, -1, 1, 10, 0, -12,
            -7, -1, -1, -5, -3, 2, -1, -10, -7, -1, 0, 0, -2, -1, -1, 3, 7, 9, 2, 2,
            5, 1, -2, 0, 1, 3, 3, -3, 0, 6, 1, -3, -3, -3, -3, 1, -2, -8, -5, -1,
            5, 9, 2, -2, 1, 3, 5, 0, -5, -3, 0, 2, -1, -3, -5, -5, 0, 4, -2, -5,
            -1, -3, -3, -1, 1, 1, 0, 0, -4, 3, 8, -1, 0, 7, 5, 2, -3, 0, 5, 2,
            -2, -2, -4, 0, 2, -2, -5, -4, -1, 4, 2, -3, -3, 2, 9, 8, 0, 0, 3, 0,
            2, 6, 2, -2, -1, 1, 1, 4, 8, 0, 0, 4, 6, 1, 3, 2, 7, 9, 4, 4,
            1, 0, 2, 6, 6, 0, -2, 2, 1, 0, -2, 4, 5, -1, -3, 0, 2, 3, 0, -1,
            0, 0, -4, -6, -5, -5, -6, -3, -7, -8, 0, -5, -5, 0, 0, 1, 1, -3, -8, -3,
            -3, -2, -1, -4, -3, -3, -5, -12, -1, 3, 1, -4, -7, -4, -1, 1, 0, -7, -6, 1,
            1, -3, 0, 4, 4, 2, 0, -1, 0, -1, -3, -2, 5, 5, -3, -9, -8, -2, 2, -2,
            0, -2, -2, -1, -4, -6, -4, 0, 0, 0, -1, -3, 1, 6, 4, 2, 1, 6, 4, 1,
            0, -1, -1, 4, 4, 1, 2, 3, 0, 2, 5, 4, 1, 2, -1, -2, -3, -1, 4, 0,
            0, -3, -6, -3, -2, -1, -2, -4, -3, 0, 0, -2, -4, -1, 0, 0, -2, 0, -6, -15,
            -6, 3, 3, -3, -9, -3, 3, 4, -1, -2, -4, 0, 4, 3, -2, 0, 2, 1, 0, -1,
            -1, 0, 0, 0, -2, -4, -5, -4, -5, -3, 1, 4, 4, 3, 0, -3, 2, 5, 9, 5,
            -1, -1, 3, 6, 3, 0, 3, 2, 1, -6, -4, -1, 2, 0, 2, 0, -1, -1, -2, -2,
            -1, 4, 2, -4, -6, 0, 2, 0, -1, -2, 1, 2, 3, 4, 4, 5, 2, 2, 0, -3,
            -3, -4, 0, 0, -2, -6, -1, 4, 0, 0, -7, -3, -4, -2, 3, 1, -6, -4, 0, 3,
            7, 1, -3, -5, 1, 6, 1, -6, -6, -1, 4, 3, -1, 1, 2, 2, 0, 0, 0, -4,
            0, 6, 2, 0, 3, 0, -1, 0, 0, -2, 0, -2, -5, -1, 0, -1, 0, 0, 2, -2,
            -5, -7, -11, -1, 7, -2, -8, -6, -3, 0, 0, -4, -7, -1, 4, 0, -2, 0, -2, 1,
            3, 0, -5, -2, 1, 1, 0, -1, 4, 6, 4, 1, 2, 5, 3, 5, 2, 1, 5, 7,
            6, 6, 5, 5, 1, -2, 0, 1, 0, -2, -1, 0, 0, 0, 3, 6, 12, 5, 1, 2,
            0, -1, -1, -2, 2, 6, 3, 1, 1, 0, 1, 3, 0, -6, -2, 4, 3, -3, -2, 2,
            2, -2, -3, -3, -2, 2, 0, -1, -1, -1, 1, -2, -7, -3, 0, 2, 0, -3, -4, -3,
            0, 0, -1, -1, -6, -7, -6, -3, -2, -5, 0, 3, 1, 0, -1, -4, -3, -3, -2, 0,
            1, 1, -1, -6, -2, 0, -3, -3, -5, -4, 0, -1, -6, -4, -3, -4, -1, -3, -5, -5,
            -3, 0, 0, 0, 0, 0, -1, -3, -6, -8, -5, -3, -2, -1, -2, 3, 2, 0, 2, 2,
            3, -2, 0, 3, 1, -1, -6, -9, -4, 1, 2, -2, -4, -2, -4, -5, -2, -2, 0, 3,
            3, 3, 0, 1, 1, 0, 2, 1, -1, -3, -1, 0, 2, 4, 1, 0, -1, 3, 5, 2,
            1, 1, 0, 0, 5, 4, 2, 4, 3, -2, 0, 1, 3, 5, 5, 5, 3, 4, 6, 1,
            0, 2, 3, 2, 5, 9, 4, 0, 3, 6, 5, 5, 5, 2, 3, 2, 4, 7, 7, 6,
            0, 0, 5, 5, 3, 2, 0, -4, 0, 0, 0, 3, 2, -4, -7, -5, 1, 2, -4, -5,
            2, 6, 4, 0, -2, -3, -1, -2, -1, 2, 0, -2, -6, -3, 0, -1, -3, -7, -7, -1,
            -1, -2, -2, -7, -7, -5, -8, -6, -4, 1, -3, -4, -1, -1, -3, 0, -1, 0, 2, 2,
            -4, -8, -4, 1, -2, -5, -2, 0, -2, -2, -1, 0, 0, -2, -8, -6, 2, -2, -4, 0,
            1, -1, -4, -5, -6, -2, 1, 0, 0, 0, -2, -4, -5, -3, -4, -5, -5, -4, -2, -5,
            -8, -14, -7, 0, 3, -1, -7, -7, -3, 0, -1, -6, -7, -5, -3, -1, -2, -1, -3, -4,
            2, 3, 0, 0, -2, -3, 0, -3, -4, 2, 4, 1, 2, 1, 0, 6, 9, 4, 1, 1,
            3, 5, 7, 7, 8, 4, 0, -1, 0, 4, 2, 0, -2, 0, -1, 0, 2, 3, 10, 13,
            6, 1, 0, 0, 2, 6, 6, 1, 1, 1, -2, -2, 2, 1, 5, 4, -3, -4, 0, 1,
            2, -2, -3, 1, 4, 0, -4, -2, -3, 0, 2, 3, 2, 3, 2, 1, 0, 0, 0, 0,
            0, 0, 2, -1, -6, -6, -3, 0, 0, -1, -3, -4, -1, 1, 3, 6, 7, 3, 3, 5,
            4, 1, 4, 1, -1, 3, 4, 2, 0, -1, -1, -1, 1, -1, -4, -5, 0, 0, 1, -4,
            -8, -8, -6, 0, 3, 0, -6, -7, -3, -2, 0, -3, -1, 2, 1, -3, -7, -10, -7, -3,
            -3, -3, -3, -2, -5, -6, -4, -1, 0, 0, -3, -4, -1, 0, 1, 3, -1, -3, -2, 0,
            3, 1, 0, 0, -1, -4, -5, 0, 7, 7, 5, 5, 4, 3, 3, 6, 2, 4, 3, 1,
            1, 4, 7, 4, 3, 0, 1, 5, 7, 5, 3, -1, 0, 4, 3, 0, 1, 2, 2, 0,
            -1, -4, -2, 0, -2, -3, -2, 0, -1, -2, -3, 0, 2, 0, -2, -1, -1, 0, 2, 0,
            0, -2, -1, 2, 2, 0, -2, -4, -2, 2, 0, 0, 1, 0, 0, -1, 1, 4, 0, -4,
            -2, 0, 1, 1, 0, 2, 1, 0, 0, 0, -1, 0, 1, 4, 2, 1, 6, 8, 3, 0,
            0, 1, 0, -2, 0, 2, 3, 0, -6, -7, -3, -1, -2, 0, -2, -9, -10, -4, -2, -2,
            -3, -1, 0, -6, -10, -5, 0, 0, -3, -11, -11, -1, 1, -2, -5, -7, -4, 2, -2, -7,
            -3, -1, -1, -7, -6, -3, -3, -2, -2, -2, -5, -2, 0, 0, 0, -1, 0, 1, 1, 2,
            -1, -4, -3, 0, 4, 1, -1, 1, 6, 3, 0, -3, -3, 2, 3, 0, 0, 0, 3, 6,
            6, 4, 2, 2, 3, 3, 1, 1, 0, 0, 2, 3, 3, 0, -2, -2, 0, 4, 7, 1,
            -2, -1, 1, 2, 2, 2, 1, 1, 0, 0, 3, 2, 4, 8, 7, 4, 2, 1, 1, 2,
            5, 6, 3, 2, 2, 3, 8, 7, 0, -4, 0, 2, 3, 3, 3, 0, -2, -4, -1, 3,
            2, 2, 0, -2, -1, 0, -5, -8, 0, 7, 4, 0, 2, 1, -1, -4, -4, -2, -3, 0,
            2, -1, -2, 0, -1, 0, 0, 0, -4, -4, -1, -2, -1, -3, -4, -1, 0, 1, 0, -4,
            -6, -3, -4, 0, 0, -3, -6, -7, -5, -3, -4, -9, -6, -5, -2, -2, -5, -9, -8, -5,
            -5, -4, -3, -4, -4, -4, -4, -6, -3, 1, 2, -2, 0, 3, 2, 0, 0, 0, -3, -4,
            -5, -3, 0, 0, 1, 0, 0, 0, 0, -3, -4, -1, 3, 6, -1, -9, -7, -1, 3, 4,
            2, 0, 0, -3, -8, -6, -7, -3, 0, 0, -2, -2, -4, -7, -5, -5, -3, -4, -3, -4,
            -2, 0, 0, -4, -7, 0, 7, 0, -5, -6, -5, -5, -1, 0, 0, 0, 1, 0, -3, 2,
            7, 4, 3, 1, 2, 5, 8, 9, 5, 4, 3, 3, 2, 7, 9, 4, 0, 2, 6, 7,
            7, 4, 2, 4, 6, 6, 6, 8, 11, 12, 6, 4, 8, 8, 8, 4, 3, 5, 8, 5,
            3, 1, 3, 6, 5, 4, 1, 0, 0, 3, 6, 3, 0, -1, -2, -2, -1, 3, 4, -1,
            -4, -4, -2, -2, -1, -1, 2, 6, 6, 1, -3, -2, 4, 5, 1, -1, 0, 0, 1, 0,
            -2, -3, -1, 4, 2, 0, 1, 3, 3, 3, 1, 0, 0, 0, 1, 0, 0, -1, -5, -4,
            -2, 0, 3, 1, -1, -3, -5, -4, -2, -2, -1, -3, -3, -2, -1, -1, -1, -1, -1, 0,
            0, 0, 0, -1, -1, -1, -1, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0,
            0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0,
            0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0,
            0, 0, 0, 0, 0, 1, 5, 23, 26, 16, 26, 20,
        };
    }

    private static byte[] wave162() {
        return new byte[] {
            -1, 8, 27, 26, 10, 16, 26, 2, -12, 3, 7, -8, -17, -23, -27, -26, -23, -12, 0, 1,
            6, 9, -3, -6, 9, 6, -1, 11, 18, 16, 23, 18, 3, 0, -5, -16, -16, -18, -22, -13,
            -11, -20, -18, -8, 2, 12, 7, -2, 3, 15, 15, 14, 13, 6, -1, -6, -6, -7, -12, -7,
            0, -8, -9, 5, 5, -4, -3, -7, -10, 1, 7, 0, 0, 4, 3, 5, 8, 15, 29, 27,
            10, 11, 19, 10, 4, 4, -8, -24, -27, -24, -23, -24, -27, -19, -5, 0, 3, 11, 8, -2,
            -4, 5, 18, 22, 15, 5, 1, 2, 9, 14, 10, 2, -7, -16, -14, -3, -2, -6, -7, -10,
            -11, -4, 3, 3, -3, 0, 14, 17, 6, 5, 11, 14, 17, 10, -3, -1, 6, -6, -16, -6,
            2, -1, -12, -18, -16, -16, -19, -16, -11, -6, -4, -9, -4, 18, 25, 14, 18, 22, 11, 9,
            14, 7, -2, -6, -8, -3, 0, 0, 0, -3, -12, -4, -1, -15, -14, 0, -1, -2, 6, -3,
            -16, -11, -9, -8, 7, 13, 3, 9, 23, 9, -4, 11, 22, 7, 0, 6, 1, -6, -1, 0,
            -3, 0, 4, 0, -1, 3, 3, -2, -7, -8, -8, -10, -11, -11, -11, -11, -6, -2, -6, -3,
            10, 18, 10, 5, 9, 6, 7, 15, 14, 6, 10, 15, 7, 0, -3, -12, -17, -13, -6, -4,
            -5, 0, 5, 3, 1, 5, 2, -5, -4, 0, 1, 0, 1, 6, 8, 2, 0, 0, -3, -5,
            0, 2, -3, -6, -1, 5, 5, 1, 0, 1, 1, 1, -2, 0, 6, 1, -5, -1, 0, -5,
            -6, -5, -4, 1, 3, 0, -1, 0, 1, 1, -4, -4, 2, 2, 3, 7, 4, 6, 11, 4,
            1, 8, 3, -6, -3, -4, -8, -4, -3, -4, 0, 2, 3, 4, 0, -2, 3, 9, 10, 8,
            5, 3, 0, -4, -3, -1, -5, -10, -7, -1, 0, 0, 0, 3, 6, 5, 0, -3, -3, -1,
            2, 0, -4, -2, 1, -3, -6, 1, 4, 0, 0, 3, 4, 7, 10, 4, 0, 2, 1, -4,
            -3, 2, 3, 2, 2, 0, -3, -1, -2, -3, -3, -6, -9, -11, -18, -20, -11, -3, -1, 3,
            1, -3, -3, -5, -3, 9, 19, 17, 13, 16, 18, 8, -5, -2, 7, 6, 9, 15, 3, -9,
            -10, -10, -5, 6, 9, 4, 0, -2, -4, -16, -30, -23, -16, -19, -2, 24, 19, 2, 5, 11,
            8, 8, 16, 17, 2, 0, 16, 18, 8, 2, -14, -27, -15, -17, -27, -12, -8, -27, -18, 0,
            -9, -13, -6, -1, 17, 24, 10, 14, 30, 21, 6, 0, -3, 1, 0, -14, -12, 0, 1, 3,
            6, 0, -1, -3, -12, -10, 3, 6, 5, 11, 16, 9, -2, -6, 3, 15, 13, -2, -9, -2,
            -4, -8, 0, -5, -31, -28, -7, -19, -29, -12, -9, -21, -13, 0, 6, 15, 17, 8, 5, 8,
            8, 10, 13, 12, 5, -1, -2, -2, -8, -10, -1, 1, -5, -10, -9, -9, -9, -3, 0, -3,
            -1, 10, 13, 1, -3, 10, 25, 25, 18, 9, -1, -2, 5, 3, -3, 3, 6, -12, -23, -20,
            -22, -22, -11, -5, 0, 7, 7, 6, 4, -7, -10, -1, -5, -12, -2, 7, 13, 23, 15, -1,
            1, 10, 4, 2, 10, 7, -4, -12, -10, -5, -8, -4, 6, 2, -10, -5, -3, -16, -13, -1,
            -4, -8, 0, 5, 5, 6, 8, 6, 2, -1, -2, -5, -1, 5, 3, -3, -2, 0, 2, 12,
            15, 4, -3, -1, 0, 0, 6, 9, 3, 1, 2, -7, -14, -7, -5, -7, 1, 1, -12, -12,
            -5, -11, -10, 1, 7, 5, 1, 2, 13, 19, 17, 16, 16, 10, 4, -2, -10, -10, -9, -6,
            -2, -1, -3, 0, -4, -11, -10, -6, -12, -21, -14, 9, 16, 5, 7, 10, 0, -6, -9, -13,
            2, 25, 25, 20, 17, 2, -14, -23, -21, -7, -10, -30, -28, -17, -17, 0, 14, 0, -5, 1,
            -4, -3, 3, 1, 8, 10, -4, 2, 23, 16, 2, 0, -7, -8, -2, -5, 0, 12, 2, -9,
            -4, 1, 10, 13, -8, -21, -5, 0, -4, 11, 25, 24, 25, 25, 18, 12, 5, -4, -5, -11,
            -27, -30, -24, -27, -25, -17, -22, -14, 15, 27, 21, 27, 27, 9, 4, 13, 12, 4, -5, -17,
            -23, -30, -31, -12, 3, -7, -15, -2, 6, 3, 2, 3, 6, 16, 24, 21, 11, 3, 12, 24,
            13, -7, -12, -7, -11, -14, -7, 3, 8, 6, 6, -1, -22, -24, -3, -4, -19, 0, 28, 18,
            0, -2, -6, -2, 16, 15, -10, -16, 1, 5, -11, -19, -18, -17, -9, 1, -2, -4, 2, 6,
            3, -3, 0, 17, 20, 4, 3, 10, 3, 3, 4, -11, -9, 12, 10, -3, -1, -2, -9, -10,
            -5, 0, -1, -6, -1, 9, 14, 14, 3, -12, -17, -11, -6, 0, 5, 3, 4, 9, 10, 0,
            -11, -13, -12, -16, -5, 12, 12, 11, 18, 16, 11, 15, 7, -5, -4, -5, -19, -27, -23, -23,
            -27, -19, -5, 4, 10, 3, -14, -11, 6, 12, 16, 27, 27, 24, 25, 10, -1, 7, 4, -11,
            -15, -15, -22, -19, -2, 10, 1, -10, 2, 18, 13, 2, 0, 0, 8, 9, -2, -10, -17, -25,
            -17, -5, -3, 3, 2, -21, -26, -6, -5, -8, 1, -9, -21, 1, 14, -6, -5, 13, 4, -3,
            13, 11, -2, 7, 17, 5, 2, 14, 15, 2, -3, 1, 2, -11, -23, -23, -24, -30, -27, -20,
            -16, -6, 3, 11, 24, 26, 9, 3, 19, 29, 21, 16, 19, 19, 9, 6, 9, -2, -22, -18,
            -2, -5, -17, -17, -7, 1, -3, -20, -23, -15, -13, -4, 9, 14, 15, 9, 0, 7, 8, -12,
            -12, 1, -9, -18, -10, -15, -15, 1, 12, 16, 19, 13, 7, 3, 1, 5, 1, -10, -5, 0,
            -9, -5, 10, 8, -1, 1, 3, -7, -14, -4, 6, 0, 0, 9, 2, -8, -7, -2, 15, 22,
            6, 8, 25, 10, 1, 13, -2, -24, -9, 5, 8, 11, 9, 11, 23, 21, 19, 12, -14, -30,
            -23, -27, -26, -4, 2, -11, -16, -7, 7, 14, 5, 0, 0, -1, 5, 12, 9, 7, 7, 7,
            12, 3, -16, -9, 10, 4, -13, -13, 1, 10, 3, -5, -1, 1, -3, 1, 12, 18, 10, -10,
            -25, -20, -6, 0, -1, -14, -21, -13, -6, -4, 5, 14, 11, 9, 11, 3, -6, 1, 10, 4,
            -1, 0, 0, -4, -8, -7, 1, 4, 1, 6, 5, -11, -12, 2, -3, -20, -11, 8, 16, 15,
            8, -3, 0, 11, 4, -11, -6, 9, 12, 10, 12, 9, 3, -5, -19, -18, -7, -13, -15, 4,
            14, 5, 0, -6, -23, -27, -7, 6, -7, -19, -9, -7, -20, -16, -3, -4, -4, 0, 5, 14,
            14, 13, 25, 26, 12, 15, 18, 4, 3, 12, 5, -5, -11, -14, -12, -12, -18, -14, -5, 2,
            3, -2, -4, 1, 3, 6, 13, 12, 11, 16, 9, -5, -7, -2, -6, -20, -26, -24, -27, -26,
            -14, -18, -26, -3, 23, 25, 21, 20, 19, 22, 19, 11, 8, -7, -27, -22, -14, -19, -14, -5,
            -6, 0, 11, 9, 1, 12, 29, 22, 5, -1, -9, -21, -21, -16, -16, -8, -6, -20, -24, -17,
            -13, 2, 17, 9, 6, 15, 9, 3, 11, 15, 19, 21, 5, -8, -4, -6, -15, -11, -3, -6,
            -13, -17, -16, -18, -16, -6, -2, -5, 7, 24, 17, 5, 2, -6, -5, 16, 24, 10, 3, 6,
            12, 22, 23, 11, 2, -1, -9, -14, -16, -24, -25, -21, -24, -26, -16, -12, -18, -5, 21, 28,
            21, 20, 16, 16, 27, 25, 12, 9, 8, 6, 6, -3, -10, -1, -2, -8, 0, -4, -19, -14,
            -3, -1, 2, -1, -19, -25, -21, -16, -9, -4, 0, 9, 12, 9, 4, 4, 11, 11, 3, 9,
            17, 7, 7, 17, 5, -6, 0, -3, -10, -4, 0, 3, 7, -1, -6, 11, 15, -7, -20, -13,
            -11, -21, -26, -19, -10, -9, -3, 14, 29, 24, 17, 19, 16, 7, 2, -4, -4, 1, -6, -14,
            -2, 1, -9, -5, 4, 1, 1, -2, -17, -15, -3, -8, -17, -15, -7, 2, 14, 21, 25, 19,
            10, 9, 4, -12, -19, -10, -4, -6, -5, -1, -4, -11, -4, 7, 5, 2, 9, 10, 11, 15,
            7, -7, -10, -9, -6, 3, 6, 4, 5, 0, -10, -10, -9, -7, 3, 9, -1, -5, 0, 4,
            7, 9, 7, 7, 1, -14, -14, 8, 21, 11, 0, -1, -3, -10, -11, -4, -2, -2, 5, 8,
            3, 0, -5, -17, -16, 1, 7, 0, 2, 11, 10, 5, 3, 0, -4, 0, 5, -3, -17, -19,
            -16, -13, 0, 9, 2, -1, -2, -3, 4, 11, 4, 2, 6, -1, -6, 3, 6, -1, 1, 9,
            4, -5, -1, 5, 0, -5, -3, -4, 0, 12, 4, -11, -2, 10, 9, 10, 12, 9, 12, 15,
            10, 3, -3, -12, -16, -14, -7, 0, -4, -14, -15, -13, -11, -7, -3, 0, 2, -1, -10, -14,
            -10, -2, 6, 11, 7, 4, 7, 0, -20, -19, 5, 20, 20, 20, 13, -2, -5, 0, -7, -16,
            -9, -5, -11, -10, -9, -14, -8, 0, -4, 0, 8, -2, -3, 8, 0, -14, -12, -3, 4, 1,
            -6, 2, 6, -6, 4, 23, 11, 3, 7, -6, -14, -4, -6, -8, -4, -6, 1, 15, 16, 12,
            5, 0, 8, 8, -1, 8, 13, 3, 4, 2, -12, -11, -12, -25, -19, -5, -11, -10, 0, 0,
            -1, 5, 18, 28, 18, 5, 7, 7, -2, 1, 9, 7, 6, 4, -5, -15, -12, -5, -2, -1,
            0, -2, -8, -9, -11, -16, -14, -5, 4, 6, -1, 3, 20, 15, -5, 0, 12, -2, -15, -1,
            14, 10, -1, -7, -10, -9, 0, 6, 7, 9, 10, 1, -2, 1, 6, 10, 14, 12, 10, 6,
            0, 0, 1, -5, -5, 1, -2, -5, 1, -4, -20, -18, -8, -15, -28, -27, -20, -12, -2, 3,
            9, 17, 18, 14, 15, 18, 16, 20, 18, 3, -2, 3, 3, 2, 6, 2, -11, -20, -22, -24,
            -23, -18, -15, -13, -7, 0, 6, 13, 22, 22, 11, 3, 8, 12, 6, 1, -1, -10, -9, 6,
            4, -12, -9, 5, 5, 5, 9, -1, -12, -7, 3, 1, -6, -1, 7, 3, 4, 14, 10, 0,
            0, -4, -11, -6, -7, -15, -16, -16, -13, -5, -9, -10, 1, 2, 2, 15, 18, 17, 28, 25,
            9, 5, 1, -6, 0, 5, 2, -1, -6, -7, 0, -3, -14, -12, -5, -7, -14, -14, 0, 15,
            12, 2, 0, 6, 10, 9, 4, 1, 3, 6, 3, -6, -11, -7, -8, -14, -12, -3, 1, 1,
            0, 4, 10, 6, 2, 7, 9, 0, -2, 1, 6, 10, 7, 0, -1, -1, -6, -6, 2, 9,
            9, 3, -7, -16, -14, -5, 1, 5, 7, 5, 5, 0, -11, -11, 1, 7, 1, 3, 10, 2,
            -6, -1, 2, -4, -5, -3, -5, -1, 2, -5, 2, 23, 27, 18, 10, 1, 1, 5, -5, -14,
            -10, -11, -14, -13, -17, -17, -8, -9, -7, 4, 7, 7, 13, 8, 1, 2, -1, -5, 5, 15,
            13, 8, 13, 22, 18, 7, 14, 16, -1, -10, -14, -26, -20, -9, -20, -22, -9, -7, -5, -1,
            -9, -6, 6, 8, 8, 8, 1, 7, 18, 10, 0, 0, 1, 2, 4, 2, 6, 14, 11, 1,
            0, 4, 3, -3, -5, -1, 3, 2, -3, -4, 1, -5, -20, -20, -12, -15, -16, -8, -4, 0,
            5, 7, 3, -2, 2, 10, 9, 6, 4, 3, 13, 21, 13, 6, 6, 0, -1, 4, -7, -20,
            -14, -7, -2, 5, 3, 1, 8, 4, 1, 10, 8, -3, -5, -5, -10, -12, -7, -2, -1, -3,
            -3, -3, -2, 3, 4, 1, 1, -1, -6, -2, 1, 2, 11, 16, 8, 7, 13, 9, 0, -2,
            0, -2, -11, -13, -6, -1, -4, -13, -19, -12, -1, 0, 0, -1, -7, -5, 10, 19, 17, 14,
            13, 12, 12, 10, 4, 0, 1, 6, 4, 0, 0, 0, -3, -7, -12, -15, -14, -13, -11, -5,
            -8, -9, 3, 5, -10, -4, 13, 9, 7, 18, 9, -5, -1, 1, -6, -4, 0, -6, -8, 0,
            2, -6, -10, -7, -9, -10, 3, 11, 1, 4, 16, 15, 13, 18, 11, 7, 15, 10, -5, -2,
            5, 2, -2, -3, -6, -10, -13, -9, -2, -5, -17, -20, -15, -11, -4, 0, -1, 1, 14, 15,
            1, -5, 0, 3, 2, 5, 13, 17, 17, 12, 6, 3, 3, 1, 3, 3, -9, -14, -2, 1,
            -6, -2, 1, -7, -6, 5, 2, -7, -5, 1, -2, -9, -7, -3, -1, 1, 4, 5, 12, 25,
            20, 3, 0, 6, 3, -1, -3, -3, -3, -12, -20, -11, -3, -11, -12, -3, -6, -8, 4, 6,
            -3, -2, 1, -1, -1, 0, 0, 2, 2, -1, 4, 16, 15, 8, 4, 0, -2, -3, 0, 9,
            10, 4, 2, 4, 1, -3, -11, -14, -8, -4, -5, -3, -5, -9, -2, 0, -8, -3, 5, -2,
            -6, 5, 13, 10, 6, 8, 12, 6, -3, -5, -2, 0, 0, -4, -10, -12, -17, -16, -3, 1,
            1, 8, 7, 0, 2, 9, 13, 18, 16, 8, 5, 3, 5, 10, 3, -11, -10, -1, 0, -3,
            -6, -5, -3, -4, -3, -2, -10, -18, -14, -10, -6, 0, 3, 4, 10, 14, 11, 5, 4, 7,
            6, 3, 1, -1, -1, 9, 11, 1, -6, -5, -2, 1, 0, -3, -1, -2, -9, -8, -7, -12,
            -5, 5, -1, -10, -3, 3, 4, 11, 16, 5, -8, -2, 10, 6, -2, 0, 8, 9, 5, 2,
            2, -1, -8, -13, -13, -6, 1, 0, -3, 1, 0, -7, -4, -3, -10, -3, 8, 6, 5, 12,
            10, 7, 6, 0, -5, -3, -5, -8, -6, -5, -11, -12, -8, -7, -8, 0, 7, 2, -1, 7,
            13, 8, 8, 8, -1, -5, 0, 2, 1, 5, 6, 1, -2, -3, -2, 0, 3, 5, 6, 5,
            1, -3, -4, 0, 1, 0, 1, 4, 1, 3, 7, 3, -1, -2, -3, -7, -12, -14, -8, -3,
            -6, -5, 0, 0, 2, 7, 1, -3, 2, 1, -6, -6, 0, 0, -2, 1, 13, 16, 6, -1,
            2, 1, -2, 2, 8, 5, 3, 7, 7, 3, 4, 4, 2, 2, -1, -10, -12, -9, -9, -7,
            -2, -1, -1, 0, -3, -3, 0, 0, 0, 0, 1, 5, 8, 0, -5, 2, 6, 3, 8, 9,
            3, 3, 1, -3, -2, 2, 1, 0, 0, -1, 1, 6, 4, 2, 5, 2, -3, -2, -4, -11,
            -7, 1, -3, -9, -5, -8, -16, -14, -6, -7, -9, -3, 2, 5, 6, 8, 8, 8, 8, 6,
            6, 5, 1, -1, 2, 6, 4, 5, 9, 6, 0, -3, -2, 0, -2, -5, -8, -13, -14, -3,
            0, -8, -7, 1, 5, 8, 9, 2, 0, 6, 6, 6, 7, 1, -6, -5, -2, -1, 0, -2,
            -9, -9, -7, -1, 3, -3, -9, 0, 2, -4, 0, 7, 3, -2, 0, 0, 0, 0, -1, -4,
            -2, 0, 0, 0, 1, 0, -6, -9, -2, 5, 9, 10, 7, 5, 8, 6, 1, 3, 6, 0,
            -8, -11, -8, -5, -6, -5, -2, -3, -1, 6, 2, -5, 0, 7, 3, 3, 7, 2, -5, -2,
            2, 1, -2, -4, -5, -8, -7, -4, -3, 1, 9, 9, 3, 1, 1, -1, -2, -3, -1, 5,
            5, 0, -1, 0, -1, -3, -2, 0, 0, 0, 1, 3, 2, 0, -3, -2, 3, 3, 0, 2,
            7, 5, 2, 2, 0, -4, -6, -4, 0, 1, 0, 1, 5, 3, -3, -5, 1, 2, -5, -5,
            2, 4, 2, 3, 0, -4, -2, 2, 3, 0, -2, -1, -3, -9, -4, 2, 0, 1, 9, 5,
            -1, 2, 3, -1, -4, -3, -1, 1, 0, 0, 4, 6, 1, -3, -3, -1, -2, -3, 1, 6,
            4, 0, 0, 1, 0, -3, -1, 0, -2, -1, 7, 6, -2, -2, 1, 0, -3, -4, -3, 0,
            0, -2, -3, -2, -5, -8, -4, 1, 2, 3, 5, 3, 1, 3, 1, -8, -11, -6, -2, -1,
            2, 7, 9, 9, 11, 12, 7, 1, 1, 1, -2, -3, -6, -9, -9, -8, -9, -7, -2, 0,
            2, 5, 6, 5, 3, 2, 2, 2, 2, 1, -2, -3, -3, -6, -7, -1, 4, 1, -2, 0,
            1, 0, 0, 1, 1, 1, 0, -1, 1, 4, 0, -2, 0, 0, 0, 0, -3, -2, 3, 0,
            -3, 0, -4, -4, 3, 0, -7, -1, 2, -5, -6, 2, 9, 10, 5, 3, 7, 5, 0, 2,
            0, -5, -2, -1, -6, -6, -1, -1, -2, -1, 0, 0, -2, -3, -2, -3, -2, 1, 0, -1,
            1, 0, -2, 3, 9, 5, 2, 5, 5, 0, -1, 1, 1, -2, -1, 0, -1, 1, 3, 0,
            -3, -2, 0, 1, 0, 1, 3, 1, -4, -7, -4, -2, -3, 0, 6, 6, 0, 0, 3, 0,
            0, 4, 1, -1, 0, -4, -8, -3, 0, -1, 4, 9, 2, -2, 0, 3, 5, 5, 4, 6,
            5, -2, -1, 3, 1, -3, -6, -10, -9, -6, -5, -2, 0, -4, -4, 1, 3, 4, 7, 6,
            6, 8, 4, 1, 0, -3, -6, -5, -5, -4, -2, -6, -7, -1, -3, -7, -3, 2, 3, 4,
            3, 1, 4, 6, 0, -3, -1, 0, -1, 1, 6, 4, 2, 4, 1, -1, 0, -5, -12, -8,
            -6, -9, -5, -1, 0, 1, 2, 1, 3, 3, 0, -1, 0, 0, -1, -2, 0, 2, 1, 1,
            0, 0, 4, 6, 2, 0, -2, -3, 3, 4, -1, 0, -1, -7, -5, -3, -9, -6, -1, -5,
            -2, 2, 0, -2, -1, -5, -3, 2, 2, 0, 0, 1, 4, 6, 7, 6, 2, 0, 3, 6,
            3, 4, 2, -3, -7, -3, 3, 3, 0, 0, 0, -5, -7, -5, -6, -6, 0, 1, -1, 0,
            0, -4, -2, 1, 2, 2, 1, -2, -3, 0, 1, -3, -3, 0, 0, 0, 2, 0, 0, 3,
            3, 0, -2, -1, -2, -2, -1, 0, 3, 5, 3, 0, 1, 2, 2, 2, 0, -1, -3, -3,
            -1, 0, 1, 1, 0, -2, -3, -3, -2, 0, 0, -1, -1, 0, 0, -1, -3, -1, 1, 3,
            4, 3, 0, 1, 3, 1, 0, 1, 0, -2, -1, -1, -1, 0, 0, -1, -2, -2, -1, -2,
            -3, -2, -1, -1, 0, 2, 1, 0, 1, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0,
            0, 0, 0, 0,
        };
    }

    private static byte[] wave163() {
        return new byte[] {
            0, -2, -3, 0, 5, 8, 5, 0, 7, 9, 0, 24, 24, 19, 11, 12, 2, 22, 5, 23,
            25, 21, 3, 18, 25, -9, 26, 21, 24, 16, 5, 7, -29, -2, -6, 4, -17, -3, -18, 26,
            1, -26, -21, -21, -16, -17, -9, -24, -8, -4, -23, -20, -22, 7, -1, -22, -22, -12, -11, 5,
            -3, -7, -26, 0, 15, -6, -22, 17, 6, -11, -24, 22, 4, -1, 26, 3, 8, 17, 17, 19,
            4, -6, 10, 16, -29, -3, -6, -6, 18, -8, -25, 1, 26, -23, -21, -23, -25, 19, -29, -22,
            -14, -27, 0, -22, 11, -22, -27, -2, 12, 21, 0, -7, 21, 21, 1, -16, -10, 28, 26, -16,
            5, 24, 26, 20, 26, 19, 10, 25, 22, 10, -19, 24, 19, 23, 21, 20, 22, 12, -10, 20,
            26, -23, -15, 25, 15, 26, 5, 20, 25, -21, -14, 5, -3, -11, 17, 14, -2, -18, -7, -10,
            -8, -5, -5, 2, -9, -27, -7, -9, -28, 0, 2, -8, -26, -12, -17, -11, -17, -15, -18, -15,
            -17, -20, -16, -16, -10, 9, 11, 4, 0, -11, 8, 8, -5, 5, -15, -20, -6, -1, -2, -14,
            -24, -13, -11, -21, -26, -17, -18, -15, -28, -24, -27, -22, -29, -8, -2, -24, -25, -26, -18, -2,
            -7, -27, -24, -25, -24, -14, -1, -11, -2, 11, -16, -14, -7, 4, 0, 22, -8, -5, 3, 23,
            15, -14, 16, 24, -2, 5, 26, 26, 8, 23, 24, 20, 18, 21, 26, 22, 16, 10, 24, 17,
            28, 25, 26, 25, 26, 1, 2, 20, 5, 8, 18, 23, 16, -2, -6, 22, 19, -11, -15, 1,
            29, 0, -8, -2, 20, 13, 22, 7, -6, -10, -12, 5, -2, 10, 26, 0, -20, -9, 2, -3,
            2, -3, -7, 4, -13, -24, -14, 14, 25, -12, -19, -15, 6, 5, -12, -27, -20, -7, 0, 15,
            -12, -27, -9, -10, -26, -22, -3, 9, 1, -14, -22, 6, -2, 0, 1, -3, -6, -12, 0, 6,
            -9, -7, -13, -5, 0, -12, -3, 0, -1, 3, -16, -28, 5, -2, -25, -5, 5, -9, -16, -22,
            -19, 3, 7, -3, -25, -28, 9, 7, -7, 3, -18, -7, 11, 0, -7, -10, -12, 3, 0, -5,
            -1, -10, -18, 7, 24, -6, -15, -23, -22, 0, 11, 11, 0, -12, -20, -23, -16, 26, -7, -30,
            16, 20, 19, -8, -27, -6, 6, 25, 15, -8, -2, -9, 9, 23, 21, 0, 0, 15, 26, 15,
            21, 24, 25, 24, 12, 11, 6, 28, 23, 26, 11, 12, 27, 24, 25, 26, 22, 2, 27, 26,
            16, 16, 27, 11, 6, 25, 23, 24, 0, 16, 17, 7, 21, 18, 4, 9, 27, 25, 11, -12,
            2, 27, 16, 5, -12, 5, 24, 9, -4, 2, 3, -7, 5, -4, -24, 4, 22, 0, -16, -10,
            13, -4, -20, -23, 0, 1, -16, -13, -15, -28, -11, -19, 0, -31, -24, -15, -3, -27, -16, -5,
            -25, -21, -17, 0, 2, -23, -21, -25, 1, -24, -21, -16, 4, 0, -26, -21, -25, -16, 0, -4,
            -27, -21, -21, -16, -17, -24, -18, 4, -3, -28, -24, -1, 1, -13, -28, -18, -1, 0, -3, -3,
            -12, -19, -12, -19, -19, 13, -19, -25, -12, 10, 21, -9, -24, -24, 3, 9, 0, 0, -17, -8,
            0, -14, 10, 3, -4, -6, 7, -3, -3, 13, 0, -12, 5, 17, 28, 3, 5, 1, 22, 26,
            9, 15, 4, 23, 24, 27, 13, 9, 28, 23, 24, 26, 23, 22, 24, 21, 20, 27, 5, 20,
            25, 2, 24, 17, 20, 15, 0, 24, 5, 8, 20, 21, 0, 2, 19, 5, 10, 17, 25, 2,
            17, 3, 29, 16, -3, 6, 21, 0, 3, 26, 24, 12, -10, 8, 26, 16, -5, 1, 18, 9,
            7, -6, -13, -1, -6, 4, 0, -14, -21, -24, 2, -26, -23, -23, -2, -24, -22, -25, -23, -22,
            -20, 2, -17, -22, -22, -19, -24, -8, -24, -21, -20, -23, -7, -27, -21, -25, -5, -27, -4, -17,
            -26, -5, -4, -19, -1, -8, -7, 18, -23, -29, 4, 21, 1, -29, -21, -21, 10, 10, -17, -28,
            -12, 6, 3, -1, -4, -6, 0, -16, 0, -8, -5, -7, 4, 3, -11, -7, 1, -6, -12, 2,
            6, 13, 2, 1, 5, 3, 0, 11, 4, 24, 25, 9, -2, 5, 23, 23, 13, 8, -5, 9,
            29, 17, 2, 6, 29, 27, 12, -7, 17, 21, 27, 25, 23, 27, 13, 20, 26, 24, 24, 21,
            -3, 7, 21, 25, 27, 15, 5, 7, 27, 24, 5, 28, 0, 12, 15, 19, 13, 6, 10, 3,
            3, 19, 6, 7, 26, 1, -26, -11, 28, 20, -2, 2, 0, 1, 0, 16, 1, 4, -6, 5,
            11, 0, 12, 12, 3, 15, -6, -17, 9, 24, 19, -20, -29, -7, 10, 8, 0, -17, -18, -17,
            0, 5, -22, -27, -21, 11, -15, -29, -8, -27, -26, -21, -8, -24, -28, -23, -19, -25, -26, -27,
            -28, -27, -24, -11, -10, -30, -27, -27, -27, -26, -16, -26, -27, -17, -5, -30, -24, -25, -27, -18,
            -10, -22, -23, -27, -5, -8, -24, -24, -26, -11, 11, 0, -16, -26, -20, -10, 8, -2, -11, -10,
            11, -3, 3, 1, -16, -4, 0, -5, 0, 12, 16, 10, -9, -4, 27, 0, -17, 9, 2, -18,
            17, 29, 9, -5, 8, 1, 5, 6, -9, 23, 13, 9, 9, 23, 21, -5, -2, 26, 7, 19,
            23, 25, 3, 3, 26, 24, 20, 11, 24, 27, 14, 12, 28, 28, 13, 23, 27, 6, 23, 27,
            25, 27, 26, 20, 12, 28, 27, 8, 4, 21, 27, 26, 27, 17, 25, 16, 13, 26, 9, -6,
            0, 12, 19, 9, -6, 0, 1, -2, 2, -11, -5, 1, 1, -16, -18, 9, -2, -27, -13, -29,
            0, -24, -25, -15, 1, -9, -23, -24, -29, -6, -30, -27, -16, -21, -24, -1, -2, -22, -25, -30,
            -14, -14, -15, -11, -8, -26, -19, -16, -18, -15, -19, -25, -7, -4, -10, -11, -11, -8, -13, -8,
            3, -14, -12, -8, -14, -2, 13, -20, -27, -16, -9, -6, 3, 14, -25, -25, 4, 13, -23, -17,
            -21, 0, 3, -14, -5, -13, -27, 1, -1, -10, -11, -3, 1, 14, 7, -17, -24, -16, 4, 0,
            8, 9, 13, 0, 10, 6, 0, 4, -10, -3, 25, 13, 15, 11, -1, -10, 13, 28, 18, 19,
            -1, 1, 16, 25, 23, -4, 15, 4, 22, 24, 21, 4, 16, 28, -3, 18, 23, 12, -1, 8,
            25, 19, 4, 13, 21, 20, 15, 19, 20, 13, 18, 18, 12, 8, 23, 17, 14, 21, 10, 29,
            19, 14, 17, 15, 4, 14, 2, 26, 18, 7, 6, 11, -6, -13, 22, 28, -16, -24, -7, 27,
            3, -25, -3, 14, -1, 5, -4, -6, -25, -20, -13, -9, -24, -5, 0, -20, -28, -22, -3, -1,
            -28, -5, -5, -15, -19, -30, -16, -4, -15, -2, -6, -31, -14, -15, -16, -14, -8, -27, -20, -19,
            -9, -14, -21, -23, -23, -6, -21, -7, -23, -16, -24, -16, -2, -2, -26, -24, -14, -5, -14, -26,
            2, -10, -1, -22, -24, -7, -4, -7, -18, -13, -13, -6, -3, -12, -5, 5, -23, -8, -2, -13,
            4, 11, -15, -25, 1, 8, 2, -9, -16, 4, -1, 4, 5, -2, 3, 7, 4, -4, 19, 9,
            2, 14, 8, 10, 11, 14, 0, 23, 22, 16, 17, 15, 22, 25, 18, 4, 6, 28, 18, 13,
            20, 3, 25, 26, 20, 21, 7, 4, 16, 26, 25, 16, 23, 10, 7, 15, 21, 19, 6, -3,
            23, 28, 18, 0, 13, 26, 14, 3, 6, 9, 22, 19, 5, 5, 14, 25, 12, 23, 10, 10,
            18, 18, 0, 3, 20, 9, 12, -12, 3, 8, -1, 19, -2, -4, 1, 3, -7, -11, -12, 5,
            -3, -10, -7, -3, 0, -17, -27, -15, 3, -13, -3, -13, -29, -6, 0, -6, -23, -20, -16, -12,
            -25, -27, -11, -3, -12, -15, -14, -10, -18, -26, -12, -11, -13, -21, -20, -13, -1, -11, -24, -24,
            -25, -17, -17, -14, -12, -11, -19, -26, -16, -14, -6, -12, -30, -9, -1, -8, -23, -11, -1, -12,
            -11, 1, -9, -13, -4, -9, 0, 5, -5, 0, 12, -2, -6, 11, 9, 8, -2, 21, 0, 11,
            -4, 14, 12, 0, 10, 14, 11, 14, -6, 4, 18, 19, 1, 6, 16, 8, 1, 18, 27, 8,
            0, 13, 12, 6, 9, 16, 0, 1, 20, 15, 0, 19, 26, 4, 3, 21, 8, 5, 12, 10,
            26, 12, 8, 11, 26, 15, 8, 13, 14, 8, 3, 4, 12, 26, 21, -7, 1, 14, 27, -7,
            -13, 0, -3, 1, 11, -15, -8, -6, -14, 1, -6, -9, -6, 9, -12, 5, -9, -16, -18, -5,
            0, -7, -12, 0, -7, 2, -4, -15, -3, 4, -16, 1, 14, -7, -10, 3, 4, -16, -6, 3,
            5, -8, -18, 6, 4, -17, -17, 2, 12, 11, -8, -24, -16, 10, 2, -8, -10, -13, -26, 10,
            8, -12, -12, 6, 8, -5, -1, -4, -12, 1, -1, -5, 16, 6, -4, -10, 8, 28, 9, -2,
            -8, 10, 0, -10, 3, 12, -4, 13, -1, -7, 0, -12, -10, 5, -13, -8, -1, -8, -13, 3,
            -17, -20, -12, -10, -15, -4, -23, -25, -5, 0, -5, -11, -12, -15, -16, -12, -2, -8, -24, -13,
            -12, -9, 9, -10, -21, -22, -6, 3, -9, -2, -8, 13, -4, -7, -18, -2, 16, -7, -8, 13,
            9, -4, -23, 5, 28, 23, 17, 0, 0, 8, 13, 24, 17, 18, 6, 7, 26, 18, 19, 24,
            1, 24, 26, 15, 22, 16, 12, 25, 20, 0, 16, 23, 23, 23, -4, 28, 24, 18, 12, 23,
            10, 10, 15, 24, 21, 21, 2, 11, 24, 17, 9, 9, 21, 6, 9, 13, 0, -6, 16, 0,
            -2, 3, 11, 0, 0, -8, -18, 3, 1, -26, -23, -9, -8, -13, -5, -25, -17, -21, -26, -28,
            -12, -13, -26, -23, -15, -29, -22, -24, -25, -20, -10, -25, -27, -15, -24, -16, -19, 1, -26, -21,
            -25, -13, -5, -6, -10, -13, -11, -12, -11, 0, -7, -11, 2, 12, -8, -13, 0, 6, -5, 8,
            10, -2, -3, -1, 9, 10, -2, -2, 15, 10, 3, 5, 10, 5, 0, 11, 10, 16, 13, 5,
            0, 12, 17, 15, 7, 2, 15, 19, 0, -4, 24, 26, 8, -1, 9, 19, 10, 13, 4, 11,
            24, 2, 7, 15, 9, 11, 4, 2, 8, 12, -3, -2, 1, 11, 10, -9, -6, -6, 8, -12,
            -8, -1, -10, -19, -7, -1, -8, -14, -9, -10, -18, -5, -14, -9, -14, -7, -13, -19, -10, -5,
            8, -16, -24, 2, -2, -7, -2, 0, -7, -8, 4, 1, 2, -17, -12, 0, 11, 0, 4, -3,
            17, 4, -4, 7, 1, 2, 14, 19, 9, 0, 0, 17, 11, -7, -4, 3, 14, 16, -1, -19,
            9, 20, 9, -9, 3, 11, 2, 1, 0, 10, 0, 3, 10, 1, 0, 2, 5, 10, 11, 15,
            10, 0, -10, 15, 18, 5, 19, 10, -5, 7, 18, 11, 0, 4, 2, 1, 8, 9, 11, -3,
            0, 6, -5, -12, -2, 13, 1, -8, -6, 0, -4, 0, -10, -26, -8, -7, -16, -9, -31, -19,
            -8, -7, -21, -29, -8, -10, -24, -19, -11, -18, -9, -19, -19, -12, -16, -25, -8, 2, -9, -15,
            -7, -7, -13, -1, -8, -6, 3, -16, -8, 7, -1, 4, 0, 4, 3, 8, 2, -1, 11, 18,
            15, 5, 21, 9, 9, 10, 9, 12, 10, 28, 7, 0, 1, 15, 15, 19, 9, 11, 7, 7,
            12, 11, 19, 8, 4, 0, 3, 5, 15, 29, -3, -3, 17, 15, 15, 8, 1, 13, 5, -5,
            11, 14, 20, 12, 16, -2, -2, 20, 6, 1, -3, 16, 19, -2, 12, 11, -12, -18, 15, 16,
            0, -9, -12, 3, -5, -5, 6, 3, -18, -6, 7, 1, -15, 2, -6, -11, -4, 1, -16, -10,
            0, -3, -9, -11, -9, 3, -2, -6, -10, 0, 1, -5, 0, -17, -7, -10, -1, -4, -14, -17,
            -10, 4, -8, -7, -3, -5, -11, -14, -10, -9, -3, 11, -2, -11, 1, 4, -3, -17, -4, 2,
            5, -2, 8, 5, -3, -2, 12, 11, -8, -19, 5, 2, -3, 1, -2, 2, -10, 0, 0, -2,
            -1, 10, -1, -1, 9, 1, 0, -3, 3, 11, 6, -7, 13, -1, -9, 6, 12, 0, -1, 7,
            8, -4, -2, -1, 2, -3, 4, 7, -7, 9, 13, -11, 0, 0, 16, 3, -16, -3, 12, 11,
            0, 1, 1, -4, 0, 13, 5, -7, 3, 9, -1, 0, 9, 7, 1, -5, 18, 5, -1, -5,
            -8, 19, 6, -2, 7, 0, 3, 11, -2, -10, 7, 21, 4, -12, 2, 5, 0, 4, 9, 1,
            -11, 9, 4, -1, -9, -9, 1, 4, 3, -7, -7, -15, -1, 0, -17, -9, -7, -1, -5, -14,
            -19, -4, 0, -16, -20, -6, 1, -6, -9, -4, 2, -12, -1, 0, 0, -1, 3, -3, -3, 0,
            9, 3, -7, -3, 6, 4, -3, 0, 1, 5, -3, 0, 8, 1, 0, 5, 15, -4, -13, 12,
            14, 1, 5, -4, -11, 0, 11, 5, 7, 13, -10, -2, 13, 11, 7, 10, -1, 8, 10, 3,
            1, 16, 10, -5, 3, -9, 7, 20, 6, 9, 4, -6, -1, 16, 6, 6, 6, 4, 10, -10,
            5, 18, -8, 4, 6, 1, -5, 1, 6, 7, -1, -11, -4, 6, -1, -14, -11, -2, 2, -9,
            -15, -7, -11, -6, -16, -7, -11, -17, -12, -10, -11, -21, -17, -11, -2, -16, -12, -11, -18, -7,
            -4, -11, -10, -5, -3, -11, -18, 2, -3, -1, 0, 0, 6, -6, -9, 7, 8, 10, -1, 2,
            3, 5, 13, 0, 4, 4, 3, 11, 17, 1, -5, 13, 26, 22, -3, 0, 8, 13, 0, 3,
            11, 5, -2, 15, 7, 1, 0, 0, 13, 9, 15, 7, 0, 0, 7, 13, 3, 8, 14, 11,
            0, -3, 5, 3, 9, 12, -5, 0, 15, 0, 3, 4, 3, -7, 1, 0, -3, 10, -1, -1,
            3, 0, 0, -7, -1, -5, -1, 11, -7, -8, 0, 0, -4, 1, -7, 1, 4, -3, -6, -10,
            -3, -3, -8, -1, -4, 3, -13, -18, -15, 0, 7, -11, -11, -10, -22, -13, 1, 1, 1, -14,
            -12, -7, -9, 0, -6, -13, -9, -7, -1, 0, -5, -6, -2, 2, 1, -8, 0, 5, 7, 2,
            6, -5, -4, 7, 8, 1, 3, 0, -3, 5, 23, 8, -3, -1, 13, 24, 13, 5, 1, 17,
            15, 22, 19, 7, 6, 11, 14, 4, 0, 9, 13, 12, 8, 12, -1, -2, 9, 18, 5, 3,
            5, 2, -1, 0, 4, -3, -7, 1, 3, -4, -8, -8, -10, -11, -12, -15, -5, -1, -8, -12,
            -19, -18, -13, -12, -17, -17, -3, -3, -9, -15, -11, -7, -9, -6, 0, -7, 0, 7, 3, -4,
            -14, 4, 9, 3, -7, -12, 4, 13, 0, -3, 0, -4, 1, 8, -1, 0, -4, 9, 9, -8,
            -8, 7, 13, 2, -9, 7, 9, -4, -13, 3, 9, 3, 2, -3, 10, 7, 5, 0, 11, 9,
            4, 0, -5, 13, 11, 10, 12, 14, 26, 13, -2, 7, 18, 10, 10, 18, 5, 6, 16, 15,
            14, 23, 18, -3, -7, 11, 12, 8, 1, -9, -3, 12, 2, -13, -23, -8, -3, -7, -13, -13,
            -4, -9, -9, -7, -14, -25, -7, -1, -18, -14, -15, -15, -11, -10, -2, -9, -13, -19, -14, -2,
            -9, -10, -10, -4, -6, -7, -11, -21, -7, 0, -11, 0, -10, -13, -9, -4, 1, 0, 0, -9,
            -13, -8, 5, 7, -3, -5, -9, -4, -3, 4, 6, 3, -10, -1, 4, 5, -10, -3, 6, 1,
            -6, -3, -5, 9, 17, 9, 0, -5, 8, 11, 11, 3, 16, 14, 3, 17, 26, 9, 9, 4,
            5, 17, 19, 12, 6, 7, 15, 20, 12, 8, 14, 16, 6, 1, 9, 10, 5, 2, 8, 5,
            12, 1, -11, 0, 11, 4, -6, -3, 2, 0, -1, -11, 0, 4, -1, 0, -4, -5, -4, -10,
            0, -7, -11, -5, -12, 3, 8, 1, -4, -14, -4, 6, -5, 0, 4, -4, 0, 7, 8, 2,
            -5, 0, 2, 6, -3, -7, 10, 7, 0, -7, -6, -7, -7, -5, -12, 0, -5, -12, 0, -8,
            -11, -11, 9, 3, -8, -9, -2, 5, -4, 0, 2, -13, -4, -6, -14, -3, -1, 5, 0, -1,
            -16, -4, -7, -11, -8, 0, 0, -4, -10, -16, 2, -6, -11, -4, -9, -11, -6, 2, -2, -4,
            9, -2, -19, -6, 10, 6, 5, 0, -2, 3, 10, 11, 3, 7, 0, 21, 12, -2, -1, 10,
            20, 3, -4, 5, 9, 10, 11, 1, 2, 5, 5, 11, 16, 4, 4, 0, 1, 4, 12, -2,
            1, 3, -1, -2, -5, -4, 5, 0, -4, -9, -4, 0, -3, -2, -8, 5, 2, -2, -10, -7,
            2, 6, -3, -6, -2, 0, -3, -8, -9, -3, 5, 1, -2, -9, -4, -5, -4, 0, 1, 1,
            -1, 3, -5, 5, 5, 0, 0, 2, 0, 0, 6, 2, 2, 1, 4, 1, 0, 4, 7, 3,
            0, 4, 1, 2, 2, -3, 0, 9, 3, 1, 0, -5, -3, -2, -2, 1, 0, -5, -3, -2,
            -1, -3, -6, -2, -3, -1, 6, -5, -10, 7, 10, -1, -11, 2, 8, 6, -4, -8, 0, 8,
            1, 0, -7, 2, 1, -5, 1, -1, 0, 4, -2, -1, 4, 3, 0, 0, -4, 3, 1, 7,
            2, -7, 4, 9, 1, -4, 0, 6, 2, 3, 0, 9, 0, -1, 9, -2, -5, 7, 8, -1,
            3, 0, -5, -8, -6, -3, -3, -4, 3, -6, -12, -13, -8, 0, -12, -15, -4, -8, -11, -3,
            -6, -8, -11, -15, -8, -8, -7, -7, -11, -7, -6, -4, -2, 2, -4, -1, -2, -5, 5, 12,
            6, 0, 0, 10, 11, 4, 12, 1, 3, 5, 0, 8, 14, 9, 11, 15, 11, 4, 5, 0,
            3, 10, 8, 7, -3, 7, 4, 0, -2, 0, 3, 0, 3, 0, -3, -8, 5, 5, -4, -6,
            -7, -12, -4, 7, 0, -5, -5, -2, -1, -7, -5, -8, -11, -5, -4, -9, -6, 0, -1, -7,
            0, 0, -5, -2, 1, -3, 0, 2, 5, 8, 3, 3, 11, 10, 0, 1, 0, 8, 2, 2,
            6, 2, 3, 0, 0, 1, 0, 0, 0, -1, 8, 5, 1, -5, -8, 1, 1, -6, -6, -7,
            1, 7, -4, -7, -3, -4, 4, 3, 0, 0, 0, -1, 5, 5, 10, 1, -2, 6, 10, -2,
            0, 0, -3, -8, -9, 5, 5, 2, -4, -6, 2, 8, -12, -12, -5, 1, 0, -3, -7, -7,
            -1, 4, 0, 1, 0, -4, 0, -5, -6, 5, 7, -4, 0, 3, 8, 4, 1, 2, 5, 8,
            9, 2, 3, 3, 2, 5, 5, 6, -8, -15, -4, 6, 4, -3, -4, 0, -2, 0, -5, -5,
            2, 4, 0, 0, 0, 5, 12, -3, 3, 10, -1, 3, 6, -3, 3, 13, 4, -6, 4, 5,
            5, 4, -1, 1, 5, 5, 2, 0, 0, 5, 1, -6, -9, 0, 0, -4, -7, -8, -7, -3,
            0, 4, 3, -2, -3, -1, -6, -3, -5, -3, -10, 0, -1, -7, -8, -6, 0, 0, -17, -8,
            1, -3, -2, -3, -5, -9, -8, -4, 1, -7, -5, -8, -3, 5, -5, -10, -14, -4, -4, 4,
            1, -10, -11, -2, 0, -6, -6, -10, -1, -1, -6, -7, 8, -5, -10, -12, -9, -6, -5, 0,
            -5, -2, 1, 1, 1, -2, 0, -2, 15, 19, -2, 1, 3, 5, 17, 14, 3, 8, 7, 11,
            24, 15, 11, 17, 20, 18, 13, 18, 25, 21, 23, 18, 17, 17, 18, 17, 14, 16, 5, 9,
            15, 24, 16, 0, -4, -2, -1, -3, -6, -11, -14, -3, -8, -13, -19, -18, -15, -8, -8, -10,
            -27, -26, -18, -22, -23, -21, -14, -12, -18, -22, -10, 1, 0, -9, -13, -8, -6, -2, -1, -9,
            -3, 0, -2, -11, -4, -3, -3, -6, -15, -3, -5, -9, -7, -2, -9, -9, -10, -6, -1, -2,
            -8, -8, -6, 0, 3, -1, 0, -6, -4, 5, 12, 0, 3, 12, 8, 7, 10, 14, 18, 8,
            3, 12, 14, 11, 13, 14, 20, 14, 16, 23, 9, 7, 15, 15, 15, 11, 12, 16, 10, 11,
            8, 14, 20, 11, 5, 0, 6, 6, 7, 0, 8, 6, 1, 1, 4, 0, 0, 0, 0, -1,
            2, 9, 1, -1, 1, 6, 5, 5, 1, -4, -5, -2, -5, -3, -6, -10, -14, -15, -11, -5,
            -10, -14, -18, -10, -7, -16, -23, -11, -11, -11, -5, -18, -18, -15, -10, -13, -15, -11, -17, -12,
            -8, -10, -14, -15, -8, -5, -10, -14, -7, -1, 0, -5, -3, -1, -2, -5, 1, 5, 0, 0,
            5, 3, -2, -5, 10, 12, 12, 7, 6, 8, 9, 11, 17, 14, 13, 18, 18, 13, 14, 10,
            15, 19, 14, 13, 14, 16, 14, 5, 5, 15, 11, 3, 6, 10, 6, 8, 4, 7, 8, 3,
            0, 0, 3, 5, -5, -6, -10, -7, -5, -10, -10, -13, -17, -11, -3, -10, -16, -11, 0, 0,
            -8, -13, -11, -8, -9, -14, -8, -5, -10, -9, -9, 0, -7, -6, -5, -11, -17, -13, -13, -11,
            -5, -6, -11, -13, -19, -8, -10, -12, -10, -13, -15, -15, -11, -3, -10, -11, -6, -3, -6, 2,
            6, 5, 1, 10, 11, 9, 10, 10, 14, 17, 13, 17, 21, 12, 20, 23, 18, 20, 18, 18,
            20, 14, 8, 17, 22, 16, 13, 14, 15, 11, 5, 4, 1, 2, 4, 8, 3, -4, 0, -1,
            -3, -1, 0, 0, 3, -3, -1, 0, 0, -3, 0, 9, 6, 3, 3, 1, 1, 5, 5, 5,
            11, 4, 1, 1, 1, 3, 2, 0, -2, -7, -6, -1, -6, -10, -13, -7, -1, -5, -12, -13,
            -11, -8, -6, -10, -7, -10, -11, -15, -11, -13, -6, -2, -9, -16, -16, -11, -5, -8, -16, -13,
            -4, 0, -7, -10, 0, 0, -8, -13, -9, -4, 0, 1, -3, -5, -6, -1, 3, 1, -11, -15,
            -3, 0, 1, -1, -2, 2, 0, -5, -2, 0, 0, 0, 5, 5, 3, 6, 6, 5, 8, 6,
            0, -3, 3, 2, 0, -3, -4, 3, 3, 2, 1, -1, -1, 0, 3, 0, -1, 4, 5, 6,
            4, 1, 3, 5, 1, 1, 1, 2, 3, 5, -5, -11, -10, -4, 0, -5, -7, -2, -3, -3,
            -6, -3, -9, -5, -5, -3, -2, -5, -6, -4, 0, 1, 0, -4, -1, 6, 0, 1, 3, 3,
            4, 6, 3, 6, 11, 6, 5, 4, 7, 10, 10, 12, 7, 8, 13, 11, 6, 8, 13, 11,
            8, 8, 9, 12, 5, 0, 7, 8, 0, 5, 10, 4, 0, 7, 13, 11, 3, 7, 15, 6,
            5, 5, 7, 5, 0, 4, 4, 0, -6, -4, -8, -13, -11, -16, -6, -8, -13, -11, -11, -9,
            -12, -11, -19, -23, -20, -17, -12, -18, -15, -15, -20, -18, -19, -16, -10, -6, -9, -9, -9, -10,
            -7, -10, -12, -6, -5, -1, -4, -13, -16, -8, -8, -20, -16, -10, -3, -9, -12, -13, -21, -14,
            -5, -13, -10, -6, -7, -12, -12, -8, 0, -5, -5, -5, -5, -3, -8, -2, 0, -1, -5, 7,
            8, 2, 3, 3, 1, 6, 7, 4, 0, 7, 11, 11, 12, 16, 14, 6, 7, 11, 16, 5,
            6, 17, 15, 12, 13, 16, 14, 16, 15, 18, 6, 8, 14, 19, 22, 25, 16, 8, 16, 18,
            12, 10, 12, 17, 17, 16, 14, 7, 16, 16, 5, 0, 0, 6, 2, -5, -2, -2, 0, -1,
            -3, -7, -10, -9, -8, -11, -10, -5, -2, 3, -4, -8, -4, -4, 6, 0, -4, 0, 1, 0,
            3, 4, 1, 8, 8, 12, 11, 1, 1, 0, 4, 6, 4, 4, 5, 4, 6, -1, -10, -7,
            2, -4, -15, -11, -13, -16, -18, -20, -15, -18, -19, -24, -10, -14, -18, -19, -17, -15, -13, -17,
            -17, -15, -12, -7, 0, -5, -2, -5, -6, -1, 1, -4, -5, -3, 0, -3, -3, 4, -3, -7,
            -4, -3, -8, -9, -5, -2, 1, 0, -2, -5, 0, 0, -6, 1, 0, -2, -2, -2, -3, -5,
            0, -2, 0, 0, -3, -7, -11, -9, -8, -4, -5, -11, -11, -5, -4, 0, -2, -4, -6, -1,
            1, 1, -2, -5, 2, 1, -5, -3, 6, 7, 0, 0, 7, 15, 12, 10, 12, 17, 16, 14,
            16, 16, 15, 19, 21, 19, 17, 13, 13, 15, 10, 11, 14, 15, 10, 9, 5, 10, 12, 10,
            8, 15, 12, 8, 1, 6, 10, 8, 6, 1, 5, 9, 7, 5, 1, 0, 3, 3, 6, 6,
            7, 5, 0, 4, 6, 5, 5, 3, -3, -3, -4, -3, 0, 0, 4, -1, -4, 0, -5, -5,
            -3, -5, -11, -7, -5, -5, -10, -14, -8, -6, -11, -13, -13, -16, -14, -12, -12, -6, -5, -16,
            -21, -12, -16, -21, -18, -11, -7, -11, -3, 0, 0, -5, -5, -5, -3, -6, -8, -7, -5, -7,
            -8, -11, -11, -9, -9, -11, -12, -13, -20, -11, -4, -3, -6, -6, -5, -7, -4, 0, 0, -1,
            -2, -3, 1, 3, 2, 1, 0, -2, 3, 13, 15, 23, 14, 6, 11, 11, 8, 11, 13, 14,
            10, 6, 9, 11, 5, 1, 9, 13, 5, -3, 0, 5, 6, -3, -8, 0, 8, 8, 0, -5,
            -6, -4, 0, 0, -5, -7, -5, -2, -4, -4, -2, 2, -3, -6, 2, 5, 0, -2, 0, 9,
            9, 5, 2, 1, 5, 3, 8, 1, -1, 0, 5, 8, 6, 2, 1, 7, 7, 11, 5, 14,
            12, 8, 1, 10, 14, 9, 4, 7, 10, 8, 5, 9, 6, 0, 1, 1, 5, 0, 1, 0,
            2, 3, 0, -2, 0, -1, 0, 0, -3, -4, 2, 1, 0, -2, -8, -3, -2, -2, -8, -13,
            -9, -2, -3, -3, -12, -10, -8, -11, -8, 0, 0, -3, -5, -6, -9, -4, -1, 0, -2, -6,
            -7, -4, 0, -6, -10, -7, -2, 0, -5, -5, -10, -5, 0, -2, -5, -2, 1, -3, -5, -2,
            -3, -7, -8, -8, -5, -9, -11, -14, -10, -6, -7, -11, -5, 0, -5, -7, 0, -1, -5, -7,
            -11, -7, -6, -10, -11, -5, -6, -6, -4, -9, -7, -5, -1, 0, -5, -5, -1, 0, 0, 0,
            -3, -3, -1, 0, 4, 1, 0, 2, 0, 1, 5, 10, 11, 7, 11, 14, 9, 5, 8, 11,
            11, 10, 10, 13, 17, 13, 11, 18, 16, 14, 13, 14, 10, 9, 11, 14, 14, 5, 8, 11,
            8, 2, 2, 2, 0, -3, 2, 2, 0, 0, 3, 0, -3, 2, 7, 1, 0, 0, -1, 11,
            14, 1, 0, 5, 14, 14, 2, -2, 3, 12, 10, 8, 10, 14, 11, 7, 10, 9, 5, 12,
            15, 6, -2, -5, 4, 5, 1, -3, -8, -5, 0, -1, -5, -9, -13, -16, -16, -15, -5, -1,
            -6, -8, -10, -13, -15, -9, -5, -7, -15, -14, -5, -8, -10, -10, -4, -7, -14, -12, -12, -15,
            -12, -9, -5, -6, -11, -9, -12, -14, -17, -15, -11, -10, -16, -15, -10, -10, -12, -10, -15, -20,
            -20, -13, -5, -6, -9, -9, -5, 0, -1, -6, -5, -3, -7, -7, 4, 7, -2, -4, 0, 3,
            -2, -4, 8, 3, 1, 1, 8, 10, 7, 7, 7, 8, 6, 9, 9, 7, 11, 12, 11, 8,
            13, 11, 7, 14, 15, 8, 4, 12, 12, 12, 14, 10, 8, 2, -1, 3, 3, 4, 6, 7,
            0, -2, 2, 2, -1, -3, -1, 1, -5, -2, 4, 6, 3, 3, 6, 6, 6, 2, 2, 2,
            2, 6, 11, 5, 3, 5, 4, 4, 7, 8, 11, 6, -2, -4, 2, 3, 5, -1, -6, -8,
            -4, -2, 0, -2, 0, 0, -3, 1, 1, -5, -4, -4, -3, -1, -3, 0, 4, 9, -2, -8,
            -4, 3, 2, 0, 4, 3, 3, 7, 2, -2, -3, 0, 5, 4, 0, -6, -10, -6, -7, -12,
            -10, -5, -6, -4, -3, -5, -8, -6, -7, -11, -7, -4, -1, -6, -7, -6, -2, 0, -4, -6,
            -2, -3, -11, -15, -11, -4, -7, -4, 2, 0, -1, -5, -6, -9, -17, -15, -10, -7, -5, -12,
            -10, -3, -3, -5, -7, -10, -12, -7, -12, -7, -4, -9, -11, -10, -5, -4, -5, -9, -11, -9,
            -5, 0, -4, -6, -7, -6, -2, 2, 4, 3, 0, 4, 6, 5, 10, 10, 10, 8, 5, 6,
            7, 8, 16, 13, 4, 7, 14, 17, 14, 8, 7, 8, 9, 8, 7, 11, 13, 20, 16, 14,
            13, 9, 8, 11, 12, 12, 11, 10, 17, 24, 17, 8, 6, 11, 12, 10, 4, 4, 11, 10,
            5, 7, 8, 5, 3, 4, 4, -1, 1, 4, 4, 5, 1, 0, -2, 0, 2, 7, -3, -10,
            -7, -5, -6, -8, -9, -11, -11, -8, -2, -4, -8, -12, -6, -3, -7, -8, -4, -6, -7, -8,
            -8, -6, -6, -5, -3, -6, -7, -5, -2, 1, 0, -2, -3, 0, 5, 3, 3, 0, -1, -3,
            -5, -6, -5, -3, -5, -7, -10, -7, -10, -13, -9, -8, -4, -5, -10, -12, -15, -11, -12, -14,
            -12, -7, -6, -3, -5, -10, -8, -9, -7, -8, -5, 1, -4, -5, -2, 5, 11, 11, 8, 3,
            1, 5, 10, 8, 0, 0, 6, 7, 4, 1, -1, 0, 0, 0, 2, 5, 1, -2, -4, 0,
            -2, -6, -8, -7, -4, -4, 0, -3, -4, -3, -4, -2, 0, 4, 6, 1, 1, 4, 11, 7,
            6, 0, -1, 0, 3, 0, -4, -5, -1, -1, -3, -3, -2, -2, -4, -1, -1, -2, 0, -2,
            0, 4, 5, 2, 0, 1, 4, 4, 3, 10, 10, 7, 8, 10, 5, 6, 7, 7, 8, 11,
            10, 12, 15, 16, 14, 12, 7, 8, 11, 16, 17, 13, 5, 2, 6, 4, 5, 7, 7, 7,
            8, 1, 2, 1, 2, 2, 1, 0, 0, 1, 0, 0, -2, -4, 0, 0, -4, -6, -4, -6,
            -8, -8, -6, -10, -9, -8, -5, -11, -13, -11, -7, -12, -16, -12, -8, -10, -16, -18, -13, -10,
            -14, -12, -13, -13, -12, -11, -8, -7, -6, -3, 1, 0, -5, -8, -2, 3, 5, 3, 0, 4,
            7, 4, 1, 1, 0, -1, 1, 2, 1, 2, -1, 0, 2, 2, -2, -8, -10, -15, -18, -12,
            -10, -10, -8, -8, -10, -9, -15, -13, -10, -9, -5, -5, -11, -8, 0, 4, 4, 4, 0, 4,
            8, 16, 17, 10, 6, 10, 15, 16, 13, 12, 10, 5, 4, 12, 14, 5, 4, 10, 4, 0,
            5, 4, 0, 3, 10, 10, 5, -2, 0, 11, 15, 9, 6, 0, 0, 1, 6, 6, 0, 0,
            5, 12, 13, 10, 7, 8, 7, 2, 0, 2, 4, 5, 7, 11, 10, 4, 2, 10, 10, 0,
            -4, 0, 0, 0, -1, -2, -4, -4, -4, -8, -9, -12, -18, -18, -17, -16, -10, -15, -20, -17,
            -16, -12, -10, -9, -9, -2, -2, -8, -11, -12, -12, -4, 0, -3, -4, -1, 6, 12, 8, 8,
            8, 9, 7, 11, 16, 15, 11, 8, 11, 14, 6, 2, 0, 1, 5, 4, 0, 0, 1, 2,
            0, -1, 0, 4, 4, -2, 0, 0, 2, 6, 0, -6, 0, 6, -2, -2, -3, 0, 2, 0,
            -2, 1, 6, 5, 3, -4, -5, -4, -8, -10, -13, -10, -14, -16, -10, -10, -16, -21, -18, -9,
            -12, -22, -18, -11, -12, -12, -18, -18, -14, -10, -8, -8, -8, -7, -4, 0, -2, -6, 0, 7,
            1, -2, -3, 5, 6, 5, 1, 0, 6, 11, 11, 8, 2, 2, 6, 5, 10, 13, 13, 13,
            14, 10, 8, 11, 12, 10, 7, 6, 13, 16, 12, 10, 9, 14, 13, 8, 8, 13, 14, 10,
            7, 8, 4, 1, -2, 1, 6, 2, 1, -3, 0, 4, 0, -4, -5, -3, -3, -6, -10, -5,
            -2, -7, -11, -7, -6, -6, -10, -10, -8, -6, -10, -10, -10, -4, -2, -4, -2, -9, -10, -4,
            3, 8, 7, 2, 0, 2, 4, 0, 0, 3, -4, -6, -2, 0, -3, -9, -8, 0, 0, -6,
            -8, -6, -2, 0, 2, 0, -4, -3, 1, -1, -2, -5, -2, 0, 2, 2, -6, -10, -5, -2,
            0, 2, 1, 0, -4, -7, -2, 0, 4, 4, 5, 5, 7, 7, 10, 12, 6, 6, 5, 0,
            0, 0, -2, 0, -5, -6, -2, -2, -1, -2, -3, -2, -3, -4, 0, 2, 1, -4, -4, 4,
            6, 2, 2, 1, -2, 0, 4, 7, 5, -4, -4, 0, 0, 3, 1, -4, -8, -7, -1, 0,
            -1, -6, -7, -6, -12, -10, -10, -14, -12, -10, -14, -14, -14, -14, -13, -13, -14, -10, -5, -7,
            -6, -3, -3, -2, -2, -4, -4, -2, 0, -4, -11, -6, -4, -1, -2, 2, 2, 2, -1, 0,
            2, 2, 5, 12, 18, 14, 11, 14, 20, 14, 11, 14, 14, 8, 4, 8, 12, 12, 12, 7,
            10, 8, 4, 11, 10, 6, 5, 9, 10, 4, 2, 8, 6, 0, 1, 4, -2, -6, -3, -1,
            -6, -7, -10, -7, -6, -6, -10, -10, -8, -4, -6, -8, -8, -6, 0, 1, 0, -4, -10, -8,
            -8, -8, -4, -4, -2, -10, -11, -8, -4, -3, -5, -3, -1, -2, -9, -7, 0, 4, 2, -1,
            0, 2, 6, 9, 6, 0, 0, 2, 4, 5, 5, 8, 4, 0, 5, 2, -1, 3, 1, -2,
            1, 6, 10, 4, -1, -2, 0, 2, 0, 0, 2, 0, 0, 0, 1, 2, 1, 0, -4, -8,
            -8, -6, -2, -6, -6, -4, -8, -8, -6, -6, -10, -12, -10, -9, -4, -2, -4, 0, 0, -2,
            0, 0, -2, -7, -6, -5, -4, -1, -1, -4, -8, -8, -9, -5, -9, -6, 0, 3, 2, -3,
            -7, -5, -2, -1, 0, 0, 0, 2, -1, -10, -8, -3, 2, 0, -1, -6, -8, -2, -2, -2,
            -2, -3, -1, 0, 2, 4, 2, 0, -3, -6, -2, 4, 6, 3, 6, 7, 5, 4, 7, 6,
            0, -1, 1, 7, 7, 2, 1, 3, 4, 2, 1, 0, 1, 5, 6, 4, 3, 4, 2, 2,
            5, 10, 8, 9, 11, 11, 12, 10, 12, 17, 17, 13, 13, 17, 17, 15, 8, 6, 6, 7,
            10, 11, 12, 11, 10, 10, 9, 6, 5, 3, 4, 4, 5, 5, 2, -3, -5, -6, -6, -6,
            -3, 0, 0, -4, -7, -5, -5, -3, -5, -6, -7, -9, -12, -12, -13, -10, -6, -6, -9, -10,
            -12, -15, -16, -15, -17, -18, -17, -14, -14, -17, -18, -17, -15, -13, -14, -13, -12, -12, -14, -18,
            -19, -18, -15, -17, -20, -19, -13, -8, -8, -11, -10, -7, -6, -9, -8, -4, 0, 0, 0, 1,
            5, 5, 2, 0, 2, 2, 1, 2, 4, 3, 4, 3, 3, 5, 7, 7, 5, 2, 1, 3,
            6, 11, 11, 10, 8, 10, 13, 11, 10, 8, 7, 9, 10, 12, 10, 7, 11, 14, 16, 12,
            9, 11, 13, 14, 15, 15, 12, 11, 10, 10, 12, 11, 9, 11, 10, 11, 7, 6, 10, 7,
            5, 5, 6, 1, 0, 0, 4, 5, 2, 0, -1, -1, 0, -1, -3, -5, -4, -1, -1, -4,
            -4, -7, -9, -9, -6, -6, -7, -7, -5, -5, -7, -10, -7, -7, -9, -10, -10, -7, -6, -6,
            -8, -3, 1, 4, 3, 1, -1, -3, -2, -4, -6, -6, -2, 0, 0, 1, 2, 2, -1, -3,
            -2, -1, -2, -2, -1, 0, 0, -3, -4, 0, 0, -1, -6, -10, -8, -4, -5, -5, -6, -8,
            -10, -10, -12, -14, -15, -15, -11, -9, -11, -9, -12, -15, -14, -11, -10, -11, -13, -13, -6, -1,
            -3, -6, -5, -1, 0, 0, 0, 0, 3, 6, 7, 11, 8, 6, 9, 10, 6, 5, 5, 5,
            5, 6, 6, 7, 8, 9, 6, 4, 2, 0, 1, 5, 7, 6, 6, 7, 8, 4, 4, 4,
            5, 6, 7, 5, 4, 5, 5, 4, 5, 6, 7, 9, 9, 9, 11, 12, 9, 9, 9, 6,
            7, 11, 10, 8, 7, 7, 10, 12, 12, 9, 7, 6, 7, 12, 12, 9, 6, 6, 6, 7,
            7, 2, 0, 1, 2, 0, -1, -2, -3, -3, -6, -5, -4, -5, -5, -7, -9, -5, -2, -2,
            -4, -4, -1, -4, -5, -4, -3, -2, -2, -6, -5, -3, -3, -1, 0, -3, -5, -3, -1, -1,
            -2, -2, -1, -2, -3, -6, -7, -9, -12, -15, -15, -12, -11, -12, -10, -6, -7, -10, -10, -8,
            -5, -3, -3, -6, -11, -10, -5, -3, -4, -3, -3, -4, -5, -5, -5, -9, -11, -6, -4, -8,
            -10, -12, -12, -12, -13, -14, -15, -14, -11, -7, -7, -6, -4, -2, -4, -5, -5, -5, -8, -9,
            -8, -4, 0, 0, 0, 1, -1, 0, 4, 4, 3, 7, 12, 10, 4, 4, 8, 11, 7, 11,
            15, 15, 9, 9, 10, 10, 7, 5, 5, 6, 5, 5, 6, 6, 4, 6, 11, 12, 9, 9,
            12, 14, 12, 10, 12, 13, 14, 13, 14, 17, 14, 10, 10, 13, 13, 11, 12, 13, 10, 8,
            9, 9, 7, 6, 7, 9, 5, 5, 5, 2, 2, 4, 5, 3, 2, 3, 3, 2, 0, -2,
            -1, 2, 4, 1, -1, 0, 2, 3, 0, -3, -2, -1, -2, -5, -6, -7, -5, -5, -11, -14,
            -14, -13, -15, -18, -17, -13, -14, -18, -20, -16, -13, -15, -19, -20, -17, -16, -17, -17, -17, -15,
            -17, -19, -23, -24, -21, -15, -13, -13, -13, -14, -14, -12, -13, -12, -13, -13, -10, -7, -5, -6,
            -4, -2, -3, -7, -9, -5, -4, -3, -3, -1, 0, 0, -2, -1, 3, 6, 5, 2, 4, 7,
            7, 7, 10, 12, 11, 9, 8, 7, 6, 3, 5, 7, 9, 9, 10, 11, 11, 11, 11, 14,
            15, 12, 12, 12, 14, 14, 12, 11, 11, 10, 10, 11, 10, 10, 8, 7, 7, 6, 7, 10,
            12, 12, 10, 8, 3, 0, 0, 4, 6, 2, 2, 1, 0, -1, -5, -6, -8, -6, -4, -5,
            -7, -5, 0, 2, 3, 2, 0, -1, 0, 1, 0, 0, 1, 4, 7, 6, 3, 2, 6, 10,
            6, 2, 4, 8, 11, 11, 5, 4, 4, 4, 0, -2, -6, -7, -4, 0, 0, -7, -11, -9,
            -4, -6, -9, -11, -8, -4, -6, -8, -12, -11, -9, -9, -9, -7, -11, -15, -13, -13, -15, -15,
            -13, -16, -15, -13, -12, -11, -11, -14, -15, -10, -8, -9, -7, -6, -11, -17, -16, -8, -2, -2,
            -4, -7, -6, -5, -4, 0, 2, 0, 1, 0, 2, 2, 4, 6, 7, 7, 6, 4, 4, 2,
            0, 0, 0, -2, 0, 0, -2, -4, -4, 0, 0, -2, -6, -4, 4, 3, 0, 0, 0, -1,
            0, -2, -2, -1, 0, 2, 6, 4, -1, -6, -2, 4, 8, 8, 6, 5, 2, 1, 4, 6,
            8, 6, 3, 4, 4, 2, 1, 2, 5, 9, 16, 14, 6, 2, 0, 2, 5, 5, 6, 9,
            8, 1, 2, 5, 5, 6, 6, 4, 6, 6, 0, -2, -2, 0, 1, 4, 6, 8, 10, 6,
            4, 0, 0, 0, -3, -3, -2, 0, -1, -3, -2, -2, -2, 0, 0, 0, 0, 0, 0, 1,
            4, 5, 3, 2, 0, 4, 5, 6, 8, 10, 4, 0, 1, 2, 0, -3, -3, -3, -1, -1,
            -1, -2, -4, -4, -4, -2, -5, -6, -5, -4, -8, -6, -6, -8, -9, -6, -8, -9, -8, -6,
            -4, -7, -9, -6, -3, -5, -6, -2, 0, 0, 0, 0, 0, 0, 0, -2, -2, -5, -3, -2,
            -4, -6, -5, -2, -4, -8, -10, -9, -9, -11, -10, -8, -11, -11, -11, -10, -11, -9, -6, -6,
            -8, -5, -6, -6, -5, -4, -6, -7, -8, -6, -3, -4, -4, -6, -6, -5, 0, 1, 0, 0,
            1, 3, 6, 7, 7, 8, 4, 3, 5, 6, 7, 5, 2, 6, 9, 9, 8, 8, 10, 13,
            15, 13, 11, 12, 14, 14, 12, 13, 17, 18, 17, 16, 18, 19, 15, 10, 8, 5, 5, 8,
            7, 7, 5, 2, 2, 3, 3, 6, 5, 5, 3, 5, 8, 4, 1, 1, 0, 0, 1, 0,
            -4, -8, -6, -4, -5, -8, -12, -10, -7, -8, -10, -6, -3, -4, -4, -4, -5, -5, -3, -4,
            -4, -2, -2, -7, -13, -16, -14, -10, -8, -10, -13, -12, -10, -7, -5, -7, -9, -11, -9, -7,
            -8, -9, -5, -1, 0, -4, -5, -4, -4, -5, -4, -4, -5, -2, 0, 3, 6, 3, 1, 2,
            2, 1, 4, 8, 5, 2, 1, 5, 6, 1, 0, 1, 1, 0, 1, 0, 2, 3, 0, 0,
            0, 0, -1, -2, 0, 4, 2, 0, -3, -3, -5, -8, -10, -11, -13, -12, -7, -5, -6, -7,
            -5, -7, -7, -5, -2, -3, -6, -5, -3, -2, -2, -1, 0, 2, 2, 0, -2, -3, -2, 0,
            0, 0, -2, 0, 2, 0, -1, 0, 2, 5, 6, 7, 6, 6, 6, 7, 4, 6, 7, 6,
            5, 6, 10, 8, 5, 5, 5, 5, 6, 5, 6, 7, 7, 6, 5, 7, 7, 5, 2, 3,
            2, 2, 2, 2, 4, 6, 9, 5, 2, 4, 7, 11, 9, 5, 2, 4, 8, 8, 8, 9,
            9, 6, 4, 6, 8, 7, 6, 3, 3, 3, 3, 2, 1, 1, 0, 0, 0, -1, -1, -2,
            -3, -2, -1, 0, -4, -8, -9, -11, -10, -12, -12, -12, -16, -18, -16, -10, -10, -12, -14, -14,
            -13, -13, -15, -16, -16, -18, -18, -16, -15, -16, -16, -15, -13, -13, -11, -10, -10, -11, -11, -7,
            -5, -6, -8, -6, -4, -4, -7, -7, -6, -7, -8, -4, 0, -1, -2, -3, -1, -1, -3, -2,
            -2, 0, 0, 0, 0, 0, 1, 2, 3, 1, 4, 9, 8, 4, 4, 8, 12, 13, 12, 14,
            16, 17, 16, 14, 15, 16, 16, 15, 15, 16, 14, 9, 12, 14, 13, 13, 14, 14, 12, 9,
            9, 10, 8, 7, 5, 2, 1, 2, 3, 3, 2, 0, 0, 0, -1, -2, -2, 0, 0, -2,
            -4, -3, -1, 0, 0, -1, -3, -2, -1, -2, -1, 0, 0, 0, -2, -3, -4, -5, -8, -8,
            -9, -9, -10, -9, -7, -8, -9, -9, -8, -7, -6, -6, -7, -9, -10, -8, -7, -9, -8, -8,
            -8, -6, -6, -6, -5, -6, -5, -4, -3, -2, -1, -1, 0, 0, 0, 0, 0, 0, 0, 2,
            1, 0, 0, 2, 2, 1, 1, 0, 1, 1, 2, 4, 2, 1, 0, 0, 1, 0, 0, -1,
            0, 0, 0, 0, 0, 0, -1, -1, -2, -2, -4, -5, -6, -6, -3, -3, -4, -5, -4, -4,
            -5, -5, -3, -2, -1, 0, 1, 1, 0, 0, 1, 1, 0, 0, 0, 0, -1, -3, -2, -2,
            -2, -2, -3, -2, -1, 0, 0, 0, 0, 0, 0, -1, 0, 0, 1, 2, 2, 2, 2, 3,
            2, 2, 0, 0, -1, 0, 4, 3, 2, 4, 4, 4, 3, 4, 6, 7, 8, 10, 10, 10,
            9, 10, 12, 12, 9, 8, 7, 8, 8, 8, 7, 7, 6, 3, 4, 4, 2, 2, 3, 1,
            0, 0, 0, -1, -2, -3, -1, 0, -1, -3, -4, -4, -4, -4, -4, -5, -4, -4, -5, -6,
            -7, -5, -4, -4, -7, -8, -7, -6, -5, -3, -3, -5, -5, -3, -3, -6, -8, -6, -3, -5,
            -6, -6, -6, -6, -6, -6, -8, -10, -8, -5, -5, -5, -5, -5, -6, -6, -7, -7, -6, -5,
            -6, -4, -3, -4, -7, -7, -3, 0, 0, -2, -1, 0, 1, 1, 0, 1, 2, 2, 1, 3,
            5, 7, 4, 1, 2, 5, 7, 6, 5, 5, 4, 3, 3, 3, 4, 4, 3, 4, 4, 4,
            3, 4, 5, 5, 6, 6, 6, 6, 7, 6, 6, 7, 6, 6, 4, 4, 4, 4, 4, 5,
            5, 3, 2, 2, 1, 0, 1, 1, 1, 0, 0, 0, 0, -1, -2, -2, -3, -5, -7, -7,
            -5, -5, -6, -6, -5, -4, -4, -4, -2, -2, -3, -3, -1, -2, -3, -3, -1, 0, 0, 0,
            0, 0, 0, 0, 0, 0, 1, 0, 0, -1, 0, -1, -2, -3, -2, -2, -2, -4, -3, -4,
            -4, -3, -4, -5, -4, -3, -4, -4, -2, -1, 0, -1, -1, 0, 0, 0, 0, 0, 0, 0,
            0, 1, 2, 2, 2, 2, 2, 3, 5, 5, 6, 5, 5, 5, 6, 5, 4, 4, 4, 3,
            1, 0, 2, 1, 1, 1, 1, 0, 0, -1, 0, 0, -1, -1, -1, -2, -2, -1, -1, -2,
            -2, -3, -3, -3, -3, -4, -4, -4, -3, -3, -3, -4, -5, -5, -3, -2, -3, -2, -2, -2,
            -3, -2, -1, -2, -3, -1, -1, -1, -1, -1, -2, -3, -1, -1, 0, 0, 0, 0, 0, 0,
            1, 1, 1, 1, 1, 1, 1, 1, 2, 2, 1, 1, 1, 1, 0, 0, 0, -1, 0, 0,
            1, 0, 0, 0, 1, 2, 2, 2, 2, 1, 2, 3, 4, 4, 4, 3, 3, 4, 6, 5,
            5, 6, 6, 4, 5, 4, 5, 5, 5, 4, 3, 4, 4, 4, 3, 3, 3, 2, 0, 0,
            0, 0, 0, -1, -2, -2, -3, -3, -5, -5, -5, -5, -4, -5, -5, -5, -5, -5, -5, -5,
            -4, -3, -3, -2, -2, -3, -4, -3, -3, -4, -4, -3, -3, -2, -3, -3, -2, -3, -3, -3,
            -3, -1, 0, -1, -1, 0, -1, -1, -1, 0, 0, 0, 0, -1, 0, 0, 0, -1, -1, 0,
            0, 0, 0, 0, 0, 1, 2, 2, 3, 3, 2, 2, 1, 1, 1, 0, 1, 2, 2, 1,
            1, 2, 3, 2, 1, 2, 2, 2, 2, 3, 4, 3, 3, 3, 2, 3, 4, 5, 4, 3,
            3, 2, 1, 1, 0, 0, 0, 0, 0, 0, 1, 1, 0, 0, 0, -1, -1, -2, -2, -1,
            -1, -2, -3, -4, -3, -2, -3, -3, -3, -2, -2, -3, -2, -2, -2, -2, 0, 0, 0, 0,
            0, 0, 0, 0, 0, 1, 1, 1, 1, 1, 1, 1, 0, 0, 1, 1, 2, 2, 1, 1,
            2, 2, 2, 3, 3, 2, 2, 3, 2, 1, 1, 1, 1, 1, 1, 1, 2, 2, 2, 1,
            1, 1, 1, 0, 0, 1, 1, 1, 0, 0, -1, -1, -1, -1, -1, -1, -2, -3, -3, -3,
            -4, -4, -4, -4, -3, -2, -2, -3, -3, -3, -2, -2, -2, -3, -2, -2, -1, -1, -1, -1,
            -1, -1, -1, -2, -2, -2, -1, -1, -1, -1, -1, -1, 0, -1, -2, -2, -2, -1, 0, -1,
            -1, -1, -1, -2, -2, -2, -2, -1, -1, -1, -1, -1, 0, 0, 0, 0, 0, 0, 1, 2,
            2, 2, 1, 1, 1, 1, 1, 1, 1, 2, 3, 3, 3, 2, 2, 2, 2, 2, 3, 2,
            2, 2, 2, 2, 1, 1, 2, 2, 1, 1, 1, 1, 0, 0, 0, 0, 0, 1, 0, 0,
            0, 0, 0, 0, 0, 1, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0,
            0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0,
            -1, -1, -1, -1, -2, -1, -1, -1, -1, -2, -1, -1, -1, -1, -1, -1, -2, -2, -1, -1,
            -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, 0, 0, 0, 0, 0, 0, 0,
            0, 0, -1, -1, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0,
            0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0,
            0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 1, 0, 0, 0,
            0, 1, 1, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0,
            0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0,
            0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0,
            0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0,
            0, 0, 0, 0, 0, -2, -3, 0, 5, 8, 5, 0,
        };
    }

    private static byte[] wave164() {
        return new byte[] {
            2, 0, 1, 5, 2, -1, 1, 5, 7, 2, -11, -17, -7, 9, 19, 15, 9, 18, 20, -3,
            -22, -21, -16, -18, -19, -14, -3, -2, -18, -31, -28, -17, -5, 0, 2, -3, -18, -14, 10, 6,
            -22, -29, -19, -18, -20, -22, -25, -26, -27, -16, 0, -3, -21, -23, -17, -19, -20, -20, -13, 0,
            2, -4, -5, -10, -21, -23, -19, -22, -23, -16, -13, -13, -10, -9, -13, -19, -22, -25, -24, -24,
            -24, -22, -16, -3, 5, -8, -24, -13, 6, 10, 6, -4, -13, -9, -2, 2, 6, -1, -6, 12,
            27, 20, 19, 27, 22, 14, 13, 10, 0, -6, 3, 24, 31, 24, 21, 23, 24, 17, 4, 2,
            11, 21, 24, 22, 22, 24, 13, 4, 14, 26, 28, 29, 17, -5, -9, -1, 5, 19, 29, 24,
            22, 23, 19, 22, 27, 24, 24, 26, 23, 23, 21, 16, 17, 23, 25, 25, 25, 25, 26, 25,
            24, 24, 20, 16, 17, 19, 22, 27, 23, 8, 3, 11, 10, 3, 13, 21, 13, 10, 10, -8,
            -19, -5, 7, 5, 5, 5, 0, 0, 1, 2, 4, 8, 9, 4, 5, 13, 16, 10, 2, -2,
            -2, 7, 22, 27, 20, 14, 18, 21, 13, 3, 0, 2, 8, 13, 12, 13, 15, 8, -2, -6,
            -6, -2, 4, 4, 1, 3, 3, 0, 5, 12, 9, 4, 2, -4, -9, -5, 1, 2, 0, -3,
            -2, 1, 0, -8, -15, -20, -16, -1, 15, 26, 22, 0, -16, -10, -5, -13, -13, -4, 0, 0,
            -5, -13, -17, -14, -8, -2, 2, 10, 17, 16, 6, -3, -12, -17, -10, -1, -1, -5, -11, -18,
            -23, -26, -27, -26, -24, -20, -13, -10, -11, -14, -16, -21, -26, -28, -27, -27, -24, -20, -19, -18,
            -14, -11, -17, -24, -25, -22, -19, -20, -24, -26, -26, -26, -25, -26, -27, -26, -25, -25, -25, -26,
            -26, -26, -26, -26, -25, -26, -26, -25, -25, -24, -25, -28, -25, -19, -20, -25, -27, -27, -25, -19,
            -18, -20, -20, -22, -24, -24, -24, -26, -24, -21, -19, -18, -20, -22, -19, -12, -10, -10, -6, -2,
            -2, 0, -1, -10, -13, -2, 4, 1, 0, -3, -9, -9, 0, 8, 10, 6, 9, 18, 21, 16,
            12, 12, 15, 18, 19, 21, 24, 24, 22, 24, 27, 28, 27, 27, 27, 27, 27, 27, 27, 27,
            27, 26, 27, 27, 26, 26, 26, 25, 25, 27, 27, 26, 26, 25, 24, 25, 25, 25, 24, 25,
            25, 24, 25, 24, 24, 24, 25, 22, 21, 24, 26, 25, 25, 25, 25, 26, 26, 25, 25, 26,
            27, 27, 26, 25, 26, 26, 26, 25, 26, 27, 27, 28, 28, 24, 22, 24, 20, 12, 8, 8,
            10, 15, 17, 15, 12, 12, 11, 11, 14, 18, 15, 6, 0, -2, 0, 7, 9, 1, -3, -1,
            2, 3, 3, 6, 8, 5, -4, -14, -21, -22, -19, -18, -17, -13, -9, -10, -13, -9, -6, -12,
            -22, -25, -17, -5, -6, -12, -10, -9, -13, -13, -8, -7, -8, -11, -17, -17, -13, -17, -22, -19,
            -16, -15, -12, -14, -19, -20, -17, -18, -21, -22, -19, -20, -25, -28, -26, -19, -14, -15, -19, -18,
            -16, -20, -25, -26, -26, -27, -26, -24, -23, -23, -23, -23, -23, -23, -24, -24, -23, -22, -22, -23,
            -23, -23, -24, -25, -24, -23, -23, -23, -24, -26, -27, -26, -25, -24, -22, -21, -22, -24, -25, -24,
            -24, -26, -26, -22, -19, -20, -25, -24, -23, -26, -25, -19, -18, -21, -19, -13, -9, -12, -21, -22,
            -13, -10, -9, -6, -8, -12, -7, -2, -4, -6, -4, -1, 1, 3, 6, 6, 5, 6, 5, 0,
            2, 9, 10, 6, 5, 8, 10, 13, 12, 9, 7, 10, 16, 14, 9, 9, 13, 19, 23, 23,
            20, 18, 17, 19, 22, 24, 23, 24, 27, 27, 26, 27, 26, 22, 21, 25, 27, 26, 26, 26,
            26, 27, 26, 23, 23, 24, 24, 23, 23, 23, 23, 24, 24, 25, 24, 21, 22, 22, 22, 21,
            20, 20, 22, 24, 25, 26, 25, 23, 22, 23, 24, 24, 22, 22, 24, 24, 24, 27, 27, 25,
            24, 23, 22, 23, 24, 26, 26, 24, 24, 25, 22, 18, 18, 19, 19, 20, 18, 9, 2, 4,
            8, 8, 4, 4, 7, 11, 10, 3, -5, -9, -9, -10, -14, -16, -15, -15, -16, -14, -15, -15,
            -16, -18, -18, -18, -22, -26, -24, -19, -14, -10, -10, -13, -15, -19, -24, -27, -26, -24, -24, -25,
            -25, -23, -24, -27, -25, -23, -23, -22, -23, -25, -24, -22, -22, -22, -22, -21, -21, -24, -27, -27,
            -25, -23, -22, -23, -25, -25, -25, -26, -25, -26, -26, -24, -22, -23, -22, -20, -20, -20, -21, -21,
            -23, -23, -21, -20, -19, -20, -20, -19, -18, -18, -21, -23, -24, -23, -21, -19, -19, -19, -21, -22,
            -20, -20, -20, -18, -15, -16, -18, -21, -21, -21, -21, -21, -21, -21, -20, -16, -11, -10, -9, -11,
            -12, -9, -6, -6, -7, -8, -8, -5, -4, -7, -8, -5, 0, 2, 3, 2, 0, -1, 0, 5,
            6, 6, 8, 8, 6, 2, 1, 3, 7, 9, 11, 13, 14, 14, 13, 12, 13, 16, 18, 21,
            24, 24, 24, 24, 23, 20, 20, 21, 23, 24, 25, 25, 25, 25, 23, 20, 18, 20, 23, 26,
            27, 26, 23, 22, 22, 23, 25, 27, 27, 26, 24, 24, 24, 24, 25, 25, 23, 21, 22, 25,
            26, 26, 25, 24, 23, 21, 19, 21, 23, 24, 23, 22, 22, 23, 24, 23, 21, 20, 21, 24,
            26, 26, 25, 24, 22, 22, 22, 23, 23, 24, 23, 23, 23, 22, 20, 20, 20, 20, 21, 22,
            24, 24, 22, 21, 19, 19, 20, 20, 20, 19, 19, 20, 20, 17, 13, 12, 14, 15, 15, 12,
            6, 0, -1, -1, -2, -2, 0, 0, 0, 0, 0, 0, 0, -5, -11, -16, -18, -19, -18, -16,
            -15, -13, -13, -15, -17, -19, -20, -23, -26, -27, -26, -25, -26, -27, -26, -22, -19, -21, -25, -27,
            -26, -24, -22, -24, -26, -27, -26, -26, -27, -27, -27, -26, -26, -26, -26, -25, -25, -24, -24, -25,
            -27, -27, -27, -25, -24, -24, -23, -23, -23, -22, -20, -20, -20, -19, -17, -16, -16, -15, -14, -13,
            -14, -16, -19, -20, -18, -13, -11, -14, -19, -23, -23, -20, -16, -16, -18, -19, -18, -13, -9, -7,
            -9, -9, -8, -8, -8, -6, -5, -7, -8, -8, -8, -7, -6, -6, -7, -9, -9, -7, -5, -2,
            -1, -1, -2, -5, -9, -9, -5, -2, -1, 1, 2, 2, 1, 0, -1, 0, 4, 6, 6, 6,
            4, 1, 0, 1, 2, 4, 6, 5, 5, 8, 9, 6, 3, 3, 5, 5, 6, 6, 7, 8,
            10, 11, 12, 14, 16, 16, 14, 14, 16, 21, 26, 28, 27, 23, 19, 16, 17, 19, 21, 21,
            21, 20, 21, 22, 22, 21, 21, 20, 19, 18, 18, 17, 18, 19, 19, 21, 21, 19, 19, 18,
            16, 16, 18, 21, 23, 22, 21, 21, 22, 22, 21, 18, 16, 18, 21, 22, 22, 22, 22, 23,
            22, 20, 19, 19, 17, 16, 19, 21, 21, 21, 21, 20, 18, 13, 8, 5, 5, 7, 10, 11,
            10, 10, 11, 10, 9, 7, 5, 3, 0, -2, -4, -3, -1, 0, 1, 3, 6, 6, 5, 5,
            5, 5, 4, 6, 8, 8, 7, 8, 10, 12, 10, 8, 8, 10, 11, 9, 7, 5, 3, 1,
            0, 1, 1, 0, -3, -6, -7, -8, -10, -11, -12, -13, -14, -13, -12, -11, -11, -12, -12, -13,
            -15, -13, -9, -8, -10, -14, -16, -14, -12, -13, -17, -19, -19, -15, -11, -9, -8, -8, -10, -11,
            -12, -14, -16, -18, -19, -19, -19, -20, -20, -21, -24, -24, -24, -25, -24, -23, -23, -23, -22, -21,
            -22, -23, -23, -22, -22, -21, -19, -18, -19, -20, -21, -21, -20, -19, -19, -20, -18, -16, -16, -13,
            -10, -12, -15, -15, -16, -16, -13, -10, -10, -10, -10, -9, -9, -11, -13, -14, -15, -17, -16, -13,
            -10, -7, -7, -8, -8, -10, -11, -11, -11, -12, -10, -8, -5, -3, -2, -2, -3, -4, -4, -5,
            -3, 0, 2, 4, 5, 6, 6, 8, 11, 13, 13, 12, 11, 11, 11, 12, 14, 16, 17, 16,
            14, 13, 13, 16, 19, 21, 22, 23, 23, 19, 15, 14, 17, 18, 17, 16, 15, 13, 13, 14,
            13, 11, 10, 10, 9, 6, 5, 6, 7, 8, 10, 8, 5, 3, 2, 2, 2, 2, 3, 4,
            5, 5, 5, 3, 2, 1, 1, 2, 4, 5, 5, 3, 1, 0, 0, -1, -1, 0, 1, 2,
            3, 5, 5, 4, 2, 2, 3, 6, 8, 10, 8, 6, 6, 8, 9, 10, 10, 10, 8, 7,
            9, 11, 13, 15, 16, 16, 17, 17, 16, 15, 16, 17, 18, 21, 21, 19, 19, 21, 24, 22,
            21, 20, 18, 16, 14, 12, 11, 13, 16, 16, 16, 15, 14, 14, 14, 13, 12, 11, 10, 8,
            6, 8, 10, 10, 9, 7, 5, 2, 0, 2, 2, 3, 5, 7, 8, 6, 5, 2, 0, -1,
            -3, -7, -8, -7, -7, -7, -5, -4, -3, -3, -2, -2, -2, -3, -6, -10, -11, -10, -6, -4,
            -2, -2, -3, -3, -2, -4, -6, -7, -7, -9, -10, -10, -8, -9, -11, -14, -15, -14, -12, -12,
            -13, -12, -11, -10, -10, -10, -10, -8, -6, -5, -6, -8, -11, -12, -11, -9, -8, -10, -11, -12,
            -15, -17, -17, -16, -14, -14, -15, -16, -17, -18, -18, -18, -19, -19, -17, -16, -18, -21, -23, -22,
            -23, -24, -23, -21, -19, -18, -18, -19, -19, -19, -18, -20, -22, -22, -20, -20, -21, -20, -19, -19,
            -19, -19, -22, -23, -22, -20, -19, -17, -16, -16, -16, -15, -13, -13, -13, -12, -10, -11, -12, -10,
            -8, -6, -5, -5, -5, -5, -4, 0, 2, 2, 1, 0, -1, -2, 0, 0, 2, 3, 3, 1,
            1, 4, 6, 7, 7, 8, 9, 8, 8, 7, 7, 8, 11, 13, 13, 13, 14, 15, 15, 15,
            16, 17, 17, 16, 16, 16, 16, 17, 18, 19, 19, 18, 16, 14, 14, 14, 16, 17, 19, 19,
            18, 17, 17, 17, 18, 19, 20, 20, 19, 19, 19, 19, 19, 20, 19, 17, 16, 17, 17, 15,
            14, 14, 14, 15, 14, 13, 13, 13, 13, 14, 15, 17, 19, 20, 19, 18, 19, 20, 20, 18,
            16, 14, 14, 13, 13, 13, 13, 15, 17, 17, 17, 17, 16, 13, 12, 13, 15, 15, 13, 11,
            10, 10, 11, 12, 13, 15, 16, 14, 11, 9, 10, 10, 11, 12, 12, 11, 10, 10, 9, 9,
            9, 8, 7, 6, 5, 6, 6, 7, 9, 9, 7, 5, 3, 3, 2, 2, 3, 3, 3, 2,
            2, 1, 0, -1, -2, -2, -3, -4, -6, -7, -7, -6, -3, -2, -4, -5, -5, -6, -9, -12,
            -11, -9, -7, -5, -6, -6, -8, -10, -13, -13, -13, -13, -14, -15, -15, -16, -18, -19, -20, -20,
            -21, -22, -22, -21, -21, -21, -23, -25, -27, -26, -26, -27, -27, -27, -26, -24, -22, -23, -25, -27,
            -27, -27, -27, -27, -26, -24, -23, -22, -22, -24, -25, -25, -24, -24, -24, -24, -23, -22, -22, -23,
            -22, -21, -21, -21, -21, -20, -19, -18, -18, -17, -17, -17, -16, -16, -18, -19, -20, -19, -18, -20,
            -22, -21, -19, -16, -14, -13, -13, -13, -13, -14, -13, -13, -12, -11, -9, -7, -5, -5, -5, -4,
            -2, -2, -2, -2, -2, -2, -2, -1, 0, 3, 6, 9, 8, 8, 7, 6, 6, 6, 7, 9,
            12, 11, 10, 10, 10, 11, 12, 13, 13, 14, 14, 14, 14, 15, 16, 16, 16, 16, 17, 16,
            14, 13, 14, 16, 19, 19, 18, 19, 23, 26, 26, 24, 21, 19, 19, 21, 22, 22, 24, 26,
            27, 27, 25, 22, 21, 21, 23, 25, 27, 27, 25, 24, 25, 26, 26, 25, 26, 26, 25, 23,
            21, 21, 20, 20, 20, 21, 21, 21, 21, 21, 19, 19, 19, 20, 19, 20, 20, 20, 20, 20,
            19, 18, 17, 16, 16, 17, 17, 16, 16, 15, 15, 15, 15, 14, 13, 12, 10, 9, 7, 5,
            5, 4, 3, 3, 3, 3, 3, 4, 5, 5, 3, 2, 1, 1, 0, -1, -2, -1, -1, -2,
            -2, -2, -2, -2, -1, 0, 0, 1, 0, -1, -1, 0, 0, -2, -5, -6, -6, -6, -7, -7,
            -7, -7, -8, -8, -8, -8, -9, -9, -8, -8, -8, -8, -10, -12, -12, -12, -11, -10, -10, -10,
            -13, -15, -16, -15, -15, -15, -15, -15, -16, -16, -16, -15, -16, -16, -17, -18, -18, -17, -16, -17,
            -17, -17, -18, -19, -20, -20, -19, -18, -18, -19, -21, -21, -20, -18, -18, -18, -19, -20, -20, -20,
            -20, -19, -19, -20, -19, -18, -18, -19, -20, -20, -19, -17, -16, -18, -20, -21, -20, -18, -17, -18,
            -19, -19, -19, -20, -21, -21, -21, -21, -19, -16, -16, -16, -15, -15, -15, -14, -13, -12, -12, -12,
            -12, -11, -9, -7, -6, -6, -7, -7, -6, -6, -5, -5, -6, -5, -5, -4, -2, 0, 1, 1,
            2, 1, 1, 0, 1, 0, 0, 0, 0, 0, 2, 3, 3, 4, 6, 7, 8, 9, 8, 6,
            5, 6, 6, 7, 7, 9, 11, 12, 14, 16, 17, 19, 20, 21, 21, 22, 23, 24, 24, 24,
            23, 24, 24, 24, 23, 22, 21, 21, 21, 21, 21, 20, 21, 21, 20, 20, 19, 20, 21, 21,
            19, 18, 19, 19, 19, 20, 20, 19, 18, 17, 16, 16, 17, 17, 19, 19, 18, 17, 18, 17,
            16, 14, 15, 15, 16, 16, 16, 15, 13, 12, 13, 14, 14, 13, 11, 9, 8, 8, 8, 7,
            6, 8, 11, 13, 13, 12, 10, 11, 12, 12, 11, 11, 10, 9, 9, 9, 9, 8, 8, 8,
            7, 6, 8, 9, 10, 10, 11, 11, 10, 8, 7, 6, 5, 4, 2, 0, 0, 0, 2, 1,
            0, 0, -1, -2, -2, -2, -3, -5, -4, -4, -4, -4, -5, -5, -6, -8, -8, -9, -9, -10,
            -11, -11, -10, -10, -11, -11, -10, -10, -10, -10, -10, -11, -11, -11, -10, -10, -10, -12, -14, -14,
            -13, -11, -10, -11, -13, -13, -13, -14, -14, -13, -13, -12, -12, -13, -12, -12, -13, -12, -11, -10,
            -10, -11, -13, -13, -13, -13, -14, -15, -15, -14, -14, -13, -14, -16, -16, -15, -14, -14, -13, -13,
            -14, -15, -16, -16, -18, -19, -19, -17, -16, -17, -17, -17, -18, -18, -18, -17, -17, -18, -18, -18,
            -18, -19, -20, -20, -19, -21, -21, -21, -20, -19, -18, -17, -18, -18, -17, -15, -14, -15, -15, -15,
            -15, -14, -14, -14, -14, -11, -10, -10, -10, -10, -10, -10, -10, -10, -9, -8, -7, -7, -7, -5,
            -2, 0, 0, -1, -2, -2, -2, -2, -1, 1, 3, 4, 4, 4, 5, 5, 6, 8, 8, 9,
            10, 11, 12, 11, 12, 15, 16, 15, 15, 15, 16, 16, 17, 18, 19, 18, 18, 19, 19, 20,
            21, 23, 24, 24, 23, 23, 24, 25, 25, 23, 21, 21, 22, 21, 21, 21, 21, 22, 22, 21,
            21, 22, 23, 23, 22, 22, 21, 20, 20, 19, 19, 19, 19, 18, 17, 17, 18, 19, 20, 20,
            19, 19, 19, 20, 21, 21, 19, 17, 18, 19, 18, 18, 19, 18, 18, 18, 17, 16, 15, 14,
            13, 14, 14, 14, 14, 13, 12, 11, 11, 10, 9, 10, 10, 11, 10, 8, 6, 6, 8, 8,
            8, 9, 10, 11, 10, 9, 8, 7, 7, 7, 7, 8, 8, 8, 7, 6, 6, 7, 7, 6,
            5, 3, 2, 0, 0, 0, 0, 0, -2, -5, -6, -7, -7, -8, -8, -9, -9, -10, -10, -10,
            -11, -13, -14, -16, -17, -17, -17, -19, -20, -20, -20, -21, -21, -20, -19, -19, -18, -18, -19, -20,
            -21, -21, -20, -19, -17, -18, -19, -20, -21, -21, -21, -21, -20, -19, -19, -19, -19, -20, -20, -19,
            -19, -19, -19, -19, -20, -19, -19, -19, -19, -19, -19, -19, -19, -19, -21, -22, -22, -21, -21, -20,
            -19, -18, -19, -20, -21, -21, -21, -21, -20, -19, -19, -19, -18, -19, -20, -21, -22, -21, -19, -19,
            -19, -19, -19, -19, -19, -18, -18, -17, -16, -14, -14, -15, -16, -15, -13, -11, -12, -11, -9, -8,
            -7, -7, -6, -5, -4, -4, -4, -2, -2, -2, -2, 0, 1, 2, 2, 2, 2, 2, 2, 2,
            2, 2, 3, 5, 7, 8, 7, 6, 7, 8, 9, 8, 8, 8, 8, 9, 11, 13, 13, 14,
            14, 13, 13, 14, 15, 14, 15, 16, 17, 16, 16, 16, 16, 16, 17, 17, 16, 16, 16, 17,
            19, 19, 19, 20, 21, 20, 20, 21, 23, 24, 24, 23, 22, 22, 22, 23, 24, 25, 24, 24,
            23, 22, 21, 21, 22, 23, 22, 22, 23, 24, 23, 21, 21, 22, 22, 22, 23, 23, 23, 23,
            23, 22, 21, 20, 19, 19, 19, 18, 17, 16, 16, 18, 20, 20, 19, 18, 16, 16, 14, 13,
            12, 11, 10, 10, 9, 8, 7, 6, 5, 6, 6, 7, 7, 7, 7, 7, 6, 5, 4, 5,
            7, 7, 5, 4, 4, 3, 1, 0, 1, 1, 0, -2, -3, -3, -4, -5, -5, -3, -2, -3,
            -5, -7, -8, -8, -8, -9, -10, -12, -12, -12, -13, -15, -15, -14, -14, -14, -14, -16, -17, -18,
            -17, -17, -17, -16, -17, -18, -19, -19, -19, -19, -20, -19, -18, -17, -17, -19, -19, -18, -19, -18,
            -16, -14, -14, -15, -16, -17, -18, -19, -19, -20, -19, -18, -17, -16, -15, -16, -16, -16, -16, -16,
            -16, -17, -18, -17, -17, -17, -18, -18, -18, -18, -16, -14, -14, -15, -13, -13, -13, -13, -12, -12,
            -12, -12, -10, -8, -8, -8, -10, -10, -9, -8, -8, -8, -8, -9, -9, -8, -6, -4, -4, -4,
            -5, -5, -5, -6, -7, -7, -6, -5, -4, -4, -5, -7, -7, -6, -6, -7, -7, -6, -6, -6,
            -6, -5, -4, -4, -4, -2, -2, -2, -3, -3, -3, -3, -2, -1, -1, 0, 0, -1, 0, 1,
            2, 2, 2, 3, 5, 7, 7, 7, 7, 8, 10, 10, 9, 10, 11, 12, 11, 12, 12, 11,
            11, 13, 14, 14, 13, 12, 11, 10, 9, 10, 12, 12, 13, 15, 17, 18, 18, 16, 16, 16,
            16, 16, 17, 19, 19, 18, 18, 18, 20, 21, 20, 19, 19, 17, 16, 16, 17, 16, 16, 19,
            20, 20, 18, 16, 14, 13, 13, 14, 13, 13, 14, 15, 14, 12, 11, 12, 13, 14, 13, 11,
            11, 10, 10, 11, 12, 11, 9, 8, 7, 6, 5, 5, 6, 7, 8, 9, 8, 7, 6, 4,
            3, 3, 4, 5, 5, 5, 4, 4, 3, 1, 1, 2, 3, 3, 1, 0, -2, -3, -2, -2,
            -2, -2, -1, -1, -2, -3, -4, -5, -6, -5, -4, -2, -2, -3, -3, -5, -5, -4, -3, -3,
            -4, -5, -7, -6, -5, -2, -2, -1, -1, -2, -3, -4, -4, -5, -5, -5, -5, -6, -6, -6,
            -6, -7, -8, -7, -7, -7, -8, -8, -10, -11, -11, -10, -10, -11, -12, -11, -10, -11, -12, -13,
            -12, -11, -11, -11, -12, -13, -13, -13, -12, -13, -13, -14, -14, -15, -15, -14, -13, -13, -14, -14,
            -13, -11, -10, -11, -11, -10, -9, -9, -9, -8, -8, -8, -7, -8, -8, -8, -8, -9, -9, -8,
            -6, -4, -2, -2, -3, -3, -2, -3, -4, -5, -4, -4, -4, -4, -3, -3, -3, -3, -2, -2,
            -2, -2, -3, -2, -2, -2, -2, 0, 1, 1, 0, 0, 0, 0, -1, -2, -2, -1, -1, -1,
            0, -1, -2, -4, -3, -3, -4, -4, -4, -5, -5, -4, -4, -4, -4, -5, -5, -4, -5, -5,
            -5, -5, -5, -3, -2, -2, -3, -4, -4, -4, -5, -5, -5, -4, -3, -2, -1, -2, -2, -2,
            -1, 0, 0, 0, 0, -1, -1, 0, 0, 2, 3, 4, 4, 5, 6, 6, 6, 5, 5, 5,
            7, 8, 10, 10, 9, 9, 9, 9, 10, 10, 10, 8, 9, 11, 12, 11, 10, 10, 10, 10,
            10, 11, 10, 10, 10, 10, 9, 10, 9, 8, 8, 8, 9, 10, 10, 8, 7, 7, 8, 9,
            8, 8, 8, 8, 8, 8, 9, 9, 9, 8, 8, 6, 6, 6, 6, 8, 9, 9, 8, 8,
            9, 9, 10, 11, 10, 10, 10, 10, 9, 9, 9, 8, 8, 10, 11, 10, 8, 7, 8, 9,
            10, 10, 10, 10, 10, 10, 12, 12, 12, 11, 10, 9, 8, 8, 7, 5, 4, 3, 4, 5,
            6, 6, 5, 5, 4, 3, 2, 2, 1, 0, 0, -1, 0, 0, 0, 0, 0, 0, 0, 0,
            0, 0, 0, -1, -2, -1, -1, -1, -1, -1, -2, -3, -4, -4, -3, -5, -6, -7, -7, -7,
            -8, -8, -8, -8, -9, -10, -12, -12, -11, -10, -10, -10, -11, -12, -12, -11, -11, -11, -12, -11,
            -11, -13, -15, -15, -14, -13, -12, -13, -13, -13, -13, -13, -12, -12, -12, -11, -10, -10, -12, -13,
            -13, -13, -13, -12, -11, -10, -10, -10, -10, -10, -10, -9, -7, -7, -7, -7, -8, -9, -10, -10,
            -10, -8, -8, -9, -10, -10, -10, -9, -8, -8, -8, -7, -7, -8, -8, -8, -8, -7, -6, -5,
            -6, -6, -5, -5, -5, -6, -5, -4, -3, -3, -2, -2, -2, -2, -3, -3, -2, -2, -2, -2,
            -2, -1, -1, 0, 0, 0, 0, 0, 0, 0, 0, -1, -2, -2, -1, 0, 0, 1, 2, 2,
            3, 3, 2, 2, 2, 2, 2, 3, 3, 3, 3, 2, 1, 1, 2, 4, 6, 7, 7, 7,
            7, 8, 8, 7, 6, 6, 8, 8, 8, 9, 9, 9, 10, 10, 9, 10, 11, 11, 12, 11,
            11, 12, 13, 13, 13, 14, 13, 12, 11, 11, 11, 12, 11, 11, 11, 11, 11, 12, 13, 12,
            12, 12, 13, 13, 13, 13, 14, 14, 13, 12, 12, 11, 11, 12, 12, 12, 11, 11, 11, 11,
            11, 10, 10, 9, 9, 9, 10, 11, 10, 9, 8, 8, 7, 6, 5, 4, 2, 2, 2, 1,
            1, 1, 1, 1, 2, 2, 2, 1, 0, 0, 1, 2, 2, 2, 1, 0, 0, 0, 1, 1,
            1, 2, 3, 3, 3, 2, 1, 0, 0, 1, 2, 2, 0, -1, -3, -4, -4, -4, -3, -2,
            -2, -1, -1, -1, -2, -2, -3, -3, -2, -3, -4, -4, -4, -4, -4, -4, -4, -4, -4, -5,
            -5, -6, -6, -6, -7, -6, -6, -6, -5, -5, -5, -6, -6, -6, -7, -7, -7, -6, -5, -5,
            -6, -7, -8, -8, -9, -9, -9, -8, -8, -7, -7, -8, -8, -7, -7, -7, -7, -7, -6, -5,
            -7, -8, -8, -7, -6, -6, -8, -9, -10, -10, -11, -10, -10, -8, -8, -8, -8, -8, -9, -10,
            -12, -12, -11, -10, -10, -9, -8, -9, -9, -8, -7, -7, -7, -7, -8, -8, -8, -8, -8, -8,
            -8, -7, -5, -5, -5, -6, -7, -7, -6, -5, -4, -3, -4, -5, -4, -2, -1, 0, 0, 0,
            0, -1, -2, -2, -1, -2, -2, 0, 1, 0, 0, 0, 0, 1, 2, 3, 3, 3, 3, 2,
            2, 2, 3, 4, 4, 4, 3, 3, 3, 3, 3, 3, 4, 5, 5, 4, 3, 3, 4, 5,
            5, 4, 5, 5, 5, 6, 7, 8, 7, 7, 7, 7, 7, 6, 6, 7, 8, 10, 10, 9,
            10, 10, 10, 10, 10, 11, 12, 12, 11, 11, 11, 10, 10, 10, 9, 9, 8, 7, 6, 6,
            7, 7, 6, 6, 6, 6, 6, 5, 5, 6, 7, 6, 5, 4, 4, 4, 5, 5, 5, 6,
            6, 5, 4, 3, 4, 4, 3, 3, 2, 2, 3, 4, 3, 3, 3, 4, 5, 5, 5, 4,
            4, 3, 2, 1, 1, 1, 0, 0, -1, -1, 0, 0, 0, 0, -1, -2, -2, -1, -1, -1,
            0, 0, 0, 1, 1, 0, 1, 1, 2, 1, 1, 2, 3, 3, 3, 3, 2, 2, 1, 1,
            1, 0, 0, -1, -2, -2, -2, -2, -2, -1, -1, -1, -2, -4, -5, -5, -5, -5, -5, -5,
            -6, -6, -6, -6, -7, -7, -6, -6, -6, -6, -7, -7, -7, -8, -8, -8, -8, -8, -7, -8,
            -8, -10, -9, -8, -7, -7, -8, -8, -8, -7, -5, -5, -5, -4, -5, -5, -5, -5, -6, -6,
            -7, -8, -8, -8, -7, -7, -7, -6, -6, -7, -8, -8, -8, -8, -8, -8, -9, -8, -8, -7,
            -7, -6, -5, -4, -3, -3, -4, -4, -4, -4, -3, -3, -2, -2, -1, 0, 0, 1, 1, 1,
            2, 2, 2, 0, 1, 2, 1, 1, 2, 3, 4, 3, 2, 1, 0, 0, 0, 0, 0, 0,
            0, 1, 1, 1, 2, 2, 2, 1, 1, 2, 2, 2, 2, 2, 3, 3, 5, 5, 5, 5,
            5, 5, 5, 5, 5, 5, 5, 6, 8, 8, 8, 8, 6, 5, 4, 3, 3, 3, 4, 4,
            3, 2, 3, 2, 1, 1, 1, 1, 0, 0, -1, 0, 0, 0, 0, 0, -2, -2, -3, -3,
            -3, -3, -3, -3, -3, -2, -1, 0, 0, 0, -1, -1, 0, -1, 0, 0, 1, 1, 2, 2,
            2, 1, 1, 2, 4, 5, 4, 3, 2, 2, 2, 3, 4, 4, 4, 3, 2, 1, 0, 0,
            0, 0, 0, 0, 0, 0, -2, -3, -2, 0, 0, 0, 0, 0, 0, -1, 0, 0, 0, 0,
            0, 0, 0, 1, 1, 2, 1, 0, 0, 0, 0, -1, -1, -1, -1, 0, 0, -1, -2, -2,
            -3, -4, -4, -5, -5, -5, -5, -5, -5, -5, -4, -4, -5, -5, -5, -5, -5, -5, -5, -5,
            -4, -4, -5, -4, -3, -2, -2, -2, -1, -1, -1, -1, -1, 0, 0, 0, 0, 0, 1, 1,
            0, 0, 1, 2, 3, 3, 2, 2, 2, 2, 2, 3, 3, 2, 2, 2, 3, 4, 4, 3,
            3, 3, 4, 4, 4, 4, 4, 4, 4, 5, 6, 5, 4, 4, 5, 4, 3, 3, 3, 3,
            3, 4, 3, 3, 3, 2, 2, 2, 2, 3, 3, 3, 2, 2, 2, 2, 1, 1, 2, 2,
            3, 2, 2, 1, 1, 2, 2, 2, 3, 2, 2, 1, 0, 0, 2, 3, 3, 3, 3, 2,
            1, 0, 0, 1, 1, 2, 2, 1, 1, 0, 0, 1, 2, 2, 3, 4, 3, 2, 1, 0,
            0, 0, 0, 1, 2, 2, 2, 1, 1, 0, 0, 1, 0, 0, 0, 0, 0, -2, -2, -2,
            -2, -2, -2, -2, -2, -3, -3, -4, -4, -5, -4, -3, -2, -2, -2, -2, -3, -4, -4, -4,
            -4, -4, -5, -5, -5, -5, -4, -2, -2, -2, -3, -4, -5, -6, -7, -7, -7, -7, -8, -7,
            -7, -7, -8, -8, -8, -9, -9, -8, -8, -8, -9, -9, -9, -9, -9, -8, -8, -8, -8, -8,
            -8, -9, -10, -10, -10, -10, -9, -8, -7, -6, -7, -7, -8, -8, -9, -8, -7, -6, -7, -8,
            -7, -6, -6, -6, -5, -5, -6, -5, -5, -4, -3, -3, -4, -4, -3, -3, -2, -1, -1, -1,
            -1, -1, -2, -2, -3, -3, -4, -3, -2, -1, -1, -1, -2, -2, -2, -1, -1, 0, 0, 0,
            0, 0, -1, 0, 0, 1, 1, 1, 1, 2, 2, 2, 3, 4, 4, 3, 3, 3, 3, 3,
            3, 3, 4, 4, 4, 5, 4, 3, 4, 4, 5, 5, 5, 5, 5, 6, 7, 7, 8, 8,
            9, 10, 11, 10, 10, 10, 10, 10, 11, 12, 13, 13, 14, 15, 16, 16, 16, 15, 14, 15,
            16, 16, 17, 17, 17, 18, 18, 17, 16, 15, 14, 14, 14, 14, 13, 13, 12, 12, 11, 11,
            11, 12, 13, 13, 13, 12, 11, 10, 11, 11, 10, 9, 8, 8, 8, 7, 7, 8, 8, 7,
            7, 7, 7, 6, 6, 6, 7, 7, 6, 6, 5, 4, 4, 4, 3, 2, 2, 3, 3, 2,
            1, 0, 0, 0, 0, 0, 0, 0, 0, -2, -2, -2, -2, -2, -1, 0, 0, 0, 0, -2,
            -3, -4, -3, -3, -2, -2, -2, -2, -3, -3, -3, -4, -5, -7, -7, -6, -6, -6, -7, -8,
            -9, -8, -8, -8, -8, -8, -8, -9, -9, -9, -10, -11, -10, -9, -9, -10, -11, -11, -12, -12,
            -12, -12, -12, -12, -13, -13, -13, -13, -13, -13, -14, -13, -12, -12, -12, -13, -14, -13, -13, -13,
            -14, -13, -13, -12, -12, -12, -13, -13, -13, -13, -12, -12, -11, -11, -11, -11, -12, -12, -11, -11,
            -10, -11, -12, -13, -13, -12, -11, -11, -11, -9, -8, -8, -8, -7, -8, -10, -10, -9, -8, -7,
            -8, -8, -8, -7, -6, -5, -4, -3, -3, -3, -3, -3, -3, -2, -1, -1, -1, -1, -2, -2,
            -1, 0, 0, 0, 0, 0, 0, 1, 1, 0, 1, 1, 1, 1, 1, 1, 1, 1, 3, 3,
            4, 4, 4, 4, 4, 5, 5, 5, 5, 5, 6, 6, 6, 6, 6, 7, 8, 8, 8, 8,
            9, 9, 10, 10, 11, 11, 10, 10, 10, 9, 9, 10, 11, 11, 12, 13, 13, 12, 12, 12,
            12, 12, 12, 13, 13, 13, 13, 14, 13, 13, 13, 13, 13, 13, 14, 14, 14, 14, 14, 13,
            13, 12, 13, 14, 15, 14, 13, 11, 11, 11, 11, 11, 11, 10, 10, 10, 10, 10, 10, 10,
            10, 9, 8, 8, 9, 9, 9, 10, 10, 10, 10, 10, 9, 8, 8, 8, 7, 6, 5, 5,
            5, 6, 6, 6, 5, 5, 5, 5, 5, 5, 4, 3, 2, 2, 2, 2, 2, 2, 2, 3,
            3, 1, 0, 0, 0, 0, 0, 0, -1, 0, 0, 0, -2, -3, -3, -3, -3, -3, -3, -4,
            -5, -5, -6, -5, -5, -5, -5, -4, -3, -3, -3, -3, -4, -6, -6, -5, -5, -5, -5, -6,
            -6, -7, -6, -6, -5, -5, -6, -7, -8, -7, -7, -7, -8, -9, -10, -10, -9, -10, -10, -10,
            -10, -10, -11, -11, -11, -12, -12, -11, -10, -10, -9, -9, -9, -10, -10, -10, -10, -10, -10, -11,
            -11, -10, -10, -10, -10, -11, -11, -11, -10, -9, -8, -9, -10, -10, -11, -12, -12, -12, -13, -13,
            -12, -11, -11, -11, -10, -11, -12, -12, -11, -10, -10, -10, -10, -10, -9, -9, -9, -8, -8, -7,
            -7, -6, -6, -6, -8, -8, -7, -5, -5, -4, -4, -3, -3, -3, -3, -4, -4, -4, -4, -4,
            -4, -2, -1, -1, -2, -2, -2, -1, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0,
            0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 1, 1, 2, 2,
            3, 3, 4, 4, 3, 3, 2, 2, 3, 3, 2, 2, 3, 4, 5, 5, 5, 6, 6, 5,
            5, 6, 5, 5, 5, 6, 7, 8, 8, 8, 8, 8, 9, 10, 9, 8, 9, 10, 11, 11,
            10, 10, 11, 10, 11, 11, 11, 10, 10, 11, 12, 12, 12, 12, 12, 13, 14, 15, 14, 13,
            13, 13, 13, 12, 12, 12, 13, 14, 14, 13, 13, 12, 13, 13, 14, 14, 13, 13, 12, 11,
            11, 10, 10, 10, 10, 9, 9, 8, 8, 8, 8, 6, 5, 5, 5, 5, 5, 5, 5, 5,
            4, 4, 5, 5, 5, 6, 6, 5, 5, 4, 4, 3, 3, 4, 5, 5, 4, 3, 2, 1,
            0, 0, 0, 1, 2, 2, 2, 2, 1, 1, 1, 0, 0, 0, 0, 0, 0, -1, -2, -2,
            -3, -2, -2, -3, -4, -5, -5, -5, -5, -6, -6, -7, -8, -8, -8, -8, -8, -8, -8, -8,
            -8, -7, -7, -7, -7, -8, -8, -8, -8, -8, -8, -8, -10, -10, -10, -10, -11, -11, -11, -11,
            -12, -13, -13, -12, -12, -13, -14, -15, -15, -16, -15, -15, -15, -15, -15, -14, -14, -14, -14, -15,
            -15, -15, -14, -13, -14, -14, -15, -15, -15, -14, -13, -12, -12, -13, -14, -14, -13, -11, -10, -10,
            -11, -12, -12, -12, -13, -13, -13, -13, -12, -12, -12, -12, -12, -11, -10, -10, -10, -11, -12, -12,
            -12, -12, -11, -10, -9, -9, -9, -8, -8, -8, -7, -7, -7, -5, -4, -4, -4, -3, -3, -3,
            -3, -3, -2, -2, -2, -2, -2, -2, 0, 0, 0, 1, 1, 2, 2, 2, 2, 2, 1, 1,
            2, 3, 4, 4, 4, 4, 3, 3, 2, 3, 4, 5, 5, 5, 5, 5, 5, 5, 6, 7,
            7, 8, 8, 8, 9, 9, 9, 9, 10, 10, 10, 10, 10, 10, 10, 10, 10, 10, 11, 11,
            11, 11, 12, 12, 13, 13, 13, 14, 14, 15, 15, 14, 13, 14, 14, 15, 15, 15, 15, 16,
            17, 17, 16, 15, 16, 16, 16, 16, 16, 16, 15, 15, 15, 15, 15, 16, 17, 17, 17, 16,
            16, 17, 16, 15, 15, 15, 14, 14, 14, 13, 13, 13, 13, 13, 11, 10, 10, 10, 10, 10,
            10, 9, 9, 9, 8, 8, 8, 7, 6, 6, 6, 5, 5, 4, 4, 4, 5, 5, 4, 3,
            4, 4, 5, 4, 2, 2, 2, 2, 3, 3, 3, 3, 3, 3, 3, 3, 3, 2, 2, 1,
            1, 1, 0, 0, 0, 0, 0, 0, 0, 0, 0, -1, -2, -2, -3, -3, -3, -3, -3, -4,
            -4, -4, -5, -6, -7, -8, -8, -8, -8, -8, -9, -9, -8, -8, -9, -10, -10, -10, -10, -10,
            -10, -10, -10, -11, -11, -12, -12, -12, -13, -13, -14, -15, -15, -16, -16, -16, -17, -17, -18, -18,
            -18, -19, -19, -19, -19, -19, -19, -19, -19, -19, -18, -17, -16, -17, -17, -17, -16, -15, -15, -14,
            -14, -14, -13, -12, -12, -13, -13, -14, -15, -15, -14, -13, -13, -12, -12, -12, -12, -13, -14, -13,
            -12, -12, -12, -12, -12, -13, -13, -13, -12, -12, -12, -11, -11, -10, -10, -9, -9, -10, -10, -9,
            -8, -8, -8, -9, -9, -8, -8, -8, -6, -5, -5, -5, -5, -4, -4, -2, -1, 0, 0, 0,
            0, 0, 0, 0, 0, 0, 0, 2, 2, 2, 3, 3, 3, 4, 5, 4, 4, 3, 4, 5,
            5, 6, 6, 6, 7, 7, 8, 9, 9, 9, 9, 10, 10, 10, 10, 10, 10, 11, 11, 11,
            12, 12, 12, 12, 12, 12, 13, 14, 15, 15, 15, 14, 14, 14, 13, 13, 13, 13, 12, 13,
            14, 15, 15, 15, 15, 15, 16, 17, 17, 16, 15, 15, 16, 16, 16, 16, 16, 16, 16, 16,
            16, 16, 16, 15, 16, 16, 16, 14, 14, 14, 14, 14, 15, 15, 15, 15, 14, 14, 14, 15,
            15, 15, 14, 13, 13, 13, 13, 13, 13, 13, 12, 11, 11, 11, 10, 10, 10, 9, 9, 8,
            8, 8, 8, 7, 6, 6, 6, 5, 5, 4, 4, 3, 3, 2, 2, 1, 0, 0, 0, 0,
            0, 0, -1, -1, -1, -1, -1, -2, -3, -3, -3, -3, -3, -3, -3, -3, -3, -4, -3, -2,
            -2, -2, -3, -4, -4, -4, -3, -3, -3, -3, -3, -3, -4, -4, -4, -5, -6, -6, -6, -6,
            -6, -8, -8, -9, -9, -9, -9, -8, -8, -8, -9, -9, -10, -10, -10, -10, -10, -11, -12, -13,
            -13, -12, -12, -12, -12, -11, -11, -11, -12, -13, -13, -13, -12, -12, -12, -12, -12, -13, -13, -14,
            -14, -15, -15, -15, -16, -16, -15, -15, -14, -14, -15, -16, -16, -16, -16, -15, -15, -16, -15, -15,
            -14, -14, -14, -14, -13, -13, -14, -14, -14, -14, -14, -14, -14, -14, -13, -13, -12, -11, -11, -11,
            -12, -12, -13, -12, -12, -11, -11, -11, -11, -12, -11, -10, -9, -9, -9, -9, -9, -8, -7, -6,
            -6, -6, -5, -5, -4, -4, -4, -3, -3, -3, -2, -1, 0, 0, -1, -1, -1, -1, -1, 0,
            0, 0, 0, 0, 0, 0, 0, 1, 2, 2, 2, 2, 2, 3, 4, 5, 5, 6, 6, 6,
            7, 8, 8, 8, 9, 10, 10, 9, 9, 10, 12, 12, 12, 12, 12, 13, 13, 13, 14, 14,
            14, 14, 14, 13, 13, 13, 14, 14, 14, 14, 13, 13, 14, 14, 14, 13, 13, 13, 13, 13,
            12, 12, 12, 11, 11, 10, 10, 10, 10, 10, 10, 10, 11, 12, 12, 12, 11, 12, 13, 13,
            13, 13, 12, 10, 10, 10, 11, 11, 11, 11, 11, 11, 11, 11, 10, 10, 9, 8, 8, 8,
            9, 9, 9, 9, 8, 9, 9, 10, 10, 10, 10, 10, 10, 9, 9, 8, 8, 8, 8, 8,
            8, 7, 7, 6, 7, 7, 6, 5, 6, 6, 5, 5, 4, 4, 3, 4, 4, 3, 3, 4,
            3, 3, 3, 3, 2, 2, 2, 2, 2, 1, 1, 1, 0, 0, 0, -1, 0, 0, 1, 1,
        };
    }

    private static byte[] wave165() {
        return new byte[] {
            3, -2, 4, -4, 4, -3, 1, -5, 8, -7, 2, 1, 0, -2, 5, -5, 3, -1, -3, 10,
            -8, 2, 3, -3, 3, -1, 2, -4, 3, -2, 4, -10, 11, -7, -3, 12, -8, 0, 3, 3,
            -5, 1, 3, -1, 1, 0, -1, 1, -5, 5, -3, -1, 5, -5, 2, -6, 10, -9, 13, -15,
            16, -11, 0, 7, -18, 25, -31, 21, -7, -2, 2, 0, 4, -7, 3, 3, -5, 0, 4, -4,
            -3, 9, -7, 0, 2, 0, 0, 1, 1, 0, -3, 4, -4, 4, -7, 12, -8, 1, 2, -4,
            5, -5, 4, -1, -3, -1, 4, -2, -1, 9, -11, 11, -10, 8, -5, 2, 3, -5, -2, 5,
            2, -8, 11, -4, 0, 2, 0, -7, 5, 3, -5, 1, 9, -17, 21, -25, 14, -2, -2, 0,
            9, -10, 9, -5, 1, -6, 8, -6, 7, -2, -5, 8, -4, 2, 1, -7, 15, -17, 16, -10,
            4, 0, -4, 3, -4, 0, 0, 7, -8, 7, -6, 3, -1, 1, 0, 0, 0, -1, -1, 2,
            8, -14, 11, -1, -7, 16, -17, 16, -12, 5, 4, -11, 7, 0, -2, 0, 4, -4, 3, 0,
            -3, 0, 10, -18, 18, -11, 7, 0, -3, 5, -2, -2, 0, 0, -3, 5, -2, 0, 0, -3,
            7, -8, 5, 0, -1, 1, 0, -4, 3, 0, -2, 2, -4, 6, -3, 0, -3, 7, -6, 1,
            1, 5, -11, 12, -14, 15, -5, -3, 3, -6, 2, 6, -4, 1, 3, -5, -1, 0, 3, 1,
            -4, 2, -2, 2, -4, 7, -10, 7, -5, 6, 1, -7, 8, -8, 2, -4, 13, -16, 10, -6,
            7, -2, 0, -4, 5, -4, 2, 1, -3, 3, -1, -1, -1, 1, 3, -7, 6, 1, 1, -4,
            5, -4, 5, -6, 10, -6, 7, -11, 8, -9, 6, -2, 3, -4, 2, 1, -2, 2, -5, 5,
            -8, 5, -2, 2, -1, 1, -2, 1, -1, 2, -1, -2, 3, 1, -2, 3, -5, 5, -5, 3,
            0, 3, -5, 4, 0, -5, 9, -3, 1, 0, -2, 1, -1, 1, 0, 1, -5, 3, 2, -5,
            3, -2, 0, 1, -2, 0, 0, 0, 2, -5, 1, 3, -1, -3, 1, 0, 2, 0, -4, 0,
            1, 2, -4, 4, -2, 2, -2, 0, 3, -3, 1, -1, 2, -4, 9, -7, 2, 0, 4, -2,
            1, -2, 2, -3, 4, 0, 0, -1, -1, 2, -4, 6, -6, 0, 0, -2, 3, -3, 3, -2,
            -1, 4, -2, 0, 1, -1, 0, 1, 0, 0, 0, 0, 2, 0, -2, 4, -4, 1, 0, 1,
            1, 0, -1, -1, 3, -3, 3, 1, -3, 4, -5, 1, 0, 0, -3, 6, -8, 7, -4, 0,
            0, -2, 0, 4, -1, -2, 0, -1, -1, 3, 0, -1, 1, -3, 1, 2, -3, 4, -4, 3,
            -1, 3, -4, 3, 2, -2, -2, 1, 3, -2, -2, 2, 1, -2, 3, -2, 0, 0, 3, -1,
            -1, 0, 0, 1, -4, 5, -2, -2, 3, -1, 0, -1, 1, -2, 0, -1, 1, 0, -1, 1,
            -1, -1, 3, 2, -7, 5, -2, 1, 0, -2, 5, -4, 2, 0, 3, -3, 3, 0, -4, 2,
            0, 2, -4, 2, 0, 0, 0, -2, 7, -6, 5, -3, 0, -1, -1, 5, -4, 0, 1, -1,
            -2, 0, 1, -1, 3, -4, 2, -2, 1, 0, 4, -4, 0, 0, -1, 3, -2, 0, 0, 0,
            0, 0, -3, 2, 2, 0, 0, 1, -1, 2, -3, 1, 0, 3, -2, 0, 0, 0, 4, -4,
            1, 1, -1, 0, -1, 3, -1, -2, -2, 1, 0, 1, 0, -2, 0, 1, -2, 3, -2, 1,
            -2, 0, 2, 1, -6, 2, -1, 2, 0, -1, 0, 0, 1, -3, 4, 0, -2, 1, -3, 7,
            -3, 2, -2, -1, 3, -1, 2, -6, 8, -5, 2, 1, -2, 0, -2, 2, -1, 1, -3, 1,
            -3, 1, 1, -1, 0, 1, -3, 2, -1, 0, 1, -2, 0, 3, -5, 6, -5, 3, 0, 2,
            -2, 4, -2, 0, 0, -2, 6, -3, 1, 1, -2, 0, 0, 2, -3, 2, 0, -1, 4, -7,
            4, -3, 2, -2, 0, -1, 0, 0, -1, 2, 0, 0, -1, -3, 3, 1, -1, 0, 0, -4,
            5, -2, 2, 0, 0, -1, 0, 0, 4, -4, 0, 1, 2, -5, 6, -1, -1, 0, -2, 4,
            -3, 3, -1, 0, -1, 3, 0, -4, 5, -2, -2, 2, 1, 0, -6, 3, -2, 3, -3, 0,
            0, -2, 3, 0, 0, -1, 0, -1, 2, 0, 1, -1, -2, 3, 0, 0, 0, 0, -1, 3,
            -2, 4, -1, -1, -1, 3, -1, 2, -3, 0, -2, 4, -2, 3, -2, 2, -3, -1, 1, 0,
            -2, 0, 0, -1, 0, 0, -1, 1, -2, 2, -1, 0, 0, 0, -3, 2, 2, 1, -2, -1,
            4, -1, 0, 1, 0, -2, 0, 2, 1, 0, -2, 1, 1, -1, 1, -1, 0, -1, 3, -2,
            0, 0, -1, 0, 1, 0, 0, -3, 1, -1, 0, 0, 2, -1, 0, -1, 0, 2, 0, -1,
            0, -2, 1, 2, -3, 1, 0, 1, -1, 0, 0, 3, -5, 3, -1, 0, 2, 0, -2, 1,
            0, -1, 2, -4, 4, -4, 1, 0, 2, -3, -1, 2, -2, 1, -1, 1, -1, 0, -1, 1,
            0, -1, 2, -1, 3, 0, -4, 0, 1, 0, 1, -1, 0, 1, -3, 3, 1, 0, -1, 0,
            0, 0, 1, -2, 1, -1, 0, 2, -2, 1, 1, -3, 0, 0, 1, 0, 0, -4, 4, 0,
            0, -1, -1, 1, -1, -1, 2, 0, -1, 0, 0, 0, 1, 0, 1, -2, 0, 0, 4, -7,
            3, 0, -2, 3, 0, 0, -1, 0, -1, 3, -3, 2, -2, 0, 2, 1, -4, 2, -3, 3,
            0, 2, 0, -1, 0, 0, 3, -4, 4, -3, -1, 0, 3, -1, 0, 0, -1, 0, -2, 5,
            -3, -2, 0, 1, 0, -2, 0, -1, 0, 0, 2, 0, -3, -1, 2, 0, -1, 3, -2, 0,
            0, 1, 0, -1, 0, 2, -1, 1, 0, 0, 0, 0, 0, 4, -2, 0, 0, -2, 3, 0,
            0, -1, 2, -2, 2, 0, 0, 0, -1, 0, 1, 0, 0, 1, -3, 0, 1, 0, 0, -1,
            0, 0, 0, 0, 2, -3, 1, -1, 0, 1, 1, -1, 0, -5, 6, -1, 0, 1, -1, 2,
            -1, 1, -1, 1, -3, 3, 0, -2, 1, 0, 0, -1, 1, 0, 0, 2, -4, 5, -4, 3,
            -1, 0, -3, 3, 0, 0, 0, -1, 2, 0, 0, 0, -1, 0, 0, 0, 1, 3, -2, -3,
            1, 0, 5, -5, 2, -2, 1, -2, 4, -2, -1, 1, -2, 3, 0, 0, -1, -2, 3, 0,
            0, 0, 2, -5, 3, 0, 1, -3, 0, 0, 2, -1, 2, -1, -2, 0, 2, -1, 1, -1,
            0, 0, 0, 1, -2, 0, -3, 5, -3, 2, 0, 0, 2, -2, 2, 0, 0, 0, -1, 0,
            -1, 3, -2, 0, 0, 0, 2, -1, 0, -2, 2, -3, 3, 0, 0, 0, -3, 4, -2, 2,
            -3, 4, -3, 4, 0, 0, 0, 0, 1, 1, -1, 4, -2, 1, -2, 1, -3, 6, -4, 0,
            0, 1, 2, -4, 1, 0, 1, -3, 1, 0, -3, 3, -3, 0, 1, 0, -1, 0, 1, 0,
            1, -3, 3, -5, 1, 0, 3, -2, 1, -1, 0, 2, -2, 0, 0, -1, 2, 0, 0, 0,
            -1, -2, 2, 0, 3, -3, -2, 4, -1, 1, 0, -1, 4, -3, 1, -2, 2, -2, 0, 0,
            0, 1, -2, 0, 0, 2, -2, 2, -2, 0, 0, -1, 0, 3, -1, -1, -1, 1, 0, 0,
            -2, 2, 0, -2, 5, -2, -1, 1, 0, -2, 4, -2, 1, -3, 0, 5, -3, 1, -1, 0,
            0, 1, 0, 0, -1, 0, 3, -3, 1, 1, -2, 0, 0, 0, 1, 0, 0, -1, 0, 0,
            3, -5, 1, 1, 0, -3, 2, 1, -1, 0, 0, 0, 0, -1, 2, 0, -1, 2, 0, -1,
            0, -1, 0, 0, 0, 0, -2, 2, 0, 1, -3, 2, 0, -2, 1, -1, 1, 0, -1, 1,
            0, 0, 0, -2, 0, 2, -1, 1, -2, 0, 0, 0, -1, 4, -3, 0, -2, 2, 0, -1,
            1, -1, 1, 1, -2, 1, -2, 2, -3, 0, 1, 0, 0, -2, 1, 1, -2, 1, 1, 0,
            0, 0, -2, 1, 1, -1, 0, 0, 2, -3, 0, 1, 0, 0, 1, 2, -2, -1, 0, 2,
            0, 0, -1, 1, 0, -1, 1, 0, 0, -1, 0, 2, -1, 0, 0, 0, 0, 0, 2, -4,
            3, -3, 4, -3, 2, 0, -1, -2, 3, 0, -2, 1, 0, -1, 2, -3, 4, -2, 0, 2,
            -1, 1, 0, 0, -2, 3, 0, 0, -1, 0, 0, 0, -1, 1, 0, -1, 0, 0, 0, 0,
            0, -2, 1, 0, 0, 1, -3, 3, -3, 0, 2, 0, -3, 1, 0, 1, 1, -2, 1, 1,
            -2, 3, -2, 1, 0, -1, 0, 4, 0, -1, 0, -3, 3, 0, 0, 0, -1, 2, 0, 0,
            0, 3, -4, 0, 2, 0, -2, -1, 1, 0, 0, 1, 0, 0, -1, 2, -3, 4, -1, 0,
            -1, 0, 1, -1, 2, -2, 4, -2, 0, 3, -2, 1, -1, 0, 0, 0, 0, 0, 1, -3,
            5, -4, 1, 0, -1, 1, 0, 0, 0, 0, -3, 2, 0, 1, 0, -1, -3, 3, 0, -1,
            1, -2, 0, 0, 1, 2, -2, 0, 0, 1, 1, 0, -1, -2, 2, -1, 3, -2, 0, 1,
            -1, 1, -1, 0, -2, 1, -1, 3, 0, -2, 0, 0, 1, 1, -2, -2, 1, 0, 0, 1,
            0, 0, 0, -1, 2, 0, -2, 0, 1, -2, 4, -2, 2, -1, 0, 0, 0, 1, 2, -3,
            -1, 1, 3, -2, 2, -1, 4, -6, 2, 2, -1, 1, 0, 0, -2, 4, -1, 0, -2, 2,
            1, -1, -3, 1, 1, -1, 1, 1, -1, -1, 0, 2, -2, 2, -2, 1, -1, 0, 2, -2,
            2, -1, 0, 0, 1, -1, -1, 0, -1, 2, -3, 5, -2, -1, 1, 0, 3, 0, -2, 2,
            0, -1, 2, 1, -4, 2, 0, 0, 0, -1, 1, 0, 0, 0, 1, -2, 1, -1, -1, 2,
            0, 1, -2, -1, 2, 0, -1, 0, 0, 0, 1, 1, -2, 2, -3, 1, 0, 3, 0, -4,
            1, 0, 2, -1, 4, -4, 3, -2, 1, -3, 2, 0, -2, 1, 0, 1, -1, -1, 1, 0,
            1, 0, 0, -2, 2, 0, 0, 0, 0, 1, -4, 1, 0, 0, -1, 1, -3, 0, 2, -1,
            0, -2, 1, 1, 0, 0, 0, 0, 0, 3, -3, 4, -2, 0, 0, 0, 1, 1, -1, -1,
            1, 0, 1, 1, -2, 0, -1, 1, 0, 0, -2, 0, -1, 0, 1, -2, 0, 0, -1, 0,
            1, 0, -1, 0, 0, 2, 0, -2, 2, -1, 1, 0, 0, -1, 0, 0, 0, 2, 0, 3,
            -5, 0, 3, 0, 0, 0, 0, 0, 0, -1, 4, -3, -3, 4, -1, 0, -1, -1, 0, 0,
            -1, 0, 0, -2, 1, -2, 0, 3, 2, -4, 1, 1, 0, 1, -2, 3, 1, -2, 4, 0,
            -1, 1, 0, -1, 2, 0, -2, 1, -1, 4, -3, 1, 0, 0, -2, -1, 2, -1, 0, -4,
            1, 0, -1, 1, -1, -3, 5, -3, -1, 2, -1, 1, -3, 3, 1, 0, -4, 2, 2, -1,
            0, 1, 0, 0, 0, 0, 2, -2, 1, 1, -1, 1, 2, -4, 3, 0, 0, -2, 3, -1,
            0, -2, 0, 1, 0, 0, 0, 0, 0, 0, -1, 0, 0, -1, 2, -2, 2, -2, -3, 5,
            -2, 1, -1, 2, -3, 1, 0, 2, 0, -2, 1, 1, 0, 1, -1, 1, 0, 1, 0, 1,
            0, 0, 1, -3, 4, -2, 0, -2, 0, 1, 2, -2, 0, 1, -1, 0, -1, 1, 0, -2,
            0, 2, 0, 0, -1, 1, 2, -1, -2, 0, 1, 1, -1, 0, 1, 0, 0, -3, 2, 2,
            0, 0, -1, 1, -1, 0, 0, 1, -1, 0, -2, 1, 1, -2, 1, -1, 0, 1, -1, 0,
            0, 0, -1, 3, -1, 0, 0, -1, 1, 1, -2, 0, 0, -2, 2, -3, 5, -2, 0, -2,
            2, 0, 0, -1, 1, 1, 1, 0, 1, 0, 0, 0, 3, 0, -1, 1, -1, 4, -4, 4,
            -3, 0, 0, 0, 0, 0, 0, -2, 0, 0, 1, -1, -1, 1, -1, 0, 0, 0, -1, 0,
            -1, 2, 0, -3, 2, 0, -1, 2, 1, 0, -1, 3, -1, 1, -1, 3, 0, -5, 2, 1,
            1, -2, 3, -1, 0, 1, -1, 3, -3, 2, -3, -2, 3, -1, -2, -3, 4, -2, 0, 0,
            -1, 2, -4, 4, -2, 0, -1, 0, 0, 2, -1, 0, 0, 0, 2, -1, 0, 0, 1, -2,
            1, 3, -1, 0, 1, 0, 1, -3, 3, -1, 0, -1, 4, -2, 0, -1, 0, 0, -2, 2,
            -2, -3, 1, -1, 0, 0, 1, -2, 0, -1, 0, 2, 0, 0, 0, -1, 1, 1, -2, 2,
            1, 1, -1, 0, 0, 0, 0, 2, 1, -2, 1, 1, -3, 4, 1, 0, -3, 1, 0, 0,
            0, -2, 1, -1, 2, -1, -2, 1, -2, 1, -3, 2, -2, 0, -1, 0, 3, -3, 3, -2,
            0, 0, -1, 0, 4, -2, 0, 1, -1, 0, 1, -1, 3, -1, 1, -1, 1, -1, 2, -2,
            0, 3, -4, 1, 0, 1, -1, 2, -2, 0, 0, -1, 1, -1, 1, 0, -3, 2, 1, 0,
            -2, 0, 0, 1, 0, -1, 3, -2, 0, 0, 0, 2, -2, 0, 1, 1, 0, 0, 0, 1,
            1, -1, 0, 1, -3, 1, 0, 0, 0, 2, -3, 1, -3, 1, 2, -1, 0, 0, -1, 0,
            2, -3, 3, -1, 1, -1, 0, 1, -1, 0, 0, 2, -3, 1, -1, -2, 2, 0, -1, 0,
            0, 0, 0, 0, 0, 1, -3, 2, 0, 0, 0, 0, 0, 0, 0, 0, 1, 0, 1, -1,
            0, 2, 0, -2, -1, 2, 2, 0, -2, 1, 1, -2, 0, 0, 0, -1, 0, -1, 0, 1,
            0, 0, -3, 3, -1, -3, 2, 1, 0, -1, -1, 2, -1, 0, 0, 2, -1, 0, 0, -1,
            1, 0, 1, 1, 0, -1, 0, 1, 2, 0, -1, 0, 1, 0, 0, 1, 0, 0, -1, 0,
            1, -2, 0, -1, 0, 1, 0, -1, -2, 3, -2, 2, -1, 1, 0, -4, 2, 2, 0, -2,
            0, 0, 2, -3, 2, 1, -1, 0, 1, 0, 0, 0, 0, 1, 0, 0, 1, -2, 0, 1,
            0, 0, 1, 0, -3, 2, 0, 0, 0, 0, 1, 0, -2, 1, 0, 0, 0, -2, 1, 0,
            0, -3, 1, 1, 1, -1, -1, 2, -1, 0, 0, 0, -1, 1, -1, 0, 1, 1, 0, -1,
            0, 3, -1, 0, 0, 0, -1, 0, 2, 1, -1, -4, 5, -2, 1, 0, 0, -2, 1, 0,
            -1, 1, -1, 0, 0, 0, 3, -3, -2, 2, -1, -1, 2, 0, -1, 0, -3, 5, -2, 0,
            -1, -2, 1, 2, -2, 0, 1, 0, -1, 0, 1, 0, -2, 2, 2, 2, -1, -1, 0, 0,
            4, -2, 0, -2, -1, 0, 0, 2, 0, -1, -1, 0, -1, 1, 0, -1, 0, -1, 1, -1,
            0, -1, 1, 0, 0, 1, -4, 0, 1, 0, 0, -2, 0, 0, 0, 0, 3, -3, 2, 0,
            -1, 1, 0, 0, 0, 2, -1, 0, 0, 0, 1, -3, 1, 1, -2, 1, -1, 0, 0, 1,
            -1, 1, -4, 0, 0, -2, 3, -1, -1, -1, 0, 0, 3, -1, 0, 0, -3, 1, 2, 0,
            0, 0, 0, 1, 0, 0, 4, -2, 1, 1, -1, 1, 0, 0, 0, 3, 0, 0, -3, 0,
            3, -2, 0, 1, -1, -1, 0, 0, 0, 0, -2, 1, -2, 0, 1, -3, 0, 2, 0, 0,
            2, -2, 0, 1, 0, 3, -4, 2, -1, 0, 0, 5, -2, 0, 1, 0, 2, 0, 0, 1,
            0, 0, 3, 0, -2, 2, -1, -1, 2, -3, 3, -4, 2, 0, 0, -1, 0, 0, -4, 3,
            -2, 1, -2, -1, 1, 0, 0, 1, -1, -2, 3, 0, 0, 1, 0, 1, -1, 1, 0, 0,
            0, 1, -2, 1, 2, -3, 2, 0, 1, 0, 1, 0, 0, -1, -2, 4, 0, -4, 0, -2,
            0, -1, 3, -2, 0, -2, 0, -1, 0, 1, 0, -1, 0, 1, -1, 0, 0, 1, 0, -1,
            2, -2, -1, 0, 3, -1, 0, 1, 0, -1, 1, 1, 1, -1, 0, -1, 2, 1, 0, 0,
            0, 0, 0, 2, -5, 4, -3, 2, 0, -1, 0, 0, 0, 0, 0, 1, -2, -1, -1, 2,
            -1, 0, -1, 0, -1, 1, 2, -2, 0, -1, 2, -2, 0, 0, 0, 0, 1, -1, 2, 1,
            -1, -1, 0, 3, -1, 0, 0, 0, 0, 0, 0, 0, -1, 2, -2, 0, 0, 1, -1, -1,
            0, 0, 0, -2, 1, -1, 0, 0, -1, 0, -1, 0, 0, 1, -2, 0, -3, 2, 1, 0,
            -1, 1, -1, 2, -1, 0, 2, -2, -1, 2, 0, 0, 3, -1, 0, -1, 2, 0, 0, -3,
            3, -1, 0, 1, -2, 1, 0, 0, -1, -1, 1, -1, -1, -1, 3, 0, -1, 0, 0, 0,
            -1, 2, -1, 0, 0, 1, -2, -1, 4, -1, -2, 2, 0, 0, 1, -2, 1, 0, 2, 0,
            -2, -1, 3, 0, -1, 1, -2, -1, 1, 0, 2, -2, 0, 1, -3, 1, 2, 0, -2, 0,
            1, -1, 1, -1, 1, -1, 0, 1, -1, -1, 1, 0, 0, 0, 0, 0, 0, 0, 3, 0,
            -2, 3, -2, -1, 1, 0, 0, 1, -1, 0, 0, 0, 0, 0, -2, 1, 0, -1, 0, -1,
            0, 0, 0, 3, -3, 0, 0, 0, -1, 3, -1, -3, 0, -1, 2, 0, 1, -1, 0, -2,
            5, -4, -1, 2, 1, 0, -1, 0, 2, 0, -2, 3, 0, 0, 0, -1, 0, 3, 0, -2,
            0, 0, 0, 1, -1, 2, -1, -1, 1, 0, 1, -3, 1, -1, 0, 0, 0, 0, -4, 3,
            0, 0, 1, 1, -2, 0, 0, 0, 1, -3, 3, 0, -2, 2, 0, -2, 2, -1, 0, 0,
            -1, 1, -2, 0, 1, 0, -1, 1, 1, -2, 0, 0, -1, 0, 0, 0, 1, 0, 1, -1,
            0, -1, 0, 0, 0, -1, -2, 1, 0, 3, -1, 0, -2, 1, -2, 2, 0, -1, 0, 0,
            1, 0, 0, -1, 1, 0, 3, -1, -2, 3, 0, 0, 3, 0, -1, -1, 1, 0, 2, -3,
            1, -1, 0, 1, -1, 0, -2, 2, -3, 0, 1, -2, 0, -2, 3, -1, 0, 0, -1, 1,
            -3, 4, -2, 1, -3, 1, -1, 0, 2, -1, 1, -1, 2, 0, 0, 0, 1, -2, 0, 3,
            1, -2, 0, 0, 0, -1, 1, -3, 1, 0, 1, 0, -2, 2, -1, 0, 0, 1, -1, -1,
            1, -1, 1, -1, 1, -2, 1, 1, -1, 0, 0, 0, -1, 0, 0, 0, 0, 0, 2, -1,
            -1, 2, 0, 0, 1, 0, 0, 0, -2, 3, -3, 0, 1, 0, -1, 0, 0, 0, 2, 0,
            1, -2, 0, 1, 0, 0, 0, 1, -2, 0, 3, -1, 0, -3, 2, 0, 1, 0, 0, 0,
            0, 1, -2, 2, -2, 1, 0, 1, -1, 0, 0, 1, 1, -3, 3, 1, -3, 2, -1, 3,
            -1, -1, 1, 0, 0, 1, 1, -4, 4, 0, -1, 0, -1, 2, -4, 1, -1, 3, -4, 1,
            0, -1, 2, 0, 1, 0, -1, 0, 1, -1, 1, 0, -2, 0, 0, 0, 0, 0, 1, 0,
            1, -3, 3, -2, 0, 0, 0, 1, -1, -1, 1, 1, 0, 1, -1, 0, 3, -3, 2, 1,
            -2, 0, 0, 0, 0, 0, -2, 2, -2, 0, 1, -1, 0, -2, 0, 1, 1, -3, 0, -1,
            0, 2, 0, 0, 1, -3, 0, 2, 0, 0, 2, -3, 3, -1, 1, 0, 0, 0, 1, 0,
            0, 0, -2, 2, 0, -2, 2, -2, 0, 0, -2, 0, 1, -1, -2, 1, -2, 4, -2, -1,
            0, 0, 2, -1, -1, 0, 2, -2, 1, 0, 0, 0, -1, 1, 0, 2, -2, 3, -3, 2,
            -1, 1, 0, 0, -1, 1, 1, 0, -2, -1, 0, 2, -1, 0, 0, -2, 1, -1, 1, -2,
            2, -3, 1, -1, 0, 1, -3, 1, 0, 0, -1, 1, 0, 0, 0, 1, 2, 0, -2, 1,
            -1, 1, 0, 1, 0, 0, -2, 2, 0, 2, 0, -2, 2, 1, -1, 0, 2, 0, 0, 1,
            0, 0, -3, 1, -1, 0, 2, 0, -3, 0, 3, 0, 0, 0, -1, 0, 0, 3, -1, -1,
            0, 0, 2, -2, 1, 1, -2, 0, 1, 0, 0, -4, 2, -1, 2, 0, 0, 0, 0, 2,
            2, -2, -1, 1, 0, -2, 3, -1, -1, 0, 0, 0, -2, 1, 0, 0, -1, 1, -2, 0,
            2, -3, 2, 1, -1, 0, -1, 0, 1, -1, 1, 0, -1, 1, 0, 0, 1, 0, 1, -1,
            0, 1, 2, -2, 2, 0, -1, 1, 0, 2, -2, 0, 0, 2, 0, -2, 0, -1, 0, 1,
            0, 0, -2, -1, 0, 0, 0, 0, -1, 0, 2, -3, 2, 0, 0, 0, 0, -1, 0, 1,
            -1, 0, 0, 2, 0, 0, -1, 2, -2, 2, 1, -2, 1, -2, 3, 2, -3, 1, 0, 1,
            -1, 1, -3, 2, -1, -1, 2, -1, 1, -2, 0, 0, 0, -1, 0, 0, -2, 0, 0, 1,
            0, -3, 2, 1, 0, 0, 0, 0, 2, 0, -1, 2, 0, 0, 0, 2, 0, 0, -2, 0,
            0, -1, 2, -2, 0, 1, 0, -1, 1, 0, 0, 0, -2, 1, 0, -2, 0, 0, 0, 0,
            -1, 0, 0, -1, 0, 3, -1, 2, -2, 0, 2, 0, 0, 0, 2, 0, 0, 0, 2, 0,
            -1, 0, 2, 0, 0, 0, -1, 1, 0, 0, 2, -2, 2, -3, 2, 0, 2, -3, -1, 1,
            -2, 3, -4, 1, 0, 0, -1, 1, 0, -3, 1, -2, 2, 1, -2, 3, -3, 4, 0, -1,
            1, 0, 0, -1, 3, -1, 0, 0, 2, 0, -1, 0, 0, 0, -1, 2, -1, 1, -2, 0,
            1, 0, 1, -2, -2, 1, 1, -1, -1, 1, -1, 1, -3, 1, 2, -3, 0, 0, 2, -2,
            2, 0, 0, 1, -2, 2, 0, 0, 0, -2, 1, 0, 1, -2, 2, 0, 0, 0, 1, 0,
            -1, 1, 0, 0, -2, 1, -1, 1, 0, 2, -2, 0, 0, 0, 0, 0, 1, -2, 0, 2,
            -1, 1, -2, 0, 1, -1, 2, 0, -1, -1, 3, -3, 2, 1, -1, -1, -1, 3, -2, 1,
            -1, 2, -1, 0, 1, -1, 2, -1, 0, 0, 1, -1, 0, 0, 0, -1, 0, 1, 0, -1,
            0, 0, 0, 0, 0, -1, 1, -1, -1, 1, -2, 0, 0, 1, 0, 0, -1, 0, 1, 0,
            1, -4, 1, 2, -2, 2, -1, 2, -1, 0, 0, 2, -1, 0, 1, -2, 2, -1, 0, 0,
            0, -1, 1, 0, 0, -1, 0, 0, 0, 0, 0, 0, 0, 1, 0, -2, 1, 0, -2, 2,
            -1, 0, 0, 0, 0, 0, 1, 0, 0, -2, 1, -1, 1, 0, -1, 0, 0, 1, 0, 1,
            -1, 0, 0, 0, 0, -1, 0, 0, -1, 1, 1, -1, 0, 0, 0, 0, 0, -1, 0, 0,
            0, 0, 0, 0, 2, -2, 0, 0, 0, 0, 0, 0, 1, 0, 0, 0, -1, -1, 1, 0,
            2, -2, 0, -1, 1, 0, 1, 0, 0, 0, -2, 1, 0, 0, -2, 1, 0, 1, -2, 1,
            -1, 0, 0, 2, -3, 0, 0, 0, -1, 2, -1, 0, 0, 0, 0, 0, 0, 0, -2, 0,
            3, 0, -2, 0, 0, 2, -2, 0, 1, -3, 0, 1, 0, 0, 0, -1, 1, 0, 0, 1,
            -1, 0, 0, 1, 0, 0, 0, 0, -1, 1, 1, 0, 0, 0, 0, 0, 1, -2, 0, 2,
            0, 0, -1, 0, 0, -1, 0, 1, -2, 0, 0, 0, -3, 2, -1, 0, -1, 0, 0, 0,
            0, 0, 0, -1, 3, -3, 0, 0, 2, -1, 0, 1, 2, -2, 0, 1, 0, 0, 1, -2,
            0, 0, 2, -1, 0, -1, 1, 0, -1, 1, -2, 0, 0, -1, 0, 1, 0, -1, 0, -1,
            1, -1, -3, 0, 0, 0, 0, -2, 0, 3, -1, 1, 0, -1, 2, -3, 0, 2, 1, -1,
            0, 0, 3, -1, 0, 2, -1, 0, 1, -1, -1, 1, 1, -1, 1, -2, 1, -2, 0, 1,
            0, -1, 0, 0, -1, 0, 1, 0, 0, -2, 0, 0, 0, 0, 0, 0, 0, 1, -2, 3,
            -2, 2, 0, 0, 1, 0, 0, 1, 1, -1, 0, 1, -1, 2, -2, 2, -2, 2, -1, -1,
            -1, 1, 0, -2, 2, 0, 0, 0, -1, 1, 0, 0, 0, 0, 0, 0, 0, -2, 2, -1,
            0, -1, 0, 0, 0, 1, 0, 0, -2, 3, -2, 1, 1, 1, 0, -1, 0, 2, 0, 0,
            0, -1, 0, 1, -1, -2, 0, 1, -1, 0, 0, 0, 0, 0, 2, -1, 0, 0, -1, -1,
            0, 0, -3, 1, 0, 0, 0, -1, 2, -2, 0, 0, 1, -1, 1, 0, 1, -1, 0, 2,
            0, 1, 0, -2, 1, 0, 0, -2, 3, -1, 2, -3, 1, 1, -1, 0, 0, 2, -4, 2,
            -1, 1, 0, -1, 3, -2, -1, 0, -1, 2, -1, 0, -4, 1, 0, -1, 0, -3, 3, 0,
            0, 0, 0, -1, 1, -1, 2, 1, -1, 1, -1, 1, 3, -1, 0, 2, 0, 0, 0, 2,
            0, -1, 1, 1, -2, 0, -1, 0, -1, 1, -1, -2, 0, 0, 0, -1, 1, 0, -4, 0,
            1, 1, -3, 1, -1, 0, 1, -1, 1, 0, 0, 0, 1, 0, 1, 0, -1, 3, -1, 2,
            0, 0, 0, 0, 1, 1, 0, -3, 3, 0, 0, 1, 0, -2, 1, -1, 0, 0, -1, 2,
            -2, -2, 2, -2, 1, -2, 1, 0, -1, 0, -1, 0, -2, 3, 0, -1, 0, 0, 0, 1,
            0, 0, 0, -1, 2, 1, -1, 3, -1, 0, 0, 0, 2, -1, -1, 3, 0, 0, 0, -2,
            0, 0, 2, -2, 1, -1, -2, 2, -1, 0, 0, -2, 2, -1, -1, 0, 0, -1, 2, -1,
            -2, 2, 0, 1, -1, 1, 1, 0, -1, 0, 1, -1, 1, 0, 0, 0, -2, 1, 1, -1,
            0, -1, 0, 0, 0, 0, 1, -1, 1, -1, -1, 1, -2, 0, 1, 0, -2, 3, -1, 0,
            0, 1, 0, 0, -1, 0, 2, -3, 2, 0, -1, 2, 0, 0, 1, 0, -1, 0, 1, 0,
            1, -3, 2, 0, -1, 2, 0, -1, 1, -1, 0, 0, 0, 1, -1, 0, 0, 1, -2, 1,
            -1, 0, 1, -2, 0, -2, 0, 1, 0, 0, 0, 0, -2, 0, 0, -1, 2, -2, 1, 0,
            0, 0, 0, -1, 2, 0, -1, 0, 0, 0, 1, 0, 0, 1, -1, 0, -1, 0, 2, 0,
            -1, 0, 0, 0, 0, -2, 2, 1, -1, 0, -1, -1, 1, -2, 1, 0, -1, 0, 0, -1,
            1, 0, 0, 0, -2, -1, 0, 1, 0, 0, 0, 3, 0, -1, 2, 3, -3, 0, 1, 0,
            0, 0, 0, 2, -1, 3, -1, -1, 1, 0, 1, -1, 0, 0, 0, 0, 0, 1, -3, 1,
            -3, 0, 2, -1, 0, -2, 0, -1, 0, 0, 1, 0, -3, 2, -1, 0, 2, -1, 0, 0,
            0, 0, 0, -1, 2, 1, -2, 1, 0, 0, 1, 0, 1, 1, 0, 0, 0, -2, 4, -1,
            -1, 1, 0, 1, -1, -1, 0, 0, -2, 2, -1, -2, 1, -1, 0, 0, 0, 0, -1, -1,
            1, 1, 0, 1, -1, -1, 1, 0, 1, 0, 1, -2, 3, -2, 1, 2, 0, 0, 0, -1,
            3, 0, -3, 2, 0, 0, 0, -3, 1, 0, 0, 1, 0, -3, 1, 0, 0, 3, -2, 0,
            0, -1, 1, 0, 0, -1, 1, -3, 3, 0, -1, 0, 0, 3, -2, 0, -1, 0, 1, 0,
            1, -2, 0, 0, -1, 3, 0, 1, -1, 0, -1, 2, -2, 3, 0, -3, 2, -1, 0, 0,
            0, -1, 1, -2, 1, 0, -3, 3, -1, 0, 1, 0, -2, 0, 0, -1, 3, -2, 0, 1,
            -4, 5, 0, 0, -1, 2, -2, 0, 1, 0, 0, -1, 3, 0, -2, 1, 0, 0, 0, 2,
            -1, 1, -3, 2, 0, 1, 0, -2, 0, 1, 2, -1, 0, 0, -1, 0, 0, 0, 0, -1,
            0, 0, -1, 1, 1, -3, 1, 0, 0, 1, -2, 0, 0, 0, 0, 2, -1, 0, 2, -2,
            3, 0, 2, -1, -1, 0, 3, -3, 2, 0, -2, 2, 0, 0, 0, 0, 0, -1, -2, 2,
            0, -2, 0, 1, -2, -1, -1, 0, 0, 0, 0, 0, -3, 0, 2, 0, 2, -1, 0, -1,
            1, 0, 1, 0, 0, 0, 0, 0, 2, -2, 2, 0, 0, -1, 1, 0, 1, -2, 2, 1,
            -1, 2, -1, 0, 0, 1, -1, -1, 0, -1, 1, -3, 1, 0, -2, 0, -1, 0, 0, -1,
            0, 1, 0, 0, 0, -3, 2, 1, 0, 0, -1, 0, -3, 3, -2, 4, 0, -1, 0, 0,
            0, 2, -1, 0, -1, 1, 2, 0, 0, 1, -1, 1, -1, 0, 0, 0, 0, -1, 1, -1,
            0, -1, 0, 0, -1, 0, -1, -3, 2, 0, -1, 0, -1, 0, 0, -1, 2, 0, -2, 0,
            0, 0, 0, 1, -1, 2, 0, 0, 0, 0, 0, 1, 0, 2, 0, -1, 0, 0, 1, 0,
            0, 0, -1, -1, 0, 0, 0, 0, 0, -1, 0, 0, 0, 0, -2, 0, 0, -1, 1, 0,
            -2, 2, 2, -2, 0, -2, 2, -1, 1, 0, 2, -1, 0, 2, -1, 1, 2, -2, 1, 0,
            0, 1, -1, 0, 1, -1, 2, -1, -1, 2, -2, 0, 1, 0, 0, 1, -3, 3, -1, -1,
            1, 0, -1, 0, 0, 0, 0, -3, 1, 2, -2, 1, 0, -2, 1, -1, 1, -1, 2, -2,
            0, 0, 1, 0, 0, -1, 3, -1, 0, 1, -3, 2, 0, 2, 0, 0, -1, 0, 0, 1,
            1, -3, 0, 0, -1, 1, -2, 0, 0, -1, 0, 0, -3, 0, 1, 0, 0, 1, -2, 0,
            -3, 3, 2, -2, 0, 1, -2, 1, 2, 0, -2, 1, 0, 0, 0, 0, 1, -2, 0, 2,
            -1, -1, 1, 0, 0, 1, -1, -1, 0, -1, 2, -3, 2, 0, 0, -1, 0, 0, 0, 0,
            -1, 0, 0, -1, 0, 0, 0, 0, 0, 0, 0, 1, -2, 2, 0, 3, -2, 0, 2, 0,
            0, 1, 0, -1, 1, -1, 2, 0, 0, 0, -2, 1, 0, 0, -1, 1, -1, -1, 1, -2,
            3, -3, 0, 0, 0, 0, 0, 0, 0, 1, -1, -1, 0, -1, 1, -1, 2, -1, -1, 0,
            0, 2, -1, 2, 0, -1, 0, 0, 1, 0, 1, 1, -1, -1, 3, 0, 0, 1, 0, 0,
            -1, 1, 0, -1, 0, 2, -2, 0, -1, -1, 1, 0, 0, 0, -1, 0, 0, 0, 0, 3,
            -1, -1, 0, -1, 4, -3, 1, 0, 1, 0, 1, 0, 0, 0, -1, 1, 0, -1, 0, 0,
            1, 1, 0, 0, 0, 0, 0, 2, -1, -1, 0, 0, 0, 0, -2, 2, -2, 0, 0, -3,
            2, 0, -1, 0, 1, -1, 0, -1, -1, 3, -1, 0, 1, -5, 3, -1, 0, 1, 0, -1,
            0, 0, -1, 3, -2, 1, 0, 0, 0, 1, 0, 0, 1, -1, 0, -1, 2, 0, 0, 0,
            1, -1, -2, 1, 0, 2, -1, 0, 0, -3, 1, 0, 0, 0, 0, 0, -1, 2, -3, 3,
            -2, 0, 1, -2, 1, 0, 0, 0, 3, -3, 1, 0, -1, 3, -3, 2, 1, 0, -1, 1,
            0, 0, 2, 0, 0, -1, 0, 2, -2, 0, 1, 0, -1, 0, -1, 0, 0, -1, 1, -1,
            1, -1, -1, 0, 1, 0, -1, 0, -1, 2, 0, 0, 2, -1, 0, 0, 2, 0, 0, -2,
            0, 0, 0, 1, 0, -1, 0, 0, 0, 0, -2, 0, 1, 0, -1, 0, -1, 0, 2, -1,
            1, -1, 0, 1, -2, 2, 0, -1, 0, 0, 0, 0, 1, -1, 3, -4, 0, 2, 0, 0,
            -2, 1, 2, 0, -1, 0, 1, -2, 3, -1, 0, 0, 0, 0, 0, 2, 0, 0, -2, 2,
            -1, 0, 2, -1, -1, 0, 0, 0, 1, 0, -1, 1, 0, 0, -1, -2, 3, -2, 1, 0,
            1, -3, 1, -1, 3, -1, -3, 1, 0, 2, 0, 0, 0, 1, -1, 0, 0, 0, 0, 0,
            -3, 3, 0, -1, 0, 1, -1, 0, -1, 1, 1, -3, 1, 0, -1, 1, -1, -1, 1, 0,
            0, 0, 0, -2, 0, 0, 0, 1, -2, 1, -1, 0, 1, -1, 0, 1, -2, 0, 0, 0,
            0, 0, 0, 1, 1, -1, 0, -1, 1, 1, 0, 0, 0, -1, 0, 2, -1, 0, 0, -2,
            1, 0, -2, 1, -1, 0, 0, -1, 3, -1, -2, 1, 0, 0, 0, 0, -1, 1, -1, 1,
            1, -2, 1, -1, 1, 3, -2, -1, 0, 1, 1, -1, 0, 1, 0, -1, 1, 0, 0, 0,
            0, -1, 2, -1, 0, 1, -1, 1, 0, -1, 1, 0, -2, 1, 0, 0, -1, -2, 2, -1,
            1, 0, -1, -1, 0, 0, -1, 1, 0, 0, 0, 0, 1, -1, -1, 2, 0, -1, 2, 0,
            0, 0, -1, 2, 0, 1, 0, -2, 0, 2, 0, 0, 0, 0, -2, 1, 1, 0, 1, -2,
            0, 1, -2, 2, -1, 0, 1, 0, 0, -1, 0, 0, 1, -1, 2, -2, -1, 2, -1, 0,
            1, 0, -1, 0, 0, 2, 0, -2, 0, 0, 0, 2, -2, 0, 0, 1, 0, 1, -1, 0,
            -1, -1, 3, -1, 0, -1, 1, -1, 0, 0, 0, 0, -3, 3, -1, 0, 0, 0, 0, -1,
            2, -2, 1, 0, 0, 0, -1, 2, -2, 0, 1, 0, -1, 0, 1, -2, 2, -2, 2, -1,
            0, 0, 0, 0, 1, 0, -3, 0, 0, 0, 0, 0, 1, -2, 0, 0, 1, -1, 2, -2,
            1, 0, -1, 1, -1, 0, 0, 0, -2, 1, 0, -1, 2, -1, 0, 1, -2, 1, 0, 2,
            0, 0, -1, 2, -1, 0, 3, -2, 1, 0, 0, 0, -1, 0, 0, 0, -1, 2, -1, 0,
            -1, 0, 1, 0, 0, -1, 0, -1, 0, 0, 1, 0, -2, 1, -1, 1, -1, 0, 0, 0,
            0, -2, 3, -1, 0, 3, -1, 1, 0, 0, 0, 2, -1, 0, 0, -1, 2, -2, 0, 3,
            -2, 0, 0, 0, 0, 1, -4, 2, -1, 0, 0, 0, 0, 0, -1, 0, 2, -2, 1, -1,
            0, 0, 0, -1, 0, 2, -1, 0, 0, 0, 2, -3, 3, 0, 0, 2, -2, 0, 2, 0,
            -1, 2, -1, 1, 0, -2, 3, -2, 1, 0, 1, -2, 1, -1, -1, 1, -1, 0, 0, -1,
            -1, 0, 0, 1, 1, -3, 2, 0, 0, -1, 0, 2, 0, -1, 0, 3, -2, -1, 2, -2,
            2, -1, 0, 0, 0, 0, 1, 0, 0, 1, -4, 3, 0, -3, 2, -1, 0, -1, 0, 0,
            0, -1, 0, 0, -1, 0, 0, -1, 1, 0, 0, 1, 0, 0, 0, 0, 0, 2, 0, -1,
            0, 1, 0, -1, -1, 2, -1, 1, 0, -1, 0, 0, 1, 0, 0, 0, -1, 0, 0, 2,
            -4, 2, 0, 0, 0, 0, 0, 0, 0, 0, 0, -1, 1, -1, -1, 1, 1, 0, 0, 1,
            -2, 1, 0, 1, 1, -2, 0, 0, 0, 0, 1, -1, 1, 0, 0, -1, 0, 1, 0, -2,
            4, -1, 0, -1, 2, 0, 0, 0, -1, 2, -3, 3, -1, 0, 0, 0, -1, 2, -1, 0,
            1, -1, 0, 0, 0, 1, -2, 0, 2, -1, 0, 0, -1, 0, 1, -1, 0, 0, 0, 0,
            2, -3, 4, -1, -1, 1, 0, 0, 0, -2, 2, 0, 0, 0, 2, -2, 1, 0, -1, 1,
            0, 1, -1, 0, 1, 0, -1, 0, 0, 0, 1, -2, -1, 1, 0, 0, 0, -1, 1, -1,
            -1, 2, 0, 0, 0, 0, -2, 2, -1, 2, 0, -1, 1, 2, -3, 3, 0, 0, 0, 0,
            0, 1, -1, 0, 1, -2, 2, 1, -2, 0, 1, -2, 2, -1, 1, 0, -2, 1, 0, 0,
            1, 0, -2, 0, 1, -2, 2, -2, 1, 0, -1, 1, -1, 0, 0, 2, -2, 1, 0, 0,
            2, 0, 0, 0, -1, 2, 0, 1, -1, 1, -4, 3, 0, 0, 1, -2, 2, -2, -1, 1,
            1, -3, 0, 2, -1, 1, -1, 0, 0, 0, 0, 0, 0, 0, 1, -3, 2, 1, 1, 1,
            0, -1, 0, 2, 0,
        };
    }

    private static byte[] wave166() {
        return new byte[] {
            -2, -1, -1, -3, 0, 21, 19, 2, -18, -31, -2, 21, 6, -18, -18, 16, 9, -2, -15, -28,
            -1, 21, 14, -11, -24, -4, 16, 27, 20, -11, -13, 7, 24, 4, -15, -13, 0, 20, 21, -7,
            -17, -7, 15, 17, 2, -8, -21, 3, 18, -2, 9, -10, -17, 13, 11, -6, -19, -9, 15, 17,
            -2, -18, 17, 0, 0, 24, 1, -18, -8, 10, 24, 1, -16, -19, 8, 18, 8, 0, -21, -11,
            16, 16, -6, -21, -20, 7, 20, 8, -18, -12, 6, 12, 17, -9, -12, -2, 1, 16, -1, -14,
            -8, 13, 17, -4, -20, -2, 19, 8, -15, -17, 7, 22, 1, -18, -14, 11, 13, 8, 0, -12,
            -14, -4, 17, 17, -13, -11, 15, 16, -3, -19, -6, 3, 18, 10, -17, -3, -5, 14, 16, -11,
            -8, -15, 9, 20, 9, -9, -23, 10, -1, 7, 7, -24, 1, 16, -1, -9, -23, 10, 6, 16,
            10, -21, -2, 16, 16, -16, -10, 3, 6, 27, 7, -18, -3, 17, -2, 12, -10, -23, -5, 19,
            8, -17, -3, -4, 14, 22, -7, -16, -2, 18, 24, 7, -16, -16, 9, 18, 24, 5, -19, -5,
            13, 23, 15, -12, -18, -1, 21, 10, 2, -19, -14, 12, 18, -9, -6, -4, -17, 23, -10, 6,
            -6, -12, 6, -2, 27, -12, -2, -6, -12, 24, -5, -7, -13, -9, 18, 12, -9, -19, -7, 14,
            14, -4, -19, -19, 13, 13, 4, -12, -22, 1, 19, 17, -9, -19, 0, 20, 18, -7, -19, -6,
            13, 23, 2, -16, -22, 0, 19, 14, -10, -21, -6, 18, 15, -6, -22, -4, 15, 25, 10, -15,
            -13, 7, 21, 11, 7, -15, -17, 9, 19, -5, -14, -20, -7, 16, 16, -1, -17, -17, -12, 16,
            15, -7, -21, -16, 10, 20, 1, -19, -11, 16, -1, 4, 21, -12, -11, -3, 6, 20, -1, -16,
            -17, 5, 18, 3, -6, -24, -2, 16, 7, 7, -10, -23, -3, 16, 20, -5, -17, -2, 8, 23,
            -3, -8, 4, -8, 12, -8, 3, 9, -15, 10, -6, -2, 6, -7, 17, -4, -14, -4, -5, 21,
            9, -15, -3, -9, 19, 7, -7, -3, -22, 9, 12, 13, -6, -21, -10, 14, 22, 8, -20, 0,
            -7, 16, 16, -1, -18, -19, 7, 20, 12, -10, -22, -6, 17, 20, -1, -20, -9, 14, 21, 0,
            -18, -18, 2, 20, 18, -6, -20, -7, 17, 18, -4, -19, 0, 7, 21, 0, -17, 8, -1, 0,
            6, -4, 2, -2, -5, -8, 3, 10, 6, -8, -20, -5, 15, 20, -3, -19, -9, 12, 23, 9,
            -16, -13, 2, 20, 20, -5, -19, -9, 15, 20, 0, -19, -18, 6, 20, 4, -18, -13, 12, 13,
            7, -10, -14, -1, 18, 10, -14, -13, 9, 18, 9, -15, -17, 6, 21, 7, -15, -19, 3, 21,
            7, -14, -21, 0, 17, 23, 0, -18, -14, 9, 22, 11, -14, -18, 0, 21, 14, -7, -21, -16,
            12, 16, 4, -18, -12, 6, 12, 9, -6, -13, -18, 3, 19, 6, -15, -15, 10, 10, 6, -4,
            -12, -4, 1, 15, -6, -4, 0, -6, 3, 3, 7, -9, -17, 2, 7, 10, -10, -7, 9, -2,
            1, -3, 6, 0, -19, 3, 15, 10, -11, -19, 8, 16, 0, -18, -10, 14, 2, 1, -3, 0,
            -4, -7, 16, 6, -13, -21, -4, 19, 5, -16, -11, 8, 21, -2, -18, 2, 16, 2, -7, 0,
            -3, -4, 9, 0, 7, -12, -18, 10, 16, -6, -20, -8, 15, 16, -4, -20, -6, 14, 3, 3,
            -3, -10, -10, 8, 19, 3, -18, -10, 13, 13, -3, -9, -5, -2, 7, 2, 10, -5, -21, -1,
            17, 10, -7, -21, 3, 13, -3, 10, -2, -12, -11, 8, 18, -7, -2, -23, -4, 18, 0, -10,
            -11, -9, 8, 13, 8, -15, -9, -6, 9, 20, -5, -16, -11, 4, 22, -3, -10, -15, 5, 15,
            -5, 6, -17, -7, 6, 4, 17, -15, -7, 2, 1, 16, -6, -10, -16, 1, 21, -5, -9, 0,
            0, 11, -7, 2, -10, -6, 6, -3, 14, -7, -15, 7, 9, 11, -12, -9, 6, 6, 3, -10,
            5, -4, -11, 6, 6, 8, -15, -12, 7, 10, 11, -18, -1, 8, -4, 11, -6, 4, -10, -16,
            16, 5, 0, -14, -13, 16, 2, 5, -7, -5, 6, -7, 10, 4, -7, -7, -10, 14, 7, -3,
            -9, -12, 6, 11, 8, -11, -18, 9, 14, 5, -12, -19, 5, 16, 13, -6, -21, -5, 16, 18,
            1, -19, -13, 8, 22, 9, -14, -17, 1, 17, 16, -7, -18, -8, 7, 20, 0, -11, -10, -6,
            17, 7, 0, -10, -13, 12, 7, 2, -13, -6, 13, -9, -2, 2, -1, 1, -8, 8, 0, -4,
            -1, -5, 10, 0, -6, -2, 4, 3, -9, 0, 4, -9, 0, 1, 8, 0, -14, -3, 10, 14,
            -9, -16, -3, 12, 10, -8, -6, -6, 3, 0, 6, 8, -16, -8, 0, 11, 8, -15, 0, 4,
            0, 4, -5, 8, -11, -13, 14, 3, 9, -13, -14, 16, 0, 9, -6, -14, 4, -8, 19, 7,
            -15, -12, -7, 18, 13, -13, -17, -9, 18, 11, -11, -9, -17, 10, 16, 5, -4, -24, -3, 15,
            18, 7, -19, -10, 12, 21, 11, -17, -8, -2, 14, 21, -10, -9, -18, 2, 19, -2, -10, -21,
            -3, 20, -4, -3, -12, -6, 12, 1, 7, -16, -7, 14, -2, 7, -9, -7, 10, -7, 10, 0,
            -10, -1, -11, 15, 10, -10, -9, -8, 19, 4, -8, -7, -13, 12, 9, 6, -4, -23, 1, 13,
            18, 4, -18, -16, 7, 22, 10, -17, -11, 8, 17, 13, -10, -13, -15, 3, 22, 7, -14, -21,
            0, 20, 2, -16, -19, 4, 17, 1, 1, -12, -6, 3, 8, 11, -10, -14, -3, 15, 12, -13,
            -11, 10, 5, 1, -8, -7, 9, -2, -1, 1, 0, 4, -6, -1, 1, 0, -1, -7, 9, -1,
            -8, 5, -1, 1, -4, -2, 7, -4, 0, -6, 3, 4, -9, 5, -1, 1, 1, -6, 3, -5,
            2, 7, -4, -4, -12, 7, 16, -7, -7, -10, 7, 6, -1, 5, -15, -4, 7, 7, 5, -17,
            -9, 6, 10, 6, -14, -6, 2, 5, 6, -7, -4, 2, 1, -8, 6, 5, -3, -5, 0, -2,
            1, 5, -3, 4, -14, -3, 7, 14, 4, -19, -6, 5, 15, 8, -17, -10, -2, 13, 16, -8,
            -15, -12, 7, 19, 2, -10, -18, -1, 17, 11, -5, -17, -8, 13, 14, 0, -13, -12, 3, 12,
            3, -3, -15, -2, 12, 5, -2, -11, 0, 3, 3, 1, -6, -5, -5, 10, 9, -10, -13, 4,
            13, 3, -9, -9, 2, 10, 1, -3, -6, -9, 7, 7, 0, -7, -10, 4, 11, 0, -5, -11,
            0, 8, 4, 0, -10, -1, 1, 4, 8, -3, -10, -8, 5, 11, 0, -5, -9, 1, 5, 3,
            1, -7, -7, -2, 8, 11, -3, -20, -4, 18, 9, -9, -14, -2, 10, 5, -3, -5, -2, 0,
            2, 1, -3, -6, 0, 6, 1, -6, -4, 10, 2, -5, -3, -1, 2, 5, 0, -8, -4, -1,
            7, 8, -6, -12, -4, 8, 12, -5, -13, 0, 5, 6, 0, 0, -3, -11, 0, 10, 6, -8,
            -13, 6, 9, 1, -7, -3, 9, -5, -8, 2, 9, 1, -14, -1, 2, 8, 3, -14, -2, 4,
            6, -1, -5, 8, -14, 3, 10, 0, 0, -10, -2, 6, 7, -3, -15, 5, 6, -2, 0, -7,
            1, -3, 3, 8, -3, -6, -4, 9, 5, -8, -6, -9, 6, 13, -2, -5, -15, 7, 17, 1,
            -5, -18, 1, 7, 10, 5, -18, -7, 0, 14, 15, -13, -11, -7, 7, 15, -1, 1, -18, -5,
            13, 7, 4, -19, -5, 5, 6, 12, -7, -6, -8, -2, 16, 3, -2, -15, -5, 15, 1, 3,
            -11, -2, 9, -9, 9, 1, -7, -6, -2, 13, 0, -5, -6, -4, 10, -2, -5, 0, 0, 3,
            -10, 3, 5, -2, 1, -6, 3, -2, -4, 8, 1, -1, -11, -3, 15, 3, -4, -13, -1, 13,
            1, 1, -6, -7, 0, 4, 11, -3, -15, -4, 4, 18, -1, -15, -5, 4, 11, 0, -7, -8,
            -2, 8, 5, 0, -7, -5, 5, 6, 3, -8, -6, 3, 4, 2, -5, -2, -1, 1, 6, -4,
            -4, -4, 4, 9, -4, -6, -2, 6, 6, -5, -3, -7, 0, 4, 2, 4, -11, -6, 6, 12,
            3, -17, -7, 6, 12, 7, -12, -3, -7, -1, 19, 3, 0, -21, -10, 15, 15, 6, -21, -7,
            9, 6, 12, -10, -6, -6, 0, 15, 6, 0, -17, -10, 17, 8, -2, -16, -9, 13, 3, 6,
            -2, -8, -1, -5, 11, 3, -7, -2, -7, 6, 5, -1, -1, -6, 4, 0, -6, 4, -1, -3,
            2, -1, 0, 0, 3, -3, -9, 5, -3, 8, 6, -11, -4, 0, 13, 1, -7, -4, -7, 8,
            7, 0, -4, -13, 7, 10, -1, -4, -9, 4, 3, -1, 3, -5, 0, -3, 0, 9, -9, -2,
            -2, -1, 6, -4, 3, 0, -6, 2, -1, 5, 0, -10, 0, 0, 11, 0, -11, 0, -2, 7,
            1, -8, 0, -6, 7, 5, 0, -1, -14, 6, 7, 2, -3, -15, 5, 3, 4, 2, -10, 1,
            -5, 6, 6, -10, 0, -8, 6, 9, -5, 2, -10, 2, 3, -1, 6, -11, 0, 1, 0, 8,
            -6, 1, -6, -1, 10, -5, 0, -5, 0, 6, -3, 4, -5, -4, 2, 0, 5, -10, -3, 6,
            3, 3, -10, -3, 3, 3, 1, -4, -3, -4, 0, 11, 0, -5, -9, -1, 14, 2, -3, -12,
            -5, 12, 5, 1, -6, -9, 4, 1, 9, -3, -14, -1, 5, 15, 0, -18, 1, 0, 9, 1,
            -9, -1, -7, 7, 6, 0, -8, -8, 9, 7, -3, -9, -4, 11, 2, -2, -3, -2, 3, -1,
            6, 1, -9, -2, -1, 8, 1, -7, -3, 0, 5, 0, -3, 0, -3, 0, 2, 1, 0, -3,
            0, -1, 0, -2, 0, 3, -1, 0, -3, -1, 3, 0, -1, 0, -3, -2, 3, 4, -2, -5,
            -2, 3, 6, -4, -7, -1, 1, 3, 0, 1, -4, -7, 2, 8, 4, -7, -12, 2, 10, 6,
            -4, -9, -1, 4, 2, 1, -1, -6, -4, 4, 7, 1, -7, -6, 4, 5, 0, -4, -4, 2,
            0, 0, 0, -1, 0, -1, 0, -1, 0, 3, 0, -1, -2, -1, 4, 2, 0, -5, -6, 0,
            4, 6, -4, -7, -1, 2, 9, 1, -6, -7, -3, 8, 5, -2, -8, -3, 4, 6, 0, -7,
            0, -4, 0, 8, 3, -6, -9, 1, 12, 1, -5, -7, 0, 8, -5, 0, 0, 0, 0, -4,
            5, 1, -4, -4, -1, 10, 1, -9, -4, 3, 10, -5, -7, 2, 0, -3, -1, 8, 3, -10,
            -7, 3, 13, 1, -10, -6, 0, 8, 3, -2, -3, -7, 0, 5, 7, -1, -15, -1, 9, 9,
            -1, -14, 0, 6, 4, 2, -8, -4, -1, 4, 8, -5, -5, -4, 3, 8, 0, -5, -9, 3,
            12, 0, -5, -10, 3, 10, 1, -2, -12, -4, 10, 8, 0, -12, -4, 3, 7, 6, -4, -9,
            -6, 3, 13, 3, -10, -10, 2, 8, 4, -1, -7, -4, 0, 3, 9, 0, -9, -7, 1, 13,
            3, -7, -9, 1, 6, 2, 0, -5, -1, -2, 1, 5, 0, -2, -6, 2, 8, -3, -3, -4,
            1, 4, -3, 1, 0, -2, -2, -2, 10, 0, -9, -3, 5, 8, -7, -3, 0, 2, 3, -6,
            0, 0, -2, 0, -1, 6, -2, -8, 2, 1, 5, -4, -6, 4, 0, 3, -3, -1, 3, -7,
            0, 2, 4, 1, -12, 0, 4, 4, 1, -8, 0, -3, 3, 7, -1, -2, -9, 0, 9, 4,
            0, -13, -6, 6, 8, 4, -12, -4, 2, 3, 5, -3, -2, -8, -1, 12, 3, -5, -10, 0,
            9, 1, -2, -6, 0, 4, 0, 3, -4, -2, 0, 1, 6, -5, -4, -2, 4, 8, -6, -6,
            0, 5, 6, -6, -2, -2, 0, 4, 1, 2, -6, -4, 2, 6, 1, -9, -3, 2, 4, 3,
            -4, 1, -2, -2, 3, 0, 1, -7, -4, 5, 1, 2, -3, -1, 0, -2, 7, -1, -3, -4,
            0, 7, -1, 0, -2, -1, 1, -3, 4, -1, -4, 2, -3, 7, -1, -5, 6, -4, 1, 0,
            -1, 2, -5, 4, -2, 0, 3, -8, 1, 0, 3, 0, -9, 2, 1, 6, -1, -7, 2, -3,
            4, 2, -3, 0, -9, 5, 6, 0, -1, -10, 4, 6, 0, 0, -9, 1, 2, 3, 4, -8,
            0, 0, -1, 3, -3, 2, -3, -3, 3, 1, 3, -4, -2, 2, -3, 2, 2, -1, -1, -3,
            2, 2, 0, -1, -6, 0, 1, 3, 0, -4, 3, 0, 0, 0, 0, 4, -4, -3, 0, 0,
            8, -1, -2, -4, -4, 7, -1, 4, 0, -13, 0, 7, 11, -2, -13, -6, 3, 16, 0, -13,
            -3, -1, 8, 6, 0, -4, -10, 0, 8, 8, -3, -14, -1, 8, 6, -2, -7, -1, 4, 0,
            0, 1, -1, -4, -1, 7, 2, -4, -4, 1, 5, 0, -6, 0, 2, 3, -1, -2, 0, -1,
            0, 0, 0, 0, -3, 0, 3, 1, -1, -6, 2, 4, 0, -2, -3, 3, 0, 0, 2, -2,
            0, -4, 3, 3, -2, 0, -6, 3, 5, -1, 0, -8, 3, 6, -1, -1, -8, 3, 5, 0,
            2, -9, -4, 1, 7, 6, -12, -7, 0, 11, 9, -9, -7, -5, 7, 10, -3, -5, -9, 1,
            11, 2, 0, -10, -4, 4, 7, 5, -9, -7, 1, 6, 6, -8, -4, 0, 1, 4, -3, -1,
            -1, 0, 5, -2, 0, -6, 0, 7, -4, 2, -3, -4, 6, 0, 0, -6, -1, 6, 0, 0,
            -6, 0, 4, -1, 6, 0, -4, -4, -1, 9, 0, -3, -6, -4, 9, 3, 1, -6, -7, 3,
            1, 6, 0, -6, -3, -2, 10, 5, -6, -7, -5, 10, 6, -3, -5, -7, 6, 6, 1, -1,
            -10, 1, 3, 6, 2, -13, -1, 3, 12, 5, -14, -9, 0, 14, 6, -7, -7, -7, 9, 9,
            0, -3, -15, 1, 13, 6, -3, -19, 1, 12, 9, 0, -18, -4, 9, 9, 6, -13, -10, 1,
            12, 13, -10, -13, -5, 10, 15, -3, -11, -10, 6, 12, 3, -6, -10, 0, 6, 5, 1, -9,
            -6, 4, 5, 5, -4, -7, 0, 4, 5, -2, -4, -1, 0, 3, 0, 0, 0, -3, 0, 2,
            3, 0, -6, -1, 1, 4, 0, -4, 0, -1, 0, 2, 1, 0, -7, -3, 7, 5, -1, -9,
            0, 7, 2, -1, -6, 0, 1, 0, 3, -2, -2, -2, 1, 6, -3, -4, -2, 2, 7, -4,
            -3, -2, 0, 7, -2, -2, -3, 0, 2, 0, 1, -5, -2, 0, 4, 4, -5, -3, -3, 3,
            7, -3, -4, -6, 2, 10, -1, -4, -5, 0, 6, 1, 0, -6, -4, 3, 5, 4, -5, -7,
            -1, 6, 6, -3, -5, -3, 4, 5, -2, 0, -5, -1, 3, 1, 3, -6, -4, 3, 3, 3,
            -6, -2, 3, 0, 0, -1, -2, 1, 1, -3, 1, 0, -1, -3, 6, 0, -4, 0, 0, 2,
            0, -3, 0, 4, 0, -5, 1, 1, 0, -1, -2, 4, 0, -7, -3, 2, 7, -2, -6, 4,
            2, 2, -3, -2, 1, -3, 6, 1, -6, -1, 1, 5, -5, -1, -1, -1, 10, -3, -5, -1,
            0, 6, 1, -4, -4, 0, 7, -1, -1, -3, -3, 6, 0, -1, -1, -3, 4, 0, 1, -1,
            -1, 0, -2, 3, -1, 0, 0, -4, 4, -2, 2, 1, -7, 0, -2, 5, 2, -6, 1, -3,
            4, 4, -2, 0, -7, 0, 7, 0, -1, -7, 1, 5, 1, -1, -5, 0, 2, 1, 1, -4,
            -1, 0, 3, 4, -3, -5, -1, 4, 6, -5, -6, 0, 4, 3, -3, -3, 0, 0, 4, 1,
            -1, -4, -3, 4, 4, 0, -6, -3, 5, 2, 0, -3, -2, 2, 0, 1, 0, -2, 0, -1,
            4, 0, -3, -1, 0, 3, 0, -1, -1, -1, 3, 0, 1, -4, -5, 2, 7, 2, -6, -5,
            3, 2, 6, -1, -13, 2, 5, 5, 1, -12, -2, 6, 6, 3, -10, -7, 5, 9, 2, -11,
            -3, 2, 5, 5, -8, -3, 1, 3, 5, -3, -6, -3, 8, 6, -4, -8, -3, 9, 5, -6,
            -4, -2, 4, 4, 0, -3, -6, 0, 4, 6, -1, -9, 0, 6, 5, -3, -7, 2, 3, 0,
            -1, -1, 0, -1, 0, 2, 0, -2, -1, 1, 1, -1, -2, 1, 2, 0, -4, -1, 4, 2,
            -3, -5, 1, 4, 0, -1, -3, -1, 0, 1, 6, -2, -7, -3, 4, 10, -3, -8, -4, 4,
            7, -2, -3, -1, -4, 1, 10, 0, -7, -6, 1, 9, 2, -5, -6, -1, 6, 3, 0, -3,
            -7, 0, 6, 3, 0, -7, -4, 4, 6, 2, -6, -6, 1, 4, 4, 0, -4, -5, -1, 8,
            5, -2, -8, -6, 5, 8, 4, -10, -8, 2, 6, 6, -2, -7, -5, 1, 9, 5, -7, -9,
            0, 8, 7, -5, -8, 0, 3, 6, -1, -5, 0, 0, 4, 0, -3, -1, -3, 5, 2, -3,
            -1, -2, 5, 1, -2, -2, -3, 4, 2, -1, -2, -1, 1, 0, 3, -1, -3, -2, 0, 6,
            -1, -3, -3, 0, 6, -1, 0, -2, -3, 3, 1, 0, -2, -2, 1, -1, 2, 0, -1, 0,
            -2, 3, 0, -1, 2, 0, 0, -4, 2, 6, -1, -3, -3, 1, 4, 0, 0, -2, -3, 1,
            4, 0, -1, -5, 0, 5, 0, 2, -3, -3, 0, 1, 3, -1, -4, 0, 0, 1, 5, 0,
            -2, -5, 0, 5, 0, 0, -4, -5, 3, 3, 4, -1, -6, -2, 3, 6, 0, -5, -7, 2,
            7, 1, -1, -7, -1, 3, 5, 3, -6, -5, -1, 6, 7, -3, -7, -3, 2, 7, 1, -5,
            -6, -1, 4, 5, 0, -5, -4, 0, 6, 3, -1, -5, -4, 3, 5, 1, -3, -6, 0, 2,
            2, 2, -4, -3, 0, 3, 5, -1, -2, -3, 0, 3, 0, 0, -2, -1, 0, 0, 1, 0,
            0, -3, -3, 3, 1, 1, -3, -3, 1, 0, 5, 0, -5, -1, -2, 5, 2, -2, 0, -4,
            2, 2, 0, 1, -3, 0, 0, 1, 3, -2, -1, -3, 0, 4, 0, 0, -2, -3, 0, 2,
            5, -1, -6, -1, 2, 5, 0, -4, -1, -1, 3, 3, 0, -4, -4, 2, 2, 1, -2, -2,
            1, 0, 3, 0, -3, 1, -1, 1, -1, -4, 3, 0, 2, 0, -4, 1, -1, 2, 1, -4,
            0, -1, 2, 2, -2, 0, -4, 1, 5, 0, -2, -7, 1, 5, 2, 0, -6, -1, 2, 2,
            4, -4, -5, -1, 3, 8, 0, -7, -6, 1, 8, 1, -3, -6, -1, 2, 6, 0, -6, -3,
            -1, 7, 2, -4, -4, -3, 6, 6, 0, -6, -6, 3, 5, -1, -2, -2, 0, 2, 3, 2,
            -1, -5, -2, 4, 2, -2, -5, 0, 4, 2, 1, -2, -2, 0, -1, 2, 0, -1, 0, -1,
            0, 0, 2, 0, -3, 0, -1, 0, 0, 0, 3, -2, -3, 1, 2, 2, -3, -3, 1, 1,
            1, 0, 0, 0, -2, 1, 0, 0, -1, -3, 0, 3, 2, -2, -2, 0, 0, 0, -2, 2,
            0, -3, -3, 4, 6, -4, -3, 0, 1, 3, -1, -1, 1, -3, 0, 3, 3, -1, -6, -1,
            3, 3, -1, -4, 0, 4, 0, 0, 0, 0, -1, -3, 1, 4, -1, -3, 0, 2, 0, -2,
            0, 1, 0, -3, 0, 2, 3, 0, -4, -3, 1, 6, -1, -4, -2, 0, 0, 3, 3, -5,
            -5, 2, 6, 4, -7, -7, 5, 4, 1, -4, -3, 0, 1, 3, -3, -3, 1, 0, 2, 1,
            -3, -1, 0, 2, 1, -1, -2, -3, 3, 3, -2, -3, 0, 2, 0, 0, -1, -2, 1, 1,
            0, 1, -3, 0, 1, 1, 1, -4, -3, 4, 2, 1, -5, 0, 3, 0, 0, -2, 1, -1,
            -1, 2, 0, 3, -4, -1, 4, 0, 1, -4, 0, 3, -1, 1, 0, 1, 0, -6, 4, 6,
            0, -6, -5, 8, 5, -3, -3, -1, 4, -1, 0, 3, -2, -5, -1, 7, 6, -4, -9, 1,
            6, 6, -8, -3, 3, -1, 4, -1, 2, -2, -7, 4, 1, 1, 0, -8, 4, 2, 1, -1,
            -3, 4, -4, 0, 3, -3, 1, -1, 2, 1, -1, 0, -2, 3, 0, -6, 1, 0, 5, -2,
            -6, 3, 3, 3, -4, -5, 4, 2, 1, -2, -4, 3, 0, 3, 0, -6, 0, 2, 5, -3,
            -6, 2, 2, 6, -1, -9, 0, 4, 7, -1, -8, -1, 3, 5, 0, -3, -2, -4, 5, 7,
            -3, -7, -6, 8, 8, -4, -6, -3, 6, 2, 0, 0, -7, 0, 5, 5, -2, -8, 1, 2,
            3, 1, -7, -2, 2, 3, 5, -5, -4, 0, 4, 3, -4, -2, -1, 2, 3, -2, 0, -2,
            0, 3, 0, 0, -1, -3, 1, 2, 0, -4, 0, 2, -1, 0, 0, 0, 1, -4, 1, 4,
            -1, -3, -4, 4, 3, -2, -2, -1, 3, -1, -2, 2, 0, 0, -3, 0, 5, -4, -2, 0,
            3, 4, -5, 1, 0, -1, 0, 0, 6, -3, -6, 1, 4, 5, -4, -6, 1, 3, 3, -2,
            -3, 0, 0, 2, 3, 0, -5, -7, 4, 8, 0, -6, -6, 4, 6, 0, -2, -4, 1, 1,
            0, 3, -2, -2, -3, 1, 6, 0, -3, -5, 1, 5, 0, -2, -1, 1, 0, -1, 2, 1,
            -2, -3, 0, 6, 1, -2, -4, 1, 3, -1, 0, 0, 1, -2, -4, 3, 1, 4, -4, -4,
            4, 0, 2, -2, 1, 1, -6, 0, 2, 5, 0, -8, 2, 2, 3, -4, -6, 6, 0, 2,
            -2, -1, 3, -6, 3, 4, 0, -3, -8, 7, 7, -1, -5, -6, 8, 4, -4, 0, -2, 2,
            0, -1, 4, -1, -3, -3, 3, 7, -7, -4, 0, 6, 3, -8, 0, 4, 0, -2, -4, 4,
            2, -4, -1, 0, 5, -2, -5, 3, 2, 0, -4, 1, 6, -3, -2, -3, 4, 5, -7, 0,
            0, 2, -1, -3, 4, 0, 0, -2, -2, 7, -3, 0, 0, -3, 5, -2, -2, 4, 0, -3,
            -4, 4, 8, -7, -3, -1, 5, 3, -6, 1, -2, 2, 1, 0, 3, -5, -1, 0, 2, 5,
            -5, -3, -2, 2, 7, -4, -1, -2, -1, 4, -1, 2, 0, -4, -3, 4, 7, -4, -6, 0,
            1, 5, 0, -3, -1, 0, 0, 0, 4, -1, -6, -1, 3, 6, -2, -7, 0, 2, 3, 0,
            -2, 1, -2, 0, 1, 0, 1, -3, -3, 3, 2, 1, -4, -1, 3, 0, 0, -2, 1, 3,
            -4, -1, 2, 1, -1, -3, 2, 1, -1, 0, 0, 2, -1, -2, 2, 0, 0, -1, -3, 3,
            1, -1, -1, -1, 0, 0, 3, -1, -1, 0, -2, 4, 3, -3, -3, 0, 4, 3, -2, -5,
            0, 4, 1, -2, -2, 0, 1, 1, 1, 0, -3, 0, 2, 3, -2, -5, 0, 1, 4, -2,
            -4, 2, 0, 2, 0, -2, 1, -3, 1, 2, -1, 0, -4, 2, 2, -1, -1, -3, 1, 1,
            -1, 0, -1, 2, 1, -2, 0, 0, 0, 0, 1, 1, -2, 0, 0, 3, 0, -3, 0, 0,
            2, 0, -1, 0, -2, 1, 1, 0, 0, -2, 0, 0, 0, 3, -1, -1, 0, 0, 1, -1,
            0, 0, -2, 0, 1, 2, 0, -5, 0, 1, 0, 1, -1, 0, -4, 0, 4, 0, 0, -4,
            -1, 1, 2, 4, -5, -3, 1, 0, 4, 0, -3, -3, -1, 4, 1, 0, -6, -1, 6, 0,
            0, -4, -1, 3, 0, 1, -3, -1, 2, -1, 3, -2, -2, 0, 0, 5, -2, -4, 0, 2,
            6, -3, -4, 0, 3, 3, -3, 0, -1, 0, 3, 1, 0, -6, -2, 4, 3, 0, -6, -1,
            3, 1, 0, -4, 0, 1, 0, 1, -1, 0, 0, 0, 3, -1, -1, 1, 0, 0, -1, -3,
            0, 2, 2, -3, -4, 1, 3, 1, -1, -4, 0, 1, 1, 2, -2, -2, 0, 0, 6, -1,
            -3, 0, 1, 2, -1, 0, 0, -1, -1, 0, 1, 0, -1, -2, 2, 2, -1, 0, -2, 1,
            2, -2, 1, -1, 0, 0, -2, 4, 0, -4, 0, 0, 5, -1, -5, 1, 1, 2, 0, -2,
            0, -3, 1, 4, -1, -2, -4, 3, 4, -2, -1, -3, 0, 2, 1, 1, -4, -2, 0, 3,
            2, -3, -2, 0, 1, 1, 0, -1, -2, 0, 2, 1, 0, -3, 0, 2, 0, 1, -3, 0,
            2, -1, 1, -2, 1, 0, -3, 1, 0, 0, 0, -2, 3, -1, -1, 0, 0, 1, -4, -1,
            3, 0, 0, -1, 0, 1, -1, 0, 0, 0, 0, -2, 0, 2, 1, 0, -1, 0, 1, 0,
            0, 0, -1, -1, 0, 3, 1, -2, -3, 0, 3, 1, -1, -3, 0, 2, 1, 1, -2, -1,
            0, -1, 3, 0, -2, -1, -1, 3, 1, -1, -1, -2, 1, 1, 0, 0, -3, 0, 0, 2,
            1, -3, -1, 0, 3, 0, -2, 0, 0, 1, 0, -1, 1, -2, 1, 0, 0, 0, -2, 2,
            1, -2, 0, -1, 2, 0, -2, 0, -2, 2, 1, 0, 0, -3, 1, 1, 1, 0, -2, 0,
            0, 2, 0, -2, 0, 0, 1, 0, 0, -1, -2, 1, 0, 1, 0, -3, 0, 0, 0, 0,
            -1, 0, -1, 0, 3, 0, -1, -2, 0, 1, 0, 0, 0, 0, -1, 0, 2, 0, -1, -2,
            0, 3, 0, 0, -1, 0, 3, -2, 0, 0, -1, 0, -1, 1, 0, -2, 1, 0, 1, -1,
            -2, 2, 0, 0, -1, 0, 2, 0, -1, 0, 1, 0, -2, 0, 0, 1, -1, -1, 1, -1,
            0, 0, 0, 0, -2, 2, 0, 0, 0, -1, 0, 0, 0, 0, -1, 0, 1, -1, -1, 1,
            1, 0, -1, 0, -1, 1, 0, 0, 0, -3, 0, 1, 1, 0, -2, -1, 0, 2, 0, -2,
            0, 0, 0, 0, 0, 0, 0, 0, 0, 1, 0, -1, 0, 0, 0, -1, 0, 0, 0, 0,
            -2, 1, 3, 0, -1, -3, 1, 3, 0, -1, -1, -1, 0, 1, 2, 0, -3, -2, 2, 3,
            0, -3, -3, 2, 2, 0, 0, -2, 0, -1, 0, 4, -2, -2, -1, 1, 4, -3, -1, 0,
            -1, 2, -1, 0, 0, -2, 3, 0, 0, 0, 0, 0, 0, 1, 0, -2, 0, 1, 1, -3,
            -1, 1, 1, 0, -2, 0, 0, 1, 1, -1, 0, 0, 0, 1, -1, 0, -1, -1, 1, 1,
            1, -2, -3, 4, 2, -1, -3, -1, 4, 0, -3, 0, 1, 1, -1, -1, 1, 0, -2, 0,
            3, 0, -3, -1, 2, 2, -1, -2, 0, 1, 0, -2, 0, 1, 0, 0, -1, 1, 1, -3,
            0, 2, 0, 0, -3, 1, 3, -1, -2, -1, 2, 1, -2, 0, 0, 0, 0, 0, 2, 0,
            -4, 0, 3, 1, -1, -2, 0, 1, 0, 0, 0, -2, 0, 0, 1, 0, -1, -2, 0, 2,
            1, -1, -3, -1, 3, 1, -1, -1, 0, 0, 0, 0, 0, -1, -1, 0, 1, 1, 0, -2,
            0, 0, 1, 0, -1, 0, 0, 1, 0, 0, 0, -1, 0, 1, 0, 0, -2, 0, 2, 0,
            0, -1, 0, 0, -1, 0, 1, 0, -2, 0, 0, 1, 0, -2, 0, 0, -1, 0, 0, 1,
            -1, -1, 1, 0, 1, -1, -2, 2, -1, 0, 0, -1, 2, -1, 0, 1, 0, 0, -1, 0,
            0, 0, 0, 0, 0, 0, 0, 1, 0, 0, -1, 0, 0, 0, 1, -2, 0, 0, 0, 2,
            -2, 0, 0, -1, 3, 0, -1, 0, -2, 2, 0, 0, 0, -3, 2, 0, 0, 0, -2, 0,
            0, 0, 1, -1, -1, 0, 1, 0, 0, 0, -1, 0, 0, 0, 1, -2, 0, 0, -1, 1,
            -1, 1, -1, -1, 3, -2, 0, 1, 0, 1, -3, 0, 1, -1, 1, -2, 0, 0, 0, 4,
            -1, -3, 0, 2, 3, -1, -2, -1, 0, 3, 0, -1, -1, 0, 1, 1, 0, -2, -1, 1,
            1, 1, -2, -2, 0, 1, 2, -2, -1, 1, 0, 1, -1, 0, 0, -2, 0, 0, 0, -1,
            -2, 3, 0, -1, -1, 0, 2, 0, -1, 0, 0, 0, -2, 0, 1, 0, 0, -1, 0, 1,
            -1, 0, 0, 0, 0, -1, 1, 1, 0, -1, -1, 1, 0, -1, 0, 0, 0, 0, -1, 0,
            0, 0, 0, 0, 0, -1, 0, 0, 1, 0, -2, 0, 0, 0, 0, -2, 0, 1, 0, 0,
            -1, 0, 0, 0, 1, -1, -1, 0, 1, 0, 0, 0, -1, 1, 1, 0, 0, -3, 1, 1,
            0, 0, -1, 0, 0, 0, 1, -1, -1, 0, 1, 2, -2, -1, 0, 0, 0, -1, 0, 0,
            0, 0, 0, 0, 0, 0, 1, 0, 0, -1, 0, 1, 0, -1, 0, 0, 1, 0, -1, 0,
            0, -1, 0, 0, 0, 0, -1, 0, 0, 0, 0, -1, 1, 0, -1, 0, 0, 0, -1, -1,
            2, 0, -2, 0, 1, 1, -1, -1, 1, 0, -1, 0, 0, 0, 0, -2, 0, 1, 0, 0,
            -3, 0, 2, 0, 0, -2, 0, 0, -1, 1, 0, -1, -2, 0, 4, 0, -3, -1, 0, 2,
            0, -2, 0, 0, 0, 0, 1, 0, -1, 0, 0, 0, -1, -1, 0, 0, 0, -1, -1, 1,
            0, 0, -3, 0, 3, 0, -1, -1, 0, 1, -1, 0, 1, -1, -1, 0, 3, 0, -3, -1,
            1, 2, 0, -1, -1, 0, 1, 0, 0, 0, 0, 0, -1, 2, 0, -3, 0, 0, 3, 0,
            -4, 0, 0, 1, 0, -1, 1, -1, 0, 0, 1, 1, -3, -1, 1, 1, 0, -3, 0, 1,
            0, 0, 0, 1, -1, -1, 0, 0, 1, -2, -1, 1, 0, 0, -1, 0, 1, 0, 0, -1,
            1, 0, -1, 0, 0, 1, -1, -1, 0, 0, 0, 0, 0, 0, -1, 0, 1, 0, -1, -2,
            0, 1, 0, 0, -1, 0, 0, 0, 0, -1, 0, 0, 0, 0, -1, 0, 0, 0, 0, 0,
            0, 0, 0, 1, -1, 0, 0, 0, 0, -1, 0, 0, 0, 0, 0, -1, 0, 1, 0, -1,
            0, 0, 0, 0, 0, 0, -2, 0, 2, 1, -2, -3, 1, 1, 0, -1, -1, 0, 0, 0,
            0, 0, -1, 0, 0, 1, 0, 0, -1, 0, 1, 0, -1, -1, 0, 1, -1, 0, 0, 0,
            0, -1, 1, 0, -1, 0, 0, 1, -1, -1, 1, 0, 0, 0, 0, 0, 0, 0, 0, 0,
            0, 0, 0, 0, 0, 0, 0, 0, 0, 0, -1, -1, 0, 1, 0, -1, 0, 1, 0, 0,
            0, 0, 0, -1, 0, 0, 0, 0, -1, 1, 0, 0, 0, -1, 0, 0, -1, 0, -1, 0,
            0, 0, 0, 0, 0, 0, 0, 0, 0, -1, 0, 1, 0, 0, 0, 0, 0, 0, 0, 0,
            -2, 0, 0, 1, 0, -1, 0, 0, 0, 0, -1, -1, 0, 0, 0, -1, -1, 1, 0, 0,
            0, 0, 0, 0, 0, 0, -1, 0, 0, 1, 0, -1, 0, 0, 1, -1, 0, 0, -1, 1,
            0, 0, 0, -1, 1, 0, 0, 0, 0, 1, 0, -1, 0, 0, 0, 0, 0, 0, 0, 0,
            0, 0, 0, 0, 0, 0, 0, -1, 0, 0, 0, 0, -1, 0, 0, 0, 0, -1, 0, 0,
            0, 1, 0, -1, 0, 0, 1, 0, -1, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0,
            0, 0, 0, 0, -2, 0, 1, 0, 0, -1, 0, 0, 0, 0, -1, 0, 0, 0, 0, 0,
            -1, 0, 0, 1, 0, -2, 0, 0, 1, 0, -1, 0, 0, 0, 0, 0, 0, 0, 0, 0,
            0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, -1, 0, 0, 0, 0, 0, 0, 0, 0,
            0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, -1, -1,
            0, 1, 0, -1, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0,
            0, 0, 0, 0, 0, 0, 0, 0, -1, 0, 0, 0, 0, -1, 0, 0, 0, 1, 0, 0,
            0, 0, 2, 0, 0, 0, 0, 1, 0, 0, 0, -2, 0, 0, 1, 0, -2, 1, 0, 0,
            1, -1, 0, -1, 0, 1, 0, -1, -1, 0, 0, 0, 0, -1, 0, 0, 1, 0, -1, 0,
            0, 1, 0, 0, 0, -1, 0, 0, 0, 0, 0, 0, 0, -1, 0, 0, 0, 0, -1, 0,
            0, 0, 0, 0, 0, 0, 0, 1, 0, 0, -1, 0, 1, 0, 0, -1, 0, 0, 0, 0,
            0, -1, 0, 0, 1, 0, 0, 0, 0, 0, 0, 0, 0, -1, 0, 0, 1, 0, -1, 0,
            0, 1, 0, 0, 0, -1, 0, 1, 0, -1, 0, 0, 0, 1, 0, -1, -1, 0, 1, 0,
            -1, 0, 0, 0, 0, 0, 0, -1, 0, 0, 0, -1, 0, 0, 0, 0, 0, 0, 0, 0,
            0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, -1, 0,
            0, 0, 0, -1, 0, 0, 0, 0, 0, 0, 0, 0, 1, 0, -1, 0, 0, 0, 0, 0,
            0, 0, 0, 1, 0, 0, -1, 0, 1, 0, 0, 0, 0, 0, 0, 0, 0, -1, 0, 0,
            0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0,
            0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0,
            0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0,
            0, 0, 0, 0, 0, 0, 0, 0,
        };
    }

    private static byte[] wave167() {
        return new byte[] {
            1, -4, 7, -6, 1, 0, 0, 1, 2, -11, 11, 0, -11, 19, -27, 23, 10, -31, 16, 3,
            -17, 16, -14, -8, 22, 10, 30, 17, -4, 9, -5, 16, -29, 9, 0, 2, -19, 1, 24, -5,
            16, -26, 12, 2, 4, -19, -11, 5, 12, -6, 2, 2, 10, 14, -2, -22, -1, 0, -13, 2,
            -4, 15, 11, 0, 17, -24, 8, 4, -20, -10, 2, 4, 2, 10, 2, 1, 0, 7, -2, -26,
            6, 4, -12, 6, -2, 15, 1, 12, -14, -6, 12, -10, -17, 10, 3, -4, 9, 1, -4, 10,
            -7, -1, -1, -6, 3, -1, -4, 4, 8, -2, -7, 8, 2, -6, 0, -4, -1, 8, 0, -8,
            5, 1, 4, -1, -5, 1, 4, -6, 0, -4, -1, 3, 3, 0, -2, 3, 2, -3, -1, 1,
            -2, -3, -2, 3, 1, 2, 0, -1, 1, 5, -2, -7, -3, -1, 4, -1, -1, 3, -2, 17,
            -6, -5, -8, 0, 8, -19, 0, 3, 7, 7, 9, -6, 4, -13, -4, 3, -27, 11, 13, 2,
            20, -24, 16, 0, -8, -5, -22, 18, -12, 14, 2, 3, 0, 3, 14, -20, -15, -5, 20, -8,
            -8, 7, 10, 10, 1, -18, -5, 1, 9, -8, -10, 0, 14, 13, -21, 5, 7, 0, -7, -5,
            -5, 4, 10, -1, -12, 4, 9, -2, -3, 1, -18, 24, -9, -1, 1, -8, 18, -2, -1, -16,
            14, 0, -9, 2, -3, 2, 10, -5, -3, 2, 1, -8, 15, -10, -15, 19, 5, -5, -8, 1,
            14, -5, -16, 5, 5, -1, 6, -16, 16, -1, -4, 1, -4, -1, 0, 3, -7, 2, 6, 0,
            0, 0, -4, -2, 0, 0, -4, 2, 4, 0, 3, -4, -2, 4, -2, -3, 0, -6, 11, 0,
            -6, 4, -1, 0, 1, -2, -4, 2, 5, -5, 0, -1, 2, 2, -1, -3, 0, 5, -2, -1,
            -3, -1, 7, -4, 0, 0, 1, 2, -2, 0, -3, 2, -2, 0, -1, -1, 2, 1, 0, 0,
            -1, 1, -1, 0, -2, 0, 3, -1, 0, 0, 0, 1, 0, 0, 1, -4, 7, -6, 1, 0,
            0, 1,
        };
    }

    private static byte[] wave168() {
        return new byte[] {
            0, 3, 3, 5, 4, 6, 13, 12, 17, 14, 13, 11, 7, 8, 10, 5, 6, 13, 12, 3,
            0, -6, -7, -4, -8, -12, -15, -17, -23, -28, -31, -30, -26, -19, -17, -17, -16, -12, -10, -13,
            -16, -16, -16, -10, -6, -2, -2, -1, -1, 0, 0, 1, 0, 7, 15, 19, 19, 19, 16, 21,
            28, 31, 31, 31, 25, 22, 26, 27, 26, 27, 23, 19, 10, 19, 10, 7, -17, -5, 2, -31,
            -28, -31, -28, -31, -27, -27, -24, -25, -22, -23, -15, -10, -4, -4, -3, -1, 5, 10, 17, 22,
            29, 31, 30, 26, 25, 20, 17, 13, 12, 7, 0, -8, -15, -19, -20, -23, -23, -23, -19, -16,
            -15, -16, -13, -10, -5, -3, -1, 0, 3, 5, 8, 10, 13, 14, 14, 14, 12, 8, 5, 4,
            3, 3, 6, 9, 13, 17, 20, 21, 19, 17, 16, 13, 11, 9, 5, 0, -2, -4, -2, 0,
            3, 5, 6, 6, 6, 5, 6, 8, 7, 3, 0, -3, -4, -3, -2, 0, 2, 4, 3, 1,
            -1, -3, -4, -4, -2, 0, 0, 0, 0, 0, 2, 3, 3, 2, 0, -2, -4, -6, -7, -9,
            -10, -11, -12, -12, -13, -11, -9, -5, 0, 3, 5, 6, 5, 2, 0, -1, -3, -5, -6, -7,
            -7, -7, -7, -6, -5, -2, 0, 1, 2, 3, 4, 5, 5, 6, 7, 8, 7, 6, 5, 4,
            3, 4, 5, 7, 8, 7, 6, 5, 5, 5, 6, 7, 8, 8, 7, 6, 4, 1, 0, -3,
            -4, -5, -5, -4, -3, -2, -1, 0, 0, 0, 0, 0, 1, 2, 2, 2, 3, 2, 1, 0,
            -2, -4, -5, -6, -5, -4, -2, 0, 1, 4, 6, 7, 7, 5, 3, 0, -2, -3, -4, -5,
            -6, -7, -8, -8, -8, -6, -5, -4, -3, -2, 0, 0, 1, 2, 2, 2, 1, 0, 0, -1,
            -1, -2, -3, -3, -4, -5, -5, -4, -4, -3, -2, 0, 0, 1, 2, 2, 2, 1, 0, 0,
            0, 0, 0, 0, 0, 0, 1, 3, 4, 6, 6, 6, 6, 5, 5, 5, 5, 5, 4, 2,
            0, 0, -1, -2, -1, 0, 1, 3, 5, 7, 8, 8, 8, 7, 7, 6, 5, 3, 1, 0,
            -3, -5, -6, -7, -7, -7, -6, -5, -5, -4, -4, -3, -3, -2, -1, -1, -1, -1, -1, 0,
            0, 0, 0, 0, 0, -1, -2, -3, -5, -5, -6, -5, -4, -3, -1, 0, 0, 0, 1, 1,
            1, 1, 1, 1, 1, 1, 1, 1, 0, 0, 0, 0, 0, 0, 0, 0, 0, -1, -1, -1,
            -1, -1, -1, 0, 0, 0, 0, 0, 0, 0, 1, 2, 3, 4, 5, 6, 7, 6, 6, 5,
            4, 2, 1, 0, -1, -2, -3, -4, -3, -3, -2, -1, 0, 0, 1, 2, 3, 4, 4, 5,
            6, 6, 6, 5, 4, 3, 2, 1, 0, 0, 0, -1, 0, 0, 0, 0, -1, -2, -3, -3,
            -3, -3, -3, -4, -5, -5, -5, -5, -5, -5, -4, -4, -3, -2, -1, -1, -1, -2, -3, -3,
            -3, -3, -3, -2, -2, -2, -1, -1, 0, 0, 0, 0, 1, 3, 4, 5, 5, 5, 5, 5,
            4, 3, 3, 3, 2, 2, 2, 1, 1, 1, 0, 0, 0, 0, 0, 1, 2, 2, 3, 3,
            3, 2, 1, 1, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, -1, -1, -2,
            -2, -2, -2, -2, -1, -1, 0, 0, 0, 0, 0, 0, 0, -1, -2, -2, -3, -3, -2, -1,
            0, 0, 1, 2, 2, 2, 2, 2, 1, 1, 0, 0, 0, -1, -1, -2, -3, -3, -3, -3,
            -3, -3, -2, -1, 0, 0, 0, 0, 0, 0, 0, 0, -1, -1, -1, -1, -2, -2, -1, -1,
            0, 0, 1, 2, 3, 3, 4, 5, 5, 5, 5, 4, 4, 3, 3, 2, 2, 1, 1, 1,
            1, 1, 1, 1, 2, 2, 3, 3, 3, 2, 1, 0, 0, -1, -2, -4, -4, -5, -4, -4,
            -3, -2, 0, 0, 1, 2, 2, 3, 2, 1, 0, 0, -1, -2, -3, -4, -4, -4, -4, -4,
            -3, -2, -1, -1, 0, 0, 0, 0, 0, -1, -1, -1, -2, -1, -1, -1, 0, 0, 0, 0,
            0, 0, 1, 1, 2, 2, 2, 3, 3, 3, 2, 1, 1, 0, 0, 0, 0, 0, 0, 0,
            0, 0, 0, 0, 0, 0, 0, 0, 0, 1, 1, 1, 0, 0, 0, 0, 0, 0, 0, 0,
            0, 1, 2, 2, 3, 4, 4, 3, 3, 3, 3, 2, 1, 1, 1, 0, 0, -1, -1, -1,
            -2, -1, -1, -1, 0, 0, 0, 1, 1, 0, 0, 0, 0, 0, 0, 0, 0, -1, -1, -1,
            -2, -2, -3, -3, -3, -3, -2, -2, -1, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0,
            -1, -1, -1, -1, 0, 0, 0, 0, 0, 1, 1, 1, 1, 1, 1, 0, 0, 0, 0, 0,
            0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0,
            0, 0, 0,
        };
    }

    private static byte[] wave169() {
        return new byte[] {
            0, 0, 1, 15, 16, 14, 10, 11, 15, 17, 14, 12, 15, 13, 13, 5, 0, 3, 13, 16,
            11, -2, -7, 0, 4, -2, -6, -2, -3, -9, -9, -11, -12, -15, -13, -15, -18, -26, -29, -30,
            -29, -30, -28, -29, -23, 0, -26, -29, -29, -28, -25, -22, -19, -17, -14, -14, -13, -17, -17, -11,
            -1, 4, 11, 12, 17, 16, 23, 21, 31, 9, 7, 31, 26, 31, 28, 31, 28, 30, 28, 30,
            28, 29, 28, 29, 28, 29, 28, 29, 28, 28, 25, 24, 20, 17, 12, 8, 3, 0, -1, -3,
            -7, -11, -14, -16, -19, -21, -24, -25, -26, -26, -28, -29, -30, -29, -29, -29, -29, -29, -29, -29,
            -29, -28, -26, -24, -23, -22, -20, -19, -16, -13, -10, -7, -5, -4, -3, -1, 0, 2, 4, 5,
            7, 10, 12, 15, 17, 19, 20, 21, 21, 23, 24, 25, 26, 27, 29, 29, 28, 27, 26, 25,
            24, 24, 23, 23, 23, 21, 19, 17, 14, 12, 10, 9, 7, 5, 3, 1, 0, 0, 0, -1,
            -2, -3, -4, -5, -6, -7, -7, -8, -8, -9, -10, -11, -12, -14, -15, -16, -18, -19, -20, -21,
            -22, -22, -22, -23, -23, -24, -25, -25, -25, -24, -23, -21, -21, -20, -19, -17, -17, -15, -13, -11,
            -8, -4, -1, 1, 4, 6, 7, 9, 10, 12, 14, 17, 18, 20, 22, 24, 25, 26, 26, 27,
            28, 29, 29, 29, 29, 29, 28, 28, 27, 26, 24, 23, 21, 20, 18, 16, 14, 11, 8, 4,
            1, 0, -3, -6, -8, -11, -13, -15, -17, -19, -20, -20, -21, -21, -21, -22, -22, -22, -21, -21,
            -20, -20, -19, -19, -19, -18, -18, -18, -18, -18, -18, -18, -17, -17, -17, -16, -15, -14, -12, -10,
            -8, -6, -4, -2, 0, 0, 2, 4, 6, 8, 9, 11, 12, 14, 16, 18, 20, 21, 22, 22,
            22, 22, 22, 22, 22, 21, 21, 21, 21, 21, 20, 20, 19, 18, 18, 17, 16, 15, 14, 12,
            11, 9, 8, 6, 5, 3, 1, 0, -1, -3, -5, -7, -9, -11, -12, -13, -15, -16, -17, -18,
            -19, -21, -22, -23, -24, -24, -24, -24, -23, -23, -22, -22, -21, -21, -19, -18, -17, -16, -15, -15,
            -14, -13, -12, -11, -10, -9, -7, -6, -4, -2, 0, 1, 3, 6, 8, 10, 13, 15, 16, 18,
            20, 22, 23, 24, 25, 26, 27, 28, 28, 29, 29, 29, 29, 28, 26, 25, 23, 21, 19, 17,
            15, 13, 11, 9, 6, 4, 1, 0, -2, -4, -7, -9, -11, -13, -15, -16, -17, -18, -19, -20,
            -20, -20, -21, -21, -22, -22, -23, -23, -23, -24, -24, -23, -23, -22, -22, -21, -19, -18, -17, -15,
            -14, -12, -11, -9, -7, -5, -2, 0, 2, 4, 6, 8, 9, 11, 12, 13, 14, 15, 16, 16,
            16, 17, 17, 17, 17, 17, 17, 17, 18, 18, 18, 18, 19, 19, 19, 19, 18, 18, 18, 17,
            17, 16, 15, 13, 12, 11, 9, 7, 5, 3, 1, 0, -2, -4, -6, -8, -10, -12, -13, -15,
            -16, -18, -19, -19, -21, -21, -21, -21, -21, -21, -20, -20, -19, -19, -18, -18, -18, -17, -17, -16,
            -16, -15, -14, -13, -13, -12, -10, -9, -8, -6, -5, -3, -1, 0, 2, 4, 5, 7, 9, 11,
            13, 15, 17, 18, 19, 21, 22, 22, 22, 23, 22, 22, 21, 21, 20, 19, 19, 18, 17, 17,
            16, 15, 14, 13, 12, 11, 10, 9, 7, 6, 4, 3, 2, 0, 0, -2, -3, -5, -7, -9,
            -10, -12, -14, -16, -17, -19, -20, -21, -22, -23, -23, -23, -23, -23, -23, -22, -22, -21, -21, -20,
            -18, -17, -16, -14, -13, -11, -9, -7, -5, -4, -2, -1, 0, 1, 3, 4, 6, 7, 8, 10,
            11, 11, 12, 13, 14, 15, 16, 16, 17, 17, 17, 17, 17, 18, 17, 18, 17, 18, 17, 17,
            16, 16, 15, 14, 13, 12, 11, 10, 8, 7, 5, 3, 2, 0, 0, -1, -3, -4, -5, -6,
            -7, -8, -9, -9, -10, -11, -11, -12, -12, -12, -13, -13, -14, -14, -15, -15, -16, -16, -16, -17,
            -17, -17, -17, -16, -16, -15, -15, -14, -13, -12, -11, -10, -8, -7, -5, -3, -1, 0, 2, 4,
            6, 8, 10, 11, 13, 14, 15, 16, 17, 17, 17, 18, 18, 17, 17, 17, 17, 16, 16, 15,
            15, 14, 14, 13, 13, 12, 11, 11, 10, 9, 8, 7, 6, 5, 4, 3, 1, 0, 0, -2,
            -3, -5, -7, -8, -9, -11, -12, -13, -13, -14, -14, -15, -15, -15, -15, -15, -15, -15, -14, -14,
            -13, -13, -12, -12, -11, -11, -10, -10, -9, -9, -9, -8, -8, -7, -6, -6, -5, -4, -2, -1,
            0, 1, 3, 4, 6, 7, 9, 10, 12, 13, 14, 15, 16, 16, 17, 17, 18, 18, 18, 18,
            17, 17, 16, 15, 14, 13, 12, 12, 10, 9, 8, 6, 5, 4, 2, 1, 0, -1, -2, -3,
            -4, -5, -6, -7, -7, -8, -9, -9, -10, -10, -11, -11, -11, -12, -12, -12, -13, -13, -13, -12,
            -12, -12, -11, -11, -10, -10, -9, -9, -8, -7, -7, -6, -5, -5, -4, -3, -2, -1, 0, 0,
            1, 2, 3, 4, 5, 5, 6, 7, 7, 8, 8, 9, 9, 9, 10, 10, 11, 11, 11, 11,
            11, 12, 12, 11, 11, 11, 11, 10, 10, 9, 9, 8, 8, 7, 6, 5, 4, 3, 2, 0,
            0, -1, -2, -3, -4, -5, -6, -7, -8, -9, -9, -10, -10, -10, -10, -10, -11, -10, -10, -10,
            -9, -9, -8, -8, -7, -7, -6, -6, -6, -6, -6, -5, -5, -5, -5, -5, -5, -4, -4, -3,
            -2, -2, -1, 0, 0, 0, 1, 2, 3, 4, 5, 6, 7, 8, 9, 9, 9, 10, 10, 10,
            11, 11, 10, 11, 10, 10, 10, 10, 9, 9, 9, 8, 8, 8, 7, 7, 6, 5, 5, 4,
            3, 2, 1, 0, 0, -1, -2, -3, -4, -5, -6, -7, -8, -9, -9, -10, -10, -11, -11, -11,
            -11, -11, -11, -11, -10, -10, -10, -9, -9, -8, -8, -7, -6, -5, -4, -3, -2, -2, -1, 0,
            0, 0, 0, 1, 1, 2, 2, 3, 3, 4, 4, 5, 5, 6, 6, 7, 7, 7, 7, 8,
            8, 8, 8, 8, 8, 8, 7, 7, 8, 7, 7, 7, 7, 6, 6, 6, 6, 5, 5, 4,
            4, 3, 2, 2, 1, 0, 0, 0, -1, -2, -2, -3, -4, -4, -5, -5, -6, -7, -7, -8,
            -8, -8, -9, -9, -9, -9, -9, -9, -8, -8, -8, -8, -7, -7, -6, -6, -6, -5, -5, -4,
            -4, -3, -3, -2, -1, 0, 0, 0, 1, 2, 3, 4, 4, 5, 6, 7, 7, 8, 8, 9,
            9, 9, 9, 9, 8, 8, 8, 8, 8, 7, 7, 6, 6, 6, 5, 5, 5, 4, 4, 4,
            4, 3, 3, 2, 2, 2, 1, 0, 0, 0, 0, -1, -1, -2, -3, -3, -4, -5, -5, -6,
            -7, -7, -8, -8, -8, -8, -9, -9, -9, -9, -8, -8, -8, -8, -7, -7, -6, -6, -5, -5,
            -5, -4, -3, -3, -2, -2, -1, 0, 0, 0, 0, 1, 2, 3, 3, 4, 4, 5, 5, 6,
            6, 7, 7, 8, 8, 8, 8, 8, 8, 8, 8, 8, 8, 7, 7, 7, 6, 6, 5, 5,
            4, 3, 3, 2, 1, 1, 0, 0, 0, 0, -1, -1, -1, -2, -2, -2, -3, -3, -3, -4,
            -4, -4, -5, -5, -5, -5, -6, -6, -6, -6, -6, -6, -6, -7, -6, -7, -6, -7, -7, -6,
            -6, -6, -6, -5, -5, -5, -4, -4, -3, -2, -1, -1, 0, 0, 1, 2, 2, 3, 4, 5,
            6, 6, 7, 7, 8, 8, 8, 8, 8, 8, 8, 8, 8, 7, 7, 7, 6, 6, 6, 5,
            5, 5, 4, 4, 3, 3, 2, 2, 1, 1, 0, 0, 0, 0, -1, -2, -2, -3, -4, -4,
            -5, -5, -5, -6, -6, -6, -6, -6, -6, -6, -6, -5, -5, -5, -5, -4, -4, -4, -3, -3,
            -3, -3, -3, -3, -3, -3, -2, -3, -2, -2, -2, -2, -2, -2, -1, -1, 0, 0, 0, 0,
            1, 2, 2, 3, 4, 4, 5, 5, 6, 6, 7, 7, 7, 7, 7, 7, 7, 6, 6, 6,
            5, 5, 4, 4, 3, 3, 3, 2, 2, 1, 0, 0, 0, 0, 0, 0, -1, -1, -1, -2,
            -2, -2, -3, -3, -3, -3, -3, -4, -4, -4, -5, -4, -5, -5, -5, -5, -5, -5, -4, -4,
            -4, -4, -3, -3, -3, -2, -2, -2, -2, -1, -1, -1, -1, 0, 0, 0, 0, 0, 0, 0,
            0, 0, 0, 0, 0, 1, 1, 1, 2, 2, 2, 2, 3, 3, 3, 4, 4, 4, 5, 5,
            5, 5, 5, 5, 5, 5, 5, 5, 5, 4, 4, 3, 3, 2, 2, 1, 1, 0, 0, 0,
            -1, -1, -2, -2, -3, -3, -3, -4, -4, -4, -4, -4, -4, -4, -4, -4, -4, -4, -4, -3,
            -4, -3, -3, -3, -3, -3, -3, -3, -3, -3, -3, -3, -3, -2, -2, -2, -1, -1, -1, 0,
            0, 0, 0, 0, 1, 2, 2, 2, 3, 3, 3, 3, 3, 4, 4, 4, 4, 3, 4, 3,
            3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 2, 2, 2, 2, 2, 1, 1,
            0, 0, 0, 0, 0, -1, -1, -2, -2, -3, -3, -4, -4, -5, -5, -5, -5, -5, -5, -5,
            -5, -5, -4, -4, -4, -3, -3, -2, -2, -1, -1, -1, -1, 0, 0, 0, 0, 0, 0, 0,
            0, 0, 0, 0, 0, 0, 0, 0, 0, 1, 1, 1, 1, 2, 2, 2, 3, 3, 3, 3,
            3, 3, 3, 3, 3, 3, 3, 2, 2, 2, 2, 2, 1, 1, 1, 1, 1, 1, 0, 0,
            0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, -1, -1, -1, -1, -2, -2, -2, -3, -3,
            -3, -3, -4, -4, -4, -4, -4, -4, -4, -4, -4, -4, -4, -3, -3, -3, -2, -2, -2, -1,
            -1, 0, 0, 0, 0, 0, 0, 1, 1, 1, 1, 2, 2, 2, 2, 2, 2, 2, 2, 2,
            2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 1, 1, 1,
            1, 1, 0, 0, 0, 0, 0, 0, 0, -1, -1, -1, -1, -2, -2, -2, -2, -2, -2, -2,
            -2, -2, -2, -2, -2, -2, -2, -2, -2, -2, -2, -2, -2, -2, -2, -2, -2, -2, -2, -2,
            -2, -2, -1, -2, -1, -1, -1, -1, 0, 0, 0, 0, 0, 0, 1, 1, 1, 2, 2, 2,
            2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 1, 1, 1, 1, 1, 0, 0, 0, 0, 0,
            0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0,
            -1, -1, -1, -1, -1, -1, -2, -2, -2, -2, -2, -2, -2, -2, -2, -2, -2, -2, -2, -2,
            -2, -2, -2, -2, -2, -2, -2, -2, -2, -2, -1, -1, -1, -1, 0, 0, 0, 0, 0, 0,
            1, 1, 1, 2, 2, 2, 2, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 2, 2,
            2, 2, 1, 1, 0, 0, 0, 0, 0, 0, 0, 0, 0, -1, -1, -1, -1, -1, -1, -1,
            -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1,
            -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, 0, 0, 0, 0, 0, 0, 0, 0,
            0, 0, 0, 1, 1, 1, 1, 1, 1, 2, 1, 1, 2, 2, 2, 2, 2, 2, 2, 2,
            1, 2, 1, 1, 1, 1, 1, 1, 1, 0, 0, 0, 0, 0, 0, 0, 0, 0, -1, -1,
            -1, -1, -1, -2, -2, -2, -2, -2, -2, -2, -2, -2, -2, -2, -1, -1, -1, -1, -1, -1,
            -1, 0, -1, 0, -1, 0, -1, 0, -1, 0, -1, 0, -1, -1, 0, 0, 0, 0, 0, 0,
            0, 0, 0, 0, 0, 0, 1, 1, 1, 1, 1, 1, 2, 2, 2, 2, 2, 2, 2, 2,
            1, 2, 1, 1, 1, 1, 1, 1, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0,
            -1, -1, -1, -1, -1, -1, -1, -1, -2, -2, -2, -1, -1, -2, -1, -2, -1, -1, -1, -1,
            -1, -1, -1, -1, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0,
            0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0,
            1, 0, 1, 0, 1, 0, 1, 0, 1, 0, 1, 0, 1, 0, 0, 0, 0, 0, 0, 0,
            0, 0, 0, 0, 0, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1,
            -1, -1, -1, -1, -1, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0,
            0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0,
        };
    }

    private static byte[] wave170() {
        return new byte[] {
            -6, -13, -16, -16, -19, -10, 31, 26, 23, 8, -4, 0, -8, -1, -2, -8, 3, 0, 4, -2,
            12, 14, 2, 7, 8, -13, -5, 16, 16, 7, 10, 9, 5, 0, 5, 2, 0, -3, 0, -5,
            -12, -21, -20, -15, -13, -9, -2, -2, 2, 0, 0, 1, 0, 13, 16, 23, 30, 18, 9, 4,
            -3, -3, -6, -10, -8, 0, -4, -6, -2, 0, -2, -4, -5, -11, -11, -8, -5, -5, -9, -7,
            0, 0, -2, 4, 2, 4, -1, -13, -14, -11, -9, 4, 21, 17, 11, 16, 22, 20, 13, 0,
            0, -1, -4, -3, 0, 1, -4, -2, 6, 0, 1, 1, -10, -18, -15, -17, -15, -7, 0, 4,
            5, 4, 0, 1, 5, 1, 0, 7, 12, 8, 2, -2, -1, -2, -2, -4, 0, 7, 2, 3,
            4, 4, 1, 0, -5, -10, -5, -9, -13, -8, -2, -3, -8, -9, -10, -4, -8, -7, -2, 0,
            -2, 0, 5, 9, 9, 11, 18, 12, 6, 0, 2, 3, 5, 6, 2, 5, 1, -4, -6, -14,
            -6, -1, -8, -10, -14, -12, -12, 1, 14, 13, 18, 10, 3, 3, -3, -4, -7, -16, -22, -21,
            -5, 2, 5, 8, 14, 13, 12, 13, 5, -1, -1, 0, -7, -7, -3, -1, -1, 2, 2, -4,
            -6, -8, -6, -3, -5, -11, -10, -4, -5, -7, -6, 0, 4, 5, 7, 6, 5, 9, 16, 11,
            9, 8, 5, -3, -3, 0, 0, -5, -3, -3, -9, -8, -4, -1, 2, 4, 0, -3, -3, -4,
            -2, -4, -4, -1, -3, -3, -4, -4, 0, 0, 5, 11, 5, -2, -4, 0, -3, -2, -4, -3,
            2, 7, 4, 2, 3, 6, 9, 10, 7, 0, -2, -9, -21, -24, -18, -13, -9, -6, -1, -2,
            -1, 8, 13, 12, 10, 4, 0, -3, -7, -3, 4, 8, 8, 12, 6, 2, 6, 7, 9, 8,
            0, -9, -10, -3, -2, 0, 4, 3, -4, -10, -12, -6, 0, 2, 0, -4, -9, -12, -14, -5,
            -2, -3, 1, 0, -3, -1, 0, 4, 12, 11, 6, 6, 10, 8, 3, 2, 1, 2, -4, -5,
            -7, -12, -6, -4, 0, 4, 2, 0, -1, -2, -2, -2, -1, 0, -1, -2, -7, -8, -5, -1,
            0, 2, 9, 11, 7, 3, 6, 4, 0, 0, 2, 4, 1, 0, 2, 6, 7, 9, 8, 2,
            -2, -3, -6, -11, -11, -10, -10, -9, -11, -10, -8, -3, 2, 0, -1, -5, -5, -2, 1, 6,
            5, 4, 3, 3, 2, 3, 5, 6, 8, 7, 8, 2, -2, 0, 0, -1, -2, -5, -8, -8,
            -5, 0, 5, 2, 1, 3, 1, 0, -3, -1, 2, 4, 0, -1, -4, -11, -10, -6, 1, 7,
            4, 4, 8, 10, 11, 11, 7, 5, 3, 0, -3, -5, -4, -1, 0, -2, -3, -2, -2, -3,
            -5, -8, -9, -8, -8, -6, -4, -3, -2, 0, 2, 2, 4, 5, 2, 0, 2, 3, 3, 4,
            6, 3, 0, 2, 2, 2, 2, 2, 3, 3, 6, 5, 3, 0, -3, -4, -7, -4, 0, -2,
            -4, -5, -4, -2, -1, -2, -3, -2, 1, 5, 8, 6, 3, 2, 0, 0, 2, 4, 4, 2,
            0, 0, 0, 1, 2, 0, -2, -1, 0, -1, 0, 0, -4, -6, -8, -8, -8, -4, 0, 2,
            5, 3, 0, -3, -5, -3, 0, -3, -5, 0, 2, 4, 7, 10, 13, 10, 3, 1, 3, 2,
            0, 4, 5, 2, 0, -2, -2, 0, 2, 4, 3, -2, -8, -10, -11, -8, -3, -2, -2, -2,
            0, -1, 0, 2, 4, 4, 5, 5, 3, 0, 0, 2, 5, 3, 1, 1, 0, 0, 0, 0,
            0, -1, -4, -4, -5, -4, 0, 1, 3, 2, -1, -2, -1, 0, -3, -5, -5, -4, -3, -1,
            -1, 1, 3, 3, 4, 3, 3, 3, 4, 5, 5, 5, 4, 3, 5, 6, 5, 4, 3, 3,
            2, -1, -5, -8, -8, -8, -5, -3, -2, 0, -1, -4, -5, -2, 0, 0, 0, -4, -6, -5,
            -2, 1, 6, 7, 5, 3, 3, 3, 3, 2, 0, 0, 0, 2, 3, 2, 0, -1, -3, -2,
            0, 0, 0, 0, -1, -3, -3, -2, -2, -2, -2, -4, -5, -3, -1, 3, 7, 6, 5, 5,
            2, 0, 1, 3, 4, 2, 0, 0, 0, 0, 2, 5, 4, 2, 0, -1, -1, -1, 0, -1,
            0, -1, -2, -4, -5, -5, -6, -6, -4, -4, -5, -4, -2, -2, 0, 2, 4, 3, 1, 0,
            0, 2, 4, 4, 5, 5, 4, 4, 2, 2, 1, 2, 3, 0, -3, -5, -6, -5, -2, -1,
            -2, -1, 0, 0, 0, 0, -1, -2, -3, -3, 0, 2, 5, 4, 2, 2, 1, 0, 0, 2,
            3, 2, 0, -2, 0, 1, 1, 1, 0, -3, -3, -1, 0, 0, 0, 0, 0, 0, -1, -3,
            -5, -5, -4, -3, -5, -6, -6, -4, -2, -2, 0, 0, 1, 5, 5, 3, 4, 5, 5, 5,
            4, 1, 0, 1, 0, 2, 4, 6, 3, -1, -4, -4, -4, -4, -3, -2, -3, -3, -3, -2,
            0, 0, 3, 4, 2, 0, -1, -3, -4, -3, -1, 0, 0, 1, 0, 1, 3, 4, 5, 4,
            2, 0, -1, -2, -2, 0, 1, 0, -2, -7, -6, -2, 0, 1, 0, -2, -4, -5, -5, -4,
            -1, 1, 1, 1, 0, -1, -1, -1, 0, 3, 4, 1, 0, 0, 1, 3, 4, 6, 7, 5,
            2, 0, -2, 0, 2, 3, 2, 0, -3, -4, -2, -3, -4, -3, -3, -3, -3, -4, -4, -4,
            -2, 0, 0, 0, 2, 3, 2, 1, 2, 0, 0, 0, -1, -2, -2, -1, 0, 4, 5, 3,
            1, 1, 1, 0, -2, -2, -2, -2, -4, -6, -6, -4, -2, -2, 0, 1, 2, 0, -1, 0,
            1, 2, 3, 4, 2, 0, -3, -3, 0, 3, 5, 4, 2, 0, 0, 0, 0, 1, 2, 1,
            0, -1, -1, 0, 2, 0, 0, -2, -5, -7, -8, -6, -4, -2, 0, 0, -1, -2, -3, -3,
            -2, 0, 1, 2, 2, 3, 5, 5, 3, 1, 0, 0, 1, 0, 0, -1, -2, -3, -3, -2,
            0, 0, 2, 2, 1, 0, -2, -2, -2, -2, -2, -2, -3, -3, -2, 0, 1, 2, 2, 2,
            2, 2, 1, 1, 2, 2, 2, 2, 1, 1, 0, 0, 0, 0, 0, -1, -2, -3, -3, -2,
            -1, 0, -1, -2, -2, 0, 0, 0, -1, -2, -3, -2, -2, -2, -3, -2, -1, -1, -2, -2,
            -1, 0, 4, 6, 7, 6, 5, 3, 0, 0, 0, 0, 1, 1, 1, 0, -1, -3, -3, -5,
            -4, -2, 0, 0, 1, 1, 0, -2, -1, 0, 0, 0, -1, -2, -3, -2, 0, 1, 1, 1,
            0, 2, 2, 2, 2, 2, 2, 0, 0, 0, 0, 1, 0, -1, -3, -4, -5, -5, -5, -3,
            -1, 0, 0, -1, 0, 0, 2, 2, 1, 1, 0, -2, -4, -4, -3, -1, 0, 0, 0, 0,
            0, 3, 6, 6, 5, 3, 1, 1, 1, 1, 2, 2, 2, -1, -5, -5, -4, -2, -2, -1,
            -1, -1, -1, -1, -3, -2, -1, 1, 2, 0, 0, 0, 0, 0, 1, 2, 1, 0, -1, 0,
            0, 0, 1, 2, 2, 2, 0, 0, 0, 0, 1, 0, -1, -3, -3, -3, -3, -4, -4, -3,
            -2, -1, 0, 0, 0, 0, 0, 2, 3, 3, 2, 1, 0, 0, 0, 0, 0, 0, 0, 0,
            1, 2, 2, 3, 3, 2, 1, 0, 0, 0, -1, -1, -1, 0, -1, -3, -4, -3, -1, 0,
            0, -1, -2, -3, -3, -4, -3, -2, -1, 0, 2, 3, 4, 4, 4, 3, 2, 0, 0, 0,
            0, 0, -1, -1, -1, 0, 0, 0, 1, 1, 0, 0, 0, -2, -2, -2, -1, -2, -3, -4,
            -4, -3, -1, 0, 0, 1, 2, 3, 3, 3, 3, 4, 3, 2, 2, 1, 0, 0, -1, -2,
            -3, -2, 0, 0, 0, 0, 0, 2, 2, 1, -1, -2, -1, -1, -1, -2, -2, -2, -4, -5,
            -5, -4, -1, 0, 1, 0, 0, 0, 0, 1, 2, 2, 2, 3, 4, 4, 3, 2, 1, 1,
            0, 1, 1, 0, -3, -5, -5, -3, -1, -1, 0, 0, 0, 1, 0, 0, 0, 0, 0, -2,
            -3, -2, -1, 0, 0, 0, 1, 1, 3, 4, 5, 5, 4, 3, 1, 0, 0, -1, -1, -2,
            -3, -4, -5, -3, -2, 0, 0, 1, 0, 0, 0, -2, -2, -2, 0, -1, -2, -3, -3, -1,
            0, 0, 0, 0, 1, 2, 2, 1, 1, 2, 3, 4, 2, 1, 0, 1, 1, 1, 2, 2,
            1, 0, -2, -3, -2, -2, -2, -2, -2, -2, -2, -2, -2, -1, 0, 0, 0, 1, 2, 2,
            2, 1, 0, 0, -1, 0, 0, 0, 1, 1, 1, 2, 2, 2, 1, 1, 0, 0, 0, -2,
            -3, -4, -4, -3, -2, -3, -4, -4, -2, -1, 0, 1, 1, 2, 1, 1, 1, 1, 0, 0,
            0, 0, 1, 2, 1, 0, 0, 0, 1, 2, 3, 4, 2, 0, 0, -1, 0, 0, 0, 0,
            0, -1, -1, -2, -2, -3, -4, -3, -2, -2, -1, -1, -1, -1, 0, 0, 1, 2, 2, 3,
            3, 2, 2, 2, 1, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, -2, -2,
            -2, -2, -1, -2, -1, -2, -3, -3, -3, -2, 0, 0, 2, 3, 4, 3, 2, 2, 2, 2,
            2, 2, 1, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, -1, -2, -3,
            -2, -2, -2, -2, -2, -2, -2, -1, 0, 0, 0, 0, 0, 0, 0, 0, 1, 2, 2, 2,
            2, 2, 2, 1, 1, 0, 0, 0, 1, 0, 0, -1, -1, -1, -2, -2, -3, -2, -2, -1,
            0, 0, 0, 0, 0, 0, -1, -1, 0, 0, 0, 1, 1, 1, 1, 2, 2, 3, 4, 4,
            3, 1, 0, 0, 0, 0, 0, -1, -2, -2, -2, -2, -1, -2, -1, -2, -2, -2, -1, 0,
            0, 0, 0, -1, -1, -1, 0, 0, 0, 1, 1, 0, 0, 0, 0, 1, 2, 2, 2, 2,
            2, 1, 0, 1, 1, 0, 0, 0, 0, 0, 0, -1, -2, -3, -3, -3, -3, -1, 0, 0,
            0, 0, 0, 0, 0, 0, 0, 1, 2, 3, 4, 3, 1, 0, 0, 0, 0, 1, 1, 1,
            1, 0, 0, 0, 0, 0, 0, -1, -2, -3, -4, -4, -5, -5, -3, -2, -1, 0, 0, 1,
            2, 2, 2, 1, 0, 0, 0, 0, 0, 0, 1, 2, 2, 2, 2, 1, 1, 1, 0, 0,
            0, 0, 0, 0, 0, 0, -1, -1, -1, -1, -1, -1, -1, -2, -2, -2, -2, -1, 0, 0,
            0, 0, 0, 0, 0, 0, 0, 2, 2, 3, 3, 2, 1, 0, 0, 0, 0, 0, 0, 0,
            -1, -1, -1, -1, -1, -2, -2, -1, -1, -1, -2, -2, -2, -3, -2, -2, -1, 0, 0, 0,
            1, 1, 1, 2, 2, 3, 4, 3, 2, 2, 1, 0, 0, 0, -1, -1, 0, 0, 0, 0,
            0, 0, 0, 0, -1, -2, -3, -3, -3, -2, -2, -1, 0, 0, 0, 0, 0, 0, 0, 0,
            -1, -1, -1, 0, 0, 0, 1, 1, 2, 1, 2, 2, 2, 2, 2, 1, 0, 0, -1, -2,
            -3, -3, -3, -2, -2, -2, -2, -1, -1, -1, -1, 0, 0, 0, 0, 0, 0, 1, 1, 0,
            0, 1, 1, 1, 1, 1, 2, 2, 3, 3, 2, 1, 0, -1, -2, -2, -2, -2, -2, -1,
            -1, -1, -1, -2, -2, -2, -2, -1, 0, 0, 0, -1, -2, -1, 0, 0, 0, 1, 1, 1,
            1, 1, 1, 1, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0,
            -1, -2, -2, -3, -4, -4, -3, -1, 0, 0, 0, 0, 0, 2, 3, 3, 3, 2, 1, 1,
            1, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, -1, -2, -2, -2, -2, -1,
            -1, -2, -3, -3, -3, -2, -1, 0, 0, 1, 1, 0, 0, 0, 0, 1, 1, 1, 1, 1,
            1, 1, 1, 1, 1, 0, 0, 0, -1, -1, -1, -1, 0, -1, 0, -1, 0, 0, 0, 0,
            0, 0, 0, -1, -2, -2, -2, -1, 0, 0, 0, 0, 0, 1, 1, 1, 2, 2, 2, 2,
            3, 2, 2, 0, 0, 0, -1, -2, -3, -2, -2, -2, -1, -1, -1, -1, -1, -1, 0, -1,
            -1, -1, -1, -1, -1, -1, 0, 0, 0, 0, 1, 2, 2, 2, 2, 2, 2, 1, 1, 0,
            0, 0, 0, 0, 0, 0, 0, 0, -1, -1, -2, -1, -1, -1, -2, -2, -2, -1, -1, 0,
            0, 0, 0, 0, 1, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 1, 1, 2,
            2, 2, 1, 0, 0, -1, -1, -1, -2, -2, -2, -3, -3, -3, -2, -2, -1, -1, 0, 0,
            0, 0, 1, 2, 2, 1, 1, 0, 0, 0, 0, 0, 1, 1, 2, 2, 2, 2, 1, 1,
            0, 0, 0, -1, -1, -2, -1, -2, -1, -1, -1, -1, -1, -1, -1, -1, 0, 0, 0, 0,
            0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0,
        };
    }

    private static byte[] wave171() {
        return new byte[] {
            0, 0, -1, 0, 0, 0, 0, -1, -2, -1, 0, 1, 0, -1, -3, -1, 2, 2, -1, -5,
            -3, 3, 6, 0, -9, -3, 5, 9, -2, -12, -2, 8, 11, -5, -14, -1, 11, 11, -8, -17,
            0, 14, 11, -11, -18, 1, 17, 11, -14, -19, 3, 19, 10, -17, -19, 5, 21, 9, -19, -19,
            6, 22, 7, -20, -18, 7, 22, 6, -21, -18, 8, 22, 6, -21, -16, 8, 21, 6, -21, -16,
            8, 21, 5, -21, -16, 9, 22, 5, -22, -15, 9, 21, 4, -21, -15, 9, 21, 4, -21, -14,
            8, 20, 4, -20, -15, 7, 20, 5, -20, -15, 6, 20, 7, -18, -16, 4, 19, 10, -17, -19,
            3, 19, 12, -15, -20, 0, 19, 14, -12, -21, -2, 17, 17, -9, -22, -5, 15, 19, -4, -23,
            -9, 12, 21, 0, -23, -13, 9, 21, 5, -20, -17, 5, 21, 9, -16, -18, 2, 16, 13, -10,
            -19, 0, 12, 10, -5, -15, -1, 10, 2, -2, -6, 0, 8, -2, -9, -2, 7, 11, 0, -18,
            -9, 12, 17, 3, -17, -17, 5, 19, 7, -11, -12, 0, 9, 4, -5, -5, 1, 3, 0, -3,
            0, 3, 0, -5, -2, 3, 5, -2, -8, -1, 7, 8, -5, -12, -1, 8, 9, -5, -14, 0,
            10, 10, -8, -18, 1, 15, 12, -12, -22, 1, 20, 15, -17, -26, 3, 24, 15, -21, -25, 4,
            26, 13, -22, -23, 6, 26, 9, -24, -18, 10, 24, 2, -24, -11, 12, 20, -3, -22, -5, 13,
            15, -9, -18, 1, 14, 8, -14, -13, 6, 15, 2, -19, -9, 11, 15, -2, -21, -4, 13, 13,
            -6, -20, 0, 14, 10, -9, -18, 3, 14, 7, -11, -16, 5, 13, 7, -12, -15, 3, 12, 8,
            -9, -14, 1, 8, 8, -3, -11, -2, 2, 6, 3, -5, -5, -5, 3, 10, 0, -6, -10, -1,
            12, 7, -5, -13, -9, 11, 14, 0, -11, -16, 0, 17, 10, -7, -15, -5, 9, 10, -1, -10,
            -3, 4, 5, -3, -7, 0, 5, 4, -5, -9, 1, 9, 5, -7, -12, 2, 11, 6, -8, -16,
            1, 16, 9, -12, -19, 2, 20, 9, -16, -22, 5, 25, 10, -21, -24, 7, 28, 9, -24, -25,
            9, 31, 7, -28, -23, 12, 30, 6, -28, -19, 13, 25, 2, -26, -15, 16, 21, -4, -23, -8,
            18, 19, -10, -25, -2, 20, 17, -12, -26, -2, 20, 16, -10, -21, -2, 14, 11, -7, -14, -1,
            8, 8, -3, -9, -1, 3, 4, 0, -4, 0, -1, 0, 2, 1, 0, -6, -5, 5, 6, 1,
            -7, -10, 3, 10, 5, -8, -11, 2, 10, 5, -10, -12, 5, 14, 5, -16, -15, 9, 19, 5,
            -21, -17, 10, 23, 5, -24, -19, 11, 25, 5, -26, -17, 13, 24, 1, -27, -13, 15, 22, -3,
            -25, -8, 17, 19, -8, -23, -2, 18, 13, -13, -18, 3, 18, 6, -18, -14, 9, 18, 1, -21,
            -9, 12, 17, -2, -22, -5, 14, 14, -6, -20, -1, 14, 11, -9, -18, 1, 13, 9, -10, -16,
            1, 11, 9, -8, -14, 0, 8, 8, -3, -11, -2, 2, 7, 3, -5, -5, 3, 10, 0, -6,
            -10, -1, 12,
        };
    }

    private static byte[] wave172() {
        return new byte[] {
            0, -1, 0, 3, -2, 0, 0, -1, 0, -1, -11, -11, 13, 7, 5, 6, -4, -5, 0, -3,
            -1, 4, 0, -6, -3, -6, 3, 10, 1, 0, -1, 3, 1, 1, 0, -4, -4, 0, 0, 5,
            4, 1, -4, -5, -5, 0, 2, 3, 2, 2, 3, 0, 1, 1, -1, -1, -1, -6, -2, -3,
            4, -6, 0, 4, 4, 5, 5, 3, 0, -3, -3, -3, 0, 0, 1, -1, 0, -4, -6, -19,
            16, 11, 7, 9, 3, -5, -4, 0, -5, -6, 4, -3, -4, -15, 5, 8, -2, 8, 0, -1,
            10, 3, 0, -1, -4, -6, -3, -2, 3, 7, -2, -5, -7, -6, 8, 7, 0, 7, 2, 3,
            -3, 2, 0, 0, -4, -6, -5, -2, 1, 1, 1, 3, 2, 5, 5, 5, 1, -3, -5, -2,
            -11, 0, -3, -1, 7, 1, 4, -5, 3, 12, 0, 4, -1, -7, 2, -7, -10, -26, 10, 15,
            0, 10, 0, -3, 1, 0, 2, -4, 2, 3, 3, 0, -25, -4, 3, -10, 8, 8, 0, 8,
            5, 3, 1, -2, -4, -3, -3, -1, 1, 0, -2, -4, 0, -3, 1, 3, 7, 3, 5, 2,
            0, 4, -5, 0, -6, -5, -3, -4, 2, 1, -1, 6, 6, 5, 3, 0, -1, -2, -2, -4,
            -3, -5, 0, 0, 3, 0, 0, 4, 2, 3, 4, 2, 2, 0, -8, -3, -2, -6, 3, -5,
            4, 0, 1, 3, 0, 5, 9, 3, 1, -4, 0, -5, -8, -31, 13, 8, 6, 9, 0, -1,
            -1, 2, 6, -1, -3, -3, -4, 14, -3, -13, -10, -4, -7, 8, 9, 0, 13, 7, 3, 5,
            -3, -7, -9, -8, 1, -3, 1, -3, -1, 2, 0, 0, 4, 5, 4, 7, 2, 2, -4, -4,
            -7, -9, 0, -4, 1, 2, -2, 1, 3, 5, 8, 9, 3, -4, -2, -5, -5, -8, -3, 0,
            -1, 4, 3, 4, 3, 1, 0, 4, 1, 3, -1, -4, -4, -5, -4, -3, -3, 0, -3, 5,
            0, 8, 3, 7, 3, 0, 1, -2, -1, -4, -2, -3, -1, 0, 0, -3, -17, 7, 17, 6,
            12, 3, -4, -2, -3, -3, 1, -7, -3, 1, -1, -2, 8, 0, 0, -2, 0, 5, 5, 0,
            2, 0, -6, -3, 0, -5, 2, -2, -2, 3, -1, 2, 3, 0, 0, 0, 3, -1, 2, 0,
            -1, -2, -5, 0, -4, -1, 0, 2, 4, 0, 7, 1, -3, 0, -1, -3, -1, -2, -1, 1,
            0, 2, 1, 0, 0, 0, -2, 0, 1, 4, 1, 3, 0, -2, -3, -4, -2, 0, -3, 2,
            1, 2, 2, 0, 0, -1, 5, 0, 0, -4, 0, -1, 0, 4, -1, -5, -19, 8, 9, 3,
            6, 0, -2, -6, 5, 0, 3, -1, -3, 0, 0, -2, 4, -5, 0, -6, -2, 6, 6, 4,
            1, 0, 0, 0, -3, -3, -1, -6, 6, 6, -3, 1, -3, -2, 0, 2, 4, 0, 2, 1,
            2, -1, 0, -2, -3, 0, -4, 0, -1, 1, 2, -1, 1, 4, 1, 0, 0, 0, -3, -1,
            -1, 0, -1, -2, 0, 2, 2, 3, 1, 0, 0, 0, -1, -1, -2, -2, -3, 0, 3, 0,
            3, 0, -1, -1, 1, -1, 1, 2, -1, 0, 0, 0, 0, 0, -1, -2, -1, 0, -1, 2,
            0, 1, 0, 2, -2, 3, -1, 0, 1, 0, -1, 2, -1, 2, -9, -7, 5, 3, 6, 1,
            -2, 0, 0, -3, 2, 0, 0, -3, -6, 0, 6, 3, 9, -5, -7, 0, -2, 1, 0, 3,
            0, 0, 7, 3, -1, -3, -6, -6, -2, 0, 3, 2, 0, 0, 2, 4, 3, 2, -5, -4,
            -5, 0, 0, 3, 0, 0, 0, 0, 0, 3, 0, -2, -2, -1, 0, 0, 1, 4, 0, 0,
            -1, 1, 0, 0, -1, 0, 5, 1, 0, 0, 0, 0, -2, 1, 0, 1, -13, -6, 13, 6,
            5, -7, -5, 0, 3, -1, 3, 1, -1, 1, 0, -2, 1, -7, 0, 3, -4, -2, 0, 2,
            1, 3, -1, 0, 5, 5, 0, -5, -8, 0, 0, 2, 1, 0, -1, 2, 2, 2, 1, 0,
            -1, 0, 1, -1, -2, -2, 0, -2, 1, 0, 2, 5, 4, -1, 0, -3, 0, 1, -2, 0,
            -1, -1, 1, -1, -1, 0, 0, 1, 3, 0, -2, 2, -3, 2, -3, -2, 0, 1, 0, 3,
            0, 1, -1, 1, -7, -16, 4, 16, 11, -5, -8, -1, 5, 0, -4, -2, 0, 2, 1, 5,
            -9, -1, 4, 9, -1, -3, -2, -7, 0, -3, 4, 5, 10, 0, -1, -3, -7, -6, 1, 3,
            3, 4, -3, -1, -1, -1, 1, 3, 5, 0, 0, -6, -8, 1, 3, 2, 3, 0, 1, -2,
            0, -3, 0, 1, 0, 0, 0, -2, -4, 1, 3, 5, 3, -1, -3, 0, 3, -3, 0, 1,
            -3, 0, 0, 2, 0, 0, -1, -1, 0, -2, 5, -8, -12, 7, 7, 12, -3, -6, -3, 0,
            0, 2, 0, 0, 0, 3, -1, -2, -4, -3, 5, 3, 0, 0, -6, -5, 0, 1, 7, 7,
            4, 0, -5, -4, -7, 3, 3, -1, -2, 1, 0, 2, 0, 3, 4, 3, -1, -3, -4, -3,
            0, 1, 4, 3, -1, -1, -3, 1, 2, 2, 1, 0, -2, -5, 0, -2, 1, 0, 2, 0,
            0, -1, 0, -1, 0, 2, 1, 3, 0, -2, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0,
            0, 0, 0, 0,
        };
    }

    private static byte[] wave173() {
        return new byte[] {
            0, 0, 2, -3, 5, -10, 9, -1, 0, 0, -3, 7, -3, -3, 2, -2, 4, -2, 2, 2,
            -11, 11, -3, 4, -6, 3, 3, 0, -7, 8, -6, 1, -1, 4, -4, 0, 2, 0, 0, 0,
            0, 0, -1, 2, -2, 0, 0, 1, -1, 1, 0, 1, -1, 0, 0, -1, -1, 1, -1, 0,
            0, 0, 0, 0, 1, 0, 0, 0, 0, 0, 0, 0, 1, 0, 0, 0, 0, 0, 0, 0,
            0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0,
            0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0,
            0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0,
            0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0,
            0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0,
            0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0,
            0, 0, 0, 0, 0, 0, 0, 0, -1, 2, -2, 3, -3, 0, 5, -10, 11, -5, -2, 6,
            -8, 6, -2, -3, 5, -3, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 1, -1, 0, 0,
            0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0,
            0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0,
            0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0,
            0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0,
            0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0,
            0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0,
            0, 0, 1, -2, 3, -4, 1, 4, -8, 8, -6, 3, 0, -3, 3, -1, -1, 2, -1, 1,
            0, 0, 0, 0, 0, 0, 0, 0, 0, 1, -1, 1, 0, 0, -1, 0, -1, 0, -1, 1,
            -1, 0, 0, 0, 0, 0, 0, 0, -1, 0, 0, 0, 0, 0, 0, 0, 0, 0, -1, 2,
            -4, 6, -8, 8, -3, -3, 7, -7, 5, -2, -2, 4, -3, 1, 0, 0, 0, 0, 0, 0,
            -1, 0, 0, 0, -1, 1, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0,
            0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0,
            0, 0, 0, 0, 0, 0, 0, 1, -1, 2, -3, 1, 4, -7, 5, -1, 0, 2, -4, 3,
            0, -1, 1, 0, 0, -1, 1, 0, 0, 0, 0, 1, -1, 0, 1, -1, 0, 0, 0, 0,
            0, 0, 1, -1, 1, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0,
            0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, -1, 2, -3, 4, -5, 4, 3, -8, 6,
            -2, 0, 2, -5, 5, -1, -1, 1, 1, 0, 0, 0, 1, -2, 0, 0, 0, -1, 0, 1,
            -1, 0, 1, 0, 0, 0, 0, 0, -1, 0, 0, -1, 1, 0, 0, 0, 0, 0, 0, 0,
            0, -1, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0,
            1, -1, 1, -1, 0, 0, 0, -1, 1, -2, 2, -1, 1, -1, -2, 6, -6, 1, 1, -1,
            1, -2, 0, 4, -2, 0, 0, 0, 0, 0, 1, -1, 0, 0, 0, 0, -1, 2, 0, 0,
            0, 0, -1, 0, -1, 0, 0, 0, 0, 0, 0, 1, -1, 0, 0, 0, -1, 0, 0, 0,
            0, 0, 0, 0, 0, 1, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 1,
            -1, 0, -1, 1, -1, 1, -1, 1, -1, 1, -2, 2, -2, 2, -3, 0, 4, -6, 3, -1,
            2, -1, 0, 0, 2, -1, 0, 1, 0, 0, 0, 2, -1, 0, 0, 0, 0, 0, 1, 0,
            0, 0, 0, -1, 0, 0, 0, 0, 0, 0, 0, 0, 1, 0, 0, 0, 0, 0, 0, 0,
            0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0,
            0, 0, 0, 0, 0, 0, 0, 0, 0, 1, 0, 1, -3, 2, 3, -4, 2, -1, 4, -2,
            -2, 3, -1, 1, -2, 2, 1, -3, 1, 0, 0, -1, 1, 0, -1, 0, 0, 1, -1, 1,
            0, 0, 0, 0, 0, -1, 1, -1, 0, 0, 0, 0, 0, 0, 0, -1, 0, 0, 0, 0,
            0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 1, -1,
            1, -1, 1, -1, 0, 0, 0, -2, 3, -1, 1, -5, 7, 0, -6, 6, -8, 13, -12, 2,
            5, -7, 8, -8, 6, 0, -3, 4, -1, 0, -2, 1, 1, -3, 2, 0, 2, -2, 1, 0,
            -1, 1, 0, 0, -1, 1, 0, 0, 0, 1, 0, 0, 1, 0, -1, 1, -1, 0, 0, 0,
            0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 1,
            -1, 0, 0, 0, 0, 0, 0, 1, -1, 1, -1, 1, -1, 0, -2, 3, -2, 3, -8, 11,
            -6, 0, 2, -7, 13, -12, 2, 4, -5, 5, -5, 4, 0, -1, 0, 1, -1, -2, 2, 0,
            -1, 1, -2, 3, -4, 4, -2, 0, 0, 0, 0, -1, 1, -1, 0, 0, 0, 0, 0, 0,
            0, -1, 1, -1, 0, 0, 0, 0, 0, 0, 1, 0, 0, 0, 0, 0, 0, 0, 0, 0,
            0, 0, 0, 0, 0, 0, 2, -1, -3, 5, 0, -6, 6, -8, 10, -2, -10, 13, -5, 0,
            3, -4, 4, -2, 0, 3, -4, 0, 0, 3, -5, 4, -1, 1, 0, -1, 2, -2, -1, 1,
            -1, 0, 0, 0, 0, 0, 0, 0, -1, 0, 1, -2, 1, 0, -1, 0, 0, 0, 0, -1,
            1, 0, -1, 0, 0, 0, 0, 1, -1, 0, 0, 1, 0, 0, 0, 0, 0, 0, 0, 0,
            0, 0, 0, 0, 1, -1, 0, 0, 0, 0, 0, 0, 0, 0, 1, -2, 0, 1, 2, -6,
            -2, 11, -15, 14, -14, 7, 13, -31, 27, -12, -1, 11, -15, 12, -5, 0, 4, -4, 0, -1,
            2, -2, 1, -1, 2, 0, -2, 4, -3, 0, 0, -1, 1, -1, 0, 0, 0, 0, 1, 0,
            0, 1, -1, 0, 1, -1, 0, 0, 1, 0, 0, 0, 1, -1, 0, 0, 0, -1, 1, -1,
            1, -1, 1, -2, 2, 0, 1, -3, 3, 0, -2, 3, -5, 5, -2, -4, 8, -8, 6, -3,
            0, 1, -1, 1, 1, -3, 3, -3, 3, -2, 1, 0, 0, 0, 0, 1, 0, 0, 0, 0,
            0, 0, 0, 0, 0, 0, 0, 0, -1, 1, -2, 0, 1, -2, 2, -2, 1, 0, -3, 3,
            -2, 0, 0, -1, 1, 0, 0, 0, -1, 1, 0, 1, 0, 0, 0, 0, 0, 0, 0, 0,
            0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0,
            0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0,
            0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0,
            0, 0,
        };
    }

    private static byte[] wave174() {
        return new byte[] {
            0, 0, 0, -5, -6, -4, -2, 3, 11, 11, 7, 8, 8, 2, -6, -14, -21, -25, -19, -3,
            9, 14, 16, 23, 24, 18, 7, -3, -13, -27, -31, -25, -17, -7, 6, 17, 22, 26, 28, 21,
            6, -6, -15, -22, -26, -22, -16, -10, -2, 12, 22, 25, 23, 18, 9, -1, -8, -14, -21, -25,
            -21, -12, -2, 8, 17, 21, 21, 18, 13, 5, -4, -13, -21, -24, -21, -13, -4, 4, 11, 17,
            20, 20, 16, 9, 0, -10, -17, -21, -20, -16, -9, -1, 6, 14, 20, 21, 18, 11, 2, -5,
            -12, -17, -20, -19, -14, -4, 4, 12, 17, 19, 18, 13, 6, 0, -9, -16, -20, -19, -14, -7,
            1, 8, 14, 17, 19, 16, 9, 1, -7, -13, -18, -18, -15, -10, -3, 5, 12, 17, 18, 16,
            11, 3, -4, -10, -15, -18, -17, -12, -5, 2, 10, 14, 16, 15, 12, 7, 0, -7, -13, -16,
            -17, -13, -7, -1, 6, 11, 15, 16, 14, 9, 2, -4, -10, -14, -15, -14, -10, -4, 3, 9,
            13, 15, 14, 10, 4, -1, -7, -11, -14, -15, -12, -6, 0, 7, 11, 13, 13, 11, 7, 1,
            -4, -10, -13, -15, -12, -8, -2, 3, 9, 12, 13, 12, 9, 3, -2, -8, -11, -13, -12, -9,
            -5, 1, 6, 10, 12, 12, 10, 5, 0, -5, -9, -12, -12, -11, -6, -1, 4, 8, 11, 12,
            10, 7, 2, -2, -7, -10, -12, -11, -8, -3, 1, 6, 9, 11, 10, 8, 4, 0, -5, -8,
            -10, -11, -9, -5, 0, 4, 7, 10, 10, 9, 6, 1, -2, -6, -9, -10, -9, -6, -2, 2,
            6, 9, 10, 9, 7, 3, 0, -4, -8, -9, -9, -7, -4, 0, 4, 7, 8, 8, 7, 3,
            0, -3, -6, -8, -8, -7, -4, -1, 2, 5, 7, 8, 7, 5, 2, -1, -4, -7, -8, -7,
            -6, -3, 0, 3, 6, 8, 8, 6, 4, 0, -2, -5, -7, -8, -7, -5, -1, 2, 5, 7,
            8, 7, 5, 2, -1, -4, -7, -8, -8, -6, -3, 0, 3, 6, 7, 7, 6, 3, 0, -3,
            -5, -7, -7, -6, -4, -1, 2, 4, 6, 7, 6, 4, 1, -1, -4, -6, -6, -6, -4, -2,
            0, 3, 5, 6, 6, 5, 2, 0, -2, -5, -6, -6, -5, -3, 0, 2, 4, 5, 5, 5,
            3, 1, -1, -3, -5, -5, -5, -3, -1, 0, 2, 4, 5, 5, 4, 2, 0, -2, -4, -5,
            -5, -4, -2, 0, 1, 3, 4, 5, 4, 3, 1, -1, -3, -4, -5, -4, -3, -1, 0, 2,
            4, 5, 4, 3, 2, 0, -2, -4, -4, -4, -3, -2, 0, 1, 3, 4, 4, 4, 2, 0,
            -1, -3, -4, -4, -4, -3, -1, 0, 2, 3, 4, 4, 3, 2, 0, -1, -3, -4, -4, -3,
            -2, 0, 1, 3, 4, 4, 4, 2, 0, -1, -3, -4, -4, -4, -2, -1, 0, 2, 3, 4,
            4, 2, 1, 0, -2, -3, -4, -4, -3, -2, 0, 1, 3, 4, 4, 3, 2, 0, -1, -3,
            -3, -4, -3, -2, 0, 1, 2, 3, 4, 3, 2, 0, -1, -2, -3, -3, -3, -2, -1, 0,
            2, 3, 3, 3, 2, 1, 0, -1, -2, -3, -3, -3, -1, 0, 1, 2, 3, 3, 3, 1,
            0, -1, -2, -3, -3, -3, -2, 0, 1, 2, 3, 3, 2, 2, 0, 0, -1, -2, -3, -2,
            -2, -1, 0, 1, 2, 2, 2, 2, 1, 0, -1, -2, -3, -2, -2, -1, 0, 1, 2, 2,
            3, 2, 1, 0, -1, -2, -2, -2, -2, -1, 0, 0, 1, 2, 2, 2, 1, 0, 0, -1,
            -2, -2, -2, -1, 0, 0, 1, 2, 2, 2, 1, 1, 0, -1, -1, -2, -2, -1, -1, 0,
            0, 1, 2, 2, 2, 1, 0, 0, -1, -2, -2, -2, -1, 0, 0, 1, 2, 2, 2, 1,
            1, 0, 0, -1, -2, -2, -1, -1, 0, 0, 1, 1, 2, 2, 1, 0, 0, -1, -2, -2,
            -2, -1, 0, 0, 1, 1, 2, 2, 1, 0, 0, 0, -1, -1, -2, -1, 0, 0, 0, 1,
            1, 1, 1, 1, 0, 0, -1, -1, -2, -1, -1, 0, 0, 0, 1, 2, 2, 1, 0, 0,
            -1, -1, -1, -1, -1, 0, 0, 0, 1, 1, 1, 1, 0, 0, 0, -1, -1, -2, -1, -1,
            0, 0, 1, 1, 1, 1, 1, 0, 0, 0, -1, -1, -1, -1, 0, 0, 0, 1, 1, 1,
            1, 0, 0, 0, 0, -1, -1, -1, -1, 0, 0, 0, 1, 1, 1, 1, 0, 0, 0, 0,
            -1, -1, 0, 0, 0, 0, 0, 0, 1, 1, 0, 0, 0, 0, -1, -1, 0, 0, 0, 0,
            0, 0, 1, 0, 0, 0, 0, 0, 0, -1, -1, -1, 0, 0, 0, 0, 0, 0, 1, 0,
            0, 0, 0, -1, -1, -1, 0, 0, 0, 0, 1, 1, 0, 0, 0, 0, 0, 0, 0, 0,
            0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, -1, -1, 0, 0, 0, 0, 0,
            1, 1, 0, 0, 0, 0, 0, -1, -1, 0, 0, 0, 0, 0, 1, 1, 1, 0, 0, 0,
            0, 0, -1, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0,
            0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0,
        };
    }

    private static byte[] wave175() {
        return new byte[] {
            -1, -3, -2, 0, 2, 5, 6, 4, 2, 0, -2, -4, -5, -4, -1, 1, 2, 2, 0, -4,
            -8, -7, -1, 6, 11, 11, 9, 6, 0, -6, -11, -11, -6, 0, 3, 4, 3, 0, -6, -9,
            -7, 0, 8, 12, 13, 11, 6, -2, -11, -14, -10, -4, 0, 3, 0, -4, -5, -3, 1, 8,
            12, 12, 11, 7, 0, -11, -19, -15, -4, 2, 3, 3, 0, -5, -7, -5, 2, 10, 13, 13,
            14, 10, -2, -17, -22, -13, -2, 2, 0, -5, -8, -2, 7, 11, 11, 11, 11, 10, 5, -4,
            -15, -22, -14, 1, 7, 1, -8, -13, -7, 7, 16, 13, 9, 9, 11, 6, -6, -18, -21, -15,
            -3, 5, 2, -8, -11, 0, 14, 22, 18, 10, 5, 0, -4, -10, -18, -18, -8, -1, -2, -4,
            -3, 2, 11, 17, 18, 15, 8, -1, -9, -13, -13, -10, -7, -8, -11, -11, 0, 13, 17, 18,
            15, 8, -1, -9, -13, -13,
        };
    }

    private static byte[] wave176() {
        return new byte[] {
            1, -11, -13, -21, -18, -19, -14, -11, -7, -4, -5, -4, -7, -8, -10, -11, -10, -10, -7, -6,
            -5, -5, -6, -7, -10, -10, -10, -9, -7, -6, -3, -4, -3, -8, -10, -15, -17, -18, -17, -10,
            -6, 5, 9, 21, 23, 30, 26, 26, 21, 17, 16, 13, 17, 17, 23, 24, 27, 26, 21, 16,
            4, 1, -11, -13, -21, -18, -19, -14, -11, -7,
        };
    }

    private static byte[] wave177() {
        return new byte[] {
            0, 3, 6, 9, 12, 15, 17, 20, 22, 24, 26, 28, 29, 30, 31, 31, 30, 31, 30, 29,
            27, 26, 24, 22, 19, 16, 14, 11, 8, 5, 2, -1, -4, -7, -10, -13, -16, -18, -21, -23,
            -25, -27, -29, -29, -30, -31, -30, -30, -30, -29, -28, -27, -25, -23, -21, -18, -15, -12, -9, -6,
            -3, 0, 2, 6, 9, 12, 15, 17, 20, 22, 24,
        };
    }

    private static byte[] wave178() {
        return new byte[] {
            0, 0, 6, 12, 17, 22, 26, 29, 30, 31, 30, 29, 26, 22, 17, 12, 6, 0, -6, -12,
            -17, -22, -26, -29, -30, -31, -30, -29, -26, -22, -17, -12, -6, 0, 6, 12, 17, 22, 26, 29,
            30,
        };
    }
}
