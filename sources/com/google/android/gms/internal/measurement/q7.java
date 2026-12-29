package com.google.android.gms.internal.measurement;

import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-base@@18.0.2 */
/* JADX INFO: loaded from: classes.dex */
final class q7 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final q7 f6419c = new q7();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final ConcurrentMap<Class<?>, t7<?>> f6421b = new ConcurrentHashMap();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final u7 f6420a = new z6();

    private q7() {
    }

    public static q7 a() {
        return f6419c;
    }

    public final <T> t7<T> b(Class<T> cls) {
        n6.b(cls, "messageType");
        t7<T> t7VarZza = (t7) this.f6421b.get(cls);
        if (t7VarZza == null) {
            t7VarZza = this.f6420a.zza(cls);
            n6.b(cls, "messageType");
            n6.b(t7VarZza, "schema");
            t7<T> t7Var = (t7) this.f6421b.putIfAbsent(cls, t7VarZza);
            if (t7Var != null) {
                return t7Var;
            }
        }
        return t7VarZza;
    }
}
