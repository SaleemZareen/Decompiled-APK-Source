package org.apache.http.impl.cookie;

import java.util.Locale;
import java.util.StringTokenizer;
import org.apache.http.cookie.CookieRestrictionViolationException;
import org.apache.http.cookie.MalformedCookieException;

/* JADX INFO: compiled from: NetscapeDomainHandler.java */
/* JADX INFO: loaded from: classes2.dex */
public class t extends f {
    private static boolean f(String str) {
        String upperCase = str.toUpperCase(Locale.ROOT);
        return upperCase.endsWith(".COM") || upperCase.endsWith(".EDU") || upperCase.endsWith(".NET") || upperCase.endsWith(".GOV") || upperCase.endsWith(".MIL") || upperCase.endsWith(".ORG") || upperCase.endsWith(".INT");
    }

    @Override // org.apache.http.impl.cookie.f, org.apache.http.cookie.d
    public void a(org.apache.http.cookie.c cVar, org.apache.http.cookie.f fVar) throws MalformedCookieException {
        String strA = fVar.a();
        String strP = cVar.p();
        if (!strA.equals(strP) && !f.e(strP, strA)) {
            throw new CookieRestrictionViolationException("Illegal domain attribute \"" + strP + "\". Domain of origin: \"" + strA + "\"");
        }
        if (strA.contains(".")) {
            int iCountTokens = new StringTokenizer(strP, ".").countTokens();
            if (!f(strP)) {
                if (iCountTokens >= 3) {
                    return;
                }
                throw new CookieRestrictionViolationException("Domain attribute \"" + strP + "\" violates the Netscape cookie specification");
            }
            if (iCountTokens >= 2) {
                return;
            }
            throw new CookieRestrictionViolationException("Domain attribute \"" + strP + "\" violates the Netscape cookie specification for special domains");
        }
    }

    @Override // org.apache.http.impl.cookie.f, org.apache.http.cookie.d
    public boolean b(org.apache.http.cookie.c cVar, org.apache.http.cookie.f fVar) {
        org.apache.http.j0.a.i(cVar, "Cookie");
        org.apache.http.j0.a.i(fVar, "Cookie origin");
        String strA = fVar.a();
        String strP = cVar.p();
        if (strP == null) {
            return false;
        }
        return strA.endsWith(strP);
    }

    @Override // org.apache.http.impl.cookie.f, org.apache.http.cookie.d
    public void c(org.apache.http.cookie.m mVar, String str) throws MalformedCookieException {
        org.apache.http.j0.a.i(mVar, "Cookie");
        if (org.apache.http.j0.i.b(str)) {
            throw new MalformedCookieException("Blank or null value for domain attribute");
        }
        mVar.e(str);
    }

    @Override // org.apache.http.impl.cookie.f, org.apache.http.cookie.b
    public String d() {
        return "domain";
    }
}
