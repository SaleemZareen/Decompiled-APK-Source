package org.apache.http.impl.conn.s;

import java.io.IOException;
import java.util.concurrent.TimeUnit;
import org.apache.http.conn.ConnectionPoolTimeoutException;
import org.apache.http.conn.m;

/* JADX INFO: compiled from: ThreadSafeClientConnManager.java */
/* JADX INFO: loaded from: classes2.dex */
@Deprecated
public class g implements org.apache.http.conn.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final org.apache.commons.logging.a f12763a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    protected final org.apache.http.conn.s.i f12764b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    protected final d f12765c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    protected final org.apache.http.conn.d f12766d;

    /* JADX INFO: compiled from: ThreadSafeClientConnManager.java */
    class a implements org.apache.http.conn.e {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ e f12767a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ org.apache.http.conn.r.b f12768b;

        a(e eVar, org.apache.http.conn.r.b bVar) {
            this.f12767a = eVar;
            this.f12768b = bVar;
        }

        @Override // org.apache.http.conn.e
        public void a() {
            this.f12767a.a();
        }

        @Override // org.apache.http.conn.e
        public m b(long j, TimeUnit timeUnit) throws InterruptedException, ConnectionPoolTimeoutException {
            org.apache.http.j0.a.i(this.f12768b, "Route");
            if (g.this.f12763a.d()) {
                g.this.f12763a.a("Get connection: " + this.f12768b + ", timeout = " + j);
            }
            return new c(g.this, this.f12767a.b(j, timeUnit));
        }
    }

    @Deprecated
    public g(org.apache.http.g0.e eVar, org.apache.http.conn.s.i iVar) {
        org.apache.http.j0.a.i(iVar, "Scheme registry");
        this.f12763a = org.apache.commons.logging.h.n(g.class);
        this.f12764b = iVar;
        new org.apache.http.conn.q.c();
        this.f12766d = e(iVar);
        this.f12765c = (d) f(eVar);
    }

    @Override // org.apache.http.conn.b
    public org.apache.http.conn.s.i a() {
        return this.f12764b;
    }

    @Override // org.apache.http.conn.b
    public void b(m mVar, long j, TimeUnit timeUnit) {
        boolean zK;
        d dVar;
        org.apache.http.j0.a.a(mVar instanceof c, "Connection class mismatch, connection not obtained from this manager");
        c cVar = (c) mVar;
        if (cVar.o() != null) {
            org.apache.http.j0.b.a(cVar.i() == this, "Connection not obtained from this manager");
        }
        synchronized (cVar) {
            b bVar = (b) cVar.o();
            try {
                if (bVar == null) {
                    return;
                }
                try {
                    if (cVar.isOpen() && !cVar.k()) {
                        cVar.shutdown();
                    }
                    zK = cVar.k();
                    if (this.f12763a.d()) {
                        if (zK) {
                            this.f12763a.a("Released connection is reusable.");
                        } else {
                            this.f12763a.a("Released connection is not reusable.");
                        }
                    }
                    cVar.g();
                    dVar = this.f12765c;
                } catch (IOException e2) {
                    if (this.f12763a.d()) {
                        this.f12763a.b("Exception shutting down released connection.", e2);
                    }
                    zK = cVar.k();
                    if (this.f12763a.d()) {
                        if (zK) {
                            this.f12763a.a("Released connection is reusable.");
                        } else {
                            this.f12763a.a("Released connection is not reusable.");
                        }
                    }
                    cVar.g();
                    dVar = this.f12765c;
                }
                dVar.i(bVar, zK, j, timeUnit);
            } catch (Throwable th) {
                boolean zK2 = cVar.k();
                if (this.f12763a.d()) {
                    if (zK2) {
                        this.f12763a.a("Released connection is reusable.");
                    } else {
                        this.f12763a.a("Released connection is not reusable.");
                    }
                }
                cVar.g();
                this.f12765c.i(bVar, zK2, j, timeUnit);
                throw th;
            }
        }
    }

    @Override // org.apache.http.conn.b
    public org.apache.http.conn.e c(org.apache.http.conn.r.b bVar, Object obj) {
        return new a(this.f12765c.p(bVar, obj), bVar);
    }

    protected org.apache.http.conn.d e(org.apache.http.conn.s.i iVar) {
        return new org.apache.http.impl.conn.f(iVar);
    }

    @Deprecated
    protected org.apache.http.impl.conn.s.a f(org.apache.http.g0.e eVar) {
        return new d(this.f12766d, eVar);
    }

    protected void finalize() throws Throwable {
        try {
            shutdown();
        } finally {
            super.finalize();
        }
    }

    @Override // org.apache.http.conn.b
    public void shutdown() {
        this.f12763a.a("Shutting down");
        this.f12765c.q();
    }
}
