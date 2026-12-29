package com.google.android.gms.internal.p000firebaseauthapi;

import java.security.GeneralSecurityException;
import java.util.Set;

/* JADX INFO: compiled from: com.google.firebase:firebase-auth@@20.0.1 */
/* JADX INFO: loaded from: classes.dex */
final class s2 implements v2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ d2 f6071a;

    s2(d2 d2Var) {
        this.f6071a = d2Var;
    }

    @Override // com.google.android.gms.internal.p000firebaseauthapi.v2
    public final <Q> x1<Q> zza(Class<Q> cls) throws GeneralSecurityException {
        try {
            return new z1(this.f6071a, cls);
        } catch (IllegalArgumentException e2) {
            throw new GeneralSecurityException("Primitive type not supported", e2);
        }
    }

    @Override // com.google.android.gms.internal.p000firebaseauthapi.v2
    public final x1<?> zzb() {
        d2 d2Var = this.f6071a;
        return new z1(d2Var, d2Var.h());
    }

    @Override // com.google.android.gms.internal.p000firebaseauthapi.v2
    public final Class<?> zzc() {
        return this.f6071a.getClass();
    }

    @Override // com.google.android.gms.internal.p000firebaseauthapi.v2
    public final Set<Class<?>> zzd() {
        return this.f6071a.g();
    }

    @Override // com.google.android.gms.internal.p000firebaseauthapi.v2
    public final Class<?> zze() {
        return null;
    }
}
