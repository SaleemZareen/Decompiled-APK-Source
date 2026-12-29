package com.google.android.gms.internal.vision;

import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;

/* JADX INFO: compiled from: com.google.android.gms:play-services-vision-common@@19.1.3 */
/* JADX INFO: loaded from: classes.dex */
final class x3 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final x3 f6657c = new x3();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final ConcurrentMap<Class<?>, b4<?>> f6659b = new ConcurrentHashMap();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final d4 f6658a = new a3();

    private x3() {
    }

    public static x3 a() {
        return f6657c;
    }

    public final <T> b4<T> b(Class<T> cls) {
        g2.f(cls, "messageType");
        b4<T> b4Var = (b4) this.f6659b.get(cls);
        if (b4Var != null) {
            return b4Var;
        }
        b4<T> b4VarZza = this.f6658a.zza(cls);
        g2.f(cls, "messageType");
        g2.f(b4VarZza, "schema");
        b4<T> b4Var2 = (b4) this.f6659b.putIfAbsent(cls, b4VarZza);
        return b4Var2 != null ? b4Var2 : b4VarZza;
    }

    public final <T> b4<T> c(T t) {
        return b(t.getClass());
    }
}
