package e;

import java.io.IOException;
import java.net.InetAddress;
import java.net.InetSocketAddress;
import java.net.Proxy;
import java.util.List;

/* JADX INFO: compiled from: EventListener.java */
/* JADX INFO: loaded from: classes2.dex */
public abstract class v {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final v f11559a = new a();

    /* JADX INFO: compiled from: EventListener.java */
    class a extends v {
        a() {
        }
    }

    /* JADX INFO: compiled from: EventListener.java */
    public interface b {
        v a(j jVar);
    }

    static b k(final v vVar) {
        return new b() { // from class: e.d
            @Override // e.v.b
            public final v a(j jVar) {
                v vVar2 = this.f11391a;
                v.l(vVar2, jVar);
                return vVar2;
            }
        };
    }

    static /* synthetic */ v l(v vVar, j jVar) {
        return vVar;
    }

    public void a(j jVar) {
    }

    public void b(j jVar, IOException iOException) {
    }

    public void c(j jVar) {
    }

    public void d(j jVar, InetSocketAddress inetSocketAddress, Proxy proxy, e0 e0Var) {
    }

    public void e(j jVar, InetSocketAddress inetSocketAddress, Proxy proxy, e0 e0Var, IOException iOException) {
    }

    public void f(j jVar, InetSocketAddress inetSocketAddress, Proxy proxy) {
    }

    public void g(j jVar, n nVar) {
    }

    public void h(j jVar, n nVar) {
    }

    public void i(j jVar, String str, List<InetAddress> list) {
    }

    public void j(j jVar, String str) {
    }

    public void m(j jVar, long j) {
    }

    public void n(j jVar) {
    }

    public void o(j jVar, IOException iOException) {
    }

    public void p(j jVar, g0 g0Var) {
    }

    public void q(j jVar) {
    }

    public void r(j jVar, long j) {
    }

    public void s(j jVar) {
    }

    public void t(j jVar, IOException iOException) {
    }

    public void u(j jVar, i0 i0Var) {
    }

    public void v(j jVar) {
    }

    public void w(j jVar, x xVar) {
    }

    public void x(j jVar) {
    }
}
