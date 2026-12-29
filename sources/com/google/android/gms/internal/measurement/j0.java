package com.google.android.gms.internal.measurement;

import java.util.List;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement@@18.0.2 */
/* JADX INFO: loaded from: classes.dex */
public final class j0 extends f6<j0, i0> implements i7 {
    private static final j0 zzj;
    private int zza;
    private int zze;
    private l6<u0> zzf = f6.o();
    private l6<l0> zzg = f6.o();
    private boolean zzh;
    private boolean zzi;

    static {
        j0 j0Var = new j0();
        zzj = j0Var;
        f6.t(j0.class, j0Var);
    }

    private j0() {
    }

    static /* synthetic */ void F(j0 j0Var, int i, u0 u0Var) {
        u0Var.getClass();
        l6<u0> l6Var = j0Var.zzf;
        if (!l6Var.zza()) {
            j0Var.zzf = f6.p(l6Var);
        }
        j0Var.zzf.set(i, u0Var);
    }

    static /* synthetic */ void G(j0 j0Var, int i, l0 l0Var) {
        l0Var.getClass();
        l6<l0> l6Var = j0Var.zzg;
        if (!l6Var.zza()) {
            j0Var.zzg = f6.p(l6Var);
        }
        j0Var.zzg.set(i, l0Var);
    }

    public final u0 A(int i) {
        return this.zzf.get(i);
    }

    public final List<l0> B() {
        return this.zzg;
    }

    public final int C() {
        return this.zzg.size();
    }

    public final l0 D(int i) {
        return this.zzg.get(i);
    }

    @Override // com.google.android.gms.internal.measurement.f6
    protected final Object v(int i, Object obj, Object obj2) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return f6.u(zzj, "\u0001\u0005\u0000\u0001\u0001\u0005\u0005\u0000\u0002\u0000\u0001င\u0000\u0002\u001b\u0003\u001b\u0004ဇ\u0001\u0005ဇ\u0002", new Object[]{"zza", "zze", "zzf", u0.class, "zzg", l0.class, "zzh", "zzi"});
        }
        if (i2 == 3) {
            return new j0();
        }
        h0 h0Var = null;
        if (i2 == 4) {
            return new i0(h0Var);
        }
        if (i2 != 5) {
            return null;
        }
        return zzj;
    }

    public final boolean w() {
        return (this.zza & 1) != 0;
    }

    public final int x() {
        return this.zze;
    }

    public final List<u0> y() {
        return this.zzf;
    }

    public final int z() {
        return this.zzf.size();
    }
}
