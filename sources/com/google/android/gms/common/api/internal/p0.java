package com.google.android.gms.common.api.internal;

import android.os.Bundle;
import com.google.android.gms.common.ConnectionResult;

/* JADX INFO: compiled from: com.google.android.gms:play-services-base@@18.0.1 */
/* JADX INFO: loaded from: classes.dex */
final class p0 implements com.google.android.gms.common.api.d.b, com.google.android.gms.common.api.d.c {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    final /* synthetic */ s0 f4897f;

    /* synthetic */ p0(s0 s0Var, o0 o0Var) {
        this.f4897f = s0Var;
    }

    @Override // com.google.android.gms.common.api.internal.f
    public final void onConnected(Bundle bundle) {
        com.google.android.gms.common.internal.p.k(this.f4897f.r);
        b.d.a.c.e.f fVar = this.f4897f.k;
        com.google.android.gms.common.internal.p.k(fVar);
        fVar.j(new n0(this.f4897f));
    }

    @Override // com.google.android.gms.common.api.internal.m
    public final void onConnectionFailed(ConnectionResult connectionResult) {
        this.f4897f.f4907b.lock();
        try {
            if (this.f4897f.q(connectionResult)) {
                this.f4897f.i();
                this.f4897f.n();
            } else {
                this.f4897f.l(connectionResult);
            }
        } finally {
            this.f4897f.f4907b.unlock();
        }
    }

    @Override // com.google.android.gms.common.api.internal.f
    public final void onConnectionSuspended(int i) {
    }
}
