package com.google.firebase.installations;

/* JADX INFO: compiled from: FirebaseInstallations.java */
/* JADX INFO: loaded from: classes.dex */
final /* synthetic */ class e implements Runnable {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final f f9182f;
    private final boolean g;

    private e(f fVar, boolean z) {
        this.f9182f = fVar;
        this.g = z;
    }

    public static Runnable a(f fVar, boolean z) {
        return new e(fVar, z);
    }

    @Override // java.lang.Runnable
    public void run() {
        this.f9182f.f(this.g);
    }
}
