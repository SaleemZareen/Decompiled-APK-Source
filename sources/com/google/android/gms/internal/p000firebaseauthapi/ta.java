package com.google.android.gms.internal.p000firebaseauthapi;

import java.security.GeneralSecurityException;
import javax.crypto.Cipher;
import javax.crypto.spec.IvParameterSpec;
import javax.crypto.spec.SecretKeySpec;

/* JADX INFO: compiled from: com.google.firebase:firebase-auth@@20.0.1 */
/* JADX INFO: loaded from: classes.dex */
public final class ta implements ub {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final ThreadLocal<Cipher> f6081d = new sa();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final SecretKeySpec f6082a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f6083b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f6084c;

    public ta(byte[] bArr, int i) throws GeneralSecurityException {
        dc.a(bArr.length);
        this.f6082a = new SecretKeySpec(bArr, "AES");
        int blockSize = f6081d.get().getBlockSize();
        this.f6084c = blockSize;
        if (i < 12 || i > blockSize) {
            throw new GeneralSecurityException("invalid IV size");
        }
        this.f6083b = i;
    }

    @Override // com.google.android.gms.internal.p000firebaseauthapi.ub
    public final byte[] a(byte[] bArr) throws GeneralSecurityException {
        int length = bArr.length;
        int i = this.f6083b;
        if (length < i) {
            throw new GeneralSecurityException("ciphertext too short");
        }
        byte[] bArr2 = new byte[i];
        System.arraycopy(bArr, 0, bArr2, 0, i);
        int i2 = this.f6083b;
        int i3 = length - i2;
        byte[] bArr3 = new byte[i3];
        Cipher cipher = f6081d.get();
        byte[] bArr4 = new byte[this.f6084c];
        System.arraycopy(bArr2, 0, bArr4, 0, this.f6083b);
        cipher.init(2, this.f6082a, new IvParameterSpec(bArr4));
        if (cipher.doFinal(bArr, i2, i3, bArr3, 0) == i3) {
            return bArr3;
        }
        throw new GeneralSecurityException("stored output's length does not match input's length");
    }
}
