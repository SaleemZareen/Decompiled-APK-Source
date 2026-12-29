package com.google.android.gms.internal.p000firebaseauthapi;

/* JADX INFO: compiled from: com.google.firebase:firebase-auth@@20.0.1 */
/* JADX INFO: loaded from: classes.dex */
public final class e6 extends cn<e6, d6> implements u {
    private static final e6 zzf;
    private k6 zzb;
    private v8 zze;

    static {
        e6 e6Var = new e6();
        zzf = e6Var;
        cn.w(e6.class, e6Var);
    }

    private e6() {
    }

    public static e6 A(bm bmVar, qm qmVar) throws zzzw {
        return (e6) cn.j(zzf, bmVar, qmVar);
    }

    public static d6 B() {
        return zzf.s();
    }

    static /* synthetic */ void D(e6 e6Var, k6 k6Var) {
        k6Var.getClass();
        e6Var.zzb = k6Var;
    }

    static /* synthetic */ void E(e6 e6Var, v8 v8Var) {
        v8Var.getClass();
        e6Var.zze = v8Var;
    }

    @Override // com.google.android.gms.internal.p000firebaseauthapi.cn
    protected final Object o(int i, Object obj, Object obj2) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return cn.x(zzf, "\u0000\u0002\u0000\u0000\u0001\u0002\u0002\u0000\u0000\u0000\u0001\t\u0002\t", new Object[]{"zzb", "zze"});
        }
        if (i2 == 3) {
            return new e6();
        }
        c6 c6Var = null;
        if (i2 == 4) {
            return new d6(c6Var);
        }
        if (i2 != 5) {
            return null;
        }
        return zzf;
    }

    public final k6 y() {
        k6 k6Var = this.zzb;
        return k6Var == null ? k6.C() : k6Var;
    }

    public final v8 z() {
        v8 v8Var = this.zze;
        return v8Var == null ? v8.C() : v8Var;
    }
}
