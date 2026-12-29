package com.google.firebase.database.p;

/* JADX INFO: compiled from: AndroidAuthTokenProvider.java */
/* JADX INFO: loaded from: classes.dex */
final /* synthetic */ class d implements Runnable {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final com.google.firebase.database.s.a.b f8586f;
    private final com.google.firebase.p.b g;

    private d(com.google.firebase.database.s.a.b bVar, com.google.firebase.p.b bVar2) {
        this.f8586f = bVar;
        this.g = bVar2;
    }

    public static Runnable a(com.google.firebase.database.s.a.b bVar, com.google.firebase.p.b bVar2) {
        return new d(bVar, bVar2);
    }

    @Override // java.lang.Runnable
    public void run() {
        this.f8586f.a(this.g.a());
    }
}
