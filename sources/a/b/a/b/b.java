package a.b.a.b;

import java.util.Iterator;
import java.util.Map;
import java.util.WeakHashMap;

/* JADX INFO: compiled from: SafeIterableMap.java */
/* JADX INFO: loaded from: classes.dex */
public class b<K, V> implements Iterable<Map.Entry<K, V>> {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    c<K, V> f136f;
    private c<K, V> g;
    private WeakHashMap<f<K, V>, Boolean> h = new WeakHashMap<>();
    private int i = 0;

    /* JADX INFO: compiled from: SafeIterableMap.java */
    static class a<K, V> extends e<K, V> {
        a(c<K, V> cVar, c<K, V> cVar2) {
            super(cVar, cVar2);
        }

        @Override // a.b.a.b.b.e
        c<K, V> f(c<K, V> cVar) {
            return cVar.i;
        }

        @Override // a.b.a.b.b.e
        c<K, V> g(c<K, V> cVar) {
            return cVar.h;
        }
    }

    /* JADX INFO: renamed from: a.b.a.b.b$b, reason: collision with other inner class name */
    /* JADX INFO: compiled from: SafeIterableMap.java */
    private static class C0003b<K, V> extends e<K, V> {
        C0003b(c<K, V> cVar, c<K, V> cVar2) {
            super(cVar, cVar2);
        }

        @Override // a.b.a.b.b.e
        c<K, V> f(c<K, V> cVar) {
            return cVar.h;
        }

        @Override // a.b.a.b.b.e
        c<K, V> g(c<K, V> cVar) {
            return cVar.i;
        }
    }

    /* JADX INFO: compiled from: SafeIterableMap.java */
    static class c<K, V> implements Map.Entry<K, V> {

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final K f137f;
        final V g;
        c<K, V> h;
        c<K, V> i;

        c(K k, V v) {
            this.f137f = k;
            this.g = v;
        }

        @Override // java.util.Map.Entry
        public boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof c)) {
                return false;
            }
            c cVar = (c) obj;
            return this.f137f.equals(cVar.f137f) && this.g.equals(cVar.g);
        }

        @Override // java.util.Map.Entry
        public K getKey() {
            return this.f137f;
        }

        @Override // java.util.Map.Entry
        public V getValue() {
            return this.g;
        }

        @Override // java.util.Map.Entry
        public int hashCode() {
            return this.f137f.hashCode() ^ this.g.hashCode();
        }

        @Override // java.util.Map.Entry
        public V setValue(V v) {
            throw new UnsupportedOperationException("An entry modification is not supported");
        }

        public String toString() {
            return this.f137f + "=" + this.g;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: compiled from: SafeIterableMap.java */
    public class d implements Iterator<Map.Entry<K, V>>, f<K, V> {

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private c<K, V> f138f;
        private boolean g = true;

        d() {
        }

        @Override // a.b.a.b.b.f
        public void e(c<K, V> cVar) {
            c<K, V> cVar2 = this.f138f;
            if (cVar == cVar2) {
                c<K, V> cVar3 = cVar2.i;
                this.f138f = cVar3;
                this.g = cVar3 == null;
            }
        }

        @Override // java.util.Iterator
        /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
        public Map.Entry<K, V> next() {
            if (this.g) {
                this.g = false;
                this.f138f = b.this.f136f;
            } else {
                c<K, V> cVar = this.f138f;
                this.f138f = cVar != null ? cVar.h : null;
            }
            return this.f138f;
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            if (this.g) {
                return b.this.f136f != null;
            }
            c<K, V> cVar = this.f138f;
            return (cVar == null || cVar.h == null) ? false : true;
        }
    }

    /* JADX INFO: compiled from: SafeIterableMap.java */
    private static abstract class e<K, V> implements Iterator<Map.Entry<K, V>>, f<K, V> {

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        c<K, V> f139f;
        c<K, V> g;

        e(c<K, V> cVar, c<K, V> cVar2) {
            this.f139f = cVar2;
            this.g = cVar;
        }

        private c<K, V> i() {
            c<K, V> cVar = this.g;
            c<K, V> cVar2 = this.f139f;
            if (cVar == cVar2 || cVar2 == null) {
                return null;
            }
            return g(cVar);
        }

        @Override // a.b.a.b.b.f
        public void e(c<K, V> cVar) {
            if (this.f139f == cVar && cVar == this.g) {
                this.g = null;
                this.f139f = null;
            }
            c<K, V> cVar2 = this.f139f;
            if (cVar2 == cVar) {
                this.f139f = f(cVar2);
            }
            if (this.g == cVar) {
                this.g = i();
            }
        }

        abstract c<K, V> f(c<K, V> cVar);

        abstract c<K, V> g(c<K, V> cVar);

        @Override // java.util.Iterator
        /* JADX INFO: renamed from: h, reason: merged with bridge method [inline-methods] */
        public Map.Entry<K, V> next() {
            c<K, V> cVar = this.g;
            this.g = i();
            return cVar;
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return this.g != null;
        }
    }

    /* JADX INFO: compiled from: SafeIterableMap.java */
    interface f<K, V> {
        void e(c<K, V> cVar);
    }

    public Iterator<Map.Entry<K, V>> b() {
        C0003b c0003b = new C0003b(this.g, this.f136f);
        this.h.put(c0003b, Boolean.FALSE);
        return c0003b;
    }

    public Map.Entry<K, V> c() {
        return this.f136f;
    }

    protected c<K, V> d(K k) {
        c<K, V> cVar = this.f136f;
        while (cVar != null && !cVar.f137f.equals(k)) {
            cVar = cVar.h;
        }
        return cVar;
    }

    public b<K, V>.d e() {
        b<K, V>.d dVar = new d();
        this.h.put(dVar, Boolean.FALSE);
        return dVar;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof b)) {
            return false;
        }
        b bVar = (b) obj;
        if (size() != bVar.size()) {
            return false;
        }
        Iterator<Map.Entry<K, V>> it = iterator();
        Iterator<Map.Entry<K, V>> it2 = bVar.iterator();
        while (it.hasNext() && it2.hasNext()) {
            Map.Entry<K, V> next = it.next();
            Map.Entry<K, V> next2 = it2.next();
            if ((next == null && next2 != null) || (next != null && !next.equals(next2))) {
                return false;
            }
        }
        return (it.hasNext() || it2.hasNext()) ? false : true;
    }

    public Map.Entry<K, V> f() {
        return this.g;
    }

    public int hashCode() {
        Iterator<Map.Entry<K, V>> it = iterator();
        int iHashCode = 0;
        while (it.hasNext()) {
            iHashCode += it.next().hashCode();
        }
        return iHashCode;
    }

    @Override // java.lang.Iterable
    public Iterator<Map.Entry<K, V>> iterator() {
        a aVar = new a(this.f136f, this.g);
        this.h.put(aVar, Boolean.FALSE);
        return aVar;
    }

    protected c<K, V> j(K k, V v) {
        c<K, V> cVar = new c<>(k, v);
        this.i++;
        c<K, V> cVar2 = this.g;
        if (cVar2 == null) {
            this.f136f = cVar;
            this.g = cVar;
            return cVar;
        }
        cVar2.h = cVar;
        cVar.i = cVar2;
        this.g = cVar;
        return cVar;
    }

    public V l(K k, V v) {
        c<K, V> cVarD = d(k);
        if (cVarD != null) {
            return cVarD.g;
        }
        j(k, v);
        return null;
    }

    public V n(K k) {
        c<K, V> cVarD = d(k);
        if (cVarD == null) {
            return null;
        }
        this.i--;
        if (!this.h.isEmpty()) {
            Iterator<f<K, V>> it = this.h.keySet().iterator();
            while (it.hasNext()) {
                it.next().e(cVarD);
            }
        }
        c<K, V> cVar = cVarD.i;
        if (cVar != null) {
            cVar.h = cVarD.h;
        } else {
            this.f136f = cVarD.h;
        }
        c<K, V> cVar2 = cVarD.h;
        if (cVar2 != null) {
            cVar2.i = cVar;
        } else {
            this.g = cVar;
        }
        cVarD.h = null;
        cVarD.i = null;
        return cVarD.g;
    }

    public int size() {
        return this.i;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("[");
        Iterator<Map.Entry<K, V>> it = iterator();
        while (it.hasNext()) {
            sb.append(it.next().toString());
            if (it.hasNext()) {
                sb.append(", ");
            }
        }
        sb.append("]");
        return sb.toString();
    }
}
