package org.apache.http.h0;

import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: PoolEntry.java */
/* JADX INFO: loaded from: classes2.dex */
public abstract class a<T, C> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f12618a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final T f12619b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final C f12620c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final long f12621d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final long f12622e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private long f12623f;
    private long g;
    private volatile Object h;

    public a(String str, T t, C c2, long j, TimeUnit timeUnit) {
        org.apache.http.j0.a.i(t, "Route");
        org.apache.http.j0.a.i(c2, "Connection");
        org.apache.http.j0.a.i(timeUnit, "Time unit");
        this.f12618a = str;
        this.f12619b = t;
        this.f12620c = c2;
        long jCurrentTimeMillis = System.currentTimeMillis();
        this.f12621d = jCurrentTimeMillis;
        this.f12623f = jCurrentTimeMillis;
        if (j > 0) {
            long millis = jCurrentTimeMillis + timeUnit.toMillis(j);
            this.f12622e = millis > 0 ? millis : Long.MAX_VALUE;
        } else {
            this.f12622e = Long.MAX_VALUE;
        }
        this.g = this.f12622e;
    }

    public C a() {
        return this.f12620c;
    }

    public synchronized long b() {
        return this.g;
    }

    public T c() {
        return this.f12619b;
    }

    public synchronized boolean d(long j) {
        return j >= this.g;
    }

    public void e(Object obj) {
        this.h = obj;
    }

    public synchronized void f(long j, TimeUnit timeUnit) {
        org.apache.http.j0.a.i(timeUnit, "Time unit");
        long jCurrentTimeMillis = System.currentTimeMillis();
        this.f12623f = jCurrentTimeMillis;
        this.g = Math.min(j > 0 ? jCurrentTimeMillis + timeUnit.toMillis(j) : Long.MAX_VALUE, this.f12622e);
    }

    public String toString() {
        return "[id:" + this.f12618a + "][route:" + this.f12619b + "][state:" + this.h + "]";
    }
}
