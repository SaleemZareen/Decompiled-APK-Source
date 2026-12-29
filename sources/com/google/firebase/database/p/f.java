package com.google.firebase.database.p;

/* JADX INFO: compiled from: AndroidAuthTokenProvider.java */
/* JADX INFO: loaded from: classes.dex */
final /* synthetic */ class f implements Runnable {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final com.google.firebase.database.s.a.b f8588f;

    private f(com.google.firebase.database.s.a.b bVar) {
        this.f8588f = bVar;
    }

    public static Runnable a(com.google.firebase.database.s.a.b bVar) {
        return new f(bVar);
    }

    @Override // java.lang.Runnable
    public void run() {
        this.f8588f.a(null);
    }
}
