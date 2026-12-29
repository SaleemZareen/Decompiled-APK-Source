package org.apache.http.client.r;

import java.io.IOException;
import org.apache.http.HttpException;
import org.apache.http.cookie.MalformedCookieException;
import org.apache.http.q;
import org.apache.http.s;

/* JADX INFO: compiled from: ResponseProcessCookies.java */
/* JADX INFO: loaded from: classes2.dex */
public class i implements s {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final org.apache.commons.logging.a f12495f = org.apache.commons.logging.h.n(i.class);

    private static String a(org.apache.http.cookie.c cVar) {
        StringBuilder sb = new StringBuilder();
        sb.append(cVar.getName());
        sb.append("=\"");
        String value = cVar.getValue();
        if (value != null) {
            if (value.length() > 100) {
                value = value.substring(0, 100) + "...";
            }
            sb.append(value);
        }
        sb.append("\"");
        sb.append(", version:");
        sb.append(Integer.toString(cVar.d()));
        sb.append(", domain:");
        sb.append(cVar.p());
        sb.append(", path:");
        sb.append(cVar.m());
        sb.append(", expiry:");
        sb.append(cVar.t());
        return sb.toString();
    }

    private void b(org.apache.http.g gVar, org.apache.http.cookie.h hVar, org.apache.http.cookie.f fVar, org.apache.http.client.f fVar2) {
        while (gVar.hasNext()) {
            org.apache.http.d dVarC = gVar.c();
            try {
                for (org.apache.http.cookie.c cVar : hVar.c(dVarC, fVar)) {
                    try {
                        hVar.a(cVar, fVar);
                        fVar2.c(cVar);
                        if (this.f12495f.d()) {
                            this.f12495f.a("Cookie accepted [" + a(cVar) + "]");
                        }
                    } catch (MalformedCookieException e2) {
                        if (this.f12495f.c()) {
                            this.f12495f.f("Cookie rejected [" + a(cVar) + "] " + e2.getMessage());
                        }
                    }
                }
            } catch (MalformedCookieException e3) {
                if (this.f12495f.c()) {
                    this.f12495f.f("Invalid cookie header: \"" + dVarC + "\". " + e3.getMessage());
                }
            }
        }
    }

    @Override // org.apache.http.s
    public void c(q qVar, org.apache.http.i0.e eVar) throws HttpException, IOException {
        org.apache.http.j0.a.i(qVar, "HTTP request");
        org.apache.http.j0.a.i(eVar, "HTTP context");
        a aVarI = a.i(eVar);
        org.apache.http.cookie.h hVarM = aVarI.m();
        if (hVarM == null) {
            this.f12495f.a("Cookie spec not specified in HTTP context");
            return;
        }
        org.apache.http.client.f fVarO = aVarI.o();
        if (fVarO == null) {
            this.f12495f.a("Cookie store not specified in HTTP context");
            return;
        }
        org.apache.http.cookie.f fVarL = aVarI.l();
        if (fVarL == null) {
            this.f12495f.a("Cookie origin not specified in HTTP context");
            return;
        }
        b(qVar.p("Set-Cookie"), hVarM, fVarL, fVarO);
        if (hVarM.d() > 0) {
            b(qVar.p("Set-Cookie2"), hVarM, fVarL, fVarO);
        }
    }
}
