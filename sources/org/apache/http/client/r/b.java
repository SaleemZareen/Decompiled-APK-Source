package org.apache.http.client.r;

import java.io.IOException;
import java.net.URI;
import java.net.URISyntaxException;
import java.util.ArrayList;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import org.apache.http.HttpException;
import org.apache.http.client.p.n;
import org.apache.http.cookie.j;
import org.apache.http.l;
import org.apache.http.o;
import org.apache.http.p;

/* JADX INFO: compiled from: RequestAddCookies.java */
/* JADX INFO: loaded from: classes2.dex */
public class b implements p {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final org.apache.commons.logging.a f12489f = org.apache.commons.logging.h.n(b.class);

    @Override // org.apache.http.p
    public void a(o oVar, org.apache.http.i0.e eVar) throws HttpException, IOException {
        URI uri;
        org.apache.http.d dVarE;
        org.apache.http.j0.a.i(oVar, "HTTP request");
        org.apache.http.j0.a.i(eVar, "HTTP context");
        if (oVar.l().e().equalsIgnoreCase("CONNECT")) {
            return;
        }
        a aVarI = a.i(eVar);
        org.apache.http.client.f fVarO = aVarI.o();
        if (fVarO == null) {
            this.f12489f.a("Cookie store not specified in HTTP context");
            return;
        }
        org.apache.http.b0.a<j> aVarN = aVarI.n();
        if (aVarN == null) {
            this.f12489f.a("CookieSpec registry not specified in HTTP context");
            return;
        }
        l lVarG = aVarI.g();
        if (lVarG == null) {
            this.f12489f.a("Target host not set in the context");
            return;
        }
        org.apache.http.conn.r.e eVarQ = aVarI.q();
        if (eVarQ == null) {
            this.f12489f.a("Connection route not set in the context");
            return;
        }
        String strG = aVarI.t().g();
        if (strG == null) {
            strG = "default";
        }
        if (this.f12489f.d()) {
            this.f12489f.a("CookieSpec selected: " + strG);
        }
        if (oVar instanceof n) {
            uri = ((n) oVar).s();
        } else {
            try {
                uri = new URI(oVar.l().g());
            } catch (URISyntaxException unused) {
                uri = null;
            }
        }
        String path = uri != null ? uri.getPath() : null;
        String strC = lVarG.c();
        int iD = lVarG.d();
        if (iD < 0) {
            iD = eVarQ.h().d();
        }
        boolean z = false;
        if (iD < 0) {
            iD = 0;
        }
        if (org.apache.http.j0.i.c(path)) {
            path = "/";
        }
        org.apache.http.cookie.f fVar = new org.apache.http.cookie.f(strC, iD, path, eVarQ.c());
        j jVarA = aVarN.a(strG);
        if (jVarA == null) {
            if (this.f12489f.d()) {
                this.f12489f.a("Unsupported cookie policy: " + strG);
                return;
            }
            return;
        }
        org.apache.http.cookie.h hVarB = jVarA.b(aVarI);
        List<org.apache.http.cookie.c> listA = fVarO.a();
        ArrayList arrayList = new ArrayList();
        Date date = new Date();
        for (org.apache.http.cookie.c cVar : listA) {
            if (cVar.l(date)) {
                if (this.f12489f.d()) {
                    this.f12489f.a("Cookie " + cVar + " expired");
                }
                z = true;
            } else if (hVarB.b(cVar, fVar)) {
                if (this.f12489f.d()) {
                    this.f12489f.a("Cookie " + cVar + " match " + fVar);
                }
                arrayList.add(cVar);
            }
        }
        if (z) {
            fVarO.b(date);
        }
        if (!arrayList.isEmpty()) {
            Iterator<org.apache.http.d> it = hVarB.f(arrayList).iterator();
            while (it.hasNext()) {
                oVar.q(it.next());
            }
        }
        if (hVarB.d() > 0 && (dVarE = hVarB.e()) != null) {
            oVar.q(dVarE);
        }
        eVar.b("http.cookie-spec", hVarB);
        eVar.b("http.cookie-origin", fVar);
    }
}
