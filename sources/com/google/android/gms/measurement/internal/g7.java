package com.google.android.gms.measurement.internal;

import android.app.Activity;
import android.os.Bundle;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import me.zhanghai.android.materialprogressbar.BuildConfig;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@18.0.2 */
/* JADX INFO: loaded from: classes.dex */
public final class g7 extends c4 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private volatile y6 f6869c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private y6 f6870d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    protected y6 f6871e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final Map<Activity, y6> f6872f;
    private Activity g;
    private volatile boolean h;
    private volatile y6 i;
    private y6 j;
    private boolean k;
    private final Object l;
    private String m;

    public g7(o4 o4Var) {
        super(o4Var);
        this.l = new Object();
        this.f6872f = new ConcurrentHashMap();
    }

    static /* synthetic */ void E(g7 g7Var, Bundle bundle, y6 y6Var, y6 y6Var2, long j) {
        bundle.remove("screen_name");
        bundle.remove("screen_class");
        g7Var.p(y6Var, y6Var2, j, true, g7Var.f6902a.G().t(null, "screen_view", bundle, null, true));
    }

    static /* synthetic */ y6 I(g7 g7Var, y6 y6Var) {
        g7Var.j = null;
        return null;
    }

    private final void o(Activity activity, y6 y6Var, boolean z) {
        y6 y6Var2;
        y6 y6Var3 = this.f6869c == null ? this.f6870d : this.f6869c;
        if (y6Var.f7160b == null) {
            y6Var2 = new y6(y6Var.f7159a, activity != null ? t(activity.getClass(), "Activity") : null, y6Var.f7161c, y6Var.f7163e, y6Var.f7164f);
        } else {
            y6Var2 = y6Var;
        }
        this.f6870d = this.f6869c;
        this.f6869c = y6Var2;
        this.f6902a.d().r(new a7(this, y6Var2, y6Var3, this.f6902a.b().b(), z));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:52:0x00e4  */
    public final void p(y6 y6Var, y6 y6Var2, long j, boolean z, Bundle bundle) {
        long j2;
        h();
        boolean z2 = false;
        if (z && this.f6871e != null) {
            z2 = true;
        }
        if (z2) {
            q(this.f6871e, true, j);
        }
        if (y6Var2 == null || y6Var2.f7161c != y6Var.f7161c || !p9.G(y6Var2.f7160b, y6Var.f7160b) || !p9.G(y6Var2.f7159a, y6Var.f7159a)) {
            Bundle bundle2 = new Bundle();
            e eVarZ = this.f6902a.z();
            w2<Boolean> w2Var = x2.u0;
            if (eVarZ.w(null, w2Var)) {
                bundle2 = bundle != null ? new Bundle(bundle) : new Bundle();
            }
            x(y6Var, bundle2, true);
            if (y6Var2 != null) {
                String str = y6Var2.f7159a;
                if (str != null) {
                    bundle2.putString("_pn", str);
                }
                String str2 = y6Var2.f7160b;
                if (str2 != null) {
                    bundle2.putString("_pc", str2);
                }
                bundle2.putLong("_pi", y6Var2.f7161c);
            }
            if (z2) {
                t8 t8Var = this.f6902a.C().f7108e;
                long j3 = j - t8Var.f7075b;
                t8Var.f7075b = j;
                if (j3 > 0) {
                    this.f6902a.G().Q(bundle2, j3);
                }
            }
            String str3 = "auto";
            if (this.f6902a.z().w(null, w2Var)) {
                if (!this.f6902a.z().C()) {
                    bundle2.putLong("_mst", 1L);
                }
                if (true == y6Var.f7163e) {
                    str3 = "app";
                }
            }
            if (this.f6902a.z().w(null, w2Var)) {
                long jA = this.f6902a.b().a();
                if (y6Var.f7163e) {
                    long j4 = y6Var.f7164f;
                    if (j4 != 0) {
                        j2 = j4;
                    } else {
                        j2 = jA;
                    }
                } else {
                    j2 = jA;
                }
                this.f6902a.F().Y(str3, "_vs", j2, bundle2);
            } else {
                r6 r6VarF = this.f6902a.F();
                o4 o4Var = r6VarF.f6902a;
                r6VarF.h();
                r6VarF.Y(str3, "_vs", r6VarF.f6902a.b().a(), bundle2);
            }
        }
        this.f6871e = y6Var;
        if (this.f6902a.z().w(null, x2.u0) && y6Var.f7163e) {
            this.j = y6Var;
        }
        this.f6902a.R().W(y6Var);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void q(y6 y6Var, boolean z, long j) {
        this.f6902a.g().k(this.f6902a.b().b());
        if (!this.f6902a.C().f7108e.d(y6Var != null && y6Var.f7162d, z, j) || y6Var == null) {
            return;
        }
        y6Var.f7162d = false;
    }

    private final y6 r(Activity activity) {
        com.google.android.gms.common.internal.p.k(activity);
        y6 y6Var = this.f6872f.get(activity);
        if (y6Var == null) {
            y6 y6Var2 = new y6(null, t(activity.getClass(), "Activity"), this.f6902a.G().g0());
            this.f6872f.put(activity, y6Var2);
            y6Var = y6Var2;
        }
        return (this.f6902a.z().w(null, x2.u0) && this.i != null) ? this.i : y6Var;
    }

    public static void x(y6 y6Var, Bundle bundle, boolean z) {
        if (y6Var != null) {
            if (!bundle.containsKey("_sc") || z) {
                String str = y6Var.f7159a;
                if (str != null) {
                    bundle.putString("_sn", str);
                } else {
                    bundle.remove("_sn");
                }
                String str2 = y6Var.f7160b;
                if (str2 != null) {
                    bundle.putString("_sc", str2);
                } else {
                    bundle.remove("_sc");
                }
                bundle.putLong("_si", y6Var.f7161c);
                return;
            }
            z = false;
        }
        if (y6Var == null && z) {
            bundle.remove("_sn");
            bundle.remove("_sc");
            bundle.remove("_si");
        }
    }

    public final void A(Activity activity) {
        if (this.f6902a.z().w(null, x2.u0)) {
            synchronized (this.l) {
                this.k = true;
                if (activity != this.g) {
                    synchronized (this.l) {
                        this.g = activity;
                        this.h = false;
                    }
                    if (this.f6902a.z().w(null, x2.t0) && this.f6902a.z().C()) {
                        this.i = null;
                        this.f6902a.d().r(new f7(this));
                    }
                }
            }
        }
        if (this.f6902a.z().w(null, x2.t0) && !this.f6902a.z().C()) {
            this.f6869c = this.i;
            this.f6902a.d().r(new b7(this));
        } else {
            o(activity, r(activity), false);
            a2 a2VarG = this.f6902a.g();
            a2VarG.f6902a.d().r(new z0(a2VarG, a2VarG.f6902a.b().b()));
        }
    }

    public final void B(Activity activity) {
        if (this.f6902a.z().w(null, x2.u0)) {
            synchronized (this.l) {
                this.k = false;
                this.h = true;
            }
        }
        long jB = this.f6902a.b().b();
        if (this.f6902a.z().w(null, x2.t0) && !this.f6902a.z().C()) {
            this.f6869c = null;
            this.f6902a.d().r(new c7(this, jB));
        } else {
            y6 y6VarR = r(activity);
            this.f6870d = this.f6869c;
            this.f6869c = null;
            this.f6902a.d().r(new d7(this, y6VarR, jB));
        }
    }

    public final void C(Activity activity, Bundle bundle) {
        y6 y6Var;
        if (!this.f6902a.z().C() || bundle == null || (y6Var = this.f6872f.get(activity)) == null) {
            return;
        }
        Bundle bundle2 = new Bundle();
        bundle2.putLong("id", y6Var.f7161c);
        bundle2.putString("name", y6Var.f7159a);
        bundle2.putString("referrer_name", y6Var.f7160b);
        bundle.putBundle("com.google.app_measurement.screen_service", bundle2);
    }

    public final void D(Activity activity) {
        synchronized (this.l) {
            if (activity == this.g) {
                this.g = null;
            }
        }
        if (this.f6902a.z().C()) {
            this.f6872f.remove(activity);
        }
    }

    @Override // com.google.android.gms.measurement.internal.c4
    protected final boolean m() {
        return false;
    }

    public final y6 s(boolean z) {
        j();
        h();
        if (!this.f6902a.z().w(null, x2.u0) || !z) {
            return this.f6871e;
        }
        y6 y6Var = this.f6871e;
        return y6Var != null ? y6Var : this.j;
    }

    final String t(Class<?> cls, String str) {
        String canonicalName = cls.getCanonicalName();
        if (canonicalName == null) {
            return "Activity";
        }
        String[] strArrSplit = canonicalName.split("\\.");
        int length = strArrSplit.length;
        String str2 = length > 0 ? strArrSplit[length - 1] : BuildConfig.FLAVOR;
        int length2 = str2.length();
        this.f6902a.z();
        if (length2 <= 100) {
            return str2;
        }
        this.f6902a.z();
        return str2.substring(0, 100);
    }

    /* JADX WARN: Code restructure failed: missing block: B:18:0x0050, code lost:
    
        if (r2 > 100) goto L19;
     */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x0082, code lost:
    
        if (r4 > 100) goto L28;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void u(android.os.Bundle r13, long r14) {
        /*
            Method dump skipped, instruction units count: 317
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.measurement.internal.g7.u(android.os.Bundle, long):void");
    }

    /* JADX WARN: Code restructure failed: missing block: B:27:0x0088, code lost:
    
        if (r1 <= 100) goto L31;
     */
    /* JADX WARN: Code restructure failed: missing block: B:35:0x00b4, code lost:
    
        if (r1 <= 100) goto L39;
     */
    @java.lang.Deprecated
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void v(android.app.Activity r4, java.lang.String r5, java.lang.String r6) {
        /*
            Method dump skipped, instruction units count: 253
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.measurement.internal.g7.v(android.app.Activity, java.lang.String, java.lang.String):void");
    }

    public final y6 w() {
        return this.f6869c;
    }

    public final void y(String str, y6 y6Var) {
        h();
        synchronized (this) {
            String str2 = this.m;
            if (str2 == null || str2.equals(str) || y6Var != null) {
                this.m = str;
            }
        }
    }

    public final void z(Activity activity, Bundle bundle) {
        Bundle bundle2;
        if (!this.f6902a.z().C() || bundle == null || (bundle2 = bundle.getBundle("com.google.app_measurement.screen_service")) == null) {
            return;
        }
        this.f6872f.put(activity, new y6(bundle2.getString("name"), bundle2.getString("referrer_name"), bundle2.getLong("id")));
    }
}
