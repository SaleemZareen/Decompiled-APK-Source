package com.google.firebase.database.s.f0;

import com.google.firebase.database.s.l;

/* JADX INFO: compiled from: AckUserWrite.java */
/* JADX INFO: loaded from: classes.dex */
public class a extends d {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final boolean f8753d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final com.google.firebase.database.s.h0.d<Boolean> f8754e;

    public a(l lVar, com.google.firebase.database.s.h0.d<Boolean> dVar, boolean z) {
        super(d.a.AckUserWrite, e.f8760d, lVar);
        this.f8754e = dVar;
        this.f8753d = z;
    }

    @Override // com.google.firebase.database.s.f0.d
    public d d(com.google.firebase.database.u.b bVar) {
        if (!this.f8758c.isEmpty()) {
            com.google.firebase.database.s.h0.l.g(this.f8758c.U().equals(bVar), "operationForChild called for unrelated child.");
            return new a(this.f8758c.X(), this.f8754e, this.f8753d);
        }
        if (this.f8754e.getValue() == null) {
            return new a(l.S(), this.f8754e.B(new l(bVar)), this.f8753d);
        }
        com.google.firebase.database.s.h0.l.g(this.f8754e.q().isEmpty(), "affectedTree should not have overlapping affected paths.");
        return this;
    }

    public com.google.firebase.database.s.h0.d<Boolean> e() {
        return this.f8754e;
    }

    public boolean f() {
        return this.f8753d;
    }

    public String toString() {
        return String.format("AckUserWrite { path=%s, revert=%s, affectedTree=%s }", a(), Boolean.valueOf(this.f8753d), this.f8754e);
    }
}
