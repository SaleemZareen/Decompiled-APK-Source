package com.google.android.gms.internal.measurement;

import android.app.Activity;
import android.os.RemoteException;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-sdk-api@@18.0.2 */
/* JADX INFO: loaded from: classes.dex */
final class e extends w {
    final /* synthetic */ Activity j;
    final /* synthetic */ String k;
    final /* synthetic */ String l;
    final /* synthetic */ g0 m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    e(g0 g0Var, Activity activity, String str, String str2) {
        super(g0Var, true);
        this.m = g0Var;
        this.j = activity;
        this.k = str;
        this.l = str2;
    }

    @Override // com.google.android.gms.internal.measurement.w
    final void a() throws RemoteException {
        this.m.h.setCurrentScreen(com.google.android.gms.dynamic.d.A2(this.j), this.k, this.l, this.f6494f);
    }
}
