package com.google.android.gms.internal.p000firebaseauthapi;

import me.zhanghai.android.materialprogressbar.BuildConfig;

/* JADX INFO: compiled from: com.google.firebase:firebase-auth@@20.0.1 */
/* JADX INFO: loaded from: classes.dex */
public final class aa extends cn<aa, z9> implements u {
    private static final aa zze;
    private String zzb = BuildConfig.FLAVOR;

    static {
        aa aaVar = new aa();
        zze = aaVar;
        cn.w(aa.class, aaVar);
    }

    private aa() {
    }

    public static aa A() {
        return zze;
    }

    public static aa z(bm bmVar, qm qmVar) throws zzzw {
        return (aa) cn.j(zze, bmVar, qmVar);
    }

    @Override // com.google.android.gms.internal.p000firebaseauthapi.cn
    protected final Object o(int i, Object obj, Object obj2) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return cn.x(zze, "\u0000\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0000\u0000\u0001Ȉ", new Object[]{"zzb"});
        }
        if (i2 == 3) {
            return new aa();
        }
        y9 y9Var = null;
        if (i2 == 4) {
            return new z9(y9Var);
        }
        if (i2 != 5) {
            return null;
        }
        return zze;
    }

    public final String y() {
        return this.zzb;
    }
}
