package com.google.android.gms.internal.measurement;

import me.zhanghai.android.materialprogressbar.BuildConfig;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement@@18.0.2 */
/* JADX INFO: loaded from: classes.dex */
public final class f1 extends f6<f1, e1> implements i7 {
    private static final f1 zzg;
    private int zza;
    private String zze = BuildConfig.FLAVOR;
    private String zzf = BuildConfig.FLAVOR;

    static {
        f1 f1Var = new f1();
        zzg = f1Var;
        f6.t(f1.class, f1Var);
    }

    private f1() {
    }

    @Override // com.google.android.gms.internal.measurement.f6
    protected final Object v(int i, Object obj, Object obj2) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return f6.u(zzg, "\u0001\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001ဈ\u0000\u0002ဈ\u0001", new Object[]{"zza", "zze", "zzf"});
        }
        if (i2 == 3) {
            return new f1();
        }
        z0 z0Var = null;
        if (i2 == 4) {
            return new e1(z0Var);
        }
        if (i2 != 5) {
            return null;
        }
        return zzg;
    }

    public final String w() {
        return this.zze;
    }

    public final String x() {
        return this.zzf;
    }
}
