package com.google.android.gms.internal.measurement;

import java.util.List;
import me.zhanghai.android.materialprogressbar.BuildConfig;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement@@18.0.2 */
/* JADX INFO: loaded from: classes.dex */
public final class t1 extends f6<t1, s1> implements i7 {
    private static final t1 zzk;
    private int zza;
    private long zzg;
    private float zzh;
    private double zzi;
    private String zze = BuildConfig.FLAVOR;
    private String zzf = BuildConfig.FLAVOR;
    private l6<t1> zzj = f6.o();

    static {
        t1 t1Var = new t1();
        zzk = t1Var;
        f6.t(t1.class, t1Var);
    }

    private t1() {
    }

    public static s1 I() {
        return zzk.q();
    }

    static /* synthetic */ void K(t1 t1Var, String str) {
        str.getClass();
        t1Var.zza |= 1;
        t1Var.zze = str;
    }

    static /* synthetic */ void L(t1 t1Var, String str) {
        str.getClass();
        t1Var.zza |= 2;
        t1Var.zzf = str;
    }

    static /* synthetic */ void M(t1 t1Var) {
        t1Var.zza &= -3;
        t1Var.zzf = zzk.zzf;
    }

    static /* synthetic */ void N(t1 t1Var, long j) {
        t1Var.zza |= 4;
        t1Var.zzg = j;
    }

    static /* synthetic */ void O(t1 t1Var) {
        t1Var.zza &= -5;
        t1Var.zzg = 0L;
    }

    static /* synthetic */ void P(t1 t1Var, double d2) {
        t1Var.zza |= 16;
        t1Var.zzi = d2;
    }

    static /* synthetic */ void Q(t1 t1Var) {
        t1Var.zza &= -17;
        t1Var.zzi = 0.0d;
    }

    static /* synthetic */ void R(t1 t1Var, t1 t1Var2) {
        t1Var2.getClass();
        t1Var.U();
        t1Var.zzj.add(t1Var2);
    }

    static /* synthetic */ void S(t1 t1Var, Iterable iterable) {
        t1Var.U();
        q4.j(iterable, t1Var.zzj);
    }

    private final void U() {
        l6<t1> l6Var = this.zzj;
        if (l6Var.zza()) {
            return;
        }
        this.zzj = f6.p(l6Var);
    }

    public final boolean A() {
        return (this.zza & 4) != 0;
    }

    public final long B() {
        return this.zzg;
    }

    public final boolean C() {
        return (this.zza & 8) != 0;
    }

    public final float D() {
        return this.zzh;
    }

    public final boolean E() {
        return (this.zza & 16) != 0;
    }

    public final double F() {
        return this.zzi;
    }

    public final List<t1> G() {
        return this.zzj;
    }

    public final int H() {
        return this.zzj.size();
    }

    @Override // com.google.android.gms.internal.measurement.f6
    protected final Object v(int i, Object obj, Object obj2) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return f6.u(zzk, "\u0001\u0006\u0000\u0001\u0001\u0006\u0006\u0000\u0001\u0000\u0001ဈ\u0000\u0002ဈ\u0001\u0003ဂ\u0002\u0004ခ\u0003\u0005က\u0004\u0006\u001b", new Object[]{"zza", "zze", "zzf", "zzg", "zzh", "zzi", "zzj", t1.class});
        }
        if (i2 == 3) {
            return new t1();
        }
        g1 g1Var = null;
        if (i2 == 4) {
            return new s1(g1Var);
        }
        if (i2 != 5) {
            return null;
        }
        return zzk;
    }

    public final boolean w() {
        return (this.zza & 1) != 0;
    }

    public final String x() {
        return this.zze;
    }

    public final boolean y() {
        return (this.zza & 2) != 0;
    }

    public final String z() {
        return this.zzf;
    }
}
