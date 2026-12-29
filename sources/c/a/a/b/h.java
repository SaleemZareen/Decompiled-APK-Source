package c.a.a.b;

import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: Scheduler.java */
/* JADX INFO: loaded from: classes2.dex */
public abstract class h {

    /* JADX INFO: compiled from: Scheduler.java */
    static final class a implements c.a.a.c.c, Runnable {

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final Runnable f2867f;
        final b g;
        Thread h;

        a(Runnable runnable, b bVar) {
            this.f2867f = runnable;
            this.g = bVar;
        }

        @Override // c.a.a.c.c
        public void g() {
            if (this.h == Thread.currentThread()) {
                b bVar = this.g;
                if (bVar instanceof c.a.a.e.g.e) {
                    ((c.a.a.e.g.e) bVar).f();
                    return;
                }
            }
            this.g.g();
        }

        @Override // java.lang.Runnable
        public void run() {
            this.h = Thread.currentThread();
            try {
                this.f2867f.run();
            } finally {
                g();
                this.h = null;
            }
        }
    }

    /* JADX INFO: compiled from: Scheduler.java */
    public static abstract class b implements c.a.a.c.c {
        public long a(TimeUnit timeUnit) {
            return timeUnit.convert(System.currentTimeMillis(), TimeUnit.MILLISECONDS);
        }

        public c.a.a.c.c b(Runnable runnable) {
            return c(runnable, 0L, TimeUnit.NANOSECONDS);
        }

        public abstract c.a.a.c.c c(Runnable runnable, long j, TimeUnit timeUnit);
    }

    static {
        TimeUnit.MINUTES.toNanos(Long.getLong("rx3.scheduler.drift-tolerance", 15L).longValue());
    }

    public abstract b a();

    public c.a.a.c.c b(Runnable runnable) {
        return c(runnable, 0L, TimeUnit.NANOSECONDS);
    }

    public c.a.a.c.c c(Runnable runnable, long j, TimeUnit timeUnit) {
        b bVarA = a();
        a aVar = new a(c.a.a.f.a.r(runnable), bVarA);
        bVarA.c(aVar, j, timeUnit);
        return aVar;
    }
}
