package com.google.android.gms.common.api.internal;

import android.os.Bundle;
import com.google.android.gms.common.ConnectionResult;

/* JADX INFO: compiled from: com.google.android.gms:play-services-base@@18.0.1 */
/* JADX INFO: loaded from: classes.dex */
public final class j3 implements com.google.android.gms.common.api.d.b, com.google.android.gms.common.api.d.c {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final com.google.android.gms.common.api.a<?> f4858f;
    private final boolean g;
    private k3 h;

    public j3(com.google.android.gms.common.api.a<?> aVar, boolean z) {
        this.f4858f = aVar;
        this.g = z;
    }

    private final k3 b() {
        com.google.android.gms.common.internal.p.l(this.h, "Callbacks must be attached to a ClientConnectionHelper instance before connecting the client.");
        return this.h;
    }

    public final void a(k3 k3Var) {
        this.h = k3Var;
    }

    @Override // com.google.android.gms.common.api.internal.f
    public final void onConnected(Bundle bundle) {
        b().onConnected(bundle);
    }

    @Override // com.google.android.gms.common.api.internal.m
    public final void onConnectionFailed(ConnectionResult connectionResult) {
        b().d2(connectionResult, this.f4858f, this.g);
    }

    @Override // com.google.android.gms.common.api.internal.f
    public final void onConnectionSuspended(int i) {
        b().onConnectionSuspended(i);
    }
}
