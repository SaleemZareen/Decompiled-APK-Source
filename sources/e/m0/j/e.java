package e.m0.j;

import e.e0;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.List;
import javax.net.ssl.SSLParameters;
import javax.net.ssl.SSLSocket;
import me.zhanghai.android.materialprogressbar.BuildConfig;

/* JADX INFO: compiled from: Jdk9Platform.java */
/* JADX INFO: loaded from: classes2.dex */
final class e extends f {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final Method f11527c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    final Method f11528d;

    e(Method method, Method method2) {
        this.f11527c = method;
        this.f11528d = method2;
    }

    public static e u() {
        try {
            return new e(SSLParameters.class.getMethod("setApplicationProtocols", String[].class), SSLSocket.class.getMethod("getApplicationProtocol", new Class[0]));
        } catch (NoSuchMethodException unused) {
            return null;
        }
    }

    @Override // e.m0.j.f
    public void g(SSLSocket sSLSocket, String str, List<e0> list) {
        try {
            SSLParameters sSLParameters = sSLSocket.getSSLParameters();
            List<String> listB = f.b(list);
            this.f11527c.invoke(sSLParameters, listB.toArray(new String[listB.size()]));
            sSLSocket.setSSLParameters(sSLParameters);
        } catch (IllegalAccessException | InvocationTargetException e2) {
            throw new AssertionError("failed to set SSL parameters", e2);
        }
    }

    @Override // e.m0.j.f
    public String n(SSLSocket sSLSocket) {
        try {
            String str = (String) this.f11528d.invoke(sSLSocket, new Object[0]);
            if (str == null || str.equals(BuildConfig.FLAVOR)) {
                return null;
            }
            return str;
        } catch (IllegalAccessException e2) {
            throw new AssertionError("failed to get ALPN selected protocol", e2);
        } catch (InvocationTargetException e3) {
            if (e3.getCause() instanceof UnsupportedOperationException) {
                return null;
            }
            throw new AssertionError("failed to get ALPN selected protocol", e3);
        }
    }
}
