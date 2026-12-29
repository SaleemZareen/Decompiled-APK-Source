package com.google.android.gms.tasks;

import java.util.concurrent.Callable;

/* JADX INFO: compiled from: com.google.android.gms:play-services-tasks@@18.0.1 */
/* JADX INFO: loaded from: classes.dex */
final class p0 implements Runnable {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    final /* synthetic */ o0 f7232f;
    final /* synthetic */ Callable g;

    p0(o0 o0Var, Callable callable) {
        this.f7232f = o0Var;
        this.g = callable;
    }

    @Override // java.lang.Runnable
    public final void run() {
        try {
            this.f7232f.w(this.g.call());
        } catch (Exception e2) {
            this.f7232f.v(e2);
        } catch (Throwable th) {
            this.f7232f.v(new RuntimeException(th));
        }
    }
}
