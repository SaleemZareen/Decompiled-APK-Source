package org.apache.http.client.q;

import org.apache.http.g0.c;
import org.apache.http.g0.e;

/* JADX INFO: compiled from: HttpClientParams.java */
/* JADX INFO: loaded from: classes2.dex */
@Deprecated
public class b {
    public static long a(e eVar) {
        org.apache.http.j0.a.i(eVar, "HTTP parameters");
        Long l = (Long) eVar.h("http.conn-manager.timeout");
        return l != null ? l.longValue() : c.a(eVar);
    }

    public static boolean b(e eVar) {
        org.apache.http.j0.a.i(eVar, "HTTP parameters");
        return eVar.g("http.protocol.handle-authentication", true);
    }

    public static boolean c(e eVar) {
        org.apache.http.j0.a.i(eVar, "HTTP parameters");
        return eVar.g("http.protocol.handle-redirects", true);
    }
}
