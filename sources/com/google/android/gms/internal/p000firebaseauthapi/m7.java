package com.google.android.gms.internal.p000firebaseauthapi;

/* JADX INFO: compiled from: com.google.firebase:firebase-auth@@20.0.1 */
/* JADX INFO: loaded from: classes.dex */
public final class m7 extends cn<m7, l7> implements u {
    private static final m7 zzf;
    private int zzb;
    private bm zze = bm.g;

    static {
        m7 m7Var = new m7();
        zzf = m7Var;
        cn.w(m7.class, m7Var);
    }

    private m7() {
    }

    public static m7 A(bm bmVar, qm qmVar) throws zzzw {
        return (m7) cn.j(zzf, bmVar, qmVar);
    }

    public static l7 B() {
        return zzf.s();
    }

    static /* synthetic */ void E(m7 m7Var, bm bmVar) {
        bmVar.getClass();
        m7Var.zze = bmVar;
    }

    @Override // com.google.android.gms.internal.p000firebaseauthapi.cn
    protected final Object o(int i, Object obj, Object obj2) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return cn.x(zzf, "\u0000\u0002\u0000\u0000\u0001\u0002\u0002\u0000\u0000\u0000\u0001\u000b\u0002\n", new Object[]{"zzb", "zze"});
        }
        if (i2 == 3) {
            return new m7();
        }
        k7 k7Var = null;
        if (i2 == 4) {
            return new l7(k7Var);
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
