package com.google.android.gms.internal.p000firebaseauthapi;

/* JADX INFO: compiled from: com.google.firebase:firebase-auth@@20.0.1 */
/* JADX INFO: loaded from: classes.dex */
public final class u6 extends cn<u6, t6> implements u {
    private static final u6 zzf;
    private x6 zzb;
    private int zze;

    static {
        u6 u6Var = new u6();
        zzf = u6Var;
        cn.w(u6.class, u6Var);
    }

    private u6() {
    }

    public static u6 A(bm bmVar, qm qmVar) throws zzzw {
        return (u6) cn.j(zzf, bmVar, qmVar);
    }

    public static t6 B() {
        return zzf.s();
    }

    static /* synthetic */ void D(u6 u6Var, x6 x6Var) {
        x6Var.getClass();
        u6Var.zzb = x6Var;
    }

    @Override // com.google.android.gms.internal.p000firebaseauthapi.cn
    protected final Object o(int i, Object obj, Object obj2) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return cn.x(zzf, "\u0000\u0002\u0000\u0000\u0001\u0002\u0002\u0000\u0000\u0000\u0001\t\u0002\u000b", new Object[]{"zzb", "zze"});
        }
        if (i2 == 3) {
            return new u6();
        }
        s6 s6Var = null;
        if (i2 == 4) {
            return new t6(s6Var);
        }
        if (i2 != 5) {
            return null;
        }
        return zzf;
    }

    public final x6 y() {
        x6 x6Var = this.zzb;
        return x6Var == null ? x6.A() : x6Var;
    }

    public final int z() {
        return this.zze;
    }
}
