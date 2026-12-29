package com.fasterxml.jackson.core.o;

import java.io.OutputStream;
import java.util.LinkedList;

/* JADX INFO: compiled from: ByteArrayBuilder.java */
/* JADX INFO: loaded from: classes.dex */
public final class c extends OutputStream {
    public static final byte[] j = new byte[0];

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final LinkedList<byte[]> f4326f;
    private int g;
    private byte[] h;
    private int i;

    public c(a aVar) {
        this(aVar, 500);
    }

    private void a() {
        int length = this.g + this.h.length;
        if (length < 0) {
            throw new IllegalStateException("Maximum Java array size (2GB) exceeded by `ByteArrayBuilder`");
        }
        this.g = length;
        int iMax = Math.max(length >> 1, com.android.volley.o.k.DEFAULT_IMAGE_TIMEOUT_MS);
        if (iMax > 262144) {
            iMax = 262144;
        }
        this.f4326f.add(this.h);
        this.h = new byte[iMax];
        this.i = 0;
    }

    public void b(int i) {
        if (this.i >= this.h.length) {
            a();
        }
        byte[] bArr = this.h;
        int i2 = this.i;
        this.i = i2 + 1;
        bArr[i2] = (byte) i;
    }

    @Override // java.io.OutputStream, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
    }

    public byte[] d(int i) {
        this.i = i;
        return i();
    }

    public byte[] f() {
        a();
        return this.h;
    }

    @Override // java.io.OutputStream, java.io.Flushable
    public void flush() {
    }

    public void g() {
        this.g = 0;
        this.i = 0;
        if (this.f4326f.isEmpty()) {
            return;
        }
        this.f4326f.clear();
    }

    public byte[] h() {
        g();
        return this.h;
    }

    public byte[] i() {
        int i = this.g + this.i;
        if (i == 0) {
            return j;
        }
        byte[] bArr = new byte[i];
        int i2 = 0;
        for (byte[] bArr2 : this.f4326f) {
            int length = bArr2.length;
            System.arraycopy(bArr2, 0, bArr, i2, length);
            i2 += length;
        }
        System.arraycopy(this.h, 0, bArr, i2, this.i);
        int i3 = i2 + this.i;
        if (i3 == i) {
            if (!this.f4326f.isEmpty()) {
                g();
            }
            return bArr;
        }
        throw new RuntimeException("Internal error: total len assumed to be " + i + ", copied " + i3 + " bytes");
    }

    @Override // java.io.OutputStream
    public void write(byte[] bArr) {
        write(bArr, 0, bArr.length);
    }

    public c(a aVar, int i) {
        this.f4326f = new LinkedList<>();
        this.h = aVar == null ? new byte[i] : aVar.a(2);
    }

    @Override // java.io.OutputStream
    public void write(byte[] bArr, int i, int i2) {
        while (true) {
            int iMin = Math.min(this.h.length - this.i, i2);
            if (iMin > 0) {
                System.arraycopy(bArr, i, this.h, this.i, iMin);
                i += iMin;
                this.i += iMin;
                i2 -= iMin;
            }
            if (i2 <= 0) {
                return;
            } else {
                a();
            }
        }
    }

    @Override // java.io.OutputStream
    public void write(int i) {
        b(i);
    }
}
