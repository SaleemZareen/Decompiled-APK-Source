package com.google.firebase.remoteconfig.internal;

/* JADX INFO: compiled from: ConfigCacheClient.java */
/* JADX INFO: loaded from: classes.dex */
final /* synthetic */ class b implements com.google.android.gms.tasks.i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final e f9531a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final boolean f9532b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final f f9533c;

    private b(e eVar, boolean z, f fVar) {
        this.f9531a = eVar;
        this.f9532b = z;
        this.f9533c = fVar;
    }

    public static com.google.android.gms.tasks.i a(e eVar, boolean z, f fVar) {
        return new b(eVar, z, fVar);
    }

    @Override // com.google.android.gms.tasks.i
    public com.google.android.gms.tasks.j then(Object obj) {
        return e.h(this.f9531a, this.f9532b, this.f9533c, (Void) obj);
    }
}
