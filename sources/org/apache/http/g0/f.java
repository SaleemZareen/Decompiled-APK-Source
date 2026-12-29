package org.apache.http.g0;

import org.apache.http.t;
import org.apache.http.v;

/* JADX INFO: compiled from: HttpProtocolParams.java */
/* JADX INFO: loaded from: classes2.dex */
@Deprecated
public final class f {
    public static String a(e eVar) {
        org.apache.http.j0.a.i(eVar, "HTTP parameters");
        String str = (String) eVar.h("http.protocol.element-charset");
        return str == null ? org.apache.http.i0.d.f12628b.name() : str;
    }

    public static v b(e eVar) {
        org.apache.http.j0.a.i(eVar, "HTTP parameters");
        Object objH = eVar.h("http.protocol.version");
        return objH == null ? t.k : (v) objH;
    }

    public static void c(e eVar, String str) {
        org.apache.http.j0.a.i(eVar, "HTTP parameters");
        eVar.e("http.protocol.content-charset", str);
    }

    public static void d(e eVar, String str) {
        org.apache.http.j0.a.i(eVar, "HTTP parameters");
        eVar.e("http.useragent", str);
    }

    public static void e(e eVar, v vVar) {
        org.apache.http.j0.a.i(eVar, "HTTP parameters");
        eVar.e("http.protocol.version", vVar);
    }
}
