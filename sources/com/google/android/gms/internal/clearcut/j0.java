package com.google.android.gms.internal.clearcut;

/* JADX INFO: loaded from: classes.dex */
public abstract class j0 {
    private j0() {
    }

    public static long a(long j) {
        return (-(j & 1)) ^ (j >>> 1);
    }

    static j0 b(byte[] bArr, int i, int i2, boolean z) {
        l0 l0Var = new l0(bArr, 0, i2, false);
        try {
            l0Var.d(i2);
            return l0Var;
        } catch (zzco e2) {
            throw new IllegalArgumentException(e2);
        }
    }

    public static int e(int i) {
        return (-(i & 1)) ^ (i >>> 1);
    }

    public abstract int c();

    public abstract int d(int i) throws zzco;
}
