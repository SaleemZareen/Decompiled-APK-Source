package org.apache.http.impl.client;

import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.LinkedList;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Queue;
import org.apache.http.auth.MalformedChallengeException;

/* JADX INFO: compiled from: AuthenticationStrategyImpl.java */
/* JADX INFO: loaded from: classes2.dex */
abstract class c implements org.apache.http.client.c {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final List<String> f12685d = Collections.unmodifiableList(Arrays.asList("Negotiate", "Kerberos", "NTLM", "CredSSP", "Digest", "Basic"));

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final org.apache.commons.logging.a f12686a = org.apache.commons.logging.h.n(getClass());

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f12687b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final String f12688c;

    c(int i, String str) {
        this.f12687b = i;
        this.f12688c = str;
    }

    @Override // org.apache.http.client.c
    public Map<String, org.apache.http.d> a(org.apache.http.l lVar, org.apache.http.q qVar, org.apache.http.i0.e eVar) throws MalformedChallengeException {
        org.apache.http.j0.d dVar;
        int iC;
        org.apache.http.j0.a.i(qVar, "HTTP response");
        org.apache.http.d[] dVarArrA = qVar.A(this.f12688c);
        HashMap map = new HashMap(dVarArrA.length);
        for (org.apache.http.d dVar2 : dVarArrA) {
            if (dVar2 instanceof org.apache.http.c) {
                org.apache.http.c cVar = (org.apache.http.c) dVar2;
                dVar = cVar.q();
                iC = cVar.c();
            } else {
                String value = dVar2.getValue();
                if (value == null) {
                    throw new MalformedChallengeException("Header value is null");
                }
                dVar = new org.apache.http.j0.d(value.length());
                dVar.b(value);
                iC = 0;
            }
            while (iC < dVar.length() && org.apache.http.i0.d.a(dVar.charAt(iC))) {
                iC++;
            }
            int i = iC;
            while (i < dVar.length() && !org.apache.http.i0.d.a(dVar.charAt(i))) {
                i++;
            }
            map.put(dVar.n(iC, i).toLowerCase(Locale.ROOT), dVar2);
        }
        return map;
    }

    @Override // org.apache.http.client.c
    public Queue<org.apache.http.auth.a> b(Map<String, org.apache.http.d> map, org.apache.http.l lVar, org.apache.http.q qVar, org.apache.http.i0.e eVar) throws MalformedChallengeException {
        org.apache.http.j0.a.i(map, "Map of auth challenges");
        org.apache.http.j0.a.i(lVar, "Host");
        org.apache.http.j0.a.i(qVar, "HTTP response");
        org.apache.http.j0.a.i(eVar, "HTTP context");
        org.apache.http.client.r.a aVarI = org.apache.http.client.r.a.i(eVar);
        LinkedList linkedList = new LinkedList();
        org.apache.http.b0.a<org.apache.http.auth.e> aVarK = aVarI.k();
        if (aVarK == null) {
            this.f12686a.a("Auth scheme registry not set in the context");
            return linkedList;
        }
        org.apache.http.client.g gVarP = aVarI.p();
        if (gVarP == null) {
            this.f12686a.a("Credentials provider not set in the context");
            return linkedList;
        }
        Collection<String> collectionF = f(aVarI.t());
        if (collectionF == null) {
            collectionF = f12685d;
        }
        if (this.f12686a.d()) {
            this.f12686a.a("Authentication schemes in the order of preference: " + collectionF);
        }
        for (String str : collectionF) {
            org.apache.http.d dVar = map.get(str.toLowerCase(Locale.ROOT));
            if (dVar != null) {
                org.apache.http.auth.e eVarA = aVarK.a(str);
                if (eVarA != null) {
                    org.apache.http.auth.c cVarB = eVarA.b(eVar);
                    cVarB.b(dVar);
                    org.apache.http.auth.l lVarA = gVarP.a(new org.apache.http.auth.g(lVar, cVarB.e(), cVarB.g()));
                    if (lVarA != null) {
                        linkedList.add(new org.apache.http.auth.a(cVarB, lVarA));
                    }
                } else if (this.f12686a.c()) {
                    this.f12686a.f("Authentication scheme " + str + " not supported");
                }
            } else if (this.f12686a.d()) {
                this.f12686a.a("Challenge for " + str + " authentication scheme not available");
            }
        }
        return linkedList;
    }

    @Override // org.apache.http.client.c
    public boolean c(org.apache.http.l lVar, org.apache.http.q qVar, org.apache.http.i0.e eVar) {
        org.apache.http.j0.a.i(qVar, "HTTP response");
        return qVar.C().c() == this.f12687b;
    }

    @Override // org.apache.http.client.c
    public void d(org.apache.http.l lVar, org.apache.http.auth.c cVar, org.apache.http.i0.e eVar) {
        org.apache.http.j0.a.i(lVar, "Host");
        org.apache.http.j0.a.i(cVar, "Auth scheme");
        org.apache.http.j0.a.i(eVar, "HTTP context");
        org.apache.http.client.r.a aVarI = org.apache.http.client.r.a.i(eVar);
        if (g(cVar)) {
            org.apache.http.client.a aVarJ = aVarI.j();
            if (aVarJ == null) {
                aVarJ = new d();
                aVarI.v(aVarJ);
            }
            if (this.f12686a.d()) {
                this.f12686a.a("Caching '" + cVar.g() + "' auth scheme for " + lVar);
            }
            aVarJ.c(lVar, cVar);
        }
    }

    @Override // org.apache.http.client.c
    public void e(org.apache.http.l lVar, org.apache.http.auth.c cVar, org.apache.http.i0.e eVar) {
        org.apache.http.j0.a.i(lVar, "Host");
        org.apache.http.j0.a.i(eVar, "HTTP context");
        org.apache.http.client.a aVarJ = org.apache.http.client.r.a.i(eVar).j();
        if (aVarJ != null) {
            if (this.f12686a.d()) {
                this.f12686a.a("Clearing cached auth scheme for " + lVar);
            }
            aVarJ.b(lVar);
        }
    }

    abstract Collection<String> f(org.apache.http.client.n.a aVar);

    protected boolean g(org.apache.http.auth.c cVar) {
        if (cVar == null || !cVar.c()) {
            return false;
        }
        return cVar.g().equalsIgnoreCase("Basic");
    }
}
