package com.google.android.gms.internal.measurement;

import java.util.List;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement@@18.0.2 */
/* JADX INFO: loaded from: classes.dex */
public final class v1 extends f6<v1, u1> implements i7 {
    private static final v1 zze;
    private l6<x1> zza = f6.o();

    static {
        v1 v1Var = new v1();
        zze = v1Var;
        f6.t(v1.class, v1Var);
    }

    private v1() {
    }

    static /* synthetic */ void A(v1 v1Var, x1 x1Var) {
        x1Var.getClass();
        l6<x1> l6Var = v1Var.zza;
        if (!l6Var.zza()) {
            v1Var.zza = f6.p(l6Var);
        }
        v1Var.zza.add(x1Var);
    }

    public static u1 y() {
        return zze.q();
    }

    @Override // com.google.android.gms.internal.measurement.f6
    protected final Object v(int i, Object obj, Object obj2) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return f6.u(zze, "\u0001\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0001\u0000\u0001\u001b", new Object[]{"zza", x1.class});
        }
        if (i2 == 3) {
            return new v1();
        }
        g1 g1Var = null;
        if (i2 == 4) {
            return new u1(g1Var);
        }
        if (i2 != 5) {
            return null;
        }
        return zze;
    }

    public final List<x1> w() {
        return this.zza;
    }

    public final x1 x(int i) {
        return this.zza.get(0);
    }
}
