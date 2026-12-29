package com.google.android.gms.tasks;

import android.os.Handler;
import android.os.Looper;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: com.google.android.gms:play-services-tasks@@18.0.1 */
/* JADX INFO: loaded from: classes.dex */
final class m0 implements Executor {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Handler f7223a = new b.d.a.c.d.l.a(Looper.getMainLooper());

    @Override // java.util.concurrent.Executor
    public final void execute(Runnable runnable) {
        this.f7223a.post(runnable);
    }
}
