package com.google.firebase.database.u;

/* JADX INFO: compiled from: KeyIndex.java */
/* JADX INFO: loaded from: classes.dex */
public class j extends h {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final j f9034f = new j();

    private j() {
    }

    public static j j() {
        return f9034f;
    }

    @Override // com.google.firebase.database.u.h
    public String c() {
        return ".key";
    }

    @Override // com.google.firebase.database.u.h
    public boolean e(n nVar) {
        return true;
    }

    @Override // java.util.Comparator
    public boolean equals(Object obj) {
        return obj instanceof j;
    }

    @Override // com.google.firebase.database.u.h
    public m f(b bVar, n nVar) {
        com.google.firebase.database.s.h0.l.f(nVar instanceof t);
        return new m(b.i((String) nVar.getValue()), g.Q());
    }

    @Override // com.google.firebase.database.u.h
    public m g() {
        return m.a();
    }

    public int hashCode() {
        return 37;
    }

    @Override // java.util.Comparator
    /* JADX INFO: renamed from: i, reason: merged with bridge method [inline-methods] */
    public int compare(m mVar, m mVar2) {
        return mVar.c().compareTo(mVar2.c());
    }

    public String toString() {
        return "KeyIndex";
    }
}
