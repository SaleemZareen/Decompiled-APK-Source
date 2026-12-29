package org.apache.http.client.r;

import java.io.IOException;
import org.apache.http.HttpException;
import org.apache.http.o;

/* JADX INFO: compiled from: RequestTargetAuthentication.java */
/* JADX INFO: loaded from: classes2.dex */
@Deprecated
public class h extends d {
    @Override // org.apache.http.p
    public void a(o oVar, org.apache.http.i0.e eVar) throws HttpException, IOException {
        org.apache.http.j0.a.i(oVar, "HTTP request");
        org.apache.http.j0.a.i(eVar, "HTTP context");
        if (oVar.l().e().equalsIgnoreCase("CONNECT") || oVar.t("Authorization")) {
            return;
        }
        org.apache.http.auth.h hVar = (org.apache.http.auth.h) eVar.a("http.auth.target-scope");
        if (hVar == null) {
            this.f12491f.a("Target auth state not set in the context");
            return;
        }
        if (this.f12491f.d()) {
            this.f12491f.a("Target auth state: " + hVar.d());
        }
        d(hVar, oVar, eVar);
    }
}
