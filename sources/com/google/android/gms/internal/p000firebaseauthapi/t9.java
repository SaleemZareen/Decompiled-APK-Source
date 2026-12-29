package com.google.android.gms.internal.p000firebaseauthapi;

import me.zhanghai.android.materialprogressbar.BuildConfig;

/* JADX INFO: compiled from: com.google.firebase:firebase-auth@@20.0.1 */
/* JADX INFO: loaded from: classes.dex */
public final class t9 extends cn<t9, s9> implements u {
    private static final t9 zzh;
    private String zzb = BuildConfig.FLAVOR;
    private int zze;
    private int zzf;
    private int zzg;

    static {
        t9 t9Var = new t9();
        zzh = t9Var;
        cn.w(t9.class, t9Var);
    }

    private t9() {
    }

    static /* synthetic */ void B(t9 t9Var, String str) {
        str.getClass();
        t9Var.zzb = str;
    }

    public static s9 z() {
        return zzh.s();
    }

    @Override // com.google.android.gms.internal.p000firebaseauthapi.cn
    protected final Object o(int i, Object obj, Object obj2) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return cn.x(zzh, "\u0000\u0004\u0000\u0000\u0001\u0004\u0004\u0000\u0000\u0000\u0001Ȉ\u0002\f\u0003\u000b\u0004\f", new Object[]{"zzb", "zze", "zzf", "zzg"});
        }
        if (i2 == 3) {
            return new t9();
        }
        q9 q9Var = null;
        if (i2 == 4) {
            return new s9(q9Var);
        }
        if (i2 != 5) {
            return null;
        }
        return zzh;
    }

    public final int y() {
        return this.zzf;
    }
}
