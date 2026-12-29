package com.google.android.gms.internal.measurement;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement@@18.0.2 */
/* JADX INFO: loaded from: classes.dex */
public final class k2 extends f6<k2, j2> implements i7 {
    private static final k2 zze;
    private l6<m2> zza = f6.o();

    static {
        k2 k2Var = new k2();
        zze = k2Var;
        f6.t(k2.class, k2Var);
    }

    private k2() {
    }

    @Override // com.google.android.gms.internal.measurement.f6
    protected final Object v(int i, Object obj, Object obj2) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return f6.u(zze, "\u0001\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0001\u0000\u0001\u001b", new Object[]{"zza", m2.class});
        }
        if (i2 == 3) {
            return new k2();
        }
        i2 i2Var = null;
        if (i2 == 4) {
            return new j2(i2Var);
        }
        if (i2 != 5) {
            return null;
        }
        return zze;
    }
}
