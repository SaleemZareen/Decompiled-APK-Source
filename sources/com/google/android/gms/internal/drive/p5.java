package com.google.android.gms.internal.drive;

import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;

/* JADX INFO: loaded from: classes.dex */
final class p5 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final p5 f5645c = new p5();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final ConcurrentMap<Class<?>, r5<?>> f5647b = new ConcurrentHashMap();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final s5 f5646a = new s4();

    private p5() {
    }

    public static p5 a() {
        return f5645c;
    }

    public final <T> r5<T> b(Class<T> cls) {
        b4.e(cls, "messageType");
        r5<T> r5Var = (r5) this.f5647b.get(cls);
        if (r5Var != null) {
            return r5Var;
        }
        r5<T> r5VarA = this.f5646a.a(cls);
        b4.e(cls, "messageType");
        b4.e(r5VarA, "schema");
        r5<T> r5Var2 = (r5) this.f5647b.putIfAbsent(cls, r5VarA);
        return r5Var2 != null ? r5Var2 : r5VarA;
    }

    public final <T> r5<T> c(T t) {
        return b(t.getClass());
    }
}
