package com.google.android.gms.internal.measurement;

import android.os.RemoteException;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-sdk-api@@18.0.2 */
/* JADX INFO: loaded from: classes.dex */
final class o extends w {
    final /* synthetic */ String j;
    final /* synthetic */ Object k;
    final /* synthetic */ g0 l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    o(g0 g0Var, boolean z, int i, String str, Object obj, Object obj2, Object obj3) {
        super(g0Var, false);
        this.l = g0Var;
        this.j = str;
        this.k = obj;
    }

    @Override // com.google.android.gms.internal.measurement.w
    final void a() throws RemoteException {
        this.l.h.logHealthData(5, this.j, com.google.android.gms.dynamic.d.A2(this.k), com.google.android.gms.dynamic.d.A2(null), com.google.android.gms.dynamic.d.A2(null));
    }
}
