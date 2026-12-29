package com.google.firebase.database.q;

/* JADX INFO: compiled from: com.google.firebase:firebase-database-collection@@17.0.1 */
/* JADX INFO: loaded from: classes.dex */
public class i<K, V> extends j<K, V> {
    i(K k, V v) {
        super(k, v, g.j(), g.j());
    }

    @Override // com.google.firebase.database.q.h
    public boolean c() {
        return true;
    }

    @Override // com.google.firebase.database.q.j
    protected j<K, V> l(K k, V v, h<K, V> hVar, h<K, V> hVar2) {
        if (k == null) {
            k = getKey();
        }
        if (v == null) {
            v = getValue();
        }
        if (hVar == null) {
            hVar = a();
        }
        if (hVar2 == null) {
            hVar2 = d();
        }
        return new i(k, v, hVar, hVar2);
    }

    @Override // com.google.firebase.database.q.j
    protected h.a n() {
        return h.a.RED;
    }

    @Override // com.google.firebase.database.q.h
    public int size() {
        return a().size() + 1 + d().size();
    }

    i(K k, V v, h<K, V> hVar, h<K, V> hVar2) {
        super(k, v, hVar, hVar2);
    }
}
