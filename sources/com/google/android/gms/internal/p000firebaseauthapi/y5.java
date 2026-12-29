package com.google.android.gms.internal.p000firebaseauthapi;

/* JADX INFO: compiled from: com.google.firebase:firebase-auth@@20.0.1 */
/* JADX INFO: loaded from: classes.dex */
public final class y5 extends cn<y5, x5> implements u {
    private static final y5 zze;
    private int zzb;

    static {
        y5 y5Var = new y5();
        zze = y5Var;
        cn.w(y5.class, y5Var);
    }

    private y5() {
    }

    public static y5 z() {
        return zze;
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
            return new y5();
        }
        w5 w5Var = null;
        if (i2 == 4) {
            return new x5(w5Var);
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
