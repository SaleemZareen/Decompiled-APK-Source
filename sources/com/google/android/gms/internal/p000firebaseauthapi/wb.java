package com.google.android.gms.internal.p000firebaseauthapi;

import java.security.GeneralSecurityException;
import java.security.InvalidAlgorithmParameterException;
import java.util.Arrays;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.spec.SecretKeySpec;

/* JADX INFO: compiled from: com.google.firebase:firebase-auth@@20.0.1 */
/* JADX INFO: loaded from: classes.dex */
public final class wb implements p5 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final SecretKey f6139a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final byte[] f6140b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final byte[] f6141c;

    public wb(byte[] bArr) throws GeneralSecurityException {
        dc.a(bArr.length);
        SecretKeySpec secretKeySpec = new SecretKeySpec(bArr, "AES");
        this.f6139a = secretKeySpec;
        Cipher cipherB = b();
        cipherB.init(1, secretKeySpec);
        byte[] bArrA = za.a(cipherB.doFinal(new byte[16]));
        this.f6140b = bArrA;
        this.f6141c = za.a(bArrA);
    }

    private static Cipher b() throws GeneralSecurityException {
        return lb.f5957e.a("AES/ECB/NoPadding");
    }

    @Override // com.google.android.gms.internal.p000firebaseauthapi.p5
    public final byte[] a(byte[] bArr, int i) throws GeneralSecurityException {
        byte[] bArrE;
        if (i > 16) {
            throw new InvalidAlgorithmParameterException("outputLength too large, max is 16 bytes");
        }
        Cipher cipherB = b();
        cipherB.init(1, this.f6139a);
        int length = bArr.length;
        double d2 = length;
        Double.isNaN(d2);
        int iMax = Math.max(1, (int) Math.ceil(d2 / 16.0d));
        if (iMax * 16 == length) {
            bArrE = ab.c(bArr, (iMax - 1) * 16, this.f6140b, 0, 16);
        } else {
            byte[] bArrCopyOfRange = Arrays.copyOfRange(bArr, (iMax - 1) * 16, length);
            int length2 = bArrCopyOfRange.length;
            if (length2 >= 16) {
                throw new IllegalArgumentException("x must be smaller than a block.");
            }
            byte[] bArrCopyOf = Arrays.copyOf(bArrCopyOfRange, 16);
            bArrCopyOf[length2] = -128;
            bArrE = ab.e(bArrCopyOf, this.f6141c);
        }
        byte[] bArrDoFinal = new byte[16];
        for (int i2 = 0; i2 < iMax - 1; i2++) {
            bArrDoFinal = cipherB.doFinal(ab.c(bArrDoFinal, 0, bArr, i2 * 16, 16));
        }
        return Arrays.copyOf(cipherB.doFinal(ab.e(bArrE, bArrDoFinal)), i);
    }
}
