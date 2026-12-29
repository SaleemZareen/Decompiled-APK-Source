package org.apache.http.impl.cookie;

import java.util.Date;
import org.apache.http.cookie.MalformedCookieException;

/* JADX INFO: compiled from: BasicMaxAgeHandler.java */
/* JADX INFO: loaded from: classes2.dex */
public class h extends a implements org.apache.http.cookie.b {
    @Override // org.apache.http.cookie.d
    public void c(org.apache.http.cookie.m mVar, String str) throws MalformedCookieException {
        org.apache.http.j0.a.i(mVar, "Cookie");
        if (str == null) {
            throw new MalformedCookieException("Missing value for 'max-age' attribute");
        }
        try {
            int i = Integer.parseInt(str);
            if (i >= 0) {
                mVar.s(new Date(System.currentTimeMillis() + (((long) i) * 1000)));
                return;
            }
            throw new MalformedCookieException("Negative 'max-age' attribute: " + str);
        } catch (NumberFormatException unused) {
            throw new MalformedCookieException("Invalid 'max-age' attribute: " + str);
        }
    }

    @Override // org.apache.http.cookie.b
    public String d() {
        return "max-age";
    }
}
