package com.google.firebase.database.q;

import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: com.google.firebase:firebase-database-collection@@17.0.1 */
/* JADX INFO: loaded from: classes.dex */
public abstract class c<K, V> implements Iterable<Map.Entry<K, V>> {

    /* JADX INFO: compiled from: com.google.firebase:firebase-database-collection@@17.0.1 */
    public static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private static final InterfaceC0257a f8610a = b.b();

        /* JADX INFO: renamed from: com.google.firebase.database.q.c$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: com.google.firebase:firebase-database-collection@@17.0.1 */
        public interface InterfaceC0257a<C, D> {
            D a(C c2);
        }

        public static <A, B, C> c<A, C> a(List<A> list, Map<B, C> map, InterfaceC0257a<A, B> interfaceC0257a, Comparator<A> comparator) {
            return list.size() < 25 ? com.google.firebase.database.q.a.w(list, map, interfaceC0257a, comparator) : k.q(list, map, interfaceC0257a, comparator);
        }

        public static <K, V> c<K, V> b(Comparator<K> comparator) {
            return new com.google.firebase.database.q.a(comparator);
        }

        public static <A, B> c<A, B> c(Map<A, B> map, Comparator<A> comparator) {
            return map.size() < 25 ? com.google.firebase.database.q.a.A(map, comparator) : k.r(map, comparator);
        }

        public static <A> InterfaceC0257a<A, A> d() {
            return f8610a;
        }

        static /* synthetic */ Object e(Object obj) {
            return obj;
        }
    }

    public abstract Iterator<Map.Entry<K, V>> F1();

    public abstract boolean b(K k);

    public abstract V c(K k);

    public abstract Comparator<K> d();

    public abstract K e();

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof c)) {
            return false;
        }
        c cVar = (c) obj;
        if (!d().equals(cVar.d()) || size() != cVar.size()) {
            return false;
        }
        Iterator<Map.Entry<K, V>> it = iterator();
        Iterator<Map.Entry<K, V>> it2 = cVar.iterator();
        while (it.hasNext()) {
            if (!it.next().equals(it2.next())) {
                return false;
            }
        }
        return true;
    }

    public abstract K f();

    public int hashCode() {
        int iHashCode = d().hashCode();
        Iterator<Map.Entry<K, V>> it = iterator();
        while (it.hasNext()) {
            iHashCode = (iHashCode * 31) + it.next().hashCode();
        }
        return iHashCode;
    }

    public abstract boolean isEmpty();

    @Override // java.lang.Iterable
    public abstract Iterator<Map.Entry<K, V>> iterator();

    public abstract K j(K k);

    public abstract void l(h.b<K, V> bVar);

    public abstract c<K, V> n(K k, V v);

    public abstract c<K, V> o(K k);

    public abstract int size();

    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(getClass().getSimpleName());
        sb.append("{");
        boolean z = true;
        for (Map.Entry<K, V> entry : this) {
            if (z) {
                z = false;
            } else {
                sb.append(", ");
            }
            sb.append("(");
            sb.append(entry.getKey());
            sb.append("=>");
            sb.append(entry.getValue());
            sb.append(")");
        }
        sb.append("};");
        return sb.toString();
    }
}
