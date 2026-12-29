package com.google.android.gms.internal.measurement;

import me.zhanghai.android.materialprogressbar.BuildConfig;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement@@18.0.2 */
/* JADX INFO: loaded from: classes.dex */
public final class h2 extends f6<h2, g2> implements i7 {
    private static final h2 zzk;
    private int zza;
    private long zze;
    private String zzf = BuildConfig.FLAVOR;
    private String zzg = BuildConfig.FLAVOR;
    private long zzh;
    private float zzi;
    private double zzj;

    static {
        h2 h2Var = new h2();
        zzk = h2Var;
        f6.t(h2.class, h2Var);
    }

    private h2() {
    }

    public static g2 F() {
        return zzk.q();
    }

    static /* synthetic */ void H(h2 h2Var, long j) {
        h2Var.zza |= 1;
        h2Var.zze = j;
    }

    static /* synthetic */ void I(h2 h2Var, String str) {
        str.getClass();
        h2Var.zza |= 2;
        h2Var.zzf = str;
    }

    static /* synthetic */ void J(h2 h2Var, String str) {
        str.getClass();
        h2Var.zza |= 4;
        h2Var.zzg = str;
    }

    static /* synthetic */ void K(h2 h2Var) {
        h2Var.zza &= -5;
        h2Var.zzg = zzk.zzg;
    }

    static /* synthetic */ void L(h2 h2Var, long j) {
        h2Var.zza |= 8;
        h2Var.zzh = j;
    }

    static /* synthetic */ void M(h2 h2Var) {
        h2Var.zza &= -9;
        h2Var.zzh = 0L;
    }

    static /* synthetic */ void N(h2 h2Var, double d2) {
        h2Var.zza |= 32;
        h2Var.zzj = d2;
    }

    static /* synthetic */ void O(h2 h2Var) {
        h2Var.zza &= -33;
        h2Var.zzj = 0.0d;
    }

    public final String A() {
        return this.zzg;
    }

    public final boolean B() {
        return (this.zza & 8) != 0;
    }

    public final long C() {
        return this.zzh;
    }

    public final boolean D() {
        return (this.zza & 32) != 0;
    }

    public final double E() {
        return this.zzj;
    }

    @Override // com.google.android.gms.internal.measurement.f6
    protected final Object v(int i, Object obj, Object obj2) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return f6.u(zzk, "\u0001\u0006\u0000\u0001\u0001\u0006\u0006\u0000\u0000\u0000\u0001ဂ\u0000\u0002ဈ\u0001\u0003ဈ\u0002\u0004ဂ\u0003\u0005ခ\u0004\u0006က\u0005", new Object[]{"zza", "zze", "zzf", "zzg", "zzh", "zzi", "zzj"});
        }
        if (i2 == 3) {
            return new h2();
        }
        g1 g1Var = null;
        if (i2 == 4) {
            return new g2(g1Var);
        }
        if (i2 != 5) {
            return null;
        }
        return zzk;
    }

    public final boolean w() {
        return (this.zza & 1) != 0;
    }

    public final long x() {
        return this.zze;
    }

    public final String y() {
        return this.zzf;
    }

    public final boolean z() {
        return (this.zza & 4) != 0;
    }
}
