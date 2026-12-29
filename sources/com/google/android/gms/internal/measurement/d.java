package com.google.android.gms.internal.measurement;

import android.os.RemoteException;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-sdk-api@@18.0.2 */
/* JADX INFO: loaded from: classes.dex */
final class d extends w {
    final /* synthetic */ String j;
    final /* synthetic */ String k;
    final /* synthetic */ ma l;
    final /* synthetic */ g0 m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    d(g0 g0Var, String str, String str2, ma maVar) {
        super(g0Var, true);
        this.m = g0Var;
        this.j = str;
        this.k = str2;
        this.l = maVar;
    }

    @Override // com.google.android.gms.internal.measurement.w
    final void a() throws RemoteException {
        this.m.h.getConditionalUserProperties(this.j, this.k, this.l);
    }

    @Override // com.google.android.gms.internal.measurement.w
    protected final void b() {
        this.l.p0(null);
    }
}
