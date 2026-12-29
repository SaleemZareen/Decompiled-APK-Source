package com.google.firebase.database.s.g0;

import com.google.firebase.database.s.l;

/* JADX INFO: compiled from: PruneForest.java */
/* JADX INFO: loaded from: classes.dex */
public class g {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final com.google.firebase.database.s.h0.i<Boolean> f8782b = new a();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final com.google.firebase.database.s.h0.i<Boolean> f8783c = new b();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final com.google.firebase.database.s.h0.d<Boolean> f8784d = new com.google.firebase.database.s.h0.d<>(Boolean.TRUE);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final com.google.firebase.database.s.h0.d<Boolean> f8785e = new com.google.firebase.database.s.h0.d<>(Boolean.FALSE);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final com.google.firebase.database.s.h0.d<Boolean> f8786a;

    /* JADX INFO: compiled from: PruneForest.java */
    class a implements com.google.firebase.database.s.h0.i<Boolean> {
        a() {
        }

        @Override // com.google.firebase.database.s.h0.i
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public boolean a(Boolean bool) {
            return !bool.booleanValue();
        }
    }

    /* JADX INFO: compiled from: PruneForest.java */
    class b implements com.google.firebase.database.s.h0.i<Boolean> {
        b() {
        }

        @Override // com.google.firebase.database.s.h0.i
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public boolean a(Boolean bool) {
            return bool.booleanValue();
        }
    }

    /* JADX INFO: Add missing generic type declarations: [T] */
    /* JADX INFO: compiled from: PruneForest.java */
    class c<T> implements com.google.firebase.database.s.h0.d.c<Boolean, T> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ com.google.firebase.database.s.h0.d.c f8787a;

        c(g gVar, com.google.firebase.database.s.h0.d.c cVar) {
            this.f8787a = cVar;
        }

        @Override // com.google.firebase.database.s.h0.d.c
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public T a(l lVar, Boolean bool, T t) {
            return !bool.booleanValue() ? (T) this.f8787a.a(lVar, null, t) : t;
        }
    }

    public g() {
        this.f8786a = com.google.firebase.database.s.h0.d.c();
    }

    public g a(com.google.firebase.database.u.b bVar) {
        com.google.firebase.database.s.h0.d<Boolean> dVarO = this.f8786a.o(bVar);
        if (dVarO == null) {
            dVarO = new com.google.firebase.database.s.h0.d<>(this.f8786a.getValue());
        } else if (dVarO.getValue() == null && this.f8786a.getValue() != null) {
            dVarO = dVarO.z(l.S(), this.f8786a.getValue());
        }
        return new g(dVarO);
    }

    public <T> T b(T t, com.google.firebase.database.s.h0.d.c<Void, T> cVar) {
        return (T) this.f8786a.j(t, new c(this, cVar));
    }

    public g c(l lVar) {
        return this.f8786a.x(lVar, f8782b) != null ? this : new g(this.f8786a.A(lVar, f8785e));
    }

    public g d(l lVar) {
        if (this.f8786a.x(lVar, f8782b) == null) {
            return this.f8786a.x(lVar, f8783c) != null ? this : new g(this.f8786a.A(lVar, f8784d));
        }
        throw new IllegalArgumentException("Can't prune path that was kept previously!");
    }

    public boolean e() {
        return this.f8786a.b(f8783c);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof g) && this.f8786a.equals(((g) obj).f8786a);
    }

    public boolean f(l lVar) {
        Boolean boolR = this.f8786a.r(lVar);
        return (boolR == null || boolR.booleanValue()) ? false : true;
    }

    public boolean g(l lVar) {
        Boolean boolR = this.f8786a.r(lVar);
        return boolR != null && boolR.booleanValue();
    }

    public int hashCode() {
        return this.f8786a.hashCode();
    }

    public String toString() {
        return "{PruneForest:" + this.f8786a.toString() + "}";
    }

    private g(com.google.firebase.database.s.h0.d<Boolean> dVar) {
        this.f8786a = dVar;
    }
}
