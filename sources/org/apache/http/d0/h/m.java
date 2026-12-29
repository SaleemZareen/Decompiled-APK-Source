package org.apache.http.d0.h;

import java.io.IOException;
import java.io.OutputStream;

/* JADX INFO: compiled from: IdentityOutputStream.java */
/* JADX INFO: loaded from: classes2.dex */
public class m extends OutputStream {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final org.apache.http.e0.g f12593f;
    private boolean g = false;

    public m(org.apache.http.e0.g gVar) {
        org.apache.http.j0.a.i(gVar, "Session output buffer");
        this.f12593f = gVar;
    }

    @Override // java.io.OutputStream, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        if (this.g) {
            return;
        }
        this.g = true;
        this.f12593f.flush();
    }

    @Override // java.io.OutputStream, java.io.Flushable
    public void flush() throws IOException {
        this.f12593f.flush();
    }

    @Override // java.io.OutputStream
    public void write(byte[] bArr, int i, int i2) throws IOException {
        if (this.g) {
            throw new IOException("Attempted write to closed stream.");
        }
        this.f12593f.e(bArr, i, i2);
    }

    @Override // java.io.OutputStream
    public void write(byte[] bArr) throws IOException {
        write(bArr, 0, bArr.length);
    }

    @Override // java.io.OutputStream
    public void write(int i) throws IOException {
        if (!this.g) {
            this.f12593f.d(i);
            return;
        }
        throw new IOException("Attempted write to closed stream.");
    }
}
