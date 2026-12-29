package com.google.android.gms.internal.measurement;

import android.os.RemoteException;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-sdk-api@@18.0.2 */
/* JADX INFO: loaded from: classes.dex */
final class v extends w {
    final /* synthetic */ String j;
    final /* synthetic */ String k;
    final /* synthetic */ Object l;
    final /* synthetic */ boolean m;
    final /* synthetic */ g0 n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    v(g0 g0Var, String str, String str2, Object obj, boolean z) {
        super(g0Var, true);
        this.n = g0Var;
        this.j = str;
        this.k = str2;
        this.l = obj;
        this.m = z;
    }

    @Override // com.google.android.gms.internal.measurement.w
    final void a() throws RemoteException {
        this.n.h.setUserProperty(this.j, this.k, com.google.android.gms.dynamic.d.A2(this.l), this.m, this.f6494f);
    }
}
