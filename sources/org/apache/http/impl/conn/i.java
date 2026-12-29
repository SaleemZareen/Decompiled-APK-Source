package org.apache.http.impl.conn;

import org.apache.http.conn.UnsupportedSchemeException;

/* JADX INFO: compiled from: DefaultSchemePortResolver.java */
/* JADX INFO: loaded from: classes2.dex */
public class i implements org.apache.http.conn.p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final i f12732a = new i();

    @Override // org.apache.http.conn.p
    public int a(org.apache.http.l lVar) throws UnsupportedSchemeException {
        org.apache.http.j0.a.i(lVar, "HTTP host");
        int iD = lVar.d();
        if (iD > 0) {
            return iD;
        }
        String strE = lVar.e();
        if (strE.equalsIgnoreCase("http")) {
            return 80;
        }
        if (strE.equalsIgnoreCase("https")) {
            return 443;
        }
        throw new UnsupportedSchemeException(strE + " protocol is not supported");
    }
}
