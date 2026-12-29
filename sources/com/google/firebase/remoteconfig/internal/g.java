package com.google.firebase.remoteconfig.internal;

/* JADX INFO: compiled from: ConfigFetchHandler.java */
/* JADX INFO: loaded from: classes.dex */
final /* synthetic */ class g implements com.google.android.gms.tasks.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final k f9552a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final long f9553b;

    private g(k kVar, long j) {
        this.f9552a = kVar;
        this.f9553b = j;
    }

    public static com.google.android.gms.tasks.c a(k kVar, long j) {
        return new g(kVar, j);
    }

    @Override // com.google.android.gms.tasks.c
    public Object then(com.google.android.gms.tasks.j jVar) {
        return this.f9552a.h(jVar, this.f9553b);
    }
}
