package com.google.firebase.installations;

/* JADX INFO: compiled from: FirebaseInstallations.java */
/* JADX INFO: loaded from: classes.dex */
final /* synthetic */ class d implements Runnable {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final f f9181f;
    private final boolean g;

    private d(f fVar, boolean z) {
        this.f9181f = fVar;
        this.g = z;
    }

    public static Runnable a(f fVar, boolean z) {
        return new d(fVar, z);
    }

    @Override // java.lang.Runnable
    public void run() {
        this.f9181f.g(this.g);
    }
}
