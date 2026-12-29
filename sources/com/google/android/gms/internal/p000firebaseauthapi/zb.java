package com.google.android.gms.internal.p000firebaseauthapi;

import java.security.GeneralSecurityException;
import java.security.InvalidAlgorithmParameterException;

/* JADX INFO: compiled from: com.google.firebase:firebase-auth@@20.0.1 */
/* JADX INFO: loaded from: classes.dex */
public final class zb implements j2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final p5 f6199a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f6200b;

    public zb(p5 p5Var, int i) throws GeneralSecurityException {
        this.f6199a = p5Var;
        this.f6200b = i;
        if (i < 10) {
            throw new InvalidAlgorithmParameterException("tag size too small, need at least 10 bytes");
        }
        p5Var.a(new byte[0], i);
    }

    @Override // com.google.android.gms.internal.p000firebaseauthapi.j2
    public final void a(byte[] bArr, byte[] bArr2) throws GeneralSecurityException {
        if (!ab.a(this.f6199a.a(bArr2, this.f6200b), bArr)) {
            throw new GeneralSecurityException("invalid MAC");
        }
    }
}
