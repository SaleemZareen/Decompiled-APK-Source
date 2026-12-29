package com.google.firebase.database.s;

/* JADX INFO: compiled from: Context.java */
/* JADX INFO: loaded from: classes.dex */
final /* synthetic */ class f implements Runnable {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final com.google.firebase.database.r.c.a f8752f;
    private final String g;

    private f(com.google.firebase.database.r.c.a aVar, String str) {
        this.f8752f = aVar;
        this.g = str;
    }

    public static Runnable a(com.google.firebase.database.r.c.a aVar, String str) {
        return new f(aVar, str);
    }

    @Override // java.lang.Runnable
    public void run() {
        this.f8752f.a(this.g);
    }
}
