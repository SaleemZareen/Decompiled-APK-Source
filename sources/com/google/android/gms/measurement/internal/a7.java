package com.google.android.gms.measurement.internal;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@18.0.2 */
/* JADX INFO: loaded from: classes.dex */
final class a7 implements Runnable {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    final /* synthetic */ y6 f6770f;
    final /* synthetic */ y6 g;
    final /* synthetic */ long h;
    final /* synthetic */ boolean i;
    final /* synthetic */ g7 j;

    a7(g7 g7Var, y6 y6Var, y6 y6Var2, long j, boolean z) {
        this.j = g7Var;
        this.f6770f = y6Var;
        this.g = y6Var2;
        this.h = j;
        this.i = z;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.j.p(this.f6770f, this.g, this.h, this.i, null);
    }
}
