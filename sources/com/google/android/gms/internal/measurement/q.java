package com.google.android.gms.internal.measurement;

import android.os.RemoteException;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-sdk-api@@18.0.2 */
/* JADX INFO: loaded from: classes.dex */
final class q extends w {
    final /* synthetic */ String j;
    final /* synthetic */ ma k;
    final /* synthetic */ g0 l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    q(g0 g0Var, String str, ma maVar) {
        super(g0Var, true);
        this.l = g0Var;
        this.j = str;
        this.k = maVar;
    }

    @Override // com.google.android.gms.internal.measurement.w
    final void a() throws RemoteException {
        this.l.h.getMaxUserProperties(this.j, this.k);
    }

    @Override // com.google.android.gms.internal.measurement.w
    protected final void b() {
        this.k.p0(null);
    }
}
