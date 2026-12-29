package com.google.android.gms.internal.clearcut;

import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;

/* JADX INFO: loaded from: classes.dex */
final class v2 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final v2 f5512c = new v2();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final b3 f5513a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final ConcurrentMap<Class<?>, a3<?>> f5514b = new ConcurrentHashMap();

    private v2() {
        String[] strArr = {"com.google.protobuf.AndroidProto3SchemaFactory"};
        b3 b3VarC = null;
        for (int i = 0; i <= 0; i++) {
            b3VarC = c(strArr[0]);
            if (b3VarC != null) {
                break;
            }
        }
        this.f5513a = b3VarC == null ? new x1() : b3VarC;
    }

    public static v2 a() {
        return f5512c;
    }

    private static b3 c(String str) {
        try {
            return (b3) Class.forName(str).getConstructor(new Class[0]).newInstance(new Object[0]);
        } catch (Throwable unused) {
            return null;
        }
    }

    public final <T> a3<T> b(Class<T> cls) {
        g1.e(cls, "messageType");
        a3<T> a3Var = (a3) this.f5514b.get(cls);
        if (a3Var != null) {
            return a3Var;
        }
        a3<T> a3VarA = this.f5513a.a(cls);
        g1.e(cls, "messageType");
        g1.e(a3VarA, "schema");
        a3<T> a3Var2 = (a3) this.f5514b.putIfAbsent(cls, a3VarA);
        return a3Var2 != null ? a3Var2 : a3VarA;
    }

    public final <T> a3<T> d(T t) {
        return b(t.getClass());
    }
}
