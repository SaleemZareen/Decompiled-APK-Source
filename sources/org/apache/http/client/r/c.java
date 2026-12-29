package org.apache.http.client.r;

import java.io.IOException;
import org.apache.http.HttpException;
import org.apache.http.l;
import org.apache.http.o;
import org.apache.http.p;

/* JADX INFO: compiled from: RequestAuthCache.java */
/* JADX INFO: loaded from: classes2.dex */
public class c implements p {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final org.apache.commons.logging.a f12490f = org.apache.commons.logging.h.n(c.class);

    private void b(l lVar, org.apache.http.auth.c cVar, org.apache.http.auth.h hVar, org.apache.http.client.g gVar) {
        String strG = cVar.g();
        if (this.f12490f.d()) {
            this.f12490f.a("Re-using cached '" + strG + "' auth scheme for " + lVar);
        }
        org.apache.http.auth.l lVarA = gVar.a(new org.apache.http.auth.g(lVar, org.apache.http.auth.g.f12422f, strG));
        if (lVarA != null) {
            hVar.h(cVar, lVarA);
        } else {
            this.f12490f.a("No credentials for preemptive authentication");
        }
    }

    @Override // org.apache.http.p
    public void a(o oVar, org.apache.http.i0.e eVar) throws HttpException, IOException {
        org.apache.http.auth.c cVarA;
        org.apache.http.auth.c cVarA2;
        org.apache.http.j0.a.i(oVar, "HTTP request");
        org.apache.http.j0.a.i(eVar, "HTTP context");
        a aVarI = a.i(eVar);
        org.apache.http.client.a aVarJ = aVarI.j();
        if (aVarJ == null) {
            this.f12490f.a("Auth cache not set in the context");
            return;
        }
        org.apache.http.client.g gVarP = aVarI.p();
        if (gVarP == null) {
            this.f12490f.a("Credentials provider not set in the context");
            return;
        }
        org.apache.http.conn.r.e eVarQ = aVarI.q();
        if (eVarQ == null) {
            this.f12490f.a("Route info not set in the context");
            return;
        }
        l lVarG = aVarI.g();
        if (lVarG == null) {
            this.f12490f.a("Target host not set in the context");
            return;
        }
        if (lVarG.d() < 0) {
            lVarG = new l(lVarG.c(), eVarQ.h().d(), lVarG.e());
        }
        org.apache.http.auth.h hVarU = aVarI.u();
        if (hVarU != null && hVarU.d() == org.apache.http.auth.b.UNCHALLENGED && (cVarA2 = aVarJ.a(lVarG)) != null) {
            b(lVarG, cVarA2, hVarU, gVarP);
        }
        l lVarK = eVarQ.k();
        org.apache.http.auth.h hVarS = aVarI.s();
        if (lVarK == null || hVarS == null || hVarS.d() != org.apache.http.auth.b.UNCHALLENGED || (cVarA = aVarJ.a(lVarK)) == null) {
            return;
        }
        b(lVarK, cVarA, hVarS, gVarP);
    }
}
