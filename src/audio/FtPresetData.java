package audio;

import java.io.ByteArrayInputStream;
import java.io.DataInputStream;
import java.io.IOException;
import java.util.Base64;
import java.util.zip.InflaterInputStream;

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
            int lfoShape, int lfoRate, int lfoPitch, int lfoAmplitude, int lfoDelay) {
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
        byte[] compressed = Base64.getDecoder().decode(String.join("", PACKED_WAVEFORMS));
        try (DataInputStream input = new DataInputStream(
                new InflaterInputStream(new ByteArrayInputStream(compressed)))) {
            byte[][] waves = new byte[input.readUnsignedShort()][];
            for (int index = 0; index < waves.length; index++) {
                int length = input.readShort();
                if (length < 0) {
                    waves[index] = waves[-length - 1];
                } else {
                    byte[] samples = new byte[length];
                    input.readFully(samples);
                    waves[index] = samples;
                }
            }
            if (input.read() != -1) throw new IOException("Unexpected trailing FT waveform data.");
            return waves;
        } catch (IOException e) {
            throw new IllegalStateException("Could not load bundled FT waveforms.", e);
        }
    }

    // Base64-encoded zlib data. A waveform count precedes the signed lengths and sample bytes.
    // A negative length stores the negated index of an earlier waveform minus one.
    private static final String[] PACKED_WAVEFORMS = {
            "eNqsvUmOZNvWJrRPXVtt5lVEuJSgRNmkieimUpljyAZiBswAZY8GI6BHgwEgJkCHKdBEirgR4e5W26nrw/etbR7vvZ8nRAPTjRvh" +
            "bqfYZ+1VfKs86n9b/x/qb59pHCdlWqahfxhGw7ZNxV/Kx7KNse/6UVmO6/CocRhG0/NsNQ3dYLi+Y+IoHG0YlmtPbdMr23Udc+ra" +
            "thvkIkPb4nzTDaLQUX1T1zzGcy3DsP1kvpjHnqX6uqzxWz+OA1uNfVuV+HmUJeHKhiyOt8ZV26Yqq17hdCdK5rM4jKIwCIIwimP8" +
            "GPm+5wVRhH/PF4lvqQlPZ2PttuNYU1tVTY8HmPBbPMA4TZ9E6JuyKJvBdGzTMEzXD3zPwVmqHwwniGcxrqRMx7FxQTnDMPEIpvxD" +
            "DU2RZmWV5xWfeMKPWdnhGW6n4+WWpllWNn0/jEMPMk1jV5d5ltX9BGJ3LUgYkIZ9Xbdd2zTdaFiWZTvhfDkLraGdLKzIdOPFar3d" +
            "PT49bhaz2Xy5fditF7HvYG/apgPFHaF5k533H/vj8XA4XbKqqau6aQdF4tlB6Kph6IfJsBw8mO+7IDrvWNdV1Y7gAjyJZTnhbLFc" +
            "zjxwAA+1XT+ar1YkJL6UXTCNoS4KPCk+eJSqKooCT95gt5XlenLZXhkkdTsKd5muhwfE344LvjGUgatiu0IP1DQN0/FD/JOL8vww" +
            "SXxV3a7FALbhjtRN0/agWpNfj/tTilvdTofjtejBso6wZtf3XVPlt5Q8weWCBciTPJ07ikeP8UyLGRjLcMI4iXwXxMLtwvXL1y/P" +
            "jw+73WY19xUWXGP/TA/LsUZyYFmkl/Np//7+cbjkZYXr1YNhmtjhvq1xZWX58Sxy8Qz4GBSCqSuu51tWVFi0YTuWGsjEImIW+d93" +
            "bBvPG7jkLRuS0U2Wi10cejI2WAJyUBQNZBCUFDHEmY7v26qr28EMYkgQxWmCAIFBzbGfrGC+nEeeOYL+NkgZeOSXcLbarLBrkBxu" +
            "LdYASg3cUgv82tXF7XK5ZXl2PR1Pt3qgjIC1h64Bvcm4p7RR/my5iHi/MsvrAVdohVXI82RKA4SNwaJ1WTaTHSx2z1++PD9sN+vV" +
            "aok94CNiRyGYIR7bggxaY4lNfH97+7gU3TS2xeV0vpUdmKTHbSGZg+lB7FzbAol8G3t+O5+zdsIzYDtIey6eyqFqRitI4sAxlBnM" +
            "V8vE42OCKMFsEYPPO1DfAguWeZoWLcgSkILt5PjkP1B7gD7zQjCKAeqQLNg/4W5QE+yOpwajW7ZlC0MrK1rttuuZpyVgIt/nRdmJ" +
            "TjQg0FVVlen58Pbzx/cf79lgQzuCWGV2u1xvWZbebnlLHWvh1mQHqjRyyulS9IbjBvEcOtAUVTJ1VdmC8qvNdrfdbjaU+aeHdQyl" +
            "qJx4vXt83K3ByZYTBK7RlSn2MM/SrCiLLCvAvuPY5cf3/aXAPmH9kFnD8qM4sEYtTS2lhXoBZDdUX2XXW9l21E5Q+9gkyiK2VlEJ" +
            "gWMTKD4sipcSgeKJ4FjPMYamHixsEySlJfs4UN0++LEXFjOmgb+03DCZJxA8UDvwxFKYkNtgBhrHvgs9HYC81L15Vg4O1GzAHemq" +
            "7HLcQ4/hT9phnV1+OadcfTf0FRXApYQCgNzR1PACdX45Hq+NGYDVqGAcKkTXVm2R3orBDrGpG6EkSLpezWEkktVmvZgls8V6QzJv" +
            "5oHZY1OxkVQb0MWwMlCNYMHj8XxNs7xoJtMGAxhenPhmj2+hOkEO2qS6ojaY6tvxeIEqpBaHhRlH6nawAiXTFasUQO2aDlZJBqFq" +
            "E8NJlhrIH6AbfgaTg15U0LiCTS038DBYBbBsRGpCvkk5k4YRVnC5WS/xKLOZqIGWGtNw4yWVGs3qNNY5jFCGRzldyS/XW9F0XVNm" +
            "l8PHx/4AWQdX0soPYhX5QFRjZQe5ABOAJbgEKr2ae42luGE8W65A1IfHh83Md5wgWS6X693Dw8N2DUo/bnFvwRBYDx6UJOmHtkov" +
            "pxOpCZbNcXkKnEPDNYh97IQTaaV6LkEOqmHssfGt3FuBNGKpbBsEDUKQEwrVplk2laakyGc/0FbTVEORurbjARTQVg7KEXmmtsMp" +
            "eDjaeZoD0K2D/XA8KM4tRAwWyRJ2xfpwhMPb4EYWCGJCXRXplcRMITsNmeR6vWhRvxzeP45pM4waTOFxehin9Jbm1XAHVvrmBiEP" +
            "GA1yCE4G8JmDgAvY3nkShWE8X1ADPIBlnx4fQWOoeOAaqEYBatBA2GRcuriC467EGKUw0ySACWimJ+KitgTdIDZkUchYDltdlrDV" +
            "pG5WUhnQbOMhHYIOmygCSs9xoSUJBwiFcD/IOmgPDY6PEJuHUJyJGGBOBlGn0RxGNrQnUET4mlo8AipLYHEdQRJR4CgxUzx2OQss" +
            "gU9QoJB/fkq90dSm+e348f72zocjesIDt2Ka8Adky25pQcpheQZ3HcJGYkAbVtQL3DcvSpKYn9BzvXCxfaCZ32x2D7RSj6AnkCOO" +
            "gLmkojBpP/oa7HlOK2CisqAqoLoUyQCUne4oVLQ91QNBXMEVAffl2Q07XBPzFeRrQ/SSKareDgLykikITVuPnvYdiq6DMsXOQ3Dj" +
            "EFiS+BA7NygXBkEsqBCIupfCCb0LgwuNtYCcg//JtpZgRWgWmGqe4ZHNseWUGqJsS0GXglgwT6cP4pjT5ZZDFGHAqOPwN2h5Pl1z" +
            "jecoN3ccQKa+EWYROWhkd5cEaPrZfLGYLzaPT88vL89P5M4kWWwenh63izj0IVMuWb0raZPIbIROBfUiSFvReoMa1IAdpR7cA9KL" +
            "IRJpodHO5AO65thQImyAl5GwA4CCRptUASNSfO8uhfCx40dJHAXayFN5CVGhfH18AaQGNSa+DtwUMLTjE5tEMdwHwKbANcX7ocmC" +
            "FMa+R/YV9Y1lCnCGeiYrQJpKsOfbO6gJfQqJAus2/Ti0VAtQcBfo134UmIHb3SVd5K6jWWmA+UFIABTsKsBJNJsncFeWW0o6jBEs" +
            "FIzSA6zVZk3rRFvJJ+rFf+iFOUtqxVo+jfazaHENcheWCxjXiSoFOQFCzjdhVFiBK/a0onX64/4ZopH8ZLmIPYIhUdrChlSzvsB0" +
            "Wj3BRzREhKYe+QDPQO0L16WpqB9wcOAL3oM35hO94gLQvID6sE3zGXYmpNKgkqLCMf6sYWxy2nvhTkAZyh1FCeAUBL5BaUHUoByw" +
            "w3ReAHsgcYVY6bbTRou6dhA9ZAjAoPu3EidpTk1KuQevPgHowzrhtwnNp6GlsdE0bMUtI4jino0NBLklRiKwnOhmUaoq7mEPVQOh" +
            "oSiVeqVAwN2gtxuEsshYIvQGzyctJw2axbkkqKRtEmdwFBoF4m3ya3EWRnkQsTheCH6m0FEVALJCvMCXMVQblZfcRcAantr2qGnM" +
            "6e/QPexSeqcURD0Hc57xuVzTQkgs69LwlTq3FAntxHQNDbVcrx0DW/uBtE3JHG4oWBJ0JDZ9IeSHS5pQ2YY+NdzQClfq04mCuaG1" +
            "eHFimvmhB84nBe2bhtohh8sEO5qmIGRbQexLkpo7we30xCkQVW/cwxRiRukjwWrZ5j2Iwe+oekEv8J1odY0GKPS2IAVchgrTF5Us" +
            "Fs8LYpH3iKbAJqb0KPe4yp+rd1gRQDx0PKS9qrUaIzIEC6S3K2kN2kFD/Y1PRNqJY+52S0tjR+EkTiFcntHQi2gsNxT29ZImnzb/" +
            "+Rkofx5jPQ7lXmAUKVlSieJKREdC3oHkHGjr6ZaOXXMnPU1Xo/9RitCDvFQ+PJoC7PvaESJg+FQFICc51rgjjEnoZmjISWLRxdX2" +
            "fhTQijuCkJ4oMmFkE0jxHoqhUoUu4B4QqEFLw7OfEQeQxQdt4sGW/L+Gd7Q3p8OBmIoalTxLKyvxCdG4eOCalKeLQ/9LeBorGe9i" +
            "T6HDnRn2wWcBcLpeb0FLuveg6cMORioW51g46L5RWgx0FATXwz/7/k9QaGi5cfcQiRzMfwFlXLlIUedawwvL2VqfTJ+RM/5WPClT" +
            "s6EwLQka0B8mkKNKlW8J+oXAFr0W17a0N/uHoOE/EvTzXw8h+V0eZ6D7ITrGxHkSo2N4S+CRxUADfuxa/Gw6VChaPYHVjZacAtY1" +
            "zLGBgmU8Crc3vAQImHYeOiZ0Rui4/Hw839Lr5QbgezjBjYfjABt4uNH7rADbRhseDqgfubYbzYi9sAuACFu4BbvNIoZJAGA06MkX" +
            "oGE10q3UIJsAmLhcizucTqo3gBw/SVw+FPyXoszhLmewovBVxorUH+x4vVlQ8QB77OCfzwE+sYVtSZk8ny4pDMjh/Rd88p+/33//" +
            "Ply5/GqkFg1sg44NpBwcTP97Nl9jkTNiBwoALNL1cjpeoCgZ+qR3AAY34JUxGuBILBAyFK1hsLeb9cynZiaEq7MU6AVwatRebdEK" +
            "zIDCDqP5GvZ8vVyQD4FaKnpilxxmvBTn7PDx9vv9cEmvx/2lxD44BNhiK2g4oKn8IEqWvAKgawCh8gygkSoVRyRvlW1j34nXlAsw" +
            "A06yDYnTEGEuIA3iIsLwASPiwK5Ms5rBCHhl1LvABAYjvJYbkT8iidmYjMHANB9vBLgl7pZfjx8fh0sGW0LvZ9Am3g9DFygU5p3x" +
            "Ekaf6FoDw2LFcOlhQPoMqOiGOxr0HmxxHQggcLjFuAhxNshL8ADgjgt5BGRqqLg0CdZ25e2SwkLBSwPnOtw2MEoA9AROAc6F+b5x" +
            "0ys4CzUsOUGkVtHAv/RkaR/Bm4HYUzKbAynwoxiaH/IFhxYAkcGu9JbX4rHTGEgMxaH1MQl0OgZx+cxAGNhwl8IEm9uDmKWOvhQ3" +
            "SAg5lSqD0gSgJAg9oqcBPxOcdT7zQahxRKln18P+RKm66aAS9AK1BAy9Z1ErMxi8YNgXXLqCNtsuZ6HZUS/2k0niWsTs2j/T7q04" +
            "GcoU9ABnEhZmvV5AOtpa+zSw+YT3kFy4pvCvul50OrYSaw1m8MwAdAt8Q5+RMAtqsM4u5wuDoZD70w2YrGoZsqAxYaRc+AwwdibC" +
            "ywD1w8MqdkTR0vcfRTeJbmQY3Za4DUwMbIyAeuiO1e4RkHfBdICgd4MWTfBBfjlnNWhVdRpiMfaYUFhdSCbUdymokZFE6Oymzs5Y" +
            "4umIPyeB4mLHgCFoT2n8tTwGMEnzzZPc0pekA50C0eGiqpXGB7YG/aPWtCYD5NBqDL97hHqMQY8aRzKIBVwAeopK5TMTEwdRCCa3" +
            "zbHW3jftDDgFiwarnA4f0KT7PYAuGV32QENBm94eQQl4VMKBO+oZ4sa+04kL/pF9s3x61oKtRknhSGAlWu+2K/qR2FXGPiZJoDB6" +
            "SqSV0SNhDKuqwHJCFQqfK7GYVnuH8lxALRVXeiY9waTXjDFgS0IFYD1HR7UcifZGUPnrzWoO/5R3HASamDriOhkeCMHIh8QGdRi1" +
            "mVzIHc5awD8INe+OYuFpduFOafxKLq1INkZouEyPwb1egJg2wpNkcPI8vTBiL1EtLLQXNCMQMiAwEWefyYfZavewXTFu7gigEZ3O" +
            "TWfUngeD0AygWMKDzMlIZAjKlydpoKiNNPTSPa4iUZ6C209mkbhZKOHIieEsokHtpnUSfUlJ0f2HpBaaXuJFil62J96AhLVsP1kI" +
            "0F4vE4a6teGRS4iz69GiSnwA3w30hPAg0BzxYr3dLJnGkSAhEyUmebit7zi/4IqJWBmIgIsHcOETmE06AiexOIbjeHzBFMH+/e0D" +
            "9CwIxXoJu0jkTKCfKXmb+ebhYXMP+5MtLKaBhHBU9qQkATgZgZCYYRXLY8IOhmmRBJ7Oh1iaVjrQU0skFoiXaZmJ9IzwIUGx2VOv" +
            "F0oe45pB0Tw9Y98BIc9Xot2O0jBZWublyhBoRtkYYosJf/AIHkMdrYQOTB3xgl1hYlKrnlbgHcPgSzAoTGcgboGj10k0r9E+k2Di" +
            "wUBNaNAGwlMnTxJUEXISV5KvG/pm3Pn9KeUm3DMqpigoW5JI0PnBjOHpJGQuk0wk+3dPJUnUjRE4utja3dePgHUuFoxrMZ4R0qXU" +
            "jz2K39HW4mjl/A/wRN2NwycinoSqXa/BK9QEw8NH6lH6i5mE5rpRNlsyU/d0C3C2RCzpx8S+3O+uPT8Z2r17tbxkw3i54eJoLpOh" +
            "wYQaTvKAonZ7Dca59ZnclJlicCjUtfbYLBKVEJ3Kjxq5Z3SVmJQbTwctpy9OGvpMA4q9hs6ez5MYfD6XbYTzYyp9CfEcDVH0vL4E" +
            "UBiv4q6AQgTe4mrHdAk/Mb6EdRnXphynNKMEDBYDnKK87/xGTY3fS4CSkZiC0W984IEzYsuY0WS6OjTd6XgUPZg4pqVnUDDQXq/O" +
            "fI/Cn5ZEBbReqkvxOmlPXUpxpAOa2reVRD39mYFBPuAheC3QT41W3cyziS9sidRrFaoXSuV0uzCMhXWeL4ISWu6CZGokVUbacqGw" +
            "n9TbkU7aGdr0TBJhg+0UD9pSYpFruv8GuYfRIIleyFmidfRZoiRBI7rTeg8tHW/UhsbQ1useSjEkDpZzoecLP4RPac0Quxx6j7fw" +
            "QbnrFN8ZwW8Y6HoF7XEZOhjjU8B0ElKMCQ2/KyAhIdNEOgSmAw+i8mlpUnEDAYIGiS1IMMzRgXOJ+IhdNvXOlxlpjxNomY7XvO7v" +
            "8TRRStrvw0IpFNx6gem+CO/dvzM0esXiJRTcEpAJZKMRoJmJ9TmeiKY+jSRiGPd60ekB6m3RGu5dRQPXUH1SVEkLJgglCp9ejh9E" +
            "eQCp3T1Oc5dmvQwJ6eNDTCrrND+90IkenQQXNLgTx12y1YRSrj4zFoLa2ivWWwnTXZA/73GKgYxuS+RAx3BEL3BfBG2BSwTC0H7C" +
            "LtFJk+j1H79dYJouMYgkVL2Q2DhDOYYObbB6AwcwUPxpnsU+a+Xr/dl7qiZtGPhhVKxkIIguHkT+HleSWK4tLoXkXZjmuRtkberp" +
            "Mn0cZJ2Cqv7oHe0EeXI/ll3o3E8gWR69TlmNJKh0AJiaXFCePAG9ELK1hAiZAuNz26bWDaQoBAk6opWoLaN4jmYQHRKT/I4ELBiq" +
            "ZrgVQoRtZwy2qu/ZpHs4w7QFOYNHhZ7Upky+ERyLIhYR0Btv6rwXrbKOvJkMy1OLAuHpIIAlayES7Ol8ZuKsic0WzhWa8NIM70zq" +
            "Hj+ZNPQhbNZ2SQeLxetixFTOlRCV9pTn1E0ziUt69j27r6kmbqcWVK5SVko/hMgvTP7QU1CMJHIMCVkJwKNv3+jKJkOEydY7Nf1N" +
            "BKTeBl61JAOOQM1QooROOvr3yaaGFiZiIOr6BY29BOV0yZOkdeCpY02mRIQJm7pOC6ThyHncA4lXSBhTk55pMB2CEODU6ngfHV7z" +
            "T8D/vkodeupZJAE1ioUez+CXWsfb8IB3NiVdXL1QZn3umSnb1OQ0haBcqSSjRwly9vJnFLAeaUmSwhf3njlwxKeqRN18+kT3wiRt" +
            "8Iy7ctBqWgcIGMAmRcXO00IAJmjH8pNJqfAZFphJBJAGXwcu78hONt6VEi5yPZFZ+wnx9MYzuC4eAk0X5c6RWhmpCGCRkziZNICE" +
            "3J/p0fvdBYaTBAORkxhQYVAmEjXD0IbrzSeL67QIKQogpCGV0skLqYS6YyIx/Z3Wox1dZbHzAu60aXS1GrOYRK0lqMrtJ4/qOLMp" +
            "EUiNR0a97fhRbjbRr7vSgF41cJIYcS8sKq7QpP17xlnmc20/fQ0teF1LJEnAtZQFCo9KuHYgZmYlUvi3hTJiyeIHHXmFnZf0Hm/Z" +
            "j39WJenOT2BmSLRZCn5I0CtT7JJkZ6agbiSgPuoI9qQzgzQvQlFo0XvCQPvwhBDalkiueJQyJ8l0aM9QoqyC3ET3ExoxUy9h5kJW" +
            "yiB1p3WmdWcp9UcpUZ9pZcbnIiQhwJNUwWfE+hMT/wOLSkrM17F1gXaaRT+F4O8M0yiBwCDW8O7OnZ5UNRAJSpalkDq84l7aY5ra" +
            "8zUkP64+WVQrwkFqk656ofdtYMRCEk937P4vWDT0tS3WYX+hlOvcqxEkQa4xySeLhsxoaVkS++a7QqCmrv85i2pXexr/kUWlEij9" +
            "/8Si2/9WSSpDjBWvx6Cy49D7UbBRBg2Y6UUBdJcP8uIZx9Hiyuj72lNdpdciPb79Pqbp+ciQGMsqdemcAZsK0keOFy+2yziCqjOV" +
            "JMZBLoZOGPy07YkJWYJWaJLFLPZwY2tIoa5ueXo6QRFwI3FN/I95otGi7RyUB+eX4VqTWVFj5NpdhuxA9IhuH5YfRGGyedpinRaW" +
            "WgCYw6jAUp+AKPIamgHXow/MCPAg7oxph6FDTDcR7/SDAIMwgX8+80Ei0MIN5o9fnxYsv03soWbE/PD7cHj7OEv+peqmXvxuywLx" +
            "VE8VyYC3RfNhTmIxJ5AeJJlHgaUYYVDe4vFpu92sNg/r0ML5GR3I/dvb8Xa7wC1jcBREoHYwRf8KjzlgSMasBx0gGQeLFZyeG+MS" +
            "k+nMdo9SBvP4vGatYduWuObvt8MBDvQVhqMEI+Oqg2iBsRuw56AmGd3RiaqprTsnYHALjoDDAEm43G52T49PX7+97OaMOQ315Xg5" +
            "H4Al9wxylFV6vkKWaFygzMXBsk3GnG1sHnMBgLQmxBTqZsHKQ2W40Xy9Wj88ffn67XEJobZH4u7L/vf7x6/fxyvD++DgC7BD20MI" +
            "QASTG85YucJDglh9KwIKesIM4Zomgz+L+erp9dvXL7vtbhWCaCyLuR6Jea+shKXdvmK5w1Cx3phV2JbUjBgMFPW90FjZ/mwJTeNg" +
            "leCrKFo+vTw/v3x5edwuZz7L+Irb5f3X2/5wYJA/v8Fs5U1bSxyrZQoWLECeEk4C89bdOBpBgn13WKXmO3682GwfX75++fKVuWDP" +
            "MCYo7BPJySAcw/KHG3aK9rNm+QN5CLxP+0kWpYFrm8FmpSDVhW17rgdPffP09Pjy7dvL42YWQvcMdX45HfcfBzwyoOr1VmCNRVOT" +
            "B5rxE9wYOiwHnJhnrel6Ej91KP2OGy2W6+3u6cu3ry+79YwhNfhHt8M7tp35DNHZWQYEJBWA/V0PSv3NZEJaOxa6MiNKmOCxgIz1" +
            "JozJ45ovD7vdUnJAY3VhPBdMD9zHLEQuec48hzEYJNMhuBsSBVaSslciNGZRXGptYLsgnK93j8/PIMB2zliS1edwxS/QhBeG7bFN" +
            "VVWwoCurxMEfDKl/owk1J16TkWTgR9ZnUvXRXsQLCObT88vzFn7GPPGlMgiLPF/JRgLAWe/IMiZAiU5wrPZvpMq8hoxRuUOx26Zk" +
            "0m0XBne+2j5jh1jzy8pbZg1u2lCLO1eCkRjmYkRFY7VRG11L4qCsq2Ktvasj3nS7PY8PjweXyhcpbIZrkqbMN13P5yvsRpWzGJvX" +
            "pA92r64WsDbphSqdWvLFLWNg0Q3Bovhstrv1CjLLkv1cHLkL9DM3qBBPSbLRrU6rT1LtL4GWivEy4+7kY/HgRlF9S1aWsFBXqlmt" +
            "nhXjOWvIBPhJyQ/L41mKNUqxE+toAUYkNkozrWwNoaQuGYzmMVWzWurgNJxWhwdKqYFcU2qN8Nys/6mlyqdlyFdcUHPUQeaR5kq8" +
            "MfGxDdsnAl8wirxm6WsojRv09q7cerAn971mCZPYcF0XwnpVCV0zxs6Mm3hCUnLOFAVLUHT9J4i6nrGWhtF81kFi15kqpKBjmXUr" +
            "sdy2a1pd004PHlukg8ise5RENKuNpYoNuGi5oQ2ByDOGwGsy68wyoFqAeFHrai9gLcHirOWQ5I0uMNEJFFd8NymYlRDAcrPbrpfz" +
            "kCI29czDyDWZrpFN0sl/KapopQqUkQHoecZspbjZk7CeJejHC3zQdLZk4nchvqIppfE5ZAkWuZDahYqm7l47wCgmuxx8qf/Gh0XS" +
            "dEgkbWbc0/58fPDT6k8qRLJ0ZHup75Z6ibqRoAKvWbeTxYIfU8cSdExAx3cEUNoiUyy0pGgytBAQEUwtIxhXlisW96W29IA7qVlp" +
            "WSon4UOl7uVrSkeaqavvpZ9+NGNIZSl11FJw2AmcpHNcUMuTOe9tGayGlBJfKX1S99ImiViy2ESK+GhZtXu5xiUTiQ5ZLCrLpeSG" +
            "KRUmqyRxydqmLK8hnOKZ61jfqAM31CDy4K6je0x8P2RRLauWWJtk05cTqaeaz6WGjt4H9AtLTzupKHL1QpUOKNBuiJ+uxVMQegRA" +
            "LOFE1pDZLO5jqJoVzZmEz6qWKKYRXaK9WnGSzHslEtSIKfVvdMktCcGCNYjDxCGQCnEWDLKoFChZ/599KboCiP1Lsi7Jl9DtYyyR" +
            "ZBBa6uiwLmL6dIaYRPQtAf2FXiVoQCJyMzqRAKZIaTwYHwIz09G5R0uk6lmqdvggjIvRHaBLH7IFjNGDPJMC2KuugB1YUMCLSmUz" +
            "8xoBD/xTcUhnVBfMSKyGQaVYBz3Fy6D9bOlsF8Q6N1o6xvbI9OzP6qXUmN1L5j2WoQG/ztw4tq5TYnl6wrAK41SwyZDlRiqO8kyH" +
            "l6VYawSVmeeUtK/lSVLA0LVP+vGlQkGKvhko9gKJskrEO2EBychEQcU420VnSIDrRYfoxgDdB2dJ9EI/+TRK/EncUcaTtYuFp5eV" +
            "sveBJQaMazDxeb1cJXd9d1ZJ0maQBIDFrLN+fEkH6UD3vUzTkqBSouugoEh8SxK6NBq0n1BQEohqGgBR6FOpcTSFd8RlMj6dHjyw" +
            "BAupCpic0jFmctQsYukk83TYkhsLClN4ZTp23lG3svhFojmyG9I2JtklSRXe80GGLltmWBDStJiFTBVIjqiW2sqrFFDQvg0ta73E" +
            "/TYk1iBSY+iaz0np8kDSk7VrOhwO74kiGtNfkWAkay7u0ZiSlyREkiK5Xjof71S17hWubK7yPiMwOvp1D9BCmkLvHuJvAMmo81LN" +
            "9rToTSXR1nsghzZNp4kHaa9hcMGVIJGpjSkU/pwXTeDZ8bdAZNRON2ZqCh2FY22p2HoRSS2PljTjSCZEE9SWQJT9WSLE4jd4euRc" +
            "KcIm12ObJCuquwYoC7q4U/xn2nYeOvZMlrGqz79fk4/gSMpmuWISmmQB0mCBPHAOmCmTnLDwAvs0Op1AFAdego4SEBQlKNDJlMyQ" +
            "pIZgRcSCsBbNZ0HSZ5SHekRqJyX9rAMoOqpq6lC7FLdg7brqTvo4JMoDvwGQbL1gXlFivhKvp2YiaJYqF6kUr+/BDmFJSxs84We2" +
            "LulOUV35w2gJvSeR+NmMqtkWOMh6BAJn6XpsWYTQ1J9lHTopI6U+k1xTWkgkPG/cvTNGCBKd45OKRGhx9rQKfrhl0vLY6qJDCR71" +
            "3aBrDH1PV2dIKs2WfScppc6a2fHkrkeYUpU8UUPf68xnl56PhpmTWheQSnGHRa9Dyt4lUo8fbVp5XUNkSAyPcXQqZ1JUgnedIEeG" +
            "jaRLSgr6m05/dFudr3NsbKhheZI2yRJF/8xUMsYuOj+8Zyukg0YiPKKPpRizk9rLTtpyGOki7fpWSl0FOTJRbxr3CLTWJJKRkrZS" +
            "YhKG668s1Sxb6YiodYiKvEqFz7MCdgQIPXXlsOfeK12lvoH5Kukcjdky6hiCHEXbw4LomlCqZsmwVlLDIWVb3Hhd4CJhl3v9gSHX" +
            "ZDof0BEOGGP3cqhGjkwRlFLUjz2SwuFGZ8uV1CnaksjXZbaCHKU6zbgXjPosYWaULo4jnfQmvqdREnRPY/xZNiwta0pKxa3PaKj0" +
            "bguisCSwK00+bIOYLz5zkZ/IkVXQqVQO3a9JU1JLDdEn7jY+a2DvwiRoRMSUmIS5DqyVqsSVVpU7cszpOkk+W1LWQI4F+3klciuJ" +
            "jftFTQ2c7mAUf/lM0IKi2CVJnZmfyDElws1z3XbBkreG/kivdGZaJzDudV6fyNG5I0douVAw7iyWngUBT/8MOXZVUfxBjgJH70lw" +
            "rs/6l8iRVQjkUEZx/wlyLNiGTfSkc3aCHDX8YB3J+M+Qo820BcsCRZP8c+Q4/v+FHJ2rxsaGht5QE+BwGnrVtqPpmEMp1W/pNW+N" +
            "IAlAUkuxXJMVYr4Nl5KhibKTcAqoZOCExl59eVokoTUUklprRjXVHe1Ol1eEevRpldWcr02weXh8eVlKjYlSTgQ/lp3lzlBLfWKb" +
            "p81kDddzroLN85eX7SJ2TWtsGBXrbucS10nPtwxAurqVvWWUx9OtUhHczchW0uA2Wr6ruikIQ5dIzXTNplZuaNbZ+da58fppA+Ey" +
            "jaEb7Tj21ORCgOGf96Zj1dcaDsmUHfbnbAySZRIGoFqVd5ZnDU1vmi6evzeDYKqqfvK8Nj2+7zPlJkvwrGv1RaXAEAoOXbhcOsoF" +
            "FDQrPI6r6tvbj7cb6Ola4IPmfCxgDwCI2imIjUE5Yez11QSLYg/Z4e2I6yRhuJy5XVaNMJhGXVvRPLZNO17MbAYD49ges3ceCSd+" +
            "vZ07XUtsYjXZaAexMwxOELog22jFgTWkb2/XRtl28rRNXOBdw7F6lhq7VtOAXr7FBiYP+qE7/vx9Azy3Vpvl3OtbA5zbZzjVnWoW" +
            "j/CvboKaduvDB3zkRgWL9TZRLWsPh9u1xmortpG7VgesO7hxbNyO0N/VMIXbx93MGE0/8qayg3+vcFNhgKmrzWQVDBIIa1pj8fD8" +
            "GBqGH4d2W8EUWR09Ws8zVHdrgiRyh1JUYmnMtk9LW9lYz1gyjNBlKWM8liqPRzrBYwEjdzqfUnO+fYgtO4ojb+AsAaspwGwq8qfq" +
            "WkxO6HNwA0uQ+nD3sosDIJCZN/RAqmMDJdy5gdlnx2IEJ/S1NDlcxnjzsAgC4N5Y9aZtSNV4bUSRM6RZa3i+SRxcXPeZlWx38zBe" +
            "PSxdiNloWEOVXgrDc1RxBMksMGPf1+l+X5rRZul7s+0CjAf/zVBtfjrXpmeP6TlvJnOA4eyLy8exMuYr35szcuFCp1ue0eXndHAD" +
            "MFBaD1ALDPnj7NSYbRaz9cPT424ZuiaY1+zTS6k832pSdpf3PWFw9fFeGn4YRMv1drtJoNINMHT6sb91SoFfUwY/GU3szr/PrYLd" +
            "AezbQZY8U/mRPaTHc6Ucs84BSfu+AuMY9emQd8qlU4zbryHHbhw5Y3pMB6gQVqlA2ovBdsb8fC1xBpTgYvv8tAwsZnic+niq2ARR" +
            "EzdXeWv5zlRlZC7PB5B9+vq0jFwHAmFkl6waDKNlN1R5xYqNqUlhiDtpJ5k/PK5nrnJmidPdTue8m1poqKaEjsGzsTI9K0e28kA3" +
            "vDwktjNfzf0pv+HbsS7ZJHa9ka/HGrq4Mxjsi3ev3zaRH6/Wq3DMsTHg4H5i32AhfauQ7IYhF8uePX97XIR+slwvnZoIBs/dwoRd" +
            "WC2qsL2wbFDtQ2/NWWftutFqkyhpSi/hMrflDegcMjAwStywoG8KNk+Pm8QNlrttNBFWw/9riRQuF3YCDLQc7T8cGf43UougGKsn" +
            "zHYcSR8a7GhnGoPxbO14GJKGVzqZMdwDZ4N2LSXPBfBZlYPD0RoCLnS1mm+rBoDqdD7vD5dygiTQ7XZZ1rJeL5dLcAnOhDd8OhWs" +
            "KGCo2/KD2e5h9/iwmocceVKk+18fUmORXy9Z0RjBbPP08vXr02YZwO+/Hd73x+O5qGhky94MwX3fXr98+bJbRNCv18uZGTomaADo" +
            "YWuC5XYn9mMeW8C6jDhDbqvick4Zy3Kj+fZpt1qvE99iW33O3H6bE2wVncGRIi9s39rMfLNNr9IpdD1+7GEZsCtWvNzsHl+ed5ul" +
            "N7KGDFwPNH3an4AsqskDwz8+PTw+YOF9naUMctMZPsM2Ql9HK7bbff26mwVYmSSwGRnP8+sNUMlN1jss/HG9CCaWgAD4lbdrBi8N" +
            "rnQLWUvWDw+77TKEHirBxxzqUQAkAinVANjJastW/sQ1evBgz9rdFpihoKhD/pbrzePjZg4x1F1CcAMqXCaFQR1tCOr28WFL7mca" +
            "koFpECw9HUGURl97u9kuPRkv0orvnV9OMsalm6xoudo8PZGezNcxuVYDD58Oh0te9xag3cOXL0+bReRY7B8YehD9cnh7PxzOxWA4" +
            "8ebp+elxHWsnTtGRys5HDjWBpTXD1e7p5XGdSEcw2ZZ9xthxjnPhzBKse7ek+21a94qIIrscTgw2g6Lx5nG3Xs0CcV5M6YrmunV7" +
            "rwoYqF7PWS1AGDUOHVtxjqzzgl5wSdDtglkmKQQeB2F0XjstBytYPDxudQBVAmGMQV5Px/PlfM6q3gS91/DhQ/o4lnTMlVfcVypK" +
            "as5lWW1WMz1Nhuiwr1gCiwMut3J0wvl6s1qwRYin4+aQvAy+EJOFsNYzpgHElwfmFUdJCoauZHRAG1acE8CwL8c2pd4qzSRLBDgT" +
            "JssNDPwsksIk0Kxn4fOVMaBbPVkhI7grqedmHNWAStETdD5ONzw0o5yA/lIT4tPnZ1/lDd8ezrR72GqpJWZrExweTm/JWDFJ1QBw" +
            "woEdpFgkjabGoDsGP97fj1mrHHLoThpRidhNPtXtfNy/vR3w0FbAFOWKRWv0EVgrw+Ks/dv7nnNubFKMeSG4kDoIB1V4PbKaHPjD" +
            "8KCE9YCNOWcHybgCqZEE2gMThfPP3ipJBchwnfS8f2ehZ8PS4+VyFkvVIxMqrAu7sRV/f7yWveHRc9ERRQaWpB7uetjv91g2rGUi" +
            "wfu5BAel/JZ6nTnQ841PlSzu3yZybdZCs9aQEz3qyYmk8pGNQ/SzdTKFCXkZn2QyvSyVfPOEVY4csSMUk3EgUHMzNsVKtE8iFJOe" +
            "yQKSnPMeZnbGxmpdGELpwMkpW7j3R8LwgNFXWbUUTYNiHPxxeOdcms7441/MpMNVj8+6kp4n2EvL//w61k2KbBhMz6DJkdNydDXS" +
            "4l7GLeXFlBxWQ2Az2NqX3NcVSDUd+fdykqxxpxymre4FQuItwaPPbxyZBXUxGszmslR4pnuZbQkikA/YogEtyMSHDgZFUsfIXjG9" +
            "0TAM0tHLmE4ipeIWwWku81XOGb1OBn1mn99ip3EyWP+dCwOYcuSxtGvoy2SA5vPOMhbtHobRJan33cAzX9KyHY0/J+s0h0TQb0cm" +
            "32FzZGqEBFzkZOkZaKSyn2pskGvPZvfiaFGiXclO3JO+thvosNIs+dxpfTKDX73MUGJdp9xZrt2RiY6fJ/tSR6ufWeI3le4pgEmS" +
            "xG94L2PUhcuTcODxfF+YJyXmQmydZsLXUgqU4alkalik+wdk2gDwCwNo0FOFJID94F4OL19bjF5QT9EYMhNJTpjpWmS2lJAFtXrl" +
            "ABEpdJWifw6H4DAn6Z1nw389fHb/4Zt7PwrITS13vkhDJM4OpWicTYWBuORcGKy4jBawdFNvKEVnDACxoBXfcmEywYKtvvzEkV5Y" +
            "KTNzblJprk+OQn17dq80khu+6nEoXBjPjHV+hrfmQ1/0CBUh2R14SUxnknWf71XskowI9Y5EDCByOJQ+mfk2qZMLdQW3PHRT3P7h" +
            "5PDz5PgPxfTJnZQNyK3/5Z3Zl8zZdX4851AT3W1VN73ET3BFtuUJKGiYP3Y4KWPG9kBpd+fgsUrmETEwJz23n018WKy0UHnRYvMA" +
            "I844Fo1LHDBUttKzNaS3meEy6S2C5EPLz1moylw2+Y8li7wj20tHzngSjC7xbJMiiI05YlepnqhCrjCip4/fv35/APhcZBjYX7/3" +
            "ZxkNRO9yutfpSfONPLT6TxCgxSqGXwfLbEeRxYh1a0bLhYc7NXCTLVVB93RlYwWeaSe7hyWs0cwPl49fHqDkLGWFi90WaHPo4Fwl" +
            "cP3HCjYLQNwas+MxhRt5TG8ff/0+nd9/fP/AWkpA/bL4vLH614ZrWk47zhw420a8/vLk++tAeVZ2/Pj5/e3zW/XfAxrDdVtzUkI8" +
            "W25kCoTuULrXMJB/gA84A+rx5evr6xdO29oCVj7uthxWCGQpFdGHA2uNqRlP0mk7sXdSpu2xX/fj7edf+Pz8+ev3r7fDpfi8rfoP" +
            "jFcHMd3Hx+eXr9++vb6+fvv29YWzEpbaPkorM3tUf//668eP79+///jx16/fsCuXTy6V89W/VcFqPY9nRAzEWOS1JVb97fWZ690u" +
            "/D6FScEa99d6YN0PjPLvHz9+/vq1Lz7PVf9GASIud89fv71++/q8W8Yu3LLL/vdfP77/wMZfGCfR36uds3z+9vVxbtenX99/vH/+" +
            "pJZK7V53av99//m3/z+o/9fPpD5nPP3dAJfp/otRCqsYzCZU1n0Lhsl6SIud90raag26WbwMY/ScDMmCPtPGAZ1pSbW9AX8OFshk" +
            "oqvvWf9nOzBnU9NO/SRXYZs5fjmUqpum3oa89obR48aD6RvDYPajoyC7zsSoKpG32RY27uhhUdhvxxrtHs686cBGKM/uR8iT4VmT" +
            "Z9uRxZ88Qks1DaYT9JzvU0obyTA2g+k2w3I06tKAQcfm1K0aS8uoGjMBHQrVqpCBPNcyEzvoTF9dB6dRoWNPdtP60Ax9r+rA6Rxz" +
            "9APoH9scF77hBeZiyYAtnPOuq8yp9CLQRqoNyiJXlTqosFQq8PKuvcKXheOcUfFb9kHFUzT1quxtFdo+qxnDmWoDH2Zq7KeF6cSq" +
            "9gZvrhzVWJ5hOniGsG/tYfBDB6YpiXa2hXPnOM4au4Hgwa2na5Flzd7q911njLkbVlOXXftroeA/TcbJsrO2NT0TTDfWLPOxDWvs" +
            "l3Ht+hbck6oODDMxLKMPvCCwewqPGfUqMTrHahzgUts355vF3A3V7CFRgDP1ZBpu59V19dbe3souPZ3sHj67Gqy26NKyMPuD0xec" +
            "XXgBqaVCphuhqCe/L6zQhHvbtdattFrbsQKzt11zxbZV2/Bjc0j80TfMETu7gFOyWM9XiaEW65lKVNc37mirzsovze16SKfTe6XK" +
            "xukM6Kdsyk5qPA9dV/ces5nD4DjmgK3xpik06lq5TY+ttwomNpQROrih58/nrhco9eQYke2ZMEim6TkLT7krd72J1LiJ59DupdEP" +
            "bt86gFNNsT/W/e9Dn3Y9hAP+uVNcO7jJtSqqUcpZuwIYxW5r6CvDM26dW4zOQEelLsCJns3qqMB/iIOdmuYL38LWOx78RlP5ieHZ" +
            "ibP+YjpqPvMXiWM3HNMxOn1a99lfxXC7HfMyU1UTjr07FVnXMh1wqShXQ5r1OHxkH31mRrcW0FJRBD1JaXK2K7jV33pwR5W9iIE/" +
            "WEM5+gO4PBojz5xtX/wJv1+Ey4QFzaMyvelsDb8vaZ1dimPWZTXbst0edy6uTVOn1xFgpckqsUG1OVyxQ83UqhpSAVbqx6avq6CP" +
            "YuUmsfuw9VkO688icwZWdIwmNs3I9c3w69LzIFWz2ToZHcsZ20TlEOzDtbvl7celyG/9BCPuTmlf3S41vOQsh85p8ry4eqo17LQF" +
            "C3UcX2r0LTYQB+PQzsRGh5EZPa8jb+GFK3fpxb69hHYDxcNF78y2Wz+0Iy/czGeG2vStj8spN8sqYKl8n6anoh6K2jSGqq0PYO+s" +
            "ONcVcE2fXTuzhi6sGmilUYHjqqlwnB470Pd577qT79um/xrNl34SrPx4bQQz3+ttr/VmMXZg9RD7Myvyl0+WNfNVH3oFzDEnKICu" +
            "t3P6kfZFjosP/Zin16JM23M29K3RnNu6r6HCcefKHpuuAgYYLDD01Kj6ZmIngrjzZqtNuHbCJdzDMHTXoYHVTO4SCHq2XWy8JBpm" +
            "j/Bjl27r+mMHLGYy5p1fs/R4hCCnw9RY41TecuDs8qPOSzVVly6tC9OshmqALLU5kCVbV4NpsromVXYJUDfaSbRee/MonAXb0IGf" +
            "70TuYFsr34iCzUO4mikrefCdZWRACcMmGYZqUkC9ooYvUxdXoNDaUH1ZXs79tbxk5wp+zm3MbuOgRqCc3hnrSnWNKsEP5uj1+dgP" +
            "nRt2lm+sOell4cWrJPY3EfYatgQcbY/w1+BhT9Z24c62juPbHvuOLYOZ1KzsjwdW4hZVndkQlvSa19f2dr4WZl1jQ7JaAZgxiNVV" +
            "Qwn01Xb+oALA7nHMTceAMnHjjTdnKHblhbNk7iTLyTKhxJQXz8PdQzhFWy9ZLQLOVXGU8kyjbYe0rOvD6QRsXp3LCo/XpnVapU25" +
            "v3asr+0uRQOYO6Wd1ULo4ePljQlLG0E3jzjeZbALnlk4X1rRLAjd2cJO8Pdo+jPXCJMgfN04kDbO/fMjzw9gQD1znKY27+p2f70d" +
            "sNvn6gqZ6YqyhPML76WoS3rieZtBhht8BXXajwMA5zjaVNgT7ux84grnf/lH4DF9NonrWp7pjkHYOCeNX2pyoeApfvT0HNgSJgtt" +
            "wg4oKwsHGF1DLN87PdudR6V7GfGstlQ0cE4RUIVrsDKa58BPo8HAbVnyZLEpboQM2K1ptX1vkKotOKgC6pgqtje1I4AM7LtPQOPo" +
            "hUymxjmmchmkNphUnkaWMVpQoPiuhwXF/dpesY+iga1v2hr+IhY+tF1vW2YH62goltVCs41yQWAYeDWWnswFjgNocqFfsGAHpwCL" +
            "k5Yc2qjI821e21L/NLIXw3U6mVGJJ5MkKpSxsvArw/R9phOwIg9UMO0wAv/5ftsx3h6ObZ6OmYJduJXNJetgDnD3dhyVhz0bXWc0" +
            "E9i0aOa0jnJ9aX2KoRKhtUqHNWjTwDQ3lsYEVt3jiJKze4tuKIcWHuQEL8vGCgsaUF23Fcczb7YDTBN5hmIl0PfdmpMGARwB5EJz" +
            "tG3o1TFvawA1XirjlOj6dszasehNw8f2KCmtCE3bn2+szTqJ+xEEAd8RovaB2XYtjSHz6AtsfmzCME5Va3TDUIxNlmd53VxOh7ot" +
            "2h5kGw3DCefsRwHESPzlYptAdoyho0a1xwFYCGh/MkDEwU8iE0CIiDaHcmVWlt0u56Yq9u8cYtMaPqhjT/BMY3du+stoEc2ely4W" +
            "w1r9YjCHyXRhrwF9Bxf/i2Mj8PHQrio77i70SFFebmlZwd/K6qaGQQZxxiiY23HCqScLN1xvEm5IqxSTMkqFbm8ONtCTNdVJ6AQ+" +
            "COxDKouyTcsmr1gDl5Ufh8ONxW/AFoEyndUyWM/DJF5CBa+ZFCTle2Djoe4BszuprfVh6YIQfGB7Idx0rDCDPW/z2/ktS0/735dD" +
            "eQGS9W3AxUUSbWaLcLZazeLl9ikBbAPle2iFbBjoe/dmb7jgWT+ykpnjha6rKj5u0bRY3Rs827ePDyryRjlO2I8JG2FWyXy1SWbJ" +
            "+ssyiERF5BMgPGCVaoEpDAuyCpWWLOB2u7EBZFfnsIhVuf94ux2Obz+vh1tWjn2Y9BPn4K83y4RjxUNccC3jj1u4jXUOwQAyGRvw" +
            "0Ajl44L9Qy+IIUA1wUUGQw5ffH/7/fuwvxyLJg9C6BZ/tljuVov1ervzH3YPj7DYljHUjaILasEKdw1AF1CYYzPS50WJ53ZTmxZZ" +
            "VbeXt/2v4/nt7efhsC/Tmx05cHDi+WrHYviX9Xy9fn7YzSAkRtmNWEU5QQWMVTNYXecYZhgmiZsEYC6YnxzcN1xO77/O+/P7X6ef" +
            "H/n1NDI2aAXxZrd8itfP6+2csYpNCLeqwfXaC9yPjgnDPxd0/qd/7ib+vY+oRwgoQ0/tm+6/Uaw2YfvEdHcgJ4PFzoaMRYA2Nqd7" +
            "D4hEYDj/ncUy/G+QEnMLh7OfwbuPKYAT2E99Db3ODvVpwEkjLKJjSre3Cx6XiigDV4LpK5pRZpeIN1nBkcGVLI/l/H4UyAUhajAT" +
            "MF9jOzQS24G+B4c6DoeAOqETz2zqTjZ1ARC3aTfAk2jMfmqmqgxYHmNCtMMgWCyYtrRxtFG0qszGltnLcSqGOmvgp7omYIObhPFm" +
            "BpfVgtoYx7JV1xL+JsBPB4RYvSnHmJzRDlU8i1dfljZOCe0JDlHXHlhGfCmbqai7y8nwDdc0Xc9arvyvz5HrmL5rYsPTKduDCftL" +
            "PrZNMxwzKzB8AHTLX8ySL9tARivjyfNCHW4VdH0Jb7ZQ5aX25UES0935S9wZTh/H4o1wEi7XDoA9VT0MYXodXNPyVOhN86Xz/BKG" +
            "8MOwaLO/qerQZE2ZFwN0VpNd8Sw2u+zNZRR+eYRw27ggXCj4F5cKznZaqbEYy3MOVwE7E1neyk9eV0nAyfbGpKp6OrKUFn/Mqhmz" +
            "S6tMmXKmkoW3+TqPfHYNdW5b9fX1Aq0N+YbJ6QG+LdOg1TNmM/vlMUlsuKuQ37YwsmuOW1dnBQgKT3eSId2BYc+D6PlhHrmhA+ob",
            "BRjimnOecW40hZFfy4HdI2BCAOD51y3ky40MPHY5dJw3l5XnCvLXg4qwRbggHDC4K8+blRe40Klh3XGJFYTxUE95N6YpxyRanmc7" +
            "szDcPa9noR+zwbHphyy9lFl9OakaxvICDlGOBf/Znznx08OWXa/uEMAkt8UZa8wu6VCVqryy4M50IlvNAm+xe5wlcNDggI0dqzSK" +
            "tCwPNQtVsrTiKyWcABol8Fbbp0UQh/Hoee0kYwWz8nJqmnyAr9h1UP3QrUHsR4uvm3kUzGizOzDW7VrkxenWloVRXwvWHxgxnOAE" +
            "MPYJ1AnhCwWc81NcUwDSU84gY3spgKeUmZjWzA3j7ctyHi6iyfFkpjEPvJ5L6FOjuMLW2KMfGE7ke7OH50USw8Hx2TPQZem1LE9X" +
            "GAYwTwqMYQyRP0SB64O7l1G8gCBYMNBNfrs26SWrCyC3Gyy70anINILACZYvj4touTRcYLVhKvLLrUkPgO6QfDoPqjNAuMgN/O2X" +
            "HexLbEMQ+qkrsiOM77XOwN8A2WDeNgC4CuGfPPChN57DkLRq8su1Kk4pENQ4VUxg9EPgjJwLFu+e1uFqyYEOMPpleb7gzgV0/jhl" +
            "DKjWBhSKLw+NJW5nZGE4pU12zJrzqc6zlsUbQKGNERifBzr/9d9jZyIwwHq+nkJm/MP+gtVxf9gfzx7axvIAiaCkmsICaLIs/L9v" +
            "Jt9se3vspxJEGnC260BCDKtuXHcwutyA+Hgu4HuXtt5E4Gl6Zcla28B1fLOGOhoG4HN/yqC5rcC34Mhdyshi1ZPhwpGeJmoXz2lO" +
            "ZjB2QMLArgpWwgFLuWbWBEYDGGC6LTGa6bNXrTkp+uZqwKFwkSdod8+xboUDH8uG+DT4DsgdSsDrz5NnNNBWgNSAAiMP9dy0NK2u" +
            "twD7QW0IAgCOEwzpaKmGfuPUc34K++08L68MXJUVyf1kwRO3XPj0w60FxVzHtfLSMNrGMONwZl1b1yhHyw36FKitnJSXBHGVK69r" +
            "bStQN7jcFdgy9hZupZzhNhpOPNQDNEU/hfP5omkAxOu+C8MWmCdPlYqjZxcI0Ki61pyNLTyC8zB68WYDwGN33dCHNphY5Tlc5fDZ" +
            "ruCsN9NoBvB0xikdBs9dLPrBwAJaoNJ6Gswia4wweHL73jEaPFfUNdiea9351noFHvXgH0646jBYeV7BHj664+BZMBh2wO6+MS0a" +
            "z1wvLNB3qDoVGs0w2mV+AzDfeGrw7LYeHDgNrTPm19pT6xk8Aw86UCXwTJVV5hdHBevAmHyrLrsg6IfWbqtT4xqr2J0sfyxrYwZ/" +
            "XKkmO9gqXASmCpy2bEIfDrI7tG+VbSwiz3CDqczU3FClafbXdws0DC2wXZcVMbBs6w39T3DSHId6oaouxtwwSmzk7V1NUQQ1F3pD" +
            "miVgGngs089ysqLAMb3IBHvhtzkAxvljnIIQohf5KrvNPK9q4Rj/LnsIN9gzdvq9kbhmbijvuq+BKj0cGphXHBoAMzjqLWsddqz6" +
            "iTu8qyCwwBXhZV/gqi71rHM5B0HSdIM/vF1rVhWawB/jLxUkRg29dDtexyDCVeMwOJ69IILzHqnzKbfZ9g4sPv0erLnVVWaSn869" +
            "H7nKgiNxvkxhMrT1TF2PqclDg2ih3mpzaY6FHVeXQwN0rqx4vjhduiiG8pib+eGs+EKVIN6pQzkt7Olqz/rrR+EEgPrRcnW75mFs" +
            "l+XcKg9HqC1r8oNn63IdF6662NGQfuRO4EFCNg/F9Qb1V5Wx3Z72PbyLyQ2/Wum5j33zbIQq/7iBUPCDt9vmhucKiiLyhvN740aW" +
            "soIvTrFvo9i8mpFZfpyVH0ymetiN15MLiaoCf7q8VVYELzZ49Zt9682cVIV2/X7sAQKM6WlrprjNoi4dX91+ZUZswhX7Gk/7yl46" +
            "KeSi+zi09Hfbh4cwPY/hHNbcs/L39PNQ43/U3WLSfxLrAWyWYbrRcvf88uXLF2aAvn152q6WLP3ghGdWYTBlK5lTU4/XCfW8LyUD" +
            "w2SkuynDfyY9+Ip9PFKfaMqbfNh5VnE+KoeWceggPAMYycPhdCvagbXyeuybdKrcJONo6glqf+ZfSC8GM87G36IlSjcBmn/G1Ou5" +
            "3fcBSzI/Xr/jRGaFy0xDtk7mhR538Tnwa9Cvmqlb3lV9Lvb+Qh89oFRSaTJ2VgrhG05AZPa7l0ZrabWxdL+p7qPp9DvW5DVagx5d" +
            "dJ9uxpEnwGOfe6D+K+X4s9enXRRanZo6IzeKbLrACLjwuPu+5lSDbsqgIQEZYVxU+nmC+s+n8PUb64cn83xTJqwWfNop612g3fPn" +
            "d8a/k7mDde18eX11P77/aOfL4f372Xr+6h+/v02b169x/v1nvXp9jc/f39XD64v19v17vX59mr5//z2tHufj8ffNfXndDPuPfvnl" +
            "MZmKtA82Wy/962cdb+Lxuj+3buw2h7fUeXiMx6IYw+0uUcDZ86etUwFtmHBSsgN0YWzl+0Op/JD51Cna7cIua5zVbuUP+Bk+HK52" +
            "HV0Pau2UdqaNv29juJw5AxT1fLOOVDu484U/Flk5mLbRpadbZ1kDUG5vefA5YJSZ5lWDAfcksgY4sw4MJbAWIFubXW6wdI4CgLbC" +
            "hC9KMeG3znC4ckNfMUyA3eqLyzkHZgQObz8Ps/79PyQLOSfFDDjN24RNv/34fijO53z0o9nDMgjmQK2b560PEwVv/lRdf59gzP7a" +
            "j06bDVE8lcEjbMrq9WUWb0HX0fLN/bnv8h/f2+Hy66+i//hxaMw6N9e72EpeXmJ/9eXLzF1t5k5rR1N1uQ6398M+z/86ZllzulEC" +
            "+jC2vGAJvxs+c2CFs9ACGLbashuay0dep+d9OuR53YGL3CBZOcnTcpO428h0RtcnXFe3fXHL0o8CXFfCdEAcAngmyRJodL5OfN8L" +
            "bECsccozgNL0UBbH/JoOt2JsLWtMkmQ333xZbZbhMqSvZ0LmyuJ2SSHUZPusbDjP3FRG4M3WyWa7eFjEa+gVw7Ua4ObyeLh8XNNT" +
            "AapXzcT5f0EkpUEshPFdz/Ed0Lrr86K5FcW1zm81jHZa9zCpKgriZbLezlbzZBH6cPqUvImJrc6XCwd33cqmhkfru8E8WW9mm9V8" +
            "hat7PiPiVZ2m8C1uF6YN8qIuGP5j93SUyPi4xZL1FTAssL7NLc0u2eWUXa/ppWgKuOSu7cbRfJms1jxwzm5bUzH3zhfqyBsOsjyD" +
            "KuEIcTeMwuVysZ4vVlCo8NIm6pMsL1Lcm/oBZJLOF8uWWprFSl6pA8+PyrWpa7YZ57jiLS/zuuU1HbbjzxcsWlvKiCaLKK/RDYrS" +
            "SSktZTKthq/vWS6x0MWc1+RbwaB3M/gYKXaJnZwctsrZB+ybX0idnO6mk7a/quC4xRt759mG3fYyxofdy7ioLg+TeRGdjPD8fLXD" +
            "fSTu/UAlqfipzTJj9/r6Oq9+fP9x6QybfVxml99Kc/GwdqvD2z6fsFxgkbJzlxtWYPCtcxy0DJlmeaAevS2dTllNfBrNVuslX60n" +
            "w9o4Px+4i/Py4efqiiA2QXafvzP+lfKNdIJ1c8Pd+OP5lE/Lp8hYeqwbY9VAa8bzxE8i7hsL5S2b48ttvtjGgnt0OpZwgPzZ3J8M" +
            "c6jbtqgMIC0ZG803BBVp1mJrZq60A42wf3XdT4D8Jod8uBOLhUvF2Z0+Iy5TJ/McFACgtGIB6rZ8VOA131X3Tm/GTg2pB5efuj9D" +
            "qfjT5+gmToEx7y+hGfUZnORhSX2NdBQr9swxfjLI9CA2FnvsmZFiebagff6s/uNks6nK9Oe7x4c1uIYznjfQBsn2y9enzTxmAenc" +
            "V9LnyUI1NrIYY3F6fz9eb+ePn99/vJ2zUmbL4JupSc/Xz0uq/1IF0p/uedH65fX1eTtj8xNcIbMvTr9//NzfCplz83H6PFD9Zypk" +
            "1d3m5fXLNmbkfcg+fv7ac4b66fMrtVWzZPO6dezh49f5+PmDmqnk1Rl+ff7f/E/3l+ZQC6S/vu+7cLVOHJBIXsvlwSKUt9KYP8CY" +
            "Fbh8znLEkO0uRe8t17FR3y4FFgYGCszm/HGsLIDHLk8rI14uhOWgKsZos1u47e0K38hRMhCiaMxk+7D2u8sxHX2wnyFbOcGCOUCb" +
            "v09duNnOPf1+JjBj4DCtOIabdTgVl9MlayYn4iyspuxdKBJVsfrZ9OMk8lQtC4liB0Z/MEE2GDBS/dZ5q+3MZAF8z5nxBD11ZyYP" +
            "zxus7pJ2lrwagNVUrfIib8yOh9sQrreryJaxzSOcAzzdNR+YuOPrRNO8nvzFeuFPTT3Y8Zy/BKLjSyRngSpPh0tjxfiXPFpIfTfm" +
            "5+OlcRbrxGzk7ZecW6DYNm/NHp7Xbn0+pc0naqwqdryFqjieSvhL6/WMlQp50Rl+aDfXczHxfRpWX0JtNipYPW6CoYSvSHrV6ZVN" +
            "KN5sNbNgWQCNkwTqYpC3pcLzGNP336fWhdZ2+oKlouyGdaaqaO3Fw+PSLo/7K9+RBV402rzonXiRmOX5XBrRgpXaJu5/qwHgrRYL" +
            "UfFiFjhGX9zSSoWbp03QpXClIbasq4fWMsLVduU1x/dURfLS2zvjOf/zP69HshkoZp05lmrZwyTFusfL8eOS3sqS4xrTsqtkmhDf" +
            "ZMsi2SgGDg2jgIMf8AlcN5A65jgIwN/sPYcmi+4viGIKDeqF5T/SH54V2YVvIoEY3fIcdoBv6Oj5NgVWJ3HkxFh1RKKMYtuOy1f5" +
            "hnEEXLBj/+B2+fj87Yl1zxELHGnwypxjZH/9/DjfONq+q2ppmIGD0PINROwM5Jt+cT0/CNkRG7MoOub8m80WFop/1tvNy+N2s9tu" +
            "8B1HoMNasZ/7dD4DqIBn4SuURcVSQZiA6wUqZr8/7ffHwyGr+YK2sszLsmsKih4NajSXdyk+PD+uYtbZGzJwgIx8O6bkRg6X5nB1" +
            "E4qUryXTvcYcxGP6LJtl53LE2leOU+HEKpAZjA/dNGfp3nqRLGGsOeBgqK4cuFylmcxZkLfqDEOdlcAlbB/mmIMsy1sO2q46OlE5" +
            "5zLw1Q0sKgq9cD7na0INvh2jg6a5XM77379+vp8KGBowvLxVh53LE0DuIO94dXxfqqWhoZ8e1pwYRzduuV6BsnyHABh3teUQpBWM" +
            "ZySv2Bj5OgC+5xROMF92WnKsNRwUMG0uA21O7L4s2PVayFBXbtw06kFDHFsVJavddhnYMki3lbemshgP287xszJgpiw4/Il8VjR6" +
            "gqmMAfFEW8+xGCKX9XoJR5NviV3w3aF8CdbXlwdu/mrJ0W0GG3tbmkS+TlgyIf0IQ1+UDcei8Z1x5wtHZGXc87qWoaIAYXxDrLy3" +
            "cAbuDFx55y+9Qk4o+/3z/XC+j0fme0n5etFehgB1TILJmFamTgIO5ALxCIgYmiWnso87IbeuH593AHTb7VJqnu9v/OzEd5z4bky+" +
            "iZHjiaVjreDo/0xC8lJl1OoZtHIYdAL75+IomSd8pTd3uMpO77/xeXv7OJLpAdSkMVcGLuDZOamKQyukLZwjXxIY5PWcuJFTMOZ8" +
            "Ad4c8HCz40eGda35MkH9evGWzWbyFjFGU/Us/EmGTkhpy411xjK1neQmOJFpzQBVobwJbg0u8iyZJtqxI+X4Id0GQJN8N2LNwqr7" +
            "1He62+RSRuXYaS2vsGQFe8KGhIhl8pFUQZMR1tsdeBdCfx/gCgZv5TqN1EIO9+nagyz0c6S9DHKBjMnrEZT0dutadylzTQCp5A2M" +
            "UjTOl4McL+y6p2PS6Lf3fr6Ejl129Ov/FIIG6j4i/vPFy3q4MOcV8W1Y5FUolcfHp6fn55cXiaHg842f13/8yO/4JY7BkTKJ7pFv" +
            "0OSuyKw3GYAk7yeRgaR/RoHKLAmJkeiZd5nMSb+cz3x3yGG/B+Hf395+//7169fPn1Lp+4Of7//4kd/pMuCfOJJc9f7+8bHfH+SF" +
            "BHocqMwD1VNiJDiiZwDL85v/1//TUhkAou7Ujawj5fiSc800JLPmnKoMdjIBdZ1wuVmEgZ9gsznkDP9KPEu5fLEhE5RWx6mIZdYP" +
            "bJ7Eno9Mc/RlgUc+fb8U+WWfsaPvwEaZ4883+H3y6mfqSqCsdoANtKK57zh0mThQhvNK4DjRIvoOMPruARKx2iTzyF8HY90AYEI+" +
            "ASaK28fhcnr/ub9yiCbHM3NAWZNfMo6xcSbOMHLsMOGrn2SOYgRP0KTWT+YP89Ui3kKTzuYWuabsIQeXvL19vMGX/fHz94V6vzeM" +
            "rsr7Nv3Yw3WSwUijQaffY1WdObI+1IXFNz0TFvt5u9q9fFstn563vhfaEOqIdT5GlUPob6dT1rIS2Y2Yu3B6epaAPErmwwwjR8MM" +
            "EIyphm5UfTu0rCidLYOELYqrpzkuaA+j7RptMwx8P1aRQmjP1TjA0QhUM7LBnuMdSIaJpQoTwIrZAIEMRQ1itJxp1Sno7Xj9sISl" +
            "2SQhX55u+u4o5WZlXjVp+nGomNkOF75lOpGrFPaI5T7wf23lQvxtS2p8OC1L1e0E+bZi34dIJbM1a9HcCTDSHLoeBvKWww4d33/+" +
            "utVFAT9PXiFjjH1RkXYTgIEL59KXt4vj1zXbiOHFNi0x3Yw2efuwmi/mLitrOBoTnleVcvDEzx98OVT955r/+79gbtB4BLFHd7Ii" +
            "1szw+cuquHF4jGlNZQdt1HQEzXz7qekvn5+hDQgCotj1bLtvrQhss/Rhvrrydm2a64EthbeSk05nK7fp0rpiE/Lpo0jfzw29r+p6" +
            "eDtl2f7AN5DdihGoZfcUeS58tBAMaClAVrV+hEkPzaEFsoETSDE1483m4fV1sZr5lp9AfQxTqOohBl0MBf+j6NvPbpvJcdz13PKt" +
            "qR6Zwy8np0vbMLIng/WZozlQ93Oeiwfl/HU3X8Q2Bze6RmXBMejDyAS9emCrqT4f2KMBAG6a4UPkBw5HmQ6quo7wABrXZ1lOU5SD" +
            "aq6nD/guRWd67vplMZ9HJudmBAOAcp8bi0UIfWCM8D3soaLz3nHkwNMLDAJcaMfygrax3CpVSeyYDmtLDGcoz/J2088j1X9nPqxd" +
            "c7AWS9vMrq25egnGtvNfv8TWZC3mlnE+VFOyMqtLZrysVZm3odvV7295G81VcU2tl40Doi4CYzydm2m+dqosc79sgOTVzJ/6j33W" +
            "hsmQHj9/qf7NzV1O1+ZxUVWBnf0+qdlwaR/X4xD5zSl31mb2+ZP6d0y+s6eVdn6ZeGwDcOcPX1/ZX7wANOPgiNv+fX8tO44qOJ2u" +
            "BXRSff34+XOfdX/O/i+UbQzOIlG9+/D6uFjt5t1+X8JlvrbD9ee++/xabad5osragCOS7y+fP6gnpeLd19evuxi//uv7X/v8z8//" +
            "OlfeYpt4y6dtHJqXj0IBMnXHCxR82+y/f347/Z9qrmaPG+f4/fMv9b+OBrPhX15fvz4/LMGwfHELJ/O4fO+NfrUGI+JtfX/Za15k" +
            "x1PKt3bI9DoDuhB+FjtH5JVyHB7DNyzdZzCy81X938y9yY4l27YltKyud+W1R8QJCdGAXmYTiQYNJJoJTZSJxL/QStFFdOAbgC4o" +
            "u/AfEeEeXuza6toYYy7bHhH33XdJ0YF93ovrvt3Mlq1qVmvOMQRVxiI8TehohscLuNrMfQpfhbloDNpDmDMQdNq+Zp2QpUiVECzb" +
            "5vKi6t/0zmJ5//XL/c29IPeG9C9hBHcNSQQPJ6zaUXC4iNU5HF8OGZyKZoKLUw9MjwjXd1dBeHO/YbLOVGBzQS9fnqn+5WTay5uH" +
            "r3/drj1SmsENR0d8b+pLqXBKM1j2TXYs68uFajPFX/9y8+17NVx+Uv+rcjzmZ7IquKwJ/CKVbpotS1NwaWIHzbygtfakZhTASBOw" +
            "EoVGWcn1dez6Qne4EjRMTR9OKB41aqKamTxE03/TjC0yieJVgpcu40o49uN+t4cd9b59e/r2Y9uoPi8vr6n+Nd3XsapGntjAPnRp" +
            "yxiS9jlKXCXwYEuEmwg+/RpyMoqk9kwCViyYrQiww0lnefb+/e35G6uJ9SPVf2g8LhfO6tHyFTRfXmIOHu4j9W173qvt5W/qk2Eu" +
            "o8m7W/WjHaTfak+du8tXal2v3OuFGr+5lx/s/0zK1AWm0Likds1US3hvVsMRa54qTWEWeYwt6QcSKSWhpIDaEseBY+7awi4o63dm" +
            "htEcS/KRA6xZvYz6IIuAkQQ5I3gisc7UhVXD0Ah0gleuLI2txPOtTuB4Bcmex1QdaScFFIF42CQXysg6smM5qXBh1b1EB2euIyEv" +
            "lRLTKCS5CPHkSSRAODBP8O+l6hDLhna+lB+Sbk/KMv1QM9EKAKyAGdHnkEC5UG3oQkpWqnvCxqwsjfcnTsoghZMwNGG0wmCl7cly" +
            "Pnyefr78fHl93+4179BZqN8ENbi/GOKaRHseOs1YLCAZMkQCysrzQU/zZGtaOtao+oSc4gkCDWtWI270b8K3IvXUUuuqYRiFBpqs" +
            "iRdKNQJmCQMAC63l9YgXTejlmUu3mU8Xh1+vKZwi+iPelfBuCyVzM5vUws0+Mw3OBCyaVkkDOc68ICymFmeDFbEx58AXfiiBSOVP" +
            "PHacGSIEx7Ii3vCZ9aEnDdQl7GIfXN4ae1O4GAJNEiVohMavtXiphPtFNKb+2AzThVNCMx4IBLYG4xQw05kSQuZbE8JoNC1hfRAR" +
            "XMqRhOC202/Z7j74ZipNZj3OKT0af1LmcubpuWwePfeaN1kzpcyYxBpFV6NtaZzIDyYN1lAKmeKFKMWdATMNTVxDNL358Qx0iswj" +
            "Tij+way/8fNOes7TWftG9TyLms1SXlT9W9uNb5frh9vYv35M1p++Xq8W3vLherWBcmiPuxSWXLf/9nx8T+sWes2Lw2lKQsu72QSB" +
            "McHB8CJ/as9Pr+/v57p+/oYGy2oijusmMQg+tXyEKWu6i0UQLDw1Hl9Y+F9l3749f3/Znurucqn6nLort26N0Ond+6+fYti6h93l" +
            "O3Vt94Vvj8F9OPXp5WfzWf0/fD5O3WdaIM3TN3ukpUC3dSy4X1w/foH+v+LeIgE3Sbc3S41YYM/LxNJ8cALIyE1SCQ0MaeJn+hL5" +
            "mSdXqXyV6h8FA1l/NICl5iqZPoBBL7C6mh1DSzP/8pnFwfzx9EeYaxwN//nxEQazWcJ87I/f6zUuzDgzWcYlHWHmv257QYw3JgJA" +
            "C/Cn4OIZSupxC83MQy8+ndEZs0zYzskJR8BkHcshGHi0WF3dPrDoV4cPWJVLtJmb69+CBcKxojfzTH42aqKoVtOC5PL4k6Zz0/EC" +
            "ImHoz7wHKdS0zMj+xvefZj4iy563t+tedIQfBB9C9s9xdWfg+d8+fzO4mvb8b1aYXljj/NG07p2e4o8B1lMit85ZI78+9SU4ks2r" +
            "RVA5Bw22LeNpfAQwjH8ysx+P/uMPv9r9273wcc/fe8rfuUXvGyFiZMiNR6LK9pd3nNm7FSU8kcSdMEkCexKEzk4g3n/j7Cw+OEaF" +
            "U27mpsm1Imr0UEi2zHQhNXT0R5htZKo0KU+oMRZkEqndPYHSHvLdz6fn1y1xZ4ShcIZmYnDz5vb2/vHzly+fHm6vry7QrTz4ujC/" +
            "/2L4HS7M7xda1ELPSCqQjNms2oWeqp438TAH9aYLiZcpzGfuTNokitHXDIwCnq9p7QQUX5CCL2+pCvX/+jMJO64MdlE1KnjAvKwd" +
            "uC6j4cVrjSZQNoMcr2p3hgYN84I6qVcSiTgKSYZEuIcmJzbAj3cmYNftaPgETXh4vL+Cb04E9aUMnqkZyYTo8WPlCIWczmoap5lU" +
            "i6HUIt2/wl97foPHfU6ryyPVv/pj+f2+oyaJRiv/7ktY1zaJiJuiHvr85dNP4/4xrE5tuFnYbVGPqi+3l+/Uf/BbDKQbv66a5q1T" +
            "11HbnYbL/xj/jdgK07xt8Xpq/fnzdcJQOc+fzFGjtc7n1sQNlKIEOaYeNO3qDGD+IUDnfz922K+iuI8t92vn/f7NB6vaLJtpcQpQ" +
            "b163+X67T8thOL8dpzWGf3299KObT7cBjXlzuIR6ebMxdXJOQ2OfIXkNsq1mTuJLZ/4wjtSl9V9vM/2qFjEugOI8l+d5klCUCJip" +
            "ohE1VPD9pvJ4LOrinDfl+7fLO9qf/i5KwZ96eBaUkqzWmsvHr389MJDAYPJKrN01seA+hutP/WVeaAonjeY9fmSs6ef+VpT4x+fX" +
            "fP05PX9O46WU8ff/frvuA3VBX3lZJr9N8x+v/U+/mFXw36yHj98udN1CCjFzBvPA7IMJVzDrycHLs586I3Jo21en3bHzYLJh+KLk" +
            "6vHLp5vlYnP3+HAjoGEzPd+8WqZ/1lAa//xMv7/+pXro40V/67lOFPztL9Nv8/ZrzP54wPRP29e++69hm/HXfxMKPBIbR/WLKZRm" +
            "im1+DKpW+pYkIEj05Z+qOCFMbzWPvHBo1MTCF/oz4upomiMmkphelCw3NwTZ+0ToEqgPofoW//ifVaF/zunHgpTRNP4YJf02v42n" +
            "sA2wd1zf498o8onFqiys/XMTG7+m4uNpM+eR0oSOvxq+rC+JsZgXx/qit357t5mDTf0x9Zflq2bSO2M2fITbUVP9zVziWmOexTAj" +
            "Xwd0/GUw1f/x53qjCKCpDzPCNwYm4ki7PQ+2dMLQr+7+LqB++Z+S00jsYMLS7c9YLs7VX4/LReyqTiDYeyEu1asJpttvZtFc5/bR" +
            "0Xm5C8+obRE6sDgcyuLyRPXf/rlch8mNA9V0ynGNObtp/EU6O2a71P/62e86RdwlQn4xyVjwVAyyC/eTZRtUNe3xcqH6z//JpmTq" +
            "cW0/fL1RGSs/eb9mEXc29xsmk0MKswlijM9fqf+Z8Va+EjvoJKHEqMpzKWTt/tI3hdGBtYOTs0w8AY82ikPRcWzocnr9uXCXDkZh" +
            "pvZWqj+lUDDWcjWk7bxo7BjeXGP74zntLU5kF36+ijzHsazDt3ygo5alo/GxkPU7qf/pn7Nj/q75+eGqXI6biUvvJbdfv35aoE9Z" +
            "q9yAQRvXIsplQW7bsavO2+/fvn0/quWnr18/b5z2fDgWo7vYMJ9OIqXEBFOCgHd4+fbt5+VC9X/9/2voJqOGOJpsAk0YN9ehawnI" +
            "Oc0s297/qHrrNq4Knnf9zedfe+ZwOFfnktzuVWGwytgggn7d7Ms2zwarIcx9d8hNpyltz5qia4xiZE69G8ePD4kTe9aiKx2Hkevw" +
            "093VdXR5JGbQXa9YXqmXuhMn9ljbbnfKJ1tO9eMvSybcK/X+rZ1U8sk/ZRMZEkkIodyxHXvzbuM5hjBFkxDYtt6f+tF5DIuKBdvN" +
            "KExzQ6/GdvFZAL5gu+bKy1WsXn42drKM6DUzVb6u6r5vho8L/yu1FsPISQa7y+1xSJaOob5NiZ8pVXUsWdoQOwD269P4WPR20zVT" +
            "Py5jfJe7avppLy3sfWzYj+/+U6zCULUcZN+qeKxuqmrTq9guu5XxbdHUaowNs72hV7BQldlbfX35wbgREDfiDG6uSA7GE/fbleSz" +
            "yMk7j94/fXrYBNjIPIcm8qsg46+YSHQdk++sNS9fXF+LS3Mb4+oqhyUAt/j9jUfoPED/4/j8+56geheSZrn3OhJkUd52EvjDRP/h" +
            "Rr8WPksmoZZyxZ6kih+n889PW6Iauror85vMdz3cxbbq9W2EPOWpPm/77VRff54Ol8FQ/4vAKybE1D0dpAvv1Wi67OYGDtHdbWQM" +
            "tVAmyx/5rKe3igBQlysSIhnogBzb+4n7Lc/uyrRSbpjwGo7wbQBLWaKL+31tyB+ub+7uMPKfPn3W6Q4Sotj45jhzNF8GFC7l6fKW" +
            "6r+GM+UPlQoXpM1bmAN5Eo89mR5vb3xFOMHT4PnQQ6fc9Bfrm1te1OSdn8CGgAf69dY3BKxW9/bn8+WB6l8oL7GK03tphcubxVAe" +
            "Sife3DzEY9mFq5v7LzdWlx+2L8/fLtepTypYXt9//vo1merz7uVn6Qyny1dqDV/o833y9na+/GD+d1IMAk1CspOJ6AIJccnVMLQF" +
            "9DSkqGW5sSRakRhd9YJlh2l8350aC1dfYZ5vViQ5angWxUQJUoyQBZX8ggyO788Evfdi2u7YR0QAzeoJus4NQ1zUse95yySacJH4" +
            "aiAnFn61sdah+3uB+T0Tm9x2w8US6huCnAwT5QgX309Wy8Q3aG+wzqGWMFtW8YyPCOs+8UGYUsWTXz4wlkwhIZhteiF1YZjC7JtG" +
            "oBmZiUqkyyXWAjYTLbs4sPvzdvv2/O3b06HuusnFtolMKPQWe/J0zEcWYHK/xCbUb50yiwXS27aDJTbDFfbpNAju7iHHGzuhbPfE" +
            "YvZUyrONUtmWE8/foh+VcEJDElu2XHuV6CfgsecOMtFLmKazsJl8J+CIDSwIgriuN4mFN6ikI2kPFRQsZD+uPMjN8oT9t8t6Fnwm" +
            "i8QzJoIgj5bDzHjP6BtNL3JMG9N1AzLMXa99RThieRxLUX0mM12vI2skZjnjbvtiNG2PmLqbmPQIdZ5XI9Q1edoiT0GxYFiP0kfb" +
            "jdCbq4UjEMfozOU79b/9sjXNS9TT+UefD+btf/7j/00Ebw7gfVAyf/icg5Df7Jk6B/FIHMCXt+1BDkQkIttd+KPHX+E69S9nJvs5" +
            "oCNvJNF60oMn/pTRdtjnTT9eLlQPcoCg38d1xrdvp8sX1r/7M1w3D4J1CU/q7mhe2ng+6FmLCriR1M875lvd3t4winpzddVZS6Zx" +
            "WgKmVw8Z1iKWyet3/fnBbKmntmtfvhfd60ASlfblxxPzp3QKFZOodHoePu8CzFlJ+gPpUELf3STJLWb79tPm7v7x6+OXL7ef//py" +
            "9/n+Abb65svt+j6y8FaxZz+4ttM5Kly1Y2avD/sCdoaXb/PWLN/3tVcWXZoVY3s81oaChIDjBR1vON5Y9TasqX5yhETSZpjdIkEp" +
            "pEEQkEEgkkO5gODv0WLhBRQbURLGYRIy+Od7geu7hAEgqpppw7w2rZEEJB15Qjro8FGI0poaZiHeo8rLvJIY9qlu91AdTYEv6nNb" +
            "ZXUOQ6KTRLqylQhnS5ieoWmw+bqhrseBoKdjlXfYQFDTmPL6lPV9jsfWPXEP+qmB4uaOaWhqNa1Bk7R3A98cDNiotgHpHbmmh46a" +
            "ThiSftGO7G5QPGom3YgzlI1kArBiry2rgVV0xTk/Fm1BoPJzm2V46aZkfVBV5XC2elpJTYu31WEDkxwotA1Jdu3bRMQJIteGLAxC" +
            "18WQRWEAyShnowR+hQmLUQ2ipefFURw4wSKGHpAzHgNqwlYM7sEgJqYTrDGSTTF5tWuk3YrWdkXK2Z5JqM3QnvnSFRnlGEWFa5NX" +
            "klrV9PDQinKCB1QRmWnsihbqHffB9IUmHcc853lw3TZZMQ3nDOPYMmo5qQbqfMLzeMaN7hJjo1d+HBgDC3NtwwhXiS2s2ZabxLFn" +
            "TlbiVJ2B3igIKcfr0pqUGjB7qq4rCrx9WeXHbF/2RTdUp1Ofp2UGuUlVWNcZRnVkdVLdEHhMXQbVWH8EF2yhlueJ7M3d4+fHh/u7" +
            "G8xl2+7yJ5pdY75TDZTIyws22XveKc+BSe16iwU2awjngXX8U+BOg+P0luUZluG6g+VbdgTjwkkif3PtB6toGUXkgyGytOM64vdR" +
            "pDFTwcbSYfrixKKufXl4P+4OT7u34/N2lx0OBHjdn0rMTtf2iiBUTKn3PaYQ+uEq8twkCFwP02z4kEDYdx42lr/yE24mS9XYEMVx" +
            "uzuddqfz8f3Up/u3Nj3nddmN/dCqyyPVf6ljAbYw2ekT34Uw2FEZMbX04eHT49ebb89PP3/yyJzJmjo+n32c1kjU7vIc9R/zWNMX" +
            "GxBGGg+Qvj/9fH3fHU5nUr2T8m++QN3RODylxdfHmxVzji+/qv9En0L5cjK+XGsz8PHT57++fvv+9PzzlXDomtu51Mcs4+UG9W/M" +
            "MImT1fXd7RVTpFebVWi0PNiaTFIDYKo1cq0U+Xz7/p4LN6xN2hV9etAUh5eXU93lb/xrU2M2yssz1b+ARFCm50757qhWm3DIG2dx" +
            "df/5r8cF6/y96fj92x7C6eVyHcw8vBjU+/XXr2tFYJD0uLt8pdbOxqis5cJKLz9M1fJ/iAj6XjTuzf11YKi2twKHFWv56f1QyaFn" +
            "WRvx9f3j7cKBwQ6DzNnc42eyt7DIJzsX2eFYSQVx1bB25e46ccaGm8da3N5fxQ5ZKy3V56csO58KspWVXGbL9fUmcYh9WQ9muL69" +
            "XQZaBfdFSmuthIjIcjjWpHBYRjapQtvR9PEymwX2D8wc2NBZOh8SZT00pM8l64zEx5ssP1je3iyT0J2Y3QDDP6tIL1XAphTq6cCz" +
            "8Re8ih348XqzWq9glVOKFCnR9/IzKR5cKTUg8njXSOksjLz11VVi9SRwk0T/pjhmFWuG5ICVyOs1GS+iJA6X13BbIa7knJ09yggA" +
            "bocwOyxDKGoH0yWwOl7g9jpUTVk17Ds5qtO0HiWHwWZSYwMdSE7zBL26uYHb3VQQ9WR0bjqIfJiVlh+5DDXgDzBFF6tVFCRwwh1r" +
            "ZOvYQecC8vZYWxakdQAvnTHN3ubeYc0EKWDMVh8qns/dUJ5zQiMliTkQP7eG3xFhlJhmHzquP9VFRuaGI3RmhrFXVsyKNtZtloMf" +
            "R4srllMGzILtiI0DrwuqsCZNjR0TEGLiM1srjslls/RpAAcQ/xh8UkFAUaYVu4H3J/1EWasgiVcwPUMIoDDyBj5zT+D8oTzlA8zc" +
            "iMYql/LgYPvc3KxDQ9l4gIEJhR13IHjb6dTYMVnuHDgsWTMYfrK+vlnjdexwmdgtWt8TMb+GrU3PDfIgUDXZpfCoq1u8p2lYwWrt" +
            "jUWe7neHnKSLrIam3IiN9nwoMQXB9T08DJISr66CqUxx5T6ry/QAK9tOYECvnC475Bg0b313FdkKU7fYRKomjvsxJ4HD9txZEcWK" +
            "19Mrghu9uL6KLOVQjURGS2x00tgf3t9OrRVuIGgCGBvkE4LYXoYWeWY2uLLL4R2Qsffw+rpvsM8ePj2Q5icXEoYgDG3DjdZXG8gt" +
            "TCYZXc7755/7yorWd58/rQxm7PYGE9tdehibm+vIaCA4Sap82j0970szWt1++bKxKCrIuiR8x/5yc3MT291xfy7LHMrhx7ddZWDp" +
            "fv7r2iUJ86Ac1mRi3DEBd5iPw+4MNZsft8/ftvXkJDefvtwEzDLA0FsMfjrRzc3NfWL3J4x7Xeb7158/cKWV3PLQgsceUpUJmW/H" +
            "t3e3d3CEzuR0qLLtO3z9YjLDG3y9cTUtPfZa3ePKx7vbpTum212KLf/+9v66SwczuII6ugpM5rsZPYy+3pIrMfHpdptWdUZGnj2u" +
            "9FnEdRWxYhsWD/Rga/DKa0w8ngmliit5KofRXpKce+GHhBcda+xxldxBP9wEQ0r/sszxxN3+3Fr+klmLS5hetCQ6iCxeeXd77Y85" +
            "GQjK/O11v99j4oXIRYgubB5wlWk2hqxTu/JVyZPtoti+7nBHjWduiDqehGgePkuTpX24YZ2rrxqNs79/2x2OR4YU9JFaEAUM+UN2" +
            "tD5pha491Wdo9kCaGdyRm/HymmoPzww5/Kx+sRfrm4cbn3iwJIjYbeHknUsjlFT3JAojmInY+jCB0c71/U3EfG36i9vt6cwrA8iY" +
            "RSSJYMagWDHOas/N3Q1stjZjZtrb+/kMgQtxtCCUPBP0zG4USims6M3tNeRQl5P35e3teD5DcvgUbwtJMjO7zrDIb+ZBU12vfAPC" +
            "87h7/fm2x5XtSCJMXMlkXrNvmVzMJG1MxyowOhb2vv98PZAtCZLZj1fLZBG4jtG3LEKeFFx4+to2vF2YQs8/30mgRYbYcLFYrGIs" +
            "pq6TMxvTDq9WyTJxyeGBnfnzJ7bJSET0gGWBuBLPHIRc1gmvNjGk0AgbKztv336+n8uONFcOLMqrROhNWEgHoRiuNoQPUH2bZ5A1" +
            "z8/Hsjftic5EfJWwwhmbgxo0SVZMWmIlc5EX59PL9y0ZcKx+sIJondjElMRu7g1CGsF8iUM19JDB2fn92/Oxht6fmgGyOXEMV6J/" +
            "9ehjdV2zJt+AD1JDN+yevm8L5XqqrGxMpkc4O9j1ZeeS1oi0vSbLb7u6gAv6fJ6gfOrS8OHU2p6H5ousstZ3D/c36zgw4TkMQ1ed" +
            "d08/dqNtQ03hbS0fs2UpdKFUi9tH7LkFI3fY/2Qzev3x1vJUj4BKJI0L+MyiGuKbxy/36JNJxJUO2zDd/Xwt6ffDhh/JLxZaUo87" +
            "+tef/nqAarJhTsC5w6Aed2/nAW4TUQohdLHpWEIHmbd++Ovz1WbjT6RDb7uKNARnsRRJ7quCyLd7iTS5q4fPn283V5FGOKgbBkBT" +
            "eooTGWCxUlkPXvQT5P3t46e7q6uFrQZJuyxZaprnNV4UBtToRdR2JaldkusHdH4F82mQzMuS5ktxpjcFeTS5Hsw0+KFkebl6eLy/" +
            "WSSJq3hiSRrisoWZOAo1a89a5K4qOtPnlUJwkWBCsVtrZt7AWC1Y+pOeW5J697wywCK8hxRJYBzAmiKTIfzlBg5vO/RUnHRBxgpL" +
            "1o9YmXd/m8Bz9KQ4nOd8MJWFBDY7oCvwFAkD4IWMkD7cLzyYW6bQ2zKzF04rE4VglzSYuwGeIBb2CsL37mHl2r5mlRay2lYKRVk/" +
            "Xbd1CQd0IJIMrrx9uAqEp5yIOXzXRioD4d/Byi3zFiIUSzaBQXL1eBvJgcTEwkG4Cg3xAgjm3pUFEVlYLQvjYb3aPD4mQq47kXgM" +
            "NlltQiKwyK5vmAPUGgSjiNer5er+y4awdCO02dA01ak0WMSEddB16TlLK0gGXMmyy9svt6HBqrJhgLfepsXkOOZEomQxo6uJvNIR" +
            "DKzF1eNdbFT1MLEesMUSHyzXtxrmw8IsLEoYGTZctwWpEG8T/IH1j6xvxuxZTuB0TGeEnc1To8l2YUfp4CThVFhchCvrujfd0BsY" +
            "CoHhUPOgFZswSNY3sMewj6t+TsdnqrYf+6z+5Hg2xOeE4+nG63ssJo/sy7hScoSbfvIXAZx1kuPRT2zr0YY1sLh7uFs4kxCJq5rH" +
            "NE0/+itcecrJ/EYe3qK3YerHt58fV9bIMJyhaoxA2wyTvwxVfUqxPEh83RUEYfHCqy+fr2zWc5FSsiL8KatRQrM9n5uJmSBDVzSG" +
            "Mlx/9enLrdfk3QSNgrWIzUZ6Us+En1PRr29biDee3PnLx8/3UZO2LL5oWYhFh4huSQ47W5hqMXZYFTAs7x/ukv7cWIIa2k1yUkjg" +
            "aNgAne0K/2cDnYwrb7GTjKqB3sHeJpkvkxUY187z1sKVWM6UFVa4woaP7aGz4RaVBHFhzRKEYY9Zak0oQNK+E806vLq/SrDhoLDU" +
            "UBSMVIkoht/TMoakyOIIuQiH9erhGo6IScyqqWZ6JlSFb2H/tcxPZGEbJAamyvA3j3erJNBpxB3rkkcz8IlPj/nqMQss2WWNKuzb" +
            "+0dYHY6gdmBZFM2ETWsxd3REb7AKS+4uek8w+O6uFp6m0WtLyAHD9kzW0WBtMwYNn6jjBmDzn+6vAkl9mFgpDbPPEnISwm9XkE9F" +
            "zXO+drIxSZ/vYlJpsbQFWt9hKYNilja8MtI9lsOAhw4qvPvrr8elSy4GaBBIK3fC7lOQiBiAAmYXPJeJDx3d6y9fHjc+DzbQcXex" +
            "gXYcsZ58uIQV67PPRacYGuxtrKZPPI+DPiw77+puZU1YA05ocy8Vx7cjF36NiTKTu0+fbxYXXzwaVTE1aQULcf3Zm1RhdQVuqUpn" +
            "ef3JnMbKqkpS49Xe4v5O0VIpKojjog+Wn9ajDf2EXUrElXDzKZoIM4gZLkgRe/PgGk7b9VnbpxAAyd2tZdmQMFnfnurBXd6vDM8k" +
            "wutYnNvJX99FZqBymHbjMe9VtCFLQ1uMWdvu68FKrjZO4GfNmA75oR+dxdXSTazT1ObD8Twob7WJvWV/Noq628KbDJf0SYvayPry" +
            "vTIsyJog9s/TUAzHLdZ3tFp5C5WZ2Mzb3eB6IbyouG1M9PX1oHw3ug79oIKZOxU/z55vLW+cwGrMtp5OT2XkGzfXRjCOJhbu+1O/" +
            "sO3PiSJfTDX0P17NhQq+uspR1lhN5beDtxhXXwR9YsDt37IoHB5vO7K+4Pe3783CNr7GtRUoC4rm50+1VMFfVuUGhgst87S1ovHq" +
            "fmjgcrpVmz+fA1c9LJs+cmy7aM4/q1j5j241xZZn5M3+bQzV6kbVZmQFY17td6anbhdd54SO1xXl7uyazq1XD17kOpjWbeUa/rWq" +
            "pyB2zbLODqOjolXbKPitqmxOqXLMOCobaxG5Q1UfK+iRxM47d+lbVJAQ13Y0ZUO48Iymy4vRdi2/zYwFbm+6rJk8x7SLwl4FDnRq" +
            "PijGmrPK37gOVDFcyBDSLK2Tte20U1fBKsW+yrp1Ylmt0TTK8/qhzKZryIrObnrTt/CU3LqBMBqdGt6sqtus9K8sazAwP7YLFZI2" +
            "0Qpj7RgthqiCU9YnCRkKpglmcdnkxbTAPjX9wXBUXzRpaSSRZbje4EBsFvW55u9mYE+ews6t0tZYhMQVNvyhL8oi7Qw4vV4Mr7Lu" +
            "izrLOhuDEUUqMKu2hJZp3aVnQ+FEY4nfz3nvL1135ZhhU0EBn4ohjGFN2I5fskj1VChWbi8hVBkEhkg3Iy9aLJVrZpAtaUaYxMUq" +
            "mfwxbcYKbnOAu1fB6HdpN2VlVkXGYr1ylF9m45A2pz5Um80SIg3GKobyAPv1ZhNPloIJUlTt0TS8O9iP1oBdlrb12VLxw8pWBizd" +
            "8Txmhak2DwkkXlOrNp9OEKN396GyYBwYZTWe+859vHH5e6+yrsNuTj6tYXj0ELMZxE/bXT/GinaPGvKpqKvp4R6t8femGou6cD5f" +
            "W/y9NyDT8qqMPq2gpFQHQUT+h2b1GMOANPppLDD8Bd7Ga2zb6KG8xjIvrc296lzbHFTDpdA417c9V9k4NEOT5YN7u64NVkl1zVgw" +
            "sHMf1rYH1UZIZwia4MFuHM92sDfbU94PiwdyGDhuX03VATbi1c0w+p7rNTV85b5R96t+Cl3fqZv+cBpL+z5pjQjeQF237/lQBA94" +
            "fATjsarqFxhtiwen9hJspqLKX7uqXT+oJiSredoc34Z8vL4d4A2HjnFq3/dDbtxeNVNy5cHZb57TNncektpcXbk+FNhTWVfhQ9C4" +
            "VyvfyarTc102yztrCK4XPmbu7bXJhs3GUMnNImiL6nlXZcZNYljwuFws66dTkfnXkCKbzcoo28NzlpaLpWfBy1v2Vfv+mp+6Vei6" +
            "yWYTwUR83eVHY+X53mq9dusu+3lKj/AR4KWtV9iJx5fslMeeF2KtJZjJ7Vux7SInTFarZTjV5dsx28JFo6O8CMY6fcsPR8ekMQpF" +
            "39WnbbktiUFKUlSvrfbH8q0zFCHwwsipi12WbmE4wB4OwsissmN1OKoBOmjlRaGint3lavA2N7GbeFOR5vmuHofo6trzEntK8yI9" +
            "tsO4vN7YYWiPZ7hF56E12fPYc7q0OZ/yoQ7QU3NhuXVRn851V8PldJ3YdODCHLOunDbxkpjDVtmmp6rP3XWQWDDiIWJOp7YpFokX" +
            "2b7lwPc45H3ZbTyPfE3OOJTHqi+NjYFlAXE3jnBbutpPpthlOuY4nAjRAk9oYTk8GumP9HhjZSemrZzRqs7Ye1YwhD7+6gwOnInG" +
            "sq1xiV/JlXJusgkL2lqODjSuZeN3D1ZI4I/2aLWByoqa1AVLGKCD6hYdBGY4wCJhflunlrAUPJeu4YBNVLlxldex6kyYHVM/Volf" +
            "5CrsBjfEnsQmX7tZ5TqQvK4Ng62aNsZ59FUDe518ypW56TPL7wesKxuGY+Ovy8q3G4vA2h0EWJykQ6Bq31KBUaf1sHIz0+/7GGbb" +
            "VMKEvVKF4zZG2HLJF6111bWeVXtOG9r9qWyDBVSG6sJpiMz2VHVLvzXsaQo7IzSqtBpXFrmkTLd1fEVA96WcOsFN59FFKURoo2k6" +
            "avRcyJIq8uBYWMSphqNSZy324ThapgM9ZNZNikZIZmI5vRWqpklxldGahmt1ng8TMzV9e2ToFC/gjH2BnlgstvUHM4KASwsbfsY0" +
            "2l7vh8pozpXrMQnEs4bEU1a1b0NzmLopUGoB5Z/tp2CCL26Ek7MwLBP7w4VlWjveGCbKVe+Fh+mr2sBRcaT8/q33hmnK+9A2l6Hh",
            "l1sSr3SpwjuvPcs9Q3C3qkqtCKav5xjn0oLPkRVeqIKl5w5ZbzbDcGwCKKIlU4/gjwzVsQ88M1n4RL2GBE9PKvCsxRITPBgwuk+5" +
            "ClxzCf8Jm7Nt82Nhhra9XjgYtbFrTqfKCk2XiR9QAF1+SGmm+JvYnCCQu+M+bQLfiK5CQ5ENdHdIO0i6xRVMG7gFGWTEFNjWcuMZ" +
            "jquG49uhMHzT2axgMziq3b0eK9Mz/KsFQUFU9f4KR8Yxwk3MNMopfXvJWtOy4nXkhb7Xn1/eyhZznayjAL+Xp5d93RqGm6wiBimz" +
            "48u5qQ0DujNKMD/n0yt8b6X85SpOCMp92jYFfg8goSDmmGLSwrxU0dViEXpOVRzSJoO1vrhaLGF7VcWxqLKmM1cbDJcz1cW5hJnc" +
            "uZvVYunaTPCsYRZ3Af68IAJULicxA3zs1YKcHfB9qyJVcI/XsWUwBNPU+dmIE1j18PfpxzTnzInj5dq3SHmP308FBezaN+F69Pjm" +
            "UDt+smEoserxf9Wxs0jK7Kq2whPgDsInhk9tQXfDtRtTaPhwcbNRCr553vfnqlXJ8mExqFxdrP7ov0/qM9Y4/LDgxjwXhqGspr9a" +
            "VufeVhY26611KkxTOW29WtfHHlatlakb55xbtnL7Ilm3x96FI5ePGy/NMF/OkPur4dh5EGFlv/Ty1PRsdyicxXhqiIJe9ZFXniFg" +
            "YFHamJjK8XyzHgOnPo+u7/cNtlVemF5kVZNnwcpxg7BvIIfLFA6yUynXgMno+vHQQEbVeFLoVcozYLvYXjzV+BJWkBcG9eSbU5Za" +
            "fmxUjmt0RwJHtoNnKwy8H5u1hccfazeKus51VXGe/MSqDd/uTqUZxbB0PKM8d+6CX7pDWkwhv4SuT2EQ242cl+Z9kPSDB789LdXC" +
            "qbmU66x2F/3guyb+Pib4MrDMPq3sGILTVRCM2BeNHUK4w94KhxFfCia+BTsdUrzMMLQqhJUFswDOtAcP1GwyZUBqQ4PAqoIcgraA" +
            "UVxMU+1gQVlT3Rj1kAQKphJUI4bbNGBzt5j7JJhck5GH3FkZyh/7fijaJMRAdMPQ5vbKHAOogr5o43iACT3CjDOX9hCqburyNowH" +
            "K+jHqSyMhdNDBKo+a7xkMmCrQwir2Os9ezCGc+MkEJYQwGU6hcFoOaMxnWortkYm0VTngXDbWFWQVUbkkHHNbc/oMUtCbSvLYWfx" +
            "uMQbzjCp4DfDnihhPfvmMNo+xLuKYCYqrJOi8QJraJ1wKssxhKcxwqYoKzuwR4yx0ZQdhr7poqBnoNeZSmNptlXjulZbRfHQFgpr" +
            "pBxXztBUlgvZCF09lL3jGFW/dMe+VI4zlPYCIrMhkG4bu5OqestV8BWgZMvJwX4IIeRJ6WhWKuZWaW13rF1HeV0+QoNCDTpOgfZV" +
            "ja0STWnrelg9kxtgen1yKk6Jea5sX7XW6C1qZmj2gzEu3XNmBHarRnvVHVo3UL0akjA9K98fmCE87Wob2nIawiQ/TpD30Ekrc1da" +
            "gTcMo7so9yNWEb6M3V1h+v4IWyBpdviSdBGBd8hMjw+1wn7X24HL2IOXpuQVHSbLG/ed4xO8GQ4J9pbvDJzJE3Yl5BBULYQYrMRx" +
            "sOwe8+T5dg/rvcgmjw+17C7FlwEWETZUji8j1ZhOk8KACIO295SEiROrMjyYPcwl7hpfnfjlwilUUJ5aWI2LvvSNQzE5/tIrpqjY" +
            "48tkOea+uYMpFK6Cso/LbQvhvlSFa2/PkxWtw7qNqjdM2HJplJazPU1mvAm6Nmhea+WsFyb8w/1hNKJNMPZu8w5vc720esM4HgYo" +
            "LV9NVr0rJn6JuTkeYHNsuMfKfT46y4WFvp1OtQpXvuka+THvHfiRMGZOhKdc+HDgs3Pe2jE8bb+WL+FjRwZs186OPCcI6nPaqMC3" +
            "vcTMzkVvR0S9bfklxttfWMUpw0I34XAPKYbBdaZg4VRH+OAuTIhIZXssYXtwF153PGFzTFMcm8WuDSDbrCQYTicb22IIEruE7UHS" +
            "iyiazme4rl3vJG55aCN/hFBMVJrZsdXgJr86YZuMFZYNZsaObUiRKKizPgrhftkJPEY7dqA3Ax/eWwhXvzcjVXZ27JXl5Ppw0YN4" +
            "SnsVqGpwoqAklFTXmkGszt0EF3x0orAqxskeOzNITBKWmmTKitpy6ISDN7ELAtiNyoniruqgkid86VRd2UIwOJA+TV2M8DC9hdu2" +
            "KZx+wwoXqoNyNSzDWfhjc6qUZZrh0hgy6DLbsJehag/lZJlGuIJ7cOxgSduryOj2Ob5U4drBYLb40lrFZr/PKIuiNWZ11xHVFxp6" +
            "OKRMEIk3jonBNGD/XMXWdErJ7BRfOWZzaI1utGH6qCxVQ6siXNme4OSO7jqCs53BtDOjJWxJzG85+IQyLXO8th1jMfRwxvMhilzX" +
            "qMupzdwEmnGEfs66RWB5JrR5e/aWpu1NbTtlzdpXkLHd0JzcDcn4BjizzcbvHXsa+zp1NyPM5mls83btt7ajeJLsrofBQ3fqvFt5" +
            "NYxiayhKZzmQi8usCxiptaL/kddOMjSwUG2Mc+TVk204E6QZ3DrLcuy6hE3Y9LYFvwuSYcIEOE5TwVZuWwuqGnLTnerRhkisTBiW" +
            "NYHXqsFFd3o42n1joDu43FX1AAO5bOwActfw7LYYiQM7OHgGhBeUFfrY5R0Efj/wwbkBhdAp16G+Ceyhx76rYaQHBlaQPWYVvDUi" +
            "P8MGwNqDnHLtEVrCjYwe9mabdioMhtGzxrIc7IXVQtR2OeRyDIVrDRVGe2G3TjB1Vd36i3EMrR6O8LRwOzck7VXlLbDFLJ7FDAsY" +
            "+RFtsMJJsBmtpunKLnLHIBlqfAkr3Fg6PDvDbpyCZKzbuoDPYi5d3F7APYGIIEJaAT/JWmEhNxltjnCpWjgWyrOspdd2HSSqa5KS" +
            "eSjPE5bEwm+7HqY9wfKMZqyOg+N4SdB34zk1XZdfTu0eMx5g/3fqfFSOH+OVp25bQuLKlyn0gZ/wy36XmW4E/7xXGUS/v1hAmXe7" +
            "1HCjZQg1kO1oUC7hY3X7VNnhJoI/k+0701lurGFq9pkyg+tkHIYM0tFa3djDCF9YKe9uMQ19duyVWt27fV+dCjXZ92vVN+kZpsHi" +
            "0R/a8lRCpz9cm12VpoPRxZ+jqc7OtTFM93dWl5/z0WjDzwtFOYkdd/vg9tkJW7/zPq2M6pCS0+fqIRgk9aV3HzZ2tT/3+HJ9H6vT" +
            "rprw5c3Gb7YnaMxpebOwztsS+8O9Wkc9vpx6xbBxui345XoVj7tjhy/j1dLPdwVcNxfGuzqc22lQYbIMykM5jFhayUKd0hZ61ItW" +
            "UX0sh2FgIrqR5t1ILKR13JxrIvXZycaE1c38EJdfNlKSFV8ZaTEq/AchUp8JLz/10bWZFqzr69TVxQRX/4XhEItmdXV9e//45evX" +
            "vz493F6tl0kcEY5CEr5YY5ueDtvX5yfNPP+TkCW7U15R8s23q//ICOLV9f2Xr59u1knoO5AH2Xn/gjtw+S7v7cvfzX9LkByfcFeO" +
            "4FQ3FZE/idqpoQM05hX0+OLu8wM8u6HRhUA8fK00bkh6PByPWc3jkocvXz4/PnzGi9/EPFqbNMalIyU42fmwfX952Z4yOE4wTFz+" +
            "yQ8jdI5FsQQJZQU306R56NswdYjYXAaxyXyHqZxwdEeCR8ZMhdkw486y4Gxlp3PJXE2yr2cEtTwXTK0uO3grjqTFMxNFkQHQNpjP" +
            "IEBnBpF0iHAkUF3sqWB7MYuXUBGtxn3Ac3l81F4qclm20UHL4f1t5u6S7N30HOy21d3D3ZLncqxyt4lPQtwqh5A5DhMxiRLPqpaM" +
            "p33yquk5zYqC2dLE6SGqhsCLCfSIGyQsy7q6vlovWPgiCC9zgfEorCvMRSRaLREWhl6OpHslGXSYOx7naVxq1rAROMQgrg4RtIRb" +
            "xfOFf2CUN2WTltDDdGUhCBNt3wrcf54SDiJjx1vlEO8HPlRA1GZCCwoIEDF7QwIKsTiRQLEs8ydYL2kPiOkwCiR0+4E7IhyNxCUa" +
            "5PLLq4b/J7vWjl4ZdAojy5DvMNdmjyOkxMzqSC7yobNL9xydw5Rc8Dv08mdp3MD2XJVpf1131nk0+6UaluXxKnUXdX7tw0D/OtrZ" +
            "4h4Oyenmob9ZQTwm69UyiRJvc71cX6+Wn243N/if1WZDYNM1fH1svqtlsIjiVbjwYCzbjkWeQuxwhd41zVxWrMFmDnsWmElhmtSE" +
            "XYre/sSLZYXH95fnl/fnby8v79v3w/bAtK3TMS0yZhI3gk/CwpBJaIGZHx2FfpzEyXq9vr26Wq2Zy3V383h3f/3l8f7T4+MXAuT+" +
            "9XkGyP3zM0PjamxcDY57f4t+Pl5d311fLxesponWV3EcEkY2wLI1Dc9h7hCGe6IzSAaFtskz1qYW2MTn0+G83513TH5+e3l9e39/" +
            "fnp+26LPTz+fv//A/0DMsJ7j+cePn/j3CV99xzdS10F0XIHHJT7uTiPkHjXmSKbBiDRqVXtZLZeyFCxg03FdH0uOSTZ+GPshwcWY" +
            "G7VaLpaYtdVisbneXBH7enN9dXPNAqKb69vbawzaPbp8g9+vCSq9uYX0WF9fE/DnaqNhy4j7Q9DkiE/GFoHUdDyPQLqmJYC8htRV" +
            "8yAYS5zJf51ArRDaGssA0qpicgdlBCtba25r6Q2/qZjPUOF/sY/KUnBcGil40wgzLWtKBd9MJM/8D7NVmJhBIUTpxnLxQcDMiRXO" +
            "giANKoE/MLVg0HUWk65JlvLeC5mfkJlyr5uYVw2FIgU+LBEmhDMJOEh7OlcRUf54vtT84P9JbOfLz6wbkn9cwsNSGpP2jsKFog6P" +
            "EUQ+05yBxIw/8TzI+DsN49yFXgrz9adtZ2w3jczTzCBWWrK1Ios5HAI0MaPaXLA0fkEbsHidrbNsSXSOLorSWoMnPOTmcFmO7cr/" +
            "eq5gw+nqKQ2nRGBoU5DOjN/eXld4z2xYrIeWebmA0c3v29StgNEJMB11hKzhRspG5KpWUopmGnFdz8VeTH9iJpgz760MpAA82UK1" +
            "KmKb+Ifux0dwtqRDnv5V/40z8ltR2AWIS3onyHF6cn5HZPoAHxHQGVYLDMPcy06/dDvPh/78AhmbJ4dZGzI/eqVyfqV3w4z6Mgr+" +
            "3QyM8M9BfPwi/9UfmQZdiHZZrDMo3YxJ9icUlsbD0v9cQLEuK1Ee9vdL+H91fh6CadIKapz/uWyyD2CY3yBI9CL8AHX5h12bAUD/" +
            "xMH8O0zIavoDjmaa/xsvP/+Cg/m7IAXzmJnmx3jZ//zH+gNCTIbq7w/UvDgm3f0LtNTQC0rOr4/eob8+w7wc9Ja97NrfYHD+EdzC" +
            "b+tAOiVViXOB5m8f4/KP8edHM0ir/y8/v0+kLKw/15Gk3I2XsZnH5/fF9gc+0PQPN42agfU0UIXx7/8x9X//4CP4K7+Pq/HPrd3p" +
            "z400/qPPNP4N/tGk1PSPh1O2zz/ujQa7/ffAW/xbOKFhnpCPafn45Z++9viPZ+X2nfb5LDJZ0Hx4f3l++vkKF60Rv4Bgowvi0gnU" +
            "LKFkxK0jU8hxtz2wdKisWrhOtifgcjGxhAXekXyNsE6YXS7YpUTyFOhN+wP3TwCERDaj5f0bzK+fb4e0aqe5No3wcj5cAbmMErsu" +
            "BB0yPWx3x5yKq5X6eV9a1giTkv1mEBuBuIhhnCQzl4Kj0U5/a5laD44e89zR8ju9QmavzkiwSejZM0olAeHEv8jxmu/bYy4afjSk" +
            "gJEoumyaLdOTEZyDONTcmkRsnbGXzZm3chxmcDy0vH2h9bk9le0oMAAzSK2Qc/AVa4IhnLQDW6DXbFoy/0x3Bu6js+1ahoZ0ckPe" +
            "HgYzBC8tI1FHpqAPijmg4e2y0+6V9u77IWvmlhcy2jMvCFyeKkNzuyObzrPzcbc7SYrspGxWFQcx3Xxxw7Uv6n00zYn2Nd6lOeMm" +
            "aXwyEngUbPmJLbMnuuUlsQQ5Up7udZMft2/v0jQhug67Q6ox6gmAIDi9MbFcZyQuNs0q7xmUOJDy53l/XRAkO2Zopset9BmjLZSd" +
            "6PKKuMBSGSoQMwRc3zI+cUyJRXo+7vfotCAp2YKHHM+vaWvQXAPeDpYKsXiDYMbgFDxd40Jcyj6XrLnApnp6YcvK0i2veZKLxeHK" +
            "kh3aMmVhxnZ/FIDElLNeEpyO1VLxjMDMi51Z92nQiCQSEE7d8swTcoFVZW7ovMDeDhlGkAuTRaXC56e5RUxiFB5372/v293hlF4+" +
            "BXcgGnFlE4WkX3cu4LqW7E30mq+D1vmUC0ZArwUJgwXS8o/n131aD7rlNVsW55tSALu6xcBsBX9U044IMmTVKxrnTiBjjc8FSNRh" +
            "1y1Hmo5oE3MedKcnwpQLoia6nB7enuC1YoEVWGB8DtEfhMRQxomd7srzYbcTFGr8exRySvg4HZFaHWwi3bR/sUllWm3Z1wlL9/TQ" +
            "6bU9iBwRKh4Kkqfv359eD3nD0Q5/tRwGc8t9dd6zv+J9s99ECxBsSLbkzzPK95xNZmcO+/AvdOhFfpqywmRHEXQt59KWlvfzPC9W" +
            "G3qWK1mb8gw11NlBWiSi8ZYLTSIeTYvpYUwllhnVjcobCFovbHhKVjKoXICVKRyEfqiqSPaCedYtY83olq+u4K4uE+m0gODWGUuj" +
            "jowE7vkK55wV1aSR0mKMG1r7btph004Oxl3Ax31HrzuBVZPadhHH1FQMKr6KCCOYzVq3LMNN8WBMXZ0TTwUrm+A2u720LJ4cVpkn" +
            "WNqCVO7NOMGudir5j/zJ002bM9SdBpdNRV/8eHoR4QlBEi8/WiacOmSuQUghNom+ngnDPrfMYBM0qCMSlE67LGNvBqnW7qw0LQFO" +
            "Uy9uje0tXcZOpXZmy9xVuuVr3TKHW6qeuBw0eiuB+ASQQnioGOiziJDu65bdGehDWtYI24KSzcfI4h5nmc0+Q4SRhOp1ezhDhlHa" +
            "c4XNLXON2dKyICoKi9CJIOlsedCGODkLMMmBCFvXn9e2LnjXgOe6afMCLKhFJ4WwtPzyTiYMkggmeoWRjYuanYFmAjill6YFBR8b" +
            "uu0GbfcYEN4SQhSh583riwMtTdv6J1fTWWvs9obQToft+ysx6bfHtGwGIh5huK8x3NRXkWh81hzlGsx8P0OuM/o4o5iLcqLQoWmk" +
            "8fBlR83467r/fAnHUB8U2FRU5M37+atlR4Krm7llmWgNcUX9KHPMiBRxyUndenHOHV93WlYZBZbg6fq/Nc0dZ2v9zBodMUiI1/RC" +
            "FZiVLdaLT7AsSjFoSmL90jroiZ2pNfNeC24Jg30A4JvSac//AG6XljVYtMaptmX2WWwwaGOIguSdOFfEkkkFY9cNhFJW1BVlH42D" +
            "eSPkNEf2RB7ICsbfCCQrURA2LSwGcxctBpNd2WqXpjU+vTFpY6iuLi2TeuBwJpqdlmJrUVcfxthsBebnw9xyLnJbiMYEqlfgFOZe" +
            "u9pTtd0ZcVnbnqLDGMTu9QrD4qZh8POZuAwn2p40ZCHG0C5DfFTSLlruL+bLTutoUtVRePZyXGFJPop76bUjPvS8m0INeX/xnwlt" +
            "r59Faog3LcNg6IvKwBCxaQKK047z5XxFUGXLTEswRjyFeI5Ewhr/nxaQZo2g7SaD7V5AwbVpM8fYDK2gK3nWVsztVyyxahDgo5hU" +
            "cgIozYkWI1AWRl0QPGsnddoErdD+hxaLf7ZsaUEyrzFfq7w5sDf12uTFosGG/vn8DPGZUogRsgAWb6xtbioCW8PhQuBWc6fZdClY" +
            "iIIKY82EATLTvjtTvvu/I6BroPfZ/iRVcamZI9440y804CfTI3Ug26QJJ7aYrpQTynpezuGWM6t2+CC6/2j6Qicyi+twbns26NTM" +
            "NS/SMz1pDLbnZ9qA1FYEqluJcg60XWfbM70cnSt2+nDKBMu/v/BT6JiWLeJCozbpBSYenSiRGd3+wk/csoCSE/0u+Gwv78eSGHk8" +
            "hWHTQmIBuX1hcBgFrY84eeh0KehJv6jlbG3/+LMnY3MAAjFJNVKVNm60n8v6+YIqaL+djzXeDrlMtGaEEymiHVBZv6T+FAw/iFAS" +
            "dWquEUNDp5q2bByX68vQNC7+BTx9Vhzap9O+dt/OT0KnpWl0eqBxIKJkKcYbt6bsEp6Ncn5glkBjkShRJMkFPdbUwkION4Q8wPuA" +
            "bQ/mlrUJOIPk82yOeIHSNP2XtCZBYzL3WvxYQ6K0NgE7WrElSAcAo2Sm3DD00jZ007Zew8JroZleolALE20BarRooUzUnd5xvF8J" +
            "clcRFEF3WnAuDKKczPJnbAWQ5Cz0LgU5NDRgjS3WtKkbtvUIuB8tRxfZPUPpim0gxoHuNFuG7IYEnVEPpWlYrAaRfi05ViQUFFHo" +
            "U83IylK2Sc/xB2eIrb1G2vnSsP7ISbY1I6DNkltAS2Sm2fJeDognS5pe6U5rfFYimk4XxgceTWY8ONUtcyfPpCZzVMKgvtAtB/PW" +
            "8n71eXYzKEywsWAeQF8d0pxal1TlsytLW1n4wcmaxRsq4ZnIUrny0jSnlfvJmsGHDc0IM0+ykOeI+Ty3rPGIteW7hRSj6CZfrQ6z" +
            "EBJTqyrR53JqM9voJQVQVtScLm0bmGIGfDyc/LGuxjvSTQfBxbv+6LPQe5KJS2vKHcxPHhVp9Msk0V4GLe5BjlxrdrjSnBc55fYg" +
            "oM3GvJYlriKgzYJTdAmUfKirP0ZbqAvEw9HOe9HKo2RtanKeiw8tvn4lLL8kD2ON6DS3o/llpGlDoKStD0FyIfT525abXy2/Pj89" +
            "S8tkJP4l8vWGcGkF8jSeudyVbpplsBcYarmcTZPLSLOQyH7+FR7yLlw92svQuNMMdR2po59FWzFIw6ts4WHQr0sLqtepF8LEQtxv" +
            "kmmqCy+PxvrjVBOpQ+JkelfNolvD/9nWhwv90efjTsKA4uEo0Xaz/eJcTHdLtRmEphCooG00XXbTzAL00bKYBbMVPLNVfUSHPqJx" +
            "umXdtLT8oo2DqlewLkJqx9m0066ZZQzlaUe7hf2taFUweub8OpSbzyRFetreRY78MgIve278RZBRzjHXZ65tgm66wsch4S2d5SH2" +
            "KpxoxltTYjoJsa7AZdNx8j8OBfW/Ehv6Jb/8jzDgHLGQkKtQpRTiykqfmeWhI2lx6AncMjYO15wxShCSvS51igvkyES1yJXozXGh" +
            "X0QjemtEIku0V6XXhFhDc7B3jlhgntFyXvdzy0JHx2AvfWTcIeqCoQN4fpxsuu60nWbmKwmoaAowV3x3hnwlXiVBV+HG++CJYaDj" +
            "9n+0GeUMhQbKdQVmik654QYeNTNcKnFtI+pqHX9t9Rg9P2/TxoKRuogCzSFF9ImaOGqwLnweu5M2wiClWhQSUWS+Wc/t26lUTDwR" +
            "80PSgoa2EWPDwOwRro30zfpmzzI0rQ2384kILId88KBa4svNLKGvhGrJ4ok/ixMZUuDNvq3jQg0hLM77t+eXXdrZ0WItnfbkZnaa" +
            "vhpe1uHNAxnuuStFNn5Eu9H06/ZUGXC3lxxr7j0S4YmRJE0zpoQl4ugt7Zja0G70zW8vb3uC1hBtS8c3LNL6CeU13Q1XsIYYU+NC" +
            "cQmT080b8QyH/22fKx83xzokxZs7piKQ2cZyPZMQMAIeyDMFW3sXTFlgDA5Nn0Y3XDK+KvENSzLR6JWzxt81JYvI93XoByOiudPm" +
            "9359O/ZuuJAQqT/Hr4jJyJuxOOxxouoIAn2zJY5hpQXIAfbAtrSCiDGRYD4GGeZOY+WyFya6E0p8h7uaBCWz9DnB837LDS+iGxTK" +
            "zeavEUN38SLGxeqWv3KuLqILm+k1Va7QqdNhFT+TI3YJRWAfSEgr+Hi0blrf/PyaKSdcys3e7KTW2geQwzKIFFkiwcfNfaujcCcs" +
            "sufTyOzMxZJGl265mcnAlMBoYk+FxB/VvpEsUIkqYXM8/9h1gvQmdpNjz3M1tyw3u1pwf9zci0XFZfLzaduYTrTA1vp1MxUizY2J" +
            "x1fzzVz5MhnC50dL5rD9+eO9RqeF/i8UmT1xrmDLyc2TBVnq/37zqL1hHQD88VpMFsnWaV5rI0BuJtvyxOMZF02L1BcKPAH8xEqR" +
            "m19+/MxGQpsxgOW5OjGv5s0kmRQcCqEyxGjLzRd1QVt7//r0fOqxTGLejM3BkB/7VDY9HSBua89xZxRfTZYkMRaiOmKunnYNs9QX" +
            "S57TeXprEB4UVsMwUGf5ji0Auq6+WcsixgD2mKttNdkU1BCympd9aOebR7k50Aksnha+chjRtzqV8uXptRjMYD6O476TESslA092" +
            "JDay2BgQzR82CR0MCfS+pOw0PWbR4dx3tUz0ON8caG+NVpGmNBQvPtfS+9AqVygsI2GQEr9P3zwJqHDgWpeUIusjuF5L1PP5aUu8" +
            "PZ6zhey0UD+JBB0o/cSykdQEydzUOlYwkuVmLhMb1m1Es0tyYqk2sLpx8xy0cMUD0NaQvrlvJUzy+gOdtkKtz/R5F5F8LsJEUxkS" +
            "onZOJDH1MkOnoTJffzwdOwy3VsOSMzoKFqUEbzRKMl7HnFNUtFVCMVpgrl5//Ng1hj+fm/raqaC50rS8WafykOmUFqm+X4aMkOC7" +
            "t6cf7yVGTOxqWUbGNN/M09U5k8kSvl9Lpw3pIau5pZ+/s9M0UAOxEi3hzOPRDhFCJYlLjvesC6/k5b1po7x8fzrUkyuHBhL40hRQ" +
            "GrlcbAQZZR3Q+LhZ4hVQlj9+bPMebvO8M/SW52zRufPm4yYsDmu+G5029M0p5dhb1iqPh9CeuFZYv3wrCARTstNma9f87WZ5b8wW" +
            "BMLLqRpsogkTAFOf12IVMPZre1oNESnG+O1udWn67fnnoWgNNB3NZ3FkHsPWagjgHkhfrLlp67ebOWTH7c+fu6yeHHIEu5qAGe/V" +
            "EwKQJjAFkKXpYuemBbBm0gGy3SvMC9KY03iwTQIcm8INLMfoEvgmuRndee28WBcDtC64qd9PeUPDhWaLyVkxBFVKn+jTXLakM4bc" +
            "bc0ygauMehpmUYWmYYM6knXDv/YNw980DDxnPqCTQA8WmzUfK8jueIfVWbWcVfonJtci95bmJuaXWgzo8JMt5+dChUxg/QOM8IJ4" +
            "Ttzw7DLHhwJa0G9pJsktEj6RcTdnbxZbi4G9QyntSFBU53QbOrZoMMzF0wjLnJMDuUZ0YiJFDps+MPGAbyldthlynVmoxEcRYk1T" +
            "hlJWoM5/IYUzm9Y3i1Kmc4jdYaiZzfVyt2TcfZASyd2jjPd+nxGOjAGbSado6xNfnYGlM7btObdJlqq0jV0t733IoM4JRI13x0RZ" +
            "LglAJh3someuGUGluzLYk/qISKanU9YMgl9ErgSmBTqm0nni8o54cVtLsNn1nO/me5PBvhKagypjOovFCiFxjuceYrYdnVYm5Cmy" +
            "PD/GmxTUvHlsWBQ3iaQzNceKjggxtCShI1PzPBkXcjidplLRE5/a7JjW0jRTgimubQlICffbfK4p863vFtzzTCJKgvh7ZADTEhp0" +
            "w7q0psQzswSef54CzSk3kaBjvnnqi9MhJQuEZUhT1nwIINhZklrPpg3dtKBE9TUxq2SFYMQORzaNzeHot3bmGO+srvQky90j9T9v" +
            "nm2+gUv9XA1MECVdgs4IlTCtOSffzqtThDeNnrb8uFkYjLOWAHkmE0nlZpHG1Hpyt/nB3gmLh5NFz0C43nisItOFF2Uy6nxiTrdS" +
            "2dr3h+Wsl7YQaYsbx9IPvnYlaMgNDUDD1Wf/jq7HQNNaUcv6mpseyW4jcXIRexXEcVrIxNk6V1esEeh8UmCb0onLzcwv7i6xV/HJ" +
            "6PlkNWNbJhOade4B5RIjDDLZxC3XmVOsqODNwsXVS/5umZ5zGJ/E6XMkNuSK1yRNcwakaR1U17UdvTCZ9JIQXBcsSRlZuXxJzf2j" +
            "acv8RaPVM+tZiM8IQsp0jzo7pRWMYzTNaLmcNrLXI6HXZLI/MtoIsAcDRAkgrSY4LU7HHMbUaPo65VlsXjQzzWOmKc/lvZl6PnD7" +
            "iqSnTVxhnZX4iUW+Ae/3dLCESSSWiKULX9tIuDaSfhFCVHIAoMIO+7TpOgVVFUjWuJilEJEmm5YBnA8WiNMvNyuhaacHU5x20LvE" +
            "BWccxGfTrgCYo2keCtHYm+YzHZKDU8VJqrFYh+fdLsXYKdwbSevUlSNRSPHejjjqcx43E5bl5lGfpNO03G+PZdsMDrkdtI8hcX2R" +
            "FJYnB9MzJ6fwDxucDC1c0On92zbDSJrkg6CJRtuEbuxIsYAJtOfzt4FYgaOQrWk+QVGe27dDUVaKuP1RKLk8cpjRcaOTgIJNS7r8" +
            "wInmW08i56n/zru391NRdk4In008K+0GtAOB+fnelg7vM3OdW1JKk7jlaFru3193WVkbUvYgtrg4fGjalioA+tOjzC2HWdGfEd0/" +
            "6eSq1/dzUU30uqRp8cqkacm2x68y1prUm5JB9BKDFrj57efLAf6CIxEg+j7iBGMFw3xxHR2f4FD3koNJvtg5ascsuvefz+9Z1ZqM" +
            "lIvvQwcFPWpHho60Byd5aoNm8pzEPGeuUI3hht90KmvFw5zFbzc3g0Vvy+NscSNImgUWH2+mxScyeP/y9LzNqp643yudpSGdhjlM" +
            "b0uaFs5aEvv1TactbJcHNaSZfXp6O1edxWw1zLUeMSzRbrL9AA4qXSFuQpINkz7D0iS2pnT69cd32LSdChIJpUgEUiZrNLjEHHEe" +
            "5eZRWtani9x9VX58f/r2tC/byaNzLmlvtoSmerFoKdL5Ikzf5oQzGkkjmVsAhuX2+fuP96wZOVkryRSDrcJVRd84IJ468+26eYlq" +
            "x0BHcrhAX+S9ezOUTov9Ky6ZhLwCssbhTTTvr9iaPJrDNXidUoh5n2HfodMSKdQusqwHojvSTbQofbktMQXGx2sz2fL4Lu/djg6P" +
            "o6NAu8gSoyZJNDlO6M6wZoHzZ/H4+xLbyvHe37+/nuvOgn+9lJtdqb+TbcTwpm4aNxPMiZV+erRJpAzX5+k739uIGACSm0XoYnh0" +
            "r2E8cPv3XVUPBl3HSyyG3uIbJmtXtCpcJjovk9uSI0yx5YhzTIzLrqt4/Ox7c0CEKY8ZYyF472rwl9KyThkwZJVJjqur+Xfx1kz9" +
            "kYCIVAnSzjnhvX+8HIrOWUjITGdvSUSOIRxuLtr1MChqLBEvmEMWXEj0m7YvP54gCI14megkOfxnG1rSc8xcfUJcMyHRg4ejD9d5" +
            "c54eGFTA5phCHW+TkhYJzEpwFNMlNuJEcgK52RMVqs+n4X/8fH47EbBAR6Ojf2UvFj42vVwfWPZUKy8K2JMq3T5tm3iJ1j17gNth" +
            "+xbxEcLINWTu3p9PKlniZk+1cGlcUo7h5lBCtfnx5S33FjEsAgcdgaKzrW50yBLGmFG+f9510TrEVjZ7Tq3HOkY/DBxGxots+3oy" +
            "+GzP4bNHyzMGw4HgNQmtVZxe38pgFUF0mgN85NFxdJasK7Ww2e5lr+JV6Hq26hghck3mbsHVmxj1SbcvJ3eZcOtMddnCkYMc9rFZ" +
            "CWldFce3tz5cxVRkPVzREcKZE0jA5rqs8sPr1ooWMXnJWj7bUSYf7VjYSBWfnXv61FteTFkTQ5/4lWZWfnx9JYFBQNA9OS0z2GX+" +
            "yvdOt8+Zs0xiyNWxLhtoAtMWRgxodrzY6e15IpeGw15hQCfpFOPXcp6PATWxfbHwSNUzqsG0mfAGmSgxhren1iEhGw/Pyo6p1G5I" +
            "uWoIp9bh57sRLhZ4k6ktYDwPFjOtPU2xkae7H6VNmiHHJJQtzBLXpuqn9u3q7PjyMvpYTcRBK+HzYESdIOAhB7ZDiZvPZrSMMdxj" +
            "UzRQ6EzU8ZgXAImQn/hi8TIiZHtZ9hPxYLUiYGAy3T9vp5CJr3wx3IxptuQggnDS5en9qbQYHuM6QK8YvmQlsYiMJtu/vA4+s+Uc" +
            "DjdUqx1IdZhEV6rz9ulkRJQ5BEGHd4lVINVwDCS0+fHtqXZjuZkLlNEQjz4caYOHBi/2NsEAwtRyHTBky1iHHJqPfXna/shsLIvA" +
            "NQYsftoY3lxWhmdn+9fnniE9HyNGsHIaAazdtvjsGjcfTL4XX6xqBtOjdJCIFbReAf1WYYvypL+XWmOJVojDD+GV759eh0AS86EM" +
            "m96iWFM6hsE83O33owoZreERV6NcMXw0AyquP7/+KKww8vSJSWd5ciLOP1N3F4en987jZKAXNWmZPMY36JXSCcm2P85jEDNnRfVl" +
            "Y3AWLe206me/FOZ8QtWWgx2IJfPr2c/7xoXkYcJW3ShRHIb02pRnv6SDG3omDXDoSEZPTKYaSO58dX7bFrAL6SOrhqSAjP7wzyLQ" +
            "iyMB03wf9qQ5NR00g8RpoVn45ybbvefoqktfeOgkBG7p+AiM1746bU/1YGHF6RMrSyJLcxAFi/Kww9rRkYtRSlEkh4C+K13CbH+E" +
            "VMaV+HKUshRbMoBMcYCq866QyI/BSmmJKNA9pa1vEMX5dGj7Fo6r6bAkXf7MMIdEAMYmP+TDyMAEXow0G4Yz/1kclio9NeMAi8Bi" +
            "sIWjMccQxZ/qynM+qC5rYWpqrm1Two6M6sh7w3tXVdpj8pRof1m9Qr1MVglSxoxpNko8kgXzEsqlf4k/d0VWKdUeCjUHStUkcAL8" +
            "jHzvEsIrP7Qm+a/Ex+IhJicHvu5YYZurLj31FsaMHZ70n/lsOEOs3J+qczqairEA/Fn6Rad8pFGAm/vinCslrj+UqmxZ+qoQTNgP" +
            "StXluZwmHVRQ45zdzT83jJr0JUGWJ535ryYOCj1f+Mw1JTIPQvAMqZa1RgXLyBol4E+gcyJMZ/k4STzeMQZGa0wB2x8kKQOqKy2m" +
            "0ZNqWzUwGiOuaS8mGUz66lSNkzjB8Aik1zJXMDO5J/BnGFAetbU1TmxaIlWSB8pyj+zUDTbrdSGm+WbCJ0wDF8YA3O5z2vWSdQ2B" +
            "ZsixMV8JTojJ6qZyn7eGOIP21DHLjtE9vDaWnWCf7cqGSb1ouh9sCHgB128Gw6CvVh/3TReEkk3cTraJZ9BbbJXJOvC22GFIqcko" +
            "LDExHv0deqtq4Fo7vxW1HcRUyH0HH9KFTzKQvwP9mrry8F40gSQeq663iRo38TSMkEjQwfl2V4whTRk8e4IvZsNMgrFpsIBlrM9v" +
            "h9KOJKd0bBWD+iNhx7GSLFgr+e41bUL6CBY8cygWZ2bu6A2H2Hivb9UA3QT1otqOZhAEFf2siZNf7J/3lZMsQ1G5KrChhDQ9AGSu" +
            "0aVvT2kbSV4BZtDGrJn0FwYKbFhZp+efxZSsWN02tYMnxhOsVvTQxYX57mlbu1D20FW4I8CQwU0b0Qw1RZP+/JH2eDaVf9eZvg3l" +
            "2cvNGOKx3H//WRnJKmJ3YBzB71B0G1pFqdllb9/2LQwJ6uuhY8wGmgJ/HXjzVJ2ef2RjvIyJyQdx53Mh95wsl1o23357qS3czGf3" +
            "oxVwGKHHFW9WbYpnd36SMO1n6qEgIIy6oRktmmpjdXz+kQ/JIgwkt1gxwM+qCpPyGsJo9+O1snmzYxD1mO8NPQ3DUiyi08u3Ux8n" +
            "c+77YPrUQm1rSbZND/3xI1OLRE66BlqMTAarlS9J+k26/fFWBUlM72HCNEAdGxO8U/Zjgr5++3HoWHUH7U+8Zjr0fW34Ed0rGhI/" +
            "MwsvBjNdtbXYyQrqLwxoAVXp7nlbX8zo1f/OSHy0vHl4uLvZrBICMxXHOb98d8xq1n+FLJ5g9QRZfXyLlqUUOrBA5lwwr44nmvHq" +
            "5uH+huUsEZrFQ17fXl9e3/dHSZhxAl1RJTUYSaCTQkh9zNqLs05XUKYbrW7u7q6ZWy2Md0fSOr+/s8wMTi6rEyLNHo1XWeAhY6cL" +
            "Is+sZCBiCk8anYhsepuVZLFafcEjkHdWbTEAJgncEZ+y2vBNQgLPCIueIH1kFWvfYXvhTa5v5EXgGJvQbTs+gqSAWTUfuwjH9RoP" +
            "WWBDMqLM00g85ZzXUs9Ggp0Fi5okgdm3BtiHAo3BMirpjlAYst5rIw8RV1KH8lntJHAJvXLIwrVkwneMNxnq/KixNc5nPGRU+mz0" +
            "I3k2kONkqJYyPTFflulP2KgW8Z0la5zSY+Rfj1JKluUFkXh03UE4Z4SG2v1jNOh0OPzflL1HliRJtiUmyrkaN6cZsYPGH+L0InoB" +
            "aEywFEwwwQBLwBADDIDGdjCKjHBibkw5VxW8+0TNwzOrqvHbz/+VEeFmqkIfEXn33rRU9fugb0NP5odI1VAAKkBvosr7KZyd8WtI" +
            "KywOi3GpfaH+NHwCrDm42FaX2w7nXmWGzqSo4m5HdT8D6ArX9jNDjlLSpIdwKSzOY1UdDkRrA1ddfDZ5yoQ2RVlC3oIrNbmAm6s9" +
            "8SmuHMjQXgDJ1JEEF1RGjNnC6VdbKEQM4CFchznjPRcLWnQL5luacBg6FwS3HTP74CkhW3x4dmqqwr+CI6Tj6ypI9wInu0DlPsWj" +
            "uro9xkPKhvkjqEOqXoVhNzjpa8uCHoHCdtobXFDPlEp4ihoWEzlyjQphXiqgGBFMesSAEnKNqooIOxUt4St8Bb3gPcTlt1zHNOAh" +
            "Ca8UyOmhiNFR8DIkiji7U1Wi5axcKeenYFh4j6GUalT3T3gIg5z5zs/kl6GpcmDMtKrH42MwHpbbQ5YoFkOQXmQpSn8bVR/C1d0G" +
            "PuZzYfbEIKsKZZzM4ISCBs3ANHN/0BQLAu6otmzYLBRY27gIMGhZ8q8V6hO8LcxFwyegUijY5QIPwVMoe4O6Br0Hs5SrGyZ+CGhk" +
            "uFqSn4Ly6HamMMFK4GlWjyHDwgpFKDbNr+dL3jDGauIS5NCbiz4g7nRTgkbdXT/OoFcwRK1pI1J003GJMDQNE4bkQYsIF+C8aPly" +
            "bpwh3wprOFcezHxjmyVMHFe2cIHI5cqrH6sF1ZN4iLov6dVojIq3hc+FsJwCaNdvqCWWAhVi3ZIhxbrEm3SbS6DVzQfya3U0OzJ4" +
            "mm+adF79C2Vsbb4/pBCLHkJLTvFcTbrD6blh2gxFhDjQPMLqIaNaLOFqC84sn8teaJ4zQNhAs5XnFc68XFVOYCmzw98SXMrRfC5c" +
            "1hPfsIVzOedscxTYF6A/gg68oUASaAmblZGRBlyu16rhYdi6v2BMXQAMP0VwaAnQLzBBJQ5ocfLG1csWH4lKjXNhVkJS7Cs47/MX" +
            "Cmjh4zzPEm2GzqBOjEYXYSfX5hjqMhHXOhof8PFcDwqeTmbdA08/bPICUyRAmMa9uT3EnKsCZlCoUH+SN64bDK803JAMHErayMgF" +
            "NvTs8JACZhkQHOMG8rDUZa5mWHOJGEOPUBtHc+gqRP6CVdwRAKCgnREMKXydqmLnsgiFSVKjo65P2MTUAA4yUjvih7DEF3YhegOH" +
            "OSqiB/H71t2wZiDPDGum9YSCZFSHslTydhU5KNGAADeZdjItZFQUT8lvOhpLHS2rKioUlxVF3QNU5399COxOzdfkJZtSrAT5yWyj" +
            "q1NiLp1QFWq0JsmqwzeQ+0YkEXuGqmiirUy+rmoVTRIvdUbIA7E9l0Lq+oz0yeERmRwiXm/3u3XsG8pmNLh9hQiuKhQeZsoVTRU0" +
            "q+odHGOQMUwzrjfXyVDG3BKaY76d6BThX9WpfdaNNyQmCgkDf64n12ELEdTUtFQ0KOxsdrvteuHzUT4/BO5fPWTerULBUgIufsNJ" +
            "M+UpFdZkwTfXuh0uGR26COCl2KqXqJdG3tfU7CIm5SJsbyYSsNURUM6zqI6OIb+I6Es5d4VRRHjQ4Wlwed28Xef6QfauOG7MFRKT" +
            "ASE+8N8Uo/EJKgNXFNcFAy2B1uxw/SFALRAjFpxrcOF5gWAtKlr7hsdIMRh9zzFuzAKM+65yZtmrORxkzA2KVhkljhNZ8Mup30sT" +
            "Zc+4GOCiVWOG0WBrlPhQeuu2MeNIFACQUgsGmPJTqCUOsBKoOmR0tXmDCDczlgjRK65ngQ2m9uInQiiH+mumukMViO4wggoF4gzd" +
            "nUveKCTJsxknXbCLd2afSRYIoVzPmBu8BnwMYB+E9w9vVYxsxxAnpID0n4FLoNRFV7QWgP9TEofjdGa+YD4JvmWb2Tsw8K6C+qvR" +
            "B6DpBNHTmrkLVBRNSwq2FL4ZwKMzINhsfRm3H6geoSbewxnrDYR2AsgR2QUest1uKcvByEK1K8NbEmBdNb6pdgNVOM94GB/Hpaol" +
            "h8PheMXHsGIX691+t6F9hiBN8WNS5pA3jOHSsRFDhaMMUMnvahD7pJZ8ULp0uBRcgecGi81+v9/yoOh87ZVcKIUBmkiFYJYylbSW" +
            "yGwvfRw4p0CAU+rGoCMmN6CH3O23nNdZCmmPliDqVIaHgZ0IbxFvrALKammrM5bm1+tRYSwcZFP393uyG3yNgOLDy/F4Tjj+BYxJ" +
            "oUM5ZtnC9qM/6fwQ9AeDQi25e8BDlrht4CtXhZ/kULzvmRwAlzz0jP3dNnZ1BAkoZ/0TzBhzHhpv0JIdxTQcReMTZwZhloy2HZEg" +
            "AqO63Ozv73dL3+TinI/Xnz9+/HxDf2hQuCVoCo8KP4TXNCOk5/pHfsgK4uu7ZYAD9ZxS4p8//vz1Ng+KR7+9u7tDfxYq6KTpucxo" +
            "Z/IUaknSTlxt758e9+RByHgVIL2glmBQqD8g56XpwfwgZ6YNRE1JElAmwv/mJWSLsZ+j1f6BWgIPIij3ZzoaplSoQUhBid12B4tM" +
            "KVfoc2NT9ZPRlmbICCcOq90DSGcX3B8wCP38SS05MYKcbA95XPINYClAvIhIPFNZNQIjJHcW2CdW+0c8ZEkeZGoypiF6eTtgg9AM" +
            "kk3B7tnhMTgnkMw0mnKKmKiHwE+G1JLHO1rZOAXowLvyCsztieNs0BjTUuSnwD3QMlD2jSx2SjENNvt8YOH+TzSZu4ftwhflB0Ck" +
            "jYRfoXe7AkwyyZUiIM1ZPmyXod1d399pGfUaoPLbdQTZVUpYsnaQerDb0yzq5fHw8XGtpMm0CSsPAog0AjTf0lru0dwhOQD53mu0" +
            "4KHSa5HrotWTI+IOthsKCLXyRNYkrXHvHy42S59SPcRkQFFa8ZqstjtmR0CWO4AMwtUqdpA8ZVfUmYhgDaugN2S4Eqj5kh+mtD20" +
            "cWCU0CC3gxHT2g+dsaSQiLIbpp3C9sdCzsg6NK10F3CZOLIga1+CqMWh1i7Ioo1VQisPEkW0MtUhDU1uBe+Gh8S43ynYOuDmMwhx" +
            "1JMn8JTIciPyF+oUgyI6SNaSzfUtCqHTJAeuDMrDZEdCR+trciTwELSnabcbY428vOaqAq5TsGRfXml6+kHDZbNt62NZcPovdeAM" +
            "lsvAmLr8SoPfDQbKY12HWlupYwYgsylldDVZpzQoDY02eEl8c0RJG+MhYCsWS9p10Dpt2qoTgCgELsdxJef2iHqX2N11Rt0paxpt" +
            "w/IpSBv6GpEIALEUHNDKMMcyq8ikNRTsGQHZa0Y/MK+vsGi5UvZqdGXZFNe8J5vqxPRQHHsgnKGPOOTzl7Enm7qprlfIrFohplTg" +
            "/rynxHg04DJoTSL4SS9FNw7CDR3cJDFvaNd0GNvlZgkx87a4JIgE7ABKgQJ1OMwTTIklbeIYuTbGlj6i46oWZh9Uox0sKE0zPcQw" +
            "RAvJYEgAUyyDi7mBo1bUE9vhZhM5tjlml4TmpDOR3FGiRL8SkHGlSXRXm4XnurRM06JMC4mbRIhcUjI+QTt5nPSAzIgXupI2B4XM" +
            "vWnrFMRSkKYZ2sDkBNKiMQmi0GwoH82uJS6cKK3galX0mrotPICDlp7M0qJIst4AWyvKngyUfyHa6w0a2mgZWx3ZSzyEMeCmJsEp" +
            "OzJWaXLJq6w2gSizMr9mPWcNuM6i5kBqmbIOIC1oq9o95RpJUlGCgIiBpnq+l62KwfTJVG9C0ZQUOxY906YhdcDlBMqeilrQmlzt" +
            "ljawQGnecOCJUNpSx1MUf/WU3Cy2m0gjy0Oj1o0s5E2tccmr6uR4M4Dgg/Vu5QIVnOU1pp6h1zaz60x1lgG3HW83MUUvXZkVACeq" +
            "Yyrc7JpaV9B+kEaw2a08spxNQX6mxbSixgOHDgaZAGA2nSU9xBZAblQ4mAF3Ak09GJu0jrrYDCLYkPmysBvIz0PLdcRqX+CGmawP" +
            "2Z7RjsnlkI3ARVXbFJRI4IQdFWeu3oEaq5YeRcUhNODBP15SJtIP2A9kn8wJaVDZWRFSYAcFr3yGBCdtUrwe0j5rKWjNKkkxFzgB",
            "GJtOAVmSUnrmghUitEfAwdLGYFw0Lnp1CQYlMoSjgZ258HRU4l3zkdMRQLZMnWwCDmQAdKHoNXZkW2eXcy2AwqWn4O67YyxlAWmL" +
            "1ZriooFc8xnXi5aNj7ieK0uQ3lzJ9gSQsHfZqZ4rTvlwxe8F1gDI1yEhSx9t9msMd5mcrg1SMeT8tPpFnVwO7x8lWYDlbk/vISN+" +
            "PuWo3LRxXhWvvAmgh9cz+bZgc0f7zpwoArgiCNFchG7rhdGmF6B+yC2t7qB/q0HkPiUjPln0kHi98ek9Hy+/8J5wAzl0KCucUNjf" +
            "k8uM4/V+bY/F+e3P12srncXd3RZGr7ic05JWh0b9oQfHRp8dfv75nvV6uH1AU7QWI503zYjCt93DxhPV5fXHy6merHi33y9jR9RX" +
            "MFXUjAtaPTws7TE/om6M3NRyT4FEaMsCEU+Rw6vGd4/bUCdf/fPlWHQ6bQYKsAJ6MflhckPQ1F093q89WZ5efr5davKpG4TrLow4" +
            "8rFGWm5097SLrSF5//XykdF7YnBDL5wRqQk5UZx7rR72q1BvLm8vb+diMCilpcDV12gNU6RCD7kFFuH/zacFgzq65GuGywVUaOfL" +
            "6XgEiQRYO9QPM1+fmUILZ1t8Bgm2MlRXo+iS0jpwa6y3FPHdPz0/PSn67qeHe4pGKay9o3B/gyAumnkhdfGJNWdcPwVjnDeBnetM" +
            "rwdPCugz6N3vBybd5muBizoGR1zNqbiOK1bwkkXLzYZi67v7hyd+8x/PT49Pj/f0enr1HRNnL+OZEAxmVjIwt8VBKAdgyMno5Uem" +
            "QgdryAF9f8cdD1+NHM9XhHoUuVLA0DSMf0BFNap+guV6udzQS/YPT08zaTmzlt9Tx+mfaRJxFoaez5yEgi9VQbutslscuVMDVM+P" +
            "BzBZ4NV8sYMBQVYKJkAcdvNRHag0+ETFZ1q7LfXx/uHx+bPrj9x5jDvHq4pESBVfap8Y/7KYu37heQcR3QlXUng95pz+/MFzjtya" +
            "6QD58GJQ1zKOIn/Eqctuf09vfOaX//H88HB7NyZ9pcbddW5gPnXyyeBL9On2cu47Fhy//ICUkzt+YaZ1vvuAzjafueIMH/dcIbjH" +
            "9qCGf/72/PT8jXr+9PDAZPE07nukDcyP/vnyG33bl5dj2vFzVFQxb0wBdWA2Qqw4nMKCF5DfrmgbWG4hDEKVzd09PD3/8Y1ejbF/" +
            "enygab/DDwaeieBwCWrOB3CKwY1ffr2qXmPYebkrdh4moMJeO4NzMzlTiEERAsi5J6FED7jjNOmb7Y421sPzt+/07m9/0Jw/4NWU" +
            "/O32d7v1TDYz9xz159AyALCj4KtNHtrzbc3xlL++vH0w9+QZqx3dBmEIT7rCR/IJQYBwDhv97u7xGUT933jcseIfeNx3u8189jtj" +
            "77j+dIb6qpzpclbvBusjM8a8KyNzG/cbk1kJSQ+QcWtsZajjyMPJ+qoFRy+eh53W+/xypIrLWHHA3s49FUiZqcrUgrt1mxc72P3B" +
            "N8ajzheYuNBTCXM38c2IDXQ7yKnWGxpcvPuP70qiAP1+oM0GM3e3Zza6aL53+Dwra9VOw7Bzx9GA4+d6w7ux0a4XSvaT8zmhAcqh" +
            "0ojjB42Zh/iMKFI7jRbYE71cTTkt93vqOZm9u92Whp1v4FxnPsqeMdK1El/h9Xa62Rheb698EY6tBst3pdYlOb+8Bn4ZCHfTsHET" +
            "CQmHzd39/u6JtzgvdjJ12GwY9bsdLs/jm4W73SApAwf3lijTDq9yoDk+kGXFYicjy7ad9/k1RchUAXg0UDxugMKN6S4jODCs9cdn" +
            "9JrWG5vYR95p9/stm1cuiodt1+dNzkIjzKD61bTCp83r7V2t9SPlvOzp07SiiaJAsEetEE245+DqYEkzzsb1CS/+MuXk2u4/rSvj" +
            "iU0mrGFQSAWa3hREl7SaYEhOt5UO+zI7NbbsSIav14x2Rt2jJkXXUdyIw0UcffHL6WV4MbtU3mizW9tvFcPRXNDPED9Fr1bydc3n" +
            "sJ9Onx0Hswn94aDMmxr1tOAjpkExfZBtZf7hBS83ONR5xueNRqO+VzMO40prfZ7yGz/l7bBVeZR50OdNzrZ1nnOmaMRqq3DSz4Rb" +
            "DCn2yJvHUJChRY0pf56FQGiLPSiXusNNGR/uKp47ddfYY9TVcrvces3OlKnHXl94vb2/Y62f2KHi8pNeTvtsULg8mFYsNxzPkIFR" +
            "dh0/tNHwfg5kdjPxo5pxBYhi1olS+RSOI86fQQx3+hUdP8wMt9crk4Fim+EuGcWszC7Gaz1eqaWO+IllUJ55k7FPw+Hgjpcb73Hj" +
            "N1+P4kFNM9Xx03lWdAHV3BsYZd5Ut4/w5DgLxMsBKqaOa4hhKEVx41UcrRHDzB1XL39W6ivs0La4WwTDAjSQOIgBlhPETGAR41Gn" +
            "wPF05gAK0w2eu9/eFKuNmTGZVA43KTi6BjeQz1Z9j/iJ380uBeaFYyiYGBW/sUuZaaF+xzBqsbE3ofhFBW+8zunnjSnBjmRc+dCJ" +
            "wl+apbIF3l+njkNSiLKkBQdvd2RNyZ99e1bGjVf67FJ4whXtsuJC4JsLsBTNYetp3mMHNumvNOS02uaomffZVUVvTJozoprVRHkf" +
            "ZffRirbx7g6B46ddfXq6GVacnir+NNadYsD2bYfnKmDHOqOuHzDbsKo026+8xd9vow6+XQrdqhqHF1w76ga+T6aNrAvMy9PzvNC/" +
            "IYjiha7iVhj1G4muoewqR27cccz3b6M6Zwo460T0hn9lT0d+FPdMJXPe8oWHw9Ot3k3mW738G8/449PvMVfmZfbitzzF/h9p6Duw" +
            "rlHHaaHRbKu44Uie65JlNLxS2Jbv0TaimPDpDwwkdIPIXISo7OcLC9T1nPH148fbO/N90q68ULSBQz3dcULKmMjoQp3okUzt/o4P" +
            "013TYIQpJUrY4/Tl4/sBhhwzTJYE95BSWIbvUS6w32Mgnx7wddQX0MtNTZvGDte9GfzRibcINR3bNSX7TzZQmAaF1LQT7h4olkZE" +
            "p+4DcDVhcO1UTTlcwjnaCTP8SrN+oZdneDkKZDwvirc7CgppVB+e7rBx1J0El+g33Ha2y8iuXjnUgwvISzgesn9BuN7c3+HbT7wA" +
            "cbOLl3ORAA8cLAwI72iu54FLkgKH+WQ+A7LbtJzYXrNzJgcVBw7SrXHAne51XjKHdwp06evnU3bOs6JrkceR7eVZ+/b8jQbu7oHs" +
            "wWoFeIYGtmdq+zXhUB1ff3v5eKdhT64gtKPI2IR+4HpNEek3xEVPeDkGLuCBw5kn8mPYRZo1rFS1L5O0wKmsZlsIavf7x8dvKnHE" +
            "t1fL0MeZ3TTchv18xpyTTTug6QgSKSkQwjGo6WuyH4/foSPHS3jHxXcKGXH7NsUAPG6HAw16cs6SqiT7q7het7uHRxg+mvLHu3u+" +
            "xnYVUovpDZGU87hxvHY+XrlSr54mnYx3sFrd7SnjfuaO06xt1sw9yKeemPILDxrswwtsMc15mpQlLgdMx4sieFqIcPFyVxdqEFkD" +
            "2JUp4K68Vdi0fRxOR6jmZW059jo0vhZLeAx2krzcb6OOWo6qYqZvDBv74DdO6RJKaeq+1zWHEnfsNKSt2Pz3FFjQqAee+nZT5zmm" +
            "nHPS93dq+gE2JU1Q0zdp3HRKBdhVwlVgm6+5Lo/rC5ibkXNK5YS55xf2fAOqKOwwWG+QwigXSxZvu4kXPtisZE9rPU0veDXFDzRs" +
            "L+RAwcWaXKtiGFCuQ7nnbsvv/gPm+u5+iznjq+0RJL0JBwFYbdA6RI0nUviq6unb5Oppm6Ll8Dbs23HXNu9ytVPOPONgvP719o7T" +
            "h3Oe4A58sozAWUQ8bOyseMZxPeM6TBDUoOnny3EetXmbXtKU+XkMw6Wg9nPQlYGDjfAUEKedV5uiEIU1fz9+XM8JvPY4Gbj/XS7v" +
            "do9P35SBUvss9my1UVCHgsiLR+0XQk0MOtffdZOpezaO43YPWKvPj7DN6De13FC8XrxWj2cmTv31+nJ4PyqmY+CFDBCZLigeRp6P" +
            "piMsgG1ltt6pa7nfnFdhl/1CRkduIQU3IXOF+TF9G5b12x9zy/nbtnnzKfr/ijNMMhFvb8dzWk+2tyZT+HC3Dk1cJp1Ph9d3XH8J" +
            "J9g+PD/d3618QzYFk3SDobuRVrx7fH683y48Y6rz5Hx8B1t50Rvegpr9eL9buPqE41h61IFS+1734j2NI/3C0cYance7r0Vveqt7" +
            "vHsbWb8bdUmKyQxW99/+eKRfmLhmIj/w8nZK8lbYweaB/n2/CgzZF/yNw4kapTnRHhZ1j1v0OgOLOpM907uX+ye8e+nSu2noPt5e" +
            "KQkspeNvHr/TusK78aQzONyuCSRqd4/0pPtNyFdpp+P7y4Gyp0a4C7L61NqVr49VegY56OEMrWh/fffHtycaEBd1V/jFO7WppO5t" +
            "77/RDG5jfgWNINNAQy97hzbteWh5BF8ONIKd7sb4xcNu4dErsjNM4QFFFIa/wSTRK/jGD216pxEspRXSF2iWNoEp6gzD8fqBkTVo" +
            "PP74RtO/wlyg268vp0tWToazuvv2jSdJG9AL2jxYB8LmNj3er+lJbY4nvYBztTPc5Q6O8m7p6uCDPB5eqLHXsteD9T2tsbsNtakt" +
            "kiOY/zBOmherL6x9A68+Hl5f3mmcRovHCa+2b7P97P5dA2gWAuJDrFmZbJan419ArhLUp7McFxgfgN9XSOG+p7AR+A7I/w0ghaUP" +
            "MNM8pAHJfdLHUQINOBSESw0dlA2a7gBPAWXzUKl1UKZgM90TSpKYklob+qHHyy1LSJ3in6kpR1O3UIfdtR29gd6CWyQWm8yhKcgn" +
            "nihhpZip7cFZgYpB1OAMXIdH5hGMQ0HsUzK2jUMUL3H1ShhRPBrSRobgAO5e3MAlF7De7Ld3y+VqsbvbBhQxRI6NGwrUIQW24sex" +
            "XdsVg+Z6opeeb0vh4GaHYnnbwLBRC5tmAqKobXPcm49iSLGfBZLiDmJ45MzaCmVv5JGLZhhqCuazM46JP1A2n2VX+s8VlQBZWhZk" +
            "i/KqxNVsXTe0CUuU/GZVS6FwN0IvsyVTTsPWi7rsiirPUNoFpQJjlBZ4IkbUijuW5RrRbhHZ7jK0nYCWshuS0VrSwASRH21YCgCp" +
            "aLR7eNjtH3dL3/H9gKJf33d0WpVdDV6dpmzqsaplT8bfxyy5OlBFeoPJLlsDuAwBHJZW5xQU9HWf9fpkmBa9IjRcIS2aTtfvJ1PQ" +
            "YnCFa2vAnDpLyp56zffXy/WawhDd0t1VvF57oUEubkPTZUWh5tj+EuwEnt6maVONQzHSprhk6enyeiqTE+37w/HtT/LPv/48v79d" +
            "f/06HA8/KaNI336+vhT5tU56g4xNNVFDR7utRokj9Mn2hUYrsNX10QL5kqfb3sBRh67bkalPFLkURU4hEK3wohb9NOWoLupoxjeB" +
            "t1jFuPn1PN80AlRexa6/ovVFy2y38NdOHNPvVmtjtXA3ruW62zAKjdAeht4lDzr5W8/T/FhYvbayQ2Nc2o7Veo4YTo0caYBDP9DN" +
            "7WptCU+YY9E3Y30smrZ4vxzz8ufPj/PHj9eXH8fr+e2Qv73ltWgPr2fDyPOkaJP0UFgDBdWazE+5LotT41pTnggbl8+CouhUiDZJ" +
            "UGbfGVpzOmuuo4kI+u+mDyxbEFh6uAeDB46Ew3vaLtHdev24QnQeru9XD2SI1k+rxR+7p8c9eeKtvb5/fAyWW38ZOFEcjiJ0zDab" +
            "XG8oRH2lnGVyREUxvkxwyXQ80G4+4JY0OYxOIIahFM2lrXSRj3kl3k/tYOVF+kGNbAatqbtcju/pe9kf0tNVUg6cNW/H4tQWr8cP" +
            "IZPyOBpYPM7oaN7ebIpxGeg2KFEMaUjT1kNtEpW/NkRCr/BsaZPt6Bew0ppuThmZnJ4Gv05+peYkuyEAclczaGaXttZl/sK3Kt33" +
            "toF/5/tCUC6njSu471W8XQgz2u3NcLf6Ixz87dPa364et5SjboMJ6LKynGyrbSbdxVHoNoKMqzO29iJyBcBJmgDeXZqQiNcsyGVJ" +
            "njpNULTTXt6P+ekFhxJvaV83p/czOf+3E2jmEvAWFMKoLmVrietHNgCAJ0daqqa4HMt2bD7yjmKCTnNE3XqWXpVa4Bt50paV6S12" +
            "vrta78J6ckKnH8xw7btxtI6Xu3CzEouH3ZbsaLTy75/Wu8hfR7ulbrtxYJvBxnVolZutG8Ve1eiWN5p2NxTDyvd0sVhTXIF61nNx" +
            "/bj8PBcvtBOr5P3nsZ80acYDbSoKNc2Gdn51KsaxO7YCZwEarcvUu/dboIUtZ+F16WWg2MpY3wcg1aUJE5E70vYkf+VF9lQIlxLO" +
            "1WYbmxqlKpa7XNuGuY7GbrJcclTCHnrLtqdrqgd6dcrHoT5dKHZKK33ISmn2lLj2fXZIKGoEkLMuKlMvk0KL+ahkGrRw5XSjvbTK" +
            "67Rym85Yhl3WebEA1E8vCmPtCCNY6uW1DgPT9p+et7T3t74D/lKjdwOUSG8jsskLqx7sKNamwRZJQamm3Ys41gfy56C8crtLZ8ZW" +
            "+vLr2OXXtitog/K1vE6579D0Ta9T/5OK3GBRj4YAveGlEu5+q3UAPY/SX1jStmhXaPHdEsBi2Y96GIl+LC755K72kQFiBhqt/X7h" +
            "uaLqTdftKZeg11PbZV5Ok8xHpKxetDR66d49hODL6mrqoTOJsS5LzfVNaU4FbeCJ3Fs9nimlq+RUpk1CXoxi/PfX0+njdOg9d7qk" +
            "Y5dcEhEvLHL/nqbHu51vWFrfNuRXOurvwtZ1L7A3u9itToNtk+3xTFGOi11s2/F9NIh4uXH1OFy4Y7xcrCn6jqYrZfpeCMUzYa2X" +
            "W7vTDdesaSNNk72OBC3jTUxJqT1d8q4E54gor5Wz9Gr8pcsKCLYbhszeauANrVVk0Ver8zHvaTVe6665JF2Z5VfRp+lH51hDOlIY" +
            "YYZk4QfdGZOPbCzKJLWsrhoMbSRL6TTX6+SYzUXQh8xo6wk92hjFuXMonrQ3m11gxRQr+JvYoscGIXlOXetzzRqyc2siRC3bpjUi" +
            "a6BxHK7nzA3HIs27IU3qukpL0ze64xBafTVQRm8FkEWPN9Qmc7UyB+GuVqFHy014u812oZnLhTUZrkGLKvIM4awcXTibbaTBBiAr" +
            "0Ko62i58is9oaXRyaBIRho5mhi75RE9Ljyk5vtN11Ia8NCi2nlyrT8+1OVyP16aiJHJor9dCjklybjQyz1WXndOJjPepMwrK29Ls" +
            "mklHZJfasNpsCCNjGLw9+UsyNZoeLl0pFvud2+jR0pZmaFfH0nHJBm7vFkL6+yXlTNtIjG6gkclar7yx02l7+8uFO0wUF3RTuNqY" +
            "LTlvN1ptNuQbY5vaTd9GSXg/gAFhapLTCVUwsuKLI0iBXNIcNyWnbGjS7PRxOLS6Y0idPnEtyAbLuqXo1YnBa+x5out7LVwvXM8a" +
            "GwPKQb41FoWMdjScYFnTkXBajiGazvJpsZf0U4+A5tquPrT0e7MDXyDC6aaqacbJKJG37QBqrxsBSQUJTWhyiFNVjg6odxWHFMWS" +
            "FGTUFbPo0QLoBfSrKdo0gO6WBnlmQdGRZwnNiyiNMv1F6NHotFkPnHLvBI7sND9wNJuCCdrmDsVcQRgH7pryEtC9CLFax4ZGA4Ww" +
            "VUOJXN8OFMiOtTB0RDIUwE0ogXlPC0jMpZQEUxh1vrZTk1IKWZZZQ48WJnn0pBSO1nRaQPmnDRapKDK7ElbJCimQI4+E6sr1QhQd" +
            "JQMULpM7vTQDapENMkj0P1UjLFFTTmwOrbOKDPqG3qWU2ZptQc/uRLx2Gc4sBne5skd7Qb7d2+yWhuYvXDk4vlmfC92i3Rz6QzEZ" +
            "WpcWml6fPrJuRKTd0azntAwainlqSmkEmSKy3JZLztZabV3aJBSA6PHSomhbBzzaEDTuEzViAABdswBB1n0bPI1kUY0gjmzAuzVD" +
            "sR1I8u5uTH9smzztMKLQ8x6seL+kKJKiZdMLXMDcaZfkFAbhGHuivKVqurGjfKFQ6OeJC9Gk4TlMxQnlUpprKYD8Nx3fE4N0KOhc" +
            "hIGj0/J3hEBdaJIA0yFsC9V0lG3QLqCl10nGkY29tJjPcWzSqu1AyQBEDhDYM6tYPyLLI28HwhsK3XHCXKQF7nbIIyZZNdoeysZ6" +
            "VIDS2IBfEfwo9CBKNMsBRW64wnOjxXa3XQRe6JrkiMl3QLClZ1nArq0ooCFTbKPgn0sYqXE1quhsaodu0FpSBI+06LLeYtlybGfw" +
            "TaDKEICy1Wq730QeygFM4N5xHkSJ1dDTsyksTignpODoeKW0qp1oN9E/Z6hIpVgH8M9JZ14/S7QiWno6LZ2Vb8fkrA0+m7bIGw0N" +
            "VEknyvHAHcjvF32R5bTkW+bfLC8oi5PkGlCGTlGWAaQdqCi9MLAs28P50grlY1PXkdMDkog2tbQcG0fYY4tjRwFwVEerW0OG1hVk" +
            "5SlpFQPqZ5kRRWgsXectFr6pNpEOJm+ahAFao8aI2aangUiGk/hJNwWqZEEkVDbINpuGH101k8Zsn0xK24ACWI5SY/J+bZooPRnT" +
            "rKOQfEIDQNo9kSmcClRfT6jSp4yfstUKVJLVNR1xA2FZGhm5wAsWuBNghdvFcoViVrKbYeAZKO2h9CXwTQpkLTDqUk/BqoS1qfUl" +
            "pXsuyI4sCYwlOMyaBLzBtLEGNpGsw6tPQABQv2mBMs1j31EPsrSe5AB4Zg0cG1a8oyuFB8H6xagEI3M7zccYBut6ofpgudrEQRgC" +
            "RWkzF7qu1IeYEFXyfy0HBCQAi1v0dgZItRhUGkeUDNG2KroR3C9MrGm5vlLjZTFA1wt8asg0kj+lDZKhrjRL6nFsmx5H8PR9CDVQ" +
            "gi5po6OoFKyiYGkchKkZINah6WA4zMRs9RC5cjWoELnq5AbsqHAYALf6OHqYNOazGQbd90GrxqQxIFoYsSZ0i+ViWLeEEglwM7VK" +
            "wRocvijOpsZWaUGmv6GIipoAXBxwKg4AOK7F+08CFjsoDB81jZlpDRc3am4UkNulIQPBh2gYAUzpgdYWLS3IpqGeM5pH0PYGE4vQ" +
            "TIW6zxkCCrXDUSn8MVcuyEY9z1JEuhYTzpHtGIWhKPJ6VU8swIVDTWXu3IGSwp4ZR/PkWmCJSI213Jg3WVcaQRYAOR2+B40KAZJ+" +
            "l1w0rT1Kx5CP4R5aZ1UuxxrJE+EsV4LAuVPQVrCPWC7zBGMdgmKY3CbTNCmuvpFRhayhWNcNcHmKdLKdAFIcmJoY8ARckLWovUdB" +
            "u8b0O4Cvahg3vp5k/Q5qLq44Z5FAXPUyU6hGlkvVOwIubFAPbNlUIyJYHOANAhqnFKxoAPOBNI+mE8S8DlSKADC2VC0R42RNcHTS" +
            "aygk6XvwVXVgtZPgO2PxsFYRlDL1Hm65ba4+kzyboIakj49YRdDQbkBEgrEZOEZRVO4sf6XfqpdAZz0ohlg0zoATRVEQ61WBDhcj" +
            "CoYlVV3HBd2zqPc07wWUMYH5UP2VBpcMPzPWKmjopGDIIPhmvnOmRppFuBT/qAKiggRVKjZpHGuywo+6lGalPrD3jkz+PStVKLXW" +
            "uYhJY2wuQLnYtUqfSMnUwWezdhoqC1Eip8TNGYjcNZ0St+czVy7+w1pXUmIz8zw3eQJVrKk4oVjwh8lyURYbOKqOSQkKGOaNP9dw" +
            "eFlqioOb9XVwUmcotKzQ9C968BMg4zgUBNfFjI1mmJxQ4zoySyqOL6EAj2u7puODYhwK8zwA0Dt9OUAWM5UuOLwtW9WwaLP0lJCq" +
            "DZIJFXhKUE7F5TnYDqA+0Gemb5bjY3VvJmNm8S31HqA2RslgXq4rYvLbnrnRda6GV1Wk9F3tk4B/4nUwCznriqGZ7SCYtBTWm1Ha" +
            "+sxMfpMGZOQ4D8ekzsYVyle/mV5FDo03qqbNuu+KZHVQ9LgK1z+qD4zzLDDz7qS+JRTTgpwl75gqdZqn4fOM/iYpr5aMdju3nxnF" +
            "aeiUtKyYa4eVpKHLMruG6qmhfUW0C+4Wq6OCF0FTPkSBkBWTL1Pq8j3AjExW+u+Golq+LSPF1f71MoG7O4/Ol8bPMkm3vfn17+oP" +
            "88qYB0XOD/vLJcXX18yKM/Nf5O33t3V2a/E0/25mT+eNL//xoVIR5IsvjWQLAf9y+ySTmKmpV2IDhlK20HkjyHlSlV1Ro4B1cWsD" +
            "/31U20UqA6bmXo3erGk2s9vPRO88yEqgwJiFvQzmtZ0VGnhmf+9njnaksobzLhXiL4N+Gyc1znLevvyfaR4WOTdNqFsgNbjMtsyX" +
            "QnMENfdL9eHL8KsuzTZbCEVh93tmZh0BbbbWYt74TEuozX36pAJnWQMuPFQvUrsIsincGC4aGlS7NVUkCCYkQ8kFGL8HkU0Nm0ND" +
            "ybep3ytNXTWrGhPFfxlKnpVJTaj41D8wtN9j+rnxeVRuy1WqWeYUfuLFMFuG6ffGl183vvi98Ydemdzp37fxNbXx55CGHdfnxnf+" +
            "xcYXf/v5v4SSqwC+9s/3tEUeEUCbbC5GG/hnnJS1m9fo5xb5nHbt98+nRp6m/WXHq93y+V05S5rK31++PfzLY5ScgFIn4maK/0F2" +
            "+eHHa8Hk0iiBubn4L+uMf1isYeaYuIUQN6FGJReszWNye6L4t6lJXn6cB8sHFa7nWvpfTc5M5WGat8+Jpyn/8d7qlNAyGQZKF43b" +
            "P4m94wJA7FpwGO2P29/Eavpx8Q3bp+xt/oP4LwKRK2g2oVaJrG7sy0raYgDTukEhqae1uDnMkn5tNgYoGbrJiyxKaXWZfFysb10a" +
            "rLzIu4jFRr80gzsmb5fF97SIQ3Ohvxvhakqb0WuzQ3m3TERk6nGTOF5AQZ1mlvkluKv7jTu4eiJ8RzZysptr6e3acrEZNJGK2Gxo" +
            "zM3PfxT/nZChh7VsDJf23sHGdNv39nlVkQPy+j/z7w8FBcPB7U/2fy/+/36+zLtS21AbUqklD4pdh6WhmfVnYM/61fKIvy0BXWn/" +
            "zIKJSlDImql/1HNHFr5G9NOoH9AOgbOLyb/AOTPOXuFTj5jllGP1w3wUvipSnlUPVc1qwYLt+CmYzgoZAPPg3LaSzs9jqMmNMiJS" +
            "P6GSn1JonlkaSz0TBefzT57Pj21Y62B210o+01WN5FYu1A+3VIlaKY6zW3krQ3SAxmDwfMYkYOqhw+9nqkf68yNvz8RDw8+HKvnD" +
            "uWSWZX9RjHxNZmax6stDFb/PbSiZ24t10Ncshg5AD7Ne8DMHJWE+E1+cGa/0G7PDjGbjTe/U+dLvWys/52hm9VaCnL2CCN16r4gD" +
            "1JjyRLH+zfTX3gOp8OVnVty8iUN/1RjlySqxBNQP5okXgKLN+j2w5qx16n3+uLOkmj1Ll5rzLtBuMrlf3vB7iX1dC8NflgKa/kVn" +
            "WP187cMs28nVt6DeyW4Vxyh3Zrq9GRH3yV/2ZT0wocfv0V7OP8ywolQEWJGh5qovhl8xPuGd4QkABxQ33UFmCOGt8GX+6FFYFWAs" +
            "xA+oZgB/VRplrKl95Wqgl1+/fv789esFxeD8XFZ9HqYZzKWI6qL5ifyzUusNP7ziIiVboATkVW0fqlBfua5f1ZjP7W3m9v7T9fbP" +
            "28vjwEcrSq788NcHny+o3Z4J8TAO80B82oR5LOYWY4uwqPtcrM7aY0oq+nQD/by/30gbM6Vo/6XFnpr/cP5RJmdu/2+LNu/peTiS" +
            "61yUy5AeNRoAldY3VW+1kL3PXfL74beBuS2LT00/pUrGMtMYkBeuaZ8ffZvA24PN/+UfzTtM+23bKfq2/tO4/vYBbGVnpRml4ab2" +
            "T8M2npVeJiZtUvyAsGhziWfLkK7ZJMyT82U1RQpqypJ1CgLFthPrWUl02QpVpdjBAqYmxZLNFU0JytaZkkhTAqOfnwxZIBVlvcwG" +
            "hO3Hm4Q1UIEMjGEsGYXGZLVMkcP1nCiEVAwO6oPRPKVqBSq5TPV6RTr55fX+pz2YhchnRjA2YbNhYY5RpbDs3eyeospSsbyiEGNj" +
            "pEZh/rj3F6vDTZEDK4UB1XC+gptp7p2rCJjmfboASSv4irILNjn29uWTCcVTpJBLxWe6UXw0UwtGlJdfP3+9vh/BxaFqkJkS8GZL" +
            "QNIC1kWISpxZ7PuNn9v0fxm3L88FW2cFkWyGH6Dikiv5LftmV3hCsNdB2KGxysYsnX5rMB78aS35+fE801AxuR4ZukTNyEolS+f8" +
            "Nq7cx09+xrmDv2bOFyacdP3bfgOlKqhmmYNJDHV2Prz8/PPPn1DYVgQxSsw8Up8GbxE+HDLdTAJFbJDjHM6JImNy/Zufu6FR97t1" +
            "5BlqmH/Rk3+9Hs4gUlUi1IGSoPbDeLXZAWWxilxjakAi9ItaoWh3wA7HD1aKkT5zJO72YIrzTDSDnvz7w1JXI6dUntWj8ek1uPbQ" +
            "wXfu4OvhdGuz0uD21IeBrkMRcATu18/ReD9ei1k7cP4sM8kC+ck9RKPBz/P7w7fP6v/xq235mgBpn2cNfDw0k+yp3HHOFVWMpitR" +
            "M+3zxILzvpksEbKADtvdOTXiGsobXR4T5Sn8Iycy6ovq5Alsb4Hic2VP3nKCrNI3ppkKZ/ZN1iStWcEQlw8MlAKXQ8z01KzSyoZB" +
            "zAInGr4asanBPyhyOUb1sxC75bEKtjrPZXJ5xcGb0krGiTpTvplsq22weoOKC4Seg7Bj7ERP6RDqIGMGYy5oE9tJ95bbzSJ0IGsD" +
            "/g2cq+KxENobNHexUb+U6nIGAmEMSgQfphksgcYx+SwE8tEjq1TDLlWthIovWDjQGi8MXQ2Ms4mCEkGKNAwYZErLgYJQRwNjFBiU" +
            "qU2aFylMHthblytQ9TTM9fxxyVrNp+GjZFQD1cx2v1uG4FD4+eePX2/n2+/EQSgFUtDqsYADzjIMJSXDetOsokF/1KBmMrHukKm4" +
            "dyFmjSpHEI2CJwRk2sxcaDP1K/0Rgmwmju2BKSaHaVK/cRbvMSsJSCaNEBTWbdf0wvBBoTP2NXjoTDJPuGlDcjuZuN8aRiSaXuxZ" +
            "U11nlPNF68DssyypzGixDoyGRqvzFvEqNIq3YyHiZbgKxfXlfPuTWGluvH368X4tb38QT9/x8+Pz5/vth/4sVrdffX5G/GdAfpgO" +
            "7u7xj+/fn8FE5eFOjZX9AHEI7Ck7vF8r0KeU1C+yMwj/sIBGxfkpZnZX4FSg73J7pPg3a/f9+36xvru/Yz6YpkYkMLFcaVOWuN7u" +
            "y/Prr7fb58Sz0MPN/v7p+4N5fCnK1x+nLG1u/0b9XX3fGf37W3X7g/h/5sNjFXRB3GpNRvEeKMBnRhCBMTyYcRGMXp9zhJbpY+dv" +
            "cnbAQsf2p3Sv9iW1NTi1vf2ok5JPRWTEmxwgk0f888cPMtfswE4IFEC1xunoHC/hfeI/g+N1vX/69v37Hw9bkG72NSQmK/ZK3Byb" +
            "VVE0daZiziLMTEbaV+np8MKcZkdEtJVKRm6PFE/G8v75cR2QxQ/tKT/8+ePP19s/iZW5//4Udef399sfxL8Zwfrh2/fnfeyIrirA" +
            "zeMq/shx3tDMspYWt8+JpXjeV1//3/9/HbIJIhoHMdGabxrDaR29lGPQdE7ZeJuiNdtATPpFX+eGli1TbX1xnNbVO2Os9aBtnE5C" +
            "AT1AEaU+ik542sHzirVZTpbey3AoNVPog1abQdbpves0Y6s7wnJaw6hWXeukjp6bhQgzfbIbsSrbWK9lbJQ+aPj9cpg60UByHXvQ" +
            "8YQfibM9iV4M3dg5tZjcxhqHeDD2RqkNQS/iY3dX5OHoaJXoNI/G16GFa/S+0YSFVtq2Ky6jeZd2YTWFXS/I4nuZ7PSgsWQSQIZt" +
            "cRHr62jbpYgPple7vaD/m0y7NUa9spxLF7rH7E4kni26UJysXdpCB2KsbKMTY1CNYbpw23bYTqPeGy6FO2JRDo2wEzm61kdrbXp7" +
            "qPdu3ochjc6rHxVdt6xzD7oeotlMheUYQzv0U1gNlYjLOvS6ZqXL2vUOO3EaRViYejnpYZeEYU7WXaP5ks7Qi86xsybuhLSizBW5" +
            "bUzFuClll4ZhX3i1vKNfuX1j60MZuKeFcZmC9aWKJm2anMIQtdloYSqWfSdCrdNF6ZrlSNvo6vqJPxmJsUnasBiCrvdE4bmtrg3C" +
            "GeuOnmpImTq4KhdTJAa/0a2p7/QpX5pHrfVrape9GwrX6vShk73bvMe7Q4c6U4u6vBBpSCvO8PrennpNmPn4kIxOmBX34mS7H2Kw" +
            "xcW1Rn00/B66DCYNqLSGsrfK0mnJUeBi1JXpgpy72dhj611DN+s0R5Y+DddQhHIwZKvpfW1HbVXdl7UvStullDPyyjYIasuYbM1v" +
            "zr577W39wzQyIZfp9NQXjitto7IF5L4MShEoWMl0ckHXIcStvGl6wpWmHBNnqnpNHxJ3rNeLtHwYJ8sZq8A+mzaABblRaRO8bmm5" +
            "Ypv5uP6Wwq7FEHe14wgRFNlDIp2UvEyqx1MSusPo9ULzxcGNT75bXmPrarqN5jRe7zQhjWPfePTIjxX6Qh7SOgmrlWHVxWZvP53l" +
            "cmxNa0yWY9HYXetZWbvor6HZ+7LT7qbBE1owNtJyTrpWXy39fWO+2Rtq0Ub26/GwCIvSb2uB8qKxWGmT0/iTZWSe041+e1iI9/Eh" +
            "yxZa5puV5w4dJXA1MDBmNbpycsRlLVrTv0a5a10X+tg7otSNIsz70eyEX+h272eBVZjr47jt04VTnQ291VBboYlBp/fFtL1KRx/P" +
            "znXYJqlw+oF2nC3cJrClY0tR0/aw87dA9vTLafIFNVs3Ncy3ZvVJlNhdEpz8phoMUfphPXr6uMUCrc1pcEeRSuck6V0lLVnHFmJH" +
            "xrixrGs/9EXe563we8/p6XlRo5O1qnO9jsZreNFWZbGyEtcvXC1f5H5BLso2zo4e0q4sVlfDToLgfVsNut8geMCdeLvuKD69TnZQ" +
            "1GI0hVZaYt1Ij4zgEDTmdN5RktcKY6o1zSGD6WqD5kmdrGCj0ZoMGzF4ZGPWtB4q0awkbcNEcyoxCK+LpkKIuHGKajXotEumfp0E" +
            "mbivyLT5g+W8O1oq6slI7YYBN/Q/ThNIFMpo12pyi8ZKo6AwaUWIsHUo/KLYuU8d79wPtkmxQrvRpDDCifZ539pjY3ThudufWstt" +
            "O6+HclEt7jKt0ezerDpRrzLNK6LeDCQZFCf1uvQp651SW55sWi1lt2jIiOhiW3QUhlEPekPmZLb8s2t4aXzVnf6462tPM/yL14Wa" +
            "V6aGp7+5waswWynD0ogGXVJQcbm7mEKerVq29XrMAq2+r+2alkjt8j3GSZ+OclW0jbYojVVnO5p/XupFVPg5hX7TmHe9tj1Q1FrH" +
            "ZraAQSOr4RUiyBDf97RRD49l+ZRId1oWzfoQtR4Nvm3Khoyla8rL0inkokjlt2TyS4rS+2lya8smj9R01jbp/GU92VYxPv4wjMZA" +
            "2CIby8ssvxZb0ff3abGRsglTmt9kCicyp5eVNTTb0Txux6wPcmG+hflSE21g2/kYl07t1uWie9tYebueqkWpT/fFqLm1ObqlcKkZ" +
            "1dBTLxyc5Pgv8WCKsokamsG+XZANkNpkm8W6b4yoJrelHVdNTZtUdwYxxnUR1lIXRqMLWjbkymgF1qZdLd43dR73yfbDG4R7pDy7" +
            "W9Bmvi8mvSOD455kFbajT/bNN9tpUw3rd0OfhH+6u0yrShqTmcR94fZGbtmJY2nlpjRHrbs7R9ZPz85WF6Ff769e4bqTYTUmDXux" +
            "TnXplLQXWqfp9e7xw9WMydL0PGpkb2tHnHsMmjbaqUm7+rqZpN92qwz3Qqtz6+fuNbJKt5ZW5zb93XFd+41jjv3mh9NpblEGHk2F" +
            "mz6dVlVFTizuDruRAs1SBnZhny07DcquXDVBFdWoOaftsoD6XOtfa6EVrqkNvtNGmiiCMNcsSqpKMTSbS2/0RgslgJ7a50Wt5XXF" +
            "stGyxiyMMRn92pResh3IdMEqDsX2HCarptCMXiS7vlkVuCVdp9qKQl5LpxQwNd73H7pba3Zu25Vpx4nXOOV+GIpYT2zxQfaj8LrS" +
            "XZl9UC7CwT2jaHiUg4iOYv22qfxO2Jl8yMcREVepizAp9329KqzJ7cnFNDI8+2OUkgWs9dXPRTXuRCay+/O2l8NEC8do2mCIfi71" +
            "PpqmLugiIbKI4i6yktP9tfTdwg0y3BBu9Nbs83VCA7G8mD1X2dDUlIbjvy/FdWO9uV7rhjmZW+GXQX38VrX2RNM1ltnSHsmimQ9X" +
            "pxgrN/OTqjfphY0017TPQwpQRTYNfp359dU1rsOqmpbk2fXIaia9mTxxsQd5FRR1NDL6DGn/0/d/+Pnx7/j5/i9+xBNIvMHc/PT9" +
            "xy91ftbf/kksKJG7+5FUt//I/0P8z7TbUUTJR2C4s/JQkOQEAf2bxbQ5uIOltNX2oAzKcmWeDzloFzerjmfTZ70QIrS+AxUyDeyj" +
            "omv7MrleTx+Hj/e3w+Hl9fDy4/X95RVM44WilL+9WNwJ4FUcJ3Y8rXv7cbr9lZobaJ6r/7j9R/wH8VkGgXKu0XheF3ZgVfVw3Rff" +
            "w4vYelUj29ufZSEzsTK+72o9JoPz+Yf3W9FUKV1BgZM+cP2pdb/ucqP7cXDu7sj7rv4Y06z4OLfrwFpSUl6eWwqApLMMkXhXP4/C" +
            "3dpzHSAlGoNnU4Ru64YwKc/u5VSloyYnzQ8tHYWe5SkRlgu1QUdQdtqP0NiyUHUpqXeCsl3ZFtQgG9XBjMsVuuk6Wj+16blkLhrI" +
            "cPqOKLLzdVo97CKUGA7l9QyuTzd0yINLSFNqbdHofhRGPhlzHI2gphZFh6ZtaX3DehYoioUITz/hHcz7NhlcuYebSq6sUqrJEMwA" +
            "OzEtg7Elf0TfNW1VciRYMt7kCmlKuJkWXIcCXbCM7anMG83Sp0n3l0tf1HWVU6xCKwjlgjjuaWncDJxCO9CAHJC8o1Ld0FUVAEuY" +
            "CyjPSdRYqjuSCXhiEJ6xHDHn10KVWaB4VuMyOaG0xLmZ2pZP2YbOo/EbZFeOo06Wg8Kv4NsmIse/Gq9/lnp9Tgw/0hLDrQqdVr7h" +
            "6BEllJ52/KgaWnmA23WjVUnb01G0Iy1JHsixvbHLXh5+lHq4iAxrswwXDxv4XUhfNNUZXLXa2DTC9/zNOiZnB1IfnNb1TdX1ZdvT" +
            "+rCXsQUgogH5Pxoa2m3tx69T2YowNA3PX9x9v/cF+GazAidAQHLQ0OiO7W/2C0uTNc5/LIOLwbueMl1DM6jNvWK+hA5r209jebpW" +
            "t0eK//KlFoISVKvHiWJHQb5BsaopHf2PXRyO6RDWh/fSHt+P2i5aCHdv9ZRjNqcfaQHi2O1C66Rz9209ntK6vJYUwAsKXgyU65kI" +
            "JmkCUf4tJyNargPog0I19C2Z6F8gL4mSWKH7gdaWZTdUlAiHtHkW293CgvT8NavK2yfF/yZFrzPlB6XJwhRxpNeTuIhFIwKZHs+1" +
            "F3mL/cNa/vyR+J7mivrlZyNA+BlvXFmn54vwwjFPj9XgrNa79Z2RsBSaTSvv+Na7HiSUtnbVlqlwdTlUH9e6ddf7Rbg0UMIxGrQM" +
            "q3N6+7dw0iwhtpvzm7+kbXftQmsaG0rCh4XZLB+HzDCp72nq+Yd3x6gDPxHPoeF31WJJ4eGvdtm89vI8PdonbTXIx7AOdn3r9Jkc" +
            "UwBvxrbTTGsR0692NWWq9UL8rL3iIttUjxzXmpz7BcrFvbD46NtD76Wn0M9ouY93m17f0uKt0oGy2Ppa0dulMbgPTuvHvVhMuWWl" +
            "pShOk9U2OIuRYxiIYNFRgH6c9GPiadeJkhXX6MMHMsM02lrXtcVgtIXoEnNnTKuosb45H0M8NM7wUU8F4NKmsEJd38SNWBuFJl+T" +
            "ePpFzrGOzNLZ+FE0SRohkb5rQZGK7M3aj1Xs9cs/ppyyakpqM9kniAoNyts8d2nl1jeKzaf3dlG/9OQ2l91ZW5BzsrwFJYeUK5pZ" +
            "OiQX331NqbvbZW08OYXhjZTbHAtKSMqrWPiO29frZ30MZObEyWGacmEXGf2rFnnh0hI2beX+ozbrUs9/iq1s41BGD1ZjB3Iy20sL" +
            "LoxMp3jUncR+RXt1bJfeKRX5UeoZxUmdE8Emh6FhOeVJGFktrgc9qNvQaFbfrTGyWsdvyrGp2qLo257erO8i4YajtnWuFHBd5Hgq" +
            "TTlYpnACnBMuvIqi5XyU7x+uW45G3j0+asK3zMiuymGYhjzvyKLI1ruz+2AhnM14tqK6nK7v0u1LWtCBI3Q3XLnd4CD3fM1Dk5ZU" +
            "JXZ+Y659JzLbHrfY9TjmGXnhIGjG/drwvLJZxW3dJZkurimZZhtirg55FYdSUdEee5d6aFaTPzXe0nFjW0CCk0xtl5Y4cRCVvgu1" +
            "wKvlxm8nCuj1McnoXWy5rZCyGn8S3pRP8pIaopBWUzmBSf+n034du17Iuh8zGox0Cg1j4TTm1ukp559cmWTk1fWJtqsX0GD45GFl" +
            "a2nnVIw17T3KmlHx7W1iA5KZAqwRk1VfJnsSgTFGO6O3TGk5TdKSAylyCsktYzRX3mT5mhmJc2WOZV+dh9hqyTkGq8AQuudNzdCW" +
            "k8hzTWQtBQnLeBKLgDxOTXFfl6cVYhg5uQtTur5G4Uql23Xalelk9o0EWtmhxRFRhCGaYpRlI5rLQAFD4EpvE+jkASVATkUFx9c0" +
            "TmxT4DB6K2N0jKqVxaWdGjyHjLtuhUufHHbfie5aa20+TeUU6IO3DlxPg1T7UIJwoiuvlRfpumdoi4WUvtlLihaG9lpwxT18cQTi" +
            "AQrRsvNkVmnf1brdt+4q8HxDc8lPlzDxZZ72lmiN0LKWNEqx3lH0T7PzUVIU0IN7nDazFi8dUxSlTvMztJXQ257iHCfy3cChsByP" +
            "adtqkFVJebEVu3oQi8GyBhqKpMWWGIQF9L4ZkW+wut6UWdVlhaZ3A7kjWnkOeWKy+WNV920rpzwXurQDXcQrU7Nkr1sdqEHqhiIO" +
            "h2y2FbiAZhqhVtRtVmtjMZJnpdGj55imSy6hAn1Jd8k1yvvInWzWBlDljoGnt1UFvT3y0QG8kGkGATlDilu6ohDm0ArDsIFmXgSi" +
            "hZQ7eeSOXP0wtMbSE7Zv6giSKPxp6Z9qCrIs3+KLG48mwbcAAqykrHEyR30yXPTNMqdxBGy5qSecvQrh+aYFFKIGxVtWYSCHTn7Z" +
            "J3dvDjqQnWNRSQwJRW7kgYB5AyxE19qavHxNMZrQO2BC/cDSHUdDeDR0FHAOoqNX2H5ojJgMfaLEpU+zup2ALgccwQHzO4WMep8U" +
            "FPqJPm1YYN30lpGGy0TQLzVjnxXSNGjEjXhBswfV5yZraPwgbQnJaT8CStRyzPpaS7J6VTbaGuSQwmVIRsWgxUHNJA/fSBpXmrQF" +
            "7V/XJe8OZYQ6zVrUXgiDohWd1pJl0TBPRdoAUDT0ggwuI5kcAZRIS5FnTQHVSEslCBwvsMFcAwxZUYKhdpo0ylEAdwqpE5Lmpy0y" +
            "2AGc1ruu7UXQqoB4VpW2ooOemBG4uh0GUMqiwW9RH9NSeEpN1HVcKrpC2ObYUdTS90DOoQzaDCJPx3hP9HlJIWDTjbopJ9oOjmNo" +
            "FtCg08iXtmTJaEJdsMvYtOEZTkRjIQSLbNFbdVqwuIGl1tK0AQvTTzSaFqp5dL7g66hFwHUNZKVNmyeDZoHi4JZ2RItljIBSd6B/" +
            "a9AXBpqbroPytACky7JotIVCzgC/WTcMWNF11zdRuGkZQ92yGCOoZgFEAeKK1r+k1U2+tS0h5izhZ1wIX+iMLJBNTnkGonE78jTA" +
            "pxwdsM++KgEeo1zXdgzgCQMHIERaAlBV6eteGLj1dENPSX71jMytmgHpkrBU2QsAkKjlpJ8BfAjIHFGQS69ocegxVLUqH7Y8fy56" +
            "olECqV/XM0TL9RkUSYkHC/Y1gAKxuqlF68m0WaGTLElLOwufl7SlueTLMGQHUTZaZ+TVJmmhasakbadzTTXNHO0s6GXQi03oVPA1" +
            "7NRQtD5ypx0Pj6fARdKDB1wNDlMPJDlqWL3QFQPPaFlQJ5oOY2Hplu+z1D3F/XkDLA/UoWhnuT5LLeuipQnt+578A32KSzEAXcbl" +
            "PhRVANZjFBhibhPYq6nroPSBegHMJ9/4Qet8pFyEVlLbMpOzYToQ0UC59NR3I/RQsAJodbuQOIf8+0T5F0avYyQNi0TSkNtIzfpp",
            "qKHtgrtIwAZR2A18nJhaBpFRVGu6FiqvbUoyNb7wb2lIml5ld9Q7i/cSpSK0VnGTi2Sf/tk2uKB8YBAbBD8wPxZuMYFWZbjtgE4L" +
            "Ten/UUtth8kwyRY3AzD6lLDZlgGzRH2gNgF7RDuSFqJhQglbyd3DDJBlgjQ3YwvBUQRV+RGGBoDvCVhq8AKwKjvqPhgiNw1QBjRB" +
            "AQ5CHYZ74TkAh0mA/yjRRXWFZmp9zWKnbQfUJpSYPdp3kLgG6etQQ0UIfSC7h8wHM0pBX40iKNyG22B8pC1P9nSAhD2EjbH6uMTU" +
            "tFgDnkdjUOgRNgPGDbsxfdZZM0xC+1v1y3/Lj/+/fwXXMKgEhXXQFHUhm8jKiwWqRFJcxHPVCyvHBR5fNPNShdhXmlPYx+cNXNLN" +
            "hVCQh2VtQEgdlkXZ8SEEDSEAhTYlE6gMGevrOS1rcjv0bQ2OkKtFaAn74GHVoNtU5Fk1kd00DLDJ0FIg0xoq2cbseC4qcslOGPum" +
            "vd66ZEEosAlwGEJe4vJ+rsgre/FyGbqLuxXFOZR5grwJva0ObxnZeT2kpDEI7x69EgqfbmgM0M7pL6/ntmsgvLOM7Oh+SSEHrf2F" +
            "19M2o7D77a2gmXCheeBY8VKcjxVFtqHGypzN8eVCIZgW79aRrTlLtzrmFNVHroTKUXt9fS9opIPdbhMZehBMSYpCG1otE2X/2eEj" +
            "JZdnrnbrUB8oDGxx7xnEvm+1lH9czjnZH4myHKvuLJO2bNdZy+V6La4FjVdNQ95CUMSvrx0tJUOWY7jaPkXpR1nCO2alCLcPq/6I" +
            "qwfbbkoziu/2w+spz3rXKk6NvXp8sC4fldT9UNK/hbtv3vHXJSlNr/1IRbB7jitqovC3XlVb/vr7ff3rcE5EKD7eG2v5tJ+O57I3" +
            "1wvZmkH89M0A3UztOvl7pkUPj9b5QCnWYmNQmO/tvi+z14+PzI6Gj8sU7J8X5fu17u2VO0y2Gz9u+8Ph/SQiPU86Z/e8k+czZaqh" +
            "Q/7J89cbgYK9yjbJZWqLpzuzuOK3ngYF1sVCz87Ht1Q324oWxf7OrbOi0ShypzTNj9dOlWTUapPSYmEs7oI6IUdNPR4s6N151SXP" +
            "08nq0o5int1yuBZNh/xA+mG8iZrDtSoo2s0b0wu2O/2aNL21cuqGerxeju+HoqKEOktpMa729Oiq0xbxkEs/3u7t089L1QijvtCX" +
            "413cXfNORBuzHpx4fb+ofr6TDzbHayptn2b1cm0mZx1QjBosdlvx9iuj8MmsKXJ1o6WRnqvRjELRTBCdD/KXc0dOY8xLiu9XfntO" +
            "O5pFo2uFF6+i4fBegsaqKaiTi1DklIdQsCWhVbSIjfT1PNpQlKROLkK9TksBnTDoeMWR3V9PtUmxeVNUehwZXZ51dugCXGvFq0Cr" +
            "KeF0bTL7Re8vLYoXcxH4Ggq//SWFq1XWWL4+dFWlLwNZ05cp+8TpoB1RekceW3i0uetiDBYWioCMONQoPDZ8yr0o4uoNm/xl3lgL" +
            "X1D8KgJIFY1GSLlcV6IgBcpT1NzA6MtydKLAnGjPLCjzrYoW8U9Pq9uhrpZpQyGmTfmltYhcSrlaQPpkldSGT1F+mksyUfRMGcae" +
            "o1FcD9TWQJ3xPHAUtQhlKC92IBzbZS3DlMu0p/jDGtLKDOghbUHtcGyZU84Bmo+k0ChA0atM+oHnTnnrRh59KhssSmGmPB1QMDQk" +
            "leVTRFeXGgrgZVHrCGnbtAbVi8gTQS82+2JwfdczmmJCTEihpQQRQpe25PQtWVQa+MPHsjMsmCHaDLZNQ1BpUHTtygm66qIqJQKo" +
            "Fiei5B77aqJEhkakIwfnW33Rg1SrK/MOxZOU7RiojkWQT8GU1rbUKYpO8moywLrQCOCkpnY0KZy3ZU+xzIiIDVRYMGc6iEGGQWOw" +
            "VY+QsR86isMNaJvRQrYhvAXlO4tdOrP7N4y8FyM1D3AIybAr8t8UViKKJy8N0L6SN0NgS3GZBucHdfaWMd8CLp4h4jpmBsfRkLzv" +
            "OHbStUn9llJ/YPPoFRpK91r+LqP1dQ7DJohxgwpFZz1XiLBT2gc2IHxo1PBifpNAiXrLSYTEQS4lL9DkJRdG6Q0Ct6aEMiu1a+BO" +
            "UV80x4f2J1f8dVCjAN3KCHS5geaRVYF7BN51QDiLs3Aw0/CXIZJH4Rq/eepYcdrkiIiiHfzHcFkAEMleV/OXgeCnaA018rTjwDo0" +
            "Mgqemo3Bxh0A7iZ0JuOgN5OfUpmiejPGfsZeU4RsI4AE5zTg5xCqw5e52lXqYECQiCMATqd2WeqVTGgvQZZhgsuGQeKUxwBoKhGB" +
            "4hwZ8ZWtjYAxAOTfgHoIr9RVnS09GsOpvozYlWXEcQuhM6idRkQDgwFj0buJu4w7EF4jYEfA+E2MdYA4KqIyjAhfQSB4ZKn1GVOv" +
            "xkuo822UMqPLoyq2hdgvqvIlDyf/Fl9mHDEZro4XJ249wNuDvjk2Po3Thg58LwbmVzJsHX3DBphUIS9ISPBmxd0/h+YmQ1txUdZC" +
            "MxSDzbQEWJUW1HDB9TDO7TL5n/nNUrPw5VHF1S1qUfW5U5x/IorWFUCatfV47U63TiGFVe2aeLyg0sJfngeGty1jcWnPsTQx+orS" +
            "YexLzKfkAUGr+R4HSweMFgyI5zXB44UNieX39cvW7y/bL3xD1R9eM33zEAPvaRuT8FYbJ//5MzWWUfv+fm3McLFxyXqlb3IZW21a" +
            "9nq02+93u/3a6Wln0chWdce10AWFoUNxOlzBMpV8vJ0pqvj27fEudoL94269XXsqWqdwvSjIhonm9OePl8Pp9PH+ca1RHK772+fv" +
            "f9yvQ9dbPTzuNvuVOUG0Eq7mwtppp8Prnz9+HROA2BpBAaQPoZUgiLbPf0CkYLdb+cz/AC7hdzAM13VxPR0psGvbKqPmGx5AAcvN" +
            "HWR/oJEQO5pKFHBVCSYlMqJlcqQvn65ZAa3BcL3brZcsmbRdstgyw4wUJb8CQgJY/Pp2ShtweUB4JowiFjBCwA9la5sl5HWJ1Lpl" +
            "FSeUpyOnYbC2qitnzg4gLlhpXGGzp14lMTORhyqHV9wbgD/TUzGnwzRnGTecMUOBpSrHZ8CxqqGFWjsY7evqpv6mMSZdv3GDfJa8" +
            "uopS4QuWaEYRaYoMAujvGQKk6ndV0f7MrcwoVgavqtr9G3z9s+KXK30/C305S5phrwqLOt14EWbGAKDlGYhjfoIQxxkPhUcr8gMp" +
            "Zxw7C4yRe1Z4qBtXAzfmBjmQv790A43/Liy+kVbcfm4obnnjG7ghuPUbclf+5mr4DRn/h7xR+4oVn5vwj7njjKf4/Y3fOegnG4T2" +
            "BZt+e8oXRgfuwZe3/wXyPz9Gm3kSPpH6f2nL7298Rbd/vk/+Q//4hvnz568MFjPxtlqO8stIzCD7v37hC2r+c9T/OnTib2+Sf5sw" +
            "8a+Q0tpfm/TXKfvrR/9lav+XV/yTz30l1vhba/4rT51pdL7we2h/I+/4x5b+7dn/tYfLf9HXf/m1vwwlt+yfD/0/+co8FX8b0H82" +
            "rvIr9cZ/6xHLv+sL5v+p5z/7X9n5UD/eu8+7fUApaGc2qdFkCbACY7v4/sfz47dvK30s88v/x9mbZbexLFuC7tG3CLQECFL3/uQg" +
            "agj1XTmBnEaNqP5qTkcSSZDoAoi+8yjb5gFK7+Va+VYWz5FEEl2EubXuZnv/+vn29ustM/3Fv/71st//CJvL9ffHz4/D56GWzvOP" +
            "/et29/LyNFww7HVKz4AEtJInCm8rx3RCebuVnx8HChzdbL4MSLv9+Gk2k4Masrw4/T583JXhrRabVbJeRbFrNvnt8Pv9/XTIger4" +
            "+vqv5+2CapemLMB29vlFZZAbvuyeVsuQKpuxBbh1ej4drsVgzzYvIHhJKMLU6RcYhI5ft97wk+WWLn0dUUF5Ox6vl+O9bOt+9OIZ" +
            "fWziUu3QqibPrnlJqSg2Yw0vDH1wcFJerCheZjxjNCLZnYF8F2APwzSQXVFWYVteGKHXiTIO1TZVXSGXpUzQQh8MZSJUEFC1Apwu" +
            "dpDYKdWz1chBosU6piiKIqrAPGleoX/FB6k31XY2GKLrHKMP2GnGZqwf0UMBMpy2rO7Ah8+qAdCQ0Xy5WOBCBKUU6fF8pwDfYgps" +
            "niyW8xmo7ru2BGnNLcuaEeTECabuMZAiOrShMLNFi9w65gHnkJLovsGH53leNZ0ESUmMmShL06mURVGB9AvYD1Sm0i06SHCxmV6W" +
            "DQc9nFLQkmAfHB/T6gFcvheMxdl60h2jO1OGCWIB3qUk2TFaCwpfbRb0kTx7zMmBje15DrKgkOJ4LJgTG5hcSEcQaVtGSWBoG8nI" +
            "KKZOL8YJo4mDJZC9JogShnJ5IOEwlhiwiGC+HEbN75H/XiNk6USF0YDg8TlwT1BOHDQsBkvjTICrGJKH0sPTDEtnGjz2h5MB7MQz" +
            "fBKHdgcD+prxsNUIEkh9kTgxkBsjoGj4Lj3yruf+NTcmJ9KPRx6QE/ZElYoUvWEedaTpnK3gLSmrZqa9mtVSTLmUyzN+gLvBZfAg" +
            "IM99P2ar+bNgCNP8EpNxMeICcxbiNchgpoeAb2B/g1voXOVxgXrOSW8PP+Qr/7sockpBb/W16DvZmaGXrJJX79/Jv4Nne9U7shqy" +
            "9HR+P71np1OTt9UYGvPZ4mmxeFrvt+v5ykhkZR/rr/Pl/fh2PH5ei1J1senYi2C9mW9eN6/rxTI0XaqI0vT6nv06fXwdLpdbyRVj" +
            "EK+Xq93Ty/Z1s52Hvin6uriRs/l8+3g/f17v5zGTA9W4c8yrbelpT9tF5JlG31/qy/XzyETD5HFSqnxH5oNaPD3tXrYgqUHmTG/Y" +
            "FiDfPoCTB3R6VzJYlO1BmCxX26fdMzhANwsyXeAJFndyXl8HTRB2TjMcicMd6DHdHUh/MPbqk8/4z0++Zo/nmv8P+Ayu5zOzu/0G" +
            "HUlWtgMYnJPl0/NuvXl5fd7Qu7gokWtySMeP4+Xr98+PE/h6yaHYQRTEG6oWmDByOUsSwNZTAp+BfeQALpjL5XRr+STVjVaIEHQX" +
            "y+VqGeH8rW2K9HI5fvx+AxcPXVrZ8ulZvFhtwUT6vExAMOaMFZg9UiqHvn7/83ZKr5d72Uk0lMZr+uDd67/2S1AgRzZMrryczufj" +
            "x6+fh/M5TdMcTtQL4zld6PPryxM+HbjQY1+Tq//6/Pp4+ziePj8vRQMr8WbJcr1+eqHQst2uMKRNy1gwy+hB08+hD7UmLx4A22BD" +
            "n73ZUBhKQnZqAA1IP3/9/jodP94/LzmZA6JFFK/2r89Pa1rI7cInXyeHKs+Y4uMLvFufpBl1o0yP55B3z7vdfr9dxYGPQW6qzxgm" +
            "AVAXH+dbjrhgOB6FCxAqPtOlLhm2QI4YlgeJ2eH3b4zhZYApFVY4B2nc8wuYoDZLEEFR5MnT++3MUBQMz543wzBa4Hteb/evr9v1" +
            "Zr1MAgActICtODFhNenwBQAxHUBtqf6Fpu3p06NoNvNkx+XeGY27v39/Xkj0WaUwkh0tQakLZWLGPxcnuFVGOgkGKtDgXO8lejot" +
            "f7YCqfPm5cd+A8YqxgWtAD5xvnz+/vV2OGH4HusZJOvterF6/vHjmQpVH2dqA4kJLJDHt59vh8/TPefRezvCKP/mGWTha0DLYPYf" +
            "JnG9oDDF/O41vVdoMnDDZLHe7cEDugHvCSJe1xT3C1Nd0YeD7LDsJRC2Y1JQqOgTSFKg9WiXvZ95NZkA9ZLhJJWi9/xpt4U+/Xih" +
            "j/dNihCUYlw+j+n1+PHzn49zekcbzygdKqZXa+Y3f14lEWvTZJ7iiUIG2isE5nb7vlFirCleWf8XAxzqAzmTMc4YvlD+rzNeDdgG" +
            "zkM1Dn+niopxCr9P58RfyF5Cw8zxJ9AHmNOv+Vf4WRd9DKBpaEhYOaE2YT6dy8tBnzAOGm4QP6o/aB36vaSGvkO1yZA6f9L97ypG" +
            "6QD8HyDldE03PTBqzD6g8nJxjH5kdGnoD2aAuAkX76+qgj7eMh9VLr2QL0T/aPyp+/g2zW/x8gvx0cNUizEGHM7k0aojWVDSmlAS" +
            "gTfrMlYQY4phI9lm5m7ICLyP9yJvyVFSYPQZl8fBLoXqyaayewYexOKeMb8zeXucocVkqvRmouNJfmnFM5/y290s3ixDxxGmh3N0" +
            "SkYdcyTP+f7+/uufvCvk03L+8q9lNLNEx8KU2FWjcNY0JVrPNVrB2GFvGQhJ5OiUAnAudjEcixHVoAUaVNPg5QYgH++yMHLo0D+g" +
            "4qShFUFOQKQAb2V4Tr0DyGiTrIrozdary3DUtO44wec9TaH3Kyy0FKJfxeZjaV0d8z/844QsyHXctN+DtgFcDP1HeRbUbew1uKVO" +
            "6Rg8Tyu0RlW02HKEIf9jEfmfav/vdX8UWpJf+dfLcAnQtBEX0FPCNHJnwx+hSPF9is5YqVqKVCwZaHEC2ilfzfS+j0+aICEGvhcY" +
            "FKBzH9/oLST11xYFg+aaWjzTTtJ07eOEzTr+B2RI8fAk1v87dsqLrDqvlBTuem0W5WgHbpdegc3cng83sfzXi5tfbuPiORFl1hqO" +
            "uL/9cxqjSNzPmbH592uCbkA7njktJQmUyzdZ3ko/iURvLZ5fd+FQoZ9/KG73vJdSUQHmjoMRzo3K//Hst7ly1O1ed+RSlR/4ruHF" +
            "3tiKeD03m7Km6gj6QjUPaY+CknuiZlhi0aYU8lqAJFQUzCkfhXA6zjApg6hroBkPFCeg1oA8JUOFdguFsUwKnr0E8DbOFSjpBRcZ" +
            "2k4ASssIioNAAs+770FICwSoed5zk/QeHsM/YM6FET6MCRyW/kMXjcEA3AxVCJXsRtKKlh+npzF8G06gqmZAxxDpKE4cyD5g2iPv" +
            "lCts4CNPl66N5iAcHvXKwJwN+CItQ0nMkINyi/0Lt5rgNhjYFl71W2cBac0wtaQ/+PWI+8UxjzEqBk4HK8GAPJDBM4HJL7G/CUhx" +
            "9sA4UMNRDFW0JlAtqYqF8IWGCbYNStcZDQ7+UGpnR96P/tZg7JidsyyJWQ6N7o0TBO1R6aFRRxps7UMl9V4GqCg0wjcruWlMEeSx" +
            "BQflH83pcAr9ZarXYJsaqlZOr8PhC2hZ0J7HH83w7tP2MZuu5p0W/KCu/b6xUNU3uiyMfmTAXO14+O054kySp2ptQnQVfCXoGjWY" +
            "1o6xowU/c+QmpVFDnDKGuv4A3D6DBI9/QewC5N8av9EyQdVgmOMDkJiXRRqTWzEkQ4vjU+Q4XaScUHoZ8V2/s5y2kL+RjnlVHheI" +
            "x4ZO2NY46IkivnR+EUM3o3ATDyRuHZCn25EPNkF9XWJCTOWPM/5zw9CUp/D9/8HR+dvfjv/F1uD+v5HGb/fz/Xoltz+seTguA/dp" +
            "2WV5I6hcCm11HvLb/f3nsT3c+jYr7r8/3ms36wen+Hz7+n04pqnqbuc2zd9+Hz8PWRUJOytDETqtCEynKsOtLWwhF8nsNRKU585N" +
            "dxFEy93abAX6zTeJP18kydJ0VlSszReL1frH03K9/7F7AgU1uLeZw3Wzxl7YigqFWTwL4yChItiNzHFs6uxOed7ljjh/uXx9AR3u" +
            "9+/fzPPNX+9v7xp6Df8dKL3/Op+/3kDG/fvjfDpn2flKdc7l1g7l+Vr2qsnuIPGuQE4wGt5iFS7ATYryh76ortrSn5ftfvp6fnyB" +
            "BX5L/62W68UiXmxWz7tVHC2jeQgSvkVkCWco8lsvuxt94PnX7XYrhuPbe5XV9wxUnunt63q93U/nS35EAUJl5Tvug//7DaJbkj6l" +
            "xwfwQn+dwSV0z2pKfEStQAwpKT/yosgCItFqtV6tl5SQ/wAr626x2i/Xr9un5+XqFdTT2/3mdb96fZptlrPNPDBDbzmnf1fbZLl8" +
            "3iT713kyhwKstqFcbhdeuPVJn2IqqWopyxyAP9lQnq63S3p5e7/+fHs7fkHMvw+fH3Qn9B3VRmDWPX4eT4c3Kmp+vZ9uRZaDNSYv" +
            "b111vOI0r6qq00WooutEOBSK55hGNwJ+WSSfqS60F+tkudmsV090wYsoDjf755dVuN0+v+yD5Xa12L3MF5vdbGZtX1fhbP68dORu" +
            "H3hBsKecLly5ivSPXGTvO8IyybcO5dB7Ku9uRa+uVEg02fF+PDVf/9wv7+X585idPqikS69fh+Lyef799vVB93SluvWUHo6kYuec" +
            "LvvrfM++ft9u1+5+SUVb2wp8BeTax7qSlhO4UTQPksXiZfv0ShXR0y6av1BdFCxX85e17y1/PM+dp93TYr75sV84lMv6c+GEz3Mq" +
            "nPb7tQWsm5m3TBxPLpfefB2Q51kuLdU7o1nJmaLyxRxLZaqivpT1Lb3X2SlLj5f6/nW+kphJ5amIf3ujNICKrqI+3y5lSpXv8fPj" +
            "cr283Yvi8vNyz/LTx+Ha0msvWVk09S1rA7IBYZY4GOxazx5Gf4aB08CV0l+ul4vNYrPeb55Wi9fd5vl5Fs7/tdpvVvvn9WbuJbv9" +
            "PNqsn+dU3QX27Ok5oBudL1eR5a1fnhM3Wq59J14+RVZPK6xaqqPbUY5FJcOalr+/5OU1/byRUhX35nY53s/Xt8Pl85Nq4tv9TnXh" +
            "R1a8HdKuOl8Pp/MnFcBZdvjn2lJtSwZ9Eqq5vF3ULa8w/iKG9Eg1ZCOq1vMpelJGHwkzwOZ5sF6Y8cpLVrsfibVaJ+RVZovk+SmZ" +
            "7f61Xq/mZDXPP7bhbrWIw3i3TEAGPfPiZBNT0bALRbT0KJtB04Tn+5RXBW0lAqs41V1RfTVpUYicLqI43sArWN5QyqNYPR7fP859" +
            "8XUuCzKXY1Xcyq5JP+mGx/azxyRCQQ81x7RSFYhjTFsadWY7TduXctZUTuwHgW0ElB8E7ujbTmjGsRsGizh5+rFf+5tlbC6iaLZK" +
            "giX5LGe+W8f+cvVMBXFs+0kcW/RXEvtPc9tHj72tHI+iVz83xNxKvHpw0BJP2eGYVmP79X4iL/VFxfXpfMjT3x+n0/n4frx/ndqq" +
            "ul26wauLQhrNaJs5XZu6pHnVtddjn2e3uiOv2lfnokzL6y2/jCItSsoeGgEWxaFUtPK1vXCFBfpXP7Ji350Fy3m4mM03ceJHYezN" +
            "t/FiFq+WVhgvlm6wmy+CZD7zrdnrdhEH893SHi3HnQcUy8MQrdOOMjHGYYIFqHOoHDONHnOZ0ijBlFTVbdWSt/q6ZDVd16kv0iwn" +
            "cRfXz7rL00s1qKJoyqa+1/m1vnfpTdR52iBJbsuU/s8ycMAaRlO2lPV2lCJTBtqNVkAL5XszN5DCN9DBYY2mtfJA57hc+rMFOdan" +
            "xSKJ3GC5f9mttq5HsSGKZ6tFmAR0+cYsGNx5aNv6bF5aKPNbysIcVZFLaLpcyTwr6LPLtjifblVzpwK2zMqqLshgi6JsUkray9Pp" +
            "lhfNx1dxr89F1vTHvG6b++XSGGM1drYjGnAwdRQtBjnUSrS0FJZqO0olUcuC85277E03mXu2+7qJHM8LZ6ZPOhObM1KdcE7+KN4k" +
            "UeQFc8NfJYnpPi/oaaR5crTnkWVRWU1plecP97IoUNhSvSFyHFRUeZG1XY497K5GswKGfqhAGcDxheZrylQGjBk3lLErtF+hk67O" +
            "a/pWNEN1K2s53i89zj0aegvDAIuSgZEbY+ZVAmOffDRC9YzrBxKDOF7oCsz7eMs4iXxfYn9+RBMNcjDO2+qOZIAeeEpHHaoXKs6u" +
            "6IdKerbqKOGyB1PUg0uJUC0sUZMa560QJSm7VIY0VYt2sLZsis4FRZJwwaZU1JrEDSxOgXR9KjL8wG7NJBqadnRs6ZjS43re7oVn" +
            "0RsPcjRc0ZMKUDli+J6wbdm3fU/X1pYMxUa1RUAX21uuw4lxRx6j47MvIfuuzmqlKLhmXZmSaIXZ1z7pf1ao+lYWedsPZAsNeKVR" +
            "Udct5q8wviZtbmw3R1MGThhbVhC6Uezbyk1cW1A+SAWkrC00UxljEGDiyfWoMrWAQEBZbGB2mGAi6ZkYk/dJ9KZvU0ISODVOMoyO" +
            "bhi9hYUa6iwlVciKFnxZ7fU6mKrKMct1q/ueapeyzGlxb/dLTjVdd++pqMLsXncTdltXYAnrRACwP0sOkmJ5T6IfWovCumV7mOU3" +
            "x/k29EEcaYa+M3ONeIFOQopFkWUawSr0yPORJrv+InaYoEjJCNMMjoNkmYovx+U8OxwrYzCHoqAy0uCjIyMUtwETW01N5UGTX/Im" +
            "O+WC7inLyRfUTY5xhLJKScnV9Uj+ri+ut4Iqj0qOFblMBUASkEXV9dCQTqGFEZi/ARU2XkSLPl94JGU3pLBiJU4f0OWDwzMiJ0fX" +
            "KP3ADQTXgQaZpT26s1nI1cbYS64lDBBxS8MCq5KJwfaubITjdrnh0IqQZ5cK7ouqxbroqLIoCzFkZV2opipJg+haRUWpmRj7Gym4" +
            "qAZ8jyYfnklBdSvo9zWok4D4lBvgeu8NOJaKG+TIBMmODGeUVkeOK4p8KqLJ3MilGThJrQfLJpsSbmRJBhO0rLE3PbI/qpIkCYQK" +
            "U480X4CbT+Lg1jDs1vBMHJaSd3ADyp8DUbYY4aFikMp+ydiPivxZW3RGmRX1OFRZ2VZDWWR9a7YY78uqppdjQ8pfYcRyLNpx9LwB" +
            "jaaUa0rsHsC2x64lUfGYCpV/pKTWcC0aSfqnbMkNb1g2BkmVjRE6PTASyOXIegyA0+DMjL5SlhcGvm2HUpAcyFiGtscPlhhdWn16" +
            "I0HL0YPrWyjLd0zXHcu8QSXquGbdkgPsbmRLhgoCX1kU6+kKSC3HEi6qrATdRW8HVBrSBYqhAo65YFjQe+/KoRp7YXTYnZBdPhpK" +
            "s85Zsm1BW9qNvG2HM0/0t5InqDry/MzGR3VqozyoCMyJbkO0AJlqZNVFC3AiBrRy5Hx8i5TAtmzKQDCMRyrhyGbA+NJYIh8dhWN3" +
            "XVUNHTO704L1DVlXdRc+qOlcUKaSA8PARyg68n8ApKDYSzZGSXPfGw6FWxG4A+VGtSLLIX3p6HNnlCq6FLOw4dEzvmrTeJbRoZPY" +
            "GQbbqlMMWtVox8VwMPge+140BS0aKawi70Vpf2NzmzG5pz5v63JUJBI7YsalgZwPhQVJXhfjuiE5v8gh1+a73LsL72aN4OHyYp+s" +
            "QIQGGpFtiyI/+u9MNCmEgW35M3ekhbXG1vTnEb3atgb86fuRsrmm7+vGNKncw+xacR+4Q1oNtjuSuVL0qeqyAGUnec2hosxC5C2V" +
            "o5QSknepRzT/ViW6aTuKltLBLjSQP8hIMXjEg4xSAcMamwW4YuEGNpknLY8ZLPyAQiPVVYExkkfHIbJhOOT1SWMdBBwPLBxyGEY7" +
            "8EzI2PZsGCho1LDbJTCG1ZI5aMZDAXUhA6FEA8j8bd91TVHWFTKVoUUfYH1Pi6Yvyem33b2owArAqK2iBHKgAEEa1rIsB+zDkd/1" +
            "Ka54MxtILlQjYBqTnMIoLA9dkaZL9oLJVLJ+DHvZZL4uQ88bZrKkZSSP4pkO+RFJzgI8OBTzBRhaHXQiGw447LCpNaD/gsI6KRF5" +
            "a4hWNSTmIq+ajGy+K7K67UEhWpFHoRUDMHfRqJEUqdOd0GgMF7wLL/qxLUGz2cEVYw8Uk50Yy2JgFJTlGMoD8xhFKPBtGo5nO+jX" +
            "cDHQakceaMqNQYBDU3AOQ3ls4pI2YbrUIIXiYUnyitIchclTZwZlMZQpSDcy6mKUPHE24LxOkfRxmlB3GIamfKS9k4e/F2VH2U1f" +
            "kI/Le1u2VKNiY1fVJdpmy5oSX7RTDBWlaz3SsaHHHpW0JTsNw4KNAN8kDDEr5rrkysNAkrthBjWnVxSZGgVYYMdfRLRstklKjVsn" +
            "C6fq0QrprkkgDnkF0klQvXjcQonjCczXoqsUu4x6z7ao+qrsyXFTHK0otely+qbNyu5e9U1+q3oFQ2DQrTwvNecas/UZI/Lasa6V" +
            "gcVpBsONbYY5tsgRore6FcxDyFv5ipIZszNsClUk/8D1sR8NPFHLDy0BNBfeCcYmEJbOxeSti/lH3JQ/dDimwq6xAWdMn61boKmm" +
            "BfskQJWrEQMfJYg+KzSsAO6IahHSpa7oabGKBsiRwvFIyck4pCZLYroqvlzsubLekqlzR43QyFCuLbnbx0TWgh1byQRJI57cK8s2" +
            "yYuRwlkOvDaOiCjnsKEmkrJNY2LX6wfWYf1RFgMRIvp1PKVP/9cM/tuT1tElWqpgnCJK0kfyMThrQnDBBOowUgTHMc0oA5E3I/jR" +
            "x7LhXeWR/DMslYc0BgoWONuRYCC1fYOMA9ykgvGQ6BM6DIxiv5LSghEZEnlOA6dcBmayydENyIwFfK2BIG1xskAWRguHSUQKNEwi" +
            "atkjup8Fj5eA666pyXC5exvnviSNgcKjSeGtJ8/ZtPR7wZ1FEKJtkxUoTPnQE5nzd4SnNSQPPIzIsUzQIEoDS21hpgJ9UTx8wRPF" +
            "or21dK/VgCKeBAfa1ml7FidoHQY/KJEwbN8m8TgmcK1big68vUsfahm0eAazkOL0DpMJA45qWnxYM+Asgy7LpHDfgfKZfm3qsz4B" +
            "zl9h6iNUxSUVJNcUo4szH3q8GTEZgyObDgceI5r+ybeTYdrcOC3VYyPddCKbjw8w/8zkn4IyIpO00cBuP+9EY4KI+U9hcSOmBkjb" +
            "0OWkG7jlCKsYsCdG5Uc/arJZDX1Ud5CZyWfMlAqCs7SXYG0in6RHdfjMfGQWBHpHXCISIRzxcW84LNCBLycxkqVipBvHqsgtBNOf" +
            "9XzQ0TcAXe0MPZKBkxnVwlFQNkiibhp0wTHkw8CnCn1NWXLHS08yrFsD6RN59VZJvXqaf7Kr72S3I2C+MaOONx56HE8oiue9wWfW" +
            "jg/mTRvsG5jcwJEDNvOD2EFIchxJKRgpKzIDHHAMGMtWPHbxYH6DL2NnxsdVDo8lA+PNtLT0R8z4y57HasipkMip3JIDuXI+qWdW" +
            "SObH1cdMfI5AL+HBatN0mIXUAnkygAkoslimpn8EgojOSjCqxMcOOIIy+BRFn2/zxeol0icXMA+Pj4p4ZKUFBDi5t5J5eymjA1Nv" +
            "gUDVNb1BajOCcB3n/p2aTkYMHAkBwU7zL3NS6mjoe6y8YerhGlfqsQP8zgRMG5jnmCbTMD0qoPX5EeapeNxMdLUASTsO6HA/U1cG" +
            "JWNcCNP19i2MCweHlA4jG6AkEmeIOAKndNNQDIwG7IJhOl6h15nOWDW8EFQBtsAzUJhEx6Eo8pm+Ea4A2r8+kqEYZIEKl4pnxBdy" +
            "VphtoivHFL9H2YnlgTAXyZYEeStujWd1FH0ELlxhiJ5cJzk2ySducDwG8yToZhEw+bIZ8RgM0/2Nf0YH/nf7n/8+QNJnQ9H/OXov" +
            "+2C+N3LTra9AFcwpJvlD6ztjuJxvl+RR0vTylRWnS21ErjJBxuKMALBqRF0BfaYppQtKd9tLfrwE4SqwrPrwdvg8vJ3JbYSe6u0l" +
            "gNUo4wmMJr0PaH0teoSN2cKxw9kiGEanTVtjzC9pek6Ltq/65fNs+RRSkqTaGu5lyPvxdifhOUNaVLUbm/7W78Mnl2JPO2I+kbyJ" +
            "qaiMBccUVVHtECwD23fcZOYECWX7+TWjVJYSGGkb2FyhG/UYC5/K3ha02zgUVPR2HfbIqaw3WYGpdkFa6oSW9ExSqrpHOkLljTJ9" +
            "dMFRuEWOr50rRhBH5NNUIGIrBgAQUFMcKcPh40i1rYrLqRgwnEk1vb9axPOl1ynX8ROT6r7OQVN1n/78TM9qtzLs0PPmC0PQk4z7" +
            "2+36ltdvF1Fl7bjYBbN/bRxB4f6eg+qCXEpe0kWEc1+1ZhIrRsHp/vndnH/l1TETTrKgPNwL4ghbZVQoya6sgHc3jEEsh+D5eemP" +
            "ilI808k/T19fBdyKYzXl2OXKjbcJZQKWQfUc5WZ17xhlN6TZSJ9h246HCUoK/ybOxKPEwjG045N9NPema6TM864okeAY8WoxnweW" +
            "YoAg8tCUDLb58e7PbTCeV5nx/LxeGPfPY1P+/H29ihkVlP0ANKXe2M4NbNV0IjIosgRxfexEHz7v6Moju++Kt5+Ht4/r1z152by8" +
            "+FYcWd318+c/udncFDkT05nvNqEZ7WLS3+LemJ7jjF+HoT+L1yXFEDVPylTaxflyrSgNohg5iMXaMqnqsIoqIkUl59dRdBj92czM" +
            "r2j2NC0/EEWWp10Ukc2EiUvJwPnt85P03wrMe+FE85eX3XMwulZxu32dVSBLYxmT7nm+Kq8f124wjeN729WyOspZ28XWEIfKXdjG" +
            "LDHIVxWfn4efb6e0NcPd3jdXPzbz1YoScvV1Ud312sjh9HnLen+W+ML18lxWl/J2k9F8FQMqR9IVV13gUbRp7j1AkYy6UcmT4z0H" +
            "MlaHyvZCP9xuVtH9J7mA3ijSxqViTYyUQLuuG5lpFVhZJgOT6qNBRsug/Di1YrwfyaLsGb3YbEkxRm6YolDm2EVuDKfCmyfeIEKr" +
            "aP0ooFy8O1+a7GbRW7efb43TnKvmlIIt3Z7N4ud9lCwtM7K74p7nl3tHGQTZoEOF4BxAD+0JcKf3y/uwfcap4Sr0mrev+/netSL0" +
            "ZfTjyR6r4zFN6/Z0uGbGwncS3wyT1cau+/ZWDG12TS9pqzp3R5Jtu/kuoGzoaRsaY3VPDx/Hw3uaX7rN62Y9n788R1S9OEM5qlr0" +
            "5ztZ9Xj+OKYVpcaRDzAr01+4tEStGEpkbWMbJs0pK47v57IaZj92i9XcNfpetnclqw6QMdfbUF9vjTHbPK8C38rPVPp0Y1/0lBH7" +
            "AekNDiJMhwopsozG9EfKnal2dOX97m1CbLoXFAVsisfdNSWfa4QB3I+wh+s5zXBKoQYqsA1yzyZ2qSyyRkrDexFZhQp8WoEoCUx0" +
            "uDaiv98yUANRQn8vlRO6litOZ3u9XsdkXE1akbFWd7p14anBI/8yWLI1nNbahqbb3vuWZCqTeWQLzxu9mEJmXuQfZ3oV1Gb5uqQM" +
            "SUmwFXa3HG1rCp3K985yRnOdkPmq2zgLRmANAP5WKukEs4iRuroOtUpPAef2++2Uk5tdLGfJcr5emlSpUIlQnL4On5db1ggnfnoK" +
            "TS9y5FhWjpVXQAAa88YEkKZpzQLSyKJtbmmadVVJ+UWyXLw++1QoUwFCKZ4Y7nnX3O8iodLWoTUhfTPboqnpfikTsQLHwG44XRv2" +
            "j9vW8H2TIljHkE+iKCQV64HRjsC77UajM7Yvy0BKu7uXxT27XuuqodQ19igL6gBxED8t3dmcRP5+qk5fVdONVet4AHlbBjwmYTgz" +
            "7Cqa9G4ANpXd6ZTfUiA3uaYywBlkxpuY6qHRak73hlw1FX4y8CgHx3Yjd1KZFqfo0gjnnhv7KAwKihZ9ds5RHjddsFqAoZICE5ef" +
            "gmptEK91dWXaZR/77tInO28Z38xoqRovzVBa8yRehm4SdIpqt6Ets4p8z+kGsCY5SySFesOOF4vIAV6qWZHW0zU0rW1Qqq6ooOdJ" +
            "nue1KRxsSg45hcAip4rBcgYl9YjkSB/iIaMHbBul20NxryHZSol6sFVrx4FDiz0guezL/JrSIlFyaPjxck6R2A7QlAdeILRBlZd7" +
            "2WJGYRbaABKiz/BDiRlnhGHe2bfHkoq5cG7XKnBwvEVF2VhnWSsRU5t+KAfPsaMAG5sYrOmKvKaS0zVGWlPSe+wT2BhHxyS3Y+v9" +
            "evJ/pmuSKTb5vQYMozCopKNSEAhPMp47KLMNulzXZdbssczBQ4QNhUGnZp6gwsb0fBLkoLgxCXUqVc2qLxpsB9XpvW2qAVxrwAbC" +
            "5DlVQkCNGlAg1tl9EOSIKTElrXYcVzL0k6qQ2w6VMHrh8jYg1wTIM9tK2X7g2p6DLKIuasp/KBd1gIFumq7RKXRPdTWJRJIJoONt" +
            "oIxJF9ZTt9SAbQTDRV2L8hpYTKTG0ug69K6iK8/EKVXVU4JLFbLB0ASSC/0BeRHrIqOgqdF1QAfBBSgJl1INjC6TWsmaEjsMX6GD" +
            "F9kaJVMVGZmev9egVsiwqB7mkpfbvFDVTG1u2Ofve1M0ZKtkzOQ+XVtwWy2V29wzxm2keA3SOxvnMiM6MTUqBW+p8PYCqSjOlqia" +
            "odIGRyBkkL7BA/2WYyvkdm3J6GAUASgJpHoAhyg8H0RXNzQDE3tbDu6Xlxfv0+V1C2Q3ydtP3CnGmzokI6A3U9EA8x2qdqQFITF1" +
            "A+8oYYLKQGlhGTiCQonVNV3bcjsi2CIZZEOyemHjFeugGMCaK0OelOJ+Mt3vx+29jIpg8r4qT3iNmuRet6Yb8j83pIl/n2C2VOoI" +
            "cpi73SqMjCebArW5fK72mx2ldr9Ua12Hy16+U5C+Voe6pwzTHb++8sIemneRtF8Lpzg8WePe9BaLldUG819D2y7rD7n/PH5+rH59" +
            "3d/EV/j1pqKNaDYbmZav+9Te7df7VfD8FJx3q+1m/RSV6/3n7TnZ2+vn490eisVMXZqSqj+jemuq38Ko3ylzu94ut+spTUtsCRae" +
            "19m3Uzuq+wEx/Hq5/T68ff2q1eHj/aKat8PH4T4WKqTYaYmnujO3yX2+U/Z+72136+Vm/zQPdhRb9s97aaxtb7mdq/ZpVdzkD1Gr" +
            "dfzktmVuq2AvThXIOhorO9xnz/n55tj526kRSf5Wle9fgy/vXw6aR9tcOFWTdSIn5TLT37b66Owq/Tqb7vDx23cb89KEoilzSgfG" +
            "8uLu2tvnlwhDkZ8+033zc75e1W+t85zUqvK3GyGSfYIJmih0Xrf7MKKMdP9kvOwp1wmd5+1OzBfuZmn5L89hbrzM7dze+b1hNnZ/" +
            "sJ5EWsb96VPINLv9Ls7in8NteEu7j+NVGJ/HD3k4ppZ4P36kon/D8h4u1vD7MMrs9wV+LT/n53N8/siDTXU4mL4Q11rcA7Nv3WGI" +
            "RW4vXk1bPu39xNruXmL/dbvbb592m/ULraGxW6wTsbO99UYYKztYPBsL88d8cDbC3O+i0tvPO7n03TYbW0vcjwfj/fNTHb4+Pr9O" +
            "xvXr63yoD8fTZ/N2/Oje+ut715/Hull+/rI28tfxGATX3znFpL4Vqai7xjLJyeLIMDZwmBBau2df2dtt7HX+j4Xh/HiJmsXm5Xn7" +
            "Eq/3u91mcDfPL4ntvuzsVxElq9ihYmHluKToxetaoVN9Lq3WDkUUmUl79Xer068m8MT1chX219sxvP2q396P9eH35xmkvW+HovyJ" +
            "7sb0/e3a/Tx8vF3Kr8+3rj4c3otQpO+n0lNFGVJFlPaCUql5UPUv4uobl8UPv/MoJFXb2Kc179TeXW2fTRLTOty9zKLX13j74mxf" +
            "nl+o9n998azNy/5l8TyP934rohX9RaGp6KRML756y36Jw8dNVp+HX+3Pt/R4GNXXx0/MzNbv5/RyO380PRXbdVab97y+q/j0llIC" +
            "O/v4sOLP61GY9y57o8ysGOTMvR5IQzw/FpTjWeXwHCfhWMavy9Uo58/bPrFoua3567DcRqP3vLLizTpZrePlMvK2i9km+IFeLmtm" +
            "7JeuE7bZ02t6aF7Mj2E22n37ccqqQydOv7+G8XfX3c4/0/6m2n/u6KB7O52r+/Hzsz02n+khVer9cO/u70ZJhV/TNxeK9wPlAp+1" +
            "yqzw9iE9o0qt0bIVVf39yjdmXhDOxPZpvgAeuuW8LuO1+bxfb1xrvn+ebwM32aycYUsFZLyfmY7/tLLt2XO0DYAYZq79KDe9cYVi" +
            "pilyeygp7b6+3cxsyH61VAmd0vzjrUA3bnl5z4vseMrG4nD4uF7veXF+p1if/6zG+rMY80JWWV8JG/lzC/yqjQj7WSQox5m11nIl" +
            "nbknly+eiCM0Hkqym9XeMjceJTH7yAv3iRfPPNOK9ptGzl6ajPKc8Fa3d9lWrZ+Te7lQ8p+Lxuhvg5XKWVOaFpWddn1xrOvViML6" +
            "kAZGXWbvAdWZjkflSy7Hbu70pffqqzoQpRn18diIvLSzmpIp83rKy1v/+dEJSp9uaa7qQ5ZXfnn8as1K1TGtgJo3dez3n/brdkFF" +
            "cbxbLMl+lqud3O2TpzlljWK+3W77190SUk12m40R7ha+v3FIodo5xepQiPpiyvfPqs66j+vx/XeevX/efn0dPk7lx9vtkJ4p8Hxk" +
            "HSWuRV6IpjCiOhNO5wWUyviBUlQa2YEtwmAe2yJaJK6RrES/2wNcOoitcGe4CYUKw4soQQiDqm29vB7LczPW96q8dPfq3mTnsvPS" +
            "g6EoI2lqSxrXXITCGhZW70pjtiLHtwib3qQa4Oyv/coMKZQGwgwkJTBUAZL4kqW9Cjp3SS8zpOeHlGh0uYpl3VItVr7XVJr9c66b" +
            "46+6PJyLS3U+5+lHbVS3psnGujXT2h0tqiA8YwyXib3x/YCK71dXyCRZ+SFV8+GKcmzTTn4MwyJJPBnbXThbR3Ol1pSKzVcqCvNL" +
            "MhdVbnadY15aV96Mtugp3IqhKipTtSVVaeLalGN/v5YW+raKO1W9oSqkNVx7w1aePdD71GfKWsmllNhpDigBpxzIDJ0mHisnEqPr" +
            "9ZTNDZbb+HEhxNxMAZ0vZS9iG/Wv8F3ZLe2xq1eOcoUZqtLdWLlhC8uXhW+NVSUts2luo7hSbtvdz71ITy0pc29wrWNSzkMV2wA6" +
            "K2kPAod9SZ9FM2n3hQhtNy5VHLrB6AWmnAedWblrx7facQ4OjqC0l1SeSIzUjkXvjPdCQdBFmzbFNS+L47VQaV5ccJzZDcXF4D2v" +
            "tnK9gPJbOxaWZYYL2cX7J/rsmG7AVolLqVPsJzgSjk1vForBNv2oEwkAnRoSUMCtG3Q7Y9gAxFg2JNS2HIZ67M3schNuUZRfGaW2" +
            "97ypRJvRrYuupRS9pjLRcLre9ZCt2ltvGONdbEtyXCvymjNL+HHkRaPylzgcGkkzG2n22DLNb91Y5+dLll+vw1DdiqZqRUPZf3+3" +
            "SIK5FSN1lh4lu75f125sVK7fZ6ZPZSoVDgJIEF0cBtFsHyuqZoOl7cyT2XY5NGHkyWqIjOyzHpqM/FfV3D+a8XK/3YpSVdn5rqqy" +
            "7NumODaiECW4bIWostp2qfTrB8sxS3LH5eDIduj8hS86LwzN+cxc7H3fsheryHGTdeTN5minsqm2iiStrtUOlNoWgrLmvutLMvmO" +
            "HLHs773TCXQVegZYl4eGivsGEGg5JeBgkvHNmuqhXhhZ396pzhFj2jcFlqJMYQhVgQMkX53bAMC7ZhCarthEpOFrs6c6KgRvbzjn" +
            "k+lISROjQeCd7qmCqKl4Lhv6VJyh1RUOb6seu9FyNDvb5gTdwdSb5DYkoEdDhaXAMT7/PdJLqTTrSlLbwvCcvoZaNwapKS2oAn64" +
            "6E3pGg0ZCU4OTeGL0Ved6wGZsW6HoTfbPKtFfuvrgirw4oZGzgKk9UZPF2tHVNoEoRXhGNeb+WESWrYAwvbACHwmcPJqm+Juk/cu" +
            "Ji2pKqmLrieVIc+PM0hAWnimGQaU/QDk+zFnNXogzJEgwJBu3wy9xcM/th1I5QQ48saZgtG3BoUXYGI3ONqUAu2htttjfJMPXDA2" +
            "ZNtOfQNTXU/XhCoTjS3RYAaj6QxmbLXATBglD5aiNQLnNzz3bZL8SJOGkq4WuMvXGnArXUVlJt3HALzMvrdkWSjRtiVOQL2OinQq" +
            "5XG6SoWlSlY44l7MTM8Nd0m4WC/j5fNmuwQD/Wxu+8luLhg6r7gPdXa+kIDLt/fL1+fxnl++SgntpkK2GoQqeqpXb/TpDdXnJRUg" +
            "fO43ira3I2GiRX+29MxoFsaz9Wy+9d0ECLnzIPRm69AWgJSkqh1nDZhh83HQhhbTTnUgjr4V4Ggvm/SzKIoOuA3ZjVxXTY/U9Agc" +
            "B0h9Qb0CmssgipjleTGjxCueBclqFs/mM9tOQtMJqIYFxjrFDoqiTVeW2bUYypQ8d50VdXVHn2SF1pvimmVF1xbZuS5z+sQbPa1o" +
            "h9ZwbBkAOGaGKZpovV2ul8v1zFs8zeNZEuLs3fLMXvD4tcm4hsLHfhItoh0CTxrgdU0LJGPyjzl9Kl1IWdyKrFVVmhZdnWY91US4" +
            "oorxLVsqxYsbef9RGdyDglNkx7E9qryxadEz7Bm331g2d+lqnLSuKEnnGmwmDLrDg/c0+tHh0VZA9zg2oJEj14tDh/54nh9R9esJ" +
            "O7DItZNPSGgl0Gxr0WKShNKW/ioqyuk+T9f8crudLue0bCs0vJQ5doKztK5PaQkIhCPlziXZV44OB/r8GoCboAgwmQbbDUkHZo4b",
            "zm1nkUTxfDZPlo43Wz09z735MgqixWI+c+dzG+4EZ+8jcF0BfanI4fe9I3A7piU9Lwqx1emAQdoZS6R+RZZeTrfL+UC6c77eMmYf" +
            "J+mRNCXOS4eBAkdPporNNNUJ0WI8kEwI+yxDU5AldaRuZJdgBZCqw6Skg4iX4MroYufJarNaxHFCqXUS+ADM8BKKE05AymwzJjvo" +
            "ISA9NOUMvBVkjT2GQsHzRLpbk34BkZoklx7z9HgpmgKkY/QMwKyDsLoCIfKJLKxtu6Zn6BTJZONmnGxnThh6ZFWB44e29GNKD2wH" +
            "jEOewFpjCwUQlgapLcZMACtO9aAHoHTPMaTrhvaMrjiY+aQGHjbfSE2ZjIJbAtAwgH46NKFmFelRXtaIIaSSFbBVW7qgFjildC8k" +
            "N/hM8BnUdVdRLkXBkLxNgylX8stlwbO7DQ4m+ewZ+zVojKGkJgjdcObbFBGDIF7E4XJOJhuAqJ1+52F3hzeJ0JiCzGMMZxLHLYYy" +
            "SeRUN7gk/ShxVGfZElRjI5pOU8oGWsryb1XX3O5dTeG5IUnfMApCGny/UuRObyUZ9+10opwacE5j25G3tkBFYKreI6NlhgDP8X03" +
            "jEKyEHeWeFYURbOAklMYkSswajqMslNkUSb3LVKwCNGVSa4mdFRPpkhXgtYFumspuQEPiKyq7tFkhs1J7DtZIJpo0DHWY6OWhNaj" +
            "cUWJnoIl+Ye+6SkXoAu9Arkmp2SqI5tr8oaCedn1JPMK5NITVinpHDDPgcE4jy13tph5DMsYxmuSrg/Y9TBY7BaeE0aBhfZQ17NN" +
            "ywJsvM2tEi5VeV1bV1Qdqx6jGU0N4Ed0XqElAWaD5lONX9ThYhrKe8hsyvxW5JTXUXwq66qpO7hyGxRqtNTgyQB6I+MmoEtLAWq0" +
            "F7o9wUIYCF0Hk9iU8YwjM5UwOJMAtirak4KAclMGnKRULQHoiBfOF7GN7WMsFgM8yGlCF11WDO9KjqMrsqLJU4oc6SUr78C7Kmq6" +
            "SkpJaoWNRIsuTPI4t4GOG1WXt0telhT4qlsGdhVSfmBOWN58EThBMo+jwLaimW2Ru6T1o0uzlQgTH0dA2Fu1gdXpgcuOLi3EsXPA" +
            "zT/AiuzrKr9crimp3zXNKeqQkRV5DkmMTuSRKybPmJB5zxzYCDaWGWcVLGroRBaO0l0wFCxNSr9I1ct7WpbkRar860JvdbncMRnf" +
            "QMbClWrA/r6AyyAFtYM4JiMjPQhcJ55HgT+LPaqs6XotnGQZ6DsDPC6F4E7BgluSBP0pe9Wje8bU90Vm2XO7N/mFllFh0bs3KgZG" +
            "xkux0wpYE0B5uW4QUeDiiWTK9nkvFp0IknIVZIxoorFJGcAiVVNgh/7TAtzzEphpWXYvO92bgzbrvmh7zHnzWtnRckYVIP2ZeZZH" +
            "Bkr+jJTaYQIO0CdaqqWMiXSU70Mj/tKFQUD0ZmVRA0xiVFVDNevIHHmC8bbANkKWzod71sijOcY0vY32JkVODSZBbqTqoW5oTwSS" +
            "1wjmkKrDuIsxNB03rhljWSOfb2vGe0D/GMbx4TjQ3A+1J59sAMsXRw8OyDiopqZkJuRoGMeLReJRSAnIGQFHxGaAU4Pxw7iHDqGl" +
            "bao8p8DbVmSI6e16ud7v9Nctu2d5fgf5wvV0zmqKo00LDGoc14BMhdvvLeaxoDBByUFIzpXKIYwskZKEs3nkU6xJEnx2FPohuW2H" +
            "6iYbXWMT8DGafNDc3lQVEM06OIUGdAxtq/GXR8xRtZqVhYHgFIcZDNDQqnTkb8gjo6oib5bf7kVJAbKlJLTT3JKULZAzDtBSBxAy" +
            "z3fQa4QGQVJbwImQGBkaDq3KYUR/0SvoDkjvIt91XPobh0muwcaEzKhDZ3gF0o9+7BlWFWBy4AIZJjATyPN2y4u8BNwdUCZalMo9" +
            "Y7GS10U7dk4Sv9PlArZWMQnLJFkYrOnCw3oU5JLEp8wRIsPlA8zP96MZrW1MAW8xo+gXh+QyPB/XCigpwwBkucl4x3y8Am5LDUlN" +
            "3ohM4na5ZvfLKc1uZ3IjV8pyrufPw/GWkbGQhyMfBycObqUKELMTmoKNbkQXi+iBnoSEFYT0Ba7XaDaLEIfpf0DaQHABEma2T4Sf" +
            "GmSTGsWbqViY4cSgzBr8JCFj8nBiAI4koN/A1sC6VDUFXdXtlqU34Ezdb4gNbXFNa/Sn0TowIIoxQeYxCDdsqef20qnG4uZHAwMM" +
            "ygKhCNWYmJSiZ1NF5c/hKVFS+R6qVwgYHDQ4XPICfUqM3sHhG/lPMh48wIdxjoxe1oGBs8khoHmKzLqugBzekj5TMGsfKCyYp8Y0" +
            "DIVF8tsFJUUFKSppfA0AagTJlsH0NPcMwBLRQgcOH0ok0LqU0DKTnGMqtebLVUJh2vZgdQaIk2yAfmjciB7CrvOyqUu8Y48uvl5h" +
            "6II8e5nRA6S7BYVYnLj1gCSk/wGnbTLqDLraYZ0MVmKYE/QTfA4lGGRZOficAEmocN7MstUMq4Ix6gHbzZMYLk7nbAeXCdVlCELm" +
            "TUKqYzk+1CnE34haZJIg4zIZRHHCdwJ0JMW7AnaSXlKYOHlz4K5dUqZ7yYqyLIqGtatvAMqPQRkGSlETho0pLR+UbVEczeaUfyeU" +
            "gGPqNppRHJuRIQWYdWEM6Ae2hwLyIA+KKQ01Al6eCnRbwEAknwS4+qYCegwtFoMqfzckIoPgVk6JlgadTox/cHoBPAMHwGuiNJLF" +
            "BB3FkFHDA1NEA0QyWg9+sDS+ErCmgQQFt+QBSJpEyifp3DTJsxujhjrCJ9AigYII8ItoVB7AIKRxo8ld1oy/qfEj0cvccMvnqPG6" +
            "gJTpYruBQSNNxt+aWIEchp/USJNMtMMAnQ/8K6U0axT0uWeg7ZHxtf5CSwJuEe6V0Zh6bktVf0Hm6tsGYo7DWoOPZayxCdVlAvzS" +
            "sGETZHbHeE4sPSw+A3D9BSP2wCXTFzlhHGk4akNDfFnasdoTb5DFUJ7icUcDw3N3+qvXuOIM8Dkw+NIwAYg9ulP/gttl7LIJB43B" +
            "zExjAhjHBzAu+qTtf6Oa4fJ7fmOlgcT+Z2DmCRtNv71p/I0Q/Y0RPeEL/8EU14Cmwzf08zcINCNJjf8RGfovZOvpzXk6Q6ukoT/9" +
            "G1VO/g2G9V8hEWsg41F9Q5D/x6//Pczi/7m997/Gjv7/9zWd8e/+DwZUGil7MIpr468Sf7kevo7p5Xwf1OWf31c01V7ugfP163w5" +
            "fX28v6ViOH5ez1QuCoPKnOPn+eszpQhbZeevj8Ph8JUOdn3IKBb2VC6jhy16Wa9enmZxIFpz9+/dZrtbWEa42T097WJrtn/9seiq" +
            "0V792D1tV08vu91+u93MF1sAtuyfd7v1fEG/3npmGKBnKgjqc0fZg63ZwHzLjueBoZT79LKeLTcxyODiKE48ykqVZaEBw458y+ir" +
            "TjI9hahvp3RM9jgL77IMOwTZFYzUwWLuDPm1HMeuuHy+v70fTllZ3NPjO5BdTufLvbgePr7OpwND1bwB9HSCraFvD4xV8/H29kGC" +
            "On2RJN4P4C34OlPy3mLjpswUekeqSlAk9pebeRQly9VmtwMm4svja0//A7IG/zwz0in+3+12z0+bHUPZ4FE86xnPo29eX+kd1lQt" +
            "BcmCiepny4RiPkZfwSFiOp7d3wExec0qKk7b/Ovj2lFJUWVZ3dTF9Zpdv87pLb9T9nSh550+fr+f77fzJT3RnZEYPvnrcACOKnAy" +
            "8YsD7v8AhEta9Pd3vOrw+U73DsaF/PgFdOU6B50kD0c4oLYzkLSiadl3AwpaAJncrpe0ujsAp+5f9k+bZ9w8fbfd7nbbLf5+3m2e" +
            "np426zVjxG6f6FekOLudZnHY7vZ7iGa5XK3AM0HR16I4HJgdhbh7erullEenQB16P5zvZUkpIlBOAXN6eAOMzCfdBPCzjwdaOfz4" +
            "ARCi98PX59fpdDoePz+PJ1L28+VyBOwlwEfxwIXe9Ki/TmlRVkWOXL/GVF/9yAvJCXvYYTJdlAwzABouNwxBtF5vGMT2mW5/vcXt" +
            "Pj1tseJ4lH67ecIi77YbwMzgsR3QlXb43RODLpFkntb0tXkC5Cnd+nqNvxaUFlBp4ojxG9ZLdAW45pBeUFZ8glpDdb/Ox483INgC" +
            "egk9Cu+swwfS3zf6hxYYdwnYpds9u6fn0yUr7ufPz1OKd8uqpuKModP0EJRDVCjvKCevqIwYpYa5xvgE5ioNRCQPG8C6YKHKbTaf" +
            "z2bzzf71Zbsi+95s6P5ALrJeLZcLWssN3RQzb2zBOPK0WTIJB937E93oYo4XbNbLmJIxN+BEHSyCOtdhbUPoI+mDjyMgwwiZZJA5" +
            "jGiVMC56R/5NBcstq2pSFCoTrmew5vEZ2j0FyiwtP1kxazvpOf0FHpLzCUi+JI80zai0REdqSV+UAVPtcwVS8TS5wBh8zD2BATpM" +
            "UXphHJN1hjp1i2O6C0DwJjNkwAklcLGuZyEhTzfBIUexGW8buYmGHpMagM8guw6oDvZ8bHFBxSgZXNAbzRdLSI/8K0loToVMPAdY" +
            "ExSQqkDHCybeUAa+Zt7UoQGBqE4G0BFalC1nO0woRIUrJa1U15Gw8gL3CtCWuqByho8br9f0fr+lQPY6k76QmXyxoeBHuD/SIwjs" +
            "DNxcViioIpBdcrwRchBGzWMcPpwQoPQBVyK2trA7kyTAHKNbAM4t6QTdCCnMarlY0M9Q+xWAtBb0HNxjQnLFixb0OzyM5+M3CT19" +
            "MUdcSCBlKjApbcYJBm8BBsAlQXaPktnVGJwTVjvDlzYYnUNhDupcdORR3YHiEq4FagL/cfz8mEyJfMeHhjWDxzzArLTv/GJ3QZKh" +
            "EhV2dIJ8jmdw2tCbYSeuApB8/81+YToQBHJUH1eJyyZHMkPaP2cdms1JEqst+UCsOPlFCgcUJzZwJhQ1EB/IZ5KpkKvAF8sKjoOk" +
            "s2B1ofoBk0ARlMKekEK1yjG83YOGQ89HKo3RDhWvGUG95qofWgFGSnxhfVNoAxfiF+06z3Tb0I8TfMqZf8PO5UKqcbmyrUE0QLOm" +
            "t8AWTQ5ZcD6P+VCNxs7z2joXMnjXGXQ5DMPus02t6B4RHnb854lveI17xwMkJnjI6bahP0vUT5BkArSfGaD+IWy2UlaLEGox/RKa" +
            "gj0UZ+LNeuDqM9ENdmxQUhVcwMFE4ABKXeHx7k2GUg8GpG2omLTnDt+a3nhXD4UgDAhSg4ZctMDOWmUg0NsdAsYmoP4MuB02XKUv" +
            "Bpi7XMSQ4/OxOxYlWF02HI6PGw6qHGA2LB6mc6JQgvAKO1p+2xQkpl+2XMI7zVjvYhYK3C0cD39K4AM7n6s3h2viqdTA7kzDUsHt" +
            "3nFbZw6opACXyYteL3rd2T2c+O+z/vvMcfaLb/3Pc/Dt13F6GBoGx8M8qFWtmQPYdKaiSxdeLl3XxL1KLhLrTN6BDIg9inYsC77f" +
            "tRYPYgzSLY47U+jdcNBFzN2sWUoUmKBKFMNi9h6T72CCAVA/uTbXeboTVxd0mlmZ98j0GpKNwA2w9sMkSD5nBGrtTPWvYEr44qdC" +
            "IfAodAcGgl1baIA2xZb1sJsYFEAdxcbzKF25sOPCftSsSkzUi1jAikLrGusAgWqcvOVyqeWzwvqvNxx0ITPtUhGrIEZ6JaIWO9Tw" +
            "m+4K31jsRlgMkml2JxDpkQkRul4Xorx9yBAP/ECvi3imuJjCKCkPGUwBsylAzoHNvDssh02qwDMqdkTNtxw0iHD/oKCadiJYLx5l" +
            "va4Sueztu8mEdUmsI3bPpbEaHxREPNWgkZodxrnmiMGB1+dd6ID3CiFNn80C24Za6bAZBPpITJLiG+wy8jN5EwwuhQM4fYECGC93" +
            "UbTbD5qsPzsuUwU/1cE94H8fnrjUPpjyGUipKDJ2otmkKfQQf59PbqNiDw7DrPlvFh+/EXZPEJPbKRdQE2vWn+JV71VPOwFcsZs6" +
            "PXG0F3C1X4BssJ1KehUhHuu8B9uroDAG4QqbIvQOt40vFkmgJQAvO5XqmozqwUn1qNz1r/T20DDhpvOqP75YjzQlxxSzEEfYIVX6" +
            "bpkxnRNY7MsDpwfy+CPNirfHJglDNt/WBd2a9EIpjRarN+f0nsK046IDqbYDmILjetpBONrsWGf43lkbJvfJbCPYcLQ17zNzj2ig" +
            "dt5mmYzKkN84tA991nDM0pCPC5nY1R648tOWT9s+HMPj1mBolVaA5rE11GreN/Yi+vYrTWbTT/svw4TUy2MH+kOt77l48di9mVTE" +
            "/vOlB10eu3DfYPPjtKU8TCj207aTBgM2dP5rfQv3Dxi53qcVf2xkwh9/kKaph1dhSrruz3d/qOO+d6vkH53WH8TXODHz2Zb1yI6m" +
            "naPpHwZzfmxfsZJONvHY1hJ/iPa+t6DEN7SwmlDPH5c0qXA3pYHMwIeF0ovFnq6qtMertfVi7XSoxb+11nnNpcfrNO1LMaL0+Dfz" +
            "3AOv/XGvpr5f1je9VjDoyV3p1JOzpRnXGQudFiApYDNmOwfDEluw52pOHc5dXU3fx0n1X0v3TfDGG5BaDIOOXKBWnO6wYsJE5FY5" +
            "f7FT41M81HA6bda/ZefHLrBkGif6QQcGFpH2bg+WhAdd4GPxH/uq04rr2+fNYe3BOfuDmQZ8oxF/sROLY+3LtCAQFONw8mf6y5/c" +
            "of6WY+QURuyJCFFrk/yjyA8SCV7HTl90z66sY6fGnmzy4dUj3dROq9I/T2kostCKfRvLKOcjmnyKA5MnxP45DF8HS+09deL/v9yx" +
            "lN9MFtO27eSt9Ea3qyMf3bEf6IO0UGcJLLepSuNvWWr6n3AKjNpFTF8PL2hbkyvVKiQnGsbvqKQpWb9d1+Sz/7jvSRya4Isrt9sj" +
            "m+aSY/oHj935IOZbq/Lv4IpvpmwD5bKW2MQrOYlEewRzYpQ0rYfb4wzZfyiCtigYDUfHWcL5dTKVulzd6cIMP3PihSJNV7LxpFmP" +
            "0kTLxtJb/Rw3DfPx9ZeIHrv/eo27SUi4mepRTBT6nu9cxF11Qf9ItrkuSVle2fQkbXm5tkUWVs7GB2stq4e30hrc/61M+got+/sI" +
            "BrnSt2hYKpOafN+0/mESzyQfLaQ5NpJmWnj6n8kk4z+h9S85TTSf36SFj4jD7vHBFPotJD5cqid/O5nWRBH3nY/qe2f1SVlAnLOz" +
            "fk39GtOXtj8uAlkRWZf0EVzbTdqkxr8pKv+cH01y0rmljxw9mlRHC0j/89AQTqkeWoYf2FVFk85Nydakj95D7v6UruK8m8sZFhdb" +
            "nfk4LPlz5iR3/7eprN4aZOc16I+zO3McgtowB3M0enqsDJshqoVpdtIEOr7s7GG0O6MNqvg2L4R7ef5n0yhDWA09R1j94DeCMf7F" +
            "QG/cRLU0eruzxmG01OgXYel1homh5TrEMXlj0zv7183HjIzPL/1Otl7rqs7rDdkk13lpid7shXBrt8UFMBGEdw/HZn6d57ZVuGin" +
            "6jFJGlyW9NNgw4rpb/rLrTEvSm8glNE7A/2ildIuonvSDWZrOL00uxENOgY97pZu58jGq40+TgO6BtHbdBEkCIBwNY6U9LPd0iOF" +
            "VznK7DE33Nm1rYxRKjkaI9gvzI5EKMzOEp0P3C8JVsDONDrgKcG9GBDkgGZBABL1FiCwTMDS9n5DUlT0pgODkNEVY0SZVkKR6NB+" +
            "oRl6BC2Y1BwH9JgcrI5+Pzi1yx076OvBwAKAIeiNenM0gfmqpAkYJIU5Y5NJP3qSk4lhVyV4XelFRmOjE47umq7IFPSP0XPvgtva" +
            "A72rDZQmXAndOz3RQquLHlzWTY10E3Rj/Bu6RBDumIB6ZLQifDRQOWVrjEzUQBdO0hncwVD0NKMltUArt4ELH/BiORgjRGZ2DknU" +
            "UGgWU86Ahm9hoPXIaix6MZ+/4jyaZIH5Wlvx4TSuThqdA54ba8CNmngM89utSUKFZPnc18A96X4CUndaa7qYgV5D12tgIFrpE17g" +
            "8ur7lLQco0ZgwvrSAo9aDLxAAy7CGCd+CiUhEfzKJMPiDjf6xB4LSG9uKP1i/A6XJ/ippHEaNw5KJcCYohGRetYKWidjovaBIMjq" +
            "HjdiQhgG6TItHT/F7AH6YvJmgbJ5WpqlBdwbQ18y02+M2pOyfPFWhjImngy6lu9eAWNgmo5RkEyx0nQldKW4IdwAaYpNuiYG7m0x" +
            "HvRDpqLbJ29BS0/WL/ntWdhkD3hz+nBgReHNNDLwYA/oSpuuQGsXSVMZ/MaDBeMYLJ25jDAWOTg9/CtMAji15qDZOCDGDsrIMnxc" +
            "k4Jm0yoDkw2DUEp/Kj6QF5BtHXQ9JDBA8tJV01Xag5wIp2CpUj16BmhR4eYMqQs4g//X0sKc6WBo8x81sQu8BJ5mDXgU4pNs7Nzc" +
            "ie/5aZL1h38pmWZGiOktsFI68PYmCcFgSbI+DZbSq6g1Qb9CZ+e8hibDx8Fn4HNMxYc64u/FMnvGIJtaQ+gNGSd8ZKNjEbLEB7uf" +
            "7oZumqEQTfYfzByjCc4NLBlrNb0Kndf4UPVgvjLYEVjalCTMi4xstFpDX72FhZYjrF9iCACrwsvH/DcoJI2Bl8VkCULX9c1qW4Ep" +
            "q4d1QLJ4IixtJDeo9HLgbXj3WWnmm57Vd2Adm3IsE+Jk/RpZZPwBMBypHuwxEJYxTpZBKtUJc0pGrIFlNxGswXuRZsJUKTRY2tIh" +
            "GVI+BnsbBUt0JLWHRcHyezSBak/PzoVWGws7CiX+1BawUUWy0B7X4GvnSKON1kKPMRZFexeltQiWJnUYYXfNRscrxZ6GV3lkd8E6" +
            "riBsltP44OXCco9IFx5UPCxOTaMDNiZeFLwH1r4D45SJ9yXPNChAcFhsiBTzhHaS+i+gPk8WS2+jH8Tt8eVpiF19TYbUmmhAjweL" +
            "UUEgZfgQeAIOBoiX3J2kQyZfDDSZdFyySvONs9kK7QG1k5n2FXXkkdrhDWiexgUMeBehTZNHVx415/CHdw8PGxOCn3YS4xQSKN4z" +
            "MqUx3fWow7dugn60Y/GdwoRMVq0eb8OB7hH4JUtDaqQ7/QsNl8hRB+pqaNvXBEjs+DW7Uo+wzq6C5Qd0SR1FsMDAv1STz+QO5JFD" +
            "gWItH3V0ElOYInth29FmYmjT08Y8aCWCFvasr3gfXAKzbPHVW6zPrEbA91Zs0kKbiWRKLL4QSi7o1zazE/LrYO10vYPZ68gOY9a+" +
            "imOJ1nxWI4PdEu+XUdoIozWVUA/KJ33+BafK6gatHllhWac6dql6KRXLkrn9lGCV4eSGB5MeOT3/Wt8B37je5lKsV1A4TdHGMsA/" +
            "0G2p5BTCR1P7aa3+lE8w4qNiU+bkDfcHaQxMoiVZh7Xv0l+I+pMMHo5eRx5kNrDAQWc2yObYJvHOuu+UvTJH8JFjJr9Bz1SZ/MDA" +
            "3lVpRVVaUOpBJygnEi36PLgkqU1B5wAmLwcDJ0/ZAgduCEVptzIgnEpOOTjswD9qS4HJSfFw9Hy/OhROS8IKqynMpgjPnITaJ+Jt" +
            "Rh2S+CdD6ZxLwqFSFmmy3Ch/t9hP9Uhg2RNrtZATJSF7IC2bUXPekY5L/ZjSzhROYtAeadLYQRclUsd8pSF9wQqHhIevG35chymD" +
            "rl2HDUa1ZstBhqC0tAb5CGZT4qDDlMFBcbIFlh6sR0uGU3mD3Q0yRIOlinEPBsyZlFOvo/Yk+n51oMdnGpyKcIZkTJYyMbyNnGTr" +
            "RJB9AQcdpCymzmkh2fGR1OhgwMrPK8MXYvBvR+1eJlelHhGMrt3Q7CD6z8PNczJGn4zsQJk6PgvkavTTYOlMyNTOSVsQ3zuSDK04" +
            "KHumDFJykIcyKM3xyZFcTverFUe/Ht4QYYpNkwMKG8hkXlPQ185VJzz6lxJgusbDr08lwvjXWQ+7aDXlbY8PHyfhT4KYgtrjNYb6" +
            "0zM46kvVqiAmJ679rDE8/McUitms2WWISd0mj6eD5/f9TtLnZRuMb5La0Rz0TRhqijRcxUid4GkJjJqQER/GmczA1H2wPUM7J7Za" +
            "HUwmVXrIAVFNhzCpE0vIDbenvlM4bWbjg7cUeaqmB5x0UD18naF5cXX0n9zwFH11SFQo4XQi3cPeRpPRvnWypbNedtHsZszxoYCc" +
            "6+EB7ZFQj0ntxr6pgk1tYMj6NQqv1MkYXM7kgpX5zbyKTzB1ljNOpJBIaFkfFAdaZC5w0/LhiaYKYNQRR2ub1O5TPmxSe0KdMema" +
            "Q1dP41QySvXIFbX1yUd1MiURj+KU5Y2fRn3tk42Oj1TPMIcpEdUe9LsMmPJlrcjQoUkNgaSmPQu/kaVfpG92KiImz6pTVSwxr66p" +
            "M5pBJzcI+WqyI0SjkX8ep4qXnsxhG+Bhk70Bm8zUJTlHfNnbD7eDpyudpUgOEMiLRyH+sr5hUndWLLwtVgbZjXp0W+uyZdrNg9vX" +
            "ljElDjpDhvU/XMao45n6NgPtF6F6KALEZFqGXuJJG/WTx2EqIblW0nF6cgePSCvGv/yFlhPQwnVFwoshec21oY2THHgfa3JjAz9B" +
            "TXmxmDwq5GNM24KDeNi9GCZ3MJjMc8Kx6dt3ai/DhZnxl1C/rd7Ayml11TeioxE0znwweGt5jWwPj70hrr7MR2LBFbzOffToFF5h" +
            "DVO5M1W7k4szppwSN8ayZAXH7XXm5Mfh4f+YAkcG5DPGw6VwBczbdWwIg+S9FR09+C6nfHnUlcQ4OUdDeyYd9B4R4/FM3uGQj8IB" +
            "CQg/UVcAakoqDe0AjYlilA2Ay3W4oWnT8DvjY8PgtBy6Nj5yQ/XYOJKTj59qmnHa89U5x+S4zHFyDnozAuX4OJWI4+Q1vhMGXjnW" +
            "sfHhKoTejDK0e5nqTKGLUaXDoY6F0DN+q6l2nsKc/F6cyQwGc9pJUQ/Xzn5OGVMIBTnPpHv8no+KhndBximB5m/1Ej9y7Ok6xsll" +
            "6w+D1M3vCoYrRG1x/cOdsbf+lprgPSjOWZB1CL0yaqqANZGytgIsKknyz1XTe5rfwXZitv4+PdZFIKdS3xYupp1X8SfrkLpA0Em6" +
            "jhXs8qzxsQJaenrJHgb6SN9w9ZZWEXZrWnZ6U1k/WZsXr6gOxEwGrYOlViZjWlStC3pT93sNeMkemjBKricUs0cMj+29qWB+RPWn" +
            "/6HAB7BZGZd/1Ma5XOa+uv0eN7Pi0M9f1kXm7qxbJtab5tokC6M+mkvll9c4bM9VslCXhRA7eamDnUzP3tITx2I+b48nd+1dcida" +
            "VLmS8/Fex4v+pFbe7eo+ycs9jD2R3/vFIiuS+XBuzWVwHbrZvKhvAID6DEbXPdDr6DtnHhzVfJ6WpvPiXoaFisrPbuVdh3721KRq" +
            "uXPT1F/u7HMXb5P8Mm4C43yPllXbX7el0+aOeslVm++6/6+4L8tuI1my9CE85sBEkJSUSum/FlK9jP7vBfVXf9eCegeZUkoiQcxA" +
            "TD61mXkEAFLK9+qdPqcKPMkUCMDhs5ub2b23OzaLsll3k4lZr6sqOj3zu3mzZstFt+6rR7F7ZneTetUvpv2zmb7P98fkvkj22+xO" +
            "H1662cxvt6fZtFvt8iVfn2c+uj+dbbz0u61ayP6HmyVJ/WRnS7116aNto7ZsZbbPexd3c3Mw+j7b2+Yu6exzVlb9qp48pC8My92s" +
            "k2VZP/fzpX9pJvdssxHLRf/SzRdmzZJ7tk09i41wupV53L7o6dKum/Ix2x3FcqlhFJZsvYmX0eZYVkl98Iv8cMwW2X4b3yf7tbxP" +
            "Dis2f2SbQ/ZQHDbsfgJtKGcRDk/WHzfyLt7v8zw2J8OnSG8rZdJsRZLXXYZ+XbaW0/y8TmdsU08Qw226WXxcmTu1O6f3biNmomPW" +
            "ZCw5bfJZ/9JOZ+aln0hp6zq9k5u6qlCrJxG5Xvl53q1kZXN3OqeLzj2ZBavPTVql+6bPlnp3jh5svVdTHW+7OJrvO8Fnfb3j97ph" +
            "rOhE3cd20u2TrDg1cSxrZc5xnO5PSV5sfGqKPqp3M8UOx5lQnY67POq6epLY5hQX6XmTTdRprWbQ/Xq24Otj+pAdtnw+6zZtsmTn" +
            "up8nrD6WiTj2VYNrrE2Z8TonNZCGRQ3jKTvYfNLsbJm3fS9ZnO5aVqR7FrFIp+fjRGbHw4xl/SFq75L9qVtUx22zKM7NNp8p88NO" +
            "F8m6Lu+Lbesm93WzEXeuXtmlsae+5Mmum7ik6fIuZ7U/T/O6ae+itjuWWWyeeLWINrvkId+e03lVH/fyAQd3KXbraM75qZdpUR/s" +
            "tDyec8VbGD/YJaIed7Qu862CDcElOMJRA//mvdQiMeaUzKCTktirvUkStW3iPD70QsWdEbyNFRKYcGWjg00m0bpX03Rbu2rWQq/f" +
            "iXrj54XettWEHU+ylHbvSuXOKNzTa51n9TGqZNOInNu+SRLW1VHB9BllIGvPo9TWrYI/NFxJ3nUuLeyLWWTNweXKEtLfouZab3KB" +
            "8oqKtcYnaX8yaamPTMUotIHii8c4453NdCsyfvAilQcXxV6nB5kzVrs4sXsVO9aB/ZXa3mSq7Zu4cnqfzLne8CRXm45Npsdzl0w9" +
            "3+gqidZaxWXXt24m3V5PuTy7rIFv6V2FVCioEMdkLZWDfnQm5f5sp9IcfQUd27GosHsTLfxeQ3u71qWKdVCgbKHzBYI6YmNMlBnY" +
            "HmJtkSIgOvdxKWHal8nJdv5OslU9ncarLovLuu/ZNGbbep66XVPJ2LVeF7JzXaw88nv2kSczXNpG2TQ+G1bxznSoEXJMcm8a1LzU" +
            "SBzUOOdjOBd64RWrYVGxM3MJb1mfKOYPcSKgq6CONddxXLM2zrSohfTxGUmret77XDPNYhtpOBuRf0zK2sJwowAEjqSfCHvSJXJL" +
            "RTyzB6+mbMNZxhvfJTFr2wyWoymEQ2d0zBvnUxg6pqByeJNl6NgJniRyzyFzt9NOxqZDtmFuOpFG3UnAhtX4CIz93kQJjEqkmDFD" +
            "vIrcax61hWCkWIQfhXnRdzZVrrVRzDpkcJd9w0uuO5Zq8r0pbozPeWNkrjuMzqWy7mTF6x7e62CMVOL3Psv8gcWRgIkYpVobmUKb" +
            "Zcl0LXPuTiaHk83IBGrXy0rWNdTWd4bJjDUdr2TX8BhqBRafYq4XqbWGow3tnMtZY1WK7POyp1AHjLLgysDwSuiLDrWBTiyKYKys" +
            "TLxrWBaxYx+n0QkJYSzMiVLqGnraoeqXxCz/WBsXpTB7VIyouYiL3gjodCsiabiDaxZME4UxIJgEqCiWINE0ByPFCJt4HZOHTmP8" +
            "qcU4TiN47DswYoRlDSw/X0NvsgaTdFryXghrJZdIEIQ+bAxw+B7llAxZMBESFqWIh0c6xiNLCnfs5YwdobNjZmqWpjBh0tghvxlq" +
            "EXkSC1Csh04Z1GzQ7QajLpARPViCRoLJ2EvlWStj71upGMpgJPGpY0XWdDrJLewwhWA1zBUF4xDHLSpFIhJYodBnAq1FCYje4y8W" +
            "wf9gLmQMtwrYyDrJY9Zb2JP6Tuex1V2M3PpcxuLoZakODZvEXddl8Ik9r2K75mXGNibL4mPNS9ipdT615xrWd1+zWPEGWdgMrHqF" +
            "Iloy3GdhTZLUEEULWGcT5RtkVUdWEQnzg8cW+jUx1rEkELVwjSQoGro8saYXOQoexZz1RqpIdz6Gmlr4CphuMCbwVyn7EPsNlxWL" +
            "dFfkx4yYprhhRBJyro+EQJ1R1JDhSnvvoQPBCIEFAhPEW4uYOBvRnZFuTZg/wTvmlOhh7sBsQUkg33HFiQ2eYyMjKCKKcT0i/yQy" +
            "hBuLJGBWIZA0XFxg1G0Q/UP/goHjSfRaitgfhVL85PDI71Qmzhaet5bDrO8tkv3ZTPUw0+HjuN6h3+DY6lATLXhZ0ADGCAsjXTUN" +
            "vYxkahzmmY1y28KscNYbnqM6WiY0TAO4KHQMfndII9P3qE5ntMf9o1dpVLcihg9rnqmuYWmiWwYzD7YRrD80yHpUUXWwTDwFSpEP" +
            "PoZ+g184a3G5k7OT3FQCXcb4KtLVkTQWlARTGN7OpcewukI6MQVv01IiU4WMGexQCfedl0r22sP5hgPHoeawD6LEHqrYSRRkxQQx" +
            "WHWwOhz5qwP+iOEy5Sgpq3AzUriKMPfYUrYAckkRqlko3+Opa2A8JO6vgsLIKLiLilyY4WDQg2dQxQ+KwJrCqAuYyUJE0GGwO3Yo" +
            "rWrhD7iEaD3bGP6J6xV1qaXw2kVg3SKzKwJ7B8+LoIMAfU4W2R4t56PzFWqHqTThDmVhOzfUURg/lhLqK7HTAvMfdKYnRiO6syLf" +
            "voX9C+n9pdSok9Z1KuL0eewLsDYoUgdDJGmB0VIhXy7MYRhNTiHmEOSWBjkYDV1eYc3BPtjrVFmLaSnSaY9HAG40cB+M4BLaIQFH" +
            "iweWjUxINeI0/j2MgQOjWxqNPWCQRxJGDWa2EDiTo8S3MMywRoyCYe7T1PQWzhBYYwqmI9JYdA65+VB8D5ljKdgmqfWY3RQCgwZ7" +
            "wkQSVbYozAUnLskSa7p5xijMBEcNp4ZjT+kOVXGxWQ5D5/BB6DpmkRTRkdsZ2fNjjvzN5PE0kkdg0VAYBKvPWiGk6WOMv0kwepht" +
            "EzhQ+hRajw4YqA5sWx1OVZQadyYSBndjjWp2sNXB4lEdOgUwz8S5xFI2GexQ0Ao4JD3Me7wLM0wdE0pb3BnxyEedKRslpsdlQ/QS" +
            "Ec4JWK3EQRfCFPDVMGk9jaXEyJwP6SPkBw45TH6I6zjarqDjYIKSpCQPUwme88gZCgyFCLWhE2+IZgb3AP4Pc+KGLKTBFR8yvyhY" +
            "AyOkgwOGpqyBuz7s56igjBOJhwMJK4rgcy9x1itUiIxRIF3iCoHNBC8nDCkdx9wl+oqwUgTqpUiULuWcFg1sNIPvNcS5BeVcBBcL" +
            "hWuZ8ppTvBNXD4xrhPsBbuKYRkFSh0GBgXywwa/gxiSAIanNy6vHI+hBji5TidMGSZuwREf5YCibCf1N3YNdxe0QHeXBqUz+cRdc" +
            "sST8QXvBECoLYWY++qRG028IuJCwJK2F4MsePGg8DPPg87nJnxjiIGO8LQQEyCVj2RAsZDeUG+wSGUWRSRh7OrmI9wd1PSzldzjK" +
            "goA1g2lg5Jp28hKWQmeVD63hY/gAv5bT2YGCm3ZIgcFmwByg7JEQWAhOHewO6d045SihUfKhB0InuqAtKfnosg6yFkMDOLtEiS5R" +
            "qfCiG7yGPvSYH7xaNxiq4d98dCWSxU59aMXoBfV+dKaFwAH5amVYhuijojxFUjAlwdexdtQJlD4zxDwoHOTo9eC/dUP8z4+xtYtn" +
            "/YYoJwyXu9R0rA0P8+jmr8J59rZpQwfdRCouWV0+pFHxy5fSd9gx2krdTtbMGEG4sr/Q2rRDU2me0diSACkbXd84nzEZkQ2evWGi" +
            "hFgQjWRwFvqLd35M5Bgqfmnzqz5h15Dnq5AqLVNnOb+Ja4xdcO3jy3z4FXkLG5f5taOG+XSTru6vRDDu4p6/9srNwA17pOeXyCRn" +
            "b0EUr5t3Ha3X7CyvO+IyLX5+5yvw09+38e9evdZjCKdf16AbI35j//pXq+9ta24m4G2l33bPzQjyV5Xz/6Qdb77op+/8pz3xL9Hu" +
            "/C9ukp4yKc8FO9/99Zj/MZPb2aF9yD/NTaZnXzIm1vydnn0rRbQ+qxJMn3zinj07CjMt2PxHGr3UIhI5bP+J+xZHp9hNeXnoy3qb" +
            "S5Nxk3fe92D4RanrUtHDmZmyVsEBBsY+PkN5H0nJDNZJXGlcoTBrhFvRvAf7PV0zmSRZHx2N/KuoxPLHjLX6eXGawE4uJy97vWzb" +
            "JM/5Bqz+tmaTaqUS1mkd5f4UZbB0Nu8az9uF87sJQzWbXINR0U7r/Z3SLZ/onVI+3s3gnoHXoQ7sYdQhQuOfLusRHIx9gZ4ctKbA" +
            "pEGbGvZFBcevT0xI76TkOh/UrwY3yRDZCD0s/ydD4dy4KueTqiBW06pEhVrTnvbbp69//PltvUVy0ONut0MiHdpIWDK9u7ub3X/8" +
            "/Pnz+4cPv3347fEuv8uTrRZ/fIWfv/768f35aV8jzazK5w+/f/704T3yoySs3a9fnp6e1rv97lhrPLmRk2YymZQp6e5m1Xx5fzef" +
            "VUWmUFIXJcGQvyZNJBK0wq5DFI7GuJGKAJV3kUYNwR3IP4saYoIYYQPGFM8EgnAkBG2FfyYDDowQs5iPaALg+IL5IHbjgJQmXShi" +
            "N7EDbodI2i6gWAKxEIz55o/DPJZRPGLNIrobID2KGrjWkFAk1LEP8K9briwoNOCA/Q3t2C2Y6BamQs2LCedHnBkE6PPh7wE0PcC2" +
            "BsDqCG8L2KCASxyxVKFQPkCnBrTlhZor4C7fMGKNNBX+FujkRtK5KwHfFVt6Je8K00kEZO0IEBoJyAYgJ3p/rt07/ClA5S5keQMH" +
            "2BUc96uKMsZu+5BfoJcjntdfobzXSg7g/Vd4vBvk6qth+cUj/Q9413Q2yYvpfFJOq0oxWc0KuF1ErncWubX3x/3m25c/v/z59csT" +
            "+/bly9fvz+vtAYUPzz4qyvns8f5zlnz+8Pnj54+f4Of34efj+3fLeZmiIdmdD7v16sf3b9++QkHD4ysyoLyskRWHZhIyAOfllJg6" +
            "Ht+9//Db779//A05vh4fH2HJTYiFZGT/MwODBPLxEM/K6hn5p358//79xxPRR2z3x3MLF5AIlSfLyXxBHFEffvv4Oz4+QtHIm7SY" +
            "TYog2taeiQMJ+SSI8okoJzbhQfC2A3LS4LoWEbLnl5PZYkm0Q8hARXQixE80Q+YD5B5BvIVF9snTkUgbVs9PxPWCVEEr4m9ASOG5" +
            "bpARFYmJkPYSynygxn+ken5Egpa7+RS2G9wJnIHiQmlElxEot34M7ENbqCKSxLixhgGTOw+PxQJpPoiyAXFyVTnQHsHu1NZYxc16" +
            "PXBWEQvHZhv4nY6nuoFNZRggZBKaL+6I9CJQMt1RcYEeAqkd0GDEZtenw26L4xIIwqhLkZXjiFU0tNcQx2Mx1DNUkn6QeCYQEiXE" +
            "GOLD3jYCfQOgjmCIVMfQjW0X6gjdiBy8Awp5HlhsRghpFvZYHurY4tgEdF6Aewac8Ih+RXqMsZ5ZPtZyMXQgiWviOI+7Gs1IxAGe" +
            "h1peIY9t2EUv294Inw7YYQI1jiwHgeCAWu0uzSZoIaFyB1BuwPuG/dH56yY7oImhqOIGBhqoLcedaSzzHB5jsXRuhG1khO+qgbck" +
            "HcF/I2o7wP/CWTLC6PsBhD4C0LsRujjsqsN2P7R7ABQmAXqpBkisGPH54dDqRy6ha4kjLaUfWRXGWqaXB1VR3fBNBmD7ANscWA6I" +
            "AKIbWVDGg2bYdV8XmFwrGfZ/dtPqsbAByWpGwKgbkL/DgUV7+didY4GBe/MGcepuMLiXAzBAPwdCgjeHxYDnHUHpIyj6Us3heDA3" +
            "D3up4uVIvTEsBph/JCP56nE9KsdCr4QJeqR8+IVW/cgh8FNJP51L/tr+29renPqX0v7mcVvmyO/5tw9/U923pf7jQ/NCKPrrct+W" +
            "+qbpPxlJ//TxpjcDicdYU/FLy+tNfYjQ5vrzdhLxn8v7ub0DN4Tz7hf1+gcMpbc/vyj0bxr6Czvl//Zg4q/rzx8eU8Na71oJFko5" +
            "EUl61LMZ6lswDLwwfVq97I+NC4nB1ezx0yKLkKK/RZUINJvP51brpkP3oIj88XBuovt5MXtYViiVa+Hu4VDlo97st3sMaUWMK7hS" +
            "lKlAPhfDElzLnOlaN8fWWbBBTNuhj1plWbEoYzD6VSwUN/2h9219OJ34pFrkUlrT7Z5XWqgU6R4VtLiDKxvcigzRFZ9rpDuCL4Tt" +
            "OpuBCaEwrqStbcCMEehBNUjBjuuDMVWg39Q6Y0USCbiX5AlzzerH5tj0MEZphcLPtrNRmpaxgPMrZU0NNmokTX3q0avWnA4acZQo" +
            "MlIWcZynyNgLVTj1BhmwB6Jc17Xokc6KRCJBuEBBEiwO1aHpcDsHxn6tUWaBeA3wNpSS+8zpttUMufLxe6AN3pzrnidRhOc+XluQ" +
            "DZ/onywSwoN9hVcogVz5xOIm2UCAEeN7DQo1EL8OyveqNMZjUgQmdPTwkmcGhQtawwQVbuE/eEeSV7nkxGQukO8cLmmurc8tEZ2j" +
            "0YCsdii3Icc9zpBcl8R4FyMuKkRrX0l28BKHbfXQQGRyhA+Q7BBSnvMYSQIDqzJxfQYaGh92cQNWisQDWaBhEYAVeP0aFikRCfb4" +
            "7aGanIXaIfM1Rx8sajZ7d7kq0YcDsUzw33F2IaH2VHEsDh3lHJpIdSeq8wi1UOmKYkkOGKsCZpYNabLIv0AzAF09KLBC900YKsqy" +
            "Q/9exMMFEskiKeoFo+PsyBLiQtO5GEmhIuxZygpAcQNDjlCCqkniWodLcegKTog2cjqCeUbWtie9Yk482XKAtQUJY2z3SJHjLte5" +
            "25Mq3PQC3akfebNDhZBFSY53LhgbvEsPPvHwXnohbIuDV4kupTY4T+k7nDFDXyOrqBx2Uk/sPLSlWef5kGgtBr/WTXHUV+OV8xX9" +
            "Db+w4dC0COPiB5oeNvAcjRvpeCOkU82GKgWap5EibCRCEhgLDFs5jSa7sA7JQBtFEARs48Xtxwaeds4Dv8rgUjDausEdiCtoJD4f" +
            "mL+jQJNO42OvRxG7eiVuaKACx48hfi7KE75wbfOBzIWWib/aHuZibIxUY69P6+F8H2Y20SuFufHmIL/U7Q2hRqgUH6/Xl9e9v9gg" +
            "kij8BkMwfNuFDe56RR+mJLsy0QQGdXbjGZF8PIYv7xkZ82/dNa8pbS4H6Kvas1ccSlfKcXdpxFD30XK/IW577UMYGyHGFozveG3g" +
            "DObD8LUXNrFLrbzzt0zub7t/nKxh9kvxk0k4kgIO/hrO3nqbLqbN9QP+lfElxGWgR0PoamzcjvbFV/SKBYu/JTUS/MZQv7HuRw8U" +
            "v3Up/TNbSXy++LzI103hMG1ljIlTmTu5tNAHXxTtlk2K84bPi8Na3uXbtbrP1uv4IXnZJA/xapPCr116T7/Uapc9qOd9dh+t6Nch" +
            "XUYv+2SpXvbxMtnsIixA3pX7F3Y3Oa3cfN486+mdeWrKe/Z0zO7VyxbK323ErKrXrMz13ufC9Sx1jUsKtmnKudxu1V1yPrEs0hpF" +
            "SJlk2knlWp+k+uTTTB9YnrcbPi1Pz3w53X6T76ar79GH6vkp/pD92OTvxI9zubTPupo2Gz5JD8d4KtZNMXUrU1X9C5vkzUZOkvNO" +
            "VclpL8u0OfA0tWcnYgnbsMxZX/sy0cemmLDzjs3zbq+z3Nc2UpjbFukGs1lOoojbHZ9lp7VYZrtn9T5f/Ug+Zj++Z5+Tr0/lp/jr" +
            "unovvu1n9+apXdzV391yfvrmlrN65SZFd/DwpY2XlzymXquYd7XMVXsWuapPaqJ2++xOrbb5o/qxLt6rb9vqHf/rOH2w39v5Xfvk" +
            "FtVxIxfx5pAt+Ar6zz3ryaR/8ZMC2l5l9Y4XWXtgoXmJvLRO/p9roPd8rhIVG80wiNrbHtWEPZorZA1GHPYMPHLBRMAYnu+djXoW" +
            "7BqLdiSG5Pv1rEgyqVFnM7Jmr1KXMp9LsF5662QCZ26fJmjgYriTbBkUYwSjAWXrzvDVCY+0LFnkO9HV3/IpyzFQLgysX/bdyDpN" +
            "WQoHIbJnYozXYDA3kWAjRBp6DsXyPJ6UuFLBMiHMdoT7u2Bgi/XIbwPTSWWSQxXbP6o0zjA8gMlEZmKPtenSjFVQoO2aFhFjmGwE" +
            "tkoCNrTpGobASS5VmknjtG4t8xHtsBEmHiGJHtiDiqVQJYw2Gkfik9tkHpfwAWt5hzD8FGNcSoER0sN1QiCfDSnDIEoPLFpm0GBk" +
            "CSJ2LaVDiRAW4/AteJQRWJuYEDDFCaPlXq+hSjFzvcLcKbx5QHc44j8nmb8+jqExaPAxUlZzFj8I/+LhHcRIykbtE9w5SZ6VkKkj" +
            "rMQF1hnEmtFuIrxoOiVjHiBLmEkWy0x3jBKeWAIVQZmpYEJLoU0YjoACp/02GlGnig9gcH7sq1h1GlohCeHMO8rLFJg0A12mW2I/" +
            "9iJQvHO0vBA9oyLPCLFNMHW0HBHCTckXDIF3vNtFs0K30GNUmmp8lIH11DFYzTk6kDGTB/MbParVsr6FaSkJPxaMEAN/xp5FbKEN" +
            "eCoEqbenJCltH/6CSHJj0ehD2aEkiZg2nSSwkkBVZjSzoNESk17IdNFsQP7Qypc3mRL0UP+G8BdVZziJEmuR1kSIcwELD1ZDl/ZI",
            "asHELaw/RP7H5Ix/RUvkv+SB8EfLVF1oF7exs8renH7+v7NmhNmO2rSXiOby4iZkP2CWLmivV4FepLtqU2uTDnOt7A2Nov/PdzrR" +
            "oUSd8siRMwBIR/iSv6nE33erjXQkoUeZ0CqArtgAcOc3KQb+H0WqB3wZMUbBuop7gkUTvdI1CUKMOUPXP3r2y0lG2L2BEQGR8Qwm" +
            "7QVxPtJvjDhv9q/MU8IPI9tGhDsn5rTZm4wOPkLP/nFMfqCmoAwsrhPWx211EqpL25ghFY4jUNwAN2MjVwK/KfinAl8V7KSTbdEz" +
            "0UGxkVY6CtsVBtJhqoVevanl5eNvTTgP5wlULnd1pRl9EGnl4CDzgRTkpqEDHPrKo8T9Wwvz2tN4n+1dsZ8ckuqP306+2JckZ07s" +
            "XkjWZi+14peZyC+DPgxsoN2QWjkDPUfpScjbJB3/qTGej8A7O8Kkr2jk/++H/N8oNgL3eVkUSZqK/rD6vrbZZPb4bpHY419/fN92" +
            "8fzhw8f7uN8/f3ve1a58eP+4yHwL71yBKTy/v19UyhxXP1ZHExXz5XKWsXq7etk1Pp4s7xeF0Kfty/pgonJ+t6jAiN7Bs46nk/nd" +
            "LOPdEXWxrSrni1khTb3fbE9a5JPZtExYd9xtj52PC5RLE6Y+7A+1kVk1neRg6pwP+1PPkqKqioSb+rg/tU5mZVVm0rXn46nRPEYR" +
            "QDj/mtPp3PuINEOF6+rTubU8zoo8hdOmrTH+j3LSGZzKfVM3PVizWZ6BOWLapukMvJhSJgGyrhovMBVACU/KZnC4oWJMRJ6RTt++" +
            "2NKLKJDGUJOsR3dhjKkDYNeht4WSFNBRgwTepDeCrhR0Dw1hPfS+kEvABd8PpTCMQdmIUhgowk0SAiOzdnBEyPD0zYuDl4IcAJcX" +
            "6a2UJBEIodl4tRtC6fTUB9/F8MwNxMvDJc4P9+CbZ5eb5/W+7G+ecXYN4//iRTa+yF+9yMcL8vUCO1wOh+velYjzchMdyrm5mF6v" +
            "9T89vZFBuz67vXtf9t7hisn/LoHr5tVr0P8/n+70H+idFCoOEwDzdQVDYdm4KLKY9edzj6YR65uOpWVVxO4MK4OUhy1Py7JI2Hm9" +
            "J/Nfd7CcUDDXbZ+PKMPewnURg5rK7J8PPOHtsUtmVZYVcb9Z7a0S7ZlNHhawbEy92bRonIlivpimvkFNzvZ8ZtX4lP07Px9Xm/Xh" +
            "3BlUUcJoaCBtJ8r6HmZVW6OQa92r7P7x04cP9/NZNZ8/vvvtw/0sunyY/Q+UTSmn8+XDuw8ff//0+fOnz59+/+3Du4c7TASg5VQf" +
            "Uafm+19fvvz5x59//vnl61/fn1ab/amBVSbGD/vT/wNP9d9J",
    };
}
