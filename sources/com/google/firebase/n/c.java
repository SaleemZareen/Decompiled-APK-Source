package com.google.firebase.n;

import java.util.concurrent.ThreadFactory;

/* JADX INFO: compiled from: DefaultHeartBeatInfo.java */
/* JADX INFO: loaded from: classes.dex */
final /* synthetic */ class c implements ThreadFactory {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final c f9327f = new c();

    private c() {
    }

    public static ThreadFactory a() {
        return f9327f;
    }

    @Override // java.util.concurrent.ThreadFactory
    public Thread newThread(Runnable runnable) {
        return d.e(runnable);
    }
}
