package c.a.a.e.g;

import java.util.concurrent.Callable;
import java.util.concurrent.Future;
import java.util.concurrent.atomic.AtomicReferenceArray;

/* JADX INFO: compiled from: ScheduledRunnable.java */
/* JADX INFO: loaded from: classes2.dex */
public final class h extends AtomicReferenceArray<Object> implements Runnable, Callable<Object>, c.a.a.c.c {
    static final Object g = new Object();
    static final Object h = new Object();
    static final Object i = new Object();
    static final Object j = new Object();
    private static final long serialVersionUID = -6120223772001106981L;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    final Runnable f2909f;

    public h(Runnable runnable, c.a.a.c.d dVar) {
        super(3);
        this.f2909f = runnable;
        lazySet(0, dVar);
    }

    public void a(Future<?> future) {
        Object obj;
        do {
            obj = get(1);
            if (obj == j) {
                return;
            }
            if (obj == h) {
                future.cancel(false);
                return;
            } else if (obj == i) {
                future.cancel(true);
                return;
            }
        } while (!compareAndSet(1, obj, future));
    }

    @Override // java.util.concurrent.Callable
    public Object call() {
        run();
        return null;
    }

    @Override // c.a.a.c.c
    public void g() {
        Object obj;
        Object obj2;
        Object obj3;
        Object obj4;
        while (true) {
            Object obj5 = get(1);
            if (obj5 == j || obj5 == (obj3 = h) || obj5 == (obj4 = i)) {
                break;
            }
            boolean z = get(2) != Thread.currentThread();
            if (z) {
                obj3 = obj4;
            }
            if (compareAndSet(1, obj5, obj3)) {
                if (obj5 == null) {
                    break;
                }
                ((Future) obj5).cancel(z);
                break;
            }
        }
        do {
            obj = get(0);
            if (obj == j || obj == (obj2 = g) || obj == null) {
                return;
            }
        } while (!compareAndSet(0, obj, obj2));
        ((c.a.a.c.d) obj).b(this);
    }

    @Override // java.lang.Runnable
    public void run() {
        Object obj;
        Object obj2;
        lazySet(2, Thread.currentThread());
        try {
            this.f2909f.run();
        } catch (Throwable th) {
            try {
                c.a.a.f.a.o(th);
            } finally {
                lazySet(2, null);
                Object obj3 = get(0);
                if (obj3 != g && compareAndSet(0, obj3, j) && obj3 != null) {
                    ((c.a.a.c.d) obj3).b(this);
                }
                do {
                    obj = get(1);
                    if (obj == h || obj == i) {
                        break;
                    }
                } while (!compareAndSet(1, obj, j));
            }
        }
        lazySet(2, null);
        Object obj4 = get(0);
        if (obj4 != g && compareAndSet(0, obj4, j) && obj4 != null) {
            ((c.a.a.c.d) obj4).b(this);
        }
        do {
            obj = get(1);
            Object obj5 = h;
            if (obj == obj5) {
                return;
            } else {
                if (obj == obj2) {
                    return;
                }
            }
        } while (!compareAndSet(1, obj, j));
    }
}
