package com.google.android.gms.common.api.internal;

import com.google.android.gms.common.ConnectionResult;

/* JADX INFO: compiled from: com.google.android.gms:play-services-base@@18.0.1 */
/* JADX INFO: loaded from: classes.dex */
final class h2 implements Runnable {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    final /* synthetic */ k2 f4845f;

    h2(k2 k2Var) {
        this.f4845f = k2Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f4845f.l.c(new ConnectionResult(4));
    }
}
