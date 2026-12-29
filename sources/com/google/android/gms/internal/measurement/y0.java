package com.google.android.gms.internal.measurement;

import java.util.List;
import me.zhanghai.android.materialprogressbar.BuildConfig;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement@@18.0.2 */
/* JADX INFO: loaded from: classes.dex */
public final class y0 extends f6<y0, v0> implements i7 {
    private static final y0 zzi;
    private int zza;
    private int zze;
    private boolean zzg;
    private String zzf = BuildConfig.FLAVOR;
    private l6<String> zzh = f6.o();

    static {
        y0 y0Var = new y0();
        zzi = y0Var;
        f6.t(y0.class, y0Var);
    }

    private y0() {
    }

    public static y0 E() {
        return zzi;
    }

    public final boolean A() {
        return (this.zza & 4) != 0;
    }

    public final boolean B() {
        return this.zzg;
    }

    public final List<String> C() {
        return this.zzh;
    }

    public final int D() {
        return this.zzh.size();
    }

    @Override // com.google.android.gms.internal.measurement.f6
    protected final Object v(int i, Object obj, Object obj2) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return f6.u(zzi, "\u0001\u0004\u0000\u0001\u0001\u0004\u0004\u0000\u0001\u0000\u0001ဌ\u0000\u0002ဈ\u0001\u0003ဇ\u0002\u0004\u001a", new Object[]{"zza", "zze", x0.g(), "zzf", "zzg", "zzh"});
        }
        if (i2 == 3) {
            return new y0();
        }
        h0 h0Var = null;
        if (i2 == 4) {
            return new v0(h0Var);
        }
        if (i2 != 5) {
            return null;
        }
        return zzi;
    }

    public final boolean w() {
        return (this.zza & 1) != 0;
    }

    public final x0 x() {
        x0 x0VarA = x0.a(this.zze);
        return x0VarA == null ? x0.UNKNOWN_MATCH_TYPE : x0VarA;
    }

    public final boolean y() {
        return (this.zza & 2) != 0;
    }

    public final String z() {
        return this.zzf;
    }
}
