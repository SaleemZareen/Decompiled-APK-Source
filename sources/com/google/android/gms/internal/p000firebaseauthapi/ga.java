package com.google.android.gms.internal.p000firebaseauthapi;

import me.zhanghai.android.materialprogressbar.BuildConfig;

/* JADX INFO: compiled from: com.google.firebase:firebase-auth@@20.0.1 */
/* JADX INFO: loaded from: classes.dex */
public final class ga extends cn<ga, fa> implements u {
    private static final ga zzf;
    private String zzb = BuildConfig.FLAVOR;
    private g9 zze;

    static {
        ga gaVar = new ga();
        zzf = gaVar;
        cn.w(ga.class, gaVar);
    }

    private ga() {
    }

    public static ga A(bm bmVar, qm qmVar) throws zzzw {
        return (ga) cn.j(zzf, bmVar, qmVar);
    }

    public static ga B() {
        return zzf;
    }

    @Override // com.google.android.gms.internal.p000firebaseauthapi.cn
    protected final Object o(int i, Object obj, Object obj2) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return cn.x(zzf, "\u0000\u0002\u0000\u0000\u0001\u0002\u0002\u0000\u0000\u0000\u0001Ȉ\u0002\t", new Object[]{"zzb", "zze"});
        }
        if (i2 == 3) {
            return new ga();
        }
        ea eaVar = null;
        if (i2 == 4) {
            return new fa(eaVar);
        }
        if (i2 != 5) {
            return null;
        }
        return zzf;
    }

    public final String y() {
        return this.zzb;
    }

    public final g9 z() {
        g9 g9Var = this.zze;
        return g9Var == null ? g9.C() : g9Var;
    }
}
