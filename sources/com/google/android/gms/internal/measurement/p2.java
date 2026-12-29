package com.google.android.gms.internal.measurement;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement@@18.0.2 */
/* JADX INFO: loaded from: classes.dex */
public final class p2 extends f6<p2, o2> implements i7 {
    private static final p2 zzg;
    private int zza;
    private l6<t2> zze = f6.o();
    private k2 zzf;

    static {
        p2 p2Var = new p2();
        zzg = p2Var;
        f6.t(p2.class, p2Var);
    }

    private p2() {
    }

    @Override // com.google.android.gms.internal.measurement.f6
    protected final Object v(int i, Object obj, Object obj2) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return f6.u(zzg, "\u0001\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0001\u0000\u0001\u001b\u0002ဉ\u0000", new Object[]{"zza", "zze", t2.class, "zzf"});
        }
        if (i2 == 3) {
            return new p2();
        }
        i2 i2Var = null;
        if (i2 == 4) {
            return new o2(i2Var);
        }
        if (i2 != 5) {
            return null;
        }
        return zzg;
    }
}
