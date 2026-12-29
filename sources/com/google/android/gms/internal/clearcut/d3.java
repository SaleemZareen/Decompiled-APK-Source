package com.google.android.gms.internal.clearcut;

import java.lang.Comparable;
import java.util.AbstractMap;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.SortedMap;
import java.util.TreeMap;

/* JADX INFO: loaded from: classes.dex */
class d3<K extends Comparable<K>, V> extends AbstractMap<K, V> {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final int f5403f;
    private List<k3> g;
    private Map<K, V> h;
    private boolean i;
    private volatile m3 j;
    private Map<K, V> k;
    private volatile g3 l;

    private d3(int i) {
        this.f5403f = i;
        this.g = Collections.emptyList();
        this.h = Collections.emptyMap();
        this.k = Collections.emptyMap();
    }

    /* synthetic */ d3(int i, e3 e3Var) {
        this(i);
    }

    private final int b(K k) {
        int size = this.g.size() - 1;
        if (size >= 0) {
            int iCompareTo = k.compareTo((Comparable) this.g.get(size).getKey());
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
            int iCompareTo2 = k.compareTo((Comparable) this.g.get(i2).getKey());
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

    static <FieldDescriptorType extends y0<FieldDescriptorType>> d3<FieldDescriptorType, Object> f(int i) {
        return new e3(i);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final V h(int i) {
        o();
        V v = (V) this.g.remove(i).getValue();
        if (!this.h.isEmpty()) {
            Iterator<Map.Entry<K, V>> it = p().entrySet().iterator();
            this.g.add(new k3(this, it.next()));
            it.remove();
        }
        return v;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void o() {
        if (this.i) {
            throw new UnsupportedOperationException();
        }
    }

    private final SortedMap<K, V> p() {
        o();
        if (this.h.isEmpty() && !(this.h instanceof TreeMap)) {
            TreeMap treeMap = new TreeMap();
            this.h = treeMap;
            this.k = treeMap.descendingMap();
        }
        return (SortedMap) this.h;
    }

    public final boolean a() {
        return this.i;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public void clear() {
        o();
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
        return b(comparable) >= 0 || this.h.containsKey(comparable);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.util.AbstractMap, java.util.Map
    /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
    public final V put(K k, V v) {
        o();
        int iB = b(k);
        if (iB >= 0) {
            return (V) this.g.get(iB).setValue(v);
        }
        o();
        if (this.g.isEmpty() && !(this.g instanceof ArrayList)) {
            this.g = new ArrayList(this.f5403f);
        }
        int i = -(iB + 1);
        if (i >= this.f5403f) {
            return p().put(k, v);
        }
        int size = this.g.size();
        int i2 = this.f5403f;
        if (size == i2) {
            k3 k3VarRemove = this.g.remove(i2 - 1);
            p().put((Comparable) k3VarRemove.getKey(), k3VarRemove.getValue());
        }
        this.g.add(i, new k3(this, k, v));
        return null;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public Set<Map.Entry<K, V>> entrySet() {
        if (this.j == null) {
            this.j = new m3(this, null);
        }
        return this.j;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof d3)) {
            return super.equals(obj);
        }
        d3 d3Var = (d3) obj;
        int size = size();
        if (size != d3Var.size()) {
            return false;
        }
        int iL = l();
        if (iL != d3Var.l()) {
            return entrySet().equals(d3Var.entrySet());
        }
        for (int i = 0; i < iL; i++) {
            if (!g(i).equals(d3Var.g(i))) {
                return false;
            }
        }
        if (iL != size) {
            return this.h.equals(d3Var.h);
        }
        return true;
    }

    public final Map.Entry<K, V> g(int i) {
        return this.g.get(i);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public V get(Object obj) {
        Comparable comparable = (Comparable) obj;
        int iB = b(comparable);
        return iB >= 0 ? (V) this.g.get(iB).getValue() : this.h.get(comparable);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public int hashCode() {
        int iL = l();
        int iHashCode = 0;
        for (int i = 0; i < iL; i++) {
            iHashCode += this.g.get(i).hashCode();
        }
        return this.h.size() > 0 ? iHashCode + this.h.hashCode() : iHashCode;
    }

    public final int l() {
        return this.g.size();
    }

    public final Iterable<Map.Entry<K, V>> m() {
        return this.h.isEmpty() ? h3.a() : this.h.entrySet();
    }

    final Set<Map.Entry<K, V>> n() {
        if (this.l == null) {
            this.l = new g3(this, null);
        }
        return this.l;
    }

    public void q() {
        if (this.i) {
            return;
        }
        this.h = this.h.isEmpty() ? Collections.emptyMap() : Collections.unmodifiableMap(this.h);
        this.k = this.k.isEmpty() ? Collections.emptyMap() : Collections.unmodifiableMap(this.k);
        this.i = true;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public V remove(Object obj) {
        o();
        Comparable comparable = (Comparable) obj;
        int iB = b(comparable);
        if (iB >= 0) {
            return h(iB);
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
}
