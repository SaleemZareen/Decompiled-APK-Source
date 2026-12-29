package com.google.android.gms.internal.p000firebaseauthapi;

/* JADX INFO: compiled from: com.google.firebase:firebase-auth@@20.0.1 */
/* JADX INFO: loaded from: classes.dex */
public final class u7 extends cn<u7, t7> implements u {
    private static final u7 zze;
    private g9 zzb;

    static {
        u7 u7Var = new u7();
        zze = u7Var;
        cn.w(u7.class, u7Var);
    }

    private u7() {
    }

    public static u7 A() {
        return zze;
    }

    static /* synthetic */ void C(u7 u7Var, g9 g9Var) {
        g9Var.getClass();
        u7Var.zzb = g9Var;
    }

    public static t7 z() {
        return zze.s();
    }

    @Override // com.google.android.gms.internal.p000firebaseauthapi.cn
    protected final Object o(int i, Object obj, Object obj2) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return cn.x(zze, "\u0000\u0001\u0000\u0000\u0002\u0002\u0001\u0000\u0000\u0000\u0002\t", new Object[]{"zzb"});
        }
        if (i2 == 3) {
            return new u7();
        }
        s7 s7Var = null;
        if (i2 == 4) {
            return new t7(s7Var);
        }
        if (i2 != 5) {
            return null;
        }
        return zze;
    }

    public final g9 y() {
        g9 g9Var = this.zzb;
        return g9Var == null ? g9.C() : g9Var;
    }
}
