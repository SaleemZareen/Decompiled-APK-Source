package com.google.android.gms.tasks;

import java.util.concurrent.Executor;

/* JADX INFO: compiled from: com.google.android.gms:play-services-tasks@@18.0.1 */
/* JADX INFO: loaded from: classes.dex */
final class b0<TResult> implements i0<TResult> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Executor f7201a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Object f7202b = new Object();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private e<TResult> f7203c;

    public b0(Executor executor, e<TResult> eVar) {
        this.f7201a = executor;
        this.f7203c = eVar;
    }

    @Override // com.google.android.gms.tasks.i0
    public final void a(j<TResult> jVar) {
        synchronized (this.f7202b) {
            if (this.f7203c == null) {
                return;
            }
            this.f7201a.execute(new a0(this, jVar));
        }
    }

    @Override // com.google.android.gms.tasks.i0
    public final void zzc() {
        synchronized (this.f7202b) {
            this.f7203c = null;
        }
    }
}
