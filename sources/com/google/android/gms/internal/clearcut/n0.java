package com.google.android.gms.internal.clearcut;

import java.io.IOException;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
final class n0 implements m4 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final zzbn f5451a;

    private n0(zzbn zzbnVar) {
        g1.e(zzbnVar, "output");
        zzbn zzbnVar2 = zzbnVar;
        this.f5451a = zzbnVar2;
        zzbnVar2.f5554a = this;
    }

    public static n0 o(zzbn zzbnVar) {
        n0 n0Var = zzbnVar.f5554a;
        return n0Var != null ? n0Var : new n0(zzbnVar);
    }

    @Override // com.google.android.gms.internal.clearcut.m4
    public final void a(int i, int i2) throws IOException {
        this.f5451a.T(i, i2);
    }

    @Override // com.google.android.gms.internal.clearcut.m4
    public final void b(int i, long j) throws IOException {
        this.f5451a.U(i, j);
    }

    @Override // com.google.android.gms.internal.clearcut.m4
    public final void c(int i, boolean z) throws IOException {
        this.f5451a.K(i, z);
    }

    @Override // com.google.android.gms.internal.clearcut.m4
    public final void d(int i, int i2) throws IOException {
        this.f5451a.j0(i, i2);
    }

    @Override // com.google.android.gms.internal.clearcut.m4
    public final void e(int i, long j) throws IOException {
        this.f5451a.l(i, j);
    }

    @Override // com.google.android.gms.internal.clearcut.m4
    public final void f(int i, a0 a0Var) throws IOException {
        this.f5451a.m(i, a0Var);
    }

    @Override // com.google.android.gms.internal.clearcut.m4
    public final void g(int i, List<?> list, a3 a3Var) throws IOException {
        for (int i2 = 0; i2 < list.size(); i2++) {
            j(i, list.get(i2), a3Var);
        }
    }

    @Override // com.google.android.gms.internal.clearcut.m4
    public final void h(int i, Object obj, a3 a3Var) throws IOException {
        this.f5451a.o(i, (i2) obj, a3Var);
    }

    @Override // com.google.android.gms.internal.clearcut.m4
    public final void i(int i) throws IOException {
        this.f5451a.G(i, 3);
    }

    @Override // com.google.android.gms.internal.clearcut.m4
    public final void j(int i, Object obj, a3 a3Var) throws IOException {
        zzbn zzbnVar = this.f5451a;
        zzbnVar.G(i, 3);
        a3Var.h((i2) obj, zzbnVar.f5554a);
        zzbnVar.G(i, 4);
    }

    @Override // com.google.android.gms.internal.clearcut.m4
    public final void k(int i, List<?> list, a3 a3Var) throws IOException {
        for (int i2 = 0; i2 < list.size(); i2++) {
            h(i, list.get(i2), a3Var);
        }
    }

    @Override // com.google.android.gms.internal.clearcut.m4
    public final int l() {
        return e1.e.k;
    }

    @Override // com.google.android.gms.internal.clearcut.m4
    public final void m(int i) throws IOException {
        this.f5451a.G(i, 4);
    }

    @Override // com.google.android.gms.internal.clearcut.m4
    public final <K, V> void n(int i, b2<K, V> b2Var, Map<K, V> map) throws IOException {
        for (Map.Entry<K, V> entry : map.entrySet()) {
            this.f5451a.G(i, 2);
            this.f5451a.z0(a2.a(b2Var, entry.getKey(), entry.getValue()));
            a2.b(this.f5451a, b2Var, entry.getKey(), entry.getValue());
        }
    }

    @Override // com.google.android.gms.internal.clearcut.m4
    public final void zza(int i, double d2) throws IOException {
        this.f5451a.j(i, d2);
    }

    @Override // com.google.android.gms.internal.clearcut.m4
    public final void zza(int i, float f2) throws IOException {
        this.f5451a.k(i, f2);
    }

    @Override // com.google.android.gms.internal.clearcut.m4
    public final void zza(int i, long j) throws IOException {
        this.f5451a.l(i, j);
    }

    @Override // com.google.android.gms.internal.clearcut.m4
    public final void zza(int i, Object obj) throws IOException {
        if (obj instanceof a0) {
            this.f5451a.I(i, (a0) obj);
        } else {
            this.f5451a.J(i, (i2) obj);
        }
    }

    @Override // com.google.android.gms.internal.clearcut.m4
    public final void zza(int i, String str) throws IOException {
        this.f5451a.p(i, str);
    }

    @Override // com.google.android.gms.internal.clearcut.m4
    public final void zza(int i, List<String> list) throws IOException {
        int i2 = 0;
        if (!(list instanceof r1)) {
            while (i2 < list.size()) {
                this.f5451a.p(i, list.get(i2));
                i2++;
            }
            return;
        }
        r1 r1Var = (r1) list;
        while (i2 < list.size()) {
            Object objV = r1Var.v(i2);
            if (objV instanceof String) {
                this.f5451a.p(i, (String) objV);
            } else {
                this.f5451a.m(i, (a0) objV);
            }
            i2++;
        }
    }

    @Override // com.google.android.gms.internal.clearcut.m4
    public final void zza(int i, List<Integer> list, boolean z) throws IOException {
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                this.f5451a.T(i, list.get(i2).intValue());
                i2++;
            }
            return;
        }
        this.f5451a.G(i, 2);
        int iD0 = 0;
        for (int i3 = 0; i3 < list.size(); i3++) {
            iD0 += zzbn.D0(list.get(i3).intValue());
        }
        this.f5451a.z0(iD0);
        while (i2 < list.size()) {
            this.f5451a.y0(list.get(i2).intValue());
            i2++;
        }
    }

    @Override // com.google.android.gms.internal.clearcut.m4
    public final void zzb(int i, long j) throws IOException {
        this.f5451a.H(i, j);
    }

    @Override // com.google.android.gms.internal.clearcut.m4
    public final void zzb(int i, List<a0> list) throws IOException {
        for (int i2 = 0; i2 < list.size(); i2++) {
            this.f5451a.m(i, list.get(i2));
        }
    }

    @Override // com.google.android.gms.internal.clearcut.m4
    public final void zzb(int i, List<Integer> list, boolean z) throws IOException {
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                this.f5451a.j0(i, list.get(i2).intValue());
                i2++;
            }
            return;
        }
        this.f5451a.G(i, 2);
        int iG0 = 0;
        for (int i3 = 0; i3 < list.size(); i3++) {
            iG0 += zzbn.G0(list.get(i3).intValue());
        }
        this.f5451a.z0(iG0);
        while (i2 < list.size()) {
            this.f5451a.B0(list.get(i2).intValue());
            i2++;
        }
    }

    @Override // com.google.android.gms.internal.clearcut.m4
    public final void zzc(int i, int i2) throws IOException {
        this.f5451a.T(i, i2);
    }

    @Override // com.google.android.gms.internal.clearcut.m4
    public final void zzc(int i, long j) throws IOException {
        this.f5451a.U(i, j);
    }

    @Override // com.google.android.gms.internal.clearcut.m4
    public final void zzc(int i, List<Long> list, boolean z) throws IOException {
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                this.f5451a.l(i, list.get(i2).longValue());
                i2++;
            }
            return;
        }
        this.f5451a.G(i, 2);
        int iF0 = 0;
        for (int i3 = 0; i3 < list.size(); i3++) {
            iF0 += zzbn.f0(list.get(i3).longValue());
        }
        this.f5451a.z0(iF0);
        while (i2 < list.size()) {
            this.f5451a.L(list.get(i2).longValue());
            i2++;
        }
    }

    @Override // com.google.android.gms.internal.clearcut.m4
    public final void zzd(int i, int i2) throws IOException {
        this.f5451a.b0(i, i2);
    }

    @Override // com.google.android.gms.internal.clearcut.m4
    public final void zzd(int i, List<Long> list, boolean z) throws IOException {
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                this.f5451a.l(i, list.get(i2).longValue());
                i2++;
            }
            return;
        }
        this.f5451a.G(i, 2);
        int iI0 = 0;
        for (int i3 = 0; i3 < list.size(); i3++) {
            iI0 += zzbn.i0(list.get(i3).longValue());
        }
        this.f5451a.z0(iI0);
        while (i2 < list.size()) {
            this.f5451a.L(list.get(i2).longValue());
            i2++;
        }
    }

    @Override // com.google.android.gms.internal.clearcut.m4
    public final void zze(int i, int i2) throws IOException {
        this.f5451a.g0(i, i2);
    }

    @Override // com.google.android.gms.internal.clearcut.m4
    public final void zze(int i, List<Long> list, boolean z) throws IOException {
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                this.f5451a.U(i, list.get(i2).longValue());
                i2++;
            }
            return;
        }
        this.f5451a.G(i, 2);
        int iQ0 = 0;
        for (int i3 = 0; i3 < list.size(); i3++) {
            iQ0 += zzbn.q0(list.get(i3).longValue());
        }
        this.f5451a.z0(iQ0);
        while (i2 < list.size()) {
            this.f5451a.c0(list.get(i2).longValue());
            i2++;
        }
    }

    @Override // com.google.android.gms.internal.clearcut.m4
    public final void zzf(int i, int i2) throws IOException {
        this.f5451a.j0(i, i2);
    }

    @Override // com.google.android.gms.internal.clearcut.m4
    public final void zzf(int i, List<Float> list, boolean z) throws IOException {
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                this.f5451a.k(i, list.get(i2).floatValue());
                i2++;
            }
            return;
        }
        this.f5451a.G(i, 2);
        int iX = 0;
        for (int i3 = 0; i3 < list.size(); i3++) {
            iX += zzbn.x(list.get(i3).floatValue());
        }
        this.f5451a.z0(iX);
        while (i2 < list.size()) {
            this.f5451a.i(list.get(i2).floatValue());
            i2++;
        }
    }

    @Override // com.google.android.gms.internal.clearcut.m4
    public final void zzg(int i, List<Double> list, boolean z) throws IOException {
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                this.f5451a.j(i, list.get(i2).doubleValue());
                i2++;
            }
            return;
        }
        this.f5451a.G(i, 2);
        int iW = 0;
        for (int i3 = 0; i3 < list.size(); i3++) {
            iW += zzbn.w(list.get(i3).doubleValue());
        }
        this.f5451a.z0(iW);
        while (i2 < list.size()) {
            this.f5451a.h(list.get(i2).doubleValue());
            i2++;
        }
    }

    @Override // com.google.android.gms.internal.clearcut.m4
    public final void zzh(int i, List<Integer> list, boolean z) throws IOException {
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                this.f5451a.T(i, list.get(i2).intValue());
                i2++;
            }
            return;
        }
        this.f5451a.G(i, 2);
        int iI0 = 0;
        for (int i3 = 0; i3 < list.size(); i3++) {
            iI0 += zzbn.I0(list.get(i3).intValue());
        }
        this.f5451a.z0(iI0);
        while (i2 < list.size()) {
            this.f5451a.y0(list.get(i2).intValue());
            i2++;
        }
    }

    @Override // com.google.android.gms.internal.clearcut.m4
    public final void zzi(int i, List<Boolean> list, boolean z) throws IOException {
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                this.f5451a.K(i, list.get(i2).booleanValue());
                i2++;
            }
            return;
        }
        this.f5451a.G(i, 2);
        int iF = 0;
        for (int i3 = 0; i3 < list.size(); i3++) {
            iF += zzbn.F(list.get(i3).booleanValue());
        }
        this.f5451a.z0(iF);
        while (i2 < list.size()) {
            this.f5451a.t(list.get(i2).booleanValue());
            i2++;
        }
    }

    @Override // com.google.android.gms.internal.clearcut.m4
    public final void zzj(int i, List<Integer> list, boolean z) throws IOException {
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                this.f5451a.b0(i, list.get(i2).intValue());
                i2++;
            }
            return;
        }
        this.f5451a.G(i, 2);
        int iE0 = 0;
        for (int i3 = 0; i3 < list.size(); i3++) {
            iE0 += zzbn.E0(list.get(i3).intValue());
        }
        this.f5451a.z0(iE0);
        while (i2 < list.size()) {
            this.f5451a.z0(list.get(i2).intValue());
            i2++;
        }
    }

    @Override // com.google.android.gms.internal.clearcut.m4
    public final void zzk(int i, List<Integer> list, boolean z) throws IOException {
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                this.f5451a.j0(i, list.get(i2).intValue());
                i2++;
            }
            return;
        }
        this.f5451a.G(i, 2);
        int iH0 = 0;
        for (int i3 = 0; i3 < list.size(); i3++) {
            iH0 += zzbn.H0(list.get(i3).intValue());
        }
        this.f5451a.z0(iH0);
        while (i2 < list.size()) {
            this.f5451a.B0(list.get(i2).intValue());
            i2++;
        }
    }

    @Override // com.google.android.gms.internal.clearcut.m4
    public final void zzl(int i, List<Long> list, boolean z) throws IOException {
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                this.f5451a.U(i, list.get(i2).longValue());
                i2++;
            }
            return;
        }
        this.f5451a.G(i, 2);
        int iT0 = 0;
        for (int i3 = 0; i3 < list.size(); i3++) {
            iT0 += zzbn.t0(list.get(i3).longValue());
        }
        this.f5451a.z0(iT0);
        while (i2 < list.size()) {
            this.f5451a.c0(list.get(i2).longValue());
            i2++;
        }
    }

    @Override // com.google.android.gms.internal.clearcut.m4
    public final void zzm(int i, List<Integer> list, boolean z) throws IOException {
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                this.f5451a.g0(i, list.get(i2).intValue());
                i2++;
            }
            return;
        }
        this.f5451a.G(i, 2);
        int iF0 = 0;
        for (int i3 = 0; i3 < list.size(); i3++) {
            iF0 += zzbn.F0(list.get(i3).intValue());
        }
        this.f5451a.z0(iF0);
        while (i2 < list.size()) {
            this.f5451a.A0(list.get(i2).intValue());
            i2++;
        }
    }

    @Override // com.google.android.gms.internal.clearcut.m4
    public final void zzn(int i, List<Long> list, boolean z) throws IOException {
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                this.f5451a.H(i, list.get(i2).longValue());
                i2++;
            }
            return;
        }
        this.f5451a.G(i, 2);
        int iM0 = 0;
        for (int i3 = 0; i3 < list.size(); i3++) {
            iM0 += zzbn.m0(list.get(i3).longValue());
        }
        this.f5451a.z0(iM0);
        while (i2 < list.size()) {
            this.f5451a.V(list.get(i2).longValue());
            i2++;
        }
    }
}
