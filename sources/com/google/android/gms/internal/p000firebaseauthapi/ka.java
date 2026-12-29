package com.google.android.gms.internal.p000firebaseauthapi;

import me.zhanghai.android.materialprogressbar.BuildConfig;

/* JADX INFO: compiled from: com.google.firebase:firebase-auth@@20.0.1 */
/* JADX INFO: loaded from: classes.dex */
@Deprecated
public final class ka extends cn<ka, ja> implements u {
    private static final ka zzf;
    private String zzb = BuildConfig.FLAVOR;
    private gn<j9> zze = cn.g();

    static {
        ka kaVar = new ka();
        zzf = kaVar;
        cn.w(ka.class, kaVar);
    }

    private ka() {
    }

    public static ka y() {
        return zzf;
    }

    @Override // com.google.android.gms.internal.p000firebaseauthapi.cn
    protected final Object o(int i, Object obj, Object obj2) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return cn.x(zzf, "\u0000\u0002\u0000\u0000\u0001\u0002\u0002\u0000\u0001\u0000\u0001Ȉ\u0002\u001b", new Object[]{"zzb", "zze", j9.class});
        }
        if (i2 == 3) {
            return new ka();
        }
        ia iaVar = null;
        if (i2 == 4) {
            return new ja(iaVar);
        }
        if (i2 != 5) {
            return null;
        }
        return zzf;
    }
}
