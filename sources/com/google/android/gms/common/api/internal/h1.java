package com.google.android.gms.common.api.internal;

/* JADX INFO: compiled from: com.google.android.gms:play-services-base@@18.0.1 */
/* JADX INFO: loaded from: classes.dex */
final class h1 implements Runnable {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    final /* synthetic */ i1 f4844f;

    h1(i1 i1Var) {
        this.f4844f = i1Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        j1 j1Var = this.f4844f.f4848a;
        j1Var.g.h(String.valueOf(j1Var.g.getClass().getName()).concat(" disconnecting because it was signed out."));
    }
}
