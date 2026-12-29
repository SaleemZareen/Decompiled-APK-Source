package com.google.android.gms.internal.measurement;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement@@18.0.2 */
/* JADX INFO: loaded from: classes.dex */
public final class k1 extends f6<k1, j1> implements i7 {
    private static final k1 zzi;
    private int zza;
    private int zze;
    private d2 zzf;
    private d2 zzg;
    private boolean zzh;

    static {
        k1 k1Var = new k1();
        zzi = k1Var;
        f6.t(k1.class, k1Var);
    }

    private k1() {
    }

    public static j1 D() {
        return zzi.q();
    }

    static /* synthetic */ void F(k1 k1Var, int i) {
        k1Var.zza |= 1;
        k1Var.zze = i;
    }

    static /* synthetic */ void G(k1 k1Var, d2 d2Var) {
        d2Var.getClass();
        k1Var.zzf = d2Var;
        k1Var.zza |= 2;
    }

    static /* synthetic */ void H(k1 k1Var, d2 d2Var) {
        k1Var.zzg = d2Var;
        k1Var.zza |= 4;
    }

    static /* synthetic */ void I(k1 k1Var, boolean z) {
        k1Var.zza |= 8;
        k1Var.zzh = z;
    }

    public final d2 A() {
        d2 d2Var = this.zzg;
        return d2Var == null ? d2.H() : d2Var;
    }

    public final boolean B() {
        return (this.zza & 8) != 0;
    }

    public final boolean C() {
        return this.zzh;
    }

    @Override // com.google.android.gms.internal.measurement.f6
    protected final Object v(int i, Object obj, Object obj2) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return f6.u(zzi, "\u0001\u0004\u0000\u0001\u0001\u0004\u0004\u0000\u0000\u0000\u0001င\u0000\u0002ဉ\u0001\u0003ဉ\u0002\u0004ဇ\u0003", new Object[]{"zza", "zze", "zzf", "zzg", "zzh"});
        }
        if (i2 == 3) {
            return new k1();
        }
        g1 g1Var = null;
        if (i2 == 4) {
            return new j1(g1Var);
        }
        if (i2 != 5) {
            return null;
        }
        return zzi;
    }

    public final boolean w() {
        return (this.zza & 1) != 0;
    }

    public final int x() {
        return this.zze;
    }

    public final d2 y() {
        d2 d2Var = this.zzf;
        return d2Var == null ? d2.H() : d2Var;
    }

    public final boolean z() {
        return (this.zza & 4) != 0;
    }
}
