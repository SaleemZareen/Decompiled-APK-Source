package okhttp3.internal.http2;

import e.y;
import f.s;
import f.t;
import f.u;
import java.io.EOFException;
import java.io.IOException;
import java.io.InterruptedIOException;
import java.net.SocketTimeoutException;
import java.util.ArrayDeque;
import java.util.Deque;
import java.util.Objects;

/* JADX INFO: compiled from: Http2Stream.java */
/* JADX INFO: loaded from: classes2.dex */
public final class h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    long f12360a = 0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    long f12361b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final int f12362c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    final e f12363d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final Deque<y> f12364e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private boolean f12365f;
    private final b g;
    final a h;
    final c i;
    final c j;
    okhttp3.internal.http2.a k;
    IOException l;

    /* JADX INFO: compiled from: Http2Stream.java */
    final class a implements s {

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private final f.c f12366f = new f.c();
        private y g;
        boolean h;
        boolean i;

        a() {
        }

        /* JADX WARN: Code duplicated, block: B:24:0x005a  */
        private void a(boolean z) throws IOException {
            h hVar;
            long jMin;
            h hVar2;
            boolean z2;
            synchronized (h.this) {
                h.this.j.k();
                while (true) {
                    try {
                        hVar = h.this;
                        if (hVar.f12361b > 0 || this.i || this.h || hVar.k != null) {
                            break;
                        } else {
                            hVar.q();
                        }
                    } catch (Throwable th) {
                        h.this.j.u();
                        throw th;
                    }
                }
                hVar.j.u();
                h.this.c();
                jMin = Math.min(h.this.f12361b, this.f12366f.P());
                hVar2 = h.this;
                hVar2.f12361b -= jMin;
            }
            hVar2.j.k();
            if (z) {
                try {
                    if (jMin == this.f12366f.P()) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                } finally {
                    h.this.j.u();
                }
            } else {
                z2 = false;
            }
            h hVar3 = h.this;
            hVar3.f12363d.V(hVar3.f12362c, z2, this.f12366f, jMin);
        }

        @Override // f.s
        public void C(f.c cVar, long j) throws IOException {
            this.f12366f.C(cVar, j);
            while (this.f12366f.P() >= 16384) {
                a(false);
            }
        }

        @Override // f.s, java.io.Closeable, java.lang.AutoCloseable
        public void close() throws IOException {
            synchronized (h.this) {
                if (this.h) {
                    return;
                }
                if (!h.this.h.i) {
                    boolean z = this.f12366f.P() > 0;
                    if (this.g != null) {
                        while (this.f12366f.P() > 0) {
                            a(false);
                        }
                        h hVar = h.this;
                        hVar.f12363d.W(hVar.f12362c, true, e.m0.e.I(this.g));
                    } else if (z) {
                        while (this.f12366f.P() > 0) {
                            a(true);
                        }
                    } else {
                        h hVar2 = h.this;
                        hVar2.f12363d.V(hVar2.f12362c, true, null, 0L);
                    }
                }
                synchronized (h.this) {
                    this.h = true;
                }
                h.this.f12363d.flush();
                h.this.b();
            }
        }

        @Override // f.s, java.io.Flushable
        public void flush() throws IOException {
            synchronized (h.this) {
                h.this.c();
            }
            while (this.f12366f.P() > 0) {
                a(false);
                h.this.f12363d.flush();
            }
        }

        @Override // f.s
        public u r() {
            return h.this.j;
        }
    }

    /* JADX INFO: compiled from: Http2Stream.java */
    private final class b implements t {

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private final f.c f12367f = new f.c();
        private final f.c g = new f.c();
        private final long h;
        private y i;
        boolean j;
        boolean k;

        b(long j) {
            this.h = j;
        }

        private void d(long j) {
            h.this.f12363d.T(j);
        }

        /* JADX WARN: Code duplicated, block: B:34:0x008c  */
        /* JADX WARN: Code duplicated, block: B:36:0x0090 A[DONT_INVERT] */
        /* JADX WARN: Code duplicated, block: B:37:0x0092 A[RETURN] */
        /* JADX WARN: Code duplicated, block: B:38:0x0093  */
        @Override // f.t
        public long a1(f.c cVar, long j) throws Throwable {
            Throwable streamResetException;
            long jA1;
            if (j < 0) {
                throw new IllegalArgumentException("byteCount < 0: " + j);
            }
            while (true) {
                streamResetException = null;
                synchronized (h.this) {
                    h.this.i.k();
                    try {
                        h hVar = h.this;
                        if (hVar.k != null && (streamResetException = hVar.l) == null) {
                            streamResetException = new StreamResetException(h.this.k);
                        }
                        if (this.j) {
                            throw new IOException("stream closed");
                        }
                        if (this.g.P() > 0) {
                            f.c cVar2 = this.g;
                            jA1 = cVar2.a1(cVar, Math.min(j, cVar2.P()));
                            h hVar2 = h.this;
                            long j2 = hVar2.f12360a + jA1;
                            hVar2.f12360a = j2;
                            if (streamResetException != null || j2 < hVar2.f12363d.x.d() / 2) {
                                break;
                                break;
                            }
                            h hVar3 = h.this;
                            hVar3.f12363d.e0(hVar3.f12362c, hVar3.f12360a);
                            h.this.f12360a = 0L;
                            break;
                        }
                        if (this.k || streamResetException != null) {
                            jA1 = -1;
                            break;
                        }
                        h.this.q();
                        h.this.i.u();
                    } catch (Throwable th) {
                        h.this.i.u();
                        throw th;
                    }
                }
                if (jA1 != -1) {
                    d(jA1);
                    return jA1;
                }
                if (streamResetException == null) {
                    return -1L;
                }
                throw streamResetException;
            }
            h.this.i.u();
            if (jA1 != -1) {
                d(jA1);
                return jA1;
            }
            if (streamResetException == null) {
                return -1L;
            }
            throw streamResetException;
        }

        void b(f.e eVar, long j) throws IOException {
            boolean z;
            boolean z2;
            boolean z3;
            long jP;
            while (j > 0) {
                synchronized (h.this) {
                    z = this.k;
                    z2 = true;
                    z3 = this.g.P() + j > this.h;
                }
                if (z3) {
                    eVar.skip(j);
                    h.this.f(okhttp3.internal.http2.a.FLOW_CONTROL_ERROR);
                    return;
                }
                if (z) {
                    eVar.skip(j);
                    return;
                }
                long jA1 = eVar.a1(this.f12367f, j);
                if (jA1 == -1) {
                    throw new EOFException();
                }
                j -= jA1;
                synchronized (h.this) {
                    if (this.j) {
                        jP = this.f12367f.P();
                        this.f12367f.a();
                    } else {
                        if (this.g.P() != 0) {
                            z2 = false;
                        }
                        this.g.e0(this.f12367f);
                        if (z2) {
                            h.this.notifyAll();
                        }
                        jP = 0;
                    }
                }
                if (jP > 0) {
                    d(jP);
                }
            }
        }

        @Override // f.t, java.io.Closeable, java.lang.AutoCloseable
        public void close() throws IOException {
            long jP;
            synchronized (h.this) {
                this.j = true;
                jP = this.g.P();
                this.g.a();
                h.this.notifyAll();
            }
            if (jP > 0) {
                d(jP);
            }
            h.this.b();
        }

        @Override // f.t
        public u r() {
            return h.this.i;
        }
    }

    /* JADX INFO: compiled from: Http2Stream.java */
    class c extends f.a {
        c() {
        }

        @Override // f.a
        protected IOException o(IOException iOException) {
            SocketTimeoutException socketTimeoutException = new SocketTimeoutException("timeout");
            if (iOException != null) {
                socketTimeoutException.initCause(iOException);
            }
            return socketTimeoutException;
        }

        @Override // f.a
        protected void t() {
            h.this.f(okhttp3.internal.http2.a.CANCEL);
            h.this.f12363d.P();
        }

        public void u() throws IOException {
            if (n()) {
                throw o(null);
            }
        }
    }

    h(int i, e eVar, boolean z, boolean z2, y yVar) {
        ArrayDeque arrayDeque = new ArrayDeque();
        this.f12364e = arrayDeque;
        this.i = new c();
        this.j = new c();
        Objects.requireNonNull(eVar, "connection == null");
        this.f12362c = i;
        this.f12363d = eVar;
        this.f12361b = eVar.y.d();
        b bVar = new b(eVar.x.d());
        this.g = bVar;
        a aVar = new a();
        this.h = aVar;
        bVar.k = z2;
        aVar.i = z;
        if (yVar != null) {
            arrayDeque.add(yVar);
        }
        if (j() && yVar != null) {
            throw new IllegalStateException("locally-initiated streams shouldn't have headers yet");
        }
        if (!j() && yVar == null) {
            throw new IllegalStateException("remotely-initiated streams should have headers");
        }
    }

    private boolean e(okhttp3.internal.http2.a aVar, IOException iOException) {
        synchronized (this) {
            if (this.k != null) {
                return false;
            }
            if (this.g.k && this.h.i) {
                return false;
            }
            this.k = aVar;
            this.l = iOException;
            notifyAll();
            this.f12363d.N(this.f12362c);
            return true;
        }
    }

    void a(long j) {
        this.f12361b += j;
        if (j > 0) {
            notifyAll();
        }
    }

    /* JADX WARN: Code duplicated, block: B:12:0x0017  */
    void b() throws IOException {
        boolean z;
        boolean zK;
        synchronized (this) {
            b bVar = this.g;
            if (bVar.k || !bVar.j) {
                z = false;
            } else {
                a aVar = this.h;
                if (aVar.i || aVar.h) {
                    z = true;
                } else {
                    z = false;
                }
            }
            zK = k();
        }
        if (z) {
            d(okhttp3.internal.http2.a.CANCEL, null);
        } else {
            if (zK) {
                return;
            }
            this.f12363d.N(this.f12362c);
        }
    }

    void c() throws IOException {
        a aVar = this.h;
        if (aVar.h) {
            throw new IOException("stream closed");
        }
        if (aVar.i) {
            throw new IOException("stream finished");
        }
        if (this.k != null) {
            IOException iOException = this.l;
            if (iOException == null) {
                throw new StreamResetException(this.k);
            }
        }
    }

    public void d(okhttp3.internal.http2.a aVar, IOException iOException) throws IOException {
        if (e(aVar, iOException)) {
            this.f12363d.b0(this.f12362c, aVar);
        }
    }

    public void f(okhttp3.internal.http2.a aVar) {
        if (e(aVar, null)) {
            this.f12363d.c0(this.f12362c, aVar);
        }
    }

    public int g() {
        return this.f12362c;
    }

    public s h() {
        synchronized (this) {
            if (!this.f12365f && !j()) {
                throw new IllegalStateException("reply before requesting the sink");
            }
        }
        return this.h;
    }

    public t i() {
        return this.g;
    }

    public boolean j() {
        return this.f12363d.f12344f == ((this.f12362c & 1) == 1);
    }

    public synchronized boolean k() {
        if (this.k != null) {
            return false;
        }
        b bVar = this.g;
        if (bVar.k || bVar.j) {
            a aVar = this.h;
            if ((aVar.i || aVar.h) && this.f12365f) {
                return false;
            }
        }
        return true;
    }

    public u l() {
        return this.i;
    }

    void m(f.e eVar, int i) throws IOException {
        this.g.b(eVar, i);
    }

    void n(y yVar, boolean z) {
        boolean zK;
        synchronized (this) {
            if (this.f12365f && z) {
                this.g.i = yVar;
            } else {
                this.f12365f = true;
                this.f12364e.add(yVar);
            }
            if (z) {
                this.g.k = true;
            }
            zK = k();
            notifyAll();
        }
        if (zK) {
            return;
        }
        this.f12363d.N(this.f12362c);
    }

    synchronized void o(okhttp3.internal.http2.a aVar) {
        if (this.k == null) {
            this.k = aVar;
            notifyAll();
        }
    }

    public synchronized y p() throws IOException {
        this.i.k();
        while (this.f12364e.isEmpty() && this.k == null) {
            try {
                q();
            } catch (Throwable th) {
                this.i.u();
                throw th;
            }
        }
        this.i.u();
        if (this.f12364e.isEmpty()) {
            IOException iOException = this.l;
            if (iOException != null) {
                throw iOException;
            }
            throw new StreamResetException(this.k);
        }
        return this.f12364e.removeFirst();
    }

    void q() throws InterruptedIOException {
        try {
            wait();
        } catch (InterruptedException unused) {
            Thread.currentThread().interrupt();
            throw new InterruptedIOException();
        }
    }

    public u r() {
        return this.j;
    }
}
