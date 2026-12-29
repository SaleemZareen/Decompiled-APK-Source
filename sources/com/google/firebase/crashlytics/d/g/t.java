package com.google.firebase.crashlytics.d.g;

import java.util.Locale;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.RejectedExecutionHandler;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicLong;

/* JADX INFO: compiled from: ExecutorUtils.java */
/* JADX INFO: loaded from: classes.dex */
public final class t {

    /* JADX INFO: compiled from: ExecutorUtils.java */
    class a implements ThreadFactory {

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final /* synthetic */ String f8210f;
        final /* synthetic */ AtomicLong g;

        /* JADX INFO: renamed from: com.google.firebase.crashlytics.d.g.t$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: ExecutorUtils.java */
        class C0237a extends c {

            /* JADX INFO: renamed from: f, reason: collision with root package name */
            final /* synthetic */ Runnable f8211f;

            C0237a(a aVar, Runnable runnable) {
                this.f8211f = runnable;
            }

            @Override // com.google.firebase.crashlytics.d.g.c
            public void a() {
                this.f8211f.run();
            }
        }

        a(String str, AtomicLong atomicLong) {
            this.f8210f = str;
            this.g = atomicLong;
        }

        @Override // java.util.concurrent.ThreadFactory
        public Thread newThread(Runnable runnable) {
            Thread threadNewThread = Executors.defaultThreadFactory().newThread(new C0237a(this, runnable));
            threadNewThread.setName(this.f8210f + this.g.getAndIncrement());
            return threadNewThread;
        }
    }

    /* JADX INFO: compiled from: ExecutorUtils.java */
    class b extends c {

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final /* synthetic */ String f8212f;
        final /* synthetic */ ExecutorService g;
        final /* synthetic */ long h;
        final /* synthetic */ TimeUnit i;

        b(String str, ExecutorService executorService, long j, TimeUnit timeUnit) {
            this.f8212f = str;
            this.g = executorService;
            this.h = j;
            this.i = timeUnit;
        }

        @Override // com.google.firebase.crashlytics.d.g.c
        public void a() {
            try {
                com.google.firebase.crashlytics.d.b.f().b("Executing shutdown hook for " + this.f8212f);
                this.g.shutdown();
                if (this.g.awaitTermination(this.h, this.i)) {
                    return;
                }
                com.google.firebase.crashlytics.d.b.f().b(this.f8212f + " did not shut down in the allocated time. Requesting immediate shutdown.");
                this.g.shutdownNow();
            } catch (InterruptedException unused) {
                com.google.firebase.crashlytics.d.b.f().b(String.format(Locale.US, "Interrupted while waiting for %s to shut down. Requesting immediate shutdown.", this.f8212f));
                this.g.shutdownNow();
            }
        }
    }

    private static void a(String str, ExecutorService executorService) {
        b(str, executorService, 2L, TimeUnit.SECONDS);
    }

    private static void b(String str, ExecutorService executorService, long j, TimeUnit timeUnit) {
        Runtime.getRuntime().addShutdownHook(new Thread(new b(str, executorService, j, timeUnit), "Crashlytics Shutdown Hook for " + str));
    }

    public static ExecutorService c(String str) {
        ExecutorService executorServiceE = e(d(str), new ThreadPoolExecutor.DiscardPolicy());
        a(str, executorServiceE);
        return executorServiceE;
    }

    public static ThreadFactory d(String str) {
        return new a(str, new AtomicLong(1L));
    }

    private static ExecutorService e(ThreadFactory threadFactory, RejectedExecutionHandler rejectedExecutionHandler) {
        return Executors.unconfigurableExecutorService(new ThreadPoolExecutor(1, 1, 0L, TimeUnit.MILLISECONDS, new LinkedBlockingQueue(), threadFactory, rejectedExecutionHandler));
    }
}
