package com.google.firebase.database.s.f0;

import com.google.firebase.database.s.l;
import com.google.firebase.database.u.n;

/* JADX INFO: compiled from: Overwrite.java */
/* JADX INFO: loaded from: classes.dex */
public class f extends d {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final n f8766d;

    public f(e eVar, l lVar, n nVar) {
        super(d.a.Overwrite, eVar, lVar);
        this.f8766d = nVar;
    }

    @Override // com.google.firebase.database.s.f0.d
    public d d(com.google.firebase.database.u.b bVar) {
        return this.f8758c.isEmpty() ? new f(this.f8757b, l.S(), this.f8766d.F(bVar)) : new f(this.f8757b, this.f8758c.X(), this.f8766d);
    }

    public n e() {
        return this.f8766d;
    }

    public String toString() {
        return String.format("Overwrite { path=%s, source=%s, snapshot=%s }", a(), b(), this.f8766d);
    }
}
