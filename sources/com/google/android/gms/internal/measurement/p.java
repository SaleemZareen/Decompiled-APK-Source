package com.google.android.gms.internal.measurement;

import java.util.concurrent.Executors;
import java.util.concurrent.ThreadFactory;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-sdk-api@@18.0.2 */
/* JADX INFO: loaded from: classes.dex */
final class p implements ThreadFactory {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final ThreadFactory f6412f = Executors.defaultThreadFactory();

    p(g0 g0Var) {
    }

    @Override // java.util.concurrent.ThreadFactory
    public final Thread newThread(Runnable runnable) {
        Thread threadNewThread = this.f6412f.newThread(runnable);
        threadNewThread.setName("ScionFrontendApi");
        return threadNewThread;
    }
}
