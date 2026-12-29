package com.google.android.gms.internal.p000firebaseauthapi;

import me.zhanghai.android.materialprogressbar.BuildConfig;

/* JADX INFO: compiled from: com.google.firebase:firebase-auth@@20.0.1 */
/* JADX INFO: loaded from: classes.dex */
@Deprecated
public final class j9 extends cn<j9, i9> implements u {
    private static final j9 zzi;
    private int zzf;
    private boolean zzg;
    private String zzb = BuildConfig.FLAVOR;
    private String zze = BuildConfig.FLAVOR;
    private String zzh = BuildConfig.FLAVOR;

    static {
        j9 j9Var = new j9();
        zzi = j9Var;
        cn.w(j9.class, j9Var);
    }

    private j9() {
    }

    @Override // com.google.android.gms.internal.p000firebaseauthapi.cn
    protected final Object o(int i, Object obj, Object obj2) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return cn.x(zzi, "\u0000\u0005\u0000\u0000\u0001\u0005\u0005\u0000\u0000\u0000\u0001Ȉ\u0002Ȉ\u0003\u000b\u0004\u0007\u0005Ȉ", new Object[]{"zzb", "zze", "zzf", "zzg", "zzh"});
        }
        if (i2 == 3) {
            return new j9();
        }
        h9 h9Var = null;
        if (i2 == 4) {
            return new i9(h9Var);
        }
        if (i2 != 5) {
            return null;
        }
        return zzi;
    }
}
