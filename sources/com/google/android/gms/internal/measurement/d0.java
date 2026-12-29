package com.google.android.gms.internal.measurement;

import android.app.Activity;
import android.os.RemoteException;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-sdk-api@@18.0.2 */
/* JADX INFO: loaded from: classes.dex */
final class d0 extends w {
    final /* synthetic */ Activity j;
    final /* synthetic */ ma k;
    final /* synthetic */ f0 l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    d0(f0 f0Var, Activity activity, ma maVar) {
        super(f0Var.f6315f, true);
        this.l = f0Var;
        this.j = activity;
        this.k = maVar;
    }

    @Override // com.google.android.gms.internal.measurement.w
    final void a() throws RemoteException {
        this.l.f6315f.h.onActivitySaveInstanceState(com.google.android.gms.dynamic.d.A2(this.j), this.k, this.g);
    }
}
