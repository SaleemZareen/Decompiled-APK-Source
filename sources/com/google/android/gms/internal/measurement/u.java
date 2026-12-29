package com.google.android.gms.internal.measurement;

import android.os.Bundle;
import android.os.RemoteException;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-sdk-api@@18.0.2 */
/* JADX INFO: loaded from: classes.dex */
final class u extends w {
    final /* synthetic */ Long j;
    final /* synthetic */ String k;
    final /* synthetic */ String l;
    final /* synthetic */ Bundle m;
    final /* synthetic */ boolean n;
    final /* synthetic */ boolean o;
    final /* synthetic */ g0 p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    u(g0 g0Var, Long l, String str, String str2, Bundle bundle, boolean z, boolean z2) {
        super(g0Var, true);
        this.p = g0Var;
        this.j = l;
        this.k = str;
        this.l = str2;
        this.m = bundle;
        this.n = z;
        this.o = z2;
    }

    @Override // com.google.android.gms.internal.measurement.w
    final void a() throws RemoteException {
        Long l = this.j;
        this.p.h.logEvent(this.k, this.l, this.m, this.n, this.o, l == null ? this.f6494f : l.longValue());
    }
}
