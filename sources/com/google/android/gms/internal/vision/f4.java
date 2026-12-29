package com.google.android.gms.internal.vision;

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

/* JADX INFO: compiled from: com.google.android.gms:play-services-vision-common@@19.1.3 */
/* JADX INFO: loaded from: classes.dex */
class f4<K extends Comparable<K>, V> extends AbstractMap<K, V> {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final int f6568f;
    private List<k4> g;
    private Map<K, V> h;
    private boolean i;
    private volatile m4 j;
    private Map<K, V> k;
    private volatile g4 l;

    private f4(int i) {
        this.f6568f = i;
        this.g = Collections.emptyList();
        this.h = Collections.emptyMap();
        this.k = Collections.emptyMap();
    }

    private final int a(K k) {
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

    static <FieldDescriptorType extends x1<FieldDescriptorType>> f4<FieldDescriptorType, Object> b(int i) {
        return new e4(i);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final V k(int i) {
        p();
        V v = (V) this.g.remove(i).getValue();
        if (!this.h.isEmpty()) {
            Iterator<Map.Entry<K, V>> it = q().entrySet().iterator();
            this.g.add(new k4(this, it.next()));
            it.remove();
        }
        return v;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void p() {
        if (this.i) {
            throw new UnsupportedOperationException();
        }
    }

    private final SortedMap<K, V> q() {
        p();
        if (this.h.isEmpty() && !(this.h instanceof TreeMap)) {
            TreeMap treeMap = new TreeMap();
            this.h = treeMap;
            this.k = treeMap.descendingMap();
        }
        return (SortedMap) this.h;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public void clear() {
        p();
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
        return a(comparable) >= 0 || this.h.containsKey(comparable);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.util.AbstractMap, java.util.Map
    /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
    public final V put(K k, V v) {
        p();
        int iA = a(k);
        if (iA >= 0) {
            return (V) this.g.get(iA).setValue(v);
        }
        p();
        if (this.g.isEmpty() && !(this.g instanceof ArrayList)) {
            this.g = new ArrayList(this.f6568f);
        }
        int i = -(iA + 1);
        if (i >= this.f6568f) {
            return q().put(k, v);
        }
        int size = this.g.size();
        int i2 = this.f6568f;
        if (size == i2) {
            k4 k4VarRemove = this.g.remove(i2 - 1);
            q().put((Comparable) k4VarRemove.getKey(), k4VarRemove.getValue());
        }
        this.g.add(i, new k4(this, k, v));
        return null;
    }

    public void e() {
        if (this.i) {
            return;
        }
        this.h = this.h.isEmpty() ? Collections.emptyMap() : Collections.unmodifiableMap(this.h);
        this.k = this.k.isEmpty() ? Collections.emptyMap() : Collections.unmodifiableMap(this.k);
        this.i = true;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public Set<Map.Entry<K, V>> entrySet() {
        if (this.j == null) {
            this.j = new m4(this, null);
        }
        return this.j;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof f4)) {
            return super.equals(obj);
        }
        f4 f4Var = (f4) obj;
        int size = size();
        if (size != f4Var.size()) {
            return false;
        }
        int iJ = j();
        if (iJ != f4Var.j()) {
            return entrySet().equals(f4Var.entrySet());
        }
        for (int i = 0; i < iJ; i++) {
            if (!h(i).equals(f4Var.h(i))) {
                return false;
            }
        }
        if (iJ != size) {
            return this.h.equals(f4Var.h);
        }
        return true;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public V get(Object obj) {
        Comparable comparable = (Comparable) obj;
        int iA = a(comparable);
        return iA >= 0 ? (V) this.g.get(iA).getValue() : this.h.get(comparable);
    }

    public final Map.Entry<K, V> h(int i) {
        return this.g.get(i);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public int hashCode() {
        int iJ = j();
        int iHashCode = 0;
        for (int i = 0; i < iJ; i++) {
            iHashCode += this.g.get(i).hashCode();
        }
        return this.h.size() > 0 ? iHashCode + this.h.hashCode() : iHashCode;
    }

    public final boolean i() {
        return this.i;
    }

    public final int j() {
        return this.g.size();
    }

    public final Iterable<Map.Entry<K, V>> m() {
        return this.h.isEmpty() ? j4.a() : this.h.entrySet();
    }

    final Set<Map.Entry<K, V>> o() {
        if (this.l == null) {
            this.l = new g4(this, null);
        }
        return this.l;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public V remove(Object obj) {
        p();
        Comparable comparable = (Comparable) obj;
        int iA = a(comparable);
        if (iA >= 0) {
            return k(iA);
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

    /* synthetic */ f4(int i, e4 e4Var) {
        this(i);
    }
}
