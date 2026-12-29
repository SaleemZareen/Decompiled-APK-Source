package com.google.android.gms.measurement.internal;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@18.0.2 */
/* JADX INFO: loaded from: classes.dex */
final class z0 implements Runnable {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    final /* synthetic */ long f7170f;
    final /* synthetic */ a2 g;

    z0(a2 a2Var, long j) {
        this.g = a2Var;
        this.f7170f = j;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.g.q(this.f7170f);
    }
}
