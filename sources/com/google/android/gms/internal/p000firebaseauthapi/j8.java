package com.google.android.gms.internal.p000firebaseauthapi;

/* JADX INFO: compiled from: com.google.firebase:firebase-auth@@20.0.1 */
/* JADX INFO: loaded from: classes.dex */
public final class j8 extends cn<j8, i8> implements u {
    private static final j8 zzg;
    private int zzb;
    private int zze;
    private bm zzf = bm.g;

    static {
        j8 j8Var = new j8();
        zzg = j8Var;
        cn.w(j8.class, j8Var);
    }

    private j8() {
    }

    public static i8 B() {
        return zzg.s();
    }

    public static j8 C() {
        return zzg;
    }

    static /* synthetic */ void G(j8 j8Var, bm bmVar) {
        bmVar.getClass();
        j8Var.zzf = bmVar;
    }

    public final bm A() {
        return this.zzf;
    }

    @Override // com.google.android.gms.internal.p000firebaseauthapi.cn
    protected final Object o(int i, Object obj, Object obj2) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return cn.x(zzg, "\u0000\u0003\u0000\u0000\u0001\u000b\u0003\u0000\u0000\u0000\u0001\f\u0002\f\u000b\n", new Object[]{"zzb", "zze", "zzf"});
        }
        if (i2 == 3) {
            return new j8();
        }
        h8 h8Var = null;
        if (i2 == 4) {
            return new i8(h8Var);
        }
        if (i2 != 5) {
            return null;
        }
        return zzg;
    }

    public final k8 y() {
        k8 k8VarA = k8.a(this.zzb);
        return k8VarA == null ? k8.UNRECOGNIZED : k8VarA;
    }

    public final p8 z() {
        p8 p8VarA = p8.a(this.zze);
        return p8VarA == null ? p8.UNRECOGNIZED : p8VarA;
    }
}
