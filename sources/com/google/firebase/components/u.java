package com.google.firebase.components;

import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: compiled from: LazySet.java */
/* JADX INFO: loaded from: classes.dex */
class u<T> implements com.google.firebase.o.b<Set<T>> {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private volatile Set<T> f8094b = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private volatile Set<com.google.firebase.o.b<T>> f8093a = Collections.newSetFromMap(new ConcurrentHashMap());

    u(Collection<com.google.firebase.o.b<T>> collection) {
        this.f8093a.addAll(collection);
    }

    static u<?> b(Collection<com.google.firebase.o.b<?>> collection) {
        return new u<>((Set) collection);
    }

    private synchronized void d() {
        Iterator<com.google.firebase.o.b<T>> it = this.f8093a.iterator();
        while (it.hasNext()) {
            this.f8094b.add(it.next().get());
        }
        this.f8093a = null;
    }

    synchronized void a(com.google.firebase.o.b<T> bVar) {
        if (this.f8094b == null) {
            this.f8093a.add(bVar);
        } else {
            this.f8094b.add(bVar.get());
        }
    }

    @Override // com.google.firebase.o.b
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public Set<T> get() {
        if (this.f8094b == null) {
            synchronized (this) {
                if (this.f8094b == null) {
                    this.f8094b = Collections.newSetFromMap(new ConcurrentHashMap());
                    d();
                }
            }
        }
        return Collections.unmodifiableSet(this.f8094b);
    }
}
