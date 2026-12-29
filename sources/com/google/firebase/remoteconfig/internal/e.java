package com.google.firebase.remoteconfig.internal;

import android.util.Log;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;

/* JADX INFO: compiled from: ConfigCacheClient.java */
/* JADX INFO: loaded from: classes.dex */
public class e {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final Map<String, e> f9536d = new HashMap();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final Executor f9537e = d.a();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final ExecutorService f9538a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final o f9539b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private com.google.android.gms.tasks.j<f> f9540c = null;

    /* JADX INFO: compiled from: ConfigCacheClient.java */
    private static class b<TResult> implements com.google.android.gms.tasks.g<TResult>, com.google.android.gms.tasks.f, com.google.android.gms.tasks.d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final CountDownLatch f9541a;

        private b() {
            this.f9541a = new CountDownLatch(1);
        }

        public boolean a(long j, TimeUnit timeUnit) throws InterruptedException {
            return this.f9541a.await(j, timeUnit);
        }

        @Override // com.google.android.gms.tasks.g
        public void b(TResult tresult) {
            this.f9541a.countDown();
        }

        @Override // com.google.android.gms.tasks.f
        public void c(Exception exc) {
            this.f9541a.countDown();
        }

        @Override // com.google.android.gms.tasks.d
        public void onCanceled() {
            this.f9541a.countDown();
        }
    }

    private e(ExecutorService executorService, o oVar) {
        this.f9538a = executorService;
        this.f9539b = oVar;
    }

    private static <TResult> TResult a(com.google.android.gms.tasks.j<TResult> jVar, long j, TimeUnit timeUnit) throws ExecutionException, InterruptedException, TimeoutException {
        b bVar = new b();
        Executor executor = f9537e;
        jVar.i(executor, bVar);
        jVar.f(executor, bVar);
        jVar.a(executor, bVar);
        if (!bVar.a(j, timeUnit)) {
            throw new TimeoutException("Task await timed out.");
        }
        if (jVar.s()) {
            return jVar.o();
        }
        throw new ExecutionException(jVar.n());
    }

    public static synchronized e f(ExecutorService executorService, o oVar) {
        String strB;
        Map<String, e> map;
        strB = oVar.b();
        map = f9536d;
        if (!map.containsKey(strB)) {
            map.put(strB, new e(executorService, oVar));
        }
        return map.get(strB);
    }

    static /* synthetic */ com.google.android.gms.tasks.j h(e eVar, boolean z, f fVar, Void r3) throws Exception {
        if (z) {
            eVar.k(fVar);
        }
        return com.google.android.gms.tasks.m.f(fVar);
    }

    private synchronized void k(f fVar) {
        this.f9540c = com.google.android.gms.tasks.m.f(fVar);
    }

    public void b() {
        synchronized (this) {
            this.f9540c = com.google.android.gms.tasks.m.f(null);
        }
        this.f9539b.a();
    }

    public synchronized com.google.android.gms.tasks.j<f> c() {
        com.google.android.gms.tasks.j<f> jVar = this.f9540c;
        if (jVar == null || (jVar.r() && !this.f9540c.s())) {
            ExecutorService executorService = this.f9538a;
            o oVar = this.f9539b;
            oVar.getClass();
            this.f9540c = com.google.android.gms.tasks.m.c(executorService, c.a(oVar));
        }
        return this.f9540c;
    }

    public f d() {
        return e(5L);
    }

    f e(long j) {
        synchronized (this) {
            com.google.android.gms.tasks.j<f> jVar = this.f9540c;
            if (jVar != null && jVar.s()) {
                return this.f9540c.o();
            }
            try {
                return (f) a(c(), j, TimeUnit.SECONDS);
            } catch (InterruptedException | ExecutionException | TimeoutException e2) {
                Log.d("FirebaseRemoteConfig", "Reading from storage file failed.", e2);
                return null;
            }
        }
    }

    public com.google.android.gms.tasks.j<f> i(f fVar) {
        return j(fVar, true);
    }

    public com.google.android.gms.tasks.j<f> j(f fVar, boolean z) {
        return com.google.android.gms.tasks.m.c(this.f9538a, com.google.firebase.remoteconfig.internal.a.a(this, fVar)).u(this.f9538a, com.google.firebase.remoteconfig.internal.b.a(this, z, fVar));
    }
}
