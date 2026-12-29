package com.google.android.gms.internal.measurement;

import android.os.Bundle;
import android.os.RemoteException;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-sdk-api@@18.0.2 */
/* JADX INFO: loaded from: classes.dex */
final class b extends w {
    final /* synthetic */ Bundle j;
    final /* synthetic */ g0 k;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    b(g0 g0Var, Bundle bundle) {
        super(g0Var, true);
        this.k = g0Var;
        this.j = bundle;
    }

    @Override // com.google.android.gms.internal.measurement.w
    final void a() throws RemoteException {
        this.k.h.setConditionalUserProperty(this.j, this.f6494f);
    }
}
