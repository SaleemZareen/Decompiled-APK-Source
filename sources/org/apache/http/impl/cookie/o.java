package org.apache.http.impl.cookie;

import org.apache.http.cookie.MalformedCookieException;

/* JADX INFO: compiled from: BrowserCompatVersionAttributeHandler.java */
/* JADX INFO: loaded from: classes2.dex */
@Deprecated
public class o extends a implements org.apache.http.cookie.b {
    @Override // org.apache.http.cookie.d
    public void c(org.apache.http.cookie.m mVar, String str) throws MalformedCookieException {
        org.apache.http.j0.a.i(mVar, "Cookie");
        if (str == null) {
            throw new MalformedCookieException("Missing value for version attribute");
        }
        int i = 0;
        try {
            i = Integer.parseInt(str);
        } catch (NumberFormatException unused) {
        }
        mVar.g(i);
    }

    @Override // org.apache.http.cookie.b
    public String d() {
        return "version";
    }
}
