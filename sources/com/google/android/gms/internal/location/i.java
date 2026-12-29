package com.google.android.gms.internal.location;

import com.google.android.gms.location.LocationAvailability;

/* JADX INFO: compiled from: com.google.android.gms:play-services-location@@18.0.0 */
/* JADX INFO: loaded from: classes.dex */
final class i implements com.google.android.gms.common.api.internal.j.b<com.google.android.gms.location.b> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ LocationAvailability f6260a;

    i(j jVar, LocationAvailability locationAvailability) {
        this.f6260a = locationAvailability;
    }

    @Override // com.google.android.gms.common.api.internal.j.b
    public final /* bridge */ /* synthetic */ void a(com.google.android.gms.location.b bVar) {
        bVar.onLocationAvailability(this.f6260a);
    }

    @Override // com.google.android.gms.common.api.internal.j.b
    public final void b() {
    }
}
