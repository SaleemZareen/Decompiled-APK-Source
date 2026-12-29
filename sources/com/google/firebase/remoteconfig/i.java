package com.google.firebase.remoteconfig;

import java.util.concurrent.Callable;

/* JADX INFO: compiled from: RemoteConfigComponent.java */
/* JADX INFO: loaded from: classes.dex */
final /* synthetic */ class i implements Callable {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final k f9523f;

    private i(k kVar) {
        this.f9523f = kVar;
    }

    public static Callable a(k kVar) {
        return new i(kVar);
    }

    @Override // java.util.concurrent.Callable
    public Object call() {
        return this.f9523f.d();
    }
}
