package com.google.firebase.remoteconfig;

/* JADX INFO: compiled from: FirebaseRemoteConfig.java */
/* JADX INFO: loaded from: classes.dex */
final /* synthetic */ class b implements com.google.android.gms.tasks.i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final e f9510a;

    private b(e eVar) {
        this.f9510a = eVar;
    }

    public static com.google.android.gms.tasks.i a(e eVar) {
        return new b(eVar);
    }

    @Override // com.google.android.gms.tasks.i
    public com.google.android.gms.tasks.j then(Object obj) {
        return this.f9510a.b();
    }
}
