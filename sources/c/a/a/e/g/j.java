package c.a.a.e.g;

import java.util.concurrent.Callable;
import java.util.concurrent.Executors;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: SingleScheduler.java */
/* JADX INFO: loaded from: classes2.dex */
public final class j extends c.a.a.b.h {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    static final f f2914b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    static final ScheduledExecutorService f2915c;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final AtomicReference<ScheduledExecutorService> f2916a;

    /* JADX INFO: compiled from: SingleScheduler.java */
    static final class a extends c.a.a.b.h.b {

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final ScheduledExecutorService f2917f;
        final c.a.a.c.a g = new c.a.a.c.a();
        volatile boolean h;

        a(ScheduledExecutorService scheduledExecutorService) {
            this.f2917f = scheduledExecutorService;
        }

        @Override // c.a.a.b.h.b
        public c.a.a.c.c c(Runnable runnable, long j, TimeUnit timeUnit) {
            if (this.h) {
                return c.a.a.e.a.b.INSTANCE;
            }
            h hVar = new h(c.a.a.f.a.r(runnable), this.g);
            this.g.c(hVar);
            try {
                hVar.a(j <= 0 ? this.f2917f.submit((Callable) hVar) : this.f2917f.schedule((Callable) hVar, j, timeUnit));
                return hVar;
            } catch (RejectedExecutionException e2) {
                g();
                c.a.a.f.a.o(e2);
                return c.a.a.e.a.b.INSTANCE;
            }
        }

        @Override // c.a.a.c.c
        public void g() {
            if (this.h) {
                return;
            }
            this.h = true;
            this.g.g();
        }
    }

    static {
        ScheduledExecutorService scheduledExecutorServiceNewScheduledThreadPool = Executors.newScheduledThreadPool(0);
        f2915c = scheduledExecutorServiceNewScheduledThreadPool;
        scheduledExecutorServiceNewScheduledThreadPool.shutdown();
        f2914b = new f("RxSingleScheduler", Math.max(1, Math.min(10, Integer.getInteger("rx3.single-priority", 5).intValue())), true);
    }

    public j() {
        this(f2914b);
    }

    static ScheduledExecutorService d(ThreadFactory threadFactory) {
        return i.a(threadFactory);
    }

    @Override // c.a.a.b.h
    public c.a.a.b.h.b a() {
        return new a(this.f2916a.get());
    }

    @Override // c.a.a.b.h
    public c.a.a.c.c c(Runnable runnable, long j, TimeUnit timeUnit) {
        g gVar = new g(c.a.a.f.a.r(runnable));
        try {
            gVar.a(j <= 0 ? this.f2916a.get().submit(gVar) : this.f2916a.get().schedule(gVar, j, timeUnit));
            return gVar;
        } catch (RejectedExecutionException e2) {
            c.a.a.f.a.o(e2);
            return c.a.a.e.a.b.INSTANCE;
        }
    }

    public j(ThreadFactory threadFactory) {
        AtomicReference<ScheduledExecutorService> atomicReference = new AtomicReference<>();
        this.f2916a = atomicReference;
        atomicReference.lazySet(d(threadFactory));
    }
}
