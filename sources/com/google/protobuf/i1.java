package com.google.protobuf;

import java.lang.Comparable;
import java.util.AbstractMap;
import java.util.AbstractSet;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.NoSuchElementException;
import java.util.Set;
import java.util.SortedMap;
import java.util.TreeMap;

/* JADX INFO: compiled from: SmallSortedMap.java */
/* JADX INFO: loaded from: classes.dex */
class i1<K extends Comparable<K>, V> extends AbstractMap<K, V> {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final int f9785f;
    private List<i1<K, V>.e> g;
    private Map<K, V> h;
    private boolean i;
    private volatile i1<K, V>.g j;
    private Map<K, V> k;
    private volatile i1<K, V>.c l;

    /* JADX INFO: Add missing generic type declarations: [FieldDescriptorType] */
    /* JADX INFO: compiled from: SmallSortedMap.java */
    static class a<FieldDescriptorType> extends i1<FieldDescriptorType, Object> {
        a(int i) {
            super(i, null);
        }

        @Override // com.google.protobuf.i1
        public void p() {
            if (!o()) {
                for (int i = 0; i < k(); i++) {
                    Map.Entry<FieldDescriptorType, Object> entryJ = j(i);
                    if (((t.b) entryJ.getKey()).o()) {
                        entryJ.setValue(Collections.unmodifiableList((List) entryJ.getValue()));
                    }
                }
                for (Map.Entry<FieldDescriptorType, Object> entry : m()) {
                    if (((t.b) entry.getKey()).o()) {
                        entry.setValue(Collections.unmodifiableList((List) entry.getValue()));
                    }
                }
            }
            super.p();
        }

        @Override // com.google.protobuf.i1, java.util.AbstractMap, java.util.Map
        public /* bridge */ /* synthetic */ Object put(Object obj, Object obj2) {
            return super.put((t.b) obj, obj2);
        }
    }

    /* JADX INFO: compiled from: SmallSortedMap.java */
    private class c extends i1<K, V>.g {
        private c() {
            super(i1.this, null);
        }

        @Override // com.google.protobuf.i1.g, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
        public Iterator<Map.Entry<K, V>> iterator() {
            return new b(i1.this, null);
        }

        /* synthetic */ c(i1 i1Var, a aVar) {
            this();
        }
    }

    /* JADX INFO: compiled from: SmallSortedMap.java */
    private static class d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private static final Iterator<Object> f9787a = new a();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private static final Iterable<Object> f9788b = new b();

        /* JADX INFO: compiled from: SmallSortedMap.java */
        static class a implements Iterator<Object> {
            a() {
            }

            @Override // java.util.Iterator
            public boolean hasNext() {
                return false;
            }

            @Override // java.util.Iterator
            public Object next() {
                throw new NoSuchElementException();
            }

            @Override // java.util.Iterator
            public void remove() {
                throw new UnsupportedOperationException();
            }
        }

        /* JADX INFO: compiled from: SmallSortedMap.java */
        static class b implements Iterable<Object> {
            b() {
            }

            @Override // java.lang.Iterable
            public Iterator<Object> iterator() {
                return d.f9787a;
            }
        }

        static <T> Iterable<T> b() {
            return (Iterable<T>) f9788b;
        }
    }

    /* JADX INFO: compiled from: SmallSortedMap.java */
    private class e implements Map.Entry<K, V>, Comparable<i1<K, V>.e> {

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private final K f9789f;
        private V g;

        e(i1 i1Var, Map.Entry<K, V> entry) {
            this(entry.getKey(), entry.getValue());
        }

        private boolean g(Object obj, Object obj2) {
            if (obj == null) {
                return obj2 == null;
            }
            return obj.equals(obj2);
        }

        @Override // java.lang.Comparable
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public int compareTo(i1<K, V>.e eVar) {
            return getKey().compareTo(eVar.getKey());
        }

        @Override // java.util.Map.Entry
        public boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof Map.Entry)) {
                return false;
            }
            Map.Entry entry = (Map.Entry) obj;
            return g(this.f9789f, entry.getKey()) && g(this.g, entry.getValue());
        }

        @Override // java.util.Map.Entry
        public V getValue() {
            return this.g;
        }

        @Override // java.util.Map.Entry
        /* JADX INFO: renamed from: h, reason: merged with bridge method [inline-methods] */
        public K getKey() {
            return this.f9789f;
        }

        @Override // java.util.Map.Entry
        public int hashCode() {
            K k = this.f9789f;
            int iHashCode = k == null ? 0 : k.hashCode();
            V v = this.g;
            return iHashCode ^ (v != null ? v.hashCode() : 0);
        }

        @Override // java.util.Map.Entry
        public V setValue(V v) {
            i1.this.g();
            V v2 = this.g;
            this.g = v;
            return v2;
        }

        public String toString() {
            return this.f9789f + "=" + this.g;
        }

        e(K k, V v) {
            this.f9789f = k;
            this.g = v;
        }
    }

    /* JADX INFO: compiled from: SmallSortedMap.java */
    private class g extends AbstractSet<Map.Entry<K, V>> {
        private g() {
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public boolean add(Map.Entry<K, V> entry) {
            if (contains(entry)) {
                return false;
            }
            i1.this.put(entry.getKey(), entry.getValue());
            return true;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public void clear() {
            i1.this.clear();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean contains(Object obj) {
            Map.Entry entry = (Map.Entry) obj;
            Object obj2 = i1.this.get(entry.getKey());
            Object value = entry.getValue();
            return obj2 == value || (obj2 != null && obj2.equals(value));
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
        public Iterator<Map.Entry<K, V>> iterator() {
            return new f(i1.this, null);
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean remove(Object obj) {
            Map.Entry entry = (Map.Entry) obj;
            if (!contains(entry)) {
                return false;
            }
            i1.this.remove(entry.getKey());
            return true;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public int size() {
            return i1.this.size();
        }

        /* synthetic */ g(i1 i1Var, a aVar) {
            this();
        }
    }

    /* synthetic */ i1(int i, a aVar) {
        this(i);
    }

    private int f(K k) {
        int size = this.g.size() - 1;
        if (size >= 0) {
            int iCompareTo = k.compareTo(this.g.get(size).getKey());
            if (iCompareTo > 0) {
                return -(size + 2);
            }
            if (iCompareTo == 0) {
                return size;
            }
        }
        int i = 0;
        while (i <= size) {
            int i2 = (i + size) / 2;
            int iCompareTo2 = k.compareTo(this.g.get(i2).getKey());
            if (iCompareTo2 < 0) {
                size = i2 - 1;
            } else {
                if (iCompareTo2 <= 0) {
                    return i2;
                }
                i = i2 + 1;
            }
        }
        return -(i + 1);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void g() {
        if (this.i) {
            throw new UnsupportedOperationException();
        }
    }

    private void i() {
        g();
        if (!this.g.isEmpty() || (this.g instanceof ArrayList)) {
            return;
        }
        this.g = new ArrayList(this.f9785f);
    }

    private SortedMap<K, V> n() {
        g();
        if (this.h.isEmpty() && !(this.h instanceof TreeMap)) {
            TreeMap treeMap = new TreeMap();
            this.h = treeMap;
            this.k = treeMap.descendingMap();
        }
        return (SortedMap) this.h;
    }

    static <FieldDescriptorType extends t.b<FieldDescriptorType>> i1<FieldDescriptorType, Object> q(int i) {
        return new a(i);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public V s(int i) {
        g();
        V value = this.g.remove(i).getValue();
        if (!this.h.isEmpty()) {
            Iterator<Map.Entry<K, V>> it = n().entrySet().iterator();
            this.g.add(new e(this, it.next()));
            it.remove();
        }
        return value;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public void clear() {
        g();
        if (!this.g.isEmpty()) {
            this.g.clear();
        }
        if (this.h.isEmpty()) {
            return;
        }
        this.h.clear();
    }

    @Override // java.util.AbstractMap, java.util.Map
    public boolean containsKey(Object obj) {
        Comparable comparable = (Comparable) obj;
        return f(comparable) >= 0 || this.h.containsKey(comparable);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public Set<Map.Entry<K, V>> entrySet() {
        if (this.j == null) {
            this.j = new g(this, null);
        }
        return this.j;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof i1)) {
            return super.equals(obj);
        }
        i1 i1Var = (i1) obj;
        int size = size();
        if (size != i1Var.size()) {
            return false;
        }
        int iK = k();
        if (iK != i1Var.k()) {
            return entrySet().equals(i1Var.entrySet());
        }
        for (int i = 0; i < iK; i++) {
            if (!j(i).equals(i1Var.j(i))) {
                return false;
            }
        }
        if (iK != size) {
            return this.h.equals(i1Var.h);
        }
        return true;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public V get(Object obj) {
        Comparable comparable = (Comparable) obj;
        int iF = f(comparable);
        return iF >= 0 ? this.g.get(iF).getValue() : this.h.get(comparable);
    }

    Set<Map.Entry<K, V>> h() {
        if (this.l == null) {
            this.l = new c(this, null);
        }
        return this.l;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public int hashCode() {
        int iK = k();
        int iHashCode = 0;
        for (int i = 0; i < iK; i++) {
            iHashCode += this.g.get(i).hashCode();
        }
        return l() > 0 ? iHashCode + this.h.hashCode() : iHashCode;
    }

    public Map.Entry<K, V> j(int i) {
        return this.g.get(i);
    }

    public int k() {
        return this.g.size();
    }

    public int l() {
        return this.h.size();
    }

    public Iterable<Map.Entry<K, V>> m() {
        return this.h.isEmpty() ? d.b() : this.h.entrySet();
    }

    public boolean o() {
        return this.i;
    }

    public void p() {
        if (this.i) {
            return;
        }
        this.h = this.h.isEmpty() ? Collections.emptyMap() : Collections.unmodifiableMap(this.h);
        this.k = this.k.isEmpty() ? Collections.emptyMap() : Collections.unmodifiableMap(this.k);
        this.i = true;
    }

    @Override // java.util.AbstractMap, java.util.Map
    /* JADX INFO: renamed from: r, reason: merged with bridge method [inline-methods] */
    public V put(K k, V v) {
        g();
        int iF = f(k);
        if (iF >= 0) {
            return this.g.get(iF).setValue(v);
        }
        i();
        int i = -(iF + 1);
        if (i >= this.f9785f) {
            return n().put(k, v);
        }
        int size = this.g.size();
        int i2 = this.f9785f;
        if (size == i2) {
            i1<K, V>.e eVarRemove = this.g.remove(i2 - 1);
            n().put(eVarRemove.getKey(), eVarRemove.getValue());
        }
        this.g.add(i, new e(k, v));
        return null;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public V remove(Object obj) {
        g();
        Comparable comparable = (Comparable) obj;
        int iF = f(comparable);
        if (iF >= 0) {
            return s(iF);
        }
        if (this.h.isEmpty()) {
            return null;
        }
        return this.h.remove(comparable);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public int size() {
        return this.g.size() + this.h.size();
    }

    /* JADX INFO: compiled from: SmallSortedMap.java */
    private class b implements Iterator<Map.Entry<K, V>> {

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private int f9786f;
        private Iterator<Map.Entry<K, V>> g;

        private b() {
            this.f9786f = i1.this.g.size();
        }

        private Iterator<Map.Entry<K, V>> e() {
            if (this.g == null) {
                this.g = i1.this.k.entrySet().iterator();
            }
            return this.g;
        }

        @Override // java.util.Iterator
        /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
        public Map.Entry<K, V> next() {
            if (e().hasNext()) {
                return e().next();
            }
            List list = i1.this.g;
            int i = this.f9786f - 1;
            this.f9786f = i;
            return (Map.Entry) list.get(i);
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            int i = this.f9786f;
            return (i > 0 && i <= i1.this.g.size()) || e().hasNext();
        }

        @Override // java.util.Iterator
        public void remove() {
            throw new UnsupportedOperationException();
        }

        /* synthetic */ b(i1 i1Var, a aVar) {
            this();
        }
    }

    /* JADX INFO: compiled from: SmallSortedMap.java */
    private class f implements Iterator<Map.Entry<K, V>> {

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private int f9790f;
        private boolean g;
        private Iterator<Map.Entry<K, V>> h;

        private f() {
            this.f9790f = -1;
        }

        private Iterator<Map.Entry<K, V>> e() {
            if (this.h == null) {
                this.h = i1.this.h.entrySet().iterator();
            }
            return this.h;
        }

        @Override // java.util.Iterator
        /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
        public Map.Entry<K, V> next() {
            this.g = true;
            int i = this.f9790f + 1;
            this.f9790f = i;
            return i < i1.this.g.size() ? (Map.Entry) i1.this.g.get(this.f9790f) : e().next();
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            if (this.f9790f + 1 >= i1.this.g.size()) {
                return !i1.this.h.isEmpty() && e().hasNext();
            }
            return true;
        }

        @Override // java.util.Iterator
        public void remove() {
            if (!this.g) {
                throw new IllegalStateException("remove() was called before next()");
            }
            this.g = false;
            i1.this.g();
            if (this.f9790f >= i1.this.g.size()) {
                e().remove();
                return;
            }
            i1 i1Var = i1.this;
            int i = this.f9790f;
            this.f9790f = i - 1;
            i1Var.s(i);
        }

        /* synthetic */ f(i1 i1Var, a aVar) {
            this();
        }
    }

    private i1(int i) {
        this.f9785f = i;
        this.g = Collections.emptyList();
        this.h = Collections.emptyMap();
        this.k = Collections.emptyMap();
    }
}
