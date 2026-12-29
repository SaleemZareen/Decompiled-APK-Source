package com.google.firebase.perf.metrics;

import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.os.Bundle;
import androidx.annotation.Keep;
import com.google.firebase.perf.h.k;
import com.google.firebase.perf.i.d;
import com.google.firebase.perf.i.m;
import com.google.firebase.perf.internal.SessionManager;
import com.google.firebase.perf.provider.FirebasePerfProvider;
import com.google.firebase.perf.util.Timer;
import com.google.firebase.perf.util.c;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes.dex */
public class AppStartTrace implements Application.ActivityLifecycleCallbacks {
    private static final long o = TimeUnit.MINUTES.toMicros(1);
    private static volatile AppStartTrace p;
    private final k g;
    private final com.google.firebase.perf.util.a h;
    private Context i;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private boolean f9465f = false;
    private boolean j = false;
    private Timer k = null;
    private Timer l = null;
    private Timer m = null;
    private boolean n = false;

    public static class a implements Runnable {

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private final AppStartTrace f9466f;

        public a(AppStartTrace appStartTrace) {
            this.f9466f = appStartTrace;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (this.f9466f.k == null) {
                this.f9466f.n = true;
            }
        }
    }

    AppStartTrace(k kVar, com.google.firebase.perf.util.a aVar) {
        this.g = kVar;
        this.h = aVar;
    }

    public static AppStartTrace c() {
        return p != null ? p : d(k.e(), new com.google.firebase.perf.util.a());
    }

    static AppStartTrace d(k kVar, com.google.firebase.perf.util.a aVar) {
        if (p == null) {
            synchronized (AppStartTrace.class) {
                if (p == null) {
                    p = new AppStartTrace(kVar, aVar);
                }
            }
        }
        return p;
    }

    @Keep
    public static void setLauncherActivityOnCreateTime(String str) {
    }

    @Keep
    public static void setLauncherActivityOnResumeTime(String str) {
    }

    @Keep
    public static void setLauncherActivityOnStartTime(String str) {
    }

    public synchronized void e(Context context) {
        if (this.f9465f) {
            return;
        }
        Context applicationContext = context.getApplicationContext();
        if (applicationContext instanceof Application) {
            ((Application) applicationContext).registerActivityLifecycleCallbacks(this);
            this.f9465f = true;
            this.i = applicationContext;
        }
    }

    public synchronized void f() {
        if (this.f9465f) {
            ((Application) this.i).unregisterActivityLifecycleCallbacks(this);
            this.f9465f = false;
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public synchronized void onActivityCreated(Activity activity, Bundle bundle) {
        if (!this.n && this.k == null) {
            new WeakReference(activity);
            this.k = this.h.a();
            if (FirebasePerfProvider.getAppStartTime().c(this.k) > o) {
                this.j = true;
            }
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityDestroyed(Activity activity) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityPaused(Activity activity) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public synchronized void onActivityResumed(Activity activity) {
        if (!this.n && this.m == null && !this.j) {
            new WeakReference(activity);
            this.m = this.h.a();
            Timer appStartTime = FirebasePerfProvider.getAppStartTime();
            com.google.firebase.perf.g.a.e().a("onResume(): " + activity.getClass().getName() + ": " + appStartTime.c(this.m) + " microseconds");
            m.b bVarW0 = m.w0();
            bVarW0.X(c.APP_START_TRACE_NAME.toString());
            bVarW0.U(appStartTime.d());
            bVarW0.V(appStartTime.c(this.m));
            ArrayList arrayList = new ArrayList(3);
            m.b bVarW1 = m.w0();
            bVarW1.X(c.ON_CREATE_TRACE_NAME.toString());
            bVarW1.U(appStartTime.d());
            bVarW1.V(appStartTime.c(this.k));
            arrayList.add(bVarW1.b());
            m.b bVarW2 = m.w0();
            bVarW2.X(c.ON_START_TRACE_NAME.toString());
            bVarW2.U(this.k.d());
            bVarW2.V(this.k.c(this.l));
            arrayList.add(bVarW2.b());
            m.b bVarW3 = m.w0();
            bVarW3.X(c.ON_RESUME_TRACE_NAME.toString());
            bVarW3.U(this.l.d());
            bVarW3.V(this.l.c(this.m));
            arrayList.add(bVarW3.b());
            bVarW0.N(arrayList);
            bVarW0.O(SessionManager.getInstance().perfSession().a());
            this.g.w((m) bVarW0.b(), d.FOREGROUND_BACKGROUND);
            if (this.f9465f) {
                f();
            }
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivitySaveInstanceState(Activity activity, Bundle bundle) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public synchronized void onActivityStarted(Activity activity) {
        if (!this.n && this.l == null && !this.j) {
            this.l = this.h.a();
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public synchronized void onActivityStopped(Activity activity) {
    }
}
