package com.google.android.gms.internal.measurement;

import me.zhanghai.android.materialprogressbar.BuildConfig;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement@@18.0.2 */
/* JADX INFO: loaded from: classes.dex */
public final class t2 extends f6<t2, q2> implements i7 {
    private static final t2 zzk;
    private int zza;
    private int zze;
    private l6<t2> zzf = f6.o();
    private String zzg = BuildConfig.FLAVOR;
    private String zzh = BuildConfig.FLAVOR;
    private boolean zzi;
    private double zzj;

    static {
        t2 t2Var = new t2();
        zzk = t2Var;
        f6.t(t2.class, t2Var);
    }

    private t2() {
    }

    @Override // com.google.android.gms.internal.measurement.f6
    protected final Object v(int i, Object obj, Object obj2) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return f6.u(zzk, "\u0001\u0006\u0000\u0001\u0001\u0006\u0006\u0000\u0001\u0000\u0001ဌ\u0000\u0002\u001b\u0003ဈ\u0001\u0004ဈ\u0002\u0005ဇ\u0003\u0006က\u0004", new Object[]{"zza", "zze", s2.g(), "zzf", t2.class, "zzg", "zzh", "zzi", "zzj"});
        }
        if (i2 == 3) {
            return new t2();
        }
        i2 i2Var = null;
        if (i2 == 4) {
            return new q2(i2Var);
        }
        if (i2 != 5) {
            return null;
        }
        return zzk;
    }
}
