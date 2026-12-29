package com.google.android.gms.internal.location;

import android.location.Location;

/* JADX INFO: compiled from: com.google.android.gms:play-services-location@@18.0.0 */
/* JADX INFO: loaded from: classes.dex */
final class m extends com.google.android.gms.location.s {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final com.google.android.gms.common.api.internal.j<com.google.android.gms.location.c> f6263f;

    @Override // com.google.android.gms.location.t
    public final synchronized void Q(Location location) {
        this.f6263f.c(new l(this, location));
    }
}
