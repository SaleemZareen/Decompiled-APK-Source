package com.google.android.gms.measurement.internal;

import java.util.concurrent.BlockingQueue;
import java.util.concurrent.Callable;
import java.util.concurrent.Future;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.PriorityBlockingQueue;
import java.util.concurrent.Semaphore;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@18.0.2 */
/* JADX INFO: loaded from: classes.dex */
public final class l4 extends j5 {
    private static final AtomicLong l = new AtomicLong(Long.MIN_VALUE);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private k4 f6950c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private k4 f6951d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final PriorityBlockingQueue<j4<?>> f6952e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final BlockingQueue<j4<?>> f6953f;
    private final Thread.UncaughtExceptionHandler g;
    private final Thread.UncaughtExceptionHandler h;
    private final Object i;
    private final Semaphore j;
    private volatile boolean k;

    l4(o4 o4Var) {
        super(o4Var);
        this.i = new Object();
        this.j = new Semaphore(2);
        this.f6952e = new PriorityBlockingQueue<>();
        this.f6953f = new LinkedBlockingQueue();
        this.g = new i4(this, "Thread death: Uncaught exception on worker thread");
        this.h = new i4(this, "Thread death: Uncaught exception on network thread");
    }

    static /* synthetic */ k4 B(l4 l4Var, k4 k4Var) {
        l4Var.f6951d = null;
        return null;
    }

    private final void D(j4<?> j4Var) {
        synchronized (this.i) {
            this.f6952e.add(j4Var);
            k4 k4Var = this.f6950c;
            if (k4Var == null) {
                k4 k4Var2 = new k4(this, "Measurement Worker", this.f6952e);
                this.f6950c = k4Var2;
                k4Var2.setUncaughtExceptionHandler(this.g);
                this.f6950c.start();
            } else {
                k4Var.a();
            }
        }
    }

    static /* synthetic */ boolean w(l4 l4Var) {
        boolean z = l4Var.k;
        return false;
    }

    static /* synthetic */ k4 z(l4 l4Var, k4 k4Var) {
        l4Var.f6950c = null;
        return null;
    }

    @Override // com.google.android.gms.measurement.internal.i5
    public final void g() {
        if (Thread.currentThread() != this.f6951d) {
            throw new IllegalStateException("Call expected from network thread");
        }
    }

    @Override // com.google.android.gms.measurement.internal.i5
    public final void h() {
        if (Thread.currentThread() != this.f6950c) {
            throw new IllegalStateException("Call expected from worker thread");
        }
    }

    @Override // com.google.android.gms.measurement.internal.j5
    protected final boolean i() {
        return false;
    }

    public final boolean o() {
        return Thread.currentThread() == this.f6950c;
    }

    public final <V> Future<V> p(Callable<V> callable) throws IllegalStateException {
        l();
        com.google.android.gms.common.internal.p.k(callable);
        j4<?> j4Var = new j4<>(this, (Callable<?>) callable, false, "Task exception on worker thread");
        if (Thread.currentThread() == this.f6950c) {
            if (!this.f6952e.isEmpty()) {
                this.f6902a.a().r().a("Callable skipped the worker queue.");
            }
            j4Var.run();
        } else {
            D(j4Var);
        }
        return j4Var;
    }

    public final <V> Future<V> q(Callable<V> callable) throws IllegalStateException {
        l();
        com.google.android.gms.common.internal.p.k(callable);
        j4<?> j4Var = new j4<>(this, (Callable<?>) callable, true, "Task exception on worker thread");
        if (Thread.currentThread() == this.f6950c) {
            j4Var.run();
        } else {
            D(j4Var);
        }
        return j4Var;
    }

    public final void r(Runnable runnable) throws IllegalStateException {
        l();
        com.google.android.gms.common.internal.p.k(runnable);
        D(new j4<>(this, runnable, false, "Task exception on worker thread"));
    }

    final <T> T s(AtomicReference<T> atomicReference, long j, String str, Runnable runnable) {
        synchronized (atomicReference) {
            this.f6902a.d().r(runnable);
            try {
                atomicReference.wait(j);
            } catch (InterruptedException unused) {
                this.f6902a.a().r().a(str.length() != 0 ? "Interrupted waiting for ".concat(str) : new String("Interrupted waiting for "));
                return null;
            }
        }
        T t = atomicReference.get();
        if (t == null) {
            this.f6902a.a().r().a(str.length() != 0 ? "Timed out waiting for ".concat(str) : new String("Timed out waiting for "));
        }
        return t;
    }

    public final void t(Runnable runnable) throws IllegalStateException {
        l();
        com.google.android.gms.common.internal.p.k(runnable);
        D(new j4<>(this, runnable, true, "Task exception on worker thread"));
    }

    public final void u(Runnable runnable) throws IllegalStateException {
        l();
        com.google.android.gms.common.internal.p.k(runnable);
        j4<?> j4Var = new j4<>(this, runnable, false, "Task exception on network thread");
        synchronized (this.i) {
            this.f6953f.add(j4Var);
            k4 k4Var = this.f6951d;
            if (k4Var == null) {
                k4 k4Var2 = new k4(this, "Measurement Network", this.f6953f);
                this.f6951d = k4Var2;
                k4Var2.setUncaughtExceptionHandler(this.h);
                this.f6951d.start();
            } else {
                k4Var.a();
            }
        }
    }
}
