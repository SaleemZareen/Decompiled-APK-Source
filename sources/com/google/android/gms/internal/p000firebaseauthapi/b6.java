package com.google.android.gms.internal.p000firebaseauthapi;

/* JADX INFO: compiled from: com.google.firebase:firebase-auth@@20.0.1 */
/* JADX INFO: loaded from: classes.dex */
public final class b6 extends cn<b6, a6> implements u {
    private static final b6 zzg;
    private int zzb;
    private h6 zze;
    private s8 zzf;

    static {
        b6 b6Var = new b6();
        zzg = b6Var;
        cn.w(b6.class, b6Var);
    }

    private b6() {
    }

    public static b6 B(bm bmVar, qm qmVar) throws zzzw {
        return (b6) cn.j(zzg, bmVar, qmVar);
    }

    public static a6 C() {
        return zzg.s();
    }

    static /* synthetic */ void F(b6 b6Var, h6 h6Var) {
        h6Var.getClass();
        b6Var.zze = h6Var;
    }

    static /* synthetic */ void G(b6 b6Var, s8 s8Var) {
        s8Var.getClass();
        b6Var.zzf = s8Var;
    }

    public final s8 A() {
        s8 s8Var = this.zzf;
        return s8Var == null ? s8.D() : s8Var;
    }

    @Override // com.google.android.gms.internal.p000firebaseauthapi.cn
    protected final Object o(int i, Object obj, Object obj2) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return cn.x(zzg, "\u0000\u0003\u0000\u0000\u0001\u0003\u0003\u0000\u0000\u0000\u0001\u000b\u0002\t\u0003\t", new Object[]{"zzb", "zze", "zzf"});
        }
        if (i2 == 3) {
            return new b6();
        }
        z5 z5Var = null;
        if (i2 == 4) {
            return new a6(z5Var);
        }
        if (i2 != 5) {
            return null;
        }
        return zzg;
    }

    public final int y() {
        return this.zzb;
    }

    public final h6 z() {
        h6 h6Var = this.zze;
        return h6Var == null ? h6.D() : h6Var;
    }
}
