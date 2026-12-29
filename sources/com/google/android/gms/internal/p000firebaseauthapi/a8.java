package com.google.android.gms.internal.p000firebaseauthapi;

/* JADX INFO: compiled from: com.google.firebase:firebase-auth@@20.0.1 */
/* JADX INFO: loaded from: classes.dex */
public final class a8 extends cn<a8, z7> implements u {
    private static final a8 zzg;
    private j8 zzb;
    private u7 zze;
    private int zzf;

    static {
        a8 a8Var = new a8();
        zzg = a8Var;
        cn.w(a8.class, a8Var);
    }

    private a8() {
    }

    public static z7 B() {
        return zzg.s();
    }

    public static a8 C() {
        return zzg;
    }

    static /* synthetic */ void E(a8 a8Var, j8 j8Var) {
        j8Var.getClass();
        a8Var.zzb = j8Var;
    }

    static /* synthetic */ void F(a8 a8Var, u7 u7Var) {
        u7Var.getClass();
        a8Var.zze = u7Var;
    }

    public final r7 A() {
        r7 r7VarA = r7.a(this.zzf);
        return r7VarA == null ? r7.UNRECOGNIZED : r7VarA;
    }

    @Override // com.google.android.gms.internal.p000firebaseauthapi.cn
    protected final Object o(int i, Object obj, Object obj2) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return cn.x(zzg, "\u0000\u0003\u0000\u0000\u0001\u0003\u0003\u0000\u0000\u0000\u0001\t\u0002\t\u0003\f", new Object[]{"zzb", "zze", "zzf"});
        }
        if (i2 == 3) {
            return new a8();
        }
        y7 y7Var = null;
        if (i2 == 4) {
            return new z7(y7Var);
        }
        if (i2 != 5) {
            return null;
        }
        return zzg;
    }

    public final j8 y() {
        j8 j8Var = this.zzb;
        return j8Var == null ? j8.C() : j8Var;
    }

    public final u7 z() {
        u7 u7Var = this.zze;
        return u7Var == null ? u7.A() : u7Var;
    }
}
