package com.google.android.gms.internal.p000firebaseauthapi;

/* JADX INFO: compiled from: com.google.firebase:firebase-auth@@20.0.1 */
/* JADX INFO: loaded from: classes.dex */
public enum uj {
    REFRESH_TOKEN("refresh_token"),
    AUTHORIZATION_CODE("authorization_code");


    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final String f6104f;

    uj(String str) {
        this.f6104f = str;
    }

    @Override // java.lang.Enum
    public final String toString() {
        return this.f6104f;
    }
}
