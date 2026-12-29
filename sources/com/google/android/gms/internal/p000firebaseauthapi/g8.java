package com.google.android.gms.internal.p000firebaseauthapi;

/* JADX INFO: compiled from: com.google.firebase:firebase-auth@@20.0.1 */
/* JADX INFO: loaded from: classes.dex */
public final class g8 extends cn<g8, f8> implements u {
    private static final g8 zzh;
    private int zzb;
    private a8 zze;
    private bm zzf;
    private bm zzg;

    static {
        g8 g8Var = new g8();
        zzh = g8Var;
        cn.w(g8.class, g8Var);
    }

    private g8() {
        bm bmVar = bm.g;
        this.zzf = bmVar;
        this.zzg = bmVar;
    }

    public static g8 C(bm bmVar, qm qmVar) throws zzzw {
        return (g8) cn.j(zzh, bmVar, qmVar);
    }

    public static f8 D() {
        return zzh.s();
    }

    public static g8 E() {
        return zzh;
    }

    static /* synthetic */ void H(g8 g8Var, a8 a8Var) {
        a8Var.getClass();
        g8Var.zze = a8Var;
    }

    static /* synthetic */ void J(g8 g8Var, bm bmVar) {
        bmVar.getClass();
        g8Var.zzf = bmVar;
    }

    static /* synthetic */ void K(g8 g8Var, bm bmVar) {
        bmVar.getClass();
        g8Var.zzg = bmVar;
    }

    public final bm A() {
        return this.zzf;
    }

    public final bm B() {
        return this.zzg;
    }

    @Override // com.google.android.gms.internal.p000firebaseauthapi.cn
    protected final Object o(int i, Object obj, Object obj2) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return cn.x(zzh, "\u0000\u0004\u0000\u0000\u0001\u0004\u0004\u0000\u0000\u0000\u0001\u000b\u0002\t\u0003\n\u0004\n", new Object[]{"zzb", "zze", "zzf", "zzg"});
        }
        if (i2 == 3) {
            return new g8();
        }
        e8 e8Var = null;
        if (i2 == 4) {
            return new f8(e8Var);
        }
        if (i2 != 5) {
            return null;
        }
        return zzh;
    }

    public final int y() {
        return this.zzb;
    }

    public final a8 z() {
        a8 a8Var = this.zze;
        return a8Var == null ? a8.C() : a8Var;
    }
}
