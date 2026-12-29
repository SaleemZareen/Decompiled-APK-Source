package com.google.firebase.database.s.h0;

/* JADX INFO: compiled from: Pair.java */
/* JADX INFO: loaded from: classes.dex */
public final class g<T, U> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final T f8809a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final U f8810b;

    public g(T t, U u) {
        this.f8809a = t;
        this.f8810b = u;
    }

    public T a() {
        return this.f8809a;
    }

    public U b() {
        return this.f8810b;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || g.class != obj.getClass()) {
            return false;
        }
        g gVar = (g) obj;
        T t = this.f8809a;
        if (t == null ? gVar.f8809a != null : !t.equals(gVar.f8809a)) {
            return false;
        }
        U u = this.f8810b;
        U u2 = gVar.f8810b;
        return u == null ? u2 == null : u.equals(u2);
    }

    public int hashCode() {
        T t = this.f8809a;
        int iHashCode = (t != null ? t.hashCode() : 0) * 31;
        U u = this.f8810b;
        return iHashCode + (u != null ? u.hashCode() : 0);
    }

    public String toString() {
        return "Pair(" + this.f8809a + "," + this.f8810b + ")";
    }
}
