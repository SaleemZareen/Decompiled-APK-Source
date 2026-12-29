package com.facebook.v.t;

import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.os.Bundle;
import android.util.Log;
import com.facebook.internal.l;
import com.facebook.internal.m;
import com.facebook.internal.r;
import com.facebook.internal.x;
import com.facebook.n;
import java.lang.ref.WeakReference;
import java.util.UUID;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: compiled from: ActivityLifecycleTracker.java */
/* JADX INFO: loaded from: classes.dex */
public class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final String f4157a = "com.facebook.v.t.a";

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static volatile ScheduledFuture f4159c;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static volatile i f4162f;
    private static String h;
    private static long i;
    private static WeakReference<Activity> k;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final ScheduledExecutorService f4158b = Executors.newSingleThreadScheduledExecutor();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final Object f4160d = new Object();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static AtomicInteger f4161e = new AtomicInteger(0);
    private static AtomicBoolean g = new AtomicBoolean(false);
    private static int j = 0;

    /* JADX INFO: renamed from: com.facebook.v.t.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: ActivityLifecycleTracker.java */
    static class C0158a implements com.facebook.internal.j.c {
        C0158a() {
        }

        @Override // com.facebook.internal.j.c
        public void a(boolean z) {
            if (z) {
                com.facebook.v.r.b.i();
            } else {
                com.facebook.v.r.b.h();
            }
        }
    }

    /* JADX INFO: compiled from: ActivityLifecycleTracker.java */
    static class b implements Application.ActivityLifecycleCallbacks {
        b() {
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityCreated(Activity activity, Bundle bundle) {
            r.g(n.APP_EVENTS, a.f4157a, "onActivityCreated");
            com.facebook.v.t.b.a();
            a.t(activity);
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityDestroyed(Activity activity) {
            r.g(n.APP_EVENTS, a.f4157a, "onActivityDestroyed");
            a.u(activity);
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityPaused(Activity activity) {
            r.g(n.APP_EVENTS, a.f4157a, "onActivityPaused");
            com.facebook.v.t.b.a();
            a.v(activity);
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityResumed(Activity activity) {
            r.g(n.APP_EVENTS, a.f4157a, "onActivityResumed");
            com.facebook.v.t.b.a();
            a.w(activity);
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivitySaveInstanceState(Activity activity, Bundle bundle) {
            r.g(n.APP_EVENTS, a.f4157a, "onActivitySaveInstanceState");
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityStarted(Activity activity) {
            a.c();
            r.g(n.APP_EVENTS, a.f4157a, "onActivityStarted");
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityStopped(Activity activity) {
            r.g(n.APP_EVENTS, a.f4157a, "onActivityStopped");
            com.facebook.v.g.i();
            a.d();
        }
    }

    /* JADX INFO: compiled from: ActivityLifecycleTracker.java */
    static class c implements Runnable {
        c() {
        }

        @Override // java.lang.Runnable
        public void run() {
            if (a.f4162f == null) {
                i unused = a.f4162f = i.h();
            }
        }
    }

    /* JADX INFO: compiled from: ActivityLifecycleTracker.java */
    static class d implements Runnable {

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final /* synthetic */ long f4163f;
        final /* synthetic */ String g;
        final /* synthetic */ Context h;

        d(long j, String str, Context context) {
            this.f4163f = j;
            this.g = str;
            this.h = context;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (a.f4162f == null) {
                i unused = a.f4162f = new i(Long.valueOf(this.f4163f), null);
                j.c(this.g, null, a.h, this.h);
            } else if (a.f4162f.e() != null) {
                long jLongValue = this.f4163f - a.f4162f.e().longValue();
                if (jLongValue > a.r() * com.android.volley.o.k.DEFAULT_IMAGE_TIMEOUT_MS) {
                    j.e(this.g, a.f4162f, a.h);
                    j.c(this.g, null, a.h, this.h);
                    i unused2 = a.f4162f = new i(Long.valueOf(this.f4163f), null);
                } else if (jLongValue > 1000) {
                    a.f4162f.i();
                }
            }
            a.f4162f.j(Long.valueOf(this.f4163f));
            a.f4162f.k();
        }
    }

    /* JADX INFO: compiled from: ActivityLifecycleTracker.java */
    static class e implements Runnable {

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final /* synthetic */ long f4164f;
        final /* synthetic */ String g;

        /* JADX INFO: renamed from: com.facebook.v.t.a$e$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: ActivityLifecycleTracker.java */
        class RunnableC0159a implements Runnable {
            RunnableC0159a() {
            }

            @Override // java.lang.Runnable
            public void run() {
                if (a.f4161e.get() <= 0) {
                    j.e(e.this.g, a.f4162f, a.h);
                    i.a();
                    i unused = a.f4162f = null;
                }
                synchronized (a.f4160d) {
                    ScheduledFuture unused2 = a.f4159c = null;
                }
            }
        }

        e(long j, String str) {
            this.f4164f = j;
            this.g = str;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (a.f4162f == null) {
                i unused = a.f4162f = new i(Long.valueOf(this.f4164f), null);
            }
            a.f4162f.j(Long.valueOf(this.f4164f));
            if (a.f4161e.get() <= 0) {
                RunnableC0159a runnableC0159a = new RunnableC0159a();
                synchronized (a.f4160d) {
                    ScheduledFuture unused2 = a.f4159c = a.f4158b.schedule(runnableC0159a, a.r(), TimeUnit.SECONDS);
                }
            }
            long j = a.i;
            com.facebook.v.t.d.e(this.g, j > 0 ? (this.f4164f - j) / 1000 : 0L);
            a.f4162f.k();
        }
    }

    static /* synthetic */ int c() {
        int i2 = j;
        j = i2 + 1;
        return i2;
    }

    static /* synthetic */ int d() {
        int i2 = j;
        j = i2 - 1;
        return i2;
    }

    private static void o() {
        synchronized (f4160d) {
            if (f4159c != null) {
                f4159c.cancel(false);
            }
            f4159c = null;
        }
    }

    public static Activity p() {
        WeakReference<Activity> weakReference = k;
        if (weakReference != null) {
            return weakReference.get();
        }
        return null;
    }

    public static UUID q() {
        if (f4162f != null) {
            return f4162f.d();
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static int r() {
        l lVarJ = m.j(com.facebook.h.f());
        return lVarJ == null ? com.facebook.v.t.e.a() : lVarJ.k();
    }

    public static boolean s() {
        return j == 0;
    }

    public static void t(Activity activity) {
        f4158b.execute(new c());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void u(Activity activity) {
        com.facebook.v.r.b.l(activity);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void v(Activity activity) {
        if (f4161e.decrementAndGet() < 0) {
            f4161e.set(0);
            Log.w(f4157a, "Unexpected activity pause without a matching activity resume. Logging data may be incorrect. Make sure you call activateApp from your Application's onCreate method");
        }
        o();
        long jCurrentTimeMillis = System.currentTimeMillis();
        String strQ = x.q(activity);
        com.facebook.v.r.b.m(activity);
        f4158b.execute(new e(jCurrentTimeMillis, strQ));
    }

    public static void w(Activity activity) {
        k = new WeakReference<>(activity);
        f4161e.incrementAndGet();
        o();
        long jCurrentTimeMillis = System.currentTimeMillis();
        i = jCurrentTimeMillis;
        String strQ = x.q(activity);
        com.facebook.v.r.b.n(activity);
        com.facebook.v.q.a.d(activity);
        com.facebook.v.w.d.e(activity);
        f4158b.execute(new d(jCurrentTimeMillis, strQ, activity.getApplicationContext()));
    }

    public static void x(Application application, String str) {
        if (g.compareAndSet(false, true)) {
            com.facebook.internal.j.a(com.facebook.internal.j.d.CodelessEvents, new C0158a());
            h = str;
            application.registerActivityLifecycleCallbacks(new b());
        }
    }
}
