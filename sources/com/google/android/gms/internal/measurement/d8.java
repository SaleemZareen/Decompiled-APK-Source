package com.google.android.gms.internal.measurement;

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

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-base@@18.0.2 */
/* JADX INFO: loaded from: classes.dex */
class d8<K extends Comparable<K>, V> extends AbstractMap<K, V> {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final int f6306f;
    private boolean i;
    private volatile c8 j;
    private List<a8> g = Collections.emptyList();
    private Map<K, V> h = Collections.emptyMap();
    private Map<K, V> k = Collections.emptyMap();

    /* JADX INFO: Access modifiers changed from: private */
    public final V k(int i) {
        m();
        V v = (V) this.g.remove(i).getValue();
        if (!this.h.isEmpty()) {
            Iterator<Map.Entry<K, V>> it = n().entrySet().iterator();
            List<a8> list = this.g;
            Map.Entry<K, V> next = it.next();
            list.add(new a8(this, next.getKey(), next.getValue()));
            it.remove();
        }
        return v;
    }

    private final int l(K k) {
        int size = this.g.size() - 1;
        int i = 0;
        if (size >= 0) {
            int iCompareTo = k.compareTo(this.g.get(size).a());
            if (iCompareTo > 0) {
                return -(size + 2);
            }
            if (iCompareTo == 0) {
                return size;
            }
        }
        while (i <= size) {
            int i2 = (i + size) / 2;
            int iCompareTo2 = k.compareTo(this.g.get(i2).a());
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
    public final void m() {
        if (this.i) {
            throw new UnsupportedOperationException();
        }
    }

    private final SortedMap<K, V> n() {
        m();
        if (this.h.isEmpty() && !(this.h instanceof TreeMap)) {
            TreeMap treeMap = new TreeMap();
            this.h = treeMap;
            this.k = treeMap.descendingMap();
        }
        return (SortedMap) this.h;
    }

    public void a() {
        if (this.i) {
            return;
        }
        this.h = this.h.isEmpty() ? Collections.emptyMap() : Collections.unmodifiableMap(this.h);
        this.k = this.k.isEmpty() ? Collections.emptyMap() : Collections.unmodifiableMap(this.k);
        this.i = true;
    }

    public final boolean b() {
        return this.i;
    }

    public final int c() {
        return this.g.size();
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final void clear() {
        m();
        if (!this.g.isEmpty()) {
            this.g.clear();
        }
        if (this.h.isEmpty()) {
            return;
        }
        this.h.clear();
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final boolean containsKey(Object obj) {
        Comparable comparable = (Comparable) obj;
        return l(comparable) >= 0 || this.h.containsKey(comparable);
    }

    public final Map.Entry<K, V> d(int i) {
        return this.g.get(i);
    }

    public final Iterable<Map.Entry<K, V>> e() {
        return this.h.isEmpty() ? z7.a() : this.h.entrySet();
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Set<Map.Entry<K, V>> entrySet() {
        if (this.j == null) {
            this.j = new c8(this, null);
        }
        return this.j;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof d8)) {
            return super.equals(obj);
        }
        d8 d8Var = (d8) obj;
        int size = size();
        if (size != d8Var.size()) {
            return false;
        }
        int iC = c();
        if (iC != d8Var.c()) {
            return entrySet().equals(d8Var.entrySet());
        }
        for (int i = 0; i < iC; i++) {
            if (!d(i).equals(d8Var.d(i))) {
                return false;
            }
        }
        if (iC != size) {
            return this.h.equals(d8Var.h);
        }
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.util.AbstractMap, java.util.Map
    /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
    public final V put(K k, V v) {
        m();
        int iL = l(k);
        if (iL >= 0) {
            return (V) this.g.get(iL).setValue(v);
        }
        m();
        if (this.g.isEmpty() && !(this.g instanceof ArrayList)) {
            this.g = new ArrayList(this.f6306f);
        }
        int i = -(iL + 1);
        if (i >= this.f6306f) {
            return n().put(k, v);
        }
        int size = this.g.size();
        int i2 = this.f6306f;
        if (size == i2) {
            a8 a8VarRemove = this.g.remove(i2 - 1);
            n().put(a8VarRemove.a(), a8VarRemove.getValue());
        }
        this.g.add(i, new a8(this, k, v));
        return null;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final V get(Object obj) {
        Comparable comparable = (Comparable) obj;
        int iL = l(comparable);
        return iL >= 0 ? (V) this.g.get(iL).getValue() : this.h.get(comparable);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final int hashCode() {
        int iC = c();
        int iHashCode = 0;
        for (int i = 0; i < iC; i++) {
            iHashCode += this.g.get(i).hashCode();
        }
        return this.h.size() > 0 ? iHashCode + this.h.hashCode() : iHashCode;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final V remove(Object obj) {
        m();
        Comparable comparable = (Comparable) obj;
        int iL = l(comparable);
        if (iL >= 0) {
            return k(iL);
        }
        if (this.h.isEmpty()) {
            return null;
        }
        return this.h.remove(comparable);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final int size() {
        return this.g.size() + this.h.size();
    }
}
