package com.google.firebase.perf.h;

import android.content.Context;
import com.google.firebase.perf.i.l;
import com.google.firebase.perf.util.Timer;
import java.util.List;
import java.util.Random;
import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: RateLimiter.java */
/* JADX INFO: loaded from: classes.dex */
final class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final float f9401a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private boolean f9402b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private a f9403c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private a f9404d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final com.google.firebase.perf.d.a f9405e;

    /* JADX INFO: compiled from: RateLimiter.java */
    static class a {
        private static final com.google.firebase.perf.g.a k = com.google.firebase.perf.g.a.e();
        private static final long l = TimeUnit.SECONDS.toMicros(1);

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private long f9406a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private double f9407b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private Timer f9408c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private long f9409d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private final com.google.firebase.perf.util.a f9410e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private double f9411f;
        private long g;
        private double h;
        private long i;
        private final boolean j;

        a(double d2, long j, com.google.firebase.perf.util.a aVar, com.google.firebase.perf.d.a aVar2, String str, boolean z) {
            this.f9410e = aVar;
            this.f9406a = j;
            this.f9407b = d2;
            this.f9409d = j;
            this.f9408c = aVar.a();
            g(aVar2, str, z);
            this.j = z;
        }

        private static long c(com.google.firebase.perf.d.a aVar, String str) {
            return str == "Trace" ? aVar.C() : aVar.o();
        }

        private static long d(com.google.firebase.perf.d.a aVar, String str) {
            return str == "Trace" ? aVar.r() : aVar.r();
        }

        private static long e(com.google.firebase.perf.d.a aVar, String str) {
            return str == "Trace" ? aVar.D() : aVar.p();
        }

        private static long f(com.google.firebase.perf.d.a aVar, String str) {
            return str == "Trace" ? aVar.r() : aVar.r();
        }

        private void g(com.google.firebase.perf.d.a aVar, String str, boolean z) {
            long jF = f(aVar, str);
            long jE = e(aVar, str);
            double d2 = jE;
            double d3 = jF;
            Double.isNaN(d2);
            Double.isNaN(d3);
            double d4 = d2 / d3;
            this.f9411f = d4;
            this.g = jE;
            if (z) {
                k.b("Foreground %s logging rate:%f, burst capacity:%d", str, Double.valueOf(d4), Long.valueOf(this.g));
            }
            long jD = d(aVar, str);
            long jC = c(aVar, str);
            double d5 = jC;
            double d6 = jD;
            Double.isNaN(d5);
            Double.isNaN(d6);
            double d7 = d5 / d6;
            this.h = d7;
            this.i = jC;
            if (z) {
                k.b("Background %s logging rate:%f, capacity:%d", str, Double.valueOf(d7), Long.valueOf(this.i));
            }
        }

        synchronized void a(boolean z) {
            try {
                this.f9407b = z ? this.f9411f : this.h;
                this.f9406a = z ? this.g : this.i;
            } catch (Throwable th) {
                throw th;
            }
        }

        synchronized boolean b(com.google.firebase.perf.i.i iVar) {
            Timer timerA = this.f9410e.a();
            double dC = this.f9408c.c(timerA);
            double d2 = this.f9407b;
            Double.isNaN(dC);
            double d3 = dC * d2;
            double d4 = l;
            Double.isNaN(d4);
            long jMin = Math.min(this.f9409d + Math.max(0L, (long) (d3 / d4)), this.f9406a);
            this.f9409d = jMin;
            if (jMin > 0) {
                this.f9409d = jMin - 1;
                this.f9408c = timerA;
                return true;
            }
            if (this.j) {
                k.i("Exceeded log rate limit, dropping the log.");
            }
            return false;
        }
    }

    public d(Context context, double d2, long j) {
        this(d2, j, new com.google.firebase.perf.util.a(), c(), com.google.firebase.perf.d.a.f());
        this.f9402b = com.google.firebase.perf.util.i.b(context);
    }

    static float c() {
        return new Random().nextFloat();
    }

    private boolean d(List<com.google.firebase.perf.i.k> list) {
        return list.size() > 0 && list.get(0).W() > 0 && list.get(0).V(0) == l.GAUGES_AND_SYSTEM_EVENTS;
    }

    private boolean e() {
        return this.f9401a < this.f9405e.q();
    }

    private boolean f() {
        return this.f9401a < this.f9405e.E();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void a(boolean z) {
        this.f9403c.a(z);
        this.f9404d.a(z);
    }

    boolean b(com.google.firebase.perf.i.i iVar) {
        if (iVar.k() && !f() && !d(iVar.m().p0())) {
            return false;
        }
        if (iVar.r() && !e() && !d(iVar.s().m0())) {
            return false;
        }
        if (!g(iVar)) {
            return true;
        }
        if (iVar.r()) {
            return this.f9404d.b(iVar);
        }
        if (iVar.k()) {
            return this.f9403c.b(iVar);
        }
        return false;
    }

    boolean g(com.google.firebase.perf.i.i iVar) {
        return (!iVar.k() || (!(iVar.m().o0().equals(com.google.firebase.perf.util.c.FOREGROUND_TRACE_NAME.toString()) || iVar.m().o0().equals(com.google.firebase.perf.util.c.BACKGROUND_TRACE_NAME.toString())) || iVar.m().g0() <= 0)) && !iVar.c();
    }

    d(double d2, long j, com.google.firebase.perf.util.a aVar, float f2, com.google.firebase.perf.d.a aVar2) {
        boolean z = false;
        this.f9402b = false;
        this.f9403c = null;
        this.f9404d = null;
        if (0.0f <= f2 && f2 < 1.0f) {
            z = true;
        }
        com.google.firebase.perf.util.i.a(z, "Sampling bucket ID should be in range [0.0f, 1.0f).");
        this.f9401a = f2;
        this.f9405e = aVar2;
        this.f9403c = new a(d2, j, aVar, aVar2, "Trace", this.f9402b);
        this.f9404d = new a(d2, j, aVar, aVar2, "Network", this.f9402b);
    }
}
