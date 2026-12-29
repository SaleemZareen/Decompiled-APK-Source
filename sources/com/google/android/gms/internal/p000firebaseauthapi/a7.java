package com.google.android.gms.internal.p000firebaseauthapi;

/* JADX INFO: compiled from: com.google.firebase:firebase-auth@@20.0.1 */
/* JADX INFO: loaded from: classes.dex */
public final class a7 extends cn<a7, z6> implements u {
    private static final a7 zzf;
    private int zzb;
    private bm zze = bm.g;

    static {
        a7 a7Var = new a7();
        zzf = a7Var;
        cn.w(a7.class, a7Var);
    }

    private a7() {
    }

    public static a7 A(bm bmVar, qm qmVar) throws zzzw {
        return (a7) cn.j(zzf, bmVar, qmVar);
    }

    public static z6 B() {
        return zzf.s();
    }

    static /* synthetic */ void E(a7 a7Var, bm bmVar) {
        bmVar.getClass();
        a7Var.zze = bmVar;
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
            return new a7();
        }
        y6 y6Var = null;
        if (i2 == 4) {
            return new z6(y6Var);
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
