package com.google.firebase.perf.e;

import com.google.firebase.perf.util.Timer;

/* JADX INFO: compiled from: CpuGaugeCollector.java */
/* JADX INFO: loaded from: classes.dex */
final /* synthetic */ class b implements Runnable {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final c f9374f;
    private final Timer g;

    private b(c cVar, Timer timer) {
        this.f9374f = cVar;
        this.g = timer;
    }

    public static Runnable a(c cVar, Timer timer) {
        return new b(cVar, timer);
    }

    @Override // java.lang.Runnable
    public void run() {
        c.f(this.f9374f, this.g);
    }
}
