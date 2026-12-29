package com.google.zxing;

/* JADX INFO: loaded from: classes.dex */
public final class FormatException extends ReaderException {
    private static final FormatException h;

    static {
        FormatException formatException = new FormatException();
        h = formatException;
        formatException.setStackTrace(ReaderException.g);
    }

    private FormatException() {
    }

    public static FormatException a() {
        return ReaderException.f9880f ? new FormatException() : h;
    }
}
