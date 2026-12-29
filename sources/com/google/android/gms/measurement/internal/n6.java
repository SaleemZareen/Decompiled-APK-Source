package com.google.android.gms.measurement.internal;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@18.0.2 */
/* JADX INFO: loaded from: classes.dex */
final class n6 implements Runnable {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    final /* synthetic */ f f6985f;
    final /* synthetic */ int g;
    final /* synthetic */ long h;
    final /* synthetic */ boolean i;
    final /* synthetic */ r6 j;

    n6(r6 r6Var, f fVar, int i, long j, boolean z) {
        this.j = r6Var;
        this.f6985f = fVar;
        this.g = i;
        this.h = j;
        this.i = z;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.j.W(this.f6985f);
        r6.J(this.j, this.f6985f, this.g, this.h, false, this.i);
    }
}
