package com.fasterxml.jackson.core.io;

import java.io.IOException;
import java.io.InputStream;

/* JADX INFO: compiled from: MergedStream.java */
/* JADX INFO: loaded from: classes.dex */
public final class f extends InputStream {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final c f4264f;
    private final InputStream g;
    private byte[] h;
    private int i;
    private final int j;

    public f(c cVar, InputStream inputStream, byte[] bArr, int i, int i2) {
        this.f4264f = cVar;
        this.g = inputStream;
        this.h = bArr;
        this.i = i;
        this.j = i2;
    }

    private void a() {
        byte[] bArr = this.h;
        if (bArr != null) {
            this.h = null;
            c cVar = this.f4264f;
            if (cVar != null) {
                cVar.o(bArr);
            }
        }
    }

    @Override // java.io.InputStream
    public int available() throws IOException {
        return this.h != null ? this.j - this.i : this.g.available();
    }

    @Override // java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        a();
        this.g.close();
    }

    @Override // java.io.InputStream
    public void mark(int i) {
        if (this.h == null) {
            this.g.mark(i);
        }
    }

    @Override // java.io.InputStream
    public boolean markSupported() {
        return this.h == null && this.g.markSupported();
    }

    @Override // java.io.InputStream
    public int read() throws IOException {
        byte[] bArr = this.h;
        if (bArr == null) {
            return this.g.read();
        }
        int i = this.i;
        int i2 = i + 1;
        this.i = i2;
        int i3 = bArr[i] & 255;
        if (i2 >= this.j) {
            a();
        }
        return i3;
    }

    @Override // java.io.InputStream
    public void reset() throws IOException {
        if (this.h == null) {
            this.g.reset();
        }
    }

    @Override // java.io.InputStream
    public long skip(long j) throws IOException {
        long j2;
        if (this.h != null) {
            int i = this.j;
            int i2 = this.i;
            long j3 = i - i2;
            if (j3 > j) {
                this.i = i2 + ((int) j);
                return j;
            }
            a();
            j2 = j3 + 0;
            j -= j3;
        } else {
            j2 = 0;
        }
        return j > 0 ? j2 + this.g.skip(j) : j2;
    }

    @Override // java.io.InputStream
    public int read(byte[] bArr) throws IOException {
        return read(bArr, 0, bArr.length);
    }

    @Override // java.io.InputStream
    public int read(byte[] bArr, int i, int i2) throws IOException {
        byte[] bArr2 = this.h;
        if (bArr2 != null) {
            int i3 = this.j;
            int i4 = this.i;
            int i5 = i3 - i4;
            if (i2 > i5) {
                i2 = i5;
            }
            System.arraycopy(bArr2, i4, bArr, i, i2);
            int i6 = this.i + i2;
            this.i = i6;
            if (i6 >= this.j) {
                a();
            }
            return i2;
        }
        return this.g.read(bArr, i, i2);
    }
}
