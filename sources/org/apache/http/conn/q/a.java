package org.apache.http.conn.q;

import org.apache.http.g0.e;

/* JADX INFO: compiled from: ConnManagerParams.java */
/* JADX INFO: loaded from: classes2.dex */
@Deprecated
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final b f12514a = new C0360a();

    /* JADX INFO: renamed from: org.apache.http.conn.q.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: ConnManagerParams.java */
    static class C0360a implements b {
        C0360a() {
        }

        @Override // org.apache.http.conn.q.b
        public int a(org.apache.http.conn.r.b bVar) {
            return 2;
        }
    }

    public static b a(e eVar) {
        org.apache.http.j0.a.i(eVar, "HTTP parameters");
        b bVar = (b) eVar.h("http.conn-manager.max-per-route");
        return bVar == null ? f12514a : bVar;
    }

    public static int b(e eVar) {
        org.apache.http.j0.a.i(eVar, "HTTP parameters");
        return eVar.c("http.conn-manager.max-total", 20);
    }

    public static void c(e eVar, b bVar) {
        org.apache.http.j0.a.i(eVar, "HTTP parameters");
        eVar.e("http.conn-manager.max-per-route", bVar);
    }

    public static void d(e eVar, int i) {
        org.apache.http.j0.a.i(eVar, "HTTP parameters");
        eVar.a("http.conn-manager.max-total", i);
    }

    @Deprecated
    public static void e(e eVar, long j) {
        org.apache.http.j0.a.i(eVar, "HTTP parameters");
        eVar.k("http.conn-manager.timeout", j);
    }
}
