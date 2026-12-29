package org.apache.http.impl.conn.s;

import java.io.IOException;
import java.util.Date;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.Map;
import java.util.Queue;
import java.util.Set;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.locks.Condition;
import java.util.concurrent.locks.Lock;
import org.apache.http.conn.ConnectionPoolTimeoutException;
import org.apache.http.conn.o;

/* JADX INFO: compiled from: ConnPoolByRoute.java */
/* JADX INFO: loaded from: classes2.dex */
@Deprecated
public class d extends org.apache.http.impl.conn.s.a {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final org.apache.commons.logging.a f12749c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Lock f12750d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    protected final org.apache.http.conn.d f12751e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    protected final org.apache.http.conn.q.b f12752f;
    protected final Set<b> g;
    protected final Queue<b> h;
    protected final Queue<h> i;
    protected final Map<org.apache.http.conn.r.b, f> j;
    private final long k;
    private final TimeUnit l;
    protected volatile boolean m;
    protected volatile int n;
    protected volatile int o;

    /* JADX INFO: compiled from: ConnPoolByRoute.java */
    class a implements e {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ i f12753a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ org.apache.http.conn.r.b f12754b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ Object f12755c;

        a(i iVar, org.apache.http.conn.r.b bVar, Object obj) {
            this.f12753a = iVar;
            this.f12754b = bVar;
            this.f12755c = obj;
        }

        @Override // org.apache.http.impl.conn.s.e
        public void a() {
            d.this.f12750d.lock();
            try {
                this.f12753a.a();
            } finally {
                d.this.f12750d.unlock();
            }
        }

        @Override // org.apache.http.impl.conn.s.e
        public b b(long j, TimeUnit timeUnit) throws InterruptedException, ConnectionPoolTimeoutException {
            return d.this.j(this.f12754b, this.f12755c, j, timeUnit, this.f12753a);
        }
    }

    public d(org.apache.http.conn.d dVar, org.apache.http.conn.q.b bVar, int i) {
        this(dVar, bVar, i, -1L, TimeUnit.MILLISECONDS);
    }

    private void b(b bVar) {
        o oVarG = bVar.g();
        if (oVarG != null) {
            try {
                oVarG.close();
            } catch (IOException e2) {
                this.f12749c.b("I/O error closing connection", e2);
            }
        }
    }

    protected b c(f fVar, org.apache.http.conn.d dVar) {
        if (this.f12749c.d()) {
            this.f12749c.a("Creating new connection [" + fVar.h() + "]");
        }
        b bVar = new b(dVar, fVar.h(), this.k, this.l);
        this.f12750d.lock();
        try {
            fVar.b(bVar);
            this.o++;
            this.g.add(bVar);
            return bVar;
        } finally {
            this.f12750d.unlock();
        }
    }

    protected Queue<b> d() {
        return new LinkedList();
    }

    protected Map<org.apache.http.conn.r.b, f> e() {
        return new HashMap();
    }

    protected Queue<h> f() {
        return new LinkedList();
    }

    protected void g(b bVar) {
        org.apache.http.conn.r.b bVarH = bVar.h();
        if (this.f12749c.d()) {
            this.f12749c.a("Deleting connection [" + bVarH + "][" + bVar.a() + "]");
        }
        this.f12750d.lock();
        try {
            b(bVar);
            f fVarL = l(bVarH, true);
            fVarL.c(bVar);
            this.o--;
            if (fVarL.j()) {
                this.j.remove(bVarH);
            }
        } finally {
            this.f12750d.unlock();
        }
    }

    protected void h() {
        this.f12750d.lock();
        try {
            b bVarRemove = this.h.remove();
            if (bVarRemove != null) {
                g(bVarRemove);
            } else if (this.f12749c.d()) {
                this.f12749c.a("No free connection to delete");
            }
        } finally {
            this.f12750d.unlock();
        }
    }

    public void i(b bVar, boolean z, long j, TimeUnit timeUnit) {
        String str;
        org.apache.http.conn.r.b bVarH = bVar.h();
        if (this.f12749c.d()) {
            this.f12749c.a("Releasing connection [" + bVarH + "][" + bVar.a() + "]");
        }
        this.f12750d.lock();
        try {
            if (this.m) {
                b(bVar);
                return;
            }
            this.g.remove(bVar);
            f fVarL = l(bVarH, true);
            if (!z || fVarL.f() < 0) {
                b(bVar);
                fVarL.d();
                this.o--;
            } else {
                if (this.f12749c.d()) {
                    if (j > 0) {
                        str = "for " + j + " " + timeUnit;
                    } else {
                        str = "indefinitely";
                    }
                    this.f12749c.a("Pooling connection [" + bVarH + "][" + bVar.a() + "]; keep alive " + str);
                }
                fVarL.e(bVar);
                bVar.j(j, timeUnit);
                this.h.add(bVar);
            }
            o(fVarL);
        } finally {
            this.f12750d.unlock();
        }
    }

    protected b j(org.apache.http.conn.r.b bVar, Object obj, long j, TimeUnit timeUnit, i iVar) throws ConnectionPoolTimeoutException, InterruptedException {
        b bVarK = null;
        Date date = j > 0 ? new Date(System.currentTimeMillis() + timeUnit.toMillis(j)) : null;
        this.f12750d.lock();
        try {
            f fVarL = l(bVar, true);
            h hVarN = null;
            while (bVarK == null) {
                org.apache.http.j0.b.a(!this.m, "Connection pool shut down");
                if (this.f12749c.d()) {
                    this.f12749c.a("[" + bVar + "] total kept alive: " + this.h.size() + ", total issued: " + this.g.size() + ", total allocated: " + this.o + " out of " + this.n);
                }
                bVarK = k(fVarL, obj);
                if (bVarK != null) {
                    break;
                }
                boolean z = fVarL.f() > 0;
                if (this.f12749c.d()) {
                    this.f12749c.a("Available capacity: " + fVarL.f() + " out of " + fVarL.g() + " [" + bVar + "][" + obj + "]");
                }
                if (z && this.o < this.n) {
                    bVarK = c(fVarL, this.f12751e);
                } else if (!z || this.h.isEmpty()) {
                    if (this.f12749c.d()) {
                        this.f12749c.a("Need to wait for connection [" + bVar + "][" + obj + "]");
                    }
                    if (hVarN == null) {
                        hVarN = n(this.f12750d.newCondition(), fVarL);
                        iVar.b(hVarN);
                    }
                    try {
                        fVarL.l(hVarN);
                        this.i.add(hVarN);
                        boolean zA = hVarN.a(date);
                        fVarL.m(hVarN);
                        this.i.remove(hVarN);
                        if (!zA && date != null && date.getTime() <= System.currentTimeMillis()) {
                            throw new ConnectionPoolTimeoutException("Timeout waiting for connection from pool");
                        }
                    } catch (Throwable th) {
                        fVarL.m(hVarN);
                        this.i.remove(hVarN);
                        throw th;
                    }
                } else {
                    h();
                    fVarL = l(bVar, true);
                    bVarK = c(fVarL, this.f12751e);
                }
            }
            this.f12750d.unlock();
            return bVarK;
        } catch (Throwable th2) {
            this.f12750d.unlock();
            throw th2;
        }
    }

    protected b k(f fVar, Object obj) {
        this.f12750d.lock();
        boolean z = false;
        b bVarA = null;
        while (!z) {
            try {
                bVarA = fVar.a(obj);
                if (bVarA != null) {
                    if (this.f12749c.d()) {
                        this.f12749c.a("Getting free connection [" + fVar.h() + "][" + obj + "]");
                    }
                    this.h.remove(bVarA);
                    if (bVarA.i(System.currentTimeMillis())) {
                        if (this.f12749c.d()) {
                            this.f12749c.a("Closing expired free connection [" + fVar.h() + "][" + obj + "]");
                        }
                        b(bVarA);
                        fVar.d();
                        this.o--;
                    } else {
                        this.g.add(bVarA);
                    }
                } else if (this.f12749c.d()) {
                    this.f12749c.a("No free connections [" + fVar.h() + "][" + obj + "]");
                }
                z = true;
            } catch (Throwable th) {
                this.f12750d.unlock();
                throw th;
            }
        }
        this.f12750d.unlock();
        return bVarA;
    }

    protected f l(org.apache.http.conn.r.b bVar, boolean z) {
        this.f12750d.lock();
        try {
            f fVarM = this.j.get(bVar);
            if (fVarM == null && z) {
                fVarM = m(bVar);
                this.j.put(bVar, fVarM);
            }
            return fVarM;
        } finally {
            this.f12750d.unlock();
        }
    }

    protected f m(org.apache.http.conn.r.b bVar) {
        return new f(bVar, this.f12752f);
    }

    protected h n(Condition condition, f fVar) {
        return new h(condition, fVar);
    }

    /* JADX WARN: Code duplicated, block: B:10:0x0039 A[Catch: all -> 0x0074, TryCatch #0 {all -> 0x0074, blocks: (B:4:0x0007, B:6:0x000d, B:8:0x0015, B:9:0x0034, B:21:0x006b, B:10:0x0039, B:12:0x0041, B:14:0x0049, B:15:0x0050, B:16:0x0059, B:18:0x0061), top: B:27:0x0007 }] */
    /* JADX WARN: Code duplicated, block: B:12:0x0041 A[Catch: all -> 0x0074, TryCatch #0 {all -> 0x0074, blocks: (B:4:0x0007, B:6:0x000d, B:8:0x0015, B:9:0x0034, B:21:0x006b, B:10:0x0039, B:12:0x0041, B:14:0x0049, B:15:0x0050, B:16:0x0059, B:18:0x0061), top: B:27:0x0007 }] */
    /* JADX WARN: Code duplicated, block: B:14:0x0049 A[Catch: all -> 0x0074, TryCatch #0 {all -> 0x0074, blocks: (B:4:0x0007, B:6:0x000d, B:8:0x0015, B:9:0x0034, B:21:0x006b, B:10:0x0039, B:12:0x0041, B:14:0x0049, B:15:0x0050, B:16:0x0059, B:18:0x0061), top: B:27:0x0007 }] */
    /* JADX WARN: Code duplicated, block: B:16:0x0059 A[Catch: all -> 0x0074, TryCatch #0 {all -> 0x0074, blocks: (B:4:0x0007, B:6:0x000d, B:8:0x0015, B:9:0x0034, B:21:0x006b, B:10:0x0039, B:12:0x0041, B:14:0x0049, B:15:0x0050, B:16:0x0059, B:18:0x0061), top: B:27:0x0007 }] */
    /* JADX WARN: Code duplicated, block: B:18:0x0061 A[Catch: all -> 0x0074, TryCatch #0 {all -> 0x0074, blocks: (B:4:0x0007, B:6:0x000d, B:8:0x0015, B:9:0x0034, B:21:0x006b, B:10:0x0039, B:12:0x0041, B:14:0x0049, B:15:0x0050, B:16:0x0059, B:18:0x0061), top: B:27:0x0007 }] */
    protected void o(f fVar) {
        h hVarK;
        this.f12750d.lock();
        if (fVar != null) {
            try {
                if (fVar.i()) {
                    if (this.f12749c.d()) {
                        this.f12749c.a("Notifying thread waiting on pool [" + fVar.h() + "]");
                    }
                    hVarK = fVar.k();
                } else if (this.i.isEmpty()) {
                    if (this.f12749c.d()) {
                        this.f12749c.a("Notifying no-one, there are no waiting threads");
                    }
                    hVarK = null;
                } else {
                    if (this.f12749c.d()) {
                        this.f12749c.a("Notifying thread waiting on any pool");
                    }
                    hVarK = this.i.remove();
                }
            } finally {
                this.f12750d.unlock();
            }
        } else if (this.i.isEmpty()) {
            if (this.f12749c.d()) {
                this.f12749c.a("Notifying thread waiting on any pool");
            }
            hVarK = this.i.remove();
        } else {
            if (this.f12749c.d()) {
                this.f12749c.a("Notifying no-one, there are no waiting threads");
            }
            hVarK = null;
        }
        if (hVarK != null) {
            hVarK.c();
        }
    }

    public e p(org.apache.http.conn.r.b bVar, Object obj) {
        return new a(new i(), bVar, obj);
    }

    public void q() {
        this.f12750d.lock();
        try {
            if (this.m) {
                return;
            }
            this.m = true;
            Iterator<b> it = this.g.iterator();
            while (it.hasNext()) {
                b next = it.next();
                it.remove();
                b(next);
            }
            Iterator<b> it2 = this.h.iterator();
            while (it2.hasNext()) {
                b next2 = it2.next();
                it2.remove();
                if (this.f12749c.d()) {
                    this.f12749c.a("Closing connection [" + next2.h() + "][" + next2.a() + "]");
                }
                b(next2);
            }
            Iterator<h> it3 = this.i.iterator();
            while (it3.hasNext()) {
                h next3 = it3.next();
                it3.remove();
                next3.c();
            }
            this.j.clear();
        } finally {
            this.f12750d.unlock();
        }
    }

    public d(org.apache.http.conn.d dVar, org.apache.http.conn.q.b bVar, int i, long j, TimeUnit timeUnit) {
        this.f12749c = org.apache.commons.logging.h.n(d.class);
        org.apache.http.j0.a.i(dVar, "Connection operator");
        org.apache.http.j0.a.i(bVar, "Connections per route");
        this.f12750d = this.f12746a;
        this.g = this.f12747b;
        this.f12751e = dVar;
        this.f12752f = bVar;
        this.n = i;
        this.h = d();
        this.i = f();
        this.j = e();
        this.k = j;
        this.l = timeUnit;
    }

    @Deprecated
    public d(org.apache.http.conn.d dVar, org.apache.http.g0.e eVar) {
        this(dVar, org.apache.http.conn.q.a.a(eVar), org.apache.http.conn.q.a.b(eVar));
    }
}
