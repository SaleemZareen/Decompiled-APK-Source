package com.google.android.gms.internal.p000firebaseauthapi;

import me.zhanghai.android.materialprogressbar.BuildConfig;

/* JADX INFO: compiled from: com.google.firebase:firebase-auth@@20.0.1 */
/* JADX INFO: loaded from: classes.dex */
public final class g9 extends cn<g9, f9> implements u {
    private static final g9 zzg;
    private String zzb = BuildConfig.FLAVOR;
    private bm zze = bm.g;
    private int zzf;

    static {
        g9 g9Var = new g9();
        zzg = g9Var;
        cn.w(g9.class, g9Var);
    }

    private g9() {
    }

    public static f9 B() {
        return zzg.s();
    }

    public static g9 C() {
        return zzg;
    }

    static /* synthetic */ void E(g9 g9Var, String str) {
        str.getClass();
        g9Var.zzb = str;
    }

    static /* synthetic */ void F(g9 g9Var, bm bmVar) {
        bmVar.getClass();
        g9Var.zze = bmVar;
    }

    public final ha A() {
        ha haVarA = ha.a(this.zzf);
        return haVarA == null ? ha.UNRECOGNIZED : haVarA;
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
            return new g9();
        }
        e9 e9Var = null;
        if (i2 == 4) {
            return new f9(e9Var);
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
