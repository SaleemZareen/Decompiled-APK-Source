package com.google.android.gms.measurement.internal;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@18.0.2 */
/* JADX INFO: loaded from: classes.dex */
final class o8 implements Runnable {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    final /* synthetic */ long f7013f;
    final /* synthetic */ v8 g;

    o8(v8 v8Var, long j) {
        this.g = v8Var;
        this.f7013f = j;
    }

    @Override // java.lang.Runnable
    public final void run() {
        v8.p(this.g, this.f7013f);
    }
}
