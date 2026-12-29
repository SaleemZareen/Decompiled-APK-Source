package com.google.android.gms.internal.measurement;

import me.zhanghai.android.materialprogressbar.BuildConfig;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement@@18.0.2 */
/* JADX INFO: loaded from: classes.dex */
public final class m2 extends f6<m2, l2> implements i7 {
    private static final m2 zzg;
    private int zza;
    private String zze = BuildConfig.FLAVOR;
    private l6<t2> zzf = f6.o();

    static {
        m2 m2Var = new m2();
        zzg = m2Var;
        f6.t(m2.class, m2Var);
    }

    private m2() {
    }

    @Override // com.google.android.gms.internal.measurement.f6
    protected final Object v(int i, Object obj, Object obj2) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return f6.u(zzg, "\u0001\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0001\u0000\u0001ဈ\u0000\u0002\u001b", new Object[]{"zza", "zze", "zzf", t2.class});
        }
        if (i2 == 3) {
            return new m2();
        }
        i2 i2Var = null;
        if (i2 == 4) {
            return new l2(i2Var);
        }
        if (i2 != 5) {
            return null;
        }
        return zzg;
    }
}
