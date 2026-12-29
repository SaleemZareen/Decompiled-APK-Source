package com.google.firebase.database.u;

/* JADX INFO: compiled from: BooleanNode.java */
/* JADX INFO: loaded from: classes.dex */
public class a extends k<a> {
    private final boolean h;

    public a(Boolean bool, n nVar) {
        super(nVar);
        this.h = bool.booleanValue();
    }

    @Override // com.google.firebase.database.u.k
    protected k.b L() {
        return k.b.Boolean;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.google.firebase.database.u.k
    /* JADX INFO: renamed from: O, reason: merged with bridge method [inline-methods] */
    public int H(a aVar) {
        boolean z = this.h;
        if (z == aVar.h) {
            return 0;
        }
        return z ? 1 : -1;
    }

    @Override // com.google.firebase.database.u.n
    /* JADX INFO: renamed from: Q, reason: merged with bridge method [inline-methods] */
    public a A0(n nVar) {
        return new a(Boolean.valueOf(this.h), nVar);
    }

    @Override // com.google.firebase.database.u.n
    public String U1(n.b bVar) {
        return M(bVar) + "boolean:" + this.h;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return this.h == aVar.h && this.f9035f.equals(aVar.f9035f);
    }

    @Override // com.google.firebase.database.u.n
    public Object getValue() {
        return Boolean.valueOf(this.h);
    }

    public int hashCode() {
        boolean z = this.h;
        return (z ? 1 : 0) + this.f9035f.hashCode();
    }
}
