package com.fasterxml.jackson.core;

import java.io.IOException;

/* JADX INFO: loaded from: classes.dex */
public class JsonProcessingException extends IOException {
    static final long serialVersionUID = 123;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    protected d f4237f;

    protected JsonProcessingException(String str, d dVar, Throwable th) {
        super(str);
        if (th != null) {
            initCause(th);
        }
        this.f4237f = dVar;
    }

    public d a() {
        return this.f4237f;
    }

    protected String b() {
        return null;
    }

    @Override // java.lang.Throwable
    public String getMessage() {
        String message = super.getMessage();
        if (message == null) {
            message = "N/A";
        }
        d dVarA = a();
        String strB = b();
        if (dVarA == null && strB == null) {
            return message;
        }
        StringBuilder sb = new StringBuilder(100);
        sb.append(message);
        if (strB != null) {
            sb.append(strB);
        }
        if (dVarA != null) {
            sb.append('\n');
            sb.append(" at ");
            sb.append(dVarA.toString());
        }
        return sb.toString();
    }

    @Override // java.lang.Throwable
    public String toString() {
        return getClass().getName() + ": " + getMessage();
    }

    protected JsonProcessingException(String str, d dVar) {
        this(str, dVar, null);
    }
}
