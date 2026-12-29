package com.google.firebase.perf.network;

import com.google.firebase.perf.util.Timer;
import java.io.IOException;
import java.io.OutputStream;

/* JADX INFO: compiled from: InstrHttpOutputStream.java */
/* JADX INFO: loaded from: classes.dex */
public final class b extends OutputStream {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private OutputStream f9471f;
    long g = -1;
    com.google.firebase.perf.f.a h;
    private final Timer i;

    public b(OutputStream outputStream, com.google.firebase.perf.f.a aVar, Timer timer) {
        this.f9471f = outputStream;
        this.h = aVar;
        this.i = timer;
    }

    @Override // java.io.OutputStream, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        long j = this.g;
        if (j != -1) {
            this.h.m(j);
        }
        this.h.q(this.i.b());
        try {
            this.f9471f.close();
        } catch (IOException e2) {
            this.h.r(this.i.b());
            h.d(this.h);
            throw e2;
        }
    }

    @Override // java.io.OutputStream, java.io.Flushable
    public void flush() throws IOException {
        try {
            this.f9471f.flush();
        } catch (IOException e2) {
            this.h.r(this.i.b());
            h.d(this.h);
            throw e2;
        }
    }

    @Override // java.io.OutputStream
    public void write(int i) throws IOException {
        try {
            this.f9471f.write(i);
            long j = this.g + 1;
            this.g = j;
            this.h.m(j);
        } catch (IOException e2) {
            this.h.r(this.i.b());
            h.d(this.h);
            throw e2;
        }
    }

    @Override // java.io.OutputStream
    public void write(byte[] bArr) throws IOException {
        try {
            this.f9471f.write(bArr);
            long length = this.g + ((long) bArr.length);
            this.g = length;
            this.h.m(length);
        } catch (IOException e2) {
            this.h.r(this.i.b());
            h.d(this.h);
            throw e2;
        }
    }

    @Override // java.io.OutputStream
    public void write(byte[] bArr, int i, int i2) throws IOException {
        try {
            this.f9471f.write(bArr, i, i2);
            long j = this.g + ((long) i2);
            this.g = j;
            this.h.m(j);
        } catch (IOException e2) {
            this.h.r(this.i.b());
            h.d(this.h);
            throw e2;
        }
    }
}
