package com.google.firebase.database.s.i0;

import com.google.firebase.database.u.n;

/* JADX INFO: compiled from: ViewCache.java */
/* JADX INFO: loaded from: classes.dex */
public class k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final a f8870a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final a f8871b;

    public k(a aVar, a aVar2) {
        this.f8870a = aVar;
        this.f8871b = aVar2;
    }

    public n a() {
        if (this.f8870a.f()) {
            return this.f8870a.b();
        }
        return null;
    }

    public n b() {
        if (this.f8871b.f()) {
            return this.f8871b.b();
        }
        return null;
    }

    public a c() {
        return this.f8870a;
    }

    public a d() {
        return this.f8871b;
    }

    public k e(com.google.firebase.database.u.i iVar, boolean z, boolean z2) {
        return new k(new a(iVar, z, z2), this.f8871b);
    }

    public k f(com.google.firebase.database.u.i iVar, boolean z, boolean z2) {
        return new k(this.f8870a, new a(iVar, z, z2));
    }
}
