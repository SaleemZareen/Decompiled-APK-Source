package okhttp3.internal.connection;

import e.k0;
import e.v;
import e.z;
import java.io.IOException;
import java.net.InetAddress;
import java.net.InetSocketAddress;
import java.net.Proxy;
import java.net.SocketAddress;
import java.net.SocketException;
import java.net.UnknownHostException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.NoSuchElementException;

/* JADX INFO: compiled from: RouteSelector.java */
/* JADX INFO: loaded from: classes2.dex */
final class i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final e.e f12303a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final h f12304b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final e.j f12305c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final v f12306d;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private int f12308f;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private List<Proxy> f12307e = Collections.emptyList();
    private List<InetSocketAddress> g = Collections.emptyList();
    private final List<k0> h = new ArrayList();

    /* JADX INFO: compiled from: RouteSelector.java */
    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final List<k0> f12309a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private int f12310b = 0;

        a(List<k0> list) {
            this.f12309a = list;
        }

        public List<k0> a() {
            return new ArrayList(this.f12309a);
        }

        public boolean b() {
            return this.f12310b < this.f12309a.size();
        }

        public k0 c() {
            if (!b()) {
                throw new NoSuchElementException();
            }
            List<k0> list = this.f12309a;
            int i = this.f12310b;
            this.f12310b = i + 1;
            return list.get(i);
        }
    }

    i(e.e eVar, h hVar, e.j jVar, v vVar) {
        this.f12303a = eVar;
        this.f12304b = hVar;
        this.f12305c = jVar;
        this.f12306d = vVar;
        g(eVar.l(), eVar.g());
    }

    static String a(InetSocketAddress inetSocketAddress) {
        InetAddress address = inetSocketAddress.getAddress();
        return address == null ? inetSocketAddress.getHostName() : address.getHostAddress();
    }

    private boolean c() {
        return this.f12308f < this.f12307e.size();
    }

    private Proxy e() throws IOException {
        if (c()) {
            List<Proxy> list = this.f12307e;
            int i = this.f12308f;
            this.f12308f = i + 1;
            Proxy proxy = list.get(i);
            f(proxy);
            return proxy;
        }
        throw new SocketException("No route to " + this.f12303a.l().m() + "; exhausted proxy configurations: " + this.f12307e);
    }

    private void f(Proxy proxy) throws IOException {
        String strM;
        int iZ;
        this.g = new ArrayList();
        if (proxy.type() == Proxy.Type.DIRECT || proxy.type() == Proxy.Type.SOCKS) {
            strM = this.f12303a.l().m();
            iZ = this.f12303a.l().z();
        } else {
            SocketAddress socketAddressAddress = proxy.address();
            if (!(socketAddressAddress instanceof InetSocketAddress)) {
                throw new IllegalArgumentException("Proxy.address() is not an InetSocketAddress: " + socketAddressAddress.getClass());
            }
            InetSocketAddress inetSocketAddress = (InetSocketAddress) socketAddressAddress;
            strM = a(inetSocketAddress);
            iZ = inetSocketAddress.getPort();
        }
        if (iZ < 1 || iZ > 65535) {
            throw new SocketException("No route to " + strM + ":" + iZ + "; port is out of range");
        }
        if (proxy.type() == Proxy.Type.SOCKS) {
            this.g.add(InetSocketAddress.createUnresolved(strM, iZ));
            return;
        }
        this.f12306d.j(this.f12305c, strM);
        List<InetAddress> listA = this.f12303a.c().a(strM);
        if (listA.isEmpty()) {
            throw new UnknownHostException(this.f12303a.c() + " returned no addresses for " + strM);
        }
        this.f12306d.i(this.f12305c, strM, listA);
        int size = listA.size();
        for (int i = 0; i < size; i++) {
            this.g.add(new InetSocketAddress(listA.get(i), iZ));
        }
    }

    private void g(z zVar, Proxy proxy) {
        if (proxy != null) {
            this.f12307e = Collections.singletonList(proxy);
        } else {
            List<Proxy> listSelect = this.f12303a.i().select(zVar.F());
            this.f12307e = (listSelect == null || listSelect.isEmpty()) ? e.m0.e.t(Proxy.NO_PROXY) : e.m0.e.s(listSelect);
        }
        this.f12308f = 0;
    }

    public boolean b() {
        return c() || !this.h.isEmpty();
    }

    public a d() throws IOException {
        if (!b()) {
            throw new NoSuchElementException();
        }
        ArrayList arrayList = new ArrayList();
        while (c()) {
            Proxy proxyE = e();
            int size = this.g.size();
            for (int i = 0; i < size; i++) {
                k0 k0Var = new k0(this.f12303a, proxyE, this.g.get(i));
                if (this.f12304b.c(k0Var)) {
                    this.h.add(k0Var);
                } else {
                    arrayList.add(k0Var);
                }
            }
            if (!arrayList.isEmpty()) {
                break;
            }
        }
        if (arrayList.isEmpty()) {
            arrayList.addAll(this.h);
            this.h.clear();
        }
        return new a(arrayList);
    }
}
