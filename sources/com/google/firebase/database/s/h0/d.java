package com.google.firebase.database.s.h0;

import java.util.AbstractMap;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: ImmutableTree.java */
/* JADX INFO: loaded from: classes.dex */
public final class d<T> implements Iterable<Map.Entry<com.google.firebase.database.s.l, T>> {
    private static final com.google.firebase.database.q.c h;
    private static final d i;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final T f8804f;
    private final com.google.firebase.database.q.c<com.google.firebase.database.u.b, d<T>> g;

    /* JADX INFO: compiled from: ImmutableTree.java */
    class a implements c<T, Void> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ ArrayList f8805a;

        a(d dVar, ArrayList arrayList) {
            this.f8805a = arrayList;
        }

        @Override // com.google.firebase.database.s.h0.d.c
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public Void a(com.google.firebase.database.s.l lVar, T t, Void r3) {
            this.f8805a.add(t);
            return null;
        }
    }

    /* JADX INFO: compiled from: ImmutableTree.java */
    class b implements c<T, Void> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ List f8806a;

        b(d dVar, List list) {
            this.f8806a = list;
        }

        @Override // com.google.firebase.database.s.h0.d.c
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public Void a(com.google.firebase.database.s.l lVar, T t, Void r4) {
            this.f8806a.add(new AbstractMap.SimpleImmutableEntry(lVar, t));
            return null;
        }
    }

    /* JADX INFO: compiled from: ImmutableTree.java */
    public interface c<T, R> {
        R a(com.google.firebase.database.s.l lVar, T t, R r);
    }

    static {
        com.google.firebase.database.q.c cVarB = com.google.firebase.database.q.c.a.b(com.google.firebase.database.q.l.b(com.google.firebase.database.u.b.class));
        h = cVarB;
        i = new d(null, cVarB);
    }

    public d(T t, com.google.firebase.database.q.c<com.google.firebase.database.u.b, d<T>> cVar) {
        this.f8804f = t;
        this.g = cVar;
    }

    public static <V> d<V> c() {
        return i;
    }

    private <R> R f(com.google.firebase.database.s.l lVar, c<? super T, R> cVar, R r) {
        for (Map.Entry<com.google.firebase.database.u.b, d<T>> entry : this.g) {
            r = (R) entry.getValue().f(lVar.N(entry.getKey()), cVar, r);
        }
        Object obj = this.f8804f;
        return obj != null ? cVar.a(lVar, obj, r) : r;
    }

    public d<T> A(com.google.firebase.database.s.l lVar, d<T> dVar) {
        if (lVar.isEmpty()) {
            return dVar;
        }
        com.google.firebase.database.u.b bVarU = lVar.U();
        d<T> dVarC = this.g.c(bVarU);
        if (dVarC == null) {
            dVarC = c();
        }
        d<T> dVarA = dVarC.A(lVar.X(), dVar);
        return new d<>(this.f8804f, dVarA.isEmpty() ? this.g.o(bVarU) : this.g.n(bVarU, dVarA));
    }

    public d<T> B(com.google.firebase.database.s.l lVar) {
        if (lVar.isEmpty()) {
            return this;
        }
        d<T> dVarC = this.g.c(lVar.U());
        return dVarC != null ? dVarC.B(lVar.X()) : c();
    }

    public Collection<T> C() {
        ArrayList arrayList = new ArrayList();
        l(new a(this, arrayList));
        return arrayList;
    }

    public boolean b(i<? super T> iVar) {
        T t = this.f8804f;
        if (t != null && iVar.a(t)) {
            return true;
        }
        Iterator<Map.Entry<com.google.firebase.database.u.b, d<T>>> it = this.g.iterator();
        while (it.hasNext()) {
            if (it.next().getValue().b(iVar)) {
                return true;
            }
        }
        return false;
    }

    public com.google.firebase.database.s.l d(com.google.firebase.database.s.l lVar, i<? super T> iVar) {
        com.google.firebase.database.u.b bVarU;
        d<T> dVarC;
        com.google.firebase.database.s.l lVarD;
        T t = this.f8804f;
        if (t != null && iVar.a(t)) {
            return com.google.firebase.database.s.l.S();
        }
        if (lVar.isEmpty() || (dVarC = this.g.c((bVarU = lVar.U()))) == null || (lVarD = dVarC.d(lVar.X(), iVar)) == null) {
            return null;
        }
        return new com.google.firebase.database.s.l(bVarU).M(lVarD);
    }

    public com.google.firebase.database.s.l e(com.google.firebase.database.s.l lVar) {
        return d(lVar, i.f8813a);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || d.class != obj.getClass()) {
            return false;
        }
        d dVar = (d) obj;
        com.google.firebase.database.q.c<com.google.firebase.database.u.b, d<T>> cVar = this.g;
        if (cVar == null ? dVar.g != null : !cVar.equals(dVar.g)) {
            return false;
        }
        T t = this.f8804f;
        T t2 = dVar.f8804f;
        return t == null ? t2 == null : t.equals(t2);
    }

    public T getValue() {
        return this.f8804f;
    }

    public int hashCode() {
        T t = this.f8804f;
        int iHashCode = (t != null ? t.hashCode() : 0) * 31;
        com.google.firebase.database.q.c<com.google.firebase.database.u.b, d<T>> cVar = this.g;
        return iHashCode + (cVar != null ? cVar.hashCode() : 0);
    }

    public boolean isEmpty() {
        return this.f8804f == null && this.g.isEmpty();
    }

    @Override // java.lang.Iterable
    public Iterator<Map.Entry<com.google.firebase.database.s.l, T>> iterator() {
        ArrayList arrayList = new ArrayList();
        l(new b(this, arrayList));
        return arrayList.iterator();
    }

    public <R> R j(R r, c<? super T, R> cVar) {
        return (R) f(com.google.firebase.database.s.l.S(), cVar, r);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void l(c<T, Void> cVar) {
        f(com.google.firebase.database.s.l.S(), cVar, null);
    }

    public T n(com.google.firebase.database.s.l lVar) {
        if (lVar.isEmpty()) {
            return this.f8804f;
        }
        d<T> dVarC = this.g.c(lVar.U());
        if (dVarC != null) {
            return dVarC.n(lVar.X());
        }
        return null;
    }

    public d<T> o(com.google.firebase.database.u.b bVar) {
        d<T> dVarC = this.g.c(bVar);
        return dVarC != null ? dVarC : c();
    }

    public com.google.firebase.database.q.c<com.google.firebase.database.u.b, d<T>> q() {
        return this.g;
    }

    public T r(com.google.firebase.database.s.l lVar) {
        return t(lVar, i.f8813a);
    }

    public T t(com.google.firebase.database.s.l lVar, i<? super T> iVar) {
        T t = this.f8804f;
        T t2 = (t == null || !iVar.a(t)) ? null : this.f8804f;
        Iterator<com.google.firebase.database.u.b> it = lVar.iterator();
        d<T> dVarC = this;
        while (it.hasNext()) {
            dVarC = dVarC.g.c(it.next());
            if (dVarC == null) {
                return t2;
            }
            T t3 = dVarC.f8804f;
            if (t3 != null && iVar.a(t3)) {
                t2 = dVarC.f8804f;
            }
        }
        return t2;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("ImmutableTree { value=");
        sb.append(getValue());
        sb.append(", children={");
        for (Map.Entry<com.google.firebase.database.u.b, d<T>> entry : this.g) {
            sb.append(entry.getKey().g());
            sb.append("=");
            sb.append(entry.getValue());
        }
        sb.append("} }");
        return sb.toString();
    }

    public d<T> w(com.google.firebase.database.s.l lVar) {
        if (lVar.isEmpty()) {
            return this.g.isEmpty() ? c() : new d<>(null, this.g);
        }
        com.google.firebase.database.u.b bVarU = lVar.U();
        d<T> dVarC = this.g.c(bVarU);
        if (dVarC == null) {
            return this;
        }
        d<T> dVarW = dVarC.w(lVar.X());
        com.google.firebase.database.q.c<com.google.firebase.database.u.b, d<T>> cVarO = dVarW.isEmpty() ? this.g.o(bVarU) : this.g.n(bVarU, dVarW);
        return (this.f8804f == null && cVarO.isEmpty()) ? c() : new d<>(this.f8804f, cVarO);
    }

    public T x(com.google.firebase.database.s.l lVar, i<? super T> iVar) {
        T t = this.f8804f;
        if (t != null && iVar.a(t)) {
            return this.f8804f;
        }
        Iterator<com.google.firebase.database.u.b> it = lVar.iterator();
        d<T> dVarC = this;
        while (it.hasNext()) {
            dVarC = dVarC.g.c(it.next());
            if (dVarC == null) {
                return null;
            }
            T t2 = dVarC.f8804f;
            if (t2 != null && iVar.a(t2)) {
                return dVarC.f8804f;
            }
        }
        return null;
    }

    public d<T> z(com.google.firebase.database.s.l lVar, T t) {
        if (lVar.isEmpty()) {
            return new d<>(t, this.g);
        }
        com.google.firebase.database.u.b bVarU = lVar.U();
        d<T> dVarC = this.g.c(bVarU);
        if (dVarC == null) {
            dVarC = c();
        }
        return new d<>(this.f8804f, this.g.n(bVarU, dVarC.z(lVar.X(), t)));
    }

    public d(T t) {
        this(t, h);
    }
}
