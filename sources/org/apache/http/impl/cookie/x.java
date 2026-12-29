package org.apache.http.impl.cookie;

import java.util.Locale;
import org.apache.http.cookie.CookieRestrictionViolationException;
import org.apache.http.cookie.MalformedCookieException;

/* JADX INFO: compiled from: RFC2109DomainHandler.java */
/* JADX INFO: loaded from: classes2.dex */
public class x implements org.apache.http.cookie.b {
    @Override // org.apache.http.cookie.d
    public void a(org.apache.http.cookie.c cVar, org.apache.http.cookie.f fVar) throws MalformedCookieException {
        org.apache.http.j0.a.i(cVar, "Cookie");
        org.apache.http.j0.a.i(fVar, "Cookie origin");
        String strA = fVar.a();
        String strP = cVar.p();
        if (strP == null) {
            throw new CookieRestrictionViolationException("Cookie domain may not be null");
        }
        if (strP.equals(strA)) {
            return;
        }
        if (strP.indexOf(46) == -1) {
            throw new CookieRestrictionViolationException("Domain attribute \"" + strP + "\" does not match the host \"" + strA + "\"");
        }
        if (!strP.startsWith(".")) {
            throw new CookieRestrictionViolationException("Domain attribute \"" + strP + "\" violates RFC 2109: domain must start with a dot");
        }
        int iIndexOf = strP.indexOf(46, 1);
        if (iIndexOf < 0 || iIndexOf == strP.length() - 1) {
            throw new CookieRestrictionViolationException("Domain attribute \"" + strP + "\" violates RFC 2109: domain must contain an embedded dot");
        }
        String lowerCase = strA.toLowerCase(Locale.ROOT);
        if (lowerCase.endsWith(strP)) {
            if (lowerCase.substring(0, lowerCase.length() - strP.length()).indexOf(46) == -1) {
                return;
            }
            throw new CookieRestrictionViolationException("Domain attribute \"" + strP + "\" violates RFC 2109: host minus domain may not contain any dots");
        }
        throw new CookieRestrictionViolationException("Illegal domain attribute \"" + strP + "\". Domain of origin: \"" + lowerCase + "\"");
    }

    @Override // org.apache.http.cookie.d
    public boolean b(org.apache.http.cookie.c cVar, org.apache.http.cookie.f fVar) {
        org.apache.http.j0.a.i(cVar, "Cookie");
        org.apache.http.j0.a.i(fVar, "Cookie origin");
        String strA = fVar.a();
        String strP = cVar.p();
        if (strP == null) {
            return false;
        }
        return strA.equals(strP) || (strP.startsWith(".") && strA.endsWith(strP));
    }

    @Override // org.apache.http.cookie.d
    public void c(org.apache.http.cookie.m mVar, String str) throws MalformedCookieException {
        org.apache.http.j0.a.i(mVar, "Cookie");
        if (str == null) {
            throw new MalformedCookieException("Missing value for domain attribute");
        }
        if (str.trim().isEmpty()) {
            throw new MalformedCookieException("Blank value for domain attribute");
        }
        mVar.e(str);
    }

    @Override // org.apache.http.cookie.b
    public String d() {
        return "domain";
    }
}
