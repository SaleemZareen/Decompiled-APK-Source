package com.google.zxing.g;

import java.util.Arrays;

/* JADX INFO: compiled from: BitMatrix.java */
/* JADX INFO: loaded from: classes.dex */
public final class b implements Cloneable {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final int f9915f;
    private final int g;
    private final int h;
    private final int[] i;

    public b(int i) {
        this(i, i);
    }

    private String a(String str, String str2, String str3) {
        StringBuilder sb = new StringBuilder(this.g * (this.f9915f + 1));
        for (int i = 0; i < this.g; i++) {
            for (int i2 = 0; i2 < this.f9915f; i2++) {
                sb.append(e(i2, i) ? str : str2);
            }
            sb.append(str3);
        }
        return sb.toString();
    }

    public void c() {
        int length = this.i.length;
        for (int i = 0; i < length; i++) {
            this.i[i] = 0;
        }
    }

    /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
    public b clone() {
        return new b(this.f9915f, this.g, this.h, (int[]) this.i.clone());
    }

    public boolean e(int i, int i2) {
        return ((this.i[(i2 * this.h) + (i / 32)] >>> (i & 31)) & 1) != 0;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof b)) {
            return false;
        }
        b bVar = (b) obj;
        return this.f9915f == bVar.f9915f && this.g == bVar.g && this.h == bVar.h && Arrays.equals(this.i, bVar.i);
    }

    public int g() {
        return this.g;
    }

    public int h() {
        return this.f9915f;
    }

    public int hashCode() {
        int i = this.f9915f;
        return (((((((i * 31) + i) * 31) + this.g) * 31) + this.h) * 31) + Arrays.hashCode(this.i);
    }

    public void i(int i, int i2) {
        int i3 = (i2 * this.h) + (i / 32);
        int[] iArr = this.i;
        iArr[i3] = (1 << (i & 31)) | iArr[i3];
    }

    public void k(int i, int i2, int i3, int i4) {
        if (i2 < 0 || i < 0) {
            throw new IllegalArgumentException("Left and top must be nonnegative");
        }
        if (i4 <= 0 || i3 <= 0) {
            throw new IllegalArgumentException("Height and width must be at least 1");
        }
        int i5 = i3 + i;
        int i6 = i4 + i2;
        if (i6 > this.g || i5 > this.f9915f) {
            throw new IllegalArgumentException("The region must fit inside the matrix");
        }
        while (i2 < i6) {
            int i7 = this.h * i2;
            for (int i8 = i; i8 < i5; i8++) {
                int[] iArr = this.i;
                int i9 = (i8 / 32) + i7;
                iArr[i9] = iArr[i9] | (1 << (i8 & 31));
            }
            i2++;
        }
    }

    public String l(String str, String str2) {
        return a(str, str2, "\n");
    }

    public String toString() {
        return l("X ", "  ");
    }

    public b(int i, int i2) {
        if (i <= 0 || i2 <= 0) {
            throw new IllegalArgumentException("Both dimensions must be greater than 0");
        }
        this.f9915f = i;
        this.g = i2;
        int i3 = (i + 31) / 32;
        this.h = i3;
        this.i = new int[i3 * i2];
    }

    private b(int i, int i2, int i3, int[] iArr) {
        this.f9915f = i;
        this.g = i2;
        this.h = i3;
        this.i = iArr;
    }
}
