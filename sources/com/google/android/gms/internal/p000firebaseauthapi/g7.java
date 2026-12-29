package com.google.android.gms.internal.p000firebaseauthapi;

/* JADX INFO: compiled from: com.google.firebase:firebase-auth@@20.0.1 */
/* JADX INFO: loaded from: classes.dex */
public final class g7 extends cn<g7, f7> implements u {
    private static final g7 zzf;
    private int zzb;
    private bm zze = bm.g;

    static {
        g7 g7Var = new g7();
        zzf = g7Var;
        cn.w(g7.class, g7Var);
    }

    private g7() {
    }

    public static g7 A(bm bmVar, qm qmVar) throws zzzw {
        return (g7) cn.j(zzf, bmVar, qmVar);
    }

    public static f7 B() {
        return zzf.s();
    }

    static /* synthetic */ void E(g7 g7Var, bm bmVar) {
        bmVar.getClass();
        g7Var.zze = bmVar;
    }

    @Override // com.google.android.gms.internal.p000firebaseauthapi.cn
    protected final Object o(int i, Object obj, Object obj2) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return cn.x(zzf, "\u0000\u0002\u0000\u0000\u0001\u0003\u0002\u0000\u0000\u0000\u0001\u000b\u0003\n", new Object[]{"zzb", "zze"});
        }
        if (i2 == 3) {
            return new g7();
        }
        e7 e7Var = null;
        if (i2 == 4) {
            return new f7(e7Var);
        }
        if (i2 != 5) {
            return null;
        }
        return zzf;
    }

    public final int y() {
        return this.zzb;
    }

    public final bm z() {
        return this.zze;
    }
}
