package com.google.firebase.database.q;

import java.util.Comparator;

/* JADX INFO: compiled from: com.google.firebase:firebase-database-collection@@17.0.1 */
/* JADX INFO: loaded from: classes.dex */
public abstract class j<K, V> implements h<K, V> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final K f8617a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final V f8618b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private h<K, V> f8619c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final h<K, V> f8620d;

    j(K k, V v, h<K, V> hVar, h<K, V> hVar2) {
        this.f8617a = k;
        this.f8618b = v;
        this.f8619c = hVar == null ? g.j() : hVar;
        this.f8620d = hVar2 == null ? g.j() : hVar2;
    }

    private j<K, V> j() {
        h<K, V> hVar = this.f8619c;
        h<K, V> hVarE = hVar.e(null, null, q(hVar), null, null);
        h<K, V> hVar2 = this.f8620d;
        return e(null, null, q(this), hVarE, hVar2.e(null, null, q(hVar2), null, null));
    }

    private j<K, V> m() {
        j<K, V> jVarS = (!this.f8620d.c() || this.f8619c.c()) ? this : s();
        if (jVarS.f8619c.c() && ((j) jVarS.f8619c).f8619c.c()) {
            jVarS = jVarS.t();
        }
        return (jVarS.f8619c.c() && jVarS.f8620d.c()) ? jVarS.j() : jVarS;
    }

    private j<K, V> o() {
        j<K, V> jVarJ = j();
        return jVarJ.d().a().c() ? jVarJ.l(null, null, null, ((j) jVarJ.d()).t()).s().j() : jVarJ;
    }

    private j<K, V> p() {
        j<K, V> jVarJ = j();
        return jVarJ.a().a().c() ? jVarJ.t().j() : jVarJ;
    }

    private static h.a q(h hVar) {
        return hVar.c() ? h.a.BLACK : h.a.RED;
    }

    private h<K, V> r() {
        if (this.f8619c.isEmpty()) {
            return g.j();
        }
        j<K, V> jVarO = (a().c() || a().a().c()) ? this : o();
        return jVarO.l(null, null, ((j) jVarO.f8619c).r(), null).m();
    }

    private j<K, V> s() {
        return (j) this.f8620d.e(null, null, n(), e(null, null, h.a.RED, null, ((j) this.f8620d).f8619c), null);
    }

    private j<K, V> t() {
        return (j) this.f8619c.e(null, null, n(), null, e(null, null, h.a.RED, ((j) this.f8619c).f8620d, null));
    }

    @Override // com.google.firebase.database.q.h
    public h<K, V> a() {
        return this.f8619c;
    }

    @Override // com.google.firebase.database.q.h
    public h<K, V> b(K k, V v, Comparator<K> comparator) {
        j<K, V> jVarL;
        int iCompare = comparator.compare(k, this.f8617a);
        if (iCompare < 0) {
            jVarL = l(null, null, this.f8619c.b(k, v, comparator), null);
        } else {
            jVarL = iCompare == 0 ? l(k, v, null, null) : l(null, null, null, this.f8620d.b(k, v, comparator));
        }
        return jVarL.m();
    }

    @Override // com.google.firebase.database.q.h
    public h<K, V> d() {
        return this.f8620d;
    }

    @Override // com.google.firebase.database.q.h
    public h<K, V> f(K k, Comparator<K> comparator) {
        j<K, V> jVarL;
        if (comparator.compare(k, this.f8617a) < 0) {
            j<K, V> jVarO = (this.f8619c.isEmpty() || this.f8619c.c() || ((j) this.f8619c).f8619c.c()) ? this : o();
            jVarL = jVarO.l(null, null, jVarO.f8619c.f(k, comparator), null);
        } else {
            j<K, V> jVarT = this.f8619c.c() ? t() : this;
            if (!jVarT.f8620d.isEmpty() && !jVarT.f8620d.c() && !((j) jVarT.f8620d).f8619c.c()) {
                jVarT = jVarT.p();
            }
            if (comparator.compare(k, jVarT.f8617a) == 0) {
                if (jVarT.f8620d.isEmpty()) {
                    return g.j();
                }
                h<K, V> hVarG = jVarT.f8620d.g();
                jVarT = jVarT.l(hVarG.getKey(), hVarG.getValue(), null, ((j) jVarT.f8620d).r());
            }
            jVarL = jVarT.l(null, null, null, jVarT.f8620d.f(k, comparator));
        }
        return jVarL.m();
    }

    @Override // com.google.firebase.database.q.h
    public h<K, V> g() {
        return this.f8619c.isEmpty() ? this : this.f8619c.g();
    }

    @Override // com.google.firebase.database.q.h
    public K getKey() {
        return this.f8617a;
    }

    @Override // com.google.firebase.database.q.h
    public V getValue() {
        return this.f8618b;
    }

    @Override // com.google.firebase.database.q.h
    public void h(h.b<K, V> bVar) {
        this.f8619c.h(bVar);
        bVar.a(this.f8617a, this.f8618b);
        this.f8620d.h(bVar);
    }

    @Override // com.google.firebase.database.q.h
    public h<K, V> i() {
        return this.f8620d.isEmpty() ? this : this.f8620d.i();
    }

    @Override // com.google.firebase.database.q.h
    public boolean isEmpty() {
        return false;
    }

    @Override // com.google.firebase.database.q.h
    /* JADX INFO: renamed from: k, reason: merged with bridge method [inline-methods] */
    public j<K, V> e(K k, V v, h.a aVar, h<K, V> hVar, h<K, V> hVar2) {
        if (k == null) {
            k = this.f8617a;
        }
        if (v == null) {
            v = this.f8618b;
        }
        if (hVar == null) {
            hVar = this.f8619c;
        }
        if (hVar2 == null) {
            hVar2 = this.f8620d;
        }
        return aVar == h.a.RED ? new i(k, v, hVar, hVar2) : new f(k, v, hVar, hVar2);
    }

    protected abstract j<K, V> l(K k, V v, h<K, V> hVar, h<K, V> hVar2);

    protected abstract h.a n();

    void u(h<K, V> hVar) {
        this.f8619c = hVar;
    }
}
