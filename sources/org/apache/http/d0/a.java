package org.apache.http.d0;

import java.io.IOException;
import java.net.SocketTimeoutException;
import org.apache.http.HttpException;
import org.apache.http.d0.h.j;
import org.apache.http.e0.g;
import org.apache.http.h;
import org.apache.http.k;
import org.apache.http.o;
import org.apache.http.q;
import org.apache.http.r;

/* JADX INFO: compiled from: AbstractHttpClientConnection.java */
/* JADX INFO: loaded from: classes2.dex */
@Deprecated
public abstract class a implements h {
    private org.apache.http.e0.f h = null;
    private g i = null;
    private org.apache.http.e0.b j = null;
    private org.apache.http.e0.c<q> k = null;
    private org.apache.http.e0.d<o> l = null;
    private e m = null;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final org.apache.http.d0.g.b f12554f = h();
    private final org.apache.http.d0.g.a g = g();

    @Override // org.apache.http.h
    public void E0(k kVar) throws HttpException, IOException {
        org.apache.http.j0.a.i(kVar, "HTTP request");
        d();
        if (kVar.c() == null) {
            return;
        }
        this.f12554f.b(this.i, kVar, kVar.c());
    }

    @Override // org.apache.http.h
    public void O(o oVar) throws HttpException, IOException {
        org.apache.http.j0.a.i(oVar, "HTTP request");
        d();
        this.l.a(oVar);
        this.m.a();
    }

    @Override // org.apache.http.i
    public boolean Q1() {
        if (!isOpen() || o()) {
            return true;
        }
        try {
            this.h.d(1);
            return o();
        } catch (SocketTimeoutException unused) {
            return false;
        } catch (IOException unused2) {
            return true;
        }
    }

    @Override // org.apache.http.h
    public void X(q qVar) throws HttpException, IOException {
        org.apache.http.j0.a.i(qVar, "HTTP response");
        d();
        qVar.d(this.g.a(this.h, qVar));
    }

    @Override // org.apache.http.h
    public boolean Y(int i) throws IOException {
        d();
        try {
            return this.h.d(i);
        } catch (SocketTimeoutException unused) {
            return false;
        }
    }

    @Override // org.apache.http.h
    public q Y0() throws HttpException, IOException {
        d();
        q qVar = (q) this.k.a();
        if (qVar.C().c() >= 200) {
            this.m.b();
        }
        return qVar;
    }

    protected abstract void d() throws IllegalStateException;

    protected e f(org.apache.http.e0.e eVar, org.apache.http.e0.e eVar2) {
        return new e(eVar, eVar2);
    }

    @Override // org.apache.http.h
    public void flush() throws IOException {
        d();
        m();
    }

    protected org.apache.http.d0.g.a g() {
        return new org.apache.http.d0.g.a(new org.apache.http.d0.g.c());
    }

    protected org.apache.http.d0.g.b h() {
        return new org.apache.http.d0.g.b(new org.apache.http.d0.g.d());
    }

    protected r i() {
        return c.f12555b;
    }

    protected org.apache.http.e0.d<o> j(g gVar, org.apache.http.g0.e eVar) {
        return new j(gVar, null, eVar);
    }

    protected abstract org.apache.http.e0.c<q> k(org.apache.http.e0.f fVar, r rVar, org.apache.http.g0.e eVar);

    protected void m() throws IOException {
        this.i.flush();
    }

    protected void n(org.apache.http.e0.f fVar, g gVar, org.apache.http.g0.e eVar) {
        org.apache.http.j0.a.i(fVar, "Input session buffer");
        this.h = fVar;
        org.apache.http.j0.a.i(gVar, "Output session buffer");
        this.i = gVar;
        if (fVar instanceof org.apache.http.e0.b) {
            this.j = (org.apache.http.e0.b) fVar;
        }
        this.k = k(fVar, i(), eVar);
        this.l = j(gVar, eVar);
        this.m = f(fVar.a(), gVar.a());
    }

    protected boolean o() {
        org.apache.http.e0.b bVar = this.j;
        return bVar != null && bVar.c();
    }
}
