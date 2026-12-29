package com.google.firebase.remoteconfig.internal;

import java.util.concurrent.Callable;

/* JADX INFO: compiled from: ConfigCacheClient.java */
/* JADX INFO: loaded from: classes.dex */
final /* synthetic */ class c implements Callable {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final o f9534f;

    private c(o oVar) {
        this.f9534f = oVar;
    }

    public static Callable a(o oVar) {
        return new c(oVar);
    }

    @Override // java.util.concurrent.Callable
    public Object call() {
        return this.f9534f.d();
    }
}
