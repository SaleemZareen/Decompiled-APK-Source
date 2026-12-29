package com.google.firebase.perf.e;

import android.annotation.SuppressLint;
import com.google.firebase.perf.util.Timer;
import com.google.firebase.perf.util.i;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.Executors;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: MemoryGaugeCollector.java */
/* JADX INFO: loaded from: classes.dex */
public class f {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final com.google.firebase.perf.g.a f9383f = com.google.firebase.perf.g.a.e();

    @SuppressLint({"StaticFieldLeak"})
    private static final f g = new f();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final ScheduledExecutorService f9384a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final ConcurrentLinkedQueue<com.google.firebase.perf.i.b> f9385b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Runtime f9386c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private ScheduledFuture f9387d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private long f9388e;

    private f() {
        this(Executors.newSingleThreadScheduledExecutor(), Runtime.getRuntime());
    }

    private int b() {
        return i.c(com.google.firebase.perf.util.f.k.a(this.f9386c.totalMemory() - this.f9386c.freeMemory()));
    }

    public static f c() {
        return g;
    }

    public static boolean d(long j) {
        return j <= 0;
    }

    static /* synthetic */ void e(f fVar, Timer timer) {
        com.google.firebase.perf.i.b bVarK = fVar.k(timer);
        if (bVarK != null) {
            fVar.f9385b.add(bVarK);
        }
    }

    static /* synthetic */ void f(f fVar, Timer timer) {
        com.google.firebase.perf.i.b bVarK = fVar.k(timer);
        if (bVarK != null) {
            fVar.f9385b.add(bVarK);
        }
    }

    private synchronized void g(Timer timer) {
        try {
            this.f9384a.schedule(e.a(this, timer), 0L, TimeUnit.MILLISECONDS);
        } catch (RejectedExecutionException e2) {
            f9383f.i("Unable to collect Memory Metric: " + e2.getMessage());
        }
    }

    private synchronized void h(long j, Timer timer) {
        try {
            this.f9388e = j;
            try {
                this.f9387d = this.f9384a.scheduleAtFixedRate(d.a(this, timer), 0L, j, TimeUnit.MILLISECONDS);
            } catch (RejectedExecutionException e2) {
                f9383f.i("Unable to start collecting Memory Metrics: " + e2.getMessage());
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    private com.google.firebase.perf.i.b k(Timer timer) {
        if (timer == null) {
            return null;
        }
        long jA = timer.a();
        com.google.firebase.perf.i.b.C0282b c0282bT = com.google.firebase.perf.i.b.T();
        c0282bT.L(jA);
        c0282bT.N(b());
        return c0282bT.b();
    }

    public void a(Timer timer) {
        g(timer);
    }

    public void i(long j, Timer timer) {
        if (d(j)) {
            return;
        }
        if (this.f9387d == null) {
            h(j, timer);
        } else if (this.f9388e != j) {
            j();
            h(j, timer);
        }
    }

    public void j() {
        ScheduledFuture scheduledFuture = this.f9387d;
        if (scheduledFuture == null) {
            return;
        }
        scheduledFuture.cancel(false);
        this.f9387d = null;
        this.f9388e = -1L;
    }

    f(ScheduledExecutorService scheduledExecutorService, Runtime runtime) {
        this.f9387d = null;
        this.f9388e = -1L;
        this.f9384a = scheduledExecutorService;
        this.f9385b = new ConcurrentLinkedQueue<>();
        this.f9386c = runtime;
    }
}
