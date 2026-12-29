package com.google.android.gms.internal.p000firebaseauthapi;

import java.security.GeneralSecurityException;
import java.util.Arrays;
import javax.crypto.AEADBadTagException;
import javax.crypto.BadPaddingException;
import javax.crypto.Cipher;
import javax.crypto.IllegalBlockSizeException;
import javax.crypto.spec.IvParameterSpec;
import javax.crypto.spec.SecretKeySpec;

/* JADX INFO: compiled from: com.google.firebase:firebase-auth@@20.0.1 */
/* JADX INFO: loaded from: classes.dex */
public final class wa implements r1 {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final ThreadLocal<Cipher> f6133e = new ua();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final ThreadLocal<Cipher> f6134f = new va();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final byte[] f6135a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final byte[] f6136b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final SecretKeySpec f6137c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final int f6138d;

    public wa(byte[] bArr, int i) throws GeneralSecurityException {
        if (i != 12 && i != 16) {
            throw new IllegalArgumentException("IV size should be either 12 or 16 bytes");
        }
        this.f6138d = i;
        dc.a(bArr.length);
        SecretKeySpec secretKeySpec = new SecretKeySpec(bArr, "AES");
        this.f6137c = secretKeySpec;
        Cipher cipher = f6133e.get();
        cipher.init(1, secretKeySpec);
        byte[] bArrD = d(cipher.doFinal(new byte[16]));
        this.f6135a = bArrD;
        this.f6136b = d(bArrD);
    }

    private static byte[] c(byte[] bArr, byte[] bArr2) {
        int length = bArr.length;
        byte[] bArr3 = new byte[length];
        for (int i = 0; i < length; i++) {
            bArr3[i] = (byte) (bArr[i] ^ bArr2[i]);
        }
        return bArr3;
    }

    private static byte[] d(byte[] bArr) {
        byte[] bArr2 = new byte[16];
        int i = 0;
        while (i < 15) {
            byte b2 = bArr[i];
            int i2 = i + 1;
            bArr2[i] = (byte) (((b2 + b2) ^ ((bArr[i2] & 255) >>> 7)) & 255);
            i = i2;
        }
        byte b3 = bArr[15];
        bArr2[15] = (byte) ((b3 + b3) ^ ((bArr[0] & 128) != 0 ? 135 : 0));
        return bArr2;
    }

    private final byte[] e(Cipher cipher, int i, byte[] bArr, int i2, int i3) throws BadPaddingException, IllegalBlockSizeException {
        int length;
        byte[] bArrC;
        byte[] bArr2 = new byte[16];
        bArr2[15] = (byte) i;
        if (i3 == 0) {
            return cipher.doFinal(c(bArr2, this.f6135a));
        }
        byte[] bArrDoFinal = cipher.doFinal(bArr2);
        int i4 = 0;
        int i5 = 0;
        while (i3 - i5 > 16) {
            for (int i6 = 0; i6 < 16; i6++) {
                bArrDoFinal[i6] = (byte) (bArrDoFinal[i6] ^ bArr[(i2 + i5) + i6]);
            }
            bArrDoFinal = cipher.doFinal(bArrDoFinal);
            i5 += 16;
        }
        byte[] bArrCopyOfRange = Arrays.copyOfRange(bArr, i5 + i2, i2 + i3);
        if (bArrCopyOfRange.length == 16) {
            bArrC = c(bArrCopyOfRange, this.f6135a);
        } else {
            byte[] bArrCopyOf = Arrays.copyOf(this.f6136b, 16);
            while (true) {
                length = bArrCopyOfRange.length;
                if (i4 >= length) {
                    break;
                }
                bArrCopyOf[i4] = (byte) (bArrCopyOf[i4] ^ bArrCopyOfRange[i4]);
                i4++;
            }
            bArrCopyOf[length] = (byte) (bArrCopyOf[length] ^ 128);
            bArrC = bArrCopyOf;
        }
        return cipher.doFinal(c(bArrDoFinal, bArrC));
    }

    @Override // com.google.android.gms.internal.p000firebaseauthapi.r1
    public final byte[] a(byte[] bArr, byte[] bArr2) throws GeneralSecurityException {
        throw null;
    }

    @Override // com.google.android.gms.internal.p000firebaseauthapi.r1
    public final byte[] b(byte[] bArr, byte[] bArr2) throws GeneralSecurityException {
        int length = bArr.length;
        int i = (length - this.f6138d) - 16;
        if (i < 0) {
            throw new GeneralSecurityException("ciphertext too short");
        }
        Cipher cipher = f6133e.get();
        cipher.init(1, this.f6137c);
        byte[] bArrE = e(cipher, 0, bArr, 0, this.f6138d);
        byte[] bArrE2 = e(cipher, 1, bArr2, 0, bArr2.length);
        byte[] bArrE3 = e(cipher, 2, bArr, this.f6138d, i);
        int i2 = length - 16;
        byte b2 = 0;
        for (int i3 = 0; i3 < 16; i3++) {
            b2 = (byte) (b2 | (((bArr[i2 + i3] ^ bArrE2[i3]) ^ bArrE[i3]) ^ bArrE3[i3]));
        }
        if (b2 != 0) {
            throw new AEADBadTagException("tag mismatch");
        }
        Cipher cipher2 = f6134f.get();
        cipher2.init(1, this.f6137c, new IvParameterSpec(bArrE));
        return cipher2.doFinal(bArr, this.f6138d, i);
    }
}
