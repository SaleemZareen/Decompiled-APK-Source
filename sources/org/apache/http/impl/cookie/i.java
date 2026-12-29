package org.apache.http.impl.cookie;

import org.apache.http.cookie.MalformedCookieException;

/* JADX INFO: compiled from: BasicPathHandler.java */
/* JADX INFO: loaded from: classes2.dex */
public class i implements org.apache.http.cookie.b {
    static boolean e(String str, String str2) {
        if (str2 == null) {
            str2 = "/";
        }
        if (str2.length() > 1 && str2.endsWith("/")) {
            str2 = str2.substring(0, str2.length() - 1);
        }
        return str.startsWith(str2) && (str2.equals("/") || str.length() == str2.length() || str.charAt(str2.length()) == '/');
    }

    @Override // org.apache.http.cookie.d
    public void a(org.apache.http.cookie.c cVar, org.apache.http.cookie.f fVar) throws MalformedCookieException {
    }

    @Override // org.apache.http.cookie.d
    public boolean b(org.apache.http.cookie.c cVar, org.apache.http.cookie.f fVar) {
        org.apache.http.j0.a.i(cVar, "Cookie");
        org.apache.http.j0.a.i(fVar, "Cookie origin");
        return e(fVar.b(), cVar.m());
    }

    @Override // org.apache.http.cookie.d
    public void c(org.apache.http.cookie.m mVar, String str) throws MalformedCookieException {
        org.apache.http.j0.a.i(mVar, "Cookie");
        if (org.apache.http.j0.i.b(str)) {
            str = "/";
        }
        mVar.i(str);
    }

    @Override // org.apache.http.cookie.b
    public String d() {
        return "path";
    }
}
