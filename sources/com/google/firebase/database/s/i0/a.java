package com.google.firebase.database.s.i0;

import com.google.firebase.database.u.n;

/* JADX INFO: compiled from: CacheNode.java */
/* JADX INFO: loaded from: classes.dex */
public class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final com.google.firebase.database.u.i f8833a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final boolean f8834b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final boolean f8835c;

    public a(com.google.firebase.database.u.i iVar, boolean z, boolean z2) {
        this.f8833a = iVar;
        this.f8834b = z;
        this.f8835c = z2;
    }

    public com.google.firebase.database.u.i a() {
        return this.f8833a;
    }

    public n b() {
        return this.f8833a.j();
    }

    public boolean c(com.google.firebase.database.u.b bVar) {
        return (f() && !this.f8835c) || this.f8833a.j().W0(bVar);
    }

    public boolean d(com.google.firebase.database.s.l lVar) {
        if (lVar.isEmpty()) {
            return f() && !this.f8835c;
        }
        return c(lVar.U());
    }

    public boolean e() {
        return this.f8835c;
    }

    public boolean f() {
        return this.f8834b;
    }
}
