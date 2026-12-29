package com.google.android.gms.tasks;

import java.util.concurrent.Executor;

/* JADX INFO: compiled from: com.google.android.gms:play-services-tasks@@18.0.1 */
/* JADX INFO: loaded from: classes.dex */
final class x<TResult, TContinuationResult> implements g<TContinuationResult>, f, d, i0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Executor f7246a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final c<TResult, j<TContinuationResult>> f7247b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final o0<TContinuationResult> f7248c;

    public x(Executor executor, c<TResult, j<TContinuationResult>> cVar, o0<TContinuationResult> o0Var) {
        this.f7246a = executor;
        this.f7247b = cVar;
        this.f7248c = o0Var;
    }

    @Override // com.google.android.gms.tasks.i0
    public final void a(j<TResult> jVar) {
        this.f7246a.execute(new w(this, jVar));
    }

    @Override // com.google.android.gms.tasks.g
    public final void b(TContinuationResult tcontinuationresult) {
        this.f7248c.w(tcontinuationresult);
    }

    @Override // com.google.android.gms.tasks.f
    public final void c(Exception exc) {
        this.f7248c.v(exc);
    }

    @Override // com.google.android.gms.tasks.d
    public final void onCanceled() {
        this.f7248c.x();
    }

    @Override // com.google.android.gms.tasks.i0
    public final void zzc() {
        throw new UnsupportedOperationException();
    }
}
