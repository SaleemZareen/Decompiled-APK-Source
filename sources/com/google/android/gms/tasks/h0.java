package com.google.android.gms.tasks;

import java.util.concurrent.Executor;

/* JADX INFO: compiled from: com.google.android.gms:play-services-tasks@@18.0.1 */
/* JADX INFO: loaded from: classes.dex */
final class h0<TResult, TContinuationResult> implements g<TContinuationResult>, f, d, i0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Executor f7213a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final i<TResult, TContinuationResult> f7214b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final o0<TContinuationResult> f7215c;

    public h0(Executor executor, i<TResult, TContinuationResult> iVar, o0<TContinuationResult> o0Var) {
        this.f7213a = executor;
        this.f7214b = iVar;
        this.f7215c = o0Var;
    }

    @Override // com.google.android.gms.tasks.i0
    public final void a(j<TResult> jVar) {
        this.f7213a.execute(new g0(this, jVar));
    }

    @Override // com.google.android.gms.tasks.g
    public final void b(TContinuationResult tcontinuationresult) {
        this.f7215c.w(tcontinuationresult);
    }

    @Override // com.google.android.gms.tasks.f
    public final void c(Exception exc) {
        this.f7215c.v(exc);
    }

    @Override // com.google.android.gms.tasks.d
    public final void onCanceled() {
        this.f7215c.x();
    }

    @Override // com.google.android.gms.tasks.i0
    public final void zzc() {
        throw new UnsupportedOperationException();
    }
}
