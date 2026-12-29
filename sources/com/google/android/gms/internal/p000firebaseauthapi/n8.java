package com.google.android.gms.internal.p000firebaseauthapi;

/* JADX INFO: compiled from: com.google.firebase:firebase-auth@@20.0.1 */
/* JADX INFO: loaded from: classes.dex */
public final class n8 extends cn<n8, m8> implements u {
    private static final n8 zzf;
    private bm zzb = bm.g;
    private u9 zze;

    static {
        n8 n8Var = new n8();
        zzf = n8Var;
        cn.w(n8.class, n8Var);
    }

    private n8() {
    }

    public static m8 A() {
        return zzf.s();
    }

    static /* synthetic */ void C(n8 n8Var, bm bmVar) {
        bmVar.getClass();
        n8Var.zzb = bmVar;
    }

    static /* synthetic */ void D(n8 n8Var, u9 u9Var) {
        u9Var.getClass();
        n8Var.zze = u9Var;
    }

    public static n8 z(byte[] bArr, qm qmVar) throws zzzw {
        return (n8) cn.k(zzf, bArr, qmVar);
    }

    @Override // com.google.android.gms.internal.p000firebaseauthapi.cn
    protected final Object o(int i, Object obj, Object obj2) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return cn.x(zzf, "\u0000\u0002\u0000\u0000\u0002\u0003\u0002\u0000\u0000\u0000\u0002\n\u0003\t", new Object[]{"zzb", "zze"});
        }
        if (i2 == 3) {
            return new n8();
        }
        l8 l8Var = null;
        if (i2 == 4) {
            return new m8(l8Var);
        }
        if (i2 != 5) {
            return null;
        }
        return zzf;
    }

    public final bm y() {
        return this.zzb;
    }
}
