package org.apache.http.j0;

import java.io.Serializable;

/* JADX INFO: compiled from: ByteArrayBuffer.java */
/* JADX INFO: loaded from: classes2.dex */
public final class c implements Serializable {
    private static final long serialVersionUID = 4359112959524048036L;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private byte[] f12795f;
    private int g;

    public c(int i) {
        a.g(i, "Buffer capacity");
        this.f12795f = new byte[i];
    }

    private void i(int i) {
        byte[] bArr = new byte[Math.max(this.f12795f.length << 1, i)];
        System.arraycopy(this.f12795f, 0, bArr, 0, this.g);
        this.f12795f = bArr;
    }

    public void a(int i) {
        int i2 = this.g + 1;
        if (i2 > this.f12795f.length) {
            i(i2);
        }
        this.f12795f[this.g] = (byte) i;
        this.g = i2;
    }

    public void b(d dVar, int i, int i2) {
        if (dVar == null) {
            return;
        }
        d(dVar.g(), i, i2);
    }

    public void c(byte[] bArr, int i, int i2) {
        int i3;
        if (bArr == null) {
            return;
        }
        if (i < 0 || i > bArr.length || i2 < 0 || (i3 = i + i2) < 0 || i3 > bArr.length) {
            throw new IndexOutOfBoundsException("off: " + i + " len: " + i2 + " b.length: " + bArr.length);
        }
        if (i2 == 0) {
            return;
        }
        int i4 = this.g + i2;
        if (i4 > this.f12795f.length) {
            i(i4);
        }
        System.arraycopy(bArr, i, this.f12795f, this.g, i2);
        this.g = i4;
    }

    public void d(char[] cArr, int i, int i2) {
        int i3;
        if (cArr == null) {
            return;
        }
        if (i < 0 || i > cArr.length || i2 < 0 || (i3 = i + i2) < 0 || i3 > cArr.length) {
            throw new IndexOutOfBoundsException("off: " + i + " len: " + i2 + " b.length: " + cArr.length);
        }
        if (i2 == 0) {
            return;
        }
        int i4 = this.g;
        int i5 = i2 + i4;
        if (i5 > this.f12795f.length) {
            i(i5);
        }
        while (i4 < i5) {
            this.f12795f[i4] = (byte) cArr[i];
            i++;
            i4++;
        }
        this.g = i5;
    }

    public byte[] e() {
        return this.f12795f;
    }

    public int f(int i) {
        return this.f12795f[i];
    }

    public int g() {
        return this.f12795f.length;
    }

    public void h() {
        this.g = 0;
    }

    public boolean j() {
        return this.g == 0;
    }

    public boolean k() {
        return this.g == this.f12795f.length;
    }

    public int l() {
        return this.g;
    }
}
