package a.b.a.b;

import java.util.HashMap;
import java.util.Map;

/* JADX INFO: compiled from: FastSafeIterableMap.java */
/* JADX INFO: loaded from: classes.dex */
public class a<K, V> extends b<K, V> {
    private HashMap<K, b.c<K, V>> j = new HashMap<>();

    public boolean contains(K k) {
        return this.j.containsKey(k);
    }

    @Override // a.b.a.b.b
    protected b.c<K, V> d(K k) {
        return this.j.get(k);
    }

    @Override // a.b.a.b.b
    public V l(K k, V v) {
        b.c<K, V> cVarD = d(k);
        if (cVarD != null) {
            return cVarD.g;
        }
        this.j.put(k, j(k, v));
        return null;
    }

    @Override // a.b.a.b.b
    public V n(K k) {
        V v = (V) super.n(k);
        this.j.remove(k);
        return v;
    }

    public Map.Entry<K, V> o(K k) {
        if (contains(k)) {
            return this.j.get(k).i;
        }
        return null;
    }
}
