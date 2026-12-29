package com.google.firebase.components;

/* JADX INFO: compiled from: ComponentRuntime.java */
/* JADX INFO: loaded from: classes.dex */
final /* synthetic */ class k implements Runnable {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final x f8065f;
    private final com.google.firebase.o.b g;

    private k(x xVar, com.google.firebase.o.b bVar) {
        this.f8065f = xVar;
        this.g = bVar;
    }

    public static Runnable a(x xVar, com.google.firebase.o.b bVar) {
        return new k(xVar, bVar);
    }

    @Override // java.lang.Runnable
    public void run() {
        this.f8065f.d(this.g);
    }
}
