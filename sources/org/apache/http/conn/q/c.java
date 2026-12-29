package org.apache.http.conn.q;

import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: compiled from: ConnPerRouteBean.java */
/* JADX INFO: loaded from: classes2.dex */
@Deprecated
public final class c implements b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final ConcurrentHashMap<org.apache.http.conn.r.b, Integer> f12515a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private volatile int f12516b;

    public c(int i) {
        this.f12515a = new ConcurrentHashMap<>();
        b(i);
    }

    @Override // org.apache.http.conn.q.b
    public int a(org.apache.http.conn.r.b bVar) {
        org.apache.http.j0.a.i(bVar, "HTTP route");
        Integer num = this.f12515a.get(bVar);
        return num != null ? num.intValue() : this.f12516b;
    }

    public void b(int i) {
        org.apache.http.j0.a.j(i, "Default max per route");
        this.f12516b = i;
    }

    public String toString() {
        return this.f12515a.toString();
    }

    public c() {
        this(2);
    }
}
