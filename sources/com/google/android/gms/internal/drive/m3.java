package com.google.android.gms.internal.drive;

import java.io.IOException;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
final class m3 implements c7 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final zzjr f5624a;

    private m3(zzjr zzjrVar) {
        b4.e(zzjrVar, "output");
        zzjr zzjrVar2 = zzjrVar;
        this.f5624a = zzjrVar2;
        zzjrVar2.f5731a = this;
    }

    public static m3 o(zzjr zzjrVar) {
        m3 m3Var = zzjrVar.f5731a;
        return m3Var != null ? m3Var : new m3(zzjrVar);
    }

    @Override // com.google.android.gms.internal.drive.c7
    public final void a(int i, int i2) throws IOException {
        this.f5624a.U(i, i2);
    }

    @Override // com.google.android.gms.internal.drive.c7
    public final void b(int i, long j) throws IOException {
        this.f5624a.V(i, j);
    }

    @Override // com.google.android.gms.internal.drive.c7
    public final void c(int i, boolean z) throws IOException {
        this.f5624a.M(i, z);
    }

    @Override // com.google.android.gms.internal.drive.c7
    public final void d(int i, int i2) throws IOException {
        this.f5624a.j0(i, i2);
    }

    @Override // com.google.android.gms.internal.drive.c7
    public final void e(int i, long j) throws IOException {
        this.f5624a.i(i, j);
    }

    @Override // com.google.android.gms.internal.drive.c7
    public final void f(int i, Object obj, r5 r5Var) throws IOException {
        zzjr zzjrVar = this.f5624a;
        zzjrVar.J(i, 3);
        r5Var.e((d5) obj, zzjrVar.f5731a);
        zzjrVar.J(i, 4);
    }

    @Override // com.google.android.gms.internal.drive.c7
    public final void g(int i) throws IOException {
        this.f5624a.J(i, 4);
    }

    @Override // com.google.android.gms.internal.drive.c7
    public final void h(int i, a3 a3Var) throws IOException {
        this.f5624a.j(i, a3Var);
    }

    @Override // com.google.android.gms.internal.drive.c7
    public final void i(int i, List<?> list, r5 r5Var) throws IOException {
        for (int i2 = 0; i2 < list.size(); i2++) {
            j(i, list.get(i2), r5Var);
        }
    }

    @Override // com.google.android.gms.internal.drive.c7
    public final void j(int i, Object obj, r5 r5Var) throws IOException {
        this.f5624a.l(i, (d5) obj, r5Var);
    }

    @Override // com.google.android.gms.internal.drive.c7
    public final void k(int i, List<?> list, r5 r5Var) throws IOException {
        for (int i2 = 0; i2 < list.size(); i2++) {
            f(i, list.get(i2), r5Var);
        }
    }

    @Override // com.google.android.gms.internal.drive.c7
    public final <K, V> void l(int i, w4<K, V> w4Var, Map<K, V> map) throws IOException {
        for (Map.Entry<K, V> entry : map.entrySet()) {
            this.f5624a.J(i, 2);
            this.f5624a.E0(v4.a(w4Var, entry.getKey(), entry.getValue()));
            v4.b(this.f5624a, w4Var, entry.getKey(), entry.getValue());
        }
    }

    @Override // com.google.android.gms.internal.drive.c7
    public final int m() {
        return z3.d.k;
    }

    @Override // com.google.android.gms.internal.drive.c7
    public final void n(int i) throws IOException {
        this.f5624a.J(i, 3);
    }

    @Override // com.google.android.gms.internal.drive.c7
    public final void zza(int i, float f2) throws IOException {
        this.f5624a.h(i, f2);
    }

    @Override // com.google.android.gms.internal.drive.c7
    public final void zzb(int i, long j) throws IOException {
        this.f5624a.K(i, j);
    }

    @Override // com.google.android.gms.internal.drive.c7
    public final void zzc(int i, int i2) throws IOException {
        this.f5624a.U(i, i2);
    }

    @Override // com.google.android.gms.internal.drive.c7
    public final void zzd(int i, int i2) throws IOException {
        this.f5624a.e0(i, i2);
    }

    @Override // com.google.android.gms.internal.drive.c7
    public final void zze(int i, int i2) throws IOException {
        this.f5624a.h0(i, i2);
    }

    @Override // com.google.android.gms.internal.drive.c7
    public final void zzf(int i, int i2) throws IOException {
        this.f5624a.j0(i, i2);
    }

    @Override // com.google.android.gms.internal.drive.c7
    public final void zzg(int i, List<Double> list, boolean z) throws IOException {
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                this.f5624a.g(i, list.get(i2).doubleValue());
                i2++;
            }
            return;
        }
        this.f5624a.J(i, 2);
        int iZ = 0;
        for (int i3 = 0; i3 < list.size(); i3++) {
            iZ += zzjr.z(list.get(i3).doubleValue());
        }
        this.f5624a.E0(iZ);
        while (i2 < list.size()) {
            this.f5624a.e(list.get(i2).doubleValue());
            i2++;
        }
    }

    @Override // com.google.android.gms.internal.drive.c7
    public final void zzh(int i, List<Integer> list, boolean z) throws IOException {
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                this.f5624a.U(i, list.get(i2).intValue());
                i2++;
            }
            return;
        }
        this.f5624a.J(i, 2);
        int iW = 0;
        for (int i3 = 0; i3 < list.size(); i3++) {
            iW += zzjr.w(list.get(i3).intValue());
        }
        this.f5624a.E0(iW);
        while (i2 < list.size()) {
            this.f5624a.D0(list.get(i2).intValue());
            i2++;
        }
    }

    @Override // com.google.android.gms.internal.drive.c7
    public final void zzi(int i, List<Boolean> list, boolean z) throws IOException {
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                this.f5624a.M(i, list.get(i2).booleanValue());
                i2++;
            }
            return;
        }
        this.f5624a.J(i, 2);
        int iD0 = 0;
        for (int i3 = 0; i3 < list.size(); i3++) {
            iD0 += zzjr.d0(list.get(i3).booleanValue());
        }
        this.f5624a.E0(iD0);
        while (i2 < list.size()) {
            this.f5624a.W(list.get(i2).booleanValue());
            i2++;
        }
    }

    @Override // com.google.android.gms.internal.drive.c7
    public final void zzj(int i, List<Integer> list, boolean z) throws IOException {
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                this.f5624a.e0(i, list.get(i2).intValue());
                i2++;
            }
            return;
        }
        this.f5624a.J(i, 2);
        int iS = 0;
        for (int i3 = 0; i3 < list.size(); i3++) {
            iS += zzjr.s(list.get(i3).intValue());
        }
        this.f5624a.E0(iS);
        while (i2 < list.size()) {
            this.f5624a.E0(list.get(i2).intValue());
            i2++;
        }
    }

    @Override // com.google.android.gms.internal.drive.c7
    public final void zzk(int i, List<Integer> list, boolean z) throws IOException {
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                this.f5624a.j0(i, list.get(i2).intValue());
                i2++;
            }
            return;
        }
        this.f5624a.J(i, 2);
        int iV = 0;
        for (int i3 = 0; i3 < list.size(); i3++) {
            iV += zzjr.v(list.get(i3).intValue());
        }
        this.f5624a.E0(iV);
        while (i2 < list.size()) {
            this.f5624a.p(list.get(i2).intValue());
            i2++;
        }
    }

    @Override // com.google.android.gms.internal.drive.c7
    public final void zzl(int i, List<Long> list, boolean z) throws IOException {
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                this.f5624a.V(i, list.get(i2).longValue());
                i2++;
            }
            return;
        }
        this.f5624a.J(i, 2);
        int iB0 = 0;
        for (int i3 = 0; i3 < list.size(); i3++) {
            iB0 += zzjr.B0(list.get(i3).longValue());
        }
        this.f5624a.E0(iB0);
        while (i2 < list.size()) {
            this.f5624a.w0(list.get(i2).longValue());
            i2++;
        }
    }

    @Override // com.google.android.gms.internal.drive.c7
    public final void zzm(int i, List<Integer> list, boolean z) throws IOException {
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                this.f5624a.h0(i, list.get(i2).intValue());
                i2++;
            }
            return;
        }
        this.f5624a.J(i, 2);
        int iT = 0;
        for (int i3 = 0; i3 < list.size(); i3++) {
            iT += zzjr.t(list.get(i3).intValue());
        }
        this.f5624a.E0(iT);
        while (i2 < list.size()) {
            this.f5624a.F0(list.get(i2).intValue());
            i2++;
        }
    }

    @Override // com.google.android.gms.internal.drive.c7
    public final void zzn(int i, List<Long> list, boolean z) throws IOException {
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                this.f5624a.K(i, list.get(i2).longValue());
                i2++;
            }
            return;
        }
        this.f5624a.J(i, 2);
        int iZ0 = 0;
        for (int i3 = 0; i3 < list.size(); i3++) {
            iZ0 += zzjr.z0(list.get(i3).longValue());
        }
        this.f5624a.E0(iZ0);
        while (i2 < list.size()) {
            this.f5624a.v0(list.get(i2).longValue());
            i2++;
        }
    }

    @Override // com.google.android.gms.internal.drive.c7
    public final void zza(int i, double d2) throws IOException {
        this.f5624a.g(i, d2);
    }

    @Override // com.google.android.gms.internal.drive.c7
    public final void zzb(int i, List<Integer> list, boolean z) throws IOException {
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                this.f5624a.j0(i, list.get(i2).intValue());
                i2++;
            }
            return;
        }
        this.f5624a.J(i, 2);
        int iU = 0;
        for (int i3 = 0; i3 < list.size(); i3++) {
            iU += zzjr.u(list.get(i3).intValue());
        }
        this.f5624a.E0(iU);
        while (i2 < list.size()) {
            this.f5624a.p(list.get(i2).intValue());
            i2++;
        }
    }

    @Override // com.google.android.gms.internal.drive.c7
    public final void zzc(int i, long j) throws IOException {
        this.f5624a.V(i, j);
    }

    @Override // com.google.android.gms.internal.drive.c7
    public final void zzd(int i, List<Long> list, boolean z) throws IOException {
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                this.f5624a.i(i, list.get(i2).longValue());
                i2++;
            }
            return;
        }
        this.f5624a.J(i, 2);
        int iY0 = 0;
        for (int i3 = 0; i3 < list.size(); i3++) {
            iY0 += zzjr.y0(list.get(i3).longValue());
        }
        this.f5624a.E0(iY0);
        while (i2 < list.size()) {
            this.f5624a.s0(list.get(i2).longValue());
            i2++;
        }
    }

    @Override // com.google.android.gms.internal.drive.c7
    public final void zze(int i, List<Long> list, boolean z) throws IOException {
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                this.f5624a.V(i, list.get(i2).longValue());
                i2++;
            }
            return;
        }
        this.f5624a.J(i, 2);
        int iA0 = 0;
        for (int i3 = 0; i3 < list.size(); i3++) {
            iA0 += zzjr.A0(list.get(i3).longValue());
        }
        this.f5624a.E0(iA0);
        while (i2 < list.size()) {
            this.f5624a.w0(list.get(i2).longValue());
            i2++;
        }
    }

    @Override // com.google.android.gms.internal.drive.c7
    public final void zzf(int i, List<Float> list, boolean z) throws IOException {
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                this.f5624a.h(i, list.get(i2).floatValue());
                i2++;
            }
            return;
        }
        this.f5624a.J(i, 2);
        int iA = 0;
        for (int i3 = 0; i3 < list.size(); i3++) {
            iA += zzjr.A(list.get(i3).floatValue());
        }
        this.f5624a.E0(iA);
        while (i2 < list.size()) {
            this.f5624a.f(list.get(i2).floatValue());
            i2++;
        }
    }

    @Override // com.google.android.gms.internal.drive.c7
    public final void zza(int i, long j) throws IOException {
        this.f5624a.i(i, j);
    }

    @Override // com.google.android.gms.internal.drive.c7
    public final void zzc(int i, List<Long> list, boolean z) throws IOException {
        int i2 = 0;
        if (z) {
            this.f5624a.J(i, 2);
            int iX0 = 0;
            for (int i3 = 0; i3 < list.size(); i3++) {
                iX0 += zzjr.x0(list.get(i3).longValue());
            }
            this.f5624a.E0(iX0);
            while (i2 < list.size()) {
                this.f5624a.s0(list.get(i2).longValue());
                i2++;
            }
            return;
        }
        while (i2 < list.size()) {
            this.f5624a.i(i, list.get(i2).longValue());
            i2++;
        }
    }

    @Override // com.google.android.gms.internal.drive.c7
    public final void zza(int i, String str) throws IOException {
        this.f5624a.m(i, str);
    }

    @Override // com.google.android.gms.internal.drive.c7
    public final void zza(int i, Object obj) throws IOException {
        if (obj instanceof a3) {
            this.f5624a.L(i, (a3) obj);
        } else {
            this.f5624a.k(i, (d5) obj);
        }
    }

    @Override // com.google.android.gms.internal.drive.c7
    public final void zza(int i, List<Integer> list, boolean z) throws IOException {
        int i2 = 0;
        if (z) {
            this.f5624a.J(i, 2);
            int iR = 0;
            for (int i3 = 0; i3 < list.size(); i3++) {
                iR += zzjr.r(list.get(i3).intValue());
            }
            this.f5624a.E0(iR);
            while (i2 < list.size()) {
                this.f5624a.D0(list.get(i2).intValue());
                i2++;
            }
            return;
        }
        while (i2 < list.size()) {
            this.f5624a.U(i, list.get(i2).intValue());
            i2++;
        }
    }

    @Override // com.google.android.gms.internal.drive.c7
    public final void zzb(int i, List<a3> list) throws IOException {
        for (int i2 = 0; i2 < list.size(); i2++) {
            this.f5624a.j(i, list.get(i2));
        }
    }

    @Override // com.google.android.gms.internal.drive.c7
    public final void zza(int i, List<String> list) throws IOException {
        int i2 = 0;
        if (list instanceof l4) {
            l4 l4Var = (l4) list;
            while (i2 < list.size()) {
                Object objN0 = l4Var.N0(i2);
                if (objN0 instanceof String) {
                    this.f5624a.m(i, (String) objN0);
                } else {
                    this.f5624a.j(i, (a3) objN0);
                }
                i2++;
            }
            return;
        }
        while (i2 < list.size()) {
            this.f5624a.m(i, list.get(i2));
            i2++;
        }
    }
}
