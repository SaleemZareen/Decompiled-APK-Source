package com.google.android.gms.measurement.internal;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@18.0.2 */
/* JADX INFO: loaded from: classes.dex */
final class i4 implements Thread.UncaughtExceptionHandler {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f6900a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ l4 f6901b;

    public i4(l4 l4Var, String str) {
        this.f6901b = l4Var;
        com.google.android.gms.common.internal.p.k(str);
        this.f6900a = str;
    }

    @Override // java.lang.Thread.UncaughtExceptionHandler
    public final synchronized void uncaughtException(Thread thread, Throwable th) {
        this.f6901b.f6902a.a().o().b(this.f6900a, th);
    }
}
