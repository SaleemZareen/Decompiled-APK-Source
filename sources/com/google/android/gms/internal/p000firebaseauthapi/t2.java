package com.google.android.gms.internal.p000firebaseauthapi;

import java.security.GeneralSecurityException;
import java.util.Set;

/* JADX INFO: compiled from: com.google.firebase:firebase-auth@@20.0.1 */
/* JADX INFO: loaded from: classes.dex */
final class t2 implements v2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ r2 f6077a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ d2 f6078b;

    t2(r2 r2Var, d2 d2Var) {
        this.f6077a = r2Var;
        this.f6078b = d2Var;
    }

    @Override // com.google.android.gms.internal.p000firebaseauthapi.v2
    public final <Q> x1<Q> zza(Class<Q> cls) throws GeneralSecurityException {
        try {
            return new q2(this.f6077a, this.f6078b, cls);
        } catch (IllegalArgumentException e2) {
            throw new GeneralSecurityException("Primitive type not supported", e2);
        }
    }

    @Override // com.google.android.gms.internal.p000firebaseauthapi.v2
    public final x1<?> zzb() {
        r2 r2Var = this.f6077a;
        return new q2(r2Var, this.f6078b, r2Var.h());
    }

    @Override // com.google.android.gms.internal.p000firebaseauthapi.v2
    public final Class<?> zzc() {
        return this.f6077a.getClass();
    }

    @Override // com.google.android.gms.internal.p000firebaseauthapi.v2
    public final Set<Class<?>> zzd() {
        return this.f6077a.g();
    }

    @Override // com.google.android.gms.internal.p000firebaseauthapi.v2
    public final Class<?> zze() {
        return this.f6078b.getClass();
    }
}
