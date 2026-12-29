package com.google.firebase.remoteconfig.internal;

import java.util.concurrent.Callable;

/* JADX INFO: compiled from: ConfigCacheClient.java */
/* JADX INFO: loaded from: classes.dex */
final /* synthetic */ class a implements Callable {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final e f9530f;
    private final f g;

    private a(e eVar, f fVar) {
        this.f9530f = eVar;
        this.g = fVar;
    }

    public static Callable a(e eVar, f fVar) {
        return new a(eVar, fVar);
    }

    @Override // java.util.concurrent.Callable
    public Object call() {
        return this.f9530f.f9539b.e(this.g);
    }
}
