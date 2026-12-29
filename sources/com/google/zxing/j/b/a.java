package com.google.zxing.j.b;

import java.lang.reflect.Array;

/* JADX INFO: compiled from: BarcodeMatrix.java */
/* JADX INFO: loaded from: classes.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final b[] f9959a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f9960b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f9961c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final int f9962d;

    a(int i, int i2) {
        b[] bVarArr = new b[i];
        this.f9959a = bVarArr;
        int length = bVarArr.length;
        for (int i3 = 0; i3 < length; i3++) {
            this.f9959a[i3] = new b(((i2 + 4) * 17) + 1);
        }
        this.f9962d = i2 * 17;
        this.f9961c = i;
        this.f9960b = -1;
    }

    b a() {
        return this.f9959a[this.f9960b];
    }

    public byte[][] b(int i, int i2) {
        byte[][] bArr = (byte[][]) Array.newInstance((Class<?>) byte.class, this.f9961c * i2, this.f9962d * i);
        int i3 = this.f9961c * i2;
        for (int i4 = 0; i4 < i3; i4++) {
            bArr[(i3 - i4) - 1] = this.f9959a[i4 / i2].b(i);
        }
        return bArr;
    }

    void c() {
        this.f9960b++;
    }
}
