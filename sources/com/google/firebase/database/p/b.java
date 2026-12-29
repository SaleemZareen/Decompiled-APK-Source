package com.google.firebase.database.p;

/* JADX INFO: compiled from: AndroidAuthTokenProvider.java */
/* JADX INFO: loaded from: classes.dex */
final /* synthetic */ class b implements com.google.android.gms.tasks.f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final com.google.firebase.database.s.a.InterfaceC0263a f8583a;

    private b(com.google.firebase.database.s.a.InterfaceC0263a interfaceC0263a) {
        this.f8583a = interfaceC0263a;
    }

    public static com.google.android.gms.tasks.f a(com.google.firebase.database.s.a.InterfaceC0263a interfaceC0263a) {
        return new b(interfaceC0263a);
    }

    @Override // com.google.android.gms.tasks.f
    public void c(Exception exc) {
        e.a.f(this.f8583a, exc);
    }
}
