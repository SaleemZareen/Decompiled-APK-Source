package com.bumptech.glide.load.engine.b0;

import android.os.Process;
import android.os.StrictMode;
import android.util.Log;
import java.util.Collection;
import java.util.List;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Future;
import java.util.concurrent.PriorityBlockingQueue;
import java.util.concurrent.SynchronousQueue;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;

/* JADX INFO: compiled from: GlideExecutor.java */
/* JADX INFO: loaded from: classes.dex */
public final class a implements ExecutorService {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final long f3216b = TimeUnit.SECONDS.toMillis(10);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static volatile int f3217c;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final ExecutorService f3218a;

    /* JADX INFO: renamed from: com.bumptech.glide.load.engine.b0.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: GlideExecutor.java */
    private static final class ThreadFactoryC0118a implements ThreadFactory {

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private final String f3219f;
        final b g;
        final boolean h;
        private int i;

        /* JADX INFO: renamed from: com.bumptech.glide.load.engine.b0.a$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: GlideExecutor.java */
        class C0119a extends Thread {
            C0119a(Runnable runnable, String str) {
                super(runnable, str);
            }

            @Override // java.lang.Thread, java.lang.Runnable
            public void run() {
                Process.setThreadPriority(9);
                if (ThreadFactoryC0118a.this.h) {
                    StrictMode.setThreadPolicy(new StrictMode.ThreadPolicy.Builder().detectNetwork().penaltyDeath().build());
                }
                try {
                    super.run();
                } catch (Throwable th) {
                    ThreadFactoryC0118a.this.g.a(th);
                }
            }
        }

        ThreadFactoryC0118a(String str, b bVar, boolean z) {
            this.f3219f = str;
            this.g = bVar;
            this.h = z;
        }

        @Override // java.util.concurrent.ThreadFactory
        public synchronized Thread newThread(Runnable runnable) {
            C0119a c0119a;
            c0119a = new C0119a(runnable, "glide-" + this.f3219f + "-thread-" + this.i);
            this.i = this.i + 1;
            return c0119a;
        }
    }

    /* JADX INFO: compiled from: GlideExecutor.java */
    public interface b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final b f3221a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final b f3222b;

        /* JADX INFO: renamed from: com.bumptech.glide.load.engine.b0.a$b$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: GlideExecutor.java */
        class C0120a implements b {
            C0120a() {
            }

            @Override // com.bumptech.glide.load.engine.b0.a.b
            public void a(Throwable th) {
                if (th == null || !Log.isLoggable("GlideExecutor", 6)) {
                    return;
                }
                Log.e("GlideExecutor", "Request threw uncaught throwable", th);
            }
        }

        static {
            C0120a c0120a = new C0120a();
            f3221a = c0120a;
            f3222b = c0120a;
        }

        void a(Throwable th);
    }

    a(ExecutorService executorService) {
        this.f3218a = executorService;
    }

    public static int a() {
        if (f3217c == 0) {
            f3217c = Math.min(4, com.bumptech.glide.load.engine.b0.b.a());
        }
        return f3217c;
    }

    public static a b() {
        return c(a() >= 4 ? 2 : 1, b.f3222b);
    }

    public static a c(int i, b bVar) {
        return new a(new ThreadPoolExecutor(0, i, f3216b, TimeUnit.MILLISECONDS, new PriorityBlockingQueue(), new ThreadFactoryC0118a("animation", bVar, true)));
    }

    public static a d() {
        return e(1, "disk-cache", b.f3222b);
    }

    public static a e(int i, String str, b bVar) {
        return new a(new ThreadPoolExecutor(i, i, 0L, TimeUnit.MILLISECONDS, new PriorityBlockingQueue(), new ThreadFactoryC0118a(str, bVar, true)));
    }

    public static a f() {
        return g(a(), "source", b.f3222b);
    }

    public static a g(int i, String str, b bVar) {
        return new a(new ThreadPoolExecutor(i, i, 0L, TimeUnit.MILLISECONDS, new PriorityBlockingQueue(), new ThreadFactoryC0118a(str, bVar, false)));
    }

    public static a h() {
        return new a(new ThreadPoolExecutor(0, Integer.MAX_VALUE, f3216b, TimeUnit.MILLISECONDS, new SynchronousQueue(), new ThreadFactoryC0118a("source-unlimited", b.f3222b, false)));
    }

    @Override // java.util.concurrent.ExecutorService
    public boolean awaitTermination(long j, TimeUnit timeUnit) throws InterruptedException {
        return this.f3218a.awaitTermination(j, timeUnit);
    }

    @Override // java.util.concurrent.Executor
    public void execute(Runnable runnable) {
        this.f3218a.execute(runnable);
    }

    @Override // java.util.concurrent.ExecutorService
    public <T> List<Future<T>> invokeAll(Collection<? extends Callable<T>> collection) throws InterruptedException {
        return this.f3218a.invokeAll(collection);
    }

    @Override // java.util.concurrent.ExecutorService
    public <T> T invokeAny(Collection<? extends Callable<T>> collection) throws ExecutionException, InterruptedException {
        return (T) this.f3218a.invokeAny(collection);
    }

    @Override // java.util.concurrent.ExecutorService
    public boolean isShutdown() {
        return this.f3218a.isShutdown();
    }

    @Override // java.util.concurrent.ExecutorService
    public boolean isTerminated() {
        return this.f3218a.isTerminated();
    }

    @Override // java.util.concurrent.ExecutorService
    public void shutdown() {
        this.f3218a.shutdown();
    }

    @Override // java.util.concurrent.ExecutorService
    public List<Runnable> shutdownNow() {
        return this.f3218a.shutdownNow();
    }

    @Override // java.util.concurrent.ExecutorService
    public Future<?> submit(Runnable runnable) {
        return this.f3218a.submit(runnable);
    }

    public String toString() {
        return this.f3218a.toString();
    }

    @Override // java.util.concurrent.ExecutorService
    public <T> List<Future<T>> invokeAll(Collection<? extends Callable<T>> collection, long j, TimeUnit timeUnit) throws InterruptedException {
        return this.f3218a.invokeAll(collection, j, timeUnit);
    }

    @Override // java.util.concurrent.ExecutorService
    public <T> T invokeAny(Collection<? extends Callable<T>> collection, long j, TimeUnit timeUnit) throws ExecutionException, InterruptedException, TimeoutException {
        return (T) this.f3218a.invokeAny(collection, j, timeUnit);
    }

    @Override // java.util.concurrent.ExecutorService
    public <T> Future<T> submit(Runnable runnable, T t) {
        return this.f3218a.submit(runnable, t);
    }

    @Override // java.util.concurrent.ExecutorService
    public <T> Future<T> submit(Callable<T> callable) {
        return this.f3218a.submit(callable);
    }
}
