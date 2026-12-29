package com.google.android.gms.common.api.internal;

import android.content.Context;
import android.os.Looper;
import com.google.android.gms.common.api.a.d;
import org.checkerframework.checker.initialization.qual.NotOnlyInitialized;

/* JADX INFO: compiled from: com.google.android.gms:play-services-base@@18.0.1 */
/* JADX INFO: loaded from: classes.dex */
public final class o1<O extends com.google.android.gms.common.api.a.d> extends c0 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NotOnlyInitialized
    private final com.google.android.gms.common.api.c<O> f4895c;

    public o1(com.google.android.gms.common.api.c<O> cVar) {
        super("Method is not supported by connectionless client. APIs supporting connectionless client must not call this method.");
        this.f4895c = cVar;
    }

    @Override // com.google.android.gms.common.api.d
    public final <A extends com.google.android.gms.common.api.a.b, R extends com.google.android.gms.common.api.h, T extends d<R, A>> T g(T t) {
        this.f4895c.h(t);
        return t;
    }

    @Override // com.google.android.gms.common.api.d
    public final <A extends com.google.android.gms.common.api.a.b, T extends d<? extends com.google.android.gms.common.api.h, A>> T h(T t) {
        this.f4895c.m(t);
        return t;
    }

    @Override // com.google.android.gms.common.api.d
    public final Context k() {
        return this.f4895c.q();
    }

    @Override // com.google.android.gms.common.api.d
    public final Looper l() {
        return this.f4895c.s();
    }

    @Override // com.google.android.gms.common.api.d
    public final void t(r2 r2Var) {
    }
}
