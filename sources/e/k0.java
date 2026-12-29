package e;

import java.net.InetSocketAddress;
import java.net.Proxy;
import java.util.Objects;

/* JADX INFO: compiled from: Route.java */
/* JADX INFO: loaded from: classes2.dex */
public final class k0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final e f11447a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final Proxy f11448b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final InetSocketAddress f11449c;

    public k0(e eVar, Proxy proxy, InetSocketAddress inetSocketAddress) {
        Objects.requireNonNull(eVar, "address == null");
        Objects.requireNonNull(proxy, "proxy == null");
        Objects.requireNonNull(inetSocketAddress, "inetSocketAddress == null");
        this.f11447a = eVar;
        this.f11448b = proxy;
        this.f11449c = inetSocketAddress;
    }

    public e a() {
        return this.f11447a;
    }

    public Proxy b() {
        return this.f11448b;
    }

    public boolean c() {
        return this.f11447a.i != null && this.f11448b.type() == Proxy.Type.HTTP;
    }

    public InetSocketAddress d() {
        return this.f11449c;
    }

    public boolean equals(Object obj) {
        if (obj instanceof k0) {
            k0 k0Var = (k0) obj;
            if (k0Var.f11447a.equals(this.f11447a) && k0Var.f11448b.equals(this.f11448b) && k0Var.f11449c.equals(this.f11449c)) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        return ((((527 + this.f11447a.hashCode()) * 31) + this.f11448b.hashCode()) * 31) + this.f11449c.hashCode();
    }

    public String toString() {
        return "Route{" + this.f11449c + "}";
    }
}
