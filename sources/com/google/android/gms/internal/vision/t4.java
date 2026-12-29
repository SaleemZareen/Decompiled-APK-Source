package com.google.android.gms.internal.vision;

import java.io.IOException;

/* JADX INFO: compiled from: com.google.android.gms:play-services-vision-common@@19.1.3 */
/* JADX INFO: loaded from: classes.dex */
final class t4 extends s4<u4, u4> {
    t4() {
    }

    private static void m(Object obj, u4 u4Var) {
        ((c2) obj).zzb = u4Var;
    }

    @Override // com.google.android.gms.internal.vision.s4
    final /* synthetic */ u4 a() {
        return u4.g();
    }

    @Override // com.google.android.gms.internal.vision.s4
    final /* synthetic */ void b(u4 u4Var, int i, long j) {
        u4Var.c(i << 3, Long.valueOf(j));
    }

    @Override // com.google.android.gms.internal.vision.s4
    final /* synthetic */ void c(u4 u4Var, int i, x0 x0Var) {
        u4Var.c((i << 3) | 2, x0Var);
    }

    @Override // com.google.android.gms.internal.vision.s4
    final /* synthetic */ void d(u4 u4Var, o5 o5Var) throws IOException {
        u4Var.h(o5Var);
    }

    @Override // com.google.android.gms.internal.vision.s4
    final /* bridge */ /* synthetic */ void e(Object obj, u4 u4Var) {
        m(obj, u4Var);
    }

    @Override // com.google.android.gms.internal.vision.s4
    final /* synthetic */ u4 f(Object obj) {
        return ((c2) obj).zzb;
    }

    @Override // com.google.android.gms.internal.vision.s4
    final /* synthetic */ void g(u4 u4Var, o5 o5Var) throws IOException {
        u4Var.e(o5Var);
    }

    @Override // com.google.android.gms.internal.vision.s4
    final /* synthetic */ void h(Object obj, u4 u4Var) {
        m(obj, u4Var);
    }

    @Override // com.google.android.gms.internal.vision.s4
    final /* synthetic */ u4 i(u4 u4Var, u4 u4Var2) {
        u4 u4Var3 = u4Var;
        u4 u4Var4 = u4Var2;
        return u4Var4.equals(u4.a()) ? u4Var3 : u4.b(u4Var3, u4Var4);
    }

    @Override // com.google.android.gms.internal.vision.s4
    final void j(Object obj) {
        ((c2) obj).zzb.i();
    }

    @Override // com.google.android.gms.internal.vision.s4
    final /* synthetic */ int k(u4 u4Var) {
        return u4Var.j();
    }

    @Override // com.google.android.gms.internal.vision.s4
    final /* synthetic */ int l(u4 u4Var) {
        return u4Var.k();
    }
}
