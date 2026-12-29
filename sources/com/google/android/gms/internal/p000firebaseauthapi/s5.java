package com.google.android.gms.internal.p000firebaseauthapi;

/* JADX INFO: compiled from: com.google.firebase:firebase-auth@@20.0.1 */
/* JADX INFO: loaded from: classes.dex */
public final class s5 extends cn<s5, r5> implements u {
    private static final s5 zzg;
    private int zzb;
    private bm zze = bm.g;
    private y5 zzf;

    static {
        s5 s5Var = new s5();
        zzg = s5Var;
        cn.w(s5.class, s5Var);
    }

    private s5() {
    }

    public static s5 B(bm bmVar, qm qmVar) throws zzzw {
        return (s5) cn.j(zzg, bmVar, qmVar);
    }

    public static r5 C() {
        return zzg.s();
    }

    static /* synthetic */ void F(s5 s5Var, bm bmVar) {
        bmVar.getClass();
        s5Var.zze = bmVar;
    }

    static /* synthetic */ void G(s5 s5Var, y5 y5Var) {
        y5Var.getClass();
        s5Var.zzf = y5Var;
    }

    public final y5 A() {
        y5 y5Var = this.zzf;
        return y5Var == null ? y5.z() : y5Var;
    }

    @Override // com.google.android.gms.internal.p000firebaseauthapi.cn
    protected final Object o(int i, Object obj, Object obj2) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return cn.x(zzg, "\u0000\u0003\u0000\u0000\u0001\u0003\u0003\u0000\u0000\u0000\u0001\u000b\u0002\n\u0003\t", new Object[]{"zzb", "zze", "zzf"});
        }
        if (i2 == 3) {
            return new s5();
        }
        q5 q5Var = null;
        if (i2 == 4) {
            return new r5(q5Var);
        }
        if (i2 != 5) {
            return null;
        }
        return zzg;
    }

    public final int y() {
        return this.zzb;
    }

    public final bm z() {
        return this.zze;
    }
}
