package com.google.firebase.perf.e;

import com.google.firebase.perf.util.Timer;

/* JADX INFO: compiled from: CpuGaugeCollector.java */
/* JADX INFO: loaded from: classes.dex */
final /* synthetic */ class a implements Runnable {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final c f9373f;
    private final Timer g;

    private a(c cVar, Timer timer) {
        this.f9373f = cVar;
        this.g = timer;
    }

    public static Runnable a(c cVar, Timer timer) {
        return new a(cVar, timer);
    }

    @Override // java.lang.Runnable
    public void run() {
        c.g(this.f9373f, this.g);
    }
}
