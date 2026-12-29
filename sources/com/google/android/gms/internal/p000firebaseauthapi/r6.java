package com.google.android.gms.internal.p000firebaseauthapi;

/* JADX INFO: compiled from: com.google.firebase:firebase-auth@@20.0.1 */
/* JADX INFO: loaded from: classes.dex */
public final class r6 extends cn<r6, q6> implements u {
    private static final r6 zzg;
    private int zzb;
    private x6 zze;
    private bm zzf = bm.g;

    static {
        r6 r6Var = new r6();
        zzg = r6Var;
        cn.w(r6.class, r6Var);
    }

    private r6() {
    }

    public static r6 B(bm bmVar, qm qmVar) throws zzzw {
        return (r6) cn.j(zzg, bmVar, qmVar);
    }

    public static q6 C() {
        return zzg.s();
    }

    static /* synthetic */ void F(r6 r6Var, x6 x6Var) {
        x6Var.getClass();
        r6Var.zze = x6Var;
    }

    static /* synthetic */ void G(r6 r6Var, bm bmVar) {
        bmVar.getClass();
        r6Var.zzf = bmVar;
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
            return new r6();
        }
        o6 o6Var = null;
        if (i2 == 4) {
            return new q6(o6Var);
        }
        if (i2 != 5) {
            return null;
        }
        return zzg;
    }

    public final int y() {
        return this.zzb;
    }

    public final x6 z() {
        x6 x6Var = this.zze;
        return x6Var == null ? x6.A() : x6Var;
    }
}
