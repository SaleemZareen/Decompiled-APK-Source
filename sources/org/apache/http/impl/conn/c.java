package org.apache.http.impl.conn;

import java.io.IOException;

/* JADX INFO: compiled from: AbstractPooledConnAdapter.java */
/* JADX INFO: loaded from: classes2.dex */
@Deprecated
public abstract class c extends a {
    protected volatile b k;

    protected c(org.apache.http.conn.b bVar, b bVar2) {
        super(bVar, bVar2.f12715b);
        this.k = bVar2;
    }

    @Override // org.apache.http.conn.m
    public void A(boolean z, org.apache.http.g0.e eVar) throws IOException {
        b bVarO = o();
        n(bVarO);
        bVarO.f(z, eVar);
    }

    @Override // org.apache.http.conn.m
    public void T1(Object obj) {
        b bVarO = o();
        n(bVarO);
        bVarO.d(obj);
    }

    @Override // org.apache.http.i, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        b bVarO = o();
        if (bVarO != null) {
            bVarO.e();
        }
        org.apache.http.conn.o oVarJ = j();
        if (oVarJ != null) {
            oVarJ.close();
        }
    }

    @Override // org.apache.http.impl.conn.a
    protected synchronized void g() {
        this.k = null;
        super.g();
    }

    @Override // org.apache.http.conn.m
    public void m1(org.apache.http.conn.r.b bVar, org.apache.http.i0.e eVar, org.apache.http.g0.e eVar2) throws IOException {
        b bVarO = o();
        n(bVarO);
        bVarO.c(bVar, eVar, eVar2);
    }

    protected void n(b bVar) {
        if (m() || bVar == null) {
            throw new ConnectionShutdownException();
        }
    }

    @Deprecated
    protected b o() {
        return this.k;
    }

    @Override // org.apache.http.i
    public void shutdown() throws IOException {
        b bVarO = o();
        if (bVarO != null) {
            bVarO.e();
        }
        org.apache.http.conn.o oVarJ = j();
        if (oVarJ != null) {
            oVarJ.shutdown();
        }
    }

    @Override // org.apache.http.conn.m, org.apache.http.conn.l
    public org.apache.http.conn.r.b w() {
        b bVarO = o();
        n(bVarO);
        if (bVarO.f12718e == null) {
            return null;
        }
        return bVarO.f12718e.s();
    }

    @Override // org.apache.http.conn.m
    public void z(org.apache.http.i0.e eVar, org.apache.http.g0.e eVar2) throws IOException {
        b bVarO = o();
        n(bVarO);
        bVarO.b(eVar, eVar2);
    }
}
