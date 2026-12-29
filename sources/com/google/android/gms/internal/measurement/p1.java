package com.google.android.gms.internal.measurement;

import java.util.List;
import me.zhanghai.android.materialprogressbar.BuildConfig;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement@@18.0.2 */
/* JADX INFO: loaded from: classes.dex */
public final class p1 extends f6<p1, o1> implements i7 {
    private static final p1 zzj;
    private int zza;
    private l6<t1> zze = f6.o();
    private String zzf = BuildConfig.FLAVOR;
    private long zzg;
    private long zzh;
    private int zzi;

    static {
        p1 p1Var = new p1();
        zzj = p1Var;
        f6.t(p1.class, p1Var);
    }

    private p1() {
    }

    public static o1 G() {
        return zzj.q();
    }

    static /* synthetic */ void I(p1 p1Var, int i, t1 t1Var) {
        t1Var.getClass();
        p1Var.Q();
        p1Var.zze.set(i, t1Var);
    }

    static /* synthetic */ void J(p1 p1Var, t1 t1Var) {
        t1Var.getClass();
        p1Var.Q();
        p1Var.zze.add(t1Var);
    }

    static /* synthetic */ void K(p1 p1Var, Iterable iterable) {
        p1Var.Q();
        q4.j(iterable, p1Var.zze);
    }

    static /* synthetic */ void M(p1 p1Var, int i) {
        p1Var.Q();
        p1Var.zze.remove(i);
    }

    static /* synthetic */ void N(p1 p1Var, String str) {
        str.getClass();
        p1Var.zza |= 1;
        p1Var.zzf = str;
    }

    static /* synthetic */ void O(p1 p1Var, long j) {
        p1Var.zza |= 2;
        p1Var.zzg = j;
    }

    static /* synthetic */ void P(p1 p1Var, long j) {
        p1Var.zza |= 4;
        p1Var.zzh = j;
    }

    private final void Q() {
        l6<t1> l6Var = this.zze;
        if (l6Var.zza()) {
            return;
        }
        this.zze = f6.p(l6Var);
    }

    public final boolean A() {
        return (this.zza & 2) != 0;
    }

    public final long B() {
        return this.zzg;
    }

    public final boolean C() {
        return (this.zza & 4) != 0;
    }

    public final long D() {
        return this.zzh;
    }

    public final boolean E() {
        return (this.zza & 8) != 0;
    }

    public final int F() {
        return this.zzi;
    }

    @Override // com.google.android.gms.internal.measurement.f6
    protected final Object v(int i, Object obj, Object obj2) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return f6.u(zzj, "\u0001\u0005\u0000\u0001\u0001\u0005\u0005\u0000\u0001\u0000\u0001\u001b\u0002ဈ\u0000\u0003ဂ\u0001\u0004ဂ\u0002\u0005င\u0003", new Object[]{"zza", "zze", t1.class, "zzf", "zzg", "zzh", "zzi"});
        }
        if (i2 == 3) {
            return new p1();
        }
        g1 g1Var = null;
        if (i2 == 4) {
            return new o1(g1Var);
        }
        if (i2 != 5) {
            return null;
        }
        return zzj;
    }

    public final List<t1> w() {
        return this.zze;
    }

    public final int x() {
        return this.zze.size();
    }

    public final t1 y(int i) {
        return this.zze.get(i);
    }

    public final String z() {
        return this.zzf;
    }
}
