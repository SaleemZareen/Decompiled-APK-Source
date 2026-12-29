package com.google.android.gms.tasks;

/* JADX INFO: compiled from: com.google.android.gms:play-services-tasks@@18.0.1 */
/* JADX INFO: loaded from: classes.dex */
final class a0 implements Runnable {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    final /* synthetic */ j f7199f;
    final /* synthetic */ b0 g;

    a0(b0 b0Var, j jVar) {
        this.g = b0Var;
        this.f7199f = jVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        synchronized (this.g.f7202b) {
            b0 b0Var = this.g;
            if (b0Var.f7203c != null) {
                b0Var.f7203c.onComplete(this.f7199f);
            }
        }
    }
}
