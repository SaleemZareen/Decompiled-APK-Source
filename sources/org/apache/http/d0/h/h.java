package org.apache.http.d0.h;

import java.io.IOException;
import java.io.OutputStream;

/* JADX INFO: compiled from: ContentLengthOutputStream.java */
/* JADX INFO: loaded from: classes2.dex */
public class h extends OutputStream {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final org.apache.http.e0.g f12589f;
    private final long g;
    private long h = 0;
    private boolean i = false;

    public h(org.apache.http.e0.g gVar, long j) {
        org.apache.http.j0.a.i(gVar, "Session output buffer");
        this.f12589f = gVar;
        org.apache.http.j0.a.h(j, "Content length");
        this.g = j;
    }

    @Override // java.io.OutputStream, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        if (this.i) {
            return;
        }
        this.i = true;
        this.f12589f.flush();
    }

    @Override // java.io.OutputStream, java.io.Flushable
    public void flush() throws IOException {
        this.f12589f.flush();
    }

    @Override // java.io.OutputStream
    public void write(byte[] bArr, int i, int i2) throws IOException {
        if (this.i) {
            throw new IOException("Attempted write to closed stream.");
        }
        long j = this.h;
        long j2 = this.g;
        if (j < j2) {
            long j3 = j2 - j;
            if (i2 > j3) {
                i2 = (int) j3;
            }
            this.f12589f.e(bArr, i, i2);
            this.h += (long) i2;
        }
    }

    @Override // java.io.OutputStream
    public void write(byte[] bArr) throws IOException {
        write(bArr, 0, bArr.length);
    }

    @Override // java.io.OutputStream
    public void write(int i) throws IOException {
        if (this.i) {
            throw new IOException("Attempted write to closed stream.");
        }
        if (this.h < this.g) {
            this.f12589f.d(i);
            this.h++;
        }
    }
}
