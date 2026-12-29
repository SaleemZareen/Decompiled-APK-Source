package com.google.firebase.database.q;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: com.google.firebase:firebase-database-collection@@17.0.1 */
/* JADX INFO: loaded from: classes.dex */
public class k<K, V> extends c<K, V> {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private h<K, V> f8621f;
    private Comparator<K> g;

    /* JADX INFO: compiled from: com.google.firebase:firebase-database-collection@@17.0.1 */
    private static class b<A, B, C> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final List<A> f8622a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final Map<B, C> f8623b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final c.a.InterfaceC0257a<A, B> f8624c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private j<A, C> f8625d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private j<A, C> f8626e;

        /* JADX INFO: compiled from: com.google.firebase:firebase-database-collection@@17.0.1 */
        static class a implements Iterable<C0259b> {

            /* JADX INFO: renamed from: f, reason: collision with root package name */
            private long f8627f;
            private final int g;

            /* JADX INFO: renamed from: com.google.firebase.database.q.k$b$a$a, reason: collision with other inner class name */
            /* JADX INFO: compiled from: com.google.firebase:firebase-database-collection@@17.0.1 */
            class C0258a implements Iterator<C0259b> {

                /* JADX INFO: renamed from: f, reason: collision with root package name */
                private int f8628f;

                C0258a() {
                    this.f8628f = a.this.g - 1;
                }

                @Override // java.util.Iterator
                /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
                public C0259b next() {
                    long j = a.this.f8627f;
                    int i = this.f8628f;
                    long j2 = j & ((long) (1 << i));
                    C0259b c0259b = new C0259b();
                    c0259b.f8629a = j2 == 0;
                    c0259b.f8630b = (int) Math.pow(2.0d, i);
                    this.f8628f--;
                    return c0259b;
                }

                @Override // java.util.Iterator
                public boolean hasNext() {
                    return this.f8628f >= 0;
                }

                @Override // java.util.Iterator
                public void remove() {
                }
            }

            public a(int i) {
                int i2 = i + 1;
                int iFloor = (int) Math.floor(Math.log(i2) / Math.log(2.0d));
                this.g = iFloor;
                this.f8627f = (((long) Math.pow(2.0d, iFloor)) - 1) & ((long) i2);
            }

            @Override // java.lang.Iterable
            public Iterator<C0259b> iterator() {
                return new C0258a();
            }
        }

        /* JADX INFO: renamed from: com.google.firebase.database.q.k$b$b, reason: collision with other inner class name */
        /* JADX INFO: compiled from: com.google.firebase:firebase-database-collection@@17.0.1 */
        static class C0259b {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public boolean f8629a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public int f8630b;

            C0259b() {
            }
        }

        private b(List<A> list, Map<B, C> map, c.a.InterfaceC0257a<A, B> interfaceC0257a) {
            this.f8622a = list;
            this.f8623b = map;
            this.f8624c = interfaceC0257a;
        }

        private h<A, C> a(int i, int i2) {
            if (i2 == 0) {
                return g.j();
            }
            if (i2 == 1) {
                A a2 = this.f8622a.get(i);
                return new f(a2, d(a2), null, null);
            }
            int i3 = i2 / 2;
            int i4 = i + i3;
            h<A, C> hVarA = a(i, i3);
            h<A, C> hVarA2 = a(i4 + 1, i3);
            A a3 = this.f8622a.get(i4);
            return new f(a3, d(a3), hVarA, hVarA2);
        }

        public static <A, B, C> k<A, C> b(List<A> list, Map<B, C> map, c.a.InterfaceC0257a<A, B> interfaceC0257a, Comparator<A> comparator) {
            b bVar = new b(list, map, interfaceC0257a);
            Collections.sort(list, comparator);
            int size = list.size();
            for (C0259b c0259b : new a(list.size())) {
                int i = c0259b.f8630b;
                size -= i;
                if (c0259b.f8629a) {
                    bVar.c(h.a.BLACK, i, size);
                } else {
                    bVar.c(h.a.BLACK, i, size);
                    int i2 = c0259b.f8630b;
                    size -= i2;
                    bVar.c(h.a.RED, i2, size);
                }
            }
            h hVarJ = bVar.f8625d;
            if (hVarJ == null) {
                hVarJ = g.j();
            }
            return new k<>(hVarJ, comparator);
        }

        private void c(h.a aVar, int i, int i2) {
            h<A, C> hVarA = a(i2 + 1, i - 1);
            A a2 = this.f8622a.get(i2);
            j<A, C> iVar = aVar == h.a.RED ? new i<>(a2, d(a2), null, hVarA) : new f<>(a2, d(a2), null, hVarA);
            if (this.f8625d == null) {
                this.f8625d = iVar;
                this.f8626e = iVar;
            } else {
                this.f8626e.u(iVar);
                this.f8626e = iVar;
            }
        }

        private C d(A a2) {
            Map<B, C> map = this.f8623b;
            this.f8624c.a(a2);
            return map.get(a2);
        }
    }

    public static <A, B, C> k<A, C> q(List<A> list, Map<B, C> map, c.a.InterfaceC0257a<A, B> interfaceC0257a, Comparator<A> comparator) {
        return b.b(list, map, interfaceC0257a, comparator);
    }

    public static <A, B> k<A, B> r(Map<A, B> map, Comparator<A> comparator) {
        return b.b(new ArrayList(map.keySet()), map, c.a.d(), comparator);
    }

    private h<K, V> t(K k) {
        h<K, V> hVarA = this.f8621f;
        while (!hVarA.isEmpty()) {
            int iCompare = this.g.compare(k, hVarA.getKey());
            if (iCompare < 0) {
                hVarA = hVarA.a();
            } else {
                if (iCompare == 0) {
                    return hVarA;
                }
                hVarA = hVarA.d();
            }
        }
        return null;
    }

    @Override // com.google.firebase.database.q.c
    public Iterator<Map.Entry<K, V>> F1() {
        return new d(this.f8621f, null, this.g, true);
    }

    @Override // com.google.firebase.database.q.c
    public boolean b(K k) {
        return t(k) != null;
    }

    @Override // com.google.firebase.database.q.c
    public V c(K k) {
        h<K, V> hVarT = t(k);
        if (hVarT != null) {
            return hVarT.getValue();
        }
        return null;
    }

    @Override // com.google.firebase.database.q.c
    public Comparator<K> d() {
        return this.g;
    }

    @Override // com.google.firebase.database.q.c
    public K e() {
        return this.f8621f.i().getKey();
    }

    @Override // com.google.firebase.database.q.c
    public K f() {
        return this.f8621f.g().getKey();
    }

    @Override // com.google.firebase.database.q.c
    public boolean isEmpty() {
        return this.f8621f.isEmpty();
    }

    @Override // com.google.firebase.database.q.c, java.lang.Iterable
    public Iterator<Map.Entry<K, V>> iterator() {
        return new d(this.f8621f, null, this.g, false);
    }

    @Override // com.google.firebase.database.q.c
    public K j(K k) {
        h<K, V> hVarA = this.f8621f;
        h<K, V> hVar = null;
        while (!hVarA.isEmpty()) {
            int iCompare = this.g.compare(k, hVarA.getKey());
            if (iCompare == 0) {
                if (hVarA.a().isEmpty()) {
                    if (hVar != null) {
                        return hVar.getKey();
                    }
                    return null;
                }
                h<K, V> hVarA2 = hVarA.a();
                while (!hVarA2.d().isEmpty()) {
                    hVarA2 = hVarA2.d();
                }
                return hVarA2.getKey();
            }
            if (iCompare < 0) {
                hVarA = hVarA.a();
            } else {
                hVar = hVarA;
                hVarA = hVarA.d();
            }
        }
        throw new IllegalArgumentException("Couldn't find predecessor key of non-present key: " + k);
    }

    @Override // com.google.firebase.database.q.c
    public void l(h.b<K, V> bVar) {
        this.f8621f.h(bVar);
    }

    @Override // com.google.firebase.database.q.c
    public c<K, V> n(K k, V v) {
        return new k(this.f8621f.b(k, v, this.g).e(null, null, h.a.BLACK, null, null), this.g);
    }

    @Override // com.google.firebase.database.q.c
    public c<K, V> o(K k) {
        return !b(k) ? this : new k(this.f8621f.f(k, this.g).e(null, null, h.a.BLACK, null, null), this.g);
    }

    @Override // com.google.firebase.database.q.c
    public int size() {
        return this.f8621f.size();
    }

    private k(h<K, V> hVar, Comparator<K> comparator) {
        this.f8621f = hVar;
        this.g = comparator;
    }
}
