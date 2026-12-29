package com.google.firebase.database.u;

/* JADX INFO: compiled from: PathIndex.java */
/* JADX INFO: loaded from: classes.dex */
public final class p extends h {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final com.google.firebase.database.s.l f9044f;

    public p(com.google.firebase.database.s.l lVar) {
        if (lVar.size() == 1 && lVar.U().H()) {
            throw new IllegalArgumentException("Can't create PathIndex with '.priority' as key. Please use PriorityIndex instead!");
        }
        this.f9044f = lVar;
    }

    @Override // com.google.firebase.database.u.h
    public String c() {
        return this.f9044f.Y();
    }

    @Override // com.google.firebase.database.u.h
    public boolean e(n nVar) {
        return !nVar.k0(this.f9044f).isEmpty();
    }

    @Override // java.util.Comparator
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return obj != null && p.class == obj.getClass() && this.f9044f.equals(((p) obj).f9044f);
    }

    @Override // com.google.firebase.database.u.h
    public m f(b bVar, n nVar) {
        return new m(bVar, g.Q().q1(this.f9044f, nVar));
    }

    @Override // com.google.firebase.database.u.h
    public m g() {
        return new m(b.k(), g.Q().q1(this.f9044f, n.f9042e));
    }

    public int hashCode() {
        return this.f9044f.hashCode();
    }

    @Override // java.util.Comparator
    /* JADX INFO: renamed from: i, reason: merged with bridge method [inline-methods] */
    public int compare(m mVar, m mVar2) {
        int iCompareTo = mVar.d().k0(this.f9044f).compareTo(mVar2.d().k0(this.f9044f));
        return iCompareTo == 0 ? mVar.c().compareTo(mVar2.c()) : iCompareTo;
    }
}
