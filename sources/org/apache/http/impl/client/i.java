package org.apache.http.impl.client;

import java.io.IOException;
import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationHandler;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.lang.reflect.Proxy;

/* JADX INFO: compiled from: CloseableHttpResponseProxy.java */
/* JADX INFO: loaded from: classes2.dex */
@Deprecated
class i implements InvocationHandler {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final Constructor<?> f12696b;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final org.apache.http.q f12697a;

    static {
        try {
            f12696b = Proxy.getProxyClass(i.class.getClassLoader(), org.apache.http.client.p.c.class).getConstructor(InvocationHandler.class);
        } catch (NoSuchMethodException e2) {
            throw new IllegalStateException(e2);
        }
    }

    i(org.apache.http.q qVar) {
        this.f12697a = qVar;
    }

    public static org.apache.http.client.p.c b(org.apache.http.q qVar) {
        try {
            return (org.apache.http.client.p.c) f12696b.newInstance(new i(qVar));
        } catch (IllegalAccessException e2) {
            throw new IllegalStateException(e2);
        } catch (InstantiationException e3) {
            throw new IllegalStateException(e3);
        } catch (InvocationTargetException e4) {
            throw new IllegalStateException(e4);
        }
    }

    public void a() throws IOException {
        org.apache.http.j0.g.a(this.f12697a.c());
    }

    @Override // java.lang.reflect.InvocationHandler
    public Object invoke(Object obj, Method method, Object[] objArr) throws Throwable {
        if (method.getName().equals("close")) {
            a();
            return null;
        }
        try {
            return method.invoke(this.f12697a, objArr);
        } catch (InvocationTargetException e2) {
            Throwable cause = e2.getCause();
            if (cause != null) {
                throw cause;
            }
            throw e2;
        }
    }
}
