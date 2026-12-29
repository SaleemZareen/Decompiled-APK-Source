package com.google.firebase.perf.network;

import com.google.firebase.perf.util.Timer;
import java.io.IOException;
import java.io.InputStream;

/* JADX INFO: compiled from: InstrHttpInputStream.java */
/* JADX INFO: loaded from: classes.dex */
public final class a extends InputStream {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final InputStream f9470f;
    private final com.google.firebase.perf.f.a g;
    private final Timer h;
    private long j;
    private long i = -1;
    private long k = -1;

    public a(InputStream inputStream, com.google.firebase.perf.f.a aVar, Timer timer) {
        this.h = timer;
        this.f9470f = inputStream;
        this.g = aVar;
        this.j = aVar.e();
    }

    @Override // java.io.InputStream
    public int available() throws IOException {
        try {
            return this.f9470f.available();
        } catch (IOException e2) {
            this.g.r(this.h.b());
            h.d(this.g);
            throw e2;
        }
    }

    @Override // java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        long jB = this.h.b();
        if (this.k == -1) {
            this.k = jB;
        }
        try {
            this.f9470f.close();
            long j = this.i;
            if (j != -1) {
                this.g.p(j);
            }
            long j2 = this.j;
            if (j2 != -1) {
                this.g.s(j2);
            }
            this.g.r(this.k);
            this.g.b();
        } catch (IOException e2) {
            this.g.r(this.h.b());
            h.d(this.g);
            throw e2;
        }
    }

    @Override // java.io.InputStream
    public void mark(int i) {
        this.f9470f.mark(i);
    }

    @Override // java.io.InputStream
    public boolean markSupported() {
        return this.f9470f.markSupported();
    }

    @Override // java.io.InputStream
    public int read() throws IOException {
        try {
            int i = this.f9470f.read();
            long jB = this.h.b();
            if (this.j == -1) {
                this.j = jB;
            }
            if (i == -1 && this.k == -1) {
                this.k = jB;
                this.g.r(jB);
                this.g.b();
            } else {
                long j = this.i + 1;
                this.i = j;
                this.g.p(j);
            }
            return i;
        } catch (IOException e2) {
            this.g.r(this.h.b());
            h.d(this.g);
            throw e2;
        }
    }

    @Override // java.io.InputStream
    public void reset() throws IOException {
        try {
            this.f9470f.reset();
        } catch (IOException e2) {
            this.g.r(this.h.b());
            h.d(this.g);
            throw e2;
        }
    }

    @Override // java.io.InputStream
    public long skip(long j) throws IOException {
        try {
            long jSkip = this.f9470f.skip(j);
            long jB = this.h.b();
            if (this.j == -1) {
                this.j = jB;
            }
            if (jSkip == -1 && this.k == -1) {
                this.k = jB;
                this.g.r(jB);
            } else {
                long j2 = this.i + jSkip;
                this.i = j2;
                this.g.p(j2);
            }
            return jSkip;
        } catch (IOException e2) {
            this.g.r(this.h.b());
            h.d(this.g);
            throw e2;
        }
    }

    @Override // java.io.InputStream
    public int read(byte[] bArr, int i, int i2) throws IOException {
        try {
            int i3 = this.f9470f.read(bArr, i, i2);
            long jB = this.h.b();
            if (this.j == -1) {
                this.j = jB;
            }
            if (i3 == -1 && this.k == -1) {
                this.k = jB;
                this.g.r(jB);
                this.g.b();
            } else {
                long j = this.i + ((long) i3);
                this.i = j;
                this.g.p(j);
            }
            return i3;
        } catch (IOException e2) {
            this.g.r(this.h.b());
            h.d(this.g);
            throw e2;
        }
    }

    @Override // java.io.InputStream
    public int read(byte[] bArr) throws IOException {
        try {
            int i = this.f9470f.read(bArr);
            long jB = this.h.b();
            if (this.j == -1) {
                this.j = jB;
            }
            if (i == -1 && this.k == -1) {
                this.k = jB;
                this.g.r(jB);
                this.g.b();
            } else {
                long j = this.i + ((long) i);
                this.i = j;
                this.g.p(j);
            }
            return i;
        } catch (IOException e2) {
            this.g.r(this.h.b());
            h.d(this.g);
            throw e2;
        }
    }
}
