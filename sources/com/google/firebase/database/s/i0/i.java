package com.google.firebase.database.s.i0;

import java.util.Map;

/* JADX INFO: compiled from: QuerySpec.java */
/* JADX INFO: loaded from: classes.dex */
public final class i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final com.google.firebase.database.s.l f8861a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final h f8862b;

    public i(com.google.firebase.database.s.l lVar, h hVar) {
        this.f8861a = lVar;
        this.f8862b = hVar;
    }

    public static i a(com.google.firebase.database.s.l lVar) {
        return new i(lVar, h.i);
    }

    public static i b(com.google.firebase.database.s.l lVar, Map<String, Object> map) {
        return new i(lVar, h.a(map));
    }

    public com.google.firebase.database.u.h c() {
        return this.f8862b.b();
    }

    public h d() {
        return this.f8862b;
    }

    public com.google.firebase.database.s.l e() {
        return this.f8861a;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || i.class != obj.getClass()) {
            return false;
        }
        i iVar = (i) obj;
        return this.f8861a.equals(iVar.f8861a) && this.f8862b.equals(iVar.f8862b);
    }

    public boolean f() {
        return this.f8862b.m();
    }

    public boolean g() {
        return this.f8862b.o();
    }

    public int hashCode() {
        return (this.f8861a.hashCode() * 31) + this.f8862b.hashCode();
    }

    public String toString() {
        return this.f8861a + ":" + this.f8862b;
    }
}
