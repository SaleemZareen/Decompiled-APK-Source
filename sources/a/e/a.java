package a.e;

import java.util.Collection;
import java.util.Map;
import java.util.Set;

/* JADX INFO: compiled from: ArrayMap.java */
/* JADX INFO: loaded from: classes.dex */
public class a<K, V> extends g<K, V> implements Map<K, V> {
    f<K, V> m;

    /* JADX INFO: renamed from: a.e.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: ArrayMap.java */
    class C0005a extends f<K, V> {
        C0005a() {
        }

        @Override // a.e.f
        protected void a() {
            a.this.clear();
        }

        @Override // a.e.f
        protected Object b(int i, int i2) {
            return a.this.g[(i << 1) + i2];
        }

        @Override // a.e.f
        protected Map<K, V> c() {
            return a.this;
        }

        @Override // a.e.f
        protected int d() {
            return a.this.h;
        }

        @Override // a.e.f
        protected int e(Object obj) {
            return a.this.f(obj);
        }

        @Override // a.e.f
        protected int f(Object obj) {
            return a.this.h(obj);
        }

        @Override // a.e.f
        protected void g(K k, V v) {
            a.this.put(k, v);
        }

        @Override // a.e.f
        protected void h(int i) {
            a.this.k(i);
        }

        @Override // a.e.f
        protected V i(int i, V v) {
            return a.this.l(i, v);
        }
    }

    public a() {
    }

    private f<K, V> n() {
        if (this.m == null) {
            this.m = new C0005a();
        }
        return this.m;
    }

    @Override // java.util.Map
    public Set<Map.Entry<K, V>> entrySet() {
        return n().l();
    }

    @Override // java.util.Map
    public Set<K> keySet() {
        return n().m();
    }

    public boolean o(Collection<?> collection) {
        return f.p(this, collection);
    }

    @Override // java.util.Map
    public void putAll(Map<? extends K, ? extends V> map) {
        c(this.h + map.size());
        for (Map.Entry<? extends K, ? extends V> entry : map.entrySet()) {
            put(entry.getKey(), entry.getValue());
        }
    }

    @Override // java.util.Map
    public Collection<V> values() {
        return n().n();
    }

    public a(int i) {
        super(i);
    }

    public a(g gVar) {
        super(gVar);
    }
}
