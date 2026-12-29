package com.google.android.gms.internal.p000firebaseauthapi;

/* JADX INFO: compiled from: com.google.firebase:firebase-auth@@20.0.1 */
/* JADX INFO: loaded from: classes.dex */
public final class d8 extends cn<d8, c8> implements u {
    private static final d8 zzg;
    private int zzb;
    private g8 zze;
    private bm zzf = bm.g;

    static {
        d8 d8Var = new d8();
        zzg = d8Var;
        cn.w(d8.class, d8Var);
    }

    private d8() {
    }

    public static d8 B(bm bmVar, qm qmVar) throws zzzw {
        return (d8) cn.j(zzg, bmVar, qmVar);
    }

    public static c8 C() {
        return zzg.s();
    }

    static /* synthetic */ void F(d8 d8Var, g8 g8Var) {
        g8Var.getClass();
        d8Var.zze = g8Var;
    }

    static /* synthetic */ void G(d8 d8Var, bm bmVar) {
        bmVar.getClass();
        d8Var.zzf = bmVar;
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
            return new d8();
        }
        b8 b8Var = null;
        if (i2 == 4) {
            return new c8(b8Var);
        }
        if (i2 != 5) {
            return null;
        }
        return zzg;
    }

    public final int y() {
        return this.zzb;
    }

    public final g8 z() {
        g8 g8Var = this.zze;
        return g8Var == null ? g8.E() : g8Var;
    }
}
