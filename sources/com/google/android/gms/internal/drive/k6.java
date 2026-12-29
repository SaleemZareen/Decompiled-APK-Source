package com.google.android.gms.internal.drive;

import java.io.IOException;

/* JADX INFO: loaded from: classes.dex */
final class k6 extends i6<j6, j6> {
    k6() {
    }

    private static void i(Object obj, j6 j6Var) {
        ((z3) obj).zzrq = j6Var;
    }

    @Override // com.google.android.gms.internal.drive.i6
    final /* synthetic */ void a(j6 j6Var, c7 c7Var) throws IOException {
        j6Var.e(c7Var);
    }

    @Override // com.google.android.gms.internal.drive.i6
    final /* synthetic */ void b(j6 j6Var, c7 c7Var) throws IOException {
        j6Var.b(c7Var);
    }

    @Override // com.google.android.gms.internal.drive.i6
    final void c(Object obj) {
        ((z3) obj).zzrq.f();
    }

    @Override // com.google.android.gms.internal.drive.i6
    final /* synthetic */ void d(Object obj, j6 j6Var) {
        i(obj, j6Var);
    }

    @Override // com.google.android.gms.internal.drive.i6
    final /* synthetic */ j6 e(j6 j6Var, j6 j6Var2) {
        j6 j6Var3 = j6Var;
        j6 j6Var4 = j6Var2;
        return j6Var4.equals(j6.h()) ? j6Var3 : j6.a(j6Var3, j6Var4);
    }

    @Override // com.google.android.gms.internal.drive.i6
    final /* synthetic */ int f(j6 j6Var) {
        return j6Var.g();
    }

    @Override // com.google.android.gms.internal.drive.i6
    final /* synthetic */ j6 g(Object obj) {
        return ((z3) obj).zzrq;
    }

    @Override // com.google.android.gms.internal.drive.i6
    final /* synthetic */ int h(j6 j6Var) {
        return j6Var.i();
    }
}
