package com.google.android.gms.tasks;

import java.util.concurrent.Executor;

/* JADX INFO: compiled from: com.google.android.gms:play-services-tasks@@18.0.1 */
/* JADX INFO: loaded from: classes.dex */
final class v<TResult, TContinuationResult> implements i0<TResult> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Executor f7242a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final c<TResult, TContinuationResult> f7243b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final o0<TContinuationResult> f7244c;

    public v(Executor executor, c<TResult, TContinuationResult> cVar, o0<TContinuationResult> o0Var) {
        this.f7242a = executor;
        this.f7243b = cVar;
        this.f7244c = o0Var;
    }

    @Override // com.google.android.gms.tasks.i0
    public final void a(j<TResult> jVar) {
        this.f7242a.execute(new u(this, jVar));
    }

    @Override // com.google.android.gms.tasks.i0
    public final void zzc() {
        throw new UnsupportedOperationException();
    }
}
