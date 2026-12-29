package com.google.android.gms.tasks;

import java.util.concurrent.Executor;

/* JADX INFO: compiled from: com.google.android.gms:play-services-tasks@@18.0.1 */
/* JADX INFO: loaded from: classes.dex */
final class f0<TResult> implements i0<TResult> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Executor f7209a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Object f7210b = new Object();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private g<? super TResult> f7211c;

    public f0(Executor executor, g<? super TResult> gVar) {
        this.f7209a = executor;
        this.f7211c = gVar;
    }

    @Override // com.google.android.gms.tasks.i0
    public final void a(j<TResult> jVar) {
        if (jVar.s()) {
            synchronized (this.f7210b) {
                if (this.f7211c == null) {
                    return;
                }
                this.f7209a.execute(new e0(this, jVar));
            }
        }
    }

    @Override // com.google.android.gms.tasks.i0
    public final void zzc() {
        synchronized (this.f7210b) {
            this.f7211c = null;
        }
    }
}
