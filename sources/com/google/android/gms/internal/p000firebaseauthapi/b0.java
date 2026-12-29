package com.google.android.gms.internal.p000firebaseauthapi;

import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;

/* JADX INFO: compiled from: com.google.firebase:firebase-auth@@20.0.1 */
/* JADX INFO: loaded from: classes.dex */
final class b0 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final b0 f5753c = new b0();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final ConcurrentMap<Class<?>, g0<?>> f5755b = new ConcurrentHashMap();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final h0 f5754a = new l();

    private b0() {
    }

    public static b0 a() {
        return f5753c;
    }

    public final <T> g0<T> b(Class<T> cls) {
        hn.b(cls, "messageType");
        g0<T> g0VarZza = (g0) this.f5755b.get(cls);
        if (g0VarZza == null) {
            g0VarZza = this.f5754a.zza(cls);
            hn.b(cls, "messageType");
            hn.b(g0VarZza, "schema");
            g0<T> g0Var = (g0) this.f5755b.putIfAbsent(cls, g0VarZza);
            if (g0Var != null) {
                return g0Var;
            }
        }
        return g0VarZza;
    }
}
