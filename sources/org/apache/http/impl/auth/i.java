package org.apache.http.impl.auth;

import org.apache.http.auth.AuthenticationException;
import org.ietf.jgss.GSSException;
import org.ietf.jgss.Oid;

/* JADX INFO: compiled from: KerberosScheme.java */
/* JADX INFO: loaded from: classes2.dex */
public class i extends f {
    public i(boolean z, boolean z2) {
        super(z, z2);
    }

    @Override // org.apache.http.impl.auth.f, org.apache.http.impl.auth.a, org.apache.http.auth.k
    public org.apache.http.d a(org.apache.http.auth.l lVar, org.apache.http.o oVar, org.apache.http.i0.e eVar) throws AuthenticationException {
        return super.a(lVar, oVar, eVar);
    }

    @Override // org.apache.http.auth.c
    public String e() {
        return null;
    }

    @Override // org.apache.http.auth.c
    public boolean f() {
        return true;
    }

    @Override // org.apache.http.auth.c
    public String g() {
        return "Kerberos";
    }

    @Override // org.apache.http.impl.auth.f
    protected byte[] l(byte[] bArr, String str, org.apache.http.auth.l lVar) throws GSSException {
        return k(bArr, new Oid("1.2.840.113554.1.2.2"), str, lVar);
    }
}
