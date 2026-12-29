package com.google.firebase.database.u;

/* JADX INFO: compiled from: NamedNode.java */
/* JADX INFO: loaded from: classes.dex */
public final class m {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final m f9038c = new m(b.m(), g.Q());

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final m f9039d = new m(b.k(), n.f9042e);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final b f9040a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final n f9041b;

    public m(b bVar, n nVar) {
        this.f9040a = bVar;
        this.f9041b = nVar;
    }

    public static m a() {
        return f9039d;
    }

    public static m b() {
        return f9038c;
    }

    public b c() {
        return this.f9040a;
    }

    public n d() {
        return this.f9041b;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || m.class != obj.getClass()) {
            return false;
        }
        m mVar = (m) obj;
        return this.f9040a.equals(mVar.f9040a) && this.f9041b.equals(mVar.f9041b);
    }

    public int hashCode() {
        return (this.f9040a.hashCode() * 31) + this.f9041b.hashCode();
    }

    public String toString() {
        return "NamedNode{name=" + this.f9040a + ", node=" + this.f9041b + '}';
    }
}
