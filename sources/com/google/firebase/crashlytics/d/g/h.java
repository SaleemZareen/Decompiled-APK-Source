package com.google.firebase.crashlytics.d.g;

import java.util.concurrent.Callable;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: CrashlyticsBackgroundWorker.java */
/* JADX INFO: loaded from: classes.dex */
class h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Executor f8150a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private com.google.android.gms.tasks.j<Void> f8151b = com.google.android.gms.tasks.m.f(null);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Object f8152c = new Object();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final ThreadLocal<Boolean> f8153d = new ThreadLocal<>();

    /* JADX INFO: compiled from: CrashlyticsBackgroundWorker.java */
    class a implements Runnable {
        a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            h.this.f8153d.set(Boolean.TRUE);
        }
    }

    /* JADX INFO: Add missing generic type declarations: [T] */
    /* JADX INFO: compiled from: CrashlyticsBackgroundWorker.java */
    class b<T> implements com.google.android.gms.tasks.c<Void, T> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Callable f8155a;

        b(h hVar, Callable callable) {
            this.f8155a = callable;
        }

        @Override // com.google.android.gms.tasks.c
        public T then(com.google.android.gms.tasks.j<Void> jVar) throws Exception {
            return (T) this.f8155a.call();
        }
    }

    /* JADX INFO: Add missing generic type declarations: [T] */
    /* JADX INFO: compiled from: CrashlyticsBackgroundWorker.java */
    class c<T> implements com.google.android.gms.tasks.c<T, Void> {
        c(h hVar) {
        }

        @Override // com.google.android.gms.tasks.c
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Void then(com.google.android.gms.tasks.j<T> jVar) throws Exception {
            return null;
        }
    }

    public h(Executor executor) {
        this.f8150a = executor;
        executor.execute(new a());
    }

    private <T> com.google.android.gms.tasks.j<Void> d(com.google.android.gms.tasks.j<T> jVar) {
        return jVar.k(this.f8150a, new c(this));
    }

    private boolean e() {
        return Boolean.TRUE.equals(this.f8153d.get());
    }

    private <T> com.google.android.gms.tasks.c<Void, T> f(Callable<T> callable) {
        return new b(this, callable);
    }

    public void b() {
        if (!e()) {
            throw new IllegalStateException("Not running on background worker thread as intended.");
        }
    }

    public Executor c() {
        return this.f8150a;
    }

    public <T> com.google.android.gms.tasks.j<T> g(Callable<T> callable) {
        com.google.android.gms.tasks.j<T> jVarK;
        synchronized (this.f8152c) {
            jVarK = this.f8151b.k(this.f8150a, f(callable));
            this.f8151b = d(jVarK);
        }
        return jVarK;
    }

    public <T> com.google.android.gms.tasks.j<T> h(Callable<com.google.android.gms.tasks.j<T>> callable) {
        com.google.android.gms.tasks.j<T> jVarM;
        synchronized (this.f8152c) {
            jVarM = this.f8151b.m(this.f8150a, f(callable));
            this.f8151b = d(jVarM);
        }
        return jVarM;
    }
}
