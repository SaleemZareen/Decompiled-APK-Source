package com.google.android.gms.internal.measurement;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement@@18.0.2 */
/* JADX INFO: loaded from: classes.dex */
public final class m1 extends f6<m1, l1> implements i7 {
    private static final m1 zzg;
    private int zza;
    private int zze;
    private long zzf;

    static {
        m1 m1Var = new m1();
        zzg = m1Var;
        f6.t(m1.class, m1Var);
    }

    private m1() {
    }

    public static l1 A() {
        return zzg.q();
    }

    static /* synthetic */ void C(m1 m1Var, int i) {
        m1Var.zza |= 1;
        m1Var.zze = i;
    }

    static /* synthetic */ void D(m1 m1Var, long j) {
        m1Var.zza |= 2;
        m1Var.zzf = j;
    }

    @Override // com.google.android.gms.internal.measurement.f6
    protected final Object v(int i, Object obj, Object obj2) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return f6.u(zzg, "\u0001\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001င\u0000\u0002ဂ\u0001", new Object[]{"zza", "zze", "zzf"});
        }
        if (i2 == 3) {
            return new m1();
        }
        g1 g1Var = null;
        if (i2 == 4) {
            return new l1(g1Var);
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

    public final boolean y() {
        return (this.zza & 2) != 0;
    }

    public final long z() {
        return this.zzf;
    }
}
