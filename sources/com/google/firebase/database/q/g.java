package com.google.firebase.database.q;

import java.util.Comparator;

/* JADX INFO: compiled from: com.google.firebase:firebase-database-collection@@17.0.1 */
/* JADX INFO: loaded from: classes.dex */
public class g<K, V> implements h<K, V> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final g f8615a = new g();

    private g() {
    }

    public static <K, V> g<K, V> j() {
        return f8615a;
    }

    @Override // com.google.firebase.database.q.h
    public h<K, V> a() {
        return this;
    }

    @Override // com.google.firebase.database.q.h
    public h<K, V> b(K k, V v, Comparator<K> comparator) {
        return new i(k, v);
    }

    @Override // com.google.firebase.database.q.h
    public boolean c() {
        return false;
    }

    @Override // com.google.firebase.database.q.h
    public h<K, V> d() {
        return this;
    }

    @Override // com.google.firebase.database.q.h
    public h<K, V> e(K k, V v, h.a aVar, h<K, V> hVar, h<K, V> hVar2) {
        return this;
    }

    @Override // com.google.firebase.database.q.h
    public h<K, V> f(K k, Comparator<K> comparator) {
        return this;
    }

    @Override // com.google.firebase.database.q.h
    public h<K, V> g() {
        return this;
    }

    @Override // com.google.firebase.database.q.h
    public K getKey() {
        return null;
    }

    @Override // com.google.firebase.database.q.h
    public V getValue() {
        return null;
    }

    @Override // com.google.firebase.database.q.h
    public void h(h.b<K, V> bVar) {
    }

    @Override // com.google.firebase.database.q.h
    public h<K, V> i() {
        return this;
    }

    @Override // com.google.firebase.database.q.h
    public boolean isEmpty() {
        return true;
    }

    @Override // com.google.firebase.database.q.h
    public int size() {
        return 0;
    }
}
