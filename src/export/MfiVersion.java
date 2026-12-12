package export;

/** Melody export targets. */
public enum MfiVersion {
    MFI_1("MFi 1.0", "0100"),
    MFI_2("MFi 2.0", "0200"),
    MFI_3_0("MFi 3.0", "0300"),
    MFI_3_1("MFi 3.1", "0301"),
    MFI_4("MFi 4.0", "0400");

    private final String label;
    final String version;

    MfiVersion(String label, String version) {
        this.label = label;
        this.version = version;
    }

    boolean isVersion3() {
        return this == MFI_3_0 || this == MFI_3_1;
    }

    @Override
    public String toString() {
        return label;
    }
}
