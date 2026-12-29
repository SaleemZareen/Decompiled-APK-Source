package jxl.common;

import java.security.AccessControlException;

/* JADX INFO: compiled from: Logger.java */
/* JADX INFO: loaded from: classes2.dex */
public abstract class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static b f11923a;

    protected b() {
    }

    public static final b a(Class cls) {
        if (f11923a == null) {
            c();
        }
        return f11923a.b(cls);
    }

    private static synchronized void c() {
        if (f11923a != null) {
            return;
        }
        String str = jxl.common.c.a.f11924a;
        try {
            try {
                try {
                    String property = System.getProperty("logger");
                    if (property != null) {
                        str = property;
                    }
                    f11923a = (b) Class.forName(str).newInstance();
                } catch (InstantiationException unused) {
                    jxl.common.c.b bVar = new jxl.common.c.b();
                    f11923a = bVar;
                    bVar.e("Could not instantiate logger " + str + " using default");
                }
            } catch (AccessControlException unused2) {
                jxl.common.c.b bVar2 = new jxl.common.c.b();
                f11923a = bVar2;
                bVar2.e("Could not instantiate logger " + str + " using default");
            }
        } catch (ClassNotFoundException unused3) {
            jxl.common.c.b bVar3 = new jxl.common.c.b();
            f11923a = bVar3;
            bVar3.e("Could not instantiate logger " + str + " using default");
        } catch (IllegalAccessException unused4) {
            jxl.common.c.b bVar4 = new jxl.common.c.b();
            f11923a = bVar4;
            bVar4.e("Could not instantiate logger " + str + " using default");
        }
    }

    protected abstract b b(Class cls);

    public void d(boolean z) {
    }

    public abstract void e(Object obj);

    public abstract void f(Object obj, Throwable th);
}
