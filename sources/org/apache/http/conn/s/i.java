package org.apache.http.conn.s;

import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: compiled from: SchemeRegistry.java */
/* JADX INFO: loaded from: classes2.dex */
@Deprecated
public final class i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final ConcurrentHashMap<String, e> f12531a = new ConcurrentHashMap<>();

    public final e a(String str) {
        org.apache.http.j0.a.i(str, "Scheme name");
        return this.f12531a.get(str);
    }

    public final e b(String str) {
        e eVarA = a(str);
        if (eVarA != null) {
            return eVarA;
        }
        throw new IllegalStateException("Scheme '" + str + "' not registered.");
    }

    public final e c(org.apache.http.l lVar) {
        org.apache.http.j0.a.i(lVar, "Host");
        return b(lVar.e());
    }

    public final e d(e eVar) {
        org.apache.http.j0.a.i(eVar, "Scheme");
        return this.f12531a.put(eVar.b(), eVar);
    }
}
