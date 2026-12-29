package com.google.android.gms.measurement.internal;

import android.os.Bundle;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@18.0.2 */
/* JADX INFO: loaded from: classes.dex */
final class x5 implements Runnable {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    final /* synthetic */ String f7146f;
    final /* synthetic */ String g;
    final /* synthetic */ long h;
    final /* synthetic */ Bundle i;
    final /* synthetic */ boolean j;
    final /* synthetic */ boolean k;
    final /* synthetic */ boolean l;
    final /* synthetic */ String m;
    final /* synthetic */ r6 n;

    x5(r6 r6Var, String str, String str2, long j, Bundle bundle, boolean z, boolean z2, boolean z3, String str3) {
        this.n = r6Var;
        this.f7146f = str;
        this.g = str2;
        this.h = j;
        this.i = bundle;
        this.j = z;
        this.k = z2;
        this.l = z3;
        this.m = str3;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.n.Z(this.f7146f, this.g, this.h, this.i, this.j, this.k, this.l, this.m);
    }
}
