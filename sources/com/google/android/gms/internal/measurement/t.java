package com.google.android.gms.internal.measurement;

import android.os.RemoteException;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-sdk-api@@18.0.2 */
/* JADX INFO: loaded from: classes.dex */
final class t extends w {
    final /* synthetic */ x j;
    final /* synthetic */ g0 k;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    t(g0 g0Var, x xVar) {
        super(g0Var, true);
        this.k = g0Var;
        this.j = xVar;
    }

    @Override // com.google.android.gms.internal.measurement.w
    final void a() throws RemoteException {
        this.k.h.registerOnMeasurementEventListener(this.j);
    }
}
