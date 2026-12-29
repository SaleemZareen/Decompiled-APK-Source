package com.google.android.gms.measurement.internal;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@18.0.2 */
/* JADX INFO: loaded from: classes.dex */
final class y5 implements Runnable {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    final /* synthetic */ String f7158f;
    final /* synthetic */ String g;
    final /* synthetic */ Object h;
    final /* synthetic */ long i;
    final /* synthetic */ r6 j;

    y5(r6 r6Var, String str, String str2, Object obj, long j) {
        this.j = r6Var;
        this.f7158f = str;
        this.g = str2;
        this.h = obj;
        this.i = j;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.j.p(this.f7158f, this.g, this.h, this.i);
    }
}
