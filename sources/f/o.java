package f;

import java.io.EOFException;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.util.Objects;

/* JADX INFO: compiled from: RealBufferedSource.java */
/* JADX INFO: loaded from: classes2.dex */
final class o implements e {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final c f11603f = new c();
    public final t g;
    boolean h;

    o(t tVar) {
        Objects.requireNonNull(tVar, "source == null");
        this.g = tVar;
    }

    @Override // f.e
    public byte[] B0(long j) throws IOException {
        z1(j);
        return this.f11603f.B0(j);
    }

    @Override // f.e
    public f L(long j) throws IOException {
        z1(j);
        return this.f11603f.L(j);
    }

    @Override // f.e
    public long L1(byte b2) throws IOException {
        return a(b2, 0L, Long.MAX_VALUE);
    }

    @Override // f.e
    public long O1() throws IOException {
        z1(1L);
        int i = 0;
        while (true) {
            int i2 = i + 1;
            if (!b(i2)) {
                break;
            }
            byte bK = this.f11603f.k(i);
            if ((bK < 48 || bK > 57) && ((bK < 97 || bK > 102) && (bK < 65 || bK > 70))) {
                if (i != 0) {
                    break;
                }
                throw new NumberFormatException(String.format("Expected leading [0-9a-fA-F] character but was %#x", Byte.valueOf(bK)));
            }
            i = i2;
        }
        return this.f11603f.O1();
    }

    @Override // f.e
    public InputStream P1() {
        return new a();
    }

    @Override // f.e
    public short Q0() throws IOException {
        z1(2L);
        return this.f11603f.Q0();
    }

    @Override // f.e
    public int V1(m mVar) throws IOException {
        if (this.h) {
            throw new IllegalStateException("closed");
        }
        do {
            int iN = this.f11603f.N(mVar, true);
            if (iN == -1) {
                return -1;
            }
            if (iN != -2) {
                this.f11603f.skip(mVar.f11601f[iN].O());
                return iN;
            }
        } while (this.g.a1(this.f11603f, 8192L) != -1);
        return -1;
    }

    public long a(byte b2, long j, long j2) throws IOException {
        if (this.h) {
            throw new IllegalStateException("closed");
        }
        if (j < 0 || j2 < j) {
            throw new IllegalArgumentException(String.format("fromIndex=%s toIndex=%s", Long.valueOf(j), Long.valueOf(j2)));
        }
        while (j < j2) {
            long jM = this.f11603f.m(b2, j, j2);
            if (jM != -1) {
                return jM;
            }
            c cVar = this.f11603f;
            long j3 = cVar.g;
            if (j3 >= j2 || this.g.a1(cVar, 8192L) == -1) {
                break;
            }
            j = Math.max(j, j3);
        }
        return -1L;
    }

    @Override // f.t
    public long a1(c cVar, long j) throws IOException {
        if (cVar == null) {
            throw new IllegalArgumentException("sink == null");
        }
        if (j < 0) {
            throw new IllegalArgumentException("byteCount < 0: " + j);
        }
        if (this.h) {
            throw new IllegalStateException("closed");
        }
        c cVar2 = this.f11603f;
        if (cVar2.g == 0 && this.g.a1(cVar2, 8192L) == -1) {
            return -1L;
        }
        return this.f11603f.a1(cVar, Math.min(j, this.f11603f.g));
    }

    public boolean b(long j) throws IOException {
        c cVar;
        if (j < 0) {
            throw new IllegalArgumentException("byteCount < 0: " + j);
        }
        if (this.h) {
            throw new IllegalStateException("closed");
        }
        do {
            cVar = this.f11603f;
            if (cVar.g >= j) {
                return true;
            }
        } while (this.g.a1(cVar, 8192L) != -1);
        return false;
    }

    @Override // f.t, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        if (this.h) {
            return;
        }
        this.h = true;
        this.g.close();
        this.f11603f.a();
    }

    @Override // f.e
    public String f1(long j) throws IOException {
        if (j < 0) {
            throw new IllegalArgumentException("limit < 0: " + j);
        }
        long j2 = j == Long.MAX_VALUE ? Long.MAX_VALUE : j + 1;
        long jA = a((byte) 10, 0L, j2);
        if (jA != -1) {
            return this.f11603f.K(jA);
        }
        if (j2 < Long.MAX_VALUE && b(j2) && this.f11603f.k(j2 - 1) == 13 && b(1 + j2) && this.f11603f.k(j2) == 10) {
            return this.f11603f.K(j2);
        }
        c cVar = new c();
        c cVar2 = this.f11603f;
        cVar2.h(cVar, 0L, Math.min(32L, cVar2.P()));
        throw new EOFException("\\n not found: limit=" + Math.min(this.f11603f.P(), j) + " content=" + cVar.u().v() + (char) 8230);
    }

    @Override // java.nio.channels.Channel
    public boolean isOpen() {
        return !this.h;
    }

    @Override // f.e
    public long j1(s sVar) throws IOException {
        if (sVar == null) {
            throw new IllegalArgumentException("sink == null");
        }
        long j = 0;
        while (this.g.a1(this.f11603f, 8192L) != -1) {
            long jG = this.f11603f.g();
            if (jG > 0) {
                j += jG;
                sVar.C(this.f11603f, jG);
            }
        }
        if (this.f11603f.P() <= 0) {
            return j;
        }
        long jP = j + this.f11603f.P();
        c cVar = this.f11603f;
        sVar.C(cVar, cVar.P());
        return jP;
    }

    @Override // f.e, f.d
    public c l() {
        return this.f11603f;
    }

    @Override // f.e
    public String o0() throws IOException {
        return f1(Long.MAX_VALUE);
    }

    @Override // f.e
    public c q() {
        return this.f11603f;
    }

    @Override // f.t
    public u r() {
        return this.g.r();
    }

    @Override // java.nio.channels.ReadableByteChannel
    public int read(ByteBuffer byteBuffer) throws IOException {
        c cVar = this.f11603f;
        if (cVar.g == 0 && this.g.a1(cVar, 8192L) == -1) {
            return -1;
        }
        return this.f11603f.read(byteBuffer);
    }

    @Override // f.e
    public byte readByte() throws IOException {
        z1(1L);
        return this.f11603f.readByte();
    }

    @Override // f.e
    public void readFully(byte[] bArr) throws IOException {
        try {
            z1(bArr.length);
            this.f11603f.readFully(bArr);
        } catch (EOFException e2) {
            int i = 0;
            while (true) {
                c cVar = this.f11603f;
                long j = cVar.g;
                if (j <= 0) {
                    throw e2;
                }
                int i2 = cVar.read(bArr, i, (int) j);
                if (i2 == -1) {
                    throw new AssertionError();
                }
                i += i2;
            }
        }
    }

    @Override // f.e
    public int readInt() throws IOException {
        z1(4L);
        return this.f11603f.readInt();
    }

    @Override // f.e
    public short readShort() throws IOException {
        z1(2L);
        return this.f11603f.readShort();
    }

    @Override // f.e
    public void skip(long j) throws IOException {
        if (this.h) {
            throw new IllegalStateException("closed");
        }
        while (j > 0) {
            c cVar = this.f11603f;
            if (cVar.g == 0 && this.g.a1(cVar, 8192L) == -1) {
                throw new EOFException();
            }
            long jMin = Math.min(j, this.f11603f.P());
            this.f11603f.skip(jMin);
            j -= jMin;
        }
    }

    @Override // f.e
    public int t0() throws IOException {
        z1(4L);
        return this.f11603f.t0();
    }

    public String toString() {
        return "buffer(" + this.g + ")";
    }

    @Override // f.e
    public boolean x0() throws IOException {
        if (this.h) {
            throw new IllegalStateException("closed");
        }
        return this.f11603f.x0() && this.g.a1(this.f11603f, 8192L) == -1;
    }

    @Override // f.e
    public void z1(long j) throws IOException {
        if (!b(j)) {
            throw new EOFException();
        }
    }

    /* JADX INFO: compiled from: RealBufferedSource.java */
    class a extends InputStream {
        a() {
        }

        @Override // java.io.InputStream
        public int available() throws IOException {
            o oVar = o.this;
            if (oVar.h) {
                throw new IOException("closed");
            }
            return (int) Math.min(oVar.f11603f.g, 2147483647L);
        }

        @Override // java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
        public void close() throws IOException {
            o.this.close();
        }

        @Override // java.io.InputStream
        public int read() throws IOException {
            o oVar = o.this;
            if (oVar.h) {
                throw new IOException("closed");
            }
            c cVar = oVar.f11603f;
            if (cVar.g == 0 && oVar.g.a1(cVar, 8192L) == -1) {
                return -1;
            }
            return o.this.f11603f.readByte() & 255;
        }

        public String toString() {
            return o.this + ".inputStream()";
        }

        @Override // java.io.InputStream
        public int read(byte[] bArr, int i, int i2) throws IOException {
            if (!o.this.h) {
                v.b(bArr.length, i, i2);
                o oVar = o.this;
                c cVar = oVar.f11603f;
                if (cVar.g == 0 && oVar.g.a1(cVar, 8192L) == -1) {
                    return -1;
                }
                return o.this.f11603f.read(bArr, i, i2);
            }
            throw new IOException("closed");
        }
    }
}
