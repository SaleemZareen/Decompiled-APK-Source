package com.google.android.gms.internal.drive;

/* JADX INFO: loaded from: classes.dex */
public abstract class i3 {
    private i3() {
    }

    static i3 a(byte[] bArr, int i, int i2, boolean z) {
        k3 k3Var = new k3(bArr, 0, i2, false);
        try {
            k3Var.c(i2);
            return k3Var;
        } catch (zzkq e2) {
            throw new IllegalArgumentException(e2);
        }
    }

    public abstract int b();

    public abstract int c(int i) throws zzkq;
}
