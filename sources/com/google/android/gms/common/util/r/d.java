package com.google.android.gms.common.util.r;

import android.os.Process;

/* JADX INFO: compiled from: com.google.android.gms:play-services-basement@@18.2.0 */
/* JADX INFO: loaded from: classes.dex */
final class d implements Runnable {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final Runnable f5123f;

    public d(Runnable runnable, int i) {
        this.f5123f = runnable;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Process.setThreadPriority(0);
        this.f5123f.run();
    }
}
