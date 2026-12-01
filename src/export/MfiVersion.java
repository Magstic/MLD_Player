package export;

/** Melody export targets. */
public enum MfiVersion {
    MFI_1("MFi 1 · Early i-mode", "0100"),
    MFI_2("MFi 2 · 503i era", "0200"),
    MFI_3_0("MFi 3.0 · 504i era", "0300"),
    MFI_3_1("MFi 3.1 · 505i era", "0301");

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
