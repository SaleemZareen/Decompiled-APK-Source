package b.d.b.a.d;

import java.util.AbstractMap;
import java.util.AbstractSet;
import java.util.Iterator;
import java.util.Map;
import java.util.NoSuchElementException;
import java.util.Set;

/* JADX INFO: compiled from: ArrayMap.java */
/* JADX INFO: loaded from: classes.dex */
public class a<K, V> extends AbstractMap<K, V> implements Cloneable {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    int f2743f;
    private Object[] g;

    /* JADX INFO: renamed from: b.d.b.a.d.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: ArrayMap.java */
    final class C0097a implements Map.Entry<K, V> {

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private int f2744f;

        C0097a(int i) {
            this.f2744f = i;
        }

        @Override // java.util.Map.Entry
        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof Map.Entry)) {
                return false;
            }
            Map.Entry entry = (Map.Entry) obj;
            return w.a(getKey(), entry.getKey()) && w.a(getValue(), entry.getValue());
        }

        @Override // java.util.Map.Entry
        public K getKey() {
            return (K) a.this.h(this.f2744f);
        }

        @Override // java.util.Map.Entry
        public V getValue() {
            return (V) a.this.i(this.f2744f);
        }

        @Override // java.util.Map.Entry
        public int hashCode() {
            Object key = getKey();
            Object value = getValue();
            return (key != null ? key.hashCode() : 0) ^ (value != null ? value.hashCode() : 0);
        }

        @Override // java.util.Map.Entry
        public V setValue(V v) {
            return (V) a.this.m(this.f2744f, v);
        }
    }

    /* JADX INFO: compiled from: ArrayMap.java */
    final class b implements Iterator<Map.Entry<K, V>> {

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private boolean f2745f;
        private int g;

        b() {
        }

        @Override // java.util.Iterator
        /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
        public Map.Entry<K, V> next() {
            int i = this.g;
            a aVar = a.this;
            if (i == aVar.f2743f) {
                throw new NoSuchElementException();
            }
            this.g = i + 1;
            this.f2745f = false;
            return new C0097a(i);
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return this.g < a.this.f2743f;
        }

        @Override // java.util.Iterator
        public void remove() {
            int i = this.g - 1;
            if (this.f2745f || i < 0) {
                throw new IllegalArgumentException();
            }
            a.this.k(i);
            this.g--;
            this.f2745f = true;
        }
    }

    /* JADX INFO: compiled from: ArrayMap.java */
    final class c extends AbstractSet<Map.Entry<K, V>> {
        c() {
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
        public Iterator<Map.Entry<K, V>> iterator() {
            return new b();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public int size() {
            return a.this.f2743f;
        }
    }

    public static <K, V> a<K, V> c() {
        return new a<>();
    }

    private int e(Object obj) {
        int i = this.f2743f << 1;
        Object[] objArr = this.g;
        for (int i2 = 0; i2 < i; i2 += 2) {
            Object obj2 = objArr[i2];
            if (obj == null) {
                if (obj2 == null) {
                    return i2;
                }
            } else {
                if (obj.equals(obj2)) {
                    return i2;
                }
            }
        }
        return -2;
    }

    private V l(int i) {
        int i2 = this.f2743f << 1;
        if (i < 0 || i >= i2) {
            return null;
        }
        V vS = s(i + 1);
        Object[] objArr = this.g;
        int i3 = (i2 - i) - 2;
        if (i3 != 0) {
            System.arraycopy(objArr, i + 2, objArr, i, i3);
        }
        this.f2743f--;
        q(i2 - 2, null, null);
        return vS;
    }

    private void q(int i, K k, V v) {
        Object[] objArr = this.g;
        objArr[i] = k;
        objArr[i + 1] = v;
    }

    private void r(int i) {
        if (i == 0) {
            this.g = null;
            return;
        }
        int i2 = this.f2743f;
        Object[] objArr = this.g;
        if (i2 == 0 || i != objArr.length) {
            Object[] objArr2 = new Object[i];
            this.g = objArr2;
            if (i2 != 0) {
                System.arraycopy(objArr, 0, objArr2, 0, i2 << 1);
            }
        }
    }

    private V s(int i) {
        if (i < 0) {
            return null;
        }
        return (V) this.g[i];
    }

    @Override // java.util.AbstractMap
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public a<K, V> clone() {
        try {
            a<K, V> aVar = (a) super.clone();
            Object[] objArr = this.g;
            if (objArr != null) {
                int length = objArr.length;
                Object[] objArr2 = new Object[length];
                aVar.g = objArr2;
                System.arraycopy(objArr, 0, objArr2, 0, length);
            }
            return aVar;
        } catch (CloneNotSupportedException unused) {
            return null;
        }
    }

    @Override // java.util.AbstractMap, java.util.Map
    public void clear() {
        this.f2743f = 0;
        this.g = null;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final boolean containsKey(Object obj) {
        return -2 != e(obj);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final boolean containsValue(Object obj) {
        int i = this.f2743f << 1;
        Object[] objArr = this.g;
        for (int i2 = 1; i2 < i; i2 += 2) {
            Object obj2 = objArr[i2];
            if (obj == null) {
                if (obj2 == null) {
                    return true;
                }
            } else {
                if (obj.equals(obj2)) {
                    return true;
                }
            }
        }
        return false;
    }

    public final void d(int i) {
        if (i < 0) {
            throw new IndexOutOfBoundsException();
        }
        Object[] objArr = this.g;
        int i2 = i << 1;
        int length = objArr == null ? 0 : objArr.length;
        if (i2 > length) {
            int i3 = ((length / 2) * 3) + 1;
            if (i3 % 2 != 0) {
                i3++;
            }
            if (i3 >= i2) {
                i2 = i3;
            }
            r(i2);
        }
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Set<Map.Entry<K, V>> entrySet() {
        return new c();
    }

    public final int g(K k) {
        return e(k) >> 1;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final V get(Object obj) {
        return s(e(obj) + 1);
    }

    public final K h(int i) {
        if (i < 0 || i >= this.f2743f) {
            return null;
        }
        return (K) this.g[i << 1];
    }

    public final V i(int i) {
        if (i < 0 || i >= this.f2743f) {
            return null;
        }
        return s((i << 1) + 1);
    }

    public final V k(int i) {
        return l(i << 1);
    }

    public final V m(int i, V v) {
        int i2 = this.f2743f;
        if (i < 0 || i >= i2) {
            throw new IndexOutOfBoundsException();
        }
        int i3 = (i << 1) + 1;
        V vS = s(i3);
        this.g[i3] = v;
        return vS;
    }

    public final V p(int i, K k, V v) {
        if (i < 0) {
            throw new IndexOutOfBoundsException();
        }
        int i2 = i + 1;
        d(i2);
        int i3 = i << 1;
        V vS = s(i3 + 1);
        q(i3, k, v);
        if (i2 > this.f2743f) {
            this.f2743f = i2;
        }
        return vS;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final V put(K k, V v) {
        int iG = g(k);
        if (iG == -1) {
            iG = this.f2743f;
        }
        return p(iG, k, v);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final V remove(Object obj) {
        return l(e(obj));
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final int size() {
        return this.f2743f;
    }
}
