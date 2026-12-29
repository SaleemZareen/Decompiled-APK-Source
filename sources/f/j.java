package f;

import java.io.EOFException;
import java.io.IOException;
import java.util.zip.CRC32;
import java.util.zip.Inflater;

/* JADX INFO: compiled from: GzipSource.java */
/* JADX INFO: loaded from: classes2.dex */
public final class j implements t {
    private final e g;
    private final Inflater h;
    private final k i;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private int f11596f = 0;
    private final CRC32 j = new CRC32();

    public j(t tVar) {
        if (tVar == null) {
            throw new IllegalArgumentException("source == null");
        }
        Inflater inflater = new Inflater(true);
        this.h = inflater;
        e eVarB = l.b(tVar);
        this.g = eVarB;
        this.i = new k(eVarB, inflater);
    }

    private void a(String str, int i, int i2) throws IOException {
        if (i2 != i) {
            throw new IOException(String.format("%s: actual 0x%08x != expected 0x%08x", str, Integer.valueOf(i2), Integer.valueOf(i)));
        }
    }

    private void b() throws IOException {
        this.g.z1(10L);
        byte bK = this.g.l().k(3L);
        boolean z = ((bK >> 1) & 1) == 1;
        if (z) {
            f(this.g.l(), 0L, 10L);
        }
        a("ID1ID2", 8075, this.g.readShort());
        this.g.skip(8L);
        if (((bK >> 2) & 1) == 1) {
            this.g.z1(2L);
            if (z) {
                f(this.g.l(), 0L, 2L);
            }
            long jQ0 = this.g.l().Q0();
            this.g.z1(jQ0);
            if (z) {
                f(this.g.l(), 0L, jQ0);
            }
            this.g.skip(jQ0);
        }
        if (((bK >> 3) & 1) == 1) {
            long jL1 = this.g.L1((byte) 0);
            if (jL1 == -1) {
                throw new EOFException();
            }
            if (z) {
                f(this.g.l(), 0L, jL1 + 1);
            }
            this.g.skip(jL1 + 1);
        }
        if (((bK >> 4) & 1) == 1) {
            long jL2 = this.g.L1((byte) 0);
            if (jL2 == -1) {
                throw new EOFException();
            }
            if (z) {
                f(this.g.l(), 0L, jL2 + 1);
            }
            this.g.skip(jL2 + 1);
        }
        if (z) {
            a("FHCRC", this.g.Q0(), (short) this.j.getValue());
            this.j.reset();
        }
    }

    private void d() throws IOException {
        a("CRC", this.g.t0(), (int) this.j.getValue());
        a("ISIZE", this.g.t0(), (int) this.h.getBytesWritten());
    }

    private void f(c cVar, long j, long j2) {
        p pVar = cVar.f11589f;
        while (true) {
            int i = pVar.f11607c;
            int i2 = pVar.f11606b;
            if (j < i - i2) {
                break;
            }
            j -= (long) (i - i2);
            pVar = pVar.f11610f;
        }
        while (j2 > 0) {
            int i3 = (int) (((long) pVar.f11606b) + j);
            int iMin = (int) Math.min(pVar.f11607c - i3, j2);
            this.j.update(pVar.f11605a, i3, iMin);
            j2 -= (long) iMin;
            pVar = pVar.f11610f;
            j = 0;
        }
    }

    @Override // f.t
    public long a1(c cVar, long j) throws IOException {
        if (j < 0) {
            throw new IllegalArgumentException("byteCount < 0: " + j);
        }
        if (j == 0) {
            return 0L;
        }
        if (this.f11596f == 0) {
            b();
            this.f11596f = 1;
        }
        if (this.f11596f == 1) {
            long j2 = cVar.g;
            long jA1 = this.i.a1(cVar, j);
            if (jA1 != -1) {
                f(cVar, j2, jA1);
                return jA1;
            }
            this.f11596f = 2;
        }
        if (this.f11596f == 2) {
            d();
            this.f11596f = 3;
            if (!this.g.x0()) {
                throw new IOException("gzip finished without exhausting source");
            }
        }
        return -1L;
    }

    @Override // f.t, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        this.i.close();
    }

    @Override // f.t
    public u r() {
        return this.g.r();
    }
}
