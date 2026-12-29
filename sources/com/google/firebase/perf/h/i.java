package com.google.firebase.perf.h;

/* JADX INFO: compiled from: TransportManager.java */
/* JADX INFO: loaded from: classes.dex */
final /* synthetic */ class i implements Runnable {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final k f9416f;
    private final com.google.firebase.perf.i.h g;
    private final com.google.firebase.perf.i.d h;

    private i(k kVar, com.google.firebase.perf.i.h hVar, com.google.firebase.perf.i.d dVar) {
        this.f9416f = kVar;
        this.g = hVar;
        this.h = dVar;
    }

    public static Runnable a(k kVar, com.google.firebase.perf.i.h hVar, com.google.firebase.perf.i.d dVar) {
        return new i(kVar, hVar, dVar);
    }

    @Override // java.lang.Runnable
    public void run() {
        k.r(this.f9416f, this.g, this.h);
    }
}
