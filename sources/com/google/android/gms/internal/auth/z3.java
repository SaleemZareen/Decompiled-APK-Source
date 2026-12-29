package com.google.android.gms.internal.auth;

import java.util.AbstractMap;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.SortedMap;
import java.util.TreeMap;

/* JADX INFO: compiled from: com.google.android.gms:play-services-auth-base@@18.0.4 */
/* JADX INFO: loaded from: classes.dex */
class z3 extends AbstractMap {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final int f5373f;
    private boolean i;
    private volatile x3 j;
    private List g = Collections.emptyList();
    private Map h = Collections.emptyMap();
    private Map k = Collections.emptyMap();

    private final int k(Comparable comparable) {
        int size = this.g.size() - 1;
        int i = 0;
        if (size >= 0) {
            int iCompareTo = comparable.compareTo(((t3) this.g.get(size)).a());
            if (iCompareTo > 0) {
                return -(size + 2);
            }
            if (iCompareTo == 0) {
                return size;
            }
        }
        while (i <= size) {
            int i2 = (i + size) / 2;
            int iCompareTo2 = comparable.compareTo(((t3) this.g.get(i2)).a());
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
    public final Object l(int i) {
        n();
        Object value = ((t3) this.g.remove(i)).getValue();
        if (!this.h.isEmpty()) {
            Iterator it = m().entrySet().iterator();
            List list = this.g;
            Map.Entry entry = (Map.Entry) it.next();
            list.add(new t3(this, (Comparable) entry.getKey(), entry.getValue()));
            it.remove();
        }
        return value;
    }

    private final SortedMap m() {
        n();
        if (this.h.isEmpty() && !(this.h instanceof TreeMap)) {
            TreeMap treeMap = new TreeMap();
            this.h = treeMap;
            this.k = treeMap.descendingMap();
        }
        return (SortedMap) this.h;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void n() {
        if (this.i) {
            throw new UnsupportedOperationException();
        }
    }

    public void a() {
        if (this.i) {
            return;
        }
        this.h = this.h.isEmpty() ? Collections.emptyMap() : Collections.unmodifiableMap(this.h);
        this.k = this.k.isEmpty() ? Collections.emptyMap() : Collections.unmodifiableMap(this.k);
        this.i = true;
    }

    public final int b() {
        return this.g.size();
    }

    public final Iterable c() {
        return this.h.isEmpty() ? s3.a() : this.h.entrySet();
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final void clear() {
        n();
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
        return k(comparable) >= 0 || this.h.containsKey(comparable);
    }

    @Override // java.util.AbstractMap, java.util.Map
    /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
    public final Object put(Comparable comparable, Object obj) {
        n();
        int iK = k(comparable);
        if (iK >= 0) {
            return ((t3) this.g.get(iK)).setValue(obj);
        }
        n();
        if (this.g.isEmpty() && !(this.g instanceof ArrayList)) {
            this.g = new ArrayList(this.f5373f);
        }
        int i = -(iK + 1);
        if (i >= this.f5373f) {
            return m().put(comparable, obj);
        }
        int size = this.g.size();
        int i2 = this.f5373f;
        if (size == i2) {
            t3 t3Var = (t3) this.g.remove(i2 - 1);
            m().put(t3Var.a(), t3Var.getValue());
        }
        this.g.add(i, new t3(this, comparable, obj));
        return null;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Set entrySet() {
        if (this.j == null) {
            this.j = new x3(this, null);
        }
        return this.j;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof z3)) {
            return super.equals(obj);
        }
        z3 z3Var = (z3) obj;
        int size = size();
        if (size != z3Var.size()) {
            return false;
        }
        int iB = b();
        if (iB != z3Var.b()) {
            return entrySet().equals(z3Var.entrySet());
        }
        for (int i = 0; i < iB; i++) {
            if (!g(i).equals(z3Var.g(i))) {
                return false;
            }
        }
        if (iB != size) {
            return this.h.equals(z3Var.h);
        }
        return true;
    }

    public final Map.Entry g(int i) {
        return (Map.Entry) this.g.get(i);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Object get(Object obj) {
        Comparable comparable = (Comparable) obj;
        int iK = k(comparable);
        return iK >= 0 ? ((t3) this.g.get(iK)).getValue() : this.h.get(comparable);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final int hashCode() {
        int iB = b();
        int iHashCode = 0;
        for (int i = 0; i < iB; i++) {
            iHashCode += ((t3) this.g.get(i)).hashCode();
        }
        return this.h.size() > 0 ? iHashCode + this.h.hashCode() : iHashCode;
    }

    public final boolean j() {
        return this.i;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Object remove(Object obj) {
        n();
        Comparable comparable = (Comparable) obj;
        int iK = k(comparable);
        if (iK >= 0) {
            return l(iK);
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
