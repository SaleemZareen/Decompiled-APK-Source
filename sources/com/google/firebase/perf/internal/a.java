package com.google.firebase.perf.internal;

import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.os.Bundle;
import android.util.SparseIntArray;
import com.google.firebase.perf.metrics.Trace;
import com.google.firebase.perf.util.Timer;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import java.util.WeakHashMap;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: compiled from: AppStateMonitor.java */
/* JADX INFO: loaded from: classes.dex */
public class a implements Application.ActivityLifecycleCallbacks {
    private static final com.google.firebase.perf.g.a u = com.google.firebase.perf.g.a.e();
    private static volatile a v;
    private final com.google.firebase.perf.h.k g;
    private final com.google.firebase.perf.util.a i;
    private Timer l;
    private Timer m;
    private boolean r;
    private androidx.core.app.f s;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private boolean f9446f = false;
    private boolean j = true;
    private final WeakHashMap<Activity, Boolean> k = new WeakHashMap<>();
    private final Map<String, Long> n = new HashMap();
    private AtomicInteger o = new AtomicInteger(0);
    private com.google.firebase.perf.i.d p = com.google.firebase.perf.i.d.BACKGROUND;
    private Set<WeakReference<InterfaceC0284a>> q = new HashSet();
    private final WeakHashMap<Activity, Trace> t = new WeakHashMap<>();
    private com.google.firebase.perf.d.a h = com.google.firebase.perf.d.a.f();

    /* JADX INFO: renamed from: com.google.firebase.perf.internal.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: AppStateMonitor.java */
    public interface InterfaceC0284a {
        void onUpdateAppState(com.google.firebase.perf.i.d dVar);
    }

    a(com.google.firebase.perf.h.k kVar, com.google.firebase.perf.util.a aVar) {
        this.r = false;
        this.g = kVar;
        this.i = aVar;
        boolean zD = d();
        this.r = zD;
        if (zD) {
            this.s = new androidx.core.app.f();
        }
    }

    public static a b() {
        if (v == null) {
            synchronized (a.class) {
                if (v == null) {
                    v = new a(com.google.firebase.perf.h.k.e(), new com.google.firebase.perf.util.a());
                }
            }
        }
        return v;
    }

    public static String c(Activity activity) {
        return "_st_" + activity.getClass().getSimpleName();
    }

    private boolean d() {
        try {
            Class.forName("androidx.core.app.f");
            return true;
        } catch (ClassNotFoundException unused) {
            return false;
        }
    }

    private boolean h(Activity activity) {
        return (!this.r || activity.getWindow() == null || (activity.getWindow().getAttributes().flags & 16777216) == 0) ? false : true;
    }

    private void k(Activity activity) {
        Trace trace;
        int i;
        int i2;
        SparseIntArray sparseIntArray;
        if (this.t.containsKey(activity) && (trace = this.t.get(activity)) != null) {
            this.t.remove(activity);
            SparseIntArray[] sparseIntArrayArrB = this.s.b(activity);
            int i3 = 0;
            if (sparseIntArrayArrB == null || (sparseIntArray = sparseIntArrayArrB[0]) == null) {
                i = 0;
                i2 = 0;
            } else {
                int i4 = 0;
                i = 0;
                i2 = 0;
                while (i3 < sparseIntArray.size()) {
                    int iKeyAt = sparseIntArray.keyAt(i3);
                    int iValueAt = sparseIntArray.valueAt(i3);
                    i4 += iValueAt;
                    if (iKeyAt > 700) {
                        i2 += iValueAt;
                    }
                    if (iKeyAt > 16) {
                        i += iValueAt;
                    }
                    i3++;
                }
                i3 = i4;
            }
            if (i3 > 0) {
                trace.putMetric(com.google.firebase.perf.util.b.FRAMES_TOTAL.toString(), i3);
            }
            if (i > 0) {
                trace.putMetric(com.google.firebase.perf.util.b.FRAMES_SLOW.toString(), i);
            }
            if (i2 > 0) {
                trace.putMetric(com.google.firebase.perf.util.b.FRAMES_FROZEN.toString(), i2);
            }
            if (com.google.firebase.perf.util.i.b(activity.getApplicationContext())) {
                u.a("sendScreenTrace name:" + c(activity) + " _fr_tot:" + i3 + " _fr_slo:" + i + " _fr_fzn:" + i2);
            }
            trace.stop();
        }
    }

    private void l(String str, Timer timer, Timer timer2) {
        if (this.h.I()) {
            com.google.firebase.perf.i.m.b bVarW0 = com.google.firebase.perf.i.m.w0();
            bVarW0.X(str);
            bVarW0.U(timer.d());
            bVarW0.V(timer.c(timer2));
            bVarW0.O(SessionManager.getInstance().perfSession().a());
            int andSet = this.o.getAndSet(0);
            synchronized (this.n) {
                bVarW0.Q(this.n);
                if (andSet != 0) {
                    bVarW0.T(com.google.firebase.perf.util.b.TRACE_STARTED_NOT_STOPPED.toString(), andSet);
                }
                this.n.clear();
            }
            this.g.w(bVarW0.b(), com.google.firebase.perf.i.d.FOREGROUND_BACKGROUND);
        }
    }

    private void n(com.google.firebase.perf.i.d dVar) {
        this.p = dVar;
        synchronized (this.q) {
            Iterator<WeakReference<InterfaceC0284a>> it = this.q.iterator();
            while (it.hasNext()) {
                InterfaceC0284a interfaceC0284a = it.next().get();
                if (interfaceC0284a != null) {
                    interfaceC0284a.onUpdateAppState(this.p);
                } else {
                    it.remove();
                }
            }
        }
    }

    public com.google.firebase.perf.i.d a() {
        return this.p;
    }

    public void e(String str, long j) {
        synchronized (this.n) {
            Long l = this.n.get(str);
            if (l == null) {
                this.n.put(str, Long.valueOf(j));
            } else {
                this.n.put(str, Long.valueOf(l.longValue() + j));
            }
        }
    }

    public void f(int i) {
        this.o.addAndGet(i);
    }

    public boolean g() {
        return this.j;
    }

    public synchronized void i(Context context) {
        if (this.f9446f) {
            return;
        }
        Context applicationContext = context.getApplicationContext();
        if (applicationContext instanceof Application) {
            ((Application) applicationContext).registerActivityLifecycleCallbacks(this);
            this.f9446f = true;
        }
    }

    public void j(WeakReference<InterfaceC0284a> weakReference) {
        synchronized (this.q) {
            this.q.add(weakReference);
        }
    }

    public void m(WeakReference<InterfaceC0284a> weakReference) {
        synchronized (this.q) {
            this.q.remove(weakReference);
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityCreated(Activity activity, Bundle bundle) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityDestroyed(Activity activity) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityPaused(Activity activity) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public synchronized void onActivityResumed(Activity activity) {
        if (this.k.isEmpty()) {
            this.m = this.i.a();
            this.k.put(activity, Boolean.TRUE);
            n(com.google.firebase.perf.i.d.FOREGROUND);
            if (this.j) {
                this.j = false;
            } else {
                l(com.google.firebase.perf.util.c.BACKGROUND_TRACE_NAME.toString(), this.l, this.m);
            }
        } else {
            this.k.put(activity, Boolean.TRUE);
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivitySaveInstanceState(Activity activity, Bundle bundle) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public synchronized void onActivityStarted(Activity activity) {
        if (h(activity) && this.h.I()) {
            this.s.a(activity);
            Trace trace = new Trace(c(activity), this.g, this.i, this);
            trace.start();
            this.t.put(activity, trace);
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public synchronized void onActivityStopped(Activity activity) {
        if (h(activity)) {
            k(activity);
        }
        if (this.k.containsKey(activity)) {
            this.k.remove(activity);
            if (this.k.isEmpty()) {
                this.l = this.i.a();
                n(com.google.firebase.perf.i.d.BACKGROUND);
                l(com.google.firebase.perf.util.c.FOREGROUND_TRACE_NAME.toString(), this.m, this.l);
            }
        }
    }
}
