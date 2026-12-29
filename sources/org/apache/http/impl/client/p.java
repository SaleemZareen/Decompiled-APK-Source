package org.apache.http.impl.client;

import java.security.Principal;
import javax.net.ssl.SSLSession;

/* JADX INFO: compiled from: DefaultUserTokenHandler.java */
/* JADX INFO: loaded from: classes2.dex */
public class p implements org.apache.http.client.m {
    private static Principal b(org.apache.http.auth.h hVar) {
        org.apache.http.auth.l lVarC;
        org.apache.http.auth.c cVarB = hVar.b();
        if (cVarB == null || !cVarB.c() || !cVarB.f() || (lVarC = hVar.c()) == null) {
            return null;
        }
        return lVarC.b();
    }

    @Override // org.apache.http.client.m
    public Object a(org.apache.http.i0.e eVar) {
        Principal principalB;
        SSLSession sSLSessionV1;
        org.apache.http.client.r.a aVarI = org.apache.http.client.r.a.i(eVar);
        org.apache.http.auth.h hVarU = aVarI.u();
        if (hVarU != null) {
            principalB = b(hVarU);
            if (principalB == null) {
                principalB = b(aVarI.s());
            }
        } else {
            principalB = null;
        }
        if (principalB != null) {
            return principalB;
        }
        org.apache.http.i iVarE = aVarI.e();
        return (iVarE.isOpen() && (iVarE instanceof org.apache.http.conn.n) && (sSLSessionV1 = ((org.apache.http.conn.n) iVarE).v1()) != null) ? sSLSessionV1.getLocalPrincipal() : principalB;
    }
}
