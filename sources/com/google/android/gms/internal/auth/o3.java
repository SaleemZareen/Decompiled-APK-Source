package com.google.android.gms.internal.auth;

import java.util.Iterator;
import java.util.List;
import java.util.RandomAccess;

/* JADX INFO: compiled from: com.google.android.gms:play-services-auth-base@@18.0.4 */
/* JADX INFO: loaded from: classes.dex */
final class o3 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final Class f5329a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final c4 f5330b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final c4 f5331c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final c4 f5332d;

    static {
        Class<?> cls;
        try {
            cls = Class.forName("com.google.protobuf.GeneratedMessage");
        } catch (Throwable unused) {
            cls = null;
        }
        f5329a = cls;
        f5330b = j(false);
        f5331c = j(true);
        f5332d = new f4();
    }

    public static c4 a() {
        return f5330b;
    }

    public static c4 b() {
        return f5331c;
    }

    public static c4 c() {
        return f5332d;
    }

    static Object d(int i, List list, d2 d2Var, Object obj, c4 c4Var) {
        if (d2Var == null) {
            return obj;
        }
        if (list instanceof RandomAccess) {
            int size = list.size();
            int i2 = 0;
            for (int i3 = 0; i3 < size; i3++) {
                int iIntValue = ((Integer) list.get(i3)).intValue();
                if (d2Var.zza()) {
                    if (i3 != i2) {
                        list.set(i2, Integer.valueOf(iIntValue));
                    }
                    i2++;
                } else {
                    obj = e(i, iIntValue, obj, c4Var);
                }
            }
            if (i2 != size) {
                list.subList(i2, size).clear();
                return obj;
            }
        } else {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                int iIntValue2 = ((Integer) it.next()).intValue();
                if (!d2Var.zza()) {
                    obj = e(i, iIntValue2, obj, c4Var);
                    it.remove();
                }
            }
        }
        return obj;
    }

    static Object e(int i, int i2, Object obj, c4 c4Var) {
        if (obj == null) {
            obj = c4Var.c();
        }
        c4Var.d(obj, i, i2);
        return obj;
    }

    static void f(c4 c4Var, Object obj, Object obj2) {
        c4Var.f(obj, c4Var.b(c4Var.a(obj), c4Var.a(obj2)));
    }

    public static void g(Class cls) {
        Class cls2;
        if (!b2.class.isAssignableFrom(cls) && (cls2 = f5329a) != null && !cls2.isAssignableFrom(cls)) {
            throw new IllegalArgumentException("Message classes must extend GeneratedMessage or GeneratedMessageLite");
        }
    }

    static boolean h(Object obj, Object obj2) {
        return obj == obj2 || (obj != null && obj.equals(obj2));
    }

    static void i(v2 v2Var, Object obj, Object obj2, long j) {
        n4.p(obj, j, v2.a(n4.f(obj, j), n4.f(obj2, j)));
    }

    private static c4 j(boolean z) {
        Class<?> cls;
        try {
            cls = Class.forName("com.google.protobuf.UnknownFieldSetSchema");
        } catch (Throwable unused) {
            cls = null;
        }
        if (cls == null) {
            return null;
        }
        try {
            return (c4) cls.getConstructor(Boolean.TYPE).newInstance(Boolean.valueOf(z));
        } catch (Throwable unused2) {
            return null;
        }
    }
}
