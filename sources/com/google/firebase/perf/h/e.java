package com.google.firebase.perf.h;

/* JADX INFO: compiled from: TransportManager.java */
/* JADX INFO: loaded from: classes.dex */
final /* synthetic */ class e implements Runnable {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final k f9412f;

    private e(k kVar) {
        this.f9412f = kVar;
    }

    public static Runnable a(k kVar) {
        return new e(kVar);
    }

    @Override // java.lang.Runnable
    public void run() {
        this.f9412f.y();
    }
}
