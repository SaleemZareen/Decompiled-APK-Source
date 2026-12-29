package com.google.android.gms.internal.measurement;

import android.os.RemoteException;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-sdk-api@@18.0.2 */
/* JADX INFO: loaded from: classes.dex */
final class g extends w {
    final /* synthetic */ String j;
    final /* synthetic */ g0 k;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    g(g0 g0Var, String str) {
        super(g0Var, true);
        this.k = g0Var;
        this.j = str;
    }

    @Override // com.google.android.gms.internal.measurement.w
    final void a() throws RemoteException {
        this.k.h.beginAdUnitExposure(this.j, this.g);
    }
}
