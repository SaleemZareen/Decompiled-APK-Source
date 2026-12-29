package com.google.firebase.remoteconfig.internal;

import java.util.concurrent.Executor;

/* JADX INFO: compiled from: ConfigCacheClient.java */
/* JADX INFO: loaded from: classes.dex */
final /* synthetic */ class d implements Executor {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final d f9535a = new d();

    private d() {
    }

    public static Executor a() {
        return f9535a;
    }

    @Override // java.util.concurrent.Executor
    public void execute(Runnable runnable) {
        runnable.run();
    }
}
