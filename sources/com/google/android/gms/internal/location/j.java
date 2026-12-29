package com.google.android.gms.internal.location;

import com.google.android.gms.location.LocationAvailability;
import com.google.android.gms.location.LocationResult;

/* JADX INFO: compiled from: com.google.android.gms:play-services-location@@18.0.0 */
/* JADX INFO: loaded from: classes.dex */
final class j extends com.google.android.gms.location.p {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final com.google.android.gms.common.api.internal.j<com.google.android.gms.location.b> f6261f;

    j(com.google.android.gms.common.api.internal.j<com.google.android.gms.location.b> jVar) {
        this.f6261f = jVar;
    }

    @Override // com.google.android.gms.location.q
    public final void Y0(LocationAvailability locationAvailability) {
        this.f6261f.c(new i(this, locationAvailability));
    }

    @Override // com.google.android.gms.location.q
    public final void f0(LocationResult locationResult) {
        this.f6261f.c(new h(this, locationResult));
    }

    public final synchronized void zzc() {
        this.f6261f.a();
    }
}
