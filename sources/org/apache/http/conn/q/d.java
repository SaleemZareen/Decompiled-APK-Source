package org.apache.http.conn.q;

import java.net.InetAddress;
import org.apache.http.g0.e;
import org.apache.http.l;

/* JADX INFO: compiled from: ConnRouteParams.java */
/* JADX INFO: loaded from: classes2.dex */
@Deprecated
public class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final l f12517a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final org.apache.http.conn.r.b f12518b;

    static {
        l lVar = new l("127.0.0.255", 0, "no-host");
        f12517a = lVar;
        f12518b = new org.apache.http.conn.r.b(lVar);
    }

    public static l a(e eVar) {
        org.apache.http.j0.a.i(eVar, "Parameters");
        l lVar = (l) eVar.h("http.route.default-proxy");
        if (lVar == null || !f12517a.equals(lVar)) {
            return lVar;
        }
        return null;
    }

    public static org.apache.http.conn.r.b b(e eVar) {
        org.apache.http.j0.a.i(eVar, "Parameters");
        org.apache.http.conn.r.b bVar = (org.apache.http.conn.r.b) eVar.h("http.route.forced-route");
        if (bVar == null || !f12518b.equals(bVar)) {
            return bVar;
        }
        return null;
    }

    public static InetAddress c(e eVar) {
        org.apache.http.j0.a.i(eVar, "Parameters");
        return (InetAddress) eVar.h("http.route.local-address");
    }
}
