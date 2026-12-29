package com.google.android.gms.internal.p000firebaseauthapi;

import java.security.SecureRandom;

/* JADX INFO: compiled from: com.google.firebase:firebase-auth@@20.0.1 */
/* JADX INFO: loaded from: classes.dex */
public final class bc {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final ThreadLocal<SecureRandom> f5761a = new ac();

    public static byte[] a(int i) {
        byte[] bArr = new byte[i];
        f5761a.get().nextBytes(bArr);
        return bArr;
    }
}
