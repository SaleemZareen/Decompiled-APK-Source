package com.google.firebase.database;

import com.google.firebase.database.s.a0;
import com.google.firebase.database.s.e0;

/* JADX INFO: compiled from: Query.java */
/* JADX INFO: loaded from: classes.dex */
public class l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected final com.google.firebase.database.s.n f8576a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    protected final com.google.firebase.database.s.l f8577b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    protected final com.google.firebase.database.s.i0.h f8578c = com.google.firebase.database.s.i0.h.i;

    /* JADX INFO: compiled from: Query.java */
    class a implements Runnable {

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final /* synthetic */ com.google.firebase.database.s.i f8579f;

        a(com.google.firebase.database.s.i iVar) {
            this.f8579f = iVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            l.this.f8576a.C(this.f8579f);
        }
    }

    l(com.google.firebase.database.s.n nVar, com.google.firebase.database.s.l lVar) {
        this.f8576a = nVar;
        this.f8577b = lVar;
    }

    private void a(com.google.firebase.database.s.i iVar) {
        e0.b().c(iVar);
        this.f8576a.T(new a(iVar));
    }

    public o b(o oVar) {
        a(new a0(this.f8576a, oVar, d()));
        return oVar;
    }

    public com.google.firebase.database.s.l c() {
        return this.f8577b;
    }

    public com.google.firebase.database.s.i0.i d() {
        return new com.google.firebase.database.s.i0.i(this.f8577b, this.f8578c);
    }
}
