package org.apache.http.d0.h;

import java.io.IOException;
import java.io.InputStream;

/* JADX INFO: compiled from: IdentityInputStream.java */
/* JADX INFO: loaded from: classes2.dex */
public class l extends InputStream {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final org.apache.http.e0.f f12592f;
    private boolean g = false;

    public l(org.apache.http.e0.f fVar) {
        org.apache.http.j0.a.i(fVar, "Session input buffer");
        this.f12592f = fVar;
    }

    @Override // java.io.InputStream
    public int available() throws IOException {
        org.apache.http.e0.f fVar = this.f12592f;
        if (fVar instanceof org.apache.http.e0.a) {
            return ((org.apache.http.e0.a) fVar).length();
        }
        return 0;
    }

    @Override // java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        this.g = true;
    }

    @Override // java.io.InputStream
    public int read() throws IOException {
        if (this.g) {
            return -1;
        }
        return this.f12592f.read();
    }

    @Override // java.io.InputStream
    public int read(byte[] bArr, int i, int i2) throws IOException {
        if (this.g) {
            return -1;
        }
        return this.f12592f.read(bArr, i, i2);
    }
}
