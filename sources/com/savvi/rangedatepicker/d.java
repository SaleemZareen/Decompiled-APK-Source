package com.savvi.rangedatepicker;

import java.util.LinkedHashMap;
import java.util.Map;

/* JADX INFO: compiled from: IndexedLinkedHashMap.java */
/* JADX INFO: loaded from: classes2.dex */
class d<K, V> extends LinkedHashMap<K, V> {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final Map<Integer, K> f11307f = new LinkedHashMap();
    private final Map<K, Integer> g = new LinkedHashMap();
    private int h = 0;

    d() {
    }

    int a(K k) {
        return this.g.get(k).intValue();
    }

    V c(int i) {
        return get(this.f11307f.get(Integer.valueOf(i)));
    }

    @Override // java.util.LinkedHashMap, java.util.HashMap, java.util.AbstractMap, java.util.Map
    public void clear() {
        super.clear();
        this.h = 0;
        this.f11307f.clear();
        this.g.clear();
    }

    @Override // java.util.HashMap, java.util.AbstractMap, java.util.Map
    public V put(K k, V v) {
        this.f11307f.put(Integer.valueOf(this.h), k);
        this.g.put(k, Integer.valueOf(this.h));
        this.h++;
        return (V) super.put(k, v);
    }

    @Override // java.util.HashMap, java.util.AbstractMap, java.util.Map
    public V remove(Object obj) {
        throw new UnsupportedOperationException("IndexedLinkedHashMap is put/clear only");
    }
}
