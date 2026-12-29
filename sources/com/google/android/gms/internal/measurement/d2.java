package com.google.android.gms.internal.measurement;

import java.util.List;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement@@18.0.2 */
/* JADX INFO: loaded from: classes.dex */
public final class d2 extends f6<d2, c2> implements i7 {
    private static final d2 zzh;
    private k6 zza = f6.m();
    private k6 zze = f6.m();
    private l6<m1> zzf = f6.o();
    private l6<f2> zzg = f6.o();

    static {
        d2 d2Var = new d2();
        zzh = d2Var;
        f6.t(d2.class, d2Var);
    }

    private d2() {
    }

    public static c2 G() {
        return zzh.q();
    }

    public static d2 H() {
        return zzh;
    }

    static /* synthetic */ void J(d2 d2Var, Iterable iterable) {
        k6 k6Var = d2Var.zza;
        if (!k6Var.zza()) {
            d2Var.zza = f6.n(k6Var);
        }
        q4.j(iterable, d2Var.zza);
    }

    static /* synthetic */ void L(d2 d2Var, Iterable iterable) {
        k6 k6Var = d2Var.zze;
        if (!k6Var.zza()) {
            d2Var.zze = f6.n(k6Var);
        }
        q4.j(iterable, d2Var.zze);
    }

    static /* synthetic */ void N(d2 d2Var, Iterable iterable) {
        d2Var.R();
        q4.j(iterable, d2Var.zzf);
    }

    static /* synthetic */ void O(d2 d2Var, int i) {
        d2Var.R();
        d2Var.zzf.remove(i);
    }

    static /* synthetic */ void P(d2 d2Var, Iterable iterable) {
        d2Var.S();
        q4.j(iterable, d2Var.zzg);
    }

    static /* synthetic */ void Q(d2 d2Var, int i) {
        d2Var.S();
        d2Var.zzg.remove(i);
    }

    private final void R() {
        l6<m1> l6Var = this.zzf;
        if (l6Var.zza()) {
            return;
        }
        this.zzf = f6.p(l6Var);
    }

    private final void S() {
        l6<f2> l6Var = this.zzg;
        if (l6Var.zza()) {
            return;
        }
        this.zzg = f6.p(l6Var);
    }

    public final List<m1> A() {
        return this.zzf;
    }

    public final int B() {
        return this.zzf.size();
    }

    public final m1 C(int i) {
        return this.zzf.get(i);
    }

    public final List<f2> D() {
        return this.zzg;
    }

    public final int E() {
        return this.zzg.size();
    }

    public final f2 F(int i) {
        return this.zzg.get(i);
    }

    @Override // com.google.android.gms.internal.measurement.f6
    protected final Object v(int i, Object obj, Object obj2) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return f6.u(zzh, "\u0001\u0004\u0000\u0000\u0001\u0004\u0004\u0000\u0004\u0000\u0001\u0015\u0002\u0015\u0003\u001b\u0004\u001b", new Object[]{"zza", "zze", "zzf", m1.class, "zzg", f2.class});
        }
        if (i2 == 3) {
            return new d2();
        }
        g1 g1Var = null;
        if (i2 == 4) {
            return new c2(g1Var);
        }
        if (i2 != 5) {
            return null;
        }
        return zzh;
    }

    public final List<Long> w() {
        return this.zza;
    }

    public final int x() {
        return this.zza.size();
    }

    public final List<Long> y() {
        return this.zze;
    }

    public final int z() {
        return this.zze.size();
    }
}
