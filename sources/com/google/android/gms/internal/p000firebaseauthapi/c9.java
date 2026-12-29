package com.google.android.gms.internal.p000firebaseauthapi;

import me.zhanghai.android.materialprogressbar.BuildConfig;

/* JADX INFO: compiled from: com.google.firebase:firebase-auth@@20.0.1 */
/* JADX INFO: loaded from: classes.dex */
public final class c9 extends cn<c9, a9> implements u {
    private static final c9 zzg;
    private String zzb = BuildConfig.FLAVOR;
    private bm zze = bm.g;
    private int zzf;

    static {
        c9 c9Var = new c9();
        zzg = c9Var;
        cn.w(c9.class, c9Var);
    }

    private c9() {
    }

    public static a9 B() {
        return zzg.s();
    }

    public static c9 C() {
        return zzg;
    }

    static /* synthetic */ void E(c9 c9Var, String str) {
        str.getClass();
        c9Var.zzb = str;
    }

    static /* synthetic */ void F(c9 c9Var, bm bmVar) {
        bmVar.getClass();
        c9Var.zze = bmVar;
    }

    public final b9 A() {
        b9 b9VarA = b9.a(this.zzf);
        return b9VarA == null ? b9.UNRECOGNIZED : b9VarA;
    }

    @Override // com.google.android.gms.internal.p000firebaseauthapi.cn
    protected final Object o(int i, Object obj, Object obj2) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return cn.x(zzg, "\u0000\u0003\u0000\u0000\u0001\u0003\u0003\u0000\u0000\u0000\u0001Ȉ\u0002\n\u0003\f", new Object[]{"zzb", "zze", "zzf"});
        }
        if (i2 == 3) {
            return new c9();
        }
        z8 z8Var = null;
        if (i2 == 4) {
            return new a9(z8Var);
        }
        if (i2 != 5) {
            return null;
        }
        return zzg;
    }

    public final String y() {
        return this.zzb;
    }

    public final bm z() {
        return this.zze;
    }
}
