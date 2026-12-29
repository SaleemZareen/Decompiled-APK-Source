package b.d.a.a.i;

import java.util.concurrent.Executor;

/* JADX INFO: compiled from: SafeLoggingExecutor.java */
/* JADX INFO: loaded from: classes.dex */
class k implements Executor {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Executor f2315a;

    /* JADX INFO: compiled from: SafeLoggingExecutor.java */
    static class a implements Runnable {

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private final Runnable f2316f;

        a(Runnable runnable) {
            this.f2316f = runnable;
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                this.f2316f.run();
            } catch (Exception e2) {
                b.d.a.a.i.v.a.c("Executor", "Background execution failure.", e2);
            }
        }
    }

    k(Executor executor) {
        this.f2315a = executor;
    }

    @Override // java.util.concurrent.Executor
    public void execute(Runnable runnable) {
        this.f2315a.execute(new a(runnable));
    }
}
