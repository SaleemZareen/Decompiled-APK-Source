package com.google.android.gms.internal.clearcut;

import java.io.IOException;

/* JADX INFO: loaded from: classes.dex */
final class t3 extends r3<s3, s3> {
    t3() {
    }

    private static void m(Object obj, s3 s3Var) {
        ((e1) obj).zzjp = s3Var;
    }

    @Override // com.google.android.gms.internal.clearcut.r3
    final /* synthetic */ void a(s3 s3Var, int i, long j) {
        s3Var.e(i << 3, Long.valueOf(j));
    }

    @Override // com.google.android.gms.internal.clearcut.r3
    final /* synthetic */ void b(s3 s3Var, int i, a0 a0Var) {
        s3Var.e((i << 3) | 2, a0Var);
    }

    @Override // com.google.android.gms.internal.clearcut.r3
    final /* synthetic */ void c(s3 s3Var, m4 m4Var) throws IOException {
        s3Var.g(m4Var);
    }

    @Override // com.google.android.gms.internal.clearcut.r3
    final void d(Object obj) {
        ((e1) obj).zzjp.k();
    }

    @Override // com.google.android.gms.internal.clearcut.r3
    final /* synthetic */ void e(s3 s3Var, m4 m4Var) throws IOException {
        s3Var.b(m4Var);
    }

    @Override // com.google.android.gms.internal.clearcut.r3
    final /* synthetic */ s3 f() {
        return s3.i();
    }

    @Override // com.google.android.gms.internal.clearcut.r3
    final /* synthetic */ void g(Object obj, s3 s3Var) {
        m(obj, s3Var);
    }

    @Override // com.google.android.gms.internal.clearcut.r3
    final /* synthetic */ void h(Object obj, s3 s3Var) {
        m(obj, s3Var);
    }

    @Override // com.google.android.gms.internal.clearcut.r3
    final /* synthetic */ s3 i(s3 s3Var, s3 s3Var2) {
        s3 s3Var3 = s3Var;
        s3 s3Var4 = s3Var2;
        return s3Var4.equals(s3.h()) ? s3Var3 : s3.a(s3Var3, s3Var4);
    }

    @Override // com.google.android.gms.internal.clearcut.r3
    final /* synthetic */ int j(s3 s3Var) {
        return s3Var.d();
    }

    @Override // com.google.android.gms.internal.clearcut.r3
    final /* synthetic */ s3 k(Object obj) {
        return ((e1) obj).zzjp;
    }

    @Override // com.google.android.gms.internal.clearcut.r3
    final /* synthetic */ int l(s3 s3Var) {
        return s3Var.j();
    }
}
