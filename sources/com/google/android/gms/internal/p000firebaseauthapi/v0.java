package com.google.android.gms.internal.p000firebaseauthapi;

import java.io.IOException;

/* JADX INFO: compiled from: com.google.firebase:firebase-auth@@20.0.1 */
/* JADX INFO: loaded from: classes.dex */
final class v0 extends t0<u0, u0> {
    v0() {
    }

    @Override // com.google.android.gms.internal.p000firebaseauthapi.t0
    final boolean a(f0 f0Var) {
        return false;
    }

    @Override // com.google.android.gms.internal.p000firebaseauthapi.t0
    final /* bridge */ /* synthetic */ void b(u0 u0Var, int i, long j) {
        u0Var.h(i << 3, Long.valueOf(j));
    }

    @Override // com.google.android.gms.internal.p000firebaseauthapi.t0
    final /* bridge */ /* synthetic */ void c(u0 u0Var, int i, int i2) {
        u0Var.h((i << 3) | 5, Integer.valueOf(i2));
    }

    @Override // com.google.android.gms.internal.p000firebaseauthapi.t0
    final /* bridge */ /* synthetic */ void d(u0 u0Var, int i, long j) {
        u0Var.h((i << 3) | 1, Long.valueOf(j));
    }

    @Override // com.google.android.gms.internal.p000firebaseauthapi.t0
    final /* bridge */ /* synthetic */ void e(u0 u0Var, int i, bm bmVar) {
        u0Var.h((i << 3) | 2, bmVar);
    }

    @Override // com.google.android.gms.internal.p000firebaseauthapi.t0
    final /* bridge */ /* synthetic */ void f(u0 u0Var, int i, u0 u0Var2) {
        u0Var.h((i << 3) | 3, u0Var2);
    }

    @Override // com.google.android.gms.internal.p000firebaseauthapi.t0
    final /* bridge */ /* synthetic */ u0 g() {
        return u0.b();
    }

    @Override // com.google.android.gms.internal.p000firebaseauthapi.t0
    final /* bridge */ /* synthetic */ u0 h(u0 u0Var) {
        u0 u0Var2 = u0Var;
        u0Var2.d();
        return u0Var2;
    }

    @Override // com.google.android.gms.internal.p000firebaseauthapi.t0
    final /* bridge */ /* synthetic */ void i(Object obj, u0 u0Var) {
        ((cn) obj).zzc = u0Var;
    }

    @Override // com.google.android.gms.internal.p000firebaseauthapi.t0
    final /* bridge */ /* synthetic */ u0 j(Object obj) {
        return ((cn) obj).zzc;
    }

    @Override // com.google.android.gms.internal.p000firebaseauthapi.t0
    final /* bridge */ /* synthetic */ u0 k(Object obj) {
        cn cnVar = (cn) obj;
        u0 u0Var = cnVar.zzc;
        if (u0Var != u0.a()) {
            return u0Var;
        }
        u0 u0VarB = u0.b();
        cnVar.zzc = u0VarB;
        return u0VarB;
    }

    @Override // com.google.android.gms.internal.p000firebaseauthapi.t0
    final /* bridge */ /* synthetic */ void l(Object obj, u0 u0Var) {
        ((cn) obj).zzc = u0Var;
    }

    @Override // com.google.android.gms.internal.p000firebaseauthapi.t0
    final void m(Object obj) {
        ((cn) obj).zzc.d();
    }

    @Override // com.google.android.gms.internal.p000firebaseauthapi.t0
    final /* bridge */ /* synthetic */ u0 o(u0 u0Var, u0 u0Var2) {
        u0 u0Var3 = u0Var2;
        return u0Var3.equals(u0.a()) ? u0Var : u0.c(u0Var, u0Var3);
    }

    @Override // com.google.android.gms.internal.p000firebaseauthapi.t0
    final /* bridge */ /* synthetic */ int p(u0 u0Var) {
        return u0Var.e();
    }

    @Override // com.google.android.gms.internal.p000firebaseauthapi.t0
    final /* bridge */ /* synthetic */ int q(u0 u0Var) {
        return u0Var.f();
    }

    @Override // com.google.android.gms.internal.p000firebaseauthapi.t0
    final /* bridge */ /* synthetic */ void r(u0 u0Var, lm lmVar) throws IOException {
        u0Var.i(lmVar);
    }
}
