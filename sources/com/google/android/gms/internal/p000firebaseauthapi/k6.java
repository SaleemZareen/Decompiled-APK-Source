package com.google.android.gms.internal.p000firebaseauthapi;

/* JADX INFO: compiled from: com.google.firebase:firebase-auth@@20.0.1 */
/* JADX INFO: loaded from: classes.dex */
public final class k6 extends cn<k6, j6> implements u {
    private static final k6 zzf;
    private n6 zzb;
    private int zze;

    static {
        k6 k6Var = new k6();
        zzf = k6Var;
        cn.w(k6.class, k6Var);
    }

    private k6() {
    }

    public static k6 A(bm bmVar, qm qmVar) throws zzzw {
        return (k6) cn.j(zzf, bmVar, qmVar);
    }

    public static j6 B() {
        return zzf.s();
    }

    public static k6 C() {
        return zzf;
    }

    static /* synthetic */ void E(k6 k6Var, n6 n6Var) {
        n6Var.getClass();
        k6Var.zzb = n6Var;
    }

    @Override // com.google.android.gms.internal.p000firebaseauthapi.cn
    protected final Object o(int i, Object obj, Object obj2) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return cn.x(zzf, "\u0000\u0002\u0000\u0000\u0001\u0002\u0002\u0000\u0000\u0000\u0001\t\u0002\u000b", new Object[]{"zzb", "zze"});
        }
        if (i2 == 3) {
            return new k6();
        }
        i6 i6Var = null;
        if (i2 == 4) {
            return new j6(i6Var);
        }
        if (i2 != 5) {
            return null;
        }
        return zzf;
    }

    public final n6 y() {
        n6 n6Var = this.zzb;
        return n6Var == null ? n6.A() : n6Var;
    }

    public final int z() {
        return this.zze;
    }
}
