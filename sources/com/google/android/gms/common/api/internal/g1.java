package com.google.android.gms.common.api.internal;

/* JADX INFO: compiled from: com.google.android.gms:play-services-base@@18.0.1 */
/* JADX INFO: loaded from: classes.dex */
final class g1 implements Runnable {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    final /* synthetic */ int f4838f;
    final /* synthetic */ j1 g;

    g1(j1 j1Var, int i) {
        this.g = j1Var;
        this.f4838f = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.g.h(this.f4838f);
    }
}
