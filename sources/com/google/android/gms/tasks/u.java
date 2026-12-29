package com.google.android.gms.tasks;

/* JADX INFO: compiled from: com.google.android.gms:play-services-tasks@@18.0.1 */
/* JADX INFO: loaded from: classes.dex */
final class u implements Runnable {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    final /* synthetic */ j f7241f;
    final /* synthetic */ v g;

    u(v vVar, j jVar) {
        this.g = vVar;
        this.f7241f = jVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        if (this.f7241f.q()) {
            this.g.f7244c.x();
            return;
        }
        try {
            this.g.f7244c.w(this.g.f7243b.then(this.f7241f));
        } catch (RuntimeExecutionException e2) {
            if (e2.getCause() instanceof Exception) {
                this.g.f7244c.v((Exception) e2.getCause());
            } else {
                this.g.f7244c.v(e2);
            }
        } catch (Exception e3) {
            this.g.f7244c.v(e3);
        }
    }
}
