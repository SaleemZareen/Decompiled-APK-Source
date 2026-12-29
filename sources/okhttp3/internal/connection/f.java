package okhttp3.internal.connection;

import e.a0;
import e.d0;
import e.e0;
import e.g0;
import e.i0;
import e.k0;
import e.n;
import e.p;
import e.v;
import e.x;
import e.z;
import f.l;
import f.u;
import java.io.IOException;
import java.lang.ref.Reference;
import java.net.ConnectException;
import java.net.ProtocolException;
import java.net.Proxy;
import java.net.Socket;
import java.net.SocketException;
import java.net.SocketTimeoutException;
import java.net.UnknownServiceException;
import java.security.cert.Certificate;
import java.security.cert.X509Certificate;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.TimeUnit;
import javax.net.ssl.SSLPeerUnverifiedException;
import javax.net.ssl.SSLSession;
import javax.net.ssl.SSLSocket;
import okhttp3.internal.http2.ConnectionShutdownException;
import okhttp3.internal.http2.StreamResetException;

/* JADX INFO: compiled from: RealConnection.java */
/* JADX INFO: loaded from: classes2.dex */
public final class f extends okhttp3.internal.http2.e.j implements n {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final g f12291b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final k0 f12292c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private Socket f12293d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private Socket f12294e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private x f12295f;
    private e0 g;
    private okhttp3.internal.http2.e h;
    private f.e i;
    private f.d j;
    boolean k;
    int l;
    int m;
    private int n;
    private int o = 1;
    final List<Reference<j>> p = new ArrayList();
    long q = Long.MAX_VALUE;

    public f(g gVar, k0 k0Var) {
        this.f12291b = gVar;
        this.f12292c = k0Var;
    }

    private void e(int i, int i2, e.j jVar, v vVar) throws IOException {
        Proxy proxyB = this.f12292c.b();
        this.f12293d = (proxyB.type() == Proxy.Type.DIRECT || proxyB.type() == Proxy.Type.HTTP) ? this.f12292c.a().j().createSocket() : new Socket(proxyB);
        vVar.f(jVar, this.f12292c.d(), proxyB);
        this.f12293d.setSoTimeout(i2);
        try {
            e.m0.j.f.l().h(this.f12293d, this.f12292c.d(), i);
            try {
                this.i = l.b(l.h(this.f12293d));
                this.j = l.a(l.e(this.f12293d));
            } catch (NullPointerException e2) {
                if ("throw with null exception".equals(e2.getMessage())) {
                    throw new IOException(e2);
                }
            }
        } catch (ConnectException e3) {
            ConnectException connectException = new ConnectException("Failed to connect to " + this.f12292c.d());
            connectException.initCause(e3);
            throw connectException;
        }
    }

    private void f(c cVar) throws Throwable {
        e.e eVarA = this.f12292c.a();
        SSLSocket sSLSocket = null;
        try {
            try {
                SSLSocket sSLSocket2 = (SSLSocket) eVarA.k().createSocket(this.f12293d, eVarA.l().m(), eVarA.l().z(), true);
                try {
                    p pVarA = cVar.a(sSLSocket2);
                    if (pVarA.f()) {
                        e.m0.j.f.l().g(sSLSocket2, eVarA.l().m(), eVarA.f());
                    }
                    sSLSocket2.startHandshake();
                    SSLSession session = sSLSocket2.getSession();
                    x xVarB = x.b(session);
                    if (eVarA.e().verify(eVarA.l().m(), session)) {
                        eVarA.a().a(eVarA.l().m(), xVarB.d());
                        String strN = pVarA.f() ? e.m0.j.f.l().n(sSLSocket2) : null;
                        this.f12294e = sSLSocket2;
                        this.i = l.b(l.h(sSLSocket2));
                        this.j = l.a(l.e(this.f12294e));
                        this.f12295f = xVarB;
                        this.g = strN != null ? e0.a(strN) : e0.HTTP_1_1;
                        if (sSLSocket2 != null) {
                            e.m0.j.f.l().a(sSLSocket2);
                            return;
                        }
                        return;
                    }
                    List<Certificate> listD = xVarB.d();
                    if (listD.isEmpty()) {
                        throw new SSLPeerUnverifiedException("Hostname " + eVarA.l().m() + " not verified (no certificates)");
                    }
                    X509Certificate x509Certificate = (X509Certificate) listD.get(0);
                    throw new SSLPeerUnverifiedException("Hostname " + eVarA.l().m() + " not verified:\n    certificate: " + e.l.c(x509Certificate) + "\n    DN: " + x509Certificate.getSubjectDN().getName() + "\n    subjectAltNames: " + e.m0.l.d.c(x509Certificate));
                } catch (AssertionError e2) {
                    e = e2;
                    if (!e.m0.e.z(e)) {
                        throw e;
                    }
                    throw new IOException(e);
                } catch (Throwable th) {
                    th = th;
                    sSLSocket = sSLSocket2;
                    if (sSLSocket != null) {
                        e.m0.j.f.l().a(sSLSocket);
                    }
                    e.m0.e.g(sSLSocket);
                    throw th;
                }
            } catch (AssertionError e3) {
                e = e3;
            }
        } catch (Throwable th2) {
            th = th2;
        }
    }

    private void g(int i, int i2, int i3, e.j jVar, v vVar) throws IOException {
        g0 g0VarI = i();
        z zVarI = g0VarI.i();
        for (int i4 = 0; i4 < 21; i4++) {
            e(i, i2, jVar, vVar);
            g0VarI = h(i2, i3, g0VarI, zVarI);
            if (g0VarI == null) {
                return;
            }
            e.m0.e.g(this.f12293d);
            this.f12293d = null;
            this.j = null;
            this.i = null;
            vVar.d(jVar, this.f12292c.d(), this.f12292c.b(), null);
        }
    }

    private g0 h(int i, int i2, g0 g0Var, z zVar) throws IOException {
        String str = "CONNECT " + e.m0.e.r(zVar, true) + " HTTP/1.1";
        while (true) {
            f.e eVar = this.i;
            e.m0.i.a aVar = new e.m0.i.a(null, null, eVar, this.j);
            TimeUnit timeUnit = TimeUnit.MILLISECONDS;
            eVar.r().g(i, timeUnit);
            this.j.r().g(i2, timeUnit);
            aVar.B(g0Var.d(), str);
            aVar.a();
            i0.a aVarG = aVar.g(false);
            aVarG.q(g0Var);
            i0 i0VarC = aVarG.c();
            aVar.A(i0VarC);
            int iD = i0VarC.d();
            if (iD == 200) {
                if (this.i.q().x0() && this.j.l().x0()) {
                    return null;
                }
                throw new IOException("TLS tunnel buffered too many bytes!");
            }
            if (iD != 407) {
                throw new IOException("Unexpected response code for CONNECT: " + i0VarC.d());
            }
            g0 g0VarA = this.f12292c.a().h().a(this.f12292c, i0VarC);
            if (g0VarA == null) {
                throw new IOException("Failed to authenticate with proxy");
            }
            if ("close".equalsIgnoreCase(i0VarC.g("Connection"))) {
                return g0VarA;
            }
            g0Var = g0VarA;
        }
    }

    private g0 i() throws IOException {
        g0.a aVar = new g0.a();
        aVar.g(this.f12292c.a().l());
        aVar.d("CONNECT", null);
        aVar.b("Host", e.m0.e.r(this.f12292c.a().l(), true));
        aVar.b("Proxy-Connection", "Keep-Alive");
        aVar.b("User-Agent", e.m0.f.a());
        g0 g0VarA = aVar.a();
        i0.a aVar2 = new i0.a();
        aVar2.q(g0VarA);
        aVar2.o(e0.HTTP_1_1);
        aVar2.g(407);
        aVar2.l("Preemptive Authenticate");
        aVar2.b(e.m0.e.f11472d);
        aVar2.r(-1L);
        aVar2.p(-1L);
        aVar2.i("Proxy-Authenticate", "OkHttp-Preemptive");
        g0 g0VarA2 = this.f12292c.a().h().a(this.f12292c, aVar2.c());
        return g0VarA2 != null ? g0VarA2 : g0VarA;
    }

    private void j(c cVar, int i, e.j jVar, v vVar) throws Throwable {
        if (this.f12292c.a().k() != null) {
            vVar.x(jVar);
            f(cVar);
            vVar.w(jVar, this.f12295f);
            if (this.g == e0.HTTP_2) {
                t(i);
                return;
            }
            return;
        }
        List<e0> listF = this.f12292c.a().f();
        e0 e0Var = e0.H2_PRIOR_KNOWLEDGE;
        if (!listF.contains(e0Var)) {
            this.f12294e = this.f12293d;
            this.g = e0.HTTP_1_1;
        } else {
            this.f12294e = this.f12293d;
            this.g = e0Var;
            t(i);
        }
    }

    private boolean r(List<k0> list) {
        int size = list.size();
        for (int i = 0; i < size; i++) {
            k0 k0Var = list.get(i);
            if (k0Var.b().type() == Proxy.Type.DIRECT && this.f12292c.b().type() == Proxy.Type.DIRECT && this.f12292c.d().equals(k0Var.d())) {
                return true;
            }
        }
        return false;
    }

    private void t(int i) throws IOException {
        this.f12294e.setSoTimeout(0);
        okhttp3.internal.http2.e.h hVar = new okhttp3.internal.http2.e.h(true);
        hVar.d(this.f12294e, this.f12292c.a().l().m(), this.i, this.j);
        hVar.b(this);
        hVar.c(i);
        okhttp3.internal.http2.e eVarA = hVar.a();
        this.h = eVarA;
        eVarA.R();
    }

    @Override // okhttp3.internal.http2.e.j
    public void a(okhttp3.internal.http2.e eVar) {
        synchronized (this.f12291b) {
            this.o = eVar.v();
        }
    }

    @Override // okhttp3.internal.http2.e.j
    public void b(okhttp3.internal.http2.h hVar) throws IOException {
        hVar.d(okhttp3.internal.http2.a.REFUSED_STREAM, null);
    }

    public void c() {
        e.m0.e.g(this.f12293d);
    }

    /* JADX WARN: Code duplicated, block: B:55:0x012f  */
    /* JADX WARN: Code duplicated, block: B:56:0x0135  */
    /* JADX WARN: Code duplicated, block: B:58:0x013a  */
    /* JADX WARN: Code duplicated, block: B:77:0x0142 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:78:0x0142 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:79:? A[LOOP:0: B:67:0x0088->B:79:?, LOOP_END, SYNTHETIC] */
    public void d(int i, int i2, int i3, int i4, boolean z, e.j jVar, v vVar) throws Throwable {
        if (this.g != null) {
            throw new IllegalStateException("already connected");
        }
        List<p> listB = this.f12292c.a().b();
        c cVar = new c(listB);
        if (this.f12292c.a().k() == null) {
            if (!listB.contains(p.h)) {
                throw new RouteException(new UnknownServiceException("CLEARTEXT communication not enabled for client"));
            }
            String strM = this.f12292c.a().l().m();
            if (!e.m0.j.f.l().q(strM)) {
                throw new RouteException(new UnknownServiceException("CLEARTEXT communication to " + strM + " not permitted by network security policy"));
            }
        } else if (this.f12292c.a().f().contains(e0.H2_PRIOR_KNOWLEDGE)) {
            throw new RouteException(new UnknownServiceException("H2_PRIOR_KNOWLEDGE cannot be used with HTTPS"));
        }
        RouteException routeException = null;
        while (true) {
            try {
                if (this.f12292c.c()) {
                    g(i, i2, i3, jVar, vVar);
                    if (this.f12293d == null) {
                        break;
                    }
                } else {
                    try {
                        e(i, i2, jVar, vVar);
                    } catch (IOException e2) {
                        e = e2;
                        e.m0.e.g(this.f12294e);
                        e.m0.e.g(this.f12293d);
                        this.f12294e = null;
                        this.f12293d = null;
                        this.i = null;
                        this.j = null;
                        this.f12295f = null;
                        this.g = null;
                        this.h = null;
                        vVar.e(jVar, this.f12292c.d(), this.f12292c.b(), null, e);
                        if (routeException == null) {
                            routeException = new RouteException(e);
                        } else {
                            routeException.a(e);
                        }
                        if (z) {
                            throw routeException;
                        }
                        if (cVar.b(e)) {
                            throw routeException;
                        }
                    }
                }
                try {
                    j(cVar, i4, jVar, vVar);
                    vVar.d(jVar, this.f12292c.d(), this.f12292c.b(), this.g);
                    break;
                } catch (IOException e3) {
                    e = e3;
                    e.m0.e.g(this.f12294e);
                    e.m0.e.g(this.f12293d);
                    this.f12294e = null;
                    this.f12293d = null;
                    this.i = null;
                    this.j = null;
                    this.f12295f = null;
                    this.g = null;
                    this.h = null;
                    vVar.e(jVar, this.f12292c.d(), this.f12292c.b(), null, e);
                    if (routeException == null) {
                        routeException = new RouteException(e);
                    } else {
                        routeException.a(e);
                    }
                    if (z) {
                        throw routeException;
                    }
                    if (cVar.b(e)) {
                        throw routeException;
                    }
                }
            } catch (IOException e4) {
                e = e4;
            }
        }
        if (this.f12292c.c() && this.f12293d == null) {
            throw new RouteException(new ProtocolException("Too many tunnel connections attempted: 21"));
        }
        if (this.h != null) {
            synchronized (this.f12291b) {
                this.o = this.h.v();
            }
        }
    }

    public x k() {
        return this.f12295f;
    }

    boolean l(e.e eVar, List<k0> list) {
        if (this.p.size() >= this.o || this.k || !e.m0.c.f11467a.e(this.f12292c.a(), eVar)) {
            return false;
        }
        if (eVar.l().m().equals(q().a().l().m())) {
            return true;
        }
        if (this.h == null || list == null || !r(list) || eVar.e() != e.m0.l.d.f11533a || !u(eVar.l())) {
            return false;
        }
        try {
            eVar.a().a(eVar.l().m(), k().d());
            return true;
        } catch (SSLPeerUnverifiedException unused) {
            return false;
        }
    }

    public boolean m(boolean z) {
        if (this.f12294e.isClosed() || this.f12294e.isInputShutdown() || this.f12294e.isOutputShutdown()) {
            return false;
        }
        okhttp3.internal.http2.e eVar = this.h;
        if (eVar != null) {
            return eVar.u(System.nanoTime());
        }
        if (z) {
            try {
                int soTimeout = this.f12294e.getSoTimeout();
                try {
                    this.f12294e.setSoTimeout(1);
                    if (this.i.x0()) {
                        this.f12294e.setSoTimeout(soTimeout);
                        return false;
                    }
                    this.f12294e.setSoTimeout(soTimeout);
                    return true;
                } catch (Throwable th) {
                    this.f12294e.setSoTimeout(soTimeout);
                    throw th;
                }
            } catch (SocketTimeoutException unused) {
            } catch (IOException unused2) {
                return false;
            }
        }
        return true;
    }

    public boolean n() {
        return this.h != null;
    }

    e.m0.h.c o(d0 d0Var, a0.a aVar) throws SocketException {
        if (this.h != null) {
            return new okhttp3.internal.http2.f(d0Var, this, aVar, this.h);
        }
        this.f12294e.setSoTimeout(aVar.b());
        u uVarR = this.i.r();
        long jB = aVar.b();
        TimeUnit timeUnit = TimeUnit.MILLISECONDS;
        uVarR.g(jB, timeUnit);
        this.j.r().g(aVar.c(), timeUnit);
        return new e.m0.i.a(d0Var, this, this.i, this.j);
    }

    public void p() {
        synchronized (this.f12291b) {
            this.k = true;
        }
    }

    public k0 q() {
        return this.f12292c;
    }

    public Socket s() {
        return this.f12294e;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("Connection{");
        sb.append(this.f12292c.a().l().m());
        sb.append(":");
        sb.append(this.f12292c.a().l().z());
        sb.append(", proxy=");
        sb.append(this.f12292c.b());
        sb.append(" hostAddress=");
        sb.append(this.f12292c.d());
        sb.append(" cipherSuite=");
        x xVar = this.f12295f;
        sb.append(xVar != null ? xVar.a() : "none");
        sb.append(" protocol=");
        sb.append(this.g);
        sb.append('}');
        return sb.toString();
    }

    public boolean u(z zVar) {
        if (zVar.z() != this.f12292c.a().l().z()) {
            return false;
        }
        if (zVar.m().equals(this.f12292c.a().l().m())) {
            return true;
        }
        return this.f12295f != null && e.m0.l.d.f11533a.e(zVar.m(), (X509Certificate) this.f12295f.d().get(0));
    }

    void v(IOException iOException) {
        synchronized (this.f12291b) {
            if (iOException instanceof StreamResetException) {
                okhttp3.internal.http2.a aVar = ((StreamResetException) iOException).f12318f;
                if (aVar == okhttp3.internal.http2.a.REFUSED_STREAM) {
                    int i = this.n + 1;
                    this.n = i;
                    if (i > 1) {
                        this.k = true;
                        this.l++;
                    }
                } else if (aVar != okhttp3.internal.http2.a.CANCEL) {
                    this.k = true;
                    this.l++;
                }
            } else if (!n() || (iOException instanceof ConnectionShutdownException)) {
                this.k = true;
                if (this.m == 0) {
                    if (iOException != null) {
                        this.f12291b.b(this.f12292c, iOException);
                    }
                    this.l++;
                }
            }
        }
    }
}
