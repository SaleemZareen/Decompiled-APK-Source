package org.apache.http;

import java.nio.charset.CharacterCodingException;

/* JADX INFO: loaded from: classes2.dex */
public class MessageConstraintException extends CharacterCodingException {
    private static final long serialVersionUID = 6077207720446368695L;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final String f12414f;

    public MessageConstraintException(String str) {
        this.f12414f = str;
    }

    @Override // java.lang.Throwable
    public String getMessage() {
        return this.f12414f;
    }
}
