package com.google.firebase.database;

import java.util.HashMap;
import java.util.Map;

/* JADX INFO: compiled from: FirebaseDatabaseComponent.java */
/* JADX INFO: loaded from: classes.dex */
class g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Map<com.google.firebase.database.s.o, f> f8571a = new HashMap();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final com.google.firebase.c f8572b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final com.google.firebase.database.s.a f8573c;

    g(com.google.firebase.c cVar, com.google.firebase.auth.internal.b bVar) {
        this.f8572b = cVar;
        if (bVar != null) {
            this.f8573c = com.google.firebase.database.p.e.d(bVar);
        } else {
            this.f8573c = com.google.firebase.database.p.e.e();
        }
    }

    synchronized f a(com.google.firebase.database.s.o oVar) {
        f fVar;
        fVar = this.f8571a.get(oVar);
        if (fVar == null) {
            com.google.firebase.database.s.h hVar = new com.google.firebase.database.s.h();
            if (!this.f8572b.t()) {
                hVar.H(this.f8572b.l());
            }
            hVar.G(this.f8572b);
            hVar.F(this.f8573c);
            f fVar2 = new f(this.f8572b, oVar, hVar);
            this.f8571a.put(oVar, fVar2);
            fVar = fVar2;
        }
        return fVar;
    }
}
