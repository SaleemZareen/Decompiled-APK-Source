package com.google.gson.v;

import java.io.ObjectStreamException;
import java.io.Serializable;
import java.util.AbstractMap;
import java.util.AbstractSet;
import java.util.Comparator;
import java.util.ConcurrentModificationException;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.NoSuchElementException;
import java.util.Objects;
import java.util.Set;

/* JADX INFO: compiled from: LinkedTreeMap.java */
/* JADX INFO: loaded from: classes.dex */
public final class h<K, V> extends AbstractMap<K, V> implements Serializable {
    private static final Comparator<Comparable> m = new a();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    Comparator<? super K> f9656f;
    e<K, V> g;
    int h;
    int i;
    final e<K, V> j;
    private h<K, V>.b k;
    private h<K, V>.c l;

    /* JADX INFO: compiled from: LinkedTreeMap.java */
    static class a implements Comparator<Comparable> {
        a() {
        }

        @Override // java.util.Comparator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public int compare(Comparable comparable, Comparable comparable2) {
            return comparable.compareTo(comparable2);
        }
    }

    /* JADX INFO: compiled from: LinkedTreeMap.java */
    class b extends AbstractSet<Map.Entry<K, V>> {

        /* JADX INFO: compiled from: LinkedTreeMap.java */
        class a extends h<K, V>.d<Map.Entry<K, V>> {
            a(b bVar) {
                super();
            }

            @Override // java.util.Iterator
            /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
            public Map.Entry<K, V> next() {
                return e();
            }
        }

        b() {
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public void clear() {
            h.this.clear();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean contains(Object obj) {
            return (obj instanceof Map.Entry) && h.this.c((Map.Entry) obj) != null;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
        public Iterator<Map.Entry<K, V>> iterator() {
            return new a(this);
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean remove(Object obj) {
            e<K, V> eVarC;
            if (!(obj instanceof Map.Entry) || (eVarC = h.this.c((Map.Entry) obj)) == null) {
                return false;
            }
            h.this.f(eVarC, true);
            return true;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public int size() {
            return h.this.h;
        }
    }

    /* JADX INFO: compiled from: LinkedTreeMap.java */
    final class c extends AbstractSet<K> {

        /* JADX INFO: compiled from: LinkedTreeMap.java */
        class a extends h<K, V>.d<K> {
            a(c cVar) {
                super();
            }

            @Override // java.util.Iterator
            public K next() {
                return e().k;
            }
        }

        c() {
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public void clear() {
            h.this.clear();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean contains(Object obj) {
            return h.this.containsKey(obj);
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
        public Iterator<K> iterator() {
            return new a(this);
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean remove(Object obj) {
            return h.this.g(obj) != null;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public int size() {
            return h.this.h;
        }
    }

    /* JADX INFO: compiled from: LinkedTreeMap.java */
    private abstract class d<T> implements Iterator<T> {

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        e<K, V> f9659f;
        e<K, V> g = null;
        int h;

        d() {
            this.f9659f = h.this.j.i;
            this.h = h.this.i;
        }

        final e<K, V> e() {
            e<K, V> eVar = this.f9659f;
            h hVar = h.this;
            if (eVar == hVar.j) {
                throw new NoSuchElementException();
            }
            if (hVar.i != this.h) {
                throw new ConcurrentModificationException();
            }
            this.f9659f = eVar.i;
            this.g = eVar;
            return eVar;
        }

        @Override // java.util.Iterator
        public final boolean hasNext() {
            return this.f9659f != h.this.j;
        }

        @Override // java.util.Iterator
        public final void remove() {
            e<K, V> eVar = this.g;
            if (eVar == null) {
                throw new IllegalStateException();
            }
            h.this.f(eVar, true);
            this.g = null;
            this.h = h.this.i;
        }
    }

    public h() {
        this(m);
    }

    private boolean a(Object obj, Object obj2) {
        return obj == obj2 || (obj != null && obj.equals(obj2));
    }

    private void e(e<K, V> eVar, boolean z) {
        while (eVar != null) {
            e<K, V> eVar2 = eVar.g;
            e<K, V> eVar3 = eVar.h;
            int i = eVar2 != null ? eVar2.m : 0;
            int i2 = eVar3 != null ? eVar3.m : 0;
            int i3 = i - i2;
            if (i3 == -2) {
                e<K, V> eVar4 = eVar3.g;
                e<K, V> eVar5 = eVar3.h;
                int i4 = (eVar4 != null ? eVar4.m : 0) - (eVar5 != null ? eVar5.m : 0);
                if (i4 == -1 || (i4 == 0 && !z)) {
                    i(eVar);
                } else {
                    j(eVar3);
                    i(eVar);
                }
                if (z) {
                    return;
                }
            } else if (i3 == 2) {
                e<K, V> eVar6 = eVar2.g;
                e<K, V> eVar7 = eVar2.h;
                int i5 = (eVar6 != null ? eVar6.m : 0) - (eVar7 != null ? eVar7.m : 0);
                if (i5 == 1 || (i5 == 0 && !z)) {
                    j(eVar);
                } else {
                    i(eVar2);
                    j(eVar);
                }
                if (z) {
                    return;
                }
            } else if (i3 == 0) {
                eVar.m = i + 1;
                if (z) {
                    return;
                }
            } else {
                eVar.m = Math.max(i, i2) + 1;
                if (!z) {
                    return;
                }
            }
            eVar = eVar.f9660f;
        }
    }

    private void h(e<K, V> eVar, e<K, V> eVar2) {
        e<K, V> eVar3 = eVar.f9660f;
        eVar.f9660f = null;
        if (eVar2 != null) {
            eVar2.f9660f = eVar3;
        }
        if (eVar3 == null) {
            this.g = eVar2;
        } else if (eVar3.g == eVar) {
            eVar3.g = eVar2;
        } else {
            eVar3.h = eVar2;
        }
    }

    private void i(e<K, V> eVar) {
        e<K, V> eVar2 = eVar.g;
        e<K, V> eVar3 = eVar.h;
        e<K, V> eVar4 = eVar3.g;
        e<K, V> eVar5 = eVar3.h;
        eVar.h = eVar4;
        if (eVar4 != null) {
            eVar4.f9660f = eVar;
        }
        h(eVar, eVar3);
        eVar3.g = eVar;
        eVar.f9660f = eVar3;
        int iMax = Math.max(eVar2 != null ? eVar2.m : 0, eVar4 != null ? eVar4.m : 0) + 1;
        eVar.m = iMax;
        eVar3.m = Math.max(iMax, eVar5 != null ? eVar5.m : 0) + 1;
    }

    private void j(e<K, V> eVar) {
        e<K, V> eVar2 = eVar.g;
        e<K, V> eVar3 = eVar.h;
        e<K, V> eVar4 = eVar2.g;
        e<K, V> eVar5 = eVar2.h;
        eVar.g = eVar5;
        if (eVar5 != null) {
            eVar5.f9660f = eVar;
        }
        h(eVar, eVar2);
        eVar2.h = eVar;
        eVar.f9660f = eVar2;
        int iMax = Math.max(eVar3 != null ? eVar3.m : 0, eVar5 != null ? eVar5.m : 0) + 1;
        eVar.m = iMax;
        eVar2.m = Math.max(iMax, eVar4 != null ? eVar4.m : 0) + 1;
    }

    private Object writeReplace() throws ObjectStreamException {
        return new LinkedHashMap(this);
    }

    e<K, V> b(K k, boolean z) {
        int iCompareTo;
        e<K, V> eVar;
        Comparator<? super K> comparator = this.f9656f;
        e<K, V> eVar2 = this.g;
        if (eVar2 != null) {
            Comparable comparable = comparator == m ? (Comparable) k : null;
            while (true) {
                iCompareTo = comparable != null ? comparable.compareTo(eVar2.k) : comparator.compare(k, eVar2.k);
                if (iCompareTo == 0) {
                    return eVar2;
                }
                e<K, V> eVar3 = iCompareTo < 0 ? eVar2.g : eVar2.h;
                if (eVar3 == null) {
                    break;
                }
                eVar2 = eVar3;
            }
        } else {
            iCompareTo = 0;
        }
        if (!z) {
            return null;
        }
        e<K, V> eVar4 = this.j;
        if (eVar2 != null) {
            eVar = new e<>(eVar2, k, eVar4, eVar4.j);
            if (iCompareTo < 0) {
                eVar2.g = eVar;
            } else {
                eVar2.h = eVar;
            }
            e(eVar2, true);
        } else {
            if (comparator == m && !(k instanceof Comparable)) {
                throw new ClassCastException(k.getClass().getName() + " is not Comparable");
            }
            eVar = new e<>(eVar2, k, eVar4, eVar4.j);
            this.g = eVar;
        }
        this.h++;
        this.i++;
        return eVar;
    }

    e<K, V> c(Map.Entry<?, ?> entry) {
        e<K, V> eVarD = d(entry.getKey());
        if (eVarD != null && a(eVarD.l, entry.getValue())) {
            return eVarD;
        }
        return null;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public void clear() {
        this.g = null;
        this.h = 0;
        this.i++;
        e<K, V> eVar = this.j;
        eVar.j = eVar;
        eVar.i = eVar;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public boolean containsKey(Object obj) {
        return d(obj) != null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    e<K, V> d(Object obj) {
        if (obj == 0) {
            return null;
        }
        try {
            return b(obj, false);
        } catch (ClassCastException unused) {
            return null;
        }
    }

    @Override // java.util.AbstractMap, java.util.Map
    public Set<Map.Entry<K, V>> entrySet() {
        h<K, V>.b bVar = this.k;
        if (bVar != null) {
            return bVar;
        }
        h<K, V>.b bVar2 = new b();
        this.k = bVar2;
        return bVar2;
    }

    void f(e<K, V> eVar, boolean z) {
        int i;
        if (z) {
            e<K, V> eVar2 = eVar.j;
            eVar2.i = eVar.i;
            eVar.i.j = eVar2;
        }
        e<K, V> eVar3 = eVar.g;
        e<K, V> eVar4 = eVar.h;
        e<K, V> eVar5 = eVar.f9660f;
        int i2 = 0;
        if (eVar3 == null || eVar4 == null) {
            if (eVar3 != null) {
                h(eVar, eVar3);
                eVar.g = null;
            } else if (eVar4 != null) {
                h(eVar, eVar4);
                eVar.h = null;
            } else {
                h(eVar, null);
            }
            e(eVar5, false);
            this.h--;
            this.i++;
            return;
        }
        e<K, V> eVarB = eVar3.m > eVar4.m ? eVar3.b() : eVar4.a();
        f(eVarB, false);
        e<K, V> eVar6 = eVar.g;
        if (eVar6 != null) {
            i = eVar6.m;
            eVarB.g = eVar6;
            eVar6.f9660f = eVarB;
            eVar.g = null;
        } else {
            i = 0;
        }
        e<K, V> eVar7 = eVar.h;
        if (eVar7 != null) {
            i2 = eVar7.m;
            eVarB.h = eVar7;
            eVar7.f9660f = eVarB;
            eVar.h = null;
        }
        eVarB.m = Math.max(i, i2) + 1;
        h(eVar, eVarB);
    }

    e<K, V> g(Object obj) {
        e<K, V> eVarD = d(obj);
        if (eVarD != null) {
            f(eVarD, true);
        }
        return eVarD;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public V get(Object obj) {
        e<K, V> eVarD = d(obj);
        if (eVarD != null) {
            return eVarD.l;
        }
        return null;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public Set<K> keySet() {
        h<K, V>.c cVar = this.l;
        if (cVar != null) {
            return cVar;
        }
        h<K, V>.c cVar2 = new c();
        this.l = cVar2;
        return cVar2;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public V put(K k, V v) {
        Objects.requireNonNull(k, "key == null");
        e<K, V> eVarB = b(k, true);
        V v2 = eVarB.l;
        eVarB.l = v;
        return v2;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public V remove(Object obj) {
        e<K, V> eVarG = g(obj);
        if (eVarG != null) {
            return eVarG.l;
        }
        return null;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public int size() {
        return this.h;
    }

    public h(Comparator<? super K> comparator) {
        this.h = 0;
        this.i = 0;
        this.j = new e<>();
        this.f9656f = comparator == null ? m : comparator;
    }

    /* JADX INFO: compiled from: LinkedTreeMap.java */
    static final class e<K, V> implements Map.Entry<K, V> {

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        e<K, V> f9660f;
        e<K, V> g;
        e<K, V> h;
        e<K, V> i;
        e<K, V> j;
        final K k;
        V l;
        int m;

        e() {
            this.k = null;
            this.j = this;
            this.i = this;
        }

        public e<K, V> a() {
            e<K, V> eVar = this;
            for (e<K, V> eVar2 = this.g; eVar2 != null; eVar2 = eVar2.g) {
                eVar = eVar2;
            }
            return eVar;
        }

        public e<K, V> b() {
            e<K, V> eVar = this;
            for (e<K, V> eVar2 = this.h; eVar2 != null; eVar2 = eVar2.h) {
                eVar = eVar2;
            }
            return eVar;
        }

        @Override // java.util.Map.Entry
        public boolean equals(Object obj) {
            if (!(obj instanceof Map.Entry)) {
                return false;
            }
            Map.Entry entry = (Map.Entry) obj;
            K k = this.k;
            if (k == null) {
                if (entry.getKey() != null) {
                    return false;
                }
            } else if (!k.equals(entry.getKey())) {
                return false;
            }
            V v = this.l;
            if (v == null) {
                if (entry.getValue() != null) {
                    return false;
                }
            } else if (!v.equals(entry.getValue())) {
                return false;
            }
            return true;
        }

        @Override // java.util.Map.Entry
        public K getKey() {
            return this.k;
        }

        @Override // java.util.Map.Entry
        public V getValue() {
            return this.l;
        }

        @Override // java.util.Map.Entry
        public int hashCode() {
            K k = this.k;
            int iHashCode = k == null ? 0 : k.hashCode();
            V v = this.l;
            return iHashCode ^ (v != null ? v.hashCode() : 0);
        }

        @Override // java.util.Map.Entry
        public V setValue(V v) {
            V v2 = this.l;
            this.l = v;
            return v2;
        }

        public String toString() {
            return this.k + "=" + this.l;
        }

        e(e<K, V> eVar, K k, e<K, V> eVar2, e<K, V> eVar3) {
            this.f9660f = eVar;
            this.k = k;
            this.m = 1;
            this.i = eVar2;
            this.j = eVar3;
            eVar3.i = this;
            eVar2.j = this;
        }
    }
}
