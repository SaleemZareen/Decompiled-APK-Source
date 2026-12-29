package com.google.firebase.database.s.i0;

/* JADX INFO: compiled from: CancelEvent.java */
/* JADX INFO: loaded from: classes.dex */
public class b implements e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final com.google.firebase.database.s.l f8836a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final com.google.firebase.database.s.i f8837b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final com.google.firebase.database.b f8838c;

    public b(com.google.firebase.database.s.i iVar, com.google.firebase.database.b bVar, com.google.firebase.database.s.l lVar) {
        this.f8837b = iVar;
        this.f8836a = lVar;
        this.f8838c = bVar;
    }

    @Override // com.google.firebase.database.s.i0.e
    public void a() {
        this.f8837b.c(this.f8838c);
    }

    public com.google.firebase.database.s.l b() {
        return this.f8836a;
    }

    @Override // com.google.firebase.database.s.i0.e
    public String toString() {
        return b() + ":CANCEL";
    }
}
