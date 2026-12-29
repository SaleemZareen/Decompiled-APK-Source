package com.google.android.gms.internal.p000firebaseauthapi;

/* JADX INFO: compiled from: com.google.firebase:firebase-auth@@20.0.1 */
/* JADX INFO: loaded from: classes.dex */
public final class y8 extends cn<y8, x8> implements u {
    private static final y8 zzf;
    private int zzb;
    private int zze;

    static {
        y8 y8Var = new y8();
        zzf = y8Var;
        cn.w(y8.class, y8Var);
    }

    private y8() {
    }

    public static x8 A() {
        return zzf.s();
    }

    public static y8 B() {
        return zzf;
    }

    @Override // com.google.android.gms.internal.p000firebaseauthapi.cn
    protected final Object o(int i, Object obj, Object obj2) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return cn.x(zzf, "\u0000\u0002\u0000\u0000\u0001\u0002\u0002\u0000\u0000\u0000\u0001\f\u0002\u000b", new Object[]{"zzb", "zze"});
        }
        if (i2 == 3) {
            return new y8();
        }
        w8 w8Var = null;
        if (i2 == 4) {
            return new x8(w8Var);
        }
        if (i2 != 5) {
            return null;
        }
        return zzf;
    }

    public final p8 y() {
        p8 p8VarA = p8.a(this.zzb);
        return p8VarA == null ? p8.UNRECOGNIZED : p8VarA;
    }

    public final int z() {
        return this.zze;
    }
}
