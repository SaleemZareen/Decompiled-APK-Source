package com.google.android.gms.internal.auth;

import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;

/* JADX INFO: compiled from: com.google.android.gms:play-services-auth-base@@18.0.4 */
/* JADX INFO: loaded from: classes.dex */
final class j3 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final j3 f5286c = new j3();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final ConcurrentMap f5288b = new ConcurrentHashMap();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final n3 f5287a = new s2();

    private j3() {
    }

    public static j3 a() {
        return f5286c;
    }

    public final m3 b(Class cls) {
        f2.f(cls, "messageType");
        m3 m3VarZza = (m3) this.f5288b.get(cls);
        if (m3VarZza == null) {
            m3VarZza = this.f5287a.zza(cls);
            f2.f(cls, "messageType");
            f2.f(m3VarZza, "schema");
            m3 m3Var = (m3) this.f5288b.putIfAbsent(cls, m3VarZza);
            if (m3Var != null) {
                return m3Var;
            }
        }
        return m3VarZza;
    }
}
