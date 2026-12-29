package com.google.zxing.common.reedsolomon;

import androidx.recyclerview.widget.RecyclerView;

/* JADX INFO: compiled from: GenericGF.java */
/* JADX INFO: loaded from: classes.dex */
public final class a {
    public static final a g = new a(4201, RecyclerView.l.FLAG_APPEARED_IN_PRE_LAYOUT, 1);
    public static final a h = new a(1033, 1024, 1);
    public static final a i = new a(67, 64, 1);
    public static final a j = new a(19, 16, 1);
    public static final a k = new a(285, 256, 0);
    public static final a l = new a(301, 256, 1);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int[] f9885a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int[] f9886b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final b f9887c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final int f9888d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final int f9889e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final int f9890f;

    public a(int i2, int i3, int i4) {
        this.f9889e = i2;
        this.f9888d = i3;
        this.f9890f = i4;
        this.f9885a = new int[i3];
        this.f9886b = new int[i3];
        int i5 = 1;
        for (int i6 = 0; i6 < i3; i6++) {
            this.f9885a[i6] = i5;
            i5 <<= 1;
            if (i5 >= i3) {
                i5 = (i5 ^ i2) & (i3 - 1);
            }
        }
        for (int i7 = 0; i7 < i3 - 1; i7++) {
            this.f9886b[this.f9885a[i7]] = i7;
        }
        this.f9887c = new b(this, new int[]{0});
        new b(this, new int[]{1});
    }

    static int a(int i2, int i3) {
        return i2 ^ i3;
    }

    b b(int i2, int i3) {
        if (i2 < 0) {
            throw new IllegalArgumentException();
        }
        if (i3 == 0) {
            return this.f9887c;
        }
        int[] iArr = new int[i2 + 1];
        iArr[0] = i3;
        return new b(this, iArr);
    }

    int c(int i2) {
        return this.f9885a[i2];
    }

    public int d() {
        return this.f9890f;
    }

    b e() {
        return this.f9887c;
    }

    int f(int i2) {
        if (i2 != 0) {
            return this.f9885a[(this.f9888d - this.f9886b[i2]) - 1];
        }
        throw new ArithmeticException();
    }

    int g(int i2) {
        if (i2 != 0) {
            return this.f9886b[i2];
        }
        throw new IllegalArgumentException();
    }

    int h(int i2, int i3) {
        if (i2 == 0 || i3 == 0) {
            return 0;
        }
        int[] iArr = this.f9885a;
        int[] iArr2 = this.f9886b;
        return iArr[(iArr2[i2] + iArr2[i3]) % (this.f9888d - 1)];
    }

    public String toString() {
        return "GF(0x" + Integer.toHexString(this.f9889e) + ',' + this.f9888d + ')';
    }
}
