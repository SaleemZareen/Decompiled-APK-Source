package com.google.android.gms.internal.measurement;

import java.io.IOException;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-base@@18.0.2 */
/* JADX INFO: loaded from: classes.dex */
final class i8 extends g8<h8, h8> {
    i8() {
    }

    @Override // com.google.android.gms.internal.measurement.g8
    final /* bridge */ /* synthetic */ void a(h8 h8Var, int i, long j) {
        h8Var.h(i << 3, Long.valueOf(j));
    }

    @Override // com.google.android.gms.internal.measurement.g8
    final /* bridge */ /* synthetic */ h8 b() {
        return h8.b();
    }

    @Override // com.google.android.gms.internal.measurement.g8
    final /* bridge */ /* synthetic */ void c(Object obj, h8 h8Var) {
        ((f6) obj).zzc = h8Var;
    }

    @Override // com.google.android.gms.internal.measurement.g8
    final /* bridge */ /* synthetic */ h8 d(Object obj) {
        return ((f6) obj).zzc;
    }

    @Override // com.google.android.gms.internal.measurement.g8
    final void e(Object obj) {
        ((f6) obj).zzc.d();
    }

    @Override // com.google.android.gms.internal.measurement.g8
    final /* bridge */ /* synthetic */ h8 f(h8 h8Var, h8 h8Var2) {
        h8 h8Var3 = h8Var2;
        return h8Var3.equals(h8.a()) ? h8Var : h8.c(h8Var, h8Var3);
    }

    @Override // com.google.android.gms.internal.measurement.g8
    final /* bridge */ /* synthetic */ int g(h8 h8Var) {
        return h8Var.e();
    }

    @Override // com.google.android.gms.internal.measurement.g8
    final /* bridge */ /* synthetic */ int h(h8 h8Var) {
        return h8Var.f();
    }

    @Override // com.google.android.gms.internal.measurement.g8
    final /* bridge */ /* synthetic */ void i(h8 h8Var, o5 o5Var) throws IOException {
        h8Var.i(o5Var);
    }
}
