package org.apache.http.impl.auth;

import java.io.IOException;
import java.io.OutputStream;
import java.security.MessageDigest;

/* JADX INFO: compiled from: HttpEntityDigester.java */
/* JADX INFO: loaded from: classes2.dex */
class h extends OutputStream {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final MessageDigest f12642f;
    private boolean g;
    private byte[] h;

    h(MessageDigest messageDigest) {
        this.f12642f = messageDigest;
        messageDigest.reset();
    }

    public byte[] a() {
        return this.h;
    }

    @Override // java.io.OutputStream, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        if (this.g) {
            return;
        }
        this.g = true;
        this.h = this.f12642f.digest();
        super.close();
    }

    @Override // java.io.OutputStream
    public void write(int i) throws IOException {
        if (this.g) {
            throw new IOException("Stream has been already closed");
        }
        this.f12642f.update((byte) i);
    }

    @Override // java.io.OutputStream
    public void write(byte[] bArr, int i, int i2) throws IOException {
        if (!this.g) {
            this.f12642f.update(bArr, i, i2);
            return;
        }
        throw new IOException("Stream has been already closed");
    }
}
