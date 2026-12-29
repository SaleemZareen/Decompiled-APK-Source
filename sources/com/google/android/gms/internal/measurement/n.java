package com.google.android.gms.internal.measurement;

import android.os.RemoteException;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-sdk-api@@18.0.2 */
/* JADX INFO: loaded from: classes.dex */
final class n extends w {
    final /* synthetic */ String j;
    final /* synthetic */ String k;
    final /* synthetic */ boolean l;
    final /* synthetic */ ma m;
    final /* synthetic */ g0 n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    n(g0 g0Var, String str, String str2, boolean z, ma maVar) {
        super(g0Var, true);
        this.n = g0Var;
        this.j = str;
        this.k = str2;
        this.l = z;
        this.m = maVar;
    }

    @Override // com.google.android.gms.internal.measurement.w
    final void a() throws RemoteException {
        this.n.h.getUserProperties(this.j, this.k, this.l, this.m);
    }

    @Override // com.google.android.gms.internal.measurement.w
    protected final void b() {
        this.m.p0(null);
    }
}
