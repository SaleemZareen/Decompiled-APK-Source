package com.google.android.gms.internal.p000firebaseauthapi;

/* JADX INFO: compiled from: com.google.firebase:firebase-auth@@20.0.1 */
/* JADX INFO: loaded from: classes.dex */
public final class d7 extends cn<d7, c7> implements u {
    private static final d7 zzf;
    private int zzb;
    private int zze;

    static {
        d7 d7Var = new d7();
        zzf = d7Var;
        cn.w(d7.class, d7Var);
    }

    private d7() {
    }

    public static c7 A() {
        return zzf.s();
    }

    public static d7 z(bm bmVar, qm qmVar) throws zzzw {
        return (d7) cn.j(zzf, bmVar, qmVar);
    }

    @Override // com.google.android.gms.internal.p000firebaseauthapi.cn
    protected final Object o(int i, Object obj, Object obj2) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return cn.x(zzf, "\u0000\u0002\u0000\u0000\u0002\u0003\u0002\u0000\u0000\u0000\u0002\u000b\u0003\u000b", new Object[]{"zzb", "zze"});
        }
        if (i2 == 3) {
            return new d7();
        }
        b7 b7Var = null;
        if (i2 == 4) {
            return new c7(b7Var);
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
