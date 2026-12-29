package org.apache.http.impl.conn;

import java.io.IOException;
import java.net.InetAddress;
import java.net.Socket;
import java.util.concurrent.TimeUnit;
import javax.net.ssl.SSLSession;
import javax.net.ssl.SSLSocket;
import org.apache.http.HttpException;

/* JADX INFO: compiled from: AbstractClientConnAdapter.java */
/* JADX INFO: loaded from: classes2.dex */
@Deprecated
public abstract class a implements org.apache.http.conn.m, org.apache.http.i0.e {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final org.apache.http.conn.b f12713f;
    private volatile org.apache.http.conn.o g;
    private volatile boolean h = false;
    private volatile boolean i = false;
    private volatile long j = Long.MAX_VALUE;

    protected a(org.apache.http.conn.b bVar, org.apache.http.conn.o oVar) {
        this.f12713f = bVar;
        this.g = oVar;
    }

    @Override // org.apache.http.h
    public void E0(org.apache.http.k kVar) throws HttpException, IOException {
        org.apache.http.conn.o oVarJ = j();
        d(oVarJ);
        J1();
        oVarJ.E0(kVar);
    }

    @Override // org.apache.http.i
    public void J(int i) {
        org.apache.http.conn.o oVarJ = j();
        d(oVarJ);
        oVarJ.J(i);
    }

    @Override // org.apache.http.conn.m
    public void J1() {
        this.h = false;
    }

    @Override // org.apache.http.h
    public void O(org.apache.http.o oVar) throws HttpException, IOException {
        org.apache.http.conn.o oVarJ = j();
        d(oVarJ);
        J1();
        oVarJ.O(oVar);
    }

    @Override // org.apache.http.i
    public boolean Q1() {
        org.apache.http.conn.o oVarJ;
        if (m() || (oVarJ = j()) == null) {
            return true;
        }
        return oVarJ.Q1();
    }

    @Override // org.apache.http.h
    public void X(org.apache.http.q qVar) throws HttpException, IOException {
        org.apache.http.conn.o oVarJ = j();
        d(oVarJ);
        J1();
        oVarJ.X(qVar);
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
        org.apache.http.conn.o oVarJ = j();
        d(oVarJ);
        return oVarJ.Y(i);
    }

    @Override // org.apache.http.h
    public org.apache.http.q Y0() throws HttpException, IOException {
        org.apache.http.conn.o oVarJ = j();
        d(oVarJ);
        J1();
        return oVarJ.Y0();
    }

    @Override // org.apache.http.i0.e
    public Object a(String str) {
        org.apache.http.conn.o oVarJ = j();
        d(oVarJ);
        if (oVarJ instanceof org.apache.http.i0.e) {
            return ((org.apache.http.i0.e) oVarJ).a(str);
        }
        return null;
    }

    @Override // org.apache.http.i0.e
    public void b(String str, Object obj) {
        org.apache.http.conn.o oVarJ = j();
        d(oVarJ);
        if (oVarJ instanceof org.apache.http.i0.e) {
            ((org.apache.http.i0.e) oVarJ).b(str, obj);
        }
    }

    @Override // org.apache.http.conn.m
    public void b1() {
        this.h = true;
    }

    protected final void d(org.apache.http.conn.o oVar) throws ConnectionShutdownException {
        if (m() || oVar == null) {
            throw new ConnectionShutdownException();
        }
    }

    @Override // org.apache.http.conn.g
    public synchronized void f() {
        if (this.i) {
            return;
        }
        this.i = true;
        J1();
        try {
            shutdown();
        } catch (IOException unused) {
        }
        this.f12713f.b(this, this.j, TimeUnit.MILLISECONDS);
    }

    @Override // org.apache.http.h
    public void flush() throws IOException {
        org.apache.http.conn.o oVarJ = j();
        d(oVarJ);
        oVarJ.flush();
    }

    protected synchronized void g() {
        this.g = null;
        this.j = Long.MAX_VALUE;
    }

    @Override // org.apache.http.conn.g
    public synchronized void h() {
        if (this.i) {
            return;
        }
        this.i = true;
        this.f12713f.b(this, this.j, TimeUnit.MILLISECONDS);
    }

    protected org.apache.http.conn.b i() {
        return this.f12713f;
    }

    @Override // org.apache.http.i
    public boolean isOpen() {
        org.apache.http.conn.o oVarJ = j();
        if (oVarJ == null) {
            return false;
        }
        return oVarJ.isOpen();
    }

    protected org.apache.http.conn.o j() {
        return this.g;
    }

    public boolean k() {
        return this.h;
    }

    protected boolean m() {
        return this.i;
    }

    @Override // org.apache.http.m
    public InetAddress p1() {
        org.apache.http.conn.o oVarJ = j();
        d(oVarJ);
        return oVarJ.p1();
    }

    @Override // org.apache.http.m
    public int s0() {
        org.apache.http.conn.o oVarJ = j();
        d(oVarJ);
        return oVarJ.s0();
    }

    @Override // org.apache.http.conn.n
    public SSLSession v1() {
        org.apache.http.conn.o oVarJ = j();
        d(oVarJ);
        if (!isOpen()) {
            return null;
        }
        Socket socketQ0 = oVarJ.q0();
        if (socketQ0 instanceof SSLSocket) {
            return ((SSLSocket) socketQ0).getSession();
        }
        return null;
    }
}
