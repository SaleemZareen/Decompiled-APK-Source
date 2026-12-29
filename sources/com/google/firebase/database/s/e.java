package com.google.firebase.database.s;

/* JADX INFO: compiled from: Context.java */
/* JADX INFO: loaded from: classes.dex */
final /* synthetic */ class e implements Runnable {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final com.google.firebase.database.r.c.a f8749f;
    private final String g;

    private e(com.google.firebase.database.r.c.a aVar, String str) {
        this.f8749f = aVar;
        this.g = str;
    }

    public static Runnable a(com.google.firebase.database.r.c.a aVar, String str) {
        return new e(aVar, str);
    }

    @Override // java.lang.Runnable
    public void run() {
        this.f8749f.b(this.g);
    }
}
