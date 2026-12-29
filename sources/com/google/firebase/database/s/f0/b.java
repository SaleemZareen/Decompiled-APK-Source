package com.google.firebase.database.s.f0;

import com.google.firebase.database.s.l;

/* JADX INFO: compiled from: ListenComplete.java */
/* JADX INFO: loaded from: classes.dex */
public class b extends d {
    public b(e eVar, l lVar) {
        super(d.a.ListenComplete, eVar, lVar);
        com.google.firebase.database.s.h0.l.g(!eVar.d(), "Can't have a listen complete from a user source");
    }

    @Override // com.google.firebase.database.s.f0.d
    public d d(com.google.firebase.database.u.b bVar) {
        return this.f8758c.isEmpty() ? new b(this.f8757b, l.S()) : new b(this.f8757b, this.f8758c.X());
    }

    public String toString() {
        return String.format("ListenComplete { path=%s, source=%s }", a(), b());
    }
}
