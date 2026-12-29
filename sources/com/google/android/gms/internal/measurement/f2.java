package com.google.android.gms.internal.measurement;

import java.util.List;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement@@18.0.2 */
/* JADX INFO: loaded from: classes.dex */
public final class f2 extends f6<f2, e2> implements i7 {
    private static final f2 zzg;
    private int zza;
    private int zze;
    private k6 zzf = f6.m();

    static {
        f2 f2Var = new f2();
        zzg = f2Var;
        f6.t(f2.class, f2Var);
    }

    private f2() {
    }

    public static e2 B() {
        return zzg.q();
    }

    static /* synthetic */ void D(f2 f2Var, int i) {
        f2Var.zza |= 1;
        f2Var.zze = i;
    }

    static /* synthetic */ void E(f2 f2Var, Iterable iterable) {
        k6 k6Var = f2Var.zzf;
        if (!k6Var.zza()) {
            f2Var.zzf = f6.n(k6Var);
        }
        q4.j(iterable, f2Var.zzf);
    }

    public final long A(int i) {
        return this.zzf.r1(i);
    }

    @Override // com.google.android.gms.internal.measurement.f6
    protected final Object v(int i, Object obj, Object obj2) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return f6.u(zzg, "\u0001\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0001\u0000\u0001င\u0000\u0002\u0014", new Object[]{"zza", "zze", "zzf"});
        }
        if (i2 == 3) {
            return new f2();
        }
        g1 g1Var = null;
        if (i2 == 4) {
            return new e2(g1Var);
        }
        if (i2 != 5) {
            return null;
        }
        return zzg;
    }

    public final boolean w() {
        return (this.zza & 1) != 0;
    }

    public final int x() {
        return this.zze;
    }

    public final List<Long> y() {
        return this.zzf;
    }

    public final int z() {
        return this.zzf.size();
    }
}
