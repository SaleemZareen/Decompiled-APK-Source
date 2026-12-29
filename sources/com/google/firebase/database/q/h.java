package com.google.firebase.database.q;

import java.util.Comparator;

/* JADX INFO: compiled from: com.google.firebase:firebase-database-collection@@17.0.1 */
/* JADX INFO: loaded from: classes.dex */
public interface h<K, V> {

    /* JADX INFO: compiled from: com.google.firebase:firebase-database-collection@@17.0.1 */
    public enum a {
        RED,
        BLACK
    }

    /* JADX WARN: Unexpected interfaces in signature: [java.lang.Object<K, V>] */
    /* JADX INFO: compiled from: com.google.firebase:firebase-database-collection@@17.0.1 */
    public static abstract class b<K, V> {
        public abstract void a(K k, V v);
    }

    h<K, V> a();

    h<K, V> b(K k, V v, Comparator<K> comparator);

    boolean c();

    h<K, V> d();

    h<K, V> e(K k, V v, a aVar, h<K, V> hVar, h<K, V> hVar2);

    h<K, V> f(K k, Comparator<K> comparator);

    h<K, V> g();

    K getKey();

    V getValue();

    void h(b<K, V> bVar);

    h<K, V> i();

    boolean isEmpty();

    int size();
}
