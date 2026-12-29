package com.google.android.gms.internal.measurement;

import me.zhanghai.android.materialprogressbar.BuildConfig;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement@@18.0.2 */
/* JADX INFO: loaded from: classes.dex */
public final class s0 extends f6<s0, o0> implements i7 {
    private static final s0 zzj;
    private int zza;
    private int zze;
    private boolean zzf;
    private String zzg = BuildConfig.FLAVOR;
    private String zzh = BuildConfig.FLAVOR;
    private String zzi = BuildConfig.FLAVOR;

    static {
        s0 s0Var = new s0();
        zzj = s0Var;
        f6.t(s0.class, s0Var);
    }

    private s0() {
    }

    public static s0 G() {
        return zzj;
    }

    public final boolean A() {
        return (this.zza & 4) != 0;
    }

    public final String B() {
        return this.zzg;
    }

    public final boolean C() {
        return (this.zza & 8) != 0;
    }

    public final String D() {
        return this.zzh;
    }

    public final boolean E() {
        return (this.zza & 16) != 0;
    }

    public final String F() {
        return this.zzi;
    }

    @Override // com.google.android.gms.internal.measurement.f6
    protected final Object v(int i, Object obj, Object obj2) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return f6.u(zzj, "\u0001\u0005\u0000\u0001\u0001\u0005\u0005\u0000\u0000\u0000\u0001ဌ\u0000\u0002ဇ\u0001\u0003ဈ\u0002\u0004ဈ\u0003\u0005ဈ\u0004", new Object[]{"zza", "zze", r0.g(), "zzf", "zzg", "zzh", "zzi"});
        }
        if (i2 == 3) {
            return new s0();
        }
        h0 h0Var = null;
        if (i2 == 4) {
            return new o0(h0Var);
        }
        if (i2 != 5) {
            return null;
        }
        return zzj;
    }

    public final boolean w() {
        return (this.zza & 1) != 0;
    }

    public final r0 x() {
        r0 r0VarA = r0.a(this.zze);
        return r0VarA == null ? r0.UNKNOWN_COMPARISON_TYPE : r0VarA;
    }

    public final boolean y() {
        return (this.zza & 2) != 0;
    }

    public final boolean z() {
        return this.zzf;
    }
}
