package com.google.firebase.perf.e;

import com.google.firebase.perf.util.Timer;

/* JADX INFO: compiled from: MemoryGaugeCollector.java */
/* JADX INFO: loaded from: classes.dex */
final /* synthetic */ class e implements Runnable {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final f f9382f;
    private final Timer g;

    private e(f fVar, Timer timer) {
        this.f9382f = fVar;
        this.g = timer;
    }

    public static Runnable a(f fVar, Timer timer) {
        return new e(fVar, timer);
    }

    @Override // java.lang.Runnable
    public void run() {
        f.e(this.f9382f, this.g);
    }
}
