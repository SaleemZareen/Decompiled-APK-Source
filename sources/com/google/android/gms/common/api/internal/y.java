package com.google.android.gms.common.api.internal;

/* JADX INFO: compiled from: com.google.android.gms:play-services-base@@18.0.1 */
/* JADX INFO: loaded from: classes.dex */
final class y implements com.google.android.gms.tasks.e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ com.google.android.gms.tasks.k f4955a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ z f4956b;

    y(z zVar, com.google.android.gms.tasks.k kVar) {
        this.f4956b = zVar;
        this.f4955a = kVar;
    }

    @Override // com.google.android.gms.tasks.e
    public final void onComplete(com.google.android.gms.tasks.j jVar) {
        this.f4956b.f4960b.remove(this.f4955a);
    }
}
