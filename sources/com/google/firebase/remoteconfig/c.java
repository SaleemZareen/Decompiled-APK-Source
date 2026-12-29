package com.google.firebase.remoteconfig;

/* JADX INFO: compiled from: FirebaseRemoteConfig.java */
/* JADX INFO: loaded from: classes.dex */
final /* synthetic */ class c implements com.google.android.gms.tasks.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final e f9511a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final com.google.android.gms.tasks.j f9512b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final com.google.android.gms.tasks.j f9513c;

    private c(e eVar, com.google.android.gms.tasks.j jVar, com.google.android.gms.tasks.j jVar2) {
        this.f9511a = eVar;
        this.f9512b = jVar;
        this.f9513c = jVar2;
    }

    public static com.google.android.gms.tasks.c a(e eVar, com.google.android.gms.tasks.j jVar, com.google.android.gms.tasks.j jVar2) {
        return new c(eVar, jVar, jVar2);
    }

    @Override // com.google.android.gms.tasks.c
    public Object then(com.google.android.gms.tasks.j jVar) {
        return e.j(this.f9511a, this.f9512b, this.f9513c, jVar);
    }
}
