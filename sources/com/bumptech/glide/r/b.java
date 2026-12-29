package com.bumptech.glide.r;

/* JADX INFO: compiled from: CachedHashCodeArrayMap.java */
/* JADX INFO: loaded from: classes.dex */
public final class b<K, V> extends a.e.a<K, V> {
    private int n;

    @Override // a.e.g, java.util.Map
    public void clear() {
        this.n = 0;
        super.clear();
    }

    @Override // a.e.g, java.util.Map
    public int hashCode() {
        if (this.n == 0) {
            this.n = super.hashCode();
        }
        return this.n;
    }

    @Override // a.e.g
    public void j(a.e.g<? extends K, ? extends V> gVar) {
        this.n = 0;
        super.j(gVar);
    }

    @Override // a.e.g
    public V k(int i) {
        this.n = 0;
        return (V) super.k(i);
    }

    @Override // a.e.g
    public V l(int i, V v) {
        this.n = 0;
        return (V) super.l(i, v);
    }

    @Override // a.e.g, java.util.Map
    public V put(K k, V v) {
        this.n = 0;
        return (V) super.put(k, v);
    }
}
