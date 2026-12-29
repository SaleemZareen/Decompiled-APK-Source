package org.apache.http.impl.cookie;

import org.apache.http.cookie.CookieRestrictionViolationException;
import org.apache.http.cookie.MalformedCookieException;

/* JADX INFO: compiled from: RFC2965VersionAttributeHandler.java */
/* JADX INFO: loaded from: classes2.dex */
public class h0 implements org.apache.http.cookie.b {
    @Override // org.apache.http.cookie.d
    public void a(org.apache.http.cookie.c cVar, org.apache.http.cookie.f fVar) throws MalformedCookieException {
        org.apache.http.j0.a.i(cVar, "Cookie");
        if ((cVar instanceof org.apache.http.cookie.l) && (cVar instanceof org.apache.http.cookie.a) && !((org.apache.http.cookie.a) cVar).k("version")) {
            throw new CookieRestrictionViolationException("Violates RFC 2965. Version attribute is required.");
        }
    }

    @Override // org.apache.http.cookie.d
    public boolean b(org.apache.http.cookie.c cVar, org.apache.http.cookie.f fVar) {
        return true;
    }

    @Override // org.apache.http.cookie.d
    public void c(org.apache.http.cookie.m mVar, String str) throws MalformedCookieException {
        int i;
        org.apache.http.j0.a.i(mVar, "Cookie");
        if (str == null) {
            throw new MalformedCookieException("Missing value for version attribute");
        }
        try {
            i = Integer.parseInt(str);
        } catch (NumberFormatException unused) {
            i = -1;
        }
        if (i < 0) {
            throw new MalformedCookieException("Invalid cookie version.");
        }
        mVar.g(i);
    }

    @Override // org.apache.http.cookie.b
    public String d() {
        return "version";
    }
}
