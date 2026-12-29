package com.google.android.gms.internal.measurement;

import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.content.SharedPreferences;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.os.BadParcelableException;
import android.os.Bundle;
import android.os.NetworkOnMainThreadException;
import android.os.RemoteException;
import android.util.Log;
import android.util.Pair;
import com.google.android.gms.dynamite.DynamiteModule;
import com.google.android.gms.dynamite.descriptors.com.google.android.gms.measurement.dynamite.ModuleDescriptor;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Random;
import java.util.concurrent.ExecutorService;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-sdk-api@@18.0.2 */
/* JADX INFO: loaded from: classes.dex */
public final class g0 {
    private static volatile g0 i;
    private static Boolean j;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f6321a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    protected final com.google.android.gms.common.util.f f6322b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    protected final ExecutorService f6323c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final com.google.android.gms.measurement.a.a f6324d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final List<Pair<com.google.android.gms.measurement.internal.q5, x>> f6325e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private int f6326f;
    private boolean g;
    private volatile lc h;

    protected g0(Context context, String str, String str2, String str3, Bundle bundle) {
        if (str == null || !s(str2, str3)) {
            this.f6321a = "FA";
        } else {
            this.f6321a = str;
        }
        this.f6322b = com.google.android.gms.common.util.i.d();
        this.f6323c = k8.a().a(new p(this), 1);
        this.f6324d = new com.google.android.gms.measurement.a.a(this);
        this.f6325e = new ArrayList();
        try {
            if (com.google.android.gms.measurement.internal.x6.b(context, "google_app_id", com.google.android.gms.measurement.internal.h4.a(context)) != null && !o()) {
                this.g = true;
                Log.w(this.f6321a, "Disabling data collection. Found google_app_id in strings.xml but Google Analytics for Firebase is missing. Remove this value or add Google Analytics for Firebase to resume data collection.");
                return;
            }
        } catch (IllegalStateException unused) {
        }
        if (!s(str2, str3)) {
            if (str2 == null || str3 == null) {
                if ((str2 == null) ^ (str3 == null)) {
                    Log.w(this.f6321a, "Specified origin or custom app id is null. Both parameters will be ignored.");
                }
            } else {
                Log.v(this.f6321a, "Deferring to Google Analytics for Firebase for event data collection. https://goo.gl/J1sWQy");
            }
        }
        p(new f(this, str2, str3, context, bundle));
        Application application = (Application) context.getApplicationContext();
        if (application == null) {
            Log.w(this.f6321a, "Unable to register lifecycle notifications. Application null.");
        } else {
            application.registerActivityLifecycleCallbacks(new f0(this));
        }
    }

    static /* synthetic */ void j(Context context) {
        Bundle bundle;
        synchronized (g0.class) {
            try {
                if (j != null) {
                    return;
                }
                com.google.android.gms.common.internal.p.g("app_measurement_internal_disable_startup_flags");
                try {
                    ApplicationInfo applicationInfoC = com.google.android.gms.common.m.c.a(context).c(context.getPackageName(), 128);
                    if (applicationInfoC != null && (bundle = applicationInfoC.metaData) != null && bundle.getBoolean("app_measurement_internal_disable_startup_flags")) {
                        j = Boolean.TRUE;
                        return;
                    }
                } catch (PackageManager.NameNotFoundException unused) {
                }
                SharedPreferences sharedPreferences = context.getSharedPreferences("com.google.android.gms.measurement.prefs", 0);
                j = Boolean.valueOf(sharedPreferences.getBoolean("allow_remote_dynamite", true));
                SharedPreferences.Editor editorEdit = sharedPreferences.edit();
                editorEdit.remove("allow_remote_dynamite");
                editorEdit.apply();
            } catch (Exception e2) {
                Log.e("FA", "Exception reading flag from SharedPreferences.", e2);
                j = Boolean.TRUE;
            }
        }
    }

    protected static final boolean o() {
        try {
            Class.forName("com.google.firebase.analytics.FirebaseAnalytics");
            return true;
        } catch (ClassNotFoundException unused) {
            return false;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void p(w wVar) {
        this.f6323c.execute(wVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void q(Exception exc, boolean z, boolean z2) {
        this.g |= z;
        if (z) {
            Log.w(this.f6321a, "Data collection startup failed. No data will be collected.", exc);
            return;
        }
        if (z2) {
            c(5, "Error with data collection. Data lost.", exc, null, null);
        }
        Log.w(this.f6321a, "Error with data collection. Data lost.", exc);
    }

    private final void r(String str, String str2, Bundle bundle, boolean z, boolean z2, Long l) {
        p(new u(this, l, str, str2, bundle, z, z2));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean s(String str, String str2) {
        return (str2 == null || str == null || o()) ? false : true;
    }

    public static g0 t(Context context, String str, String str2, String str3, Bundle bundle) {
        com.google.android.gms.common.internal.p.k(context);
        if (i == null) {
            synchronized (g0.class) {
                if (i == null) {
                    i = new g0(context, str, str2, str3, bundle);
                }
            }
        }
        return i;
    }

    public final void A(Bundle bundle) {
        p(new b(this, bundle));
    }

    public final void B(String str, String str2, Bundle bundle) {
        p(new c(this, str, str2, bundle));
    }

    public final List<Bundle> C(String str, String str2) {
        ma maVar = new ma();
        p(new d(this, str, str2, maVar));
        List<Bundle> list = (List) ma.A2(maVar.z2(5000L), List.class);
        return list == null ? Collections.emptyList() : list;
    }

    public final void D(Activity activity, String str, String str2) {
        p(new e(this, activity, str, str2));
    }

    public final void E(String str) {
        p(new g(this, str));
    }

    public final void F(String str) {
        p(new h(this, str));
    }

    public final String G() {
        ma maVar = new ma();
        p(new i(this, maVar));
        return maVar.y2(500L);
    }

    public final String H() {
        ma maVar = new ma();
        p(new j(this, maVar));
        return maVar.y2(50L);
    }

    public final long I() {
        ma maVar = new ma();
        p(new k(this, maVar));
        Long l = (Long) ma.A2(maVar.z2(500L), Long.class);
        if (l != null) {
            return l.longValue();
        }
        long jNextLong = new Random(System.nanoTime() ^ this.f6322b.a()).nextLong();
        int i2 = this.f6326f + 1;
        this.f6326f = i2;
        return jNextLong + ((long) i2);
    }

    public final String J() {
        ma maVar = new ma();
        p(new l(this, maVar));
        return maVar.y2(500L);
    }

    public final String a() {
        ma maVar = new ma();
        p(new m(this, maVar));
        return maVar.y2(500L);
    }

    public final Map<String, Object> b(String str, String str2, boolean z) {
        ma maVar = new ma();
        p(new n(this, str, str2, z, maVar));
        Bundle bundleZ2 = maVar.z2(5000L);
        if (bundleZ2 == null || bundleZ2.size() == 0) {
            return Collections.emptyMap();
        }
        HashMap map = new HashMap(bundleZ2.size());
        for (String str3 : bundleZ2.keySet()) {
            Object obj = bundleZ2.get(str3);
            if ((obj instanceof Double) || (obj instanceof Long) || (obj instanceof String)) {
                map.put(str3, obj);
            }
        }
        return map;
    }

    public final void c(int i2, String str, Object obj, Object obj2, Object obj3) {
        p(new o(this, false, 5, str, obj, null, null));
    }

    public final int d(String str) {
        ma maVar = new ma();
        p(new q(this, str, maVar));
        Integer num = (Integer) ma.A2(maVar.z2(10000L), Integer.class);
        if (num == null) {
            return 25;
        }
        return num.intValue();
    }

    public final void e(boolean z) {
        p(new r(this, z));
    }

    public final com.google.android.gms.measurement.a.a u() {
        return this.f6324d;
    }

    protected final lc v(Context context, boolean z) {
        try {
            return kc.asInterface(DynamiteModule.e(context, z ? DynamiteModule.f5219e : DynamiteModule.f5217c, ModuleDescriptor.MODULE_ID).d("com.google.android.gms.measurement.internal.AppMeasurementDynamiteService"));
        } catch (DynamiteModule.LoadingException e2) {
            q(e2, true, false);
            return null;
        }
    }

    public final void w(com.google.android.gms.measurement.internal.q5 q5Var) {
        com.google.android.gms.common.internal.p.k(q5Var);
        synchronized (this.f6325e) {
            int i2 = 0;
            while (true) {
                if (i2 >= this.f6325e.size()) {
                    x xVar = new x(q5Var);
                    this.f6325e.add(new Pair<>(q5Var, xVar));
                    if (this.h != null) {
                        try {
                            this.h.registerOnMeasurementEventListener(xVar);
                            return;
                        } catch (BadParcelableException | NetworkOnMainThreadException | RemoteException | IllegalArgumentException | IllegalStateException | NullPointerException | SecurityException | UnsupportedOperationException unused) {
                            Log.w(this.f6321a, "Failed to register event listener on calling thread. Trying again on the dynamite thread.");
                        }
                    }
                    p(new t(this, xVar));
                    return;
                }
                if (q5Var.equals(this.f6325e.get(i2).first)) {
                    Log.w(this.f6321a, "OnEventListener already registered.");
                    return;
                }
                i2++;
            }
        }
    }

    public final void x(String str, Bundle bundle) {
        r(null, str, bundle, false, true, null);
    }

    public final void y(String str, String str2, Bundle bundle) {
        r(str, str2, bundle, true, true, null);
    }

    public final void z(String str, String str2, Object obj, boolean z) {
        p(new v(this, str, str2, obj, z));
    }
}
