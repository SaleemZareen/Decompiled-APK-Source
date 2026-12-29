package com.google.android.gms.internal.vision;

/* JADX INFO: compiled from: com.google.android.gms:play-services-vision-common@@19.1.3 */
/* JADX INFO: loaded from: classes.dex */
public abstract class j1 {
    private j1() {
    }

    public static long a(long j) {
        return (-(j & 1)) ^ (j >>> 1);
    }

    static j1 b(byte[] bArr, int i, int i2, boolean z) {
        k1 k1Var = new k1(bArr, i2);
        try {
            k1Var.c(i2);
            return k1Var;
        } catch (zzjk e2) {
            throw new IllegalArgumentException(e2);
        }
    }

    public static int d(int i) {
        return (-(i & 1)) ^ (i >>> 1);
    }

    public abstract int c(int i) throws zzjk;

    public abstract int e();
}
