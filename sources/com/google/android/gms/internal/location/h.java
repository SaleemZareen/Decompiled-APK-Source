package com.google.android.gms.internal.location;

import com.google.android.gms.location.LocationResult;

/* JADX INFO: compiled from: com.google.android.gms:play-services-location@@18.0.0 */
/* JADX INFO: loaded from: classes.dex */
final class h implements com.google.android.gms.common.api.internal.j.b<com.google.android.gms.location.b> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ LocationResult f6259a;

    h(j jVar, LocationResult locationResult) {
        this.f6259a = locationResult;
    }

    @Override // com.google.android.gms.common.api.internal.j.b
    public final /* bridge */ /* synthetic */ void a(com.google.android.gms.location.b bVar) {
        bVar.onLocationResult(this.f6259a);
    }

    @Override // com.google.android.gms.common.api.internal.j.b
    public final void b() {
    }
}
