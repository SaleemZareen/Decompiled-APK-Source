package com.google.android.gms.internal.measurement;

import java.util.List;
import me.zhanghai.android.materialprogressbar.BuildConfig;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement@@18.0.2 */
/* JADX INFO: loaded from: classes.dex */
public final class l0 extends f6<l0, k0> implements i7 {
    private static final l0 zzm;
    private int zza;
    private int zze;
    private String zzf = BuildConfig.FLAVOR;
    private l6<n0> zzg = f6.o();
    private boolean zzh;
    private s0 zzi;
    private boolean zzj;
    private boolean zzk;
    private boolean zzl;

    static {
        l0 l0Var = new l0();
        zzm = l0Var;
        f6.t(l0.class, l0Var);
    }

    private l0() {
    }

    public static k0 I() {
        return zzm.q();
    }

    static /* synthetic */ void K(l0 l0Var, String str) {
        l0Var.zza |= 2;
        l0Var.zzf = str;
    }

    static /* synthetic */ void L(l0 l0Var, int i, n0 n0Var) {
        n0Var.getClass();
        l6<n0> l6Var = l0Var.zzg;
        if (!l6Var.zza()) {
            l0Var.zzg = f6.p(l6Var);
        }
        l0Var.zzg.set(i, n0Var);
    }

    public final int A() {
        return this.zzg.size();
    }

    public final n0 B(int i) {
        return this.zzg.get(i);
    }

    public final boolean C() {
        return (this.zza & 8) != 0;
    }

    public final s0 D() {
        s0 s0Var = this.zzi;
        return s0Var == null ? s0.G() : s0Var;
    }

    public final boolean E() {
        return this.zzj;
    }

    public final boolean F() {
        return this.zzk;
    }

    public final boolean G() {
        return (this.zza & 64) != 0;
    }

    public final boolean H() {
        return this.zzl;
    }

    @Override // com.google.android.gms.internal.measurement.f6
    protected final Object v(int i, Object obj, Object obj2) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return f6.u(zzm, "\u0001\b\u0000\u0001\u0001\b\b\u0000\u0001\u0000\u0001င\u0000\u0002ဈ\u0001\u0003\u001b\u0004ဇ\u0002\u0005ဉ\u0003\u0006ဇ\u0004\u0007ဇ\u0005\bဇ\u0006", new Object[]{"zza", "zze", "zzf", "zzg", n0.class, "zzh", "zzi", "zzj", "zzk", "zzl"});
        }
        if (i2 == 3) {
            return new l0();
        }
        h0 h0Var = null;
        if (i2 == 4) {
            return new k0(h0Var);
        }
        if (i2 != 5) {
            return null;
        }
        return zzm;
    }

    public final boolean w() {
        return (this.zza & 1) != 0;
    }

    public final int x() {
        return this.zze;
    }

    public final String y() {
        return this.zzf;
    }

    public final List<n0> z() {
        return this.zzg;
    }
}
