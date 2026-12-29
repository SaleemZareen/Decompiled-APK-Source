package f;

import java.io.IOException;
import java.nio.ByteBuffer;
import java.util.Objects;

/* JADX INFO: compiled from: RealBufferedSink.java */
/* JADX INFO: loaded from: classes2.dex */
final class n implements d {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final c f11602f = new c();
    public final s g;
    boolean h;

    n(s sVar) {
        Objects.requireNonNull(sVar, "sink == null");
        this.g = sVar;
    }

    @Override // f.s
    public void C(c cVar, long j) throws IOException {
        if (this.h) {
            throw new IllegalStateException("closed");
        }
        this.f11602f.C(cVar, j);
        V0();
    }

    @Override // f.d
    public d D1(String str) throws IOException {
        if (this.h) {
            throw new IllegalStateException("closed");
        }
        this.f11602f.p0(str);
        return V0();
    }

    @Override // f.d
    public d E1(long j) throws IOException {
        if (this.h) {
            throw new IllegalStateException("closed");
        }
        this.f11602f.h0(j);
        V0();
        return this;
    }

    @Override // f.d
    public d H(long j) throws IOException {
        if (this.h) {
            throw new IllegalStateException("closed");
        }
        this.f11602f.i0(j);
        return V0();
    }

    @Override // f.d
    public d O0(f fVar) throws IOException {
        if (this.h) {
            throw new IllegalStateException("closed");
        }
        this.f11602f.V(fVar);
        V0();
        return this;
    }

    @Override // f.d
    public d U(int i) throws IOException {
        if (this.h) {
            throw new IllegalStateException("closed");
        }
        this.f11602f.m0(i);
        V0();
        return this;
    }

    @Override // f.d
    public d V0() throws IOException {
        if (this.h) {
            throw new IllegalStateException("closed");
        }
        long jG = this.f11602f.g();
        if (jG > 0) {
            this.g.C(this.f11602f, jG);
        }
        return this;
    }

    @Override // f.s, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws Throwable {
        if (this.h) {
            return;
        }
        c cVar = this.f11602f;
        long j = cVar.g;
        if (j > 0) {
            this.g.C(cVar, j);
        }
        th = null;
        try {
            this.g.close();
        } catch (Throwable th) {
            if (th == null) {
                th = th;
            }
        }
        this.h = true;
        if (th == null) {
            return;
        }
        v.e(th);
        throw null;
    }

    @Override // f.d
    public d d0(int i) throws IOException {
        if (this.h) {
            throw new IllegalStateException("closed");
        }
        this.f11602f.k0(i);
        V0();
        return this;
    }

    @Override // f.d
    public d e(byte[] bArr, int i, int i2) throws IOException {
        if (this.h) {
            throw new IllegalStateException("closed");
        }
        this.f11602f.b0(bArr, i, i2);
        V0();
        return this;
    }

    @Override // f.d, f.s, java.io.Flushable
    public void flush() throws IOException {
        if (this.h) {
            throw new IllegalStateException("closed");
        }
        c cVar = this.f11602f;
        long j = cVar.g;
        if (j > 0) {
            this.g.C(cVar, j);
        }
        this.g.flush();
    }

    @Override // java.nio.channels.Channel
    public boolean isOpen() {
        return !this.h;
    }

    @Override // f.d
    public c l() {
        return this.f11602f;
    }

    @Override // f.s
    public u r() {
        return this.g.r();
    }

    @Override // f.d
    public d t(byte[] bArr) throws IOException {
        if (this.h) {
            throw new IllegalStateException("closed");
        }
        this.f11602f.a0(bArr);
        V0();
        return this;
    }

    public String toString() {
        return "buffer(" + this.g + ")";
    }

    @Override // java.nio.channels.WritableByteChannel
    public int write(ByteBuffer byteBuffer) throws IOException {
        if (this.h) {
            throw new IllegalStateException("closed");
        }
        int iWrite = this.f11602f.write(byteBuffer);
        V0();
        return iWrite;
    }

    @Override // f.d
    public d y0(int i) throws IOException {
        if (this.h) {
            throw new IllegalStateException("closed");
        }
        this.f11602f.g0(i);
        V0();
        return this;
    }
}
