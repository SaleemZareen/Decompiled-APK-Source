package com.google.firebase.database.u;

/* JADX INFO: compiled from: ValueIndex.java */
/* JADX INFO: loaded from: classes.dex */
public class u extends h {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final u f9050f = new u();

    private u() {
    }

    public static u j() {
        return f9050f;
    }

    @Override // com.google.firebase.database.u.h
    public String c() {
        return ".value";
    }

    @Override // com.google.firebase.database.u.h
    public boolean e(n nVar) {
        return true;
    }

    @Override // java.util.Comparator
    public boolean equals(Object obj) {
        return obj instanceof u;
    }

    @Override // com.google.firebase.database.u.h
    public m f(b bVar, n nVar) {
        return new m(bVar, nVar);
    }

    @Override // com.google.firebase.database.u.h
    public m g() {
        return new m(b.k(), n.f9042e);
    }

    public int hashCode() {
        return 4;
    }

    @Override // java.util.Comparator
    /* JADX INFO: renamed from: i, reason: merged with bridge method [inline-methods] */
    public int compare(m mVar, m mVar2) {
        int iCompareTo = mVar.d().compareTo(mVar2.d());
        return iCompareTo == 0 ? mVar.c().compareTo(mVar2.c()) : iCompareTo;
    }

    public String toString() {
        return "ValueIndex";
    }
}
