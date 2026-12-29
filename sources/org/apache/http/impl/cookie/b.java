package org.apache.http.impl.cookie;

import java.util.Collection;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: compiled from: AbstractCookieSpec.java */
/* JADX INFO: loaded from: classes2.dex */
public abstract class b implements org.apache.http.cookie.h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Map<String, org.apache.http.cookie.d> f12775a;

    public b() {
        this.f12775a = new ConcurrentHashMap(10);
    }

    protected org.apache.http.cookie.d g(String str) {
        return this.f12775a.get(str);
    }

    protected Collection<org.apache.http.cookie.d> h() {
        return this.f12775a.values();
    }

    protected b(org.apache.http.cookie.b... bVarArr) {
        this.f12775a = new ConcurrentHashMap(bVarArr.length);
        for (org.apache.http.cookie.b bVar : bVarArr) {
            this.f12775a.put(bVar.d(), bVar);
        }
    }
}
