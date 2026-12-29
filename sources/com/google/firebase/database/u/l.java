package com.google.firebase.database.u;

/* JADX INFO: compiled from: LongNode.java */
/* JADX INFO: loaded from: classes.dex */
public class l extends k<l> {
    private final long h;

    public l(Long l, n nVar) {
        super(nVar);
        this.h = l.longValue();
    }

    @Override // com.google.firebase.database.u.k
    protected k.b L() {
        return k.b.Number;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.google.firebase.database.u.k
    /* JADX INFO: renamed from: O, reason: merged with bridge method [inline-methods] */
    public int H(l lVar) {
        return com.google.firebase.database.s.h0.l.b(this.h, lVar.h);
    }

    @Override // com.google.firebase.database.u.n
    /* JADX INFO: renamed from: Q, reason: merged with bridge method [inline-methods] */
    public l A0(n nVar) {
        return new l(Long.valueOf(this.h), nVar);
    }

    @Override // com.google.firebase.database.u.n
    public String U1(n.b bVar) {
        return (M(bVar) + "number:") + com.google.firebase.database.s.h0.l.c(this.h);
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof l)) {
            return false;
        }
        l lVar = (l) obj;
        return this.h == lVar.h && this.f9035f.equals(lVar.f9035f);
    }

    @Override // com.google.firebase.database.u.n
    public Object getValue() {
        return Long.valueOf(this.h);
    }

    public int hashCode() {
        long j = this.h;
        return ((int) (j ^ (j >>> 32))) + this.f9035f.hashCode();
    }
}
