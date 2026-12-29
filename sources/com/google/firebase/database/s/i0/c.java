package com.google.firebase.database.s.i0;

import com.google.firebase.database.u.n;

/* JADX INFO: compiled from: Change.java */
/* JADX INFO: loaded from: classes.dex */
public class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final e.a f8839a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final com.google.firebase.database.u.i f8840b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final com.google.firebase.database.u.i f8841c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final com.google.firebase.database.u.b f8842d;

    private c(e.a aVar, com.google.firebase.database.u.i iVar, com.google.firebase.database.u.b bVar, com.google.firebase.database.u.b bVar2, com.google.firebase.database.u.i iVar2) {
        this.f8839a = aVar;
        this.f8840b = iVar;
        this.f8842d = bVar;
        this.f8841c = iVar2;
    }

    public static c b(com.google.firebase.database.u.b bVar, com.google.firebase.database.u.i iVar) {
        return new c(e.a.CHILD_ADDED, iVar, bVar, null, null);
    }

    public static c c(com.google.firebase.database.u.b bVar, n nVar) {
        return b(bVar, com.google.firebase.database.u.i.c(nVar));
    }

    public static c d(com.google.firebase.database.u.b bVar, com.google.firebase.database.u.i iVar, com.google.firebase.database.u.i iVar2) {
        return new c(e.a.CHILD_CHANGED, iVar, bVar, null, iVar2);
    }

    public static c e(com.google.firebase.database.u.b bVar, n nVar, n nVar2) {
        return d(bVar, com.google.firebase.database.u.i.c(nVar), com.google.firebase.database.u.i.c(nVar2));
    }

    public static c f(com.google.firebase.database.u.b bVar, com.google.firebase.database.u.i iVar) {
        return new c(e.a.CHILD_MOVED, iVar, bVar, null, null);
    }

    public static c g(com.google.firebase.database.u.b bVar, com.google.firebase.database.u.i iVar) {
        return new c(e.a.CHILD_REMOVED, iVar, bVar, null, null);
    }

    public static c h(com.google.firebase.database.u.b bVar, n nVar) {
        return g(bVar, com.google.firebase.database.u.i.c(nVar));
    }

    public static c m(com.google.firebase.database.u.i iVar) {
        return new c(e.a.VALUE, iVar, null, null, null);
    }

    public c a(com.google.firebase.database.u.b bVar) {
        return new c(this.f8839a, this.f8840b, this.f8842d, bVar, this.f8841c);
    }

    public com.google.firebase.database.u.b i() {
        return this.f8842d;
    }

    public e.a j() {
        return this.f8839a;
    }

    public com.google.firebase.database.u.i k() {
        return this.f8840b;
    }

    public com.google.firebase.database.u.i l() {
        return this.f8841c;
    }

    public String toString() {
        return "Change: " + this.f8839a + " " + this.f8842d;
    }
}
