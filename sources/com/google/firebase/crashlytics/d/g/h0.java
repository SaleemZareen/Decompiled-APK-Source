package com.google.firebase.crashlytics.d.g;

import android.os.Looper;
import java.util.concurrent.Callable;
import java.util.concurrent.CancellationException;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;

/* JADX INFO: compiled from: Utils.java */
/* JADX INFO: loaded from: classes.dex */
public final class h0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final ExecutorService f8156a = t.c("awaitEvenIfOnMainThread task continuation executor");

    /* JADX INFO: Add missing generic type declarations: [T] */
    /* JADX INFO: compiled from: Utils.java */
    class a<T> implements com.google.android.gms.tasks.c<T, Void> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ com.google.android.gms.tasks.k f8157a;

        a(com.google.android.gms.tasks.k kVar) {
            this.f8157a = kVar;
        }

        @Override // com.google.android.gms.tasks.c
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Void then(com.google.android.gms.tasks.j<T> jVar) throws Exception {
            if (jVar.s()) {
                this.f8157a.e(jVar.o());
                return null;
            }
            this.f8157a.d(jVar.n());
            return null;
        }
    }

    /* JADX INFO: compiled from: Utils.java */
    class b implements Runnable {

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final /* synthetic */ Callable f8158f;
        final /* synthetic */ com.google.android.gms.tasks.k g;

        /* JADX INFO: Add missing generic type declarations: [T] */
        /* JADX INFO: compiled from: Utils.java */
        class a<T> implements com.google.android.gms.tasks.c<T, Void> {
            a() {
            }

            @Override // com.google.android.gms.tasks.c
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public Void then(com.google.android.gms.tasks.j<T> jVar) throws Exception {
                if (jVar.s()) {
                    b.this.g.c(jVar.o());
                    return null;
                }
                b.this.g.b(jVar.n());
                return null;
            }
        }

        b(Callable callable, com.google.android.gms.tasks.k kVar) {
            this.f8158f = callable;
            this.g = kVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                ((com.google.android.gms.tasks.j) this.f8158f.call()).j(new a());
            } catch (Exception e2) {
                this.g.b(e2);
            }
        }
    }

    public static <T> T a(com.google.android.gms.tasks.j<T> jVar) throws InterruptedException, TimeoutException {
        CountDownLatch countDownLatch = new CountDownLatch(1);
        jVar.k(f8156a, g0.a(countDownLatch));
        if (Looper.getMainLooper() == Looper.myLooper()) {
            countDownLatch.await(4L, TimeUnit.SECONDS);
        } else {
            countDownLatch.await();
        }
        if (jVar.s()) {
            return jVar.o();
        }
        if (jVar.q()) {
            throw new CancellationException("Task is already canceled");
        }
        if (jVar.r()) {
            throw new IllegalStateException(jVar.n());
        }
        throw new TimeoutException();
    }

    public static <T> com.google.android.gms.tasks.j<T> b(Executor executor, Callable<com.google.android.gms.tasks.j<T>> callable) {
        com.google.android.gms.tasks.k kVar = new com.google.android.gms.tasks.k();
        executor.execute(new b(callable, kVar));
        return kVar.a();
    }

    static /* synthetic */ Object c(CountDownLatch countDownLatch, com.google.android.gms.tasks.j jVar) throws Exception {
        countDownLatch.countDown();
        return null;
    }

    public static <T> com.google.android.gms.tasks.j<T> d(com.google.android.gms.tasks.j<T> jVar, com.google.android.gms.tasks.j<T> jVar2) {
        com.google.android.gms.tasks.k kVar = new com.google.android.gms.tasks.k();
        a aVar = new a(kVar);
        jVar.j(aVar);
        jVar2.j(aVar);
        return kVar.a();
    }
}
