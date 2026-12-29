package com.google.android.gms.measurement.internal;

import android.os.Handler;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@18.0.2 */
/* JADX INFO: loaded from: classes.dex */
abstract class l {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static volatile Handler f6939d;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final k5 f6940a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Runnable f6941b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private volatile long f6942c;

    l(k5 k5Var) {
        com.google.android.gms.common.internal.p.k(k5Var);
        this.f6940a = k5Var;
        this.f6941b = new k(this, k5Var);
    }

    static /* synthetic */ long e(l lVar, long j) {
        lVar.f6942c = 0L;
        return 0L;
    }

    private final Handler f() {
        Handler handler;
        if (f6939d != null) {
            return f6939d;
        }
        synchronized (l.class) {
            if (f6939d == null) {
                f6939d = new com.google.android.gms.internal.measurement.l9(this.f6940a.f().getMainLooper());
            }
            handler = f6939d;
        }
        return handler;
    }

    public abstract void a();

    public final void b(long j) {
        d();
        if (j >= 0) {
            this.f6942c = this.f6940a.b().a();
            if (f().postDelayed(this.f6941b, j)) {
                return;
            }
            this.f6940a.a().o().b("Failed to schedule delayed post. time", Long.valueOf(j));
        }
    }

    public final boolean c() {
        return this.f6942c != 0;
    }

    final void d() {
        this.f6942c = 0L;
        f().removeCallbacks(this.f6941b);
    }
}
