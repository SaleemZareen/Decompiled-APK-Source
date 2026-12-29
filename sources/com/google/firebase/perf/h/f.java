package com.google.firebase.perf.h;

/* JADX INFO: compiled from: TransportManager.java */
/* JADX INFO: loaded from: classes.dex */
final /* synthetic */ class f implements Runnable {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final k f9413f;
    private final c g;

    private f(k kVar, c cVar) {
        this.f9413f = kVar;
        this.g = cVar;
    }

    public static Runnable a(k kVar, c cVar) {
        return new f(kVar, cVar);
    }

    @Override // java.lang.Runnable
    public void run() {
        k kVar = this.f9413f;
        c cVar = this.g;
        kVar.z(cVar.f9399a, cVar.f9400b);
    }
}
