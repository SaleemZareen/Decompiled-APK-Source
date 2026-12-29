package com.google.android.gms.internal.p000firebaseauthapi;

/* JADX INFO: compiled from: com.google.firebase:firebase-auth@@20.0.1 */
/* JADX INFO: loaded from: classes.dex */
public final class v5 extends cn<v5, u5> implements u {
    private static final v5 zzf;
    private int zzb;
    private y5 zze;

    static {
        v5 v5Var = new v5();
        zzf = v5Var;
        cn.w(v5.class, v5Var);
    }

    private v5() {
    }

    public static v5 A(bm bmVar, qm qmVar) throws zzzw {
        return (v5) cn.j(zzf, bmVar, qmVar);
    }

    @Override // com.google.android.gms.internal.p000firebaseauthapi.cn
    protected final Object o(int i, Object obj, Object obj2) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return cn.x(zzf, "\u0000\u0002\u0000\u0000\u0001\u0002\u0002\u0000\u0000\u0000\u0001\u000b\u0002\t", new Object[]{"zzb", "zze"});
        }
        if (i2 == 3) {
            return new v5();
        }
        t5 t5Var = null;
        if (i2 == 4) {
            return new u5(t5Var);
        }
        if (i2 != 5) {
            return null;
        }
        return zzf;
    }

    public final int y() {
        return this.zzb;
    }

    public final y5 z() {
        y5 y5Var = this.zze;
        return y5Var == null ? y5.z() : y5Var;
    }
}
