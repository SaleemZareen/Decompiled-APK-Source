package com.google.zxing;

/* JADX INFO: loaded from: classes.dex */
public abstract class ReaderException extends Exception {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    protected static final boolean f9880f;
    protected static final StackTraceElement[] g;

    static {
        f9880f = System.getProperty("surefire.test.class.path") != null;
        g = new StackTraceElement[0];
    }

    ReaderException() {
    }

    @Override // java.lang.Throwable
    public final synchronized Throwable fillInStackTrace() {
        return null;
    }
}
