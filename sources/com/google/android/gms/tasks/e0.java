package com.google.android.gms.tasks;

/* JADX INFO: compiled from: com.google.android.gms:play-services-tasks@@18.0.1 */
/* JADX INFO: loaded from: classes.dex */
final class e0 implements Runnable {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    final /* synthetic */ j f7208f;
    final /* synthetic */ f0 g;

    e0(f0 f0Var, j jVar) {
        this.g = f0Var;
        this.f7208f = jVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        synchronized (this.g.f7210b) {
            f0 f0Var = this.g;
            if (f0Var.f7211c != null) {
                f0Var.f7211c.b(this.f7208f.o());
            }
        }
    }
}
