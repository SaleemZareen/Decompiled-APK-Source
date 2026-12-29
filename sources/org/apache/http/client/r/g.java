package org.apache.http.client.r;

import java.io.IOException;
import org.apache.http.HttpException;
import org.apache.http.conn.l;
import org.apache.http.o;

/* JADX INFO: compiled from: RequestProxyAuthentication.java */
/* JADX INFO: loaded from: classes2.dex */
@Deprecated
public class g extends d {
    @Override // org.apache.http.p
    public void a(o oVar, org.apache.http.i0.e eVar) throws HttpException, IOException {
        org.apache.http.j0.a.i(oVar, "HTTP request");
        org.apache.http.j0.a.i(eVar, "HTTP context");
        if (oVar.t("Proxy-Authorization")) {
            return;
        }
        l lVar = (l) eVar.a("http.connection");
        if (lVar == null) {
            this.f12491f.a("HTTP connection not set in the context");
            return;
        }
        if (lVar.w().e()) {
            return;
        }
        org.apache.http.auth.h hVar = (org.apache.http.auth.h) eVar.a("http.auth.proxy-scope");
        if (hVar == null) {
            this.f12491f.a("Proxy auth state not set in the context");
            return;
        }
        if (this.f12491f.d()) {
            this.f12491f.a("Proxy auth state: " + hVar.d());
        }
        d(hVar, oVar, eVar);
    }
}
