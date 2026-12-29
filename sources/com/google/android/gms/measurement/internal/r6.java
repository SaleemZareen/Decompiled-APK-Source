package com.google.android.gms.measurement.internal;

import android.app.Application;
import android.content.Context;
import android.content.SharedPreferences;
import android.os.Build;
import android.os.Bundle;
import android.os.Parcelable;
import android.text.TextUtils;
import com.google.android.gms.internal.measurement.ja;
import com.google.android.gms.internal.measurement.pb;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.TreeSet;
import java.util.concurrent.CopyOnWriteArraySet;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@18.0.2 */
/* JADX INFO: loaded from: classes.dex */
public final class r6 extends c4 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    protected q6 f7047c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private p5 f7048d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final Set<q5> f7049e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private boolean f7050f;
    private final AtomicReference<String> g;
    private final Object h;
    private f i;
    private int j;
    private final AtomicLong k;
    private long l;
    private int m;
    final x9 n;
    protected boolean o;
    private final o9 p;

    protected r6(o4 o4Var) {
        super(o4Var);
        this.f7049e = new CopyOnWriteArraySet();
        this.h = new Object();
        this.o = true;
        this.p = new g6(this);
        this.g = new AtomicReference<>();
        this.i = new f(null, null);
        this.j = 100;
        this.l = -1L;
        this.m = 100;
        this.k = new AtomicLong(0L);
        this.n = new x9(o4Var);
    }

    static /* synthetic */ void J(r6 r6Var, f fVar, int i, long j, boolean z, boolean z2) {
        r6Var.h();
        r6Var.j();
        if (j <= r6Var.l && f.m(r6Var.m, i)) {
            r6Var.f6902a.a().u().b("Dropped out-of-date consent setting, proposed settings", fVar);
            return;
        }
        z3 z3VarA = r6Var.f6902a.A();
        com.google.android.gms.internal.measurement.o9.a();
        if (z3VarA.f6902a.z().w(null, x2.w0)) {
            o4 o4Var = z3VarA.f6902a;
            z3VarA.h();
            if (z3VarA.s(i)) {
                SharedPreferences.Editor editorEdit = z3VarA.p().edit();
                editorEdit.putString("consent_settings", fVar.d());
                editorEdit.putInt("consent_source", i);
                editorEdit.apply();
                r6Var.l = j;
                r6Var.m = i;
                r6Var.f6902a.R().J(z);
                if (z2) {
                    r6Var.f6902a.R().T(new AtomicReference<>());
                    return;
                }
                return;
            }
        }
        r6Var.f6902a.a().u().b("Lower precedence consent source ignored, proposed source", Integer.valueOf(i));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void L(Boolean bool, boolean z) {
        h();
        j();
        this.f6902a.a().v().b("Setting app measurement enabled (FE)", bool);
        this.f6902a.A().q(bool);
        com.google.android.gms.internal.measurement.o9.a();
        e eVarZ = this.f6902a.z();
        w2<Boolean> w2Var = x2.w0;
        if (eVarZ.w(null, w2Var) && z) {
            z3 z3VarA = this.f6902a.A();
            com.google.android.gms.internal.measurement.o9.a();
            if (z3VarA.f6902a.z().w(null, w2Var)) {
                o4 o4Var = z3VarA.f6902a;
                z3VarA.h();
                SharedPreferences.Editor editorEdit = z3VarA.p().edit();
                if (bool != null) {
                    editorEdit.putBoolean("measurement_enabled_from_api", bool.booleanValue());
                } else {
                    editorEdit.remove("measurement_enabled_from_api");
                }
                editorEdit.apply();
            }
        }
        com.google.android.gms.internal.measurement.o9.a();
        if (this.f6902a.z().w(null, w2Var) && !this.f6902a.n() && (bool == null || bool.booleanValue())) {
            return;
        }
        M();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void M() {
        h();
        String strA = this.f6902a.A().r.a();
        if (strA != null) {
            if ("unset".equals(strA)) {
                p("app", "_npa", null, this.f6902a.b().a());
            } else {
                p("app", "_npa", Long.valueOf(true != "true".equals(strA) ? 0L : 1L), this.f6902a.b().a());
            }
        }
        if (!this.f6902a.k() || !this.o) {
            this.f6902a.a().v().a("Updating Scion state (FE)");
            this.f6902a.R().I();
            return;
        }
        this.f6902a.a().v().a("Recording app launch after enabling measurement for the first time (FE)");
        u();
        ja.a();
        if (this.f6902a.z().w(null, x2.p0)) {
            this.f6902a.C().f7107d.a();
        }
        com.google.android.gms.internal.measurement.da.a();
        if (this.f6902a.z().w(null, x2.s0)) {
            d4 d4VarD = this.f6902a.D();
            com.google.android.gms.common.internal.p.k(d4VarD);
            if (d4VarD.f6812a.A().k.a() <= 0) {
                d4VarD.a(d4VarD.f6812a.f().getPackageName());
            }
        }
        this.f6902a.d().r(new v5(this));
    }

    public final void A(Bundle bundle, long j) {
        com.google.android.gms.common.internal.p.k(bundle);
        Bundle bundle2 = new Bundle(bundle);
        if (!TextUtils.isEmpty(bundle2.getString("app_id"))) {
            this.f6902a.a().r().a("Package name should be null when calling setConditionalUserProperty");
        }
        bundle2.remove("app_id");
        com.google.android.gms.common.internal.p.k(bundle2);
        l5.b(bundle2, "app_id", String.class, null);
        l5.b(bundle2, "origin", String.class, null);
        l5.b(bundle2, "name", String.class, null);
        l5.b(bundle2, "value", Object.class, null);
        l5.b(bundle2, "trigger_event_name", String.class, null);
        l5.b(bundle2, "trigger_timeout", Long.class, 0L);
        l5.b(bundle2, "timed_out_event_name", String.class, null);
        l5.b(bundle2, "timed_out_event_params", Bundle.class, null);
        l5.b(bundle2, "triggered_event_name", String.class, null);
        l5.b(bundle2, "triggered_event_params", Bundle.class, null);
        l5.b(bundle2, "time_to_live", Long.class, 0L);
        l5.b(bundle2, "expired_event_name", String.class, null);
        l5.b(bundle2, "expired_event_params", Bundle.class, null);
        com.google.android.gms.common.internal.p.g(bundle2.getString("name"));
        com.google.android.gms.common.internal.p.g(bundle2.getString("origin"));
        com.google.android.gms.common.internal.p.k(bundle2.get("value"));
        bundle2.putLong("creation_timestamp", j);
        String string = bundle2.getString("name");
        Object obj = bundle2.get("value");
        if (this.f6902a.G().p0(string) != 0) {
            this.f6902a.a().o().b("Invalid conditional user property name", this.f6902a.H().r(string));
            return;
        }
        if (this.f6902a.G().x(string, obj) != 0) {
            this.f6902a.a().o().c("Invalid conditional user property value", this.f6902a.H().r(string), obj);
            return;
        }
        Object objY = this.f6902a.G().y(string, obj);
        if (objY == null) {
            this.f6902a.a().o().c("Unable to normalize conditional user property value", this.f6902a.H().r(string), obj);
            return;
        }
        l5.a(bundle2, objY);
        long j2 = bundle2.getLong("trigger_timeout");
        if (!TextUtils.isEmpty(bundle2.getString("trigger_event_name"))) {
            this.f6902a.z();
            if (j2 > 15552000000L || j2 < 1) {
                this.f6902a.a().o().c("Invalid conditional user property timeout", this.f6902a.H().r(string), Long.valueOf(j2));
                return;
            }
        }
        long j3 = bundle2.getLong("time_to_live");
        this.f6902a.z();
        if (j3 > 15552000000L || j3 < 1) {
            this.f6902a.a().o().c("Invalid conditional user property time to live", this.f6902a.H().r(string), Long.valueOf(j3));
        } else {
            this.f6902a.d().r(new a6(this, bundle2));
        }
    }

    public final void B(String str, String str2, Bundle bundle) {
        long jA = this.f6902a.b().a();
        com.google.android.gms.common.internal.p.g(str);
        Bundle bundle2 = new Bundle();
        bundle2.putString("name", str);
        bundle2.putLong("creation_timestamp", jA);
        if (str2 != null) {
            bundle2.putString("expired_event_name", str2);
            bundle2.putBundle("expired_event_params", bundle);
        }
        this.f6902a.d().r(new b6(this, bundle2));
    }

    public final ArrayList<Bundle> C(String str, String str2) {
        if (this.f6902a.d().o()) {
            this.f6902a.a().o().a("Cannot get conditional user properties from analytics worker thread");
            return new ArrayList<>(0);
        }
        this.f6902a.e();
        if (fa.a()) {
            this.f6902a.a().o().a("Cannot get conditional user properties from main thread");
            return new ArrayList<>(0);
        }
        AtomicReference atomicReference = new AtomicReference();
        this.f6902a.d().s(atomicReference, 5000L, "get conditional user properties", new e6(this, atomicReference, null, str, str2));
        List list = (List) atomicReference.get();
        if (list != null) {
            return p9.Y(list);
        }
        this.f6902a.a().o().b("Timed out waiting for get conditional user properties", null);
        return new ArrayList<>();
    }

    public final Map<String, Object> D(String str, String str2, boolean z) {
        if (this.f6902a.d().o()) {
            this.f6902a.a().o().a("Cannot get user properties from analytics worker thread");
            return Collections.emptyMap();
        }
        this.f6902a.e();
        if (fa.a()) {
            this.f6902a.a().o().a("Cannot get user properties from main thread");
            return Collections.emptyMap();
        }
        AtomicReference atomicReference = new AtomicReference();
        this.f6902a.d().s(atomicReference, 5000L, "get user properties", new f6(this, atomicReference, null, str, str2, z));
        List<zzkg> list = (List) atomicReference.get();
        if (list == null) {
            this.f6902a.a().o().b("Timed out waiting for handle get user properties, includeInternal", Boolean.valueOf(z));
            return Collections.emptyMap();
        }
        a.e.a aVar = new a.e.a(list.size());
        for (zzkg zzkgVar : list) {
            Object objW1 = zzkgVar.W1();
            if (objW1 != null) {
                aVar.put(zzkgVar.g, objW1);
            }
        }
        return aVar;
    }

    public final String E() {
        y6 y6VarW = this.f6902a.Q().w();
        if (y6VarW != null) {
            return y6VarW.f7159a;
        }
        return null;
    }

    public final String F() {
        y6 y6VarW = this.f6902a.Q().w();
        if (y6VarW != null) {
            return y6VarW.f7160b;
        }
        return null;
    }

    public final String G() {
        if (this.f6902a.L() != null) {
            return this.f6902a.L();
        }
        try {
            pb.a();
            return this.f6902a.z().w(null, x2.B0) ? x6.b(this.f6902a.f(), "google_app_id", this.f6902a.P()) : x6.a(this.f6902a.f(), "google_app_id");
        } catch (IllegalStateException e2) {
            this.f6902a.a().o().b("getGoogleAppId failed with exception", e2);
            return null;
        }
    }

    final /* synthetic */ void H(Bundle bundle) {
        if (bundle == null) {
            this.f6902a.A().B.b(new Bundle());
            return;
        }
        Bundle bundleA = this.f6902a.A().B.a();
        for (String str : bundle.keySet()) {
            Object obj = bundle.get(str);
            if (obj != null && !(obj instanceof String) && !(obj instanceof Long) && !(obj instanceof Double)) {
                if (this.f6902a.G().s0(obj)) {
                    this.f6902a.G().A(this.p, null, 27, null, null, 0);
                }
                this.f6902a.a().t().c("Invalid default event parameter type. Name, value", str, obj);
            } else if (p9.F(str)) {
                this.f6902a.a().t().b("Invalid default event parameter name. Name", str);
            } else if (obj == null) {
                bundleA.remove(str);
            } else {
                p9 p9VarG = this.f6902a.G();
                this.f6902a.z();
                if (p9VarG.t0("param", str, 100, obj)) {
                    this.f6902a.G().z(bundleA, str, obj);
                }
            }
        }
        this.f6902a.G();
        int iM = this.f6902a.z().m();
        if (bundleA.size() > iM) {
            int i = 0;
            for (String str2 : new TreeSet(bundleA.keySet())) {
                i++;
                if (i > iM) {
                    bundleA.remove(str2);
                }
            }
            this.f6902a.G().A(this.p, null, 26, null, null, 0);
            this.f6902a.a().t().a("Too many default event parameters set. Discarding beyond event parameter limit");
        }
        this.f6902a.A().B.b(bundleA);
        this.f6902a.R().o(bundleA);
    }

    public final void N() {
        if (!(this.f6902a.f().getApplicationContext() instanceof Application) || this.f7047c == null) {
            return;
        }
        ((Application) this.f6902a.f().getApplicationContext()).unregisterActivityLifecycleCallbacks(this.f7047c);
    }

    public final Boolean O() {
        AtomicReference atomicReference = new AtomicReference();
        return (Boolean) this.f6902a.d().s(atomicReference, 15000L, "boolean test flag value", new c6(this, atomicReference));
    }

    public final String P() {
        AtomicReference atomicReference = new AtomicReference();
        return (String) this.f6902a.d().s(atomicReference, 15000L, "String test flag value", new h6(this, atomicReference));
    }

    public final Long Q() {
        AtomicReference atomicReference = new AtomicReference();
        return (Long) this.f6902a.d().s(atomicReference, 15000L, "long test flag value", new i6(this, atomicReference));
    }

    public final Integer R() {
        AtomicReference atomicReference = new AtomicReference();
        return (Integer) this.f6902a.d().s(atomicReference, 15000L, "int test flag value", new j6(this, atomicReference));
    }

    public final Double S() {
        AtomicReference atomicReference = new AtomicReference();
        return (Double) this.f6902a.d().s(atomicReference, 15000L, "double test flag value", new k6(this, atomicReference));
    }

    public final void T(Boolean bool) {
        j();
        this.f6902a.d().r(new l6(this, bool));
    }

    public final void U(Bundle bundle, int i, long j) {
        com.google.android.gms.internal.measurement.o9.a();
        if (this.f6902a.z().w(null, x2.w0)) {
            j();
            String strA = f.a(bundle);
            if (strA != null) {
                this.f6902a.a().t().b("Ignoring invalid consent setting", strA);
                this.f6902a.a().t().a("Valid consent values are 'granted', 'denied'");
            }
            V(f.b(bundle), i, j);
        }
    }

    /* JADX WARN: Code duplicated, block: B:23:0x005d A[Catch: all -> 0x00f3, TryCatch #0 {, blocks: (B:21:0x0053, B:23:0x005d, B:25:0x0069, B:28:0x0072, B:30:0x0081), top: B:53:0x0053 }] */
    /* JADX WARN: Code duplicated, block: B:29:0x007f  */
    /* JADX WARN: Code duplicated, block: B:32:0x0084  */
    /* JADX WARN: Code duplicated, block: B:34:0x0094  */
    /* JADX WARN: Code duplicated, block: B:36:0x009c  */
    /* JADX WARN: Code duplicated, block: B:38:0x00a8  */
    /* JADX WARN: Code duplicated, block: B:40:0x00ac A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:42:0x00af  */
    /* JADX WARN: Code duplicated, block: B:47:0x00d9  */
    /* JADX WARN: Code duplicated, block: B:53:0x0053 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code restructure failed: missing block: B:40:0x00ac, code lost:
    
        if (r6 == 20) goto L43;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void V(com.google.android.gms.measurement.internal.f r16, int r17, long r18) {
        /*
            Method dump skipped, instruction units count: 247
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.measurement.internal.r6.V(com.google.android.gms.measurement.internal.f, int, long):void");
    }

    final void W(f fVar) {
        h();
        boolean z = (fVar.h() && fVar.f()) || this.f6902a.R().v();
        if (z != this.f6902a.n()) {
            this.f6902a.m(z);
            z3 z3VarA = this.f6902a.A();
            com.google.android.gms.internal.measurement.o9.a();
            Boolean boolValueOf = null;
            if (z3VarA.f6902a.z().w(null, x2.w0)) {
                o4 o4Var = z3VarA.f6902a;
                z3VarA.h();
                if (z3VarA.p().contains("measurement_enabled_from_api")) {
                    boolValueOf = Boolean.valueOf(z3VarA.p().getBoolean("measurement_enabled_from_api", true));
                }
            }
            if (!z || boolValueOf == null || boolValueOf.booleanValue()) {
                L(Boolean.valueOf(z), false);
            }
        }
    }

    public final void X(String str, String str2, Bundle bundle) {
        a0(str, str2, bundle, true, true, this.f6902a.b().a());
    }

    final void Y(String str, String str2, long j, Bundle bundle) {
        h();
        Z(str, str2, j, bundle, true, this.f7048d == null || p9.F(str2), false, null);
    }

    protected final void Z(String str, String str2, long j, Bundle bundle, boolean z, boolean z2, boolean z3, String str3) {
        boolean z4;
        String str4;
        String str5;
        Bundle[] bundleArr;
        com.google.android.gms.common.internal.p.g(str);
        com.google.android.gms.common.internal.p.k(bundle);
        h();
        j();
        if (!this.f6902a.k()) {
            this.f6902a.a().v().a("Event not sent since app measurement is disabled");
            return;
        }
        List<String> listV = this.f6902a.c().v();
        if (listV != null && !listV.contains(str2)) {
            this.f6902a.a().v().c("Dropping non-safelisted event. event name, origin", str2, str);
            return;
        }
        if (!this.f7050f) {
            this.f7050f = true;
            try {
                try {
                    (!this.f6902a.O() ? Class.forName("com.google.android.gms.tagmanager.TagManagerService", true, this.f6902a.f().getClassLoader()) : Class.forName("com.google.android.gms.tagmanager.TagManagerService")).getDeclaredMethod("initialize", Context.class).invoke(null, this.f6902a.f());
                } catch (Exception e2) {
                    this.f6902a.a().r().b("Failed to invoke Tag Manager's initialize() method", e2);
                }
            } catch (ClassNotFoundException unused) {
                this.f6902a.a().u().a("Tag Manager is not found and thus will not be used");
            }
        }
        if (this.f6902a.z().w(null, x2.d0) && "_cmp".equals(str2) && bundle.containsKey("gclid")) {
            this.f6902a.e();
            p("auto", "_lgclid", bundle.getString("gclid"), this.f6902a.b().a());
        }
        this.f6902a.e();
        if (z && p9.M(str2)) {
            this.f6902a.G().v(bundle, this.f6902a.A().B.a());
        }
        if (z3) {
            this.f6902a.e();
            if (!"_iap".equals(str2)) {
                p9 p9VarG = this.f6902a.G();
                int i = 2;
                if (p9VarG.k0("event", str2)) {
                    if (p9VarG.m0("event", m5.f6964a, m5.f6965b, str2)) {
                        p9VarG.f6902a.z();
                        if (p9VarG.n0("event", 40, str2)) {
                            i = 0;
                        }
                    } else {
                        i = 13;
                    }
                }
                if (i != 0) {
                    this.f6902a.a().q().b("Invalid public event name. Event will not be logged (FE)", this.f6902a.H().p(str2));
                    p9 p9VarG2 = this.f6902a.G();
                    this.f6902a.z();
                    this.f6902a.G().A(this.p, null, i, "_ev", p9VarG2.q(str2, 40, true), str2 != null ? str2.length() : 0);
                    return;
                }
            }
        }
        this.f6902a.e();
        y6 y6VarS = this.f6902a.Q().s(false);
        if (y6VarS != null && !bundle.containsKey("_sc")) {
            y6VarS.f7162d = true;
        }
        g7.x(y6VarS, bundle, z && z3);
        boolean zEquals = "am".equals(str);
        boolean zF = p9.F(str2);
        if (!z || this.f7048d == null || zF) {
            z4 = zEquals;
        } else {
            if (!zEquals) {
                this.f6902a.a().v().c("Passing event to registered event handler (FE)", this.f6902a.H().p(str2), this.f6902a.H().s(bundle));
                com.google.android.gms.common.internal.p.k(this.f7048d);
                this.f7048d.a(str, str2, bundle, j);
                return;
            }
            z4 = true;
        }
        if (this.f6902a.q()) {
            int iO0 = this.f6902a.G().o0(str2);
            if (iO0 != 0) {
                this.f6902a.a().q().b("Invalid event name. Event will not be logged (FE)", this.f6902a.H().p(str2));
                p9 p9VarG3 = this.f6902a.G();
                this.f6902a.z();
                this.f6902a.G().A(this.p, str3, iO0, "_ev", p9VarG3.q(str2, 40, true), str2 != null ? str2.length() : 0);
                return;
            }
            String str6 = "_o";
            Bundle bundleT = this.f6902a.G().t(str3, str2, bundle, com.google.android.gms.common.util.g.b("_o", "_sn", "_sc", "_si"), z3);
            com.google.android.gms.common.internal.p.k(bundleT);
            if (bundleT.containsKey("_sc") && bundleT.containsKey("_si")) {
                bundleT.getString("_sn");
                bundleT.getString("_sc");
                Long.valueOf(bundleT.getLong("_si")).longValue();
            }
            this.f6902a.e();
            if (this.f6902a.Q().s(false) == null || !"_ae".equals(str2)) {
                str4 = "_ae";
            } else {
                t8 t8Var = this.f6902a.C().f7108e;
                long jB = t8Var.f7077d.f6902a.b().b();
                str4 = "_ae";
                long j2 = jB - t8Var.f7075b;
                t8Var.f7075b = jB;
                if (j2 > 0) {
                    this.f6902a.G().Q(bundleT, j2);
                }
            }
            com.google.android.gms.internal.measurement.x9.a();
            if (!this.f6902a.z().w(null, x2.o0)) {
                str5 = str4;
            } else if ("auto".equals(str) || !"_ssr".equals(str2)) {
                str5 = str4;
                if (str5.equals(str2)) {
                    String strA = this.f6902a.G().f6902a.A().y.a();
                    if (!TextUtils.isEmpty(strA)) {
                        bundleT.putString("_ffr", strA);
                    }
                }
            } else {
                p9 p9VarG4 = this.f6902a.G();
                String string = bundleT.getString("_ffr");
                if (com.google.android.gms.common.util.o.b(string)) {
                    string = null;
                } else if (string != null) {
                    string = string.trim();
                }
                if (p9.G(string, p9VarG4.f6902a.A().y.a())) {
                    p9VarG4.f6902a.a().v().a("Not logging duplicate session_start_with_rollout event");
                    return;
                } else {
                    p9VarG4.f6902a.A().y.b(string);
                    str5 = str4;
                }
            }
            ArrayList arrayList = new ArrayList();
            arrayList.add(bundleT);
            this.f6902a.G().h0().nextLong();
            if (this.f6902a.A().t.a() > 0 && this.f6902a.A().w(j) && this.f6902a.A().v.a()) {
                this.f6902a.a().w().a("Current session is expired, remove the session number, ID, and engagement time");
                p("auto", "_sid", null, this.f6902a.b().a());
                p("auto", "_sno", null, this.f6902a.b().a());
                p("auto", "_se", null, this.f6902a.b().a());
            }
            if (bundleT.getLong("extend_session", 0L) == 1) {
                this.f6902a.a().w().a("EXTEND_SESSION param attached: initiate a new session or extend the current active session");
                this.f6902a.C().f7107d.b(j, true);
            }
            ArrayList arrayList2 = new ArrayList(bundleT.keySet());
            Collections.sort(arrayList2);
            int size = arrayList2.size();
            for (int i2 = 0; i2 < size; i2++) {
                String str7 = (String) arrayList2.get(i2);
                if (str7 != null) {
                    this.f6902a.G();
                    Object obj = bundleT.get(str7);
                    if (obj instanceof Bundle) {
                        bundleArr = new Bundle[]{(Bundle) obj};
                    } else if (obj instanceof Parcelable[]) {
                        Parcelable[] parcelableArr = (Parcelable[]) obj;
                        bundleArr = (Bundle[]) Arrays.copyOf(parcelableArr, parcelableArr.length, Bundle[].class);
                    } else if (obj instanceof ArrayList) {
                        ArrayList arrayList3 = (ArrayList) obj;
                        bundleArr = (Bundle[]) arrayList3.toArray(new Bundle[arrayList3.size()]);
                    } else {
                        bundleArr = null;
                    }
                    if (bundleArr != null) {
                        bundleT.putParcelableArray(str7, bundleArr);
                    }
                }
            }
            int i3 = 0;
            while (i3 < arrayList.size()) {
                ArrayList arrayList4 = arrayList;
                Bundle bundleI = (Bundle) arrayList4.get(i3);
                String str8 = i3 != 0 ? "_ep" : str2;
                bundleI.putString(str6, str);
                if (z2) {
                    bundleI = this.f6902a.G().I(bundleI);
                }
                Bundle bundle2 = bundleI;
                String str9 = str6;
                this.f6902a.R().L(new zzas(str8, new zzaq(bundle2), str, j), str3);
                if (!z4) {
                    Iterator<q5> it = this.f7049e.iterator();
                    while (it.hasNext()) {
                        it.next().a(str, str2, new Bundle(bundle2), j);
                    }
                }
                i3++;
                str6 = str9;
                arrayList = arrayList4;
            }
            this.f6902a.e();
            if (this.f6902a.Q().s(false) == null || !str5.equals(str2)) {
                return;
            }
            this.f6902a.C().f7108e.d(true, true, this.f6902a.b().b());
        }
    }

    public final void a0(String str, String str2, Bundle bundle, boolean z, boolean z2, long j) {
        String str3 = str == null ? "app" : str;
        Bundle bundle2 = bundle == null ? new Bundle() : bundle;
        if (this.f6902a.z().w(null, x2.u0) && p9.G(str2, "screen_view")) {
            this.f6902a.Q().u(bundle2, j);
            return;
        }
        b0(str3, str2, j, bundle2, z2, !z2 || this.f7048d == null || p9.F(str2), !z, null);
    }

    protected final void b0(String str, String str2, long j, Bundle bundle, boolean z, boolean z2, boolean z3, String str3) {
        Bundle bundle2 = new Bundle(bundle);
        for (String str4 : bundle2.keySet()) {
            Object obj = bundle2.get(str4);
            if (obj instanceof Bundle) {
                bundle2.putBundle(str4, new Bundle((Bundle) obj));
            } else {
                int i = 0;
                if (obj instanceof Parcelable[]) {
                    Parcelable[] parcelableArr = (Parcelable[]) obj;
                    while (i < parcelableArr.length) {
                        Parcelable parcelable = parcelableArr[i];
                        if (parcelable instanceof Bundle) {
                            parcelableArr[i] = new Bundle((Bundle) parcelable);
                        }
                        i++;
                    }
                } else if (obj instanceof List) {
                    List list = (List) obj;
                    while (i < list.size()) {
                        Object obj2 = list.get(i);
                        if (obj2 instanceof Bundle) {
                            list.set(i, new Bundle((Bundle) obj2));
                        }
                        i++;
                    }
                }
            }
        }
        this.f6902a.d().r(new x5(this, str, str2, j, bundle2, z, z2, z3, str3));
    }

    public final void c0(String str, String str2, Object obj, boolean z) {
        d0("auto", str2, obj, true, this.f6902a.b().a());
    }

    /* JADX WARN: Code duplicated, block: B:11:0x002c  */
    public final void d0(String str, String str2, Object obj, boolean z, long j) {
        int iP0;
        String str3 = str == null ? "app" : str;
        if (z) {
            iP0 = this.f6902a.G().p0(str2);
        } else {
            p9 p9VarG = this.f6902a.G();
            if (!p9VarG.k0("user property", str2)) {
                iP0 = 6;
            } else if (p9VarG.m0("user property", o5.f7009a, null, str2)) {
                p9VarG.f6902a.z();
                if (p9VarG.n0("user property", 24, str2)) {
                    iP0 = 0;
                } else {
                    iP0 = 6;
                }
            } else {
                iP0 = 15;
            }
        }
        if (iP0 != 0) {
            p9 p9VarG2 = this.f6902a.G();
            this.f6902a.z();
            this.f6902a.G().A(this.p, null, iP0, "_ev", p9VarG2.q(str2, 24, true), str2 != null ? str2.length() : 0);
        } else {
            if (obj == null) {
                o(str3, str2, j, null);
                return;
            }
            int iX = this.f6902a.G().x(str2, obj);
            if (iX != 0) {
                p9 p9VarG3 = this.f6902a.G();
                this.f6902a.z();
                this.f6902a.G().A(this.p, null, iX, "_ev", p9VarG3.q(str2, 24, true), ((obj instanceof String) || (obj instanceof CharSequence)) ? String.valueOf(obj).length() : 0);
            } else {
                Object objY = this.f6902a.G().y(str2, obj);
                if (objY != null) {
                    o(str3, str2, j, objY);
                }
            }
        }
    }

    @Override // com.google.android.gms.measurement.internal.c4
    protected final boolean m() {
        return false;
    }

    final void o(String str, String str2, long j, Object obj) {
        this.f6902a.d().r(new y5(this, str, str2, obj, j));
    }

    /* JADX WARN: Code duplicated, block: B:16:0x0052 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:17:0x0054  */
    /* JADX WARN: Code duplicated, block: B:19:0x0064  */
    final void p(String str, String str2, Object obj, long j) {
        String str3;
        Object obj2;
        Object obj3;
        com.google.android.gms.common.internal.p.g(str);
        com.google.android.gms.common.internal.p.g(str2);
        h();
        j();
        if ("allow_personalized_ads".equals(str2)) {
            if (obj instanceof String) {
                String str4 = (String) obj;
                if (!TextUtils.isEmpty(str4)) {
                    Long lValueOf = Long.valueOf(true != "false".equals(str4.toLowerCase(Locale.ENGLISH)) ? 0L : 1L);
                    this.f6902a.A().r.b(lValueOf.longValue() == 1 ? "true" : "false");
                    obj3 = lValueOf;
                } else if (obj == null) {
                    this.f6902a.A().r.b("unset");
                    obj3 = obj;
                } else {
                    str3 = str2;
                    obj2 = obj;
                }
            } else if (obj == null) {
                this.f6902a.A().r.b("unset");
                obj3 = obj;
            } else {
                str3 = str2;
                obj2 = obj;
            }
            obj2 = obj3;
            str3 = "_npa";
        } else {
            str3 = str2;
            obj2 = obj;
        }
        if (!this.f6902a.k()) {
            this.f6902a.a().w().a("User property not set since app measurement is disabled");
        } else if (this.f6902a.q()) {
            this.f6902a.R().R(new zzkg(str3, j, obj2, str));
        }
    }

    public final String q() {
        return this.g.get();
    }

    final void r(String str) {
        this.g.set(str);
    }

    public final void s(long j) {
        this.g.set(null);
        this.f6902a.d().r(new z5(this, j));
    }

    final void t(long j, boolean z) {
        h();
        j();
        this.f6902a.a().v().a("Resetting analytics data (FE)");
        v8 v8VarC = this.f6902a.C();
        v8VarC.h();
        u8 u8Var = v8VarC.f7107d;
        v8VarC.f7108e.c();
        boolean zK = this.f6902a.k();
        z3 z3VarA = this.f6902a.A();
        z3VarA.j.b(j);
        if (!TextUtils.isEmpty(z3VarA.f6902a.A().y.a())) {
            z3VarA.y.b(null);
        }
        ja.a();
        e eVarZ = z3VarA.f6902a.z();
        w2<Boolean> w2Var = x2.p0;
        if (eVarZ.w(null, w2Var)) {
            z3VarA.t.b(0L);
        }
        if (!z3VarA.f6902a.z().A()) {
            z3VarA.u(!zK);
        }
        z3VarA.z.b(null);
        z3VarA.A.b(0L);
        z3VarA.B.b(null);
        if (z) {
            this.f6902a.R().S();
        }
        ja.a();
        if (this.f6902a.z().w(null, w2Var)) {
            this.f6902a.C().f7107d.a();
        }
        this.o = !zK;
    }

    public final void u() {
        h();
        j();
        if (this.f6902a.q()) {
            if (this.f6902a.z().w(null, x2.c0)) {
                e eVarZ = this.f6902a.z();
                eVarZ.f6902a.e();
                Boolean boolY = eVarZ.y("google_analytics_deferred_deep_link_enabled");
                if (boolY != null && boolY.booleanValue()) {
                    this.f6902a.a().v().a("Deferred Deep Link feature enabled.");
                    this.f6902a.d().r(new Runnable(this) { // from class: com.google.android.gms.measurement.internal.t5

                        /* JADX INFO: renamed from: f, reason: collision with root package name */
                        private final r6 f7071f;

                        {
                            this.f7071f = this;
                        }

                        @Override // java.lang.Runnable
                        public final void run() {
                            r6 r6Var = this.f7071f;
                            r6Var.h();
                            if (r6Var.f6902a.A().w.a()) {
                                r6Var.f6902a.a().v().a("Deferred Deep Link already retrieved. Not fetching again.");
                                return;
                            }
                            long jA = r6Var.f6902a.A().x.a();
                            r6Var.f6902a.A().x.b(1 + jA);
                            r6Var.f6902a.z();
                            if (jA < 5) {
                                r6Var.f6902a.r();
                            } else {
                                r6Var.f6902a.a().r().a("Permanently failed to retrieve Deferred Deep Link. Reached maximum retries.");
                                r6Var.f6902a.A().w.b(true);
                            }
                        }
                    });
                }
            }
            this.f6902a.R().V();
            this.o = false;
            z3 z3VarA = this.f6902a.A();
            z3VarA.h();
            String string = z3VarA.p().getString("previous_os_version", null);
            z3VarA.f6902a.S().l();
            String str = Build.VERSION.RELEASE;
            if (!TextUtils.isEmpty(str) && !str.equals(string)) {
                SharedPreferences.Editor editorEdit = z3VarA.p().edit();
                editorEdit.putString("previous_os_version", str);
                editorEdit.apply();
            }
            if (TextUtils.isEmpty(string)) {
                return;
            }
            this.f6902a.S().l();
            if (string.equals(str)) {
                return;
            }
            Bundle bundle = new Bundle();
            bundle.putString("_po", string);
            X("auto", "_ou", bundle);
        }
    }

    public final void v(p5 p5Var) {
        p5 p5Var2;
        h();
        j();
        if (p5Var != null && p5Var != (p5Var2 = this.f7048d)) {
            com.google.android.gms.common.internal.p.o(p5Var2 == null, "EventInterceptor already set.");
        }
        this.f7048d = p5Var;
    }

    public final void w(q5 q5Var) {
        j();
        com.google.android.gms.common.internal.p.k(q5Var);
        if (this.f7049e.add(q5Var)) {
            return;
        }
        this.f6902a.a().r().a("OnEventListener already registered");
    }

    public final void x(q5 q5Var) {
        j();
        com.google.android.gms.common.internal.p.k(q5Var);
        if (this.f7049e.remove(q5Var)) {
            return;
        }
        this.f6902a.a().r().a("OnEventListener had not been registered");
    }

    public final int y(String str) {
        com.google.android.gms.common.internal.p.g(str);
        this.f6902a.z();
        return 25;
    }

    public final void z(Bundle bundle) {
        A(bundle, this.f6902a.b().a());
    }
}
