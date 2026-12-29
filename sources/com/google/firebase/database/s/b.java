package com.google.firebase.database.s;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: CompoundWrite.java */
/* JADX INFO: loaded from: classes.dex */
public final class b implements Iterable<Map.Entry<l, com.google.firebase.database.u.n>> {
    private static final b g = new b(new com.google.firebase.database.s.h0.d(null));

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final com.google.firebase.database.s.h0.d<com.google.firebase.database.u.n> f8727f;

    /* JADX INFO: compiled from: CompoundWrite.java */
    class a implements com.google.firebase.database.s.h0.d.c<com.google.firebase.database.u.n, b> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ l f8728a;

        a(b bVar, l lVar) {
            this.f8728a = lVar;
        }

        @Override // com.google.firebase.database.s.h0.d.c
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public b a(l lVar, com.google.firebase.database.u.n nVar, b bVar) {
            return bVar.b(this.f8728a.M(lVar), nVar);
        }
    }

    /* JADX INFO: renamed from: com.google.firebase.database.s.b$b, reason: collision with other inner class name */
    /* JADX INFO: compiled from: CompoundWrite.java */
    class C0264b implements com.google.firebase.database.s.h0.d.c<com.google.firebase.database.u.n, Void> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Map f8729a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ boolean f8730b;

        C0264b(b bVar, Map map, boolean z) {
            this.f8729a = map;
            this.f8730b = z;
        }

        @Override // com.google.firebase.database.s.h0.d.c
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public Void a(l lVar, com.google.firebase.database.u.n nVar, Void r4) {
            this.f8729a.put(lVar.Y(), nVar.u1(this.f8730b));
            return null;
        }
    }

    private b(com.google.firebase.database.s.h0.d<com.google.firebase.database.u.n> dVar) {
        this.f8727f = dVar;
    }

    private com.google.firebase.database.u.n f(l lVar, com.google.firebase.database.s.h0.d<com.google.firebase.database.u.n> dVar, com.google.firebase.database.u.n nVar) {
        if (dVar.getValue() != null) {
            return nVar.q1(lVar, dVar.getValue());
        }
        com.google.firebase.database.u.n value = null;
        for (Map.Entry<com.google.firebase.database.u.b, com.google.firebase.database.s.h0.d<com.google.firebase.database.u.n>> entry : dVar.q()) {
            com.google.firebase.database.s.h0.d<com.google.firebase.database.u.n> value2 = entry.getValue();
            com.google.firebase.database.u.b key = entry.getKey();
            if (key.H()) {
                com.google.firebase.database.s.h0.l.g(value2.getValue() != null, "Priority writes must always be leaf nodes");
                value = value2.getValue();
            } else {
                nVar = f(lVar.N(key), value2, nVar);
            }
        }
        return (nVar.k0(lVar).isEmpty() || value == null) ? nVar : nVar.q1(lVar.N(com.google.firebase.database.u.b.p()), value);
    }

    public static b n() {
        return g;
    }

    public static b o(Map<l, com.google.firebase.database.u.n> map) {
        com.google.firebase.database.s.h0.d dVarC = com.google.firebase.database.s.h0.d.c();
        for (Map.Entry<l, com.google.firebase.database.u.n> entry : map.entrySet()) {
            dVarC = dVarC.A(entry.getKey(), new com.google.firebase.database.s.h0.d(entry.getValue()));
        }
        return new b(dVarC);
    }

    public static b q(Map<String, Object> map) {
        com.google.firebase.database.s.h0.d dVarC = com.google.firebase.database.s.h0.d.c();
        for (Map.Entry<String, Object> entry : map.entrySet()) {
            dVarC = dVarC.A(new l(entry.getKey()), new com.google.firebase.database.s.h0.d(com.google.firebase.database.u.o.a(entry.getValue())));
        }
        return new b(dVarC);
    }

    public com.google.firebase.database.u.n A() {
        return this.f8727f.getValue();
    }

    public b b(l lVar, com.google.firebase.database.u.n nVar) {
        if (lVar.isEmpty()) {
            return new b(new com.google.firebase.database.s.h0.d(nVar));
        }
        l lVarE = this.f8727f.e(lVar);
        if (lVarE == null) {
            return new b(this.f8727f.A(lVar, new com.google.firebase.database.s.h0.d<>(nVar)));
        }
        l lVarW = l.W(lVarE, lVar);
        com.google.firebase.database.u.n nVarN = this.f8727f.n(lVarE);
        com.google.firebase.database.u.b bVarR = lVarW.R();
        if (bVarR != null && bVarR.H() && nVarN.k0(lVarW.V()).isEmpty()) {
            return this;
        }
        return new b(this.f8727f.z(lVarE, nVarN.q1(lVarW, nVar)));
    }

    public b c(com.google.firebase.database.u.b bVar, com.google.firebase.database.u.n nVar) {
        return b(new l(bVar), nVar);
    }

    public b d(l lVar, b bVar) {
        return (b) bVar.f8727f.j(this, new a(this, lVar));
    }

    public com.google.firebase.database.u.n e(com.google.firebase.database.u.n nVar) {
        return f(l.S(), this.f8727f, nVar);
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj == null || obj.getClass() != b.class) {
            return false;
        }
        return ((b) obj).w(true).equals(w(true));
    }

    public int hashCode() {
        return w(true).hashCode();
    }

    public boolean isEmpty() {
        return this.f8727f.isEmpty();
    }

    @Override // java.lang.Iterable
    public Iterator<Map.Entry<l, com.google.firebase.database.u.n>> iterator() {
        return this.f8727f.iterator();
    }

    public b j(l lVar) {
        if (lVar.isEmpty()) {
            return this;
        }
        com.google.firebase.database.u.n nVarT = t(lVar);
        return nVarT != null ? new b(new com.google.firebase.database.s.h0.d(nVarT)) : new b(this.f8727f.B(lVar));
    }

    public Map<com.google.firebase.database.u.b, b> l() {
        HashMap map = new HashMap();
        for (Map.Entry<com.google.firebase.database.u.b, com.google.firebase.database.s.h0.d<com.google.firebase.database.u.n>> entry : this.f8727f.q()) {
            map.put(entry.getKey(), new b(entry.getValue()));
        }
        return map;
    }

    public List<com.google.firebase.database.u.m> r() {
        ArrayList arrayList = new ArrayList();
        if (this.f8727f.getValue() != null) {
            for (com.google.firebase.database.u.m mVar : this.f8727f.getValue()) {
                arrayList.add(new com.google.firebase.database.u.m(mVar.c(), mVar.d()));
            }
        } else {
            for (Map.Entry<com.google.firebase.database.u.b, com.google.firebase.database.s.h0.d<com.google.firebase.database.u.n>> entry : this.f8727f.q()) {
                com.google.firebase.database.s.h0.d<com.google.firebase.database.u.n> value = entry.getValue();
                if (value.getValue() != null) {
                    arrayList.add(new com.google.firebase.database.u.m(entry.getKey(), value.getValue()));
                }
            }
        }
        return arrayList;
    }

    public com.google.firebase.database.u.n t(l lVar) {
        l lVarE = this.f8727f.e(lVar);
        if (lVarE != null) {
            return this.f8727f.n(lVarE).k0(l.W(lVarE, lVar));
        }
        return null;
    }

    public String toString() {
        return "CompoundWrite{" + w(true).toString() + "}";
    }

    public Map<String, Object> w(boolean z) {
        HashMap map = new HashMap();
        this.f8727f.l(new C0264b(this, map, z));
        return map;
    }

    public boolean x(l lVar) {
        return t(lVar) != null;
    }

    public b z(l lVar) {
        return lVar.isEmpty() ? g : new b(this.f8727f.A(lVar, com.google.firebase.database.s.h0.d.c()));
    }
}
