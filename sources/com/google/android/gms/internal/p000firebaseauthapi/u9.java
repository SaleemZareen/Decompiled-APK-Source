package com.google.android.gms.internal.p000firebaseauthapi;

/* JADX INFO: compiled from: com.google.firebase:firebase-auth@@20.0.1 */
/* JADX INFO: loaded from: classes.dex */
public final class u9 extends cn<u9, r9> implements u {
    private static final u9 zzf;
    private int zzb;
    private gn<t9> zze = cn.g();

    static {
        u9 u9Var = new u9();
        zzf = u9Var;
        cn.w(u9.class, u9Var);
    }

    private u9() {
    }

    static /* synthetic */ void C(u9 u9Var, t9 t9Var) {
        t9Var.getClass();
        gn<t9> gnVar = u9Var.zze;
        if (!gnVar.zza()) {
            u9Var.zze = cn.h(gnVar);
        }
        u9Var.zze.add(t9Var);
    }

    public static r9 z() {
        return zzf.s();
    }

    @Override // com.google.android.gms.internal.p000firebaseauthapi.cn
    protected final Object o(int i, Object obj, Object obj2) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return cn.x(zzf, "\u0000\u0002\u0000\u0000\u0001\u0002\u0002\u0000\u0001\u0000\u0001\u000b\u0002\u001b", new Object[]{"zzb", "zze", t9.class});
        }
        if (i2 == 3) {
            return new u9();
        }
        q9 q9Var = null;
        if (i2 == 4) {
            return new r9(q9Var);
        }
        if (i2 != 5) {
            return null;
        }
        return zzf;
    }

    public final t9 y(int i) {
        return this.zze.get(0);
    }
}
