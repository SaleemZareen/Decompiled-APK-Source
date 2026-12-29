package com.google.android.gms.internal.measurement;

import me.zhanghai.android.materialprogressbar.BuildConfig;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement@@18.0.2 */
/* JADX INFO: loaded from: classes.dex */
public final class r1 extends f6<r1, q1> implements i7 {
    private static final r1 zzg;
    private int zza;
    private String zze = BuildConfig.FLAVOR;
    private long zzf;

    static {
        r1 r1Var = new r1();
        zzg = r1Var;
        f6.t(r1.class, r1Var);
    }

    private r1() {
    }

    @Override // com.google.android.gms.internal.measurement.f6
    protected final Object v(int i, Object obj, Object obj2) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return f6.u(zzg, "\u0001\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001ဈ\u0000\u0002ဂ\u0001", new Object[]{"zza", "zze", "zzf"});
        }
        if (i2 == 3) {
            return new r1();
        }
        g1 g1Var = null;
        if (i2 == 4) {
            return new q1(g1Var);
        }
        if (i2 != 5) {
            return null;
        }
        return zzg;
    }
}
