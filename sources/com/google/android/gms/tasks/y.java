package com.google.android.gms.tasks;

/* JADX INFO: compiled from: com.google.android.gms:play-services-tasks@@18.0.1 */
/* JADX INFO: loaded from: classes.dex */
final class y implements Runnable {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    final /* synthetic */ z f7249f;

    y(z zVar) {
        this.f7249f = zVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        synchronized (this.f7249f.f7251b) {
            z zVar = this.f7249f;
            if (zVar.f7252c != null) {
                zVar.f7252c.onCanceled();
            }
        }
    }
}
