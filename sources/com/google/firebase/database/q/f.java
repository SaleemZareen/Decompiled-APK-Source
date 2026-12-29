package com.google.firebase.database.q;

/* JADX INFO: compiled from: com.google.firebase:firebase-database-collection@@17.0.1 */
/* JADX INFO: loaded from: classes.dex */
public class f<K, V> extends j<K, V> {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f8614e;

    f(K k, V v, h<K, V> hVar, h<K, V> hVar2) {
        super(k, v, hVar, hVar2);
        this.f8614e = -1;
    }

    @Override // com.google.firebase.database.q.h
    public boolean c() {
        return false;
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
        return new f(k, v, hVar, hVar2);
    }

    @Override // com.google.firebase.database.q.j
    protected h.a n() {
        return h.a.BLACK;
    }

    @Override // com.google.firebase.database.q.h
    public int size() {
        if (this.f8614e == -1) {
            this.f8614e = a().size() + 1 + d().size();
        }
        return this.f8614e;
    }

    @Override // com.google.firebase.database.q.j
    void u(h<K, V> hVar) {
        if (this.f8614e != -1) {
            throw new IllegalStateException("Can't set left after using size");
        }
        super.u(hVar);
    }
}
