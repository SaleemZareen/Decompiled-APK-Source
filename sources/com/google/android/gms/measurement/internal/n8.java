package com.google.android.gms.measurement.internal;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@18.0.2 */
/* JADX INFO: loaded from: classes.dex */
final class n8 implements Runnable {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    final /* synthetic */ long f6987f;
    final /* synthetic */ v8 g;

    n8(v8 v8Var, long j) {
        this.g = v8Var;
        this.f6987f = j;
    }

    @Override // java.lang.Runnable
    public final void run() {
        v8.o(this.g, this.f6987f);
    }
}
