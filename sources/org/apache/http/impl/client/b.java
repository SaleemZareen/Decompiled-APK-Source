package org.apache.http.impl.client;

import java.util.LinkedList;
import java.util.Locale;
import java.util.Map;
import java.util.Queue;
import org.apache.http.auth.AuthenticationException;
import org.apache.http.auth.MalformedChallengeException;

/* JADX INFO: compiled from: AuthenticationStrategyAdaptor.java */
/* JADX INFO: loaded from: classes2.dex */
@Deprecated
class b implements org.apache.http.client.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final org.apache.commons.logging.a f12683a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final org.apache.http.client.b f12684b;

    private boolean g(org.apache.http.auth.c cVar) {
        if (cVar == null || !cVar.c()) {
            return false;
        }
        return cVar.g().equalsIgnoreCase("Basic");
    }

    @Override // org.apache.http.client.c
    public Map<String, org.apache.http.d> a(org.apache.http.l lVar, org.apache.http.q qVar, org.apache.http.i0.e eVar) throws MalformedChallengeException {
        return this.f12684b.c(qVar, eVar);
    }

    @Override // org.apache.http.client.c
    public Queue<org.apache.http.auth.a> b(Map<String, org.apache.http.d> map, org.apache.http.l lVar, org.apache.http.q qVar, org.apache.http.i0.e eVar) throws MalformedChallengeException {
        org.apache.http.j0.a.i(map, "Map of auth challenges");
        org.apache.http.j0.a.i(lVar, "Host");
        org.apache.http.j0.a.i(qVar, "HTTP response");
        org.apache.http.j0.a.i(eVar, "HTTP context");
        LinkedList linkedList = new LinkedList();
        org.apache.http.client.g gVar = (org.apache.http.client.g) eVar.a("http.auth.credentials-provider");
        if (gVar == null) {
            this.f12683a.a("Credentials provider not set in the context");
            return linkedList;
        }
        try {
            org.apache.http.auth.c cVarA = this.f12684b.a(map, qVar, eVar);
            cVarA.b(map.get(cVarA.g().toLowerCase(Locale.ROOT)));
            org.apache.http.auth.l lVarA = gVar.a(new org.apache.http.auth.g(lVar.c(), lVar.d(), cVarA.e(), cVarA.g()));
            if (lVarA != null) {
                linkedList.add(new org.apache.http.auth.a(cVarA, lVarA));
            }
            return linkedList;
        } catch (AuthenticationException e2) {
            if (this.f12683a.c()) {
                this.f12683a.j(e2.getMessage(), e2);
            }
            return linkedList;
        }
    }

    @Override // org.apache.http.client.c
    public boolean c(org.apache.http.l lVar, org.apache.http.q qVar, org.apache.http.i0.e eVar) {
        return this.f12684b.b(qVar, eVar);
    }

    @Override // org.apache.http.client.c
    public void d(org.apache.http.l lVar, org.apache.http.auth.c cVar, org.apache.http.i0.e eVar) {
        org.apache.http.client.a dVar = (org.apache.http.client.a) eVar.a("http.auth.auth-cache");
        if (g(cVar)) {
            if (dVar == null) {
                dVar = new d();
                eVar.b("http.auth.auth-cache", dVar);
            }
            if (this.f12683a.d()) {
                this.f12683a.a("Caching '" + cVar.g() + "' auth scheme for " + lVar);
            }
            dVar.c(lVar, cVar);
        }
    }

    @Override // org.apache.http.client.c
    public void e(org.apache.http.l lVar, org.apache.http.auth.c cVar, org.apache.http.i0.e eVar) {
        org.apache.http.client.a aVar = (org.apache.http.client.a) eVar.a("http.auth.auth-cache");
        if (aVar == null) {
            return;
        }
        if (this.f12683a.d()) {
            this.f12683a.a("Removing from cache '" + cVar.g() + "' auth scheme for " + lVar);
        }
        aVar.b(lVar);
    }

    public org.apache.http.client.b f() {
        return this.f12684b;
    }
}
