package com.google.android.gms.common.util.r;

import com.google.android.gms.common.internal.p;
import java.util.concurrent.Executors;
import java.util.concurrent.ThreadFactory;

/* JADX INFO: compiled from: com.google.android.gms:play-services-basement@@18.2.0 */
/* JADX INFO: loaded from: classes.dex */
public class b implements ThreadFactory {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final String f5121f;
    private final ThreadFactory g = Executors.defaultThreadFactory();

    public b(String str) {
        p.l(str, "Name must not be null");
        this.f5121f = str;
    }

    @Override // java.util.concurrent.ThreadFactory
    public final Thread newThread(Runnable runnable) {
        Thread threadNewThread = this.g.newThread(new d(runnable, 0));
        threadNewThread.setName(this.f5121f);
        return threadNewThread;
    }
}
