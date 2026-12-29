package com.google.android.gms.measurement.internal;

import android.app.Application;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.content.pm.ResolveInfo;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.Pair;
import com.google.android.gms.internal.measurement.zzy;
import java.net.URL;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;
import me.zhanghai.android.materialprogressbar.BuildConfig;
import org.checkerframework.dataflow.qual.Pure;
import org.checkerframework.dataflow.qual.SideEffectFree;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@18.0.2 */
/* JADX INFO: loaded from: classes.dex */
public final class o4 implements k5 {
    private static volatile o4 I;
    private long A;
    private volatile Boolean B;
    protected Boolean C;
    protected Boolean D;
    private volatile boolean E;
    private int F;
    final long H;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Context f7003a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f7004b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final String f7005c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final String f7006d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final boolean f7007e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final fa f7008f;
    private final e g;
    private final z3 h;
    private final k3 i;
    private final l4 j;
    private final v8 k;
    private final p9 l;
    private final f3 m;
    private final com.google.android.gms.common.util.f n;
    private final g7 o;
    private final r6 p;
    private final a2 q;
    private final v6 r;
    private final String s;
    private e3 t;
    private g8 u;
    private m v;
    private c3 w;
    private d4 x;
    private Boolean z;
    private boolean y = false;
    private final AtomicInteger G = new AtomicInteger(0);

    o4(r5 r5Var) {
        Bundle bundle;
        com.google.android.gms.common.internal.p.k(r5Var);
        Context context = r5Var.f7041a;
        fa faVar = new fa(context);
        this.f7008f = faVar;
        v2.f7097a = faVar;
        this.f7003a = context;
        this.f7004b = r5Var.f7042b;
        this.f7005c = r5Var.f7043c;
        this.f7006d = r5Var.f7044d;
        this.f7007e = r5Var.h;
        this.B = r5Var.f7045e;
        this.s = r5Var.j;
        this.E = true;
        zzy zzyVar = r5Var.g;
        if (zzyVar != null && (bundle = zzyVar.l) != null) {
            Object obj = bundle.get("measurementEnabled");
            if (obj instanceof Boolean) {
                this.C = (Boolean) obj;
            }
            Object obj2 = zzyVar.l.get("measurementDeactivated");
            if (obj2 instanceof Boolean) {
                this.D = (Boolean) obj2;
            }
        }
        com.google.android.gms.internal.measurement.u3.b(context);
        com.google.android.gms.common.util.f fVarD = com.google.android.gms.common.util.i.d();
        this.n = fVarD;
        Long l = r5Var.i;
        this.H = l != null ? l.longValue() : fVarD.a();
        this.g = new e(this);
        z3 z3Var = new z3(this);
        z3Var.m();
        this.h = z3Var;
        k3 k3Var = new k3(this);
        k3Var.m();
        this.i = k3Var;
        p9 p9Var = new p9(this);
        p9Var.m();
        this.l = p9Var;
        f3 f3Var = new f3(this);
        f3Var.m();
        this.m = f3Var;
        this.q = new a2(this);
        g7 g7Var = new g7(this);
        g7Var.k();
        this.o = g7Var;
        r6 r6Var = new r6(this);
        r6Var.k();
        this.p = r6Var;
        v8 v8Var = new v8(this);
        v8Var.k();
        this.k = v8Var;
        v6 v6Var = new v6(this);
        v6Var.m();
        this.r = v6Var;
        l4 l4Var = new l4(this);
        l4Var.m();
        this.j = l4Var;
        zzy zzyVar2 = r5Var.g;
        boolean z = zzyVar2 == null || zzyVar2.g == 0;
        if (context.getApplicationContext() instanceof Application) {
            r6 r6VarF = F();
            if (r6VarF.f6902a.f7003a.getApplicationContext() instanceof Application) {
                Application application = (Application) r6VarF.f6902a.f7003a.getApplicationContext();
                if (r6VarF.f7047c == null) {
                    r6VarF.f7047c = new q6(r6VarF, null);
                }
                if (z) {
                    application.unregisterActivityLifecycleCallbacks(r6VarF.f7047c);
                    application.registerActivityLifecycleCallbacks(r6VarF.f7047c);
                    r6VarF.f6902a.a().w().a("Registered activity lifecycle callback");
                }
            }
        } else {
            a().r().a("Application context is not an Application");
        }
        l4Var.r(new n4(this, r5Var));
    }

    public static o4 h(Context context, zzy zzyVar, Long l) {
        Bundle bundle;
        if (zzyVar != null && (zzyVar.j == null || zzyVar.k == null)) {
            zzyVar = new zzy(zzyVar.f6528f, zzyVar.g, zzyVar.h, zzyVar.i, null, null, zzyVar.l, null);
        }
        com.google.android.gms.common.internal.p.k(context);
        com.google.android.gms.common.internal.p.k(context.getApplicationContext());
        if (I == null) {
            synchronized (o4.class) {
                if (I == null) {
                    I = new o4(new r5(context, zzyVar, l));
                }
            }
        } else if (zzyVar != null && (bundle = zzyVar.l) != null && bundle.containsKey("dataCollectionDefaultEnabled")) {
            com.google.android.gms.common.internal.p.k(I);
            I.B = Boolean.valueOf(zzyVar.l.getBoolean("dataCollectionDefaultEnabled"));
        }
        com.google.android.gms.common.internal.p.k(I);
        return I;
    }

    static /* synthetic */ void t(o4 o4Var, r5 r5Var) {
        o4Var.d().h();
        o4Var.g.l();
        m mVar = new m(o4Var);
        mVar.m();
        o4Var.v = mVar;
        c3 c3Var = new c3(o4Var, r5Var.f7046f);
        c3Var.k();
        o4Var.w = c3Var;
        e3 e3Var = new e3(o4Var);
        e3Var.k();
        o4Var.t = e3Var;
        g8 g8Var = new g8(o4Var);
        g8Var.k();
        o4Var.u = g8Var;
        o4Var.l.n();
        o4Var.h.n();
        o4Var.x = new d4(o4Var);
        o4Var.w.l();
        i3 i3VarU = o4Var.a().u();
        o4Var.g.p();
        i3VarU.b("App measurement initialized, version", 39000L);
        o4Var.a().u().a("To enable debug logging run: adb shell setprop log.tag.FA VERBOSE");
        String strP = c3Var.p();
        if (TextUtils.isEmpty(o4Var.f7004b)) {
            if (o4Var.G().H(strP)) {
                o4Var.a().u().a("Faster debug mode event logging enabled. To disable, run:\n  adb shell setprop debug.firebase.analytics.app .none.");
            } else {
                i3 i3VarU2 = o4Var.a().u();
                String strValueOf = String.valueOf(strP);
                i3VarU2.a(strValueOf.length() != 0 ? "To enable faster debug mode event logging run:\n  adb shell setprop debug.firebase.analytics.app ".concat(strValueOf) : new String("To enable faster debug mode event logging run:\n  adb shell setprop debug.firebase.analytics.app "));
            }
        }
        o4Var.a().v().a("Debug-level message logging enabled");
        if (o4Var.F != o4Var.G.get()) {
            o4Var.a().o().c("Not all components initialized", Integer.valueOf(o4Var.F), Integer.valueOf(o4Var.G.get()));
        }
        o4Var.y = true;
    }

    static final void u() {
        throw new IllegalStateException("Unexpected call on client side");
    }

    private static final void v(i5 i5Var) {
        if (i5Var == null) {
            throw new IllegalStateException("Component not created");
        }
    }

    private static final void w(c4 c4Var) {
        if (c4Var == null) {
            throw new IllegalStateException("Component not created");
        }
        if (c4Var.i()) {
            return;
        }
        String strValueOf = String.valueOf(c4Var.getClass());
        StringBuilder sb = new StringBuilder(String.valueOf(strValueOf).length() + 27);
        sb.append("Component not initialized: ");
        sb.append(strValueOf);
        throw new IllegalStateException(sb.toString());
    }

    private static final void x(j5 j5Var) {
        if (j5Var == null) {
            throw new IllegalStateException("Component not created");
        }
        if (j5Var.k()) {
            return;
        }
        String strValueOf = String.valueOf(j5Var.getClass());
        StringBuilder sb = new StringBuilder(String.valueOf(strValueOf).length() + 27);
        sb.append("Component not initialized: ");
        sb.append(strValueOf);
        throw new IllegalStateException(sb.toString());
    }

    @Pure
    public final z3 A() {
        v(this.h);
        return this.h;
    }

    public final k3 B() {
        k3 k3Var = this.i;
        if (k3Var == null || !k3Var.k()) {
            return null;
        }
        return this.i;
    }

    @Pure
    public final v8 C() {
        w(this.k);
        return this.k;
    }

    @SideEffectFree
    public final d4 D() {
        return this.x;
    }

    @SideEffectFree
    final l4 E() {
        return this.j;
    }

    @Pure
    public final r6 F() {
        w(this.p);
        return this.p;
    }

    @Pure
    public final p9 G() {
        v(this.l);
        return this.l;
    }

    @Pure
    public final f3 H() {
        v(this.m);
        return this.m;
    }

    @Pure
    public final e3 I() {
        w(this.t);
        return this.t;
    }

    @Pure
    public final v6 J() {
        x(this.r);
        return this.r;
    }

    @Pure
    public final boolean K() {
        return TextUtils.isEmpty(this.f7004b);
    }

    @Pure
    public final String L() {
        return this.f7004b;
    }

    @Pure
    public final String M() {
        return this.f7005c;
    }

    @Pure
    public final String N() {
        return this.f7006d;
    }

    @Pure
    public final boolean O() {
        return this.f7007e;
    }

    @Pure
    public final String P() {
        return this.s;
    }

    @Pure
    public final g7 Q() {
        w(this.o);
        return this.o;
    }

    @Pure
    public final g8 R() {
        w(this.u);
        return this.u;
    }

    @Pure
    public final m S() {
        x(this.v);
        return this.v;
    }

    @Override // com.google.android.gms.measurement.internal.k5
    @Pure
    public final k3 a() {
        x(this.i);
        return this.i;
    }

    @Override // com.google.android.gms.measurement.internal.k5
    @Pure
    public final com.google.android.gms.common.util.f b() {
        return this.n;
    }

    @Pure
    public final c3 c() {
        w(this.w);
        return this.w;
    }

    @Override // com.google.android.gms.measurement.internal.k5
    @Pure
    public final l4 d() {
        x(this.j);
        return this.j;
    }

    @Override // com.google.android.gms.measurement.internal.k5
    @Pure
    public final fa e() {
        return this.f7008f;
    }

    @Override // com.google.android.gms.measurement.internal.k5
    @Pure
    public final Context f() {
        return this.f7003a;
    }

    @Pure
    public final a2 g() {
        a2 a2Var = this.q;
        if (a2Var != null) {
            return a2Var;
        }
        throw new IllegalStateException("Component not created");
    }

    final void i(boolean z) {
        this.B = Boolean.valueOf(z);
    }

    public final boolean j() {
        return this.B != null && this.B.booleanValue();
    }

    public final boolean k() {
        return l() == 0;
    }

    public final int l() {
        d().h();
        if (this.g.A()) {
            return 1;
        }
        Boolean bool = this.D;
        if (bool != null && bool.booleanValue()) {
            return 2;
        }
        com.google.android.gms.internal.measurement.o9.a();
        if (this.g.w(null, x2.w0)) {
            d().h();
            if (!this.E) {
                return 8;
            }
        }
        Boolean boolR = A().r();
        if (boolR != null) {
            return boolR.booleanValue() ? 0 : 3;
        }
        e eVar = this.g;
        fa faVar = eVar.f6902a.f7008f;
        Boolean boolY = eVar.y("firebase_analytics_collection_enabled");
        if (boolY != null) {
            return boolY.booleanValue() ? 0 : 4;
        }
        Boolean bool2 = this.C;
        if (bool2 != null) {
            return bool2.booleanValue() ? 0 : 5;
        }
        return (!this.g.w(null, x2.T) || this.B == null || this.B.booleanValue()) ? 0 : 7;
    }

    public final void m(boolean z) {
        d().h();
        this.E = z;
    }

    public final boolean n() {
        d().h();
        return this.E;
    }

    final void o() {
        this.F++;
    }

    final void p() {
        this.G.incrementAndGet();
    }

    protected final boolean q() {
        if (!this.y) {
            throw new IllegalStateException("AppMeasurement is not initialized");
        }
        d().h();
        Boolean bool = this.z;
        if (bool == null || this.A == 0 || (!bool.booleanValue() && Math.abs(this.n.b() - this.A) > 1000)) {
            this.A = this.n.b();
            boolean z = true;
            Boolean boolValueOf = Boolean.valueOf(G().E("android.permission.INTERNET") && G().E("android.permission.ACCESS_NETWORK_STATE") && (com.google.android.gms.common.m.c.a(this.f7003a).f() || this.g.H() || (f4.a(this.f7003a) && p9.D(this.f7003a, false))));
            this.z = boolValueOf;
            if (boolValueOf.booleanValue()) {
                if (!G().o(c().q(), c().r(), c().s()) && TextUtils.isEmpty(c().r())) {
                    z = false;
                }
                this.z = Boolean.valueOf(z);
            }
        }
        return this.z.booleanValue();
    }

    public final void r() {
        d().h();
        x(J());
        String strP = c().p();
        Pair<String, Boolean> pairO = A().o(strP);
        if (!this.g.B() || ((Boolean) pairO.second).booleanValue() || TextUtils.isEmpty((CharSequence) pairO.first)) {
            a().v().a("ADID unavailable to retrieve Deferred Deep Link. Skipping");
            return;
        }
        v6 v6VarJ = J();
        v6VarJ.l();
        ConnectivityManager connectivityManager = (ConnectivityManager) v6VarJ.f6902a.f7003a.getSystemService("connectivity");
        NetworkInfo activeNetworkInfo = null;
        if (connectivityManager != null) {
            try {
                activeNetworkInfo = connectivityManager.getActiveNetworkInfo();
            } catch (SecurityException unused) {
            }
        }
        if (activeNetworkInfo == null || !activeNetworkInfo.isConnected()) {
            a().r().a("Network is not available for Deferred Deep Link request. Skipping");
            return;
        }
        p9 p9VarG = G();
        c().f6902a.g.p();
        URL urlZ = p9VarG.Z(39000L, strP, (String) pairO.first, A().x.a() - 1);
        if (urlZ != null) {
            v6 v6VarJ2 = J();
            m4 m4Var = new m4(this);
            v6VarJ2.h();
            v6VarJ2.l();
            com.google.android.gms.common.internal.p.k(urlZ);
            com.google.android.gms.common.internal.p.k(m4Var);
            v6VarJ2.f6902a.d().u(new u6(v6VarJ2, strP, urlZ, null, null, m4Var, null));
        }
    }

    /* JADX WARN: Code duplicated, block: B:9:0x0018  */
    final /* synthetic */ void s(String str, int i, Throwable th, byte[] bArr, Map map) {
        List<ResolveInfo> listQueryIntentActivities;
        if (i == 200 || i == 204) {
            if (th == null) {
                A().w.b(true);
                if (bArr != null || bArr.length == 0) {
                    a().v().a("Deferred Deep Link response empty.");
                    return;
                }
                try {
                    JSONObject jSONObject = new JSONObject(new String(bArr));
                    String strOptString = jSONObject.optString("deeplink", BuildConfig.FLAVOR);
                    String strOptString2 = jSONObject.optString("gclid", BuildConfig.FLAVOR);
                    double dOptDouble = jSONObject.optDouble("timestamp", 0.0d);
                    if (TextUtils.isEmpty(strOptString)) {
                        a().v().a("Deferred Deep Link is empty.");
                        return;
                    }
                    p9 p9VarG = G();
                    o4 o4Var = p9VarG.f6902a;
                    if (!TextUtils.isEmpty(strOptString) && (listQueryIntentActivities = p9VarG.f6902a.f7003a.getPackageManager().queryIntentActivities(new Intent("android.intent.action.VIEW", Uri.parse(strOptString)), 0)) != null && !listQueryIntentActivities.isEmpty()) {
                        Bundle bundle = new Bundle();
                        bundle.putString("gclid", strOptString2);
                        bundle.putString("_cis", "ddp");
                        this.p.X("auto", "_cmp", bundle);
                        p9 p9VarG2 = G();
                        if (TextUtils.isEmpty(strOptString)) {
                            return;
                        }
                        try {
                            SharedPreferences.Editor editorEdit = p9VarG2.f6902a.f7003a.getSharedPreferences("google.analytics.deferred.deeplink.prefs", 0).edit();
                            editorEdit.putString("deeplink", strOptString);
                            editorEdit.putLong("timestamp", Double.doubleToRawLongBits(dOptDouble));
                            if (editorEdit.commit()) {
                                p9VarG2.f6902a.f7003a.sendBroadcast(new Intent("android.google.analytics.action.DEEPLINK_ACTION"));
                                return;
                            }
                            return;
                        } catch (Exception e2) {
                            p9VarG2.f6902a.a().o().b("Failed to persist Deferred Deep Link. exception", e2);
                            return;
                        }
                    }
                    a().r().c("Deferred Deep Link validation failed. gclid, deep link", strOptString2, strOptString);
                    return;
                } catch (JSONException e3) {
                    a().o().b("Failed to parse the Deferred Deep Link response. exception", e3);
                    return;
                }
            }
        } else if (i == 304) {
            i = 304;
            if (th == null) {
                A().w.b(true);
                if (bArr != null) {
                }
                a().v().a("Deferred Deep Link response empty.");
                return;
            }
        }
        a().r().c("Network Request for Deferred Deep Link failed. response, exception", Integer.valueOf(i), th);
    }

    protected final void y(zzy zzyVar) {
        f fVarB;
        d().h();
        com.google.android.gms.internal.measurement.o9.a();
        e eVar = this.g;
        w2<Boolean> w2Var = x2.w0;
        if (eVar.w(null, w2Var)) {
            f fVarT = A().t();
            z3 z3VarA = A();
            o4 o4Var = z3VarA.f6902a;
            z3VarA.h();
            int i = 100;
            int i2 = z3VarA.p().getInt("consent_source", 100);
            e eVar2 = this.g;
            w2<Boolean> w2Var2 = x2.x0;
            if (eVar2.w(null, w2Var2)) {
                e eVar3 = this.g;
                o4 o4Var2 = eVar3.f6902a;
                com.google.android.gms.internal.measurement.o9.a();
                Boolean boolY = !eVar3.w(null, w2Var2) ? null : eVar3.y("google_analytics_default_allow_ad_storage");
                e eVar4 = this.g;
                o4 o4Var3 = eVar4.f6902a;
                com.google.android.gms.internal.measurement.o9.a();
                Boolean boolY2 = !eVar4.w(null, w2Var2) ? null : eVar4.y("google_analytics_default_allow_analytics_storage");
                if (!(boolY == null && boolY2 == null) && A().s(20)) {
                    fVarB = new f(boolY, boolY2);
                    i = 20;
                } else {
                    if (!TextUtils.isEmpty(c().q()) && (i2 == 30 || i2 == 40)) {
                        F().V(f.f6839c, 20, this.H);
                    } else if (zzyVar != null && zzyVar.l != null && A().s(40)) {
                        fVarB = f.b(zzyVar.l);
                        if (!fVarB.equals(f.f6839c)) {
                            i = 40;
                        }
                    }
                    fVarB = null;
                }
                if (fVarB != null) {
                    F().V(fVarB, i, this.H);
                    fVarT = fVarB;
                }
            } else if (zzyVar != null && zzyVar.l != null && A().s(40)) {
                fVarB = f.b(zzyVar.l);
                if (!fVarB.equals(f.f6839c)) {
                    F().V(fVarB, 40, this.H);
                    fVarT = fVarB;
                }
            }
            F().W(fVarT);
        }
        if (A().f7174e.a() == 0) {
            A().f7174e.b(this.n.a());
        }
        if (Long.valueOf(A().j.a()).longValue() == 0) {
            a().w().b("Persisting first open", Long.valueOf(this.H));
            A().j.b(this.H);
        }
        F().n.c();
        if (q()) {
            if (!TextUtils.isEmpty(c().q()) || !TextUtils.isEmpty(c().r())) {
                p9 p9VarG = G();
                String strQ = c().q();
                z3 z3VarA2 = A();
                z3VarA2.h();
                String string = z3VarA2.p().getString("gmp_app_id", null);
                String strR = c().r();
                z3 z3VarA3 = A();
                z3VarA3.h();
                if (p9VarG.p(strQ, string, strR, z3VarA3.p().getString("admob_app_id", null))) {
                    a().u().a("Rechecking which service to use due to a GMP App Id change");
                    z3 z3VarA4 = A();
                    z3VarA4.h();
                    Boolean boolR = z3VarA4.r();
                    SharedPreferences.Editor editorEdit = z3VarA4.p().edit();
                    editorEdit.clear();
                    editorEdit.apply();
                    if (boolR != null) {
                        z3VarA4.q(boolR);
                    }
                    I().o();
                    this.u.t();
                    this.u.p();
                    A().j.b(this.H);
                    A().l.b(null);
                }
                z3 z3VarA5 = A();
                String strQ2 = c().q();
                z3VarA5.h();
                SharedPreferences.Editor editorEdit2 = z3VarA5.p().edit();
                editorEdit2.putString("gmp_app_id", strQ2);
                editorEdit2.apply();
                z3 z3VarA6 = A();
                String strR2 = c().r();
                z3VarA6.h();
                SharedPreferences.Editor editorEdit3 = z3VarA6.p().edit();
                editorEdit3.putString("admob_app_id", strR2);
                editorEdit3.apply();
            }
            com.google.android.gms.internal.measurement.o9.a();
            if (this.g.w(null, w2Var) && !A().t().h()) {
                A().l.b(null);
            }
            F().r(A().l.a());
            com.google.android.gms.internal.measurement.x9.a();
            if (this.g.w(null, x2.o0)) {
                try {
                    G().f6902a.f7003a.getClassLoader().loadClass("com.google.firebase.remoteconfig.FirebaseRemoteConfig");
                } catch (ClassNotFoundException unused) {
                    if (!TextUtils.isEmpty(A().y.a())) {
                        a().r().a("Remote config removed with active feature rollouts");
                        A().y.b(null);
                    }
                }
            }
            if (!TextUtils.isEmpty(c().q()) || !TextUtils.isEmpty(c().r())) {
                boolean zK = k();
                if (!A().v() && !this.g.A()) {
                    A().u(!zK);
                }
                if (zK) {
                    F().u();
                }
                C().f7107d.a();
                R().T(new AtomicReference<>());
                R().o(A().B.a());
            }
        } else if (k()) {
            if (!G().E("android.permission.INTERNET")) {
                a().o().a("App is missing INTERNET permission");
            }
            if (!G().E("android.permission.ACCESS_NETWORK_STATE")) {
                a().o().a("App is missing ACCESS_NETWORK_STATE permission");
            }
            if (!com.google.android.gms.common.m.c.a(this.f7003a).f() && !this.g.H()) {
                if (!f4.a(this.f7003a)) {
                    a().o().a("AppMeasurementReceiver not registered/enabled");
                }
                if (!p9.D(this.f7003a, false)) {
                    a().o().a("AppMeasurementService not registered/enabled");
                }
            }
            a().o().a("Uploading is not possible. App measurement disabled");
        }
        A().s.b(this.g.w(null, x2.X));
    }

    @Pure
    public final e z() {
        return this.g;
    }
}
