package com.google.android.gms.common.api.internal;

import java.util.concurrent.locks.Lock;

/* JADX INFO: compiled from: com.google.android.gms:play-services-base@@18.0.1 */
/* JADX INFO: loaded from: classes.dex */
abstract class z0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final y0 f4961a;

    protected z0(y0 y0Var) {
        this.f4961a = y0Var;
    }

    protected abstract void a();

    public final void b(b1 b1Var) {
        Lock lock;
        b1Var.f4807f.lock();
        try {
            if (b1Var.p != this.f4961a) {
                lock = b1Var.f4807f;
            } else {
                a();
                lock = b1Var.f4807f;
            }
            lock.unlock();
        } catch (Throwable th) {
            b1Var.f4807f.unlock();
            throw th;
        }
    }
}
