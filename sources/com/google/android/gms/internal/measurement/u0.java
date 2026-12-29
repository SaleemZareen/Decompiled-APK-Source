package com.google.android.gms.internal.measurement;

import me.zhanghai.android.materialprogressbar.BuildConfig;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement@@18.0.2 */
/* JADX INFO: loaded from: classes.dex */
public final class u0 extends f6<u0, t0> implements i7 {
    private static final u0 zzk;
    private int zza;
    private int zze;
    private String zzf = BuildConfig.FLAVOR;
    private n0 zzg;
    private boolean zzh;
    private boolean zzi;
    private boolean zzj;

    static {
        u0 u0Var = new u0();
        zzk = u0Var;
        f6.t(u0.class, u0Var);
    }

    private u0() {
    }

    public static t0 E() {
        return zzk.q();
    }

    static /* synthetic */ void G(u0 u0Var, String str) {
        u0Var.zza |= 2;
        u0Var.zzf = str;
    }

    public final boolean A() {
        return this.zzh;
    }

    public final boolean B() {
        return this.zzi;
    }

    public final boolean C() {
        return (this.zza & 32) != 0;
    }

    public final boolean D() {
        return this.zzj;
    }

    @Override // com.google.android.gms.internal.measurement.f6
    protected final Object v(int i, Object obj, Object obj2) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return f6.u(zzk, "\u0001\u0006\u0000\u0001\u0001\u0006\u0006\u0000\u0000\u0000\u0001င\u0000\u0002ဈ\u0001\u0003ဉ\u0002\u0004ဇ\u0003\u0005ဇ\u0004\u0006ဇ\u0005", new Object[]{"zza", "zze", "zzf", "zzg", "zzh", "zzi", "zzj"});
        }
        if (i2 == 3) {
            return new u0();
        }
        h0 h0Var = null;
        if (i2 == 4) {
            return new t0(h0Var);
        }
        if (i2 != 5) {
            return null;
        }
        return zzk;
    }

    public final boolean w() {
        return (this.zza & 1) != 0;
    }

    public final int x() {
        return this.zze;
    }

    public final String y() {
        return this.zzf;
    }

    public final n0 z() {
        n0 n0Var = this.zzg;
        return n0Var == null ? n0.E() : n0Var;
    }
}
