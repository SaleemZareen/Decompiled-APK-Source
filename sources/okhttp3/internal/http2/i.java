package okhttp3.internal.http2;

import java.io.Closeable;
import java.io.IOException;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;

/* JADX INFO: compiled from: Http2Writer.java */
/* JADX INFO: loaded from: classes2.dex */
final class i implements Closeable {
    private static final Logger l = Logger.getLogger(d.class.getName());

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final f.d f12368f;
    private final boolean g;
    private final f.c h;
    private int i;
    private boolean j;
    final c.b k;

    i(f.d dVar, boolean z) {
        this.f12368f = dVar;
        this.g = z;
        f.c cVar = new f.c();
        this.h = cVar;
        this.k = new c.b(cVar);
        this.i = 16384;
    }

    private void s(int i, long j) throws IOException {
        while (j > 0) {
            int iMin = (int) Math.min(this.i, j);
            long j2 = iMin;
            j -= j2;
            g(i, iMin, (byte) 9, j == 0 ? (byte) 4 : (byte) 0);
            this.f12368f.C(this.h, j2);
        }
    }

    private static void u(f.d dVar, int i) throws IOException {
        dVar.y0((i >>> 16) & 255);
        dVar.y0((i >>> 8) & 255);
        dVar.y0(i & 255);
    }

    public synchronized void a(l lVar) throws IOException {
        if (this.j) {
            throw new IOException("closed");
        }
        this.i = lVar.f(this.i);
        if (lVar.c() != -1) {
            this.k.e(lVar.c());
        }
        g(0, 0, (byte) 4, (byte) 1);
        this.f12368f.flush();
    }

    public synchronized void b() throws IOException {
        if (this.j) {
            throw new IOException("closed");
        }
        if (this.g) {
            Logger logger = l;
            if (logger.isLoggable(Level.FINE)) {
                logger.fine(e.m0.e.p(">> CONNECTION %s", d.f12340a.v()));
            }
            this.f12368f.t(d.f12340a.S());
            this.f12368f.flush();
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public synchronized void close() throws IOException {
        this.j = true;
        this.f12368f.close();
    }

    public synchronized void d(boolean z, int i, f.c cVar, int i2) throws IOException {
        if (this.j) {
            throw new IOException("closed");
        }
        f(i, z ? (byte) 1 : (byte) 0, cVar, i2);
    }

    void f(int i, byte b2, f.c cVar, int i2) throws IOException {
        g(i, i2, (byte) 0, b2);
        if (i2 > 0) {
            this.f12368f.C(cVar, i2);
        }
    }

    public synchronized void flush() throws IOException {
        if (this.j) {
            throw new IOException("closed");
        }
        this.f12368f.flush();
    }

    public void g(int i, int i2, byte b2, byte b3) throws IOException {
        Logger logger = l;
        if (logger.isLoggable(Level.FINE)) {
            logger.fine(d.b(false, i, i2, b2, b3));
        }
        int i3 = this.i;
        if (i2 > i3) {
            d.c("FRAME_SIZE_ERROR length > %d: %d", Integer.valueOf(i3), Integer.valueOf(i2));
            throw null;
        }
        if ((Integer.MIN_VALUE & i) != 0) {
            d.c("reserved bit set: %s", Integer.valueOf(i));
            throw null;
        }
        u(this.f12368f, i2);
        this.f12368f.y0(b2 & 255);
        this.f12368f.y0(b3 & 255);
        this.f12368f.d0(i & Integer.MAX_VALUE);
    }

    public synchronized void h(int i, a aVar, byte[] bArr) throws IOException {
        if (this.j) {
            throw new IOException("closed");
        }
        if (aVar.f12319f == -1) {
            d.c("errorCode.httpCode == -1", new Object[0]);
            throw null;
        }
        g(0, bArr.length + 8, (byte) 7, (byte) 0);
        this.f12368f.d0(i);
        this.f12368f.d0(aVar.f12319f);
        if (bArr.length > 0) {
            this.f12368f.t(bArr);
        }
        this.f12368f.flush();
    }

    public synchronized void i(boolean z, int i, List<b> list) throws IOException {
        if (this.j) {
            throw new IOException("closed");
        }
        this.k.g(list);
        long jP = this.h.P();
        int iMin = (int) Math.min(this.i, jP);
        long j = iMin;
        byte b2 = jP == j ? (byte) 4 : (byte) 0;
        if (z) {
            b2 = (byte) (b2 | 1);
        }
        g(i, iMin, (byte) 1, b2);
        this.f12368f.C(this.h, j);
        if (jP > j) {
            s(i, jP - j);
        }
    }

    public int j() {
        return this.i;
    }

    public synchronized void k(boolean z, int i, int i2) throws IOException {
        if (this.j) {
            throw new IOException("closed");
        }
        g(0, 8, (byte) 6, z ? (byte) 1 : (byte) 0);
        this.f12368f.d0(i);
        this.f12368f.d0(i2);
        this.f12368f.flush();
    }

    public synchronized void m(int i, int i2, List<b> list) throws IOException {
        if (this.j) {
            throw new IOException("closed");
        }
        this.k.g(list);
        long jP = this.h.P();
        int iMin = (int) Math.min(this.i - 4, jP);
        long j = iMin;
        g(i, iMin + 4, (byte) 5, jP == j ? (byte) 4 : (byte) 0);
        this.f12368f.d0(i2 & Integer.MAX_VALUE);
        this.f12368f.C(this.h, j);
        if (jP > j) {
            s(i, jP - j);
        }
    }

    public synchronized void n(int i, a aVar) throws IOException {
        if (this.j) {
            throw new IOException("closed");
        }
        if (aVar.f12319f == -1) {
            throw new IllegalArgumentException();
        }
        g(i, 4, (byte) 3, (byte) 0);
        this.f12368f.d0(aVar.f12319f);
        this.f12368f.flush();
    }

    public synchronized void o(l lVar) throws IOException {
        int i;
        if (this.j) {
            throw new IOException("closed");
        }
        int i2 = 0;
        g(0, lVar.j() * 6, (byte) 4, (byte) 0);
        while (i2 < 10) {
            if (lVar.g(i2)) {
                if (i2 == 4) {
                    i = 3;
                } else {
                    i = i2 == 7 ? 4 : i2;
                }
                this.f12368f.U(i);
                this.f12368f.d0(lVar.b(i2));
            }
            i2++;
        }
        this.f12368f.flush();
    }

    public synchronized void p(int i, long j) throws IOException {
        if (this.j) {
            throw new IOException("closed");
        }
        if (j == 0 || j > 2147483647L) {
            d.c("windowSizeIncrement == 0 || windowSizeIncrement > 0x7fffffffL: %s", Long.valueOf(j));
            throw null;
        }
        g(i, 4, (byte) 8, (byte) 0);
        this.f12368f.d0((int) j);
        this.f12368f.flush();
    }
}
