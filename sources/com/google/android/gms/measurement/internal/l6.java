package com.google.android.gms.measurement.internal;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@18.0.2 */
/* JADX INFO: loaded from: classes.dex */
final class l6 implements Runnable {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    final /* synthetic */ Boolean f6954f;
    final /* synthetic */ r6 g;

    l6(r6 r6Var, Boolean bool) {
        this.g = r6Var;
        this.f6954f = bool;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.g.L(this.f6954f, true);
    }
}
