package com.google.api.client.googleapis.extensions.android.gms.auth;

import b.d.b.a.d.x;
import com.google.android.gms.auth.GoogleAuthException;
import java.io.IOException;

/* JADX INFO: loaded from: classes.dex */
public class GoogleAuthIOException extends IOException {
    private static final long serialVersionUID = 1;

    public GoogleAuthIOException(GoogleAuthException googleAuthException) {
        x.d(googleAuthException);
        initCause(googleAuthException);
    }

    @Override // java.lang.Throwable
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public GoogleAuthException getCause() {
        return (GoogleAuthException) super.getCause();
    }
}
