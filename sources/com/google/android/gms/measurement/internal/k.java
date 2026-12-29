package com.google.android.gms.measurement.internal;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@18.0.2 */
/* JADX INFO: loaded from: classes.dex */
final class k implements Runnable {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    final /* synthetic */ k5 f6926f;
    final /* synthetic */ l g;

    k(l lVar, k5 k5Var) {
        this.g = lVar;
        this.f6926f = k5Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f6926f.e();
        if (fa.a()) {
            this.f6926f.d().r(this);
            return;
        }
        boolean zC = this.g.c();
        l.e(this.g, 0L);
        if (zC) {
            this.g.a();
        }
    }
}
