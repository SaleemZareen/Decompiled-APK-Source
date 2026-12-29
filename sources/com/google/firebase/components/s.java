package com.google.firebase.components;

import java.util.ArrayDeque;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.Queue;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: EventBus.java */
/* JADX INFO: loaded from: classes.dex */
class s implements com.google.firebase.m.d, com.google.firebase.m.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Map<Class<?>, ConcurrentHashMap<com.google.firebase.m.b<Object>, Executor>> f8087a = new HashMap();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Queue<com.google.firebase.m.a<?>> f8088b = new ArrayDeque();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Executor f8089c;

    s(Executor executor) {
        this.f8089c = executor;
    }

    private synchronized Set<Map.Entry<com.google.firebase.m.b<Object>, Executor>> d(com.google.firebase.m.a<?> aVar) {
        ConcurrentHashMap<com.google.firebase.m.b<Object>, Executor> concurrentHashMap;
        concurrentHashMap = this.f8087a.get(aVar.b());
        return concurrentHashMap == null ? Collections.emptySet() : concurrentHashMap.entrySet();
    }

    @Override // com.google.firebase.m.d
    public <T> void a(Class<T> cls, com.google.firebase.m.b<? super T> bVar) {
        b(cls, this.f8089c, bVar);
    }

    @Override // com.google.firebase.m.d
    public synchronized <T> void b(Class<T> cls, Executor executor, com.google.firebase.m.b<? super T> bVar) {
        y.b(cls);
        y.b(bVar);
        y.b(executor);
        if (!this.f8087a.containsKey(cls)) {
            this.f8087a.put(cls, new ConcurrentHashMap<>());
        }
        this.f8087a.get(cls).put(bVar, executor);
    }

    void c() {
        Queue<com.google.firebase.m.a<?>> queue;
        synchronized (this) {
            queue = this.f8088b;
            if (queue != null) {
                this.f8088b = null;
            } else {
                queue = null;
            }
        }
        if (queue != null) {
            Iterator<com.google.firebase.m.a<?>> it = queue.iterator();
            while (it.hasNext()) {
                f(it.next());
            }
        }
    }

    public void f(com.google.firebase.m.a<?> aVar) {
        y.b(aVar);
        synchronized (this) {
            Queue<com.google.firebase.m.a<?>> queue = this.f8088b;
            if (queue != null) {
                queue.add(aVar);
                return;
            }
            for (Map.Entry<com.google.firebase.m.b<Object>, Executor> entry : d(aVar)) {
                entry.getValue().execute(r.a(entry, aVar));
            }
        }
    }
}
