package org.apache.http.impl.conn;

import java.io.IOException;
import java.io.InterruptedIOException;

/* JADX INFO: compiled from: AbstractPoolEntry.java */
/* JADX INFO: loaded from: classes2.dex */
@Deprecated
public abstract class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected final org.apache.http.conn.d f12714a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    protected final org.apache.http.conn.o f12715b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    protected volatile org.apache.http.conn.r.b f12716c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    protected volatile Object f12717d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    protected volatile org.apache.http.conn.r.f f12718e;

    protected b(org.apache.http.conn.d dVar, org.apache.http.conn.r.b bVar) {
        org.apache.http.j0.a.i(dVar, "Connection operator");
        this.f12714a = dVar;
        this.f12715b = dVar.c();
        this.f12716c = bVar;
        this.f12718e = null;
    }

    public Object a() {
        return this.f12717d;
    }

    public void b(org.apache.http.i0.e eVar, org.apache.http.g0.e eVar2) throws IOException {
        org.apache.http.j0.a.i(eVar2, "HTTP parameters");
        org.apache.http.j0.b.b(this.f12718e, "Route tracker");
        org.apache.http.j0.b.a(this.f12718e.p(), "Connection not open");
        org.apache.http.j0.b.a(this.f12718e.e(), "Protocol layering without a tunnel not supported");
        org.apache.http.j0.b.a(!this.f12718e.i(), "Multiple protocol layering not supported");
        this.f12714a.a(this.f12715b, this.f12718e.h(), eVar, eVar2);
        this.f12718e.q(this.f12715b.c());
    }

    public void c(org.apache.http.conn.r.b bVar, org.apache.http.i0.e eVar, org.apache.http.g0.e eVar2) throws IOException {
        org.apache.http.j0.a.i(bVar, "Route");
        org.apache.http.j0.a.i(eVar2, "HTTP parameters");
        if (this.f12718e != null) {
            org.apache.http.j0.b.a(!this.f12718e.p(), "Connection already open");
        }
        this.f12718e = new org.apache.http.conn.r.f(bVar);
        org.apache.http.l lVarK = bVar.k();
        this.f12714a.b(this.f12715b, lVarK != null ? lVarK : bVar.h(), bVar.d(), eVar, eVar2);
        org.apache.http.conn.r.f fVar = this.f12718e;
        if (fVar == null) {
            throw new InterruptedIOException("Request aborted");
        }
        if (lVarK == null) {
            fVar.m(this.f12715b.c());
        } else {
            fVar.l(lVarK, this.f12715b.c());
        }
    }

    public void d(Object obj) {
        this.f12717d = obj;
    }

    protected void e() {
        this.f12718e = null;
        this.f12717d = null;
    }

    public void f(boolean z, org.apache.http.g0.e eVar) throws IOException {
        org.apache.http.j0.a.i(eVar, "HTTP parameters");
        org.apache.http.j0.b.b(this.f12718e, "Route tracker");
        org.apache.http.j0.b.a(this.f12718e.p(), "Connection not open");
        org.apache.http.j0.b.a(!this.f12718e.e(), "Connection is already tunnelled");
        this.f12715b.w0(null, this.f12718e.h(), z, eVar);
        this.f12718e.t(z);
    }
}
