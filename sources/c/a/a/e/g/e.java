package c.a.a.e.g;

import java.util.concurrent.Callable;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: NewThreadWorker.java */
/* JADX INFO: loaded from: classes2.dex */
public class e extends c.a.a.b.h.b implements c.a.a.c.c {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final ScheduledExecutorService f2907f;
    volatile boolean g;

    public e(ThreadFactory threadFactory) {
        this.f2907f = i.a(threadFactory);
    }

    @Override // c.a.a.b.h.b
    public c.a.a.c.c b(Runnable runnable) {
        return c(runnable, 0L, null);
    }

    @Override // c.a.a.b.h.b
    public c.a.a.c.c c(Runnable runnable, long j, TimeUnit timeUnit) {
        return this.g ? c.a.a.e.a.b.INSTANCE : d(runnable, j, timeUnit, null);
    }

    public h d(Runnable runnable, long j, TimeUnit timeUnit, c.a.a.c.d dVar) {
        h hVar = new h(c.a.a.f.a.r(runnable), dVar);
        if (dVar != null && !dVar.c(hVar)) {
            return hVar;
        }
        try {
            hVar.a(j <= 0 ? this.f2907f.submit((Callable) hVar) : this.f2907f.schedule((Callable) hVar, j, timeUnit));
        } catch (RejectedExecutionException e2) {
            if (dVar != null) {
                dVar.a(hVar);
            }
            c.a.a.f.a.o(e2);
        }
        return hVar;
    }

    public c.a.a.c.c e(Runnable runnable, long j, TimeUnit timeUnit) {
        g gVar = new g(c.a.a.f.a.r(runnable));
        try {
            gVar.a(j <= 0 ? this.f2907f.submit(gVar) : this.f2907f.schedule(gVar, j, timeUnit));
            return gVar;
        } catch (RejectedExecutionException e2) {
            c.a.a.f.a.o(e2);
            return c.a.a.e.a.b.INSTANCE;
        }
    }

    public void f() {
        if (this.g) {
            return;
        }
        this.g = true;
        this.f2907f.shutdown();
    }

    @Override // c.a.a.c.c
    public void g() {
        if (this.g) {
            return;
        }
        this.g = true;
        this.f2907f.shutdownNow();
    }
}
