package com.google.android.gms.internal.measurement;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement@@18.0.2 */
/* JADX INFO: loaded from: classes.dex */
public final class b2 extends f6<b2, y1> implements i7 {
    private static final b2 zzg;
    private int zza;
    private int zze = 1;
    private l6<r1> zzf = f6.o();

    static {
        b2 b2Var = new b2();
        zzg = b2Var;
        f6.t(b2.class, b2Var);
    }

    private b2() {
    }

    @Override // com.google.android.gms.internal.measurement.f6
    protected final Object v(int i, Object obj, Object obj2) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return f6.u(zzg, "\u0001\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0001\u0000\u0001ဌ\u0000\u0002\u001b", new Object[]{"zza", "zze", a2.g(), "zzf", r1.class});
        }
        if (i2 == 3) {
            return new b2();
        }
        g1 g1Var = null;
        if (i2 == 4) {
            return new y1(g1Var);
        }
        if (i2 != 5) {
            return null;
        }
        return zzg;
    }
}
