package com.google.android.gms.internal.p000firebaseauthapi;

/* JADX INFO: compiled from: com.google.firebase:firebase-auth@@20.0.1 */
/* JADX INFO: loaded from: classes.dex */
public final class o9 extends cn<o9, m9> implements u {
    private static final o9 zzh;
    private c9 zzb;
    private int zze;
    private int zzf;
    private int zzg;

    static {
        o9 o9Var = new o9();
        zzh = o9Var;
        cn.w(o9.class, o9Var);
    }

    private o9() {
    }

    public static m9 D() {
        return zzh.s();
    }

    static /* synthetic */ void F(o9 o9Var, c9 c9Var) {
        c9Var.getClass();
        o9Var.zzb = c9Var;
    }

    public final d9 A() {
        d9 d9VarA = d9.a(this.zze);
        return d9VarA == null ? d9.UNRECOGNIZED : d9VarA;
    }

    public final int B() {
        return this.zzf;
    }

    public final ha C() {
        ha haVarA = ha.a(this.zzg);
        return haVarA == null ? ha.UNRECOGNIZED : haVarA;
    }

    @Override // com.google.android.gms.internal.p000firebaseauthapi.cn
    protected final Object o(int i, Object obj, Object obj2) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return cn.x(zzh, "\u0000\u0004\u0000\u0000\u0001\u0004\u0004\u0000\u0000\u0000\u0001\t\u0002\f\u0003\u000b\u0004\f", new Object[]{"zzb", "zze", "zzf", "zzg"});
        }
        if (i2 == 3) {
            return new o9();
        }
        k9 k9Var = null;
        if (i2 == 4) {
            return new m9(k9Var);
        }
        if (i2 != 5) {
            return null;
        }
        return zzh;
    }

    public final boolean y() {
        return this.zzb != null;
    }

    public final c9 z() {
        c9 c9Var = this.zzb;
        return c9Var == null ? c9.C() : c9Var;
    }
}
