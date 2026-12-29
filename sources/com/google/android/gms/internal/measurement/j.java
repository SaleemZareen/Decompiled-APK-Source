package com.google.android.gms.internal.measurement;

import android.os.RemoteException;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-sdk-api@@18.0.2 */
/* JADX INFO: loaded from: classes.dex */
final class j extends w {
    final /* synthetic */ ma j;
    final /* synthetic */ g0 k;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    j(g0 g0Var, ma maVar) {
        super(g0Var, true);
        this.k = g0Var;
        this.j = maVar;
    }

    @Override // com.google.android.gms.internal.measurement.w
    final void a() throws RemoteException {
        this.k.h.getCachedAppInstanceId(this.j);
    }

    @Override // com.google.android.gms.internal.measurement.w
    protected final void b() {
        this.j.p0(null);
    }
}
