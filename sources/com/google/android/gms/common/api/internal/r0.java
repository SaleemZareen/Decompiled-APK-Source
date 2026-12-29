package com.google.android.gms.common.api.internal;

import java.util.concurrent.locks.Lock;

/* JADX INFO: compiled from: com.google.android.gms:play-services-base@@18.0.1 */
/* JADX INFO: loaded from: classes.dex */
abstract class r0 implements Runnable {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    final /* synthetic */ s0 f4903f;

    protected abstract void a();

    @Override // java.lang.Runnable
    public final void run() {
        Lock lock;
        this.f4903f.f4907b.lock();
        try {
            try {
                if (Thread.interrupted()) {
                    lock = this.f4903f.f4907b;
                } else {
                    a();
                    lock = this.f4903f.f4907b;
                }
            } catch (RuntimeException e2) {
                this.f4903f.f4906a.p(e2);
                lock = this.f4903f.f4907b;
            }
            lock.unlock();
        } catch (Throwable th) {
            this.f4903f.f4907b.unlock();
            throw th;
        }
    }
}
