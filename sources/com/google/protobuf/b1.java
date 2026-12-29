package com.google.protobuf;

import java.io.IOException;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;

/* JADX INFO: compiled from: Protobuf.java */
/* JADX INFO: loaded from: classes.dex */
final class b1 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final b1 f9741c = new b1();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final ConcurrentMap<Class<?>, f1<?>> f9743b = new ConcurrentHashMap();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final g1 f9742a = new i0();

    private b1() {
    }

    public static b1 a() {
        return f9741c;
    }

    public <T> void b(T t, e1 e1Var, o oVar) throws IOException {
        e(t).h(t, e1Var, oVar);
    }

    public f1<?> c(Class<?> cls, f1<?> f1Var) {
        z.b(cls, "messageType");
        z.b(f1Var, "schema");
        return this.f9743b.putIfAbsent(cls, f1Var);
    }

    public <T> f1<T> d(Class<T> cls) {
        z.b(cls, "messageType");
        f1<T> f1Var = (f1) this.f9743b.get(cls);
        if (f1Var != null) {
            return f1Var;
        }
        f1<T> f1VarA = this.f9742a.a(cls);
        f1<T> f1Var2 = (f1<T>) c(cls, f1VarA);
        return f1Var2 != null ? f1Var2 : f1VarA;
    }

    public <T> f1<T> e(T t) {
        return d(t.getClass());
    }
}
