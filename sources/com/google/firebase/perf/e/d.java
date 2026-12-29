package com.google.firebase.perf.e;

import com.google.firebase.perf.util.Timer;

/* JADX INFO: compiled from: MemoryGaugeCollector.java */
/* JADX INFO: loaded from: classes.dex */
final /* synthetic */ class d implements Runnable {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final f f9381f;
    private final Timer g;

    private d(f fVar, Timer timer) {
        this.f9381f = fVar;
        this.g = timer;
    }

    public static Runnable a(f fVar, Timer timer) {
        return new d(fVar, timer);
    }

    @Override // java.lang.Runnable
    public void run() {
        f.f(this.f9381f, this.g);
    }
}
