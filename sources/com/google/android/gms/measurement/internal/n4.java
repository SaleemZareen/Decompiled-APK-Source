package com.google.android.gms.measurement.internal;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@18.0.2 */
/* JADX INFO: loaded from: classes.dex */
final class n4 implements Runnable {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    final /* synthetic */ r5 f6980f;
    final /* synthetic */ o4 g;

    n4(o4 o4Var, r5 r5Var) {
        this.g = o4Var;
        this.f6980f = r5Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        o4.t(this.g, this.f6980f);
        this.g.y(this.f6980f.g);
    }
}
