package com.bumptech.glide.r;

import java.io.IOException;
import java.io.InputStream;
import java.util.Queue;

/* JADX INFO: compiled from: ExceptionCatchingInputStream.java */
/* JADX INFO: loaded from: classes.dex */
public class d extends InputStream {
    private static final Queue<d> h = k.e(0);

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private InputStream f3633f;
    private IOException g;

    d() {
    }

    public static d b(InputStream inputStream) {
        d dVarPoll;
        Queue<d> queue = h;
        synchronized (queue) {
            dVarPoll = queue.poll();
        }
        if (dVarPoll == null) {
            dVarPoll = new d();
        }
        dVarPoll.f(inputStream);
        return dVarPoll;
    }

    public IOException a() {
        return this.g;
    }

    @Override // java.io.InputStream
    public int available() throws IOException {
        return this.f3633f.available();
    }

    @Override // java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        this.f3633f.close();
    }

    public void d() {
        this.g = null;
        this.f3633f = null;
        Queue<d> queue = h;
        synchronized (queue) {
            queue.offer(this);
        }
    }

    void f(InputStream inputStream) {
        this.f3633f = inputStream;
    }

    @Override // java.io.InputStream
    public void mark(int i) {
        this.f3633f.mark(i);
    }

    @Override // java.io.InputStream
    public boolean markSupported() {
        return this.f3633f.markSupported();
    }

    @Override // java.io.InputStream
    public int read(byte[] bArr) {
        try {
            return this.f3633f.read(bArr);
        } catch (IOException e2) {
            this.g = e2;
            return -1;
        }
    }

    @Override // java.io.InputStream
    public synchronized void reset() throws IOException {
        this.f3633f.reset();
    }

    @Override // java.io.InputStream
    public long skip(long j) {
        try {
            return this.f3633f.skip(j);
        } catch (IOException e2) {
            this.g = e2;
            return 0L;
        }
    }

    @Override // java.io.InputStream
    public int read(byte[] bArr, int i, int i2) {
        try {
            return this.f3633f.read(bArr, i, i2);
        } catch (IOException e2) {
            this.g = e2;
            return -1;
        }
    }

    @Override // java.io.InputStream
    public int read() {
        try {
            return this.f3633f.read();
        } catch (IOException e2) {
            this.g = e2;
            return -1;
        }
    }
}
