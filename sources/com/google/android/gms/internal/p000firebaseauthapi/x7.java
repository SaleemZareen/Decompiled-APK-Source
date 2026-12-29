package com.google.android.gms.internal.p000firebaseauthapi;

/* JADX INFO: compiled from: com.google.firebase:firebase-auth@@20.0.1 */
/* JADX INFO: loaded from: classes.dex */
public final class x7 extends cn<x7, w7> implements u {
    private static final x7 zze;
    private a8 zzb;

    static {
        x7 x7Var = new x7();
        zze = x7Var;
        cn.w(x7.class, x7Var);
    }

    private x7() {
    }

    public static w7 A() {
        return zze.s();
    }

    static /* synthetic */ void C(x7 x7Var, a8 a8Var) {
        a8Var.getClass();
        x7Var.zzb = a8Var;
    }

    public static x7 z(bm bmVar, qm qmVar) throws zzzw {
        return (x7) cn.j(zze, bmVar, qmVar);
    }

    @Override // com.google.android.gms.internal.p000firebaseauthapi.cn
    protected final Object o(int i, Object obj, Object obj2) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return cn.x(zze, "\u0000\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0000\u0000\u0001\t", new Object[]{"zzb"});
        }
        if (i2 == 3) {
            return new x7();
        }
        v7 v7Var = null;
        if (i2 == 4) {
            return new w7(v7Var);
        }
        if (i2 != 5) {
            return null;
        }
        return zze;
    }

    public final a8 y() {
        a8 a8Var = this.zzb;
        return a8Var == null ? a8.C() : a8Var;
    }
}
