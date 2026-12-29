package c.a.a.e.g;

import java.util.concurrent.ThreadFactory;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: ComputationScheduler.java */
/* JADX INFO: loaded from: classes2.dex */
public final class b extends c.a.a.b.h {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    static final C0103b f2887c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    static final f f2888d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    static final int f2889e = d(Runtime.getRuntime().availableProcessors(), Integer.getInteger("rx3.computation-threads", 0).intValue());

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    static final c f2890f;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final ThreadFactory f2891a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final AtomicReference<C0103b> f2892b;

    /* JADX INFO: compiled from: ComputationScheduler.java */
    static final class a extends c.a.a.b.h.b {

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private final c.a.a.e.a.c f2893f;
        private final c.a.a.c.a g;
        private final c.a.a.e.a.c h;
        private final c i;
        volatile boolean j;

        a(c cVar) {
            this.i = cVar;
            c.a.a.e.a.c cVar2 = new c.a.a.e.a.c();
            this.f2893f = cVar2;
            c.a.a.c.a aVar = new c.a.a.c.a();
            this.g = aVar;
            c.a.a.e.a.c cVar3 = new c.a.a.e.a.c();
            this.h = cVar3;
            cVar3.c(cVar2);
            cVar3.c(aVar);
        }

        @Override // c.a.a.b.h.b
        public c.a.a.c.c b(Runnable runnable) {
            return this.j ? c.a.a.e.a.b.INSTANCE : this.i.d(runnable, 0L, TimeUnit.MILLISECONDS, this.f2893f);
        }

        @Override // c.a.a.b.h.b
        public c.a.a.c.c c(Runnable runnable, long j, TimeUnit timeUnit) {
            return this.j ? c.a.a.e.a.b.INSTANCE : this.i.d(runnable, j, timeUnit, this.g);
        }

        @Override // c.a.a.c.c
        public void g() {
            if (this.j) {
                return;
            }
            this.j = true;
            this.h.g();
        }
    }

    /* JADX INFO: renamed from: c.a.a.e.g.b$b, reason: collision with other inner class name */
    /* JADX INFO: compiled from: ComputationScheduler.java */
    static final class C0103b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final int f2894a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final c[] f2895b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        long f2896c;

        C0103b(int i, ThreadFactory threadFactory) {
            this.f2894a = i;
            this.f2895b = new c[i];
            for (int i2 = 0; i2 < i; i2++) {
                this.f2895b[i2] = new c(threadFactory);
            }
        }

        public c a() {
            int i = this.f2894a;
            if (i == 0) {
                return b.f2890f;
            }
            c[] cVarArr = this.f2895b;
            long j = this.f2896c;
            this.f2896c = 1 + j;
            return cVarArr[(int) (j % ((long) i))];
        }

        public void b() {
            for (c cVar : this.f2895b) {
                cVar.g();
            }
        }
    }

    /* JADX INFO: compiled from: ComputationScheduler.java */
    static final class c extends e {
        c(ThreadFactory threadFactory) {
            super(threadFactory);
        }
    }

    static {
        c cVar = new c(new f("RxComputationShutdown"));
        f2890f = cVar;
        cVar.g();
        f fVar = new f("RxComputationThreadPool", Math.max(1, Math.min(10, Integer.getInteger("rx3.computation-priority", 5).intValue())), true);
        f2888d = fVar;
        C0103b c0103b = new C0103b(0, fVar);
        f2887c = c0103b;
        c0103b.b();
    }

    public b() {
        this(f2888d);
    }

    static int d(int i, int i2) {
        return (i2 <= 0 || i2 > i) ? i : i2;
    }

    @Override // c.a.a.b.h
    public c.a.a.b.h.b a() {
        return new a(this.f2892b.get().a());
    }

    @Override // c.a.a.b.h
    public c.a.a.c.c c(Runnable runnable, long j, TimeUnit timeUnit) {
        return this.f2892b.get().a().e(runnable, j, timeUnit);
    }

    public void e() {
        C0103b c0103b = new C0103b(f2889e, this.f2891a);
        if (this.f2892b.compareAndSet(f2887c, c0103b)) {
            return;
        }
        c0103b.b();
    }

    public b(ThreadFactory threadFactory) {
        this.f2891a = threadFactory;
        this.f2892b = new AtomicReference<>(f2887c);
        e();
    }
}
