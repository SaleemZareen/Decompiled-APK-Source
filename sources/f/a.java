package f;

import java.io.IOException;
import java.io.InterruptedIOException;
import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: AsyncTimeout.java */
/* JADX INFO: loaded from: classes2.dex */
public class a extends u {
    private static final long h;
    private static final long i;
    static a j;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private boolean f11584e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private a f11585f;
    private long g;

    /* JADX INFO: renamed from: f.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: AsyncTimeout.java */
    class C0352a implements s {

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final /* synthetic */ s f11586f;

        C0352a(s sVar) {
            this.f11586f = sVar;
        }

        @Override // f.s
        public void C(f.c cVar, long j) throws IOException {
            v.b(cVar.g, 0L, j);
            while (true) {
                long j2 = 0;
                if (j <= 0) {
                    return;
                }
                p pVar = cVar.f11589f;
                while (j2 < 65536) {
                    j2 += (long) (pVar.f11607c - pVar.f11606b);
                    if (j2 >= j) {
                        j2 = j;
                        break;
                    }
                    pVar = pVar.f11610f;
                }
                a.this.k();
                try {
                    try {
                        this.f11586f.C(cVar, j2);
                        j -= j2;
                        a.this.m(true);
                    } catch (IOException e2) {
                        throw a.this.l(e2);
                    }
                } catch (Throwable th) {
                    a.this.m(false);
                    throw th;
                }
            }
        }

        @Override // f.s, java.io.Closeable, java.lang.AutoCloseable
        public void close() throws IOException {
            a.this.k();
            try {
                try {
                    this.f11586f.close();
                    a.this.m(true);
                } catch (IOException e2) {
                    throw a.this.l(e2);
                }
            } catch (Throwable th) {
                a.this.m(false);
                throw th;
            }
        }

        @Override // f.s, java.io.Flushable
        public void flush() throws IOException {
            a.this.k();
            try {
                try {
                    this.f11586f.flush();
                    a.this.m(true);
                } catch (IOException e2) {
                    throw a.this.l(e2);
                }
            } catch (Throwable th) {
                a.this.m(false);
                throw th;
            }
        }

        @Override // f.s
        public u r() {
            return a.this;
        }

        public String toString() {
            return "AsyncTimeout.sink(" + this.f11586f + ")";
        }
    }

    /* JADX INFO: compiled from: AsyncTimeout.java */
    class b implements t {

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final /* synthetic */ t f11587f;

        b(t tVar) {
            this.f11587f = tVar;
        }

        @Override // f.t
        public long a1(f.c cVar, long j) throws IOException {
            a.this.k();
            try {
                try {
                    long jA1 = this.f11587f.a1(cVar, j);
                    a.this.m(true);
                    return jA1;
                } catch (IOException e2) {
                    throw a.this.l(e2);
                }
            } catch (Throwable th) {
                a.this.m(false);
                throw th;
            }
        }

        @Override // f.t, java.io.Closeable, java.lang.AutoCloseable
        public void close() throws IOException {
            a.this.k();
            try {
                try {
                    this.f11587f.close();
                    a.this.m(true);
                } catch (IOException e2) {
                    throw a.this.l(e2);
                }
            } catch (Throwable th) {
                a.this.m(false);
                throw th;
            }
        }

        @Override // f.t
        public u r() {
            return a.this;
        }

        public String toString() {
            return "AsyncTimeout.source(" + this.f11587f + ")";
        }
    }

    /* JADX INFO: compiled from: AsyncTimeout.java */
    private static final class c extends Thread {
        c() {
            super("Okio Watchdog");
            setDaemon(true);
        }

        /* JADX WARN: Code restructure failed: missing block: B:14:0x0015, code lost:
        
            r1.t();
         */
        @Override // java.lang.Thread, java.lang.Runnable
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public void run() {
            /*
                r3 = this;
            L0:
                java.lang.Class<f.a> r0 = f.a.class
                monitor-enter(r0)     // Catch: java.lang.InterruptedException -> L0
                f.a r1 = f.a.i()     // Catch: java.lang.Throwable -> L19
                if (r1 != 0) goto Lb
                monitor-exit(r0)     // Catch: java.lang.Throwable -> L19
                goto L0
            Lb:
                f.a r2 = f.a.j     // Catch: java.lang.Throwable -> L19
                if (r1 != r2) goto L14
                r1 = 0
                f.a.j = r1     // Catch: java.lang.Throwable -> L19
                monitor-exit(r0)     // Catch: java.lang.Throwable -> L19
                return
            L14:
                monitor-exit(r0)     // Catch: java.lang.Throwable -> L19
                r1.t()     // Catch: java.lang.InterruptedException -> L0
                goto L0
            L19:
                r1 = move-exception
                monitor-exit(r0)     // Catch: java.lang.Throwable -> L19
                goto L1d
            L1c:
                throw r1
            L1d:
                goto L1c
            */
            throw new UnsupportedOperationException("Method not decompiled: f.a.c.run():void");
        }
    }

    static {
        long millis = TimeUnit.SECONDS.toMillis(60L);
        h = millis;
        i = TimeUnit.MILLISECONDS.toNanos(millis);
    }

    static a i() throws InterruptedException {
        a aVar = j.f11585f;
        if (aVar == null) {
            long jNanoTime = System.nanoTime();
            a.class.wait(h);
            if (j.f11585f != null || System.nanoTime() - jNanoTime < i) {
                return null;
            }
            return j;
        }
        long jP = aVar.p(System.nanoTime());
        if (jP > 0) {
            long j2 = jP / 1000000;
            a.class.wait(j2, (int) (jP - (1000000 * j2)));
            return null;
        }
        j.f11585f = aVar.f11585f;
        aVar.f11585f = null;
        return aVar;
    }

    private static synchronized boolean j(a aVar) {
        a aVar2 = j;
        while (true) {
            if (aVar2 == null) {
                return true;
            }
            a aVar3 = aVar2.f11585f;
            if (aVar3 == aVar) {
                aVar2.f11585f = aVar.f11585f;
                aVar.f11585f = null;
                return false;
            }
            aVar2 = aVar3;
        }
    }

    private long p(long j2) {
        return this.g - j2;
    }

    private static synchronized void q(a aVar, long j2, boolean z) {
        if (j == null) {
            j = new a();
            new c().start();
        }
        long jNanoTime = System.nanoTime();
        if (j2 != 0 && z) {
            aVar.g = Math.min(j2, aVar.c() - jNanoTime) + jNanoTime;
        } else if (j2 != 0) {
            aVar.g = j2 + jNanoTime;
        } else {
            if (!z) {
                throw new AssertionError();
            }
            aVar.g = aVar.c();
        }
        long jP = aVar.p(jNanoTime);
        a aVar2 = j;
        while (true) {
            a aVar3 = aVar2.f11585f;
            if (aVar3 == null || jP < aVar3.p(jNanoTime)) {
                break;
                break;
            }
            aVar2 = aVar2.f11585f;
        }
        aVar.f11585f = aVar2.f11585f;
        aVar2.f11585f = aVar;
        if (aVar2 == j) {
            a.class.notify();
        }
    }

    public final void k() {
        if (this.f11584e) {
            throw new IllegalStateException("Unbalanced enter/exit");
        }
        long jH = h();
        boolean zE = e();
        if (jH != 0 || zE) {
            this.f11584e = true;
            q(this, jH, zE);
        }
    }

    final IOException l(IOException iOException) throws IOException {
        return !n() ? iOException : o(iOException);
    }

    final void m(boolean z) throws IOException {
        if (n() && z) {
            throw o(null);
        }
    }

    public final boolean n() {
        if (!this.f11584e) {
            return false;
        }
        this.f11584e = false;
        return j(this);
    }

    protected IOException o(IOException iOException) {
        InterruptedIOException interruptedIOException = new InterruptedIOException("timeout");
        if (iOException != null) {
            interruptedIOException.initCause(iOException);
        }
        return interruptedIOException;
    }

    public final s r(s sVar) {
        return new C0352a(sVar);
    }

    public final t s(t tVar) {
        return new b(tVar);
    }

    protected void t() {
    }
}
