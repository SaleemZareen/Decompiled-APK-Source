package com.google.android.gms.internal.p000firebaseauthapi;

/* JADX INFO: compiled from: com.google.firebase:firebase-auth@@20.0.1 */
/* JADX INFO: loaded from: classes.dex */
public final class oa extends cn<oa, ma> implements u {
    private static final oa zzf;
    private int zzb;
    private bm zze = bm.g;

    static {
        oa oaVar = new oa();
        zzf = oaVar;
        cn.w(oa.class, oaVar);
    }

    private oa() {
    }

    public static oa A(bm bmVar, qm qmVar) throws zzzw {
        return (oa) cn.j(zzf, bmVar, qmVar);
    }

    public static ma B() {
        return zzf.s();
    }

    static /* synthetic */ void E(oa oaVar, bm bmVar) {
        bmVar.getClass();
        oaVar.zze = bmVar;
    }

    @Override // com.google.android.gms.internal.p000firebaseauthapi.cn
    protected final Object o(int i, Object obj, Object obj2) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return cn.x(zzf, "\u0000\u0002\u0000\u0000\u0001\u0003\u0002\u0000\u0000\u0000\u0001\u000b\u0003\n", new Object[]{"zzb", "zze"});
        }
        if (i2 == 3) {
            return new oa();
        }
        la laVar = null;
        if (i2 == 4) {
            return new ma(laVar);
        }
        if (i2 != 5) {
            return null;
        }
        return zzf;
    }

    public final int y() {
        return this.zzb;
    }

    public final bm z() {
        return this.zze;
    }
}
