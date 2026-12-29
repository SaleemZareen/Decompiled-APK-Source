package com.google.android.gms.internal.p000firebaseauthapi;

/* JADX INFO: compiled from: com.google.firebase:firebase-auth@@20.0.1 */
/* JADX INFO: loaded from: classes.dex */
public final class x9 extends cn<x9, w9> implements u {
    private static final x9 zzf;
    private int zzb;
    private aa zze;

    static {
        x9 x9Var = new x9();
        zzf = x9Var;
        cn.w(x9.class, x9Var);
    }

    private x9() {
    }

    public static x9 A(bm bmVar, qm qmVar) throws zzzw {
        return (x9) cn.j(zzf, bmVar, qmVar);
    }

    public static w9 B() {
        return zzf.s();
    }

    static /* synthetic */ void E(x9 x9Var, aa aaVar) {
        aaVar.getClass();
        x9Var.zze = aaVar;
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
            return new x9();
        }
        v9 v9Var = null;
        if (i2 == 4) {
            return new w9(v9Var);
        }
        if (i2 != 5) {
            return null;
        }
        return zzf;
    }

    public final int y() {
        return this.zzb;
    }

    public final aa z() {
        aa aaVar = this.zze;
        return aaVar == null ? aa.A() : aaVar;
    }
}
