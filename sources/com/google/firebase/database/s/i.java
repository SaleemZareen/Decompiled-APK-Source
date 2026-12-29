package com.google.firebase.database.s;

import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: compiled from: EventRegistration.java */
/* JADX INFO: loaded from: classes.dex */
public abstract class i {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private j f8831b;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private AtomicBoolean f8830a = new AtomicBoolean(false);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f8832c = false;

    public abstract i a(com.google.firebase.database.s.i0.i iVar);

    public abstract com.google.firebase.database.s.i0.d b(com.google.firebase.database.s.i0.c cVar, com.google.firebase.database.s.i0.i iVar);

    public abstract void c(com.google.firebase.database.b bVar);

    public abstract void d(com.google.firebase.database.s.i0.d dVar);

    public abstract com.google.firebase.database.s.i0.i e();

    public abstract boolean f(i iVar);

    public boolean g() {
        return this.f8832c;
    }

    public boolean h() {
        return this.f8830a.get();
    }

    public abstract boolean i(com.google.firebase.database.s.i0.e.a aVar);

    public void j(boolean z) {
        this.f8832c = z;
    }

    public void k(j jVar) {
        com.google.firebase.database.s.h0.l.f(!h());
        com.google.firebase.database.s.h0.l.f(this.f8831b == null);
        this.f8831b = jVar;
    }

    public void l() {
        j jVar;
        if (!this.f8830a.compareAndSet(false, true) || (jVar = this.f8831b) == null) {
            return;
        }
        jVar.a(this);
        this.f8831b = null;
    }
}
