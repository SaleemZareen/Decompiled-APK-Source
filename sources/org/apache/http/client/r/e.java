package org.apache.http.client.r;

import java.io.IOException;
import org.apache.http.HttpException;
import org.apache.http.o;
import org.apache.http.p;

/* JADX INFO: compiled from: RequestClientConnControl.java */
/* JADX INFO: loaded from: classes2.dex */
public class e implements p {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final org.apache.commons.logging.a f12493f = org.apache.commons.logging.h.n(e.class);

    @Override // org.apache.http.p
    public void a(o oVar, org.apache.http.i0.e eVar) throws HttpException, IOException {
        org.apache.http.j0.a.i(oVar, "HTTP request");
        if (oVar.l().e().equalsIgnoreCase("CONNECT")) {
            oVar.z("Proxy-Connection", "Keep-Alive");
            return;
        }
        org.apache.http.conn.r.e eVarQ = a.i(eVar).q();
        if (eVarQ == null) {
            this.f12493f.a("Connection route not set in the context");
            return;
        }
        if ((eVarQ.a() == 1 || eVarQ.e()) && !oVar.t("Connection")) {
            oVar.k("Connection", "Keep-Alive");
        }
        if (eVarQ.a() != 2 || eVarQ.e() || oVar.t("Proxy-Connection")) {
            return;
        }
        oVar.k("Proxy-Connection", "Keep-Alive");
    }
}
