package com.bumptech.glide.load.l;

import java.io.IOException;
import java.io.OutputStream;

/* JADX INFO: compiled from: BufferedOutputStream.java */
/* JADX INFO: loaded from: classes.dex */
public final class c extends OutputStream {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final OutputStream f3355f;
    private byte[] g;
    private com.bumptech.glide.load.engine.z.b h;
    private int i;

    public c(OutputStream outputStream, com.bumptech.glide.load.engine.z.b bVar) {
        this(outputStream, bVar, 65536);
    }

    private void a() throws IOException {
        int i = this.i;
        if (i > 0) {
            this.f3355f.write(this.g, 0, i);
            this.i = 0;
        }
    }

    private void b() throws IOException {
        if (this.i == this.g.length) {
            a();
        }
    }

    private void d() {
        byte[] bArr = this.g;
        if (bArr != null) {
            this.h.d(bArr);
            this.g = null;
        }
    }

    @Override // java.io.OutputStream, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        try {
            flush();
            this.f3355f.close();
            d();
        } catch (Throwable th) {
            this.f3355f.close();
            throw th;
        }
    }

    @Override // java.io.OutputStream, java.io.Flushable
    public void flush() throws IOException {
        a();
        this.f3355f.flush();
    }

    @Override // java.io.OutputStream
    public void write(int i) throws IOException {
        byte[] bArr = this.g;
        int i2 = this.i;
        this.i = i2 + 1;
        bArr[i2] = (byte) i;
        b();
    }

    c(OutputStream outputStream, com.bumptech.glide.load.engine.z.b bVar, int i) {
        this.f3355f = outputStream;
        this.h = bVar;
        this.g = (byte[]) bVar.e(i, byte[].class);
    }

    @Override // java.io.OutputStream
    public void write(byte[] bArr) throws IOException {
        write(bArr, 0, bArr.length);
    }

    @Override // java.io.OutputStream
    public void write(byte[] bArr, int i, int i2) throws IOException {
        int i3 = 0;
        do {
            int i4 = i2 - i3;
            int i5 = i + i3;
            int i6 = this.i;
            if (i6 == 0 && i4 >= this.g.length) {
                this.f3355f.write(bArr, i5, i4);
                return;
            }
            int iMin = Math.min(i4, this.g.length - i6);
            System.arraycopy(bArr, i5, this.g, this.i, iMin);
            this.i += iMin;
            i3 += iMin;
            b();
        } while (i3 < i2);
    }
}
