package org.apache.commons.codec.b;

import java.util.Arrays;

/* JADX INFO: compiled from: BaseNCodec.java */
/* JADX INFO: loaded from: classes2.dex */
public abstract class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected final byte f12387a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f12388b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f12389c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    protected final int f12390d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final int f12391e;

    /* JADX INFO: compiled from: BaseNCodec.java */
    static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f12392a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        long f12393b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        byte[] f12394c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        int f12395d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        int f12396e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        boolean f12397f;
        int g;
        int h;

        a() {
        }

        public String toString() {
            return String.format("%s[buffer=%s, currentLinePos=%s, eof=%s, ibitWorkArea=%s, lbitWorkArea=%s, modulus=%s, pos=%s, readPos=%s]", a.class.getSimpleName(), Arrays.toString(this.f12394c), Integer.valueOf(this.g), Boolean.valueOf(this.f12397f), Integer.valueOf(this.f12392a), Long.valueOf(this.f12393b), Integer.valueOf(this.h), Integer.valueOf(this.f12395d), Integer.valueOf(this.f12396e));
        }
    }

    protected b(int i, int i2, int i3, int i4) {
        this(i, i2, i3, i4, (byte) 61);
    }

    private byte[] l(a aVar) {
        byte[] bArr = aVar.f12394c;
        if (bArr == null) {
            aVar.f12394c = new byte[h()];
            aVar.f12395d = 0;
            aVar.f12396e = 0;
        } else {
            byte[] bArr2 = new byte[bArr.length * 2];
            System.arraycopy(bArr, 0, bArr2, 0, bArr.length);
            aVar.f12394c = bArr2;
        }
        return aVar.f12394c;
    }

    int a(a aVar) {
        if (aVar.f12394c != null) {
            return aVar.f12395d - aVar.f12396e;
        }
        return 0;
    }

    protected boolean b(byte[] bArr) {
        if (bArr == null) {
            return false;
        }
        for (byte b2 : bArr) {
            if (this.f12387a == b2 || j(b2)) {
                return true;
            }
        }
        return false;
    }

    abstract void c(byte[] bArr, int i, int i2, a aVar);

    public byte[] d(byte[] bArr) {
        if (bArr == null || bArr.length == 0) {
            return bArr;
        }
        a aVar = new a();
        c(bArr, 0, bArr.length, aVar);
        c(bArr, 0, -1, aVar);
        int i = aVar.f12395d;
        byte[] bArr2 = new byte[i];
        k(bArr2, 0, i, aVar);
        return bArr2;
    }

    abstract void e(byte[] bArr, int i, int i2, a aVar);

    public byte[] f(byte[] bArr) {
        if (bArr == null || bArr.length == 0) {
            return bArr;
        }
        a aVar = new a();
        e(bArr, 0, bArr.length, aVar);
        e(bArr, 0, -1, aVar);
        int i = aVar.f12395d - aVar.f12396e;
        byte[] bArr2 = new byte[i];
        k(bArr2, 0, i, aVar);
        return bArr2;
    }

    protected byte[] g(int i, a aVar) {
        byte[] bArr = aVar.f12394c;
        return (bArr == null || bArr.length < aVar.f12395d + i) ? l(aVar) : bArr;
    }

    protected int h() {
        return 8192;
    }

    public long i(byte[] bArr) {
        int length = bArr.length;
        int i = this.f12388b;
        long j = ((long) (((length + i) - 1) / i)) * ((long) this.f12389c);
        int i2 = this.f12390d;
        return i2 > 0 ? j + ((((((long) i2) + j) - 1) / ((long) i2)) * ((long) this.f12391e)) : j;
    }

    protected abstract boolean j(byte b2);

    int k(byte[] bArr, int i, int i2, a aVar) {
        if (aVar.f12394c == null) {
            return aVar.f12397f ? -1 : 0;
        }
        int iMin = Math.min(a(aVar), i2);
        System.arraycopy(aVar.f12394c, aVar.f12396e, bArr, i, iMin);
        int i3 = aVar.f12396e + iMin;
        aVar.f12396e = i3;
        if (i3 >= aVar.f12395d) {
            aVar.f12394c = null;
        }
        return iMin;
    }

    protected b(int i, int i2, int i3, int i4, byte b2) {
        this.f12388b = i;
        this.f12389c = i2;
        this.f12390d = i3 > 0 && i4 > 0 ? (i3 / i2) * i2 : 0;
        this.f12391e = i4;
        this.f12387a = b2;
    }
}
