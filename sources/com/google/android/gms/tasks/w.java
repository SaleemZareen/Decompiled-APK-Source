package com.google.android.gms.tasks;

import java.util.concurrent.Executor;

/* JADX INFO: compiled from: com.google.android.gms:play-services-tasks@@18.0.1 */
/* JADX INFO: loaded from: classes.dex */
final class w implements Runnable {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    final /* synthetic */ j f7245f;
    final /* synthetic */ x g;

    w(x xVar, j jVar) {
        this.g = xVar;
        this.f7245f = jVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        try {
            j jVar = (j) this.g.f7247b.then(this.f7245f);
            if (jVar == null) {
                this.g.c(new NullPointerException("Continuation returned null"));
                return;
            }
            Executor executor = l.f7222b;
            jVar.i(executor, this.g);
            jVar.f(executor, this.g);
            jVar.a(executor, this.g);
        } catch (RuntimeExecutionException e2) {
            if (e2.getCause() instanceof Exception) {
                this.g.f7248c.v((Exception) e2.getCause());
            } else {
                this.g.f7248c.v(e2);
            }
        } catch (Exception e3) {
            this.g.f7248c.v(e3);
        }
    }
}
