package com.google.android.gms.internal.p000firebaseauthapi;

/* JADX INFO: compiled from: com.google.firebase:firebase-auth@@20.0.1 */
/* JADX INFO: loaded from: classes.dex */
public final class n6 extends cn<n6, m6> implements u {
    private static final n6 zze;
    private int zzb;

    static {
        n6 n6Var = new n6();
        zze = n6Var;
        cn.w(n6.class, n6Var);
    }

    private n6() {
    }

    public static n6 A() {
        return zze;
    }

    public static m6 z() {
        return zze.s();
    }

    @Override // com.google.android.gms.internal.p000firebaseauthapi.cn
    protected final Object o(int i, Object obj, Object obj2) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return cn.x(zze, "\u0000\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0000\u0000\u0001\u000b", new Object[]{"zzb"});
        }
        if (i2 == 3) {
            return new n6();
        }
        l6 l6Var = null;
        if (i2 == 4) {
            return new m6(l6Var);
        }
        if (i2 != 5) {
            return null;
        }
        return zze;
    }

    public final int y() {
        return this.zzb;
    }
}
