package com.google.android.gms.measurement.internal;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@18.0.2 */
/* JADX INFO: loaded from: classes.dex */
final class y implements Runnable {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    final /* synthetic */ String f7150f;
    final /* synthetic */ long g;
    final /* synthetic */ a2 h;

    y(a2 a2Var, String str, long j) {
        this.h = a2Var;
        this.f7150f = str;
        this.g = j;
    }

    @Override // java.lang.Runnable
    public final void run() {
        a2.m(this.h, this.f7150f, this.g);
    }
}
