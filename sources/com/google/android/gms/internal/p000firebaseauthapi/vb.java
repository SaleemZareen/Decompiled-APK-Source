package com.google.android.gms.internal.p000firebaseauthapi;

import java.util.Arrays;

/* JADX INFO: compiled from: com.google.firebase:firebase-auth@@20.0.1 */
/* JADX INFO: loaded from: classes.dex */
final class vb {
    static byte[] a(byte[] bArr, byte[] bArr2) {
        if (bArr.length != 32) {
            throw new IllegalArgumentException("The key length in bytes must be 32.");
        }
        long jC = c(bArr, 0, 0);
        int i = 2;
        long jC2 = c(bArr, 3, 2) & 67108611;
        long jC3 = c(bArr, 6, 4) & 67092735;
        long jC4 = c(bArr, 9, 6) & 66076671;
        long jC5 = c(bArr, 12, 8) & 1048575;
        long j = jC2 * 5;
        long j2 = jC3 * 5;
        long j3 = jC4 * 5;
        long j4 = jC5 * 5;
        int i2 = 17;
        byte[] bArr3 = new byte[17];
        long j5 = 0;
        long j6 = 0;
        long j7 = 0;
        long j8 = 0;
        long j9 = 0;
        int i3 = 0;
        while (true) {
            int length = bArr2.length;
            if (i3 >= length) {
                long j10 = j5 + (j6 >> 26);
                long j11 = j10 & 67108863;
                long j12 = j7 + (j10 >> 26);
                long j13 = j12 & 67108863;
                long j14 = j8 + (j12 >> 26);
                long j15 = j14 & 67108863;
                long j16 = j9 + ((j14 >> 26) * 5);
                long j17 = j16 & 67108863;
                long j18 = (j6 & 67108863) + (j16 >> 26);
                long j19 = j17 + 5;
                long j20 = (j19 >> 26) + j18;
                long j21 = j11 + (j20 >> 26);
                long j22 = j13 + (j21 >> 26);
                long j23 = (j15 + (j22 >> 26)) - 67108864;
                long j24 = j23 >> 63;
                long j25 = j24 ^ (-1);
                long j26 = (j18 & j24) | (j20 & 67108863 & j25);
                long j27 = (j11 & j24) | (j21 & 67108863 & j25);
                long j28 = (j13 & j24) | (j22 & 67108863 & j25);
                long jB = (((j17 & j24) | (j19 & 67108863 & j25) | (j26 << 26)) & 4294967295L) + b(bArr, 16);
                long jB2 = (((j26 >> 6) | (j27 << 20)) & 4294967295L) + b(bArr, 20) + (jB >> 32);
                long jB3 = (((j27 >> 12) | (j28 << 14)) & 4294967295L) + b(bArr, 24) + (jB2 >> 32);
                long jB4 = b(bArr, 28);
                byte[] bArr4 = new byte[16];
                d(bArr4, jB & 4294967295L, 0);
                d(bArr4, jB2 & 4294967295L, 4);
                d(bArr4, jB3 & 4294967295L, 8);
                d(bArr4, ((((j28 >> 18) | (((j15 & j24) | (j23 & j25)) << 8)) & 4294967295L) + jB4 + (jB3 >> 32)) & 4294967295L, 12);
                return bArr4;
            }
            int iMin = Math.min(16, length - i3);
            System.arraycopy(bArr2, i3, bArr3, 0, iMin);
            bArr3[iMin] = 1;
            if (iMin != 16) {
                Arrays.fill(bArr3, iMin + 1, i2, (byte) 0);
            }
            long jC6 = j9 + c(bArr3, 0, 0);
            long jC7 = j6 + c(bArr3, 3, i);
            long jC8 = j5 + c(bArr3, 6, 4);
            long jC9 = j7 + c(bArr3, 9, 6);
            long jC10 = j8 + (c(bArr3, 12, 8) | ((long) (bArr3[16] << 24)));
            long j29 = (jC6 * jC) + (jC7 * j4) + (jC8 * j3) + (jC9 * j2) + (jC10 * j);
            long j30 = (jC6 * jC2) + (jC7 * jC) + (jC8 * j4) + (jC9 * j3) + (jC10 * j2) + (j29 >> 26);
            long j31 = (jC6 * jC3) + (jC7 * jC2) + (jC8 * jC) + (jC9 * j4) + (jC10 * j3) + (j30 >> 26);
            long j32 = (jC6 * jC4) + (jC7 * jC3) + (jC8 * jC2) + (jC9 * jC) + (jC10 * j4) + (j31 >> 26);
            long j33 = (jC6 * jC5) + (jC7 * jC4) + (jC8 * jC3) + (jC9 * jC2) + (jC10 * jC) + (j32 >> 26);
            j8 = j33 & 67108863;
            long j34 = (j29 & 67108863) + ((j33 >> 26) * 5);
            j9 = j34 & 67108863;
            j6 = (j30 & 67108863) + (j34 >> 26);
            i3 += 16;
            j7 = j32 & 67108863;
            j5 = j31 & 67108863;
            i2 = 17;
            i = 2;
        }
    }

    private static long b(byte[] bArr, int i) {
        return ((long) (((bArr[i + 3] & 255) << 24) | (bArr[i] & 255) | ((bArr[i + 1] & 255) << 8) | ((bArr[i + 2] & 255) << 16))) & 4294967295L;
    }

    private static long c(byte[] bArr, int i, int i2) {
        return (b(bArr, i) >> i2) & 67108863;
    }

    private static void d(byte[] bArr, long j, int i) {
        int i2 = 0;
        while (i2 < 4) {
            bArr[i + i2] = (byte) (255 & j);
            i2++;
            j >>= 8;
        }
    }
}
