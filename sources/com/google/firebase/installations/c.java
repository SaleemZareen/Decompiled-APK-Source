package com.google.firebase.installations;

/* JADX INFO: compiled from: FirebaseInstallations.java */
/* JADX INFO: loaded from: classes.dex */
final /* synthetic */ class c implements Runnable {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final f f9180f;

    private c(f fVar) {
        this.f9180f = fVar;
    }

    public static Runnable a(f fVar) {
        return new c(fVar);
    }

    @Override // java.lang.Runnable
    public void run() {
        this.f9180f.g(false);
    }
}
