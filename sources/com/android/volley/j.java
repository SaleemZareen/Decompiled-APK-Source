package com.android.volley;

import android.os.Handler;
import android.os.Looper;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.concurrent.PriorityBlockingQueue;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: compiled from: RequestQueue.java */
/* JADX INFO: loaded from: classes.dex */
public class j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final AtomicInteger f3050a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Set<i<?>> f3051b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final PriorityBlockingQueue<i<?>> f3052c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final PriorityBlockingQueue<i<?>> f3053d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final com.android.volley.a f3054e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final f f3055f;
    private final l g;
    private final g[] h;
    private b i;
    private final List<a> j;

    /* JADX INFO: compiled from: RequestQueue.java */
    public interface a<T> {
        void a(i<T> iVar);
    }

    public j(com.android.volley.a aVar, f fVar, int i, l lVar) {
        this.f3050a = new AtomicInteger();
        this.f3051b = new HashSet();
        this.f3052c = new PriorityBlockingQueue<>();
        this.f3053d = new PriorityBlockingQueue<>();
        this.j = new ArrayList();
        this.f3054e = aVar;
        this.f3055f = fVar;
        this.h = new g[i];
        this.g = lVar;
    }

    public <T> i<T> a(i<T> iVar) {
        iVar.setRequestQueue(this);
        synchronized (this.f3051b) {
            this.f3051b.add(iVar);
        }
        iVar.setSequence(c());
        iVar.addMarker("add-to-queue");
        if (iVar.shouldCache()) {
            this.f3052c.add(iVar);
            return iVar;
        }
        this.f3053d.add(iVar);
        return iVar;
    }

    <T> void b(i<T> iVar) {
        synchronized (this.f3051b) {
            this.f3051b.remove(iVar);
        }
        synchronized (this.j) {
            Iterator<a> it = this.j.iterator();
            while (it.hasNext()) {
                it.next().a(iVar);
            }
        }
    }

    public int c() {
        return this.f3050a.incrementAndGet();
    }

    public void d() {
        e();
        b bVar = new b(this.f3052c, this.f3053d, this.f3054e, this.g);
        this.i = bVar;
        bVar.start();
        for (int i = 0; i < this.h.length; i++) {
            g gVar = new g(this.f3053d, this.f3055f, this.f3054e, this.g);
            this.h[i] = gVar;
            gVar.start();
        }
    }

    public void e() {
        b bVar = this.i;
        if (bVar != null) {
            bVar.e();
        }
        for (g gVar : this.h) {
            if (gVar != null) {
                gVar.e();
            }
        }
    }

    public j(com.android.volley.a aVar, f fVar, int i) {
        this(aVar, fVar, i, new d(new Handler(Looper.getMainLooper())));
    }

    public j(com.android.volley.a aVar, f fVar) {
        this(aVar, fVar, 4);
    }
}
