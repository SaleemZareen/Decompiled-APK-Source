package org.apache.http.i0;

import java.io.IOException;
import java.net.InetAddress;
import org.apache.http.HttpException;
import org.apache.http.ProtocolException;
import org.apache.http.o;
import org.apache.http.p;
import org.apache.http.t;
import org.apache.http.v;

/* JADX INFO: compiled from: RequestTargetHost.java */
/* JADX INFO: loaded from: classes2.dex */
public class l implements p {
    @Override // org.apache.http.p
    public void a(o oVar, e eVar) throws HttpException, IOException {
        org.apache.http.j0.a.i(oVar, "HTTP request");
        f fVarC = f.c(eVar);
        v vVarA = oVar.l().a();
        if ((oVar.l().e().equalsIgnoreCase("CONNECT") && vVarA.i(t.j)) || oVar.t("Host")) {
            return;
        }
        org.apache.http.l lVarG = fVarC.g();
        if (lVarG == null) {
            org.apache.http.i iVarE = fVarC.e();
            if (iVarE instanceof org.apache.http.m) {
                org.apache.http.m mVar = (org.apache.http.m) iVarE;
                InetAddress inetAddressP1 = mVar.p1();
                int iS0 = mVar.s0();
                if (inetAddressP1 != null) {
                    lVarG = new org.apache.http.l(inetAddressP1.getHostName(), iS0);
                }
            }
            if (lVarG == null) {
                if (!vVarA.i(t.j)) {
                    throw new ProtocolException("Target host missing");
                }
                return;
            }
        }
        oVar.k("Host", lVarG.g());
    }
}
