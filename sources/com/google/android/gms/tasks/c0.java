package com.google.android.gms.tasks;

/* JADX INFO: compiled from: com.google.android.gms:play-services-tasks@@18.0.1 */
/* JADX INFO: loaded from: classes.dex */
final class c0 implements Runnable {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    final /* synthetic */ j f7204f;
    final /* synthetic */ d0 g;

    c0(d0 d0Var, j jVar) {
        this.g = d0Var;
        this.f7204f = jVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        synchronized (this.g.f7206b) {
            d0 d0Var = this.g;
            if (d0Var.f7207c != null) {
                f fVar = d0Var.f7207c;
                Exception excN = this.f7204f.n();
                com.google.android.gms.common.internal.p.k(excN);
                fVar.c(excN);
            }
        }
    }
}
