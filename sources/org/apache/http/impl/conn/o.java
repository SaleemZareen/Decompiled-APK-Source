package org.apache.http.impl.conn;

import java.net.InetAddress;
import java.net.InetSocketAddress;
import java.net.Proxy;
import java.net.ProxySelector;
import java.net.URI;
import java.net.URISyntaxException;
import java.util.List;
import org.apache.http.HttpException;

/* JADX INFO: compiled from: ProxySelectorRoutePlanner.java */
/* JADX INFO: loaded from: classes2.dex */
@Deprecated
public class o implements org.apache.http.conn.r.d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected final org.apache.http.conn.s.i f12741a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    protected ProxySelector f12742b;

    /* JADX INFO: compiled from: ProxySelectorRoutePlanner.java */
    static /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f12743a;

        static {
            int[] iArr = new int[Proxy.Type.values().length];
            f12743a = iArr;
            try {
                iArr[Proxy.Type.DIRECT.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f12743a[Proxy.Type.HTTP.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f12743a[Proxy.Type.SOCKS.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    public o(org.apache.http.conn.s.i iVar, ProxySelector proxySelector) {
        org.apache.http.j0.a.i(iVar, "SchemeRegistry");
        this.f12741a = iVar;
        this.f12742b = proxySelector;
    }

    @Override // org.apache.http.conn.r.d
    public org.apache.http.conn.r.b a(org.apache.http.l lVar, org.apache.http.o oVar, org.apache.http.i0.e eVar) throws HttpException {
        org.apache.http.j0.a.i(oVar, "HTTP request");
        org.apache.http.conn.r.b bVarB = org.apache.http.conn.q.d.b(oVar.getParams());
        if (bVarB != null) {
            return bVarB;
        }
        org.apache.http.j0.b.b(lVar, "Target host");
        InetAddress inetAddressC = org.apache.http.conn.q.d.c(oVar.getParams());
        org.apache.http.l lVarC = c(lVar, oVar, eVar);
        boolean zD = this.f12741a.b(lVar.e()).d();
        return lVarC == null ? new org.apache.http.conn.r.b(lVar, inetAddressC, zD) : new org.apache.http.conn.r.b(lVar, inetAddressC, lVarC, zD);
    }

    protected Proxy b(List<Proxy> list, org.apache.http.l lVar, org.apache.http.o oVar, org.apache.http.i0.e eVar) {
        org.apache.http.j0.a.f(list, "List of proxies");
        Proxy proxy = null;
        for (int i = 0; proxy == null && i < list.size(); i++) {
            Proxy proxy2 = list.get(i);
            int i2 = a.f12743a[proxy2.type().ordinal()];
            if (i2 == 1 || i2 == 2) {
                proxy = proxy2;
            }
        }
        return proxy == null ? Proxy.NO_PROXY : proxy;
    }

    protected org.apache.http.l c(org.apache.http.l lVar, org.apache.http.o oVar, org.apache.http.i0.e eVar) throws HttpException {
        ProxySelector proxySelector = this.f12742b;
        if (proxySelector == null) {
            proxySelector = ProxySelector.getDefault();
        }
        if (proxySelector == null) {
            return null;
        }
        try {
            Proxy proxyB = b(proxySelector.select(new URI(lVar.h())), lVar, oVar, eVar);
            if (proxyB.type() != Proxy.Type.HTTP) {
                return null;
            }
            if (proxyB.address() instanceof InetSocketAddress) {
                InetSocketAddress inetSocketAddress = (InetSocketAddress) proxyB.address();
                return new org.apache.http.l(d(inetSocketAddress), inetSocketAddress.getPort());
            }
            throw new HttpException("Unable to handle non-Inet proxy address: " + proxyB.address());
        } catch (URISyntaxException e2) {
            throw new HttpException("Cannot convert host to URI: " + lVar, e2);
        }
    }

    protected String d(InetSocketAddress inetSocketAddress) {
        return inetSocketAddress.isUnresolved() ? inetSocketAddress.getHostName() : inetSocketAddress.getAddress().getHostAddress();
    }
}
