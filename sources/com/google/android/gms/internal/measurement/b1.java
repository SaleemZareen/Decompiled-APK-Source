package com.google.android.gms.internal.measurement;

import me.zhanghai.android.materialprogressbar.BuildConfig;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement@@18.0.2 */
/* JADX INFO: loaded from: classes.dex */
public final class b1 extends f6<b1, a1> implements i7 {
    private static final b1 zzi;
    private int zza;
    private String zze = BuildConfig.FLAVOR;
    private boolean zzf;
    private boolean zzg;
    private int zzh;

    static {
        b1 b1Var = new b1();
        zzi = b1Var;
        f6.t(b1.class, b1Var);
    }

    private b1() {
    }

    static /* synthetic */ void C(b1 b1Var, String str) {
        str.getClass();
        b1Var.zza |= 1;
        b1Var.zze = str;
    }

    public final int A() {
        return this.zzh;
    }

    @Override // com.google.android.gms.internal.measurement.f6
    protected final Object v(int i, Object obj, Object obj2) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return f6.u(zzi, "\u0001\u0004\u0000\u0001\u0001\u0004\u0004\u0000\u0000\u0000\u0001ဈ\u0000\u0002ဇ\u0001\u0003ဇ\u0002\u0004င\u0003", new Object[]{"zza", "zze", "zzf", "zzg", "zzh"});
        }
        if (i2 == 3) {
            return new b1();
        }
        z0 z0Var = null;
        if (i2 == 4) {
            return new a1(z0Var);
        }
        if (i2 != 5) {
            return null;
        }
        return zzi;
    }

    public final String w() {
        return this.zze;
    }

    public final boolean x() {
        return this.zzf;
    }

    public final boolean y() {
        return this.zzg;
    }

    public final boolean z() {
        return (this.zza & 8) != 0;
    }
}
