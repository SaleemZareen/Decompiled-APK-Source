package org.apache.http.auth;

/* JADX INFO: compiled from: AuthOption.java */
/* JADX INFO: loaded from: classes2.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final c f12415a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final l f12416b;

    public a(c cVar, l lVar) {
        org.apache.http.j0.a.i(cVar, "Auth scheme");
        org.apache.http.j0.a.i(lVar, "User credentials");
        this.f12415a = cVar;
        this.f12416b = lVar;
    }

    public c a() {
        return this.f12415a;
    }

    public l b() {
        return this.f12416b;
    }

    public String toString() {
        return this.f12415a.toString();
    }
}
