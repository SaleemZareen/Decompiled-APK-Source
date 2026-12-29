package com.google.android.gms.internal.auth;

import java.util.List;

/* JADX INFO: compiled from: com.google.android.gms:play-services-auth-base@@18.0.4 */
/* JADX INFO: loaded from: classes.dex */
public final class w4 extends b2 implements b3 {
    private static final w4 zzb;
    private e2 zzd = b2.c();

    static {
        w4 w4Var = new w4();
        zzb = w4Var;
        b2.f(w4.class, w4Var);
    }

    private w4() {
    }

    public static w4 j(byte[] bArr) throws zzfa {
        return (w4) b2.b(zzb, bArr);
    }

    @Override // com.google.android.gms.internal.auth.b2
    protected final Object g(int i, Object obj, Object obj2) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return b2.e(zzb, "\u0001\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0001\u0000\u0001\u001a", new Object[]{"zzd"});
        }
        if (i2 == 3) {
            return new w4();
        }
        u4 u4Var = null;
        if (i2 == 4) {
            return new v4(u4Var);
        }
        if (i2 != 5) {
            return null;
        }
        return zzb;
    }

    public final List k() {
        return this.zzd;
    }
}
