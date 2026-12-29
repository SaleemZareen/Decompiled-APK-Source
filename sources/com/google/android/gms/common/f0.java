package com.google.android.gms.common;

import java.util.concurrent.Callable;

/* JADX INFO: compiled from: com.google.android.gms:play-services-basement@@18.2.0 */
/* JADX INFO: loaded from: classes.dex */
final class f0 extends h0 {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final Callable f4982e;

    /* synthetic */ f0(Callable callable, e0 e0Var) {
        super();
        this.f4982e = callable;
    }

    @Override // com.google.android.gms.common.h0
    final String a() {
        try {
            return (String) this.f4982e.call();
        } catch (Exception e2) {
            throw new RuntimeException(e2);
        }
    }
}
