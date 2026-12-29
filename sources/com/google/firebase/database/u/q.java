package com.google.firebase.database.u;

/* JADX INFO: compiled from: PriorityIndex.java */
/* JADX INFO: loaded from: classes.dex */
public class q extends h {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final q f9045f = new q();

    private q() {
    }

    public static q j() {
        return f9045f;
    }

    @Override // com.google.firebase.database.u.h
    public String c() {
        throw new IllegalArgumentException("Can't get query definition on priority index!");
    }

    @Override // com.google.firebase.database.u.h
    public boolean e(n nVar) {
        return !nVar.K().isEmpty();
    }

    @Override // java.util.Comparator
    public boolean equals(Object obj) {
        return obj instanceof q;
    }

    @Override // com.google.firebase.database.u.h
    public m f(b bVar, n nVar) {
        return new m(bVar, new t("[PRIORITY-POST]", nVar));
    }

    @Override // com.google.firebase.database.u.h
    public m g() {
        return f(b.k(), n.f9042e);
    }

    public int hashCode() {
        return 3155577;
    }

    @Override // java.util.Comparator
    /* JADX INFO: renamed from: i, reason: merged with bridge method [inline-methods] */
    public int compare(m mVar, m mVar2) {
        return o.c(mVar.c(), mVar.d().K(), mVar2.c(), mVar2.d().K());
    }

    public String toString() {
        return "PriorityIndex";
    }
}
