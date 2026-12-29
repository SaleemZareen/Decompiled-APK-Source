package com.google.android.gms.internal.p000firebaseauthapi;

import java.security.GeneralSecurityException;
import java.security.interfaces.ECPrivateKey;
import java.security.spec.EllipticCurve;
import java.util.Arrays;

/* JADX INFO: compiled from: com.google.firebase:firebase-auth@@20.0.1 */
/* JADX INFO: loaded from: classes.dex */
public final class gb implements v1 {
    private static final byte[] g = new byte[0];

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final ECPrivateKey f5869a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final ib f5870b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final String f5871c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final byte[] f5872d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final fb f5873e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final int f5874f;

    public gb(ECPrivateKey eCPrivateKey, byte[] bArr, String str, int i, fb fbVar) throws GeneralSecurityException {
        this.f5869a = eCPrivateKey;
        this.f5870b = new ib(eCPrivateKey);
        this.f5872d = bArr;
        this.f5871c = str;
        this.f5874f = i;
        this.f5873e = fbVar;
    }

    /* JADX WARN: Code duplicated, block: B:12:0x0020  */
    /* JADX WARN: Code duplicated, block: B:14:0x0049  */
    @Override // com.google.android.gms.internal.p000firebaseauthapi.v1
    public final byte[] a(byte[] bArr, byte[] bArr2) throws GeneralSecurityException {
        int i;
        int length;
        EllipticCurve curve = this.f5869a.getParams().getCurve();
        int i2 = this.f5874f;
        int iC = jb.c(curve);
        int i3 = i2 - 1;
        if (i3 != 0) {
            if (i3 == 2) {
                i = iC + iC;
            }
            length = bArr.length;
            if (length >= i) {
                throw new GeneralSecurityException("ciphertext too short");
            }
            return this.f5873e.a(this.f5870b.a(Arrays.copyOfRange(bArr, 0, i), this.f5871c, this.f5872d, null, this.f5873e.zza(), this.f5874f)).b(Arrays.copyOfRange(bArr, i, length), g);
        }
        iC += iC;
        i = iC + 1;
        length = bArr.length;
        if (length >= i) {
            throw new GeneralSecurityException("ciphertext too short");
        }
        return this.f5873e.a(this.f5870b.a(Arrays.copyOfRange(bArr, 0, i), this.f5871c, this.f5872d, null, this.f5873e.zza(), this.f5874f)).b(Arrays.copyOfRange(bArr, i, length), g);
    }
}
