package com.google.android.gms.common.util.r;

import com.google.android.gms.common.internal.p;
import java.util.concurrent.Executors;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: compiled from: com.google.android.gms:play-services-basement@@18.2.0 */
/* JADX INFO: loaded from: classes.dex */
public class c implements ThreadFactory {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final String f5122f;
    private final AtomicInteger g = new AtomicInteger();
    private final ThreadFactory h = Executors.defaultThreadFactory();

    public c(String str) {
        p.l(str, "Name must not be null");
        this.f5122f = str;
    }

    @Override // java.util.concurrent.ThreadFactory
    public final Thread newThread(Runnable runnable) {
        Thread threadNewThread = this.h.newThread(new d(runnable, 0));
        threadNewThread.setName(this.f5122f + "[" + this.g.getAndIncrement() + "]");
        return threadNewThread;
    }
}
