package com.google.firebase.database.u;

import java.util.Map;

/* JADX INFO: compiled from: DeferredValueNode.java */
/* JADX INFO: loaded from: classes.dex */
public class e extends k<e> {
    private Map<Object, Object> h;

    public e(Map<Object, Object> map, n nVar) {
        super(nVar);
        this.h = map;
    }

    @Override // com.google.firebase.database.u.k
    protected k.b L() {
        return k.b.DeferredValue;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.google.firebase.database.u.k
    /* JADX INFO: renamed from: O, reason: merged with bridge method [inline-methods] */
    public int H(e eVar) {
        return 0;
    }

    @Override // com.google.firebase.database.u.n
    /* JADX INFO: renamed from: Q, reason: merged with bridge method [inline-methods] */
    public e A0(n nVar) {
        com.google.firebase.database.s.h0.l.f(r.b(nVar));
        return new e(this.h, nVar);
    }

    @Override // com.google.firebase.database.u.n
    public String U1(n.b bVar) {
        return M(bVar) + "deferredValue:" + this.h;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof e)) {
            return false;
        }
        e eVar = (e) obj;
        return this.h.equals(eVar.h) && this.f9035f.equals(eVar.f9035f);
    }

    @Override // com.google.firebase.database.u.n
    public Object getValue() {
        return this.h;
    }

    public int hashCode() {
        return this.h.hashCode() + this.f9035f.hashCode();
    }
}
