package com.google.firebase.perf.h;

import android.content.Context;
import android.content.pm.PackageManager;
import android.text.TextUtils;
import com.google.android.gms.tasks.m;
import com.google.firebase.perf.internal.SessionManager;
import java.lang.ref.WeakReference;
import java.util.Collections;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import java.util.concurrent.atomic.AtomicBoolean;
import me.zhanghai.android.materialprogressbar.BuildConfig;

/* JADX INFO: compiled from: TransportManager.java */
/* JADX INFO: loaded from: classes.dex */
public class k implements com.google.firebase.perf.internal.a.InterfaceC0284a {
    private static final com.google.firebase.perf.g.a u = com.google.firebase.perf.g.a.e();
    private static final k v = new k();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private com.google.firebase.c f9418f;
    private com.google.firebase.perf.c g;
    private com.google.firebase.installations.g h;
    private com.google.firebase.o.b<b.d.a.a.g> i;
    private b j;
    private Context m;
    private com.google.firebase.perf.d.a n;
    private d o;
    private com.google.firebase.perf.internal.a p;
    private final Map<String, Integer> s;
    private final AtomicBoolean q = new AtomicBoolean(false);
    private boolean r = false;
    private final ConcurrentLinkedQueue<c> t = new ConcurrentLinkedQueue<>();
    private ExecutorService k = new ThreadPoolExecutor(0, 1, 10, TimeUnit.SECONDS, new LinkedBlockingQueue());
    private final com.google.firebase.perf.i.c.b l = com.google.firebase.perf.i.c.e0();

    private k() {
        ConcurrentHashMap concurrentHashMap = new ConcurrentHashMap();
        this.s = concurrentHashMap;
        concurrentHashMap.put("KEY_AVAILABLE_TRACES_FOR_CACHING", 50);
        concurrentHashMap.put("KEY_AVAILABLE_NETWORK_REQUESTS_FOR_CACHING", 50);
        concurrentHashMap.put("KEY_AVAILABLE_GAUGES_FOR_CACHING", 50);
    }

    private void A() {
        if (this.n.I()) {
            if (!this.l.L() || this.r) {
                String str = null;
                try {
                    str = (String) m.b(this.h.c(), 60000L, TimeUnit.MILLISECONDS);
                } catch (InterruptedException e2) {
                    u.d("Task to retrieve Installation Id is interrupted: %s", e2.getMessage());
                } catch (ExecutionException e3) {
                    u.d("Unable to retrieve Installation Id: %s", e3.getMessage());
                } catch (TimeoutException e4) {
                    u.d("Task to retrieve Installation Id is timed out: %s", e4.getMessage());
                }
                if (TextUtils.isEmpty(str)) {
                    u.i("Firebase Installation Id is empty, contact Firebase Support for debugging.");
                } else {
                    this.l.P(str);
                }
            }
        }
    }

    private void B() {
        if (this.g == null && o()) {
            this.g = com.google.firebase.perf.c.c();
        }
    }

    private void b(com.google.firebase.perf.i.i iVar) {
        u.g("Logging %s", h(iVar));
        this.j.b(iVar);
    }

    private void c() {
        this.p.j(new WeakReference<>(v));
        com.google.firebase.perf.i.c.b bVar = this.l;
        bVar.S(this.f9418f.m().c());
        com.google.firebase.perf.i.a.b bVarX = com.google.firebase.perf.i.a.X();
        bVarX.L(this.m.getPackageName());
        bVarX.N(com.google.firebase.perf.a.f9340b);
        bVarX.O(j(this.m));
        bVar.O(bVarX);
        this.q.set(true);
        while (!this.t.isEmpty()) {
            c cVarPoll = this.t.poll();
            if (cVarPoll != null) {
                this.k.execute(f.a(this, cVarPoll));
            }
        }
    }

    private Map<String, String> d() {
        B();
        com.google.firebase.perf.c cVar = this.g;
        return cVar != null ? cVar.b() : Collections.emptyMap();
    }

    public static k e() {
        return v;
    }

    private static String f(com.google.firebase.perf.i.g gVar) {
        return String.format(Locale.ENGLISH, "gauges (hasMetadata: %b, cpuGaugeCount: %d, memoryGaugeCount: %d)", Boolean.valueOf(gVar.d0()), Integer.valueOf(gVar.a0()), Integer.valueOf(gVar.Z()));
    }

    private static String g(com.google.firebase.perf.i.h hVar) {
        long jR0 = hVar.A0() ? hVar.r0() : 0L;
        String strValueOf = hVar.w0() ? String.valueOf(hVar.k0()) : "UNKNOWN";
        Locale locale = Locale.ENGLISH;
        double d2 = jR0;
        Double.isNaN(d2);
        return String.format(locale, "network request trace: %s (responseCode: %s, responseTime: %.4fms)", hVar.t0(), strValueOf, Double.valueOf(d2 / 1000.0d));
    }

    private static String h(com.google.firebase.perf.i.j jVar) {
        if (jVar.k()) {
            return i(jVar.m());
        }
        if (jVar.r()) {
            return g(jVar.s());
        }
        return jVar.c() ? f(jVar.h()) : "log";
    }

    private static String i(com.google.firebase.perf.i.m mVar) {
        long jK0 = mVar.k0();
        Locale locale = Locale.ENGLISH;
        double d2 = jK0;
        Double.isNaN(d2);
        return String.format(locale, "trace metric: %s (duration: %.4fms)", mVar.o0(), Double.valueOf(d2 / 1000.0d));
    }

    private static String j(Context context) {
        try {
            String str = context.getPackageManager().getPackageInfo(context.getPackageName(), 0).versionName;
            return str == null ? BuildConfig.FLAVOR : str;
        } catch (PackageManager.NameNotFoundException unused) {
            return BuildConfig.FLAVOR;
        }
    }

    private void k(com.google.firebase.perf.i.i iVar) {
        if (iVar.k()) {
            this.p.e(com.google.firebase.perf.util.b.TRACE_EVENT_RATE_LIMITED.toString(), 1L);
        } else if (iVar.r()) {
            this.p.e(com.google.firebase.perf.util.b.NETWORK_TRACE_EVENT_RATE_LIMITED.toString(), 1L);
        }
    }

    private boolean m(com.google.firebase.perf.i.j jVar) {
        int iIntValue = this.s.get("KEY_AVAILABLE_TRACES_FOR_CACHING").intValue();
        int iIntValue2 = this.s.get("KEY_AVAILABLE_NETWORK_REQUESTS_FOR_CACHING").intValue();
        int iIntValue3 = this.s.get("KEY_AVAILABLE_GAUGES_FOR_CACHING").intValue();
        if (jVar.k() && iIntValue > 0) {
            this.s.put("KEY_AVAILABLE_TRACES_FOR_CACHING", Integer.valueOf(iIntValue - 1));
            return true;
        }
        if (jVar.r() && iIntValue2 > 0) {
            this.s.put("KEY_AVAILABLE_NETWORK_REQUESTS_FOR_CACHING", Integer.valueOf(iIntValue2 - 1));
            return true;
        }
        if (!jVar.c() || iIntValue3 <= 0) {
            u.b("%s is not allowed to cache. Cache exhausted the limit (availableTracesForCaching: %d, availableNetworkRequestsForCaching: %d, availableGaugesForCaching: %d).", h(jVar), Integer.valueOf(iIntValue), Integer.valueOf(iIntValue2), Integer.valueOf(iIntValue3));
            return false;
        }
        this.s.put("KEY_AVAILABLE_GAUGES_FOR_CACHING", Integer.valueOf(iIntValue3 - 1));
        return true;
    }

    private boolean n(com.google.firebase.perf.i.i iVar) {
        if (!this.n.I()) {
            u.g("Performance collection is not enabled, dropping %s", h(iVar));
            return false;
        }
        if (!iVar.V().a0()) {
            u.j("App Instance ID is null or empty, dropping %s", h(iVar));
            return false;
        }
        if (!com.google.firebase.perf.internal.j.b(iVar, this.m)) {
            u.j("Unable to process the PerfMetric (%s) due to missing or invalid values. See earlier log statements for additional information on the specific missing/invalid values.", h(iVar));
            return false;
        }
        if (this.o.b(iVar)) {
            return true;
        }
        k(iVar);
        if (iVar.k()) {
            u.g("Rate Limited - %s", i(iVar.m()));
        } else if (iVar.r()) {
            u.g("Rate Limited - %s", g(iVar.s()));
        }
        return false;
    }

    static /* synthetic */ void q(k kVar, com.google.firebase.perf.i.m mVar, com.google.firebase.perf.i.d dVar) {
        com.google.firebase.perf.i.i.b bVarX = com.google.firebase.perf.i.i.X();
        bVarX.P(mVar);
        kVar.z(bVarX, dVar);
    }

    static /* synthetic */ void r(k kVar, com.google.firebase.perf.i.h hVar, com.google.firebase.perf.i.d dVar) {
        com.google.firebase.perf.i.i.b bVarX = com.google.firebase.perf.i.i.X();
        bVarX.O(hVar);
        kVar.z(bVarX, dVar);
    }

    static /* synthetic */ void s(k kVar, com.google.firebase.perf.i.g gVar, com.google.firebase.perf.i.d dVar) {
        com.google.firebase.perf.i.i.b bVarX = com.google.firebase.perf.i.i.X();
        bVarX.N(gVar);
        kVar.z(bVarX, dVar);
    }

    private com.google.firebase.perf.i.i x(com.google.firebase.perf.i.i.b bVar, com.google.firebase.perf.i.d dVar) {
        A();
        com.google.firebase.perf.i.c.b bVarClone = this.l;
        bVarClone.Q(dVar);
        if (bVar.k()) {
            bVarClone = bVarClone.clone();
            bVarClone.N(d());
        }
        bVar.L(bVarClone);
        return bVar.b();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void y() {
        this.m = this.f9418f.i();
        this.n = com.google.firebase.perf.d.a.f();
        this.o = new d(this.m, 100.0d, 500L);
        this.p = com.google.firebase.perf.internal.a.b();
        this.j = new b(this.i, this.n.a());
        c();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void z(com.google.firebase.perf.i.i.b bVar, com.google.firebase.perf.i.d dVar) {
        if (!o()) {
            if (m(bVar)) {
                u.b("Transport is not initialized yet, %s will be queued for to be dispatched later", h(bVar));
                this.t.add(new c(bVar, dVar));
                return;
            }
            return;
        }
        com.google.firebase.perf.i.i iVarX = x(bVar, dVar);
        if (n(iVarX)) {
            b(iVarX);
            SessionManager.getInstance().updatePerfSessionIfExpired();
        }
    }

    public void l(com.google.firebase.c cVar, com.google.firebase.installations.g gVar, com.google.firebase.o.b<b.d.a.a.g> bVar) {
        this.f9418f = cVar;
        this.h = gVar;
        this.i = bVar;
        this.k.execute(e.a(this));
    }

    public boolean o() {
        return this.q.get();
    }

    @Override // com.google.firebase.perf.internal.a.InterfaceC0284a
    public void onUpdateAppState(com.google.firebase.perf.i.d dVar) {
        this.r = dVar == com.google.firebase.perf.i.d.FOREGROUND;
        if (o()) {
            this.k.execute(g.a(this));
        }
    }

    public void u(com.google.firebase.perf.i.g gVar, com.google.firebase.perf.i.d dVar) {
        this.k.execute(j.a(this, gVar, dVar));
    }

    public void v(com.google.firebase.perf.i.h hVar, com.google.firebase.perf.i.d dVar) {
        this.k.execute(i.a(this, hVar, dVar));
    }

    public void w(com.google.firebase.perf.i.m mVar, com.google.firebase.perf.i.d dVar) {
        this.k.execute(h.a(this, mVar, dVar));
    }
}
