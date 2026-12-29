package org.apache.http.client.q;

import java.net.InetAddress;
import java.util.Collection;
import org.apache.http.g0.e;
import org.apache.http.l;

/* JADX INFO: compiled from: HttpClientParamConfig.java */
/* JADX INFO: loaded from: classes2.dex */
@Deprecated
public final class a {
    public static org.apache.http.client.n.a a(e eVar) {
        return b(eVar, org.apache.http.client.n.a.v);
    }

    public static org.apache.http.client.n.a b(e eVar, org.apache.http.client.n.a aVar) {
        org.apache.http.client.n.a.C0358a c0358aC = org.apache.http.client.n.a.c(aVar);
        c0358aC.p(eVar.c("http.socket.timeout", aVar.m()));
        c0358aC.q(eVar.g("http.connection.stalecheck", aVar.y()));
        c0358aC.d(eVar.c("http.connection.timeout", aVar.d()));
        c0358aC.i(eVar.g("http.protocol.expect-continue", aVar.u()));
        c0358aC.b(eVar.g("http.protocol.handle-authentication", aVar.q()));
        c0358aC.c(eVar.g("http.protocol.allow-circular-redirects", aVar.r()));
        c0358aC.e((int) eVar.d("http.conn-manager.timeout", aVar.e()));
        c0358aC.k(eVar.c("http.protocol.max-redirects", aVar.i()));
        c0358aC.n(eVar.g("http.protocol.handle-redirects", aVar.v()));
        c0358aC.o(!eVar.g("http.protocol.reject-relative-redirect", !aVar.w()));
        l lVar = (l) eVar.h("http.route.default-proxy");
        if (lVar != null) {
            c0358aC.l(lVar);
        }
        InetAddress inetAddress = (InetAddress) eVar.h("http.route.local-address");
        if (inetAddress != null) {
            c0358aC.j(inetAddress);
        }
        Collection<String> collection = (Collection) eVar.h("http.auth.target-scheme-pref");
        if (collection != null) {
            c0358aC.r(collection);
        }
        Collection<String> collection2 = (Collection) eVar.h("http.auth.proxy-scheme-pref");
        if (collection2 != null) {
            c0358aC.m(collection2);
        }
        String str = (String) eVar.h("http.protocol.cookie-policy");
        if (str != null) {
            c0358aC.g(str);
        }
        return c0358aC.a();
    }
}
