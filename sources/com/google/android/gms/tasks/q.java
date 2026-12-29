package com.google.android.gms.tasks;

import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: com.google.android.gms:play-services-tasks@@18.0.1 */
/* JADX INFO: loaded from: classes.dex */
final class q implements r {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final CountDownLatch f7233a = new CountDownLatch(1);

    /* synthetic */ q(p pVar) {
    }

    public final void a() throws InterruptedException {
        this.f7233a.await();
    }

    @Override // com.google.android.gms.tasks.g
    public final void b(Object obj) {
        this.f7233a.countDown();
    }

    @Override // com.google.android.gms.tasks.f
    public final void c(Exception exc) {
        this.f7233a.countDown();
    }

    public final boolean d(long j, TimeUnit timeUnit) throws InterruptedException {
        return this.f7233a.await(j, timeUnit);
    }

    @Override // com.google.android.gms.tasks.d
    public final void onCanceled() {
        this.f7233a.countDown();
    }
}
