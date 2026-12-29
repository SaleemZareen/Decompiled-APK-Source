package com.google.android.gms.internal.measurement;

import android.app.Activity;
import android.os.RemoteException;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-sdk-api@@18.0.2 */
/* JADX INFO: loaded from: classes.dex */
final class a0 extends w {
    final /* synthetic */ Activity j;
    final /* synthetic */ f0 k;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    a0(f0 f0Var, Activity activity) {
        super(f0Var.f6315f, true);
        this.k = f0Var;
        this.j = activity;
    }

    @Override // com.google.android.gms.internal.measurement.w
    final void a() throws RemoteException {
        this.k.f6315f.h.onActivityResumed(com.google.android.gms.dynamic.d.A2(this.j), this.g);
    }
}
