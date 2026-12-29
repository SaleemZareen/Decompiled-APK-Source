package com.google.android.gms.internal.p000firebaseauthapi;

/* JADX INFO: compiled from: com.google.firebase:firebase-auth@@20.0.1 */
/* JADX INFO: loaded from: classes.dex */
public final class j7 extends cn<j7, i7> implements u {
    private static final j7 zzf;
    private int zzb;
    private int zze;

    static {
        j7 j7Var = new j7();
        zzf = j7Var;
        cn.w(j7.class, j7Var);
    }

    private j7() {
    }

    public static j7 z(bm bmVar, qm qmVar) throws zzzw {
        return (j7) cn.j(zzf, bmVar, qmVar);
    }

    @Override // com.google.android.gms.internal.p000firebaseauthapi.cn
    protected final Object o(int i, Object obj, Object obj2) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return cn.x(zzf, "\u0000\u0002\u0000\u0000\u0001\u0002\u0002\u0000\u0000\u0000\u0001\u000b\u0002\u000b", new Object[]{"zze", "zzb"});
        }
        if (i2 == 3) {
            return new j7();
        }
        h7 h7Var = null;
        if (i2 == 4) {
            return new i7(h7Var);
        }
        if (i2 != 5) {
            return null;
        }
        return zzf;
    }

    public final int y() {
        return this.zzb;
    }
}
