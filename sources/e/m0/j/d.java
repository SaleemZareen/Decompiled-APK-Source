package e.m0.j;

import e.e0;
import java.lang.reflect.InvocationHandler;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.lang.reflect.Proxy;
import java.util.List;
import javax.net.ssl.SSLSocket;

/* JADX INFO: compiled from: Jdk8WithJettyBootPlatform.java */
/* JADX INFO: loaded from: classes2.dex */
class d extends f {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Method f11520c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Method f11521d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final Method f11522e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final Class<?> f11523f;
    private final Class<?> g;

    /* JADX INFO: compiled from: Jdk8WithJettyBootPlatform.java */
    private static class a implements InvocationHandler {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final List<String> f11524a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        boolean f11525b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        String f11526c;

        a(List<String> list) {
            this.f11524a = list;
        }

        @Override // java.lang.reflect.InvocationHandler
        public Object invoke(Object obj, Method method, Object[] objArr) throws Throwable {
            String name = method.getName();
            Class<?> returnType = method.getReturnType();
            if (objArr == null) {
                objArr = e.m0.e.f11470b;
            }
            if (name.equals("supports") && Boolean.TYPE == returnType) {
                return Boolean.TRUE;
            }
            if (name.equals("unsupported") && Void.TYPE == returnType) {
                this.f11525b = true;
                return null;
            }
            if (name.equals("protocols") && objArr.length == 0) {
                return this.f11524a;
            }
            if ((!name.equals("selectProtocol") && !name.equals("select")) || String.class != returnType || objArr.length != 1 || !(objArr[0] instanceof List)) {
                if ((!name.equals("protocolSelected") && !name.equals("selected")) || objArr.length != 1) {
                    return method.invoke(this, objArr);
                }
                this.f11526c = (String) objArr[0];
                return null;
            }
            List list = (List) objArr[0];
            int size = list.size();
            for (int i = 0; i < size; i++) {
                String str = (String) list.get(i);
                if (this.f11524a.contains(str)) {
                    this.f11526c = str;
                    return str;
                }
            }
            String str2 = this.f11524a.get(0);
            this.f11526c = str2;
            return str2;
        }
    }

    d(Method method, Method method2, Method method3, Class<?> cls, Class<?> cls2) {
        this.f11520c = method;
        this.f11521d = method2;
        this.f11522e = method3;
        this.f11523f = cls;
        this.g = cls2;
    }

    public static f u() {
        try {
            Class<?> cls = Class.forName("org.eclipse.jetty.alpn.ALPN", true, null);
            Class<?> cls2 = Class.forName("org.eclipse.jetty.alpn.ALPN$Provider", true, null);
            return new d(cls.getMethod("put", SSLSocket.class, cls2), cls.getMethod("get", SSLSocket.class), cls.getMethod("remove", SSLSocket.class), Class.forName("org.eclipse.jetty.alpn.ALPN$ClientProvider", true, null), Class.forName("org.eclipse.jetty.alpn.ALPN$ServerProvider", true, null));
        } catch (ClassNotFoundException | NoSuchMethodException unused) {
            return null;
        }
    }

    @Override // e.m0.j.f
    public void a(SSLSocket sSLSocket) {
        try {
            this.f11522e.invoke(null, sSLSocket);
        } catch (IllegalAccessException | InvocationTargetException e2) {
            throw new AssertionError("failed to remove ALPN", e2);
        }
    }

    @Override // e.m0.j.f
    public void g(SSLSocket sSLSocket, String str, List<e0> list) {
        try {
            this.f11520c.invoke(null, sSLSocket, Proxy.newProxyInstance(f.class.getClassLoader(), new Class[]{this.f11523f, this.g}, new a(f.b(list))));
        } catch (IllegalAccessException | InvocationTargetException e2) {
            throw new AssertionError("failed to set ALPN", e2);
        }
    }

    @Override // e.m0.j.f
    public String n(SSLSocket sSLSocket) {
        try {
            a aVar = (a) Proxy.getInvocationHandler(this.f11521d.invoke(null, sSLSocket));
            boolean z = aVar.f11525b;
            if (!z && aVar.f11526c == null) {
                f.l().s(4, "ALPN callback dropped: HTTP/2 is disabled. Is alpn-boot on the boot class path?", null);
                return null;
            }
            if (z) {
                return null;
            }
            return aVar.f11526c;
        } catch (IllegalAccessException | InvocationTargetException e2) {
            throw new AssertionError("failed to get ALPN selected protocol", e2);
        }
    }
}
