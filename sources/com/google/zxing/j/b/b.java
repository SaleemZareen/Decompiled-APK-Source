package com.google.zxing.j.b;

/* JADX INFO: compiled from: BarcodeRow.java */
/* JADX INFO: loaded from: classes.dex */
final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final byte[] f9963a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f9964b = 0;

    b(int i) {
        this.f9963a = new byte[i];
    }

    private void c(int i, boolean z) {
        this.f9963a[i] = z ? (byte) 1 : (byte) 0;
    }

    void a(boolean z, int i) {
        for (int i2 = 0; i2 < i; i2++) {
            int i3 = this.f9964b;
            this.f9964b = i3 + 1;
            c(i3, z);
        }
    }

    byte[] b(int i) {
        int length = this.f9963a.length * i;
        byte[] bArr = new byte[length];
        for (int i2 = 0; i2 < length; i2++) {
            bArr[i2] = this.f9963a[i2 / i];
        }
        return bArr;
    }
}
