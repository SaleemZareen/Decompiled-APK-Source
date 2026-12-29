package com.google.android.gms.tasks;

import java.util.concurrent.Executor;

/* JADX INFO: compiled from: com.google.android.gms:play-services-tasks@@18.0.1 */
/* JADX INFO: loaded from: classes.dex */
final class d0<TResult> implements i0<TResult> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Executor f7205a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Object f7206b = new Object();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private f f7207c;

    public d0(Executor executor, f fVar) {
        this.f7205a = executor;
        this.f7207c = fVar;
    }

    @Override // com.google.android.gms.tasks.i0
    public final void a(j<TResult> jVar) {
        if (jVar.s() || jVar.q()) {
            return;
        }
        synchronized (this.f7206b) {
            if (this.f7207c == null) {
                return;
            }
            this.f7205a.execute(new c0(this, jVar));
        }
    }

    @Override // com.google.android.gms.tasks.i0
    public final void zzc() {
        synchronized (this.f7206b) {
            this.f7207c = null;
        }
    }
}
