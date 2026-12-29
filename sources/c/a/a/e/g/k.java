package c.a.a.e.g;

import java.util.concurrent.PriorityBlockingQueue;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: compiled from: TrampolineScheduler.java */
/* JADX INFO: loaded from: classes2.dex */
public final class k extends c.a.a.b.h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final k f2918a = new k();

    /* JADX INFO: compiled from: TrampolineScheduler.java */
    static final class a implements Runnable {

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private final Runnable f2919f;
        private final c g;
        private final long h;

        a(Runnable runnable, c cVar, long j) {
            this.f2919f = runnable;
            this.g = cVar;
            this.h = j;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (this.g.i) {
                return;
            }
            long jA = this.g.a(TimeUnit.MILLISECONDS);
            long j = this.h;
            if (j > jA) {
                try {
                    Thread.sleep(j - jA);
                } catch (InterruptedException e2) {
                    Thread.currentThread().interrupt();
                    c.a.a.f.a.o(e2);
                    return;
                }
            }
            if (this.g.i) {
                return;
            }
            this.f2919f.run();
        }
    }

    /* JADX INFO: compiled from: TrampolineScheduler.java */
    static final class b implements Comparable<b> {

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final Runnable f2920f;
        final long g;
        final int h;
        volatile boolean i;

        b(Runnable runnable, Long l, int i) {
            this.f2920f = runnable;
            this.g = l.longValue();
            this.h = i;
        }

        @Override // java.lang.Comparable
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public int compareTo(b bVar) {
            int iCompare = Long.compare(this.g, bVar.g);
            return iCompare == 0 ? Integer.compare(this.h, bVar.h) : iCompare;
        }
    }

    /* JADX INFO: compiled from: TrampolineScheduler.java */
    static final class c extends c.a.a.b.h.b implements c.a.a.c.c {

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final PriorityBlockingQueue<b> f2921f = new PriorityBlockingQueue<>();
        private final AtomicInteger g = new AtomicInteger();
        final AtomicInteger h = new AtomicInteger();
        volatile boolean i;

        /* JADX INFO: compiled from: TrampolineScheduler.java */
        final class a implements Runnable {

            /* JADX INFO: renamed from: f, reason: collision with root package name */
            final b f2922f;

            a(b bVar) {
                this.f2922f = bVar;
            }

            @Override // java.lang.Runnable
            public void run() {
                this.f2922f.i = true;
                c.this.f2921f.remove(this.f2922f);
            }
        }

        c() {
        }

        @Override // c.a.a.b.h.b
        public c.a.a.c.c b(Runnable runnable) {
            return d(runnable, a(TimeUnit.MILLISECONDS));
        }

        @Override // c.a.a.b.h.b
        public c.a.a.c.c c(Runnable runnable, long j, TimeUnit timeUnit) {
            long jA = a(TimeUnit.MILLISECONDS) + timeUnit.toMillis(j);
            return d(new a(runnable, this, jA), jA);
        }

        c.a.a.c.c d(Runnable runnable, long j) {
            if (this.i) {
                return c.a.a.e.a.b.INSTANCE;
            }
            b bVar = new b(runnable, Long.valueOf(j), this.h.incrementAndGet());
            this.f2921f.add(bVar);
            if (this.g.getAndIncrement() != 0) {
                return c.a.a.c.b.b(new a(bVar));
            }
            int iAddAndGet = 1;
            while (!this.i) {
                b bVarPoll = this.f2921f.poll();
                if (bVarPoll == null) {
                    iAddAndGet = this.g.addAndGet(-iAddAndGet);
                    if (iAddAndGet == 0) {
                        return c.a.a.e.a.b.INSTANCE;
                    }
                } else if (!bVarPoll.i) {
                    bVarPoll.f2920f.run();
                }
            }
            this.f2921f.clear();
            return c.a.a.e.a.b.INSTANCE;
        }

        @Override // c.a.a.c.c
        public void g() {
            this.i = true;
        }
    }

    k() {
    }

    public static k d() {
        return f2918a;
    }

    @Override // c.a.a.b.h
    public c.a.a.b.h.b a() {
        return new c();
    }

    @Override // c.a.a.b.h
    public c.a.a.c.c b(Runnable runnable) {
        c.a.a.f.a.r(runnable).run();
        return c.a.a.e.a.b.INSTANCE;
    }

    @Override // c.a.a.b.h
    public c.a.a.c.c c(Runnable runnable, long j, TimeUnit timeUnit) {
        try {
            timeUnit.sleep(j);
            c.a.a.f.a.r(runnable).run();
        } catch (InterruptedException e2) {
            Thread.currentThread().interrupt();
            c.a.a.f.a.o(e2);
        }
        return c.a.a.e.a.b.INSTANCE;
    }
}
