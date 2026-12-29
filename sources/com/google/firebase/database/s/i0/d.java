package com.google.firebase.database.s.i0;

/* JADX INFO: compiled from: DataEvent.java */
/* JADX INFO: loaded from: classes.dex */
public class d implements e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final e.a f8843a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final com.google.firebase.database.s.i f8844b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final com.google.firebase.database.a f8845c;

    public d(e.a aVar, com.google.firebase.database.s.i iVar, com.google.firebase.database.a aVar2, String str) {
        this.f8843a = aVar;
        this.f8844b = iVar;
        this.f8845c = aVar2;
    }

    @Override // com.google.firebase.database.s.i0.e
    public void a() {
        this.f8844b.d(this);
    }

    public com.google.firebase.database.s.l b() {
        com.google.firebase.database.s.l lVarC = this.f8845c.b().c();
        return this.f8843a == e.a.VALUE ? lVarC : lVarC.V();
    }

    public com.google.firebase.database.a c() {
        return this.f8845c;
    }

    @Override // com.google.firebase.database.s.i0.e
    public String toString() {
        if (this.f8843a == e.a.VALUE) {
            return b() + ": " + this.f8843a + ": " + this.f8845c.d(true);
        }
        return b() + ": " + this.f8843a + ": { " + this.f8845c.a() + ": " + this.f8845c.d(true) + " }";
    }
}
