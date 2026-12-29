package c.a.a.e.g;

import java.util.concurrent.Future;
import java.util.concurrent.FutureTask;
import java.util.concurrent.atomic.AtomicReference;

/* JADX WARN: Unexpected interfaces in signature: [java.lang.Object] */
/* JADX INFO: compiled from: AbstractDirectTask.java */
/* JADX INFO: loaded from: classes2.dex */
abstract class a extends AtomicReference<Future<?>> implements c.a.a.c.c {
    protected static final FutureTask<Void> h;
    protected static final FutureTask<Void> i;
    private static final long serialVersionUID = 1811839108042568751L;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    protected final Runnable f2886f;
    protected Thread g;

    static {
        Runnable runnable = c.a.a.e.b.a.f2872a;
        h = new FutureTask<>(runnable, null);
        i = new FutureTask<>(runnable, null);
    }

    a(Runnable runnable) {
        this.f2886f = runnable;
    }

    public final void a(Future<?> future) {
        Future<?> future2;
        do {
            future2 = get();
            if (future2 == h) {
                return;
            }
            if (future2 == i) {
                future.cancel(this.g != Thread.currentThread());
                return;
            }
        } while (!compareAndSet(future2, future));
    }

    @Override // c.a.a.c.c
    public final void g() {
        FutureTask<Void> futureTask;
        Future<?> future = get();
        if (future == h || future == (futureTask = i) || !compareAndSet(future, futureTask) || future == null) {
            return;
        }
        future.cancel(this.g != Thread.currentThread());
    }
}
