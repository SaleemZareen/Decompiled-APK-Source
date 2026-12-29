package com.google.android.gms.internal.p000firebaseauthapi;

/* JADX INFO: compiled from: com.google.firebase:firebase-auth@@20.0.1 */
/* JADX INFO: loaded from: classes.dex */
public final class ra extends cn<ra, qa> implements u {
    private static final ra zzb;

    static {
        ra raVar = new ra();
        zzb = raVar;
        cn.w(ra.class, raVar);
    }

    private ra() {
    }

    public static ra y(bm bmVar, qm qmVar) throws zzzw {
        return (ra) cn.j(zzb, bmVar, qmVar);
    }

    @Override // com.google.android.gms.internal.p000firebaseauthapi.cn
    protected final Object o(int i, Object obj, Object obj2) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        pa paVar = null;
        if (i2 == 2) {
            return cn.x(zzb, "\u0000\u0000", null);
        }
        if (i2 == 3) {
            return new ra();
        }
        if (i2 == 4) {
            return new qa(paVar);
        }
        if (i2 != 5) {
            return null;
        }
        return zzb;
    }
}
