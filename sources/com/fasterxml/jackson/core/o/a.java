package com.fasterxml.jackson.core.o;

/* JADX INFO: compiled from: BufferRecycler.java */
/* JADX INFO: loaded from: classes.dex */
public class a {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final int[] f4319c = {8000, 8000, 2000, 2000};

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final int[] f4320d = {4000, 4000, 200, 200};

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected final byte[][] f4321a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    protected final char[][] f4322b;

    public a() {
        this(4, 4);
    }

    public final byte[] a(int i) {
        return b(i, 0);
    }

    public byte[] b(int i, int i2) {
        int iF = f(i);
        if (i2 < iF) {
            i2 = iF;
        }
        byte[][] bArr = this.f4321a;
        byte[] bArr2 = bArr[i];
        if (bArr2 == null || bArr2.length < i2) {
            return e(i2);
        }
        bArr[i] = null;
        return bArr2;
    }

    public final char[] c(int i) {
        return d(i, 0);
    }

    public char[] d(int i, int i2) {
        int iH = h(i);
        if (i2 < iH) {
            i2 = iH;
        }
        char[][] cArr = this.f4322b;
        char[] cArr2 = cArr[i];
        if (cArr2 == null || cArr2.length < i2) {
            return g(i2);
        }
        cArr[i] = null;
        return cArr2;
    }

    protected byte[] e(int i) {
        return new byte[i];
    }

    protected int f(int i) {
        return f4319c[i];
    }

    protected char[] g(int i) {
        return new char[i];
    }

    protected int h(int i) {
        return f4320d[i];
    }

    public void i(int i, byte[] bArr) {
        this.f4321a[i] = bArr;
    }

    public void j(int i, char[] cArr) {
        this.f4322b[i] = cArr;
    }

    protected a(int i, int i2) {
        this.f4321a = new byte[i][];
        this.f4322b = new char[i2][];
    }
}
