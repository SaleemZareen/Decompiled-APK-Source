package org.apache.http.impl.conn;

import java.net.InetAddress;
import org.apache.http.HttpException;

/* JADX INFO: compiled from: DefaultHttpRoutePlanner.java */
/* JADX INFO: loaded from: classes2.dex */
@Deprecated
public class h implements org.apache.http.conn.r.d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected final org.apache.http.conn.s.i f12731a;

    public h(org.apache.http.conn.s.i iVar) {
        org.apache.http.j0.a.i(iVar, "Scheme registry");
        this.f12731a = iVar;
    }

    @Override // org.apache.http.conn.r.d
    public org.apache.http.conn.r.b a(org.apache.http.l lVar, org.apache.http.o oVar, org.apache.http.i0.e eVar) throws HttpException {
        org.apache.http.j0.a.i(oVar, "HTTP request");
        org.apache.http.conn.r.b bVarB = org.apache.http.conn.q.d.b(oVar.getParams());
        if (bVarB != null) {
            return bVarB;
        }
        org.apache.http.j0.b.b(lVar, "Target host");
        InetAddress inetAddressC = org.apache.http.conn.q.d.c(oVar.getParams());
        org.apache.http.l lVarA = org.apache.http.conn.q.d.a(oVar.getParams());
        try {
            boolean zD = this.f12731a.b(lVar.e()).d();
            return lVarA == null ? new org.apache.http.conn.r.b(lVar, inetAddressC, zD) : new org.apache.http.conn.r.b(lVar, inetAddressC, lVarA, zD);
        } catch (IllegalStateException e2) {
            throw new HttpException(e2.getMessage());
        }
    }
}
