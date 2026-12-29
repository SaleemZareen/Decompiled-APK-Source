package com.google.android.gms.measurement.internal;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@18.0.2 */
/* JADX INFO: loaded from: classes.dex */
final class m6 implements Runnable {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    final /* synthetic */ f f6968f;
    final /* synthetic */ long g;
    final /* synthetic */ int h;
    final /* synthetic */ long i;
    final /* synthetic */ boolean j;
    final /* synthetic */ r6 k;

    m6(r6 r6Var, f fVar, long j, int i, long j2, boolean z) {
        this.k = r6Var;
        this.f6968f = fVar;
        this.g = j;
        this.h = i;
        this.i = j2;
        this.j = z;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.k.W(this.f6968f);
        this.k.t(this.g, false);
        r6.J(this.k, this.f6968f, this.h, this.i, true, this.j);
    }
}
