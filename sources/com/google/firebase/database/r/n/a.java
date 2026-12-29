package com.google.firebase.database.r.n;

import com.google.firebase.database.t.c;
import com.google.firebase.database.t.d;
import java.util.Random;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: RetryHelper.java */
/* JADX INFO: loaded from: classes.dex */
public class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final ScheduledExecutorService f8710a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final c f8711b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final long f8712c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final long f8713d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final double f8714e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final double f8715f;
    private final Random g;
    private ScheduledFuture<?> h;
    private long i;
    private boolean j;

    /* JADX INFO: renamed from: com.google.firebase.database.r.n.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: RetryHelper.java */
    class RunnableC0262a implements Runnable {

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final /* synthetic */ Runnable f8716f;

        RunnableC0262a(Runnable runnable) {
            this.f8716f = runnable;
        }

        @Override // java.lang.Runnable
        public void run() {
            a.this.h = null;
            this.f8716f.run();
        }
    }

    /* JADX INFO: compiled from: RetryHelper.java */
    public static class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final ScheduledExecutorService f8717a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private long f8718b = 1000;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private double f8719c = 0.5d;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private long f8720d = 30000;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private double f8721e = 1.3d;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private final c f8722f;

        public b(ScheduledExecutorService scheduledExecutorService, d dVar, String str) {
            this.f8717a = scheduledExecutorService;
            this.f8722f = new c(dVar, str);
        }

        public a a() {
            return new a(this.f8717a, this.f8722f, this.f8718b, this.f8720d, this.f8721e, this.f8719c, null);
        }

        public b b(double d2) {
            if (d2 >= 0.0d && d2 <= 1.0d) {
                this.f8719c = d2;
                return this;
            }
            throw new IllegalArgumentException("Argument out of range: " + d2);
        }

        public b c(long j) {
            this.f8720d = j;
            return this;
        }

        public b d(long j) {
            this.f8718b = j;
            return this;
        }

        public b e(double d2) {
            this.f8721e = d2;
            return this;
        }
    }

    /* synthetic */ a(ScheduledExecutorService scheduledExecutorService, c cVar, long j, long j2, double d2, double d3, RunnableC0262a runnableC0262a) {
        this(scheduledExecutorService, cVar, j, j2, d2, d3);
    }

    public void b() {
        if (this.h != null) {
            this.f8711b.b("Cancelling existing retry attempt", new Object[0]);
            this.h.cancel(false);
            this.h = null;
        } else {
            this.f8711b.b("No existing retry attempt to cancel", new Object[0]);
        }
        this.i = 0L;
    }

    public void c(Runnable runnable) {
        RunnableC0262a runnableC0262a = new RunnableC0262a(runnable);
        if (this.h != null) {
            this.f8711b.b("Cancelling previous scheduled retry", new Object[0]);
            this.h.cancel(false);
            this.h = null;
        }
        long jNextDouble = 0;
        if (!this.j) {
            long j = this.i;
            if (j == 0) {
                this.i = this.f8712c;
            } else {
                double d2 = j;
                double d3 = this.f8715f;
                Double.isNaN(d2);
                this.i = Math.min((long) (d2 * d3), this.f8713d);
            }
            double d4 = this.f8714e;
            long j2 = this.i;
            double d5 = j2;
            Double.isNaN(d5);
            double d6 = j2;
            Double.isNaN(d6);
            jNextDouble = (long) (((1.0d - d4) * d5) + (d4 * d6 * this.g.nextDouble()));
        }
        this.j = false;
        this.f8711b.b("Scheduling retry in %dms", Long.valueOf(jNextDouble));
        this.h = this.f8710a.schedule(runnableC0262a, jNextDouble, TimeUnit.MILLISECONDS);
    }

    public void d() {
        this.i = this.f8713d;
    }

    public void e() {
        this.j = true;
        this.i = 0L;
    }

    private a(ScheduledExecutorService scheduledExecutorService, c cVar, long j, long j2, double d2, double d3) {
        this.g = new Random();
        this.j = true;
        this.f8710a = scheduledExecutorService;
        this.f8711b = cVar;
        this.f8712c = j;
        this.f8713d = j2;
        this.f8715f = d2;
        this.f8714e = d3;
    }
}
