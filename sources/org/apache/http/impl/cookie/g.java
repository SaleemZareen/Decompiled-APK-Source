package org.apache.http.impl.cookie;

import java.util.Date;
import org.apache.http.cookie.MalformedCookieException;

/* JADX INFO: compiled from: BasicExpiresHandler.java */
/* JADX INFO: loaded from: classes2.dex */
public class g extends a implements org.apache.http.cookie.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String[] f12777a;

    public g(String[] strArr) {
        org.apache.http.j0.a.i(strArr, "Array of date patterns");
        this.f12777a = strArr;
    }

    @Override // org.apache.http.cookie.d
    public void c(org.apache.http.cookie.m mVar, String str) throws MalformedCookieException {
        org.apache.http.j0.a.i(mVar, "Cookie");
        if (str == null) {
            throw new MalformedCookieException("Missing value for 'expires' attribute");
        }
        Date dateA = org.apache.http.client.s.b.a(str, this.f12777a);
        if (dateA != null) {
            mVar.s(dateA);
            return;
        }
        throw new MalformedCookieException("Invalid 'expires' attribute: " + str);
    }

    @Override // org.apache.http.cookie.b
    public String d() {
        return "expires";
    }
}
