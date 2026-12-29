package com.google.firebase.installations.q;

import com.google.firebase.installations.n;
import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: RequestLimiter.java */
/* JADX INFO: loaded from: classes.dex */
class e {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final long f9243d = TimeUnit.HOURS.toMillis(24);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final long f9244e = TimeUnit.MINUTES.toMillis(30);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final n f9245a = n.c();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private long f9246b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f9247c;

    e() {
    }

    private synchronized long a(int i) {
        if (!c(i)) {
            return f9243d;
        }
        double dPow = Math.pow(2.0d, this.f9247c);
        double dE = this.f9245a.e();
        Double.isNaN(dE);
        return (long) Math.min(dPow + dE, f9244e);
    }

    private static boolean c(int i) {
        return i == 429 || (i >= 500 && i < 600);
    }

    private static boolean d(int i) {
        return (i >= 200 && i < 300) || i == 401 || i == 404;
    }

    private synchronized void e() {
        this.f9247c = 0;
    }

    public synchronized boolean b() {
        return this.f9247c == 0 || this.f9245a.a() > this.f9246b;
    }

    public synchronized void f(int i) {
        if (d(i)) {
            e();
            return;
        }
        this.f9247c++;
        this.f9246b = this.f9245a.a() + a(i);
    }
}
