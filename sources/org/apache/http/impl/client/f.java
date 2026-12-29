package org.apache.http.impl.client;

import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: compiled from: BasicCredentialsProvider.java */
/* JADX INFO: loaded from: classes2.dex */
public class f implements org.apache.http.client.g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final ConcurrentHashMap<org.apache.http.auth.g, org.apache.http.auth.l> f12693a = new ConcurrentHashMap<>();

    private static org.apache.http.auth.l b(Map<org.apache.http.auth.g, org.apache.http.auth.l> map, org.apache.http.auth.g gVar) {
        org.apache.http.auth.l lVar = map.get(gVar);
        if (lVar != null) {
            return lVar;
        }
        int i = -1;
        org.apache.http.auth.g gVar2 = null;
        for (org.apache.http.auth.g gVar3 : map.keySet()) {
            int iA = gVar.a(gVar3);
            if (iA > i) {
                gVar2 = gVar3;
                i = iA;
            }
        }
        return gVar2 != null ? map.get(gVar2) : lVar;
    }

    @Override // org.apache.http.client.g
    public org.apache.http.auth.l a(org.apache.http.auth.g gVar) {
        org.apache.http.j0.a.i(gVar, "Authentication scope");
        return b(this.f12693a, gVar);
    }

    public String toString() {
        return this.f12693a.toString();
    }
}
