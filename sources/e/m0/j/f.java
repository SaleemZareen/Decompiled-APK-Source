package e.m0.j;

import e.d0;
import e.e0;
import java.io.IOException;
import java.net.InetSocketAddress;
import java.net.Socket;
import java.security.NoSuchAlgorithmException;
import java.security.Security;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.net.ssl.SSLContext;
import javax.net.ssl.SSLSocket;
import javax.net.ssl.SSLSocketFactory;
import javax.net.ssl.X509TrustManager;

/* JADX INFO: compiled from: Platform.java */
/* JADX INFO: loaded from: classes2.dex */
public class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final f f11529a = k();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final Logger f11530b = Logger.getLogger(d0.class.getName());

    public static List<String> b(List<e0> list) {
        ArrayList arrayList = new ArrayList(list.size());
        int size = list.size();
        for (int i = 0; i < size; i++) {
            e0 e0Var = list.get(i);
            if (e0Var != e0.HTTP_1_0) {
                arrayList.add(e0Var.toString());
            }
        }
        return arrayList;
    }

    static byte[] e(List<e0> list) {
        f.c cVar = new f.c();
        int size = list.size();
        for (int i = 0; i < size; i++) {
            e0 e0Var = list.get(i);
            if (e0Var != e0.HTTP_1_0) {
                cVar.g0(e0Var.toString().length());
                cVar.p0(e0Var.toString());
            }
        }
        return cVar.s();
    }

    private static f i() {
        f fVarW = a.w();
        if (fVarW != null) {
            return fVarW;
        }
        f fVarW2 = b.w();
        Objects.requireNonNull(fVarW2, "No platform found on Android");
        return fVarW2;
    }

    private static f j() {
        c cVarU;
        if (r() && (cVarU = c.u()) != null) {
            return cVarU;
        }
        e eVarU = e.u();
        if (eVarU != null) {
            return eVarU;
        }
        f fVarU = d.u();
        return fVarU != null ? fVarU : new f();
    }

    private static f k() {
        return p() ? i() : j();
    }

    public static f l() {
        return f11529a;
    }

    public static boolean p() {
        return "Dalvik".equals(System.getProperty("java.vm.name"));
    }

    public static boolean r() {
        if ("conscrypt".equals(e.m0.e.q("okhttp.platform", null))) {
            return true;
        }
        return "Conscrypt".equals(Security.getProviders()[0].getName());
    }

    public void a(SSLSocket sSLSocket) {
    }

    public e.m0.l.c c(X509TrustManager x509TrustManager) {
        return new e.m0.l.a(d(x509TrustManager));
    }

    public e.m0.l.e d(X509TrustManager x509TrustManager) {
        return new e.m0.l.b(x509TrustManager.getAcceptedIssuers());
    }

    public void f(SSLSocketFactory sSLSocketFactory) {
    }

    public void g(SSLSocket sSLSocket, String str, List<e0> list) throws IOException {
    }

    public void h(Socket socket, InetSocketAddress inetSocketAddress, int i) throws IOException {
        socket.connect(inetSocketAddress, i);
    }

    public SSLContext m() {
        try {
            return SSLContext.getInstance("TLS");
        } catch (NoSuchAlgorithmException e2) {
            throw new IllegalStateException("No TLS provider", e2);
        }
    }

    public String n(SSLSocket sSLSocket) {
        return null;
    }

    public Object o(String str) {
        if (f11530b.isLoggable(Level.FINE)) {
            return new Throwable(str);
        }
        return null;
    }

    public boolean q(String str) {
        return true;
    }

    public void s(int i, String str, Throwable th) {
        f11530b.log(i == 5 ? Level.WARNING : Level.INFO, str, th);
    }

    public void t(String str, Object obj) {
        if (obj == null) {
            str = str + " To see where this was allocated, set the OkHttpClient logger level to FINE: Logger.getLogger(OkHttpClient.class.getName()).setLevel(Level.FINE);";
        }
        s(5, str, (Throwable) obj);
    }

    public String toString() {
        return getClass().getSimpleName();
    }
}
