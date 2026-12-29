package com.google.firebase.database;

/* JADX INFO: compiled from: DataSnapshot.java */
/* JADX INFO: loaded from: classes.dex */
public class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final com.google.firebase.database.u.i f8560a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final c f8561b;

    a(c cVar, com.google.firebase.database.u.i iVar) {
        this.f8560a = iVar;
        this.f8561b = cVar;
    }

    public String a() {
        return this.f8561b.f();
    }

    public c b() {
        return this.f8561b;
    }

    public <T> T c(Class<T> cls) {
        return (T) com.google.firebase.database.s.h0.n.a.h(this.f8560a.j().getValue(), cls);
    }

    public Object d(boolean z) {
        return this.f8560a.j().u1(z);
    }

    public String toString() {
        return "DataSnapshot { key = " + this.f8561b.f() + ", value = " + this.f8560a.j().u1(true) + " }";
    }
}
