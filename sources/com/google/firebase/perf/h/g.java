package com.google.firebase.perf.h;

/* JADX INFO: compiled from: TransportManager.java */
/* JADX INFO: loaded from: classes.dex */
final /* synthetic */ class g implements Runnable {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final k f9414f;

    private g(k kVar) {
        this.f9414f = kVar;
    }

    public static Runnable a(k kVar) {
        return new g(kVar);
    }

    @Override // java.lang.Runnable
    public void run() {
        k kVar = this.f9414f;
        kVar.o.a(kVar.r);
    }
}
