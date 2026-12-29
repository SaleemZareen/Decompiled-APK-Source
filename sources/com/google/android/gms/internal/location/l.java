package com.google.android.gms.internal.location;

import android.location.Location;

/* JADX INFO: compiled from: com.google.android.gms:play-services-location@@18.0.0 */
/* JADX INFO: loaded from: classes.dex */
final class l implements com.google.android.gms.common.api.internal.j.b<com.google.android.gms.location.c> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ Location f6262a;

    l(m mVar, Location location) {
        this.f6262a = location;
    }

    @Override // com.google.android.gms.common.api.internal.j.b
    public final /* bridge */ /* synthetic */ void a(com.google.android.gms.location.c cVar) {
        cVar.a(this.f6262a);
    }

    @Override // com.google.android.gms.common.api.internal.j.b
    public final void b() {
    }
}
