package com.google.firebase.perf.h;

/* JADX INFO: compiled from: TransportManager.java */
/* JADX INFO: loaded from: classes.dex */
final /* synthetic */ class j implements Runnable {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final k f9417f;
    private final com.google.firebase.perf.i.g g;
    private final com.google.firebase.perf.i.d h;

    private j(k kVar, com.google.firebase.perf.i.g gVar, com.google.firebase.perf.i.d dVar) {
        this.f9417f = kVar;
        this.g = gVar;
        this.h = dVar;
    }

    public static Runnable a(k kVar, com.google.firebase.perf.i.g gVar, com.google.firebase.perf.i.d dVar) {
        return new j(kVar, gVar, dVar);
    }

    @Override // java.lang.Runnable
    public void run() {
        k.s(this.f9417f, this.g, this.h);
    }
}
