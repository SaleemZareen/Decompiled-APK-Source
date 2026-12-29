package com.google.android.gms.internal.auth;

/* JADX INFO: compiled from: com.google.android.gms:play-services-auth-base@@18.0.4 */
/* JADX INFO: loaded from: classes.dex */
final class f4 extends c4 {
    f4() {
    }

    @Override // com.google.android.gms.internal.auth.c4
    final /* synthetic */ Object a(Object obj) {
        return ((b2) obj).zzc;
    }

    @Override // com.google.android.gms.internal.auth.c4
    final /* bridge */ /* synthetic */ Object b(Object obj, Object obj2) {
        d4 d4Var = (d4) obj2;
        return d4Var.equals(d4.a()) ? obj : d4.b((d4) obj, d4Var);
    }

    @Override // com.google.android.gms.internal.auth.c4
    final /* synthetic */ Object c() {
        return d4.c();
    }

    @Override // com.google.android.gms.internal.auth.c4
    final /* bridge */ /* synthetic */ void d(Object obj, int i, long j) {
        ((d4) obj).f(i << 3, Long.valueOf(j));
    }

    @Override // com.google.android.gms.internal.auth.c4
    final void e(Object obj) {
        ((b2) obj).zzc.d();
    }

    @Override // com.google.android.gms.internal.auth.c4
    final /* synthetic */ void f(Object obj, Object obj2) {
        ((b2) obj).zzc = (d4) obj2;
    }
}
