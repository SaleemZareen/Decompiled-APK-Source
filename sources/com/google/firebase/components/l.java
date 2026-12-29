package com.google.firebase.components;

/* JADX INFO: compiled from: ComponentRuntime.java */
/* JADX INFO: loaded from: classes.dex */
final /* synthetic */ class l implements Runnable {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final u f8066f;
    private final com.google.firebase.o.b g;

    private l(u uVar, com.google.firebase.o.b bVar) {
        this.f8066f = uVar;
        this.g = bVar;
    }

    public static Runnable a(u uVar, com.google.firebase.o.b bVar) {
        return new l(uVar, bVar);
    }

    @Override // java.lang.Runnable
    public void run() {
        this.f8066f.a(this.g);
    }
}
