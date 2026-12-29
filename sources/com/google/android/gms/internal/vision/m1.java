package com.google.android.gms.internal.vision;

import java.io.IOException;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: com.google.android.gms:play-services-vision-common@@19.1.3 */
/* JADX INFO: loaded from: classes.dex */
final class m1 implements o5 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final zzii f6591a;

    private m1(zzii zziiVar) {
        g2.f(zziiVar, "output");
        zzii zziiVar2 = zziiVar;
        this.f6591a = zziiVar2;
        zziiVar2.f6680a = this;
    }

    public static m1 g(zzii zziiVar) {
        m1 m1Var = zziiVar.f6680a;
        return m1Var != null ? m1Var : new m1(zziiVar);
    }

    @Override // com.google.android.gms.internal.vision.o5
    public final void a(int i, x0 x0Var) throws IOException {
        this.f6591a.o(i, x0Var);
    }

    @Override // com.google.android.gms.internal.vision.o5
    public final <K, V> void b(int i, e3<K, V> e3Var, Map<K, V> map) throws IOException {
        for (Map.Entry<K, V> entry : map.entrySet()) {
            this.f6591a.m(i, 2);
            this.f6591a.O(b3.a(e3Var, entry.getKey(), entry.getValue()));
            b3.b(this.f6591a, e3Var, entry.getKey(), entry.getValue());
        }
    }

    @Override // com.google.android.gms.internal.vision.o5
    public final void c(int i, List<?> list, b4 b4Var) throws IOException {
        for (int i2 = 0; i2 < list.size(); i2++) {
            e(i, list.get(i2), b4Var);
        }
    }

    @Override // com.google.android.gms.internal.vision.o5
    public final void d(int i, Object obj, b4 b4Var) throws IOException {
        this.f6591a.q(i, (j3) obj, b4Var);
    }

    @Override // com.google.android.gms.internal.vision.o5
    public final void e(int i, Object obj, b4 b4Var) throws IOException {
        zzii zziiVar = this.f6591a;
        zziiVar.m(i, 3);
        b4Var.a((j3) obj, zziiVar.f6680a);
        zziiVar.m(i, 4);
    }

    @Override // com.google.android.gms.internal.vision.o5
    public final void f(int i, List<?> list, b4 b4Var) throws IOException {
        for (int i2 = 0; i2 < list.size(); i2++) {
            d(i, list.get(i2), b4Var);
        }
    }

    @Override // com.google.android.gms.internal.vision.o5
    public final int zza() {
        return n5.f6604a;
    }

    @Override // com.google.android.gms.internal.vision.o5
    public final void zzb(int i, long j) throws IOException {
        this.f6591a.Z(i, j);
    }

    @Override // com.google.android.gms.internal.vision.o5
    public final void zzc(int i, long j) throws IOException {
        this.f6591a.n(i, j);
    }

    @Override // com.google.android.gms.internal.vision.o5
    public final void zzd(int i, long j) throws IOException {
        this.f6591a.Z(i, j);
    }

    @Override // com.google.android.gms.internal.vision.o5
    public final void zze(int i, int i2) throws IOException {
        this.f6591a.Y(i, i2);
    }

    @Override // com.google.android.gms.internal.vision.o5
    public final void zzf(int i, int i2) throws IOException {
        this.f6591a.g0(i, i2);
    }

    @Override // com.google.android.gms.internal.vision.o5
    public final void zzg(int i, List<Double> list, boolean z) throws IOException {
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                this.f6591a.k(i, list.get(i2).doubleValue());
                i2++;
            }
            return;
        }
        this.f6591a.m(i, 2);
        int iZ = 0;
        for (int i3 = 0; i3 < list.size(); i3++) {
            iZ += zzii.z(list.get(i3).doubleValue());
        }
        this.f6591a.O(iZ);
        while (i2 < list.size()) {
            this.f6591a.h(list.get(i2).doubleValue());
            i2++;
        }
    }

    @Override // com.google.android.gms.internal.vision.o5
    public final void zzh(int i, List<Integer> list, boolean z) throws IOException {
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                this.f6591a.P(i, list.get(i2).intValue());
                i2++;
            }
            return;
        }
        this.f6591a.m(i, 2);
        int iC0 = 0;
        for (int i3 = 0; i3 < list.size(); i3++) {
            iC0 += zzii.C0(list.get(i3).intValue());
        }
        this.f6591a.O(iC0);
        while (i2 < list.size()) {
            this.f6591a.j(list.get(i2).intValue());
            i2++;
        }
    }

    @Override // com.google.android.gms.internal.vision.o5
    public final void zzi(int i, List<Boolean> list, boolean z) throws IOException {
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                this.f6591a.s(i, list.get(i2).booleanValue());
                i2++;
            }
            return;
        }
        this.f6591a.m(i, 2);
        int iL = 0;
        for (int i3 = 0; i3 < list.size(); i3++) {
            iL += zzii.L(list.get(i3).booleanValue());
        }
        this.f6591a.O(iL);
        while (i2 < list.size()) {
            this.f6591a.y(list.get(i2).booleanValue());
            i2++;
        }
    }

    @Override // com.google.android.gms.internal.vision.o5
    public final void zzj(int i, List<Integer> list, boolean z) throws IOException {
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                this.f6591a.Y(i, list.get(i2).intValue());
                i2++;
            }
            return;
        }
        this.f6591a.m(i, 2);
        int iP0 = 0;
        for (int i3 = 0; i3 < list.size(); i3++) {
            iP0 += zzii.p0(list.get(i3).intValue());
        }
        this.f6591a.O(iP0);
        while (i2 < list.size()) {
            this.f6591a.O(list.get(i2).intValue());
            i2++;
        }
    }

    @Override // com.google.android.gms.internal.vision.o5
    public final void zzk(int i, List<Integer> list, boolean z) throws IOException {
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                this.f6591a.k0(i, list.get(i2).intValue());
                i2++;
            }
            return;
        }
        this.f6591a.m(i, 2);
        int iA0 = 0;
        for (int i3 = 0; i3 < list.size(); i3++) {
            iA0 += zzii.A0(list.get(i3).intValue());
        }
        this.f6591a.O(iA0);
        while (i2 < list.size()) {
            this.f6591a.f0(list.get(i2).intValue());
            i2++;
        }
    }

    @Override // com.google.android.gms.internal.vision.o5
    public final void zzl(int i, List<Long> list, boolean z) throws IOException {
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                this.f6591a.Z(i, list.get(i2).longValue());
                i2++;
            }
            return;
        }
        this.f6591a.m(i, 2);
        int iW0 = 0;
        for (int i3 = 0; i3 < list.size(); i3++) {
            iW0 += zzii.w0(list.get(i3).longValue());
        }
        this.f6591a.O(iW0);
        while (i2 < list.size()) {
            this.f6591a.a0(list.get(i2).longValue());
            i2++;
        }
    }

    @Override // com.google.android.gms.internal.vision.o5
    public final void zzm(int i, List<Integer> list, boolean z) throws IOException {
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                this.f6591a.g0(i, list.get(i2).intValue());
                i2++;
            }
            return;
        }
        this.f6591a.m(i, 2);
        int iT0 = 0;
        for (int i3 = 0; i3 < list.size(); i3++) {
            iT0 += zzii.t0(list.get(i3).intValue());
        }
        this.f6591a.O(iT0);
        while (i2 < list.size()) {
            this.f6591a.X(list.get(i2).intValue());
            i2++;
        }
    }

    @Override // com.google.android.gms.internal.vision.o5
    public final void zzn(int i, List<Long> list, boolean z) throws IOException {
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                this.f6591a.Q(i, list.get(i2).longValue());
                i2++;
            }
            return;
        }
        this.f6591a.m(i, 2);
        int iO0 = 0;
        for (int i3 = 0; i3 < list.size(); i3++) {
            iO0 += zzii.o0(list.get(i3).longValue());
        }
        this.f6591a.O(iO0);
        while (i2 < list.size()) {
            this.f6591a.S(list.get(i2).longValue());
            i2++;
        }
    }

    @Override // com.google.android.gms.internal.vision.o5
    public final void zza(int i, int i2) throws IOException {
        this.f6591a.k0(i, i2);
    }

    @Override // com.google.android.gms.internal.vision.o5
    public final void zzc(int i, int i2) throws IOException {
        this.f6591a.P(i, i2);
    }

    @Override // com.google.android.gms.internal.vision.o5
    public final void zzd(int i, int i2) throws IOException {
        this.f6591a.k0(i, i2);
    }

    @Override // com.google.android.gms.internal.vision.o5
    public final void zze(int i, long j) throws IOException {
        this.f6591a.Q(i, j);
    }

    @Override // com.google.android.gms.internal.vision.o5
    public final void zzf(int i, List<Float> list, boolean z) throws IOException {
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                this.f6591a.l(i, list.get(i2).floatValue());
                i2++;
            }
            return;
        }
        this.f6591a.m(i, 2);
        int iA = 0;
        for (int i3 = 0; i3 < list.size(); i3++) {
            iA += zzii.A(list.get(i3).floatValue());
        }
        this.f6591a.O(iA);
        while (i2 < list.size()) {
            this.f6591a.i(list.get(i2).floatValue());
            i2++;
        }
    }

    @Override // com.google.android.gms.internal.vision.o5
    public final void zzb(int i, int i2) throws IOException {
        this.f6591a.P(i, i2);
    }

    @Override // com.google.android.gms.internal.vision.o5
    public final void zzc(int i, List<Long> list, boolean z) throws IOException {
        int i2 = 0;
        if (z) {
            this.f6591a.m(i, 2);
            int iE0 = 0;
            for (int i3 = 0; i3 < list.size(); i3++) {
                iE0 += zzii.e0(list.get(i3).longValue());
            }
            this.f6591a.O(iE0);
            while (i2 < list.size()) {
                this.f6591a.t(list.get(i2).longValue());
                i2++;
            }
            return;
        }
        while (i2 < list.size()) {
            this.f6591a.n(i, list.get(i2).longValue());
            i2++;
        }
    }

    @Override // com.google.android.gms.internal.vision.o5
    public final void zzd(int i, List<Long> list, boolean z) throws IOException {
        int i2 = 0;
        if (z) {
            this.f6591a.m(i, 2);
            int iJ0 = 0;
            for (int i3 = 0; i3 < list.size(); i3++) {
                iJ0 += zzii.j0(list.get(i3).longValue());
            }
            this.f6591a.O(iJ0);
            while (i2 < list.size()) {
                this.f6591a.t(list.get(i2).longValue());
                i2++;
            }
            return;
        }
        while (i2 < list.size()) {
            this.f6591a.n(i, list.get(i2).longValue());
            i2++;
        }
    }

    @Override // com.google.android.gms.internal.vision.o5
    public final void zze(int i, List<Long> list, boolean z) throws IOException {
        int i2 = 0;
        if (z) {
            this.f6591a.m(i, 2);
            int iS0 = 0;
            for (int i3 = 0; i3 < list.size(); i3++) {
                iS0 += zzii.s0(list.get(i3).longValue());
            }
            this.f6591a.O(iS0);
            while (i2 < list.size()) {
                this.f6591a.a0(list.get(i2).longValue());
                i2++;
            }
            return;
        }
        while (i2 < list.size()) {
            this.f6591a.Z(i, list.get(i2).longValue());
            i2++;
        }
    }

    @Override // com.google.android.gms.internal.vision.o5
    public final void zza(int i, long j) throws IOException {
        this.f6591a.n(i, j);
    }

    @Override // com.google.android.gms.internal.vision.o5
    public final void zzb(int i) throws IOException {
        this.f6591a.m(i, 4);
    }

    @Override // com.google.android.gms.internal.vision.o5
    public final void zza(int i, float f2) throws IOException {
        this.f6591a.l(i, f2);
    }

    @Override // com.google.android.gms.internal.vision.o5
    public final void zzb(int i, List<Integer> list, boolean z) throws IOException {
        int i2 = 0;
        if (z) {
            this.f6591a.m(i, 2);
            int iX0 = 0;
            for (int i3 = 0; i3 < list.size(); i3++) {
                iX0 += zzii.x0(list.get(i3).intValue());
            }
            this.f6591a.O(iX0);
            while (i2 < list.size()) {
                this.f6591a.f0(list.get(i2).intValue());
                i2++;
            }
            return;
        }
        while (i2 < list.size()) {
            this.f6591a.k0(i, list.get(i2).intValue());
            i2++;
        }
    }

    @Override // com.google.android.gms.internal.vision.o5
    public final void zza(int i, double d2) throws IOException {
        this.f6591a.k(i, d2);
    }

    @Override // com.google.android.gms.internal.vision.o5
    public final void zza(int i, boolean z) throws IOException {
        this.f6591a.s(i, z);
    }

    @Override // com.google.android.gms.internal.vision.o5
    public final void zza(int i, String str) throws IOException {
        this.f6591a.r(i, str);
    }

    @Override // com.google.android.gms.internal.vision.o5
    public final void zza(int i) throws IOException {
        this.f6591a.m(i, 3);
    }

    @Override // com.google.android.gms.internal.vision.o5
    public final void zza(int i, Object obj) throws IOException {
        if (obj instanceof x0) {
            this.f6591a.R(i, (x0) obj);
        } else {
            this.f6591a.p(i, (j3) obj);
        }
    }

    @Override // com.google.android.gms.internal.vision.o5
    public final void zza(int i, List<Integer> list, boolean z) throws IOException {
        int i2 = 0;
        if (z) {
            this.f6591a.m(i, 2);
            int iL0 = 0;
            for (int i3 = 0; i3 < list.size(); i3++) {
                iL0 += zzii.l0(list.get(i3).intValue());
            }
            this.f6591a.O(iL0);
            while (i2 < list.size()) {
                this.f6591a.j(list.get(i2).intValue());
                i2++;
            }
            return;
        }
        while (i2 < list.size()) {
            this.f6591a.P(i, list.get(i2).intValue());
            i2++;
        }
    }

    @Override // com.google.android.gms.internal.vision.o5
    public final void zzb(int i, List<x0> list) throws IOException {
        for (int i2 = 0; i2 < list.size(); i2++) {
            this.f6591a.o(i, list.get(i2));
        }
    }

    @Override // com.google.android.gms.internal.vision.o5
    public final void zza(int i, List<String> list) throws IOException {
        int i2 = 0;
        if (list instanceof u2) {
            u2 u2Var = (u2) list;
            while (i2 < list.size()) {
                Object objZzb = u2Var.zzb(i2);
                if (objZzb instanceof String) {
                    this.f6591a.r(i, (String) objZzb);
                } else {
                    this.f6591a.o(i, (x0) objZzb);
                }
                i2++;
            }
            return;
        }
        while (i2 < list.size()) {
            this.f6591a.r(i, list.get(i2));
            i2++;
        }
    }
}
