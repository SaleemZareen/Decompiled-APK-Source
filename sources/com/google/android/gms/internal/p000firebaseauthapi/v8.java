package com.google.android.gms.internal.p000firebaseauthapi;

/* JADX INFO: compiled from: com.google.firebase:firebase-auth@@20.0.1 */
/* JADX INFO: loaded from: classes.dex */
public final class v8 extends cn<v8, u8> implements u {
    private static final v8 zzg;
    private y8 zzb;
    private int zze;
    private int zzf;

    static {
        v8 v8Var = new v8();
        zzg = v8Var;
        cn.w(v8.class, v8Var);
    }

    private v8() {
    }

    public static v8 A(bm bmVar, qm qmVar) throws zzzw {
        return (v8) cn.j(zzg, bmVar, qmVar);
    }

    public static u8 B() {
        return zzg.s();
    }

    public static v8 C() {
        return zzg;
    }

    static /* synthetic */ void E(v8 v8Var, y8 y8Var) {
        y8Var.getClass();
        v8Var.zzb = y8Var;
    }

    @Override // com.google.android.gms.internal.p000firebaseauthapi.cn
    protected final Object o(int i, Object obj, Object obj2) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return cn.x(zzg, "\u0000\u0003\u0000\u0000\u0001\u0003\u0003\u0000\u0000\u0000\u0001\t\u0002\u000b\u0003\u000b", new Object[]{"zzb", "zze", "zzf"});
        }
        if (i2 == 3) {
            return new v8();
        }
        t8 t8Var = null;
        if (i2 == 4) {
            return new u8(t8Var);
        }
        if (i2 != 5) {
            return null;
        }
        return zzg;
    }

    public final y8 y() {
        y8 y8Var = this.zzb;
        return y8Var == null ? y8.B() : y8Var;
    }

    public final int z() {
        return this.zze;
    }
}
