package com.google.firebase.database.s.f0;

import com.google.firebase.database.s.l;

/* JADX INFO: compiled from: Merge.java */
/* JADX INFO: loaded from: classes.dex */
public class c extends d {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final com.google.firebase.database.s.b f8755d;

    public c(e eVar, l lVar, com.google.firebase.database.s.b bVar) {
        super(d.a.Merge, eVar, lVar);
        this.f8755d = bVar;
    }

    @Override // com.google.firebase.database.s.f0.d
    public d d(com.google.firebase.database.u.b bVar) {
        if (!this.f8758c.isEmpty()) {
            if (this.f8758c.U().equals(bVar)) {
                return new c(this.f8757b, this.f8758c.X(), this.f8755d);
            }
            return null;
        }
        com.google.firebase.database.s.b bVarJ = this.f8755d.j(new l(bVar));
        if (bVarJ.isEmpty()) {
            return null;
        }
        return bVarJ.A() != null ? new f(this.f8757b, l.S(), bVarJ.A()) : new c(this.f8757b, l.S(), bVarJ);
    }

    public com.google.firebase.database.s.b e() {
        return this.f8755d;
    }

    public String toString() {
        return String.format("Merge { path=%s, source=%s, children=%s }", a(), b(), this.f8755d);
    }
}
