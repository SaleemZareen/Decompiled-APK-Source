package org.apache.http.impl.cookie;

import java.util.Locale;
import org.apache.http.cookie.CookieRestrictionViolationException;
import org.apache.http.cookie.MalformedCookieException;

/* JADX INFO: compiled from: BasicDomainHandler.java */
/* JADX INFO: loaded from: classes2.dex */
public class f implements org.apache.http.cookie.b {
    static boolean e(String str, String str2) {
        if (!org.apache.http.conn.t.a.a(str2) && !org.apache.http.conn.t.a.b(str2)) {
            if (str.startsWith(".")) {
                str = str.substring(1);
            }
            if (str2.endsWith(str)) {
                int length = str2.length() - str.length();
                if (length == 0) {
                    return true;
                }
                if (length > 1 && str2.charAt(length - 1) == '.') {
                    return true;
                }
            }
        }
        return false;
    }

    @Override // org.apache.http.cookie.d
    public void a(org.apache.http.cookie.c cVar, org.apache.http.cookie.f fVar) throws MalformedCookieException {
        org.apache.http.j0.a.i(cVar, "Cookie");
        org.apache.http.j0.a.i(fVar, "Cookie origin");
        String strA = fVar.a();
        String strP = cVar.p();
        if (strP == null) {
            throw new CookieRestrictionViolationException("Cookie 'domain' may not be null");
        }
        if (strA.equals(strP) || e(strP, strA)) {
            return;
        }
        throw new CookieRestrictionViolationException("Illegal 'domain' attribute \"" + strP + "\". Domain of origin: \"" + strA + "\"");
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
        if (strP.startsWith(".")) {
            strP = strP.substring(1);
        }
        String lowerCase = strP.toLowerCase(Locale.ROOT);
        if (strA.equals(lowerCase)) {
            return true;
        }
        if ((cVar instanceof org.apache.http.cookie.a) && ((org.apache.http.cookie.a) cVar).k("domain")) {
            return e(lowerCase, strA);
        }
        return false;
    }

    @Override // org.apache.http.cookie.d
    public void c(org.apache.http.cookie.m mVar, String str) throws MalformedCookieException {
        org.apache.http.j0.a.i(mVar, "Cookie");
        if (org.apache.http.j0.i.b(str)) {
            throw new MalformedCookieException("Blank or null value for domain attribute");
        }
        if (str.endsWith(".")) {
            return;
        }
        if (str.startsWith(".")) {
            str = str.substring(1);
        }
        mVar.e(str.toLowerCase(Locale.ROOT));
    }

    @Override // org.apache.http.cookie.b
    public String d() {
        return "domain";
    }
}
