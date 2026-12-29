package com.google.firebase.perf.internal;

/* JADX INFO: compiled from: GaugeManager.java */
/* JADX INFO: loaded from: classes.dex */
final /* synthetic */ class g implements Runnable {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final GaugeManager f9455f;
    private final String g;
    private final com.google.firebase.perf.i.d h;

    private g(GaugeManager gaugeManager, String str, com.google.firebase.perf.i.d dVar) {
        this.f9455f = gaugeManager;
        this.g = str;
        this.h = dVar;
    }

    public static Runnable a(GaugeManager gaugeManager, String str, com.google.firebase.perf.i.d dVar) {
        return new g(gaugeManager, str, dVar);
    }

    @Override // java.lang.Runnable
    public void run() {
        this.f9455f.syncFlush(this.g, this.h);
    }
}
