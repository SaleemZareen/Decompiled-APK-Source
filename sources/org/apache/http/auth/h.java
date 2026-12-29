package org.apache.http.auth;

import java.util.Queue;

/* JADX INFO: compiled from: AuthState.java */
/* JADX INFO: loaded from: classes2.dex */
public class h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private b f12427a = b.UNCHALLENGED;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private c f12428b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private l f12429c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private Queue<a> f12430d;

    public Queue<a> a() {
        return this.f12430d;
    }

    public c b() {
        return this.f12428b;
    }

    public l c() {
        return this.f12429c;
    }

    public b d() {
        return this.f12427a;
    }

    public void e() {
        this.f12427a = b.UNCHALLENGED;
        this.f12430d = null;
        this.f12428b = null;
        this.f12429c = null;
    }

    public void f(b bVar) {
        if (bVar == null) {
            bVar = b.UNCHALLENGED;
        }
        this.f12427a = bVar;
    }

    public void g(Queue<a> queue) {
        org.apache.http.j0.a.f(queue, "Queue of auth options");
        this.f12430d = queue;
        this.f12428b = null;
        this.f12429c = null;
    }

    public void h(c cVar, l lVar) {
        org.apache.http.j0.a.i(cVar, "Auth scheme");
        org.apache.http.j0.a.i(lVar, "Credentials");
        this.f12428b = cVar;
        this.f12429c = lVar;
        this.f12430d = null;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("state:");
        sb.append(this.f12427a);
        sb.append(";");
        if (this.f12428b != null) {
            sb.append("auth scheme:");
            sb.append(this.f12428b.g());
            sb.append(";");
        }
        if (this.f12429c != null) {
            sb.append("credentials present");
        }
        return sb.toString();
    }
}
