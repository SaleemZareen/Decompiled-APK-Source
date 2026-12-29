package com.google.firebase.database.s;

import java.util.Collections;
import java.util.List;

/* JADX INFO: compiled from: WriteTreeRef.java */
/* JADX INFO: loaded from: classes.dex */
public class d0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final l f8747a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final c0 f8748b;

    public d0(l lVar, c0 c0Var) {
        this.f8747a = lVar;
        this.f8748b = c0Var;
    }

    public com.google.firebase.database.u.n a(com.google.firebase.database.u.b bVar, com.google.firebase.database.s.i0.a aVar) {
        return this.f8748b.c(this.f8747a, bVar, aVar);
    }

    public com.google.firebase.database.u.n b(com.google.firebase.database.u.n nVar) {
        return c(nVar, Collections.emptyList());
    }

    public com.google.firebase.database.u.n c(com.google.firebase.database.u.n nVar, List<Long> list) {
        return d(nVar, list, false);
    }

    public com.google.firebase.database.u.n d(com.google.firebase.database.u.n nVar, List<Long> list, boolean z) {
        return this.f8748b.d(this.f8747a, nVar, list, z);
    }

    public com.google.firebase.database.u.n e(com.google.firebase.database.u.n nVar) {
        return this.f8748b.e(this.f8747a, nVar);
    }

    public com.google.firebase.database.u.n f(l lVar, com.google.firebase.database.u.n nVar, com.google.firebase.database.u.n nVar2) {
        return this.f8748b.f(this.f8747a, lVar, nVar, nVar2);
    }

    public com.google.firebase.database.u.m g(com.google.firebase.database.u.n nVar, com.google.firebase.database.u.m mVar, boolean z, com.google.firebase.database.u.h hVar) {
        return this.f8748b.g(this.f8747a, nVar, mVar, z, hVar);
    }

    public d0 h(com.google.firebase.database.u.b bVar) {
        return new d0(this.f8747a.N(bVar), this.f8748b);
    }

    public com.google.firebase.database.u.n i(l lVar) {
        return this.f8748b.n(this.f8747a.M(lVar));
    }
}
