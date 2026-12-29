package com.google.common.collect;

import java.util.Map;

/* JADX INFO: compiled from: AbstractMapEntry.java */
/* JADX INFO: loaded from: classes.dex */
abstract class b<K, V> implements Map.Entry<K, V> {
    b() {
    }

    @Override // java.util.Map.Entry
    public abstract K getKey();

    @Override // java.util.Map.Entry
    public abstract V getValue();

    public String toString() {
        return getKey() + "=" + getValue();
    }
}
