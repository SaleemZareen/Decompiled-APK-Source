package com.google.android.gms.internal.measurement;

import me.zhanghai.android.materialprogressbar.BuildConfig;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement@@18.0.2 */
/* JADX INFO: loaded from: classes.dex */
public final class n0 extends f6<n0, m0> implements i7 {
    private static final n0 zzi;
    private int zza;
    private y0 zze;
    private s0 zzf;
    private boolean zzg;
    private String zzh = BuildConfig.FLAVOR;

    static {
        n0 n0Var = new n0();
        zzi = n0Var;
        f6.t(n0.class, n0Var);
    }

    private n0() {
    }

    public static n0 E() {
        return zzi;
    }

    static /* synthetic */ void G(n0 n0Var, String str) {
        n0Var.zza |= 8;
        n0Var.zzh = str;
    }

    public final boolean A() {
        return (this.zza & 4) != 0;
    }

    public final boolean B() {
        return this.zzg;
    }

    public final boolean C() {
        return (this.zza & 8) != 0;
    }

    public final String D() {
        return this.zzh;
    }

    @Override // com.google.android.gms.internal.measurement.f6
    protected final Object v(int i, Object obj, Object obj2) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return f6.u(zzi, "\u0001\u0004\u0000\u0001\u0001\u0004\u0004\u0000\u0000\u0000\u0001ဉ\u0000\u0002ဉ\u0001\u0003ဇ\u0002\u0004ဈ\u0003", new Object[]{"zza", "zze", "zzf", "zzg", "zzh"});
        }
        if (i2 == 3) {
            return new n0();
        }
        h0 h0Var = null;
        if (i2 == 4) {
            return new m0(h0Var);
        }
        if (i2 != 5) {
            return null;
        }
        return zzi;
    }

    public final boolean w() {
        return (this.zza & 1) != 0;
    }

    public final y0 x() {
        y0 y0Var = this.zze;
        return y0Var == null ? y0.E() : y0Var;
    }

    public final boolean y() {
        return (this.zza & 2) != 0;
    }

    public final s0 z() {
        s0 s0Var = this.zzf;
        return s0Var == null ? s0.G() : s0Var;
    }
}
