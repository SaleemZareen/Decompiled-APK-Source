package com.google.android.gms.measurement.internal;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@18.0.2 */
/* JADX INFO: loaded from: classes.dex */
final class a implements Runnable {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    final /* synthetic */ String f6761f;
    final /* synthetic */ long g;
    final /* synthetic */ a2 h;

    a(a2 a2Var, String str, long j) {
        this.h = a2Var;
        this.f6761f = str;
        this.g = j;
    }

    @Override // java.lang.Runnable
    public final void run() {
        a2.l(this.h, this.f6761f, this.g);
    }
}
