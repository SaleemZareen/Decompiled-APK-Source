package com.google.firebase.remoteconfig;

/* JADX INFO: compiled from: FirebaseRemoteConfig.java */
/* JADX INFO: loaded from: classes.dex */
final /* synthetic */ class a implements com.google.android.gms.tasks.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final e f9509a;

    private a(e eVar) {
        this.f9509a = eVar;
    }

    public static com.google.android.gms.tasks.c a(e eVar) {
        return new a(eVar);
    }

    @Override // com.google.android.gms.tasks.c
    public Object then(com.google.android.gms.tasks.j jVar) {
        return Boolean.valueOf(this.f9509a.m(jVar));
    }
}
