package com.google.android.gms.internal.measurement;

import android.os.Bundle;
import android.os.RemoteException;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-sdk-api@@18.0.2 */
/* JADX INFO: loaded from: classes.dex */
final class c extends w {
    final /* synthetic */ String j;
    final /* synthetic */ String k;
    final /* synthetic */ Bundle l;
    final /* synthetic */ g0 m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    c(g0 g0Var, String str, String str2, Bundle bundle) {
        super(g0Var, true);
        this.m = g0Var;
        this.j = str;
        this.k = str2;
        this.l = bundle;
    }

    @Override // com.google.android.gms.internal.measurement.w
    final void a() throws RemoteException {
        this.m.h.clearConditionalUserProperty(this.j, this.k, this.l);
    }
}
