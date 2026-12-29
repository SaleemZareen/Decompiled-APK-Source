package org.apache.http.g0;

/* JADX INFO: compiled from: HttpConnectionParams.java */
/* JADX INFO: loaded from: classes2.dex */
@Deprecated
public final class c {
    public static int a(e eVar) {
        org.apache.http.j0.a.i(eVar, "HTTP parameters");
        return eVar.c("http.connection.timeout", 0);
    }

    public static int b(e eVar) {
        org.apache.http.j0.a.i(eVar, "HTTP parameters");
        return eVar.c("http.socket.linger", -1);
    }

    public static boolean c(e eVar) {
        org.apache.http.j0.a.i(eVar, "HTTP parameters");
        return eVar.g("http.socket.reuseaddr", false);
    }

    public static int d(e eVar) {
        org.apache.http.j0.a.i(eVar, "HTTP parameters");
        return eVar.c("http.socket.timeout", 0);
    }

    public static boolean e(e eVar) {
        org.apache.http.j0.a.i(eVar, "HTTP parameters");
        return eVar.g("http.tcp.nodelay", true);
    }

    public static boolean f(e eVar) {
        org.apache.http.j0.a.i(eVar, "HTTP parameters");
        return eVar.g("http.connection.stalecheck", true);
    }

    public static void g(e eVar, int i) {
        org.apache.http.j0.a.i(eVar, "HTTP parameters");
        eVar.a("http.connection.timeout", i);
    }

    public static void h(e eVar, int i) {
        org.apache.http.j0.a.i(eVar, "HTTP parameters");
        eVar.a("http.socket.timeout", i);
    }

    public static void i(e eVar, int i) {
        org.apache.http.j0.a.i(eVar, "HTTP parameters");
        eVar.a("http.socket.buffer-size", i);
    }

    public static void j(e eVar, boolean z) {
        org.apache.http.j0.a.i(eVar, "HTTP parameters");
        eVar.i("http.connection.stalecheck", z);
    }

    public static void k(e eVar, boolean z) {
        org.apache.http.j0.a.i(eVar, "HTTP parameters");
        eVar.i("http.tcp.nodelay", z);
    }
}
