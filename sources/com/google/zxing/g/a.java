package com.google.zxing.g;

import java.util.Arrays;

/* JADX INFO: compiled from: BitArray.java */
/* JADX INFO: loaded from: classes.dex */
public final class a implements Cloneable {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private int[] f9914f;
    private int g;

    public a() {
        this.g = 0;
        this.f9914f = new int[1];
    }

    private void g(int i) {
        if (i > (this.f9914f.length << 5)) {
            int[] iArrL = l(i);
            int[] iArr = this.f9914f;
            System.arraycopy(iArr, 0, iArrL, 0, iArr.length);
            this.f9914f = iArrL;
        }
    }

    private static int[] l(int i) {
        return new int[(i + 31) / 32];
    }

    public void a(boolean z) {
        g(this.g + 1);
        if (z) {
            int[] iArr = this.f9914f;
            int i = this.g;
            int i2 = i / 32;
            iArr[i2] = (1 << (i & 31)) | iArr[i2];
        }
        this.g++;
    }

    public void c(a aVar) {
        int i = aVar.g;
        g(this.g + i);
        for (int i2 = 0; i2 < i; i2++) {
            a(aVar.h(i2));
        }
    }

    public void d(int i, int i2) {
        if (i2 < 0 || i2 > 32) {
            throw new IllegalArgumentException("Num bits must be between 0 and 32");
        }
        g(this.g + i2);
        while (i2 > 0) {
            boolean z = true;
            if (((i >> (i2 - 1)) & 1) != 1) {
                z = false;
            }
            a(z);
            i2--;
        }
    }

    /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
    public a clone() {
        return new a((int[]) this.f9914f.clone(), this.g);
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return this.g == aVar.g && Arrays.equals(this.f9914f, aVar.f9914f);
    }

    public boolean h(int i) {
        return ((1 << (i & 31)) & this.f9914f[i / 32]) != 0;
    }

    public int hashCode() {
        return (this.g * 31) + Arrays.hashCode(this.f9914f);
    }

    public int i() {
        return this.g;
    }

    public int k() {
        return (this.g + 7) / 8;
    }

    public void m(int i, byte[] bArr, int i2, int i3) {
        for (int i4 = 0; i4 < i3; i4++) {
            int i5 = 0;
            for (int i6 = 0; i6 < 8; i6++) {
                if (h(i)) {
                    i5 |= 1 << (7 - i6);
                }
                i++;
            }
            bArr[i2 + i4] = (byte) i5;
        }
    }

    public void p(a aVar) {
        if (this.g != aVar.g) {
            throw new IllegalArgumentException("Sizes don't match");
        }
        int i = 0;
        while (true) {
            int[] iArr = this.f9914f;
            if (i >= iArr.length) {
                return;
            }
            iArr[i] = iArr[i] ^ aVar.f9914f[i];
            i++;
        }
    }

    public String toString() {
        int i = this.g;
        StringBuilder sb = new StringBuilder(i + (i / 8) + 1);
        for (int i2 = 0; i2 < this.g; i2++) {
            if ((i2 & 7) == 0) {
                sb.append(' ');
            }
            sb.append(h(i2) ? 'X' : '.');
        }
        return sb.toString();
    }

    a(int[] iArr, int i) {
        this.f9914f = iArr;
        this.g = i;
    }
}
