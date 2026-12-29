package com.google.android.gms.measurement.internal;

import android.os.Bundle;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@18.0.2 */
/* JADX INFO: loaded from: classes.dex */
final class z6 implements Runnable {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    final /* synthetic */ Bundle f7178f;
    final /* synthetic */ y6 g;
    final /* synthetic */ y6 h;
    final /* synthetic */ long i;
    final /* synthetic */ g7 j;

    z6(g7 g7Var, Bundle bundle, y6 y6Var, y6 y6Var2, long j) {
        this.j = g7Var;
        this.f7178f = bundle;
        this.g = y6Var;
        this.h = y6Var2;
        this.i = j;
    }

    @Override // java.lang.Runnable
    public final void run() {
        g7.E(this.j, this.f7178f, this.g, this.h, this.i);
    }
}
