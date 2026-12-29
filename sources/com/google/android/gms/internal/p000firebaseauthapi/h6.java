package com.google.android.gms.internal.p000firebaseauthapi;

/* JADX INFO: compiled from: com.google.firebase:firebase-auth@@20.0.1 */
/* JADX INFO: loaded from: classes.dex */
public final class h6 extends cn<h6, g6> implements u {
    private static final h6 zzg;
    private int zzb;
    private n6 zze;
    private bm zzf = bm.g;

    static {
        h6 h6Var = new h6();
        zzg = h6Var;
        cn.w(h6.class, h6Var);
    }

    private h6() {
    }

    public static h6 B(bm bmVar, qm qmVar) throws zzzw {
        return (h6) cn.j(zzg, bmVar, qmVar);
    }

    public static g6 C() {
        return zzg.s();
    }

    public static h6 D() {
        return zzg;
    }

    static /* synthetic */ void G(h6 h6Var, n6 n6Var) {
        n6Var.getClass();
        h6Var.zze = n6Var;
    }

    static /* synthetic */ void H(h6 h6Var, bm bmVar) {
        bmVar.getClass();
        h6Var.zzf = bmVar;
    }

    public final bm A() {
        return this.zzf;
    }

    @Override // com.google.android.gms.internal.p000firebaseauthapi.cn
    protected final Object o(int i, Object obj, Object obj2) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return cn.x(zzg, "\u0000\u0003\u0000\u0000\u0001\u0003\u0003\u0000\u0000\u0000\u0001\u000b\u0002\t\u0003\n", new Object[]{"zzb", "zze", "zzf"});
        }
        if (i2 == 3) {
            return new h6();
        }
        f6 f6Var = null;
        if (i2 == 4) {
            return new g6(f6Var);
        }
        if (i2 != 5) {
            return null;
        }
        return zzg;
    }

    public final int y() {
        return this.zzb;
    }

    public final n6 z() {
        n6 n6Var = this.zze;
        return n6Var == null ? n6.A() : n6Var;
    }
}
