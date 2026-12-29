package com.google.firebase.database.q;

import java.util.AbstractMap;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: com.google.firebase:firebase-database-collection@@17.0.1 */
/* JADX INFO: loaded from: classes.dex */
public class a<K, V> extends c<K, V> {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final K[] f8607f;
    private final V[] g;
    private final Comparator<K> h;

    /* JADX INFO: renamed from: com.google.firebase.database.q.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: com.google.firebase:firebase-database-collection@@17.0.1 */
    class C0256a implements Iterator<Map.Entry<K, V>> {

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        int f8608f;
        final /* synthetic */ int g;
        final /* synthetic */ boolean h;

        C0256a(int i, boolean z) {
            this.g = i;
            this.h = z;
            this.f8608f = i;
        }

        @Override // java.util.Iterator
        /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
        public Map.Entry<K, V> next() {
            Object obj = a.this.f8607f[this.f8608f];
            Object[] objArr = a.this.g;
            int i = this.f8608f;
            Object obj2 = objArr[i];
            this.f8608f = this.h ? i - 1 : i + 1;
            return new AbstractMap.SimpleImmutableEntry(obj, obj2);
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            if (this.h) {
                if (this.f8608f >= 0) {
                    return true;
                }
            } else if (this.f8608f < a.this.f8607f.length) {
                return true;
            }
            return false;
        }

        @Override // java.util.Iterator
        public void remove() {
            throw new UnsupportedOperationException("Can't remove elements from ImmutableSortedMap");
        }
    }

    public a(Comparator<K> comparator) {
        this.f8607f = (K[]) new Object[0];
        this.g = (V[]) new Object[0];
        this.h = comparator;
    }

    public static <K, V> a<K, V> A(Map<K, V> map, Comparator<K> comparator) {
        return w(new ArrayList(map.keySet()), map, c.a.d(), comparator);
    }

    private Iterator<Map.Entry<K, V>> B(int i, boolean z) {
        return new C0256a(i, z);
    }

    private static <T> T[] C(T[] tArr, int i) {
        int length = tArr.length - 1;
        T[] tArr2 = (T[]) new Object[length];
        System.arraycopy(tArr, 0, tArr2, 0, i);
        System.arraycopy(tArr, i + 1, tArr2, i, length - i);
        return tArr2;
    }

    private static <T> T[] D(T[] tArr, int i, T t) {
        int length = tArr.length;
        T[] tArr2 = (T[]) new Object[length];
        System.arraycopy(tArr, 0, tArr2, 0, length);
        tArr2[i] = t;
        return tArr2;
    }

    private static <T> T[] t(T[] tArr, int i, T t) {
        int length = tArr.length + 1;
        T[] tArr2 = (T[]) new Object[length];
        System.arraycopy(tArr, 0, tArr2, 0, i);
        tArr2[i] = t;
        System.arraycopy(tArr, i, tArr2, i + 1, (length - i) - 1);
        return tArr2;
    }

    public static <A, B, C> a<A, C> w(List<A> list, Map<B, C> map, c.a.InterfaceC0257a<A, B> interfaceC0257a, Comparator<A> comparator) {
        Collections.sort(list, comparator);
        int size = list.size();
        Object[] objArr = new Object[size];
        Object[] objArr2 = new Object[size];
        int i = 0;
        for (A a2 : list) {
            objArr[i] = a2;
            interfaceC0257a.a(a2);
            objArr2[i] = map.get(a2);
            i++;
        }
        return new a<>(comparator, objArr, objArr2);
    }

    private int x(K k) {
        int i = 0;
        for (K k2 : this.f8607f) {
            if (this.h.compare(k, k2) == 0) {
                return i;
            }
            i++;
        }
        return -1;
    }

    private int z(K k) {
        int i = 0;
        while (true) {
            K[] kArr = this.f8607f;
            if (i >= kArr.length || this.h.compare(kArr[i], k) >= 0) {
                break;
            }
            i++;
        }
        return i;
    }

    @Override // com.google.firebase.database.q.c
    public Iterator<Map.Entry<K, V>> F1() {
        return B(this.f8607f.length - 1, true);
    }

    @Override // com.google.firebase.database.q.c
    public boolean b(K k) {
        return x(k) != -1;
    }

    @Override // com.google.firebase.database.q.c
    public V c(K k) {
        int iX = x(k);
        if (iX != -1) {
            return this.g[iX];
        }
        return null;
    }

    @Override // com.google.firebase.database.q.c
    public Comparator<K> d() {
        return this.h;
    }

    @Override // com.google.firebase.database.q.c
    public K e() {
        K[] kArr = this.f8607f;
        if (kArr.length > 0) {
            return kArr[kArr.length - 1];
        }
        return null;
    }

    @Override // com.google.firebase.database.q.c
    public K f() {
        K[] kArr = this.f8607f;
        if (kArr.length > 0) {
            return kArr[0];
        }
        return null;
    }

    @Override // com.google.firebase.database.q.c
    public boolean isEmpty() {
        return this.f8607f.length == 0;
    }

    @Override // com.google.firebase.database.q.c, java.lang.Iterable
    public Iterator<Map.Entry<K, V>> iterator() {
        return B(0, false);
    }

    @Override // com.google.firebase.database.q.c
    public K j(K k) {
        int iX = x(k);
        if (iX == -1) {
            throw new IllegalArgumentException("Can't find predecessor of nonexistent key");
        }
        if (iX > 0) {
            return this.f8607f[iX - 1];
        }
        return null;
    }

    @Override // com.google.firebase.database.q.c
    public void l(h.b<K, V> bVar) {
        int i = 0;
        while (true) {
            K[] kArr = this.f8607f;
            if (i >= kArr.length) {
                return;
            }
            bVar.a(kArr[i], this.g[i]);
            i++;
        }
    }

    @Override // com.google.firebase.database.q.c
    public c<K, V> n(K k, V v) {
        int iX = x(k);
        if (iX != -1) {
            K[] kArr = this.f8607f;
            if (kArr[iX] == k && this.g[iX] == v) {
                return this;
            }
            return new a(this.h, D(kArr, iX, k), D(this.g, iX, v));
        }
        if (this.f8607f.length <= 25) {
            int iZ = z(k);
            return new a(this.h, t(this.f8607f, iZ, k), t(this.g, iZ, v));
        }
        HashMap map = new HashMap(this.f8607f.length + 1);
        int i = 0;
        while (true) {
            K[] kArr2 = this.f8607f;
            if (i >= kArr2.length) {
                map.put(k, v);
                return k.r(map, this.h);
            }
            map.put(kArr2[i], this.g[i]);
            i++;
        }
    }

    @Override // com.google.firebase.database.q.c
    public c<K, V> o(K k) {
        int iX = x(k);
        if (iX == -1) {
            return this;
        }
        return new a(this.h, C(this.f8607f, iX), C(this.g, iX));
    }

    @Override // com.google.firebase.database.q.c
    public int size() {
        return this.f8607f.length;
    }

    private a(Comparator<K> comparator, K[] kArr, V[] vArr) {
        this.f8607f = kArr;
        this.g = vArr;
        this.h = comparator;
    }
}
