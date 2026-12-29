package com.google.android.gms.internal.p000firebaseauthapi;

/* JADX INFO: compiled from: com.google.firebase:firebase-auth@@20.0.1 */
/* JADX INFO: loaded from: classes.dex */
public final class x6 extends cn<x6, w6> implements u {
    private static final x6 zze;
    private int zzb;

    static {
        x6 x6Var = new x6();
        zze = x6Var;
        cn.w(x6.class, x6Var);
    }

    private x6() {
    }

    public static x6 A() {
        return zze;
    }

    public static w6 z() {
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
            return new x6();
        }
        v6 v6Var = null;
        if (i2 == 4) {
            return new w6(v6Var);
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
