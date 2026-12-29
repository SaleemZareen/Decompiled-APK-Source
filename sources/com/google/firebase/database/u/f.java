package com.google.firebase.database.u;

/* JADX INFO: compiled from: DoubleNode.java */
/* JADX INFO: loaded from: classes.dex */
public class f extends k<f> {
    private final Double h;

    public f(Double d2, n nVar) {
        super(nVar);
        this.h = d2;
    }

    @Override // com.google.firebase.database.u.k
    protected k.b L() {
        return k.b.Number;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.google.firebase.database.u.k
    /* JADX INFO: renamed from: O, reason: merged with bridge method [inline-methods] */
    public int H(f fVar) {
        return this.h.compareTo(fVar.h);
    }

    @Override // com.google.firebase.database.u.n
    /* JADX INFO: renamed from: Q, reason: merged with bridge method [inline-methods] */
    public f A0(n nVar) {
        com.google.firebase.database.s.h0.l.f(r.b(nVar));
        return new f(this.h, nVar);
    }

    @Override // com.google.firebase.database.u.n
    public String U1(n.b bVar) {
        return (M(bVar) + "number:") + com.google.firebase.database.s.h0.l.c(this.h.doubleValue());
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof f)) {
            return false;
        }
        f fVar = (f) obj;
        return this.h.equals(fVar.h) && this.f9035f.equals(fVar.f9035f);
    }

    @Override // com.google.firebase.database.u.n
    public Object getValue() {
        return this.h;
    }

    public int hashCode() {
        return this.h.hashCode() + this.f9035f.hashCode();
    }
}
