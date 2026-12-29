package com.google.android.gms.common.api.internal;

import com.google.android.gms.signin.internal.zak;

/* JADX INFO: compiled from: com.google.android.gms:play-services-base@@18.0.1 */
/* JADX INFO: loaded from: classes.dex */
final class i2 implements Runnable {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    final /* synthetic */ zak f4849f;
    final /* synthetic */ k2 g;

    i2(k2 k2Var, zak zakVar) {
        this.g = k2Var;
        this.f4849f = zakVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        k2.A2(this.g, this.f4849f);
    }
}
