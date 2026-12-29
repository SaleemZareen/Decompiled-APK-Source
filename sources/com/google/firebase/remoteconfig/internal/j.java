package com.google.firebase.remoteconfig.internal;

/* JADX INFO: compiled from: ConfigFetchHandler.java */
/* JADX INFO: loaded from: classes.dex */
final /* synthetic */ class j implements com.google.android.gms.tasks.i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final k.a f9560a;

    private j(k.a aVar) {
        this.f9560a = aVar;
    }

    public static com.google.android.gms.tasks.i a(k.a aVar) {
        return new j(aVar);
    }

    @Override // com.google.android.gms.tasks.i
    public com.google.android.gms.tasks.j then(Object obj) {
        return com.google.android.gms.tasks.m.f(this.f9560a);
    }
}
