package com.facebook;

import android.app.Application;
import android.content.Context;
import android.content.SharedPreferences;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.os.AsyncTask;
import com.facebook.internal.v;
import com.facebook.internal.x;
import com.facebook.internal.y;
import java.io.File;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Locale;
import java.util.concurrent.Callable;
import java.util.concurrent.Executor;
import java.util.concurrent.FutureTask;
import java.util.concurrent.atomic.AtomicLong;
import org.json.JSONException;

/* JADX INFO: compiled from: FacebookSdk.java */
/* JADX INFO: loaded from: classes.dex */
public final class h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final String f3752a = "com.facebook.h";

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static Executor f3754c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static volatile String f3755d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static volatile String f3756e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static volatile String f3757f;
    private static volatile Boolean g;
    private static Context l;
    private static Boolean p;
    private static Boolean q;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final HashSet<n> f3753b = new HashSet<>(Arrays.asList(n.DEVELOPER_ERRORS));
    private static volatile String h = "facebook.com";
    private static AtomicLong i = new AtomicLong(65536);
    private static volatile boolean j = false;
    private static boolean k = false;
    private static int m = 64206;
    private static final Object n = new Object();
    private static String o = v.a();

    /* JADX INFO: compiled from: FacebookSdk.java */
    static class a implements Callable<File> {
        a() {
        }

        @Override // java.util.concurrent.Callable
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public File call() throws Exception {
            return h.l.getCacheDir();
        }
    }

    /* JADX INFO: compiled from: FacebookSdk.java */
    static class b implements com.facebook.internal.j.c {
        b() {
        }

        @Override // com.facebook.internal.j.c
        public void a(boolean z) {
            if (z) {
                com.facebook.internal.a0.b.a();
            }
        }
    }

    /* JADX INFO: compiled from: FacebookSdk.java */
    static class c implements com.facebook.internal.j.c {
        c() {
        }

        @Override // com.facebook.internal.j.c
        public void a(boolean z) {
            if (z) {
                com.facebook.v.i.a();
            }
        }
    }

    /* JADX INFO: compiled from: FacebookSdk.java */
    static class d implements Callable<Void> {

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final /* synthetic */ f f3758f;
        final /* synthetic */ Context g;

        d(f fVar, Context context) {
            this.f3758f = fVar;
            this.g = context;
        }

        @Override // java.util.concurrent.Callable
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Void call() throws Exception {
            com.facebook.b.h().i();
            p.b().c();
            if (AccessToken.s() && Profile.c() == null) {
                Profile.b();
            }
            f fVar = this.f3758f;
            if (fVar != null) {
                fVar.a();
            }
            com.facebook.v.g.f(h.l, h.f3755d);
            com.facebook.v.g.h(this.g.getApplicationContext()).b();
            return null;
        }
    }

    /* JADX INFO: compiled from: FacebookSdk.java */
    static class e implements Runnable {

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final /* synthetic */ Context f3759f;
        final /* synthetic */ String g;

        e(Context context, String str) {
            this.f3759f = context;
            this.g = str;
        }

        @Override // java.lang.Runnable
        public void run() {
            h.y(this.f3759f, this.g);
        }
    }

    /* JADX INFO: compiled from: FacebookSdk.java */
    public interface f {
        void a();
    }

    static {
        Boolean bool = Boolean.FALSE;
        p = bool;
        q = bool;
    }

    @Deprecated
    public static synchronized void A(Context context) {
        B(context, null);
    }

    @Deprecated
    public static synchronized void B(Context context, f fVar) {
        if (p.booleanValue()) {
            if (fVar != null) {
                fVar.a();
            }
            return;
        }
        y.i(context, "applicationContext");
        y.e(context, false);
        y.f(context, false);
        l = context.getApplicationContext();
        com.facebook.v.g.c(context);
        x(l);
        if (x.O(f3755d)) {
            throw new FacebookException("A valid Facebook app id must be set in the AndroidManifest.xml or set by calling FacebookSdk.setApplicationId before initializing the sdk.");
        }
        p = Boolean.TRUE;
        if (h()) {
            c();
        }
        if ((l instanceof Application) && u.g()) {
            com.facebook.v.t.a.x((Application) l, f3755d);
        }
        com.facebook.internal.m.k();
        com.facebook.internal.s.x();
        u.m();
        com.facebook.internal.b.b(l);
        new com.facebook.internal.q(new a());
        com.facebook.internal.j.a(com.facebook.internal.j.d.Instrument, new b());
        com.facebook.internal.j.a(com.facebook.internal.j.d.AppEvents, new c());
        m().execute(new FutureTask(new d(fVar, context)));
    }

    public static void c() {
        q = Boolean.TRUE;
    }

    public static boolean d() {
        return u.e();
    }

    public static Context e() {
        y.k();
        return l;
    }

    public static String f() {
        y.k();
        return f3755d;
    }

    public static String g() {
        y.k();
        return f3756e;
    }

    public static boolean h() {
        return u.f();
    }

    public static boolean i() {
        return u.g();
    }

    public static int j() {
        y.k();
        return m;
    }

    public static String k() {
        y.k();
        return f3757f;
    }

    public static boolean l() {
        return u.h();
    }

    public static Executor m() {
        synchronized (n) {
            if (f3754c == null) {
                f3754c = AsyncTask.THREAD_POOL_EXECUTOR;
            }
        }
        return f3754c;
    }

    public static String n() {
        AccessToken accessTokenG = AccessToken.g();
        String strL = accessTokenG != null ? accessTokenG.l() : null;
        if (strL == null) {
            return h;
        }
        return strL.equals("gaming") ? h.replace("facebook.com", "fb.gg") : h;
    }

    public static String o() {
        x.T(f3752a, String.format("getGraphApiVersion: %s", o));
        return o;
    }

    public static boolean p(Context context) {
        y.k();
        return context.getSharedPreferences("com.facebook.sdk.appEventPreferences", 0).getBoolean("limitEventUsage", false);
    }

    public static long q() {
        y.k();
        return i.get();
    }

    public static String r() {
        return "5.15.3";
    }

    public static boolean s() {
        return j;
    }

    public static synchronized boolean t() {
        return q.booleanValue();
    }

    public static synchronized boolean u() {
        return p.booleanValue();
    }

    public static boolean v() {
        return k;
    }

    public static boolean w(n nVar) {
        boolean z;
        HashSet<n> hashSet = f3753b;
        synchronized (hashSet) {
            z = s() && hashSet.contains(nVar);
        }
        return z;
    }

    static void x(Context context) {
        if (context == null) {
            return;
        }
        try {
            ApplicationInfo applicationInfo = context.getPackageManager().getApplicationInfo(context.getPackageName(), 128);
            if (applicationInfo == null || applicationInfo.metaData == null) {
                return;
            }
            if (f3755d == null) {
                Object obj = applicationInfo.metaData.get("com.facebook.sdk.ApplicationId");
                if (obj instanceof String) {
                    String str = (String) obj;
                    if (str.toLowerCase(Locale.ROOT).startsWith("fb")) {
                        f3755d = str.substring(2);
                    } else {
                        f3755d = str;
                    }
                } else if (obj instanceof Integer) {
                    throw new FacebookException("App Ids cannot be directly placed in the manifest.They must be prefixed by 'fb' or be placed in the string resource file.");
                }
            }
            if (f3756e == null) {
                f3756e = applicationInfo.metaData.getString("com.facebook.sdk.ApplicationName");
            }
            if (f3757f == null) {
                f3757f = applicationInfo.metaData.getString("com.facebook.sdk.ClientToken");
            }
            if (m == 64206) {
                m = applicationInfo.metaData.getInt("com.facebook.sdk.CallbackOffset", 64206);
            }
            if (g == null) {
                g = Boolean.valueOf(applicationInfo.metaData.getBoolean("com.facebook.sdk.CodelessDebugLogEnabled", false));
            }
        } catch (PackageManager.NameNotFoundException unused) {
        }
    }

    static void y(Context context, String str) {
        try {
            if (context == null || str == null) {
                throw new IllegalArgumentException("Both context and applicationId must be non-null");
            }
            com.facebook.internal.a aVarH = com.facebook.internal.a.h(context);
            SharedPreferences sharedPreferences = context.getSharedPreferences("com.facebook.sdk.attributionTracking", 0);
            String str2 = str + "ping";
            long j2 = sharedPreferences.getLong(str2, 0L);
            try {
                GraphRequest graphRequestL = GraphRequest.L(null, String.format("%s/activities", str), com.facebook.v.t.c.a(com.facebook.v.t.c.b.MOBILE_INSTALL_EVENT, aVarH, com.facebook.v.g.c(context), p(context), context), null);
                if (j2 == 0 && graphRequestL.g().g() == null) {
                    SharedPreferences.Editor editorEdit = sharedPreferences.edit();
                    editorEdit.putLong(str2, System.currentTimeMillis());
                    editorEdit.apply();
                }
            } catch (JSONException e2) {
                throw new FacebookException("An error occurred while publishing install.", e2);
            }
        } catch (Exception e3) {
            x.S("Facebook-publish", e3);
        }
    }

    public static void z(Context context, String str) {
        m().execute(new e(context.getApplicationContext(), str));
    }
}
