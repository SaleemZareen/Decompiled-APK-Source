package org.apache.http.impl.conn;

import java.io.IOException;
import java.io.InterruptedIOException;
import java.net.InetAddress;
import java.net.Socket;
import java.util.concurrent.TimeUnit;
import javax.net.ssl.SSLSession;
import javax.net.ssl.SSLSocket;
import org.apache.http.HttpException;

/* JADX INFO: compiled from: ManagedClientConnectionImpl.java */
/* JADX INFO: loaded from: classes2.dex */
@Deprecated
class n implements org.apache.http.conn.m {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final org.apache.http.conn.b f12740f;
    private final org.apache.http.conn.d g;
    private volatile j h;
    private volatile boolean i;
    private volatile long j;

    n(org.apache.http.conn.b bVar, org.apache.http.conn.d dVar, j jVar) {
        org.apache.http.j0.a.i(bVar, "Connection manager");
        org.apache.http.j0.a.i(dVar, "Connection operator");
        org.apache.http.j0.a.i(jVar, "HTTP pool entry");
        this.f12740f = bVar;
        this.g = dVar;
        this.h = jVar;
        this.i = false;
        this.j = Long.MAX_VALUE;
    }

    private org.apache.http.conn.o b() {
        j jVar = this.h;
        if (jVar != null) {
            return jVar.a();
        }
        throw new ConnectionShutdownException();
    }

    private j d() {
        j jVar = this.h;
        if (jVar != null) {
            return jVar;
        }
        throw new ConnectionShutdownException();
    }

    private org.apache.http.conn.o g() {
        j jVar = this.h;
        if (jVar == null) {
            return null;
        }
        return jVar.a();
    }

    @Override // org.apache.http.conn.m
    public void A(boolean z, org.apache.http.g0.e eVar) throws IOException {
        org.apache.http.l lVarH;
        org.apache.http.conn.o oVarA;
        org.apache.http.j0.a.i(eVar, "HTTP parameters");
        synchronized (this) {
            if (this.h == null) {
                throw new ConnectionShutdownException();
            }
            org.apache.http.conn.r.f fVarJ = this.h.j();
            org.apache.http.j0.b.b(fVarJ, "Route tracker");
            org.apache.http.j0.b.a(fVarJ.p(), "Connection not open");
            org.apache.http.j0.b.a(!fVarJ.e(), "Connection is already tunnelled");
            lVarH = fVarJ.h();
            oVarA = this.h.a();
        }
        oVarA.w0(null, lVarH, z, eVar);
        synchronized (this) {
            if (this.h == null) {
                throw new InterruptedIOException();
            }
            this.h.j().t(z);
        }
    }

    @Override // org.apache.http.h
    public void E0(org.apache.http.k kVar) throws HttpException, IOException {
        b().E0(kVar);
    }

    @Override // org.apache.http.i
    public void J(int i) {
        b().J(i);
    }

    @Override // org.apache.http.conn.m
    public void J1() {
        this.i = false;
    }

    @Override // org.apache.http.h
    public void O(org.apache.http.o oVar) throws HttpException, IOException {
        b().O(oVar);
    }

    @Override // org.apache.http.i
    public boolean Q1() {
        org.apache.http.conn.o oVarG = g();
        if (oVarG != null) {
            return oVarG.Q1();
        }
        return true;
    }

    @Override // org.apache.http.conn.m
    public void T1(Object obj) {
        d().e(obj);
    }

    @Override // org.apache.http.h
    public void X(org.apache.http.q qVar) throws HttpException, IOException {
        b().X(qVar);
    }

    @Override // org.apache.http.conn.m
    public void X0(long j, TimeUnit timeUnit) {
        if (j > 0) {
            this.j = timeUnit.toMillis(j);
        } else {
            this.j = -1L;
        }
    }

    @Override // org.apache.http.h
    public boolean Y(int i) throws IOException {
        return b().Y(i);
    }

    @Override // org.apache.http.h
    public org.apache.http.q Y0() throws HttpException, IOException {
        return b().Y0();
    }

    j a() {
        j jVar = this.h;
        this.h = null;
        return jVar;
    }

    @Override // org.apache.http.conn.m
    public void b1() {
        this.i = true;
    }

    @Override // org.apache.http.i, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        j jVar = this.h;
        if (jVar != null) {
            org.apache.http.conn.o oVarA = jVar.a();
            jVar.j().r();
            oVarA.close();
        }
    }

    @Override // org.apache.http.conn.g
    public void f() {
        synchronized (this) {
            if (this.h == null) {
                return;
            }
            this.i = false;
            try {
                this.h.a().shutdown();
            } catch (IOException unused) {
            }
            this.f12740f.b(this, this.j, TimeUnit.MILLISECONDS);
            this.h = null;
        }
    }

    @Override // org.apache.http.h
    public void flush() throws IOException {
        b().flush();
    }

    @Override // org.apache.http.conn.g
    public void h() {
        synchronized (this) {
            if (this.h == null) {
                return;
            }
            this.f12740f.b(this, this.j, TimeUnit.MILLISECONDS);
            this.h = null;
        }
    }

    public org.apache.http.conn.b i() {
        return this.f12740f;
    }

    @Override // org.apache.http.i
    public boolean isOpen() {
        org.apache.http.conn.o oVarG = g();
        if (oVarG != null) {
            return oVarG.isOpen();
        }
        return false;
    }

    j j() {
        return this.h;
    }

    public boolean k() {
        return this.i;
    }

    @Override // org.apache.http.conn.m
    public void m1(org.apache.http.conn.r.b bVar, org.apache.http.i0.e eVar, org.apache.http.g0.e eVar2) throws IOException {
        org.apache.http.conn.o oVarA;
        org.apache.http.j0.a.i(bVar, "Route");
        org.apache.http.j0.a.i(eVar2, "HTTP parameters");
        synchronized (this) {
            if (this.h == null) {
                throw new ConnectionShutdownException();
            }
            org.apache.http.conn.r.f fVarJ = this.h.j();
            org.apache.http.j0.b.b(fVarJ, "Route tracker");
            org.apache.http.j0.b.a(!fVarJ.p(), "Connection already open");
            oVarA = this.h.a();
        }
        org.apache.http.l lVarK = bVar.k();
        this.g.b(oVarA, lVarK != null ? lVarK : bVar.h(), bVar.d(), eVar, eVar2);
        synchronized (this) {
            if (this.h == null) {
                throw new InterruptedIOException();
            }
            org.apache.http.conn.r.f fVarJ2 = this.h.j();
            if (lVarK == null) {
                fVarJ2.m(oVarA.c());
            } else {
                fVarJ2.l(lVarK, oVarA.c());
            }
        }
    }

    @Override // org.apache.http.m
    public InetAddress p1() {
        return b().p1();
    }

    @Override // org.apache.http.m
    public int s0() {
        return b().s0();
    }

    @Override // org.apache.http.i
    public void shutdown() throws IOException {
        j jVar = this.h;
        if (jVar != null) {
            org.apache.http.conn.o oVarA = jVar.a();
            jVar.j().r();
            oVarA.shutdown();
        }
    }

    @Override // org.apache.http.conn.n
    public SSLSession v1() {
        Socket socketQ0 = b().q0();
        if (socketQ0 instanceof SSLSocket) {
            return ((SSLSocket) socketQ0).getSession();
        }
        return null;
    }

    @Override // org.apache.http.conn.m, org.apache.http.conn.l
    public org.apache.http.conn.r.b w() {
        return d().h();
    }

    @Override // org.apache.http.conn.m
    public void z(org.apache.http.i0.e eVar, org.apache.http.g0.e eVar2) throws IOException {
        org.apache.http.l lVarH;
        org.apache.http.conn.o oVarA;
        org.apache.http.j0.a.i(eVar2, "HTTP parameters");
        synchronized (this) {
            if (this.h == null) {
                throw new ConnectionShutdownException();
            }
            org.apache.http.conn.r.f fVarJ = this.h.j();
            org.apache.http.j0.b.b(fVarJ, "Route tracker");
            org.apache.http.j0.b.a(fVarJ.p(), "Connection not open");
            org.apache.http.j0.b.a(fVarJ.e(), "Protocol layering without a tunnel not supported");
            org.apache.http.j0.b.a(!fVarJ.i(), "Multiple protocol layering not supported");
            lVarH = fVarJ.h();
            oVarA = this.h.a();
        }
        this.g.a(oVarA, lVarH, eVar, eVar2);
        synchronized (this) {
            if (this.h == null) {
                throw new InterruptedIOException();
            }
            this.h.j().q(oVarA.c());
        }
    }
}
