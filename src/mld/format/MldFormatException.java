package mld.format;

import java.io.IOException;

/** The input bytes do not form a readable MLD container or track. */
public final class MldFormatException extends IOException {
    private static final long serialVersionUID = 1L;

    public MldFormatException(String message) {
        super(message);
    }
}
