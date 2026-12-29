package com.bumptech.glide.load.engine;

import android.os.Process;
import java.lang.ref.ReferenceQueue;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.Executor;
import java.util.concurrent.Executors;
import java.util.concurrent.ThreadFactory;

/* JADX INFO: compiled from: ActiveResources.java */
/* JADX INFO: loaded from: classes.dex */
final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final boolean f3176a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final Map<com.bumptech.glide.load.f, d> f3177b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final ReferenceQueue<p<?>> f3178c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private p.a f3179d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private volatile boolean f3180e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private volatile c f3181f;

    /* JADX INFO: renamed from: com.bumptech.glide.load.engine.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: ActiveResources.java */
    class ThreadFactoryC0115a implements ThreadFactory {

        /* JADX INFO: renamed from: com.bumptech.glide.load.engine.a$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: ActiveResources.java */
        class RunnableC0116a implements Runnable {

            /* JADX INFO: renamed from: f, reason: collision with root package name */
            final /* synthetic */ Runnable f3182f;

            RunnableC0116a(ThreadFactoryC0115a threadFactoryC0115a, Runnable runnable) {
                this.f3182f = runnable;
            }

            @Override // java.lang.Runnable
            public void run() {
                Process.setThreadPriority(10);
                this.f3182f.run();
            }
        }

        ThreadFactoryC0115a() {
        }

        @Override // java.util.concurrent.ThreadFactory
        public Thread newThread(Runnable runnable) {
            return new Thread(new RunnableC0116a(this, runnable), "glide-active-resources");
        }
    }

    /* JADX INFO: compiled from: ActiveResources.java */
    class b implements Runnable {
        b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            a.this.b();
        }
    }

    /* JADX INFO: compiled from: ActiveResources.java */
    interface c {
        void a();
    }

    /* JADX INFO: compiled from: ActiveResources.java */
    static final class d extends WeakReference<p<?>> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final com.bumptech.glide.load.f f3184a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final boolean f3185b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        u<?> f3186c;

        d(com.bumptech.glide.load.f fVar, p<?> pVar, ReferenceQueue<? super p<?>> referenceQueue, boolean z) {
            u<?> uVar;
            super(pVar, referenceQueue);
            com.bumptech.glide.r.j.d(fVar);
            this.f3184a = fVar;
            if (pVar.c() && z) {
                u<?> uVarB = pVar.b();
                com.bumptech.glide.r.j.d(uVarB);
                uVar = uVarB;
            } else {
                uVar = null;
            }
            this.f3186c = uVar;
            this.f3185b = pVar.c();
        }

        void a() {
            this.f3186c = null;
            clear();
        }
    }

    a(boolean z) {
        this(z, Executors.newSingleThreadExecutor(new ThreadFactoryC0115a()));
    }

    synchronized void a(com.bumptech.glide.load.f fVar, p<?> pVar) {
        d dVarPut = this.f3177b.put(fVar, new d(fVar, pVar, this.f3178c, this.f3176a));
        if (dVarPut != null) {
            dVarPut.a();
        }
    }

    void b() {
        while (!this.f3180e) {
            try {
                c((d) this.f3178c.remove());
                c cVar = this.f3181f;
                if (cVar != null) {
                    cVar.a();
                }
            } catch (InterruptedException unused) {
                Thread.currentThread().interrupt();
            }
        }
    }

    void c(d dVar) {
        u<?> uVar;
        synchronized (this.f3179d) {
            synchronized (this) {
                this.f3177b.remove(dVar.f3184a);
                if (dVar.f3185b && (uVar = dVar.f3186c) != null) {
                    p<?> pVar = new p<>(uVar, true, false);
                    pVar.h(dVar.f3184a, this.f3179d);
                    this.f3179d.d(dVar.f3184a, pVar);
                }
            }
        }
    }

    synchronized void d(com.bumptech.glide.load.f fVar) {
        d dVarRemove = this.f3177b.remove(fVar);
        if (dVarRemove != null) {
            dVarRemove.a();
        }
    }

    synchronized p<?> e(com.bumptech.glide.load.f fVar) {
        d dVar = this.f3177b.get(fVar);
        if (dVar == null) {
            return null;
        }
        p<?> pVar = dVar.get();
        if (pVar == null) {
            c(dVar);
        }
        return pVar;
    }

    void f(p.a aVar) {
        synchronized (aVar) {
            synchronized (this) {
                this.f3179d = aVar;
            }
        }
    }

    a(boolean z, Executor executor) {
        this.f3177b = new HashMap();
        this.f3178c = new ReferenceQueue<>();
        this.f3176a = z;
        executor.execute(new b());
    }
}
