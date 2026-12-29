package c.a.a.e.g;

import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: IoScheduler.java */
/* JADX INFO: loaded from: classes2.dex */
public final class c extends c.a.a.b.h {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    static final f f2897c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    static final f f2898d;
    static final C0104c g;
    static final a h;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final ThreadFactory f2901a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final AtomicReference<a> f2902b;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final TimeUnit f2900f = TimeUnit.SECONDS;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final long f2899e = Long.getLong("rx3.io-keep-alive-time", 60).longValue();

    /* JADX INFO: compiled from: IoScheduler.java */
    static final class a implements Runnable {

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private final long f2903f;
        private final ConcurrentLinkedQueue<C0104c> g;
        final c.a.a.c.a h;
        private final ScheduledExecutorService i;
        private final Future<?> j;
        private final ThreadFactory k;

        a(long j, TimeUnit timeUnit, ThreadFactory threadFactory) {
            ScheduledFuture<?> scheduledFutureScheduleWithFixedDelay;
            long nanos = timeUnit != null ? timeUnit.toNanos(j) : 0L;
            this.f2903f = nanos;
            this.g = new ConcurrentLinkedQueue<>();
            this.h = new c.a.a.c.a();
            this.k = threadFactory;
            ScheduledExecutorService scheduledExecutorServiceNewScheduledThreadPool = null;
            if (timeUnit != null) {
                scheduledExecutorServiceNewScheduledThreadPool = Executors.newScheduledThreadPool(1, c.f2898d);
                scheduledFutureScheduleWithFixedDelay = scheduledExecutorServiceNewScheduledThreadPool.scheduleWithFixedDelay(this, nanos, nanos, TimeUnit.NANOSECONDS);
            } else {
                scheduledFutureScheduleWithFixedDelay = null;
            }
            this.i = scheduledExecutorServiceNewScheduledThreadPool;
            this.j = scheduledFutureScheduleWithFixedDelay;
        }

        static void a(ConcurrentLinkedQueue<C0104c> concurrentLinkedQueue, c.a.a.c.a aVar) {
            if (concurrentLinkedQueue.isEmpty()) {
                return;
            }
            long jC = c();
            for (C0104c c0104c : concurrentLinkedQueue) {
                if (c0104c.h() > jC) {
                    return;
                }
                if (concurrentLinkedQueue.remove(c0104c)) {
                    aVar.a(c0104c);
                }
            }
        }

        static long c() {
            return System.nanoTime();
        }

        C0104c b() {
            if (this.h.e()) {
                return c.g;
            }
            while (!this.g.isEmpty()) {
                C0104c c0104cPoll = this.g.poll();
                if (c0104cPoll != null) {
                    return c0104cPoll;
                }
            }
            C0104c c0104c = new C0104c(this.k);
            this.h.c(c0104c);
            return c0104c;
        }

        void d(C0104c c0104c) {
            c0104c.i(c() + this.f2903f);
            this.g.offer(c0104c);
        }

        void e() {
            this.h.g();
            Future<?> future = this.j;
            if (future != null) {
                future.cancel(true);
            }
            ScheduledExecutorService scheduledExecutorService = this.i;
            if (scheduledExecutorService != null) {
                scheduledExecutorService.shutdownNow();
            }
        }

        @Override // java.lang.Runnable
        public void run() {
            a(this.g, this.h);
        }
    }

    /* JADX INFO: compiled from: IoScheduler.java */
    static final class b extends c.a.a.b.h.b {
        private final a g;
        private final C0104c h;
        final AtomicBoolean i = new AtomicBoolean();

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private final c.a.a.c.a f2904f = new c.a.a.c.a();

        b(a aVar) {
            this.g = aVar;
            this.h = aVar.b();
        }

        @Override // c.a.a.b.h.b
        public c.a.a.c.c c(Runnable runnable, long j, TimeUnit timeUnit) {
            return this.f2904f.e() ? c.a.a.e.a.b.INSTANCE : this.h.d(runnable, j, timeUnit, this.f2904f);
        }

        @Override // c.a.a.c.c
        public void g() {
            if (this.i.compareAndSet(false, true)) {
                this.f2904f.g();
                this.g.d(this.h);
            }
        }
    }

    /* JADX INFO: renamed from: c.a.a.e.g.c$c, reason: collision with other inner class name */
    /* JADX INFO: compiled from: IoScheduler.java */
    static final class C0104c extends e {
        long h;

        C0104c(ThreadFactory threadFactory) {
            super(threadFactory);
            this.h = 0L;
        }

        public long h() {
            return this.h;
        }

        public void i(long j) {
            this.h = j;
        }
    }

    static {
        C0104c c0104c = new C0104c(new f("RxCachedThreadSchedulerShutdown"));
        g = c0104c;
        c0104c.g();
        int iMax = Math.max(1, Math.min(10, Integer.getInteger("rx3.io-priority", 5).intValue()));
        f fVar = new f("RxCachedThreadScheduler", iMax);
        f2897c = fVar;
        f2898d = new f("RxCachedWorkerPoolEvictor", iMax);
        a aVar = new a(0L, null, fVar);
        h = aVar;
        aVar.e();
    }

    public c() {
        this(f2897c);
    }

    @Override // c.a.a.b.h
    public c.a.a.b.h.b a() {
        return new b(this.f2902b.get());
    }

    public void d() {
        a aVar = new a(f2899e, f2900f, this.f2901a);
        if (this.f2902b.compareAndSet(h, aVar)) {
            return;
        }
        aVar.e();
    }

    public c(ThreadFactory threadFactory) {
        this.f2901a = threadFactory;
        this.f2902b = new AtomicReference<>(h);
        d();
    }
}
