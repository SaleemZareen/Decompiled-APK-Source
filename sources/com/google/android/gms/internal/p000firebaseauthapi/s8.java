package com.google.android.gms.internal.p000firebaseauthapi;

/* JADX INFO: compiled from: com.google.firebase:firebase-auth@@20.0.1 */
/* JADX INFO: loaded from: classes.dex */
public final class s8 extends cn<s8, r8> implements u {
    private static final s8 zzg;
    private int zzb;
    private y8 zze;
    private bm zzf = bm.g;

    static {
        s8 s8Var = new s8();
        zzg = s8Var;
        cn.w(s8.class, s8Var);
    }

    private s8() {
    }

    public static s8 B(bm bmVar, qm qmVar) throws zzzw {
        return (s8) cn.j(zzg, bmVar, qmVar);
    }

    public static r8 C() {
        return zzg.s();
    }

    public static s8 D() {
        return zzg;
    }

    static /* synthetic */ void G(s8 s8Var, y8 y8Var) {
        y8Var.getClass();
        s8Var.zze = y8Var;
    }

    static /* synthetic */ void H(s8 s8Var, bm bmVar) {
        bmVar.getClass();
        s8Var.zzf = bmVar;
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
            return new s8();
        }
        q8 q8Var = null;
        if (i2 == 4) {
            return new r8(q8Var);
        }
        if (i2 != 5) {
            return null;
        }
        return zzg;
    }

    public final int y() {
        return this.zzb;
    }

    public final y8 z() {
        y8 y8Var = this.zze;
        return y8Var == null ? y8.B() : y8Var;
    }
}
