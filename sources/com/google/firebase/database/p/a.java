package com.google.firebase.database.p;

/* JADX INFO: compiled from: AndroidAuthTokenProvider.java */
/* JADX INFO: loaded from: classes.dex */
final /* synthetic */ class a implements com.google.android.gms.tasks.g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final com.google.firebase.database.s.a.InterfaceC0263a f8582a;

    private a(com.google.firebase.database.s.a.InterfaceC0263a interfaceC0263a) {
        this.f8582a = interfaceC0263a;
    }

    public static com.google.android.gms.tasks.g a(com.google.firebase.database.s.a.InterfaceC0263a interfaceC0263a) {
        return new a(interfaceC0263a);
    }

    @Override // com.google.android.gms.tasks.g
    public void b(Object obj) {
        this.f8582a.b(((com.google.firebase.auth.c) obj).c());
    }
}
