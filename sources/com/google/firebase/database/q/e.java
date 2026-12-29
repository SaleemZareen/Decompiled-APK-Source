package com.google.firebase.database.q;

import java.util.Collections;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: com.google.firebase:firebase-database-collection@@17.0.1 */
/* JADX INFO: loaded from: classes.dex */
public class e<T> implements Iterable<T> {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final c<T, Void> f8612f;

    /* JADX INFO: compiled from: com.google.firebase:firebase-database-collection@@17.0.1 */
    private static class a<T> implements Iterator<T> {

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final Iterator<Map.Entry<T, Void>> f8613f;

        public a(Iterator<Map.Entry<T, Void>> it) {
            this.f8613f = it;
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return this.f8613f.hasNext();
        }

        @Override // java.util.Iterator
        public T next() {
            return this.f8613f.next().getKey();
        }

        @Override // java.util.Iterator
        public void remove() {
            this.f8613f.remove();
        }
    }

    public e(List<T> list, Comparator<T> comparator) {
        this.f8612f = c.a.a(list, Collections.emptyMap(), c.a.d(), comparator);
    }

    public Iterator<T> F1() {
        return new a(this.f8612f.F1());
    }

    public T b() {
        return this.f8612f.e();
    }

    public T c() {
        return this.f8612f.f();
    }

    public T d(T t) {
        return this.f8612f.j(t);
    }

    public e<T> e(T t) {
        return new e<>(this.f8612f.n(t, null));
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof e) {
            return this.f8612f.equals(((e) obj).f8612f);
        }
        return false;
    }

    public e<T> f(T t) {
        c<T, Void> cVarO = this.f8612f.o(t);
        return cVarO == this.f8612f ? this : new e<>(cVarO);
    }

    public int hashCode() {
        return this.f8612f.hashCode();
    }

    @Override // java.lang.Iterable
    public Iterator<T> iterator() {
        return new a(this.f8612f.iterator());
    }

    private e(c<T, Void> cVar) {
        this.f8612f = cVar;
    }
}
