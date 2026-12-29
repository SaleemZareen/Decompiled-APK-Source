package com.google.android.gms.tasks;

import java.util.concurrent.Executor;

/* JADX INFO: compiled from: com.google.android.gms:play-services-tasks@@18.0.1 */
/* JADX INFO: loaded from: classes.dex */
final class z<TResult> implements i0<TResult> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Executor f7250a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Object f7251b = new Object();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private d f7252c;

    public z(Executor executor, d dVar) {
        this.f7250a = executor;
        this.f7252c = dVar;
    }

    @Override // com.google.android.gms.tasks.i0
    public final void a(j<TResult> jVar) {
        if (jVar.q()) {
            synchronized (this.f7251b) {
                if (this.f7252c == null) {
                    return;
                }
                this.f7250a.execute(new y(this));
            }
        }
    }

    @Override // com.google.android.gms.tasks.i0
    public final void zzc() {
        synchronized (this.f7251b) {
            this.f7252c = null;
        }
    }
}
