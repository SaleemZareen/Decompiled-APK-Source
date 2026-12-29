package com.google.android.gms.tasks;

import java.util.concurrent.CancellationException;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: com.google.android.gms:play-services-tasks@@18.0.1 */
/* JADX INFO: loaded from: classes.dex */
final class g0 implements Runnable {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    final /* synthetic */ j f7212f;
    final /* synthetic */ h0 g;

    g0(h0 h0Var, j jVar) {
        this.g = h0Var;
        this.f7212f = jVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        try {
            j jVarThen = this.g.f7214b.then(this.f7212f.o());
            if (jVarThen == null) {
                this.g.c(new NullPointerException("Continuation returned null"));
                return;
            }
            Executor executor = l.f7222b;
            jVarThen.i(executor, this.g);
            jVarThen.f(executor, this.g);
            jVarThen.a(executor, this.g);
        } catch (RuntimeExecutionException e2) {
            if (e2.getCause() instanceof Exception) {
                this.g.c((Exception) e2.getCause());
            } else {
                this.g.c(e2);
            }
        } catch (CancellationException unused) {
            this.g.onCanceled();
        } catch (Exception e3) {
            this.g.c(e3);
        }
    }
}
