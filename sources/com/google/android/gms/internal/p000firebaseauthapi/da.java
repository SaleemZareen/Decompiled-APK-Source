package com.google.android.gms.internal.p000firebaseauthapi;

/* JADX INFO: compiled from: com.google.firebase:firebase-auth@@20.0.1 */
/* JADX INFO: loaded from: classes.dex */
public final class da extends cn<da, ca> implements u {
    private static final da zzf;
    private int zzb;
    private ga zze;

    static {
        da daVar = new da();
        zzf = daVar;
        cn.w(da.class, daVar);
    }

    private da() {
    }

    public static da A(bm bmVar, qm qmVar) throws zzzw {
        return (da) cn.j(zzf, bmVar, qmVar);
    }

    public static ca B() {
        return zzf.s();
    }

    static /* synthetic */ void E(da daVar, ga gaVar) {
        gaVar.getClass();
        daVar.zze = gaVar;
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
            return new da();
        }
        ba baVar = null;
        if (i2 == 4) {
            return new ca(baVar);
        }
        if (i2 != 5) {
            return null;
        }
        return zzf;
    }

    public final int y() {
        return this.zzb;
    }

    public final ga z() {
        ga gaVar = this.zze;
        return gaVar == null ? ga.B() : gaVar;
    }
}
