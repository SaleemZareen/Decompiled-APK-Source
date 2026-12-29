package okhttp3.internal.http2;

import androidx.recyclerview.widget.RecyclerView;
import f.t;
import f.u;
import java.io.Closeable;
import java.io.EOFException;
import java.io.IOException;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;

/* JADX INFO: compiled from: Http2Reader.java */
/* JADX INFO: loaded from: classes2.dex */
final class g implements Closeable {
    static final Logger j = Logger.getLogger(d.class.getName());

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final f.e f12358f;
    private final a g;
    private final boolean h;
    final c.a i;

    /* JADX INFO: compiled from: Http2Reader.java */
    static final class a implements t {

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private final f.e f12359f;
        int g;
        byte h;
        int i;
        int j;
        short k;

        a(f.e eVar) {
            this.f12359f = eVar;
        }

        private void a() throws IOException {
            int i = this.i;
            int iJ = g.j(this.f12359f);
            this.j = iJ;
            this.g = iJ;
            byte b2 = (byte) (this.f12359f.readByte() & 255);
            this.h = (byte) (this.f12359f.readByte() & 255);
            Logger logger = g.j;
            if (logger.isLoggable(Level.FINE)) {
                logger.fine(d.b(true, this.i, this.g, b2, this.h));
            }
            int i2 = this.f12359f.readInt() & Integer.MAX_VALUE;
            this.i = i2;
            if (b2 != 9) {
                d.d("%s != TYPE_CONTINUATION", Byte.valueOf(b2));
                throw null;
            }
            if (i2 == i) {
                return;
            }
            d.d("TYPE_CONTINUATION streamId changed", new Object[0]);
            throw null;
        }

        @Override // f.t
        public long a1(f.c cVar, long j) throws IOException {
            while (true) {
                int i = this.j;
                if (i != 0) {
                    long jA1 = this.f12359f.a1(cVar, Math.min(j, i));
                    if (jA1 == -1) {
                        return -1L;
                    }
                    this.j = (int) (((long) this.j) - jA1);
                    return jA1;
                }
                this.f12359f.skip(this.k);
                this.k = (short) 0;
                if ((this.h & 4) != 0) {
                    return -1L;
                }
                a();
            }
        }

        @Override // f.t, java.io.Closeable, java.lang.AutoCloseable
        public void close() throws IOException {
        }

        @Override // f.t
        public u r() {
            return this.f12359f.r();
        }
    }

    /* JADX INFO: compiled from: Http2Reader.java */
    interface b {
        void a();

        void b(boolean z, l lVar);

        void c(boolean z, int i, f.e eVar, int i2) throws IOException;

        void d(boolean z, int i, int i2);

        void e(int i, int i2, int i3, boolean z);

        void f(int i, okhttp3.internal.http2.a aVar);

        void g(boolean z, int i, int i2, List<okhttp3.internal.http2.b> list);

        void h(int i, long j);

        void i(int i, int i2, List<okhttp3.internal.http2.b> list) throws IOException;

        void j(int i, okhttp3.internal.http2.a aVar, f.f fVar);
    }

    g(f.e eVar, boolean z) {
        this.f12358f = eVar;
        this.h = z;
        a aVar = new a(eVar);
        this.g = aVar;
        this.i = new c.a(RecyclerView.l.FLAG_APPEARED_IN_PRE_LAYOUT, aVar);
    }

    static int a(int i, byte b2, short s) throws IOException {
        if ((b2 & 8) != 0) {
            i--;
        }
        if (s <= i) {
            return (short) (i - s);
        }
        d.d("PROTOCOL_ERROR padding %s > remaining length %s", Short.valueOf(s), Integer.valueOf(i));
        throw null;
    }

    private void f(b bVar, int i, byte b2, int i2) throws IOException {
        if (i2 == 0) {
            d.d("PROTOCOL_ERROR: TYPE_DATA streamId == 0", new Object[0]);
            throw null;
        }
        boolean z = (b2 & 1) != 0;
        if ((b2 & 32) != 0) {
            d.d("PROTOCOL_ERROR: FLAG_COMPRESSED without SETTINGS_COMPRESS_DATA", new Object[0]);
            throw null;
        }
        short s = (b2 & 8) != 0 ? (short) (this.f12358f.readByte() & 255) : (short) 0;
        bVar.c(z, i2, this.f12358f, a(i, b2, s));
        this.f12358f.skip(s);
    }

    private void g(b bVar, int i, byte b2, int i2) throws IOException {
        if (i < 8) {
            d.d("TYPE_GOAWAY length < 8: %s", Integer.valueOf(i));
            throw null;
        }
        if (i2 != 0) {
            d.d("TYPE_GOAWAY streamId != 0", new Object[0]);
            throw null;
        }
        int i3 = this.f12358f.readInt();
        int i4 = this.f12358f.readInt();
        int i5 = i - 8;
        okhttp3.internal.http2.a aVarA = okhttp3.internal.http2.a.a(i4);
        if (aVarA == null) {
            d.d("TYPE_GOAWAY unexpected error code: %d", Integer.valueOf(i4));
            throw null;
        }
        f.f fVarL = f.f.j;
        if (i5 > 0) {
            fVarL = this.f12358f.L(i5);
        }
        bVar.j(i3, aVarA, fVarL);
    }

    private List<okhttp3.internal.http2.b> h(int i, short s, byte b2, int i2) throws IOException {
        a aVar = this.g;
        aVar.j = i;
        aVar.g = i;
        aVar.k = s;
        aVar.h = b2;
        aVar.i = i2;
        this.i.k();
        return this.i.e();
    }

    private void i(b bVar, int i, byte b2, int i2) throws IOException {
        if (i2 == 0) {
            d.d("PROTOCOL_ERROR: TYPE_HEADERS streamId == 0", new Object[0]);
            throw null;
        }
        boolean z = (b2 & 1) != 0;
        short s = (b2 & 8) != 0 ? (short) (this.f12358f.readByte() & 255) : (short) 0;
        if ((b2 & 32) != 0) {
            m(bVar, i2);
            i -= 5;
        }
        bVar.g(z, i2, -1, h(a(i, b2, s), s, b2, i2));
    }

    static int j(f.e eVar) throws IOException {
        return (eVar.readByte() & 255) | ((eVar.readByte() & 255) << 16) | ((eVar.readByte() & 255) << 8);
    }

    private void k(b bVar, int i, byte b2, int i2) throws IOException {
        if (i != 8) {
            d.d("TYPE_PING length != 8: %s", Integer.valueOf(i));
            throw null;
        }
        if (i2 != 0) {
            d.d("TYPE_PING streamId != 0", new Object[0]);
            throw null;
        }
        bVar.d((b2 & 1) != 0, this.f12358f.readInt(), this.f12358f.readInt());
    }

    private void m(b bVar, int i) throws IOException {
        int i2 = this.f12358f.readInt();
        bVar.e(i, i2 & Integer.MAX_VALUE, (this.f12358f.readByte() & 255) + 1, (Integer.MIN_VALUE & i2) != 0);
    }

    private void n(b bVar, int i, byte b2, int i2) throws IOException {
        if (i != 5) {
            d.d("TYPE_PRIORITY length: %d != 5", Integer.valueOf(i));
            throw null;
        }
        if (i2 != 0) {
            m(bVar, i2);
        } else {
            d.d("TYPE_PRIORITY streamId == 0", new Object[0]);
            throw null;
        }
    }

    private void o(b bVar, int i, byte b2, int i2) throws IOException {
        if (i2 == 0) {
            d.d("PROTOCOL_ERROR: TYPE_PUSH_PROMISE streamId == 0", new Object[0]);
            throw null;
        }
        short s = (b2 & 8) != 0 ? (short) (this.f12358f.readByte() & 255) : (short) 0;
        bVar.i(i2, this.f12358f.readInt() & Integer.MAX_VALUE, h(a(i - 4, b2, s), s, b2, i2));
    }

    private void p(b bVar, int i, byte b2, int i2) throws IOException {
        if (i != 4) {
            d.d("TYPE_RST_STREAM length: %d != 4", Integer.valueOf(i));
            throw null;
        }
        if (i2 == 0) {
            d.d("TYPE_RST_STREAM streamId == 0", new Object[0]);
            throw null;
        }
        int i3 = this.f12358f.readInt();
        okhttp3.internal.http2.a aVarA = okhttp3.internal.http2.a.a(i3);
        if (aVarA != null) {
            bVar.f(i2, aVarA);
        } else {
            d.d("TYPE_RST_STREAM unexpected error code: %d", Integer.valueOf(i3));
            throw null;
        }
    }

    private void s(b bVar, int i, byte b2, int i2) throws IOException {
        if (i2 != 0) {
            d.d("TYPE_SETTINGS streamId != 0", new Object[0]);
            throw null;
        }
        if ((b2 & 1) != 0) {
            if (i == 0) {
                bVar.a();
                return;
            } else {
                d.d("FRAME_SIZE_ERROR ack frame should be empty!", new Object[0]);
                throw null;
            }
        }
        if (i % 6 != 0) {
            d.d("TYPE_SETTINGS length %% 6 != 0: %s", Integer.valueOf(i));
            throw null;
        }
        l lVar = new l();
        for (int i3 = 0; i3 < i; i3 += 6) {
            int i4 = this.f12358f.readShort() & 65535;
            int i5 = this.f12358f.readInt();
            if (i4 == 2) {
                if (i5 != 0 && i5 != 1) {
                    d.d("PROTOCOL_ERROR SETTINGS_ENABLE_PUSH != 0 or 1", new Object[0]);
                    throw null;
                }
            } else if (i4 == 3) {
                i4 = 4;
            } else if (i4 == 4) {
                i4 = 7;
                if (i5 < 0) {
                    d.d("PROTOCOL_ERROR SETTINGS_INITIAL_WINDOW_SIZE > 2^31 - 1", new Object[0]);
                    throw null;
                }
            } else if (i4 == 5 && (i5 < 16384 || i5 > 16777215)) {
                d.d("PROTOCOL_ERROR SETTINGS_MAX_FRAME_SIZE: %s", Integer.valueOf(i5));
                throw null;
            }
            lVar.i(i4, i5);
        }
        bVar.b(false, lVar);
    }

    private void u(b bVar, int i, byte b2, int i2) throws IOException {
        if (i != 4) {
            d.d("TYPE_WINDOW_UPDATE length !=4: %s", Integer.valueOf(i));
            throw null;
        }
        long j2 = ((long) this.f12358f.readInt()) & 2147483647L;
        if (j2 != 0) {
            bVar.h(i2, j2);
        } else {
            d.d("windowSizeIncrement was 0", Long.valueOf(j2));
            throw null;
        }
    }

    public boolean b(boolean z, b bVar) throws IOException {
        try {
            this.f12358f.z1(9L);
            int iJ = j(this.f12358f);
            if (iJ < 0 || iJ > 16384) {
                d.d("FRAME_SIZE_ERROR: %s", Integer.valueOf(iJ));
                throw null;
            }
            byte b2 = (byte) (this.f12358f.readByte() & 255);
            if (z && b2 != 4) {
                d.d("Expected a SETTINGS frame but was %s", Byte.valueOf(b2));
                throw null;
            }
            byte b3 = (byte) (this.f12358f.readByte() & 255);
            int i = this.f12358f.readInt() & Integer.MAX_VALUE;
            Logger logger = j;
            if (logger.isLoggable(Level.FINE)) {
                logger.fine(d.b(true, i, iJ, b2, b3));
            }
            switch (b2) {
                case 0:
                    f(bVar, iJ, b3, i);
                    return true;
                case 1:
                    i(bVar, iJ, b3, i);
                    return true;
                case 2:
                    n(bVar, iJ, b3, i);
                    return true;
                case 3:
                    p(bVar, iJ, b3, i);
                    return true;
                case 4:
                    s(bVar, iJ, b3, i);
                    return true;
                case 5:
                    o(bVar, iJ, b3, i);
                    return true;
                case 6:
                    k(bVar, iJ, b3, i);
                    return true;
                case 7:
                    g(bVar, iJ, b3, i);
                    return true;
                case 8:
                    u(bVar, iJ, b3, i);
                    return true;
                default:
                    this.f12358f.skip(iJ);
                    return true;
            }
        } catch (EOFException unused) {
            return false;
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        this.f12358f.close();
    }

    public void d(b bVar) throws IOException {
        if (this.h) {
            if (b(true, bVar)) {
                return;
            }
            d.d("Required SETTINGS preface not received", new Object[0]);
            throw null;
        }
        f.e eVar = this.f12358f;
        f.f fVar = d.f12340a;
        f.f fVarL = eVar.L(fVar.O());
        Logger logger = j;
        if (logger.isLoggable(Level.FINE)) {
            logger.fine(e.m0.e.p("<< CONNECTION %s", fVarL.v()));
        }
        if (fVar.equals(fVarL)) {
            return;
        }
        d.d("Expected a connection header but was %s", fVarL.T());
        throw null;
    }
}
