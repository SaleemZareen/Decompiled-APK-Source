package e;

import java.net.Proxy;
import java.net.ProxySelector;
import java.util.List;
import java.util.Objects;
import javax.net.SocketFactory;
import javax.net.ssl.HostnameVerifier;
import javax.net.ssl.SSLSocketFactory;

/* JADX INFO: compiled from: Address.java */
/* JADX INFO: loaded from: classes2.dex */
public final class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final z f11399a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final u f11400b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final SocketFactory f11401c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    final g f11402d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    final List<e0> f11403e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    final List<p> f11404f;
    final ProxySelector g;
    final Proxy h;
    final SSLSocketFactory i;
    final HostnameVerifier j;
    final l k;

    public e(String str, int i, u uVar, SocketFactory socketFactory, SSLSocketFactory sSLSocketFactory, HostnameVerifier hostnameVerifier, l lVar, g gVar, Proxy proxy, List<e0> list, List<p> list2, ProxySelector proxySelector) {
        z.a aVar = new z.a();
        aVar.u(sSLSocketFactory != null ? "https" : "http");
        aVar.h(str);
        aVar.o(i);
        this.f11399a = aVar.c();
        Objects.requireNonNull(uVar, "dns == null");
        this.f11400b = uVar;
        Objects.requireNonNull(socketFactory, "socketFactory == null");
        this.f11401c = socketFactory;
        Objects.requireNonNull(gVar, "proxyAuthenticator == null");
        this.f11402d = gVar;
        Objects.requireNonNull(list, "protocols == null");
        this.f11403e = e.m0.e.s(list);
        Objects.requireNonNull(list2, "connectionSpecs == null");
        this.f11404f = e.m0.e.s(list2);
        Objects.requireNonNull(proxySelector, "proxySelector == null");
        this.g = proxySelector;
        this.h = proxy;
        this.i = sSLSocketFactory;
        this.j = hostnameVerifier;
        this.k = lVar;
    }

    public l a() {
        return this.k;
    }

    public List<p> b() {
        return this.f11404f;
    }

    public u c() {
        return this.f11400b;
    }

    boolean d(e eVar) {
        return this.f11400b.equals(eVar.f11400b) && this.f11402d.equals(eVar.f11402d) && this.f11403e.equals(eVar.f11403e) && this.f11404f.equals(eVar.f11404f) && this.g.equals(eVar.g) && Objects.equals(this.h, eVar.h) && Objects.equals(this.i, eVar.i) && Objects.equals(this.j, eVar.j) && Objects.equals(this.k, eVar.k) && l().z() == eVar.l().z();
    }

    public HostnameVerifier e() {
        return this.j;
    }

    public boolean equals(Object obj) {
        if (obj instanceof e) {
            e eVar = (e) obj;
            if (this.f11399a.equals(eVar.f11399a) && d(eVar)) {
                return true;
            }
        }
        return false;
    }

    public List<e0> f() {
        return this.f11403e;
    }

    public Proxy g() {
        return this.h;
    }

    public g h() {
        return this.f11402d;
    }

    public int hashCode() {
        return ((((((((((((((((((527 + this.f11399a.hashCode()) * 31) + this.f11400b.hashCode()) * 31) + this.f11402d.hashCode()) * 31) + this.f11403e.hashCode()) * 31) + this.f11404f.hashCode()) * 31) + this.g.hashCode()) * 31) + Objects.hashCode(this.h)) * 31) + Objects.hashCode(this.i)) * 31) + Objects.hashCode(this.j)) * 31) + Objects.hashCode(this.k);
    }

    public ProxySelector i() {
        return this.g;
    }

    public SocketFactory j() {
        return this.f11401c;
    }

    public SSLSocketFactory k() {
        return this.i;
    }

    public z l() {
        return this.f11399a;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("Address{");
        sb.append(this.f11399a.m());
        sb.append(":");
        sb.append(this.f11399a.z());
        if (this.h != null) {
            sb.append(", proxy=");
            sb.append(this.h);
        } else {
            sb.append(", proxySelector=");
            sb.append(this.g);
        }
        sb.append("}");
        return sb.toString();
    }
}
