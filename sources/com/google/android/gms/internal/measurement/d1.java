package com.google.android.gms.internal.measurement;

import java.util.List;
import me.zhanghai.android.materialprogressbar.BuildConfig;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement@@18.0.2 */
/* JADX INFO: loaded from: classes.dex */
public final class d1 extends f6<d1, c1> implements i7 {
    private static final d1 zzn;
    private int zza;
    private long zze;
    private int zzg;
    private boolean zzl;
    private String zzf = BuildConfig.FLAVOR;
    private l6<f1> zzh = f6.o();
    private l6<b1> zzi = f6.o();
    private l6<j0> zzj = f6.o();
    private String zzk = BuildConfig.FLAVOR;
    private l6<p2> zzm = f6.o();

    static {
        d1 d1Var = new d1();
        zzn = d1Var;
        f6.t(d1.class, d1Var);
    }

    private d1() {
    }

    public static c1 F() {
        return zzn.q();
    }

    public static d1 G() {
        return zzn;
    }

    static /* synthetic */ void I(d1 d1Var, int i, b1 b1Var) {
        b1Var.getClass();
        l6<b1> l6Var = d1Var.zzi;
        if (!l6Var.zza()) {
            d1Var.zzi = f6.p(l6Var);
        }
        d1Var.zzi.set(i, b1Var);
    }

    public final List<f1> A() {
        return this.zzh;
    }

    public final int B() {
        return this.zzi.size();
    }

    public final b1 C(int i) {
        return this.zzi.get(i);
    }

    public final List<j0> D() {
        return this.zzj;
    }

    public final boolean E() {
        return this.zzl;
    }

    @Override // com.google.android.gms.internal.measurement.f6
    protected final Object v(int i, Object obj, Object obj2) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return f6.u(zzn, "\u0001\t\u0000\u0001\u0001\t\t\u0000\u0004\u0000\u0001ဂ\u0000\u0002ဈ\u0001\u0003င\u0002\u0004\u001b\u0005\u001b\u0006\u001b\u0007ဈ\u0003\bဇ\u0004\t\u001b", new Object[]{"zza", "zze", "zzf", "zzg", "zzh", f1.class, "zzi", b1.class, "zzj", j0.class, "zzk", "zzl", "zzm", p2.class});
        }
        if (i2 == 3) {
            return new d1();
        }
        z0 z0Var = null;
        if (i2 == 4) {
            return new c1(z0Var);
        }
        if (i2 != 5) {
            return null;
        }
        return zzn;
    }

    public final boolean w() {
        return (this.zza & 1) != 0;
    }

    public final long x() {
        return this.zze;
    }

    public final boolean y() {
        return (this.zza & 2) != 0;
    }

    public final String z() {
        return this.zzf;
    }
}
