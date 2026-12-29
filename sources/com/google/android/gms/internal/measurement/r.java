package com.google.android.gms.internal.measurement;

import android.os.RemoteException;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-sdk-api@@18.0.2 */
/* JADX INFO: loaded from: classes.dex */
final class r extends w {
    final /* synthetic */ boolean j;
    final /* synthetic */ g0 k;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    r(g0 g0Var, boolean z) {
        super(g0Var, true);
        this.k = g0Var;
        this.j = z;
    }

    @Override // com.google.android.gms.internal.measurement.w
    final void a() throws RemoteException {
        this.k.h.setDataCollectionEnabled(this.j);
    }
}
