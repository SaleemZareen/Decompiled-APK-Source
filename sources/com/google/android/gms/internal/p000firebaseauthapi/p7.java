package com.google.android.gms.internal.p000firebaseauthapi;

/* JADX INFO: compiled from: com.google.firebase:firebase-auth@@20.0.1 */
/* JADX INFO: loaded from: classes.dex */
public final class p7 extends cn<p7, o7> implements u {
    private static final p7 zzb;

    static {
        p7 p7Var = new p7();
        zzb = p7Var;
        cn.w(p7.class, p7Var);
    }

    private p7() {
    }

    public static p7 y(bm bmVar, qm qmVar) throws zzzw {
        return (p7) cn.j(zzb, bmVar, qmVar);
    }

    @Override // com.google.android.gms.internal.p000firebaseauthapi.cn
    protected final Object o(int i, Object obj, Object obj2) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        n7 n7Var = null;
        if (i2 == 2) {
            return cn.x(zzb, "\u0000\u0000", null);
        }
        if (i2 == 3) {
            return new p7();
        }
        if (i2 == 4) {
            return new o7(n7Var);
        }
        if (i2 != 5) {
            return null;
        }
        return zzb;
    }
}
